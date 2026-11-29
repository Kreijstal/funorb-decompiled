/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchEnvelope {
    static GameApplet field_f;
    byte[] field_g;
    static LoginMethodPreference field_j;
    int field_d;
    byte[] field_h;
    int field_i;
    int field_m;
    int field_e;
    int field_c;
    int field_k;
    static String field_a;
    static int[] field_l;
    int field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        if (param0 != 8192) {
          return;
        }
        field_a = null;
        field_j = null;
        field_l = null;
    }

    static {
        field_z = "gm.A(";
        field_f = null;
        field_a = "Squiddy with shield";
        field_j = new LoginMethodPreference("");
        field_l = new int[8192];
    }
}
