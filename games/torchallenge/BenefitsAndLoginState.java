/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BenefitsAndLoginState {
    static String field_b;
    static String field_d;
    static int field_g;
    static Sprite field_e;
    static GameConnectionState field_a;
    static QuickChatFieldType field_f;
    static String field_c;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        field_f = null;
        if (param0) {
          field_a = null;
          field_c = null;
          field_d = null;
          field_e = null;
          return;
        }
        BenefitsAndLoginState.clearStaticReferences(true);
        field_a = null;
        field_c = null;
        field_d = null;
        field_e = null;
    }

    static {
        field_z = "le.A(";
        field_d = "Play free version";
        field_b = "Names should contain a maximum of 12 characters";
        field_a = new GameConnectionState();
        field_f = new QuickChatFieldType(10, 2, 2, 0);
    }
}
