/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupUiState {
    static GameConnectionStage field_b;
    static int field_c;
    static int[] field_d;
    static int[] field_a;
    static int[] field_e;
    static boolean field_g;
    static ModalDialogHost field_h;
    static String field_f;

    public static void resetStaticState(int param0) {
        field_e = null;
        field_h = null;
        field_a = null;
        field_b = null;
        if (param0 != -1) {
          field_c = 102;
        }
        field_d = null;
        field_f = null;
    }

    final static boolean isStartupUiReady(int param0) {
        int var1;
        boolean stackIn_4_0 = false;
        var1 = -84 / ((-37 - param0) / 38);
        stackIn_4_0 = (HighScoreSubmission.field_s >= 10) && (FirstCrystalCountStep.field_j >= 13);
        return stackIn_4_0;
    }

    static {
        int var0 = 0;
        field_b = new GameConnectionStage();
        field_g = false;
        field_e = new int[17];
        for (var0 = 0; var0 < 17; var0++) {
          field_e[var0] = -1;
        }
        field_e[16] = 0;
        field_f = null;
    }
}
