/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class MenuLayer {
    static String field_a;
    static String field_b;

    final static void buildStartupLogoGlowSprite(boolean param0) {
        Sprite var1 = null;
        Sprite var2 = null;
        int var3 = 0;
        int var4 = Torquing.field_u;
        try {
          var1 = new Sprite(540, 140);
          GzipDecompressor.pushSpriteRasterTarget((byte) -121, var1);
          TriangleRasterizer.useRasterClip();
          SoftwareRasterizer.clearRaster();
          SingleChildWidgetContainer.field_z = 0;
          VerticalCoordinateTextureOperation.drawStartupLogoMeshes(119);
          var2 = var1.copy();
          for (var3 = 0; var3 < 15; var3++) {
            var2.drawSilhouette(-2, -2, 16777215);
            SoftwareRasterizer.blurRectangle(4, 4, 0, 0, 540, 140);
          }
          if (!param0) {
            MenuLayer.clearDeclaredStaticReferences(-61);
          }
          LocalizedTextFormatter.field_c.bindAsRenderTarget();
          var1.drawHalfSize(0, 0);
          RasterStateSupport.popRasterState(126);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "af.C(" + param0 + ')');
        }
    }

    abstract void drawLayer(int param0);

    public static void clearDeclaredStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 != 23394) {
          MenuLayer.clearDeclaredStaticReferences(-25);
        }
    }

    static {
        field_a = "Connection lost - attempting to reconnect";
        field_b = "?";
    }
}
