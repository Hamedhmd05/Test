package harness;
import java.util.*;
public class Run {
    public static void main(String[] a) throws Exception {
        final Object m = Class.forName("fpmre.SubwayMidlet").getDeclaredConstructor().newInstance();
        java.lang.reflect.Method s = m.getClass().getDeclaredMethod("startApp");
        s.setAccessible(true);
        s.invoke(m);
        java.lang.reflect.Field f = m.getClass().getDeclaredField("canvas");
        f.setAccessible(true);
        final Object canvas = f.get(m);
        final long ms = Long.parseLong(a.length > 0 ? a[0] : "15000");
        Thread t0 = new Thread(new Runnable() { public void run() { try { Thread.sleep(ms); } catch (InterruptedException e) {} try { java.lang.reflect.Field sf = canvas.getClass().getDeclaredField("stop"); sf.setAccessible(true); sf.setBoolean(canvas, true); } catch (Exception e) { e.printStackTrace(); } } });
        t0.setDaemon(true); t0.start();
        final Thread main = Thread.currentThread();
        final HashMap<String,Integer> top = new HashMap<>();
        if (a.length > 1 && a[1].equals("prof")) {
            Thread t = new Thread(new Runnable() { public void run() {
                while (true) { StackTraceElement[] st = main.getStackTrace(); if (st.length > 0 && !st[0].getClassName().startsWith("java.")) { String k = st[0].getClassName() + "." + st[0].getMethodName(); synchronized (top) { Integer v = top.get(k); top.put(k, v == null ? 1 : v + 1); } } try { Thread.sleep(1); } catch (InterruptedException e) { return; } }
            } }); t.setDaemon(true); t.start();
        }
        long t = System.currentTimeMillis();
        ((Runnable) m).run();
        System.err.println("[RUN ms] " + (System.currentTimeMillis() - t));
        if (!top.isEmpty()) { ArrayList<Map.Entry<String,Integer>> l = new ArrayList<>(top.entrySet()); Collections.sort(l, new java.util.Comparator<Map.Entry<String,Integer>>() { public int compare(Map.Entry<String,Integer> x, Map.Entry<String,Integer> y) { return y.getValue() - x.getValue(); } }); for (int i = 0; i < l.size() && i < 15; i++) System.err.println(l.get(i).getValue() + "\t" + l.get(i).getKey()); }
    }
}
