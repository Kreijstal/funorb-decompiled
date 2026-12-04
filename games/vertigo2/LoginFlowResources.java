/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginFlowResources {
    static AccountRequestState field_b;
    static UiPanel field_c;
    static boolean field_a;
    private static String field_z;

    public static void resetStaticState(int param0) {
        if (param0 < 103) {
          field_a = false;
          field_c = null;
          field_b = null;
          return;
        }
        field_c = null;
        field_b = null;
    }

    static {
        field_z = "bf.A(";
        field_b = new AccountRequestState();
        field_a = false;
    }
}
