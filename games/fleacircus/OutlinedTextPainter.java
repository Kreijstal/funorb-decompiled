/*
 * Decompiled by CFR-JS 0.4.0.
 */
class OutlinedTextPainter extends DefaultTextWidgetRenderer {
    static ViewportSizingController field_r;
    static String field_s;
    static boolean field_q;
    static int field_t;

    public final void paintWidget(int param0, int param1, boolean param2, UiComponent param3, int param4) {
        try {
          if (param0 >= -36) {
            field_s = (String) null;
          }
          if (param2) {
            StrongCacheEntry.drawGradientRectangleOutline((byte) 127, param3.field_u, param3.field_z + param4, param3.field_y + param1, param3.field_j);
          }
          super.paintWidget(-59, param1, param2, param3, param4);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "aa.B(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    OutlinedTextPainter(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.field_H, -1, 2147483647, false);
    }

    OutlinedTextPainter(int param0) {
        this(LoginTimingState.field_e, param0);
    }

    final static void renderStartupLogoGlow(byte param0) {
        RgbSprite var1 = null;
        RgbSprite var2 = null;
        int var3 = 0;
        int var4 = fleas.field_A ? 1 : 0;
        if (param0 != -65) {
          return;
        }
        try {
          var1 = new RgbSprite(540, 140);
          TextFieldValidator.pushSpriteRasterTarget(var1, 45);
          MeshRasterViewport.syncViewportToRasterClip();
          SoftwareRasterizer.clearRaster();
          BeveledMenuButton.field_z = 0;
          KeyboardInputHandler.renderStartupLogoModel(param0 ^ 515966558);
          var2 = var1.copy();
          for (var3 = 0; var3 < 15; var3++) {
            var2.drawSilhouette(-2, -2, 16777215);
            SoftwareRasterizer.blurRectangle(4, 4, 0, 0, 540, 140);
          }
          AwtRasterBuffer.field_d.bindAsRenderTarget();
          var1.drawHalfSize(0, 0);
          AwardListRequest.restoreSavedRasterState(param0 - 41);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "aa.L(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 > -118) {
          field_s = (String) null;
        }
        field_r = null;
        field_s = null;
    }

    static {
        field_r = null;
        field_t = -1;
    }
}
