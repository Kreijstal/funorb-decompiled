/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoadingBackdropAndFoodLabels {
    static int[] field_b;
    static String field_d;
    static Sprite field_c;
    static String field_a;
    private static String field_z;

    public static void releaseStatics(int param0) {
        field_c = null;
        field_a = null;
        field_b = null;
        field_d = null;
        if (param0 != 12836) {
          field_c = (Sprite) null;
        }
    }

    static {
        field_z = "is.A(";
        field_d = "Waiting for fonts";
        field_b = new int[]{-1, 5, 1, 2, 5, 5, 5, 5, 1, 1, 1, 3, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, -1, -1, -1, -1, -1, -1, 5, 3, 5, -1, 5, 2, -1, -1, -1, 3, 5, -1, 2, -1, 5, 3, 5, -1, -1, -1, -1, -1, -1, 3, 3, 4, 3};
        field_a = "Ready Meals";
    }
}
