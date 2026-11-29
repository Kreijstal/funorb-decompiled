/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class FullscreenOverlayInput {
    static AccountServiceResult field_b;
    static java.math.BigInteger field_a;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != -6) {
          FullscreenOverlayInput.pollFullscreenOverlayAction(false);
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static int pollFullscreenOverlayAction(boolean param0) {
        int stackIn_25_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        long var4 = 0L;
        int var6 = 0;
        int var7 = 0;
        var7 = Torquing.field_u;
        try {
          var1_int = param0 ? 1 : 0;
          var2 = 0;
          while (NanoFrameTimer.pollKeyEvent((byte) -13)) {
            DottedFocusRenderer.field_g.handleVerticalNavigation(0);
            if (DottedFocusRenderer.field_g.isClickOrConfirmRequested((byte) -60)) {
              var1_int = 1;
            }
            if (UsernameLoginCredentials.field_f != 13) {
              continue;
            }
            var2 = 1;
          }
          DottedFocusRenderer.field_g.updatePointerSelection(true, ShapeRasterState.findOverlayOptionAt(16452, NoisePermutationEntry.field_t, QuickChatParameterKind.field_e), ShapeRasterState.findOverlayOptionAt(16452, NormalMapTextureOperation.field_s, IntrusiveDequeCursor.field_c));
          if (DottedFocusRenderer.field_g.isClickOrConfirmRequested((byte) -60)) {
            var1_int = 1;
          }
          var3 = 0;
          if (var1_int != 0 &&
            0 <= DottedFocusRenderer.field_g.field_g) {
            var3 = IndexedSpriteLayer.field_e[DottedFocusRenderer.field_g.field_g];
            if (var3 == 2) {
              ClampTextureOperation.clearMenuOverlayResources((byte) -68);
            } else if (var3 == 5) {
              ClampTextureOperation.clearMenuOverlayResources((byte) -68);
            }
          } else {
            if (var2 != 0 &&
              TileTextureOperation.field_x != 2) {
              ClampTextureOperation.clearMenuOverlayResources((byte) -68);
            }
          }
          if (0 == var3 &&
            TileTextureOperation.field_x == 2) {
            var4 = ClientClock.correctedCurrentTimeMillis(-1) - DialogHostState.field_c;
            var6 = (int)((10999L - var4) / 1000L);
            if (var6 <= 0) {
              ColorCacheRow.showMenuOverlayPage(5, true, (byte) -115);
              var3 = 2;
            }
          }
          stackIn_25_0 = var3;
          return stackIn_25_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var1), "ua.B(" + param0 + ')');
        }
    }

    static {
        field_a = new java.math.BigInteger("6757747274818513864204534133465045479284128469717186816691454417744823753827902036844748836683348383638677747113757906301249837209713747402067689777172847");
    }
}
