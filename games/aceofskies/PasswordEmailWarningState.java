/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordEmailWarningState {
    static int field_c;
    static String field_b;
    static String playerDisplayName;
    static int field_d;
    private static String field_z;

    public static void resetStaticState(int param0) {
        playerDisplayName = null;
        field_b = null;
        if (param0 != -11965) {
          field_c = -2;
        }
    }

    static {
        field_z = "fj.A(";
        field_b = "This password contains your email address, and would be easy to guess";
        field_c = 640;
    }
}
