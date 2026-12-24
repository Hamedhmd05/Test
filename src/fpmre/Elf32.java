package fpmre;

/** ELF32 little-endian reader. All offsets are relative to the ELF start. */
final class Elf32 {
    int type, machine, entry, phoff, shoff, flags, phnum, shnum, phentsize, shentsize;
    int loadCount, executableLoadCount, maxVirtualEnd;
    String summary = "ELF non reconnu";
    Segment[] segments;
    Section[] sections;

    static final class Segment {
        int type, offset, vaddr, paddr, fileSize, memorySize, flags, align;
    }
    static final class Section {
        int nameOffset, type, flags, address, offset, size, link, info, align, entrySize;
        String name;
    }

    static Elf32 parse(byte[] b, int off, int len) throws Exception {
        if (off < 0 || len < 52 || off > b.length - len) throw new Exception("ELF tronqué");
        if (b[off] != 0x7f || b[off+1] != 'E' || b[off+2] != 'L' || b[off+3] != 'F') throw new Exception("Signature ELF absente");
        if ((b[off+4]&255) != 1 || (b[off+5]&255) != 1) throw new Exception("ELF attendu : 32 bits little-endian");
        Elf32 e = new Elf32();
        e.type=u16(b,off+16); e.machine=u16(b,off+18); e.entry=u32(b,off+24);
        e.phoff=u32(b,off+28); e.shoff=u32(b,off+32); e.flags=u32(b,off+36);
        e.phentsize=u16(b,off+42); e.phnum=u16(b,off+44); e.shentsize=u16(b,off+46); e.shnum=u16(b,off+48);
        if (e.machine != 40 && e.machine != 0) throw new Exception("ELF non ARM (e_machine="+e.machine+")");
        if (e.phnum > 0) {
            if (e.phentsize < 32 || !range(e.phoff,(long)e.phentsize*e.phnum,len)) throw new Exception("Table des segments ELF invalide");
            e.segments = new Segment[e.phnum];
            for(int i=0;i<e.phnum;i++) {
                int p=off+e.phoff+i*e.phentsize; Segment s=new Segment();
                s.type=u32(b,p); s.offset=u32(b,p+4); s.vaddr=u32(b,p+8); s.paddr=u32(b,p+12);
                s.fileSize=u32(b,p+16); s.memorySize=u32(b,p+20); s.flags=u32(b,p+24); s.align=u32(b,p+28); e.segments[i]=s;
                if(s.type!=1) continue;
                if(s.fileSize<0 || s.memorySize<0 || s.fileSize>s.memorySize || !range(s.offset,s.fileSize,len)) throw new Exception("Segment PT_LOAD invalide");
                long end=(s.vaddr&0xffffffffL)+(s.memorySize&0xffffffffL);
                if(end>0x7fffffffL) throw new Exception("Espace virtuel ELF trop grand pour Java ME");
                e.loadCount++; if((s.flags&1)!=0)e.executableLoadCount++;
                if(end>e.maxVirtualEnd)e.maxVirtualEnd=(int)end;
            }
        }
        if(e.shnum>0) {
            if(e.shentsize<40 || !range(e.shoff,(long)e.shentsize*e.shnum,len)) throw new Exception("Table des sections ELF invalide");
            e.sections=new Section[e.shnum];
            for(int i=0;i<e.shnum;i++) {
                int p=off+e.shoff+i*e.shentsize; Section s=new Section();
                s.nameOffset=u32(b,p); s.type=u32(b,p+4); s.flags=u32(b,p+8); s.address=u32(b,p+12);
                s.offset=u32(b,p+16); s.size=u32(b,p+20); s.link=u32(b,p+24); s.info=u32(b,p+28); s.align=u32(b,p+32); s.entrySize=u32(b,p+36);
                if(s.type!=8 && !range(s.offset,s.size,len)) throw new Exception("Section ELF hors fichier");
                e.sections[i]=s;
            }
            int strIndex=u16(b,off+50);
            if(strIndex<e.shnum && e.sections[strIndex].type==3) {
                Section st=e.sections[strIndex];
                for(int i=0;i<e.shnum;i++) {
                    Section s=e.sections[i];
                    if(s.nameOffset>=0 && s.nameOffset<st.size) s.name=stringAt(b,off+st.offset+s.nameOffset,off+st.offset+st.size);
                }
            }
        }
        e.summary="ELF32 ARM, "+e.loadCount+" segment(s) PT_LOAD, "+e.executableLoadCount+" exécutable(s), "+e.shnum+" section(s)";
        return e;
    }
    Section findSection(String n) { if(sections!=null) for(int i=0;i<sections.length;i++) if(n.equals(sections[i].name))return sections[i]; return null; }
    private static String stringAt(byte[] b,int p,int end) { StringBuffer s=new StringBuffer(); while(p<end && b[p]!=0){int c=b[p++]&255;if(c>=32&&c<127)s.append((char)c);}return s.toString(); }
    static int u16(byte[] b,int p) { return (b[p]&255)|((b[p+1]&255)<<8); }
    static int u32(byte[] b,int p) { return (b[p]&255)|((b[p+1]&255)<<8)|((b[p+2]&255)<<16)|((b[p+3]&255)<<24); }
    static boolean range(int p,long n,int len) { return p>=0 && n>=0 && (long)p+n<=len; }
}
