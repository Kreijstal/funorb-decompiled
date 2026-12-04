/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountInputAndTooltipState {
    static EmailValidationError field_f;
    static IntrusiveDeque pendingHighscoreQueries;
    static BitmapFont field_c;
    static int field_e;
    static IntrusiveDeque field_d;
    static int field_a;
    static String field_b;
    private static String field_z;

    public static void resetStaticState(int param0) {
        pendingHighscoreQueries = null;
        field_b = null;
        field_d = null;
        field_f = null;
        field_c = null;
        if (param0 > -68) {
          field_a = 92;
        }
    }

    static {
        field_z = "nh.A(";
        field_f = new EmailValidationError();
        pendingHighscoreQueries = new IntrusiveDeque();
    }
}
