/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TallyExplosionOverlay extends ExplosionTileOverlay {
    static int field_t;
    static PuzzleTile field_s;

    TallyExplosionOverlay(PuzzleTile param0) {
        super((PuzzleTile) null, SharedExplosionResources.field_n, param0, false);
        try {
          this.field_j = false;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "aj.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void drawFadingBoardHintText(int param0, int param1, int param2, int param3, int param4, String param5) {
        BinaryBitmapFont var6 = null;
        RuntimeException var6_ref = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          param3 = param3 + MostCrystalsBonus.field_i;
          var6 = FriendlyFirePenalty.field_l;
          param4 = param4 + MostCrystalsBonus.field_i;
          var7 = param2 + 48 * param3;
          var8 = FriendlyFirePenalty.field_l.lineCount(param5, 148);
          if (param0 != 32293) {
            return;
          }
          var9 = PlayerAndAccountResultSupport.field_a[2].field_s * PlayerAndAccountResultSupport.field_a[2].field_m + (PlayerAndAccountResultSupport.field_a[2].field_t - param4) * 12;
          if (var9 < 0) {
            var9 = -var9;
          }
          var9 = 48 - (param1 * (48 - var9) >> 5);
          if (var9 >= 48) {
            return;
          }
          if (16 > var9) {
            var9 = (15 - var9) * 64 / 16 * 259 + 16760896;
          } else {
            var9 = 262913 * ((-(var9 * 64) + 3008) / 32);
          }
          ((BitmapFont) ((Object) var6)).drawParagraph(param5, 486, -((BitmapFont) ((Object) var6)).field_o + var7 + (18 + (-(var8 * 10) + 10)), 148, 1000, var9, -1, 0, 0, 20);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_14_0 = var6_ref;
          stackIn_14_1 = new StringBuilder().append("aj.P(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final void advanceOverlayAnimation(int param0, int param1, PuzzleTile[][] param2, int param3) {
        try {
          param2[param0][param3] = this.updateTileOverlay(param2, param0, (byte) -118, param3);
          if (param1 != 0) {
            field_t = -100;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "aj.W(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    public static void clearSharedTileReference(int param0) {
        if (param0 <= 6) {
          String var2 = (String) null;
          TallyExplosionOverlay.pollAccountNameCheck(-69, (String) null);
          field_s = null;
          return;
        }
        field_s = null;
    }

    final static AccountServiceResult pollAccountNameCheck(int param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        AccountServiceResult stackIn_6_0 = null;
        Object stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -91 % ((param0 + 46) / 45);
          if (AccountNameCheckStatus.field_b == ResultScenePhase.field_b) {
            return null;
          }
          if (AccountNameCheckStatus.field_b == ValidationStatusWidget.field_P &&
            param1.equals(NameCheckAndPixelEffects.field_h)) {
            AccountNameCheckStatus.field_b = SocketConnector.field_e;
            stackIn_6_0 = AccountNameCheckResultState.field_a;
            return stackIn_6_0;
          }
          NameCheckAndPixelEffects.field_h = param1;
          AccountNameCheckResultState.field_a = null;
          AccountNameCheckStatus.field_b = ResultScenePhase.field_b;
          stackIn_8_0 = null;
          return (AccountServiceResult) (stackIn_8_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_11_0 = var2;
          stackIn_11_1 = new StringBuilder().append("aj.N(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final static boolean shouldDrawStartupScreen(byte param0) {
        int var1 = 31 / ((72 - param0) / 39);
        if (FirstCrystalCountStep.field_j < 20) {
          return true;
        }
        if (!StartupUiState.isStartupUiReady(47)) {
          return true;
        }
        if (0 >= ProgressDialog.field_V) {
          return false;
        }
        if (!AchievementSubmission.isLoginStartupAdvanceEnabled((byte) 117)) {
          return true;
        }
        return false;
    }

    static {
        IntrusiveDeque discarded$0 = new IntrusiveDeque();
        field_s = (PuzzleTile) ((Object) new WallTile(-1, 0));
    }
}
