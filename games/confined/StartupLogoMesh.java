/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupLogoMesh {
    int[] field_N;
    int[] field_i;
    byte[] field_P;
    int field_L;
    short[] field_m;
    short[] field_o;
    short[] field_x;
    int[] field_d;
    int field_e;
    short[] field_y;
    short field_g;
    short[] field_a;
    int field_t;
    static AnimatedStoryPanel field_f;
    int[] field_q;
    static String field_D;
    short[] field_v;
    short field_w;
    short[] field_k;
    int[] field_M;
    int field_O;
    short[] field_G;
    int[] field_H;
    short[] field_u;
    short[] field_j;
    short[] field_z;
    short[] field_J;
    short[] field_l;
    int field_I;
    static RgbSprite field_K;
    short[] field_r;
    int[] field_c;
    short[] field_h;
    int field_s;
    short[] field_F;
    int[] field_Q;
    short[] field_E;
    int[] field_n;
    short field_b;
    short[] field_C;
    private boolean field_p;
    byte field_A;

    final void translateVertices(int param0, int param1, int param2, int param3) {
        int var5 = 0;
        int var6 = Confined.field_J ? 1 : 0;
        int var5Lifetime1;
        for (var5 = 0; this.field_b > var5; var5++) {
          this.field_x[var5] = (short)(this.field_x[var5] + param3);
          this.field_v[var5] = (short)(this.field_v[var5] + param0);
          this.field_F[var5] = (short)(this.field_F[var5] + param1);
        }
        var5Lifetime1 = 104 % ((67 - param2) / 37);
        this.invalidateBounds((byte) 67);
    }

    final void computeBoundsIfNeeded(int param0) {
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
        var12 = Confined.field_J ? 1 : 0;
        if (this.field_p) {
          return;
        }
        this.field_p = true;
        var2 = 32767;
        var3 = 32767;
        var4 = 32767;
        var5 = -32768;
        var6 = -32768;
        var7 = -32768;
        for (var8 = 0; var8 < this.field_b; var8++) {
          var9 = this.field_x[var8];
          var10 = this.field_v[var8];
          if (var9 < var2) {
            var2 = var9;
          }
          var11 = this.field_F[var8];
          if (var10 > var6) {
            var6 = var10;
          }
          if (var5 < var9) {
            var5 = var9;
          }
          if (var3 > var10) {
            var3 = var10;
          }
          if (var11 < var4) {
            var4 = var11;
          }
          if (var7 < var11) {
            var7 = var11;
          }
        }
        this.field_t = var4;
        if (param0 != 27915) {
          this.field_m = (short[]) null;
        }
        this.field_s = var7;
        this.field_I = var5;
        this.field_O = var2;
        this.field_e = var6;
        this.field_L = var3;
    }

    final static void submitLoginFields(String param0, byte param1, String param2) {
        try {
          HighscoreSubmissionRequest.beginLoginWithCredentials(false, param2, 14451, param0);
          if (param1 != 38) {
            field_f = (AnimatedStoryPanel) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "rm.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          return;
        }
        field_f = null;
        field_K = null;
        field_D = null;
    }

    private final void invalidateBounds(byte param0) {
        if (param0 != 67) {
          this.scaleVertices(-14, 92, -74, (byte) 120, -21);
        }
        this.field_p = false;
    }

    final void scaleVertices(int param0, int param1, int param2, byte param3, int param4) {
        int var6 = 0;
        int var7 = Confined.field_J ? 1 : 0;
        for (var6 = 0; this.field_b > var6; var6++) {
          this.field_x[var6] = (short)(param4 * this.field_x[var6] / param1);
          this.field_v[var6] = (short)(this.field_v[var6] * param2 / param1);
          this.field_F[var6] = (short)(param0 * this.field_F[var6] / param1);
        }
        if (param3 != 56) {
          String var8 = (String) null;
          StartupLogoMesh.submitLoginFields((String) null, (byte) -76, (String) null);
        }
        this.invalidateBounds((byte) 67);
    }

    StartupLogoMesh() {
        this.field_A = (byte) 0;
        this.field_p = false;
    }

    static {
        field_D = "Type your age in years";
    }
}
