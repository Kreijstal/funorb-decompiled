/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailQueryAndPieceConnectionSupport {
    static float[][] field_f;
    static int field_b;
    static HuffmanDecoder field_d;
    static int field_e;
    static DiskCacheWorker field_c;
    static int[] field_a;

    final static Sprite[] createThinBorderNineSlice(int param0, int param1, int param2, int param3, int param4) {
        int var5 = -68 / ((-34 - param2) / 37);
        return ArchiveSourceManager.createBorderedNineSlice(param0, 3, param3, 1, param4, param1, 1, 1, true);
    }

    final static EmailAvailabilityQuery getOrRefreshEmailQuery(int param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        EmailAvailabilityQuery stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (EmailQueryState.field_a.isComplete(0) &&
            !param1.equals(EmailQueryState.field_a.getEmailAddress(true))) {
            EmailQueryState.field_a = ProxySocketConnector.createAvailabilityQuery(29, param1);
          }
          var2_int = 9 / ((param0 - 35) / 62);
          stackIn_4_0 = EmailQueryState.field_a;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("jc.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void connectPuzzlePieces(PuzzlePiece param0, byte param1, PuzzlePiece param2) {
        int var3_int = 0;
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        int fieldTemp$3 = 0;
        PuzzlePiece stackIn_19_0 = null;
        PuzzlePiece stackIn_19_1 = null;
        RuntimeException stackIn_48_0 = null;
        StringBuilder stackIn_48_1 = null;
        String stackIn_49_2 = null;
        StringBuilder stackIn_51_1 = null;
        String stackIn_52_2 = null;
        RuntimeException decompiledCaughtException = null;
        PuzzlePiece[] var3 = null;
        PuzzlePieceConnection var3_ref = null;
        RuntimeException var3_ref2 = null;
        int var4 = 0;
        PuzzlePiece[] var5 = null;
        PuzzlePieceConnection var6 = null;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          for (var3_int = 0; var3_int < param2.field_m; var3_int++) {
            if (param0 == param2.field_o[var3_int]) {
              return;
            }
          }
          if (param2.field_w == 4) {
            return;
          }
          if (4 == param0.field_w) {
            if (5 != param2.field_w &&
              !(param2.field_v * param2.field_v + param2.field_D * param2.field_D < 0.009999999776482582f)) {
              if (param0.field_p != param2.field_l) {
                param2.field_D = param2.field_D - 0.0010000000474974513f * param2.field_D;
                param2.field_v = param2.field_v - param2.field_v * 0.0010000000474974513f;
              }
              return;
            }
            if (param0.field_w == 4 &&
              param0.field_o.length == param0.field_m) {
              var5 = new PuzzlePiece[param0.field_m + 6];
              var3 = var5;
              ArrayBlockSupport.copyObjectRange(param0.field_o, 0, var5, 0, param0.field_m);
              param0.field_o = var3;
            }
            if (param2.field_w == 5) {
              stackIn_19_0 = (PuzzlePiece) (param0);
              stackIn_19_1 = (PuzzlePiece) (param2);
              stackIn_19_0.field_p = stackIn_19_1.field_l;
            }
            fieldTemp$0 = param2.field_m;
            param2.field_m = param2.field_m + 1;
            param2.field_o[fieldTemp$0] = param0;
            fieldTemp$1 = param0.field_m;
            param0.field_m = param0.field_m + 1;
            param0.field_o[fieldTemp$1] = param2;
            param2.field_v = 0.0f;
            param2.field_D = 0.0f;
            param2.field_x = true;
            return;
          }
          if (param1 >= -88) {
            EmailQueryAndPieceConnectionSupport.createThinBorderNineSlice(117, 85, 82, 12, -45);
          }
          if (2 != param0.field_w &&
            param0.field_w != 3) {
            fieldTemp$2 = param2.field_m;
            param2.field_m = param2.field_m + 1;
            param2.field_o[fieldTemp$2] = param0;
            fieldTemp$3 = param0.field_m;
            param0.field_m = param0.field_m + 1;
            param0.field_o[fieldTemp$3] = param2;
            if (!AccountFormTextValue.field_b.isEmpty(11253)) {
              var6 = (PuzzlePieceConnection) (AccountFormTextValue.field_b.removeLast(4011));
              var3_ref = var6;
              var6.setConnectedPieces(-1, param2, 32.0f, param0);
            } else {
              var3_ref = new PuzzlePieceConnection(param2, param0, 32.0f);
            }
            ArchiveProvider.field_a.addFirst(-8212, var3_ref);
            if (param0.field_w == 0) {
              LoginCredentials.playMonkeyHitSound(true);
            } else {
              if (param2.field_w == 0) {
                LoginCredentials.playMonkeyHitSound(true);
              } else {
                TextLineMetrics.playCoconutHitSound(-127);
              }
            }
            if (param0.field_l != param2.field_l) {
              return;
            }
            param2.field_F = param2.field_F + 1;
            param0.field_F = param0.field_F + 1;
            GameMenuAndGuestPlaySupport.field_d = true;
            return;
          }
          if (3 == param0.field_w) {
            param0.field_n = 1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref2 = decompiledCaughtException;
          stackIn_48_0 = var3_ref2;
          stackIn_48_1 = new StringBuilder().append("jc.A(");
          if (param0 == null) {
            stackIn_49_2 = "null";
          } else {
            stackIn_49_2 = "{...}";
          }
          stackIn_51_1 = ((StringBuilder) (Object) stackIn_48_1).append(stackIn_49_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_52_2 = "null";
          } else {
            stackIn_52_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_48_0), ((StringBuilder) (Object) stackIn_51_1).append(stackIn_52_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_d = null;
        if (param0 != 336) {
          return;
        }
        field_f = (float[][]) null;
        field_a = null;
    }

    final static void decreaseSoundEffectVolume(int param0) {
        if (DistortionFalloffTables.field_e > 32) {
          SoundEffectsAndAccountTextSupport.setSoundEffectVolume(256, -32 + DistortionFalloffTables.field_e);
        } else {
          SoundEffectsAndAccountTextSupport.setSoundEffectVolume(256, 0);
        }
        int var1 = -54 / ((65 - param0) / 61);
    }

    static {
        field_f = new float[][]{new float[]{80.0f, 299.0f}, new float[]{128.0f, 311.0f}, new float[]{162.0f, 345.0f}, new float[]{208.0f, 345.0f}, new float[]{239.0f, 340.0f}, new float[]{284.0f, 339.0f}, new float[]{315.0f, 350.0f}, new float[]{370.0f, 344.0f}, new float[]{402.0f, 343.0f}, new float[]{466.0f, 351.0f}, new float[]{497.0f, 342.0f}, new float[]{547.0f, 336.0f}};
    }
}
