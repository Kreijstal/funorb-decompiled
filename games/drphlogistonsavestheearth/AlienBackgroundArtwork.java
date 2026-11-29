/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlienBackgroundArtwork {
    static IndexedSprite field_b;
    static int field_a;
    static int[] field_d;
    static String field_e;
    static int field_c;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 < 54) {
          return;
        }
        field_e = null;
        field_d = null;
    }

    static {
        field_z = "ha.A(";
        field_d = new int[4];
        field_e = "Loading...";
    }
}
