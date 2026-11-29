/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Bzip2State {
    int field_q;
    int[][] field_x;
    static java.applet.Applet field_i;
    int field_F;
    int field_I;
    static int[] field_a;
    int[] field_n;
    int field_N;
    int[] field_O;
    int field_E;
    byte[] field_e;
    int[][] field_v;
    byte field_z;
    static BufferedSocket field_y;
    int field_c;
    int[] field_B;
    byte[] field_o;
    static AudioOutput field_h;
    int[] field_t;
    int field_u;
    int field_r;
    static String field_m;
    int field_p;
    byte[] field_d;
    static int field_A;
    byte[] field_M;
    int field_k;
    static IntrusiveDeque field_C;
    int[][] field_H;
    byte[] field_b;
    int field_J;
    int field_f;
    int field_s;
    byte[][] field_L;
    byte[] field_j;
    boolean[] field_g;
    int field_G;
    static byte[][] field_K;
    boolean[] field_w;
    int field_l;

    public static void clearStaticReferences(byte param0) {
        field_y = null;
        field_m = null;
        if (param0 == -37) {
          field_a = null;
          field_i = null;
          field_K = (byte[][]) null;
          field_h = null;
          field_C = null;
          return;
        }
    }

    final static void writeServiceSubtypeAndId(int param0, int param1) {
        BitPacketBuffer var2 = LoginPanel.field_D;
        var2.writeCipheredByte(false, param1);
        var2.writeByte(6389, 1);
        var2.writeByte(6389, param0);
    }

    Bzip2State() {
        this.field_B = new int[256];
        this.field_O = new int[16];
        this.field_n = new int[257];
        this.field_F = 0;
        this.field_v = new int[6][258];
        this.field_H = new int[6][258];
        this.field_t = new int[6];
        this.field_b = new byte[18002];
        this.field_M = new byte[4096];
        this.field_o = new byte[18002];
        this.field_L = new byte[6][258];
        this.field_x = new int[6][258];
        this.field_w = new boolean[256];
        this.field_g = new boolean[16];
        this.field_d = new byte[256];
        this.field_l = 0;
    }

    static {
        field_m = "Resume tutorial";
    }
}
