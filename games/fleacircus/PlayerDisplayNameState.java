/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlayerDisplayNameState {
    static String field_e;
    static int field_a;
    static int[] field_d;
    static String field_c;
    static int[] field_b;

    final static int getAccountCreationAge(int param0) {
        if (param0 != 14638) {
          return -31;
        }
        return LoginTimingState.field_c;
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_c = null;
        field_e = null;
        if (param0 != 2) {
          PlayerDisplayNameState.clearStaticReferences(-97);
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_c = "Confirm Email:";
        field_d = new int[2];
    }
}
