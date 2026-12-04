/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BattleVictoryWarningAndAssets {
    static String field_c;
    static Sprite[] field_b;
    static int[] field_g;
    static PcmSample[][] field_a;
    static ModalDialogHost field_e;
    static Sprite[] field_d;
    static String field_f;

    public static void releaseStatics(byte param0) {
        field_f = null;
        int var1 = -126 / ((param0 + 54) / 35);
        field_e = null;
        field_a = (PcmSample[][]) null;
        field_b = null;
        field_c = null;
        field_g = null;
        field_d = null;
    }

    final static void drawMainInterfaceTree(int param0, boolean param1) {
        if (param0 != -11204) {
          return;
        }
        IconButtonMenuScreen.field_h.drawComponentTree(param1, 7802);
    }

    final static void drawModalDialogLayers(byte param0, boolean param1) {
        DirectionalCreatureSpriteReveal.field_m.drawAllLayers(0, 0, 20077);
        if (param0 < 49) {
          BattleVictoryWarningAndAssets.drawModalDialogLayers((byte) 94, true);
        }
    }

    final static void setLoginProgress(boolean param0, int param1) {
        LoginPanel.field_E = param1 * 100 / 150;
        LoginPanel.field_G = 400 * param1 / 150;
        if (!param0) {
          LoginPanel.field_D = (param1 << 16) / 150;
          return;
        }
    }

    static {
        int var0 = 0;
        field_c = "Warning! <%0> will win in <%1> turns!";
        field_a = new PcmSample[10][9];
        field_g = new int[4096];
        for (var0 = 0; 4096 > var0; var0++) {
          field_g[var0] = BananarangEvent.evaluatePerlinFade(40960, var0);
        }
        field_f = "Return to Main Menu";
    }
}
