/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FrameTimingAndBoardControlState {
    static int field_d;
    static int field_f;
    static long[] field_g;
    static boolean field_b;
    static String field_c;
    static int[] field_e;
    static String field_i;
    static int field_h;
    static Sprite field_a;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_c = null;
        if (param0 <= 85) {
          return;
        }
        field_g = null;
        field_i = null;
        field_e = null;
    }

    static {
        field_z = "ai.A(";
        field_g = new long[32];
        field_i = "Login: ";
    }
}
