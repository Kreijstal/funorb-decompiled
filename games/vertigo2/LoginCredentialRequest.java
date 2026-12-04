/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LoginCredentialRequest {
    static char field_c;
    static String field_a;
    static String field_b;
    private static String field_z;

    abstract void writeCredentials(PacketBuffer param0, int param1);

    abstract LoginMethodPreference getLoginRequestType(byte param0);

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        int var1 = 38 % ((param0 - 42) / 54);
    }

    static {
        field_z = "v.K(";
        field_c = '/';
    }
}
