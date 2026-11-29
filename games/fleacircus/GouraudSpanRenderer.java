/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GouraudSpanRenderer {
    static String field_b;
    static LoginProtocolState field_c;
    static int[] field_a;
    static int field_d;

    final static void blendHalfRgbGradientSpan(int param0, int param1, int param2, int param3, int param4, byte param5, int param6, int param7, int param8, int[] param9) {
        int[] var10 = null;
        RuntimeException var10_ref = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        RgbSprite[] var17 = null;
        int[] var18 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        var16 = fleas.field_A ? 1 : 0;
        try {
          while (true) {
            param4--;
            if (param4 < 0) {
              if (param5 == -117) {
                return;
              }
              var17 = (RgbSprite[]) null;
              GouraudSpanRenderer.setMembershipSlideshowSprites((byte) 49, (RgbSprite[]) null);
              return;
            }
            var18 = param9;
            var10 = var18;
            var11 = param0;
            var12 = param2;
            var13 = param6;
            var14 = param3;
            var15 = var18[var11] >> 1 & 8355711;
            var10[var11] = (KeyboardSnapshotSupport.bitwiseAnd(33423528, var14) >> 17) + (KeyboardSnapshotSupport.bitwiseAnd(65280, var13 >> 9) + (KeyboardSnapshotSupport.bitwiseAnd(var12, 33423360) >> 1)) + var15;
            param2 = param2 + param8;
            param0++;
            param6 = param6 + param7;
            param3 = param3 + param1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10_ref = decompiledCaughtException;
          stackIn_8_0 = var10_ref;
          stackIn_8_1 = new StringBuilder().append("ue.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',');
          if (param9 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static void setMembershipSlideshowSprites(byte param0, RgbSprite[] param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -119 % ((param0 + 59) / 50);
          WhirlpoolHasher.field_k = param1;
          if (WhirlpoolHasher.field_k == null) {
            return;
          }
          if (param1.length < 3) {
            throw new IllegalArgumentException("");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("ue.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        field_a = null;
        field_b = null;
        field_c = null;
        if (param0 != -6617887) {
          field_d = 21;
        }
    }

    static {
        field_b = "More suggestions";
        field_c = new LoginProtocolState();
        field_d = 4;
        field_a = new int[4];
    }
}
