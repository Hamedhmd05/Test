package fpmre;

/** Chargement de Subway.vxp déjà décompressé : code+RW à 0, zone r9 juste après. */
final class Subway {
    static final int CODE = 334744, HOOK_PC = 0x478d0, HOOK_OFFSET = 0x3124;

    static LoadImage load(byte[] bin, int kb) {
        LoadImage im = new LoadImage();
        im.memory = new GuestMemory(kb * 1024);
        im.memory.copyIn(0, bin, 0, bin.length);
        im.dataBase = (bin.length + 23) & ~7;
        im.memory.write32(CODE, im.dataBase);
        im.codeSize = CODE;
        im.reservedSize = im.dataBase + 32 * 1024; // RW + ZI + marge
        return im;
    }
}
