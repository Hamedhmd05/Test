package fpmre;

/**
 * Mémoire invitée en pages de 16 Ko (4096 mots de 32 bits), allouées à la première écriture non nulle.
 * Les pages sont des int[] : un accès 32 bits aligné (read32, ldr, write32) tient en une seule lecture
 * ou écriture de tableau, et les accès 8/16 bits extraient les octets du mot.
 */
final class GuestMemory {
    private static final int M=0x0fffffff, SHIFT=14, PAGE=1<<SHIFT, O=PAGE-1;
    private static final int WSHIFT=12, WO=(1<<WSHIFT)-1, WORDS=PAGE>>2; // 4096 mots par page
    private static final int[] ZERO=new int[WORDS]; // partagée, jamais modifiée
    private final int[][] pages;
    private final int size;
    private int used;

    GuestMemory(int size) {
        if(size<=0) throw new IllegalArgumentException("memory size");
        this.size=size;
        pages=new int[(size+O)>>>SHIFT][];
        for(int i=0;i<pages.length;i++) pages[i]=ZERO;
    }
    int size() { return size; }
    int usedKb() { return used*(PAGE/1024); }
    private int[] grow(int i) { used++; return pages[i]=new int[WORDS]; }

    // Le masque gère l'alias non caché 0xF0000000|adresse.
    // Les mots sont en petit-boutisme : l'octet d'adresse a est (mot >>> ((a&3)*8)) & 255.
    int read8(int a) {
        a&=M; int w=a>>>2;
        return (pages[w>>>WSHIFT][w&WO]>>>((a&3)<<3))&255;
    }
    int read16(int a) {
        a&=M; int w=a>>>2;
        int v=pages[w>>>WSHIFT][w&WO];
        int s=a&3;
        if(s==0) return v&0xffff;
        if(s==2) return v>>>16;
        if(s==1) return (v>>>8)&0xffff;
        w++;
        return (v>>>24)|((pages[w>>>WSHIFT][w&WO]&255)<<8);
    }
    int read32(int a) {
        a&=M; int w=a>>>2;
        int v=pages[w>>>WSHIFT][w&WO];
        int s=(a&3)<<3;
        if(s==0) return v;
        w++;
        return (v>>>s)|(pages[w>>>WSHIFT][w&WO]<<(32-s));
    }
    /** Écrit n fois la valeur 16 bits v à partir de a (même résultat que n appels à write16). */
    void fill16(int a, int n, int v) {
        if (n <= 0) return;
        v &= 0xffff;
        a &= M;
        if ((a & 1) != 0) { while (n-- > 0) { write16(a, v); a += 2; } return; } // adresse impaire : reste impaire, cas rare
        if ((a & 2) != 0) { write16(a, v); a += 2; n--; if (n <= 0) return; }    // moitié haute : on atteint un mot aligné
        while (n >= 2) {
            a &= M; int w=a>>>2, idx=w>>>WSHIFT, wi=w&WO;
            int[] p=pages[idx];
            if (p == ZERO) { if (v == 0) { a += 4; n -= 2; continue; } p = grow(idx); }
            int k = Math.min(n >> 1, WORDS - wi);
            int two = v | (v << 16);
            for (int i = 0; i < k; i++) p[wi + i] = two;
            a += k << 2; n -= k << 1;
        }
        if (n > 0) write16(a, v);
    }
    /**
     * Copie n valeurs 16 bits de src vers dst, sauf celles égales à key.
     * Même résultat que n fois { int p = read16(src); if (p != key) write16(dst, p); src += 2; dst += 2; }.
     * Quand src et dst sont alignés sur 4 octets, traite deux pixels par mot.
     */
    void blit16(int dst,int src,int n,int key) {
        if(n<=0) return;
        if(((src|dst)&3)==0) {
            while(n>=2) {
                src&=M; dst&=M;
                int swi=src>>>2, sw=pages[swi>>>WSHIFT][swi&WO];
                int lo=sw&0xffff, hi=sw>>>16;
                if(lo!=key || hi!=key) {
                    int dwi=dst>>>2, dpi=dwi>>>WSHIFT, di=dwi&WO;
                    int[] dp=pages[dpi];
                    if(dp==ZERO) {
                        int nw=0;
                        if(lo!=key) nw=lo;
                        if(hi!=key) nw|=hi<<16;
                        if(nw!=0) grow(dpi)[di]=nw; // le reste du mot est deja a zero
                    } else {
                        int dw=dp[di];
                        if(lo!=key) dw=(dw&0xffff0000)|lo;
                        if(hi!=key) dw=(dw&0xffff)|(hi<<16);
                        dp[di]=dw;
                    }
                }
                src+=4; dst+=4; n-=2;
            }
            if(n>0) { int p=read16(src); if(p!=key) write16(dst,p); }
            return;
        }
        while(n-->0) {
            int p=read16(src);
            if(p!=key) write16(dst,p);
            src+=2; dst+=2;
        }
    }
    int ldr(int a) {
        int w=(a&~3&M)>>>2;
        int v=pages[w>>>WSHIFT][w&WO];
        int s=(a&3)<<3;
        return s==0?v:(v>>>s)|(v<<(32-s));
    }
    void write8(int a,int v) {
        a&=M; int w=a>>>2, idx=w>>>WSHIFT, wi=w&WO;
        int[] p=pages[idx];
        int sh=(a&3)<<3;
        if(p==ZERO) {
            v&=0xff;
            if(v==0) return;
            grow(idx)[wi]=v<<sh; // le reste du mot est déjà à zéro
            return;
        }
        p[wi]=(p[wi]&~(0xff<<sh))|((v&0xff)<<sh);
    }
    void write16(int a,int v) {
        a&=M;
        if((a&1)!=0) { write8(a,v); write8(a+1,v>>>8); return; } // adresse impaire
        int w=a>>>2, idx=w>>>WSHIFT, wi=w&WO;
        int[] p=pages[idx];
        int sh=(a&2)<<3; // 0 ou 16
        int val=(v&0xffff)<<sh;
        if(p==ZERO) {
            if(val==0) return;
            grow(idx)[wi]=val;
            return;
        }
        p[wi]=(p[wi]&~(0xffff<<sh))|val;
    }
    void write32(int a,int v) {
        a&=M;
        if((a&3)!=0) { write16(a,v); write16(a+2,v>>>16); return; }
        int w=a>>>2, idx=w>>>WSHIFT, wi=w&WO;
        int[] p=pages[idx];
        if(p==ZERO) { if(v==0) return; p=grow(idx); }
        p[wi]=v;
    }
    void copyIn(int dst,byte[] src,int srcOff,int len) {
        check(dst,len);
        if(srcOff<0 || len<0 || srcOff>src.length-len) throw new IndexOutOfBoundsException();
        while(len>0) {
            int o=dst&O, n=Math.min(len,PAGE-o);
            int idx=dst>>>SHIFT;
            int[] p=pages[idx];
            if(p==ZERO) p=grow(idx);
            for(int i=0;i<n;) {
                int b=o+i, wi=b>>>2, sh=(b&3)<<3;
                int take=Math.min(4-(b&3),n-i);
                int val=0;
                for(int k=0;k<take;k++) val|=(src[srcOff+i+k]&255)<<(sh+(k<<3));
                int mask=take==4?-1:((1<<(take<<3))-1)<<sh;
                p[wi]=(p[wi]&~mask)|val;
                i+=take;
            }
            dst+=n; srcOff+=n; len-=n;
        }
    }
    void clear(int dst,int len) {
        check(dst,len);
        while(len>0) {
            int o=dst&O, n=Math.min(len,PAGE-o);
            int[] p=pages[dst>>>SHIFT];
            if(p!=ZERO) {
                for(int i=o;i<o+n;) {
                    int wi=i>>>2, sh=(i&3)<<3, take=Math.min(4-(i&3),o+n-i);
                    int mask=take==4?-1:((1<<(take<<3))-1)<<sh;
                    p[wi]&=~mask;
                    i+=take;
                }
            }
            dst+=n; len-=n;
        }
    }
    private void check(int a,int n) {
        if(a<0 || n<0 || a>size-n) throw new IndexOutOfBoundsException("guest memory "+a+"+"+n);
    }
}
