/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountDialogAndAgeSupport {
    static int field_b;
    static int field_a;
    static ProgressDialog field_c;

    public static void resetStaticState(int param0) {
        if (param0 != -20008) {
          field_b = 55;
          field_c = null;
          return;
        }
        field_c = null;
    }

    final static int getAccountCreationAge(byte param0) {
        int var1 = 97 / ((29 - param0) / 62);
        return AccountCreationAgeState.field_a;
    }

    static {
        field_b = 20;
        field_a = 0;
    }
}
