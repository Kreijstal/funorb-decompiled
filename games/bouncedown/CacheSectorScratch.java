/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CacheSectorScratch {
    static int field_a;
    static int field_e;
    static int field_d;
    static byte[] field_c;
    static char[] field_b;
    private static String field_z;

    public static void resetStaticState(byte param0) {
        field_c = null;
        field_b = null;
        if (param0 < 59) {
          field_d = -118;
        }
    }

    static {
        field_z = "fk.A(";
        field_c = new byte[520];
        field_b = new char[128];
    }
}
