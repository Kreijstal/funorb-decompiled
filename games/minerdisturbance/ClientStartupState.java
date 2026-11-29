/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientStartupState {
    static Sprite field_a;
    static ResourceArchive field_c;
    static Sprite field_e;
    static boolean field_d;
    static int field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_a = null;
        if (param0 != -12661) {
          ClientStartupState.clearStaticReferences(62);
          field_e = null;
          return;
        }
        field_e = null;
    }

    static {
        field_z = "fh.A(";
        field_d = false;
    }
}
