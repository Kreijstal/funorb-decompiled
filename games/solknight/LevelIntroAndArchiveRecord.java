/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelIntroAndArchiveRecord extends IntrusiveNode {
    static int field_i;
    int[] field_h;
    static String field_j;
    int field_k;

    public static void clearDeclaredStaticReferences(int param0) {
        field_j = null;
        if (param0 != -13) {
          field_j = (String) null;
        }
    }

    final static void configureMenuItemsAndLayout(int param0, int[] param1, int param2, byte param3, int param4, int param5, int param6) {
        int var11 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        BinaryBitmapFont var9 = null;
        int[] var10_ref_int__ = null;
        int var10 = 0;
        int var12 = 0;
        String var13 = null;
        int var14 = 0;
        int var15 = 0;
        var15 = SolKnight.field_L ? 1 : 0;
        try {
          NetworkGameClient.field_s[param5] = param1;
          var8 = 116 / ((-78 - param3) / 48);
          var7_int = 0;
          var9 = BufferedSocket.field_b;
          var10_ref_int__ = param1;
          for (var11 = 0; var10_ref_int__.length > var11; var11++) {
            var12 = var10_ref_int__[var11];
            var13 = AlphaWidgetContainer.field_I[var12];
            if (var13 == null) {
              var13 = "ERROR: missing text";
            }
            if (var12 != 12 &&
              var12 != 13) {
              var14 = var9.stringWidth(var13);
              if (var14 > var7_int) {
                var7_int = var14;
              }
            } else {
              var14 = 9 + (LoginCredentialType.field_a + 64);
              if (var7_int < var14) {
                var7_int = var14;
              }
            }
          }
          var10 = var7_int + 20 >> 1;
          EmailLoginCredentials.field_a[param5] = 320 - var10;
          LoginPanel.field_P[param5] = 320 + var10;
          AccountAndGameInputState.field_i[param5] = param4;
          SingleChildWidgetContainer.field_F[param5] = param0;
          if (param5 != 2) {
            return;
          }
          if (UsernameLoginCredentials.isGuestSessionMode(507)) {
            AccountAndGameInputState.field_i[param5] = 399;
            return;
          }
          EmailLoginCredentials.field_a[param5] = 30;
          LoginPanel.field_P[param5] = LoginPanel.field_P[param5] + 580;
          AccountAndGameInputState.field_i[param5] = 399;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_23_0 = var7;
          stackIn_23_1 = new StringBuilder().append("fj.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final static void openRegistrationLoginPanel(byte param0) {
        if (!RegistrationAndAchievementState.field_b) {
          throw new IllegalStateException();
        }
        if (null != AccountAndGameInputState.field_e) {
          AccountAndGameInputState.field_e.closeDialog(true);
        }
        String var1 = StandardContentDialog.getLoginPrefillIdentifier(-74);
        if (param0 >= 26) {
          ClientException.field_a = new LoginPanel(var1, (String) null, true, false, false);
          AccountControlsAndOrbCoinResources.field_b.showDialog(ContentTransitionDialog.field_cb, 125);
          ContentTransitionDialog.field_cb.replaceContent(-3399, ClientException.field_a);
          ContentTransitionDialog.field_cb.finishResize(true);
          return;
        }
    }

    private LevelIntroAndArchiveRecord() throws Throwable {
        throw new Error();
    }

    static {
        field_j = "Asteroids Approaching <%0><br>Level <%1><br>Get Ready!";
    }
}
