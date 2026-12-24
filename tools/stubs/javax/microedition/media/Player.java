package javax.microedition.media;
public interface Player { void realize(); void setLoopCount(int c); void start(); void close(); Control getControl(String t); }
