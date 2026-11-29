/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TriangleMesh {
    short[] field_w;
    int[] field_A;
    int[] field_y;
    int field_e;
    short field_d;
    int[] field_J;
    int[] field_o;
    short[] field_t;
    short[] field_D;
    int[] field_E;
    static String[][] field_b;
    short field_x;
    int field_N;
    short[] field_F;
    short[] field_q;
    int field_h;
    short[] field_f;
    int field_B;
    int field_p;
    short field_c;
    short[] field_L;
    short[] field_r;
    short[] field_G;
    byte field_s;
    short[] field_n;
    int[] field_a;
    short[] field_m;
    short[] field_i;
    int[] field_u;
    int[] field_C;
    byte[] field_z;
    short[] field_g;
    int field_K;
    short[] field_M;
    private boolean field_v;
    short[] field_j;
    int[] field_l;
    short[] field_H;
    short[] field_k;
    short[] field_I;

    final void translateVertices(byte param0, int param1, int param2, int param3) {
        int var5 = 0;
        int var6 = TorChallenge.field_F ? 1 : 0;
        int var5Lifetime1;
        if (param0 >= 67) {
          for (var5 = 0; this.field_d > var5; var5++) {
            this.field_g[var5] = (short)(this.field_g[var5] + param1);
            this.field_t[var5] = (short)(this.field_t[var5] + param3);
            this.field_q[var5] = (short)(this.field_q[var5] + param2);
          }
          this.invalidateBounds(1);
          return;
        }
        this.field_s = (byte) 40;
        for (var5Lifetime1 = 0; this.field_d > var5Lifetime1; var5Lifetime1++) {
          this.field_g[var5Lifetime1] = (short)(this.field_g[var5Lifetime1] + param1);
          this.field_t[var5Lifetime1] = (short)(this.field_t[var5Lifetime1] + param3);
          this.field_q[var5Lifetime1] = (short)(this.field_q[var5Lifetime1] + param2);
        }
        this.invalidateBounds(1);
    }

    final void scaleVertices(int param0, int param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var7 = TorChallenge.field_F ? 1 : 0;
        for (var6 = 0; this.field_d > var6; var6++) {
          this.field_g[var6] = (short)(param0 * this.field_g[var6] / param4);
          this.field_t[var6] = (short)(param1 * this.field_t[var6] / param4);
          this.field_q[var6] = (short)(param3 * this.field_q[var6] / param4);
        }
        this.invalidateBounds(param2);
    }

    final static void drawClippedAdditiveOutline(int param0, int param1, Sprite param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        int var9_int = param2.offsetX + (param3 + (param1 - param7));
        int var10 = param6 + param3 + (param2.offsetX + param1);
        int var11 = (param2.storedHeight >> 1) + param2.offsetY + param4;
        SoftwareRasterizer.intersectClip(var9_int, 0, var10, param5 + var11);
        param2.drawAdditiveWithIntensity(param3 - 1, -1 + param4, param0);
        param2.drawAdditiveWithIntensity(param3 - 1, 1 + param4, param0);
        SoftwareRasterizer.restoreClip(PacketDiagnostics.field_c);
        SoftwareRasterizer.intersectClip(var9_int + 1, 0, 1 + var10, var11 + param5);
        param2.drawAdditiveWithIntensity(param3 + 1, -1 + param4, param0);
        param2.drawAdditiveWithIntensity(param3 + 1, param4 + 1, param0);
        SoftwareRasterizer.restoreClip(PacketDiagnostics.field_c);
        var9_int = -param6 + (param3 + param2.storedWidth) + (param2.offsetX - param1);
        var10 = -param1 + (param3 + param2.offsetX) - (-param2.storedWidth + param7);
        SoftwareRasterizer.intersectClip(var9_int, var11 - param5, var10, 480);
        if (param8 <= 56) {
          return;
        }
        try {
          param2.drawAdditiveWithIntensity(-1 + param3, param4 - 1, param0);
          param2.drawAdditiveWithIntensity(param3 - 1, 1 + param4, param0);
          SoftwareRasterizer.restoreClip(PacketDiagnostics.field_c);
          SoftwareRasterizer.intersectClip(1 + var9_int, var11 - param5, var10 + 1, 480);
          param2.drawAdditiveWithIntensity(1 + param3, param4 - 1, param0);
          param2.drawAdditiveWithIntensity(param3 + 1, param4 + 1, param0);
          SoftwareRasterizer.restoreClip(PacketDiagnostics.field_c);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "vg.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    private final void invalidateBounds(int param0) {
        this.field_v = false;
        if (param0 != 1) {
          this.field_o = (int[]) null;
        }
    }

    final static boolean isTileIndexedEnemyType(int param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          for (var2_int = 0; var2_int < 10; var2_int++) {
            if (SpriteAndPanelRenderSupport.field_g[var2_int] == param0) {
              return true;
            }
          }
          if (param1 != -1) {
            field_b = (String[][]) null;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "vg.D(" + param0 + ',' + param1 + ')');
        }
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
        var12 = TorChallenge.field_F ? 1 : 0;
        if (this.field_v) {
          return;
        }
        this.field_v = true;
        var2 = 32767;
        var3 = 32767;
        var4 = 32767;
        var5 = -32768;
        var6 = -32768;
        var7 = -32768;
        for (var8 = 0; this.field_d > var8; var8++) {
          var9 = this.field_g[var8];
          var10 = this.field_t[var8];
          if (var9 > var5) {
            var5 = var9;
          }
          if (var6 < var10) {
            var6 = var10;
          }
          if (var2 > var9) {
            var2 = var9;
          }
          if (var10 < var3) {
            var3 = var10;
          }
          var11 = this.field_q[var8];
          if (var11 > var7) {
            var7 = var11;
          }
          if (var11 < var4) {
            var4 = var11;
          }
        }
        this.field_K = var3;
        this.field_N = var6;
        this.field_p = var2;
        this.field_B = var7;
        if (param0 >= -88) {
          this.field_o = (int[]) null;
        }
        this.field_h = var4;
        this.field_e = var5;
        return;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 606002657) {
          return;
        }
        field_b = (String[][]) null;
    }

    TriangleMesh() {
        this.field_s = (byte) 0;
        this.field_v = false;
    }

    static {
        field_b = new String[][]{new String[]{"Congratulations, young ", ". You have ascended the first two towers and vanquished the first master monk. The first part of your training is complete."}, new String[]{"Congratulations, young ", ". You have ascended all six towers and vanquished the three master monks. Your training is now complete and you have reached enlightenment."}};
    }
}
