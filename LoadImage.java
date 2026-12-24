package fpmre;

/** Result of preparing an ELF image in the emulated address space. */
final class LoadImage {
    GuestMemory memory;
    boolean ads;
    int entryPoint, codeSize, rwFileSize, ziSize, dataBase, heapBase, heapLimit, reservedSize;
    String layout, note;
    byte[] resources;
    int resourcesAt;
    boolean compiled;
}
