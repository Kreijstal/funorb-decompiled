/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CredentialPacketBuffer {
    static String field_b;
    static PacketBuffer field_c;
    static String field_a;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != -12150) {
          return;
        }
        field_a = null;
        field_c = null;
    }

    static {
        field_z = "pg.A(";
        field_b = "Service unavailable";
        field_c = new PacketBuffer(256);
    }
}
