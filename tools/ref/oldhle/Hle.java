package oldhle;

import oldp.ArmInterpreter;
import oldp.GuestMemory;

/**
 * Remplacements directs (Java) de deux fonctions du moteur de rendu du jeu.
 * Elles représentent environ 60 % du temps d'exécution quand elles sont émulées.
 *   0x3f870 : point dans un rectangle
 *   0x3f894 : copie d'un tableau de pixels 16 bits avec découpage et couleur transparente
 */
public final class Hle {
    public static final int RECT = 0x3f870, BLIT = 0x3f894, KEY = 0xf81f, LIM = 1 << 26;
    public static boolean enabled = true;
    // Mode test : compare chaque appel au code émulé d'origine.
    public static boolean verify;
    public static int checks, mismatches, fallbacks;
    private static short[] shadow;

    /** Retour de fonction ARM : saute vers lr. */
    private static void ret(ArmInterpreter c) { c.state.branchExchange(c.state.r[14]); }

    /** int inRect(x, y, x1, y1, [sp]=x2, [sp+4]=y2) ; l'original laisse x2 dans r12 et y2 dans lr. */
    public static void rect(ArmInterpreter c) {
        final int[] r = c.state.r;
        final GuestMemory m = c.memory;
        int ret = r[14];
        int x2 = m.ldr(r[13]), y2 = m.ldr(r[13] + 4);
        int x = r[0], y = r[1], x1 = r[2], y1 = r[3];
        r[0] = (x1 <= x && x <= x2 && y1 <= y && y <= y2) ? 1 : 0;
        r[12] = x2; r[14] = y2;
        c.state.branchExchange(ret);
    }

    /** Appelé par la boucle : exécute le remplacement, ou le compare à l'émulation si verify est actif. */
    public static boolean call(ArmInterpreter c, int pc) {
        if (!verify) {
            if (pc == RECT) { rect(c); return true; }
            return blit(c);
        }
        return check(c, pc);
    }

    private static boolean check(ArmInterpreter c, int pc) {
        final int[] r = c.state.r;
        final GuestMemory m = c.memory;
        int s = r[0], sw = 240, sh = 320, dst = 0;
        if (pc == BLIT && s != 0) { dst = m.ldr(s); sw = m.ldr(s + 40); sh = m.ldr(s + 44); if (sw <= 0 || sh <= 0 || sw * sh > 400000 || dst == 0) { fallbacks++; return false; } }
        int n = pc == BLIT ? sw * sh : 0;
        if (shadow == null || shadow.length < n) shadow = new short[Math.max(n, 1)];
        int[] regs = new int[16]; System.arraycopy(r, 0, regs, 0, 16); int cpsr = c.state.cpsr;
        for (int i = 0; i < n; i++) shadow[i] = (short) m.read16(dst + 2 * i);
        boolean done = pc == RECT ? true : blit(c);
        if (pc == RECT) rect(c);
        if (!done) { fallbacks++; return false; }
        int[] mine = new int[16]; System.arraycopy(r, 0, mine, 0, 16);
        short[] got = new short[n];
        for (int i = 0; i < n; i++) { got[i] = (short) m.read16(dst + 2 * i); if (got[i] != shadow[i]) m.write16(dst + 2 * i, shadow[i] & 0xffff); }
        System.arraycopy(regs, 0, r, 0, 16); c.state.cpsr = cpsr;
        // exécution de l'original jusqu'au retour
        int target = regs[14]; int stop = (target & 1) != 0 ? target & ~1 : target & ~3;
        boolean en = enabled, vf = verify; enabled = false; verify = false;
        int oldStop = c.stopAt; c.stopAt = stop;
        try { c.run(50000000); } catch (Exception e) { throw new RuntimeException(String.valueOf(e)); }
        c.stopAt = oldStop; enabled = en; verify = vf;
        checks++;
        boolean bad = false; String why = "";
        for (int i = 0; i < n && !bad; i++) if ((short) m.read16(dst + 2 * i) != got[i]) { bad = true; why = "pixel " + i; }
        int[] cal = {4, 5, 6, 7, 8, 9, 10, 11, 13};
        for (int k = 0; k < cal.length && !bad; k++) if (r[cal[k]] != mine[cal[k]]) { bad = true; why = "r" + cal[k]; }
        if (r[15] != mine[15] || r[0] != mine[0] && pc == RECT) { bad = true; why += " pc/r0"; }
        if (bad) { mismatches++; if (mismatches <= 5) System.out.println("DIFFERENCE à 0x" + Integer.toHexString(pc) + " : " + why); }
        return true; // l'état final est celui de l'original
    }

    /** Retourne false si les valeurs sortent du domaine sûr : l'émulation d'origine prend alors le relais. */
    public static boolean blit(ArmInterpreter c) {
        final int[] r = c.state.r;
        final GuestMemory m = c.memory;
        final int sp = r[13];
        final int s = r[0], src = r[1], off = r[2], w = r[3];
        final int a5 = m.ldr(sp), a6 = m.ldr(sp + 4), w2 = m.ldr(sp + 8), h = m.ldr(sp + 12);
        if (s == 0 || src == 0 || w <= 0 || w2 <= 0 || h <= 0 || w != w2) { ret(c); return true; }
        final int sx = m.ldr(s + 32), sy = m.ldr(s + 36);
        final int cx1 = m.ldr(s + 16), cy1 = m.ldr(s + 20), cw = m.ldr(s + 24), ch = m.ldr(s + 28);
        final int sw = m.ldr(s + 40), sh = m.ldr(s + 44), dst = m.ldr(s);
        if ((mag(a5) | mag(a6) | mag(w) | mag(h) | mag(sx) | mag(sy) | mag(cx1) | mag(cy1) | mag(cw) | mag(ch) | mag(sw) | mag(sh) | mag(off)) != 0) return false;
        final int xs = sx + a5, ys = sy + a6;
        int x0 = Math.max(xs, Math.max(cx1, 0)), x1 = Math.min(xs + w - 1, Math.min(cx1 + cw - 1, sw - 1));
        int y0 = Math.max(ys, Math.max(cy1, 0)), y1 = Math.min(ys + h - 1, Math.min(cy1 + ch - 1, sh - 1));
        final int base = src + off * 2;
        for (int y = y0; y <= y1; y++) {
            int sa = base + 2 * (w * (y - ys) + (x0 - xs)), da = dst + 2 * (y * sw + x0);
            for (int x = x0; x <= x1; x++, sa += 2, da += 2) {
                int p = m.read16(sa);
                if (p != KEY) m.write16(da, p);
            }
        }
        ret(c);
        return true;
    }
    private static int mag(int v) { return (v > LIM || v < -LIM) ? 1 : 0; }
}
