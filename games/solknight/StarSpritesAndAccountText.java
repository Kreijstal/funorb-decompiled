/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StarSpritesAndAccountText {
    static Sprite[] field_l;
    int field_E;
    short field_F;
    int[] field_M;
    static String field_r;
    short[] field_s;
    int field_Q;
    int[] field_h;
    int[] field_u;
    short[] field_n;
    byte field_j;
    int[] field_i;
    short field_y;
    short[] field_J;
    short[] field_B;
    short[] field_e;
    static String field_P;
    short field_b;
    int field_G;
    int field_m;
    short[] field_D;
    int[] field_I;
    short[] field_K;
    int[] field_x;
    private boolean field_f;
    short[] field_A;
    int field_t;
    short[] field_a;
    int[] field_p;
    short[] field_w;
    byte[] field_k;
    int field_N;
    short[] field_z;
    short[] field_v;
    short[] field_q;
    short[] field_o;
    short[] field_g;
    int[] field_L;
    short[] field_c;
    short[] field_C;
    int[] field_O;
    short[] field_H;
    static int field_d;

    private final void setMeshBoundsValid(boolean param0) {
        this.field_f = param0 ? true : false;
    }

    final void computeMeshBoundsIfNeeded(int param0) {
        int var8 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var9;
        int var10;
        int var11;
        int var12;
        var12 = SolKnight.field_L ? 1 : 0;
        if (this.field_f) {
          return;
        }
        this.field_f = true;
        var2 = param0;
        var3 = 32767;
        var4 = 32767;
        var5 = -32768;
        var6 = -32768;
        var7 = -32768;
        for (var8 = 0; this.field_y > var8; var8++) {
          var9 = this.field_n[var8];
          var10 = this.field_q[var8];
          if (var10 < var3) {
            var3 = var10;
          }
          var11 = this.field_z[var8];
          if (var6 < var10) {
            var6 = var10;
          }
          if (var9 > var5) {
            var5 = var9;
          }
          if (var9 < var2) {
            var2 = var9;
          }
          if (var7 < var11) {
            var7 = var11;
          }
          if (var4 > var11) {
            var4 = var11;
          }
        }
        this.field_Q = var5;
        this.field_t = var3;
        this.field_m = var6;
        this.field_N = var7;
        this.field_E = var2;
        this.field_G = var4;
    }

    public static void resetStaticState(int param0) {
        if (param0 != -18662) {
          field_d = -118;
        }
        field_l = null;
        field_r = null;
        field_P = null;
    }

    final void scaleMeshVertices(int param0, int param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var7 = SolKnight.field_L ? 1 : 0;
        if (param0 != 8292) {
          this.setMeshBoundsValid(false);
        }
        for (var6 = 0; var6 < this.field_y; var6++) {
          this.field_n[var6] = (short)(param2 * this.field_n[var6] / param1);
          this.field_q[var6] = (short)(param4 * this.field_q[var6] / param1);
          this.field_z[var6] = (short)(param3 * this.field_z[var6] / param1);
        }
        this.setMeshBoundsValid(false);
    }

    final void translateMeshVertices(int param0, int param1, int param2, int param3) {
        int var6 = SolKnight.field_L ? 1 : 0;
        int var5 = 0;
        if (param1 != -32768) {
          this.scaleMeshVertices(56, -36, 64, 112, -90);
        }
        while (this.field_y > var5) {
          this.field_n[var5] = (short)(this.field_n[var5] + param0);
          this.field_q[var5] = (short)(this.field_q[var5] + param2);
          this.field_z[var5] = (short)(this.field_z[var5] + param3);
          var5++;
        }
        this.setMeshBoundsValid(false);
    }

    StarSpritesAndAccountText() {
        this.field_f = false;
        this.field_j = (byte) 0;
    }

    static {
        field_P = "This password contains repeated characters, and would be easy to guess";
    }
}
