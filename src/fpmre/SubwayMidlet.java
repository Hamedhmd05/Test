package fpmre;

import java.io.*;
import javax.microedition.lcdui.*;
import javax.microedition.midlet.MIDlet;

public class SubwayMidlet extends MIDlet implements Runnable, MreApi.ResReader {
    private EmuCanvas canvas;
    private Thread thread;
    private final MreSound sound = new MreSound();

    protected void startApp() {
        if (canvas != null) return;
        canvas = new EmuCanvas();
        Display.getDisplay(this).setCurrent(canvas);
        thread = new Thread(this);
        thread.start();
    }
    protected void pauseApp() { sound.stop(); }
    protected void destroyApp(boolean u) {
        if (canvas != null) canvas.stop = true;
        if (thread != null) try { thread.join(); } catch (InterruptedException e) {} // laisse le jeu sauvegarder
        sound.stop();
    }

    private InputStream open(String name, int skip) throws IOException {
        InputStream in = getClass().getResourceAsStream(name);
        if (in == null) throw new IOException(name + " absent du jar");
        while (skip > 0) {
            long k = in.skip(skip);
            if (k <= 0) { if (in.read() < 0) break; k = 1; }
            skip -= k;
        }
        return in;
    }
    public void copy(int off, GuestMemory m, int dst, int len) throws Exception {
        InputStream in = open("/res.bin", off);
        byte[] b = new byte[2048];
        try {
            for (int n; len > 0 && (n = in.read(b, 0, Math.min(len, b.length))) > 0; dst += n, len -= n) m.copyIn(dst, b, 0, n);
        } finally { in.close(); }
    }

    private LoadImage image;

    /** Charge code.bin directement dans la mémoire invitée ; les pages ne sont allouées qu'à l'usage. */
    private LoadImage load() throws Exception {
        LoadImage im = new LoadImage();
        image = im;
        im.memory = new GuestMemory(3600 * 1024);
        InputStream in = open("/code.bin", 0);
        byte[] b = new byte[2048];
        int at = 0;
        for (int n; (n = in.read(b)) > 0; at += n) im.memory.copyIn(at, b, 0, n);
        in.close();
        im.dataBase = (at + 23) & ~7;
        im.memory.write32(Subway.CODE, im.dataBase);
        im.codeSize = Subway.CODE;
        im.reservedSize = im.dataBase + 32 * 1024;
        im.compiled = true;
        return im;
    }

    public void run() {
        String end = "Terminé";
        try {
            LoadImage im = load();
            MreApi api = new MreApi(im, 240, 320);
            byte[] table = new byte[8192]; // table des ressources seulement, les données restent dans le jar
            new DataInputStream(open("/res.bin", 0)).readFully(table);
            api.resources = table;
            api.reader = this;
            api.gfx.host = canvas;
            api.save = new MreSave(api, im.memory);
            api.audio = sound;
            MreRuntime rt = new MreRuntime(api);
            ArmInterpreter cpu = rt.boot(im);
            cpu.run(100000000);
            String error = rt.returned ? rt.call(cpu, api.sysCallback, 1, 0, 100000000) : cpu.stopReason;
            while (error == null && !canvas.stop && !api.exitRequested) {
                while (error == null && canvas.keys.size() > 0) {
                    int[] k = (int[]) canvas.keys.elementAt(0);
                    canvas.keys.removeElementAt(0);
                    error = rt.call(cpu, api.keyCallback, k[0], k[1], 100000000);
                }
                long now = System.currentTimeMillis();
                for (int i = 0; error == null && i < api.timers.size(); i++) {
                    long[] t = (long[]) api.timers.elementAt(i);
                    if (now >= t[2]) { t[2] = now + t[1]; error = rt.call(cpu, (int) t[3], (int) t[0], 0, 100000000); }
                }
                Thread.sleep(1);
            }
            // VM_MSG_QUIT : c'est à ce moment que le jeu écrit sa sauvegarde
            if (error == null && !api.exitRequested) error = rt.call(cpu, api.sysCallback, 5, 0, 100000000);
            if (error != null) end = error;
            for (int i = 0; i < api.missing.size(); i++) end += "\n" + api.missing.elementAt(i);
        } catch (Throwable e) {
            end = e.toString();
        }
        sound.stop();
        if (image != null && image.memory != null) end += "\nMémoire du jeu : " + image.memory.usedKb() + " Ko";
        end += "\nTas Java : " + Runtime.getRuntime().totalMemory() / 1024 + " Ko";
        Form f = new Form("Journal");
        f.append(end);
        final Command quit = new Command("Quitter", Command.EXIT, 1);
        f.addCommand(quit);
        f.setCommandListener(new CommandListener() {
            public void commandAction(Command c, Displayable d) { notifyDestroyed(); }
        });
        Display.getDisplay(this).setCurrent(f);
    }
}
