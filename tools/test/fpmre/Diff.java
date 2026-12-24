package fpmre;
import java.util.Random;
public class Diff {
    static Random rnd;
    static int randIns(boolean thumb) {
        if (thumb) {
            int k = rnd.nextInt(10);
            switch (k) {
                case 0: return 0x1800 | rnd.nextInt(0x800);          // add/sub reg/imm3
                case 1: return 0x2000 | rnd.nextInt(0x2000);         // mov/cmp/add/sub imm8
                case 2: return 0x4000 | rnd.nextInt(0x400);          // ALU
                case 3: return 0x4400 | rnd.nextInt(0x400);          // high reg / bx
                case 4: return 0x4800 | rnd.nextInt(0x800);          // ldr literal
                case 5: return 0x5000 | rnd.nextInt(0x1000);         // reg transfer
                case 6: return 0x6000 | rnd.nextInt(0x2000);         // imm transfer
                case 7: return (rnd.nextInt(2)==0?0x8000:0x9000) | rnd.nextInt(0x800);
                case 8: return 0xb400 | (rnd.nextInt(0x400));        // push/pop-ish
                default: return rnd.nextInt(0x10000);                 // all
            }
        }
        int k = rnd.nextInt(14);
        int cond = rnd.nextInt(16);
        switch (k) {
            case 0: case 1: case 2: case 3: return rnd.nextInt();     // data processing / random
            case 4: case 5: return (cond << 28) | 0x04000000 | rnd.nextInt(0x02000000); // single transfer
            case 6: return (cond << 28) | 0x08000000 | rnd.nextInt(0x04000000);         // block
            case 7: return (cond << 28) | 0x0a000000 | rnd.nextInt(0x03000000);         // branch
            case 8: return (cond << 28) | 0x00000090 | rnd.nextInt(0x0fc00000) | (rnd.nextInt(2) << 21); // mul
            case 9: return (cond << 28) | 0x00000090 | rnd.nextInt(0x0e000000);         // extra transfer
            case 10: return (cond << 28) | 0x01000000 | rnd.nextInt(0x00400000);        // special (bx/blx/clz/msr)
            case 11: return (cond << 28) | (0x0f000000) | rnd.nextInt(0x01000000);      // swi
            default: return rnd.nextInt();
        }
    }
    public static void main(String[] a) throws Exception {
        long trials = Long.parseLong(a[0]);
        rnd = new Random(Long.parseLong(a[1]));
        int size = 64 * 1024;
        int bad = 0;
        for (long t = 0; t < trials && bad < 10; t++) {
            oldp.GuestMemory mo = new oldp.GuestMemory(size);
            fpmre.GuestMemory mn = new fpmre.GuestMemory(size);
            boolean thumb = rnd.nextInt(3) == 0;
            int pc = (rnd.nextInt(size - 4096) & ~3) + 1024;
            if (thumb) pc |= 1;
            int code = pc & ~1;
            int ins = randIns(thumb);
            // random memory content
            for (int i = 0; i < 24; i++) {
                int addr = rnd.nextInt(size - 4);
                int v = rnd.nextInt();
                int w = rnd.nextInt(3);
                if (w == 0) { mo.write8(addr, v); mn.write8(addr, v); }
                else if (w == 1) { mo.write16(addr, v); mn.write16(addr, v); }
                else { mo.write32(addr, v); mn.write32(addr, v); }
            }
            if (thumb) { mo.write16(code, ins); mn.write16(code, ins); }
            else { mo.write32(code, ins); mn.write32(code, ins); }
            oldp.ArmInterpreter co = new oldp.ArmInterpreter(mo, pc);
            fpmre.ArmInterpreter cn = new fpmre.ArmInterpreter(mn, pc);
            co.halted = false; cn.halted = false;
            int cpsr = rnd.nextInt() & 0xf000001f;
            if (thumb) cpsr |= 0x20; else cpsr &= ~0x20;
            // entry branchExchange may clear T; force exact state after construction
            for (int i = 0; i < 16; i++) { int v = rnd.nextInt(); co.state.r[i] = v; cn.state.r[i] = v; }
            co.state.cpsr = cpsr; cn.state.cpsr = cpsr;
            co.state.r[15] = code; cn.state.r[15] = code; int[] initR = (int[]) co.state.r.clone();
            String eo = "", en = "";
            try { co.run(1); } catch (Throwable e) { eo = e.getClass().getName(); }
            try { cn.run(1); } catch (Throwable e) { en = e.getClass().getName(); }
            boolean diff = !eo.equals(en) || co.halted != cn.halted || !co.stopReason.equals(cn.stopReason) || co.state.cpsr != cn.state.cpsr;
            for (int i = 0; i < 16 && !diff; i++) if (co.state.r[i] != cn.state.r[i]) diff = true;
            for (int i = 0; i < 64 && !diff; i++) {
                int addr = rnd.nextInt(size - 4);
                if (mo.read32(addr) != mn.read32(addr) || mo.read16(addr) != mn.read16(addr) || mo.read8(addr) != mn.read8(addr)) diff = true;
            }
            if (mo.usedKb() != mn.usedKb()) diff = true;
            if (diff) {
                bad++;
                System.out.println("INIT r=" + java.util.Arrays.toString(initR));
                System.out.println("DIFF t=" + t + " thumb=" + thumb + " pc=0x" + Integer.toHexString(pc) + " ins=0x" + Integer.toHexString(ins) + " cpsr=0x" + Integer.toHexString(cpsr));
                System.out.println("  old: err=" + eo + " halt=" + co.halted + " stop=" + co.stopReason + " cpsr=0x" + Integer.toHexString(co.state.cpsr) + " r=" + java.util.Arrays.toString(co.state.r));
                System.out.println("  new: err=" + en + " halt=" + cn.halted + " stop=" + cn.stopReason + " cpsr=0x" + Integer.toHexString(cn.state.cpsr) + " r=" + java.util.Arrays.toString(cn.state.r));
                System.out.println("  usedKb old=" + mo.usedKb() + " new=" + mn.usedKb());
            }
        }
        System.out.println("trials=" + trials + " diffs=" + bad);
    }
}
