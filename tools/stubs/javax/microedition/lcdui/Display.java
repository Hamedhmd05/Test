package javax.microedition.lcdui;
import javax.microedition.midlet.MIDlet;
public class Display {
    private static final Display D = new Display();
    public static Display getDisplay(MIDlet m) { return D; }
    public void setCurrent(Displayable d) {}
}
