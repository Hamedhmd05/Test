package oldp;

/** Mémoire invitée en pages de 16 Ko, allouées à la première écriture non nulle. */
public final class GuestMemory {
    private static final int M=0x0fffffff, SHIFT=14, PAGE=1<<SHIFT, O=PAGE-1;
    private static final byte[] ZERO=new byte[PAGE]; // partagée, jamais modifiée
    private final byte[][] pages;
    private final int size;
    private int used;

    public GuestMemory(int size) {
        if(size<=0) throw new IllegalArgumentException("memory size");
        this.size=size;
        pages=new byte[(size+O)>>>SHIFT][];
        for(int i=0;i<pages.length;i++) pages[i]=ZERO;
    }
    public int size() { return size; }
    public int usedKb() { return used*(PAGE/1024); }
    private byte[] grow(int i) { used++; return pages[i]=new byte[PAGE]; }

    // Le masque gère l'alias non caché 0xF0000000|adresse.
    public int read8(int a) { a&=M; return pages[a>>>SHIFT][a&O]&255; }
    public int read16(int a) {
        a&=M; int o=a&O;
        if(o==O) return read8(a)|(read8(a+1)<<8);
        byte[] p=pages[a>>>SHIFT];
        return (p[o]&255)|((p[o+1]&255)<<8);
    }
    public int read32(int a) {
        a&=M; int o=a&O;
        if(o>PAGE-4) return read16(a)|(read16(a+2)<<16);
        byte[] p=pages[a>>>SHIFT];
        return (p[o]&255)|((p[o+1]&255)<<8)|((p[o+2]&255)<<16)|(p[o+3]<<24);
    }
    /** Écrit n fois la valeur 16 bits v à partir de a (même résultat que n appels à write16). */
    public void fill16(int a, int n, int v) {
        final byte lo = (byte) v, hi = (byte) (v >>> 8);
        while (n > 0) {
            a &= M; int pi = a >>> SHIFT, o = a & O;
            if (o == O) { write16(a, v); a += 2; n--; continue; }
            byte[] p = pages[pi];
            int k = Math.min(n, (PAGE - o) >> 1);
            if (p == ZERO) { if (lo == 0 && hi == 0) { a += 2 * k; n -= k; continue; } p = grow(pi); }
            for (int i = 0; i < k; i++, o += 2) { p[o] = lo; p[o + 1] = hi; }
            a += 2 * k; n -= k;
        }
    }
    public int ldr(int a) { int v=read32(a&~3), s=(a&3)*8; return s==0?v:(v>>>s)|(v<<(32-s)); }
    public void write8(int a,int v) {
        a&=M; byte[] p=pages[a>>>SHIFT];
        if(p==ZERO) { if((byte)v==0) return; p=grow(a>>>SHIFT); }
        p[a&O]=(byte)v;
    }
    public void write16(int a,int v) {
        a&=M; int o=a&O;
        if(o==O) { write8(a,v); write8(a+1,v>>>8); return; }
        byte[] p=pages[a>>>SHIFT];
        if(p==ZERO) { if((short)v==0) return; p=grow(a>>>SHIFT); }
        p[o]=(byte)v; p[o+1]=(byte)(v>>>8);
    }
    public void write32(int a,int v) {
        a&=M; int o=a&O;
        if(o>PAGE-4) { write16(a,v); write16(a+2,v>>>16); return; }
        byte[] p=pages[a>>>SHIFT];
        if(p==ZERO) { if(v==0) return; p=grow(a>>>SHIFT); }
        p[o]=(byte)v; p[o+1]=(byte)(v>>>8); p[o+2]=(byte)(v>>>16); p[o+3]=(byte)(v>>>24);
    }
    public void copyIn(int dst,byte[] src,int srcOff,int len) {
        check(dst,len);
        if(srcOff<0 || len<0 || srcOff>src.length-len) throw new IndexOutOfBoundsException();
        while(len>0) {
            int o=dst&O, n=Math.min(len,PAGE-o);
            byte[] p=pages[dst>>>SHIFT];
            if(p==ZERO) p=grow(dst>>>SHIFT);
            System.arraycopy(src,srcOff,p,o,n);
            dst+=n; srcOff+=n; len-=n;
        }
    }
    public void clear(int dst,int len) {
        check(dst,len);
        while(len>0) {
            int o=dst&O, n=Math.min(len,PAGE-o);
            byte[] p=pages[dst>>>SHIFT];
            if(p!=ZERO) for(int i=o;i<o+n;i++) p[i]=0;
            dst+=n; len-=n;
        }
    }
    private void check(int a,int n) {
        if(a<0 || n<0 || a>size-n) throw new IndexOutOfBoundsException("guest memory "+a+"+"+n);
    }
}
