/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BitCountAndViewportState {
    static int field_c;
    static int field_d;
    static volatile int field_e;
    static String field_b;
    int field_a;
    private static String field_z;

    public static void resetStaticState(byte param0) {
        if (param0 != -87) {
          field_e = -67;
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_z = "cf.A(";
        field_b = "Orb coins: <%0>";
        field_c = 0;
        field_e = 0;
    }
}
