/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameCheckResultState {
    static AccountServiceResult field_a;
    static String field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        if (param0 >= -121) {
          AccountNameCheckResultState.clearStaticReferences(125);
          field_a = null;
          field_b = null;
          return;
        }
        field_a = null;
        field_b = null;
    }

    static {
        field_z = "nn.A(";
        field_b = "Skip Ending";
    }
}
