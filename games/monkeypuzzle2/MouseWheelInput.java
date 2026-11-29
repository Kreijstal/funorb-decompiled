/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class MouseWheelInput {
    static Sprite[][] field_a;
    static long field_b;

    abstract void detach(int param0, java.awt.Component param1);

    final static void initializeLogoRasterization(boolean param0) {
        int var1_int = 0;
        double var2 = 0.0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var1_intLifetime1;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          MeshViewport.syncViewportToRasterClip();
          FullscreenFocusCanvas.field_a = new int[260];
          RasterAndAppletSupport.field_b = 11;
          for (var1_int = 0; 256 > var1_int; var1_int++) {
            var2 = 15.0;
            FullscreenFocusCanvas.field_a[var1_int] = (int)(Math.pow((double)((float)var1_int / 256.0f), var2) * 255.0);
          }
          if (!param0) {
            field_a = (Sprite[][]) null;
          }
          var5 = 256;
          var1_intLifetime1 = var5;
          while (var5 < FullscreenFocusCanvas.field_a.length) {
            FullscreenFocusCanvas.field_a[var5] = 255;
            var5++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "cc.F(" + param0 + ')');
        }
    }

    abstract int pollRotation(boolean param0);

    final static void drawAccountDialogBackdrop(int param0, boolean param1, boolean param2) {
        if (param1) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_h, SoftwareRasterizer.field_g, 0, 192);
          ClientNoticeAndLevelHeaderSupport.drawAllDialogLayers(1, param1);
          if (param0 == 192) {
            return;
          }
          MouseWheelInput.clearStaticReferences(-77);
          return;
        }
        SoftwareRasterizer.clearRaster();
        ClientNoticeAndLevelHeaderSupport.drawAllDialogLayers(1, param1);
        if (param0 == 192) {
          return;
        }
        MouseWheelInput.clearStaticReferences(-77);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 256) {
          return;
        }
        field_a = (Sprite[][]) null;
    }

    abstract void attach(java.awt.Component param0, int param1);

    static {
        field_a = new Sprite[3][];
    }
}
