/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InstructionsCaptionAndCounter {
    static String field_a;
    static volatile int field_b;
    int field_c;
    private static String field_z;

    public static void resetStaticState(byte param0) {
        field_a = null;
        if (param0 < 29) {
          field_b = 75;
        }
    }

    static {
        field_z = "me.A(";
        field_b = 0;
        field_a = "Instructions";
    }
}
