/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountConnectionState {
    static String field_f;
    static String field_a;
    static AccountConnectionPhase field_d;
    static String field_c;
    static int[] field_b;
    static PcmSample[] field_e;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        field_f = null;
        field_a = null;
        field_e = null;
        field_c = null;
        field_d = null;
        if (!param0) {
          field_b = null;
          return;
        }
        AccountConnectionState.clearStaticReferences(true);
        field_b = null;
    }

    static {
        field_z = "lk.A(";
        field_f = "Checking";
        field_a = "Miniboss? Is that what you call me?";
        field_e = new PcmSample[4];
        field_c = "You drop a few power-ups if you die. Try to pick them up again!";
    }
}
