/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScaledSpriteRasterizer {
    final static void drawScaledSprite(Sprite param0, int param1, int param2, int param3, int param4) {
        int var13 = 0;
        int var15 = 0;
        int var13Lifetime1;
        int var13Lifetime2;
        int var15Lifetime1;
        int var15Lifetime2;
        if (param3 <= 0 ||
          param4 <= 0) {
          return;
        }
        int var5 = param0.field_q;
        int var6 = param0.field_p;
        int var7 = 0;
        int var8 = 0;
        int var9 = param0.field_n;
        int var10 = param0.field_o;
        int var11 = (var9 << 16) / param3;
        int var12 = (var10 << 16) / param4;
        if (param0.field_t > 0) {
          var13 = ((param0.field_t << 16) + var11 - 1) / var11;
          param1 = param1 + var13;
          var7 = var7 + (var13 * var11 - (param0.field_t << 16));
        }
        if (param0.field_u > 0) {
          var13Lifetime1 = ((param0.field_u << 16) + var12 - 1) / var12;
          param2 = param2 + var13Lifetime1;
          var8 = var8 + (var13Lifetime1 * var12 - (param0.field_u << 16));
        }
        if (var5 < var9) {
          param3 = ((var5 << 16) - var7 + var11 - 1) / var11;
        }
        if (var6 < var10) {
          param4 = ((var6 << 16) - var8 + var12 - 1) / var12;
        }
        var13Lifetime2 = param1 + param2 * SoftwareRasterizer.field_i;
        int var14 = SoftwareRasterizer.field_i - param3;
        if (param2 + param4 > SoftwareRasterizer.field_k) {
          param4 = param4 - (param2 + param4 - SoftwareRasterizer.field_k);
        }
        if (param2 < SoftwareRasterizer.field_j) {
          var15 = SoftwareRasterizer.field_j - param2;
          param4 = param4 - var15;
          var13Lifetime2 = var13Lifetime2 + var15 * SoftwareRasterizer.field_i;
          var8 = var8 + var12 * var15;
        }
        if (param1 + param3 > SoftwareRasterizer.field_h) {
          var15Lifetime1 = param1 + param3 - SoftwareRasterizer.field_h;
          param3 = param3 - var15Lifetime1;
          var14 = var14 + var15Lifetime1;
        }
        if (param1 < SoftwareRasterizer.field_f) {
          var15Lifetime2 = SoftwareRasterizer.field_f - param1;
          param3 = param3 - var15Lifetime2;
          var13Lifetime2 = var13Lifetime2 + var15Lifetime2;
          var7 = var7 + var11 * var15Lifetime2;
          var14 = var14 + var15Lifetime2;
        }
        ScaledSpriteRasterizer.blitScaledIntensity(SoftwareRasterizer.field_e, param0.field_v, 0, 0, var7, var8, var13Lifetime2, var14, param3, param4, var11, var12, var5);
    }

    final static Sprite convertArgbSpriteToKeyedRgb(ArgbSprite param0) {
        int var3 = 0;
        Sprite var1;
        int var2;
        int var4;
        int[] stackIn_5_0 = null;
        int stackIn_5_1 = 0;
        int stackIn_6_2 = 0;
        var1 = new Sprite(param0.field_q, param0.field_p);
        var1.field_t = param0.field_t;
        var1.field_u = param0.field_u;
        var1.field_n = param0.field_n;
        var1.field_o = param0.field_o;
        var2 = param0.field_v.length;
        for (var3 = 0; var3 < var2; var3++) {
          var4 = param0.field_v[var3];
          if ((var4 & -2147483648) == 0) {
            var1.field_v[var3] = 0;
          } else {
            var4 = var4 & 16777215;
            stackIn_5_0 = var1.field_v;
            stackIn_5_1 = var3;
            if (var4 != 0) {
              stackIn_6_2 = var4;
            } else {
              stackIn_6_2 = 65793;
            }
            stackIn_5_0[stackIn_5_1] = stackIn_6_2;
          }
        }
        return var1;
    }

    private final static void blitScaledIntensity(int[] param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12) {
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int incrementValue$0 = 0;
        int var13 = param4;
        for (var14 = -param9; var14 < 0; var14++) {
          var15 = (param5 >> 16) * param12;
          for (var16 = -param8; var16 < 0; var16++) {
            param2 = param1[(param4 >> 16) + var15];
            if (param2 != 0) {
              param3 = param0[param6];
              param2 = 256 - (param2 & 255);
              incrementValue$0 = param6;
              param6++;
              param0[incrementValue$0] = ((param3 & 16711935) * param2 & -16711936 | (param3 & 65280) * param2 & 16711680) >> 8;
            } else {
              param6++;
            }
            param4 = param4 + param10;
          }
          param5 = param5 + param11;
          param4 = var13;
          param6 = param6 + param7;
        }
    }
}
