/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Bzip2State {
    int field_J;
    int field_G;
    byte[][] field_D;
    int field_H;
    int field_r;
    int[][] field_i;
    int field_l;
    int field_F;
    byte[] field_s;
    int field_d;
    int[] field_I;
    byte[] field_z;
    int[] field_j;
    int[] field_K;
    byte[] field_t;
    int[][] field_p;
    int field_x;
    int field_g;
    int field_w;
    static String field_o;
    int field_L;
    static RgbSprite field_C;
    int field_q;
    byte[] field_M;
    static int field_e;
    int[][] field_m;
    boolean[] field_b;
    byte[] field_a;
    int field_v;
    byte[] field_f;
    int[] field_k;
    boolean[] field_h;
    int field_B;
    static IntrusiveDeque field_u;
    static RgbSprite[][] field_y;
    byte field_n;
    int field_c;

    public static void clearStaticReferences(int param0) {
        field_C = null;
        if (param0 != -665) {
          return;
        }
        field_y = (RgbSprite[][]) null;
        field_o = null;
        field_u = null;
    }

    final static boolean hasDestructibleTileOverlay(int param0, int param1) {
        int var2 = -41 % ((param0 - 36) / 54);
        if (0 > param1) {
          return false;
        }
        if (param1 >= AccountSessionSnapshot.field_a.field_o.length) {
          return false;
        }
        int var3 = AccountSessionSnapshot.field_a.field_o[param1];
        if (var3 < 0) {
          return false;
        }
        if (512 == var3) {
          return false;
        }
        if (var3 == 664) {
          return false;
        }
        if (var3 == 696) {
          return false;
        }
        if (var3 == 679) {
          return false;
        }
        if (var3 != 681) {
          return true;
        }
        return false;
    }

    Bzip2State() {
        this.field_I = new int[257];
        this.field_z = new byte[256];
        this.field_t = new byte[18002];
        this.field_f = new byte[4096];
        this.field_x = 0;
        this.field_D = new byte[6][258];
        this.field_j = new int[6];
        this.field_k = new int[256];
        this.field_M = new byte[18002];
        this.field_b = new boolean[16];
        this.field_K = new int[16];
        this.field_i = new int[6][258];
        this.field_B = 0;
        this.field_p = new int[6][258];
        this.field_h = new boolean[256];
        this.field_m = new int[6][258];
    }

    static {
        field_o = "Connection lost. <%0>";
    }
}
