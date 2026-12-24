package fpmre;

/**
 * ARM/Thumb architectural state.
 * CPSR flag helpers are implemented; instruction decoding/execution is done by ArmInterpreter.
 */
final class ArmState {
    final int[] r = new int[16];
    int cpsr;
    static final int N=1<<31, Z=1<<30, C=1<<29, V=1<<28, T=1<<5;
    /** Table des conditions : index = (N,Z,C,V en bits 7..4) | numéro de condition. */
    static final boolean[] COND = new boolean[256];
    static {
        for (int f = 0; f < 16; f++) {
            boolean n=(f&8)!=0, z=(f&4)!=0, c=(f&2)!=0, v=(f&1)!=0;
            for (int cond = 0; cond < 16; cond++) {
                boolean ok;
                switch (cond) {
                    case 0: ok=z; break;
                    case 1: ok=!z; break;
                    case 2: ok=c; break;
                    case 3: ok=!c; break;
                    case 4: ok=n; break;
                    case 5: ok=!n; break;
                    case 6: ok=v; break;
                    case 7: ok=!v; break;
                    case 8: ok=c&&!z; break;
                    case 9: ok=!c||z; break;
                    case 10: ok=n==v; break;
                    case 11: ok=n!=v; break;
                    case 12: ok=!z&&(n==v); break;
                    case 13: ok=z||(n!=v); break;
                    case 14: ok=true; break;
                    default: ok=false;
                }
                COND[(f << 4) | cond] = ok;
            }
        }
    }
    boolean thumb() { return (cpsr&T)!=0; }
    static boolean condition(int cpsr, int cond) { return COND[((cpsr >>> 24) & 0xf0) | (cond & 15)]; }
    boolean conditionPassed(int cond) { return COND[((cpsr >>> 24) & 0xf0) | (cond & 15)]; }
    void branchExchange(int target) {
        if((target&1)!=0) { cpsr|=T; r[15]=target&~1; }
        else { cpsr&=~T; r[15]=target&~3; }
    }
}
