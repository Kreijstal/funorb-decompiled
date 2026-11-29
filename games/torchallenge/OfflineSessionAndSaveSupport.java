/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OfflineSessionAndSaveSupport {
    static String field_c;
    static int field_b;
    static PlatformTaskDispatcher field_a;
    static boolean[][][] field_d;

    final static void returnFromOfflinePlayToLogin(byte param0) {
        if (!ResourceArchive.field_q) {
          throw new IllegalStateException();
        }
        if (param0 != -88) {
          field_a = (PlatformTaskDispatcher) null;
        }
        TowerAndBossState.field_g = true;
        BufferedSocket.openLoginDialogForOfflineExit(false, (byte) -80);
        WidgetStyleLayer.field_c = 0;
    }

    final static void beginReconnectLogin(byte param0) {
        LoginPanel.resetAccountFlow(126);
        SavedGameLoadRequest.field_m = true;
        StatefulWidgetStyle.field_y = true;
        int var1 = 45 / ((-48 - param0) / 48);
        LoginCredentials.field_b.closeAllDialogs(8389905);
        ReflectionCheckRequest.showLoginProgressDialog((byte) -116, BenefitsAndTileCollisionState.field_g, false);
    }

    final static void mergeSavedGameState(byte[] param0, int param1) {
        int var4 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var5 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 != null &&
            AchievementAndSavedProgressSupport.field_d != null) {
            var2_int = 28;
            if (var2_int <= param0.length &&
              var2_int <= AchievementAndSavedProgressSupport.field_d.length) {
              if (AchievementAndSavedProgressSupport.field_d.length != param0.length) {
                return;
              }
              if (param1 < 6) {
                field_d = (boolean[][][]) null;
              }
              var3 = AchievementAndSavedProgressSupport.field_d.length;
              for (var4 = 0; var4 < var3; var4++) {
                AchievementAndSavedProgressSupport.field_d[var4] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[var4], (int) param0[var4]);
              }
              return;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_18_0 = var2;
          stackIn_18_1 = new StringBuilder().append("vl.C(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = (boolean[][][]) null;
        if (param0 != 0) {
          field_c = (String) null;
        }
        field_c = null;
        field_a = null;
    }

    static {
        field_c = "Enter a password for this account. Try to pick a strong password that can't easily be guessed.";
        field_d = new boolean[][][]{new boolean[][]{new boolean[]{false, false, false, false, false, false}, new boolean[]{false}, new boolean[]{false}, new boolean[]{false, false, false, false, false, false}, new boolean[]{false}, new boolean[]{false}, new boolean[]{false}}, new boolean[][]{new boolean[]{false, false, false, false, false, false}, new boolean[]{false, false, false, false, false}, new boolean[]{true, true, true, true}, new boolean[]{false}, new boolean[]{false}, new boolean[]{false, false, false, false, false, false, false}, new boolean[]{false}}, new boolean[][]{new boolean[]{false, false, false, false, false, false}, new boolean[]{false}, new boolean[]{false}, new boolean[]{false}, new boolean[]{false, false, false, false, false, false}, new boolean[]{false}, new boolean[]{false, false, false, false, false, false}}};
    }
}
