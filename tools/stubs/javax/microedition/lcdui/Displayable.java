package javax.microedition.lcdui;
public abstract class Displayable {
    public int getWidth() { return 240; }
    public int getHeight() { return 320; }
    public void addCommand(Command c) {}
    public void setCommandListener(CommandListener l) {}
}
