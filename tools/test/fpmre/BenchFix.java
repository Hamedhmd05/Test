package fpmre;
public class BenchFix {
    static long runArm(boolean useNew, int limit) throws Exception {
        int[] code = {
            0xe2800001, // add r0,r0,#1
            0xe2001fff, // and r1,r0,#0x3ffc? (imm 0xfff rotated) use mask 0x0fff
            0xe7932001, // ldr r2,[r3,r1]
            0xe0922004, // adds r2,r2,r4
            0xe7832001, // str r2,[r3,r1]
            0xe2555001, // subs r5,r5,#1
            0xe3550000, // cmp r5,#0
            0x1afffff7  // bne back
        };
        int size = 256 * 1024;
        GuestMemory m = new GuestMemory(size);
        oldp.GuestMemory mo = useNew ? null : new oldp.GuestMemory(size);
        int base = 0x1000;
        for (int i = 0; i < code.length; i++) {
            if (useNew) m.write32(base + 4 * i, code[i]); else mo.write32(base + 4 * i, code[i]);
        }
        if (useNew) {
            ArmInterpreter c = new ArmInterpreter(m, base);
            c.state.r[3] = 0x10000; c.state.r[5] = 0x7fffffff;
            long t = System.nanoTime(); c.run(limit); return System.nanoTime() - t;
        } else {
            oldp.ArmInterpreter c = new oldp.ArmInterpreter(mo, base);
            c.state.r[3] = 0x10000; c.state.r[5] = 0x7fffffff;
            long t = System.nanoTime(); c.run(limit); return System.nanoTime() - t;
        }
    }
    static long runThumb(boolean useNew, int limit) throws Exception {
        int[] code = {
            0x3001, // adds r0,#1
            0x3901, // subs r1,#1
            0x00c2, // lsl r2,r0,#3
            0x1883, // adds r3,r0,r2
            0x405a, // eors r2,r3
            0x1a9b, // subs r3,r3,r2
            0xe7f8  // b back
        };
        int size = 64 * 1024;
        GuestMemory m = new GuestMemory(size);
        oldp.GuestMemory mo = useNew ? null : new oldp.GuestMemory(size);
        int base = 0x1000;
        for (int i = 0; i < code.length; i++) {
            if (useNew) m.write16(base + 2 * i, code[i]); else mo.write16(base + 2 * i, code[i]);
        }
        if (useNew) {
            ArmInterpreter c = new ArmInterpreter(m, base | 1);
            c.state.r[5] = 0x7fffffff;
            long t = System.nanoTime(); c.run(limit); return System.nanoTime() - t;
        } else {
            oldp.ArmInterpreter c = new oldp.ArmInterpreter(mo, base | 1);
            c.state.r[5] = 0x7fffffff;
            long t = System.nanoTime(); c.run(limit); return System.nanoTime() - t;
        }
    }
    public static void main(String[] a) throws Exception {
        int limit = a.length > 0 ? Integer.parseInt(a[0]) : 20000000;
        int rounds = a.length > 1 ? Integer.parseInt(a[1]) : 1;
        for (int round = 0; round < rounds; round++) {
            long to = runArm(false, limit), tn = runArm(true, limit);
            System.out.println("ARM   old=" + (to / 1000000) + "ms new=" + (tn / 1000000) + "ms  (" + String.format("%.0f", 100.0 * (to - tn) / to) + "% de moins)");
            to = runThumb(false, limit); tn = runThumb(true, limit);
            System.out.println("Thumb old=" + (to / 1000000) + "ms new=" + (tn / 1000000) + "ms  (" + String.format("%.0f", 100.0 * (to - tn) / to) + "% de moins)");
        }
    }
}
