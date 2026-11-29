/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenAndAccountMenuResources {
    static String field_d;
    static int field_f;
    static String field_i;
    static int[][] field_j;
    static String field_k;
    static boolean field_b;
    static LoginCredentialType field_a;
    static int[] field_g;
    static String field_e;
    static int field_c;
    static String[] field_h;

    final static void clearSpriteDecodeBuffers(byte param0) {
        if (param0 != -97) {
          return;
        }
        IndexedSpriteState.field_h = null;
        DisplayMode.field_b = null;
        GuestPlayConfirmationForm.field_H = null;
        NameSuggestionAndMenuLayoutState.field_l = null;
        ConnectionLostAndAchievementResources.field_c = (byte[][]) null;
        AccountFeedbackAndFrameHistory.field_d = null;
    }

    public static void clearStaticReferences(int param0) {
        field_i = null;
        field_a = null;
        field_h = null;
        field_d = null;
        field_e = null;
        field_j = (int[][]) null;
        field_g = null;
        field_k = null;
        if (param0 <= 31) {
          FullscreenAndAccountMenuResources.clearStaticReferences(18);
        }
    }

    static {
        int var1 = 0;
        int var2 = 0;
        int var0;
        field_f = 640;
        field_i = "Mega Power: <%0>";
        field_k = "No highscores";
        field_d = "Fullscreen";
        field_a = new LoginCredentialType(0);
        field_e = "FULL ACCESS";
        field_g = new int[256];
        for (var1 = 0; var1 < 256; var1++) {
          var0 = var1;
          for (var2 = 0; var2 < 8; var2++) {
            if ((1 & var0) == 1) {
              var0 = var0 >>> 1 ^ -306674912;
            } else {
              var0 = var0 >>> 1;
            }
          }
          field_g[var1] = var0;
        }
        field_h = new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
    }
}
