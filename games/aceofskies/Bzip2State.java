/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Bzip2State {
    int[][] field_B;
    byte[] field_m;
    int field_w;
    byte[] field_p;
    int field_a;
    int field_y;
    byte[][] field_H;
    int[][] field_l;
    boolean[] field_n;
    int[] field_o;
    static OpenGlTextureCombineMode field_C;
    int field_A;
    byte field_f;
    int field_z;
    int[][] field_t;
    int field_G;
    byte[] field_v;
    int field_c;
    int[] field_g;
    int[] field_u;
    byte[] field_x;
    int field_k;
    boolean[] field_r;
    byte[] field_E;
    int field_h;
    int field_i;
    byte[] field_s;
    int field_e;
    int field_d;
    int[] field_F;
    int field_j;
    static String field_I;
    int field_q;
    int field_b;
    private static String field_D;

    public static void clearStaticReferences(int param0) {
        field_I = null;
        field_C = null;
        if (param0 != 16) {
          field_I = (String) null;
        }
    }

    Bzip2State() {
        this.field_B = new int[6][258];
        this.field_n = new boolean[16];
        this.field_t = new int[6][258];
        this.field_m = new byte[256];
        this.field_u = new int[6];
        this.field_l = new int[6][258];
        this.field_v = new byte[18002];
        this.field_i = 0;
        this.field_E = new byte[18002];
        this.field_x = new byte[4096];
        this.field_H = new byte[6][258];
        this.field_o = new int[257];
        this.field_j = 0;
        this.field_r = new boolean[256];
        this.field_F = new int[256];
        this.field_g = new int[16];
    }

    static {
        field_D = "bd.A(";
        field_C = new OpenGlTextureCombineMode();
        field_I = "Waiting for extra data";
    }
}
