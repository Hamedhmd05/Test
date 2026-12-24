package fpmre;
import java.util.Random;
public class Helpers {
    public static void main(String[] a) throws Exception {
        Random rnd = new Random(42);
        oldp.GuestMemory mo = new oldp.GuestMemory(16384); fpmre.GuestMemory mn = new fpmre.GuestMemory(16384);
        oldp.ArmInterpreter co = new oldp.ArmInterpreter(mo, 0); fpmre.ArmInterpreter cn = new fpmre.ArmInterpreter(mn, 0);
        int bad = 0;
        for (int i = 0; i < 2000000; i++) {
            int x = rnd.nextInt(), y = rnd.nextInt(), cpsr = rnd.nextInt();
            int v = rnd.nextInt(3);
            if (i % 3 == 0) { x = rnd.nextInt(16) - 8; }
            int ro = 0, rn = 0, po, pn;
            co.state.cpsr = cpsr; cn.state.cpsr = cpsr;
            if (v == 0) { ro = co.add(x, y); rn = cn.add(x, y); }
            else if (v == 1) { ro = co.sub(x, y); rn = cn.sub(x, y); }
            else { ro = co.logic(x); rn = cn.logic(x); }
            if (ro != rn || co.state.cpsr != cn.state.cpsr) {
                bad++;
                if (bad < 6) System.out.println("DIFF op=" + v + " x=" + Integer.toHexString(x) + " y=" + Integer.toHexString(y) + " cpsr=" + Integer.toHexString(cpsr) + " old=" + Integer.toHexString(co.state.cpsr) + " new=" + Integer.toHexString(cn.state.cpsr));
            }
        }
        System.out.println("helper diffs=" + bad);
    }
}
