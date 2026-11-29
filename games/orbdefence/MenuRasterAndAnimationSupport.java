/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuRasterAndAnimationSupport {
    static RgbSprite field_b;
    static EmailValidationError field_c;
    static String field_a;

    final static boolean isMenuOrbAnimationAbsent(int param0) {
        if (param0 < 38) {
          MenuRasterAndAnimationSupport.isMenuOrbAnimationAbsent(-16);
          return TextHotspotBounds.field_f == null ? true : false;
        }
        return TextHotspotBounds.field_f == null ? true : false;
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_a = null;
        field_b = null;
        int var1 = -106 % ((-70 - param0) / 40);
    }

    static {
        field_b = new RgbSprite(640, 480);
        field_c = new EmailValidationError();
    }
}
