package javax.microedition.lcdui;
public class Image {
    private int w, h;
    public static Image createImage(int w, int h) { Image i = new Image(); i.w = w; i.h = h; return i; }
    public static Image createImage(byte[] d, int o, int l) { Image i = new Image(); i.w = 1; i.h = 1; return i; }
    public int getWidth() { return w; }
    public int getHeight() { return h; }
    public Graphics getGraphics() { return new Graphics(); }
    public void getRGB(int[] a, int o, int s, int x, int y, int w, int h) { for (int i = 0; i < w * h; i++) a[o + i] = 0; }
}
