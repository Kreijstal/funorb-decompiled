/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchEnvelope {
    byte[] field_m;
    int field_k;
    static int field_d;
    int field_i;
    static String field_c;
    static int field_q;
    int field_j;
    byte[] field_a;
    static int field_e;
    int field_p;
    static IndexedSprite field_b;
    static GameProgressQuery field_f;
    int field_l;
    static IndexedSprite[] field_h;
    static IndexedSprite[] field_r;
    int field_n;
    int field_g;
    static IndexedSprite field_o;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        field_r = null;
        if (!param0) {
          field_o = null;
          field_f = null;
          field_b = null;
          field_c = null;
          field_h = null;
          return;
        }
        MusicPatchEnvelope.clearStaticReferences(true);
        field_o = null;
        field_f = null;
        field_b = null;
        field_c = null;
        field_h = null;
    }

    static {
        field_z = "ri.A(";
        field_c = "Age:";
        field_e = 38;
        field_q = field_e / 2;
    }
}
