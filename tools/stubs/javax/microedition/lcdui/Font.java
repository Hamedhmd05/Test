package javax.microedition.lcdui;
public class Font {
    private static final Font F = new Font();
    public static Font getDefaultFont() { return F; }
    public int stringWidth(String s) { return s.length() * 6; }
    public int getHeight() { return 12; }
}
