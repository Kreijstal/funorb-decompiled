/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AdvanceTimedTileStage extends BoardChange {
    static ResourceArchive field_n;
    static String field_o;
    static IntrusiveNodeHashTable field_m;
    private int field_q;
    static byte[] field_p;
    private int field_r;

    public static void releaseStatics(byte param0) {
        field_n = null;
        field_m = null;
        field_p = null;
        if (param0 != -80) {
          field_m = (IntrusiveNodeHashTable) null;
        }
        field_o = null;
    }

    final static void blitRotatedScaledSprite(int param0, int param1, int param2, int param3, int param4, Sprite param5, int[] param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13, int param14, int param15, int[] param16) {
        int stackIn_66_0 = 0;
        int stackIn_72_0 = 0;
        int stackIn_80_0 = 0;
        int stackIn_85_0 = 0;
        int stackIn_111_0 = 0;
        int stackIn_117_0 = 0;
        int stackIn_125_0 = 0;
        int stackIn_132_0 = 0;
        int stackIn_158_0 = 0;
        int stackIn_163_0 = 0;
        int stackIn_170_0 = 0;
        int stackIn_176_0 = 0;
        int stackIn_201_0 = 0;
        int stackIn_208_0 = 0;
        int stackIn_217_0 = 0;
        int stackIn_222_0 = 0;
        RuntimeException stackIn_233_0 = null;
        StringBuilder stackIn_233_1 = null;
        String stackIn_234_2 = null;
        StringBuilder stackIn_236_1 = null;
        String stackIn_237_2 = null;
        StringBuilder stackIn_239_1 = null;
        String stackIn_240_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var17_int = 0;
        RuntimeException var17 = null;
        int var18 = 0;
        double var19 = 0.0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int var30 = 0;
        int var31 = 0;
        int var32 = 0;
        int var33 = 0;
        int var34 = 0;
        int var35 = 0;
        int var36 = 0;
        int var37 = 0;
        double var38 = 0.0;
        double var40 = 0.0;
        int var42 = 0;
        int var43 = 0;
        int var44 = 0;
        int var45 = 0;
        int var46 = 0;
        int var47 = 0;
        int var48 = 0;
        int var49 = 0;
        int var50 = 0;
        int var51 = 0;
        int var52 = 0;
        int var53 = 0;
        int var54 = 0;
        int var55 = 0;
        int var56 = 0;
        int var57 = 0;
        int var58 = 0;
        int var59 = 0;
        int var60 = 0;
        int var61 = 0;
        int var62 = 0;
        int var63 = 0;
        int var64 = 0;
        int var65 = 0;
        int var66 = 0;
        int var67 = 0;
        int var21Lifetime1;
        int var22Lifetime1;
        int var23Lifetime1;
        int var24Lifetime1;
        int var46Lifetime1;
        int var46Lifetime2;
        int var47Lifetime1;
        int var47Lifetime2;
        int var48Lifetime1;
        int var48Lifetime2;
        int var51Lifetime1;
        int var51Lifetime2;
        int var52Lifetime1;
        int var52Lifetime2;
        int var53Lifetime1;
        int var53Lifetime2;
        int var54Lifetime1;
        int var54Lifetime2;
        int var55Lifetime1;
        int var55Lifetime2;
        int var56Lifetime1;
        int var56Lifetime2;
        int var57Lifetime1;
        int var57Lifetime2;
        int var58Lifetime1;
        int var58Lifetime2;
        int var59Lifetime1;
        int var59Lifetime2;
        int var60Lifetime1;
        int var60Lifetime2;
        int var61Lifetime1;
        int var61Lifetime2;
        int var62Lifetime1;
        int var62Lifetime2;
        int var63Lifetime1;
        int var63Lifetime2;
        int var64Lifetime1;
        int var64Lifetime2;
        int var65Lifetime1;
        int var65Lifetime2;
        int var66Lifetime1;
        int var66Lifetime2;
        int var46Lifetime3;
        int var47Lifetime3;
        int var48Lifetime3;
        int var51Lifetime3;
        int var52Lifetime3;
        int var53Lifetime3;
        int var54Lifetime3;
        int var55Lifetime3;
        int var56Lifetime3;
        int var57Lifetime3;
        int var58Lifetime3;
        int var59Lifetime3;
        int var60Lifetime3;
        int var61Lifetime3;
        int var62Lifetime3;
        int var63Lifetime3;
        int var64Lifetime3;
        int var65Lifetime3;
        int var66Lifetime3;
        int var48Lifetime1Lifetime1;
        int var48Lifetime2Lifetime1;
        var67 = BachelorFridge.field_y;
        try {
          if (param10 != 0 &&
            param14 != 0) {
            var17_int = param5.field_q;
            param1 = param1 - (param5.field_u << 4);
            param0 = param0 - (param5.field_t << 4);
            var18 = param5.field_p;
            var19 = 0.00009587379924285257 * (double)(param2 & 65535);
            var21 = (int)Math.floor((double)param10 * Math.sin(var19) + 0.5);
            var22 = (int)Math.floor(Math.cos(var19) * (double)param10 + 0.5);
            var23 = (int)Math.floor((double)param14 * Math.sin(var19) + 0.5);
            var24 = (int)Math.floor(Math.cos(var19) * (double)param14 + 0.5);
            var25 = var22 * -param0 + -param1 * var23;
            var26 = var24 * -param1 + -(-param0) * var21;
            var27 = ((var17_int << 4) - param0) * var22 + -param1 * var23;
            var28 = -param1 * var24 + var21 * -((var17_int << 4) - param0);
            var29 = var23 * (-param1 + (var18 << 4)) + -param0 * var22;
            var30 = var24 * (-param1 + (var18 << 4)) + -(-param0) * var21;
            var31 = ((var17_int << 4) - param0) * var22 + var23 * (-param1 + (var18 << 4));
            var32 = var21 * -((var17_int << 4) - param0) + var24 * (-param1 + (var18 << 4));
            if (var25 >= var27) {
              var33 = var27;
              var34 = var25;
            } else {
              var34 = var27;
              var33 = var25;
            }
            if (var33 > var29) {
              var33 = var29;
            }
            if (var31 < var33) {
              var33 = var31;
            }
            if (var34 < var29) {
              var34 = var29;
            }
            if (var31 > var34) {
              var34 = var31;
            }
            if (var28 <= var26) {
              var35 = var28;
              var36 = var26;
            } else {
              var35 = var26;
              var36 = var28;
            }
            if (var35 > var30) {
              var35 = var30;
            }
            if (var35 > var32) {
              var35 = var32;
            }
            if (var36 < var30) {
              var36 = var30;
            }
            if (var32 > var36) {
              var36 = var32;
            }
            var33 = var33 >> 12;
            var34 = 4095 + var34 >> 12;
            var35 = var35 >> 12;
            var34 = var34 + param13;
            var33 = var33 + param13;
            var35 = var35 + param11;
            var36 = var36 + 4095 >> 12;
            var36 = var36 + param11;
            var35 = var35 >> 4;
            var34 = 15 + var34 >> 4;
            var33 = var33 >> 4;
            if (SoftwareRasterizer.field_f > var33) {
              var33 = SoftwareRasterizer.field_f;
            }
            if (SoftwareRasterizer.field_h < var34) {
              var34 = SoftwareRasterizer.field_h;
            }
            if (SoftwareRasterizer.field_j > var35) {
              var35 = SoftwareRasterizer.field_j;
            }
            var36 = var36 + 15 >> 4;
            if (var36 > SoftwareRasterizer.field_k) {
              var36 = SoftwareRasterizer.field_k;
            }
            var34 = var33 - var34;
            if (var34 >= 0) {
              return;
            }
            var36 = var35 - var36;
            var37 = -127 / ((param8 - 12) / 54);
            if (var36 >= 0) {
              return;
            }
            param12 = var35 * SoftwareRasterizer.field_i + var33;
            param15 = SoftwareRasterizer.field_i + var34;
            var38 = 16777216.0 / (double)param10;
            var21Lifetime1 = (int)Math.floor(0.5 + var38 * Math.sin(var19));
            var40 = 16777216.0 / (double)param14;
            var22Lifetime1 = (int)Math.floor(0.5 + var38 * Math.cos(var19));
            var23Lifetime1 = (int)Math.floor(0.5 + Math.sin(var19) * var40);
            var24Lifetime1 = (int)Math.floor(Math.cos(var19) * var40 + 0.5);
            var42 = (var33 << 4) + 8 - param13;
            var43 = -param11 + 8 + (var35 << 4);
            param4 = (param1 << 8) + (var24Lifetime1 * var43 >> 4);
            param3 = -(var21Lifetime1 * var43 >> 4) + (param0 << 8);
            var44 = var22Lifetime1 * var42 >> 4;
            var45 = var23Lifetime1 * var42 >> 4;
            var49 = var17_int << 12;
            var50 = var18 << 12;
            if (var22Lifetime1 < 0) {
              if (var23Lifetime1 >= 0) {
                for (var47 = var36; 0 != var47; var47++) {
                  var46 = var34;
                  var52 = param4 + var45;
                  var51 = var44 + param3;
                  var48 = var51 - var49;
                  if (var51 - var49 >= 0) {
                    var48 = (var22Lifetime1 - var48) / var22Lifetime1;
                    var51 = var51 + var48 * var22Lifetime1;
                    var52 = var52 + var23Lifetime1 * var48;
                    var46 = var46 + var48;
                    param12 = param12 + var48;
                  }
                  var48 = 4096 + var52;
                  if (0 > 4096 + var52) {
                    var48 = (-var48 + (var23Lifetime1 - 1)) / var23Lifetime1;
                    var51 = var51 + var48 * var22Lifetime1;
                    var46 = var46 + var48;
                    var52 = var52 + var23Lifetime1 * var48;
                    param12 = param12 + var48;
                  }
                  while (var46 != 0) {
                    if (var51 >= -4096) {
                      param7 = var52 >> 12;
                      if (var52 >> 12 < var18) {
                        var54 = var52;
                        param9 = var51 >> 12;
                        var53 = var51;
                        var54 = var54 & 4095;
                        var53 = var53 & 4095;
                        var63 = param9 + var17_int * param7;
                        if (param7 < 0) {
                          var60 = 0;
                          var59 = 0;
                          var56 = 0;
                          var55 = 0;
                        } else {
                          if (param9 < 0) {
                            var59 = 0;
                            var55 = 0;
                          } else {
                            var55 = param16[var63];
                            if ((-16777216 & var55) == 0) {
                              stackIn_201_0 = 0;
                            } else {
                              stackIn_201_0 = (4096 - var53) * (4096 - var54);
                            }
                            var59 = stackIn_201_0;
                          }
                          if (param9 < var17_int - 1) {
                            var56 = param16[1 + var63];
                            if ((var56 & -16777216) != 0) {
                              stackIn_208_0 = var53 * (4096 - var54);
                            } else {
                              stackIn_208_0 = 0;
                            }
                            var60 = stackIn_208_0;
                          } else {
                            var60 = 0;
                            var56 = 0;
                          }
                        }
                        if (var18 - 1 > param7) {
                          if (var17_int - 1 > param9) {
                            var58 = param16[var17_int + (var63 + 1)];
                            if ((var58 & -16777216) != 0) {
                              stackIn_217_0 = var53 * var54;
                            } else {
                              stackIn_217_0 = 0;
                            }
                            var62 = stackIn_217_0;
                          } else {
                            var62 = 0;
                            var58 = 0;
                          }
                          if (0 > param9) {
                            var57 = 0;
                            var61 = 0;
                          } else {
                            var57 = param16[var17_int + var63];
                            if ((-16777216 & var57) == 0) {
                              stackIn_222_0 = 0;
                            } else {
                              stackIn_222_0 = var54 * (-var53 + 4096);
                            }
                            var61 = stackIn_222_0;
                          }
                        } else {
                          var57 = 0;
                          var58 = 0;
                          var61 = 0;
                          var62 = 0;
                        }
                        var61 = var61 >> 16;
                        var59 = var59 >> 16;
                        var60 = var60 >> 16;
                        var62 = var62 >> 16;
                        if (128 <= var62 + (var61 + (var59 + var60))) {
                          var64 = var60 * (var56 & 16711935) + var59 * (16711935 & var55);
                          var65 = var60 * (16711935 & var56 >>> 8) + ((-16711936 & var55) >>> 8) * var59;
                          var64 = var64 + (var62 * (16711935 & var58) + var61 * (var57 & 16711935));
                          var65 = var65 + (((var58 & -16711936) >>> 8) * var62 + (var57 >>> 8 & 16711935) * var61);
                          var64 = var64 >> 8 & 16711935;
                          var66 = var65 >>> 24;
                          var65 = 65280 & var65;
                          if (0 != var66) {
                            param6[param12] = MassPoisonSpecial.bitwiseOr(128 + (var66 >> 1) << 24, MissileLaunchTileReveal.bitwiseAnd(var65 * var66, 16711680) + MissileLaunchTileReveal.bitwiseAnd(-16711936, var64 * var66) >> 8);
                          }
                        }
                        param12++;
                        var46++;
                        var51 = var51 + var22Lifetime1;
                        var52 = var52 + var23Lifetime1;
                        continue;
                      }
                    }
                    break;
                  }
                  param12 = param12 - var46;
                  param12 = param12 + param15;
                  param3 = param3 - var21Lifetime1;
                  param4 = param4 + var24Lifetime1;
                }
                return;
              }
              var47Lifetime3 = var36;
              while (var47Lifetime3 != 0) {
                var46Lifetime3 = var34;
                var52Lifetime3 = var45 + param4;
                var51Lifetime3 = var44 + param3;
                var48Lifetime3 = -var49 + var51Lifetime3;
                if (-var49 + var51Lifetime3 >= 0) {
                  var48Lifetime3 = (var22Lifetime1 - var48Lifetime3) / var22Lifetime1;
                  var46Lifetime3 = var46Lifetime3 + var48Lifetime3;
                  var51Lifetime3 = var51Lifetime3 + var22Lifetime1 * var48Lifetime3;
                  param12 = param12 + var48Lifetime3;
                  var52Lifetime3 = var52Lifetime3 + var48Lifetime3 * var23Lifetime1;
                }
                var48Lifetime3 = -var50 + var52Lifetime3;
                if (-var50 + var52Lifetime3 >= 0) {
                  var48Lifetime3 = (-var48Lifetime3 + var23Lifetime1) / var23Lifetime1;
                  var46Lifetime3 = var46Lifetime3 + var48Lifetime3;
                  param12 = param12 + var48Lifetime3;
                  var52Lifetime3 = var52Lifetime3 + var23Lifetime1 * var48Lifetime3;
                  var51Lifetime3 = var51Lifetime3 + var48Lifetime3 * var22Lifetime1;
                }
                while (var46Lifetime3 != 0) {
                  if (var51Lifetime3 >= -4096 &&
                    var52Lifetime3 >= -4096) {
                    param7 = var52Lifetime3 >> 12;
                    var53Lifetime3 = var51Lifetime3;
                    param9 = var51Lifetime3 >> 12;
                    var54Lifetime3 = var52Lifetime3;
                    var54Lifetime3 = var54Lifetime3 & 4095;
                    var63Lifetime3 = param9 + param7 * var17_int;
                    var53Lifetime3 = var53Lifetime3 & 4095;
                    if (param7 >= 0) {
                      if (var17_int - 1 > param9) {
                        var56Lifetime3 = param16[1 + var63Lifetime3];
                        if ((-16777216 & var56Lifetime3) != 0) {
                          stackIn_158_0 = (4096 - var54Lifetime3) * var53Lifetime3;
                        } else {
                          stackIn_158_0 = 0;
                        }
                        var60Lifetime3 = stackIn_158_0;
                      } else {
                        var60Lifetime3 = 0;
                        var56Lifetime3 = 0;
                      }
                      if (param9 < 0) {
                        var59Lifetime3 = 0;
                        var55Lifetime3 = 0;
                      } else {
                        var55Lifetime3 = param16[var63Lifetime3];
                        if ((var55Lifetime3 & -16777216) == 0) {
                          stackIn_163_0 = 0;
                        } else {
                          stackIn_163_0 = (4096 - var53Lifetime3) * (-var54Lifetime3 + 4096);
                        }
                        var59Lifetime3 = stackIn_163_0;
                      }
                    } else {
                      var56Lifetime3 = 0;
                      var60Lifetime3 = 0;
                      var59Lifetime3 = 0;
                      var55Lifetime3 = 0;
                    }
                    if (var18 - 1 <= param7) {
                      var57Lifetime3 = 0;
                      var58Lifetime3 = 0;
                      var61Lifetime3 = 0;
                      var62Lifetime3 = 0;
                    } else {
                      if (-1 + var17_int <= param9) {
                        var62Lifetime3 = 0;
                        var58Lifetime3 = 0;
                      } else {
                        var58Lifetime3 = param16[1 + var17_int + var63Lifetime3];
                        if ((var58Lifetime3 & -16777216) == 0) {
                          stackIn_170_0 = 0;
                        } else {
                          stackIn_170_0 = var53Lifetime3 * var54Lifetime3;
                        }
                        var62Lifetime3 = stackIn_170_0;
                      }
                      if (0 > param9) {
                        var57Lifetime3 = 0;
                        var61Lifetime3 = 0;
                      } else {
                        var57Lifetime3 = param16[var63Lifetime3 + var17_int];
                        if ((var57Lifetime3 & -16777216) == 0) {
                          stackIn_176_0 = 0;
                        } else {
                          stackIn_176_0 = var54Lifetime3 * (4096 - var53Lifetime3);
                        }
                        var61Lifetime3 = stackIn_176_0;
                      }
                    }
                    var59Lifetime3 = var59Lifetime3 >> 16;
                    var60Lifetime3 = var60Lifetime3 >> 16;
                    var62Lifetime3 = var62Lifetime3 >> 16;
                    var61Lifetime3 = var61Lifetime3 >> 16;
                    if (var62Lifetime3 + (var61Lifetime3 + var59Lifetime3) + var60Lifetime3 >= 128) {
                      var64Lifetime3 = var59Lifetime3 * (var55Lifetime3 & 16711935) + (var56Lifetime3 & 16711935) * var60Lifetime3;
                      var65Lifetime3 = var59Lifetime3 * (var55Lifetime3 >>> 8 & 16711935) + (16711935 & var56Lifetime3 >>> 8) * var60Lifetime3;
                      var64Lifetime3 = var64Lifetime3 + (var61Lifetime3 * (16711935 & var57Lifetime3) + (16711935 & var58Lifetime3) * var62Lifetime3);
                      var65Lifetime3 = var65Lifetime3 + (var61Lifetime3 * (16711935 & var57Lifetime3 >>> 8) + (var58Lifetime3 >>> 8 & 16711935) * var62Lifetime3);
                      var66Lifetime3 = var65Lifetime3 >>> 24;
                      var64Lifetime3 = var64Lifetime3 >> 8 & 16711935;
                      var65Lifetime3 = 65280 & var65Lifetime3;
                      if (var66Lifetime3 != 0) {
                        param6[param12] = MassPoisonSpecial.bitwiseOr(128 + (var66Lifetime3 >> 1) << 24, MissileLaunchTileReveal.bitwiseAnd(-16711936, var64Lifetime3 * var66Lifetime3) + MissileLaunchTileReveal.bitwiseAnd(var65Lifetime3 * var66Lifetime3, 16711680) >> 8);
                      }
                    }
                    var51Lifetime3 = var51Lifetime3 + var22Lifetime1;
                    var52Lifetime3 = var52Lifetime3 + var23Lifetime1;
                    param12++;
                    var46Lifetime3++;
                    continue;
                  }
                  break;
                }
                param12 = param12 - var46Lifetime3;
                param12 = param12 + param15;
                param4 = param4 + var24Lifetime1;
                var47Lifetime3++;
                param3 = param3 - var21Lifetime1;
              }
              return;
            }
            if (var21Lifetime1 < 0 &&
              var23Lifetime1 < 0) {
              for (var47Lifetime1 = var36; var47Lifetime1 != 0; var47Lifetime1++) {
                var46Lifetime1 = var34;
                var51Lifetime1 = param3 + var44;
                var52Lifetime1 = param4 + var45;
                var48Lifetime1 = var51Lifetime1 + 4096;
                if (0 > var51Lifetime1 + 4096) {
                  var48Lifetime1 = (-var48Lifetime1 + var22Lifetime1 - 1) / var22Lifetime1;
                  var52Lifetime1 = var52Lifetime1 + var48Lifetime1 * var23Lifetime1;
                  var51Lifetime1 = var51Lifetime1 + var48Lifetime1 * var22Lifetime1;
                  var46Lifetime1 = var46Lifetime1 + var48Lifetime1;
                  param12 = param12 + var48Lifetime1;
                }
                var48Lifetime1Lifetime1 = var52Lifetime1 - var50;
                if (var52Lifetime1 - var50 >= 0) {
                  var48Lifetime1Lifetime1 = (var23Lifetime1 - var48Lifetime1Lifetime1) / var23Lifetime1;
                  param12 = param12 + var48Lifetime1Lifetime1;
                  var51Lifetime1 = var51Lifetime1 + var48Lifetime1Lifetime1 * var22Lifetime1;
                  var46Lifetime1 = var46Lifetime1 + var48Lifetime1Lifetime1;
                  var52Lifetime1 = var52Lifetime1 + var48Lifetime1Lifetime1 * var23Lifetime1;
                }
                while (var46Lifetime1 != 0) {
                  if (var52Lifetime1 >= -4096) {
                    param9 = var51Lifetime1 >> 12;
                    if (var17_int > var51Lifetime1 >> 12) {
                      param7 = var52Lifetime1 >> 12;
                      var53Lifetime1 = var51Lifetime1;
                      var54Lifetime1 = var52Lifetime1;
                      var63Lifetime1 = param9 + param7 * var17_int;
                      var54Lifetime1 = var54Lifetime1 & 4095;
                      var53Lifetime1 = var53Lifetime1 & 4095;
                      if (-1 + var18 > param7) {
                        if (-1 + var17_int > param9) {
                          var58Lifetime1 = param16[1 + (var63Lifetime1 + var17_int)];
                          if (0 != (var58Lifetime1 & -16777216)) {
                            stackIn_66_0 = var53Lifetime1 * var54Lifetime1;
                          } else {
                            stackIn_66_0 = 0;
                          }
                          var62Lifetime1 = stackIn_66_0;
                        } else {
                          var58Lifetime1 = 0;
                          var62Lifetime1 = 0;
                        }
                        if (param9 >= 0) {
                          var57Lifetime1 = param16[var17_int + var63Lifetime1];
                          if ((-16777216 & var57Lifetime1) != 0) {
                            stackIn_72_0 = var54Lifetime1 * (4096 - var53Lifetime1);
                          } else {
                            stackIn_72_0 = 0;
                          }
                          var61Lifetime1 = stackIn_72_0;
                        } else {
                          var57Lifetime1 = 0;
                          var61Lifetime1 = 0;
                        }
                      } else {
                        var57Lifetime1 = 0;
                        var58Lifetime1 = 0;
                        var61Lifetime1 = 0;
                        var62Lifetime1 = 0;
                      }
                      if (param7 >= 0) {
                        if (param9 >= 0) {
                          var55Lifetime1 = param16[var63Lifetime1];
                          if ((var55Lifetime1 & -16777216) != 0) {
                            stackIn_80_0 = (-var53Lifetime1 + 4096) * (-var54Lifetime1 + 4096);
                          } else {
                            stackIn_80_0 = 0;
                          }
                          var59Lifetime1 = stackIn_80_0;
                        } else {
                          var59Lifetime1 = 0;
                          var55Lifetime1 = 0;
                        }
                        if (-1 + var17_int <= param9) {
                          var56Lifetime1 = 0;
                          var60Lifetime1 = 0;
                        } else {
                          var56Lifetime1 = param16[var63Lifetime1 + 1];
                          if (0 != (var56Lifetime1 & -16777216)) {
                            stackIn_85_0 = var53Lifetime1 * (-var54Lifetime1 + 4096);
                          } else {
                            stackIn_85_0 = 0;
                          }
                          var60Lifetime1 = stackIn_85_0;
                        }
                      } else {
                        var55Lifetime1 = 0;
                        var56Lifetime1 = 0;
                        var60Lifetime1 = 0;
                        var59Lifetime1 = 0;
                      }
                      var60Lifetime1 = var60Lifetime1 >> 16;
                      var62Lifetime1 = var62Lifetime1 >> 16;
                      var61Lifetime1 = var61Lifetime1 >> 16;
                      var59Lifetime1 = var59Lifetime1 >> 16;
                      if (var62Lifetime1 + var60Lifetime1 + var59Lifetime1 + var61Lifetime1 >= 128) {
                        var64Lifetime1 = (var55Lifetime1 & 16711935) * var59Lifetime1 + var60Lifetime1 * (16711935 & var56Lifetime1);
                        var64Lifetime1 = var64Lifetime1 + ((16711935 & var58Lifetime1) * var62Lifetime1 + (var57Lifetime1 & 16711935) * var61Lifetime1);
                        var65Lifetime1 = var60Lifetime1 * ((var56Lifetime1 & -16711936) >>> 8) + var59Lifetime1 * ((var55Lifetime1 & -16711936) >>> 8);
                        var65Lifetime1 = var65Lifetime1 + (var62Lifetime1 * (var58Lifetime1 >>> 8 & 16711935) + (var57Lifetime1 >>> 8 & 16711935) * var61Lifetime1);
                        var64Lifetime1 = 16711935 & var64Lifetime1 >> 8;
                        var66Lifetime1 = var65Lifetime1 >>> 24;
                        var65Lifetime1 = 65280 & var65Lifetime1;
                        if (var66Lifetime1 != 0) {
                          param6[param12] = MassPoisonSpecial.bitwiseOr((var66Lifetime1 >> 1) + 128 << 24, MissileLaunchTileReveal.bitwiseAnd(var64Lifetime1 * var66Lifetime1, -16711936) + MissileLaunchTileReveal.bitwiseAnd(16711680, var65Lifetime1 * var66Lifetime1) >> 8);
                        }
                      }
                      var51Lifetime1 = var51Lifetime1 + var22Lifetime1;
                      param12++;
                      var52Lifetime1 = var52Lifetime1 + var23Lifetime1;
                      var46Lifetime1++;
                      continue;
                    }
                  }
                  break;
                }
                param12 = param12 - var46Lifetime1;
                param3 = param3 - var21Lifetime1;
                param4 = param4 + var24Lifetime1;
                param12 = param12 + param15;
              }
              return;
            }
            var47Lifetime2 = var36;
            while (var47Lifetime2 != 0) {
              var51Lifetime2 = var44 + param3;
              var52Lifetime2 = param4 + var45;
              var46Lifetime2 = var34;
              var48Lifetime2 = 4096 + var51Lifetime2;
              if (0 > 4096 + var51Lifetime2) {
                var48Lifetime2 = (-var48Lifetime2 - 1 + var22Lifetime1) / var22Lifetime1;
                var52Lifetime2 = var52Lifetime2 + var48Lifetime2 * var23Lifetime1;
                var46Lifetime2 = var46Lifetime2 + var48Lifetime2;
                var51Lifetime2 = var51Lifetime2 + var22Lifetime1 * var48Lifetime2;
                param12 = param12 + var48Lifetime2;
              }
              boolean decompiledFrameRemainder0 = true;
              var48Lifetime2Lifetime1 = 4096 + var52Lifetime2;
              if (4096 + var52Lifetime2 < 0) {
                if (0 == var23Lifetime1) {
                  param12 = param12 - var46Lifetime2;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  var48Lifetime2Lifetime1 = (-var48Lifetime2Lifetime1 + (-1 + var23Lifetime1)) / var23Lifetime1;
                  param12 = param12 + var48Lifetime2Lifetime1;
                  var46Lifetime2 = var46Lifetime2 + var48Lifetime2Lifetime1;
                  var52Lifetime2 = var52Lifetime2 + var48Lifetime2Lifetime1 * var23Lifetime1;
                  var51Lifetime2 = var51Lifetime2 + var48Lifetime2Lifetime1 * var22Lifetime1;
                }
              }
              if (decompiledFrameRemainder0) {
                while (0 != var46Lifetime2) {
                  param9 = var51Lifetime2 >> 12;
                  if (var17_int > (var51Lifetime2 >> 12)) {
                    param7 = var52Lifetime2 >> 12;
                    if (var18 > var52Lifetime2 >> 12) {
                      var54Lifetime2 = var52Lifetime2;
                      var53Lifetime2 = var51Lifetime2;
                      var63Lifetime2 = param9 + param7 * var17_int;
                      var53Lifetime2 = var53Lifetime2 & 4095;
                      var54Lifetime2 = var54Lifetime2 & 4095;
                      if (param7 < 0) {
                        var60Lifetime2 = 0;
                        var59Lifetime2 = 0;
                        var56Lifetime2 = 0;
                        var55Lifetime2 = 0;
                      } else {
                        if (param9 < 0) {
                          var55Lifetime2 = 0;
                          var59Lifetime2 = 0;
                        } else {
                          var55Lifetime2 = param16[var63Lifetime2];
                          if ((var55Lifetime2 & -16777216) != 0) {
                            stackIn_111_0 = (-var54Lifetime2 + 4096) * (4096 - var53Lifetime2);
                          } else {
                            stackIn_111_0 = 0;
                          }
                          var59Lifetime2 = stackIn_111_0;
                        }
                        if (-1 + var17_int <= param9) {
                          var60Lifetime2 = 0;
                          var56Lifetime2 = 0;
                        } else {
                          var56Lifetime2 = param16[var63Lifetime2 + 1];
                          if ((-16777216 & var56Lifetime2) != 0) {
                            stackIn_117_0 = (4096 - var54Lifetime2) * var53Lifetime2;
                          } else {
                            stackIn_117_0 = 0;
                          }
                          var60Lifetime2 = stackIn_117_0;
                        }
                      }
                      if (param7 >= var18 - 1) {
                        var58Lifetime2 = 0;
                        var61Lifetime2 = 0;
                        var57Lifetime2 = 0;
                        var62Lifetime2 = 0;
                      } else {
                        if (param9 >= -1 + var17_int) {
                          var58Lifetime2 = 0;
                          var62Lifetime2 = 0;
                        } else {
                          var58Lifetime2 = param16[var63Lifetime2 + (var17_int + 1)];
                          if (0 == (-16777216 & var58Lifetime2)) {
                            stackIn_125_0 = 0;
                          } else {
                            stackIn_125_0 = var54Lifetime2 * var53Lifetime2;
                          }
                          var62Lifetime2 = stackIn_125_0;
                        }
                        if (0 <= param9) {
                          var57Lifetime2 = param16[var17_int + var63Lifetime2];
                          if ((-16777216 & var57Lifetime2) == 0) {
                            stackIn_132_0 = 0;
                          } else {
                            stackIn_132_0 = (-var53Lifetime2 + 4096) * var54Lifetime2;
                          }
                          var61Lifetime2 = stackIn_132_0;
                        } else {
                          var61Lifetime2 = 0;
                          var57Lifetime2 = 0;
                        }
                      }
                      var59Lifetime2 = var59Lifetime2 >> 16;
                      var62Lifetime2 = var62Lifetime2 >> 16;
                      var60Lifetime2 = var60Lifetime2 >> 16;
                      var61Lifetime2 = var61Lifetime2 >> 16;
                      if (var60Lifetime2 + var59Lifetime2 - (-var61Lifetime2 - var62Lifetime2) >= 128) {
                        var64Lifetime2 = (var56Lifetime2 & 16711935) * var60Lifetime2 + var59Lifetime2 * (16711935 & var55Lifetime2);
                        var65Lifetime2 = (16711935 & var55Lifetime2 >>> 8) * var59Lifetime2 + var60Lifetime2 * ((-16711936 & var56Lifetime2) >>> 8);
                        var64Lifetime2 = var64Lifetime2 + (var61Lifetime2 * (var57Lifetime2 & 16711935) + (16711935 & var58Lifetime2) * var62Lifetime2);
                        var65Lifetime2 = var65Lifetime2 + (var62Lifetime2 * ((-16711936 & var58Lifetime2) >>> 8) + (16711935 & var57Lifetime2 >>> 8) * var61Lifetime2);
                        var64Lifetime2 = 16711935 & var64Lifetime2 >> 8;
                        var66Lifetime2 = var65Lifetime2 >>> 24;
                        var65Lifetime2 = var65Lifetime2 & 65280;
                        if (var66Lifetime2 != 0) {
                          param6[param12] = MassPoisonSpecial.bitwiseOr(MissileLaunchTileReveal.bitwiseAnd(var66Lifetime2 * var64Lifetime2, -16711936) + MissileLaunchTileReveal.bitwiseAnd(var66Lifetime2 * var65Lifetime2, 16711680) >> 8, (var66Lifetime2 >> 1) + 128 << 24);
                        }
                      }
                      var46Lifetime2++;
                      param12++;
                      var52Lifetime2 = var52Lifetime2 + var23Lifetime1;
                      var51Lifetime2 = var51Lifetime2 + var22Lifetime1;
                      continue;
                    }
                  }
                  break;
                }
                param12 = param12 - var46Lifetime2;
              }
              var47Lifetime2++;
              param12 = param12 + param15;
              param3 = param3 - var21Lifetime1;
              param4 = param4 + var24Lifetime1;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var17 = decompiledCaughtException;
          stackIn_233_0 = var17;
          stackIn_233_1 = new StringBuilder().append("fi.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_234_2 = "null";
          } else {
            stackIn_234_2 = "{...}";
          }
          stackIn_236_1 = ((StringBuilder) (Object) stackIn_233_1).append(stackIn_234_2).append(',');
          if (param6 == null) {
            stackIn_237_2 = "null";
          } else {
            stackIn_237_2 = "{...}";
          }
          stackIn_239_1 = ((StringBuilder) (Object) stackIn_236_1).append(stackIn_237_2).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',').append(param12).append(',').append(param13).append(',').append(param14).append(',').append(param15).append(',');
          if (param16 == null) {
            stackIn_240_2 = "null";
          } else {
            stackIn_240_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_233_0), ((StringBuilder) (Object) stackIn_239_1).append(stackIn_240_2).append(')').toString());
        }
    }

    final static String getCookieValue(String param0, int param1, java.applet.Applet param2) {
        try {
          int var5 = 0;
          String var3 = null;
          String[] var4 = null;
          int var6 = 0;
          int var7 = 0;
          String stackIn_8_0 = null;
          Object stackIn_13_0 = null;
          RuntimeException stackIn_16_0 = null;
          StringBuilder stackIn_16_1 = null;
          String stackIn_17_2 = null;
          StringBuilder stackIn_19_1 = null;
          String stackIn_20_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var3_ref = null;
          RuntimeException var3_ref2 = null;
          var7 = BachelorFridge.field_y;
          try {
            try {
              if (param1 != 61) {
                field_o = (String) null;
              }
              var3 = (String) (JavaScriptBridge.callWithoutArguments(param2, "getcookies", (byte) 64));
              var4 = RemoveDefeatedCreatureEffect.splitOnCharacter(-1, ';', var3);
              for (var5 = 0; var4.length > var5; var5++) {
                var6 = var4[var5].indexOf('=');
                if (var6 >= 0 &&
                  var4[var5].substring(0, var6).trim().equals(param0)) {
                  stackIn_8_0 = var4[var5].substring(var6 + 1).trim();
                  return stackIn_8_0;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3_ref = decompiledCaughtException;
            }
            stackIn_13_0 = null;
            return (String) (stackIn_13_0);
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var3_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_16_0 = var3_ref2;
            stackIn_16_1 = new StringBuilder().append("fi.A(");
            if (param0 == null) {
              stackIn_17_2 = "null";
            } else {
              stackIn_17_2 = "{...}";
            }
            stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_20_2 = "null";
            } else {
              stackIn_20_2 = "{...}";
            }
            throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void applyToBattle(boolean param0, BattleState param1) {
        BoardTile dupTemp$0 = null;
        try {
          if (param0) {
            field_p = (byte[]) null;
          }
          dupTemp$0 = param1.tiles[this.field_r][this.field_q];
          dupTemp$0.field_j = dupTemp$0.field_j + 1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fi.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void writePayload(PacketBuffer param0, byte param1) {
        try {
          param0.writeByte(this.field_r, 0);
          param0.writeByte(this.field_q, 0);
          int var3_int = 20 / ((37 - param1) / 38);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fi.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void applyForAnimation(BoardChangeAnimation param0, int param1) {
        BattleScreen var3 = null;
        TileParticleBurst var4 = null;
        try {
          var3 = param0.field_o;
          if (param1 >= -2) {
            field_o = (String) null;
          }
          this.applyToBattle(false, var3.field_h);
          var4 = new TileParticleBurst(var3, this.field_r, this.field_q, false);
          ((TileEffect) ((Object) var4)).attachTileEffect(0);
          var3.field_s.field_F = 0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fi.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    AdvanceTimedTileStage(int param0, int param1) {
        this.field_q = param1;
        this.field_j = 4;
        this.field_r = param0;
    }

    AdvanceTimedTileStage(PacketBuffer param0) {
        try {
          this.field_j = 4;
          this.field_r = param0.readUnsignedByte(16711935);
          this.field_q = param0.readUnsignedByte(16711935);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fi.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_o = "Creature viewer. Examine a creature and click the tooltips to continue.";
    }
}
