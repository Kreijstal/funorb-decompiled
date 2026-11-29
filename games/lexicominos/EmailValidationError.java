/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailValidationError {
    static String field_b;
    static boolean field_a;
    static int field_c;
    static ChatMessage[] field_d;

    final static boolean isAccountEmailUpdatesEnabled(byte param0) {
        if (param0 != -101) {
          field_d = (ChatMessage[]) null;
          return DisplayMode.field_d;
        }
        return DisplayMode.field_d;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static long bitwiseAnd(long param0, long param1) {
        return param0 & param1;
    }

    public static void resetStaticState(int param0) {
        field_b = null;
        if (param0 != -3082) {
          field_c = -37;
          field_d = null;
          return;
        }
        field_d = null;
    }

    static {
        field_b = "Make more than one word with a single block to collect bonus multipliers.";
    }
}
