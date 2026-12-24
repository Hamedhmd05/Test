package javax.microedition.rms;
import java.util.Hashtable;
public class RecordStore {
    private static final Hashtable STORES = new Hashtable();
    private java.util.Vector recs = new java.util.Vector();
    private String name;
    public static RecordStore openRecordStore(String n, boolean create) throws RecordStoreException {
        RecordStore r = (RecordStore) STORES.get(n);
        if (r == null) { if (!create) throw new RecordStoreException("absent " + n); r = new RecordStore(); r.name = n; STORES.put(n, r); }
        return r;
    }
    public static void deleteRecordStore(String n) throws RecordStoreException { if (STORES.remove(n) == null) throw new RecordStoreException("absent " + n); }
    public int getNumRecords() { return recs.size(); }
    public byte[] getRecord(int id) throws RecordStoreException { return (byte[]) recs.elementAt(id - 1); }
    public int addRecord(byte[] d, int o, int l) { byte[] b = new byte[l]; System.arraycopy(d, o, b, 0, l); recs.addElement(b); return recs.size(); }
    public void setRecord(int id, byte[] d, int o, int l) { byte[] b = new byte[l]; System.arraycopy(d, o, b, 0, l); recs.setElementAt(b, id - 1); }
    public void closeRecordStore() throws RecordStoreException {}
}
