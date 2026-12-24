package fpmre;

final class Aot {
    static final int LENGTH = 347316;
    /** Enchaîne les blocs traduits sans repasser par la boucle de l'interpréteur. */
    static int run(ArmInterpreter c, int limit) throws Exception {
        final int[] r = c.state.r;
        final ArmState s = c.state;
        final int hook = c.hookPc, stopAt = c.stopAt;
        final String reason = c.stopReason;
        final boolean hle = Hle.enabled;
        int total = 0;
        for (;;) {
            int pc = r[15];
            if (pc == hook || pc == 0xd4 || pc == stopAt) break;
            boolean thumb = (s.cpsr & ArmState.T) != 0;
            if (!thumb && hle && (pc == Hle.RECT || pc == Hle.BLIT) && Hle.call(c, pc)) {
                total += pc == Hle.RECT ? 9 : 64;
                if (total >= limit) break;
                continue;
            }
            int k = thumb ? pc | 1 : pc;
            int n;
            if (k <= 204628) n = Aot0.run(c, k);
            else if (k <= 255864) n = Aot1.run(c, k);
            else if (k <= 323856) n = Aot2.run(c, k);
            else break;
            if (n <= 0) break;
            total += n;
            if (total >= limit || c.halted || c.stopReason != reason) break;
        }
        return total;
    }
}
