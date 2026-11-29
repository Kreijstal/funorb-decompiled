/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountDialogState {
    static ProgressMessageDialog field_c;
    static PlatformTaskDispatcher field_d;
    static PcmSample field_a;
    static AccountRegistrationPanel field_b;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_a = null;
          field_d = null;
          field_b = null;
          field_c = null;
          return;
        }
        AccountDialogState.clearStaticReferences(false);
        field_a = null;
        field_d = null;
        field_b = null;
        field_c = null;
    }

    static {
        field_z = "ki.A(";
    }
}
