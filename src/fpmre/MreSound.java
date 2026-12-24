package fpmre;

import java.io.ByteArrayInputStream;
import javax.microedition.media.*;
import javax.microedition.media.control.VolumeControl;

/** vm_midi_* sur MMAPI : une seule musique à la fois. */
final class MreSound implements MreApi.Audio {
    private Player player;
    private int volume = 4, handle;

    public synchronized int play(byte[] midi, int repeat) {
        stop();
        try {
            player = Manager.createPlayer(new ByteArrayInputStream(midi), "audio/midi");
            player.realize();
            player.setLoopCount(repeat <= 0 ? -1 : repeat);
            apply();
            player.start();
        } catch (Exception e) { // pas de MIDI : le jeu continue sans son
            stop();
            return -1;
        }
        return ++handle;
    }
    public synchronized void stop() {
        if (player == null) return;
        try { player.close(); } catch (Exception e) {}
        player = null;
    }
    public synchronized void volume(int v) { volume = v; apply(); }
    public int volume() { return volume; }
    private void apply() {
        if (player == null) return;
        try {
            VolumeControl c = (VolumeControl) player.getControl("VolumeControl");
            if (c != null) c.setLevel(Math.max(0, Math.min(100, volume * 100 / 6)));
        } catch (IllegalStateException e) {}
    }
}
