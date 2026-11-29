/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScoreAndInputEventState {
    static FullscreenAndMenuSpriteState field_e;
    static int field_d;
    static LoginCredentialType field_b;
    static int field_a;
    static volatile int field_c;
    static int field_f;
    private static String field_z;

    public static void resetStaticState(int param0) {
        field_e = null;
        if (param0 != 426388817) {
          field_c = -42;
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_z = "na.A(";
        field_e = new FullscreenAndMenuSpriteState();
        field_d = 0;
        field_b = new LoginCredentialType(2);
        field_c = 0;
    }
}
