/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class JavaSoftwareRenderSprite extends RenderSprite {
    static int field_s;
    static int field_C;
    private static int field_u;
    int field_m;
    int field_g;
    int field_o;
    static int field_k;
    static int field_A;
    static int field_d;
    JavaSoftwareRenderer field_D;
    private static int field_B;
    static int field_b;
    static int field_q;
    static int field_c;
    static int field_j;
    static int field_r;
    static int field_x;
    static int field_n;
    static int field_i;
    static int field_w;
    static int field_e;
    private static int field_y;
    static int field_h;
    static int field_v;
    static int field_a;
    int field_l;
    int field_z;
    int field_p;
    static int field_f;
    private static int field_t;

    final void drawAffine(float param0, float param1, float param2, float param3, float param4, float param5, int param6, int param7, int param8, int param9) {
        if (this.field_D.isSoftwareRasterUnavailable()) {
          throw new IllegalStateException();
        }
        if (!this.prepareAffineRasterization(param0, param1, param2, param3, param4, param5)) {
          return;
        }
        field_d = param7;
        if (param6 == 1) {
          if (param6 == 1) {
            if (param8 == 0) {
              this.rasterizeAffineSprite(1, 0);
              return;
            }
            if (param8 == 1) {
              this.rasterizeAffineSprite(1, 1);
              return;
            }
            if (param8 != 2) {
              return;
            }
            this.rasterizeAffineSprite(1, 2);
            return;
          }
          if (param6 == 0) {
            if (param8 == 0) {
              this.rasterizeAffineSprite(0, 0);
              return;
            }
            if (param8 == 1) {
              this.rasterizeAffineSprite(0, 1);
              return;
            }
            if (param8 != 2) {
              return;
            }
            this.rasterizeAffineSprite(0, 2);
            return;
          }
          if (param6 == 3) {
            if (param8 == 0) {
              this.rasterizeAffineSprite(3, 0);
              return;
            }
            if (param8 == 1) {
              this.rasterizeAffineSprite(3, 1);
              return;
            }
            if (param8 != 2) {
              return;
            }
            this.rasterizeAffineSprite(3, 2);
            return;
          }
          if (param6 != 2) {
            return;
          }
          if (param8 == 0) {
            this.rasterizeAffineSprite(2, 0);
            return;
          }
          if (param8 == 1) {
            this.rasterizeAffineSprite(2, 1);
            return;
          }
          if (param8 != 2) {
            return;
          }
          this.rasterizeAffineSprite(2, 2);
          return;
        }
        field_C = param7 >>> 24;
        field_a = 256 - field_C;
        if (param6 == 0) {
          field_n = (param7 & 16711680) >> 16;
          field_e = (param7 & 65280) >> 8;
          field_b = param7 & 255;
          if (param6 == 1) {
            if (param8 == 0) {
              this.rasterizeAffineSprite(1, 0);
              return;
            }
            if (param8 == 1) {
              this.rasterizeAffineSprite(1, 1);
              return;
            }
            if (param8 != 2) {
              return;
            }
            this.rasterizeAffineSprite(1, 2);
            return;
          }
          if (param6 == 0) {
            if (param8 == 0) {
              this.rasterizeAffineSprite(0, 0);
              return;
            }
            if (param8 == 1) {
              this.rasterizeAffineSprite(0, 1);
              return;
            }
            if (param8 != 2) {
              return;
            }
            this.rasterizeAffineSprite(0, 2);
            return;
          }
          if (param6 == 3) {
            if (param8 == 0) {
              this.rasterizeAffineSprite(3, 0);
              return;
            }
            if (param8 == 1) {
              this.rasterizeAffineSprite(3, 1);
              return;
            }
            if (param8 != 2) {
              return;
            }
            this.rasterizeAffineSprite(3, 2);
            return;
          }
          if (param6 != 2) {
            return;
          }
          if (param8 == 0) {
            this.rasterizeAffineSprite(2, 0);
            return;
          }
          if (param8 == 1) {
            this.rasterizeAffineSprite(2, 1);
            return;
          }
          if (param8 != 2) {
            return;
          }
          this.rasterizeAffineSprite(2, 2);
          return;
        }
        if (param6 == 2) {
          field_B = param7 >>> 24;
          field_t = 256 - field_B;
          int var11 = (param7 & 16711935) * field_t & -16711936;
          int var12 = (param7 & 65280) * field_t & 16711680;
          field_s = (var11 | var12) >>> 8;
        }
        if (param6 == 1) {
          if (param8 == 0) {
            this.rasterizeAffineSprite(1, 0);
            return;
          }
          if (param8 == 1) {
            this.rasterizeAffineSprite(1, 1);
            return;
          }
          if (param8 != 2) {
            return;
          }
          this.rasterizeAffineSprite(1, 2);
          return;
        }
        if (param6 == 0) {
          if (param8 == 0) {
            this.rasterizeAffineSprite(0, 0);
            return;
          }
          if (param8 == 1) {
            this.rasterizeAffineSprite(0, 1);
            return;
          }
          if (param8 == 2) {
            this.rasterizeAffineSprite(0, 2);
            return;
          }
        } else if (param6 == 3) {
          if (param8 == 0) {
            this.rasterizeAffineSprite(3, 0);
            return;
          }
          if (param8 == 1) {
            this.rasterizeAffineSprite(3, 1);
            return;
          }
          if (param8 == 2) {
            this.rasterizeAffineSprite(3, 2);
            return;
          }
        } else if (param6 == 2) {
          if (param8 == 0) {
            this.rasterizeAffineSprite(2, 0);
            return;
          }
          if (param8 == 1) {
            this.rasterizeAffineSprite(2, 1);
            return;
          }
          if (param8 == 2) {
            this.rasterizeAffineSprite(2, 2);
            return;
          }
        }
    }

    final int getFullWidth() {
        return this.field_g + this.field_o + this.field_m;
    }

    private final boolean prepareAffineRasterization(float param0, float param1, float param2, float param3, float param4, float param5) {
        float var9;
        float var10;
        float var11;
        float var12;
        float var13;
        float var14;
        float var15;
        float var16;
        float var17;
        float var18;
        float var19;
        float var20;
        float var11Lifetime1;
        float var12Lifetime1;
        float var13Lifetime1;
        float var14Lifetime1;
        int var7 = this.field_g + this.field_o + this.field_m;
        int var8 = this.field_z + this.field_p + this.field_l;
        if (var7 != this.field_o) {
          var9 = (param2 - param0) / (float)var7;
          var10 = (param3 - param1) / (float)var7;
          var11 = (param4 - param0) / (float)var8;
          var12 = (param5 - param1) / (float)var8;
          var13 = var11 * (float)this.field_z;
          var14 = var12 * (float)this.field_z;
          var15 = var9 * (float)this.field_g;
          var16 = var10 * (float)this.field_g;
          var17 = -var9 * (float)this.field_m;
          var18 = -var10 * (float)this.field_m;
          var19 = -var11 * (float)this.field_l;
          var20 = -var12 * (float)this.field_l;
          param0 = param0 + (var15 + var13);
          param1 = param1 + (var16 + var14);
          param2 = param2 + (var17 + var13);
          param3 = param3 + (var18 + var14);
          param4 = param4 + (var15 + var19);
          param5 = param5 + (var16 + var20);
        } else if (var8 != this.field_p) {
          var9 = (param2 - param0) / (float)var7;
          var10 = (param3 - param1) / (float)var7;
          var11 = (param4 - param0) / (float)var8;
          var12 = (param5 - param1) / (float)var8;
          var13 = var11 * (float)this.field_z;
          var14 = var12 * (float)this.field_z;
          var15 = var9 * (float)this.field_g;
          var16 = var10 * (float)this.field_g;
          var17 = -var9 * (float)this.field_m;
          var18 = -var10 * (float)this.field_m;
          var19 = -var11 * (float)this.field_l;
          var20 = -var12 * (float)this.field_l;
          param0 = param0 + (var15 + var13);
          param1 = param1 + (var16 + var14);
          param2 = param2 + (var17 + var13);
          param3 = param3 + (var18 + var14);
          param4 = param4 + (var15 + var19);
          param5 = param5 + (var16 + var20);
        }
        float var9Lifetime1 = param4 + (param2 - param0);
        float var10Lifetime1 = param3 + (param5 - param1);
        if (!(param0 < param2)) {
          var11Lifetime1 = param2;
          var12Lifetime1 = param0;
        } else {
          var11Lifetime1 = param0;
          var12Lifetime1 = param2;
        }
        if (param4 < var11Lifetime1) {
          var11Lifetime1 = param4;
        }
        if (var9Lifetime1 < var11Lifetime1) {
          var11Lifetime1 = var9Lifetime1;
        }
        if (param4 > var12Lifetime1) {
          var12Lifetime1 = param4;
        }
        if (var9Lifetime1 > var12Lifetime1) {
          var12Lifetime1 = var9Lifetime1;
        }
        if (!(param1 < param3)) {
          var13Lifetime1 = param3;
          var14Lifetime1 = param1;
        } else {
          var13Lifetime1 = param1;
          var14Lifetime1 = param3;
        }
        if (param5 < var13Lifetime1) {
          var13Lifetime1 = param5;
        }
        if (var10Lifetime1 < var13Lifetime1) {
          var13Lifetime1 = var10Lifetime1;
        }
        if (param5 > var14Lifetime1) {
          var14Lifetime1 = param5;
        }
        if (var10Lifetime1 > var14Lifetime1) {
          var14Lifetime1 = var10Lifetime1;
        }
        if (var11Lifetime1 < (float)this.field_D.field_z) {
          var11Lifetime1 = (float)this.field_D.field_z;
        }
        if (var12Lifetime1 > (float)this.field_D.field_k) {
          var12Lifetime1 = (float)this.field_D.field_k;
        }
        if (var13Lifetime1 < (float)this.field_D.field_w) {
          var13Lifetime1 = (float)this.field_D.field_w;
        }
        if (var14Lifetime1 > (float)this.field_D.field_D) {
          var14Lifetime1 = (float)this.field_D.field_D;
        }
        var12Lifetime1 = var11Lifetime1 - var12Lifetime1;
        if (var12Lifetime1 >= 0.0f) {
          return false;
        }
        var14Lifetime1 = var13Lifetime1 - var14Lifetime1;
        if (var14Lifetime1 >= 0.0f) {
          return false;
        }
        field_r = this.field_D.field_f;
        field_w = (int)((float)((int)var13Lifetime1 * field_r) + var11Lifetime1);
        float var15Lifetime1 = (param2 - param0) * (param5 - param1) - (param3 - param1) * (param4 - param0);
        float var16Lifetime1 = (param4 - param0) * (param3 - param1) - (param5 - param1) * (param2 - param0);
        field_A = (int)((param5 - param1) * 4096.0f * (float)this.field_o / var15Lifetime1);
        field_f = (int)((param3 - param1) * 4096.0f * (float)this.field_p / var16Lifetime1);
        field_q = (int)((param4 - param0) * 4096.0f * (float)this.field_o / var16Lifetime1);
        field_v = (int)((param2 - param0) * 4096.0f * (float)this.field_p / var15Lifetime1);
        field_y = (int)(var11Lifetime1 * 16.0f + 8.0f - (param0 + param2 + param4 + var9Lifetime1) / 4.0f * 16.0f);
        field_u = (int)(var13Lifetime1 * 16.0f + 8.0f - (param1 + param3 + param5 + var10Lifetime1) / 4.0f * 16.0f);
        field_j = (this.field_o >> 1 << 12) + (field_u * field_q >> 4);
        field_h = (this.field_p >> 1 << 12) + (field_u * field_v >> 4);
        field_x = field_y * field_A >> 4;
        field_c = field_y * field_f >> 4;
        field_k = (int)var12Lifetime1;
        field_i = (int)var14Lifetime1;
        return true;
    }

    abstract void rasterizeAffineSprite(int param0, int param1);

    final int getWidth() {
        return this.field_o;
    }

    abstract void drawScaled(int x, int y, int destinationWidth, int destinationHeight, int param4, int param5, int param6, int param7);

    abstract void drawBlended(int x, int y, int blendMode, int argb, int param4);

    final void setSpriteInsets(int param0, int param1, int param2, int param3) {
        this.field_g = param0;
        this.field_z = param1;
        this.field_m = param2;
        this.field_l = param3;
    }

    final int getHeight() {
        return this.field_p;
    }

    JavaSoftwareRenderSprite(JavaSoftwareRenderer param0, int param1, int param2) {
        this.field_D = param0;
        this.field_o = param1;
        this.field_p = param2;
    }

    final int getFullHeight() {
        return this.field_z + this.field_p + this.field_l;
    }

    static {
        field_C = 0;
        field_s = 0;
        field_n = 0;
        field_e = 0;
        field_a = 0;
        field_B = 0;
        field_b = 0;
        field_t = 0;
    }
}
