/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntroAnimationState {
    static IndexedSprite field_c;
    static String field_a;
    static boolean field_b;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 <= 54) {
          return;
        }
        field_c = null;
    }

    final static void sendAchievementStateRequest(boolean param0, int param1) {
        IsaacPacketBuffer var2 = OutgoingPacketState.field_d;
        var2.writeCipheredOpcode(-40, param1);
        if (param0) {
          field_c = (IndexedSprite) null;
        }
        var2.writeByte(90, 1);
        var2.writeByte(90, 2);
    }

    final static Sprite createSolidSquareSprite(byte param0, int param1, int param2) {
        int var4 = 0;
        int var5 = Torquing.field_u;
        Sprite var6 = new Sprite(param2, param2);
        Sprite var3 = var6;
        for (var4 = 0; var4 < var3.field_y.length; var4++) {
          var6.field_y[var4] = param1;
        }
        if (param0 >= -85) {
          IntroAnimationState.clearStaticReferences((byte) -13);
        }
        return var3;
    }

    final static int computeContactForceResponse(double[] param0, double[] param1, int param2, double[] param3, double param4, double param5, double[] param6, boolean param7, double[] param8, int param9) {
        int var12_int = 0;
        int stackIn_8_0 = 0;
        int stackIn_14_0 = 0;
        double stackIn_21_0 = 0.0;
        double stackIn_22_1 = 0.0;
        int stackIn_41_0 = 0;
        RuntimeException stackIn_44_0 = null;
        StringBuilder stackIn_44_1 = null;
        String stackIn_45_2 = null;
        StringBuilder stackIn_47_1 = null;
        String stackIn_48_2 = null;
        StringBuilder stackIn_50_1 = null;
        String stackIn_51_2 = null;
        StringBuilder stackIn_53_1 = null;
        String stackIn_54_2 = null;
        StringBuilder stackIn_56_1 = null;
        String stackIn_57_2 = null;
        RuntimeException decompiledCaughtException = null;
        double var12_double = 0.0;
        RuntimeException var12 = null;
        double[] var13 = null;
        int var14 = 0;
        double var15 = 0.0;
        double var17 = 0.0;
        double var19 = 0.0;
        double var21 = 0.0;
        double var23 = 0.0;
        int var25 = 0;
        int var14Lifetime1;
        double var15Lifetime1;
        var25 = Torquing.field_u;
        try {
          for (var12_int = 0; var12_int < 3; var12_int++) {
            var13 = param3;
            param1[var12_int] = 0.0;
            var14 = var12_int;
            var13[var14] = 0.0;
          }
          var12_double = param6[3];
          if (!(0.0001 > Math.abs(var12_double - param5))) {
            if (!(Math.abs(var12_double) <= param5)) {
              stackIn_14_0 = 0;
              return stackIn_14_0;
            }
            var14Lifetime1 = 1;
          } else {
            var15 = VectorMath3D.dotProduct3(param6, 6, param0, 3);
            if (1e-10 > Math.abs(var15)) {
              var14Lifetime1 = 2;
            } else {
              if (var15 > 0.0) {
                stackIn_8_0 = 0;
                return stackIn_8_0;
              }
              var14Lifetime1 = 1;
            }
          }
          RasterStateStack.field_b[2] = IntrusiveDequeCursor.field_d[2] + param8[2];
          RasterStateStack.field_b[1] = IntrusiveDequeCursor.field_d[1] + param8[1];
          RasterStateStack.field_b[0] = IntrusiveDequeCursor.field_d[0] + param8[param2];
          var15Lifetime1 = 0.4 * param5 * param5;
          var17 = -VectorMath3D.dotProduct3(RasterStateStack.field_b, 0, param6, 6);
          var19 = param6[5] * var17;
          VectorMath3D.crossProductSecondByFirst(param0, 10, param6, 6, HashNoiseTextureOperation.field_t, 0);
          if (var14Lifetime1 != 1) {
            HashNoiseTextureOperation.field_t[0] = param0[3] - param5 * HashNoiseTextureOperation.field_t[0];
            HashNoiseTextureOperation.field_t[2] = param0[5] - param5 * HashNoiseTextureOperation.field_t[2];
            if (var19 < 0.0) {
              var19 = 0.0;
            }
            HashNoiseTextureOperation.field_t[1] = -(HashNoiseTextureOperation.field_t[1] * param5) + param0[4];
            if (!(VectorMath3D.dotProduct3(HashNoiseTextureOperation.field_t, 0, HashNoiseTextureOperation.field_t, 0) < 1e-14)) {
              var21 = VectorMath3D.dotProduct3(HashNoiseTextureOperation.field_t, 0, HashNoiseTextureOperation.field_t, 0);
              var23 = 3.5 * (var19 * param4);
              if (var21 < var23 * var23) {
                var19 = var19 * (Math.sqrt(var21) / var23);
              }
            } else {
              HashNoiseTextureOperation.field_t[0] = 1.0;
              var19 = 0.0;
            }
            if (param7) {
              var17 = var17 + 2400.0;
              var14Lifetime1 = 3;
            }
          } else {
            if (DirectionalLightingTextureOperation.field_y[param9]) {
              var19 = 0.0;
            }
            var21 = VectorMath3D.dotProduct3(param6, 6, param0, 3);
            HashNoiseTextureOperation.field_t[1] = param0[4] - var21 * param6[7] - param5 * HashNoiseTextureOperation.field_t[1];
            stackIn_21_0 = var21;
            if (!(-3.0 > var21 * param6[4])) {
              stackIn_22_1 = 0.0;
            } else {
              stackIn_22_1 = param6[4];
            }
            var23 = stackIn_21_0 * -(stackIn_22_1 + 1.0) / param4;
            HashNoiseTextureOperation.field_t[0] = -(HashNoiseTextureOperation.field_t[0] * param5) + (-(param6[6] * var21) + param0[3]);
            HashNoiseTextureOperation.field_t[2] = -(HashNoiseTextureOperation.field_t[2] * param5) + (-(param6[8] * var21) + param0[5]);
            if (0.0 > var19) {
              var19 = -var19;
            }
            if (VectorMath3D.dotProduct3(HashNoiseTextureOperation.field_t, 0, HashNoiseTextureOperation.field_t, 0) < 1e-14) {
              HashNoiseTextureOperation.field_t[1] = RasterStateStack.field_b[1] + var17 * param6[7];
              HashNoiseTextureOperation.field_t[0] = param6[6] * var17 + RasterStateStack.field_b[0];
              HashNoiseTextureOperation.field_t[2] = param6[8] * var17 + RasterStateStack.field_b[2];
              if (1e-14 > VectorMath3D.dotProduct3(HashNoiseTextureOperation.field_t, 0, HashNoiseTextureOperation.field_t, 0)) {
                var19 = 0.0;
                HashNoiseTextureOperation.field_t[0] = 1.0;
              }
            }
            var17 = var17 + var23;
          }
          VectorMath3D.normalizeVector3(HashNoiseTextureOperation.field_t, 0);
          HashNoiseTextureOperation.field_t[2] = HashNoiseTextureOperation.field_t[2] * -var19;
          HashNoiseTextureOperation.field_t[0] = HashNoiseTextureOperation.field_t[0] * -var19;
          HashNoiseTextureOperation.field_t[1] = HashNoiseTextureOperation.field_t[1] * -var19;
          param3[1] = HashNoiseTextureOperation.field_t[1] + param6[7] * var17;
          param3[2] = HashNoiseTextureOperation.field_t[2] + var17 * param6[8];
          param3[0] = HashNoiseTextureOperation.field_t[0] + param6[6] * var17;
          VectorMath3D.crossProductSecondByFirst(param6, 6, HashNoiseTextureOperation.field_t, 0, param1, 0);
          param1[2] = param1[2] * (-param5 / var15Lifetime1);
          param1[0] = param1[0] * (-param5 / var15Lifetime1);
          param1[1] = param1[1] * (-param5 / var15Lifetime1);
          stackIn_41_0 = var14Lifetime1;
          return stackIn_41_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var12 = decompiledCaughtException;
          stackIn_44_0 = var12;
          stackIn_44_1 = new StringBuilder().append("hj.B(");
          if (param0 == null) {
            stackIn_45_2 = "null";
          } else {
            stackIn_45_2 = "{...}";
          }
          stackIn_47_1 = ((StringBuilder) (Object) stackIn_44_1).append(stackIn_45_2).append(',');
          if (param1 == null) {
            stackIn_48_2 = "null";
          } else {
            stackIn_48_2 = "{...}";
          }
          stackIn_50_1 = ((StringBuilder) (Object) stackIn_47_1).append(stackIn_48_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_51_2 = "null";
          } else {
            stackIn_51_2 = "{...}";
          }
          stackIn_53_1 = ((StringBuilder) (Object) stackIn_50_1).append(stackIn_51_2).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_54_2 = "null";
          } else {
            stackIn_54_2 = "{...}";
          }
          stackIn_56_1 = ((StringBuilder) (Object) stackIn_53_1).append(stackIn_54_2).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_57_2 = "null";
          } else {
            stackIn_57_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_56_1).append(stackIn_57_2).append(',').append(param9).append(')').toString());
        }
    }

    static {
        field_a = "Unfortunately your configuration doesn't support fullscreen mode.";
        field_b = false;
    }
}
