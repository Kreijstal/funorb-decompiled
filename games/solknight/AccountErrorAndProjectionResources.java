/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountErrorAndProjectionResources {
    static int[] field_a;

    final static AccountServiceResult createAccountErrorResult(int param0, boolean param1, String param2) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        AccountServiceResult stackIn_2_0 = null;
        AccountServiceResult stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new AccountServiceResult(false);
          var3.message = param2;
          var3.statusCode = param0;
          if (param1) {
            stackIn_4_0 = var3;
            return stackIn_4_0;
          }
          stackIn_2_0 = (AccountServiceResult) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_7_0 = var3_ref;
          stackIn_7_1 = new StringBuilder().append("mh.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void resetFrameTimingHistory(int param0) {
        int var2 = SolKnight.field_L ? 1 : 0;
        int var1_intLifetime1;
        GameAssetsAndFrameTimerState.field_e.resetTiming(-10158);
        int var1_int = 0;
        if (param0 != 8192) {
          return;
        }
        try {
          while (var1_int < 32) {
            AccountFeedbackAndFrameHistory.field_c[var1_int] = 0L;
            var1_int++;
          }
          for (var1_intLifetime1 = 0; var1_intLifetime1 < 32; var1_intLifetime1++) {
            FrameHistoryAndPlayfieldResources.field_d[var1_intLifetime1] = 0L;
          }
          FrameTimingAndPopupResources.field_b = 0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "mh.D(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 < 90) {
          return;
        }
        field_a = null;
    }

    final static Sprite loadFirstRgbSpriteById(boolean param0, Archive param1, int param2, int param3) {
        RuntimeException var4 = null;
        Object stackIn_4_0 = null;
        Sprite stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            field_a = (int[]) null;
          }
          if (SoundLoadingAndRankingState.decodeSpriteSheetFromArchive(108, param3, param2, param1)) {
            stackIn_6_0 = AccountServiceAndBytePoolSupport.createFirstDecodedRgbSprite(0);
            return stackIn_6_0;
          }
          stackIn_4_0 = null;
          return (Sprite) (stackIn_4_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("mh.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_a = new int[8192];
    }
}
