/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelSelectionAndSoundState {
    static long[] field_l;
    static boolean field_b;
    static int field_j;
    static Sprite field_c;
    static String field_k;
    static LevelEntity field_f;
    static long field_i;
    static boolean field_d;
    static String field_a;
    static int field_g;
    static PcmSample[] field_h;
    static boolean field_e;

    final static void setAppletStartupMarker(byte param0, java.applet.Applet param1) {
        String var2 = null;
        String var3 = null;
        long var4 = 0L;
        try {
          IsaacRandom.field_d = true;
          var2 = "tuhstatbut";
          var3 = "rvnadlm";
          if (param0 <= 114) {
            field_g = 35;
          }
          var4 = -1L;
          WhirlpoolAndBrowserSupport.writeBrowserCookie(var4, var3, param1, var2, 0);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "cj.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static int getHighestAvailableTower(int param0) {
        int var2 = 0;
        int var1_int = 0;
        int var3 = 0;
        int stackIn_3_0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          var1_int = 0;
          if (param0 <= 79) {
            stackIn_3_0 = -73;
            return stackIn_3_0;
          }
          for (var2 = 1; 6 > var2; var2++) {
            if (IsaacPacketBuffer.field_s[OverlayLayoutState.field_b][var2]) {
              var1_int = var2;
            }
          }
          if (PasswordValidator.field_p &&
            AccountAndRankingSupport.field_h) {
            GameProgressAndPlayerNameSupport.field_f = GameProgressAndPlayerNameSupport.field_f + 128;
            var1_int = 5;
            HighscoreQuery.field_z = HighscoreQuery.field_z + 64;
          }
          stackIn_15_0 = var1_int;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "cj.B(" + param0 + ')');
        }
    }

    public static void resetStaticState(int param0) {
        field_l = null;
        field_k = null;
        field_a = null;
        field_c = null;
        field_h = null;
        field_f = null;
        if (param0 != 0) {
          field_j = -32;
        }
    }

    static {
        field_l = new long[32];
        field_b = false;
        field_j = 0;
        field_k = "Just play";
        field_a = "Unfortunately your configuration doesn't support fullscreen mode.";
        field_i = 20000000L;
        field_h = new PcmSample[13];
        field_e = true;
    }
}
