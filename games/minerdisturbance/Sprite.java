/*
 * Decompiled by CFR-JS 0.4.0.
 */
class Sprite extends SpriteState {
    int[] field_D;

    void drawScaledWithIntensity(int param0, int param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var15 = 0;
        int var14 = 0;
        int var16 = 0;
        int var14Lifetime1;
        int var14Lifetime2;
        int var16Lifetime1;
        int var16Lifetime2;
        if (param2 > 0) {
          if (param3 <= 0) {
            return;
          }
          if (param4 == 256) {
            this.drawScaled(param0, param1, param2, param3);
            return;
          }
          var6 = this.field_y;
          var7 = this.field_C;
          var8 = 0;
          var9 = 0;
          var10 = this.field_x;
          var11 = this.field_A;
          var12 = (var10 << 16) / param2;
          var13 = (var11 << 16) / param3;
          if (this.field_B > 0) {
            var14 = ((this.field_B << 16) + var12 - 1) / var12;
            param0 = param0 + var14;
            var8 = var8 + (var14 * var12 - (this.field_B << 16));
          }
          if (this.field_u > 0) {
            var14Lifetime1 = ((this.field_u << 16) + var13 - 1) / var13;
            param1 = param1 + var14Lifetime1;
            var9 = var9 + (var14Lifetime1 * var13 - (this.field_u << 16));
          }
          if (var6 < var10) {
            param2 = ((var6 << 16) - var8 + var12 - 1) / var12;
          }
          if (var7 < var11) {
            param3 = ((var7 << 16) - var9 + var13 - 1) / var13;
          }
          var14Lifetime2 = param0 + param1 * SoftwareRasterizer.field_g;
          var15 = SoftwareRasterizer.field_g - param2;
          if (param1 + param3 > SoftwareRasterizer.field_e) {
            param3 = param3 - (param1 + param3 - SoftwareRasterizer.field_e);
          }
          if (param1 < SoftwareRasterizer.field_d) {
            var16 = SoftwareRasterizer.field_d - param1;
            param3 = param3 - var16;
            var14Lifetime2 = var14Lifetime2 + var16 * SoftwareRasterizer.field_g;
            var9 = var9 + var13 * var16;
          }
          if (param0 + param2 > SoftwareRasterizer.field_k) {
            var16Lifetime1 = param0 + param2 - SoftwareRasterizer.field_k;
            param2 = param2 - var16Lifetime1;
            var15 = var15 + var16Lifetime1;
          }
          if (param0 < SoftwareRasterizer.field_a) {
            var16Lifetime2 = SoftwareRasterizer.field_a - param0;
            param2 = param2 - var16Lifetime2;
            var14Lifetime2 = var14Lifetime2 + var16Lifetime2;
            var8 = var8 + var12 * var16Lifetime2;
            var15 = var15 + var16Lifetime2;
          }
          Sprite.blitScaledIntensity(SoftwareRasterizer.field_f, this.field_D, 0, var8, var9, var14Lifetime2, var15, param2, param3, var12, var13, var6, param4);
          return;
        }
    }

    final void trimTransparentBorders() {
        int var8 = 0;
        int var9 = 0;
        int var1;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int[] var7;
        int var2Lifetime1;
        int var3Lifetime1;
        int var3Lifetime2;
        int var4Lifetime1;
        int var4Lifetime2;
        int var5Lifetime1;
        var1 = this.field_C - 1;
        scanLoop1: while (true) {
          if (var1 >= 0) {
            var2 = var1 * this.field_y;
            for (var3 = 0; var3 < this.field_y; var3++) {
              if (this.field_D[var2 + var3] != 0) {
                break scanLoop1;
              }
            }
            var1--;
            continue;
          }
          break;
        }
        var2Lifetime1 = 0;
        scanLoop2: while (true) {
          if (var2Lifetime1 < var1) {
            var3Lifetime1 = var2Lifetime1 * this.field_y;
            for (var4 = 0; var4 < this.field_y; var4++) {
              if (this.field_D[var3Lifetime1 + var4] != 0) {
                break scanLoop2;
              }
            }
            var2Lifetime1++;
            continue;
          }
          break;
        }
        var3Lifetime2 = this.field_y - 1;
        scanLoop3: while (true) {
          if (var3Lifetime2 >= 0) {
            for (var4Lifetime1 = var2Lifetime1; var4Lifetime1 <= var1; var4Lifetime1++) {
              if (this.field_D[var4Lifetime1 * this.field_y + var3Lifetime2] != 0) {
                break scanLoop3;
              }
            }
            var3Lifetime2--;
            continue;
          }
          break;
        }
        var4Lifetime2 = 0;
        scanLoop4: while (true) {
          if (var4Lifetime2 < var3Lifetime2) {
            for (var5 = var2Lifetime1; var5 <= var1; var5++) {
              if (this.field_D[var5 * this.field_y + var4Lifetime2] != 0) {
                break scanLoop4;
              }
            }
            var4Lifetime2++;
            continue;
          }
          break;
        }
        if (var4Lifetime2 == 0 &&
          var3Lifetime2 == this.field_y - 1 &&
          var2Lifetime1 == 0 &&
          var1 == this.field_C - 1) {
          return;
        }
        var5Lifetime1 = var3Lifetime2 + 1 - var4Lifetime2;
        var6 = var1 + 1 - var2Lifetime1;
        var7 = new int[var5Lifetime1 * var6];
        for (var8 = 0; var8 < var6; var8++) {
          for (var9 = 0; var9 < var5Lifetime1; var9++) {
            var7[var8 * var5Lifetime1 + var9] = this.field_D[(var8 + var2Lifetime1) * this.field_y + (var9 + var4Lifetime2)];
          }
        }
        this.field_D = var7;
        this.field_y = var5Lifetime1;
        this.field_C = var6;
        this.field_B = this.field_B + var4Lifetime2;
        this.field_u = this.field_u + var2Lifetime1;
        return;
    }

    final void adjustColourChannels(int param0, int param1, int param2) {
        int var4 = 0;
        int var5;
        int var6;
        int var7;
        int var8;
        for (var4 = 0; var4 < this.field_D.length; var4++) {
          var5 = this.field_D[var4];
          if (var5 != 0) {
            var6 = var5 >> 16 & 255;
            var6 = var6 + param0;
            if (var6 >= 1) {
              if (var6 > 255) {
                var6 = 255;
              }
            } else {
              var6 = 1;
            }
            var7 = var5 >> 8 & 255;
            var7 = var7 + param1;
            if (var7 >= 1) {
              if (var7 > 255) {
                var7 = 255;
              }
            } else {
              var7 = 1;
            }
            var8 = var5 & 255;
            var8 = var8 + param2;
            if (var8 >= 1) {
              if (var8 > 255) {
                var8 = 255;
              }
            } else {
              var8 = 1;
            }
            this.field_D[var4] = (var6 << 16) + (var7 << 8) + var8;
          }
        }
    }

    private final static void blitColorKeyMasked(int[] param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, byte[] param11) {
        int var13 = 0;
        int var12;
        int var14;
        int var14Lifetime1;
        var12 = -(param6 >> 2);
        param6 = -(param6 & 3);
        for (var13 = -param7; var13 < 0; var13++) {
          for (var14 = var12; var14 < 0; var14++) {
            param2 = param1[param3++];
            if (param2 != 0 &&
              param11[param5] == 0) {
              param0[param4++] = param2;
            } else {
              param4++;
            }
            param5++;
            param2 = param1[param3++];
            if (param2 != 0 &&
              param11[param5] == 0) {
              param0[param4++] = param2;
            } else {
              param4++;
            }
            param5++;
            param2 = param1[param3++];
            if (param2 != 0 &&
              param11[param5] == 0) {
              param0[param4++] = param2;
            } else {
              param4++;
            }
            param5++;
            param2 = param1[param3++];
            if (param2 != 0) {
              if (param11[param5] == 0) {
                param0[param4++] = param2;
              } else {
                param4++;
              }
            } else {
              param4++;
            }
            param5++;
          }
          for (var14Lifetime1 = param6; var14Lifetime1 < 0; var14Lifetime1++) {
            param2 = param1[param3++];
            if (param2 != 0) {
              if (param11[param5] == 0) {
                param0[param4++] = param2;
              } else {
                param4++;
              }
            } else {
              param4++;
            }
            param5++;
          }
          param4 = param4 + param8;
          param3 = param3 + param9;
          param5 = param5 + param10;
        }
    }

    final void drawRotatedAbout(int param0, int param1, int param2, int param3, int param4, int param5) {
        double var7;
        int var9;
        int var10;
        int var11;
        int var12;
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
        int var24;
        double var25;
        int var27;
        int var28;
        int var29;
        int var30;
        int var31;
        int var32;
        int var33;
        int var34;
        int var35;
        int var36;
        int var37;
        int var38;
        int var39;
        int var40;
        int var33Lifetime1;
        int var33Lifetime2;
        int var34Lifetime1;
        int var34Lifetime2;
        int var35Lifetime1;
        int var35Lifetime2;
        int var36Lifetime1;
        int var36Lifetime2;
        int var37Lifetime1;
        int var37Lifetime2;
        int var38Lifetime1;
        int var38Lifetime2;
        int var39Lifetime1;
        int var39Lifetime2;
        int var40Lifetime1;
        int var40Lifetime2;
        int var33Lifetime3;
        int var34Lifetime3;
        int var35Lifetime3;
        int var36Lifetime3;
        int var37Lifetime3;
        int var38Lifetime3;
        int var39Lifetime3;
        int var40Lifetime3;
        int var35Lifetime1Lifetime1;
        int var35Lifetime2Lifetime1;
        int var35Lifetime4;
        int var35Lifetime3Lifetime1;
        if (param5 == 0) {
          return;
        }
        param0 = param0 - (this.field_B << 4);
        param1 = param1 - (this.field_u << 4);
        var7 = (double)(param4 & 65535) * 0.00009587379924285257;
        var9 = (int)Math.floor(Math.sin(var7) * (double)param5 + 0.5);
        var10 = (int)Math.floor(Math.cos(var7) * (double)param5 + 0.5);
        var11 = -param0 * var10 + -param1 * var9;
        var12 = -(-param0) * var9 + -param1 * var10;
        var13 = ((this.field_y << 4) - param0) * var10 + -param1 * var9;
        var14 = -((this.field_y << 4) - param0) * var9 + -param1 * var10;
        var15 = -param0 * var10 + ((this.field_C << 4) - param1) * var9;
        var16 = -(-param0) * var9 + ((this.field_C << 4) - param1) * var10;
        var17 = ((this.field_y << 4) - param0) * var10 + ((this.field_C << 4) - param1) * var9;
        var18 = -((this.field_y << 4) - param0) * var9 + ((this.field_C << 4) - param1) * var10;
        if (var11 >= var13) {
          var19 = var13;
          var20 = var11;
        } else {
          var19 = var11;
          var20 = var13;
        }
        if (var15 < var19) {
          var19 = var15;
        }
        if (var17 < var19) {
          var19 = var17;
        }
        if (var15 > var20) {
          var20 = var15;
        }
        if (var17 > var20) {
          var20 = var17;
        }
        if (var12 >= var14) {
          var21 = var14;
          var22 = var12;
        } else {
          var21 = var12;
          var22 = var14;
        }
        if (var16 < var21) {
          var21 = var16;
        }
        if (var18 < var21) {
          var21 = var18;
        }
        if (var16 > var22) {
          var22 = var16;
        }
        if (var18 > var22) {
          var22 = var18;
        }
        var19 = var19 >> 12;
        var20 = var20 + 4095 >> 12;
        var21 = var21 >> 12;
        var22 = var22 + 4095 >> 12;
        var19 = var19 + param2;
        var20 = var20 + param2;
        var21 = var21 + param3;
        var22 = var22 + param3;
        var19 = var19 >> 4;
        var20 = var20 + 15 >> 4;
        var21 = var21 >> 4;
        var22 = var22 + 15 >> 4;
        if (var19 < SoftwareRasterizer.field_a) {
          var19 = SoftwareRasterizer.field_a;
        }
        if (var20 > SoftwareRasterizer.field_k) {
          var20 = SoftwareRasterizer.field_k;
        }
        if (var21 < SoftwareRasterizer.field_d) {
          var21 = SoftwareRasterizer.field_d;
        }
        if (var22 > SoftwareRasterizer.field_e) {
          var22 = SoftwareRasterizer.field_e;
        }
        var20 = var19 - var20;
        if (var20 >= 0) {
          return;
        }
        var22 = var21 - var22;
        if (var22 >= 0) {
          return;
        }
        var23 = var21 * SoftwareRasterizer.field_g + var19;
        var24 = SoftwareRasterizer.field_g + var20;
        var25 = 16777216.0 / (double)param5;
        var27 = (int)Math.floor(Math.sin(var7) * var25 + 0.5);
        var28 = (int)Math.floor(Math.cos(var7) * var25 + 0.5);
        var29 = (var19 << 4) + 8 - param2;
        var30 = (var21 << 4) + 8 - param3;
        var31 = (param0 << 8) - 2048 - (var30 * var27 >> 4);
        var32 = (param1 << 8) - 2048 + (var30 * var28 >> 4);
        if (var28 >= 0) {
          if (var27 >= 0) {
            var36 = var22;
            while (var36 < 0) {
              var37 = var31 + (var29 * var28 >> 4);
              var38 = var32 + (var29 * var27 >> 4);
              var39 = var20;
              var40 = 0;
              var35 = var37 + 4096;
              if (var35 < 0) {
                if (var28 != 0) {
                  var35 = (var28 - 1 - var35) / var28;
                  var39 = var39 + var35;
                  var37 = var37 + var28 * var35;
                  var38 = var38 + var27 * var35;
                  var23 = var23 + var35;
                  var40 = 1;
                } else {
                  var23 = var23 - var39;
                }
              } else {
                var40 = 1;
              }
              if (var40 != 0) {
                var40 = 0;
                var35Lifetime4 = var38 + 4096;
                if (var35Lifetime4 < 0) {
                  if (var27 != 0) {
                    var35Lifetime4 = (var27 - 1 - var35Lifetime4) / var27;
                    var39 = var39 + var35Lifetime4;
                    var37 = var37 + var28 * var35Lifetime4;
                    var38 = var38 + var27 * var35Lifetime4;
                    var23 = var23 + var35Lifetime4;
                    var40 = 1;
                  } else {
                    var23 = var23 - var39;
                  }
                } else {
                  var40 = 1;
                }
                if (var40 != 0) {
                  while (var39 < 0) {
                    var33 = var37 >> 12;
                    if (var37 >> 12 < this.field_y) {
                      var34 = var38 >> 12;
                      if (var38 >> 12 < this.field_C) {
                        this.writeBilinearPixel(var23, var33, var34, var37, var38);
                        var39++;
                        var37 = var37 + var28;
                        var38 = var38 + var27;
                        var23++;
                        continue;
                      }
                    }
                    break;
                  }
                  var23 = var23 - var39;
                }
              }
              var36++;
              var31 = var31 - var27;
              var32 = var32 + var28;
              var23 = var23 + var24;
            }
            return;
          }
          var36Lifetime3 = var22;
          while (var36Lifetime3 < 0) {
            var37Lifetime3 = var31 + (var29 * var28 >> 4);
            var38Lifetime3 = var32 + (var29 * var27 >> 4);
            var39Lifetime3 = var20;
            var40Lifetime3 = 0;
            var35Lifetime3 = var37Lifetime3 + 4096;
            if (var35Lifetime3 < 0) {
              if (var28 != 0) {
                var35Lifetime3 = (var28 - 1 - var35Lifetime3) / var28;
                var39Lifetime3 = var39Lifetime3 + var35Lifetime3;
                var37Lifetime3 = var37Lifetime3 + var28 * var35Lifetime3;
                var38Lifetime3 = var38Lifetime3 + var27 * var35Lifetime3;
                var23 = var23 + var35Lifetime3;
                var40Lifetime3 = 1;
              } else {
                var23 = var23 - var39Lifetime3;
              }
            } else {
              var40Lifetime3 = 1;
            }
            if (var40Lifetime3 != 0) {
              var40Lifetime3 = 0;
              var35Lifetime3Lifetime1 = var38Lifetime3 - (this.field_C << 12);
              if (var35Lifetime3Lifetime1 >= 0) {
                if (var27 != 0) {
                  var35Lifetime3Lifetime1 = (var27 - var35Lifetime3Lifetime1) / var27;
                  var39Lifetime3 = var39Lifetime3 + var35Lifetime3Lifetime1;
                  var37Lifetime3 = var37Lifetime3 + var28 * var35Lifetime3Lifetime1;
                  var38Lifetime3 = var38Lifetime3 + var27 * var35Lifetime3Lifetime1;
                  var23 = var23 + var35Lifetime3Lifetime1;
                  var40Lifetime3 = 1;
                } else {
                  var23 = var23 - var39Lifetime3;
                }
              } else {
                var40Lifetime3 = 1;
              }
              if (var40Lifetime3 != 0) {
                while (var39Lifetime3 < 0) {
                  if (var38Lifetime3 >= -4096) {
                    var33Lifetime3 = var37Lifetime3 >> 12;
                    if (var37Lifetime3 >> 12 < this.field_y) {
                      var34Lifetime3 = var38Lifetime3 >> 12;
                      this.writeBilinearPixel(var23, var33Lifetime3, var34Lifetime3, var37Lifetime3, var38Lifetime3);
                      var39Lifetime3++;
                      var37Lifetime3 = var37Lifetime3 + var28;
                      var38Lifetime3 = var38Lifetime3 + var27;
                      var23++;
                      continue;
                    }
                  }
                  break;
                }
                var23 = var23 - var39Lifetime3;
              }
            }
            var36Lifetime3++;
            var31 = var31 - var27;
            var32 = var32 + var28;
            var23 = var23 + var24;
          }
          return;
        }
        if (var27 >= 0) {
          var36Lifetime1 = var22;
          while (var36Lifetime1 < 0) {
            var37Lifetime1 = var31 + (var29 * var28 >> 4);
            var38Lifetime1 = var32 + (var29 * var27 >> 4);
            var39Lifetime1 = var20;
            var40Lifetime1 = 0;
            var35Lifetime1 = var37Lifetime1 - (this.field_y << 12);
            if (var35Lifetime1 >= 0) {
              if (var28 != 0) {
                var35Lifetime1 = (var28 - var35Lifetime1) / var28;
                var39Lifetime1 = var39Lifetime1 + var35Lifetime1;
                var37Lifetime1 = var37Lifetime1 + var28 * var35Lifetime1;
                var38Lifetime1 = var38Lifetime1 + var27 * var35Lifetime1;
                var23 = var23 + var35Lifetime1;
                var40Lifetime1 = 1;
              } else {
                var23 = var23 - var39Lifetime1;
              }
            } else {
              var40Lifetime1 = 1;
            }
            if (var40Lifetime1 != 0) {
              var40Lifetime1 = 0;
              var35Lifetime1Lifetime1 = var38Lifetime1 + 4096;
              if (var35Lifetime1Lifetime1 < 0) {
                if (var27 != 0) {
                  var35Lifetime1Lifetime1 = (var27 - 1 - var35Lifetime1Lifetime1) / var27;
                  var39Lifetime1 = var39Lifetime1 + var35Lifetime1Lifetime1;
                  var37Lifetime1 = var37Lifetime1 + var28 * var35Lifetime1Lifetime1;
                  var38Lifetime1 = var38Lifetime1 + var27 * var35Lifetime1Lifetime1;
                  var23 = var23 + var35Lifetime1Lifetime1;
                  var40Lifetime1 = 1;
                } else {
                  var23 = var23 - var39Lifetime1;
                }
              } else {
                var40Lifetime1 = 1;
              }
              if (var40Lifetime1 != 0) {
                while (var39Lifetime1 < 0) {
                  if (var37Lifetime1 >= -4096) {
                    var34Lifetime1 = var38Lifetime1 >> 12;
                    if (var38Lifetime1 >> 12 < this.field_C) {
                      var33Lifetime1 = var37Lifetime1 >> 12;
                      this.writeBilinearPixel(var23, var33Lifetime1, var34Lifetime1, var37Lifetime1, var38Lifetime1);
                      var39Lifetime1++;
                      var37Lifetime1 = var37Lifetime1 + var28;
                      var38Lifetime1 = var38Lifetime1 + var27;
                      var23++;
                      continue;
                    }
                  }
                  break;
                }
                var23 = var23 - var39Lifetime1;
              }
            }
            var36Lifetime1++;
            var31 = var31 - var27;
            var32 = var32 + var28;
            var23 = var23 + var24;
          }
          return;
        }
        var36Lifetime2 = var22;
        while (var36Lifetime2 < 0) {
          var37Lifetime2 = var31 + (var29 * var28 >> 4);
          var38Lifetime2 = var32 + (var29 * var27 >> 4);
          var39Lifetime2 = var20;
          var40Lifetime2 = 0;
          var35Lifetime2 = var37Lifetime2 - (this.field_y << 12);
          if (var35Lifetime2 >= 0) {
            if (var28 != 0) {
              var35Lifetime2 = (var28 - var35Lifetime2) / var28;
              var39Lifetime2 = var39Lifetime2 + var35Lifetime2;
              var37Lifetime2 = var37Lifetime2 + var28 * var35Lifetime2;
              var38Lifetime2 = var38Lifetime2 + var27 * var35Lifetime2;
              var23 = var23 + var35Lifetime2;
              var40Lifetime2 = 1;
            } else {
              var23 = var23 - var39Lifetime2;
            }
          } else {
            var40Lifetime2 = 1;
          }
          if (var40Lifetime2 != 0) {
            var40Lifetime2 = 0;
            var35Lifetime2Lifetime1 = var38Lifetime2 - (this.field_C << 12);
            if (var35Lifetime2Lifetime1 >= 0) {
              if (var27 != 0) {
                var35Lifetime2Lifetime1 = (var27 - var35Lifetime2Lifetime1) / var27;
                var39Lifetime2 = var39Lifetime2 + var35Lifetime2Lifetime1;
                var37Lifetime2 = var37Lifetime2 + var28 * var35Lifetime2Lifetime1;
                var38Lifetime2 = var38Lifetime2 + var27 * var35Lifetime2Lifetime1;
                var23 = var23 + var35Lifetime2Lifetime1;
                var40Lifetime2 = 1;
              } else {
                var23 = var23 - var39Lifetime2;
              }
            } else {
              var40Lifetime2 = 1;
            }
            if (var40Lifetime2 != 0) {
              while (var39Lifetime2 < 0) {
                if (var37Lifetime2 >= -4096 &&
                  var38Lifetime2 >= -4096) {
                  var33Lifetime2 = var37Lifetime2 >> 12;
                  var34Lifetime2 = var38Lifetime2 >> 12;
                  this.writeBilinearPixel(var23, var33Lifetime2, var34Lifetime2, var37Lifetime2, var38Lifetime2);
                  var39Lifetime2++;
                  var37Lifetime2 = var37Lifetime2 + var28;
                  var38Lifetime2 = var38Lifetime2 + var27;
                  var23++;
                  continue;
                }
                break;
              }
              var23 = var23 - var39Lifetime2;
            }
          }
          var36Lifetime2++;
          var31 = var31 - var27;
          var32 = var32 + var28;
          var23 = var23 + var24;
        }
        return;
    }

    private final static void blitColorKeyScaled(int[] param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11) {
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var12 = param3;
        for (var13 = -param8; var13 < 0; var13++) {
          var14 = (param4 >> 16) * param11;
          for (var15 = -param7; var15 < 0; var15++) {
            param2 = param1[(param3 >> 16) + var14];
            if (param2 != 0) {
              param0[param5++] = param2;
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

    private final static void copyNonzeroPixelsReversed(int[] param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        int var10 = 0;
        int var9;
        int var11;
        int var11Lifetime1;
        var9 = -(param5 >> 2);
        param5 = -(param5 & 3);
        for (var10 = -param6; var10 < 0; var10++) {
          for (var11 = var9; var11 < 0; var11++) {
            param2 = param1[param3--];
            if (param2 == 0) {
              param4++;
            } else {
              param0[param4++] = param2;
            }
            param2 = param1[param3--];
            if (param2 == 0) {
              param4++;
            } else {
              param0[param4++] = param2;
            }
            param2 = param1[param3--];
            if (param2 == 0) {
              param4++;
            } else {
              param0[param4++] = param2;
            }
            param2 = param1[param3--];
            if (param2 == 0) {
              param4++;
            } else {
              param0[param4++] = param2;
            }
          }
          for (var11Lifetime1 = param5; var11Lifetime1 < 0; var11Lifetime1++) {
            param2 = param1[param3--];
            if (param2 == 0) {
              param4++;
            } else {
              param0[param4++] = param2;
            }
          }
          param4 = param4 + param7;
          param3 = param3 + param8;
        }
    }

    void drawTintedGray(int param0, int param1, int param2) {
        int var10 = 0;
        int var10Lifetime1;
        int var10Lifetime2;
        param0 = param0 + this.field_B;
        param1 = param1 + this.field_u;
        int var4 = param0 + param1 * SoftwareRasterizer.field_g;
        int var5 = 0;
        int var6 = this.field_C;
        int var7 = this.field_y;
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
          Sprite.blitGrayTinted(SoftwareRasterizer.field_f, this.field_D, 0, var5, var4, var7, var6, var8, var9, param2);
          return;
        }
    }

    private final void writeBilinearPixel(int param0, int param1, int param2, int param3, int param4) {
        int stackIn_5_0 = 0;
        int stackIn_11_0 = 0;
        int stackIn_19_0 = 0;
        int stackIn_25_0 = 0;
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
        int var17;
        int var18;
        var6 = param2 * this.field_y + param1;
        param3 = param3 & 4095;
        param4 = param4 & 4095;
        if (param2 < 0) {
          var12 = 0;
          var11 = 0;
          var8 = 0;
          var7 = 0;
        } else {
          if (param1 < 0) {
            var11 = 0;
            var7 = 0;
          } else {
            var7 = this.field_D[var6];
            if (var7 == 0) {
              stackIn_5_0 = 0;
            } else {
              stackIn_5_0 = (4096 - param3) * (4096 - param4);
            }
            var11 = stackIn_5_0;
          }
          if (param1 >= this.field_y - 1) {
            var12 = 0;
            var8 = 0;
          } else {
            var8 = this.field_D[var6 + 1];
            if (var8 == 0) {
              stackIn_11_0 = 0;
            } else {
              stackIn_11_0 = param3 * (4096 - param4);
            }
            var12 = stackIn_11_0;
          }
        }
        if (param2 >= this.field_C - 1) {
          var14 = 0;
          var13 = 0;
          var10 = 0;
          var9 = 0;
        } else {
          if (param1 < 0) {
            var13 = 0;
            var9 = 0;
          } else {
            var9 = this.field_D[var6 + this.field_y];
            if (var9 == 0) {
              stackIn_19_0 = 0;
            } else {
              stackIn_19_0 = (4096 - param3) * param4;
            }
            var13 = stackIn_19_0;
          }
          if (param1 >= this.field_y - 1) {
            var14 = 0;
            var10 = 0;
          } else {
            var10 = this.field_D[var6 + this.field_y + 1];
            if (var10 == 0) {
              stackIn_25_0 = 0;
            } else {
              stackIn_25_0 = param3 * param4;
            }
            var14 = stackIn_25_0;
          }
        }
        var11 = var11 >> 16;
        var12 = var12 >> 16;
        var13 = var13 >> 16;
        var14 = var14 >> 16;
        var15 = var11 + var12 + var13 + var14;
        if (var15 < 256) {
          if (var15 < 128) {
            return;
          }
          var16 = (var7 & 16711935) * var11 + (var8 & 16711935) * var12;
          var16 = var16 + ((var9 & 16711935) * var13 + (var10 & 16711935) * var14);
          var17 = (var7 & 65280) * var11 + (var8 & 65280) * var12;
          var17 = var17 + ((var9 & 65280) * var13 + (var10 & 65280) * var14);
          var18 = ((var16 >>> 16) / var15 << 16) + (var17 / var15 & 65280) + (var16 & 65535) / var15;
          if (var18 == 0) {
            var18 = 1;
          }
          SoftwareRasterizer.field_f[param0] = var18;
        } else {
          var16 = (var7 & 16711935) * var11 + (var8 & 16711935) * var12;
          var16 = var16 + ((var9 & 16711935) * var13 + (var10 & 16711935) * var14);
          var17 = (var7 & 65280) * var11 + (var8 & 65280) * var12;
          var17 = var17 + ((var9 & 65280) * var13 + (var10 & 65280) * var14);
          var18 = (var16 >>> 8 & 16711935) + (var17 >>> 8 & 65280);
          if (var18 == 0) {
            var18 = 1;
          }
          SoftwareRasterizer.field_f[param0] = var18;
        }
    }

    final void bindAsRenderTarget() {
        SoftwareRasterizer.setRasterBuffer(this.field_D, this.field_y, this.field_C);
    }

    void drawGrayModulated(int param0, int param1, int param2) {
        int var10 = 0;
        int var10Lifetime1;
        int var10Lifetime2;
        param0 = param0 + this.field_B;
        param1 = param1 + this.field_u;
        int var4 = param0 + param1 * SoftwareRasterizer.field_g;
        int var5 = 0;
        int var6 = this.field_C;
        int var7 = this.field_y;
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
          Sprite.blitGrayModulated(SoftwareRasterizer.field_f, this.field_D, 0, var5, var4, 0, 0, var7, var6, var8, var9, param2);
          return;
        }
    }

    void drawWithOpacity(int param0, int param1, int param2) {
        int var10 = 0;
        int var10Lifetime1;
        int var10Lifetime2;
        param0 = param0 + this.field_B;
        param1 = param1 + this.field_u;
        int var4 = param0 + param1 * SoftwareRasterizer.field_g;
        int var5 = 0;
        int var6 = this.field_C;
        int var7 = this.field_y;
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
          Sprite.blitColorKeyAlpha(SoftwareRasterizer.field_f, this.field_D, 0, var5, var4, var7, var6, var8, var9, param2);
          return;
        }
    }

    private final static void blitMultiply(int param0, int[] param1, int[] param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        int var10 = 0;
        int var11 = 0;
        int incrementValue$5 = 0;
        int var12;
        int var13;
        int var14;
        for (var10 = -param7; var10 < 0; var10++) {
          for (var11 = -param6; var11 < 0; var11++) {
            param3 = param2[param4++];
            if (param3 != 0) {
              param0 = param1[param5];
              if (param0 != 0) {
                var12 = ((param3 & 16711680) >>> 16) * ((param0 & 16711680) >>> 16) >>> 8;
                var13 = (param3 & 65280) * (param0 & 65280) >>> 24;
                var14 = (param3 & 255) * (param0 & 255) >>> 8;
                incrementValue$5 = param5;
                param5++;
                param1[incrementValue$5] = (var12 << 16) + (var13 << 8) + var14;
              } else {
                param5++;
              }
            } else {
              param5++;
            }
          }
          param5 = param5 + param8;
          param4 = param4 + param9;
        }
    }

    private final static void blitGrayModulated(int[] param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11) {
        int incrementValue$14 = 0;
        int var12;
        int var13;
        var12 = param11 & 16711935;
        var13 = param11 >> 8 & 255;
        for (param6 = -param8; param6 < 0; param6++) {
          for (param5 = -param7; param5 < 0; param5++) {
            param2 = param1[param3++];
            if (param2 == 0) {
              param4++;
            } else {
              if (param2 >> 8 != (param2 & 65535)) {
                param0[param4++] = param2;
              } else {
                param2 = param2 & 255;
                incrementValue$14 = param4;
                param4++;
                param0[incrementValue$14] = (param2 * var12 >> 8 & 16711934) + (param2 * var13 & 65280) + 1;
              }
            }
          }
          param4 = param4 + param9;
          param3 = param3 + param10;
        }
    }

    final void drawRotated(int param0, int param1, int param2, int param3) {
        int var5 = this.field_x << 3;
        int var6 = this.field_A << 3;
        param0 = (param0 << 4) + (var5 & 15);
        param1 = (param1 << 4) + (var6 & 15);
        this.drawRotatedAbout(var5, var6, param0, param1, param2, param3);
    }

    private final static void blitAdditiveIntensity(int param0, int param1, int param2, int[] param3, int[] param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13) {
        int incrementValue$12 = 0;
        for (param8 = -param10; param8 < 0; param8++) {
          for (param6 = -param9; param6 < 0; param6++) {
            param0 = param4[param5++];
            if (param0 == 0) {
              param7++;
            } else {
              param1 = (param0 & 16711935) * param13;
              param0 = (param1 & -16711936) + (param0 * param13 - param1 & 16711680) >>> 8;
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

    private final static void blitScaledAdditiveIntensityRows(int param0, int param1, int param2, int param3, int[] param4, int[] param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13, int param14, int param15, int param16) {
        int incrementValue$0 = 0;
        int var17 = param3;
        while (param8 < 0) {
          param7 = (param9 >> 16) * param15;
          for (param6 = -param12; param6 < 0; param6++) {
            param0 = param4[(param3 >> 16) + param7];
            if (param0 != 0) {
              param1 = (param0 & 16711935) * param16;
              param0 = (param1 & -16711936) + (param0 * param16 - param1 & 16711680) >>> 8;
              param1 = param5[param10];
              param2 = param0 + param1;
              param0 = (param0 & 16711935) + (param1 & 16711935);
              param1 = (param0 & 16777472) + (param2 - param0 & 65536);
              incrementValue$0 = param10;
              param10++;
              param5[incrementValue$0] = param2 - param1 | param1 - (param1 >>> 8);
            } else {
              param10++;
            }
            param3 = param3 + param13;
          }
          param9 = param9 + param14;
          param3 = var17;
          param10 = param10 + param11;
          param8++;
        }
    }

    final void addOutline(int param0) {
        int var4 = 0;
        int var5 = 0;
        int[] var2;
        int var3;
        int var6;
        var2 = new int[this.field_y * this.field_C];
        var3 = 0;
        for (var4 = 0; var4 < this.field_C; var4++) {
          for (var5 = 0; var5 < this.field_y; var5++) {
            var6 = this.field_D[var3];
            if (var6 == 0) {
              if (var5 > 0 &&
                this.field_D[var3 - 1] != 0) {
                var6 = param0;
              } else {
                if (var4 > 0 &&
                  this.field_D[var3 - this.field_y] != 0) {
                  var6 = param0;
                } else {
                  if (var5 < this.field_y - 1 &&
                    this.field_D[var3 + 1] != 0) {
                    var6 = param0;
                  } else {
                    if (var4 < this.field_C - 1 &&
                      this.field_D[var3 + this.field_y] != 0) {
                      var6 = param0;
                    }
                  }
                }
              }
            }
            var2[var3++] = var6;
          }
        }
        this.field_D = var2;
    }

    void drawTransparentWithIntensity(int param0, int param1, int param2) {
        int var10 = 0;
        int var10Lifetime1;
        int var10Lifetime2;
        if (param2 == 256) {
          this.draw(param0, param1);
          return;
        }
        param0 = param0 + this.field_B;
        param1 = param1 + this.field_u;
        int var4 = param0 + param1 * SoftwareRasterizer.field_g;
        int var5 = 0;
        int var6 = this.field_C;
        int var7 = this.field_y;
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
          Sprite.copyNonzeroPixelsDimmed(SoftwareRasterizer.field_f, this.field_D, 0, var5, var4, var7, var6, var8, var9, param2);
          return;
        }
    }

    private final static void blitColorKey(int[] param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        int var10 = 0;
        int var9;
        int var11;
        int var11Lifetime1;
        var9 = -(param5 >> 2);
        param5 = -(param5 & 3);
        for (var10 = -param6; var10 < 0; var10++) {
          for (var11 = var9; var11 < 0; var11++) {
            param2 = param1[param3++];
            if (param2 == 0) {
              param4++;
            } else {
              param0[param4++] = param2;
            }
            param2 = param1[param3++];
            if (param2 == 0) {
              param4++;
            } else {
              param0[param4++] = param2;
            }
            param2 = param1[param3++];
            if (param2 == 0) {
              param4++;
            } else {
              param0[param4++] = param2;
            }
            param2 = param1[param3++];
            if (param2 == 0) {
              param4++;
            } else {
              param0[param4++] = param2;
            }
          }
          for (var11Lifetime1 = param5; var11Lifetime1 < 0; var11Lifetime1++) {
            param2 = param1[param3++];
            if (param2 == 0) {
              param4++;
            } else {
              param0[param4++] = param2;
            }
          }
          param4 = param4 + param7;
          param3 = param3 + param8;
        }
    }

    void drawHalfSize(int param0, int param1) {
        param0 = param0 + (this.field_B >> 1);
        param1 = param1 + (this.field_u >> 1);
        int var3 = param0 < SoftwareRasterizer.field_a ? SoftwareRasterizer.field_a - param0 << 1 : 0;
        int var4 = param0 + (this.field_y >> 1) > SoftwareRasterizer.field_k ? SoftwareRasterizer.field_k - param0 << 1 : this.field_y;
        int var5 = param1 < SoftwareRasterizer.field_d ? SoftwareRasterizer.field_d - param1 << 1 : 0;
        int var6 = param1 + (this.field_C >> 1) > SoftwareRasterizer.field_e ? SoftwareRasterizer.field_e - param1 << 1 : this.field_C;
        Sprite.blitHalfSize(this.field_D, var5 * this.field_y + var3, (param1 + (var5 >> 1)) * SoftwareRasterizer.field_g + (param0 + (var3 >> 1)), (this.field_y << 1) - (var4 - var3) + (this.field_y & 1), SoftwareRasterizer.field_g - (var4 - var3 >> 1), this.field_y, var4 - var3 >> 1, var6 - var5 >> 1);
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

    final void drawSilhouette(int param0, int param1, int param2) {
        int var10 = 0;
        int var10Lifetime1;
        int var10Lifetime2;
        param0 = param0 + this.field_B;
        param1 = param1 + this.field_u;
        int var4 = param0 + param1 * SoftwareRasterizer.field_g;
        int var5 = 0;
        int var6 = this.field_C;
        int var7 = this.field_y;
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
          Sprite.blitSilhouette(SoftwareRasterizer.field_f, this.field_D, param2, var5, var4, var7, var6, var8, var9);
          return;
        }
    }

    void drawVerticalFlip(int param0, int param1) {
        int var9 = 0;
        int var9Lifetime1;
        int var9Lifetime2;
        param0 = param0 + this.field_B;
        param1 = param1 + (this.field_A - this.field_C - this.field_u);
        int var3 = param0 + (param1 + this.field_C - 1) * SoftwareRasterizer.field_g;
        int var4 = 0;
        int var5 = this.field_C;
        int var6 = this.field_y;
        int var7 = -SoftwareRasterizer.field_g - var6;
        int var8 = 0;
        if (param1 < SoftwareRasterizer.field_d) {
          var5 = var5 - (SoftwareRasterizer.field_d - param1);
          param1 = SoftwareRasterizer.field_d;
        }
        if (param1 + var5 > SoftwareRasterizer.field_e) {
          var9 = param1 + var5 - SoftwareRasterizer.field_e;
          var5 = var5 - var9;
          var3 = var3 - var9 * SoftwareRasterizer.field_g;
          var4 = var4 + var9 * var6;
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
          Sprite.blitColorKey(SoftwareRasterizer.field_f, this.field_D, 0, var4, var3, var6, var5, var7, var8);
          return;
        }
    }

    final void flipVertically() {
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int[] var1 = this.field_D;
        for (var2 = (this.field_C >> 1) - 1; var2 >= 0; var2--) {
          var3 = var2 * this.field_y;
          var4 = (this.field_C - var2 - 1) * this.field_y;
          for (var5 = -this.field_y; var5 < 0; var5++) {
            var6 = var1[var3];
            var1[var3] = var1[var4];
            var1[var4] = var6;
            var3++;
            var4++;
          }
        }
        this.field_u = this.field_A - this.field_C - this.field_u;
    }

    private final static void blitScaledIntensity(int[] param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12) {
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var18 = 0;
        int incrementValue$0 = 0;
        int var17 = 0;
        int var13 = param3;
        for (var14 = -param8; var14 < 0; var14++) {
          var15 = (param4 >> 16) * param11;
          for (var16 = -param7; var16 < 0; var16++) {
            param2 = param1[(param3 >> 16) + var15];
            if (param2 != 0) {
              var17 = (param2 & 16711935) * param12 & -16711936;
              var18 = (param2 & 65280) * param12 & 16711680;
              incrementValue$0 = param5;
              param5++;
              param0[incrementValue$0] = (var17 | var18) >>> 8;
            } else {
              param5++;
            }
            param3 = param3 + param9;
          }
          param4 = param4 + param10;
          param3 = var13;
          param5 = param5 + param6;
        }
    }

    final void drawScaledAveraged(int param0, int param1, int param2, int param3) {
        int var11 = 0;
        int var12 = 0;
        int var30 = 0;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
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
        int var24;
        int var25;
        int var26;
        int var27;
        int var28;
        int var29;
        int var31;
        int var32;
        int var28Lifetime1;
        if (param2 <= this.field_x &&
          param3 <= this.field_A) {
          var5 = param0 + this.field_B * param2 / this.field_x;
          var6 = param0 + ((this.field_B + this.field_y) * param2 + this.field_x - 1) / this.field_x;
          var7 = param1 + this.field_u * param3 / this.field_A;
          var8 = param1 + ((this.field_u + this.field_C) * param3 + this.field_A - 1) / this.field_A;
          if (var5 < SoftwareRasterizer.field_a) {
            var5 = SoftwareRasterizer.field_a;
          }
          if (var6 > SoftwareRasterizer.field_k) {
            var6 = SoftwareRasterizer.field_k;
          }
          if (var7 < SoftwareRasterizer.field_d) {
            var7 = SoftwareRasterizer.field_d;
          }
          if (var8 > SoftwareRasterizer.field_e) {
            var8 = SoftwareRasterizer.field_e;
          }
          if (var5 >= var6) {
            return;
          }
          if (var7 >= var8) {
            return;
          }
          var9 = var7 * SoftwareRasterizer.field_g + var5;
          var10 = SoftwareRasterizer.field_g - (var6 - var5);
          for (var11 = var7; var11 < var8; var11++) {
            for (var12 = var5; var12 < var6; var12++) {
              var13 = var12 - param0 << 4;
              var14 = var11 - param1 << 4;
              var15 = var13 * this.field_x / param2 - (this.field_B << 4);
              var16 = (var13 + 16) * this.field_x / param2 - (this.field_B << 4);
              var17 = var14 * this.field_A / param3 - (this.field_u << 4);
              var18 = (var14 + 16) * this.field_A / param3 - (this.field_u << 4);
              var19 = (var16 - var15) * (var18 - var17) >> 1;
              if (var19 != 0) {
                if (var15 < 0) {
                  var15 = 0;
                }
                if (var16 > this.field_y << 4) {
                  var16 = this.field_y << 4;
                }
                if (var17 < 0) {
                  var17 = 0;
                }
                if (var18 > this.field_C << 4) {
                  var18 = this.field_C << 4;
                }
                var16--;
                var18--;
                var20 = 16 - (var15 & 15);
                var21 = (var16 & 15) + 1;
                var22 = 16 - (var17 & 15);
                var23 = (var18 & 15) + 1;
                var15 = var15 >> 4;
                var16 = var16 >> 4;
                var17 = var17 >> 4;
                var18 = var18 >> 4;
                var24 = 0;
                var25 = 0;
                var26 = 0;
                var27 = 0;
                for (var28 = var17; var28 <= var18; var28++) {
                  var29 = 16;
                  if (var28 == var17) {
                    var29 = var22;
                  }
                  if (var28 == var18) {
                    var29 = var23;
                  }
                  for (var30 = var15; var30 <= var16; var30++) {
                    var31 = this.field_D[var28 * this.field_y + var30];
                    if (var31 != 0) {
                      var32 = var29;
                      if (var30 != var15) {
                        if (var30 != var16) {
                          var32 = var32 << 4;
                        } else {
                          var32 = var32 * var21;
                        }
                      } else {
                        var32 = var32 * var20;
                      }
                      var27 = var27 + var32;
                      var24 = var24 + (var31 >> 16 & 255) * var32;
                      var25 = var25 + (var31 >> 8 & 255) * var32;
                      var26 = var26 + (var31 & 255) * var32;
                    }
                  }
                }
                if (var27 >= var19) {
                  var28Lifetime1 = (var24 / var27 << 16) + (var25 / var27 << 8) + var26 / var27;
                  if (var28Lifetime1 == 0) {
                    var28Lifetime1 = 1;
                  }
                  SoftwareRasterizer.field_f[var9] = var28Lifetime1;
                }
                var9++;
              }
            }
            var9 = var9 + var10;
          }
          return;
        }
        throw new IllegalArgumentException();
    }

    Sprite(int param0, int param1, int param2, int param3, int param4, int param5, int[] param6) {
        this.field_x = param0;
        this.field_A = param1;
        this.field_B = param2;
        this.field_u = param3;
        this.field_y = param4;
        this.field_C = param5;
        this.field_D = param6;
    }

    void drawScaled(int param0, int param1, int param2, int param3) {
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var14 = 0;
        int var13 = 0;
        int var15 = 0;
        int var13Lifetime1;
        int var13Lifetime2;
        int var15Lifetime1;
        int var15Lifetime2;
        if (param2 > 0) {
          if (param3 <= 0) {
            return;
          }
          var5 = this.field_y;
          var6 = this.field_C;
          var7 = 0;
          var8 = 0;
          var9 = this.field_x;
          var10 = this.field_A;
          var11 = (var9 << 16) / param2;
          var12 = (var10 << 16) / param3;
          if (this.field_B > 0) {
            var13 = ((this.field_B << 16) + var11 - 1) / var11;
            param0 = param0 + var13;
            var7 = var7 + (var13 * var11 - (this.field_B << 16));
          }
          if (this.field_u > 0) {
            var13Lifetime1 = ((this.field_u << 16) + var12 - 1) / var12;
            param1 = param1 + var13Lifetime1;
            var8 = var8 + (var13Lifetime1 * var12 - (this.field_u << 16));
          }
          if (var5 < var9) {
            param2 = ((var5 << 16) - var7 + var11 - 1) / var11;
          }
          if (var6 < var10) {
            param3 = ((var6 << 16) - var8 + var12 - 1) / var12;
          }
          var13Lifetime2 = param0 + param1 * SoftwareRasterizer.field_g;
          var14 = SoftwareRasterizer.field_g - param2;
          if (param1 + param3 > SoftwareRasterizer.field_e) {
            param3 = param3 - (param1 + param3 - SoftwareRasterizer.field_e);
          }
          if (param1 < SoftwareRasterizer.field_d) {
            var15 = SoftwareRasterizer.field_d - param1;
            param3 = param3 - var15;
            var13Lifetime2 = var13Lifetime2 + var15 * SoftwareRasterizer.field_g;
            var8 = var8 + var12 * var15;
          }
          if (param0 + param2 > SoftwareRasterizer.field_k) {
            var15Lifetime1 = param0 + param2 - SoftwareRasterizer.field_k;
            param2 = param2 - var15Lifetime1;
            var14 = var14 + var15Lifetime1;
          }
          if (param0 < SoftwareRasterizer.field_a) {
            var15Lifetime2 = SoftwareRasterizer.field_a - param0;
            param2 = param2 - var15Lifetime2;
            var13Lifetime2 = var13Lifetime2 + var15Lifetime2;
            var7 = var7 + var11 * var15Lifetime2;
            var14 = var14 + var15Lifetime2;
          }
          Sprite.blitColorKeyScaled(SoftwareRasterizer.field_f, this.field_D, 0, var7, var8, var13Lifetime2, var14, param2, param3, var11, var12, var5);
          return;
        }
    }

    private final static void blitScaledAdditiveRows(int param0, int param1, int param2, int param3, int[] param4, int[] param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13, int param14, int param15) {
        int incrementValue$0 = 0;
        int var16 = param3;
        while (param8 < 0) {
          param7 = (param9 >> 16) * param15;
          for (param6 = -param12; param6 < 0; param6++) {
            param0 = param4[(param3 >> 16) + param7];
            if (param0 != 0) {
              param1 = param5[param10];
              param2 = param0 + param1;
              param0 = (param0 & 16711935) + (param1 & 16711935);
              param1 = (param0 & 16777472) + (param2 - param0 & 65536);
              incrementValue$0 = param10;
              param10++;
              param5[incrementValue$0] = param2 - param1 | param1 - (param1 >>> 8);
            } else {
              param10++;
            }
            param3 = param3 + param13;
          }
          param9 = param9 + param14;
          param3 = var16;
          param10 = param10 + param11;
          param8++;
        }
    }

    final void rotateClockwise() {
        int var4 = 0;
        int incrementValue$0 = 0;
        int var3 = 0;
        int[] var1 = new int[this.field_y * this.field_C];
        int var2 = 0;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        for (var3 = 0; var3 < this.field_y; var3++) {
          for (var4 = this.field_C - 1; var4 >= 0; var4--) {
            incrementValue$0 = var2;
            var2++;
            var1[incrementValue$0] = this.field_D[var3 + var4 * this.field_y];
          }
        }
        this.field_D = var1;
        var3Lifetime1 = this.field_u;
        this.field_u = this.field_B;
        this.field_B = this.field_A - this.field_C - var3Lifetime1;
        var3Lifetime2 = this.field_C;
        this.field_C = this.field_y;
        this.field_y = var3Lifetime2;
        var3Lifetime3 = this.field_A;
        this.field_A = this.field_x;
        this.field_x = var3Lifetime3;
    }

    void drawQuarterSize(int param0, int param1) {
        int var9 = 0;
        int var16 = 0;
        int var17 = 0;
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
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var13Lifetime1;
        var3 = this.field_y >> 2;
        var4 = this.field_C >> 2;
        param0 = param0 + this.field_B / 4;
        param1 = param1 + this.field_u / 4;
        if (param0 >= SoftwareRasterizer.field_a) {
          stackIn_3_0 = 0;
        } else {
          stackIn_3_0 = SoftwareRasterizer.field_a - param0 << 2;
        }
        var5 = stackIn_3_0;
        if (param0 + var3 <= SoftwareRasterizer.field_k) {
          stackIn_6_0 = this.field_y - 4;
        } else {
          stackIn_6_0 = (SoftwareRasterizer.field_k - param0 << 2) - 4;
        }
        var6 = stackIn_6_0;
        if (param1 >= SoftwareRasterizer.field_d) {
          stackIn_9_0 = 0;
        } else {
          stackIn_9_0 = SoftwareRasterizer.field_d - param1 << 2;
        }
        var7 = stackIn_9_0;
        if (param1 + var4 <= SoftwareRasterizer.field_e) {
          stackIn_12_0 = this.field_C - 4;
        } else {
          stackIn_12_0 = (SoftwareRasterizer.field_e - param1 << 2) - 4;
        }
        var8 = stackIn_12_0;
        for (var9 = var7; var9 <= var8; var9 += 4) {
          var10 = var9 * this.field_y + var5;
          var11 = (param1 + (var9 >> 2)) * SoftwareRasterizer.field_g + (param0 + (var5 >> 2));
          var12 = var5;
          while (var12 <= var6) {
            var13 = 0;
            var14 = 0;
            var15 = 0;
            for (var16 = 0; var16 < 4; var16++) {
              for (var17 = 0; var17 < 4; var17++) {
                var13Lifetime1 = this.field_D[var10 + var16 * this.field_y + var17];
                if (var13Lifetime1 == 0) {
                  var13Lifetime1 = SoftwareRasterizer.field_f[var11];
                }
                var14 = var14 + (var13Lifetime1 & 16711935);
                var15 = var15 + (var13Lifetime1 & 65280);
              }
            }
            SoftwareRasterizer.field_f[var11] = (var14 & 267390960 | var15 & 1044480) >> 4;
            var12 += 4;
            var10 += 4;
            var11++;
          }
        }
    }

    final Sprite copyMirroredHorizontally() {
        int var2 = 0;
        int var3 = 0;
        Sprite var1 = new Sprite(this.field_y, this.field_C);
        var1.field_x = this.field_x;
        var1.field_A = this.field_A;
        var1.field_B = this.field_x - this.field_y - this.field_B;
        var1.field_u = this.field_u;
        for (var2 = 0; var2 < this.field_C; var2++) {
          for (var3 = 0; var3 < this.field_y; var3++) {
            var1.field_D[var2 * this.field_y + var3] = this.field_D[var2 * this.field_y + this.field_y - 1 - var3];
          }
        }
        return var1;
    }

    private final static void blitHalfSize(int[] param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int dupTemp$0 = 0;
        int dupTemp$1 = 0;
        int dupTemp$2 = 0;
        int dupTemp$3 = 0;
        int incrementValue$4 = 0;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var10Lifetime1;
        int var10Lifetime2;
        int var10Lifetime3;
        var8 = 0;
        while (var8 < param7) {
          var9 = 0;
          while (var9 < param6) {
            var11 = SoftwareRasterizer.field_f[param2] & 16711935;
            var12 = SoftwareRasterizer.field_f[param2] & 65280;
            var13 = 0;
            var14 = 0;
            dupTemp$0 = param0[param1];
            var10 = dupTemp$0;
            if (dupTemp$0 != 0) {
              var13 = var13 + (var10 & 16711935);
              var14 = var14 + (var10 & 65280);
            } else {
              var13 = var13 + var11;
              var14 = var14 + var12;
            }
            dupTemp$1 = param0[param1 + 1];
            var10Lifetime1 = dupTemp$1;
            if (dupTemp$1 != 0) {
              var13 = var13 + (var10Lifetime1 & 16711935);
              var14 = var14 + (var10Lifetime1 & 65280);
            } else {
              var13 = var13 + var11;
              var14 = var14 + var12;
            }
            dupTemp$2 = param0[param1 + param5];
            var10Lifetime2 = dupTemp$2;
            if (dupTemp$2 != 0) {
              var13 = var13 + (var10Lifetime2 & 16711935);
              var14 = var14 + (var10Lifetime2 & 65280);
            } else {
              var13 = var13 + var11;
              var14 = var14 + var12;
            }
            dupTemp$3 = param0[param1 + param5 + 1];
            var10Lifetime3 = dupTemp$3;
            if (dupTemp$3 != 0) {
              var13 = var13 + (var10Lifetime3 & 16711935);
              var14 = var14 + (var10Lifetime3 & 65280);
            } else {
              var13 = var13 + var11;
              var14 = var14 + var12;
            }
            incrementValue$4 = param2;
            param2++;
            SoftwareRasterizer.field_f[incrementValue$4] = (var13 & 66847740 | var14 & 261120) >> 2;
            var9++;
            param1 += 2;
          }
          var8++;
          param1 = param1 + param3;
          param2 = param2 + param4;
        }
    }

    final void drawScaledAdditive(int param0, int param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var15 = 0;
        int var14 = 0;
        int var16 = 0;
        int var14Lifetime1;
        int var14Lifetime2;
        int var16Lifetime1;
        int var16Lifetime2;
        if (param2 > 0) {
          if (param3 <= 0) {
            return;
          }
          var6 = this.field_y;
          var7 = this.field_C;
          var8 = 0;
          var9 = 0;
          var10 = this.field_x;
          var11 = this.field_A;
          var12 = (var10 << 16) / param2;
          var13 = (var11 << 16) / param3;
          if (this.field_B > 0) {
            var14 = ((this.field_B << 16) + var12 - 1) / var12;
            param0 = param0 + var14;
            var8 = var8 + (var14 * var12 - (this.field_B << 16));
          }
          if (this.field_u > 0) {
            var14Lifetime1 = ((this.field_u << 16) + var13 - 1) / var13;
            param1 = param1 + var14Lifetime1;
            var9 = var9 + (var14Lifetime1 * var13 - (this.field_u << 16));
          }
          if (var6 < var10) {
            param2 = ((var6 << 16) - var8 + var12 - 1) / var12;
          }
          if (var7 < var11) {
            param3 = ((var7 << 16) - var9 + var13 - 1) / var13;
          }
          var14Lifetime2 = param0 + param1 * SoftwareRasterizer.field_g;
          var15 = SoftwareRasterizer.field_g - param2;
          if (param1 + param3 > SoftwareRasterizer.field_e) {
            param3 = param3 - (param1 + param3 - SoftwareRasterizer.field_e);
          }
          if (param1 < SoftwareRasterizer.field_d) {
            var16 = SoftwareRasterizer.field_d - param1;
            param3 = param3 - var16;
            var14Lifetime2 = var14Lifetime2 + var16 * SoftwareRasterizer.field_g;
            var9 = var9 + var13 * var16;
          }
          if (param0 + param2 > SoftwareRasterizer.field_k) {
            var16Lifetime1 = param0 + param2 - SoftwareRasterizer.field_k;
            param2 = param2 - var16Lifetime1;
            var15 = var15 + var16Lifetime1;
          }
          if (param0 < SoftwareRasterizer.field_a) {
            var16Lifetime2 = SoftwareRasterizer.field_a - param0;
            param2 = param2 - var16Lifetime2;
            var14Lifetime2 = var14Lifetime2 + var16Lifetime2;
            var8 = var8 + var12 * var16Lifetime2;
            var15 = var15 + var16Lifetime2;
          }
          if (param4 == 256) {
            Sprite.blitScaledAdditiveRows(0, 0, 0, var8, this.field_D, SoftwareRasterizer.field_f, 0, 0, -param3, var9, var14Lifetime2, var15, param2, var12, var13, var6);
          } else {
            Sprite.blitScaledAdditiveIntensityRows(0, 0, 0, var8, this.field_D, SoftwareRasterizer.field_f, 0, 0, -param3, var9, var14Lifetime2, var15, param2, var12, var13, var6, param4);
          }
          return;
        }
    }

    private final static void blitSilhouette(int[] param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        int var10 = 0;
        int var9;
        int var11;
        int var11Lifetime1;
        var9 = -(param5 >> 2);
        param5 = -(param5 & 3);
        for (var10 = -param6; var10 < 0; var10++) {
          for (var11 = var9; var11 < 0; var11++) {
            if (param1[param3++] == 0) {
              param4++;
            } else {
              param0[param4++] = param2;
            }
            if (param1[param3++] == 0) {
              param4++;
            } else {
              param0[param4++] = param2;
            }
            if (param1[param3++] == 0) {
              param4++;
            } else {
              param0[param4++] = param2;
            }
            if (param1[param3++] == 0) {
              param4++;
            } else {
              param0[param4++] = param2;
            }
          }
          for (var11Lifetime1 = param5; var11Lifetime1 < 0; var11Lifetime1++) {
            if (param1[param3++] == 0) {
              param4++;
            } else {
              param0[param4++] = param2;
            }
          }
          param4 = param4 + param7;
          param3 = param3 + param8;
        }
    }

    Sprite(int param0, int param1) {
        this.field_D = new int[param0 * param1];
        this.field_x = param0;
        this.field_y = param0;
        this.field_A = param1;
        this.field_C = param1;
        this.field_u = 0;
        this.field_B = 0;
    }

    private final static void copyNonzeroPixelsDimmed(int[] param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        int var10 = 0;
        int var11 = 0;
        int incrementValue$12 = 0;
        int var12;
        int var13;
        for (var10 = -param6; var10 < 0; var10++) {
          for (var11 = -param5; var11 < 0; var11++) {
            param2 = param1[param3++];
            if (param2 == 0) {
              param4++;
            } else {
              var12 = (param2 & 16711935) * param9 & -16711936;
              var13 = (param2 & 65280) * param9 & 16711680;
              incrementValue$12 = param4;
              param4++;
              param0[incrementValue$12] = (var12 | var13) >>> 8;
            }
          }
          param4 = param4 + param7;
          param3 = param3 + param8;
        }
    }

    final void flipHorizontal() {
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int[] var1 = this.field_D;
        for (var2 = this.field_C - 1; var2 >= 0; var2--) {
          var3 = var2 * this.field_y;
          var4 = (var2 + 1) * this.field_y;
          while (var3 < var4) {
            var4--;
            var5 = var1[var3];
            var1[var3] = var1[var4];
            var1[var4] = var5;
            var3++;
          }
        }
        this.field_B = this.field_x - this.field_y - this.field_B;
    }

    private final static void blitGrayTinted(int[] param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        int var15 = 0;
        int var16 = 0;
        int incrementValue$1 = 0;
        int incrementValue$2 = 0;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var17;
        int var18;
        int var19;
        var10 = param9 >> 16 & 255;
        var11 = param9 >> 8 & 255;
        var12 = param9 & 255;
        var13 = -(param5 >> 2);
        param5 = -(param5 & 3);
        var14 = var13 + var13 + var13 + var13 + param5;
        for (var15 = -param6; var15 < 0; var15++) {
          for (var16 = var14; var16 < 0; var16++) {
            boolean decompiledFrameRemainder0 = true;
            param2 = param1[param3++];
            if (param2 == 0) {
              param4++;
            } else {
              var17 = param2 >> 16 & 255;
              var18 = param2 >> 8 & 255;
              var19 = param2 & 255;
              if (var17 == var18 &&
                var18 == var19) {
                if (var17 > 128) {
                  incrementValue$1 = param4;
                  param4++;
                  param0[incrementValue$1] = (var10 * (256 - var17) + 255 * (var17 - 128) >> 7 << 16) + (var11 * (256 - var18) + 255 * (var18 - 128) >> 7 << 8) + (var12 * (256 - var19) + 255 * (var19 - 128) >> 7);
                } else {
                  incrementValue$2 = param4;
                  param4++;
                  param0[incrementValue$2] = (var17 * var10 >> 7 << 16) + (var18 * var11 >> 7 << 8) + (var19 * var12 >> 7);
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                param0[param4++] = param2;
              }
            }
          }
          param4 = param4 + param7;
          param3 = param3 + param8;
        }
    }

    void rotateNearest(int param0, int param1, int param2, int param3, int param4, int param5) {
        int incrementValue$8 = 0;
        int incrementValue$6 = 0;
        int incrementValue$7 = 0;
        int incrementValue$2 = 0;
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int incrementValue$5 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        double var7;
        int var9;
        int var10;
        int var11;
        int var12;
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
        double var24;
        int var26;
        int var27;
        int var28;
        int var29;
        int var30;
        int var31;
        int var32;
        int var33;
        int var34;
        int var35;
        int var36;
        int var37;
        int var38;
        int var32Lifetime1;
        int var32Lifetime2;
        int var32Lifetime3;
        int var32Lifetime4;
        int var33Lifetime1;
        int var33Lifetime2;
        int var33Lifetime3;
        int var33Lifetime4;
        int var34Lifetime1;
        int var34Lifetime2;
        int var34Lifetime3;
        int var34Lifetime4;
        int var35Lifetime1;
        int var35Lifetime2;
        int var35Lifetime3;
        int var35Lifetime4;
        int var36Lifetime1;
        int var36Lifetime2;
        int var36Lifetime3;
        int var36Lifetime4;
        int var37Lifetime1;
        int var37Lifetime2;
        int var37Lifetime3;
        int var37Lifetime4;
        int var38Lifetime1;
        int var38Lifetime2;
        int var38Lifetime3;
        int var38Lifetime4;
        int var32Lifetime5;
        int var33Lifetime5;
        int var33Lifetime6;
        int var34Lifetime5;
        int var34Lifetime6;
        int var35Lifetime5;
        int var35Lifetime6;
        int var36Lifetime5;
        int var36Lifetime6;
        int var37Lifetime5;
        int var37Lifetime6;
        int var38Lifetime5;
        int var38Lifetime6;
        int var32Lifetime1Lifetime1;
        int var32Lifetime1Lifetime2;
        int var32Lifetime2Lifetime1;
        int var32Lifetime3Lifetime1;
        int var32Lifetime3Lifetime2;
        int var32Lifetime3Lifetime3;
        int var32Lifetime4Lifetime1;
        int var32Lifetime4Lifetime2;
        int var32Lifetime4Lifetime3;
        int var33Lifetime1Lifetime1;
        int var33Lifetime1Lifetime2;
        int var34Lifetime1Lifetime1;
        int var34Lifetime1Lifetime2;
        int var35Lifetime1Lifetime1;
        int var35Lifetime1Lifetime2;
        int var36Lifetime1Lifetime1;
        int var36Lifetime1Lifetime2;
        int var37Lifetime1Lifetime1;
        int var37Lifetime1Lifetime2;
        int var38Lifetime1Lifetime1;
        int var38Lifetime1Lifetime2;
        int var32Lifetime6;
        int var32Lifetime1Lifetime3;
        int var32Lifetime5Lifetime1;
        int var32Lifetime1Lifetime1Lifetime1;
        int var32Lifetime1Lifetime1Lifetime2;
        int var32Lifetime1Lifetime1Lifetime3;
        int var32Lifetime1Lifetime2Lifetime1;
        int var32Lifetime1Lifetime2Lifetime2;
        int var32Lifetime1Lifetime2Lifetime3;
        if (param5 == 0) {
          return;
        }
        param0 = param0 - (this.field_B << 4);
        param1 = param1 - (this.field_u << 4);
        var7 = (double)(param4 & 65535) * 0.00009587379924285257;
        var9 = (int)Math.floor(Math.sin(var7) * (double)param5 + 0.5);
        var10 = (int)Math.floor(Math.cos(var7) * (double)param5 + 0.5);
        var11 = -param0 * var10 + -param1 * var9;
        var12 = -(-param0) * var9 + -param1 * var10;
        var13 = ((this.field_y << 4) - param0) * var10 + -param1 * var9;
        var14 = -((this.field_y << 4) - param0) * var9 + -param1 * var10;
        var15 = -param0 * var10 + ((this.field_C << 4) - param1) * var9;
        var16 = -(-param0) * var9 + ((this.field_C << 4) - param1) * var10;
        var17 = ((this.field_y << 4) - param0) * var10 + ((this.field_C << 4) - param1) * var9;
        var18 = -((this.field_y << 4) - param0) * var9 + ((this.field_C << 4) - param1) * var10;
        if (var11 >= var13) {
          var19 = var13;
          var20 = var11;
        } else {
          var19 = var11;
          var20 = var13;
        }
        if (var15 < var19) {
          var19 = var15;
        }
        if (var17 < var19) {
          var19 = var17;
        }
        if (var15 > var20) {
          var20 = var15;
        }
        if (var17 > var20) {
          var20 = var17;
        }
        if (var12 >= var14) {
          var21 = var14;
          var22 = var12;
        } else {
          var21 = var12;
          var22 = var14;
        }
        if (var16 < var21) {
          var21 = var16;
        }
        if (var18 < var21) {
          var21 = var18;
        }
        if (var16 > var22) {
          var22 = var16;
        }
        if (var18 > var22) {
          var22 = var18;
        }
        var19 = var19 >> 12;
        var20 = var20 + 4095 >> 12;
        var21 = var21 >> 12;
        var22 = var22 + 4095 >> 12;
        var19 = var19 + param2;
        var20 = var20 + param2;
        var21 = var21 + param3;
        var22 = var22 + param3;
        var19 = var19 >> 4;
        var20 = var20 + 15 >> 4;
        var21 = var21 >> 4;
        var22 = var22 + 15 >> 4;
        if (var19 < SoftwareRasterizer.field_a) {
          var19 = SoftwareRasterizer.field_a;
        }
        if (var20 > SoftwareRasterizer.field_k) {
          var20 = SoftwareRasterizer.field_k;
        }
        if (var21 < SoftwareRasterizer.field_d) {
          var21 = SoftwareRasterizer.field_d;
        }
        if (var22 > SoftwareRasterizer.field_e) {
          var22 = SoftwareRasterizer.field_e;
        }
        var20 = var19 - var20;
        if (var20 >= 0) {
          return;
        }
        var22 = var21 - var22;
        if (var22 >= 0) {
          return;
        }
        var23 = var21 * SoftwareRasterizer.field_g + var19;
        var24 = 16777216.0 / (double)param5;
        var26 = (int)Math.floor(Math.sin(var7) * var24 + 0.5);
        var27 = (int)Math.floor(Math.cos(var7) * var24 + 0.5);
        var28 = (var19 << 4) + 8 - param2;
        var29 = (var21 << 4) + 8 - param3;
        var30 = (param0 << 8) - (var29 * var26 >> 4);
        var31 = (param1 << 8) + (var29 * var27 >> 4);
        if (var27 == 0) {
          if (var26 == 0) {
            var33 = var22;
            while (var33 < 0) {
              var34 = var23;
              var35 = var30;
              var36 = var31;
              var37 = var20;
              if (var35 < 0) {
                var33++;
                var23 = var23 + SoftwareRasterizer.field_g;
                continue;
              }
              if (var36 >= 0 &&
                var35 - (this.field_y << 12) < 0 &&
                var36 - (this.field_C << 12) < 0) {
                while (var37 < 0) {
                  var38 = this.field_D[(var36 >> 12) * this.field_y + (var35 >> 12)];
                  if (var38 == 0) {
                    var34++;
                  } else {
                    incrementValue$8 = var34;
                    var34++;
                    SoftwareRasterizer.field_f[incrementValue$8] = var38;
                  }
                  var37++;
                }
              }
              var33++;
              var23 = var23 + SoftwareRasterizer.field_g;
            }
            return;
          }
          if (var26 >= 0) {
            var33Lifetime5 = var22;
            while (var33Lifetime5 < 0) {
              var34Lifetime5 = var23;
              var35Lifetime5 = var30;
              var36Lifetime5 = var31 + (var28 * var26 >> 4);
              var37Lifetime5 = var20;
              if (var35Lifetime5 >= 0 &&
                var35Lifetime5 - (this.field_y << 12) < 0) {
                if (var36Lifetime5 < 0) {
                  var32 = (var26 - 1 - var36Lifetime5) / var26;
                  var37Lifetime5 = var37Lifetime5 + var32;
                  var36Lifetime5 = var36Lifetime5 + var26 * var32;
                  var34Lifetime5 = var34Lifetime5 + var32;
                }
                var32Lifetime6 = (1 + var36Lifetime5 - (this.field_C << 12) - var26) / var26;
                if ((1 + var36Lifetime5 - (this.field_C << 12) - var26) / var26 > var37Lifetime5) {
                  var37Lifetime5 = var32Lifetime6;
                }
                while (var37Lifetime5 < 0) {
                  var38Lifetime5 = this.field_D[(var36Lifetime5 >> 12) * this.field_y + (var35Lifetime5 >> 12)];
                  if (var38Lifetime5 == 0) {
                    var34Lifetime5++;
                  } else {
                    incrementValue$6 = var34Lifetime5;
                    var34Lifetime5++;
                    SoftwareRasterizer.field_f[incrementValue$6] = var38Lifetime5;
                  }
                  var36Lifetime5 = var36Lifetime5 + var26;
                  var37Lifetime5++;
                }
              }
              var33Lifetime5++;
              var30 = var30 - var26;
              var23 = var23 + SoftwareRasterizer.field_g;
            }
            return;
          }
          var33Lifetime6 = var22;
          while (var33Lifetime6 < 0) {
            var34Lifetime6 = var23;
            var35Lifetime6 = var30;
            var36Lifetime6 = var31 + (var28 * var26 >> 4);
            var37Lifetime6 = var20;
            if (var35Lifetime6 >= 0) {
              if (var35Lifetime6 - (this.field_y << 12) >= 0) {
                var33Lifetime6++;
                var30 = var30 - var26;
                var23 = var23 + SoftwareRasterizer.field_g;
                continue;
              }
              var32Lifetime5 = var36Lifetime6 - (this.field_C << 12);
              if (var36Lifetime6 - (this.field_C << 12) >= 0) {
                var32Lifetime5 = (var26 - var32Lifetime5) / var26;
                var37Lifetime6 = var37Lifetime6 + var32Lifetime5;
                var36Lifetime6 = var36Lifetime6 + var26 * var32Lifetime5;
                var34Lifetime6 = var34Lifetime6 + var32Lifetime5;
              }
              var32Lifetime5Lifetime1 = (var36Lifetime6 - var26) / var26;
              if ((var36Lifetime6 - var26) / var26 > var37Lifetime6) {
                var37Lifetime6 = var32Lifetime5Lifetime1;
              }
              while (var37Lifetime6 < 0) {
                var38Lifetime6 = this.field_D[(var36Lifetime6 >> 12) * this.field_y + (var35Lifetime6 >> 12)];
                if (var38Lifetime6 == 0) {
                  var34Lifetime6++;
                } else {
                  incrementValue$7 = var34Lifetime6;
                  var34Lifetime6++;
                  SoftwareRasterizer.field_f[incrementValue$7] = var38Lifetime6;
                }
                var36Lifetime6 = var36Lifetime6 + var26;
                var37Lifetime6++;
              }
            }
            var33Lifetime6++;
            var30 = var30 - var26;
            var23 = var23 + SoftwareRasterizer.field_g;
          }
          return;
        }
        if (var27 >= 0) {
          if (var26 == 0) {
            var33Lifetime1 = var22;
            while (var33Lifetime1 < 0) {
              var34Lifetime1 = var23;
              var35Lifetime1 = var30 + (var28 * var27 >> 4);
              var36Lifetime1 = var31;
              var37Lifetime1 = var20;
              if (var36Lifetime1 >= 0 &&
                var36Lifetime1 - (this.field_C << 12) < 0) {
                if (var35Lifetime1 < 0) {
                  var32Lifetime1 = (var27 - 1 - var35Lifetime1) / var27;
                  var37Lifetime1 = var37Lifetime1 + var32Lifetime1;
                  var35Lifetime1 = var35Lifetime1 + var27 * var32Lifetime1;
                  var34Lifetime1 = var34Lifetime1 + var32Lifetime1;
                }
                var32Lifetime1Lifetime3 = (1 + var35Lifetime1 - (this.field_y << 12) - var27) / var27;
                if ((1 + var35Lifetime1 - (this.field_y << 12) - var27) / var27 > var37Lifetime1) {
                  var37Lifetime1 = var32Lifetime1Lifetime3;
                }
                while (var37Lifetime1 < 0) {
                  var38Lifetime1 = this.field_D[(var36Lifetime1 >> 12) * this.field_y + (var35Lifetime1 >> 12)];
                  if (var38Lifetime1 == 0) {
                    var34Lifetime1++;
                  } else {
                    incrementValue$2 = var34Lifetime1;
                    var34Lifetime1++;
                    SoftwareRasterizer.field_f[incrementValue$2] = var38Lifetime1;
                  }
                  var35Lifetime1 = var35Lifetime1 + var27;
                  var37Lifetime1++;
                }
              }
              var33Lifetime1++;
              var31 = var31 + var27;
              var23 = var23 + SoftwareRasterizer.field_g;
            }
            return;
          }
          if (var26 >= 0) {
            var33Lifetime1Lifetime1 = var22;
            while (var33Lifetime1Lifetime1 < 0) {
              var34Lifetime1Lifetime1 = var23;
              var35Lifetime1Lifetime1 = var30 + (var28 * var27 >> 4);
              var36Lifetime1Lifetime1 = var31 + (var28 * var26 >> 4);
              var37Lifetime1Lifetime1 = var20;
              if (var35Lifetime1Lifetime1 < 0) {
                var32Lifetime1Lifetime1 = (var27 - 1 - var35Lifetime1Lifetime1) / var27;
                var37Lifetime1Lifetime1 = var37Lifetime1Lifetime1 + var32Lifetime1Lifetime1;
                var35Lifetime1Lifetime1 = var35Lifetime1Lifetime1 + var27 * var32Lifetime1Lifetime1;
                var36Lifetime1Lifetime1 = var36Lifetime1Lifetime1 + var26 * var32Lifetime1Lifetime1;
                var34Lifetime1Lifetime1 = var34Lifetime1Lifetime1 + var32Lifetime1Lifetime1;
              }
              var32Lifetime1Lifetime1Lifetime1 = (1 + var35Lifetime1Lifetime1 - (this.field_y << 12) - var27) / var27;
              if ((1 + var35Lifetime1Lifetime1 - (this.field_y << 12) - var27) / var27 > var37Lifetime1Lifetime1) {
                var37Lifetime1Lifetime1 = var32Lifetime1Lifetime1Lifetime1;
              }
              if (var36Lifetime1Lifetime1 < 0) {
                var32Lifetime1Lifetime1Lifetime2 = (var26 - 1 - var36Lifetime1Lifetime1) / var26;
                var37Lifetime1Lifetime1 = var37Lifetime1Lifetime1 + var32Lifetime1Lifetime1Lifetime2;
                var35Lifetime1Lifetime1 = var35Lifetime1Lifetime1 + var27 * var32Lifetime1Lifetime1Lifetime2;
                var36Lifetime1Lifetime1 = var36Lifetime1Lifetime1 + var26 * var32Lifetime1Lifetime1Lifetime2;
                var34Lifetime1Lifetime1 = var34Lifetime1Lifetime1 + var32Lifetime1Lifetime1Lifetime2;
              }
              var32Lifetime1Lifetime1Lifetime3 = (1 + var36Lifetime1Lifetime1 - (this.field_C << 12) - var26) / var26;
              if ((1 + var36Lifetime1Lifetime1 - (this.field_C << 12) - var26) / var26 > var37Lifetime1Lifetime1) {
                var37Lifetime1Lifetime1 = var32Lifetime1Lifetime1Lifetime3;
              }
              while (var37Lifetime1Lifetime1 < 0) {
                var38Lifetime1Lifetime1 = this.field_D[(var36Lifetime1Lifetime1 >> 12) * this.field_y + (var35Lifetime1Lifetime1 >> 12)];
                if (var38Lifetime1Lifetime1 == 0) {
                  var34Lifetime1Lifetime1++;
                } else {
                  incrementValue$0 = var34Lifetime1Lifetime1;
                  var34Lifetime1Lifetime1++;
                  SoftwareRasterizer.field_f[incrementValue$0] = var38Lifetime1Lifetime1;
                }
                var35Lifetime1Lifetime1 = var35Lifetime1Lifetime1 + var27;
                var36Lifetime1Lifetime1 = var36Lifetime1Lifetime1 + var26;
                var37Lifetime1Lifetime1++;
              }
              var33Lifetime1Lifetime1++;
              var30 = var30 - var26;
              var31 = var31 + var27;
              var23 = var23 + SoftwareRasterizer.field_g;
            }
            return;
          }
          var33Lifetime1Lifetime2 = var22;
          while (var33Lifetime1Lifetime2 < 0) {
            var34Lifetime1Lifetime2 = var23;
            var35Lifetime1Lifetime2 = var30 + (var28 * var27 >> 4);
            var36Lifetime1Lifetime2 = var31 + (var28 * var26 >> 4);
            var37Lifetime1Lifetime2 = var20;
            if (var35Lifetime1Lifetime2 < 0) {
              var32Lifetime1Lifetime2 = (var27 - 1 - var35Lifetime1Lifetime2) / var27;
              var37Lifetime1Lifetime2 = var37Lifetime1Lifetime2 + var32Lifetime1Lifetime2;
              var35Lifetime1Lifetime2 = var35Lifetime1Lifetime2 + var27 * var32Lifetime1Lifetime2;
              var36Lifetime1Lifetime2 = var36Lifetime1Lifetime2 + var26 * var32Lifetime1Lifetime2;
              var34Lifetime1Lifetime2 = var34Lifetime1Lifetime2 + var32Lifetime1Lifetime2;
            }
            var32Lifetime1Lifetime2Lifetime1 = (1 + var35Lifetime1Lifetime2 - (this.field_y << 12) - var27) / var27;
            if ((1 + var35Lifetime1Lifetime2 - (this.field_y << 12) - var27) / var27 > var37Lifetime1Lifetime2) {
              var37Lifetime1Lifetime2 = var32Lifetime1Lifetime2Lifetime1;
            }
            var32Lifetime1Lifetime2Lifetime2 = var36Lifetime1Lifetime2 - (this.field_C << 12);
            if (var36Lifetime1Lifetime2 - (this.field_C << 12) >= 0) {
              var32Lifetime1Lifetime2Lifetime2 = (var26 - var32Lifetime1Lifetime2Lifetime2) / var26;
              var37Lifetime1Lifetime2 = var37Lifetime1Lifetime2 + var32Lifetime1Lifetime2Lifetime2;
              var35Lifetime1Lifetime2 = var35Lifetime1Lifetime2 + var27 * var32Lifetime1Lifetime2Lifetime2;
              var36Lifetime1Lifetime2 = var36Lifetime1Lifetime2 + var26 * var32Lifetime1Lifetime2Lifetime2;
              var34Lifetime1Lifetime2 = var34Lifetime1Lifetime2 + var32Lifetime1Lifetime2Lifetime2;
            }
            var32Lifetime1Lifetime2Lifetime3 = (var36Lifetime1Lifetime2 - var26) / var26;
            if ((var36Lifetime1Lifetime2 - var26) / var26 > var37Lifetime1Lifetime2) {
              var37Lifetime1Lifetime2 = var32Lifetime1Lifetime2Lifetime3;
            }
            while (var37Lifetime1Lifetime2 < 0) {
              var38Lifetime1Lifetime2 = this.field_D[(var36Lifetime1Lifetime2 >> 12) * this.field_y + (var35Lifetime1Lifetime2 >> 12)];
              if (var38Lifetime1Lifetime2 == 0) {
                var34Lifetime1Lifetime2++;
              } else {
                incrementValue$1 = var34Lifetime1Lifetime2;
                var34Lifetime1Lifetime2++;
                SoftwareRasterizer.field_f[incrementValue$1] = var38Lifetime1Lifetime2;
              }
              var35Lifetime1Lifetime2 = var35Lifetime1Lifetime2 + var27;
              var36Lifetime1Lifetime2 = var36Lifetime1Lifetime2 + var26;
              var37Lifetime1Lifetime2++;
            }
            var33Lifetime1Lifetime2++;
            var30 = var30 - var26;
            var31 = var31 + var27;
            var23 = var23 + SoftwareRasterizer.field_g;
          }
          return;
        }
        if (var26 == 0) {
          var33Lifetime2 = var22;
          while (var33Lifetime2 < 0) {
            var34Lifetime2 = var23;
            var35Lifetime2 = var30 + (var28 * var27 >> 4);
            var36Lifetime2 = var31;
            var37Lifetime2 = var20;
            if (var36Lifetime2 >= 0 &&
              var36Lifetime2 - (this.field_C << 12) < 0) {
              var32Lifetime2 = var35Lifetime2 - (this.field_y << 12);
              if (var35Lifetime2 - (this.field_y << 12) >= 0) {
                var32Lifetime2 = (var27 - var32Lifetime2) / var27;
                var37Lifetime2 = var37Lifetime2 + var32Lifetime2;
                var35Lifetime2 = var35Lifetime2 + var27 * var32Lifetime2;
                var34Lifetime2 = var34Lifetime2 + var32Lifetime2;
              }
              var32Lifetime2Lifetime1 = (var35Lifetime2 - var27) / var27;
              if ((var35Lifetime2 - var27) / var27 > var37Lifetime2) {
                var37Lifetime2 = var32Lifetime2Lifetime1;
              }
              while (var37Lifetime2 < 0) {
                var38Lifetime2 = this.field_D[(var36Lifetime2 >> 12) * this.field_y + (var35Lifetime2 >> 12)];
                if (var38Lifetime2 == 0) {
                  var34Lifetime2++;
                } else {
                  incrementValue$5 = var34Lifetime2;
                  var34Lifetime2++;
                  SoftwareRasterizer.field_f[incrementValue$5] = var38Lifetime2;
                }
                var35Lifetime2 = var35Lifetime2 + var27;
                var37Lifetime2++;
              }
            }
            var33Lifetime2++;
            var31 = var31 + var27;
            var23 = var23 + SoftwareRasterizer.field_g;
          }
          return;
        }
        if (var26 >= 0) {
          var33Lifetime3 = var22;
          while (var33Lifetime3 < 0) {
            var34Lifetime3 = var23;
            var35Lifetime3 = var30 + (var28 * var27 >> 4);
            var36Lifetime3 = var31 + (var28 * var26 >> 4);
            var37Lifetime3 = var20;
            var32Lifetime3 = var35Lifetime3 - (this.field_y << 12);
            if (var35Lifetime3 - (this.field_y << 12) >= 0) {
              var32Lifetime3 = (var27 - var32Lifetime3) / var27;
              var37Lifetime3 = var37Lifetime3 + var32Lifetime3;
              var35Lifetime3 = var35Lifetime3 + var27 * var32Lifetime3;
              var36Lifetime3 = var36Lifetime3 + var26 * var32Lifetime3;
              var34Lifetime3 = var34Lifetime3 + var32Lifetime3;
            }
            var32Lifetime3Lifetime1 = (var35Lifetime3 - var27) / var27;
            if ((var35Lifetime3 - var27) / var27 > var37Lifetime3) {
              var37Lifetime3 = var32Lifetime3Lifetime1;
            }
            if (var36Lifetime3 < 0) {
              var32Lifetime3Lifetime2 = (var26 - 1 - var36Lifetime3) / var26;
              var37Lifetime3 = var37Lifetime3 + var32Lifetime3Lifetime2;
              var35Lifetime3 = var35Lifetime3 + var27 * var32Lifetime3Lifetime2;
              var36Lifetime3 = var36Lifetime3 + var26 * var32Lifetime3Lifetime2;
              var34Lifetime3 = var34Lifetime3 + var32Lifetime3Lifetime2;
            }
            var32Lifetime3Lifetime3 = (1 + var36Lifetime3 - (this.field_C << 12) - var26) / var26;
            if ((1 + var36Lifetime3 - (this.field_C << 12) - var26) / var26 > var37Lifetime3) {
              var37Lifetime3 = var32Lifetime3Lifetime3;
            }
            while (var37Lifetime3 < 0) {
              var38Lifetime3 = this.field_D[(var36Lifetime3 >> 12) * this.field_y + (var35Lifetime3 >> 12)];
              if (var38Lifetime3 == 0) {
                var34Lifetime3++;
              } else {
                incrementValue$3 = var34Lifetime3;
                var34Lifetime3++;
                SoftwareRasterizer.field_f[incrementValue$3] = var38Lifetime3;
              }
              var35Lifetime3 = var35Lifetime3 + var27;
              var36Lifetime3 = var36Lifetime3 + var26;
              var37Lifetime3++;
            }
            var33Lifetime3++;
            var30 = var30 - var26;
            var31 = var31 + var27;
            var23 = var23 + SoftwareRasterizer.field_g;
          }
          return;
        }
        var33Lifetime4 = var22;
        while (var33Lifetime4 < 0) {
          var34Lifetime4 = var23;
          var35Lifetime4 = var30 + (var28 * var27 >> 4);
          var36Lifetime4 = var31 + (var28 * var26 >> 4);
          var37Lifetime4 = var20;
          var32Lifetime4 = var35Lifetime4 - (this.field_y << 12);
          if (var35Lifetime4 - (this.field_y << 12) >= 0) {
            var32Lifetime4 = (var27 - var32Lifetime4) / var27;
            var37Lifetime4 = var37Lifetime4 + var32Lifetime4;
            var35Lifetime4 = var35Lifetime4 + var27 * var32Lifetime4;
            var36Lifetime4 = var36Lifetime4 + var26 * var32Lifetime4;
            var34Lifetime4 = var34Lifetime4 + var32Lifetime4;
          }
          var32Lifetime4Lifetime1 = (var35Lifetime4 - var27) / var27;
          if ((var35Lifetime4 - var27) / var27 > var37Lifetime4) {
            var37Lifetime4 = var32Lifetime4Lifetime1;
          }
          var32Lifetime4Lifetime2 = var36Lifetime4 - (this.field_C << 12);
          if (var36Lifetime4 - (this.field_C << 12) >= 0) {
            var32Lifetime4Lifetime2 = (var26 - var32Lifetime4Lifetime2) / var26;
            var37Lifetime4 = var37Lifetime4 + var32Lifetime4Lifetime2;
            var35Lifetime4 = var35Lifetime4 + var27 * var32Lifetime4Lifetime2;
            var36Lifetime4 = var36Lifetime4 + var26 * var32Lifetime4Lifetime2;
            var34Lifetime4 = var34Lifetime4 + var32Lifetime4Lifetime2;
          }
          var32Lifetime4Lifetime3 = (var36Lifetime4 - var26) / var26;
          if ((var36Lifetime4 - var26) / var26 > var37Lifetime4) {
            var37Lifetime4 = var32Lifetime4Lifetime3;
          }
          while (var37Lifetime4 < 0) {
            var38Lifetime4 = this.field_D[(var36Lifetime4 >> 12) * this.field_y + (var35Lifetime4 >> 12)];
            if (var38Lifetime4 == 0) {
              var34Lifetime4++;
            } else {
              incrementValue$4 = var34Lifetime4;
              var34Lifetime4++;
              SoftwareRasterizer.field_f[incrementValue$4] = var38Lifetime4;
            }
            var35Lifetime4 = var35Lifetime4 + var27;
            var36Lifetime4 = var36Lifetime4 + var26;
            var37Lifetime4++;
          }
          var33Lifetime4++;
          var30 = var30 - var26;
          var31 = var31 + var27;
          var23 = var23 + SoftwareRasterizer.field_g;
        }
        return;
    }

    void drawHorizontalFlip(int param0, int param1) {
        int var9 = 0;
        int var9Lifetime1;
        int var9Lifetime2;
        param0 = param0 + (this.field_x - this.field_y - this.field_B);
        param1 = param1 + this.field_u;
        int var3 = param0 + param1 * SoftwareRasterizer.field_g;
        int var4 = this.field_y - 1;
        int var5 = this.field_C;
        int var6 = this.field_y;
        int var7 = SoftwareRasterizer.field_g - var6;
        int var8 = var6 + var6;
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
          var4 = var4 - var9Lifetime1;
          var3 = var3 + var9Lifetime1;
          var8 = var8 - var9Lifetime1;
          var7 = var7 + var9Lifetime1;
        }
        if (param0 + var6 > SoftwareRasterizer.field_k) {
          var9Lifetime2 = param0 + var6 - SoftwareRasterizer.field_k;
          var6 = var6 - var9Lifetime2;
          var8 = var8 - var9Lifetime2;
          var7 = var7 + var9Lifetime2;
        }
        if (var6 > 0) {
          if (var5 <= 0) {
            return;
          }
          Sprite.copyNonzeroPixelsReversed(SoftwareRasterizer.field_f, this.field_D, 0, var4, var3, var6, var5, var7, var8);
          return;
        }
    }

    void draw(int param0, int param1) {
        int var9 = 0;
        int var9Lifetime1;
        int var9Lifetime2;
        param0 = param0 + this.field_B;
        param1 = param1 + this.field_u;
        int var3 = param0 + param1 * SoftwareRasterizer.field_g;
        int var4 = 0;
        int var5 = this.field_C;
        int var6 = this.field_y;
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
          Sprite.blitColorKey(SoftwareRasterizer.field_f, this.field_D, 0, var4, var3, var6, var5, var7, var8);
          return;
        }
    }

    void drawOpaque(int param0, int param1) {
        int var9 = 0;
        int var9Lifetime1;
        int var9Lifetime2;
        param0 = param0 + this.field_B;
        param1 = param1 + this.field_u;
        int var3 = param0 + param1 * SoftwareRasterizer.field_g;
        int var4 = 0;
        int var5 = this.field_C;
        int var6 = this.field_y;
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
          Sprite.blitUnmasked(SoftwareRasterizer.field_f, this.field_D, var4, var3, var6, var5, var7, var8);
          return;
        }
    }

    final Sprite copy() {
        int var3 = 0;
        Sprite var1 = new Sprite(this.field_y, this.field_C);
        var1.field_x = this.field_x;
        var1.field_A = this.field_A;
        var1.field_B = this.field_B;
        var1.field_u = this.field_u;
        int var2 = this.field_D.length;
        for (var3 = 0; var3 < var2; var3++) {
          var1.field_D[var3] = this.field_D[var3];
        }
        return var1;
    }

    Sprite(byte[] param0, java.awt.Component param1) {
        Throwable decompiledCaughtException = null;
        java.awt.Image var3 = null;
        InterruptedException var3_ref = null;
        java.awt.MediaTracker var4 = null;
        java.awt.image.PixelGrabber var5 = null;
        try {
          var3 = java.awt.Toolkit.getDefaultToolkit().createImage(param0);
          var4 = new java.awt.MediaTracker(param1);
          var4.addImage(var3, 0);
          var4.waitForAll();
          this.field_y = var3.getWidth((java.awt.image.ImageObserver) ((Object) param1));
          this.field_C = var3.getHeight((java.awt.image.ImageObserver) ((Object) param1));
          this.field_x = this.field_y;
          this.field_A = this.field_C;
          this.field_B = 0;
          this.field_u = 0;
          this.field_D = new int[this.field_y * this.field_C];
          var5 = new java.awt.image.PixelGrabber(var3, 0, 0, this.field_y, this.field_C, this.field_D, 0, this.field_y);
          var5.grabPixels();
        } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = (InterruptedException) (Object) decompiledCaughtException;
        }
    }

    private final static void blitUnmasked(int[] param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var8 = 0;
        int var9 = 0;
        for (var8 = -param5; var8 < 0; var8++) {
          var9 = param3 + param4 - 3;
          while (param3 < var9) {
            param0[param3++] = param1[param2++];
            param0[param3++] = param1[param2++];
            param0[param3++] = param1[param2++];
            param0[param3++] = param1[param2++];
          }
          var9 += 3;
          while (param3 < var9) {
            param0[param3++] = param1[param2++];
          }
          param3 = param3 + param6;
          param2 = param2 + param7;
        }
    }

    void drawAdditive(int param0, int param1, int param2) {
        int var10 = 0;
        int var10Lifetime1;
        int var10Lifetime2;
        param0 = param0 + this.field_B;
        param1 = param1 + this.field_u;
        int var4 = param0 + param1 * SoftwareRasterizer.field_g;
        int var5 = 0;
        int var6 = this.field_C;
        int var7 = this.field_y;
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
          if (param2 == 256) {
            Sprite.blitAdditive(0, 0, 0, SoftwareRasterizer.field_f, this.field_D, var5, 0, var4, 0, var7, var6, var8, var9);
          } else {
            Sprite.blitAdditiveIntensity(0, 0, 0, SoftwareRasterizer.field_f, this.field_D, var5, 0, var4, 0, var7, var6, var8, var9, param2);
          }
          return;
        }
    }

    private final static void blitColorKeyAlpha(int[] param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        int var11 = 0;
        int var12 = 0;
        int incrementValue$12 = 0;
        int var10;
        int var13;
        var10 = 256 - param9;
        for (var11 = -param6; var11 < 0; var11++) {
          for (var12 = -param5; var12 < 0; var12++) {
            param2 = param1[param3++];
            if (param2 == 0) {
              param4++;
            } else {
              var13 = param0[param4];
              incrementValue$12 = param4;
              param4++;
              param0[incrementValue$12] = ((param2 & 16711935) * param9 + (var13 & 16711935) * var10 & -16711936) + ((param2 & 65280) * param9 + (var13 & 65280) * var10 & 16711680) >> 8;
            }
          }
          param4 = param4 + param7;
          param3 = param3 + param8;
        }
    }

    final void drawMasked(IndexedSprite param0, int param1, int param2) {
        int var11 = 0;
        int var10 = 0;
        int var10Lifetime1;
        int var10Lifetime2;
        int var10Lifetime3;
        if (SoftwareRasterizer.field_k - SoftwareRasterizer.field_a != param0.field_a ||
          SoftwareRasterizer.field_e - SoftwareRasterizer.field_d != param0.field_f) {
          throw new IllegalStateException();
        }
        param1 = param1 + this.field_B;
        param2 = param2 + this.field_u;
        int var4 = param1 + param2 * SoftwareRasterizer.field_g;
        int var5 = 0;
        int var6 = this.field_C;
        int var7 = this.field_y;
        int var8 = SoftwareRasterizer.field_g - var7;
        int var9 = 0;
        if (param2 < SoftwareRasterizer.field_d) {
          var10 = SoftwareRasterizer.field_d - param2;
          var6 = var6 - var10;
          param2 = SoftwareRasterizer.field_d;
          var5 = var5 + var10 * var7;
          var4 = var4 + var10 * SoftwareRasterizer.field_g;
        }
        if (param2 + var6 > SoftwareRasterizer.field_e) {
          var6 = var6 - (param2 + var6 - SoftwareRasterizer.field_e);
        }
        if (param1 < SoftwareRasterizer.field_a) {
          var10Lifetime1 = SoftwareRasterizer.field_a - param1;
          var7 = var7 - var10Lifetime1;
          param1 = SoftwareRasterizer.field_a;
          var5 = var5 + var10Lifetime1;
          var4 = var4 + var10Lifetime1;
          var9 = var9 + var10Lifetime1;
          var8 = var8 + var10Lifetime1;
        }
        if (param1 + var7 > SoftwareRasterizer.field_k) {
          var10Lifetime2 = param1 + var7 - SoftwareRasterizer.field_k;
          var7 = var7 - var10Lifetime2;
          var9 = var9 + var10Lifetime2;
          var8 = var8 + var10Lifetime2;
        }
        if (var7 > 0) {
          if (var6 <= 0) {
            return;
          }
          var10Lifetime3 = param1 - SoftwareRasterizer.field_a + (param2 - SoftwareRasterizer.field_d) * param0.field_a;
          var11 = param0.field_a - var7;
          Sprite.blitColorKeyMasked(SoftwareRasterizer.field_f, this.field_D, 0, var5, var4, var10Lifetime3, var7, var6, var8, var9, var11, param0.field_m);
          return;
        }
    }

    final void drawMultiply(int param0, int param1) {
        int var9 = 0;
        int var9Lifetime1;
        int var9Lifetime2;
        param0 = param0 + this.field_B;
        param1 = param1 + this.field_u;
        int var3 = param0 + param1 * SoftwareRasterizer.field_g;
        int var4 = 0;
        int var5 = this.field_C;
        int var6 = this.field_y;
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
          Sprite.blitMultiply(0, SoftwareRasterizer.field_f, this.field_D, 0, var4, var3, var6, var5, var7, var8);
          return;
        }
    }
}
