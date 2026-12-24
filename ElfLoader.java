package fpmre;

/** Loads uncompressed ADS/VRE section images and GCC PT_LOAD ELF images.
 * Compression, MRE API binding and execution are deliberately separate stages.
 */
final class ElfLoader {
    static final int ADS_PARAMS_SIZE=0x80;
    static final int ADS_HEAP_SIZE=64*1024;
    static final int ADS_STACK_SIZE=16*1024;

    static LoadImage load(byte[] file,int elfOffset,int elfLength,boolean ads,int requestedMemoryKb) throws Exception {
        Elf32 e=Elf32.parse(file,elfOffset,elfLength);
        long requested=requestedMemoryKb>0?(long)requestedMemoryKb*1024L:512L*1024L;
        if(requested<128L*1024L)requested=128L*1024L;
        if(requested>0x7fffffffL)throw new Exception("Mémoire demandée trop grande");
        int minimum=(int)requested;
        LoadImage out=new LoadImage(); out.ads=ads;
        if(ads) loadAds(file,elfOffset,e,minimum,out); else loadGcc(file,elfOffset,elfLength,e,minimum,out);
        return out;
    }
    private static void loadAds(byte[] f,int base,Elf32 e,int minimum,LoadImage o) throws Exception {
        Elf32.Section ro=e.findSection("ER_RO"), rw=e.findSection("ER_RW"), zi=e.findSection("ER_ZI");
        if(zi==null)zi=e.findSection(".bss");
        if(ro==null) {
            Elf32.Segment r=null,w=null;
            if(e.segments!=null) for(int i=0;i<e.segments.length;i++){Elf32.Segment s=e.segments[i];if(s.type!=1)continue;if(r==null&&(s.flags&1)!=0)r=s;}
            if(r==null&&e.segments!=null)for(int i=0;i<e.segments.length;i++)if(e.segments[i].type==1){r=e.segments[i];break;}
            if(r==null)throw new Exception("ADS : section ER_RO et segment PT_LOAD absents");
            if(e.segments!=null)for(int i=0;i<e.segments.length;i++){Elf32.Segment s=e.segments[i];if(s.type==1&&s!=r){w=s;break;}}
            ro=new Elf32.Section();ro.offset=r.offset;ro.address=r.vaddr;ro.size=r.fileSize;
            if(w!=null){rw=new Elf32.Section();rw.offset=w.offset;rw.size=w.fileSize;zi=new Elf32.Section();zi.size=Math.max(0,w.memorySize-w.fileSize);}
            else {rw=null;zi=new Elf32.Section();zi.size=Math.max(0,r.memorySize-r.fileSize);}
        }
        if(ro.size<0||rw!=null&&rw.size<0||zi!=null&&zi.size<0)throw new Exception("Tailles ADS invalides");
        int rwSize=rw==null?0:rw.size, ziSize=zi==null?0:zi.size;
        long cur=(long)ro.size+rwSize; long dataBase=(cur+ADS_PARAMS_SIZE+7)&~7L;
        long heapBase=dataBase+rwSize+ziSize, heapLimit=heapBase+ADS_HEAP_SIZE, reserved=(heapLimit+31)&~31L;
        long estimate=(long)ro.size+rwSize+ADS_PARAMS_SIZE+ziSize+ADS_HEAP_SIZE+64L;
        long capacity=(long)minimum+estimate;
        if(reserved>capacity||capacity>0x7fffffffL)throw new Exception("Image ADS trop grande pour la mémoire disponible");
        o.memory=new GuestMemory((int)capacity);
        o.memory.copyIn(0,f,base+ro.offset,ro.size);
        if(rwSize>0)o.memory.copyIn(ro.size,f,base+rw.offset,rwSize);
        o.memory.clear((int)(dataBase+rwSize),ziSize);
        o.entryPoint=e.entry-ro.address;
        o.codeSize=ro.size;o.rwFileSize=rwSize;o.ziSize=ziSize;o.dataBase=(int)dataBase;o.heapBase=(int)heapBase;o.heapLimit=(int)heapLimit;o.reservedSize=(int)reserved;
        o.layout="ADS: [ER_RO][ER_RW initial][0x80 paramètres][zone RW/ZI réservée][heap ADS]";
    }
    private static void loadGcc(byte[] f,int base,int len,Elf32 e,int minimum,LoadImage o) throws Exception {
        if(e.segments==null||e.loadCount==0)throw new Exception("ELF GCC : aucun PT_LOAD");
        long capacity=Math.max((long)minimum,(long)e.maxVirtualEnd+128L*1024L); // la mémoire demandée inclut le code
        if(e.maxVirtualEnd<0||capacity>0x7fffffffL)throw new Exception("Segments ELF hors mémoire disponible");
        o.memory=new GuestMemory((int)capacity);
        for(int i=0;i<e.segments.length;i++){
            Elf32.Segment s=e.segments[i]; if(s.type!=1)continue;
            if(s.vaddr<0||s.memorySize<0||(long)s.vaddr+s.memorySize>o.memory.size())throw new Exception("PT_LOAD ne tient pas en mémoire");
            o.memory.copyIn(s.vaddr,f,base+s.offset,s.fileSize);
            o.memory.clear(s.vaddr+s.fileSize,s.memorySize-s.fileSize);
        }
        applyRelocations(f,base,len,e,o.memory);
        o.entryPoint=e.entry;o.codeSize=e.maxVirtualEnd;o.reservedSize=(e.maxVirtualEnd+31)&~31;
        o.layout="GCC: segments PT_LOAD copiés à leur adresse virtuelle, BSS initialisé à zéro";
    }
    private static void applyRelocations(byte[] f,int base,int len,Elf32 e,GuestMemory mem) throws Exception {
        if(e.sections==null)return;
        Elf32.Section dynsym=null;
        for(int i=0;i<e.sections.length;i++)if(e.sections[i].type==11){dynsym=e.sections[i];break;}
        for(int i=0;i<e.sections.length;i++){
            Elf32.Section rel=e.sections[i]; if(rel.type!=9)continue;
            if(rel.entrySize!=0&&rel.entrySize<8)throw new Exception("Entrée SHT_REL invalide");
            int step=rel.entrySize==0?8:rel.entrySize;
            for(int p=0;p+8<=rel.size;p+=step){
                int at=base+rel.offset+p, where=Elf32.u32(f,at), info=Elf32.u32(f,at+4);
                int type=info&255, sym=info>>>8;
                if(where<0||where>mem.size()-4)continue;
                int addend=mem.read32(where), symbol=0;
                if((type==2||type==21||type==22)&&sym!=0&&dynsym!=null&&dynsym.entrySize>=16&&sym<dynsym.size/dynsym.entrySize){
                    int sp=base+dynsym.offset+sym*dynsym.entrySize;
                    int shndx=Elf32.u16(f,sp+14); if(shndx!=0)symbol=Elf32.u32(f,sp+4);
                }
                if(type==23)mem.write32(where,addend); // R_ARM_RELATIVE, base address of guest image is zero
                else if(type==2)mem.write32(where,symbol+addend); // R_ARM_ABS32
                else if(type==21||type==22)mem.write32(where,symbol); // GLOB_DAT / JUMP_SLOT
            }
        }
    }
}
