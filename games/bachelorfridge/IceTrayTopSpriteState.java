/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IceTrayTopSpriteState {
    static boolean[] field_e;
    static String field_a;
    static String field_b;
    static UiComponent field_d;
    static IndexedSprite field_c;
    private static String field_z;

    public static void releaseStatics(byte param0) {
        field_b = null;
        field_c = null;
        field_e = null;
        field_a = null;
        int var1 = -6 / ((param0 - 2) / 36);
        field_d = null;
    }

    static {
        field_z = "vl.A(";
        field_a = "Orb points: ";
        field_b = "All games";
    }
}
