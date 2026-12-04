/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IndexedSprite extends IndexedSpriteState {
    byte[] field_j;
    int[] field_i;

    final void drawScaled(int param0, int param1, int param2, int param3) {
        int var13 = 0;
        int var15 = 0;
        int var5 = this.field_h;
        int var6 = this.field_e;
        int var7 = 0;
        int var8 = 0;
        int var9 = this.field_d;
        int var10 = this.field_g;
        int var11 = (var9 << 16) / param2;
        int var12 = (var10 << 16) / param3;
        int var13Lifetime1;
        int var13Lifetime2;
        int var15Lifetime1;
        int var15Lifetime2;
        if (this.field_b > 0) {
          var13 = ((this.field_b << 16) + var11 - 1) / var11;
          param0 = param0 + var13;
          var7 = var7 + (var13 * var11 - (this.field_b << 16));
        }
        if (this.field_a > 0) {
          var13Lifetime1 = ((this.field_a << 16) + var12 - 1) / var12;
          param1 = param1 + var13Lifetime1;
          var8 = var8 + (var13Lifetime1 * var12 - (this.field_a << 16));
        }
        if (var5 < var9) {
          param2 = ((var5 << 16) - var7 + var11 - 1) / var11;
        }
        if (var6 < var10) {
          param3 = ((var6 << 16) - var8 + var12 - 1) / var12;
        }
        var13Lifetime2 = param0 + param1 * SoftwareRasterizer.field_i;
        int var14 = SoftwareRasterizer.field_i - param2;
        if (param1 + param3 > SoftwareRasterizer.field_e) {
          param3 = param3 - (param1 + param3 - SoftwareRasterizer.field_e);
        }
        if (param1 < SoftwareRasterizer.field_f) {
          var15 = SoftwareRasterizer.field_f - param1;
          param3 = param3 - var15;
          var13Lifetime2 = var13Lifetime2 + var15 * SoftwareRasterizer.field_i;
          var8 = var8 + var12 * var15;
        }
        if (param0 + param2 > SoftwareRasterizer.field_h) {
          var15Lifetime1 = param0 + param2 - SoftwareRasterizer.field_h;
          param2 = param2 - var15Lifetime1;
          var14 = var14 + var15Lifetime1;
        }
        if (param0 < SoftwareRasterizer.field_j) {
          var15Lifetime2 = SoftwareRasterizer.field_j - param0;
          param2 = param2 - var15Lifetime2;
          var13Lifetime2 = var13Lifetime2 + var15Lifetime2;
          var7 = var7 + var11 * var15Lifetime2;
          var14 = var14 + var15Lifetime2;
        }
        IndexedSprite.blitIndexedScaled(SoftwareRasterizer.field_b, this.field_j, this.field_i, var7, var8, var13Lifetime2, var14, param2, param3, var11, var12, var5);
    }

    final void drawFlippedHorizontal(int param0, int param1) {
        int var9 = 0;
        int var9Lifetime1;
        int var9Lifetime2;
        param0 = param0 + (this.field_d - this.field_h - this.field_b);
        param1 = param1 + this.field_a;
        int var3 = param0 + param1 * SoftwareRasterizer.field_i;
        int var4 = this.field_h - 1;
        int var5 = this.field_e;
        int var6 = this.field_h;
        int var7 = SoftwareRasterizer.field_i - var6;
        int var8 = var6 + var6;
        if (param1 < SoftwareRasterizer.field_f) {
          var9 = SoftwareRasterizer.field_f - param1;
          var5 = var5 - var9;
          param1 = SoftwareRasterizer.field_f;
          var4 = var4 + var9 * var6;
          var3 = var3 + var9 * SoftwareRasterizer.field_i;
        }
        if (param1 + var5 > SoftwareRasterizer.field_e) {
          var5 = var5 - (param1 + var5 - SoftwareRasterizer.field_e);
        }
        if (param0 < SoftwareRasterizer.field_j) {
          var9Lifetime1 = SoftwareRasterizer.field_j - param0;
          var6 = var6 - var9Lifetime1;
          param0 = SoftwareRasterizer.field_j;
          var4 = var4 - var9Lifetime1;
          var3 = var3 + var9Lifetime1;
          var8 = var8 - var9Lifetime1;
          var7 = var7 + var9Lifetime1;
        }
        if (param0 + var6 > SoftwareRasterizer.field_h) {
          var9Lifetime2 = param0 + var6 - SoftwareRasterizer.field_h;
          var6 = var6 - var9Lifetime2;
          var8 = var8 - var9Lifetime2;
          var7 = var7 + var9Lifetime2;
        }
        if (var6 <= 0 ||
          var5 <= 0) {
          return;
        }
        IndexedSprite.blitPaletteReverse(SoftwareRasterizer.field_b, this.field_j, this.field_i, 0, var4, var3, var6, var5, var7, var8);
    }

    final void draw(int param0, int param1) {
        int var9 = 0;
        int var9Lifetime1;
        int var9Lifetime2;
        param0 = param0 + this.field_b;
        param1 = param1 + this.field_a;
        int var3 = param0 + param1 * SoftwareRasterizer.field_i;
        int var4 = 0;
        int var5 = this.field_e;
        int var6 = this.field_h;
        int var7 = SoftwareRasterizer.field_i - var6;
        int var8 = 0;
        if (param1 < SoftwareRasterizer.field_f) {
          var9 = SoftwareRasterizer.field_f - param1;
          var5 = var5 - var9;
          param1 = SoftwareRasterizer.field_f;
          var4 = var4 + var9 * var6;
          var3 = var3 + var9 * SoftwareRasterizer.field_i;
        }
        if (param1 + var5 > SoftwareRasterizer.field_e) {
          var5 = var5 - (param1 + var5 - SoftwareRasterizer.field_e);
        }
        if (param0 < SoftwareRasterizer.field_j) {
          var9Lifetime1 = SoftwareRasterizer.field_j - param0;
          var6 = var6 - var9Lifetime1;
          param0 = SoftwareRasterizer.field_j;
          var4 = var4 + var9Lifetime1;
          var3 = var3 + var9Lifetime1;
          var8 = var8 + var9Lifetime1;
          var7 = var7 + var9Lifetime1;
        }
        if (param0 + var6 > SoftwareRasterizer.field_h) {
          var9Lifetime2 = param0 + var6 - SoftwareRasterizer.field_h;
          var6 = var6 - var9Lifetime2;
          var8 = var8 + var9Lifetime2;
          var7 = var7 + var9Lifetime2;
        }
        if (var6 <= 0 ||
          var5 <= 0) {
          return;
        }
        IndexedSprite.blitIndexed(SoftwareRasterizer.field_b, this.field_j, this.field_i, 0, var4, var3, var6, var5, var7, var8);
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

    final void drawAlpha(int param0, int param1, int param2) {
        int var10 = 0;
        int var10Lifetime1;
        int var10Lifetime2;
        param0 = param0 + this.field_b;
        param1 = param1 + this.field_a;
        int var4 = param0 + param1 * SoftwareRasterizer.field_i;
        int var5 = 0;
        int var6 = this.field_e;
        int var7 = this.field_h;
        int var8 = SoftwareRasterizer.field_i - var7;
        int var9 = 0;
        if (param1 < SoftwareRasterizer.field_f) {
          var10 = SoftwareRasterizer.field_f - param1;
          var6 = var6 - var10;
          param1 = SoftwareRasterizer.field_f;
          var5 = var5 + var10 * var7;
          var4 = var4 + var10 * SoftwareRasterizer.field_i;
        }
        if (param1 + var6 > SoftwareRasterizer.field_e) {
          var6 = var6 - (param1 + var6 - SoftwareRasterizer.field_e);
        }
        if (param0 < SoftwareRasterizer.field_j) {
          var10Lifetime1 = SoftwareRasterizer.field_j - param0;
          var7 = var7 - var10Lifetime1;
          param0 = SoftwareRasterizer.field_j;
          var5 = var5 + var10Lifetime1;
          var4 = var4 + var10Lifetime1;
          var9 = var9 + var10Lifetime1;
          var8 = var8 + var10Lifetime1;
        }
        if (param0 + var7 > SoftwareRasterizer.field_h) {
          var10Lifetime2 = param0 + var7 - SoftwareRasterizer.field_h;
          var7 = var7 - var10Lifetime2;
          var9 = var9 + var10Lifetime2;
          var8 = var8 + var10Lifetime2;
        }
        if (var7 <= 0 ||
          var6 <= 0) {
          return;
        }
        IndexedSprite.blitIndexedAlpha(SoftwareRasterizer.field_b, this.field_j, this.field_i, var5, var4, var7, var6, var8, var9, param2);
    }

    final RgbSprite toRgbSprite() {
        int var3 = 0;
        int var1 = this.field_h * this.field_e;
        int[] var2 = new int[var1];
        for (var3 = 0; var3 < var1; var3++) {
          var2[var3] = this.field_i[this.field_j[var3] & 255];
        }
        return new RgbSprite(this.field_d, this.field_g, this.field_b, this.field_a, this.field_h, this.field_e, var2);
    }

    final IndexedSprite copy() {
        int var3 = 0;
        IndexedSprite var1 = new IndexedSprite(this.field_h, this.field_e, this.field_i.length);
        int var3Lifetime1;
        var1.field_d = this.field_d;
        var1.field_g = this.field_g;
        var1.field_b = this.field_b;
        var1.field_a = this.field_a;
        int var2 = this.field_j.length;
        for (var3 = 0; var3 < var2; var3++) {
          var1.field_j[var3] = this.field_j[var3];
        }
        var2 = this.field_i.length;
        int var4 = 0;
        var3Lifetime1 = var4;
        while (var4 < var2) {
          var1.field_i[var4] = this.field_i[var4];
          var4++;
        }
        return var1;
    }

    private final static void blitIndexedScaled(int[] param0, byte[] param1, int[] param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11) {
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int incrementValue$1 = 0;
        int var12 = param3;
        for (var13 = -param8; var13 < 0; var13++) {
          var14 = (param4 >> 16) * param11;
          for (var15 = -param7; var15 < 0; var15++) {
            var16 = param1[(param3 >> 16) + var14];
            if (var16 != 0) {
              incrementValue$1 = param5;
              param5++;
              param0[incrementValue$1] = param2[var16 & 255];
            } else {
              param5++;
            }
            param3 = param3 + param9;
          }
          param4 = param4 + param10;
          param3 = var12;
          param5 = param5 + param6;
        }
    }

    final IndexedSprite copyFlippedHorizontal() {
        int var4 = 0;
        int var3 = 0;
        IndexedSprite var1 = new IndexedSprite(this.field_h, this.field_e, this.field_i.length);
        int var3Lifetime1;
        var1.field_d = this.field_d;
        var1.field_g = this.field_g;
        var1.field_b = this.field_d - this.field_h - this.field_b;
        var1.field_a = this.field_a;
        int var2 = this.field_i.length;
        for (var3 = 0; var3 < var2; var3++) {
          var1.field_i[var3] = this.field_i[var3];
        }
        for (var3Lifetime1 = 0; var3Lifetime1 < this.field_e; var3Lifetime1++) {
          for (var4 = 0; var4 < this.field_h; var4++) {
            var1.field_j[var3Lifetime1 * this.field_h + var4] = this.field_j[var3Lifetime1 * this.field_h + this.field_h - 1 - var4];
          }
        }
        return var1;
    }

    private final static void blitPaletteReverse(int[] param0, byte[] param1, int[] param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        int var11 = 0;
        int incrementValue$2 = 0;
        int incrementValue$4 = 0;
        int incrementValue$6 = 0;
        int incrementValue$8 = 0;
        int incrementValue$0 = 0;
        int var10;
        int var12;
        int var12Lifetime1;
        var10 = -(param6 >> 2);
        param6 = -(param6 & 3);
        for (var11 = -param7; var11 < 0; var11++) {
          for (var12 = var10; var12 < 0; var12++) {
            incrementValue$2 = param4;
            param4--;
            param3 = param2[param1[incrementValue$2] & 255];
            if (param3 == 0) {
              param5++;
            } else {
              param0[param5++] = param3;
            }
            incrementValue$4 = param4;
            param4--;
            param3 = param2[param1[incrementValue$4] & 255];
            if (param3 == 0) {
              param5++;
            } else {
              param0[param5++] = param3;
            }
            incrementValue$6 = param4;
            param4--;
            param3 = param2[param1[incrementValue$6] & 255];
            if (param3 == 0) {
              param5++;
            } else {
              param0[param5++] = param3;
            }
            incrementValue$8 = param4;
            param4--;
            param3 = param2[param1[incrementValue$8] & 255];
            if (param3 == 0) {
              param5++;
            } else {
              param0[param5++] = param3;
            }
          }
          for (var12Lifetime1 = param6; var12Lifetime1 < 0; var12Lifetime1++) {
            incrementValue$0 = param4;
            param4--;
            param3 = param2[param1[incrementValue$0] & 255];
            if (param3 == 0) {
              param5++;
            } else {
              param0[param5++] = param3;
            }
          }
          param5 = param5 + param8;
          param4 = param4 + param9;
        }
    }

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

    final void clearPixels() {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int incrementValue$2 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        int incrementValue$6 = 0;
        int incrementValue$7 = 0;
        int incrementValue$8 = 0;
        int var1 = 0;
        int var2 = this.field_j.length - 7;
        while (var1 < var2) {
          incrementValue$0 = var1;
          var1++;
          this.field_j[incrementValue$0] = (byte) 0;
          incrementValue$1 = var1;
          var1++;
          this.field_j[incrementValue$1] = (byte) 0;
          incrementValue$2 = var1;
          var1++;
          this.field_j[incrementValue$2] = (byte) 0;
          incrementValue$3 = var1;
          var1++;
          this.field_j[incrementValue$3] = (byte) 0;
          incrementValue$4 = var1;
          var1++;
          this.field_j[incrementValue$4] = (byte) 0;
          incrementValue$5 = var1;
          var1++;
          this.field_j[incrementValue$5] = (byte) 0;
          incrementValue$6 = var1;
          var1++;
          this.field_j[incrementValue$6] = (byte) 0;
          incrementValue$7 = var1;
          var1++;
          this.field_j[incrementValue$7] = (byte) 0;
        }
        var2 += 7;
        while (var1 < var2) {
          incrementValue$8 = var1;
          var1++;
          this.field_j[incrementValue$8] = (byte) 0;
        }
    }

    IndexedSprite(int param0, int param1, int param2, int param3, int param4, int param5, byte[] param6, int[] param7) {
        this.field_d = param0;
        this.field_g = param1;
        this.field_b = param2;
        this.field_a = param3;
        this.field_h = param4;
        this.field_e = param5;
        this.field_j = param6;
        this.field_i = param7;
    }

    IndexedSprite(int param0, int param1, int param2) {
        this.field_h = param0;
        this.field_d = param0;
        this.field_e = param1;
        this.field_g = param1;
        this.field_a = 0;
        this.field_b = 0;
        this.field_j = new byte[param0 * param1];
        this.field_i = new int[param2];
    }
}
