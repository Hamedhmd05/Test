package fpmre;
import java.util.Random;
public class MemDiff {
    static Random rnd;
    static int bad;
    static void bad(String what, String detail) {
        bad++;
        if (bad <= 15) System.out.println("DIFF " + what + " : " + detail);
    }
    static int addr(int size) {
        int k = rnd.nextInt(10);
        int page = rnd.nextInt((size + 16383) / 16384);
        if (k < 4) { int a = page * 16384 + (rnd.nextInt(9) - 4); return a; }        // bord de page
        if (k < 6) { int a = page * 16384 + (rnd.nextInt(3) == 0 ? 0 : (rnd.nextInt(2) == 0 ? 16382 : 16380)) + (rnd.nextInt(9) - 4); return a; }
        return rnd.nextInt(size + 8) - 4;
    }
    static String call(oldp.GuestMemory o, fpmre.GuestMemory n, int op, int a, int b, int c) {
        String eo = "", en = ""; int ro = 0, rn = 0;
        try {
            if (op == 0) ro = o.read8(a);
            else if (op == 1) ro = o.read16(a);
            else if (op == 2) ro = o.read32(a);
            else if (op == 3) ro = o.ldr(a);
            else if (op == 4) { o.write8(a, b); }
            else if (op == 5) { o.write16(a, b); }
            else if (op == 6) { o.write32(a, b); }
            else if (op == 7) { o.fill16(a, b, c); }
            else if (op == 8) { o.clear(a, b); }
            else if (op == 9) { o.copyIn(a, data, b, c); }
        } catch (Throwable e) { eo = e.getClass().getName(); }
        try {
            if (op == 0) rn = n.read8(a);
            else if (op == 1) rn = n.read16(a);
            else if (op == 2) rn = n.read32(a);
            else if (op == 3) rn = n.ldr(a);
            else if (op == 4) { n.write8(a, b); }
            else if (op == 5) { n.write16(a, b); }
            else if (op == 6) { n.write32(a, b); }
            else if (op == 7) { n.fill16(a, b, c); }
            else if (op == 8) { n.clear(a, b); }
            else if (op == 9) { n.copyIn(a, data, b, c); }
        } catch (Throwable e) { en = e.getClass().getName(); }
        if (ro != rn || !eo.equals(en)) bad("op=" + op + " a=" + a + " b=" + b + " c=" + c, "old=" + ro + "/" + eo + " new=" + rn + "/" + en);
        if (o.usedKb() != n.usedKb()) bad("usedKb op=" + op + " a=" + a, "old=" + o.usedKb() + " new=" + n.usedKb());
        return eo + en;
    }
    static byte[] data;
    public static void main(String[] x) throws Exception {
        long trials = Long.parseLong(x[0]);
        rnd = new Random(Long.parseLong(x[1]));
        data = new byte[300];
        for (int i = 0; i < data.length; i++) data[i] = (byte) rnd.nextInt();
        int[] sizes = {16384, 32768, 49152, 65536, 50000};
        for (long t = 0; t < trials && bad < 15; t++) {
            int size = sizes[rnd.nextInt(sizes.length)];
            oldp.GuestMemory o = new oldp.GuestMemory(size);
            fpmre.GuestMemory n = new fpmre.GuestMemory(size);
            int ops = 1 + rnd.nextInt(60);
            for (int i = 0; i < ops && bad < 15; i++) {
                int op = rnd.nextInt(10);
                int a = addr(size);
                int b, c = 0;
                if (op == 0 || op == 1 || op == 2 || op == 3) { call(o, n, op, a, 0, 0); continue; }
                if (op == 4) {
                    int v = rnd.nextInt(4) == 0 ? 0 : rnd.nextInt();
                    if (rnd.nextInt(5) == 0) v &= 0xff;
                    call(o, n, op, a, v, 0);
                } else if (op == 5) {
                    int v = rnd.nextInt(4) == 0 ? 0 : rnd.nextInt();
                    if (rnd.nextInt(3) == 0) v &= 0xffff;
                    call(o, n, op, a, v, 0);
                } else if (op == 6) {
                    int v = rnd.nextInt(4) == 0 ? 0 : rnd.nextInt();
                    call(o, n, op, a, v, 0);
                } else if (op == 7) {
                    b = rnd.nextInt(12) == 0 ? 0 : 1 + rnd.nextInt(40);
                    c = rnd.nextInt(3) == 0 ? 0 : rnd.nextInt();
                    call(o, n, op, a, b, c);
                    for (int k = 0; k < b; k++) call(o, n, 1, a + 2 * k, 0, 0);
                } else if (op == 8) {
                    b = rnd.nextInt(12) == 0 ? 0 : 1 + rnd.nextInt(60);
                    call(o, n, op, a, b, 0);
                } else {
                    b = rnd.nextInt(data.length);
                    c = rnd.nextInt(12) == 0 ? 0 : 1 + rnd.nextInt(Math.min(120, data.length - b));
                    call(o, n, op, a, b, c);
                }
                // contrôle local autour de l'adresse modifiée
                for (int k = -6; k <= 8; k++) {
                    call(o, n, 0, a + k, 0, 0);
                    call(o, n, 2, a + k, 0, 0);
                    call(o, n, 1, a + k, 0, 0);
                }
            }
            if (bad < 15) {
                // comparaison complète de la mémoire
                for (int a = 0; a < size; a++) {
                    int vo = o.read8(a), vn = n.read8(a);
                    if (vo != vn) { bad("memoire a=" + a, "old=" + vo + " new=" + vn + " (size=" + size + ")"); break; }
                }
                if (o.usedKb() != n.usedKb()) bad("usedKb final", "old=" + o.usedKb() + " new=" + n.usedKb());
            }
        }
        System.out.println("mem trials=" + trials + " diffs=" + bad);
    }
}
