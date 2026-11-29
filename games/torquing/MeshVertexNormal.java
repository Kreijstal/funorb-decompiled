/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshVertexNormal {
    static int field_d;
    static String field_b;
    static Sprite field_i;
    static BinaryBitmapFont field_c;
    int field_f;
    static String[] field_e;
    int field_h;
    int field_a;
    int field_g;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        if (param0 < -124) {
          field_i = null;
          field_e = null;
          field_b = null;
          return;
        }
        field_i = (Sprite) null;
        field_i = null;
        field_e = null;
        field_b = null;
    }

    static {
        field_z = "dd.A(";
        field_e = new String[16];
        field_b = "You are unable to access this level yet.";
    }
}
