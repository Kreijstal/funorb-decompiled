/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseXState {
    static volatile int field_a;
    static LoginProtocolState field_b;
    static String field_c;
    static String field_d;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_d = null;
        if (param0 != -1) {
          return;
        }
        field_c = null;
    }

    final static boolean loadArchiveMasterIndex(byte param0) {
        if (param0 != 70) {
          MouseXState.loadArchiveMasterIndex((byte) 83);
          return ByteArrayPoolSupport.field_e.loadMasterIndex((byte) -128);
        }
        return ByteArrayPoolSupport.field_e.loadMasterIndex((byte) -128);
    }

    static {
        field_a = -1;
        field_b = new LoginProtocolState();
        field_d = "Cancel";
        field_c = "Confirm Password: ";
    }
}
