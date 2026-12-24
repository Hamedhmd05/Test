package oldp;

/**
 * ARM/Thumb architectural state scaffold.
 * CPSR flag helpers are implemented; instruction decoding/execution is not yet.
 */
public final class ArmState {
    public final int[] r = new int[16];
    public int cpsr;
    static final int N=1<<31, Z=1<<30, C=1<<29, V=1<<28, T=1<<5;
    public boolean thumb() { return (cpsr&T)!=0; }
    public boolean conditionPassed(int cond) {
        boolean n=(cpsr&N)!=0, z=(cpsr&Z)!=0, c=(cpsr&C)!=0, v=(cpsr&V)!=0;
        switch(cond&15) {
            case 0: return z; case 1: return !z;
            case 2: return c; case 3: return !c;
            case 4: return n; case 5: return !n;
            case 6: return v; case 7: return !v;
            case 8: return c&&!z; case 9: return !c||z;
            case 10: return n==v; case 11: return n!=v;
            case 12: return !z&&(n==v); case 13: return z||(n!=v);
            case 14: return true; default: return false;
        }
    }
    public void branchExchange(int target) {
        if((target&1)!=0) { cpsr|=T; r[15]=target&~1; }
        else { cpsr&=~T; r[15]=target&~3; }
    }
}
