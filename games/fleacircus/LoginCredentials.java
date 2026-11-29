/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LoginCredentials {
    static String field_g;
    static SecondaryNodeHashTable field_c;
    static QuickChatParameterType field_a;
    static PcmSample field_e;
    static int field_f;
    static int field_b;
    static ResourceArchive field_d;
    private static String field_z;

    abstract LoginCredentialType getCredentialType(boolean param0);

    abstract void writeCredentialPayload(PacketBuffer param0, byte param1);

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_a = null;
        field_d = null;
        field_e = null;
        if (param0 == 1) {
          field_g = null;
          return;
        }
        LoginCredentials.clearStaticReferences(-52);
        field_g = null;
    }

    static {
        field_z = "kc.L(";
        field_g = "Password: ";
        field_a = new QuickChatParameterType(14, 0, 4, 1);
        field_f = 0;
        field_b = 0;
    }
}
