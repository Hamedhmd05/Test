package fpmre;

/** printf minimal : %d %i %u %x %X %p %s %c %%, largeur, 0 et -. */
final class MreFormat {
    /** regs : arguments déjà dans des registres (sprintf), puis ap pointe la suite en mémoire. */
    static int format(GuestMemory mem, int dst, int fmt, int[] regs, int ap) {
        StringBuffer out = new StringBuffer();
        int used = 0;
        while (out.length() < 2048) {
            int c = mem.read8(fmt++);
            if (c == 0) break;
            if (c != '%') { out.append((char) c); continue; }
            boolean left = false, zero = false;
            int width = 0;
            for (c = mem.read8(fmt++); c == '-' || c == '0'; c = mem.read8(fmt++)) { if (c == '-') left = true; else zero = true; }
            for (; c >= '0' && c <= '9'; c = mem.read8(fmt++)) width = width * 10 + c - '0';
            while (c == 'l' || c == 'h') c = mem.read8(fmt++);
            if (c == 0) break;
            if (c == '%') { out.append('%'); continue; }
            int v;
            if (used < regs.length) v = regs[used++];
            else { v = mem.read32(ap); ap += 4; }
            String s;
            if (c == 'd' || c == 'i') s = Integer.toString(v);
            else if (c == 'u') s = Long.toString(v & 0xffffffffL);
            else if (c == 'x' || c == 'p') s = Integer.toHexString(v);
            else if (c == 'X') s = Integer.toHexString(v).toUpperCase();
            else if (c == 'c') s = String.valueOf((char) (v & 255));
            else if (c == 's') {
                StringBuffer t = new StringBuffer();
                for (int i = 0; v != 0 && i < 1024 && mem.read8(v + i) != 0; i++) t.append((char) mem.read8(v + i));
                s = t.toString();
            } else s = "?";
            for (int i = s.length(); !left && i < width && i < 64; i++) out.append(zero ? '0' : ' ');
            out.append(s);
            for (int i = s.length(); left && i < width && i < 64; i++) out.append(' ');
        }
        for (int i = 0; i < out.length(); i++) mem.write8(dst + i, out.charAt(i));
        mem.write8(dst + out.length(), 0);
        return out.length();
    }
}
