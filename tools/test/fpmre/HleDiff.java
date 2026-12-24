package fpmre;

import java.util.Random;

/** Compare le Hle actuel (blit16 par mots) a l'ancien Hle (boucle pixel par pixel). */
public class HleDiff {
    static Random rnd;
    static int bad, okBlit, fbBlit, okRect;
    static byte[] img;

    static void fail(String s) { bad++; if (bad <= 10) System.out.println("DIFF " + s); }

    public static void main(String[] a) throws Exception {
        long trials = Long.parseLong(a[0]);
        rnd = new Random(Long.parseLong(a[1]));
        int size = 128 * 1024;
        for (long t = 0; t < trials && bad < 10; t++) {
            oldp.GuestMemory mo = new oldp.GuestMemory(size);
            fpmre.GuestMemory mn = new fpmre.GuestMemory(size);
            // pixels source en page 1 (0x4000), avec des pixels transparents
            byte[] src = new byte[16384];
            for (int i = 0; i < 16384; i += 2) {
                int v = rnd.nextInt(6) == 0 ? 0xf81f : rnd.nextInt(65536);
                src[i] = (byte) v; src[i + 1] = (byte) (v >>> 8);
            }
            mo.copyIn(0x4000, src, 0, 16384);
            mn.copyIn(0x4000, src, 0, 16384);
            // une fois sur deux, la destination contient deja des pixels (pages allouees)
            if (rnd.nextInt(2) == 0) {
                int base = 0x8000 + 16384 * rnd.nextInt(2);
                byte[] pre = new byte[16384];
                for (int i = 0; i < 16384; i += 2) {
                    int v = rnd.nextInt(7) == 0 ? 0xf81f : rnd.nextInt(65536);
                    pre[i] = (byte) v; pre[i + 1] = (byte) (v >>> 8);
                }
                mo.copyIn(base, pre, 0, 16384);
                mn.copyIn(base, pre, 0, 16384);
            }
            int s = 0x2000, sp = 0x3000;
            int sw = 20 + rnd.nextInt(70);
            int sh = 8 + rnd.nextInt(60);
            if (sw * sh > 8000) sh = 8000 / sw;
            int dst = rnd.nextInt(4) == 0 ? 0xff00 + 2 * rnd.nextInt(4) : 0x8000 + 2 * rnd.nextInt(4);
            if (rnd.nextInt(10) == 0) dst = 0x4000 + 2 * rnd.nextInt(4); // recouvre la source
            int w = 1 + rnd.nextInt(40), h = 1 + rnd.nextInt(20);
            int w2 = w;
            int sx = rnd.nextInt(40) - 10, sy = rnd.nextInt(30) - 10;
            int cx1 = rnd.nextInt(sw + 20) - 10, cy1 = rnd.nextInt(sh + 20) - 10;
            int cw = rnd.nextInt(sw + 20) - 5, ch = rnd.nextInt(sh + 20) - 5;
            int a5 = rnd.nextInt(40) - 10, a6 = rnd.nextInt(30) - 10;
            int off = rnd.nextInt(30);
            // cas invalides ou hors domaine sur
            int kind = rnd.nextInt(30);
            if (kind == 1) s = 0;
            else if (kind == 2) { dst = 0; }
            else if (kind == 3) w = 0;
            else if (kind == 4) h = -3;
            else if (kind == 5) w2 = w + 1;
            else if (kind == 6) a5 = 0x4000000;
            else if (kind == 7) off = -0x4000000;
            put(mo, mn, s, dst); put(mo, mn, s + 16, cx1); put(mo, mn, s + 20, cy1);
            put(mo, mn, s + 24, cw); put(mo, mn, s + 28, ch); put(mo, mn, s + 32, sx);
            put(mo, mn, s + 36, sy); put(mo, mn, s + 40, sw); put(mo, mn, s + 44, sh);
            put(mo, mn, sp, a5); put(mo, mn, sp + 4, a6); put(mo, mn, sp + 8, w2); put(mo, mn, sp + 12, h);
            int[] r = new int[16];
            for (int i = 0; i < 16; i++) r[i] = rnd.nextInt();
            r[0] = s; r[1] = 0x4000 + 2 * rnd.nextInt(8); r[2] = off; r[3] = w; r[13] = sp;
            r[14] = rnd.nextInt(3) == 0 ? 0x1001 : 0x1000; // retour ARM pair ou Thumb impair
            int cpsr = rnd.nextInt() & 0xf000001f;
            oldp.ArmInterpreter oc = new oldp.ArmInterpreter(mo, 0);
            fpmre.ArmInterpreter nc = new fpmre.ArmInterpreter(mn, 0);
            for (int i = 0; i < 16; i++) { oc.state.r[i] = r[i]; nc.state.r[i] = r[i]; }
            oc.state.cpsr = cpsr; nc.state.cpsr = cpsr;
            boolean ro = false, rn = false;
            String eo = "", en = "";
            if (rnd.nextInt(5) == 0) {
                int[] q = new int[4];
                for (int i = 0; i < 4; i++) { q[i] = rnd.nextInt(400) - 100; oc.state.r[i] = q[i]; nc.state.r[i] = q[i]; }
                oldhle.Hle.rect(oc); fpmre.Hle.rect(nc);
                okRect++;
                ro = rn = true;
            } else {
                try { ro = oldhle.Hle.blit(oc); } catch (Throwable e) { eo = e.getClass().getName(); }
                try { rn = fpmre.Hle.blit(nc); } catch (Throwable e) { en = e.getClass().getName(); }
                if (ro) okBlit++; else fbBlit++;
            }
            if (!eo.equals(en)) fail("t=" + t + " exception old=" + eo + " new=" + en);
            if (ro != rn) fail("t=" + t + " retour old=" + ro + " new=" + rn);
            for (int i = 0; i < 16; i++) if (oc.state.r[i] != nc.state.r[i]) { fail("t=" + t + " r" + i + " old=" + Integer.toHexString(oc.state.r[i]) + " new=" + Integer.toHexString(nc.state.r[i])); break; }
            if (oc.state.cpsr != nc.state.cpsr) fail("t=" + t + " cpsr old=" + Integer.toHexString(oc.state.cpsr) + " new=" + Integer.toHexString(nc.state.cpsr));
            if (mo.usedKb() != mn.usedKb()) fail("t=" + t + " usedKb old=" + mo.usedKb() + " new=" + mn.usedKb());
            if (ro && (s != 0)) {
                // compare les pages de destination (et la source si ecrasee)
                int lo = Math.min(dst, 0x4000), hi = dst + 2 * sw * sh + 16;
                lo &= ~3; hi &= ~3;
                if (lo < 0) lo = 0; if (hi > size) hi = size;
                if (rnd.nextInt(15) == 0) { lo = 0x4000; hi = size; } // de temps en temps, toute la zone utile
                for (int p = lo; p < hi; p += 4) {
                    if (mo.read32(p) != mn.read32(p)) { fail("t=" + t + " memoire a=0x" + Integer.toHexString(p) + " old=" + Integer.toHexString(mo.read32(p)) + " new=" + Integer.toHexString(mn.read32(p))); break; }
                }
            }
        }
        System.out.println("hle trials=" + trials + " blit_ok=" + okBlit + " blit_repli=" + fbBlit + " rect=" + okRect + " diffs=" + bad);
    }
    static void put(oldp.GuestMemory mo, fpmre.GuestMemory mn, int a, int v) { mo.write32(a, v); mn.write32(a, v); }
}
