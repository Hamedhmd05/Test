package fpmre;

import java.util.Vector;

/** Calques RGB565 en mémoire invitée. */
final class MreGfx {
    private final GuestMemory mem;
    private final int sw, sh;
    private final Vector layers = new Vector(); // {x,y,w,h,trans,buf}
    MreHost host;
    int color;
    private int cx0, cy0, cx1 = 0x7fff, cy1 = 0x7fff; // découpage, bornes hautes exclues
    private int last = -1, pix, pw, ph, key;           // surface résolue

    MreGfx(GuestMemory m, int w, int h) { mem = m; sw = w; sh = h; }

    int create(int x, int y, int w, int h, int trans, int buf) {
        layers.addElement(new int[]{x, y, w, h, trans, buf});
        last = -1;
        return layers.size() - 1;
    }
    private int[] layer(int handle) {
        return handle >= 0 && handle < layers.size() ? (int[]) layers.elementAt(handle) : null;
    }
    int buffer(int handle) { int[] l = layer(handle); return l == null ? 0 : l[5]; }

    void clip(int x1, int y1, int x2, int y2) { cx0 = x1; cy0 = y1; cx1 = x2 + 1; cy1 = y2 + 1; }
    void resetClip() { cx0 = cy0 = 0; cx1 = cy1 = 0x7fff; }
    void forget() { last = -1; }

    /** Calque, canvas ou tampon de la taille de l'écran. */
    private boolean surface(int buf) {
        if (buf == 0) return false;
        if (buf == last) return true;
        pix = buf; pw = sw; ph = sh; key = -1;
        if (MreImages.isCanvas(mem, buf)) {
            pix = buf + MreImages.DATA; pw = mem.read16(buf + 18); ph = mem.read16(buf + 20);
            if (mem.read8(buf + 12) != 0) key = mem.read16(buf + 26);
        } else for (int i = 0; i < layers.size(); i++) {
            int[] l = (int[]) layers.elementAt(i);
            if (l[5] == buf) { pw = l[2]; ph = l[3]; }
        }
        last = buf;
        return true;
    }
    void pixel(int buf, int x, int y, int c) {
        if (surface(buf) && x >= 0 && y >= 0 && x < pw && y < ph && x >= cx0 && y >= cy0 && x < cx1 && y < cy1)
            mem.write16(pix + (y * pw + x) * 2, c);
    }
    /** Contour de couleur line, et intérieur fill si filled. */
    void rect(int buf, int x, int y, int w, int h, int line, int fill, boolean filled) {
        if (!surface(buf)) return;
        int x1 = Math.min(Math.min(pw, cx1), x + w), y1 = Math.min(Math.min(ph, cy1), y + h);
        int xa = Math.max(Math.max(0, cx0), x), ya = Math.max(Math.max(0, cy0), y);
        if (xa >= x1) return;
        for (int py = ya; py < y1; py++) {
            int row = pix + (py * pw) * 2;
            if (py == y || py == y + h - 1) { mem.fill16(row + xa * 2, x1 - xa, line); continue; }
            if (filled) mem.fill16(row + xa * 2, x1 - xa, fill);
            if (x >= xa && x < x1) mem.write16(row + x * 2, line);
            int xr = x + w - 1;
            if (xr >= xa && xr < x1) mem.write16(row + xr * 2, line);
        }
    }
    void blt(int dst, int dx, int dy, int src, int sx, int sy, int w, int h) {
        if (!surface(src)) return;
        int sp = pix, sW = pw, sH = ph, sk = key;
        if (!surface(dst)) return;
        if (sx < 0) { dx -= sx; w += sx; sx = 0; }
        if (sy < 0) { dy -= sy; h += sy; sy = 0; }
        int left = Math.max(Math.max(0, cx0) - dx, 0), top = Math.max(Math.max(0, cy0) - dy, 0);
        w = Math.min(Math.min(w, sW - sx), Math.min(pw, cx1) - dx);
        h = Math.min(Math.min(h, sH - sy), Math.min(ph, cy1) - dy);
        for (int y = top; y < h; y++) {
            int from = sp + ((sy + y) * sW + sx + left) * 2, to = pix + ((dy + y) * pw + dx + left) * 2;
            for (int x = left; x < w; x++, from += 2, to += 2) {
                int c = mem.read16(from);
                if (c != sk) mem.write16(to, c);
            }
        }
    }
    /** mode 1/2 : miroir horizontal/vertical ; 90, 180, 270 : rotation. */
    void turn(int dst, int dx, int dy, int src, int mode) {
        if (!surface(src)) return;
        int sp = pix, w = pw, h = ph, k = key;
        for (int y = 0; y < h; y++)
            for (int x = 0; x < w; x++) {
                int c = mem.read16(sp + (y * w + x) * 2);
                if (c == k) continue;
                int u = x, v = y;
                if (mode == 1) u = w - 1 - x;
                else if (mode == 2) v = h - 1 - y;
                else if (mode == 90) { u = h - 1 - y; v = x; }
                else if (mode == 180) { u = w - 1 - x; v = h - 1 - y; }
                else if (mode == 270) { u = y; v = w - 1 - x; }
                pixel(dst, dx + u, dy + v, c);
            }
    }
    void line(int buf, int x0, int y0, int x1, int y1, int c) {
        int dx = Math.abs(x1 - x0), dy = -Math.abs(y1 - y0), sx = x0 < x1 ? 1 : -1, sy = y0 < y1 ? 1 : -1, err = dx + dy;
        for (int n = 0; n < 2048; n++) {
            pixel(buf, x0, y0, c);
            if (x0 == x1 && y0 == y1) break;
            int e = 2 * err;
            if (e >= dy) { err += dy; x0 += sx; }
            if (e <= dx) { err += dx; y0 += sy; }
        }
    }
    void text(int buf, int x, int y, int wstr, int length, int c) {
        if (host == null || wstr == 0) return;
        StringBuffer s = new StringBuffer();
        for (int i = 0; i < 128 && (length < 0 || i < length); i++) {
            int ch = mem.read16(wstr + i * 2);
            if (ch == 0) break;
            s.append((char) ch);
        }
        if (s.length() == 0) return;
        boolean[] mask = new boolean[sw * 40];
        int[] d = host.renderText(s.toString(), mask);
        for (int py = 0; py < d[1]; py++)
            for (int px = 0; px < d[0]; px++)
                if (mask[py * d[0] + px]) pixel(buf, x + px, y + py, c);
    }
    /** Le jeu dessine dans un calque plein écran : on l'envoie directement, sans copie 32 bits. */
    void flush(int handle) {
        int[] l = layer(handle);
        if (l != null && host != null) host.present(mem, l[5], l[2], l[3]);
    }
    void present() {}
}
