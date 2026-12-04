/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RotatedInterfaceArtwork {
    static int[] field_b;
    static String field_c;
    static RgbSprite field_a;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_a = null;
        field_b = null;
        if (param0 < 8) {
          field_a = (RgbSprite) null;
        }
    }

    static {
        field_z = "ml.A(";
        field_b = CheckboxWidget.buildColorRamp(16760960, 12615744, 64);
        field_c = "Witch";
    }
}
