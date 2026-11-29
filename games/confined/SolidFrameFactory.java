/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SolidFrameFactory {
    static int field_a;
    private static String field_z;

    final static RgbSprite[] createSolidOnePixelFrame(boolean param0, int param1, int param2, int param3) {
        if (!param0) {
          return (RgbSprite[]) null;
        }
        return GameEffectAndFrameSupport.createSolidNineSliceFrame(param2, param1, param3, 1, true);
    }

    static {
        field_z = "en.A(";
    }
}
