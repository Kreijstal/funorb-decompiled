/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyConnectionMessages extends LobbySpectateAndArchiveState {
    static String field_s;
    static boolean field_n;
    static String field_r;
    static int[] field_p;
    static int[] field_l;
    static BufferedCacheFile[] field_m;
    static String[] field_o;
    static Sprite[] field_q;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_s = null;
        field_p = null;
        field_l = null;
        field_m = null;
        if (param0 == 3) {
          field_q = null;
          field_o = null;
          field_r = null;
          return;
        }
        LobbyConnectionMessages.clearStaticReferences((byte) 103);
        field_q = null;
        field_o = null;
        field_r = null;
    }

    static {
        field_z = "fr.A(";
        field_n = false;
        field_s = "<%0> cannot join; the game is full.";
        field_r = "Connection restored.";
        field_p = new int[4];
        field_o = new String[]{"Furious", "Enduring", "Altruistic", "Dodgy", "Pitted", "Special", "Aggressive", "Collector", "Stunning", "Buff", "Cruel", "Smelly", "Sick", "Bully", "Violent", "Picked<nbsp>On", "Sneaky", "Perfectionist"};
    }
}
