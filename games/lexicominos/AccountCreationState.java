/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationState {
    static int field_a;
    static AccountRequestState field_c;
    static int field_b;
    static int field_d;
    private static String field_z;

    public static void resetStaticState(byte param0) {
        field_c = null;
        if (param0 < 27) {
          field_d = -70;
        }
    }

    static {
        field_z = "bk.A(";
        field_b = 0;
    }
}
