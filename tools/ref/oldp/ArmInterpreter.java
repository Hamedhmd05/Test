package oldp;

/** Small ARMv4T/ARMv5T execution core. Unsupported opcodes stop with a diagnostic. */
public final class ArmInterpreter {
    interface SwiHandler { boolean handle(ArmInterpreter cpu, int number) throws Exception; }
    SwiHandler swiHandler;
    public final ArmState state = new ArmState();
    public final GuestMemory memory;
    public boolean halted;
    public String stopReason = "";
    int instructions;
    static int[] counts; // profil PC (tools/Hot.java)
    public int stopAt=-1; int endAddress, hookPc=-1, hookAt, hookValue; // pointeur que le chargeur MRE pose dans les données
    boolean compiled; // code traduit par tools/Convert.java

    public ArmInterpreter(GuestMemory mem, int entry) {
        memory=mem;
        state.branchExchange(entry);
    }
    public void setSwiHandler(SwiHandler h) { swiHandler=h; }
    public int run(int limit) throws Exception {
        int n=0;
        while(n<limit && !halted && stopReason.length()==0) {
            if(state.r[15]==stopAt) break;
            if(state.r[15]==hookPc) memory.write32(hookAt,hookValue);
            if(state.r[15]==0xd4 && endAddress!=0) { state.branchExchange(endAddress); continue; } // retour de vm_main
            if(counts!=null && state.r[15]<0x100000) counts[state.r[15]>>1]++;
            if(compiled) { int k=Aot.run(this, limit-n); if(k>0) { n+=k; instructions+=k; continue; } }
            step(); n++;
        }
        return n;
    }
    public void step() throws Exception {
        if(halted || stopReason.length()!=0)return;
        int pc=state.r[15];
        if(state.thumb()) stepThumb(pc); else stepArm(pc);
        instructions++;
    }
    private int reg(int n,int pc,boolean thumb) { if(n==15)return pc+(thumb?4:8); return state.r[n]; }
    private void stepArm(int pc) throws Exception {
        int ins=memory.read32(pc); state.r[15]=pc+4;
        int cond=ins>>>28;
        if(cond==15) {
            if((ins&0xfe000000)==0xfa000000) { int off=(ins&0x00ffffff)<<2;if((off&0x02000000)!=0)off|=0xfc000000;off+=((ins>>>23)&2);state.r[14]=pc+4;state.cpsr|=ArmState.T;state.r[15]=pc+8+off;return; }
            stopReason="Instruction ARM condition F non prise en charge: 0x"+Integer.toHexString(ins);return;
        }
        if(!state.conditionPassed(cond))return;
        if((ins&0x0fff0ff0)==0x016f0f10) { int v=state.r[ins&15],n=0;if(v==0)n=32;else while(v>0){v<<=1;n++;}state.r[(ins>>>12)&15]=n;return; }
        if((ins&0x0fbf0fff)==0x010f0000 && (ins&(1<<22))==0) { state.r[(ins>>>12)&15]=state.cpsr|0x1f;return; }
        if((ins&0x0fb0fff0)==0x0120f000 || (ins&0x0fb0f000)==0x0320f000) { if((ins&(1<<22))!=0){stopReason="MSR SPSR non pris en charge";return;} int v=(ins&(1<<25))!=0?ror(ins&255,((ins>>>8)&15)*2):state.r[ins&15];if((ins&(1<<19))!=0)state.cpsr=(state.cpsr&0x0fffffff)|(v&0xf0000000);return; }
        if((ins&0x0f8000f0)==0x00800090) { armLongMultiply(ins);return; }
        if((ins&0x0ffffff0)==0x012fff30) { state.r[14]=pc+4;state.branchExchange(reg(ins&15,pc,false));return; }
        if((ins&0x0ffffff0)==0x012fff10) { state.branchExchange(reg(ins&15,pc,false)); return; }
        if((ins&0x0f000000)==0x0f000000) { int swi=ins&0xffffff; if(swiHandler!=null && swiHandler.handle(this,swi))return; halted=true;stopReason="SWI non résolu 0x"+Integer.toHexString(swi);return; }
        if((ins&0x0e000000)==0x0a000000) {
            int off=(ins&0x00ffffff)<<2; if((off&0x02000000)!=0)off|=0xfc000000;
            if((ins&(1<<24))!=0)state.r[14]=pc+4;
            state.r[15]=pc+8+off;return;
        }
        if((ins&0x0fc000f0)==0x00000090) { armMultiply(ins);return; }
        if((ins&0x0e000090)==0x00000090) { armExtraTransfer(ins,pc);return; }
        if((ins&0x0e000000)==0x08000000) { armBlockTransfer(ins,pc);return; }
        if((ins&0x0c000000)==0x04000000) { armTransfer(ins,pc);return; }
        if((ins&0x0c000000)==0) { armData(ins,pc);return; }
        stopReason="Instruction ARM non prise en charge: 0x"+Integer.toHexString(ins)+" @0x"+Integer.toHexString(pc);
    }
    private void armMultiply(int ins) {
        boolean accumulate=(ins&(1<<21))!=0,set=(ins&(1<<20))!=0;
        int rd=(ins>>>16)&15,rn=(ins>>>12)&15,rs=(ins>>>8)&15,rm=ins&15;
        int value=state.r[rm]*state.r[rs];if(accumulate)value+=state.r[rn];
        if(rd==15)state.r[15]=value&~3;else state.r[rd]=value;
        if(set)setNZ(value);
    }
    private void armLongMultiply(int ins) {
        boolean signed=(ins&(1<<22))!=0,acc=(ins&(1<<21))!=0,set=(ins&(1<<20))!=0;
        int hi=(ins>>>16)&15,lo=(ins>>>12)&15,x=state.r[ins&15],y=state.r[(ins>>>8)&15];
        long v=signed?(long)x*(long)y:(x&0xffffffffL)*(y&0xffffffffL);
        if(acc)v+=((long)state.r[hi]<<32)|(state.r[lo]&0xffffffffL);
        state.r[lo]=(int)v;state.r[hi]=(int)(v>>>32);
        if(set){setFlag(ArmState.N,v<0);setFlag(ArmState.Z,v==0);}
    }
    private void armExtraTransfer(int ins,int pc) throws Exception {
        int op=(ins>>>5)&3,rn=(ins>>>16)&15,rd=(ins>>>12)&15;
        boolean pre=(ins&(1<<24))!=0,up=(ins&(1<<23))!=0,immediate=(ins&(1<<22))!=0,wb=(ins&(1<<21))!=0,load=(ins&(1<<20))!=0;
        if(op==0){stopReason="SWP ARM non pris en charge";return;}
        if(op!=1&&!load){stopReason="Stockage ARM signé invalide";return;}
        int offset=immediate?(((ins>>>4)&0xf0)|(ins&15)):state.r[ins&15];
        int base=reg(rn,pc,false),adjusted=up?base+offset:base-offset,address=pre?adjusted:base,value;
        if(op==1){if(load)value=memory.read16(address);else{memory.write16(address,reg(rd,pc,false));value=0;}}
        else if(op==2){value=memory.read8(address);if((value&0x80)!=0)value|=0xffffff00;}
        else {value=memory.read16(address);if((value&0x8000)!=0)value|=0xffff0000;}
        if(load){if(rd==15)state.branchExchange(value);else state.r[rd]=value;}
        if(!pre||wb)if(rn!=15)state.r[rn]=adjusted;
    }
    private void armBlockTransfer(int ins,int pc) throws Exception {
        boolean pre=(ins&(1<<24))!=0,up=(ins&(1<<23))!=0,user=(ins&(1<<22))!=0,wb=(ins&(1<<21))!=0,load=(ins&(1<<20))!=0;
        int rn=(ins>>>16)&15,mask=ins&0xffff,count=0;for(int i=0;i<16;i++)if((mask&(1<<i))!=0)count++;
        if(user){stopReason="LDM/STM avec bit S non pris en charge";return;}
        if(count==0){stopReason="LDM/STM avec liste vide non pris en charge";return;}
        int base=reg(rn,pc,false),address=up?(pre?base+4:base):(pre?base-count*4:base-count*4+4);
        for(int i=0;i<16;i++)if((mask&(1<<i))!=0){
            if(load){int value=memory.read32(address);if(i==15)state.branchExchange(value);else state.r[i]=value;}
            else memory.write32(address,i==15?pc+12:state.r[i]);
            address+=4;
        }
        if(wb&&rn!=15&&!(load&&(mask&(1<<rn))!=0))state.r[rn]=up?base+count*4:base-count*4;
    }
    private void armTransfer(int ins,int pc) throws Exception {
        boolean pre=(ins&(1<<24))!=0, up=(ins&(1<<23))!=0, byteOp=(ins&(1<<22))!=0, wb=(ins&(1<<21))!=0, load=(ins&(1<<20))!=0;
        int rn=(ins>>>16)&15, rd=(ins>>>12)&15, base=reg(rn,pc,false), offset;
        if((ins&(1<<25))==0)offset=ins&0xfff;
        else { if((ins&(1<<4))!=0){stopReason="Décalage registre ARM invalide";return;} int rm=reg(ins&15,pc,false),type=(ins>>>5)&3,amount=(ins>>>7)&31;offset=shift(rm,type,amount,false).value; }
        int adjusted=up?base+offset:base-offset, address=pre?adjusted:base;
        if(load) { int value=byteOp?memory.read8(address):memory.read32(address&~3); if(!byteOp&&(address&3)!=0){int rot=(address&3)*8;value=(value>>>rot)|(value<<(32-rot));} if(rd==15)state.branchExchange(value);else state.r[rd]=value; }
        else { int value=reg(rd,pc,false);if(byteOp)memory.write8(address,value);else memory.write32(address,value); }
        if(!pre||wb)if(rn!=15)state.r[rn]=adjusted;
    }
    private void armData(int ins,int pc) throws Exception {
        int opcode=(ins>>>21)&15,rn=(ins>>>16)&15,rd=(ins>>>12)&15;boolean set=(ins&(1<<20))!=0;
        int a=reg(rn,pc,false), b; boolean shCarry=(state.cpsr&ArmState.C)!=0;
        if((ins&(1<<25))!=0) { int imm=ins&255,rot=((ins>>>8)&15)*2;b=ror(imm,rot);if(rot!=0)shCarry=(b&0x80000000)!=0; }
        else { int rm=reg(ins&15,pc,false),type=(ins>>>5)&3;boolean byReg=(ins&(1<<4))!=0;int amount=byReg?(state.r[(ins>>>8)&15]&255):((ins>>>7)&31);Shift s=shift(rm,type,amount,byReg);b=s.value;shCarry=s.carry; }
        int result=0;boolean write=true,arith=false,carry=false,overflow=false;
        switch(opcode) {
            case 0:result=a&b;break;case 1:result=a^b;break;
            case 2:result=a-b;arith=true;carry=(a&0xffffffffL)>=(b&0xffffffffL);overflow=((a^b)&(a^result))<0;break;
            case 3:result=b-a;arith=true;carry=(b&0xffffffffL)>=(a&0xffffffffL);overflow=((b^a)&(b^result))<0;break;
            case 4: {long q=(a&0xffffffffL)+(b&0xffffffffL);result=(int)q;arith=true;carry=(q>>>32)!=0;overflow=((~(a^b)&(a^result))<0);break;}
            case 5: {int c=(state.cpsr&ArmState.C)!=0?1:0;long q=(a&0xffffffffL)+(b&0xffffffffL)+c;result=(int)q;arith=true;carry=(q>>>32)!=0;overflow=((~(a^b)&(a^result))<0);break;}
            case 6: {int borrow=(state.cpsr&ArmState.C)!=0?0:1;long q=(a&0xffffffffL)-(b&0xffffffffL)-borrow;result=(int)q;arith=true;carry=q>=0;overflow=(((a^b)&(a^result))<0);break;}
            case 7: {int borrow=(state.cpsr&ArmState.C)!=0?0:1;long q=(b&0xffffffffL)-(a&0xffffffffL)-borrow;result=(int)q;arith=true;carry=q>=0;overflow=(((b^a)&(b^result))<0);break;}
            case 8:result=a&b;write=false;set=true;break;case 9:result=a^b;write=false;set=true;break;
            case 10:result=a-b;write=false;set=true;arith=true;carry=(a&0xffffffffL)>=(b&0xffffffffL);overflow=((a^b)&(a^result))<0;break;
            case 11:result=a+b;write=false;set=true;arith=true;carry=((a&0xffffffffL)+(b&0xffffffffL))>0xffffffffL;overflow=((~(a^b)&(a^result))<0);break;
            case 12:result=a|b;break;case 13:result=b;break;case 14:result=a&~b;break;case 15:result=~b;break;
        }
        if(write) { if(rd==15 && set) { stopReason="Restauration CPSR depuis SPSR non prise en charge";return; } if(rd==15)state.r[15]=result&~3;else state.r[rd]=result; }
        if(set) { setNZ(result);if(arith){setFlag(ArmState.C,carry);setFlag(ArmState.V,overflow);}else setFlag(ArmState.C,shCarry); }
    }
    private final Shift shifted=new Shift();
    private static final class Shift { int value; boolean carry; }
    private Shift shift(int v,int type,int amount,boolean byReg) {
        Shift s=shifted;s.value=0;boolean old=(state.cpsr&ArmState.C)!=0;s.carry=old;
        if(amount==0) {
            s.value=v;
            if(byReg)return s;
            if(type==0)return s;
            if(type==1){s.value=0;s.carry=(v&0x80000000)!=0;return s;}
            if(type==2){s.value=(v<0)?-1:0;s.carry=(v&0x80000000)!=0;return s;}
            s.value=(old?0x80000000:0)|(v>>>1);s.carry=(v&1)!=0;return s;
        }
        if(type==0){if(amount<32){s.value=v<<amount;s.carry=((v>>>(32-amount))&1)!=0;}else{s.value=0;s.carry=amount==32&&(v&1)!=0;}}
        else if(type==1){if(amount<32){s.value=v>>>amount;s.carry=((v>>>(amount-1))&1)!=0;}else{s.value=0;s.carry=amount==32&&(v<0);}}
        else if(type==2){if(amount<32){s.value=v>>amount;s.carry=((v>>(amount-1))&1)!=0;}else{s.value=v<0?-1:0;s.carry=v<0;}}
        else {int n=amount&31;if(n==0){s.value=v;s.carry=v<0;}else{s.value=ror(v,n);s.carry=s.value<0;}}
        return s;
    }
    private static int ror(int v,int n){n&=31;return n==0?v:(v>>>n)|(v<<(32-n));}
    private void stepThumb(int pc) throws Exception {
        int ins=memory.read16(pc);state.r[15]=pc+2;
        if((ins&0xf800)<=0x1000) { thumbShift(ins);return; }
        if((ins&0xf800)==0x1800) { int rd=ins&7,rs=(ins>>>3)&7;boolean imm=(ins&(1<<10))!=0,sub=(ins&(1<<9))!=0;int a=state.r[rs],b=imm?((ins>>>6)&7):state.r[(ins>>>6)&7];int r=sub?a-b:a+b;state.r[rd]=r;setNZ(r);setFlag(ArmState.C,sub?(a&0xffffffffL)>=(b&0xffffffffL):((a&0xffffffffL)+(b&0xffffffffL))>0xffffffffL);setFlag(ArmState.V,sub?(((a^b)&(a^r))<0):((~(a^b)&(a^r))<0));return; }
        if((ins&0xe000)==0x2000) { int op=(ins>>>11)&3,rd=(ins>>>8)&7,imm=ins&255,a=state.r[rd],r;if(op==0){r=imm;state.r[rd]=r;setNZ(r);}else if(op==1){r=a-imm;setNZ(r);setFlag(ArmState.C,(a&0xffffffffL)>=(imm&0xffffffffL));setFlag(ArmState.V,((a^imm)&(a^r))<0);}else if(op==2){r=a+imm;state.r[rd]=r;setNZ(r);setFlag(ArmState.C,((a&0xffffffffL)+(imm&0xffffffffL))>0xffffffffL);setFlag(ArmState.V,(~(a^imm)&(a^r))<0);}else{r=a-imm;state.r[rd]=r;setNZ(r);setFlag(ArmState.C,(a&0xffffffffL)>=(imm&0xffffffffL));setFlag(ArmState.V,((a^imm)&(a^r))<0);}return; }
        if((ins&0xfc00)==0x4000) { thumbAlu(ins);return; }
        if((ins&0xfc00)==0x4400) { thumbHigh(ins,pc);return; }
        if((ins&0xf800)==0x4800) { int rd=(ins>>>8)&7,address=((pc+4)&~3)+((ins&255)<<2);state.r[rd]=memory.read32(address);return; }
        if((ins&0xf000)==0x5000) { thumbRegTransfer(ins);return; }
        if((ins&0xe000)==0x6000) { thumbImmTransfer(ins);return; }
        if((ins&0xf000)==0x8000) { int rd=ins&7,rb=(ins>>>3)&7,address=state.r[rb]+(((ins>>>6)&31)<<1);if((ins&(1<<11))!=0)state.r[rd]=memory.read16(address);else memory.write16(address,state.r[rd]);return; }
        if((ins&0xf000)==0x9000) { int rd=(ins>>>8)&7,address=state.r[13]+((ins&255)<<2);if((ins&(1<<11))!=0)state.r[rd]=memory.read32(address);else memory.write32(address,state.r[rd]);return; }
        if((ins&0xf000)==0xa000) { int rd=(ins>>>8)&7;state.r[rd]=((ins&(1<<11))!=0?state.r[13]:((pc+4)&~3))+((ins&255)<<2);return; }
        if((ins&0xff00)==0xb000) { int amount=(ins&127)<<2;state.r[13]=(ins&(1<<7))!=0?state.r[13]-amount:state.r[13]+amount;return; }
        if((ins&0xf600)==0xb400) { thumbPushPop(ins);return; }
        if((ins&0xf000)==0xc000) { int rn=(ins>>>8)&7,mask=ins&255,address=state.r[rn];boolean load=(ins&(1<<11))!=0;for(int i=0;i<8;i++)if((mask&(1<<i))!=0){if(load)state.r[i]=memory.read32(address);else memory.write32(address,state.r[i]);address+=4;}if(!load||(mask&(1<<rn))==0)state.r[rn]=address;return; }
        if((ins&0xf000)==0xd000) { int cond=(ins>>>8)&15;if(cond==15){int swi=ins&255;if(swiHandler!=null && swiHandler.handle(this,swi))return;halted=true;stopReason="Thumb SWI non résolu 0x"+Integer.toHexString(swi);return;}if(cond==14){stopReason="Instruction Thumb condition E réservée";return;}if(state.conditionPassed(cond)){int off=(ins&255)<<1;if((off&0x100)!=0)off|=0xfffffe00;state.r[15]=pc+4+off;}return; }
        if((ins&0xf800)==0xf000) { int high=(ins&0x7ff)<<12;if((high&0x400000)!=0)high|=0xff800000;state.r[14]=pc+4+high;return; }
        if((ins&0xf800)==0xf800) { int target=state.r[14]+((ins&0x7ff)<<1);state.r[14]=(pc+2)|1;state.r[15]=target;return; }
        if((ins&0xf800)==0xe800) { int target=(state.r[14]+((ins&0x7ff)<<1))&~3;state.r[14]=(pc+2)|1;state.branchExchange(target);return; }
        if((ins&0xf800)==0xe000) { int off=(ins&0x7ff)<<1;if((off&0x800)!=0)off|=0xfffff000;state.r[15]=pc+4+off;return; }
        stopReason="Instruction Thumb non prise en charge: 0x"+Integer.toHexString(ins)+" @0x"+Integer.toHexString(pc);
    }
    private void thumbShift(int ins) { int op=(ins>>>11)&3;if(op==3)return;int amount=(ins>>>6)&31,rs=(ins>>>3)&7,rd=ins&7;Shift s=shift(state.r[rs],op,amount,false);state.r[rd]=s.value;setNZ(s.value);setFlag(ArmState.C,s.carry); }
    private void thumbAlu(int ins) { int op=(ins>>>6)&15,rs=(ins>>>3)&7,rd=ins&7,a=state.r[rd],b=state.r[rs],r=0;boolean write=true,arith=false,carry=false,ov=false;
        switch(op){case 0:r=a&b;break;case 1:r=a^b;break;case 2:{Shift s=shift(a,0,b&255,true);r=s.value;carry=s.carry;break;}case 3:{Shift s=shift(a,1,b&255,true);r=s.value;carry=s.carry;break;}case 4:{Shift s=shift(a,2,b&255,true);r=s.value;carry=s.carry;break;}case 5:{int c=(state.cpsr&ArmState.C)!=0?1:0;long q=(a&0xffffffffL)+(b&0xffffffffL)+c;r=(int)q;arith=true;carry=(q>>>32)!=0;ov=(~(a^b)&(a^r))<0;break;}case 6:{int br=(state.cpsr&ArmState.C)!=0?0:1;long q=(a&0xffffffffL)-(b&0xffffffffL)-br;r=(int)q;arith=true;carry=q>=0;ov=((a^b)&(a^r))<0;break;}case 7:{Shift s=shift(a,3,b&255,true);r=s.value;carry=s.carry;break;}case 8:r=a&b;write=false;break;case 9:r= -b;arith=true;carry=b==0;ov=b==0x80000000;break;case 10:r=a-b;write=false;arith=true;carry=(a&0xffffffffL)>=(b&0xffffffffL);ov=((a^b)&(a^r))<0;break;case 11:r=a+b;write=false;arith=true;carry=((a&0xffffffffL)+(b&0xffffffffL))>0xffffffffL;ov=(~(a^b)&(a^r))<0;break;case 12:r=a|b;break;case 13:r=a*b;break;case 14:r=a&~b;break;case 15:r=~b;break;}
        if(write)state.r[rd]=r;setNZ(r);if(arith){setFlag(ArmState.C,carry);setFlag(ArmState.V,ov);}else if(op==2||op==3||op==4||op==7)setFlag(ArmState.C,carry);
    }
    private void thumbHigh(int ins,int pc) { int op=(ins>>>8)&3,rd=(ins&7)|((ins>>>4)&8),rs=(ins>>>3)&15,b=reg(rs,pc,true),a=reg(rd,pc,true),r;if(op==3){if((ins&(1<<7))!=0)state.r[14]=(pc+2)|1;state.branchExchange(b);return;}if(op==0){r=a+b;if(rd==15)state.r[15]=r&~1;else state.r[rd]=r;}else if(op==1){r=a-b;setNZ(r);setFlag(ArmState.C,(a&0xffffffffL)>=(b&0xffffffffL));setFlag(ArmState.V,((a^b)&(a^r))<0);}else{if(rd==15)state.r[15]=b&~1;else state.r[rd]=b;} }
    private void thumbRegTransfer(int ins) throws Exception { int op=(ins>>>9)&7,ro=(ins>>>6)&7,rb=(ins>>>3)&7,rd=ins&7,address=state.r[rb]+state.r[ro],v;switch(op){case 0:memory.write32(address,state.r[rd]);break;case 1:memory.write16(address,state.r[rd]);break;case 2:memory.write8(address,state.r[rd]);break;case 3:v=memory.read8(address);state.r[rd]=(v&128)!=0?v|0xffffff00:v;break;case 4:state.r[rd]=memory.read32(address);break;case 5:state.r[rd]=memory.read16(address);break;case 6:state.r[rd]=memory.read8(address);break;case 7:v=memory.read16(address);state.r[rd]=(v&0x8000)!=0?v|0xffff0000:v;break;} }
    private void thumbImmTransfer(int ins) throws Exception { boolean byteOp=(ins&(1<<12))!=0,load=(ins&(1<<11))!=0;int imm=(ins>>>6)&31,rb=(ins>>>3)&7,rd=ins&7,address=state.r[rb]+(byteOp?imm:imm<<2);if(load)state.r[rd]=byteOp?memory.read8(address):memory.read32(address);else if(byteOp)memory.write8(address,state.r[rd]);else memory.write32(address,state.r[rd]); }
    private void thumbPushPop(int ins) throws Exception { boolean pop=(ins&(1<<11))!=0,extra=(ins&(1<<8))!=0;int mask=ins&255,address=state.r[13];if(!pop){int count=0;for(int i=0;i<8;i++)if((mask&(1<<i))!=0)count++;if(extra)count++;address-=count*4;int p=address;for(int i=0;i<8;i++)if((mask&(1<<i))!=0){memory.write32(p,state.r[i]);p+=4;}if(extra){memory.write32(p,state.r[14]);}state.r[13]=address;}else{for(int i=0;i<8;i++)if((mask&(1<<i))!=0){state.r[i]=memory.read32(address);address+=4;}if(extra){int target=memory.read32(address);address+=4;state.branchExchange(target);}state.r[13]=address;} }
    // Aides utilisées aussi par le code traduit
    public int add(int a,int b){int r=a+b;int f=state.cpsr&0x0fffffff;f|=r&0x80000000;if(r==0)f|=ArmState.Z;if((a&0xffffffffL)+(b&0xffffffffL)>0xffffffffL)f|=ArmState.C;if((~(a^b)&(a^r))<0)f|=ArmState.V;state.cpsr=f;return r;}
    public int sub(int a,int b){int r=a-b;int f=state.cpsr&0x0fffffff;f|=r&0x80000000;if(r==0)f|=ArmState.Z;if((a^0x80000000)>=(b^0x80000000))f|=ArmState.C;if(((a^b)&(a^r))<0)f|=ArmState.V;state.cpsr=f;return r;}
    public int logic(int v){setNZ(v);return v;}
    private void setNZ(int v){setFlag(ArmState.N,v<0);setFlag(ArmState.Z,v==0);}
    private void setFlag(int flag,boolean on){if(on)state.cpsr|=flag;else state.cpsr&=~flag;}
}
