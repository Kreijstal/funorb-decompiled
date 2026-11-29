/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CombatAndConnectionResources {
    static double field_c;
    static String field_a;
    static String field_d;
    static PcmSample field_b;

    public static void clearStaticReferences(byte param0) {
        int var1 = -40 / ((-70 - param0) / 52);
        field_b = null;
        field_a = null;
        field_d = null;
    }

    final static void drawHudMessages(int param0) {
        int var1_int = 0;
        int var3 = 0;
        BinaryBitmapFont stackIn_10_0 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        BinaryBitmapFont var2 = null;
        var3 = Confined.field_J ? 1 : 0;
        try {
          var1_int = 0;
          if (param0 != -11) {
            return;
          }
          while (var1_int < 10) {
            if (AccountFormAndClientSupport.field_d[var1_int] != null) {
              if ((ProgressPromptAndTextSupport.field_a & 1 << var1_int) == 0) {
                stackIn_10_0 = WidgetAppearance.field_a;
              } else {
                stackIn_10_0 = TunnelCamera.field_I;
              }
              var2 = stackIn_10_0;
              var2.drawString(AccountFormAndClientSupport.field_d[var1_int], TextLayout.field_d[var1_int], HudAndOverlayLayoutResources.field_g[var1_int] >> 4, 16777215, -1);
            }
            var1_int++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var1), "ne.B(" + param0 + ')');
        }
    }

    static {
        field_c = Math.atan2(1.0, 0.0);
        field_a = "Homing energy weapons";
        field_d = "Connection restored.";
    }
}
