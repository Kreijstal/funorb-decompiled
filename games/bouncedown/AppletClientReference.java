/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AppletClientReference {
    static LoginCredentialType field_b;
    static int field_a;
    static AppletShell field_c;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        if (param0 <= 73) {
          return;
        }
        field_b = null;
    }

    static {
        field_z = "og.A(";
        field_a = 0;
        field_b = new LoginCredentialType(0);
        field_c = null;
    }
}
