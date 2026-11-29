/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FixedPointTrigSupport {
    static double[][] field_a;
    static LevelRun field_b;

    public static void clearStaticReferences(int param0) {
        field_a = (double[][]) null;
        if (param0 != -1674) {
          return;
        }
        field_b = null;
    }

    final static void initializeTextureTrigTables(int param0) {
        int var1_int = 0;
        double var2 = 0.0;
        int var4 = Torquing.field_u;
        if (param0 != 14837) {
          return;
        }
        try {
          if (null == SingleChildWidgetContainer.field_x ||
            null == IntroAndMenuResources.field_d) {
            SingleChildWidgetContainer.field_x = new int[256];
            IntroAndMenuResources.field_d = new int[256];
            for (var1_int = 0; 256 > var1_int; var1_int++) {
              var2 = 6.283185307179586 * ((double)var1_int / 255.0);
              SingleChildWidgetContainer.field_x[var1_int] = (int)(4096.0 * Math.sin(var2));
              IntroAndMenuResources.field_d[var1_int] = (int)(Math.cos(var2) * 4096.0);
            }
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "ie.D(" + param0 + ')');
        }
    }

    final static double[] getScaledTriangleContact(int param0, int param1, int param2, double[] param3, int param4, int param5, int param6, int param7, int param8, int param9, byte param10) {
        int var11_int = 0;
        RuntimeException var11 = null;
        double[] stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var11_int = 88 % ((51 - param10) / 58);
          stackIn_1_0 = TriangleContactSupport.findClosestTriangleContact(param9 * 100, param0, param1 * 100, 100 * param6, param2 * 100, param5 * 100, (byte) -42, param4, param8, param3, param7 * 100);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var11 = decompiledCaughtException;
          stackIn_4_0 = var11;
          stackIn_4_1 = new StringBuilder().append("ie.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(')').toString());
        }
    }

    static int bitwiseAnd(int param0, int param1) {
        return param0 & param1;
    }

    static {
        field_a = new double[8][3];
    }
}
