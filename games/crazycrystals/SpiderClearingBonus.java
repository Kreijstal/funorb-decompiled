/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpiderClearingBonus extends ScoreModifier {
    static String field_j;
    static String field_g;
    static String field_h;
    static String field_i;
    static int[] field_k;

    final static void initializeLogoSpecularTable(boolean param0) {
        int var1_int = 0;
        double var2 = 0.0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var1_intLifetime1;
        var4 = CrazyCrystals.field_B;
        try {
          RasterViewport.syncRasterClip();
          if (!param0) {
            return;
          }
          DebouncedFieldValidator.field_c = 11;
          NanoFrameTimer.field_h = new int[260];
          for (var1_int = 0; 256 > var1_int; var1_int++) {
            var2 = 15.0;
            NanoFrameTimer.field_h[var1_int] = (int)(Math.pow((double)((float)var1_int / 256.0f), var2) * 255.0);
          }
          var5 = 256;
          var1_intLifetime1 = var5;
          while (var5 < NanoFrameTimer.field_h.length) {
            NanoFrameTimer.field_h[var5] = 255;
            var5++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "fh.D(" + param0 + ')');
        }
    }

    SpiderClearingBonus(String param0, int param1, int param2, int param3) {
        super(param0, param1, param2, param3);
    }

    final static void sleepMillis(boolean param0, long param1) {
        if (0L >= param1) {
          return;
        }
        if (!param0) {
          field_j = (String) null;
          if (0L == param1 % 10L) {
            ThreadSleepSupport.sleepIgnoringInterrupts((byte) -98, -1L + param1);
            ThreadSleepSupport.sleepIgnoringInterrupts((byte) 6, 1L);
          } else {
            ThreadSleepSupport.sleepIgnoringInterrupts((byte) 112, param1);
            return;
          }
          return;
        }
        if (0L == param1 % 10L) {
          ThreadSleepSupport.sleepIgnoringInterrupts((byte) -98, -1L + param1);
          ThreadSleepSupport.sleepIgnoringInterrupts((byte) 6, 1L);
        } else {
          ThreadSleepSupport.sleepIgnoringInterrupts((byte) 112, param1);
          return;
        }
    }

    public static void clearStaticReferences(int param0) {
        field_k = null;
        int var1 = -112 / ((70 - param0) / 52);
        field_i = null;
        field_g = null;
        field_h = null;
        field_j = null;
    }

    final int countPlayerApplications(int param0, byte param1) {
        int var3 = 77 % ((55 - param1) / 50);
        return (1 << param0 & ModalDialogHost.field_B) != 0 ? 1 : 0;
    }

    static {
        field_j = "This is one of you.";
        field_h = "Password: ";
        field_g = "Player names can be up to 12 letters, numbers and underscores";
        field_k = new int[8192];
    }
}
