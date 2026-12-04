/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PitHazardTutorialState {
    static long field_b;
    static String field_a;

    final static DisplayMode[] enumerateDisplayModes(byte param0, PlatformTaskDispatcher param1) {
        DisplayMode[] stackIn_4_0 = null;
        DisplayMode[] stackIn_10_0 = null;
        DisplayMode[] stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int[] var3 = null;
        DisplayMode[] var4 = null;
        int var5 = 0;
        DisplayMode var6 = null;
        int var7 = 0;
        PlatformTask var8 = null;
        int[] var9 = null;
        int[] var10 = null;
        var7 = BachelorFridge.field_y;
        try {
          if (!param1.isFullscreenAvailable(34)) {
            stackIn_4_0 = new DisplayMode[]{};
            return stackIn_4_0;
          }
          var8 = param1.requestDisplayModes(-1);
          while (0 == var8.status) {
            DisplayNameSelectionPanel.sleepMillis(false, 10L);
          }
          if (2 == var8.status) {
            stackIn_10_0 = new DisplayMode[]{};
            return stackIn_10_0;
          }
          var10 = (int[]) (var8.result);
          var9 = var10;
          var3 = var9;
          var4 = new DisplayMode[var10.length >> 2];
          var5 = 0;
          if (param0 >= -31) {
            field_a = (String) null;
          }
          while (var4.length > var5) {
            var6 = new DisplayMode();
            var4[var5] = var6;
            var6.field_d = var3[var5 << 2];
            var6.field_e = var3[1 + (var5 << 2)];
            var6.field_a = var3[(var5 << 2) + 2];
            var6.field_b = var3[3 + (var5 << 2)];
            var5++;
          }
          stackIn_16_0 = var4;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_19_0 = var2;
          stackIn_19_1 = new StringBuilder().append("we.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    public static void releaseStatics(byte param0) {
        field_a = null;
        if (param0 < -122) {
          return;
        }
        field_a = (String) null;
    }

    static {
        field_a = "Falling into a pit means instant death for the creature! Take great care not to slip and fall, or be pushed!";
    }
}
