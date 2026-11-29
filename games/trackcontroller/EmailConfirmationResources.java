/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailConfirmationResources {
    static GameServiceMode field_a;
    static String field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 <= 18) {
          field_b = (String) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_z = "kl.A(";
        field_a = new GameServiceMode();
        field_b = "Confirm Email:";
    }
}
