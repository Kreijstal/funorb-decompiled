/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardFrameStateSupport {
    static String field_c;
    static String field_d;
    static int field_e;
    static RgbSprite[] field_b;
    static String field_a;

    static long bitwiseAnd(long param0, long param1) {
        return param0 & param1;
    }

    final static void applyQueuedKeyboardChanges(byte param0) {
        int var2 = 0;
        int var4 = 0;
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        RuntimeException var1_ref = null;
        int var5 = 0;
        var4 = CrazyCrystals.field_B;
        try {
          var1 = GameChatMessage.field_c;
          synchronized (var1) {
            StartupProgressState.field_d = WhirlpoolHasher.field_g;
            RasterClipManager.field_a = RasterClipManager.field_a + 1;
            if (param0 >= -32) {
              return;
            }
            if (CloneableTileOverlay.field_n < 0) {
              var5 = 0;
              var2 = var5;
              while (var5 < 112) {
                MusicPatchEnvelope.field_k[var5] = false;
                var5++;
              }
              CloneableTileOverlay.field_n = ContentTransitionDialog.field_Z;
            } else {
              while (CloneableTileOverlay.field_n != ContentTransitionDialog.field_Z) {
                var2 = MusicPatchNode.field_n[ContentTransitionDialog.field_Z];
                ContentTransitionDialog.field_Z = 127 & ContentTransitionDialog.field_Z + 1;
                if (var2 < 0) {
                  MusicPatchEnvelope.field_k[~var2] = false;
                  continue;
                }
                MusicPatchEnvelope.field_k[var2] = true;
              }
            }
            WhirlpoolHasher.field_g = LabeledWidgetContainer.field_A;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = (RuntimeException) (Object) decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1_ref), "ao.C(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_b = null;
        field_d = null;
        field_a = null;
        int var1 = 5 / ((param0 - 19) / 62);
    }

    static {
        field_d = "The object of this game is to collect all the crystals. Use the arrow keys to move.";
        field_c = "Name is available";
        field_a = "Data server full or too many connections from your address. Please try again in a few minutes.";
    }
}
