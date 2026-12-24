package fpmre;

import java.io.InputStream;
import java.io.IOException;

/** Defensive reader for the trailing MRE tag table used by fpmre v0.5.31. */
final class VxpInfo {
    String format = "VXP / ELF ARM (conteneur probable)";
    String name = "";
    String compression = "Non indiquée";
    String elfSummary = "ELF non analysé";
    String sectionSummary = "Sections non analysées";
    int entryPoint;
    int elfOffset = -1;
    int memoryKb;
    int compiler = -1;
    int tagCount;
    int size;

    private static int u32(byte[] b, int p) {
        return (b[p] & 255) | ((b[p + 1] & 255) << 8)
            | ((b[p + 2] & 255) << 16) | ((b[p + 3] & 255) << 24);
    }

    static VxpInfo read(InputStream source, int length) throws IOException {
        byte[] b = new byte[length];
        int got = 0;
        while (got < length) {
            int n = source.read(b, got, length - got);
            if (n < 0) throw new IOException("Fichier tronqué");
            if (n == 0) continue;
            got += n;
        }
        return parse(b);
    }

    static VxpInfo parse(byte[] b) throws IOException {
        int length = b.length;
        VxpInfo v = new VxpInfo();
        v.size = length;
        int elfAt = -1;
        if (length >= 4 && b[0] == 0x7f && b[1] == 'E' && b[2] == 'L' && b[3] == 'F') elfAt = 0;
        else {
            byte[] sig = "VREAPPLOGO09BVRE".getBytes();
            for (int i=0; i+sig.length+4<=length && i<2048; i++) {
                boolean match=true;
                for(int j=0;j<sig.length;j++) if(b[i+j]!=sig[j]) { match=false; break; }
                if(match) {
                    for(int k=i+sig.length;k+4<=length && k<i+sig.length+65536;k++)
                        if(b[k]==0x7f && b[k+1]=='E' && b[k+2]=='L' && b[k+3]=='F') { elfAt=k; break; }
                    break;
                }
            }
        }
        v.elfOffset = elfAt;
        if (elfAt >= 0) {
            try {
                Elf32 elf = Elf32.parse(b, elfAt, length-elfAt);
                v.elfSummary = elf.summary;
                v.entryPoint = elf.entry;
                StringBuffer sb = new StringBuffer();
                if (elf.sections != null) {
                    for (int si=0; si<elf.sections.length; si++) {
                        Elf32.Section sec=elf.sections[si];
                        if (sec.name != null && sec.name.length() > 0) {
                            if (sb.length() > 0) sb.append(", ");
                            sb.append(sec.name).append(" (").append(sec.size).append(" o)");
                        }
                    }
                }
                v.sectionSummary = sb.length()==0 ? "Aucun nom de section exploitable" : sb.toString();
            } catch (Exception ex) { v.elfSummary = "ELF invalide : " + ex.getMessage(); }
        }

        int end = length - 12;
        int pos = u32(b, end);
        if (pos < 0 || pos >= end) throw new IOException("Offset de tags invalide");
        boolean terminated = false;
        while (pos + 8 <= length) {
            int id = u32(b, pos);
            int n = u32(b, pos + 4);
            pos += 8;
            if (id == 0) { terminated = true; break; }
            if (n < 0 || n > length || pos > length - n)
                throw new IOException("Tag hors limites");
            v.tagCount++;
            if (id == 4) v.name = printable(b, pos, n);
            else if (id == 15 && n >= 4) v.memoryKb = u32(b, pos);
            else if (id == 21 && n >= 4) v.compiler = u32(b, pos);
            else if (id == 34 && n >= 4) {
                int z = u32(b, pos);
                v.compression = z == 0 ? "Aucune" : (z == 1 ? "zlib" : (z == 2 ? "LZMA" : "Inconnue (" + z + ")"));
            }
            pos += n;
        }
        if (!terminated) throw new IOException("Fin de table de tags absente");
        if (v.compiler == 1) v.format = "VRE / ADS ARM";
        return v;
    }

    private static String printable(byte[] b, int p, int n) {
        StringBuffer s = new StringBuffer();
        int end = p + n;
        for (int i = p; i < end; i++) {
            int c = b[i] & 255;
            if (c >= 32 && c < 127) s.append((char)c);
        }
        return s.toString();
    }
}
