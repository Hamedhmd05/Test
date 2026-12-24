package fpmre;

/**
 * Small ARMv4T/ARMv5T execution core. Unsupported opcodes stop with a diagnostic.
 * Version optimisée pour téléphone réel : pas de long dans les chemins chauds,
 * conditions par table, calcul des drapeaux dans une variable locale.
 */
final class ArmInterpreter {
    interface SwiHandler { boolean handle(ArmInterpreter cpu, int number) throws Exception; }
    SwiHandler swiHandler;
    final ArmState state = new ArmState();
    final GuestMemory memory;
    boolean halted;
    String stopReason = "";
    int instructions;
    static int[] counts; // profil PC (tools/Hot.java)
    int stopAt=-1; int endAddress, hookPc=-1, hookAt, hookValue; // pointeur que le chargeur MRE pose dans les données
    boolean compiled; // code traduit par tools/Convert.java

    ArmInterpreter(GuestMemory mem, int entry) {
        memory=mem;
        state.branchExchange(entry);
    }
    void setSwiHandler(SwiHandler h) { swiHandler=h; }
    int run(int limit) throws Exception {
        int n=0;
        final ArmState s=state;
        final int[] r=s.r;
        while(n<limit && !halted && stopReason.length()==0) {
            int pc=r[15];
            if(pc==stopAt) break;
            if(pc==hookPc) memory.write32(hookAt,hookValue);
            if(pc==0xd4 && endAddress!=0) { s.branchExchange(endAddress); continue; } // retour de vm_main
            if(counts!=null && pc<0x100000) counts[pc>>1]++;
            if(compiled) { int k=Aot.run(this, limit-n); if(k>0) { n+=k; instructions+=k; continue; } }
            if(s.thumb()) stepThumb(pc); else stepArm(pc);
            n++; instructions++;
        }
        return n;
    }
    void step() throws Exception {
        if(halted || stopReason.length()!=0)return;
        int pc=state.r[15];
        if(state.thumb()) stepThumb(pc); else stepArm(pc);
        instructions++;
    }
    private int reg(int n,int pc,boolean thumb) { if(n==15)return pc+(thumb?4:8); return state.r[n]; }
    private void stepArm(int pc) throws Exception {
        final ArmState s=state;
        final int[] r=s.r;
        final GuestMemory mem=memory;
        int ins=mem.read32(pc); r[15]=pc+4;
        int cond=ins>>>28;
        if(cond==15) {
            if((ins&0xfe000000)==0xfa000000) { int off=(ins&0x00ffffff)<<2;if((off&0x02000000)!=0)off|=0xfc000000;off+=((ins>>>23)&2);r[14]=pc+4;s.cpsr|=ArmState.T;r[15]=pc+8+off;return; }
            stopReason="Instruction ARM condition F non prise en charge: 0x"+Integer.toHexString(ins);return;
        }
        if(!ArmState.COND[((s.cpsr>>>24)&0xf0)|cond])return;
        if((ins&0x0fff0ff0)==0x016f0f10) { int v=r[ins&15],n=0;if(v==0)n=32;else while(v>0){v<<=1;n++;}r[(ins>>>12)&15]=n;return; }
        if((ins&0x0fbf0fff)==0x010f0000 && (ins&(1<<22))==0) { r[(ins>>>12)&15]=s.cpsr|0x1f;return; }
        if((ins&0x0fb0fff0)==0x0120f000 || (ins&0x0fb0f000)==0x0320f000) { if((ins&(1<<22))!=0){stopReason="MSR SPSR non pris en charge";return;} int v=(ins&(1<<25))!=0?ror(ins&255,((ins>>>8)&15)*2):r[ins&15];if((ins&(1<<19))!=0)s.cpsr=(s.cpsr&0x0fffffff)|(v&0xf0000000);return; }
        if((ins&0x0f8000f0)==0x00800090) { armLongMultiply(ins);return; }
        if((ins&0x0fffffd0)==0x012fff10) { if((ins&0x20)!=0)r[14]=pc+4; s.branchExchange(r[ins&15]); return; } // BX / BLX registre
        if((ins&0x0f000000)==0x0f000000) { int swi=ins&0xffffff; if(swiHandler!=null && swiHandler.handle(this,swi))return; halted=true;stopReason="SWI non résolu 0x"+Integer.toHexString(swi);return; }
        if((ins&0x0e000000)==0x0a000000) {
            int off=(ins&0x00ffffff)<<2; if((off&0x02000000)!=0)off|=0xfc000000;
            if((ins&(1<<24))!=0)r[14]=pc+4;
            r[15]=pc+8+off;return;
        }
        if((ins&0x0fc000f0)==0x00000090) { armMultiply(ins);return; }
        if((ins&0x0e000090)==0x00000090) { armExtraTransfer(ins,pc);return; }
        if((ins&0x0e000000)==0x08000000) { armBlockTransfer(ins,pc);return; }
        if((ins&0x0c000000)==0x04000000) { armTransfer(ins,pc);return; }
        if((ins&0x0c000000)==0) { armData(ins,pc);return; }
        stopReason="Instruction ARM non prise en charge: 0x"+Integer.toHexString(ins)+" @0x"+Integer.toHexString(pc);
    }
    private void armMultiply(int ins) {
        final ArmState s=state;
        final int[] r=s.r;
        boolean accumulate=(ins&(1<<21))!=0,set=(ins&(1<<20))!=0;
        int rd=(ins>>>16)&15,rn=(ins>>>12)&15,rs=(ins>>>8)&15,rm=ins&15;
        int value=r[rm]*r[rs];if(accumulate)value+=r[rn];
        if(rd==15)r[15]=value&~3;else r[rd]=value;
        if(set) { int f=s.cpsr&0x3fffffff; f|=value&0x80000000; if(value==0)f|=ArmState.Z; s.cpsr=f; }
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
        final ArmState s=state;
        final int[] r=s.r;
        final GuestMemory mem=memory;
        int op=(ins>>>5)&3,rn=(ins>>>16)&15,rd=(ins>>>12)&15;
        boolean pre=(ins&(1<<24))!=0,up=(ins&(1<<23))!=0,immediate=(ins&(1<<22))!=0,wb=(ins&(1<<21))!=0,load=(ins&(1<<20))!=0;
        if(op==0){stopReason="SWP ARM non pris en charge";return;}
        if(op!=1&&!load){stopReason="Stockage ARM signé invalide";return;}
        int offset=immediate?(((ins>>>4)&0xf0)|(ins&15)):r[ins&15];
        int base=rn==15?pc+8:r[rn],adjusted=up?base+offset:base-offset,address=pre?adjusted:base,value;
        if(op==1){if(load)value=mem.read16(address);else{mem.write16(address,rd==15?pc+8:r[rd]);value=0;}}
        else if(op==2){value=mem.read8(address);if((value&0x80)!=0)value|=0xffffff00;}
        else {value=mem.read16(address);if((value&0x8000)!=0)value|=0xffff0000;}
        if(load){if(rd==15)s.branchExchange(value);else r[rd]=value;}
        if(!pre||wb)if(rn!=15)r[rn]=adjusted;
    }
    private void armBlockTransfer(int ins,int pc) throws Exception {
        final ArmState s=state;
        final int[] r=s.r;
        final GuestMemory mem=memory;
        boolean pre=(ins&(1<<24))!=0,up=(ins&(1<<23))!=0,user=(ins&(1<<22))!=0,wb=(ins&(1<<21))!=0,load=(ins&(1<<20))!=0;
        int rn=(ins>>>16)&15,mask=ins&0xffff,count=0;for(int i=0;i<16;i++)if((mask&(1<<i))!=0)count++;
        if(user){stopReason="LDM/STM avec bit S non pris en charge";return;}
        if(count==0){stopReason="LDM/STM avec liste vide non pris en charge";return;}
        int base=rn==15?pc+8:r[rn],address=up?(pre?base+4:base):(pre?base-count*4:base-count*4+4);
        for(int i=0;i<16;i++)if((mask&(1<<i))!=0){
            if(load){int value=mem.read32(address);if(i==15)s.branchExchange(value);else r[i]=value;}
            else mem.write32(address,i==15?pc+12:r[i]);
            address+=4;
        }
        if(wb&&rn!=15&&!(load&&(mask&(1<<rn))!=0))r[rn]=up?base+count*4:base-count*4;
    }
    private void armTransfer(int ins,int pc) throws Exception {
        final ArmState s=state;
        final int[] r=s.r;
        final GuestMemory mem=memory;
        boolean pre=(ins&(1<<24))!=0, up=(ins&(1<<23))!=0, byteOp=(ins&(1<<22))!=0, wb=(ins&(1<<21))!=0, load=(ins&(1<<20))!=0;
        int rn=(ins>>>16)&15, rd=(ins>>>12)&15, base=rn==15?pc+8:r[rn], offset;
        if((ins&(1<<25))==0)offset=ins&0xfff;
        else { if((ins&(1<<4))!=0){stopReason="Décalage registre ARM invalide";return;} int rm=reg(ins&15,pc,false),type=(ins>>>5)&3,amount=(ins>>>7)&31;offset=shift(rm,type,amount,false).value; }
        int adjusted=up?base+offset:base-offset, address=pre?adjusted:base;
        if(load) { int value=byteOp?mem.read8(address):mem.read32(address&~3); if(!byteOp&&(address&3)!=0){int rot=(address&3)*8;value=(value>>>rot)|(value<<(32-rot));} if(rd==15)s.branchExchange(value);else r[rd]=value; }
        else { int value=rd==15?pc+8:r[rd];if(byteOp)mem.write8(address,value);else mem.write32(address,value); }
        if(!pre||wb)if(rn!=15)r[rn]=adjusted;
    }
    private void armData(int ins,int pc) throws Exception {
        final ArmState s=state;
        final int[] r=s.r;
        final int cpsr=s.cpsr;
        int opcode=(ins>>>21)&15,rn=(ins>>>16)&15,rd=(ins>>>12)&15;boolean set=(ins&(1<<20))!=0;
        int a=rn==15?pc+8:r[rn], b; boolean shCarry=(cpsr&ArmState.C)!=0;
        if((ins&(1<<25))!=0) { int imm=ins&255,rot=((ins>>>8)&15)*2;b=ror(imm,rot);if(rot!=0)shCarry=(b&0x80000000)!=0; }
        else { int rm=reg(ins&15,pc,false),type=(ins>>>5)&3;boolean byReg=(ins&(1<<4))!=0;int amount=byReg?(r[(ins>>>8)&15]&255):((ins>>>7)&31);Shift sh=shift(rm,type,amount,byReg);b=sh.value;shCarry=sh.carry; }
        int result=0;boolean write=true,arith=false,carry=false,overflow=false;
        switch(opcode) {
            case 0:result=a&b;break;case 1:result=a^b;break;
            case 2:result=a-b;arith=true;carry=(a^0x80000000)>=(b^0x80000000);overflow=((a^b)&(a^result))<0;break;
            case 3:result=b-a;arith=true;carry=(b^0x80000000)>=(a^0x80000000);overflow=((b^a)&(b^result))<0;break;
            case 4:result=a+b;arith=true;carry=((a&b)|((a|b)&~result))<0;overflow=(~(a^b)&(a^result))<0;break;
            case 5: {int c=(cpsr&ArmState.C)!=0?1:0;result=a+b+c;arith=true;carry=((a&b)|((a|b)&~result))<0;overflow=(~(a^b)&(a^result))<0;break;}
            case 6: {int nb=~b,r2=a+nb+((cpsr&ArmState.C)!=0?1:0);result=r2;arith=true;carry=((a&nb)|((a|nb)&~r2))<0;overflow=((a^b)&(a^r2))<0;break;}
            case 7: {int na=~a,r2=b+na+((cpsr&ArmState.C)!=0?1:0);result=r2;arith=true;carry=((b&na)|((b|na)&~r2))<0;overflow=((b^a)&(b^r2))<0;break;}
            case 8:result=a&b;write=false;set=true;break;case 9:result=a^b;write=false;set=true;break;
            case 10:result=a-b;write=false;set=true;arith=true;carry=(a^0x80000000)>=(b^0x80000000);overflow=((a^b)&(a^result))<0;break;
            case 11:result=a+b;write=false;set=true;arith=true;carry=((a&b)|((a|b)&~result))<0;overflow=(~(a^b)&(a^result))<0;break;
            case 12:result=a|b;break;case 13:result=b;break;case 14:result=a&~b;break;case 15:result=~b;break;
        }
        if(write) {
            if(rd==15) { if(set) { stopReason="Restauration CPSR depuis SPSR non prise en charge";return; } r[15]=result&~3; }
            else r[rd]=result;
        }
        if(set) {
            int f=cpsr&(arith?0x0fffffff:0x1fffffff);
            f|=result&0x80000000;
            if(result==0)f|=ArmState.Z;
            if(arith) { if(carry)f|=ArmState.C; if(overflow)f|=ArmState.V; }
            else if(shCarry)f|=ArmState.C;
            s.cpsr=f;
        }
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
        final ArmState s=state;
        final int[] r=s.r;
        final GuestMemory mem=memory;
        int ins=mem.read16(pc);r[15]=pc+2;
        if((ins&0xf800)<=0x1000) { thumbShift(ins);return; }
        if((ins&0xf800)==0x1800) { int rd=ins&7,rs=(ins>>>3)&7;boolean imm=(ins&(1<<10))!=0,sub=(ins&(1<<9))!=0;int a=r[rs],b=imm?((ins>>>6)&7):r[(ins>>>6)&7];int res=sub?a-b:a+b;int f=s.cpsr&0x0fffffff;f|=res&0x80000000;if(res==0)f|=ArmState.Z;if(sub){if((a^0x80000000)>=(b^0x80000000))f|=ArmState.C;if(((a^b)&(a^res))<0)f|=ArmState.V;}else{if(((a&b)|((a|b)&~res))<0)f|=ArmState.C;if((~(a^b)&(a^res))<0)f|=ArmState.V;}r[rd]=res;s.cpsr=f;return; }
        if((ins&0xe000)==0x2000) { int op=(ins>>>11)&3,rd=(ins>>>8)&7,imm=ins&255,a=r[rd],res;int f=s.cpsr&(op==0?0x3fffffff:0x0fffffff);if(op==0){res=imm;}else{res=op==2?a+imm:a-imm;}if(op!=1)r[rd]=res;f|=res&0x80000000;if(res==0)f|=ArmState.Z;if(op!=0){if(op==2){if(((a&imm)|((a|imm)&~res))<0)f|=ArmState.C;if((~(a^imm)&(a^res))<0)f|=ArmState.V;}else{if((a^0x80000000)>=(imm^0x80000000))f|=ArmState.C;if(((a^imm)&(a^res))<0)f|=ArmState.V;}}s.cpsr=f;return; }
        if((ins&0xfc00)==0x4000) { thumbAlu(ins);return; }
        if((ins&0xfc00)==0x4400) { thumbHigh(ins,pc);return; }
        if((ins&0xf800)==0x4800) { int rd=(ins>>>8)&7,address=((pc+4)&~3)+((ins&255)<<2);r[rd]=mem.read32(address);return; }
        if((ins&0xf000)==0x5000) { thumbRegTransfer(ins);return; }
        if((ins&0xe000)==0x6000) { thumbImmTransfer(ins);return; }
        if((ins&0xf000)==0x8000) { int rd=ins&7,rb=(ins>>>3)&7,address=r[rb]+(((ins>>>6)&31)<<1);if((ins&(1<<11))!=0)r[rd]=mem.read16(address);else mem.write16(address,r[rd]);return; }
        if((ins&0xf000)==0x9000) { int rd=(ins>>>8)&7,address=r[13]+((ins&255)<<2);if((ins&(1<<11))!=0)r[rd]=mem.read32(address);else mem.write32(address,r[rd]);return; }
        if((ins&0xf000)==0xa000) { int rd=(ins>>>8)&7;r[rd]=((ins&(1<<11))!=0?r[13]:((pc+4)&~3))+((ins&255)<<2);return; }
        if((ins&0xff00)==0xb000) { int amount=(ins&127)<<2;r[13]=(ins&(1<<7))!=0?r[13]-amount:r[13]+amount;return; }
        if((ins&0xf600)==0xb400) { thumbPushPop(ins);return; }
        if((ins&0xf000)==0xc000) { int rn=(ins>>>8)&7,mask=ins&255,address=r[rn];boolean load=(ins&(1<<11))!=0;for(int i=0;i<8;i++)if((mask&(1<<i))!=0){if(load)r[i]=mem.read32(address);else mem.write32(address,r[i]);address+=4;}if(!load||(mask&(1<<rn))==0)r[rn]=address;return; }
        if((ins&0xf000)==0xd000) { int cond=(ins>>>8)&15;if(cond==15){int swi=ins&255;if(swiHandler!=null && swiHandler.handle(this,swi))return;halted=true;stopReason="Thumb SWI non résolu 0x"+Integer.toHexString(swi);return;}if(cond==14){stopReason="Instruction Thumb condition E réservée";return;}if(ArmState.COND[((s.cpsr>>>24)&0xf0)|cond]){int off=(ins&255)<<1;if((off&0x100)!=0)off|=0xfffffe00;r[15]=pc+4+off;}return; }
        if((ins&0xf800)==0xf000) { int high=(ins&0x7ff)<<12;if((high&0x400000)!=0)high|=0xff800000;r[14]=pc+4+high;return; }
        if((ins&0xf800)==0xf800) { int target=r[14]+((ins&0x7ff)<<1);r[14]=(pc+2)|1;r[15]=target;return; }
        if((ins&0xf800)==0xe800) { int target=(r[14]+((ins&0x7ff)<<1))&~3;r[14]=(pc+2)|1;s.branchExchange(target);return; }
        if((ins&0xf800)==0xe000) { int off=(ins&0x7ff)<<1;if((off&0x800)!=0)off|=0xfffff000;r[15]=pc+4+off;return; }
        stopReason="Instruction Thumb non prise en charge: 0x"+Integer.toHexString(ins)+" @0x"+Integer.toHexString(pc);
    }
    private void thumbShift(int ins) { int op=(ins>>>11)&3;if(op==3)return;int amount=(ins>>>6)&31,rs=(ins>>>3)&7,rd=ins&7;Shift sh=shift(state.r[rs],op,amount,false);state.r[rd]=sh.value;int f=state.cpsr&0x1fffffff;f|=sh.value&0x80000000;if(sh.value==0)f|=ArmState.Z;if(sh.carry)f|=ArmState.C;state.cpsr=f; }
    private void thumbAlu(int ins) { final ArmState s=state;final int[] r=s.r;final int cpsr=s.cpsr;int op=(ins>>>6)&15,rs=(ins>>>3)&7,rd=ins&7,a=r[rd],b=r[rs],res=0;boolean write=true,arith=false,carry=false,ov=false;
        switch(op){case 0:res=a&b;break;case 1:res=a^b;break;case 2:{Shift sh=shift(a,0,b&255,true);res=sh.value;carry=sh.carry;break;}case 3:{Shift sh=shift(a,1,b&255,true);res=sh.value;carry=sh.carry;break;}case 4:{Shift sh=shift(a,2,b&255,true);res=sh.value;carry=sh.carry;break;}case 5:{int c=(cpsr&ArmState.C)!=0?1:0;res=a+b+c;arith=true;carry=((a&b)|((a|b)&~res))<0;ov=(~(a^b)&(a^res))<0;break;}case 6:{int nb=~b,c=(cpsr&ArmState.C)!=0?1:0;res=a+nb+c;arith=true;carry=((a&nb)|((a|nb)&~res))<0;ov=((a^b)&(a^res))<0;break;}case 7:{Shift sh=shift(a,3,b&255,true);res=sh.value;carry=sh.carry;break;}case 8:res=a&b;write=false;break;case 9:res=-b;arith=true;carry=b==0;ov=b==0x80000000;break;case 10:res=a-b;write=false;arith=true;carry=(a^0x80000000)>=(b^0x80000000);ov=((a^b)&(a^res))<0;break;case 11:res=a+b;write=false;arith=true;carry=((a&b)|((a|b)&~res))<0;ov=(~(a^b)&(a^res))<0;break;case 12:res=a|b;break;case 13:res=a*b;break;case 14:res=a&~b;break;case 15:res=~b;break;}
        if(write)r[rd]=res;
        boolean sh=(op==2||op==3||op==4||op==7);int f=cpsr&(arith?0x0fffffff:(sh?0x1fffffff:0x3fffffff));f|=res&0x80000000;if(res==0)f|=ArmState.Z;if(arith){if(carry)f|=ArmState.C;if(ov)f|=ArmState.V;}else if(sh&&carry)f|=ArmState.C;
        s.cpsr=f;
    }
    private void thumbHigh(int ins,int pc) { final ArmState s=state;final int[] r=s.r;int op=(ins>>>8)&3,rd=(ins&7)|((ins>>>4)&8),rs=(ins>>>3)&15,b=rs==15?pc+4:r[rs],a=rd==15?pc+4:r[rd],res;if(op==3){if((ins&(1<<7))!=0)r[14]=(pc+2)|1;s.branchExchange(b);return;}if(op==0){res=a+b;if(rd==15)r[15]=res&~1;else r[rd]=res;}else if(op==1){res=a-b;int f=s.cpsr&0x0fffffff;f|=res&0x80000000;if(res==0)f|=ArmState.Z;if((a^0x80000000)>=(b^0x80000000))f|=ArmState.C;if(((a^b)&(a^res))<0)f|=ArmState.V;s.cpsr=f;}else{if(rd==15)r[15]=b&~1;else r[rd]=b;} }
    private void thumbRegTransfer(int ins) throws Exception { final int[] r=state.r;final GuestMemory mem=memory;int op=(ins>>>9)&7,ro=(ins>>>6)&7,rb=(ins>>>3)&7,rd=ins&7,address=r[rb]+r[ro],v;switch(op){case 0:mem.write32(address,r[rd]);break;case 1:mem.write16(address,r[rd]);break;case 2:mem.write8(address,r[rd]);break;case 3:v=mem.read8(address);r[rd]=(v&128)!=0?v|0xffffff00:v;break;case 4:r[rd]=mem.read32(address);break;case 5:r[rd]=mem.read16(address);break;case 6:r[rd]=mem.read8(address);break;case 7:v=mem.read16(address);r[rd]=(v&0x8000)!=0?v|0xffff0000:v;break;} }
    private void thumbImmTransfer(int ins) throws Exception { final int[] r=state.r;final GuestMemory mem=memory;boolean byteOp=(ins&(1<<12))!=0,load=(ins&(1<<11))!=0;int imm=(ins>>>6)&31,rb=(ins>>>3)&7,rd=ins&7,address=r[rb]+(byteOp?imm:imm<<2);if(load)r[rd]=byteOp?mem.read8(address):mem.read32(address);else if(byteOp)mem.write8(address,r[rd]);else mem.write32(address,r[rd]); }
    private void thumbPushPop(int ins) throws Exception { final int[] r=state.r;final GuestMemory mem=memory;boolean pop=(ins&(1<<11))!=0,extra=(ins&(1<<8))!=0;int mask=ins&255,address=r[13];if(!pop){int count=0;for(int i=0;i<8;i++)if((mask&(1<<i))!=0)count++;if(extra)count++;address-=count*4;int p=address;for(int i=0;i<8;i++)if((mask&(1<<i))!=0){mem.write32(p,r[i]);p+=4;}if(extra){mem.write32(p,r[14]);}r[13]=address;}else{for(int i=0;i<8;i++)if((mask&(1<<i))!=0){r[i]=mem.read32(address);address+=4;}if(extra){int target=mem.read32(address);address+=4;state.branchExchange(target);}r[13]=address;} }
    // Aides utilisées aussi par le code traduit
    int add(int a,int b){int r=a+b;int f=(state.cpsr&0x0fffffff)|(r&0x80000000)|((~(a^b)&(a^r))>>>3&ArmState.V);if(r==0)f|=ArmState.Z;if(((a&b)|((a|b)&~r))<0)f|=ArmState.C;state.cpsr=f;return r;}
    int sub(int a,int b){int r=a-b;int f=(state.cpsr&0x0fffffff)|(r&0x80000000)|(((a^b)&(a^r))>>>3&ArmState.V);if(r==0)f|=ArmState.Z;if((a^0x80000000)>=(b^0x80000000))f|=ArmState.C;state.cpsr=f;return r;}
    int logic(int v){int f=state.cpsr&0x3fffffff;f|=v&0x80000000;if(v==0)f|=ArmState.Z;state.cpsr=f;return v;}
    private void setFlag(int flag,boolean on){if(on)state.cpsr|=flag;else state.cpsr&=~flag;}
}
