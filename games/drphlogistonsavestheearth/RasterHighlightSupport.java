/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterHighlightSupport {
    static RgbSprite[] field_c;
    static int field_a;
    static volatile int field_d;
    static IndexedSprite[] field_b;

    public static void resetStaticState(int param0) {
        field_b = null;
        if (param0 != 1) {
          field_a = 65;
          field_c = null;
          return;
        }
        field_c = null;
    }

    final static void drawAdditiveSpriteHighlightBand(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, RgbSprite param8) {
        int var9_int = 0;
        int var10 = 0;
        int var11 = 0;
        int var9_intLifetime1;
        int var10Lifetime1;
        try {
          var9_int = param7 + (param8.field_D + param3) - param5;
          var10 = param7 + (param8.field_D + param3 + param6);
          var11 = param8.field_v - (-param2 - (param8.field_w >> 1));
          SoftwareRasterizer.intersectClip(var9_int, 0, var10, var11 + param1);
          param8.drawAdditive(param3 - 1, param2 - 1, param0);
          param8.drawAdditive(-1 + param3, param2 + 1, param0);
          SoftwareRasterizer.restoreClip(AlienBackgroundArtwork.field_d);
          SoftwareRasterizer.intersectClip(var9_int + 1, 0, var10 + 1, var11 + param1);
          param8.drawAdditive(1 + param3, -1 + param2, param0);
          param8.drawAdditive(param3 + 1, 1 + param2, param0);
          int var12 = 93 / ((31 - param4) / 59);
          SoftwareRasterizer.restoreClip(AlienBackgroundArtwork.field_d);
          var9_intLifetime1 = -param7 + param3 + (param8.field_D + param8.field_y) - param6;
          var10Lifetime1 = param8.field_D + param8.field_y + param3 - (param7 + param5);
          SoftwareRasterizer.intersectClip(var9_intLifetime1, -param1 + var11, var10Lifetime1, 480);
          param8.drawAdditive(-1 + param3, param2 - 1, param0);
          param8.drawAdditive(param3 - 1, 1 + param2, param0);
          SoftwareRasterizer.restoreClip(AlienBackgroundArtwork.field_d);
          SoftwareRasterizer.intersectClip(1 + var9_intLifetime1, -param1 + var11, 1 + var10Lifetime1, 480);
          param8.drawAdditive(1 + param3, -1 + param2, param0);
          param8.drawAdditive(param3 + 1, 1 + param2, param0);
          SoftwareRasterizer.restoreClip(AlienBackgroundArtwork.field_d);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ee.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + (param8 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = 0;
    }
}
