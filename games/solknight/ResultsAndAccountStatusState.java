/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ResultsAndAccountStatusState {
    static int field_e;
    static int field_c;
    static String field_d;
    static String field_a;
    static int field_b;
    static int field_f;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          ResultsAndAccountStatusState.clearStaticReferences(true);
          field_a = null;
          field_d = null;
          return;
        }
        field_a = null;
        field_d = null;
    }

    static {
        field_z = "lk.A(";
        field_a = "Service unavailable";
        field_d = "Account created successfully!";
    }
}
