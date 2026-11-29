/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameCanvasState {
    static Sprite[] field_b;
    static java.awt.Canvas field_c;
    static String field_d;
    static int field_a;

    public static void clearGameCanvasAndSprites(byte param0) {
        field_c = null;
        if (param0 < 101) {
          GameCanvasState.clearFacePriorityCounts(-123);
          field_b = null;
          field_d = null;
          return;
        }
        field_b = null;
        field_d = null;
    }

    final static void clearFacePriorityCounts(int param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = MinerDisturbance.field_ab;
        try {
          var5 = MidiPcmStream.field_V;
          var1 = var5;
          if (param0 != -24322) {
            field_a = 8;
          }
          var2 = 0;
          var3 = var5.length;
          while (var2 < var3) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1_ref), "ef.A(" + param0 + ')');
        }
    }

    static {
        field_d = "The rock blaster: the last word in portable, projectile demolition at an affordable price. Press <img=21> to fire high velocity explosives at your target. It's like dynamite without the waiting. Do not fire at close range.";
        field_a = 0;
    }
}
