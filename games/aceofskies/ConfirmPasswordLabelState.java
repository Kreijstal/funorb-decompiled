/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConfirmPasswordLabelState {
    static boolean field_a;
    static String field_b;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        if (!param0) {
          ConfirmPasswordLabelState.clearStaticReferences(false);
        }
    }

    static {
        field_z = "nq.A(";
        field_b = "Confirm Password: ";
    }
}
