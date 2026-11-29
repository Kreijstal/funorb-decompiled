/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpriteRasterEffects {
    final static void drawAdditiveWithVerticalIntensityGradient(Sprite param0, int param1, int param2, int param3, int param4) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        int var15Lifetime1;
        int var15Lifetime2;
        if (param0.storedHeight == 0) {
          return;
        }
        var5 = param0.storedHeight;
        var6 = param0.storedWidth;
        var7 = param3 << 8;
        var8 = (param4 - param3 << 8) / var5;
        var9 = 0;
        if (param1 < SoftwareRasterizer.field_a) {
          var6 = var6 - (SoftwareRasterizer.field_a - param1);
          var9 = var9 + (SoftwareRasterizer.field_a - param1);
          param1 = SoftwareRasterizer.field_a;
        }
        if (param2 < SoftwareRasterizer.field_k) {
          var7 = var7 + (SoftwareRasterizer.field_k - param2) * var8;
          var5 = var5 - (SoftwareRasterizer.field_k - param2);
          var9 = var9 + (SoftwareRasterizer.field_k - param2) * SoftwareRasterizer.width;
          param2 = SoftwareRasterizer.field_k;
        }
        if (param1 + var6 > SoftwareRasterizer.field_c) {
          var6 = SoftwareRasterizer.field_c - param1;
        }
        if (param2 + var5 > SoftwareRasterizer.field_l) {
          var5 = SoftwareRasterizer.field_l - param2;
        }
        var10 = SoftwareRasterizer.width - var6;
        var11 = param0.storedWidth - var6;
        var12 = param1 + param2 * SoftwareRasterizer.width;
        for (param2 = -var5; param2 < 0; param2++) {
          var13 = var7 >> 8;
          if (var13 >= 0) {
            if (var13 > 255) {
              var13 = 255;
            }
            for (param1 = -var6; param1 < 0; param1++) {
              incrementValue$0 = var9;
              var9++;
              var14 = param0.pixels[incrementValue$0];
              if (var14 == 0) {
                var12++;
              } else {
                var15 = (var14 & 16711935) * var13;
                var14 = (var15 & -16711936) + (var14 * var13 - var15 & 16711680) >>> 8;
                var15Lifetime1 = SoftwareRasterizer.pixels[var12];
                var16 = var14 + var15Lifetime1;
                var14 = (var14 & 16711935) + (var15Lifetime1 & 16711935);
                var15Lifetime2 = (var14 & 16777472) + (var16 - var14 & 65536);
                incrementValue$1 = var12;
                var12++;
                SoftwareRasterizer.pixels[incrementValue$1] = var16 - var15Lifetime2 | var15Lifetime2 - (var15Lifetime2 >>> 8);
              }
            }
            var12 = var12 + var10;
            var9 = var9 + var11;
            var7 = var7 + var8;
          }
        }
        return;
    }

    final static void drawOpaqueWithBrightness(Sprite param0, int param1) {
        SpriteRasterEffects.blitOpaqueWithBrightness(SoftwareRasterizer.pixels, param0.pixels, 0, 0, 0, 0, 0, param0.storedWidth, param0.storedHeight, SoftwareRasterizer.width - param0.storedWidth, 0, param1);
    }

    private final static void blitAdditiveWithShiftedIntensity(int param0, int param1, int param2, int[] param3, int[] param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13) {
        int incrementValue$12 = 0;
        for (param8 = -param10; param8 < 0; param8++) {
          for (param6 = -param9; param6 < 0; param6++) {
            param0 = param4[param5++];
            if (param0 == 0) {
              param7++;
            } else {
              param1 = (param0 & 16711935) << param13;
              param0 = (param1 & -16711936) + ((param0 << param13) - param1 & 16711680) >>> 8;
              param1 = param3[param7];
              param2 = param0 + param1;
              param0 = (param0 & 16711935) + (param1 & 16711935);
              param1 = (param0 & 16777472) + (param2 - param0 & 65536);
              incrementValue$12 = param7;
              param7++;
              param3[incrementValue$12] = param2 - param1 | param1 - (param1 >>> 8);
            }
          }
          param7 = param7 + param11;
          param5 = param5 + param12;
        }
    }

    final static void drawHorizontallyDownsampledSprite(Sprite param0, int param1, int param2, int param3, int param4) {
        int var12 = 0;
        int var17 = 0;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var13;
        int var14;
        int var15;
        int var16;
        int var18;
        int var19;
        int var20;
        int var21;
        int var22;
        int var23;
        int var24;
        int var11Lifetime1;
        int var21Lifetime1;
        int var22Lifetime1;
        if (param3 > param0.fullWidth) {
          throw new IllegalArgumentException();
        }
        var5 = param1 + param0.offsetX * param3 / param0.fullWidth;
        var6 = param1 + ((param0.offsetX + param0.storedWidth) * param3 + param0.fullWidth - 1) / param0.fullWidth;
        var7 = param2 + param0.offsetY * param0.storedHeight / param0.fullHeight;
        var8 = param2 + ((param0.offsetY + param0.storedHeight) * param0.storedHeight + param0.fullHeight - 1) / param0.fullHeight;
        if (var5 < SoftwareRasterizer.field_a) {
          var5 = SoftwareRasterizer.field_a;
        }
        if (var6 > SoftwareRasterizer.field_c) {
          var6 = SoftwareRasterizer.field_c;
        }
        if (var7 < SoftwareRasterizer.field_k) {
          var7 = SoftwareRasterizer.field_k;
        }
        if (var8 > SoftwareRasterizer.field_l) {
          var8 = SoftwareRasterizer.field_l;
        }
        if (var5 < var6 &&
          var7 < var8) {
          var9 = var7 * SoftwareRasterizer.width + var5;
          var10 = SoftwareRasterizer.width;
          var11 = var9;
          for (var12 = var5; var12 < var6; var12++) {
            var11Lifetime1 = var9;
            var13 = var12 - param1 << 4;
            var14 = var13 * param0.fullWidth / param3 - (param0.offsetX << 4);
            var15 = (var13 + 16) * param0.fullWidth / param3 - (param0.offsetX << 4);
            var16 = var15 - var14;
            if (var16 != 0) {
              if (var14 < 0) {
                var14 = 0;
              }
              if (var15 > param0.storedWidth << 4) {
                var15 = param0.storedWidth << 4;
              }
              var14 = var14 >> 4;
              var15 = var15 >> 4;
              var16 = var15 - var14;
              for (var17 = var7; var17 < var8; var17++) {
                var18 = var17 - param2 - param0.offsetY;
                if (var18 < 0) {
                  var18 = 0;
                }
                if (var18 > param0.storedHeight) {
                  var18 = param0.storedHeight;
                }
                var19 = 0;
                var20 = 0;
                for (var21 = var14; var21 < var15; var21++) {
                  var22 = param0.pixels[var18 * param0.storedWidth + var21];
                  var19 = var19 + (var22 & 16711935);
                  var20 = var20 + (var22 & 65280);
                }
                var21Lifetime1 = CrossfadingMidiPcmStream.multiplyFixed16(1870096848, var19 & -65536, ResourceArchive.field_j[var16]) >> 16;
                var22Lifetime1 = CrossfadingMidiPcmStream.multiplyFixed16(1870096848, (var19 & 65535) << 16, ResourceArchive.field_j[var16]) >> 16;
                var23 = CrossfadingMidiPcmStream.multiplyFixed16(1870096848, (var20 & 16776960) << 8, ResourceArchive.field_j[var16]) >> 16;
                var24 = (var21Lifetime1 << 16) + (var23 << 8) + var22Lifetime1;
                if (var24 == 0 &&
                  param4 == 0) {
                  var24 = 1;
                }
                if (var24 != 0) {
                  SoftwareRasterizer.pixels[var9] = var24;
                }
                var9 = var9 + var10;
              }
              var9 = var11Lifetime1;
              var9++;
            }
          }
          return;
        }
        return;
    }

    private final static void blitHalfSizeAreaAverage(int[] param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11) {
        int var12 = 0;
        int var13 = 0;
        int incrementValue$2 = 0;
        int incrementValue$5 = 0;
        int var14 = 0;
        int var14Lifetime1;
        for (var12 = -param9; var12 <= 0; var12 += 2) {
          for (var13 = -param8; var13 <= 0; var13 += 2) {
            param5 = 0;
            param6 = 0;
            param7 = 0;
            for (var14 = -2; var14 < 0; var14++) {
              param2 = param1[param4++];
              if (param2 == 0) {
                param2 = param0[param3];
              }
              param5 = param5 + (param2 >> 16);
              param6 = param6 + (param2 >> 8 & 255);
              param7 = param7 + (param2 & 255);
            }
            param4 = param4 + (param10 - 2);
            for (var14Lifetime1 = -2; var14Lifetime1 < 0; var14Lifetime1++) {
              param2 = param1[param4++];
              if (param2 == 0) {
                param2 = param0[param3];
              }
              param5 = param5 + (param2 >> 16);
              param6 = param6 + (param2 >> 8 & 255);
              param7 = param7 + (param2 & 255);
            }
            incrementValue$2 = param3;
            param3++;
            param0[incrementValue$2] = param5 >> 2 << 16 | param6 >> 2 << 8 | param7 >> 2;
            param4 = param4 - param10;
          }
          if (param11 > 0) {
            param5 = 0;
            param6 = 0;
            param7 = 0;
            param2 = param1[param4++];
            if (param2 == 0) {
              param2 = param0[param3];
            }
            param5 = param5 + (param2 >> 16);
            param6 = param6 + (param2 >> 8 & 255);
            param7 = param7 + (param2 & 255);
            param4 = param4 + (param10 - 1);
            param2 = param1[param4++];
            if (param2 == 0) {
              param2 = param0[param3];
            }
            param5 = param5 + (param2 >> 16);
            param6 = param6 + (param2 >> 8 & 255);
            param7 = param7 + (param2 & 255);
            incrementValue$5 = param3;
            param3++;
            param0[incrementValue$5] = param5 >> 1 << 16 | param6 >> 1 << 8 | param7 >> 1;
            param4 = param4 - param10;
          }
          param4 = param4 + (param10 + (param10 - param8 - 2));
          param3 = param3 + (SoftwareRasterizer.width - (param8 + 2 >> 1) - param11);
        }
    }

    final static void drawHalfSizeAreaAveraged(Sprite param0, int param1, int param2) {
        int stackIn_3_0 = 0;
        int stackIn_6_0 = 0;
        int stackIn_9_0 = 0;
        int stackIn_12_0 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        var3 = param0.storedWidth >> 1;
        var4 = param0.storedHeight >> 1;
        param1 = param1 + param0.offsetX / 2;
        param2 = param2 + param0.offsetY / 2;
        if (param1 >= SoftwareRasterizer.field_a) {
          stackIn_3_0 = 0;
        } else {
          stackIn_3_0 = SoftwareRasterizer.field_a - param1 << 1;
        }
        var5 = stackIn_3_0;
        if (param1 + var3 <= SoftwareRasterizer.field_c) {
          stackIn_6_0 = param0.storedWidth - 2;
        } else {
          stackIn_6_0 = (SoftwareRasterizer.field_c - param1 << 1) - 2;
        }
        var6 = stackIn_6_0;
        if (param2 >= SoftwareRasterizer.field_k) {
          stackIn_9_0 = 0;
        } else {
          stackIn_9_0 = SoftwareRasterizer.field_k - param2 << 1;
        }
        var7 = stackIn_9_0;
        if (param2 + var4 <= SoftwareRasterizer.field_l) {
          stackIn_12_0 = param0.storedHeight - 2;
        } else {
          stackIn_12_0 = (SoftwareRasterizer.field_l - param2 << 1) - 2;
        }
        var8 = stackIn_12_0;
        if (param1 < SoftwareRasterizer.field_a) {
          param1 = SoftwareRasterizer.field_a;
        }
        if (param1 > SoftwareRasterizer.field_c) {
          param1 = SoftwareRasterizer.field_c;
        }
        if (param2 < SoftwareRasterizer.field_k) {
          param2 = SoftwareRasterizer.field_k;
        }
        if (param2 > SoftwareRasterizer.field_l) {
          param2 = SoftwareRasterizer.field_l;
        }
        var9 = param2 * SoftwareRasterizer.width + param1;
        var10 = var7 * param0.storedWidth + var5;
        var11 = var6 - var5;
        var12 = var8 - var7;
        var13 = var11 - (var11 >> 1 << 1);
        SpriteRasterEffects.blitHalfSizeAreaAverage(SoftwareRasterizer.pixels, param0.pixels, 0, var9, var10, 0, 0, 0, var11, var12, param0.storedWidth, var13);
    }

    private final static void blitOpaqueWithBrightness(int[] param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11) {
        int var12 = 0;
        int var13 = 0;
        int incrementValue$1 = 0;
        for (var12 = -param8; var12 < 0; var12++) {
          for (var13 = -param7; var13 < 0; var13++) {
            param2 = param1[param5++];
            param3 = (param2 & 16711935) * param11 & -16711936;
            param4 = (param2 & 65280) * param11 & 16711680;
            incrementValue$1 = param6;
            param6++;
            param0[incrementValue$1] = (param3 | param4) >>> 8;
          }
          param6 = param6 + param9;
          param5 = param5 + param10;
        }
    }

    private final static void blitOpaqueWithColumnBrightness(int[] param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int[] param12) {
        int var13 = 0;
        int var14 = 0;
        int incrementValue$1 = 0;
        for (var13 = -param9; var13 < 0; var13++) {
          for (var14 = -param8; var14 < 0; var14++) {
            param2 = param1[param5++];
            param7 = var14 + param8;
            param3 = (param2 & 16711935) * param12[param7] & -16711936;
            param4 = (param2 & 65280) * param12[param7] & 16711680;
            incrementValue$1 = param6;
            param6++;
            param0[incrementValue$1] = (param3 | param4) >>> 8;
          }
          param6 = param6 + param10;
          param5 = param5 + param11;
        }
    }

    final static void makeSpriteRectangleOpaque(Sprite param0, int param1, int param2, int param3, int param4) {
        param1 = param1 - param0.offsetX;
        param2 = param2 - param0.offsetY;
        int var5 = param2 * param0.storedWidth + param1;
        if (var5 < 0 ||
          var5 >= param0.pixels.length) {
          return;
        }
        int var6 = param1 + param3;
        if (var6 > param0.storedWidth) {
          var6 = param0.storedWidth;
        }
        param3 = var6 - param1;
        int var7 = param2 + param4;
        if (var7 > param0.storedHeight) {
          var7 = param0.storedHeight;
        }
        param4 = var7 - param2;
        int var8 = param0.storedWidth - param3;
        SpriteRasterEffects.replaceTransparentPixelsInRectangle(param0.pixels, var5, var8, param3, param4);
    }

    final static void drawAdditiveWithShiftIntensity(int param0, int param1, int param2, int param3, int param4, Sprite param5) {
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var12Lifetime1;
        int var12Lifetime2;
        param0 = param0 + param5.offsetX;
        param1 = param1 + param5.offsetY;
        var6 = param0 + param1 * SoftwareRasterizer.width;
        var7 = 0;
        var8 = param5.storedHeight;
        var9 = param5.storedWidth;
        var10 = SoftwareRasterizer.width - var9;
        var11 = 0;
        if (param1 < SoftwareRasterizer.field_k) {
          var12 = SoftwareRasterizer.field_k - param1;
          var8 = var8 - var12;
          param1 = SoftwareRasterizer.field_k;
          var7 = var7 + var12 * var9;
          var6 = var6 + var12 * SoftwareRasterizer.width;
        }
        if (param1 + var8 > SoftwareRasterizer.field_l) {
          var8 = var8 - (param1 + var8 - SoftwareRasterizer.field_l);
        }
        if (param0 < SoftwareRasterizer.field_a) {
          var12Lifetime1 = SoftwareRasterizer.field_a - param0;
          var9 = var9 - var12Lifetime1;
          param0 = SoftwareRasterizer.field_a;
          var7 = var7 + var12Lifetime1;
          var6 = var6 + var12Lifetime1;
          var11 = var11 + var12Lifetime1;
          var10 = var10 + var12Lifetime1;
        }
        if (param0 + var9 > SoftwareRasterizer.field_c) {
          var12Lifetime2 = param0 + var9 - SoftwareRasterizer.field_c;
          var9 = var9 - var12Lifetime2;
          var11 = var11 + var12Lifetime2;
          var10 = var10 + var12Lifetime2;
        }
        if (var9 > 0 &&
          var8 > 0) {
          if (param2 != 0) {
            if (param3 != 256) {
              SpriteRasterEffects.blitAdditiveWithCombinedShifts(0, 0, 0, SoftwareRasterizer.pixels, param5.pixels, var7, 0, var6, 0, var9, var8, var10, var11, param2, param3, param4);
            } else {
              SpriteRasterEffects.blitAdditive(0, 0, 0, SoftwareRasterizer.pixels, param5.pixels, var7, 0, var6, 0, var9, var8, var10, var11);
            }
          } else {
            SpriteRasterEffects.blitAdditiveWithShiftedIntensity(0, 0, 0, SoftwareRasterizer.pixels, param5.pixels, var7, 0, var6, 0, var9, var8, var10, var11, param3);
          }
          return;
        }
    }

    private final static void replaceTransparentPixelsInRectangle(int[] param0, int param1, int param2, int param3, int param4) {
        int var5 = 0;
        int var6 = 0;
        for (var5 = -param4; var5 < 0; var5++) {
          for (var6 = -param3; var6 < 0; var6++) {
            if (param0[param1] == 0) {
              param0[param1] = 1;
            }
            param1++;
          }
          param1 = param1 + param2;
        }
    }

    final static void buildDoorwayShadingSprite(int param0, int param1, int param2, int param3, int param4, int param5, Sprite param6, Sprite param7, int[] param8) {
        int var24 = 0;
        int var25 = 0;
        int var9;
        int var10;
        int var11;
        int var13;
        int var14;
        int var15;
        int var16;
        int var17;
        int var18;
        int var19;
        int var20;
        int var21;
        int var22;
        int var23;
        int[][][] var29;
        int var13Lifetime1;
        int var14Lifetime1;
        int var15Lifetime1;
        int var16Lifetime1;
        var9 = 16777215;
        var10 = param2 - param4 >> 1;
        var11 = param3 - param5 >> 1;
        var29 = new int[2][4][2];
        for (var15 = 0; var15 < 2; var15++) {
          for (var16 = 0; var16 < 4; var16++) {
            var13 = param0;
            if (var16 == 0 ||
              var16 == 3) {
              if (var15 == 0) {
                var13 = param0;
              }
              if (var15 == 1) {
                var13 = param0 + var10;
              }
            }
            if (var16 == 1 ||
              var16 == 2) {
              if (var15 == 0) {
                var13 = param0 + param2;
              }
              if (var15 == 1) {
                var13 = param0 + var10 + param4;
              }
            }
            var29[var15][var16][0] = var13;
            var14 = param1;
            if (var16 == 0 ||
              var16 == 1) {
              if (var15 == 0) {
                var14 = param1;
              }
              if (var15 == 1) {
                var14 = param1 + var11;
              }
            }
            if (var16 == 2 ||
              var16 == 3) {
              if (var15 == 0) {
                var14 = param1 + param3;
              }
              if (var15 == 1) {
                var14 = param1 + var11 + param5;
              }
            }
            var29[var15][var16][1] = var14;
          }
        }
        for (var24 = 0; var24 < 4; var24++) {
          PolygonScanlineState.resetEdges();
          var13Lifetime1 = 0;
          var14Lifetime1 = 1;
          var17 = 0;
          var18 = 0;
          for (var25 = 0; var25 < 4; var25++) {
            if (var25 == 0 ||
              var25 == 3) {
              var18 = var24;
            }
            if (var25 == 1 ||
              var25 == 2) {
              var18 = (var24 + 1) % 4;
            }
            if (var25 == 0 ||
              var25 == 1) {
              var17 = 0;
            }
            if (var25 == 2 ||
              var25 == 3) {
              var17 = 1;
            }
            param8[var13Lifetime1] = var29[var17][var18][0];
            param8[var14Lifetime1] = var29[var17][var18][1];
            var13Lifetime1 += 2;
            var14Lifetime1 += 2;
          }
          PolygonScanlineState.addPolygonEdges(param8, 0, 8);
          var15Lifetime1 = 65793;
          var16Lifetime1 = var9;
          var19 = param2;
          var20 = var11;
          var21 = 0;
          if (var24 == 0 ||
            var24 == 2) {
            var19 = param2;
            var20 = var11;
          }
          if (var24 == 1 ||
            var24 == 3) {
            var19 = param3;
            var20 = var10;
          }
          if (var24 == 0) {
            var21 = 0;
          }
          if (var24 == 1) {
            var21 = 90;
          }
          if (var24 == 2) {
            var21 = 180;
          }
          if (var24 == 3) {
            var21 = 270;
          }
          param7.bindAsRenderTarget();
          SoftwareRasterizer.clearRaster();
          SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, var19, var20, var15Lifetime1, var16Lifetime1);
          SectorCacheStore.field_f.bindAsTarget(-99);
          var22 = param0;
          var23 = param1;
          if (var21 == 90) {
            param7.rotateClockwise();
            var22 = param0 - (param3 - param2);
          }
          if (var21 == 180) {
            param7.flipVertically();
          }
          if (var21 == 270) {
            param7.rotateCounterclockwise();
          }
          param6.bindAsRenderTarget();
          param7.drawScanlineMasked(var22, var23);
          SectorCacheStore.field_f.bindAsTarget(-86);
        }
        param6.bindAsRenderTarget();
        SoftwareRasterizer.fillRectangle(param0 + var10, param1 + var11, param4, param5 + 1, var9);
        SectorCacheStore.field_f.bindAsTarget(115);
    }

    private final static void blitAdditive(int param0, int param1, int param2, int[] param3, int[] param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12) {
        int incrementValue$12 = 0;
        for (param8 = -param10; param8 < 0; param8++) {
          for (param6 = -param9; param6 < 0; param6++) {
            param0 = param4[param5++];
            if (param0 == 0) {
              param7++;
            } else {
              param1 = param3[param7];
              param2 = param0 + param1;
              param0 = (param0 & 16711935) + (param1 & 16711935);
              param1 = (param0 & 16777472) + (param2 - param0 & 65536);
              incrementValue$12 = param7;
              param7++;
              param3[incrementValue$12] = param2 - param1 | param1 - (param1 >>> 8);
            }
          }
          param7 = param7 + param11;
          param5 = param5 + param12;
        }
    }

    private final static void blitAdditiveWithCombinedShifts(int param0, int param1, int param2, int[] param3, int[] param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13, int param14, int param15) {
        int incrementValue$1 = 0;
        int incrementValue$3 = 0;
        if (param13 <= 0) {
          for (param8 = -param10; param8 < 0; param8++) {
            for (param6 = -param9; param6 < 0; param6++) {
              param0 = param4[param5++];
              if (param0 == 0) {
                param7++;
              } else {
                param1 = param0 & 16711935;
                param1 = (param1 << param14) - (param1 << param15);
                param0 = (param1 & -16711936) + ((param0 << param14) - (param0 << param15) - param1 & 16711680) >>> 8;
                param1 = param3[param7];
                param2 = param0 + param1;
                param0 = (param0 & 16711935) + (param1 & 16711935);
                param1 = (param0 & 16777472) + (param2 - param0 & 65536);
                incrementValue$1 = param7;
                param7++;
                param3[incrementValue$1] = param2 - param1 | param1 - (param1 >>> 8);
              }
            }
            param7 = param7 + param11;
            param5 = param5 + param12;
          }
        } else {
          for (param8 = -param10; param8 < 0; param8++) {
            for (param6 = -param9; param6 < 0; param6++) {
              param0 = param4[param5++];
              if (param0 == 0) {
                param7++;
              } else {
                param1 = param0 & 16711935;
                param1 = (param1 << param14) + (param1 << param15);
                param0 = (param1 & -16711936) + ((param0 << param14) + (param0 << param15) - param1 & 16711680) >>> 8;
                param1 = param3[param7];
                param2 = param0 + param1;
                param0 = (param0 & 16711935) + (param1 & 16711935);
                param1 = (param0 & 16777472) + (param2 - param0 & 65536);
                incrementValue$3 = param7;
                param7++;
                param3[incrementValue$3] = param2 - param1 | param1 - (param1 >>> 8);
              }
            }
            param7 = param7 + param11;
            param5 = param5 + param12;
          }
        }
    }

    final static void drawOpaqueWithColumnBrightness(Sprite param0, int[] param1) {
        SpriteRasterEffects.blitOpaqueWithColumnBrightness(SoftwareRasterizer.pixels, param0.pixels, 0, 0, 0, 0, 0, 0, param0.fullWidth, param0.fullHeight, SoftwareRasterizer.width - param0.fullWidth, 0, param1);
    }
}
