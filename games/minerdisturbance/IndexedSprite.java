/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IndexedSprite extends IndexedSpriteState {
    byte[] field_m;
    int[] field_n;

    private final static void blitIndexedAlpha(int[] param0, byte[] param1, int[] param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        int var11 = 0;
        int var12 = 0;
        int incrementValue$12 = 0;
        int var10;
        int var13;
        int var14;
        var10 = 256 - param9;
        for (var11 = -param6; var11 < 0; var11++) {
          for (var12 = -param5; var12 < 0; var12++) {
            var13 = param1[param3++];
            if (var13 == 0) {
              param4++;
            } else {
              var13 = param2[var13 & 255];
              var14 = param0[param4];
              incrementValue$12 = param4;
              param4++;
              param0[incrementValue$12] = ((var13 & 16711935) * param9 + (var14 & 16711935) * var10 & -16711936) + ((var13 & 65280) * param9 + (var14 & 65280) * var10 & 16711680) >> 8;
            }
          }
          param4 = param4 + param7;
          param3 = param3 + param8;
        }
    }

    final void drawOpaque(int param0, int param1) {
        int var9 = 0;
        int var9Lifetime1;
        int var9Lifetime2;
        param0 = param0 + this.field_b;
        param1 = param1 + this.field_e;
        int var3 = param0 + param1 * SoftwareRasterizer.field_g;
        int var4 = 0;
        int var5 = this.field_f;
        int var6 = this.field_a;
        int var7 = SoftwareRasterizer.field_g - var6;
        int var8 = 0;
        if (param1 < SoftwareRasterizer.field_d) {
          var9 = SoftwareRasterizer.field_d - param1;
          var5 = var5 - var9;
          param1 = SoftwareRasterizer.field_d;
          var4 = var4 + var9 * var6;
          var3 = var3 + var9 * SoftwareRasterizer.field_g;
        }
        if (param1 + var5 > SoftwareRasterizer.field_e) {
          var5 = var5 - (param1 + var5 - SoftwareRasterizer.field_e);
        }
        if (param0 < SoftwareRasterizer.field_a) {
          var9Lifetime1 = SoftwareRasterizer.field_a - param0;
          var6 = var6 - var9Lifetime1;
          param0 = SoftwareRasterizer.field_a;
          var4 = var4 + var9Lifetime1;
          var3 = var3 + var9Lifetime1;
          var8 = var8 + var9Lifetime1;
          var7 = var7 + var9Lifetime1;
        }
        if (param0 + var6 > SoftwareRasterizer.field_k) {
          var9Lifetime2 = param0 + var6 - SoftwareRasterizer.field_k;
          var6 = var6 - var9Lifetime2;
          var8 = var8 + var9Lifetime2;
          var7 = var7 + var9Lifetime2;
        }
        if (var6 > 0) {
          if (var5 <= 0) {
            return;
          }
          IndexedSprite.blitIndexedOpaque(SoftwareRasterizer.field_f, this.field_m, this.field_n, var4, var3, var6, var5, var7, var8);
          return;
        }
    }

    final void drawAlpha(int param0, int param1, int param2) {
        int var10 = 0;
        int var10Lifetime1;
        int var10Lifetime2;
        param0 = param0 + this.field_b;
        param1 = param1 + this.field_e;
        int var4 = param0 + param1 * SoftwareRasterizer.field_g;
        int var5 = 0;
        int var6 = this.field_f;
        int var7 = this.field_a;
        int var8 = SoftwareRasterizer.field_g - var7;
        int var9 = 0;
        if (param1 < SoftwareRasterizer.field_d) {
          var10 = SoftwareRasterizer.field_d - param1;
          var6 = var6 - var10;
          param1 = SoftwareRasterizer.field_d;
          var5 = var5 + var10 * var7;
          var4 = var4 + var10 * SoftwareRasterizer.field_g;
        }
        if (param1 + var6 > SoftwareRasterizer.field_e) {
          var6 = var6 - (param1 + var6 - SoftwareRasterizer.field_e);
        }
        if (param0 < SoftwareRasterizer.field_a) {
          var10Lifetime1 = SoftwareRasterizer.field_a - param0;
          var7 = var7 - var10Lifetime1;
          param0 = SoftwareRasterizer.field_a;
          var5 = var5 + var10Lifetime1;
          var4 = var4 + var10Lifetime1;
          var9 = var9 + var10Lifetime1;
          var8 = var8 + var10Lifetime1;
        }
        if (param0 + var7 > SoftwareRasterizer.field_k) {
          var10Lifetime2 = param0 + var7 - SoftwareRasterizer.field_k;
          var7 = var7 - var10Lifetime2;
          var9 = var9 + var10Lifetime2;
          var8 = var8 + var10Lifetime2;
        }
        if (var7 > 0) {
          if (var6 <= 0) {
            return;
          }
          IndexedSprite.blitIndexedAlpha(SoftwareRasterizer.field_f, this.field_m, this.field_n, var5, var4, var7, var6, var8, var9, param2);
          return;
        }
    }

    final void draw(int param0, int param1) {
        int var9 = 0;
        int var9Lifetime1;
        int var9Lifetime2;
        param0 = param0 + this.field_b;
        param1 = param1 + this.field_e;
        int var3 = param0 + param1 * SoftwareRasterizer.field_g;
        int var4 = 0;
        int var5 = this.field_f;
        int var6 = this.field_a;
        int var7 = SoftwareRasterizer.field_g - var6;
        int var8 = 0;
        if (param1 < SoftwareRasterizer.field_d) {
          var9 = SoftwareRasterizer.field_d - param1;
          var5 = var5 - var9;
          param1 = SoftwareRasterizer.field_d;
          var4 = var4 + var9 * var6;
          var3 = var3 + var9 * SoftwareRasterizer.field_g;
        }
        if (param1 + var5 > SoftwareRasterizer.field_e) {
          var5 = var5 - (param1 + var5 - SoftwareRasterizer.field_e);
        }
        if (param0 < SoftwareRasterizer.field_a) {
          var9Lifetime1 = SoftwareRasterizer.field_a - param0;
          var6 = var6 - var9Lifetime1;
          param0 = SoftwareRasterizer.field_a;
          var4 = var4 + var9Lifetime1;
          var3 = var3 + var9Lifetime1;
          var8 = var8 + var9Lifetime1;
          var7 = var7 + var9Lifetime1;
        }
        if (param0 + var6 > SoftwareRasterizer.field_k) {
          var9Lifetime2 = param0 + var6 - SoftwareRasterizer.field_k;
          var6 = var6 - var9Lifetime2;
          var8 = var8 + var9Lifetime2;
          var7 = var7 + var9Lifetime2;
        }
        if (var6 > 0) {
          if (var5 <= 0) {
            return;
          }
          IndexedSprite.blitIndexed(SoftwareRasterizer.field_f, this.field_m, this.field_n, 0, var4, var3, var6, var5, var7, var8);
          return;
        }
    }

    private final static void blitIndexedSkipRuns(int param0, byte[] param1, int param2, int param3, int param4, int[] param5, int[] param6, int param7, int param8, int param9, int param10, int param11) {
        int incrementValue$13 = 0;
        int incrementValue$14 = 0;
        param10 = -param11;
        while (true) {
          if (param10 >= 0) {
            return;
          }
          param4 = param7;
          if (param2 > 0 &&
            param1[param2 - 1] == -1) {
            param4--;
            param2++;
            param3++;
          }
          {
            while (!(param4 <= 0)) {
              param0 = param1[param2++];
              param4--;
              if (param0 == 0) {
                param3++;
                continue;
              }
              if (param0 != -1) {
                incrementValue$13 = param3;
                param3++;
                param5[incrementValue$13] = param6[param0 & 255];
                continue;
              }
              incrementValue$14 = param2;
              param2++;
              param0 = param1[incrementValue$14] & 255;
              param4--;
              param0 = param0 + param0;
              if (param0 > param4) {
                param0 = param4;
              }
              param2 = param2 + param0;
              param4 = param4 - param0;
              param3 = param3 + (param0 + 2);
            }
            {
              param3 = param3 + param8;
              param2 = param2 + param9;
              param10++;
            }
          }
        }
    }

    private final static void blitIndexedOpaque(int[] param0, byte[] param1, int[] param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        int var10 = 0;
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int incrementValue$2 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        int incrementValue$6 = 0;
        int incrementValue$7 = 0;
        int incrementValue$8 = 0;
        int incrementValue$9 = 0;
        int var11 = 0;
        int var9 = -(param5 >> 2);
        int var11Lifetime1;
        param5 = -(param5 & 3);
        for (var10 = -param6; var10 < 0; var10++) {
          for (var11 = var9; var11 < 0; var11++) {
            incrementValue$0 = param4;
            param4++;
            incrementValue$1 = param3;
            param3++;
            param0[incrementValue$0] = param2[param1[incrementValue$1] & 255];
            incrementValue$2 = param4;
            param4++;
            incrementValue$3 = param3;
            param3++;
            param0[incrementValue$2] = param2[param1[incrementValue$3] & 255];
            incrementValue$4 = param4;
            param4++;
            incrementValue$5 = param3;
            param3++;
            param0[incrementValue$4] = param2[param1[incrementValue$5] & 255];
            incrementValue$6 = param4;
            param4++;
            incrementValue$7 = param3;
            param3++;
            param0[incrementValue$6] = param2[param1[incrementValue$7] & 255];
          }
          for (var11Lifetime1 = param5; var11Lifetime1 < 0; var11Lifetime1++) {
            incrementValue$8 = param4;
            param4++;
            incrementValue$9 = param3;
            param3++;
            param0[incrementValue$8] = param2[param1[incrementValue$9] & 255];
          }
          param4 = param4 + param7;
          param3 = param3 + param8;
        }
    }

    final void encodeTransparentRuns() {
        int var2 = 0;
        int var4 = 0;
        int var1;
        int var3;
        int var5;
        if (this.field_n.length > 255) {
          throw new IllegalStateException();
        }
        var1 = this.field_a * this.field_f - 1;
        for (var2 = this.field_f - 1; var2 >= 0; var2--) {
          var3 = 0;
          for (var4 = this.field_a - 1; var4 >= 0; var4--) {
            var5 = this.field_m[var1];
            if (var5 != 0) {
              var3 = 0;
            } else {
              var3++;
              if (var3 == 512) {
                var3 = 510;
              }
              if ((var3 & 1) == 0) {
                this.field_m[var1] = (byte)-1;
                this.field_m[var1 + 1] = (byte)(var3 - 2 >> 1);
              }
            }
            var1--;
          }
        }
    }

    final void drawWithIndexedSkipRuns(int param0, int param1) {
        int var9 = 0;
        int var9Lifetime1;
        int var9Lifetime2;
        param0 = param0 + this.field_b;
        param1 = param1 + this.field_e;
        int var3 = param0 + param1 * SoftwareRasterizer.field_g;
        int var4 = 0;
        int var5 = this.field_f;
        int var6 = this.field_a;
        int var7 = SoftwareRasterizer.field_g - var6;
        int var8 = 0;
        if (param1 < SoftwareRasterizer.field_d) {
          var9 = SoftwareRasterizer.field_d - param1;
          var5 = var5 - var9;
          param1 = SoftwareRasterizer.field_d;
          var4 = var4 + var9 * var6;
          var3 = var3 + var9 * SoftwareRasterizer.field_g;
        }
        if (param1 + var5 > SoftwareRasterizer.field_e) {
          var5 = var5 - (param1 + var5 - SoftwareRasterizer.field_e);
        }
        if (param0 < SoftwareRasterizer.field_a) {
          var9Lifetime1 = SoftwareRasterizer.field_a - param0;
          var6 = var6 - var9Lifetime1;
          param0 = SoftwareRasterizer.field_a;
          var4 = var4 + var9Lifetime1;
          var3 = var3 + var9Lifetime1;
          var8 = var8 + var9Lifetime1;
          var7 = var7 + var9Lifetime1;
        }
        if (param0 + var6 > SoftwareRasterizer.field_k) {
          var9Lifetime2 = param0 + var6 - SoftwareRasterizer.field_k;
          var6 = var6 - var9Lifetime2;
          var8 = var8 + var9Lifetime2;
          var7 = var7 + var9Lifetime2;
        }
        if (var6 > 0) {
          if (var5 <= 0) {
            return;
          }
          IndexedSprite.blitIndexedSkipRuns(0, this.field_m, var4, var3, 0, SoftwareRasterizer.field_f, this.field_n, var6, var7, var8, 0, var5);
          return;
        }
    }

    private final static void blitIndexed(int[] param0, byte[] param1, int[] param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        int var11 = 0;
        int incrementValue$3 = 0;
        int incrementValue$5 = 0;
        int incrementValue$7 = 0;
        int incrementValue$9 = 0;
        int incrementValue$1 = 0;
        int var10;
        int var12;
        int var12Lifetime1;
        var10 = -(param6 >> 2);
        param6 = -(param6 & 3);
        for (var11 = -param7; var11 < 0; var11++) {
          for (var12 = var10; var12 < 0; var12++) {
            param3 = param1[param4++];
            if (param3 == 0) {
              param5++;
            } else {
              incrementValue$3 = param5;
              param5++;
              param0[incrementValue$3] = param2[param3 & 255];
            }
            param3 = param1[param4++];
            if (param3 == 0) {
              param5++;
            } else {
              incrementValue$5 = param5;
              param5++;
              param0[incrementValue$5] = param2[param3 & 255];
            }
            param3 = param1[param4++];
            if (param3 == 0) {
              param5++;
            } else {
              incrementValue$7 = param5;
              param5++;
              param0[incrementValue$7] = param2[param3 & 255];
            }
            param3 = param1[param4++];
            if (param3 == 0) {
              param5++;
            } else {
              incrementValue$9 = param5;
              param5++;
              param0[incrementValue$9] = param2[param3 & 255];
            }
          }
          for (var12Lifetime1 = param6; var12Lifetime1 < 0; var12Lifetime1++) {
            param3 = param1[param4++];
            if (param3 == 0) {
              param5++;
            } else {
              incrementValue$1 = param5;
              param5++;
              param0[incrementValue$1] = param2[param3 & 255];
            }
          }
          param5 = param5 + param8;
          param4 = param4 + param9;
        }
    }

    IndexedSprite(int param0, int param1, int param2, int param3, int param4, int param5, byte[] param6, int[] param7) {
        this.field_j = param0;
        this.field_k = param1;
        this.field_b = param2;
        this.field_e = param3;
        this.field_a = param4;
        this.field_f = param5;
        this.field_m = param6;
        this.field_n = param7;
    }

    IndexedSprite(int param0, int param1, int param2) {
        this.field_a = param0;
        this.field_j = param0;
        this.field_f = param1;
        this.field_k = param1;
        this.field_e = 0;
        this.field_b = 0;
        this.field_m = new byte[param0 * param1];
        this.field_n = new int[param2];
    }
}
