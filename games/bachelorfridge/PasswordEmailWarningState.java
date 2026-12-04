/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordEmailWarningState {
    static int field_a;
    static int field_c;
    static String field_b;
    static int field_d;

    public static void resetStaticState(byte param0) {
        field_b = null;
        if (param0 != 106) {
          field_c = 55;
        }
    }

    final static boolean isTutorialAdvanceUnblocked(boolean param0) {
        if (!param0) {
          field_b = (String) null;
          return !EmailLoginLabelState.field_b ? true : false;
        }
        return !EmailLoginLabelState.field_b ? true : false;
    }

    static {
        field_b = "This password contains your email address, and would be easy to guess";
    }
}
