/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Bzip2State {
    int[][] field_A;
    int field_G;
    byte field_u;
    int field_F;
    int field_d;
    int field_y;
    int field_k;
    byte[] field_w;
    byte[] field_s;
    int[] field_a;
    byte[] field_E;
    int[][] field_q;
    int field_h;
    boolean[] field_e;
    byte[] field_b;
    int[][] field_z;
    int field_c;
    int[] field_r;
    int[] field_o;
    int field_m;
    int field_l;
    int field_j;
    int field_t;
    byte[] field_g;
    boolean[] field_i;
    byte[] field_n;
    int[] field_D;
    int field_p;
    int field_C;
    int field_f;
    int field_x;
    static int field_B;
    byte[][] field_v;
    private static String field_H;

    final static void clearDecodedSpriteWorkspace(byte param0) {
        RichTextWidget.field_J = null;
        ArchiveIndex.field_i = null;
        LevelProjectile.field_o = null;
        EmailValidationError.field_b = null;
        MouseInput.field_a = null;
        if (param0 == -21) {
          AccountCredentialValue.field_e = (byte[][]) null;
          return;
        }
        field_B = -28;
        AccountCredentialValue.field_e = (byte[][]) null;
    }

    Bzip2State() {
        this.field_A = new int[6][258];
        this.field_w = new byte[18002];
        this.field_a = new int[6];
        this.field_o = new int[257];
        this.field_z = new int[6][258];
        this.field_f = 0;
        this.field_D = new int[256];
        this.field_q = new int[6][258];
        this.field_E = new byte[4096];
        this.field_r = new int[16];
        this.field_l = 0;
        this.field_g = new byte[256];
        this.field_b = new byte[18002];
        this.field_v = new byte[6][258];
        this.field_e = new boolean[256];
        this.field_i = new boolean[16];
    }

    static {
        field_H = "oc.A(";
        field_B = -1;
    }
}
