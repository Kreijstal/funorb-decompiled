/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoftwareMesh {
    static String field_u;
    static CrossfadingMidiPcmStream field_n;
    short[] field_Q;
    short[] field_r;
    int field_S;
    int field_D;
    short field_K;
    static String field_j;
    int[] field_v;
    int field_E;
    short[] field_N;
    int field_k;
    short[] field_q;
    short[] field_m;
    short[] field_L;
    int[] field_s;
    short field_F;
    short[] field_c;
    static String field_R;
    short[] field_O;
    int field_t;
    int field_B;
    int[] field_f;
    int[] field_l;
    short[] field_P;
    short[] field_p;
    private boolean field_i;
    short[] field_d;
    short[] field_J;
    int[] field_y;
    static int field_o;
    short field_w;
    int[] field_M;
    int[] field_A;
    short[] field_C;
    int[] field_b;
    short[] field_g;
    short[] field_I;
    int[] field_z;
    byte[] field_x;
    byte field_G;
    short[] field_h;
    short[] field_a;
    short[] field_e;

    public static void clearStaticReferences(boolean param0) {
        field_n = null;
        field_R = null;
        field_u = null;
        if (!param0) {
          return;
        }
        field_j = null;
    }

    final void computeVertexBounds(byte param0) {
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
        var12 = Vertigo2.field_L ? 1 : 0;
        if (this.field_i) {
          return;
        }
        this.field_i = true;
        var2 = 32767;
        var3 = 32767;
        var4 = 32767;
        if (param0 != 117) {
          this.computeVertexBounds((byte) -11);
        }
        var5 = -32768;
        var6 = -32768;
        var7 = -32768;
        for (var8 = 0; var8 < this.field_F; var8++) {
          var9 = this.field_I[var8];
          var10 = this.field_r[var8];
          if (var9 > var5) {
            var5 = var9;
          }
          if (var2 > var9) {
            var2 = var9;
          }
          if (var6 < var10) {
            var6 = var10;
          }
          if (var10 < var3) {
            var3 = var10;
          }
          var11 = this.field_m[var8];
          if (var11 < var4) {
            var4 = var11;
          }
          if (var11 > var7) {
            var7 = var11;
          }
        }
        this.field_S = var2;
        this.field_t = var3;
        this.field_D = var5;
        this.field_B = var4;
        this.field_E = var6;
        this.field_k = var7;
    }

    final static char toTitleCasePreservingSpecialLetters(boolean param0, char param1) {
        if (param1 != 181 &&
          param1 != 402) {
          if (!param0) {
            SoftwareMesh.toTitleCasePreservingSpecialLetters(true, 'f');
          }
          return Character.toTitleCase(param1);
        }
        return param1;
    }

    private final void invalidateVertexBounds(boolean param0) {
        this.field_i = false;
        if (!param0) {
          this.field_O = (short[]) null;
        }
    }

    final void scaleVertices(int param0, byte param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var8 = Vertigo2.field_L ? 1 : 0;
        for (var6 = 0; this.field_F > var6; var6++) {
          this.field_I[var6] = (short)(param0 * this.field_I[var6] / param4);
          this.field_r[var6] = (short)(param2 * this.field_r[var6] / param4);
          this.field_m[var6] = (short)(this.field_m[var6] * param3 / param4);
        }
        int var7 = -7 / ((-70 - param1) / 45);
        this.invalidateVertexBounds(true);
    }

    final void translateVertices(int param0, int param1, int param2, int param3) {
        int var6 = 0;
        int var7 = Vertigo2.field_L ? 1 : 0;
        int var5 = -72 % ((param3 - 67) / 57);
        for (var6 = 0; var6 < this.field_F; var6++) {
          this.field_I[var6] = (short)(this.field_I[var6] + param2);
          this.field_r[var6] = (short)(this.field_r[var6] + param0);
          this.field_m[var6] = (short)(this.field_m[var6] + param1);
        }
        this.invalidateVertexBounds(true);
    }

    SoftwareMesh() {
        this.field_i = false;
        this.field_G = (byte) 0;
    }

    static {
        field_u = "<%0> and <%1> drew!";
        field_j = "Asking for or providing contact information";
        field_R = "<%0> is not on your ignore list.";
    }
}
