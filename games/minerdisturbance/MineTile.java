/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MineTile {
    private static int[] field_K;
    static double field_l;
    static MineFluidGrid field_O;
    static Sprite[][] field_j;
    static Sprite[] field_w;
    private static int field_F;
    static Sprite[] field_y;
    private static int field_f;
    private static int field_o;
    boolean field_E;
    static Sprite[] field_L;
    int field_r;
    static Sprite[][] field_z;
    private static int field_m;
    boolean field_e;
    private int field_Q;
    static Sprite[] field_c;
    boolean field_S;
    static int field_t;
    private int field_s;
    boolean field_v;
    boolean field_A;
    private static int field_M;
    static boolean field_J;
    int field_U;
    static Sprite[][] field_p;
    static Sprite[][] field_x;
    static Sprite[] field_n;
    private static int field_W;
    static Sprite[] field_C;
    static Sprite[][] field_P;
    static Sprite[] field_g;
    boolean field_b;
    static int field_H;
    static Sprite[][] field_d;
    static int[] field_N;
    static int field_u;
    boolean field_a;
    private static int field_D;
    static Sprite[] field_B;
    int field_q;
    static MineTile[][] field_I;
    static Sprite[] field_k;
    static Sprite[][] field_R;
    int field_i;
    private static int field_T;
    private static int[][] field_h;
    static Sprite[] field_G;
    boolean field_V;
    private static String field_X;

    final static boolean hasWaterAtTileOffset(int param0, int param1, int param2, int param3) {
        return field_O.hasWaterAtSubtile((param0 << 2) + param2, (param1 << 2) + param3, 2);
    }

    private final static void resetMineGenerationState() {
        field_H = 24 * field_N[AchievementPopupEntry.field_o];
        field_T = -1;
        field_F = (int)(Math.random() * 10000.0) + 100000 ^ 238298623;
    }

    final static boolean blocksWaterAndGasAtSubtile(int param0, int param1) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        var2 = param0 >> 2;
        var3 = param1 >> 2;
        if (var2 < 0) {
          return true;
        }
        if (var3 < 0) {
          return true;
        }
        if (var2 >= 32) {
          return true;
        }
        if (var3 >= field_t) {
          return true;
        }
        var4 = var2 - 16;
        if (var4 < 0) {
          var4 = -var4;
        }
        if (var3 <= var4 / 2 + 1) {
          return true;
        }
        if (!field_I[var2][var3].field_a) {
          return false;
        }
        var5 = param0 & 3;
        var6 = param1 & 3;
        if (var5 == 0 &&
          var2 > 0 &&
          !field_I[var2 - 1][var3].field_a) {
          return false;
        }
        if (var5 == 3 &&
          var2 < 31 &&
          !field_I[var2 + 1][var3].field_a) {
          return false;
        }
        if (var6 == 0 &&
          var3 > 0 &&
          !field_I[var2][var3 - 1].field_a) {
          return false;
        }
        if (var6 == 3 &&
          var3 < field_t - 1 &&
          !field_I[var2][var3 + 1].field_a) {
          return false;
        }
        return true;
    }

    final static boolean hasOilAtTileOffset(int param0, int param1, int param2, int param3) {
        return field_O.hasOilAtSubtile((param0 << 2) + param2, (param1 << 2) + param3, (byte) 61);
    }

    final static void drawRelicAndExposedCaveWalls(int param0, int param1) {
        int var9 = 0;
        int var10 = 0;
        int stackIn_42_0 = 0;
        int stackIn_50_0 = 0;
        int stackIn_58_0 = 0;
        int stackIn_66_0 = 0;
        int stackIn_74_0 = 0;
        int stackIn_75_1 = 0;
        int stackIn_77_0 = 0;
        int stackIn_78_1 = 0;
        int stackIn_89_0 = 0;
        int stackIn_90_1 = 0;
        int stackIn_92_0 = 0;
        int stackIn_93_1 = 0;
        int stackIn_104_0 = 0;
        int stackIn_105_1 = 0;
        int stackIn_107_0 = 0;
        int stackIn_108_1 = 0;
        int stackIn_119_0 = 0;
        int stackIn_120_1 = 0;
        int stackIn_122_0 = 0;
        int stackIn_123_1 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        MineTile var6;
        int var7;
        int var8;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var2Lifetime1;
        int var3Lifetime1;
        int var15Lifetime1;
        int var15Lifetime2;
        int var15Lifetime3;
        if (field_T >= 0) {
          var2 = field_o * 32 - ToggleEndGameScreenAction.field_c;
          var3 = field_f * 32 - ClientException.field_d;
          MineTile.getHiddenRelicSprite().draw(var2, var3);
        }
        if (AchievementPopupEntry.field_o == 0) {
          return;
        }
        var2Lifetime1 = ToggleEndGameScreenAction.field_c / 32;
        var3Lifetime1 = (640 + ToggleEndGameScreenAction.field_c) / 32;
        var4 = ClientException.field_d / 32 - 1;
        var5 = (640 + ClientException.field_d) / 32;
        if (var2Lifetime1 < 1) {
          var2Lifetime1 = 1;
        }
        if (var3Lifetime1 > 30) {
          var3Lifetime1 = 30;
        }
        if (var4 < 1) {
          var4 = 1;
        }
        if (var5 > field_t - 2) {
          var5 = field_t - 2;
        }
        for (var9 = var4 - 1; var9 <= var5 + 1; var9++) {
          for (var10 = var2Lifetime1 - 1; var10 <= var3Lifetime1 + 1; var10++) {
            var7 = var10 * 32 - ToggleEndGameScreenAction.field_c;
            var8 = var9 * 32 - ClientException.field_d;
            if (var7 > -64 &&
              var8 > -64 &&
              var7 < 704 &&
              var8 < 544) {
              var6 = field_I[var10][var9];
              if (!var6.field_a &&
                var6.field_V) {
                if (var10 != 0) {
                  if (!field_I[var10 - 1][var9].field_a) {
                    stackIn_42_0 = (!field_I[var10 - 1][var9].field_V) ? 1 : 0;
                  } else {
                    stackIn_42_0 = 1;
                  }
                } else {
                  stackIn_42_0 = 1;
                }
                var11 = stackIn_42_0;
                if (var10 != 31) {
                  if (!field_I[var10 + 1][var9].field_a) {
                    stackIn_50_0 = (!field_I[var10 + 1][var9].field_V) ? 1 : 0;
                  } else {
                    stackIn_50_0 = 1;
                  }
                } else {
                  stackIn_50_0 = 1;
                }
                var12 = stackIn_50_0;
                if (var9 != 0) {
                  if (!field_I[var10][var9 - 1].field_a) {
                    stackIn_58_0 = (!field_I[var10][var9 - 1].field_V) ? 1 : 0;
                  } else {
                    stackIn_58_0 = 1;
                  }
                } else {
                  stackIn_58_0 = 1;
                }
                var13 = stackIn_58_0;
                if (var9 != field_t - 1) {
                  if (!field_I[var10][var9 + 1].field_a) {
                    stackIn_66_0 = (!field_I[var10][var9 + 1].field_V) ? 1 : 0;
                  } else {
                    stackIn_66_0 = 1;
                  }
                } else {
                  stackIn_66_0 = 1;
                }
                var14 = stackIn_66_0;
                var15 = -1;
                if (var11 == 0 &&
                  var13 == 0) {
                  if (field_I[var10 - 1][var9 - 1].field_a ||
                    !field_I[var10 - 1][var9 - 1].field_V) {
                    var15 = 3;
                  }
                } else {
                  stackIn_74_0 = 3;
                  if (var11 == 0) {
                    stackIn_75_1 = 0;
                  } else {
                    stackIn_75_1 = 1;
                  }
                  stackIn_77_0 = stackIn_74_0 - stackIn_75_1;
                  if (var13 == 0) {
                    stackIn_78_1 = 0;
                  } else {
                    stackIn_78_1 = 2;
                  }
                  var15 = stackIn_77_0 - stackIn_78_1;
                }
                if (var15 >= 0) {
                  PlaceMythEditorTool.field_e[var15].draw(var7, var8);
                }
                var15Lifetime1 = -1;
                if (var12 == 0 &&
                  var13 == 0) {
                  if (field_I[var10 + 1][var9 - 1].field_a ||
                    !field_I[var10 + 1][var9 - 1].field_V) {
                    var15Lifetime1 = 7;
                  }
                } else {
                  stackIn_89_0 = 7;
                  if (var12 == 0) {
                    stackIn_90_1 = 0;
                  } else {
                    stackIn_90_1 = 1;
                  }
                  stackIn_92_0 = stackIn_89_0 - stackIn_90_1;
                  if (var13 == 0) {
                    stackIn_93_1 = 0;
                  } else {
                    stackIn_93_1 = 2;
                  }
                  var15Lifetime1 = stackIn_92_0 - stackIn_93_1;
                }
                if (var15Lifetime1 >= 0) {
                  PlaceMythEditorTool.field_e[var15Lifetime1].draw(var7 + 16, var8);
                }
                var15Lifetime2 = -1;
                if (var12 == 0 &&
                  var14 == 0) {
                  if (field_I[var10 + 1][var9 + 1].field_a ||
                    !field_I[var10 + 1][var9 + 1].field_V) {
                    var15Lifetime2 = 11;
                  }
                } else {
                  stackIn_104_0 = 11;
                  if (var12 == 0) {
                    stackIn_105_1 = 0;
                  } else {
                    stackIn_105_1 = 1;
                  }
                  stackIn_107_0 = stackIn_104_0 - stackIn_105_1;
                  if (var14 == 0) {
                    stackIn_108_1 = 0;
                  } else {
                    stackIn_108_1 = 2;
                  }
                  var15Lifetime2 = stackIn_107_0 - stackIn_108_1;
                }
                if (var15Lifetime2 >= 0) {
                  PlaceMythEditorTool.field_e[var15Lifetime2].draw(var7 + 16, var8 + 16);
                }
                var15Lifetime3 = -1;
                if (var11 == 0 &&
                  var14 == 0) {
                  if (field_I[var10 - 1][var9 + 1].field_a ||
                    !field_I[var10 - 1][var9 + 1].field_V) {
                    var15Lifetime3 = 15;
                  }
                } else {
                  stackIn_119_0 = 15;
                  if (var11 == 0) {
                    stackIn_120_1 = 0;
                  } else {
                    stackIn_120_1 = 1;
                  }
                  stackIn_122_0 = stackIn_119_0 - stackIn_120_1;
                  if (var14 == 0) {
                    stackIn_123_1 = 0;
                  } else {
                    stackIn_123_1 = 2;
                  }
                  var15Lifetime3 = stackIn_122_0 - stackIn_123_1;
                }
                if (var15Lifetime3 >= 0) {
                  PlaceMythEditorTool.field_e[var15Lifetime3].draw(var7, var8 + 16);
                }
                if (var11 != 0) {
                  SoftwareRasterizer.fillRectangle(var7 - 8, var8, 8, 32, 1642509);
                }
                if (var12 != 0) {
                  SoftwareRasterizer.fillRectangle(var7 + 32, var8, 8, 32, 1642509);
                }
                if (var13 != 0) {
                  SoftwareRasterizer.fillRectangle(var7, var8 - 11, 32, 11, 1642509);
                }
                if (var14 != 0) {
                  SoftwareRasterizer.fillRectangle(var7, var8 + 32, 32, 8, 1642509);
                }
              }
            }
          }
        }
        return;
    }

    private final static void revealNeighborsOfOpenTile(int param0, int param1, MineTile param2, MineTile param3) {
        if (param2.field_V &&
          !param2.field_a) {
          field_I[param0 - 1][param1].field_V = true;
          field_I[param0 + 1][param1].field_V = true;
          param3.field_V = true;
          field_I[param0][param1 + 1].field_V = true;
          field_I[param0 - 1][param1 - 1].field_V = true;
          field_I[param0 + 1][param1 - 1].field_V = true;
          field_I[param0 - 1][param1 + 1].field_V = true;
          field_I[param0 + 1][param1 + 1].field_V = true;
          field_I[param0 - 1][param1 - 1].field_V = true;
          field_I[param0 - 1][param1 + 1].field_V = true;
          field_I[param0 + 1][param1 - 1].field_V = true;
          field_I[param0 + 1][param1 + 1].field_V = true;
        }
    }

    private final static void spawnTileEffectInMineSection(int param0) {
        int var1 = (int)(Math.random() * 27.0) + 2;
        int var2 = (int)(Math.random() * 19.0) + param0 + 2;
        field_I[var1][var2].field_a = false;
        field_I[var1][var2].field_b = false;
        SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 95)] = new MineEntity(var1, var2, 10);
    }

    private final static void spreadTileIllumination(int param0, int param1, MineTile param2) {
        int incrementValue$0 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        if (RegistrationAgreementPane.field_M) {
          var3 = param2.field_i - 4;
          if (param2.field_a ||
            !param2.field_V) {
            var3 = var3 - 64;
          }
          if (MineTile.hasWaterAtTileOffset(param0, param1, 1, 1) &&
            param2.field_V) {
            var3 = var3 - 32;
          }
          for (var4 = param1 - 1; var4 <= param1 + 1; var4++) {
            for (var5 = param0 - 1; var5 <= param0 + 1; var5++) {
              incrementValue$0 = var3;
              var3++;
              field_I[var5][var4].field_i = incrementValue$0;
            }
          }
        } else {
          var3 = param2.field_i - 16;
          if (param2.field_a ||
            !param2.field_V) {
            var3 = var3 - 64;
          }
          if (MineTile.hasWaterAtTileOffset(param0, param1, 1, 1) &&
            param2.field_V) {
            var3 = var3 - 32;
          }
          for (var4 = param1 - 1; var4 <= param1 + 1; var4++) {
            if (var4 >= 6) {
              var6 = param0 - 1;
              var5 = var6;
              while (var6 <= param0 + 1) {
                if (field_I[var6][var4].field_i < var3) {
                  field_I[var6][var4].field_i = var3;
                }
                var6++;
              }
            }
          }
        }
    }

    private final static Sprite getHiddenRelicSprite() {
        if (field_T == 0) {
          return ProgressRecordSubmission.field_s;
        }
        if (field_T == 1) {
          return ViewportSizingController.field_k;
        }
        if (field_T == 2) {
          return SecondaryNodeDequeIterator.field_b;
        }
        if (field_T == 3) {
          return GrowableIntArray.field_i;
        }
        if (field_T != 4) {
          return null;
        }
        return DialogTransitionStage.field_a;
    }

    final static void drawMineTilesAndEffects(int param0, int param1) {
        int var16 = 0;
        int var32 = 0;
        MineTile dupTemp$0 = null;
        int stackIn_3_0 = 0;
        int stackIn_16_0 = 0;
        int stackIn_22_0 = 0;
        int var2;
        Sprite var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        Object var11;
        Object var12;
        Object var13;
        Object var14;
        MineTile var15;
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
        int var30;
        int var31;
        int var33;
        int var34;
        int var35;
        int var36;
        int var37;
        Sprite[] var38;
        Sprite[] var39;
        Sprite[] var40;
        Sprite[] var41;
        int var8Lifetime1;
        int var9Lifetime1;
        int var18Lifetime1;
        int var21Lifetime1;
        int var22Lifetime1;
        int var23Lifetime1;
        int var24Lifetime1;
        int var25Lifetime1;
        int var26Lifetime1;
        int var27Lifetime1;
        int var28Lifetime1;
        int var29Lifetime1;
        int var30Lifetime1;
        int var34Lifetime1;
        int var35Lifetime1;
        int var36Lifetime1;
        int var37Lifetime1;
        int var23Lifetime1Lifetime1;
        int var26Lifetime1Lifetime1;
        int var29Lifetime1Lifetime1;
        int var30Lifetime1Lifetime1;
        int var35Lifetime1Lifetime1;
        MineTile.drawWormLayers(param0, param1, false);
        stackIn_3_0 = (AchievementPopupEntry.field_o != 1) ? 0 : 1;
        var2 = stackIn_3_0;
        var3 = MineTile.selectAndDrawMinerSprite(param0, param1, var2 != 0);
        var4 = ToggleEndGameScreenAction.field_c / 32;
        var5 = (640 + ToggleEndGameScreenAction.field_c) / 32;
        var6 = ClientException.field_d / 32 - 1;
        var7 = (640 + ClientException.field_d) / 32;
        if (var4 < 1) {
          var4 = 1;
        }
        if (var5 > 30) {
          var5 = 30;
        }
        if (var6 < 1) {
          var6 = 1;
        }
        if (var7 > field_t - 2) {
          var7 = field_t - 2;
        }
        var8 = 512 - ToggleEndGameScreenAction.field_c;
        var9 = -ClientException.field_d;
        ArchiveLoadRequirement.field_h.draw(var8, var9);
        field_O.drawVisibleMineFluids(var5, var6, var4, var7, 17761, field_I);
        var10 = AchievementPopupEntry.field_o;
        var11 = null;
        var12 = null;
        var13 = null;
        var14 = null;
        var38 = field_d[var10];
        var39 = field_P[var10];
        var40 = field_R[var10];
        var41 = field_p[var10];
        for (var16 = var6 - 1; var16 <= var7 + 1; var16++) {
          var17 = var16 / 24 % field_h.length;
          var18 = field_h[AchievementPopupEntry.field_o][var17];
          if (var17 >= field_h.length - 1) {
            stackIn_16_0 = 0;
          } else {
            var17++;
            stackIn_16_0 = var17;
          }
          var19 = stackIn_16_0;
          var20 = field_h[AchievementPopupEntry.field_o][var19];
          var21 = var18 >> 16 & 255;
          var22 = var18 >> 8 & 255;
          var23 = var18 & 255;
          var24 = var20 >> 16 & 255;
          var25 = var20 >> 8 & 255;
          var26 = var20 & 255;
          var27 = var24 - var21;
          var28 = var25 - var22;
          var29 = var26 - var23;
          var30 = 256 * (var16 % 24) / 24;
          var27 = var27 * var30 >> 8;
          var28 = var28 * var30 >> 8;
          var29 = var29 * var30 >> 8;
          var18Lifetime1 = (var21 + var27 & 255) << 16 | (var22 + var28 & 255) << 8 | var23 + var29 & 255;
          if (!WidgetTheme.field_h) {
            stackIn_22_0 = (!PcmResampler.field_e) ? 1 : 0;
          } else {
            stackIn_22_0 = 0;
          }
          var31 = stackIn_22_0;
          for (var32 = var4 - 1; var32 <= var5 + 1; var32++) {
            var15 = field_I[var32][var16];
            var8Lifetime1 = var32 * 32 - ToggleEndGameScreenAction.field_c;
            var9Lifetime1 = var16 * 32 - ClientException.field_d;
            if (var8Lifetime1 > -64 &&
              var9Lifetime1 > -64 &&
              var8Lifetime1 < 704 &&
              var9Lifetime1 < 544) {
              var33 = var32 - 16;
              if (var33 < 0) {
                var33 = -var33;
              }
              boolean decompiledFrameRemainder0 = true;
              if (var31 != 0 && (var15.field_a ||
                !var15.field_V)) {
                var34 = 0;
                if (var16 > 0) {
                  if (!field_I[var32][var16 - 1].field_a) {
                    if (field_I[var32][var16 - 1].field_V) {
                      var34++;
                      if (var32 < 31 &&
                        !field_I[var32 + 1][var16].field_a &&
                        field_I[var32 + 1][var16].field_V) {
                        var34 += 2;
                      }
                    } else {
                      if (var32 < 31 &&
                        !field_I[var32 + 1][var16].field_a &&
                        field_I[var32 + 1][var16].field_V) {
                        var34 += 2;
                      }
                    }
                  } else {
                    if (var32 < 31 &&
                      !field_I[var32 + 1][var16].field_a &&
                      field_I[var32 + 1][var16].field_V) {
                      var34 += 2;
                    }
                  }
                } else {
                  if (var32 < 31 &&
                    !field_I[var32 + 1][var16].field_a &&
                    field_I[var32 + 1][var16].field_V) {
                    var34 += 2;
                  }
                }
                if (var32 > 0) {
                  if (!field_I[var32 - 1][var16].field_a) {
                    if (field_I[var32 - 1][var16].field_V) {
                      var34 += 4;
                      if (var16 < field_t - 1 &&
                        !field_I[var32][var16 + 1].field_a &&
                        field_I[var32][var16 + 1].field_V) {
                        var34 += 8;
                      }
                    } else {
                      if (var16 < field_t - 1 &&
                        !field_I[var32][var16 + 1].field_a &&
                        field_I[var32][var16 + 1].field_V) {
                        var34 += 8;
                      }
                    }
                  } else {
                    if (var16 < field_t - 1 &&
                      !field_I[var32][var16 + 1].field_a &&
                      field_I[var32][var16 + 1].field_V) {
                      var34 += 8;
                    }
                  }
                } else {
                  if (var16 < field_t - 1 &&
                    !field_I[var32][var16 + 1].field_a &&
                    field_I[var32][var16 + 1].field_V) {
                    var34 += 8;
                  }
                }
                var35 = var18Lifetime1;
                if (var15.field_q > 0) {
                  if (var15.field_q >= 256) {
                    if (var15.field_q < 512) {
                      var22Lifetime1 = 0;
                      var25Lifetime1 = 255;
                      var28Lifetime1 = var25Lifetime1 - var22Lifetime1;
                      var30Lifetime1 = 256 * (var15.field_q - 256) >> 8;
                      var28Lifetime1 = var28Lifetime1 * var30Lifetime1 >> 8;
                      var35 = 16711680 | (var22Lifetime1 + var28Lifetime1 & 255) << 8 | 0;
                    }
                  } else {
                    var21Lifetime1 = var18Lifetime1 >> 16 & 255;
                    var22Lifetime1 = var18Lifetime1 >> 8 & 255;
                    var23Lifetime1 = var18Lifetime1 & 255;
                    var24Lifetime1 = 255;
                    var25Lifetime1 = 0;
                    var26Lifetime1 = 0;
                    var27Lifetime1 = var24Lifetime1 - var21Lifetime1;
                    var28Lifetime1 = var22Lifetime1;
                    var29Lifetime1 = var23Lifetime1;
                    var30Lifetime1 = 256 * var15.field_q >> 8;
                    if (var30Lifetime1 > 256) {
                      var30Lifetime1 = 256;
                    }
                    var27Lifetime1 = var27Lifetime1 * var30Lifetime1 >> 8;
                    var28Lifetime1 = var28Lifetime1 * var30Lifetime1 >> 8;
                    var29Lifetime1 = var29Lifetime1 * var30Lifetime1 >> 8;
                    var35 = (var21Lifetime1 + var27Lifetime1 & 255) << 16 | (var22Lifetime1 - var28Lifetime1 & 255) << 8 | var23Lifetime1 - var29Lifetime1 & 255;
                  }
                  if (var15.field_q >= 512 &&
                    var15.field_q < 768) {
                    var23Lifetime1Lifetime1 = 0;
                    var26Lifetime1Lifetime1 = var15.field_q - 512 & 255;
                    var29Lifetime1Lifetime1 = var26Lifetime1Lifetime1 - var23Lifetime1Lifetime1;
                    var30Lifetime1Lifetime1 = 256 * (var15.field_q - 512) >> 8;
                    var29Lifetime1Lifetime1 = var29Lifetime1Lifetime1 * var30Lifetime1Lifetime1 >> 8;
                    var35 = 16776960 | var23Lifetime1Lifetime1 + var29Lifetime1Lifetime1 & 255;
                  }
                  if (var15.field_q >= 768) {
                    var35 = 16777215;
                  }
                }
                if (var16 <= (var33 + 1) / 2) {
                  field_I[var32][var16].field_i = 256;
                  dupTemp$0 = field_I[var32][var16];
                  dupTemp$0.field_q = dupTemp$0.field_q / 2;
                }
                if (var16 > (var33 + 1) / 2 - 1) {
                  if (!var15.field_E &&
                    var2 != 0 &&
                    var15.field_q < 0) {
                    var36 = 255 * var15.field_q / -200;
                    if (var36 > 255) {
                      var36 = 255;
                    }
                    var37 = var35 & 255;
                    if (var37 < var36) {
                      var35 = var35 & 16776960;
                      var35 = var35 | var36;
                    }
                  }
                  if (var15.field_V && (var15.field_E ||
                    var15.field_v)) {
                    if (!var15.field_E) {
                      if (!var15.field_S) {
                        field_L[var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                      } else {
                        if (var15.field_r < 500) {
                          field_c[var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                        } else {
                          if (var15.field_r < 750) {
                            field_C[var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                          } else {
                            field_g[var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                            if ((!(var15.field_r <= 950)) &&
                              ((var15.field_r % 2 == 0)) &&
                              (!(field_I[var32][var16 + 1].field_a))) {
                              field_g[var34].drawGrayModulated(var8Lifetime1 + param0 + 1, var9Lifetime1 + param1 + 1, var35);
                            }
                          }
                        }
                      }
                    } else {
                      if (!var15.field_S) {
                        field_k[var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                      } else {
                        if (var15.field_r < 500) {
                          field_y[var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                        } else {
                          if (var15.field_r < 750) {
                            field_n[var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                          } else {
                            field_G[var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                            if ((!(var15.field_r <= 950)) &&
                              ((var15.field_r % 2 == 0)) &&
                              (!(field_I[var32][var16 + 1].field_a))) {
                              field_G[var34].drawGrayModulated(var8Lifetime1 + param0 + 1, var9Lifetime1 + param1 + 1, var35);
                            }
                          }
                        }
                      }
                    }
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    if (var15.field_S) {
                      if (var15.field_r >= 500) {
                        if (var15.field_r >= 750) {
                          var41[var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                          if (var15.field_r > 950 &&
                            var15.field_r % 2 == 0 &&
                            !field_I[var32][var16 + 1].field_a) {
                            var41[var34].drawGrayModulated(var8Lifetime1 + param0 + 1, var9Lifetime1 + param1 + 1, var35);
                          }
                        } else {
                          var40[var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                        }
                      } else {
                        var39[var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                      }
                    } else {
                      var38[var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                    }
                    if (var10 == 1) {
                      if (var32 > 0 &&
                        field_I[var32 - 1][var16].field_V && (field_I[var32 - 1][var16].field_v ||
                        field_I[var32 - 1][var16].field_E)) {
                        field_z[0][var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                      }
                      if (var32 < 31 &&
                        field_I[var32 + 1][var16].field_V && (field_I[var32 + 1][var16].field_v ||
                        field_I[var32 + 1][var16].field_E)) {
                        field_z[2][var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                      }
                      if (field_I[var32][var16 + 1].field_V && (field_I[var32][var16 + 1].field_v ||
                        field_I[var32][var16 + 1].field_E)) {
                        field_z[3][var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                      }
                      if (var16 > 1 &&
                        field_I[var32][var16 - 1].field_V && (field_I[var32][var16 - 1].field_v ||
                        field_I[var32][var16 - 1].field_E ||
                        !field_I[var32][var16 - 1].field_a)) {
                        field_z[1][var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                      }
                    }
                  }
                } else {
                  var34 = 0;
                  var34 = var32 % 2 + var16 * 2;
                  if (var16 > 4) {
                    var34 = var32 % 2 + 8;
                  }
                  var36 = var32 - 16;
                  if (var36 * var36 > 1) {
                    field_j[AchievementPopupEntry.field_o][var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                  }
                  var34 = 0;
                  if (var16 == (var33 + 1) / 2 - 1) {
                    var34 = var32 % 2 + 1;
                    if (var32 <= 16) {
                      field_x[AchievementPopupEntry.field_o][var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                      if (var34 == 2) {
                        field_x[AchievementPopupEntry.field_o][0].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1 - 32, var35);
                      }
                    } else {
                      var34 += 3;
                      field_x[AchievementPopupEntry.field_o][var34].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1, var35);
                      if (var34 == 5) {
                        field_x[AchievementPopupEntry.field_o][3].drawGrayModulated(var8Lifetime1 + param0, var9Lifetime1 + param1 - 32, var35);
                      }
                    }
                  }
                }
              }
              if (var31 != 0 &&
                var15.field_b) {
                if (var15.field_U != -1) {
                  var34Lifetime1 = var15.field_U;
                  field_w[var34Lifetime1 + var15.field_Q * 6].draw(var8Lifetime1 + param0, var9Lifetime1 + param1);
                }
                if (!var15.field_a) {
                  var34Lifetime1 = 3;
                } else {
                  var34Lifetime1 = (var32 + var16) % 3;
                }
                field_B[var34Lifetime1].draw(var8Lifetime1 + param0, var9Lifetime1 + param1);
              } else {
                if (var31 != 0 &&
                  var2 != 0 &&
                  var15.field_V &&
                  !var15.field_a &&
                  var15.field_V &&
                  !var15.field_a &&
                  var15.field_A) {
                  var34Lifetime1 = 0;
                  for (var35Lifetime1 = 3; var35Lifetime1 >= 0; var35Lifetime1--) {
                    if (MineTile.hasWaterAtTileOffset(var32, var16, 1, var35Lifetime1)) {
                      var34Lifetime1++;
                      continue;
                    }
                    break;
                  }
                  var34Lifetime1 = var34Lifetime1 * 8;
                  SoftwareRasterizer.setClip(var8Lifetime1 + param0, var9Lifetime1 + param1 + 32 - var34Lifetime1, var8Lifetime1 + param0 + 32, var9Lifetime1 + param1 + 32);
                  for (var35Lifetime1Lifetime1 = 0; var35Lifetime1Lifetime1 < 3; var35Lifetime1Lifetime1++) {
                    var36Lifetime1 = var8Lifetime1 + param0 + 1 + BufferedSocket.nextGameRandomInt((byte) -73, 30);
                    var37Lifetime1 = var9Lifetime1 + param1 + 1 + BufferedSocket.nextGameRandomInt((byte) -73, 30);
                    if (var35Lifetime1Lifetime1 == 0) {
                      SoftwareRasterizer.drawHorizontalLine(var36Lifetime1 - 1, var37Lifetime1, 3, 16777215);
                      SoftwareRasterizer.drawVerticalLine(var36Lifetime1, var37Lifetime1 - 1, 3, 16777215);
                    } else {
                      SoftwareRasterizer.drawLine(var36Lifetime1 - 1, var37Lifetime1 - 1, var36Lifetime1 + 1, var37Lifetime1 + 1, 16777215);
                      SoftwareRasterizer.drawLine(var36Lifetime1 + 1, var37Lifetime1 - 1, var36Lifetime1 - 1, var37Lifetime1 + 1, 16777215);
                    }
                  }
                  SoftwareRasterizer.resetClip();
                }
              }
            }
          }
        }
        MineTile.drawWormLayers(param0, param1, true);
        HighscoreAndContactSupport.field_d.drawDebrisParticles((byte) -19);
        MineTile.drawTileLighting(param0, param1);
        MineTile.drawMinerLightingAndForeground(param0, param1, var3);
    }

    private final static boolean hasRecentFluidAtTileOffset(int param0, int param1, int param2, int param3) {
        return field_O.hasRecentFluidAtSubtile((param1 << 2) + param3, (param0 << 2) + param2, (byte) -122);
    }

    private final static void updateFallingRockTile(int param0, int param1, MineTile param2) {
        int var4 = 0;
        if (param2.field_S &&
          param2.field_a &&
          field_I[param0][param1 + 1].field_a) {
          param2.field_r = param2.field_r - 1;
          if (param2.field_r == 999) {
            MarkerSlider.playMineSound(20, -101);
            SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 96)] = new MineEntity(param0, param1, 8);
            DelimitedTextField.field_r = DelimitedTextField.field_r + 10;
            ProgressMessageDialog.field_sb = ProgressMessageDialog.field_sb - 10;
          }
          if (param2.field_r < 0) {
            param2.field_S = false;
          }
        }
        boolean decompiledFrameRemainder1 = true;
        if (param2.field_S) {
          if (param2.field_a) {
            if (!field_I[param0][param1 + 1].field_a) {
              boolean decompiledFrameRemainder0 = true;
              if (param2.field_r >= 1000) {
                if (field_O.displaceWaterForFallingTile(param0, true, param1)) {
                  MarkerSlider.playMineSound(19, 29);
                }
                param2.field_a = false;
                param2.field_S = false;
                field_I[param0][param1 + 1].field_a = true;
                field_I[param0][param1 + 1].field_S = true;
                field_I[param0][param1 + 1].field_q = param2.field_q;
                field_I[param0][param1 + 1].field_E = param2.field_E;
                field_I[param0][param1 + 1].field_v = param2.field_v;
                param2.field_E = false;
                param2.field_v = false;
                field_I[param0][param1 + 1].field_U = param2.field_U;
                param2.field_U = -1;
                field_I[param0][param1 + 1].field_r = 1000;
                for (var4 = 0; var4 < 1000; var4++) {
                  if (SocketArchiveNetworkClient.field_p[var4] != null &&
                    SocketArchiveNetworkClient.field_p[var4].field_n == param0 &&
                    SocketArchiveNetworkClient.field_p[var4].field_p == param1 &&
                    SocketArchiveNetworkClient.field_p[var4].field_h != 16 &&
                    SocketArchiveNetworkClient.field_p[var4].field_h != 8) {
                    SocketArchiveNetworkClient.field_p[var4].field_p = param1 + 1;
                  }
                }
                if (param0 != NanoFrameTimer.field_k) {
                  if ((!(!param2.field_b)) &&
                    (!(field_I[param0][param1 + 1].field_a)) &&
                    (!(param2.field_a))) {
                    param2.field_b = false;
                    field_I[param0][param1 + 1].field_b = true;
                  }
                  decompiledFrameRemainder1 = false;
                }
                else {
                  if (param1 == SavedDataWriteRequest.field_t) {
                    SavedDataWriteRequest.field_t = SavedDataWriteRequest.field_t + 1;
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    if ((!(!param2.field_b)) &&
                      (!(field_I[param0][param1 + 1].field_a)) &&
                      (!(param2.field_a))) {
                      param2.field_b = false;
                      field_I[param0][param1 + 1].field_b = true;
                    }
                    decompiledFrameRemainder1 = false;
                  }
                }
              }
              if ((decompiledFrameRemainder1) &&
                (decompiledFrameRemainder0)) {
                param2.field_r = param2.field_r + 1;
              }
              if ((decompiledFrameRemainder1) && (param2.field_b &&
                !field_I[param0][param1 + 1].field_a &&
                !param2.field_a)) {
                param2.field_b = false;
                field_I[param0][param1 + 1].field_b = true;
              }
            } else {
              if (param2.field_b &&
                !field_I[param0][param1 + 1].field_a &&
                !param2.field_a) {
                param2.field_b = false;
                field_I[param0][param1 + 1].field_b = true;
              }
            }
          } else {
            if (param2.field_b &&
              !field_I[param0][param1 + 1].field_a &&
              !param2.field_a) {
              param2.field_b = false;
              field_I[param0][param1 + 1].field_b = true;
            }
          }
        } else {
          if (param2.field_b &&
            !field_I[param0][param1 + 1].field_a &&
            !param2.field_a) {
            param2.field_b = false;
            field_I[param0][param1 + 1].field_b = true;
          }
        }

    }

    final static boolean blocksOilAtSubtile(int param0, int param1) {
        int var2 = param0 >> 2;
        int var3 = param1 >> 2;
        if (var2 < 0) {
          return true;
        }
        if (var3 < 0) {
          return true;
        }
        if (var2 >= 32) {
          return true;
        }
        if (var3 >= field_t) {
          return true;
        }
        int var4 = var2 - 16;
        if (var4 < 0) {
          var4 = -var4;
        }
        if (var3 <= var4 / 2 + 1) {
          return true;
        }
        if (!field_I[var2][var3].field_a) {
          return false;
        }
        int var5 = param0 & 3;
        if (var5 == 0 &&
          var2 > 0 &&
          !field_I[var2 - 1][var3].field_a) {
          return false;
        }
        if (var5 == 3 &&
          var2 < 31 &&
          !field_I[var2 + 1][var3].field_a) {
          return false;
        }
        return true;
    }

    private final static void shadePixelsWithBilinearLight(int[] param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13, int param14) {
        int var19 = 0;
        int var17 = 0;
        int var18 = 0;
        int var15 = 0;
        int var16 = 0;
        int var20 = 0;
        int incrementValue$0 = 0;
        for (var19 = 0; var19 < param12; var19++) {
          var17 = param5 * param6 + param4 * param8 >> 8;
          var18 = param5 * param7 + param4 * param9 >> 8;
          var15 = param13 * var18;
          var16 = param14 * var17;
          var17 = var17 * 8;
          var18 = var18 * 8;
          for (var20 = 0; var20 < param11; var20++) {
            param2 = var16 + var15 >> 8;
            param1 = param0[param10];
            incrementValue$0 = param10;
            param10++;
            param0[incrementValue$0] = ((param1 & 16711935) * param2 & -16711936 | (param1 & 65280) * param2 & 16711680) >> 8;
            var15 = var15 + var18;
            var16 = var16 - var17;
          }
          param4 += 8;
          param5 -= 8;
          param10 = param10 + param3;
        }
    }

    private final static void drawWormLayers(int param0, int param1, boolean param2) {
        int incrementValue$1 = 0;
        int incrementValue$0 = 0;
        int var10 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var4Lifetime1;
        int var4Lifetime2;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        if (ValidationStatusIcon.field_J != null &&
          field_J) {
          var3 = field_D + param1 - ClientException.field_d;
          var4 = 0;
          var5 = (int)(Math.sin(field_l) * 80.0);
          var6 = PlaceWalrusEditorTool.field_c[0].field_x * 80 / 100;
          var7 = PlaceWalrusEditorTool.field_c[0].field_A * 80 / 100;
          var8 = PlaceWalrusEditorTool.field_c[0].field_A - var7 >> 1;
          if (!param2) {
            for (var9 = var5 - var6; var9 < 640; var9 = var9 + PlaceWalrusEditorTool.field_c[0].field_x) {
              incrementValue$1 = var4;
              var4++;
              WidgetAppearance.field_a[field_K[incrementValue$1 % field_K.length]].drawScaled(var9, var3 + var8 * 2, (int)((double)var6 * 0.8), (int)((double)var7 * 0.8));
            }
            return;
          }
          var4Lifetime1 = 0;
          for (var9Lifetime1 = -var5 - var6; var9Lifetime1 < 640; var9Lifetime1 = var9Lifetime1 + var6) {
            incrementValue$0 = var4Lifetime1;
            var4Lifetime1++;
            PlaceWalrusEditorTool.field_c[field_K[incrementValue$0 % field_K.length]].drawScaled(var9Lifetime1, var3 + var8, var6, var7);
          }
          var3 = var3 + (60 + (int)(Math.sin(field_l) * 2.0));
          for (var9Lifetime2 = -var5 - ValidationStatusIcon.field_J.field_x; var9Lifetime2 < 640; var9Lifetime2 = var9Lifetime2 + ValidationStatusIcon.field_J.field_x) {
            ValidationStatusIcon.field_J.draw(var9Lifetime2, var3);
          }
          var3 += 30;
          var4Lifetime2 = 0;
          while (true) {
            var9Lifetime3 = var3 + (int)(Math.cos(field_l * 1.3) * 4.0 * (double)var4Lifetime2 + Math.cos(field_l * 0.3 + (double)var4Lifetime2 * 1.3));
            if (var9Lifetime3 >= 480) {
              break;
            }
            for (var10 = -(int)(field_l * 10.0 + (double)(var4Lifetime2 * 5)) - CachedArchiveSource.field_t.field_x - var4Lifetime2 * 200; var10 < 640; var10 = var10 + CachedArchiveSource.field_t.field_x) {
              CachedArchiveSource.field_t.draw(var10, var9Lifetime3);
            }
            var3 += 70;
            var4Lifetime2++;
          }
        }
    }

    private final static Sprite selectAndDrawMinerSprite(int param0, int param1, boolean param2) {
        int stackIn_6_0 = 0;
        int stackIn_9_0 = 0;
        int stackIn_16_0 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        Object var7;
        int var8;
        int var9;
        int var10;
        int var11;
        Object var12;
        Sprite var12_ref;
        Sprite var13;
        var3 = NanoFrameTimer.field_k * 32 - ToggleEndGameScreenAction.field_c + PlaceSnowEditorTool.field_d / 10;
        var4 = SavedDataWriteRequest.field_t * 32 - ClientException.field_d + IsaacRandom.field_i / 10;
        var5 = NanoFrameTimer.isMinerInJetpackState(-2302) ? 1 : 0;
        if (var5 == 0) {
          stackIn_6_0 = (PlaceGoldOreEditorTool.field_c >= 0) ? 1 : 0;
        } else {
          stackIn_6_0 = 0;
        }
        var6 = stackIn_6_0;
        var7 = null;
        stackIn_9_0 = (ProgressRecordSubmission.isOutsideMineRun(-31391)) ? 0 : 1;
        var8 = stackIn_9_0;
        if (var8 != 0) {
          if (param2) {
            stackIn_16_0 = (field_I[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_A) ? 1 : 0;
          } else {
            stackIn_16_0 = 0;
          }
          var9 = stackIn_16_0;
          var10 = LoginAndMineState.shouldUseBurningJetpackSprites(13) ? 1 : 0;
          if (var6 == 0) {
            if (var5 == 0) {
              var7 = MineHintAndSpriteState.field_a[-PlaceGoldOreEditorTool.field_c];
            } else {
              if (var10 == 0) {
                if (!(PlaceGoldOreEditorTool.field_c >= 0) ||
                  !(PlaceGoldOreEditorTool.field_c < ProgressMessageDialog.field_tb.length)) {
                  PlaceGoldOreEditorTool.field_c = 0;
                }
                var7 = ProgressMessageDialog.field_tb[PlaceGoldOreEditorTool.field_c];
              } else {
                if (!(PlaceGoldOreEditorTool.field_c >= 0) ||
                  !(PlaceGoldOreEditorTool.field_c < EncodedNameLoginCredentials.field_f.length)) {
                  PlaceGoldOreEditorTool.field_c = 0;
                }
                var7 = EncodedNameLoginCredentials.field_f[PlaceGoldOreEditorTool.field_c];
              }
            }
          } else {
            if (ArchiveNetworkClient.field_h == 5) {
              var7 = NetworkGameClient.field_w[PlaceGoldOreEditorTool.field_c];
              var12 = var7;
              var7 = var12;
            } else {
              var7 = MineScoreAndPlayerAssets.field_a[PlaceGoldOreEditorTool.field_c];
            }
          }
          if (MidiPcmStream.field_K != 1) {
            if (var5 != 0 &&
              var10 != 0) {
              ((Sprite) (var7)).drawTransformedSpriteAt(-113, var3 + param0 / 2 - 4 + 20, 4096, 7281, var4 + param1 / 2 - 4 + 20);
            } else {
              ((Sprite) (var7)).drawHorizontalFlip(var3 + param0 / 2 - 4, var4 + param1 / 2 - 4);
            }
            if (var9 != 0) {
              var13 = ((Sprite) (var7)).copyMirroredHorizontally();
              var7 = var13;
              var13.adjustColourChannels(40, 40, 80);
              var13.draw(var3 + param0 / 2 - 4, var4 + param1 / 2 - 4);
              if (MineAchievementMenu.field_b % 20 < 10) {
                var13.drawTransparentWithIntensity(var3 + param0 / 2 - 4, var4 + param1 / 2 - 4, 160);
              }
            }
            if (MineEditorShortcut.field_s > 0) {
              if (var6 == 0) {
                if (var5 == 0) {
                  CsvAndClientPacketSupport.field_c[-PlaceGoldOreEditorTool.field_c].drawHorizontalFlip(var3 + param0 / 2 - 4, var4 + param1 / 2 - 4);
                }
              } else {
                if (ArchiveNetworkClient.field_h == 5) {
                  FullscreenFrameDisposer.field_c[PlaceGoldOreEditorTool.field_c].drawHorizontalFlip(var3 + param0 / 2 - 4, var4 + param1 / 2 - 4);
                } else {
                  AppletStartupSupport.field_b[PlaceGoldOreEditorTool.field_c].drawHorizontalFlip(var3 + param0 / 2 - 4, var4 + param1 / 2 - 4);
                }
              }
            }
          } else {
            if (var5 != 0 &&
              var10 != 0) {
              ((Sprite) (var7)).drawTransformedSpriteAt(-127, var3 + param0 / 2 - 4 + 20, 4096, 23665, var4 + param1 / 2 - 4 + 20);
            } else {
              ((Sprite) (var7)).draw(var3 + param0 / 2 - 4, var4 + param1 / 2 - 4);
            }
            if (var9 != 0) {
              var12_ref = ((Sprite) (var7)).copy();
              var7 = var12_ref;
              var12_ref.adjustColourChannels(40, 40, 80);
              var12_ref.draw(var3 + param0 / 2 - 4, var4 + param1 / 2 - 4);
              if (MineAchievementMenu.field_b % 20 < 10) {
                var12_ref.drawTransparentWithIntensity(var3 + param0 / 2 - 4, var4 + param1 / 2 - 4, 160);
              }
            }
            if (MineEditorShortcut.field_s > 0) {
              if (var6 == 0) {
                if (var5 == 0) {
                  CsvAndClientPacketSupport.field_c[-PlaceGoldOreEditorTool.field_c].draw(var3 + param0 / 2 - 4, var4 + param1 / 2 - 4);
                }
              } else {
                if (ArchiveNetworkClient.field_h == 5) {
                  FullscreenFrameDisposer.field_c[PlaceGoldOreEditorTool.field_c].draw(var3 + param0 / 2 - 4, var4 + param1 / 2 - 4);
                } else {
                  AppletStartupSupport.field_b[PlaceGoldOreEditorTool.field_c].draw(var3 + param0 / 2 - 4, var4 + param1 / 2 - 4);
                }
              }
            }
          }
          if (MineEditorShortcut.field_s > 0 &&
            (field_m & 127) < 30) {
            var11 = (field_m & 127) / 5 % 6;
            AccountTextInput.field_a[var11].draw(var3 + param0 / 2 - 4, var4 + param1 / 2 - 4);
          }
          if (var5 == 0 &&
            var10 != 0) {
            SoftwareRasterizer.fillCircleAlpha(var3 + BufferedSocket.nextGameRandomInt((byte) -73, 32), var4 + BufferedSocket.nextGameRandomInt((byte) -73, 32) - BufferedSocket.nextGameRandomInt((byte) -73, 4), 8, 16711680, 110);
            SoftwareRasterizer.addRadialGlow(var3 + BufferedSocket.nextGameRandomInt((byte) -73, 32) << 4, var4 + BufferedSocket.nextGameRandomInt((byte) -73, 32) - BufferedSocket.nextGameRandomInt((byte) -73, 4) << 4, 64, 6, PlaceIronOreEditorTool.field_c);
            SoftwareRasterizer.addRadialGlow(var3 + BufferedSocket.nextGameRandomInt((byte) -73, 32) << 4, var4 + BufferedSocket.nextGameRandomInt((byte) -73, 32) - BufferedSocket.nextGameRandomInt((byte) -73, 4) << 4, 64, 6, PlaceIronOreEditorTool.field_c);
            SoftwareRasterizer.addRadialGlow(var3 + BufferedSocket.nextGameRandomInt((byte) -73, 32) << 4, var4 + BufferedSocket.nextGameRandomInt((byte) -73, 32) - BufferedSocket.nextGameRandomInt((byte) -73, 4) << 4, 80, 4, PlaceIronOreEditorTool.field_c);
            SoftwareRasterizer.addRadialGlow(var3 + BufferedSocket.nextGameRandomInt((byte) -73, 32) << 4, var4 + BufferedSocket.nextGameRandomInt((byte) -73, 32) - BufferedSocket.nextGameRandomInt((byte) -73, 4) << 4, 80, 4, PlaceIronOreEditorTool.field_c);
          }
        }
        return (Sprite) (var7);
    }

    private final static void drawTileLighting(int param0, int param1) {
        int var10 = 0;
        int var11 = 0;
        int stackIn_14_0 = 0;
        int stackIn_34_0 = 0;
        int stackIn_37_0 = 0;
        int stackIn_41_0 = 0;
        int stackIn_44_0 = 0;
        int stackIn_47_0 = 0;
        int stackIn_51_0 = 0;
        int stackIn_54_0 = 0;
        int stackIn_58_0 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        MineTile var9;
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
        int var25;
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
        int var6Lifetime1;
        int var7Lifetime1;
        int var25Lifetime1;
        var2 = ToggleEndGameScreenAction.field_c / 32;
        var3 = (640 + ToggleEndGameScreenAction.field_c) / 32;
        var4 = ClientException.field_d / 32 - 1;
        var5 = (640 + ClientException.field_d) / 32;
        if (var2 < 1) {
          var2 = 1;
        }
        if (var3 > 30) {
          var3 = 30;
        }
        if (var4 < 1) {
          var4 = 1;
        }
        if (var5 > field_t - 2) {
          var5 = field_t - 2;
        }
        var6 = NanoFrameTimer.field_k * 32 - ToggleEndGameScreenAction.field_c + PlaceSnowEditorTool.field_d / 10;
        var7 = SavedDataWriteRequest.field_t * 32 - ClientException.field_d + IsaacRandom.field_i / 10;
        if (!PcmResampler.field_e) {
          stackIn_14_0 = (!WidgetTheme.field_h) ? 1 : 0;
        } else {
          stackIn_14_0 = 0;
        }
        var8 = stackIn_14_0;
        for (var10 = var4 - 1; var10 <= var5 + 1; var10++) {
          for (var11 = var2 - 1; var11 <= var3 + 1; var11++) {
            var9 = field_I[var11][var10];
            var6Lifetime1 = var11 * 32 - ToggleEndGameScreenAction.field_c;
            var7Lifetime1 = var10 * 32 - ClientException.field_d;
            if (var6Lifetime1 > -64 &&
              var7Lifetime1 > -64 &&
              var6Lifetime1 < 704 &&
              var7Lifetime1 < 544) {
              if (var11 > 0 &&
                var10 > 0) {
                stackIn_34_0 = field_I[var11 - 1][var10 - 1].field_i;
              } else {
                stackIn_34_0 = 0;
              }
              var12 = stackIn_34_0;
              if (var10 <= 0) {
                stackIn_37_0 = 0;
              } else {
                stackIn_37_0 = field_I[var11][var10 - 1].field_i;
              }
              var13 = stackIn_37_0;
              if (var10 > 0 &&
                var11 < 31) {
                stackIn_41_0 = field_I[var11 + 1][var10 - 1].field_i;
              } else {
                stackIn_41_0 = 0;
              }
              var14 = stackIn_41_0;
              if (var11 <= 0) {
                stackIn_44_0 = 0;
              } else {
                stackIn_44_0 = field_I[var11 - 1][var10].field_i;
              }
              var15 = stackIn_44_0;
              var16 = field_I[var11][var10].field_i;
              if (var11 >= 31) {
                stackIn_47_0 = 0;
              } else {
                stackIn_47_0 = field_I[var11 + 1][var10].field_i;
              }
              var17 = stackIn_47_0;
              if (var11 > 0 &&
                var10 < field_t - 1) {
                stackIn_51_0 = field_I[var11 - 1][var10 + 1].field_i;
              } else {
                stackIn_51_0 = 0;
              }
              var18 = stackIn_51_0;
              if (var10 >= field_t - 1) {
                stackIn_54_0 = 0;
              } else {
                stackIn_54_0 = field_I[var11][var10 + 1].field_i;
              }
              var19 = stackIn_54_0;
              if (var10 < field_t - 1 &&
                var11 < 31) {
                stackIn_58_0 = field_I[var11 + 1][var10 + 1].field_i;
              } else {
                stackIn_58_0 = 0;
              }
              var20 = stackIn_58_0;
              var21 = var12 + var13 + var15 + var16 >> 2;
              var22 = var13 + var14 + var16 + var17 >> 2;
              var23 = var15 + var16 + var18 + var19 >> 2;
              var24 = var16 + var17 + var19 + var20 >> 2;
              if (var21 == var22 &&
                var22 == var23 &&
                var23 == var24) {
                if (var22 != 0) {
                  SoftwareRasterizer.fillRectangleAlpha(var6Lifetime1 + param0, var7Lifetime1 + param1, 32, 32, 0, 256 - var21);
                } else {
                  SoftwareRasterizer.fillRectangle(var6Lifetime1 + param0, var7Lifetime1 + param1, 32, 32, 0);
                }
              } else {
                var25 = var6Lifetime1 + param0;
                var26 = var7Lifetime1 + param1;
                var27 = var21;
                var28 = var22;
                var29 = var23;
                var30 = var24;
                var31 = 32;
                var32 = 32;
                var33 = 0;
                var34 = 255;
                var35 = 0;
                var36 = 255;
                if (var25 < SoftwareRasterizer.field_a) {
                  var31 = var31 - (SoftwareRasterizer.field_a - var25);
                  var35 = 8 * (SoftwareRasterizer.field_a - var25);
                  var36 = 255 - var35;
                  var25 = SoftwareRasterizer.field_a;
                }
                if (var26 < SoftwareRasterizer.field_d) {
                  var32 = var32 - (SoftwareRasterizer.field_d - var26);
                  var33 = 8 * (SoftwareRasterizer.field_d - var26);
                  var34 = 255 - var33;
                  var26 = SoftwareRasterizer.field_d;
                }
                if (var25 + var31 > SoftwareRasterizer.field_k) {
                  var31 = SoftwareRasterizer.field_k - var25;
                }
                if (var26 + var32 > SoftwareRasterizer.field_e) {
                  var32 = SoftwareRasterizer.field_e - var26;
                }
                var37 = SoftwareRasterizer.field_g - var31;
                var38 = var25 + SoftwareRasterizer.field_g * var26;
                MineTile.shadePixelsWithBilinearLight(SoftwareRasterizer.field_f, 0, 0, var37, var33, var34, var27, var28, var29, var30, var38, var31, var32, var35, var36);
              }
              if (var8 != 0 &&
                var9.field_U >= 0 && (!var9.field_b ||
                MineEquipmentState.field_b[9])) {
                var25Lifetime1 = var9.field_U;
                if (!field_J ||
                  !(var7Lifetime1 >= field_D - ClientException.field_d)) {
                  if (var9.field_b) {
                    field_w[var25Lifetime1 + var9.field_Q * 6].drawWithOpacity(var6Lifetime1 + param0, var7Lifetime1 + param1, 82);
                  } else {
                    field_w[var25Lifetime1 + var9.field_Q * 6].draw(var6Lifetime1 + param0, var7Lifetime1 + param1);
                  }
                }
              }
            }
          }
        }
    }

    private final static void relocateTrappedWaterToOpenTiles(int param0, int param1) {
        int var2 = 0;
        int var3 = 0;
        MineTile var4;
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
        int var13Lifetime1;
        int var13Lifetime2;
        int var14Lifetime1;
        int var14Lifetime2;
        int var13Lifetime3;
        int var14Lifetime3;
        int var13Lifetime1Lifetime1;
        int var13Lifetime2Lifetime1;
        int var14Lifetime1Lifetime1;
        int var14Lifetime2Lifetime1;
        for (var2 = param0; var2 <= param1; var2++) {
          if (var2 < SavedDataWriteRequest.field_t + 16) {
            for (var3 = 1; var3 <= 30; var3++) {
              var4 = field_I[var3][var2];
              if (var4.field_s == -1 &&
                !var4.field_a &&
                MineTile.hasWaterAtTileOffset(var3, var2, 1, 1) && (!MineTile.hasWaterAtTileOffset(var3, var2, 1, 0) ||
                !MineTile.hasWaterAtTileOffset(var3, var2 - 1, 1, 1) ||
                !MineTile.hasWaterAtTileOffset(var3, var2 - 1, 1, 2) ||
                !MineTile.hasWaterAtTileOffset(var3, var2 - 1, 1, 3))) {
                var4.field_s = 0;
                var5 = var3;
                var6 = var3;
                var7 = var2;
                var8 = var2;
                var9 = 0;
                while (var9 < 50) {
                  var10 = var5;
                  while (var10 <= var6) {
                    var11 = var7;
                    while (var11 <= var8) {
                      if (field_I[var10][var11].field_s == var9) {
                        boolean decompiledFrameRemainder0 = true;
                        if (var10 == var5) {
                          if (var10 > 1) {
                            var5--;
                            if (var10 != var6) {
                              if (((var11 == var7)) &&
                                (!(var11 <= param0))) {
                                var7--;
                              }
                              decompiledFrameRemainder0 = false;
                            }
                            else {
                              if (var10 >= 30) {
                                if (((var11 == var7)) &&
                                  (!(var11 <= param0))) {
                                  var7--;
                                }
                                decompiledFrameRemainder0 = false;
                              }
                              else {
                                var6++;
                              }
                            }
                          } else {
                            if (var10 != var6) {
                              if (((var11 == var7)) &&
                                (!(var11 <= param0))) {
                                var7--;
                              }
                              decompiledFrameRemainder0 = false;
                            }
                            else {
                              if (var10 >= 30) {
                                if (((var11 == var7)) &&
                                  (!(var11 <= param0))) {
                                  var7--;
                                }
                                decompiledFrameRemainder0 = false;
                              }
                              else {
                                var6++;
                              }
                            }
                          }
                        } else {
                          if (var10 != var6) {
                            if (((var11 == var7)) &&
                              (!(var11 <= param0))) {
                              var7--;
                            }
                            decompiledFrameRemainder0 = false;
                          }
                          else {
                            if (var10 >= 30) {
                              if (((var11 == var7)) &&
                                (!(var11 <= param0))) {
                                var7--;
                              }
                              decompiledFrameRemainder0 = false;
                            }
                            else {
                              var6++;
                            }
                          }
                        }
                        if ((decompiledFrameRemainder0) && (var11 == var7 &&
                          var11 > param0)) {
                          var7--;
                        }
                        if (var11 == var8 &&
                          var11 < param1) {
                          var8++;
                        }
                        if (field_I[var10 - 1][var11].field_s == -1) {
                          field_I[var10 - 1][var11].field_s = var9 + 1;
                        }
                        if (field_I[var10 + 1][var11].field_s == -1) {
                          field_I[var10 + 1][var11].field_s = var9 + 1;
                        }
                        if (field_I[var10][var11 - 1].field_s == -1) {
                          field_I[var10][var11 - 1].field_s = var9 + 1;
                        }
                        if (field_I[var10][var11 + 1].field_s == -1) {
                          field_I[var10][var11 + 1].field_s = var9 + 1;
                        }
                        if (field_I[var10 - 1][var11 - 1].field_s == -1) {
                          field_I[var10 - 1][var11 - 1].field_s = var9 + 1;
                        }
                        if (field_I[var10 + 1][var11 - 1].field_s == -1) {
                          field_I[var10 + 1][var11 - 1].field_s = var9 + 1;
                        }
                        if (field_I[var10 - 1][var11 + 1].field_s == -1) {
                          field_I[var10 - 1][var11 + 1].field_s = var9 + 1;
                        }
                        if (field_I[var10 + 1][var11 + 1].field_s == -1) {
                          field_I[var10 + 1][var11 + 1].field_s = var9 + 1;
                        }
                        if (!MineTile.hasWaterAtTileOffset(var10, var11 - 1, 1, 1) &&
                          !field_I[var10][var11 - 1].field_a &&
                          var11 > var2) {
                          var12 = 0;
                          if (MineTile.hasWaterAtTileOffset(var3, var2, 1, 1) &&
                            !MineTile.hasWaterAtTileOffset(var10, var11 - 1, 1, 3)) {
                            var13 = var3;
                            var14 = var2;
                            field_O.setWaterAtSubtile((var14 << 2) + 1, false, (var13 << 2) + 1, 74);
                            var13Lifetime3 = var10;
                            var14Lifetime3 = var11 - 1;
                            field_O.setWaterAtSubtile((var14Lifetime3 << 2) + 3, true, (var13Lifetime3 << 2) + 1, 119);
                            var12 = 1;
                          }
                          if (var12 == 0 &&
                            MineTile.hasWaterAtTileOffset(var3, var2, 1, 1) &&
                            !MineTile.hasWaterAtTileOffset(var10, var11 - 1, 1, 2)) {
                            var13Lifetime1 = var3;
                            var14Lifetime1 = var2;
                            field_O.setWaterAtSubtile((var14Lifetime1 << 2) + 1, false, (var13Lifetime1 << 2) + 1, 51);
                            var13Lifetime1Lifetime1 = var10;
                            var14Lifetime1Lifetime1 = var11 - 1;
                            field_O.setWaterAtSubtile((var14Lifetime1Lifetime1 << 2) + 2, true, (var13Lifetime1Lifetime1 << 2) + 1, 74);
                            var12 = 1;
                          }
                          if (var12 == 0 &&
                            MineTile.hasWaterAtTileOffset(var3, var2, 1, 1) &&
                            !MineTile.hasWaterAtTileOffset(var10, var11 - 1, 1, 1)) {
                            var13Lifetime2 = var3;
                            var14Lifetime2 = var2;
                            field_O.setWaterAtSubtile((var14Lifetime2 << 2) + 1, false, (var13Lifetime2 << 2) + 1, -115);
                            var13Lifetime2Lifetime1 = var10;
                            var14Lifetime2Lifetime1 = var11 - 1;
                            field_O.setWaterAtSubtile((var14Lifetime2Lifetime1 << 2) + 1, true, (var13Lifetime2Lifetime1 << 2) + 1, -74);
                          }
                          var9 = 50;
                          var10 = var6 + 1;
                          var11 = var8 + 1;
                        }
                      }
                      var11++;
                    }
                    var10++;
                  }
                  var9++;
                }
              }
            }
          }
        }
    }

    final static int getLavaLevelAtTileOffset(int param0, int param1, int param2, int param3) {
        return field_O.getLavaLevelAtSubtile((byte) -114, (param1 << 2) + param3, (param0 << 2) + param2);
    }

    private final static void drawMinerLightingAndForeground(int param0, int param1, Sprite param2) {
        int stackIn_3_0 = 0;
        int stackIn_9_0 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        Sprite var8_ref_ea;
        int var8;
        int var9;
        int var10;
        int var11;
        Sprite var12_ref_ea;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var11Lifetime2;
        int var12Lifetime1;
        int var13Lifetime1;
        int var14Lifetime1;
        int var15Lifetime1;
        int var11Lifetime3;
        stackIn_3_0 = (ProgressRecordSubmission.isOutsideMineRun(-31391)) ? 0 : 1;
        var3 = stackIn_3_0;
        var4 = NanoFrameTimer.isMinerInJetpackState(-2302) ? 1 : 0;
        if (var4 == 0) {
          stackIn_9_0 = (PlaceGoldOreEditorTool.field_c >= 0) ? 1 : 0;
        } else {
          stackIn_9_0 = 0;
        }
        var5 = stackIn_9_0;
        var6 = NanoFrameTimer.field_k * 32 - ToggleEndGameScreenAction.field_c + PlaceSnowEditorTool.field_d / 10;
        var7 = SavedDataWriteRequest.field_t * 32 - ClientException.field_d + IsaacRandom.field_i / 10;
        if (var3 != 0 &&
          var4 == 0) {
          if (DelimitedTextRecord.isMinerInOilTile(true)) {
            var8 = NanoFrameTimer.field_k * 4 + PlaceSnowEditorTool.field_d / 80 - 1;
            var9 = SavedDataWriteRequest.field_t * 4 + IsaacRandom.field_i / 80 - 1;
            var10 = var8 * 8 - ToggleEndGameScreenAction.field_c;
            var11 = var9 * 8 - ClientException.field_d;
            if (ArchiveNetworkClient.field_h != 5) {
              if (var5 == 0) {
                var12_ref_ea = DefaultTextWidgetRenderer.field_m[-PlaceGoldOreEditorTool.field_c];
              } else {
                var12_ref_ea = DisplaySupport.field_h[PlaceGoldOreEditorTool.field_c];
              }
            } else {
              var12_ref_ea = TextHotspotBounds.field_x[PlaceGoldOreEditorTool.field_c];
            }
            for (var13 = 0; var13 <= 5; var13++) {
              var14 = var9;
              var11Lifetime3 = var9 * 8 - ClientException.field_d;
              for (var15 = 0; var15 <= 5; var15++) {
                if (field_O.hasOilAtSubtile(var8, var14, (byte) 61)) {
                  SoftwareRasterizer.setClip(var10, var11Lifetime3, var10 + 8, var11Lifetime3 + 8);
                  if (MidiPcmStream.field_K >= 0) {
                    param2.drawSilhouette(var6 + param0 / 2 - 4, var7 + param1 / 2 - 4, 1);
                    var12_ref_ea.drawSilhouette(var6 + param0 / 2 - 4, var7 + param1 / 2 - 4, 11243013);
                  } else {
                    param2.copyMirroredHorizontally().drawSilhouette(var6 + param0 / 2 - 4, var7 + param1 / 2 - 4, 1);
                    var12_ref_ea.copyMirroredHorizontally().drawSilhouette(var6 + param0 / 2 - 4, var7 + param1 / 2 - 4, 11243013);
                  }
                }
                var14++;
                var11Lifetime3 += 8;
              }
              var10 += 8;
              var8++;
            }
            SoftwareRasterizer.resetClip();
          } else {
            if (ArchiveNetworkClient.field_h != 5 &&
              var5 != 0 &&
              field_I[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_A) {
              if (ArchiveNetworkClient.field_h != 5) {
                var8_ref_ea = DisplaySupport.field_h[PlaceGoldOreEditorTool.field_c];
              } else {
                var8_ref_ea = TextHotspotBounds.field_x[PlaceGoldOreEditorTool.field_c];
              }
              if (MidiPcmStream.field_K < 0) {
                var8_ref_ea.copyMirroredHorizontally().drawGrayModulated(var6 - 4, var7 - 4, 9348351);
              } else {
                var8_ref_ea.drawGrayModulated(var6 - 4, var7 - 4, 9348351);
              }
            }
          }
          var8Lifetime1 = var6 - GzipDecompressor.field_a.field_x - 1;
          var9Lifetime1 = var7 - 1;
          var10Lifetime1 = DequeWidgetContainer.field_E;
          if (!MineEquipmentState.field_b[19]) {
            if (!MineEquipmentState.field_b[2]) {
              if (var10Lifetime1 < 450) {
                var11Lifetime1 = 0;
                if (var10Lifetime1 < 250 &&
                  var10Lifetime1 / 10 % 2 == 0) {
                  var11Lifetime1 = 16711680;
                  SoftwareRasterizer.fillCircle(var8Lifetime1 + (GzipDecompressor.field_a.field_x >> 1), var9Lifetime1 + (GzipDecompressor.field_a.field_A >> 1), GzipDecompressor.field_a.field_A >> 1, var11Lifetime1);
                }
                if (var10Lifetime1 < 100 &&
                  var10Lifetime1 / 10 % 2 == 1) {
                  var11Lifetime1 = 16776960;
                  SoftwareRasterizer.fillCircle(var8Lifetime1 + (GzipDecompressor.field_a.field_x >> 1), var9Lifetime1 + (GzipDecompressor.field_a.field_A >> 1), GzipDecompressor.field_a.field_A >> 1, var11Lifetime1);
                }
                if (var10Lifetime1 < 50 &&
                  var10Lifetime1 / 25 % 2 == 0) {
                  var11Lifetime1 = 16777215;
                  SoftwareRasterizer.fillCircle(var8Lifetime1 + (GzipDecompressor.field_a.field_x >> 1), var9Lifetime1 + (GzipDecompressor.field_a.field_A >> 1), GzipDecompressor.field_a.field_A >> 1, var11Lifetime1);
                }
                var11Lifetime1 = 10341850;
                var12 = var10Lifetime1 * GzipDecompressor.field_a.field_A / 450;
                if (var12 > 0) {
                  SoftwareRasterizer.setClip(var8Lifetime1, var9Lifetime1 + (GzipDecompressor.field_a.field_A - var12), var8Lifetime1 + GzipDecompressor.field_a.field_x + 2, var9Lifetime1 + GzipDecompressor.field_a.field_A + 2);
                  SoftwareRasterizer.fillCircle(var8Lifetime1 + (GzipDecompressor.field_a.field_x >> 1), var9Lifetime1 + (GzipDecompressor.field_a.field_A >> 1), GzipDecompressor.field_a.field_A >> 1, var11Lifetime1);
                  SoftwareRasterizer.resetClip();
                }
                GzipDecompressor.field_a.drawWithOpacity(var8Lifetime1, var9Lifetime1, 100);
              }
            } else {
              if (var10Lifetime1 < 950) {
                var11Lifetime1 = 0;
                if (var10Lifetime1 < 250 &&
                  var10Lifetime1 / 10 % 2 == 0) {
                  var11Lifetime1 = 16711680;
                  SoftwareRasterizer.fillCircle(var8Lifetime1 + (GzipDecompressor.field_a.field_x >> 1), var9Lifetime1 + (GzipDecompressor.field_a.field_A >> 1), GzipDecompressor.field_a.field_A >> 1, var11Lifetime1);
                }
                if (var10Lifetime1 < 100 &&
                  var10Lifetime1 / 10 % 2 == 1) {
                  var11Lifetime1 = 16776960;
                  SoftwareRasterizer.fillCircle(var8Lifetime1 + (GzipDecompressor.field_a.field_x >> 1), var9Lifetime1 + (GzipDecompressor.field_a.field_A >> 1), GzipDecompressor.field_a.field_A >> 1, var11Lifetime1);
                }
                if (var10Lifetime1 < 50 &&
                  var10Lifetime1 / 25 % 2 == 0) {
                  var11Lifetime1 = 16777215;
                  SoftwareRasterizer.fillCircle(var8Lifetime1 + (GzipDecompressor.field_a.field_x >> 1), var9Lifetime1 + (GzipDecompressor.field_a.field_A >> 1), GzipDecompressor.field_a.field_A >> 1, var11Lifetime1);
                }
                var11Lifetime1 = 10341850;
                var12 = var10Lifetime1 * GzipDecompressor.field_a.field_A / 950;
                if (var12 > 0) {
                  SoftwareRasterizer.setClip(var8Lifetime1, var9Lifetime1 + (GzipDecompressor.field_a.field_A - var12), var8Lifetime1 + GzipDecompressor.field_a.field_x + 2, var9Lifetime1 + GzipDecompressor.field_a.field_A + 2);
                  SoftwareRasterizer.fillCircle(var8Lifetime1 + (GzipDecompressor.field_a.field_x >> 1), var9Lifetime1 + (GzipDecompressor.field_a.field_A >> 1), GzipDecompressor.field_a.field_A >> 1, var11Lifetime1);
                  SoftwareRasterizer.resetClip();
                }
                GzipDecompressor.field_a.drawWithOpacity(var8Lifetime1, var9Lifetime1, 100);
              }
            }
          } else {
            if (var10Lifetime1 < 1950) {
              var11Lifetime1 = 0;
              if (var10Lifetime1 < 250 &&
                var10Lifetime1 / 10 % 2 == 0) {
                var11Lifetime1 = 16711680;
                SoftwareRasterizer.fillCircle(var8Lifetime1 + (GzipDecompressor.field_a.field_x >> 1), var9Lifetime1 + (GzipDecompressor.field_a.field_A >> 1), GzipDecompressor.field_a.field_A >> 1, var11Lifetime1);
              }
              if (var10Lifetime1 < 100 &&
                var10Lifetime1 / 10 % 2 == 1) {
                var11Lifetime1 = 16776960;
                SoftwareRasterizer.fillCircle(var8Lifetime1 + (GzipDecompressor.field_a.field_x >> 1), var9Lifetime1 + (GzipDecompressor.field_a.field_A >> 1), GzipDecompressor.field_a.field_A >> 1, var11Lifetime1);
              }
              if (var10Lifetime1 < 50 &&
                var10Lifetime1 / 25 % 2 == 0) {
                var11Lifetime1 = 16777215;
                SoftwareRasterizer.fillCircle(var8Lifetime1 + (GzipDecompressor.field_a.field_x >> 1), var9Lifetime1 + (GzipDecompressor.field_a.field_A >> 1), GzipDecompressor.field_a.field_A >> 1, var11Lifetime1);
              }
              var11Lifetime1 = 10341850;
              var12 = var10Lifetime1 * GzipDecompressor.field_a.field_A / 1950;
              if (var12 > 0) {
                SoftwareRasterizer.setClip(var8Lifetime1, var9Lifetime1 + (GzipDecompressor.field_a.field_A - var12), var8Lifetime1 + GzipDecompressor.field_a.field_x + 2, var9Lifetime1 + GzipDecompressor.field_a.field_A + 2);
                SoftwareRasterizer.fillCircle(var8Lifetime1 + (GzipDecompressor.field_a.field_x >> 1), var9Lifetime1 + (GzipDecompressor.field_a.field_A >> 1), GzipDecompressor.field_a.field_A >> 1, var11Lifetime1);
                SoftwareRasterizer.resetClip();
              }
              GzipDecompressor.field_a.drawWithOpacity(var8Lifetime1, var9Lifetime1, 100);
              SoftwareRasterizer.drawCircleOutline(var8Lifetime1 + (GzipDecompressor.field_a.field_x >> 1), var9Lifetime1 + (GzipDecompressor.field_a.field_A >> 1), (GzipDecompressor.field_a.field_A >> 1) + 2, 16774927);
            }
          }
          if (!MineEquipmentState.field_b[16]) {
            var11Lifetime2 = Bzip2State.field_C;
            if (var11Lifetime2 < 0) {
              var12Lifetime1 = var6 + 28;
              var13Lifetime1 = var7 - 1;
              var14Lifetime1 = var11Lifetime2 * 16 / -300;
              var15Lifetime1 = AccountConnectionResources.field_a.field_C;
              var16 = var15Lifetime1 - var14Lifetime1;
              AccountConnectionResources.field_a.bindAsRenderTarget();
              SoftwareRasterizer.clearRaster();
              SoftwareRasterizer.setClip(0, var14Lifetime1, AccountConnectionResources.field_a.field_y, var15Lifetime1);
              SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 8, var15Lifetime1, 16722703, 1562103);
              SoftwareRasterizer.resetClip();
              if (var16 < var15Lifetime1 / 2 &&
                MineAchievementMenu.field_b % 10 < 5) {
                LoginAndMineState.field_d.drawGrayModulated(0, 0, 16711680);
              } else {
                LoginAndMineState.field_d.draw(0, 0);
              }
              ResourceArchive.field_e.setAsRasterTarget((byte) -45);
              SoftwareRasterizer.setClip(var12Lifetime1, var13Lifetime1, var12Lifetime1 + PlaceIceEditorTool.field_c.field_a, var13Lifetime1 + PlaceIceEditorTool.field_c.field_f);
              AccountConnectionResources.field_a.drawMasked(PlaceIceEditorTool.field_c, var12Lifetime1, var13Lifetime1);
              SoftwareRasterizer.resetClip();
            }
          }
        }
    }

    final static void refreshVisibleTileLighting() {
        int var4 = 0;
        int var5 = 0;
        int var7 = 0;
        int var8 = 0;
        int var0;
        int var1;
        int var2;
        int var3;
        int var6;
        int var0Lifetime1;
        int var1Lifetime1;
        var0 = ToggleEndGameScreenAction.field_c / 32;
        var1 = (640 + ToggleEndGameScreenAction.field_c) / 32;
        var2 = ClientException.field_d / 32 - field_W;
        var3 = (640 + ClientException.field_d) / 32 + field_M;
        if (var0 < 1) {
          var0 = 1;
        }
        if (var1 > 30) {
          var1 = 30;
        }
        var0Lifetime1 = 1;
        var1Lifetime1 = 30;
        if (var2 < 1) {
          var2 = 1;
        }
        if (var3 > field_t - 2) {
          var3 = field_t - 2;
        }
        for (var4 = var2; var4 <= var3; var4++) {
          if (var4 < SavedDataWriteRequest.field_t + 16) {
            for (var5 = var0Lifetime1; var5 <= var1Lifetime1; var5++) {
              if (field_I[var5][var4].field_i > 128) {
                field_I[var5][var4].field_V = true;
              }
              boolean decompiledFrameRemainder0 = true;
              if (field_I[var5][var4].field_e) {
                if (!field_I[var5][var4].field_a &&
                  !MineTile.hasWaterAtTileOffset(var5, var4, 1, 1)) {
                  if (!(field_I[var5][var4].field_i >= 80)) {
                    field_I[var5][var4].field_i = 80;
                  }
                  decompiledFrameRemainder0 = false;
                }
                else {
                  field_I[var5][var4].field_e = false;
                }
              }
              if (field_I[var5][var4].field_V &&
                !field_I[var5][var4].field_a) {
                field_I[var5 - 1][var4].field_V = true;
                field_I[var5 + 1][var4].field_V = true;
                field_I[var5][var4 - 1].field_V = true;
                field_I[var5 - 1][var4 - 1].field_V = true;
                field_I[var5 + 1][var4 - 1].field_V = true;
                field_I[var5 - 1][var4 + 1].field_V = true;
                field_I[var5 + 1][var4 + 1].field_V = true;
                field_I[var5 - 1][var4 - 1].field_V = true;
                field_I[var5 - 1][var4 + 1].field_V = true;
                field_I[var5 + 1][var4 - 1].field_V = true;
                field_I[var5 + 1][var4 + 1].field_V = true;
              }
              var6 = field_I[var5][var4].field_i - 16;
              if (field_I[var5][var4].field_a ||
                !field_I[var5][var4].field_V) {
                var6 = var6 - 64;
              }
              if (MineTile.hasWaterAtTileOffset(var5, var4, 1, 1) &&
                field_I[var5][var4].field_V) {
                var6 = var6 - 32;
              }
              for (var7 = var5 - 1; var7 <= var5 + 1; var7++) {
                for (var8 = var4 - 1; var8 <= var4 + 1; var8++) {
                  if (field_I[var7][var8].field_i < var6) {
                    field_I[var7][var8].field_i = var6;
                  }
                }
              }
            }
          }
        }
    }

    private final static void carveStartingShaft() {
        field_I[16][0].field_V = true;
        field_I[16][0].field_a = false;
        field_I[16][1].field_V = true;
        field_I[16][1].field_a = false;
        field_I[16][2].field_V = true;
        field_I[16][2].field_a = false;
        field_I[16][3].field_V = true;
        field_I[16][3].field_a = false;
        field_I[16][4].field_V = true;
        field_I[16][4].field_a = false;
        field_I[16][5].field_V = true;
        field_I[16][5].field_a = true;
        field_I[16][5].field_b = true;
        field_I[15][4].field_V = true;
        field_I[15][4].field_a = false;
        field_I[14][4].field_V = true;
        field_I[14][4].field_a = false;
        field_I[17][4].field_V = true;
        field_I[17][4].field_a = false;
        field_I[18][4].field_V = true;
        field_I[18][4].field_a = false;
    }

    final static MineTile[][] generateInitialMineGrid() {
        int var1 = 0;
        int var0 = 0;
        int var0Lifetime1;
        int var0Lifetime1Lifetime1;
        field_t = 0;
        field_H = 0;
        field_I = new MineTile[32][24 * field_N[AchievementPopupEntry.field_o]];
        for (var0 = 0; var0 < 32; var0++) {
          for (var1 = 0; var1 < 24 * field_N[AchievementPopupEntry.field_o]; var1++) {
            field_I[var0][var1] = new MineTile();
          }
        }
        field_u = -1;
        MineTile.resetMineGenerationState();
        field_O = new MineFluidGrid(32, 24 * field_N[AchievementPopupEntry.field_o]);
        MineTile.generateNextMineSection();
        MineTile.generateNextMineSection();
        if (MineEquipmentState.field_b[10]) {
          for (var0Lifetime1 = 0; var0Lifetime1 < 5; var0Lifetime1++) {
            MineTile.generateNextMineSection();
          }
          for (var0Lifetime1Lifetime1 = 4; var0Lifetime1Lifetime1 < field_t - 1; var0Lifetime1Lifetime1++) {
            field_I[18][var0Lifetime1Lifetime1].field_a = false;
            field_I[18][var0Lifetime1Lifetime1].field_V = true;
          }
        }
        MineTile.carveStartingShaft();
        return field_I;
    }

    final static boolean hasBurningOilNearMiner() {
        return field_O.hasBurningOilInSubtileArea(121, (SavedDataWriteRequest.field_t << 2) + (IsaacRandom.field_i + 160) / 80, (NanoFrameTimer.field_k << 2) + (PlaceSnowEditorTool.field_d + 160) / 80);
    }

    private final void resetTileForGeneration() {
        this.field_Q = (int)(Math.random() * 2.0);
        this.field_q = 0;
        this.field_a = true;
        this.field_U = -1;
        this.field_S = false;
        this.field_b = false;
        this.field_V = false;
        this.field_v = false;
        this.field_i = 0;
        this.field_A = false;
        this.field_r = (int)(Math.random() * 1000.0 + 0.0);
    }

    final static void generateNextMineSection() {
        int var5 = 0;
        int var6 = 0;
        int var0;
        int var1;
        Sprite var2;
        int var3;
        int var4;
        var0 = 0;
        if (field_u != field_N[AchievementPopupEntry.field_o]) {
          if (field_u == -1) {
            field_u = field_u + 1;
          } else {
            field_u = field_u + (int)(Math.random() * 3.0 + 1.0);
            if (field_u < field_N[AchievementPopupEntry.field_o]) {
              if (AchievementPopupEntry.field_o == 1 &&
                field_T < 0 &&
                field_u >= field_N[AchievementPopupEntry.field_o] - 3) {
                field_T = BufferedSocket.nextGameRandomInt((byte) -73, 5);
                field_o = 16 - (BufferedSocket.nextGameRandomInt((byte) -73, 16) - 8);
                field_f = field_t + BufferedSocket.nextGameRandomInt((byte) -73, 24);
                var0 = 1;
              }
            } else {
              field_u = field_N[AchievementPopupEntry.field_o];
              if (BufferedRandomAccessFile.field_h < 2000) {
                DelimitedTextRecord.unlockMineAchievement(31, 224, 3);
              }
            }
          }
        }
        field_H = field_H + 24;
        if (field_u == field_N[AchievementPopupEntry.field_o]) {
          BufferedRandomAccessFile.playSecondaryMineMusic(AchievementPopupEntry.field_o, false);
        }
        if (ProgressMessageDialog.field_sb > 0 &&
          field_u == field_N[AchievementPopupEntry.field_o] &&
          ValidatedTextField.field_V) {
          DelimitedTextRecord.unlockMineAchievement(10, 245, 3);
          if (MineScoreAndPlayerAssets.field_c == 0) {
            DelimitedTextRecord.unlockMineAchievement(30, 225, 3);
          }
        }
        var1 = field_t;
        field_t = field_t + 24;
        MineTile.populateGeneratedMineRows(var1);
        PlaceSilverOreEditorTool.field_e = field_I;
        MineGridAndClientState.field_b = field_I;
        if (field_u != field_N[AchievementPopupEntry.field_o] &&
          HintAndKeyboardSupport.field_b &&
          ValidatedTextField.field_V) {
          if (field_u > 1) {
            MineTile.spawnCreaturesForDepthBand(var1);
            MineTile.spawnTileEffectInMineSection(var1);
          }
          if (field_u > 10) {
            MineTile.spawnTileEffectInMineSection(var1);
          }
        }
        if (var0 != 0) {
          var2 = MineTile.getHiddenRelicSprite();
          var3 = var2.field_x / 32;
          var4 = var2.field_A / 32;
          for (var5 = field_o; var5 < field_o + var3; var5++) {
            for (var6 = field_f; var6 < field_f + var4; var6++) {
              field_I[var5][var6].field_a = false;
              field_I[var5][var6].field_E = false;
              field_I[var5][var6].field_v = false;
              field_I[var5][var6].field_b = false;
              field_O.clearWaterInTile(124, var5, var6);
            }
          }
        }
    }

    private final static void applyTileHeatingAndCooling(int param0, int param1) {
        int var2 = 0;
        MineTile dupTemp$0 = null;
        MineTile dupTemp$1 = null;
        MineTile dupTemp$2 = null;
        MineTile dupTemp$3 = null;
        MineTile dupTemp$4 = null;
        MineTile dupTemp$5 = null;
        MineTile dupTemp$6 = null;
        MineTile dupTemp$7 = null;
        MineTile dupTemp$8 = null;
        int stackIn_8_0 = 0;
        int stackIn_11_0 = 0;
        int stackIn_14_0 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        for (var2 = param0; var2 <= param1; var2++) {
          if (var2 < SavedDataWriteRequest.field_t + 16) {
            stackIn_8_0 = ((var2 & 1) != 0) ? 0 : 1;
            var3 = stackIn_8_0;
            stackIn_11_0 = (var3 == 0) ? -1 : 1;
            var4 = stackIn_11_0;
            var5 = 0;
            stackIn_14_0 = (var3 == 0) ? 30 : 1;
            var6 = stackIn_14_0;
            while (var5 < 29) {
              if (!field_I[var6][var2].field_A) {
                if (!field_O.hasBurningOilInTile(var6, var2, (byte) 84)) {
                  if (!field_I[var6][var2].field_E &&
                    field_I[var6][var2].field_q < 0) {
                    dupTemp$0 = field_I[var6][var2];
                    dupTemp$0.field_q = dupTemp$0.field_q + 1;
                  }
                } else {
                  if (0 > field_I[var6 + 1][var2].field_q) {
                    dupTemp$1 = field_I[var6 + 1][var2];
                    dupTemp$1.field_q = dupTemp$1.field_q + 4;
                  }
                  if (!field_I[var6 + 1][var2].field_S) {
                    field_I[var6 + 1][var2].field_S = true;
                    field_I[var6 + 1][var2].field_r = 500;
                  }
                  if (0 > field_I[var6 - 1][var2].field_q) {
                    dupTemp$2 = field_I[var6 - 1][var2];
                    dupTemp$2.field_q = dupTemp$2.field_q + 4;
                  }
                  if (!field_I[var6 - 1][var2].field_S) {
                    field_I[var6 - 1][var2].field_S = true;
                    field_I[var6 - 1][var2].field_r = 500;
                  }
                  if (0 > field_I[var6][var2 + 1].field_q) {
                    dupTemp$3 = field_I[var6][var2 + 1];
                    dupTemp$3.field_q = dupTemp$3.field_q + 4;
                  }
                  if (!field_I[var6][var2 - 1].field_S) {
                    field_I[var6][var2 - 1].field_S = true;
                    field_I[var6][var2 - 1].field_r = 500;
                  }
                  if (0 > field_I[var6][var2 - 1].field_q) {
                    dupTemp$4 = field_I[var6][var2 - 1];
                    dupTemp$4.field_q = dupTemp$4.field_q + 4;
                  }
                  if (!field_I[var6][var2 + 1].field_S) {
                    field_I[var6][var2 + 1].field_S = true;
                    field_I[var6][var2 + 1].field_r = 500;
                  }
                }
                if (field_I[var6][var2].field_a) {
                  if (!field_I[var6][var2].field_E) {
                    if (field_I[var6][var2].field_q < -200) {
                      field_I[var6][var2].field_E = true;
                      field_I[var6][var2].field_v = false;
                      field_I[var6][var2].field_S = false;
                    } else {
                      if (field_I[var6][var2].field_E &&
                        field_I[var6][var2].field_q > -50) {
                        field_I[var6][var2].field_E = false;
                      }
                    }
                  } else {
                    if (field_I[var6][var2].field_E &&
                      field_I[var6][var2].field_q > -50) {
                      field_I[var6][var2].field_E = false;
                    }
                  }
                }
              } else {
                if (-400 < field_I[var6 + 1][var2].field_q) {
                  dupTemp$5 = field_I[var6 + 1][var2];
                  dupTemp$5.field_q = dupTemp$5.field_q - 2;
                }
                if (-400 < field_I[var6 - 1][var2].field_q) {
                  dupTemp$6 = field_I[var6 - 1][var2];
                  dupTemp$6.field_q = dupTemp$6.field_q - 2;
                }
                if (-400 < field_I[var6][var2 + 1].field_q) {
                  dupTemp$7 = field_I[var6][var2 + 1];
                  dupTemp$7.field_q = dupTemp$7.field_q - 2;
                }
                if (-400 < field_I[var6][var2 - 1].field_q) {
                  dupTemp$8 = field_I[var6][var2 - 1];
                  dupTemp$8.field_q = dupTemp$8.field_q - 2;
                }
              }
              var6 = var6 + var4;
              var5++;
            }
          }
        }
    }

    private final static void spreadFreeziumChill(int param0, int param1) {
        int var2 = 0;
        int var3 = 0;
        for (var2 = param0; var2 <= param1; var2++) {
          if (var2 < SavedDataWriteRequest.field_t + 16) {
            for (var3 = 1; var3 <= 30; var3++) {
              boolean decompiledFrameRemainder0 = true;
              if (field_I[var3][var2].field_A) {
                if (!field_I[var3][var2].field_a && (MineTile.hasWaterAtTileOffset(var3, var2, 1, 3) ||
                  MineTile.hasRecentFluidAtTileOffset(var3, var2, 1, 3))) {
                  if (MineTile.hasWaterAtTileOffset(var3 + 1, var2, 1, 3)) {
                    field_I[var3 + 1][var2].field_A = true;
                  }
                  if (MineTile.hasWaterAtTileOffset(var3 - 1, var2, 1, 3)) {
                    field_I[var3 - 1][var2].field_A = true;
                  }
                  if (MineTile.hasWaterAtTileOffset(var3, var2 - 1, 1, 3)) {
                    field_I[var3][var2 - 1].field_A = true;
                  }
                  if (MineTile.hasWaterAtTileOffset(var3, var2 + 1, 1, 3)) {
                    field_I[var3][var2 + 1].field_A = true;
                  }
                  if (MineTile.hasWaterAtTileOffset(var3 + 1, var2 + 1, 1, 3)) {
                    field_I[var3 + 1][var2 + 1].field_A = true;
                  }
                  if (MineTile.hasWaterAtTileOffset(var3 + 1, var2 - 1, 1, 3)) {
                    field_I[var3 + 1][var2 - 1].field_A = true;
                  }
                  if (MineTile.hasWaterAtTileOffset(var3 - 1, var2 + 1, 1, 3)) {
                    field_I[var3 - 1][var2 + 1].field_A = true;
                  }
                  if (!(!MineTile.hasWaterAtTileOffset(var3 - 1, var2 - 1, 1, 3))) {
                    field_I[var3 - 1][var2 - 1].field_A = true;
                  }
                  decompiledFrameRemainder0 = false;
                }
                else {
                  field_I[var3][var2].field_A = false;
                }
              }
            }
          }
        }
    }

    private final static void diffuseHeatAcrossTiles(int param0, int param1) {
        int var2 = 0;
        MineTile dupTemp$0 = null;
        MineTile dupTemp$1 = null;
        MineTile dupTemp$2 = null;
        MineTile dupTemp$3 = null;
        MineTile dupTemp$4 = null;
        MineTile dupTemp$5 = null;
        MineTile dupTemp$6 = null;
        MineTile dupTemp$7 = null;
        MineTile dupTemp$8 = null;
        MineTile dupTemp$9 = null;
        MineTile dupTemp$10 = null;
        int stackIn_8_0 = 0;
        int stackIn_11_0 = 0;
        int stackIn_14_0 = 0;
        int stackIn_30_0 = 0;
        int stackIn_31_1 = 0;
        int stackIn_39_0 = 0;
        int stackIn_40_1 = 0;
        int stackIn_49_0 = 0;
        int stackIn_50_1 = 0;
        int stackIn_57_0 = 0;
        int stackIn_58_1 = 0;
        int stackIn_65_0 = 0;
        int stackIn_66_1 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        int var9Lifetime4;
        for (var2 = param0; var2 <= param1; var2++) {
          if (var2 < SavedDataWriteRequest.field_t + 16) {
            stackIn_8_0 = ((var2 & 1) != 0) ? 0 : 1;
            var3 = stackIn_8_0;
            stackIn_11_0 = (var3 == 0) ? -1 : 1;
            var4 = stackIn_11_0;
            var5 = 0;
            stackIn_14_0 = (var3 == 0) ? 30 : 1;
            var6 = stackIn_14_0;
            while (var5 < 29) {
              if (field_I[var6][var2].field_q > 10 &&
                field_I[var6][var2].field_a) {
                var7 = 8;
                var8 = 7;
                if (field_I[var6][var2].field_q > 250 &&
                  MineTile.getLavaLevelAtTileOffset(var6, var2, 1, 1) == 0) {
                  dupTemp$0 = field_I[var6][var2];
                  dupTemp$0.field_q = dupTemp$0.field_q - 1;
                }
                if (var3 != 0 &&
                  var6 > 1 &&
                  field_I[var6 - 1][var2].field_q < field_I[var6][var2].field_q * var8 / var7) {
                  var7 = (!field_I[var6][var2].field_a) ? 10 : 4;
                  stackIn_30_0 = var7;
                  if (!field_I[var6 - 1][var2].field_a) {
                    stackIn_31_1 = 10;
                  } else {
                    stackIn_31_1 = 4;
                  }
                  var9 = stackIn_30_0 + stackIn_31_1;
                  dupTemp$1 = field_I[var6 - 1][var2];
                  dupTemp$1.field_q = dupTemp$1.field_q + field_I[var6][var2].field_q / var9;
                  dupTemp$2 = field_I[var6][var2];
                  dupTemp$2.field_q = dupTemp$2.field_q - field_I[var6][var2].field_q / var9;
                }
                if (var6 < 30 &&
                  field_I[var6 + 1][var2].field_q < field_I[var6][var2].field_q * var8 / var7) {
                  var7 = (!field_I[var6][var2].field_a) ? 10 : 4;
                  stackIn_39_0 = var7;
                  if (!field_I[var6 + 1][var2].field_a) {
                    stackIn_40_1 = 10;
                  } else {
                    stackIn_40_1 = 4;
                  }
                  var9Lifetime1 = stackIn_39_0 + stackIn_40_1;
                  dupTemp$3 = field_I[var6 + 1][var2];
                  dupTemp$3.field_q = dupTemp$3.field_q + field_I[var6][var2].field_q / var9Lifetime1;
                  dupTemp$4 = field_I[var6][var2];
                  dupTemp$4.field_q = dupTemp$4.field_q - field_I[var6][var2].field_q / var9Lifetime1;
                }
                if (var3 == 0 &&
                  var6 > 1 &&
                  field_I[var6 - 1][var2].field_q < field_I[var6][var2].field_q * var8 / var7) {
                  var7 = (!field_I[var6][var2].field_a) ? 10 : 4;
                  stackIn_49_0 = var7;
                  if (!field_I[var6 - 1][var2].field_a) {
                    stackIn_50_1 = 10;
                  } else {
                    stackIn_50_1 = 4;
                  }
                  var9Lifetime2 = stackIn_49_0 + stackIn_50_1;
                  dupTemp$5 = field_I[var6 - 1][var2];
                  dupTemp$5.field_q = dupTemp$5.field_q + field_I[var6][var2].field_q / var9Lifetime2;
                  dupTemp$6 = field_I[var6][var2];
                  dupTemp$6.field_q = dupTemp$6.field_q - field_I[var6][var2].field_q / var9Lifetime2;
                }
                if (field_I[var6][var2 - 1].field_q < field_I[var6][var2].field_q * var8 / var7) {
                  var7 = (!field_I[var6][var2].field_a) ? 10 : 4;
                  stackIn_57_0 = var7;
                  if (!field_I[var6][var2 - 1].field_a) {
                    stackIn_58_1 = 10;
                  } else {
                    stackIn_58_1 = 4;
                  }
                  var9Lifetime3 = stackIn_57_0 + stackIn_58_1;
                  dupTemp$7 = field_I[var6][var2 - 1];
                  dupTemp$7.field_q = dupTemp$7.field_q + field_I[var6][var2].field_q / var9Lifetime3;
                  dupTemp$8 = field_I[var6][var2];
                  dupTemp$8.field_q = dupTemp$8.field_q - field_I[var6][var2].field_q / var9Lifetime3;
                }
                if (field_I[var6][var2 + 1].field_q < field_I[var6][var2].field_q * var8 / var7) {
                  var7 = (!field_I[var6][var2].field_a) ? 10 : 4;
                  stackIn_65_0 = var7;
                  if (!field_I[var6][var2 + 1].field_a) {
                    stackIn_66_1 = 10;
                  } else {
                    stackIn_66_1 = 4;
                  }
                  var9Lifetime4 = stackIn_65_0 + stackIn_66_1;
                  dupTemp$9 = field_I[var6][var2 + 1];
                  dupTemp$9.field_q = dupTemp$9.field_q + field_I[var6][var2].field_q / var9Lifetime4;
                  dupTemp$10 = field_I[var6][var2];
                  dupTemp$10.field_q = dupTemp$10.field_q - field_I[var6][var2].field_q / var9Lifetime4;
                }
              }
              var6 = var6 + var4;
              var5++;
            }
          }
        }
    }

    final static void printRemainingGemValue() {
        int var2 = 0;
        int var3 = 0;
        int var0;
        int var1;
        int var4;
        int var5;
        if (AgeValidator.field_j < 2) {
          return;
        }
        var0 = MarkerSlider.getGameScoreMultiplier(false);
        var1 = 0;
        for (var2 = 31; var2 >= 0; var2--) {
          for (var3 = field_t - 1; var3 >= 0; var3--) {
            if (field_I[var2][var3] != null &&
              field_I[var2][var3].field_U >= 0) {
              var4 = 0;
              var5 = field_I[var2][var3].field_U;
              if (var5 == 0) {
                var4 = 100 * var0;
              }
              if (var5 == 1) {
                var4 = 250 * var0;
              }
              if (var5 == 2) {
                var4 = 500 * var0;
              }
              if (var5 == 3) {
                var4 = 750 * var0;
              }
              if (var5 == 4) {
                var4 = 2500 * var0;
              }
              if (var5 == 5) {
                var4 = 1000 * var0;
              }
              var1 = var1 + var4;
            }
          }
        }
        System.out.println(field_X + var1 * 2);
    }

    private final static void populateGeneratedMineRows(int param0) {
        int incrementValue$0 = 0;
        MineTile stackIn_49_0 = null;
        boolean stackIn_50_1 = false;
        int var1;
        MineDepthProfile var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        var1 = (int)(Math.random() * 32.0);
        var2 = WidgetStyleProperties.getMineDepthProfile(AchievementPopupEntry.field_o, -1, field_u);
        for (var3 = 1; var3 < 31; var3++) {
          for (var4 = 0; var4 < 24; var4++) {
            regionExit1: {
              var5 = var4 + param0;
              field_I[var3][var5].resetTileForGeneration();
              if (field_u != field_N[AchievementPopupEntry.field_o]) {
                var6 = 1;
                if (Math.random() * 500.0 < (double)var2.field_d) {
                  var6 = 0;
                }
                if (var2.field_n &&
                  Math.random() * 32.0 / 3.0 + 5.0 > (double)(Math.abs(var3 - var1) + Math.abs(var4 - 4) * 2)) {
                  var6 = 0;
                }
                if (var6 != 0) {
                  if (!(Math.random() * 500.0 / 2.0 < (double)var2.field_j)) {
                    if (Math.random() * 500.0 / 2.0 < (double)var2.field_l) {
                      field_I[var3][var5].field_v = true;
                      field_I[var3][var5].field_E = false;
                    }
                  } else {
                    field_I[var3][var5].field_E = true;
                    field_I[var3][var5].field_v = false;
                    field_I[var3][var5].field_q = -200;
                  }
                  if ((!(field_u <= 0) ||
                    !(var5 <= 5))) {
                    if (Math.random() * 500.0 / 2.0 < (double)var2.field_e) {
                      field_I[var3][var5].field_b = true;
                    }
                    for (var7 = 0; var7 < 6; var7++) {
                      if (var2.field_o[var7] != 0 &&
                        (double)Math.abs(var2.field_o[var7]) >= Math.random() * 500.0) {
                        field_I[var3][var5].field_U = var7;
                        stackIn_49_0 = field_I[var3][var5];
                        stackIn_50_1 = !(var2.field_o[var7] >= 0);
                        stackIn_49_0.field_b = stackIn_50_1;
                        field_I[var3][var5].field_a = true;
                      }
                    }
                  }
                  break regionExit1;
                }
                field_I[var3][var5].field_a = false;
                if (!var2.field_k) {
                  if (var2.field_i) {
                    field_O.seedTileWaterCells(var4 - field_t / 4, 24, var3, var5, true);
                  }
                } else {
                  field_O.fillTileWithWater(var3, 4, var5);
                }
                if (!var2.field_f) {
                  if (var2.field_b) {
                    field_O.seedTileGasCells(24, -4, var5, var3, var4 - field_t / 4);
                  }
                } else {
                  field_O.fillTileWithGas(var5, var3, (byte) -48);
                }
                if (var2.field_a) {
                  field_O.seedTileOilCells(24, 6, var5, (byte) -110, var3);
                }
              } else {
                field_I[var3][var5].field_a = false;
                if (field_H > var5) {
                  field_H = var5;
                }
                field_O.setTileLavaLevel(false, var3, 1, var5);
              }
            }
          }
        }
        for (var3 = 1; var3 < 31; var3++) {
          for (var4 = 0; var4 < 24; var4++) {
            var5 = var4 + param0;
            if (field_I[var3][var5].field_U == 5) {
              regionExit2: {
                field_I[var3][var5].field_E = false;
                field_I[var3][var5].field_v = true;
                if (var3 > 1) {
                  if (field_I[var3 - 1][var5].field_a) {
                    field_I[var3 - 1][var5].field_v = true;
                    field_I[var3 - 1][var5].field_E = false;
                    if (var3 >= 30) {
                      if ((!(var5 <= 1)) &&
                        (!(!field_I[var3][var5 - 1].field_a))) {
                        field_I[var3][var5 - 1].field_v = true;
                        field_I[var3][var5 - 1].field_E = false;
                      }
                      break regionExit2;
                    }
                    if (!field_I[var3 + 1][var5].field_a) {
                      if ((!(var5 <= 1)) &&
                        (!(!field_I[var3][var5 - 1].field_a))) {
                        field_I[var3][var5 - 1].field_v = true;
                        field_I[var3][var5 - 1].field_E = false;
                      }
                      break regionExit2;
                    }
                    field_I[var3 + 1][var5].field_v = true;
                    field_I[var3 + 1][var5].field_E = false;
                  } else {
                    if (var3 >= 30) {
                      if ((!(var5 <= 1)) &&
                        (!(!field_I[var3][var5 - 1].field_a))) {
                        field_I[var3][var5 - 1].field_v = true;
                        field_I[var3][var5 - 1].field_E = false;
                      }
                      break regionExit2;
                    }
                    if (!field_I[var3 + 1][var5].field_a) {
                      if ((!(var5 <= 1)) &&
                        (!(!field_I[var3][var5 - 1].field_a))) {
                        field_I[var3][var5 - 1].field_v = true;
                        field_I[var3][var5 - 1].field_E = false;
                      }
                      break regionExit2;
                    }
                    field_I[var3 + 1][var5].field_v = true;
                    field_I[var3 + 1][var5].field_E = false;
                  }
                } else {
                  if (var3 >= 30) {
                    if ((!(var5 <= 1)) &&
                      (!(!field_I[var3][var5 - 1].field_a))) {
                      field_I[var3][var5 - 1].field_v = true;
                      field_I[var3][var5 - 1].field_E = false;
                    }
                    break regionExit2;
                  }
                  if (!field_I[var3 + 1][var5].field_a) {
                    if ((!(var5 <= 1)) &&
                      (!(!field_I[var3][var5 - 1].field_a))) {
                      field_I[var3][var5 - 1].field_v = true;
                      field_I[var3][var5 - 1].field_E = false;
                    }
                    break regionExit2;
                  }
                  field_I[var3 + 1][var5].field_v = true;
                  field_I[var3 + 1][var5].field_E = false;
                }
                if (var5 > 1 &&
                  field_I[var3][var5 - 1].field_a) {
                  field_I[var3][var5 - 1].field_v = true;
                  field_I[var3][var5 - 1].field_E = false;
                }
              }
              if (var4 < 22 &&
                field_I[var3][var5 + 1].field_a) {
                field_I[var3][var5 + 1].field_v = true;
                field_I[var3][var5 + 1].field_E = false;
              }
            }
          }
        }
        var3 = 10;
        var4 = 0;
        scanLoop3: while (true) {
          if (var4 <= var3) {
            var5 = var4 / 2;
            if ((var4 & 1) != 0) {
              var5++;
            } else {
              var5 = var5 * -1;
            }
            var6 = 16 + var5;
            for (var7 = 0; var7 < 23; var7++) {
              var8 = var7 + param0;
              if (var8 < field_I[var6].length) {
                if (field_I[var6][var8].field_U >= 0 &&
                  field_I[var6][var8].field_U < 3 &&
                  Math.random() < 0.4) {
                  var9 = BufferedSocket.nextGameRandomInt((byte) -73, 7) + 5;
                  var10 = 0;
                  do {
                    incrementValue$0 = var9;
                    var9--;
                    if (incrementValue$0 < 0) {
                      break scanLoop3;
                    }
                    var11 = BufferedSocket.nextGameRandomInt((byte) -73, 3) - 1;
                    if (var10 != 0 &&
                      var11 == 0) {
                      if (var6 > 1 &&
                        Math.random() < 0.5) {
                        var11 = -1;
                      }
                      if (var6 < 30 &&
                        Math.random() < 0.25) {
                        var11 = 1;
                      }
                    }
                    if (var11 < 0 &&
                      var6 > 1) {
                      field_I[var6 - 1][var8 + 1].field_U = field_I[var6][var8].field_U;
                      field_I[var6 - 1][var8 + 1].field_a = true;
                      var6--;
                      var10 = 0;
                    } else if (var11 > 0 &&
                      var6 < 30) {
                      field_I[var6 + 1][var8 + 1].field_U = field_I[var6][var8].field_U;
                      field_I[var6 + 1][var8 + 1].field_a = true;
                      var6++;
                      var10 = 0;
                    } else {
                      if (var10 == 0) {
                        field_I[var6][var8 + 1].field_U = field_I[var6][var8].field_U;
                        field_I[var6][var8 + 1].field_a = true;
                        var10 = 1;
                      }
                    }
                    var8++;
                  } while (var8 < field_I[var6].length - 1);
                  break scanLoop3;
                }
                continue;
              }
              break;
            }
            var4++;
            continue;
          }
          break;
        }
        var4 = 0;
        for (var5 = 0; var5 < 24; var5++) {
          var6 = var5 + param0;
          field_I[var4][var6].resetTileForGeneration();
          field_I[var4][var6].field_b = true;
        }
        var4 = 31;
        for (var5 = 0; var5 < 24; var5++) {
          var6 = var5 + param0;
          field_I[var4][var6].resetTileForGeneration();
          field_I[var4][var6].field_b = true;
        }
        for (var4 = 0; var4 < 32; var4++) {
          var5 = var4 - 16;
          if (var5 < 0) {
            var5 = -var5;
          }
          for (var6 = 0; var6 < 24; var6++) {
            var7 = var6 + param0;
            if (var7 <= var5 / 2 + 1) {
              if (var7 >= var5 / 2 &&
                var5 != 0) {
                field_I[var4][var7].field_b = true;
                if (AchievementPopupEntry.field_o == 1) {
                  field_I[var4][var7].field_v = true;
                }
              } else {
                field_I[var4][var7].field_b = false;
              }
              field_I[var4][var7].field_a = true;
              field_I[var4][var7].field_U = -1;
            }
          }
        }
        return;
    }

    final static boolean hasGasAtTileOffset(int param0, int param1, int param2, int param3) {
        return field_O.hasGasAtSubtile(98, (param0 << 2) + param2, (param1 << 2) + param3);
    }

    public static void clearStaticReferences() {
        field_N = null;
        field_h = (int[][]) null;
        field_d = (Sprite[][]) null;
        field_P = (Sprite[][]) null;
        field_R = (Sprite[][]) null;
        field_p = (Sprite[][]) null;
        field_k = null;
        field_y = null;
        field_n = null;
        field_G = null;
        field_L = null;
        field_c = null;
        field_C = null;
        field_g = null;
        field_z = (Sprite[][]) null;
        field_w = null;
        field_B = null;
        field_x = (Sprite[][]) null;
        field_j = (Sprite[][]) null;
        field_I = (MineTile[][]) null;
        field_O = null;
        field_K = null;
    }

    final static void tickMineTerrain() {
        MineTile dupTemp$0 = null;
        int var7 = 0;
        int stackIn_185_0 = 0;
        int var0;
        int var1;
        int var2;
        Sprite var2_ref_ea;
        int var3_int;
        MineTile var3;
        int var4;
        MineTile var4_ref_je;
        int var5;
        MineTile var5_ref_je;
        int var6;
        int var8;
        int var9;
        int var0Lifetime1;
        int var1Lifetime1;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var2Lifetime4;
        int var3_intLifetime1;
        int var3_intLifetime2;
        int var3_intLifetime3;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var6Lifetime1;
        int var6Lifetime2;
        int var4Lifetime2Lifetime1;
        int var5Lifetime2Lifetime1;
        field_m = field_m + 1;
        field_l = field_l + 0.1;
        if (EmailValidationError.isSessionFlagEnabled(18740, 0) &&
          AchievementPopupEntry.field_o == 0 &&
          MineScoreAndPlayerAssets.field_c >= (field_F ^ 238298623) &&
          !field_J &&
          ValidatedTextField.field_V &&
          SavedDataWriteRequest.field_t > 120 &&
          field_u < 20) {
          field_D = (SavedDataWriteRequest.field_t + 24) * 32;
          field_J = true;
          BufferedRandomAccessFile.playSecondaryMineMusic(AchievementPopupEntry.field_o, false);
        }
        if (field_J &&
          (field_m & 1) == 0) {
          var0 = (field_D + 20) / 32;
          if (var0 > 9 &&
            !ProgressRecordSubmission.isOutsideMineRun(-31391)) {
            field_D = field_D - 1;
          }
          if (SavedDataWriteRequest.field_t > var0) {
            PlaceRockEditorTool.setMineRunEndState((byte) -38, 14);
          }
          var1 = 0;
          for (var2 = 1; var2 <= 30; var2++) {
            if (field_I[var2][var0].field_a ||
              field_I[var2][var0].field_b) {
              field_I[var2][var0].field_a = false;
              field_I[var2][var0].field_b = false;
              field_I[var2][var0].field_S = false;
              field_I[var2][var0].field_U = -1;
              HighscoreAndContactSupport.field_d.spawnDebrisBetweenPoints((var0 - 1) * 32, var2 * 32, false, var0 * 32, var2 * 32);
              DelimitedTextField.field_r = DelimitedTextField.field_r + 10;
              ProgressMessageDialog.field_sb = ProgressMessageDialog.field_sb - 10;
              var1 = 1;
            }
          }
          if (var1 != 0) {
            MarkerSlider.playMineSound(21, 30);
          }
        }
        var0Lifetime1 = ClientException.field_d / 32 - field_W;
        var1Lifetime1 = (640 + ClientException.field_d) / 32 + field_M;
        if (var0Lifetime1 < 1) {
          var0Lifetime1 = 1;
        }
        if (var1Lifetime1 > field_t - 2) {
          var1Lifetime1 = field_t - 2;
        }
        if (var0Lifetime1 < 24) {
          for (var2Lifetime1 = 0; var2Lifetime1 < 32; var2Lifetime1++) {
            var3_int = var2Lifetime1 - 16;
            if (var3_int < 0) {
              var3_int = -var3_int;
            }
            var4 = var3_int / 2 + 1;
            for (var5 = 0; var5 < 24; var5++) {
              var6 = var5;
              if (var6 <= var4) {
                if (var6 >= var3_int / 2 &&
                  var3_int != 0) {
                  field_I[var2Lifetime1][var6].field_b = true;
                  if (AchievementPopupEntry.field_o == 1) {
                    field_I[var2Lifetime1][var6].field_v = true;
                  }
                } else {
                  field_I[var2Lifetime1][var6].field_b = false;
                }
                field_I[var2Lifetime1][var6].field_a = true;
                field_I[var2Lifetime1][var6].field_U = -1;
                field_I[var2Lifetime1][var6].field_S = false;
                field_I[var2Lifetime1][var6].field_r = 0;
                if (var3_int == 0) {
                  field_I[var2Lifetime1][var6].field_a = false;
                  field_I[var2Lifetime1][var6].field_E = false;
                  field_I[var2Lifetime1][var6].field_b = false;
                  field_I[var2Lifetime1][var6].field_v = false;
                }
              }
            }
          }
        }
        if (field_T == 0) {
          var2_ref_ea = MineTile.getHiddenRelicSprite();
          var3_intLifetime1 = var2_ref_ea.field_x / 32;
          var4Lifetime1 = var2_ref_ea.field_A / 32;
          for (var5Lifetime1 = field_o; var5Lifetime1 < field_o + var3_intLifetime1; var5Lifetime1++) {
            for (var6Lifetime1 = field_f; var6Lifetime1 < field_f + var4Lifetime1; var6Lifetime1++) {
              if (var5Lifetime1 == NanoFrameTimer.field_k &&
                var6Lifetime1 == SavedDataWriteRequest.field_t) {
                DelimitedTextRecord.unlockMineAchievement(22, 233, 3);
              }
            }
          }
        }
        MineTile.diffuseHeatAcrossTiles(var0Lifetime1, var1Lifetime1);
        MineTile.applyTileHeatingAndCooling(var0Lifetime1, var1Lifetime1);
        for (var2Lifetime2 = var0Lifetime1; var2Lifetime2 <= var1Lifetime1; var2Lifetime2++) {
          if (var2Lifetime2 < SavedDataWriteRequest.field_t + 16) {
            for (var3_intLifetime2 = 1; var3_intLifetime2 <= 30; var3_intLifetime2++) {
              if (!field_I[var3_intLifetime2][var2Lifetime2].field_a) {
                if (field_I[var3_intLifetime2][var2Lifetime2].field_S) {
                  field_I[var3_intLifetime2][var2Lifetime2].field_S = false;
                }
                if (field_I[var3_intLifetime2][var2Lifetime2].field_U >= 0) {
                  SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 63)] = new MineEntity(var3_intLifetime2, var2Lifetime2, field_I[var3_intLifetime2][var2Lifetime2].field_U);
                  field_I[var3_intLifetime2][var2Lifetime2].field_U = -1;
                }
              }
              field_I[var3_intLifetime2][var2Lifetime2].field_s = -1;
              if (!MineTile.hasWaterAtTileOffset(var3_intLifetime2, var2Lifetime2, 1, 1)) {
                field_I[var3_intLifetime2][var2Lifetime2].field_s = -2;
              }
              if (field_I[var3_intLifetime2][var2Lifetime2].field_a) {
                field_I[var3_intLifetime2][var2Lifetime2].field_s = -3;
              }
              if (!MouseWheelInput.field_b &&
                field_I[var3_intLifetime2][var2Lifetime2].field_U == 3) {
                field_O.fillTileGasRow(7, 0, var2Lifetime2, var3_intLifetime2);
              } else {
                if (field_I[var3_intLifetime2][var2Lifetime2].field_U == 5) {
                  for (var4Lifetime2 = var3_intLifetime2 - 1; var4Lifetime2 <= var3_intLifetime2 + 1; var4Lifetime2++) {
                    for (var5Lifetime2 = var2Lifetime2 - 1; var5Lifetime2 <= var2Lifetime2 + 1; var5Lifetime2++) {
                      field_I[var4Lifetime2][var5Lifetime2].field_A = true;
                    }
                  }
                }
              }
              if (!MembershipExpansionPanel.field_i) {
                if (field_I[var3_intLifetime2][var2Lifetime2].field_i <= 0) {
                  field_I[var3_intLifetime2][var2Lifetime2].field_i = 0;
                } else {
                  dupTemp$0 = field_I[var3_intLifetime2][var2Lifetime2];
                  dupTemp$0.field_i = dupTemp$0.field_i - 1;
                  if (BeveledFrameFactory.field_b &&
                    field_I[var3_intLifetime2][var2Lifetime2].field_i > 160) {
                    var4Lifetime2Lifetime1 = NanoFrameTimer.field_k - var3_intLifetime2;
                    var5Lifetime2Lifetime1 = SavedDataWriteRequest.field_t - var2Lifetime2;
                    if (var4Lifetime2Lifetime1 * var4Lifetime2Lifetime1 + var5Lifetime2Lifetime1 * var5Lifetime2Lifetime1 < 40) {
                      if (!field_I[var3_intLifetime2][var2Lifetime2].field_a) {
                        if (!ByteStorage.isMineHintShownOrSaved(0, 11764) &&
                          field_O.hasGasAtSubtile(-62, var3_intLifetime2 << 2, var2Lifetime2 << 2) &&
                          field_O.getGasTrailIntensity(-126, var2Lifetime2 << 2, var3_intLifetime2 << 2) > 50) {
                          MineHintAndSpriteState.queueMineHintIfEligible(true, 0, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                        }
                        if (AchievementPopupEntry.field_o == 1) {
                          if (!ByteStorage.isMineHintShownOrSaved(24, 11764)) {
                            if (field_I[var3_intLifetime2][var2Lifetime2].field_A) {
                              if (MineTile.hasWaterAtTileOffset(var3_intLifetime2, var2Lifetime2, 1, 1)) {
                                MineHintAndSpriteState.queueMineHintIfEligible(true, 24, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                                if (!ByteStorage.isMineHintShownOrSaved(30, 11764) &&
                                  field_O.hasOilInTile(var2Lifetime2, 2, var3_intLifetime2)) {
                                  MineHintAndSpriteState.queueMineHintIfEligible(true, 30, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                                }
                              } else {
                                if (!ByteStorage.isMineHintShownOrSaved(30, 11764) &&
                                  field_O.hasOilInTile(var2Lifetime2, 2, var3_intLifetime2)) {
                                  MineHintAndSpriteState.queueMineHintIfEligible(true, 30, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                                }
                              }
                            } else {
                              if (!ByteStorage.isMineHintShownOrSaved(30, 11764) &&
                                field_O.hasOilInTile(var2Lifetime2, 2, var3_intLifetime2)) {
                                MineHintAndSpriteState.queueMineHintIfEligible(true, 30, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                              }
                            }
                          } else {
                            if (!ByteStorage.isMineHintShownOrSaved(30, 11764) &&
                              field_O.hasOilInTile(var2Lifetime2, 2, var3_intLifetime2)) {
                              MineHintAndSpriteState.queueMineHintIfEligible(true, 30, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                            }
                          }
                          if (!ByteStorage.isMineHintShownOrSaved(34, 11764) &&
                            field_O.hasBurningOilInTile(var3_intLifetime2, var2Lifetime2, (byte) 76)) {
                            MineHintAndSpriteState.queueMineHintIfEligible(true, 34, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                          }
                        }
                      }
                      if (field_I[var3_intLifetime2][var2Lifetime2].field_U >= 0) {
                        if (!ByteStorage.isMineHintShownOrSaved(5, 11764)) {
                          if (field_I[var3_intLifetime2][var2Lifetime2].field_b) {
                            MineHintAndSpriteState.queueMineHintIfEligible(true, 5, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                            if (field_I[var3_intLifetime2][var2Lifetime2].field_U < 3 &&
                              ByteStorage.isMineHintShownOrSaved(8, 11764)) {
                              MineHintAndSpriteState.queueMineHintIfEligible(true, 3, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                            }
                          } else {
                            if (field_I[var3_intLifetime2][var2Lifetime2].field_U < 3 &&
                              ByteStorage.isMineHintShownOrSaved(8, 11764)) {
                              MineHintAndSpriteState.queueMineHintIfEligible(true, 3, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                            }
                          }
                        } else {
                          if (field_I[var3_intLifetime2][var2Lifetime2].field_U < 3 &&
                            ByteStorage.isMineHintShownOrSaved(8, 11764)) {
                            MineHintAndSpriteState.queueMineHintIfEligible(true, 3, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                          }
                        }
                        if (field_I[var3_intLifetime2][var2Lifetime2].field_U == 3) {
                          MineHintAndSpriteState.queueMineHintIfEligible(true, 18, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                        }
                        if (field_I[var3_intLifetime2][var2Lifetime2].field_U == 4) {
                          MineHintAndSpriteState.queueMineHintIfEligible(true, 20, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                        }
                        if (field_I[var3_intLifetime2][var2Lifetime2].field_U == 5) {
                          MineHintAndSpriteState.queueMineHintIfEligible(true, 19, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                          if (field_I[var3_intLifetime2][var2Lifetime2].field_a &&
                            field_I[var3_intLifetime2][var2Lifetime2].field_E) {
                            MineHintAndSpriteState.queueMineHintIfEligible(true, 27, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                          }
                        } else {
                          if (field_I[var3_intLifetime2][var2Lifetime2].field_a &&
                            field_I[var3_intLifetime2][var2Lifetime2].field_E) {
                            MineHintAndSpriteState.queueMineHintIfEligible(true, 27, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                          }
                        }
                      } else {
                        if (field_I[var3_intLifetime2][var2Lifetime2].field_a &&
                          field_I[var3_intLifetime2][var2Lifetime2].field_E) {
                          MineHintAndSpriteState.queueMineHintIfEligible(true, 27, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                        }
                      }
                      if (field_I[var3_intLifetime2][var2Lifetime2].field_a &&
                        field_I[var3_intLifetime2][var2Lifetime2].field_v &&
                        var2Lifetime2 > 12) {
                        MineHintAndSpriteState.queueMineHintIfEligible(true, 33, var2Lifetime2 * 32, var3_intLifetime2 * 32);
                      }
                    }
                  }
                }
              }
              var4_ref_je = field_I[var3_intLifetime2][var2Lifetime2];
              if (var4_ref_je.field_i > 128) {
                var4_ref_je.field_V = true;
              }
              regionExit1: {
                if (var4_ref_je.field_e) {
                  if (!var4_ref_je.field_a &&
                    !MineTile.hasWaterAtTileOffset(var3_intLifetime2, var2Lifetime2, 1, 1)) {
                    if (!(var4_ref_je.field_i >= 80)) {
                      var4_ref_je.field_i = 80;
                    }
                    break regionExit1;
                  }
                  var4_ref_je.field_e = false;
                }
              }
              var5_ref_je = field_I[var3_intLifetime2][var2Lifetime2 - 1];
              MineTile.revealNeighborsOfOpenTile(var3_intLifetime2, var2Lifetime2, var4_ref_je, var5_ref_je);
              if (var2Lifetime2 < 6) {
                var4_ref_je.field_i = 255;
              }
              MineTile.spreadTileIllumination(var3_intLifetime2, var2Lifetime2, var4_ref_je);
              MineTile.updateFallingRockTile(var3_intLifetime2, var2Lifetime2, var4_ref_je);
            }
          }
        }
        MineTile.relocateTrappedWaterToOpenTiles(var0Lifetime1, var1Lifetime1);
        MineTile.spreadFreeziumChill(var0Lifetime1, var1Lifetime1);
        for (var2Lifetime3 = var0Lifetime1; var2Lifetime3 <= var1Lifetime1; var2Lifetime3++) {
          if (var2Lifetime3 < SavedDataWriteRequest.field_t + 16) {
            for (var3_intLifetime3 = 1; var3_intLifetime3 <= 30; var3_intLifetime3++) {
            }
          }
        }
        if (field_u >= field_N[AchievementPopupEntry.field_o] &&
          !field_J) {
          field_O.tickLavaAndHeatDamage(true, field_I);
        }
        field_O.tickOilAndCombustion(var1Lifetime1, true, field_I, var0Lifetime1);
        field_O.tickWaterAndGas(var1Lifetime1, -29, var0Lifetime1, field_I);
        field_W = 0;
        field_M = 0;
        var4Lifetime3 = 0;
        stackIn_185_0 = (AchievementPopupEntry.field_o != 0) ? 0 : 1;
        var5Lifetime3 = stackIn_185_0;
        for (var6Lifetime2 = 0; var6Lifetime2 < field_t; var6Lifetime2++) {
          var2Lifetime4 = 0;
          for (var7 = 0; var7 < 32; var7++) {
            var3 = PlaceSilverOreEditorTool.field_e[var7][var6Lifetime2];
            if (!var3.field_V) {
              if (MineTile.getLavaLevelAtTileOffset(var7, var6Lifetime2, 1, 1) > 0) {
                var2Lifetime4++;
                if (field_H > var6Lifetime2 - 2) {
                  field_H = field_H - 1;
                }
              }
            } else {
              if (var6Lifetime2 > var4Lifetime3) {
                var4Lifetime3 = var6Lifetime2;
              }
              var8 = 0;
              if (var3.field_a) {
                var8 = 11184810;
              }
              if (var3.field_b) {
                var8 = 6710886;
              }
              if (var5Lifetime3 != 0 &&
                MineTile.hasGasAtTileOffset(var7, var6Lifetime2, 1, 1)) {
                var8 = 65280;
              }
              if (MineTile.hasWaterAtTileOffset(var7, var6Lifetime2, 1, 1)) {
                var8 = 255;
              }
              var9 = MineTile.getLavaLevelAtTileOffset(var7, var6Lifetime2, 1, 1);
              if (var9 > 0) {
                var8 = 16711680;
                var2Lifetime4++;
                if (field_H > var6Lifetime2 - 2) {
                  field_H = field_H - 1;
                }
              }
              if (var9 > 4) {
                var8 = 16776960;
              }
              if (var9 > 8) {
                var8 = 16777215;
              }
              if (var3.field_U > -1) {
                var8 = 16777215;
              }
              SoftwareRasterizer.plotAdditive(var7, var6Lifetime2 + 32, var8);
            }
          }
          if (var2Lifetime4 >= 16 &&
            field_t > var6Lifetime2 + 4 &&
            var6Lifetime2 > SavedDataWriteRequest.field_t + 14) {
            field_t = field_t - 1;
          }
        }
    }

    private final static void spawnCreaturesForDepthBand(int param0) {
        int var1;
        int var2;
        MineDepthProfile var3;
        int var4;
        int var5;
        int var1Lifetime1;
        int var2Lifetime1;
        var1 = (int)(Math.random() * 27.0) + 2;
        var2 = (int)(Math.random() * 19.0) + param0 + 2;
        field_I[var1][var2].field_a = false;
        field_I[var1][var2].field_b = false;
        if (var1 > 1 &&
          field_I[var1 - 1][var2].field_b) {
          field_I[var1 - 1][var2].field_b = false;
        }
        if (var1 < 31 &&
          field_I[var1 + 1][var2].field_b) {
          field_I[var1 + 1][var2].field_b = false;
        }
        var3 = WidgetStyleProperties.getMineDepthProfile(AchievementPopupEntry.field_o, -1, field_u);
        var4 = 9;
        if (var3.field_h) {
          var4 = 19;
          field_O.fillTileWithWater(var1, 4, var2);
        }
        SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 64)] = new MineEntity(var1, var2, var4);
        SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 62)] = new MineEntity(var1, var2, (int)(12.0 + Math.random() * 3.0));
        if (var3.field_g) {
          var1Lifetime1 = (int)(Math.random() * 27.0) + 2;
          var2Lifetime1 = (int)(Math.random() * 19.0) + param0 + 2;
          var5 = EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 107);
          if (SocketArchiveNetworkClient.field_p[var5] == null) {
            SocketArchiveNetworkClient.field_p[var5] = new MineEntity(var1Lifetime1, var2Lifetime1, 21);
          }
          field_I[var1Lifetime1][var2Lifetime1].field_a = false;
          field_I[var1Lifetime1][var2Lifetime1].field_b = false;
          field_I[var1Lifetime1][var2Lifetime1].field_E = false;
          field_I[var1Lifetime1][var2Lifetime1].field_v = false;
          if (var1Lifetime1 > 1) {
            field_I[var1Lifetime1 - 1][var2Lifetime1].field_b = false;
            field_I[var1Lifetime1 - 1][var2Lifetime1].field_a = false;
            field_I[var1Lifetime1 - 1][var2Lifetime1].field_E = false;
            field_I[var1Lifetime1 - 1][var2Lifetime1].field_v = false;
          }
          if (var1Lifetime1 < 31) {
            field_I[var1Lifetime1 + 1][var2Lifetime1].field_b = false;
            field_I[var1Lifetime1 + 1][var2Lifetime1].field_a = false;
            field_I[var1Lifetime1 + 1][var2Lifetime1].field_E = false;
            field_I[var1Lifetime1 + 1][var2Lifetime1].field_v = false;
          }
          field_O.fillTileWithWater(var1Lifetime1, 4, var2Lifetime1);
        }
    }

    final boolean isSolidTile() {
        if (this.field_a) {
          return true;
        }
        if (!this.field_b) {
          return false;
        }
        return true;
    }

    private MineTile() {
        this.resetTileForGeneration();
    }

    static {
        field_X = "TVie: ";
        field_j = new Sprite[2][];
        field_z = new Sprite[4][];
        field_K = new int[]{0, 1, 2, 0, 2, 1, 0, 1, 0, 2};
        field_x = new Sprite[2][];
        field_p = new Sprite[2][];
        field_N = new int[]{20, 31};
        field_d = new Sprite[2][];
        field_t = 0;
        field_P = new Sprite[2][];
        field_R = new Sprite[2][];
        field_h = new int[][]{new int[]{8421504, 13744249, 10976325, 8011818, 4340751, 7170907}, new int[]{16777215, 15202815, 12119039, 7196662, 11849706, 6330319}};
    }
}
