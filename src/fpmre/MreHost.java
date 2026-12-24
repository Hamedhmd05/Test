package fpmre;

/** Ce que l'émulation demande au téléphone. */
interface MreHost {
    /** rgb : écran complet ARGB. */
    void present(GuestMemory m, int buf, int width, int height);
    /** Retourne {largeur, hauteur} et remplit mask (true = pixel allumé). */
    int[] renderText(String s, boolean[] mask);
    /** ARGB de l'image (PNG, GIF, JPEG selon le téléphone), size reçoit {largeur, hauteur} ; null si illisible. */
    int[] decodeImage(byte[] data, int[] size);
}
