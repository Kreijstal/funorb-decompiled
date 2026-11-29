/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveFileKeyRequest extends IntrusiveNode {
    int field_l;
    static HighscorePlayerNameEntry[] field_m;
    int[] field_j;
    int field_k;

    final static void showLoginScreen(boolean param0, int param1) {
        InvertTextureOperation.openLoginFormWithOptions(param0, (byte) 126, false);
        int var2 = -19 / ((28 - param1) / 43);
    }

    public static void clearStaticReferences(int param0) {
        field_m = null;
        int var1 = 7 % ((-37 - param0) / 59);
    }

    ArchiveFileKeyRequest() {
    }

    static {
        int var0 = 0;
        field_m = new HighscorePlayerNameEntry[255];
        for (var0 = 0; var0 < field_m.length; var0++) {
          field_m[var0] = new HighscorePlayerNameEntry();
        }
    }
}
