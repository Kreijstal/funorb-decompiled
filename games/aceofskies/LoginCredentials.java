/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LoginCredentials {
    static String field_b;
    static ResourceArchive field_a;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 != -5) {
          LoginCredentials.clearStaticReferences((byte) -34);
          field_b = null;
          return;
        }
        field_b = null;
    }

    abstract void writeLoginCredentials(PacketBuffer param0, boolean param1);

    abstract TaggedUiOptionAndLogoState getCredentialKind(int param0);

    static {
        field_z = "fn.C(";
        field_b = "Waiting for instruments";
    }
}
