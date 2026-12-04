/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class IntroSlideshow {
    int[] field_n;
    private RgbSprite[] field_p;
    int[] field_z;
    int[] field_m;
    int[] field_s;
    boolean[] field_i;
    int[] field_x;
    int[] field_e;
    int[] field_h;
    int[] field_c;
    int field_g;
    private BitmapFont field_o;
    static MultiStateSpriteButton field_k;
    static String field_b;
    int[] field_y;
    int[] field_a;
    int[] field_u;
    int[] field_A;
    boolean[] field_B;
    private RgbSprite[] field_l;
    int[] field_j;
    int[] field_f;
    private String[] field_t;
    int[] field_q;
    int[] field_d;
    int field_w;
    int field_r;
    static String field_v;

    final void advanceSlideshowTick(boolean param0) {
        if (!param0) {
          return;
        }
        this.field_w = this.field_w + 1;
    }

    final static void openStartupLoginDialog(byte param0) {
        ValidationStatusWidget.resetAccountFlowState(-1);
        if (param0 > -64) {
          field_v = (String) null;
        }
        AgeValidator.field_s = true;
        MenuScreen.field_t = true;
        IndexedParticleEmitter.field_w.closeAllDialogs(1);
        DungeonRoomDefinitions.showLoginProgressDialog(23321, ProxySocketConnector.field_o, false);
    }

    private final int initializeSlideshowTimeline(RgbSprite[] param0, RgbSprite[] param1, int[] param2, BitmapFont param3, int param4, String[] param5, int param6) {
        int var11 = 0;
        int var8_int = 0;
        RuntimeException var8 = null;
        Random var9 = null;
        int var10 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        boolean[] var16 = null;
        int var17 = 0;
        int var19 = 0;
        int var20 = 0;
        int[] var24 = null;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        var20 = DungeonAssault.field_K;
        try {
          var8_int = param1.length;
          this.field_z = new int[var8_int];
          this.field_d = new int[var8_int];
          this.field_i = new boolean[var8_int];
          this.field_q = new int[var8_int];
          this.field_y = new int[var8_int];
          this.field_p = param0;
          this.field_w = 0;
          this.field_B = new boolean[var8_int];
          this.field_m = new int[var8_int];
          this.field_j = new int[var8_int];
          this.field_o = param3;
          this.field_a = new int[var8_int];
          this.field_A = new int[var8_int];
          this.field_u = new int[var8_int];
          this.field_t = param5;
          this.field_l = param1;
          this.field_e = new int[var8_int];
          this.field_n = new int[var8_int];
          this.field_f = new int[var8_int];
          if (param6 != 2048) {
            IntroSlideshow.clearStaticReferences((byte) -101);
          }
          this.field_x = new int[var8_int];
          this.field_c = new int[var8_int];
          this.field_s = new int[var8_int];
          this.field_h = new int[var8_int];
          var9 = new Random(416516L);
          var10 = 0;
          for (var11 = 0; var11 < var8_int; var11++) {
            var12 = param1[var11].field_y << 4;
            var13 = param1[var11].field_v << 4;
            var14 = var12 / 2;
            var15 = var13 / 2;
            this.field_c[var11] = -1024 + BoundedRandomSupport.nextBoundedRandomInt(var9, 37, 2048);
            this.field_n[var11] = 6000 + BoundedRandomSupport.nextBoundedRandomInt(var9, IntrusiveDeque.bitwiseXor(param6, 2085), 2048);
            this.field_A[var11] = -var14 / 2;
            this.field_y[var11] = -var15 / 2;
            this.field_j[var11] = -(var14 * this.field_n[var11]) >> 12;
            this.field_q[var11] = -(var15 * this.field_n[var11]) >> 12;
            this.field_h[var11] = -1024 + BoundedRandomSupport.nextBoundedRandomInt(var9, 37, 2048);
            this.field_s[var11] = BoundedRandomSupport.nextBoundedRandomInt(var9, 37, 2048) + 6000;
            this.field_e[var11] = -var14 / 4;
            this.field_m[var11] = -var15 / 4;
            this.field_f[var11] = -(var14 * this.field_n[var11]) >> 12;
            this.field_x[var11] = -(this.field_n[var11] * var15 >> 12) + 2000;
            this.field_z[var11] = var10;
            var10 = var10 + param2[var11];
            this.field_d[var11] = var10 + param4;
            var16 = this.field_i;
            this.field_B[var11] = false;
            var17 = var11;
            var16[var17] = false;
            var24 = this.field_u;
            var19 = var11;
            this.field_a[var11] = 0;
            var24[var19] = 0;
          }
          stackIn_7_0 = this.field_d[-1 + var8_int];
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_10_0 = var8;
          stackIn_10_1 = new StringBuilder().append("tk.C(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param3 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param6).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_v = null;
        field_k = null;
        if (param0 != 10) {
          return;
        }
        field_b = null;
    }

    final static void setClientTextColors(int param0, int param1, int param2, int param3) {
        LogoMeshMaterial.field_c = param2;
        MembershipBenefitsResources.field_a = param0;
        AgeValidator.field_p = param3;
        if (param1 > -35) {
          field_v = (String) null;
        }
    }

    final void drawSlideshowAtTick(int param0) {
        int stackIn_21_0 = 0;
        int stackIn_22_1 = 0;
        int stackIn_24_1;
        RgbSprite[] stackIn_24_2;
        int stackIn_24_3;
        int stackIn_24_4;
        int stackIn_25_5;
        int var2;
        int var3;
        int var4;
        double var5;
        int var7;
        int var8;
        int var9;
        int var10;
        var10 = DungeonAssault.field_K;
        var2 = 0;
        if (param0 > -1) {
          this.field_w = -24;
        }
        while (var2 < this.field_l.length) {
          if (this.field_w >= this.field_z[var2] &&
            this.field_d[var2] >= this.field_w) {
            var3 = this.field_w - this.field_z[var2];
            var4 = this.field_d[var2] - this.field_z[var2];
            var5 = (double)var3 / (double)var4;
            if (12 <= ClientFrameRateCounter.field_a) {
              this.field_l[var2].drawRotatedAboutBilinear((int)ClientOverlayActionSupport.interpolateLinearly(this.field_A[var2], this.field_e[var2], var5, -94), (int)ClientOverlayActionSupport.interpolateLinearly(this.field_y[var2], this.field_m[var2], var5, -92), (int)ClientOverlayActionSupport.interpolateLinearly(this.field_j[var2], this.field_f[var2], var5, 122), (int)ClientOverlayActionSupport.interpolateLinearly(this.field_q[var2], this.field_x[var2], var5, -104), (int)ClientOverlayActionSupport.interpolateLinearly(this.field_c[var2], this.field_h[var2], var5, -82), (int)ClientOverlayActionSupport.interpolateLinearly(this.field_n[var2], this.field_s[var2], var5, -95));
            } else {
              this.field_l[var2].drawRotatedAboutNearest((int)ClientOverlayActionSupport.interpolateLinearly(this.field_A[var2], this.field_e[var2], var5, 127), (int)ClientOverlayActionSupport.interpolateLinearly(this.field_y[var2], this.field_m[var2], var5, -109), (int)ClientOverlayActionSupport.interpolateLinearly(this.field_j[var2], this.field_f[var2], var5, 76), (int)ClientOverlayActionSupport.interpolateLinearly(this.field_q[var2], this.field_x[var2], var5, -110), (int)ClientOverlayActionSupport.interpolateLinearly(this.field_c[var2], this.field_h[var2], var5, -45), (int)ClientOverlayActionSupport.interpolateLinearly(this.field_n[var2], this.field_s[var2], var5, 77));
            }
            SoftwareRasterizer.fillRectangle(0, 0, SoftwareRasterizer.field_i, this.field_r, 0);
            SoftwareRasterizer.fillRectangle(0, SoftwareRasterizer.field_c - this.field_r, SoftwareRasterizer.field_i, this.field_r, 0);
            if (this.field_o != null) {
              if (this.field_t[var2] != null) {
                var7 = this.field_o.field_E + this.field_o.field_H;
                var8 = this.field_o.maxLineWidth(this.field_t[var2], 616);
                var9 = this.field_o.lineCount(this.field_t[var2], 616);
                if (this.field_p != null) {
                  stackIn_21_0 = 116;
                  if (var9 >= 2) {
                    stackIn_22_1 = 100;
                  } else {
                    stackIn_22_1 = var7;
                  }
                  stackIn_24_1 = stackIn_22_1 + 2;
                  stackIn_24_2 = this.field_p;
                  stackIn_24_3 = 4;
                  stackIn_24_4 = 460;
                  if (var9 >= 2) {
                    stackIn_25_5 = var7;
                  } else {
                    stackIn_25_5 = 0;
                  }
                  DungeonFrameDrawing.drawNineSliceFrame(stackIn_21_0, stackIn_24_1, stackIn_24_2, stackIn_24_3, stackIn_24_4 - stackIn_25_5 - this.field_o.field_H, var8 + 22);
                }
                this.field_o.drawParagraph(this.field_t[var2], 12, 415, 616, 60, 16777215, 0, 1, 1, var7);
              }
              if (var3 < 25 &&
                this.field_B[var2]) {
                SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_c, this.field_a[var2], 256 - var3 * 10);
              }
            } else {
              if (var3 < 25 &&
                this.field_B[var2]) {
                SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_c, this.field_a[var2], 256 - var3 * 10);
              }
            }
            var3 = -var3 + var4;
            if (25 > var3 &&
              this.field_i[var2]) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_c, this.field_u[var2], 256 - 10 * var3);
            }
          }
          var2++;
        }
    }

    IntroSlideshow(RgbSprite[] param0, int[] param1, int param2, BitmapFont param3, String[] param4, RgbSprite[] param5) {
        try {
          this.field_g = this.initializeSlideshowTimeline(param5, param0, param1, param3, param2, param4, 2048);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "tk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = "<col=FF0000>Lethal</col>. Can cause party to flee in terror.";
    }
}
