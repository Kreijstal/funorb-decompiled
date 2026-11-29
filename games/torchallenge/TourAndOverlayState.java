/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TourAndOverlayState {
    static int field_b;
    static BitmapFont field_c;
    static boolean field_e;
    static int field_d;
    static Sprite[] field_a;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != -1) {
          TourAndOverlayState.clearStaticReferences(-66);
          field_c = null;
          return;
        }
        field_c = null;
    }

    static {
        field_z = "ec.A(";
        field_e = false;
        field_d = -1;
        field_b = -1;
    }
}
