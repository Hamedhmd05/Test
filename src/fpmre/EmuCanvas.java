package fpmre;

import javax.microedition.lcdui.*;
import java.util.Vector;

/** Écran et clavier de l'application. Maintenir # une seconde ouvre le journal. */
final class EmuCanvas extends Canvas implements MreHost {
    final Vector keys = new Vector(); // {événement, touche}
    volatile boolean stop;
    int lastRaw;
    private GuestMemory mem;
    private int src, fw, fh;
    private final int[] band = new int[240 * 16]; // conversion par bandes : pas d'écran 32 bits en mémoire
    private long hashDown, last, frameMs;

    EmuCanvas() { setFullScreenMode(true); }

    protected void paint(Graphics g) {
        if (mem == null) { g.setColor(0); g.fillRect(0, 0, getWidth(), getHeight()); return; }
        for (int top = 0; top < fh; top += 16) {
            int rows = Math.min(16, fh - top), at = src + top * fw * 2;
            for (int i = 0; i < rows * fw; i++, at += 2) {
                int c = mem.read16(at);
                band[i] = ((c & 0xf800) << 8) | ((c & 0x07e0) << 5) | ((c & 31) << 3);
            }
            g.drawRGB(band, 0, fw, 0, top, fw, rows, false);
        }
        g.setColor(0xffffff);
        g.drawString(frameMs + " ms", 2, getHeight() - 16, Graphics.TOP | Graphics.LEFT);
    }
    public void present(GuestMemory m, int buf, int w, int h) {
        mem = m; src = buf; fw = w; fh = h;
        long now = System.currentTimeMillis();
        if (last != 0) frameMs = now - last;
        last = now;
        if (stop) return; // fermeture en cours : ne plus attendre l'affichage
        repaint();
        serviceRepaints();
    }
    public int[] renderText(String s, boolean[] mask) {
        Font f = Font.getDefaultFont();
        int w = Math.max(1, Math.min(getWidth(), f.stringWidth(s))), h = Math.min(40, f.getHeight());
        Image img = Image.createImage(w, h);
        Graphics g = img.getGraphics();
        g.setColor(0); g.fillRect(0, 0, w, h);
        g.setColor(0xffffff); g.drawString(s, 0, 0, Graphics.TOP | Graphics.LEFT);
        int[] rgb = new int[w * h];
        img.getRGB(rgb, 0, w, 0, 0, w, h);
        for (int i = 0; i < rgb.length; i++) mask[i] = (rgb[i] & 0x8000) != 0;
        return new int[]{w, h};
    }
    public int[] decodeImage(byte[] data, int[] size) {
        try {
            Image img = Image.createImage(data, 0, data.length);
            size[0] = img.getWidth(); size[1] = img.getHeight();
            int[] rgb = new int[size[0] * size[1]];
            img.getRGB(rgb, 0, size[0], 0, 0, size[0], size[1]);
            return rgb;
        } catch (IllegalArgumentException e) {
            return null;
        } catch (OutOfMemoryError e) {
            return null;
        }
    }
    private static int map(int k) { // codes VM_KEY_* du SDK MRE
        if (k >= 48 && k <= 57 || k == 42 || k == 35) return k;
        if (k >= -5 && k <= -1) return k;          // codes Nokia identiques
        if (k == -6 || k == -21) return -6;
        if (k == -7 || k == -22) return -7;
        if (k == -8) return -8;
        return 0;
    }
    private void push(int event, int raw) {
        int code = map(raw);
        if (code != 0 && keys.size() < 32) keys.addElement(new int[]{event, code});
    }
    protected void keyPressed(int k) {
        lastRaw = k;
        if (k == 35) hashDown = System.currentTimeMillis();
        push(2, k); // VM_KEY_EVENT_DOWN
    }
    protected void keyReleased(int k) {
        if (k == 35 && hashDown != 0 && System.currentTimeMillis() - hashDown > 1000) stop = true;
        push(1, k); // VM_KEY_EVENT_UP
    }
}
