package fpmre;

/**
 * Canvas MRE : "MTKCANVAS"(9), nb d'images, 0xFF, format ; struct frame_prop (SDK) à +12 ;
 * pixels RGB565 à +VM_CANVAS_DATA_OFFSET (32).
 */
final class MreImages {
    static final int DATA = 32, KEY = 0xF81F;
    private static final String MAGIC = "MTKCANVAS";

    static boolean isCanvas(GuestMemory m, int p) {
        if (p <= 0 || p > m.size() - DATA) return false;
        for (int i = 0; i < 9; i++) if (m.read8(p + i) != MAGIC.charAt(i)) return false;
        return true;
    }
    static void header(GuestMemory m, int p, int w, int h, boolean trans) {
        for (int i = 0; i < 9; i++) m.write8(p + i, MAGIC.charAt(i));
        m.write8(p + 9, 1); m.write8(p + 10, 255); m.write8(p + 11, 0);
        m.clear(p + 12, 20);
        m.write8(p + 12, trans ? 1 : 0);
        m.write16(p + 18, w); m.write16(p + 20, h);
        m.write16(p + 26, KEY);
        m.write32(p + 28, w * h * 2);
    }
    /** ARGB vers canvas ; les pixels transparents prennent la couleur clé. */
    static void store(GuestMemory m, int p, int[] argb, int w, int h) {
        boolean trans = false;
        for (int i = 0; i < w * h; i++) {
            int a = argb[i];
            int c = ((a >>> 8) & 0xf800) | ((a >>> 5) & 0x07e0) | ((a >>> 3) & 31);
            if ((a >>> 24) < 128) { c = KEY; trans = true; }
            else if (c == KEY) c = KEY - 1;
            m.write16(p + DATA + i * 2, c);
        }
        header(m, p, w, h, trans);
    }
}
