/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BlastEffectRenderer {
    private int field_d;
    private ModelAnimationPlayer field_f;
    static int field_i;
    private int field_b;
    private int[][] field_a;
    private BlastDebrisModel[] field_c;
    private int[] field_e;
    private int field_h;
    private int field_g;
    private int[][] field_j;
    byte field_k;

    final void expireBlastEffect(int param0) {
        if (param0 >= -52) {
          this.getActiveDebrisModels(-19);
        }
        this.field_b = 50;
    }

    final void drawBlastEffect(int[] param0, int param1) {
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        SoftwareModelMesh var6 = null;
        var4 = Vertigo2.field_L ? 1 : 0;
        try {
          if (this.field_f.isAnimationFinished(-128)) {
            return;
          }
          if (this.field_b < 20) {
            for (var3_int = 0; var3_int < 100; var3_int++) {
              QuickChatPhraseArchive.projectAndDrawSceneSprite(param0, this.field_j[var3_int][2] >> 4, LevelRenderer.field_o, this.field_j[var3_int][1] >> 4, 128, MedalTimeAndNameStatus.field_b.field_t << 2, this.field_j[var3_int][0] >> 4, 10, MedalTimeAndNameStatus.field_b.field_y << 2);
            }
          } else {
            if (this.field_b <= 50) {
              var5 = 0;
              var3_int = var5;
              while (var5 < 100) {
                QuickChatPhraseArchive.projectAndDrawSceneSprite(param0, this.field_j[var5][2] >> 4, LevelRenderer.field_o, this.field_j[var5][1] >> 4, 80 - (this.field_b * 4 - 128), MedalTimeAndNameStatus.field_b.field_t << 2, this.field_j[var5][0] >> 4, 10, MedalTimeAndNameStatus.field_b.field_y << 2);
                var5++;
              }
            }
          }
          LobbyInitializationAndMath.buildEulerRotationTransform(this.field_g, this.field_h, 0, 0, this.field_e, (byte) -74, this.field_d);
          if (param1 != -926966430) {
            this.startBlastEffect(-104, -100, -78, -48, (int[][]) null, (byte) 69);
          }
          var6 = (SoftwareModelMesh) (this.field_f.createAnimatedModelCopy(false, false, false, MusicPatchPcmStream.field_r.createModelMesh(110, 1560, 10, -10, -5)));
          var6.drawTransformed(param0, this.field_e);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_17_0 = var3;
          stackIn_17_1 = new StringBuilder().append("cq.A(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(')').toString());
        }
    }

    final void startBlastEffect(int param0, int param1, int param2, int param3, int[][] param4, byte param5) {
        int var7_int = 0;
        int var9 = 0;
        int var11 = 0;
        int var10 = Vertigo2.field_L ? 1 : 0;
        int var7_intLifetime1;
        if (this.field_b < 50) {
          return;
        }
        try {
          this.field_g = param2;
          this.field_d = param3;
          this.field_h = param1;
          var7_int = 0;
          int var8 = 32 % ((param0 - 55) / 46);
          while (var7_int < 100) {
            this.field_j[var7_int][0] = param2 << 4;
            this.field_j[var7_int][1] = param3 << 4;
            this.field_j[var7_int][2] = param1 << 4;
            var9 = var7_int * 2048 / 100;
            this.field_a[var7_int][0] = TriangleRasterizer.field_h[var9];
            this.field_a[var7_int][1] = TriangleRasterizer.field_j[var9];
            var7_int++;
          }
          this.field_k = param5;
          var11 = 0;
          var7_intLifetime1 = var11;
          while (var11 < param5) {
            this.field_c[var11].setDebrisModelAndPosition(param4[var11][1], param4[var11][3], param4[var11][0], param4[var11][2], -107, this.field_f);
            var11++;
          }
          this.field_f.startAnimation(CanvasInputAndMusicPatchSupport.field_b[26], (byte) 78);
          this.field_b = 0;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "cq.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ')');
        }
    }

    final void advanceBlastEffect(byte param0) {
        int[] dupTemp$0 = null;
        int[] dupTemp$1 = null;
        int[] dupTemp$2 = null;
        int[] dupTemp$3 = null;
        int var2;
        int var3;
        int var2Lifetime1;
        int var2Lifetime2;
        var3 = Vertigo2.field_L ? 1 : 0;
        if (param0 != 68) {
          this.startBlastEffect(55, 9, -77, -47, (int[][]) null, (byte) -61);
        }
        this.field_f.tickAnimation(-660903963);
        if (this.field_b > 6) {
          for (var2 = 0; var2 < 100; var2++) {
            dupTemp$0 = this.field_a[var2];
            dupTemp$0[0] = dupTemp$0[0] >> 1;
            dupTemp$1 = this.field_a[var2];
            dupTemp$1[1] = dupTemp$1[1] >> 1;
          }
        }
        for (var2Lifetime1 = 0; 100 > var2Lifetime1; var2Lifetime1++) {
          dupTemp$2 = this.field_j[var2Lifetime1];
          dupTemp$2[0] = dupTemp$2[0] + (this.field_a[var2Lifetime1][0] >> 7);
          dupTemp$3 = this.field_j[var2Lifetime1];
          dupTemp$3[2] = dupTemp$3[2] + (this.field_a[var2Lifetime1][1] >> 7);
        }
        for (var2Lifetime2 = 0; var2Lifetime2 < this.field_k; var2Lifetime2++) {
          this.field_c[var2Lifetime2].checkDebrisTickGuard((byte) 112);
        }
        this.field_b = this.field_b + 1;
    }

    final BlastDebrisModel[] getActiveDebrisModels(int param0) {
        if (~this.field_b <= param0) {
          return null;
        }
        return this.field_c;
    }

    BlastEffectRenderer() {
        int var1 = 0;
        this.field_e = new int[12];
        this.field_a = new int[100][2];
        this.field_j = new int[100][3];
        this.field_b = 50;
        this.field_f = new ModelAnimationPlayer();
        this.field_c = new BlastDebrisModel[9];
        for (var1 = 0; var1 < this.field_c.length; var1++) {
          this.field_c[var1] = new BlastDebrisModel();
        }
        this.field_k = (byte) 0;
    }

    static {
    }
}
