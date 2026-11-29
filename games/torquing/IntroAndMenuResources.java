/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class IntroAndMenuResources {
    static String field_b;
    static int[] field_c;
    static int[] field_d;
    static Sprite field_a;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_c = null;
        field_a = null;
        int var1 = 44 / ((param0 - 53) / 47);
        field_d = null;
    }

    static {
        field_z = "de.A(";
        field_b = "Player names can be up to 12 letters, numbers and underscores";
        field_c = new int[]{33, 34, 36, 120, 210, 1, 30, 87, 30, 36, 36, 36};
    }
}
