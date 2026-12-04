/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayModeCatalog {
    static int field_a;

    final static DisplayMode[] enumerateDisplayModes(PlatformTaskDispatcher param0, byte param1) {
        int var5 = 0;
        DisplayMode[] stackIn_3_0 = null;
        DisplayMode[] stackIn_10_0 = null;
        DisplayMode[] stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int[] var3 = null;
        DisplayMode[] var4 = null;
        DisplayMode var6 = null;
        int var7 = 0;
        PlatformTaskDispatcher var8 = null;
        PlatformTask var9 = null;
        int[] var10 = null;
        int[] var11 = null;
        var7 = CrazyCrystals.field_B;
        try {
          if (!param0.isFullscreenAvailable(5)) {
            stackIn_3_0 = new DisplayMode[]{};
            return stackIn_3_0;
          }
          var9 = param0.requestDisplayModes((byte) -116);
          while (var9.status == 0) {
            SpiderClearingBonus.sleepMillis(true, 10L);
          }
          if (var9.status == 2) {
            stackIn_10_0 = new DisplayMode[]{};
            return stackIn_10_0;
          }
          var11 = (int[]) (var9.result);
          var10 = var11;
          var3 = var10;
          var4 = new DisplayMode[var11.length >> 2];
          if (param1 <= 13) {
            var8 = (PlatformTaskDispatcher) null;
            DisplayModeCatalog.enumerateDisplayModes((PlatformTaskDispatcher) null, (byte) -59);
          }
          for (var5 = 0; var5 < var4.length; var5++) {
            var6 = new DisplayMode();
            var4[var5] = var6;
            var6.field_i = var3[var5 << 2];
            var6.field_g = var3[(var5 << 2) + 1];
            var6.field_b = var3[2 + (var5 << 2)];
            var6.field_e = var3[3 + (var5 << 2)];
          }
          stackIn_17_0 = var4;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_20_0 = var2;
          stackIn_20_1 = new StringBuilder().append("ri.A(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
    }
}
