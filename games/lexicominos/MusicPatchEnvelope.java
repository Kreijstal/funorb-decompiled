/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchEnvelope {
    int field_d;
    byte[] field_c;
    int field_e;
    int field_b;
    static FieldValidationState field_a;
    int field_l;
    int field_h;
    int field_k;
    byte[] field_g;
    static int field_i;
    int field_j;
    static long field_f;

    final static int findOverlayOptionAt(int param0, int param1, int param2) {
        int var3_int = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_10_0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var8 = Lexicominos.field_L ? 1 : 0;
        try {
          var3_int = 0;
          if (param1 != 29532) {
            field_a = (FieldValidationState) null;
          }
          var4 = ClientTimingSupport.field_c;
          while (MouseWheelInput.field_g.length > var3_int) {
            var5 = AccountTextSupport.field_a[var3_int];
            if (var5 >= 0) {
              var6 = FullscreenStatusDialog.measureMenuTextWidth(MouseWheelInput.field_g[var3_int], true, 0);
              var4 = var4 + DisplayMode.field_l;
              var7 = -(var6 >> 1) + CrossfadingMidiPcmStream.field_D;
              if (HighScoreTable.isPointInsideRectangle(param2, (FullscreenFrameSupport.field_b << 1) + CheckboxLabelPainter.field_g, var4, var6 + (AppletRuntimeResources.field_e << 1), param0, true, -AppletRuntimeResources.field_e + var7)) {
                stackIn_10_0 = var5;
                return stackIn_10_0;
              }
              var4 = var4 + (CheckboxLabelPainter.field_g + (FullscreenFrameSupport.field_b << 1) + DisplayMode.field_l);
            } else {
              var4 = var4 + SocialContactEntry.field_fb;
            }
            var3_int++;
          }
          stackIn_15_0 = -1;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var3), "rc.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 870040769) {
          field_a = (FieldValidationState) null;
        }
    }

    static {
        field_a = new FieldValidationState();
    }
}
