package fpmre;

final class Aot {
    static final int LENGTH = 347316;
    /** Enchaîne les blocs traduits sans repasser par la boucle de l'interpréteur. */
    static int run(ArmInterpreter c, int limit) throws Exception {
        final int[] r = c.state.r;
        final ArmState s = c.state;
        final int hook = c.hookPc;
        int total = 0;
        for (;;) {
            int pc = r[15];
            if (pc == hook || pc == 0xd4 || pc == c.stopAt) break;
            if ((pc == Hle.RECT || pc == Hle.BLIT) && Hle.enabled && (s.cpsr & ArmState.T) == 0) {
    if (pc == Hle.RECT) {
        Hle.rect(c);
        total += 9;
    } else {
        Hle.blit(c);
        total += 64;
    }
    if (total >= limit) break;
    continue;
}
            int k = pc | ((s.cpsr & ArmState.T) != 0 ? 1 : 0);
            int n;
            if (k <= 204628) n = Aot0.run(c, k);
            else if (k <= 255864) n = Aot1.run(c, k);
            else if (k <= 323856) n = Aot2.run(c, k);
            else break;
            if (n <= 0) break;
            total += n;
            if (total >= limit || c.halted || c.stopReason.length() != 0) break;
        }
        return total;
    }
}
