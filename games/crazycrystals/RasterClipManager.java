/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterClipManager {
    static volatile int field_a;
    static RgbSprite[] field_b;

    public static void resetStaticState(int param0) {
        field_b = null;
        if (param0 != 0) {
          field_a = 1;
        }
    }

    final static RasterClipSnapshot pushClippedRasterArea(int param0, int param1, int param2, int param3, int param4) {
        int var5 = SoftwareRasterizer.field_c;
        if (param2 != 0) {
          return (RasterClipSnapshot) null;
        }
        int var6 = SoftwareRasterizer.field_b;
        int var7 = SoftwareRasterizer.field_g;
        if (param3 > var7) {
          param3 = var7;
        }
        if (var5 > param1) {
          param1 = var5;
        }
        if (var6 > param4) {
          param4 = var6;
        }
        int var8 = SoftwareRasterizer.field_j;
        if (var8 < param0) {
          param0 = var8;
        }
        if (param1 >= param3) {
          return null;
        }
        if (param0 > param4) {
          SoftwareRasterizer.setClip(param1, param4, param3, param0);
          return new RasterClipSnapshot(var5, var6, var7, var8);
        }
        return null;
    }

    static {
        field_a = 0;
    }
}
