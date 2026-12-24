package fpmre;

import java.util.Vector;
import javax.microedition.rms.*;

/** vm_file_* sur RMS : un RecordStore par fichier, chargé à l'ouverture, écrit à la fermeture. */
final class MreSave {
    private static final class F { String store; byte[] data; int length, pos; boolean write, dirty; }
    private final MreApi api;
    private final GuestMemory mem;
    private final Vector files = new Vector();

    MreSave(MreApi api, GuestMemory mem) { this.api = api; this.mem = mem; }

    private String store(int path) { // nom RMS limité à 32 caractères
        String s = api.readWide(path).toLowerCase();
        return "s" + Integer.toHexString(s.hashCode()) + "_" + s.length();
    }
    private static byte[] load(String name) {
        RecordStore rs = null;
        try {
            rs = RecordStore.openRecordStore(name, false);
            if (rs.getNumRecords() == 0) return new byte[0];
            byte[] b = rs.getRecord(1);
            return b == null ? new byte[0] : b;
        } catch (RecordStoreException e) {
            return null;
        } finally { close(rs); }
    }
    private static void close(RecordStore rs) { if (rs != null) try { rs.closeRecordStore(); } catch (RecordStoreException e) {} }
    private static boolean save(F f) {
        RecordStore rs = null;
        try {
            rs = RecordStore.openRecordStore(f.store, true);
            if (rs.getNumRecords() == 0) rs.addRecord(f.data, 0, f.length); else rs.setRecord(1, f.data, 0, f.length);
            f.dirty = false;
            return true;
        } catch (RecordStoreException e) {
            return false;
        } finally { close(rs); }
    }

    int call(String n, int a, int b, int c, int d) {
        if (n.equals("vm_file_open")) return open(a, b);
        if (n.equals("vm_file_mkdir") || n.equals("vm_file_set_attributes")) return 0;
        if (n.equals("vm_file_get_attributes")) return load(store(a)) == null ? -1 : 0;
        if (n.equals("vm_file_delete")) {
            try { RecordStore.deleteRecordStore(store(a)); return 0; } catch (RecordStoreException e) { return -1; }
        }
        F f = a > 0 && a <= files.size() ? (F) files.elementAt(a - 1) : null;
        if (f == null) return -1;
        if (n.equals("vm_file_close")) { files.setElementAt(null, a - 1); return !f.dirty || save(f) ? 0 : -1; }
        if (n.equals("vm_file_commit")) return !f.dirty || save(f) ? 0 : -1;
        if (n.equals("vm_file_tell")) return f.pos;
        if (n.equals("vm_file_is_eof")) return f.pos >= f.length ? 1 : 0;
        if (n.equals("vm_file_getfilesize")) { mem.write32(b, f.length); return 0; }
        if (n.equals("vm_file_seek")) { // 1 début, 2 position courante, 3 fin
            int to = (c == 1 ? 0 : c == 2 ? f.pos : f.length) + b;
            if (to < 0) return -1;
            f.pos = to; return 0;
        }
        if (n.equals("vm_file_read")) {
            int k = Math.max(0, Math.min(c, f.length - f.pos));
            if (k > 0) mem.copyIn(b, f.data, f.pos, k);
            f.pos += k;
            if (d != 0) mem.write32(d, k);
            return k;
        }
        if (n.equals("vm_file_write")) {
            if (!f.write || c < 0 || c > 65536 || f.pos > 65536) return -1;
            if (f.pos + c > f.data.length) {
                byte[] bigger = new byte[(f.pos + c) * 2];
                System.arraycopy(f.data, 0, bigger, 0, f.length);
                f.data = bigger;
            }
            for (int i = 0; i < c; i++) f.data[f.pos + i] = (byte) mem.read8(b + i);
            f.pos += c;
            f.length = Math.max(f.length, f.pos);
            f.dirty = true;
            if (d != 0) mem.write32(d, c);
            return c;
        }
        return -1;
    }
    /** mode : 1 lecture, 2 lecture-écriture, 4 création, 8 ajout. */
    private int open(int path, int mode) {
        F f = new F();
        f.store = store(path);
        f.write = mode != 1;
        byte[] old = load(f.store);
        if (old == null && (mode & 12) == 0) return -1;
        f.data = old == null || mode == 4 ? new byte[64] : old;
        f.length = old == null || mode == 4 ? 0 : old.length;
        if (mode == 4) f.dirty = true;
        if (mode == 8) f.pos = f.length;
        files.addElement(f);
        return files.size();
    }
}
