package fpmre;

import java.io.*;

/**
 * Mesure deterministe : charge code.bin/res.bin du dossier courant, execute un budget de blocs
 * et affiche le rapport, l'empreinte memoire et la duree de l'execution.
 * A lancer avec -Xint pour approcher une JVM de telephone (sans JIT) :
 *   java -Xint -cp tools/build/classes fpmre.GameFix 30000000
 * Argument optionnel "prof" : echantillonnage des methodes les plus chaudes.
 */
public class GameFix implements MreApi.ResReader {
    public void copy(int off, GuestMemory m, int dst, int len) throws Exception {
        InputStream in = new FileInputStream("res.bin");
        byte[] b = new byte[2048];
        try {
            long skip = off;
            while (skip > 0) {
                long k = in.skip(skip);
                if (k <= 0) { if (in.read() < 0) break; k = 1; }
                skip -= k;
            }
            for (int n; len > 0 && (n = in.read(b, 0, Math.min(len, b.length))) > 0; dst += n, len -= n) m.copyIn(dst, b, 0, n);
        } finally { in.close(); }
    }
    public static void main(String[] a) throws Exception {
        int limit = Integer.parseInt(a[0]);
        LoadImage im = new LoadImage();
        im.memory = new GuestMemory(3600 * 1024);
        InputStream in = new FileInputStream("code.bin");
        byte[] b = new byte[2048];
        int at = 0;
        for (int n; (n = in.read(b)) > 0; at += n) im.memory.copyIn(at, b, 0, n);
        in.close();
        im.dataBase = (at + 23) & ~7;
        im.memory.write32(Subway.CODE, im.dataBase);
        im.codeSize = Subway.CODE;
        im.reservedSize = im.dataBase + 32 * 1024;
        im.compiled = true;
        MreApi api = new MreApi(im, 240, 320);
        byte[] table = new byte[8192];
        new DataInputStream(new FileInputStream("res.bin")).readFully(table);
        api.resources = table;
        api.reader = new GameFix();
        final Thread main = Thread.currentThread();
        final boolean prof = a.length > 1 && a[1].equals("prof");
        final java.util.HashMap<String, Integer> top = new java.util.HashMap<>();
        if (prof) {
            Thread th = new Thread(new Runnable() {
                public void run() {
                    while (true) {
                        StackTraceElement[] st = main.getStackTrace();
                        for (int i = 0; i < st.length; i++) {
                            String cn = st[i].getClassName();
                            if (cn.startsWith("fpmre.") || cn.startsWith("oldp.")) {
                                String k = cn + "." + st[i].getMethodName();
                                synchronized (top) { Integer v = top.get(k); top.put(k, v == null ? 1 : v + 1); }
                                break;
                            }
                        }
                        try { Thread.sleep(1); } catch (InterruptedException e) { return; }
                    }
                }
            });
            th.setDaemon(true);
            th.start();
        }
        long t0 = System.currentTimeMillis();
        String r = MreRuntime.run(im, api, limit);
        long t1 = System.currentTimeMillis();
        long h = 1469598103934665603L;
        int n = 3600 * 1024;
        for (int i = 0; i < n; i++) { h ^= im.memory.read8(i); h *= 1099511628211L; }
        if (prof) {
            java.util.ArrayList<java.util.Map.Entry<String, Integer>> l = new java.util.ArrayList<>(top.entrySet());
            java.util.Collections.sort(l, new java.util.Comparator<java.util.Map.Entry<String, Integer>>() {
                public int compare(java.util.Map.Entry<String, Integer> x, java.util.Map.Entry<String, Integer> y) { return y.getValue() - x.getValue(); }
            });
            for (int i = 0; i < l.size() && i < 22; i++) System.out.println("PROF " + l.get(i).getValue() + " " + l.get(i).getKey());
        }
        System.out.println(r);
        System.out.println("HASH=" + Long.toHexString(h) + " usedKb=" + im.memory.usedKb() + " ms=" + (t1 - t0));
    }
}
