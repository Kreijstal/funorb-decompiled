/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ProceduralTextureGenerator {
    private static double[] field_a;

    final static void drawHorizontalNoiseLine(int param0, int param1, int param2, int[] param3) {
        int var5 = 0;
        if (param1 < SoftwareRasterizer.field_f ||
          param1 >= SoftwareRasterizer.field_e) {
          return;
        }
        if (param0 < SoftwareRasterizer.field_j) {
          param2 = param2 - (SoftwareRasterizer.field_j - param0);
          param0 = SoftwareRasterizer.field_j;
        }
        if (param0 + param2 > SoftwareRasterizer.field_h) {
          param2 = SoftwareRasterizer.field_h - param0;
        }
        int var4 = param1 * SoftwareRasterizer.field_i + param0;
        while (true) {
          param2--;
          if (param2 < 0) {
            break;
          }
          var5 = 16 + (int)(32.0 * ProceduralTextureGenerator.sampleOctaveNoise2D(param0 + 102, param1 - 43, 0.125));
          if (var5 < 0) {
            var5 = 0;
          }
          if (var5 > 31) {
            var5 = 31;
          }
          SoftwareRasterizer.field_b[var4] = param3[var5];
          param0++;
          var4++;
        }
    }

    final static int[] buildNoiseNormalMap(int param0, int param1, double param2) {
        int var6 = 0;
        double stackIn_7_0 = 0.0;
        double stackIn_10_0 = 0.0;
        double stackIn_16_0 = 0.0;
        double stackIn_19_0 = 0.0;
        int[] var4;
        int var5;
        int var7;
        double[][] var8;
        double var9;
        double var11;
        double var13;
        double var15;
        double var17;
        double var19;
        double var21;
        FixedPointVector3 var23;
        int var24;
        int var25;
        int var26;
        double[][] var27;
        double[][] var28;
        var4 = new int[param0 * param1];
        var7 = 0;
        var28 = ProceduralTextureGenerator.sampleNoiseGrid(param0, param1, param2);
        var27 = var28;
        var8 = var27;
        for (var6 = 0; var6 < param1; var6++) {
          var5 = 0;
          while (var5 < param0) {
            if (var5 != 0) {
              stackIn_7_0 = var8[var5 - 1][var6];
            } else {
              stackIn_7_0 = var28[0][var6];
            }
            var9 = stackIn_7_0;
            if (var5 != param0 - 1) {
              stackIn_10_0 = var8[var5 + 1][var6];
            } else {
              stackIn_10_0 = var8[param0 - 1][var6];
            }
            var11 = stackIn_10_0;
            var13 = var11 - var9;
            if (var5 == 0 ||
              var5 == param0 - 1) {
              var13 = var13 * 2.0;
            }
            if (var6 != 0) {
              stackIn_16_0 = var28[var5][var6 - 1];
            } else {
              stackIn_16_0 = var28[var5][0];
            }
            var15 = stackIn_16_0;
            if (var6 != param1 - 1) {
              stackIn_19_0 = var28[var5][var6 + 1];
            } else {
              stackIn_19_0 = var28[var5][param1 - 1];
            }
            var17 = stackIn_19_0;
            var19 = var17 - var15;
            if (var6 == 0 ||
              var6 == param1 - 1) {
              var19 = var19 * 2.0;
            }
            var21 = 1.0;
            var23 = new FixedPointVector3((int)(var13 * 65536.0), (int)(var19 * 65536.0), (int)(var21 * 65536.0));
            var23.normalizeToUnitLength(true);
            var24 = var23.field_d >> 10;
            var25 = var23.field_f >> 10;
            var26 = var23.field_b >> 10;
            if (var24 < -256) {
              var24 = -256;
            }
            if (var24 > 255) {
              var24 = 255;
            }
            if (var25 < -256) {
              var25 = -256;
            }
            if (var25 > 255) {
              var25 = 255;
            }
            if (var26 < -256) {
              var26 = -256;
            }
            if (var26 > 255) {
              var26 = 255;
            }
            var24 = var24 & 255;
            var25 = var25 & 255;
            var26 = var26 & 255;
            var4[var7] = -16777216 | var24 << 16 | var25 << 8 | var26;
            var5++;
            var7++;
          }
        }
        return var4;
    }

    public static void clearStaticReferences() {
        field_a = null;
    }

    final static double sampleOctaveNoise2D(int param0, int param1, double param2) {
        int var8 = 0;
        double var9 = 0.0;
        double var4 = 0.0;
        double var6 = 1.0;
        for (var8 = 0; var8 < 8; var8++) {
          var9 = ProceduralTextureGenerator.interpolateNoise2D((double)param0 * param2, (double)param1 * param2);
          var4 = var4 + var9 * var6;
          var6 = var6 * 0.5;
          param2 = param2 * 2.0;
        }
        return var4;
    }

    private final static double interpolateNoise1D(double param0) {
        int var2 = (int)param0;
        double var3 = param0 - (double)var2;
        double var5 = ProceduralTextureGenerator.getNoiseLatticeValue1D(var2);
        double var7 = ProceduralTextureGenerator.getNoiseLatticeValue1D(var2 + 1);
        return var5 + (var7 - var5) * var3;
    }

    private final static double sampleOctaveNoise3D(int param0, int param1, int param2, double param3) {
        int var9 = 0;
        double var10 = 0.0;
        double var5 = 0.0;
        double var7 = 1.0;
        for (var9 = 0; var9 < 8; var9++) {
          var10 = ProceduralTextureGenerator.interpolateNoise3D((double)param0 * param3, (double)param1 * param3, (double)param2 * param3);
          var5 = var5 + var10 * var7;
          var7 = var7 * 0.5;
          param3 = param3 * 2.0;
        }
        return var5;
    }

    final static RgbSprite buildNoiseTextureSlice(int param0, int param1, int param2, int[] param3, int param4, int param5, double param6) {
        int var11 = 0;
        int var12 = 0;
        int incrementValue$0 = 0;
        RgbSprite var8;
        int[] var9;
        int var10;
        int var13;
        var8 = new RgbSprite(param0, param1);
        var9 = var8.field_B;
        var10 = 0;
        for (var11 = 0; var11 < param1; var11++) {
          for (var12 = 0; var12 < param0; var12++) {
            var13 = param4 + (int)((double)param5 * ProceduralTextureGenerator.sampleOctaveNoise3D(var12, var11, param2, param6));
            if (var13 < 0) {
              var13 = 0;
            }
            if (var13 >= param3.length) {
              var13 = param3.length - 1;
            }
            incrementValue$0 = var10;
            var10++;
            var9[incrementValue$0] = param3[var13];
          }
        }
        return var8;
    }

    final static double sampleOctaveNoise1D(int param0) {
        int var5 = 0;
        double var6 = 0.0;
        double var8 = 0.0;
        double var1 = 0.0;
        double var3 = 1.0;
        for (var5 = 0; var5 < 8; var5++) {
          var6 = (double)(1 << var5);
          var8 = ProceduralTextureGenerator.interpolateNoise1D((double)param0 * var6 * 0.015625);
          var1 = var1 + var8 * var3;
          var3 = var3 * 0.5;
        }
        return var1;
    }

    private final static double[][] sampleNoiseGrid(int param0, int param1, double param2) {
        int var5 = 0;
        int var6 = 0;
        double[][] var4 = new double[param0][param1];
        if (field_a == null) {
          ProceduralTextureGenerator.initializeNoiseLattice();
        }
        for (var5 = 0; var5 < param1; var5++) {
          for (var6 = 0; var6 < param0; var6++) {
            var4[var6][var5] = ProceduralTextureGenerator.sampleOctaveNoise2D(var6, var5, param2);
          }
        }
        return var4;
    }

    final static void drawVerticalNoiseLine(int param0, int param1, int param2, int[] param3) {
        int var5 = 0;
        if (param0 < SoftwareRasterizer.field_j ||
          param0 >= SoftwareRasterizer.field_h) {
          return;
        }
        if (param1 < SoftwareRasterizer.field_f) {
          param2 = param2 - (SoftwareRasterizer.field_f - param1);
          param1 = SoftwareRasterizer.field_f;
        }
        if (param1 + param2 > SoftwareRasterizer.field_e) {
          param2 = SoftwareRasterizer.field_e - param1;
        }
        int var4 = param1 * SoftwareRasterizer.field_i + param0;
        while (true) {
          param2--;
          if (param2 < 0) {
            break;
          }
          var5 = 16 + (int)(32.0 * ProceduralTextureGenerator.sampleOctaveNoise2D(param0 + 102, param1 - 43, 0.125));
          if (var5 < 0) {
            var5 = 0;
          }
          if (var5 > 31) {
            var5 = 31;
          }
          SoftwareRasterizer.field_b[var4] = param3[var5];
          param1++;
          var4 = var4 + SoftwareRasterizer.field_i;
        }
    }

    final static RgbSprite buildNoiseTexture(int param0, int param1, int[] param2, int param3, int param4, double param5) {
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int incrementValue$0 = 0;
        RgbSprite var7 = new RgbSprite(param0, param1);
        int[] var8 = var7.field_B;
        int var9 = 0;
        if (field_a == null) {
          ProceduralTextureGenerator.initializeNoiseLattice();
        }
        for (var10 = 0; var10 < param1; var10++) {
          for (var11 = 0; var11 < param0; var11++) {
            var12 = param3 + (int)((double)param4 * ProceduralTextureGenerator.sampleOctaveNoise2D(var11, var10, param5));
            if (var12 < 0) {
              var12 = 0;
            }
            if (var12 >= param2.length) {
              var12 = param2.length - 1;
            }
            incrementValue$0 = var9;
            var9++;
            var8[incrementValue$0] = param2[var12];
          }
        }
        return var7;
    }

    private final static double getNoiseLatticeValue1D(int param0) {
        return field_a[param0 & 1023];
    }

    final static void initializeNoiseLattice() {
        int var2 = 0;
        int var0 = 1024;
        field_a = new double[var0];
        Random var1 = new Random();
        for (var2 = var0 - 1; var2 >= 0; var2--) {
          field_a[var2] = 2.0 * var1.nextDouble() - 1.0;
        }
    }

    private final static double interpolateNoise3D(double param0, double param1, double param2) {
        int var6 = (int)param0;
        int var7 = (int)param1;
        int var8 = (int)param2;
        double var9 = param0 - (double)var6;
        double var11 = param1 - (double)var7;
        double var13 = param2 - (double)var8;
        double var15 = ProceduralTextureGenerator.getNoiseLatticeValue3D(var6, var7, var8);
        double var17 = ProceduralTextureGenerator.getNoiseLatticeValue3D(var6 + 1, var7, var8);
        double var19 = ProceduralTextureGenerator.getNoiseLatticeValue3D(var6, var7 + 1, var8);
        double var21 = ProceduralTextureGenerator.getNoiseLatticeValue3D(var6 + 1, var7 + 1, var8);
        double var23 = ProceduralTextureGenerator.getNoiseLatticeValue3D(var6, var7, var8 + 1);
        double var25 = ProceduralTextureGenerator.getNoiseLatticeValue3D(var6 + 1, var7, var8 + 1);
        double var27 = ProceduralTextureGenerator.getNoiseLatticeValue3D(var6, var7 + 1, var8 + 1);
        double var29 = ProceduralTextureGenerator.getNoiseLatticeValue3D(var6 + 1, var7 + 1, var8 + 1);
        double var31 = var15 + (var17 - var15) * var9;
        double var33 = var19 + (var21 - var19) * var9;
        double var35 = var23 + (var25 - var23) * var9;
        double var37 = var27 + (var29 - var27) * var9;
        double var39 = var31 + (var33 - var31) * var11;
        double var41 = var35 + (var37 - var35) * var11;
        return var39 + (var41 - var39) * var13;
    }

    private final static double getNoiseLatticeValue3D(int param0, int param1, int param2) {
        int var3 = param0 + param1 * 47 + param2 * 19;
        return field_a[var3 & 1023];
    }

    private final static double interpolateNoise2D(double param0, double param1) {
        int var4 = (int)param0;
        double var5 = param0 - (double)var4;
        int var7 = (int)param1;
        double var8 = param1 - (double)var7;
        double var10 = ProceduralTextureGenerator.getNoiseLatticeValue2D(var4, var7);
        double var12 = ProceduralTextureGenerator.getNoiseLatticeValue2D(var4 + 1, var7);
        double var14 = ProceduralTextureGenerator.getNoiseLatticeValue2D(var4, var7 + 1);
        double var16 = ProceduralTextureGenerator.getNoiseLatticeValue2D(var4 + 1, var7 + 1);
        double var18 = var10 + (var12 - var10) * var5;
        double var20 = var14 + (var16 - var14) * var5;
        return var18 + (var20 - var18) * var8;
    }

    private final static double getNoiseLatticeValue2D(int param0, int param1) {
        int var2 = param0 + param1 * 47;
        return field_a[var2 & 1023];
    }
}
