/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextureMetadata {
    static LoginPanel field_k;
    static String field_a;
    static String field_c;
    boolean field_e;
    static byte field_i;
    boolean field_h;
    boolean field_g;
    int field_j;
    static String field_f;
    static java.awt.Frame field_b;
    short field_d;

    final static int pollArchiveServices(int param0) {
        BufferedSocket.field_n.pollArchiveSources(false);
        if (param0 != 0) {
          return -2;
        }
        if (!ArchiveClientState.field_c.pollNetwork(20)) {
          return ColorGradientTextureOperation.pollArchiveConnection(3);
        }
        return 0;
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_a = null;
        field_k = null;
        field_b = null;
        field_c = null;
        if (param0 != -13524) {
          TextureMetadata.clearStaticReferences(40);
        }
    }

    static {
        field_i = (byte) 2;
        field_f = "Bombing Along";
        field_a = "Invalid password.";
    }
}
