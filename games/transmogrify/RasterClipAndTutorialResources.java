/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterClipAndTutorialResources {
    static boolean field_d;
    static long field_c;
    static int field_b;
    static Sprite field_a;
    static boolean[] field_e;

    final static void pushAndIntersectRasterClip(int param0, int param1, byte param2, int param3, int param4) {
        if (param2 != -50) {
          return;
        }
        DialogAndOverlayRendering.pushRasterState((byte) 89);
        SoftwareRasterizer.intersectClip(param1, param4, param0, param3);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 18126) {
          RasterClipAndTutorialResources.clearStaticReferences(-55);
          field_a = null;
          field_e = null;
          return;
        }
        field_a = null;
        field_e = null;
    }

    static {
        field_e = new boolean[64];
    }
}
