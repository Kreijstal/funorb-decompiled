/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpriteSheetAndRadialShading {
    private final static void applyRadialShadingScanlines(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int[] param8, int param9, int[] param10, int param11, int param12, int param13, int param14, int param15, int param16, int param17) {
        int var19 = 0;
        int var18 = 0;
        while (param17 < 0) {
          param3 = param14;
          param4 = param12;
          for (var19 = param13; var19 < 0; var19++) {
            if (param3 < param6) {
              param0 = param10[(param6 - param3) * param9 / param6];
              param1 = param8[param7];
              var18 = 256 - (param0 & 255);
              param8[param7] = (param1 & 16711935) * var18 >> 8 & 16711935 | (param1 & 65280) * var18 >> 8 & 65280;
            }
            param7++;
            param3 = param3 + param4;
            param4 = param4 + param5;
          }
          param7 = param7 + param11;
          param14 = param14 + param15;
          param15 = param15 + param16;
          param17++;
        }
    }

    final static RgbSprite[] sliceSpriteSheet(RgbSprite param0, int param1, int param2) {
        int var10 = 0;
        RgbSprite[] var3 = new RgbSprite[param1 * param2];
        int[][] var4 = new int[param1 * param2][];
        int var5 = param0.field_z / param2;
        int var6 = param0.field_A / param1;
        int var7 = 0;
        int var8 = 0;
        int var9 = var4.length;
        for (var10 = 0; var10 < var9; var10++) {
          var3[var10] = new RgbSprite(var5, var6);
          RasterAndKeyboardOperations.pushSpriteRaster(var3[var10], -122);
          param0.drawOpaque(-var7, -var8);
          var7 = var7 + var5;
          if (var7 >= param0.field_z) {
            var7 = 0;
            var8 = var8 + var6;
          }
          RasterAndMixerState.popRasterState(false);
        }
        return var3;
    }

    final static void applyRadialShading(int param0, int param1, int param2, int param3, int[] param4) {
        int var5 = param2 * param2;
        int var6 = param0 - param2 >> 4;
        int var7 = param0 + param2 + 15 >> 4;
        int var8 = param1 - param2 >> 4;
        int var9 = param1 + param2 + 15 >> 4;
        if (var6 < SoftwareRasterizer.field_b) {
          var6 = SoftwareRasterizer.field_b;
        }
        if (var7 > SoftwareRasterizer.field_l) {
          var7 = SoftwareRasterizer.field_l;
        }
        if (var8 < SoftwareRasterizer.field_j) {
          var8 = SoftwareRasterizer.field_j;
        }
        if (var9 > SoftwareRasterizer.field_a) {
          var9 = SoftwareRasterizer.field_a;
        }
        int var10 = (var6 << 4) - param0;
        var10 = var10 * var10;
        int var11 = (var6 + 1 << 4) - param0;
        var11 = var11 * var11;
        int var12 = (var6 + 2 << 4) - param0;
        var12 = var12 * var12;
        int var13 = var11 - var10;
        int var14 = var12 - var11;
        int var15 = var14 - var13;
        int var16 = (var8 << 4) - param1;
        var16 = var16 * var16;
        int var17 = (var8 + 1 << 4) - param1;
        var17 = var17 * var17;
        int var18 = (var8 + 2 << 4) - param1;
        var18 = var18 * var18;
        int var19 = var17 - var16;
        int var20 = var18 - var17;
        int var21 = var20 - var19;
        int var22 = var6 + var8 * SoftwareRasterizer.field_e;
        int var23 = SoftwareRasterizer.field_e + var6 - var7;
        SpriteSheetAndRadialShading.applyRadialShadingScanlines(0, 0, 0, 0, 0, var15, var5, var22, SoftwareRasterizer.field_i, param3, param4, var23, var13, var6 - var7, var16 + var10, var19, var21, var8 - var9);
    }
}
