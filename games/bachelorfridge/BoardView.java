/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class BoardView {
    private Sprite field_l;
    int field_d;
    ArenaTheme field_k;
    private Sprite field_c;
    private Sprite field_E;
    private Sprite field_g;
    BoardEdgeTile[][] field_j;
    private Sprite field_x;
    private Sprite field_n;
    private Sprite field_C;
    int field_s;
    private int[][] field_G;
    int field_B;
    private Sprite field_u;
    private Sprite field_H;
    BattleScreen field_i;
    private Sprite field_o;
    int field_r;
    BoardTile[][] field_I;
    int field_a;
    int field_z;
    int field_h;
    private Sprite field_f;
    Sprite field_p;
    int field_q;
    static int field_t;
    int field_F;
    private Sprite field_A;
    Sprite field_y;
    int field_b;
    private CreatureActor[] field_e;
    private Sprite field_m;
    private int[] field_v;
    private Sprite[] field_w;

    private final void projectTileToScreen(IntPoint param0, int param1, int param2, int param3) {
        try {
          param0.setCoordinates(-1, 64 * (param3 - param1) + this.field_b, this.field_B + (param1 + param3) * 32);
          if (param2 != -3613) {
            this.drawUnoccupiedFlag(11, 13);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "jo.P(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final void projectCreatureToScreen(int param0, IntPoint param1, CreatureActor param2) {
        if (param2 == null) {
          return;
        }
        this.projectFixedPointToScreen(param1, (param2.field_s.tileY << 16) + param2.field_r, param2.field_o + (param2.field_s.tileX << 16), -58);
        if (param0 > -109) {
          return;
        }
        try {
          param1.field_a = param1.field_a - param2.field_k;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "jo.G(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    private final void drawPulsingTileOutline(int param0, IntPoint param1) {
        this.field_u.drawWithOpacity(param1.field_c + 1, 1 + param1.field_a, 64);
        int var3_int = this.field_i.field_L >> 2;
        int var4 = this.field_v[this.field_i.field_L % 128 < 64 ? this.field_i.field_L % 128 : 127 - this.field_i.field_L % 128];
        int var5 = 255;
        var3_int = TutorialLesson.drawDashedLine(5, param1.field_c + 64, var4, -1 + param1.field_a, 128 + param1.field_c, 12175, var3_int, param1.field_a + 32, var5);
        var3_int = TutorialLesson.drawDashedLine(5, 128 + param1.field_c, var4, 32 + param1.field_a, param1.field_c + 64, 12175, var3_int, param1.field_a + 64, var5);
        var3_int = TutorialLesson.drawDashedLine(5, 64 + param1.field_c, var4, param1.field_a + 64, param1.field_c, 12175, var3_int, param1.field_a + 32, var5);
        var3_int = TutorialLesson.drawDashedLine(5, param1.field_c, var4, param1.field_a + 32, param1.field_c + 64, 12175, var3_int, param1.field_a, var5);
        var3_int = TutorialLesson.drawDashedLine(5, 64 + param1.field_c, var4, 1 + (-1 + param1.field_a), -1 + param1.field_c + 128, param0 - 13268, var3_int, param1.field_a + 32, var5);
        var3_int += 2;
        var3_int = TutorialLesson.drawDashedLine(5, -1 + (param1.field_c + 128), var4, param1.field_a + 32, param1.field_c + 64, 12175, var3_int, -1 + param1.field_a + 64, var5);
        var3_int = TutorialLesson.drawDashedLine(5, 64 + param1.field_c, var4, 64 + (param1.field_a - 1), 1 + param1.field_c, param0 ^ 19692, var3_int, param1.field_a + 32, var5);
        var3_int += 2;
        var3_int = TutorialLesson.drawDashedLine(5, param1.field_c + 1, var4, param1.field_a + 32, 64 + param1.field_c, 12175, var3_int, 1 + param1.field_a, var5);
        var3_int = TutorialLesson.drawDashedLine(5, 64 + param1.field_c, var4, -1 + param1.field_a + 2, -2 + (128 + param1.field_c), param0 ^ 19692, var3_int, 32 + param1.field_a, var5);
        var3_int += 4;
        var3_int = TutorialLesson.drawDashedLine(5, 128 + param1.field_c - 2, var4, param1.field_a + 32, 64 + param1.field_c, 12175, var3_int, param1.field_a + 62, var5);
        if (param0 != 25443) {
          return;
        }
        try {
          var3_int = TutorialLesson.drawDashedLine(5, param1.field_c + 64, var4, -2 + (64 + param1.field_a), param1.field_c + 2, 12175, var3_int, 32 + param1.field_a, var5);
          var3_int += 4;
          var3_int = TutorialLesson.drawDashedLine(5, param1.field_c + 2, var4, 32 + param1.field_a, 64 + param1.field_c, 12175, var3_int, 2 + param1.field_a, var5);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "jo.K(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final IntPoint getCreatureScreenPosition(byte param0, CreatureActor param1) {
        RuntimeException var3 = null;
        IntPoint stackIn_2_0 = null;
        IntPoint stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 77) {
            stackIn_2_0 = (IntPoint) null;
            return stackIn_2_0;
          }
          this.projectCreatureToScreen(-114, ShoppingBagTutorialLesson.field_l, param1);
          stackIn_4_0 = ShoppingBagTutorialLesson.field_l;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("jo.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final void drawOwnedTerrainMarker(int param0, int param1, int param2, int param3, int param4) {
        int var8 = 0;
        int var6;
        int var10;
        int[][] var13;
        int[] var14;
        var10 = BachelorFridge.field_y;
        if (this.field_I[param2][param4].terrain == 20) {
          var6 = -1;
          var13 = this.field_i.field_h.field_i;
          for (var8 = 0; var8 < var13.length; var8++) {
            var14 = var13[var8];
            if (~var14[0] == ~param2 &&
              var14[1] == param4) {
              var6 = var14[2];
            }
          }
          if (-1 != var6) {
            this.field_p.drawGrayRampTinted(param1, param3, this.field_i.getTeamColor(var6, 2271));
          }
        }
        if (param0 != -1) {
          this.field_p = (Sprite) null;
        }
        this.field_i.getTerrainAt(-18254, param4, param2);
    }

    private final void drawAttackAreaAtRange(int param0, boolean param1, int param2, int param3, int param4, int param5, int param6) {
        int var10;
        int var11;
        int var12;
        int var13;
        int var15;
        int var16;
        int var17;
        int var18;
        int var19;
        int var20;
        IntPoint var28;
        IntPoint var29;
        int[][] var30;
        int[][] var31;
        int var15Lifetime1;
        int var16Lifetime1;
        var19 = BachelorFridge.field_y;
        param3--;
        var30 = BoardTileDropAnimation.buildMoveAreaMask(1, param2, param0);
        var10 = 17;
        var11 = 17;
        var12 = var10 - 1 >> 1;
        var13 = -1 + var11 >> 1;
        if (!param1) {
          this.field_r = 120;
        }
        var31 = new int[var10][var11];
        for (var15 = 0; var10 > var15; var15++) {
          for (var16 = 0; var11 > var16; var16++) {
            if (var30[var15][var16] == 1) {
              var31[var15][var16] = 1;
            }
          }
        }
        for (var15Lifetime1 = 0; var15Lifetime1 < var10; var15Lifetime1++) {
          var20 = 0;
          var16Lifetime1 = var20;
          while (var11 > var20) {
            boolean decompiledFrameRemainder0 = true;
            if (var31[var15Lifetime1][var20] != 0) {
              var17 = param4 + var15Lifetime1 - var12;
              var18 = var20 - var13 + param5;
              if (param0 != 1) {
                if (param0 != 3) {
                  if (param0 == 4) {
                    var17 = var17 + param3;
                  } else {
                    if (param0 != 2) {
                      if ((!(var17 < 0)) &&
                        (!(var18 < 0)) &&
                        (!(this.field_a <= var17)) &&
                        (!(var18 >= this.field_z))) {
                        var28 = this.getTileScreenPosition(var18, (byte) -108, var17);
                        this.field_g.drawWithOpacity(1 + var28.field_c, 1 + var28.field_a, 128 - param6 * 20);
                      }
                      decompiledFrameRemainder0 = false;
                    }
                    else {
                      var17 = var17 - param3;
                    }
                  }
                } else {
                  var18 = var18 + param3;
                }
              } else {
                var18 = var18 - param3;
              }
              if ((decompiledFrameRemainder0) && (var17 >= 0 &&
                var18 >= 0 &&
                this.field_a > var17 &&
                var18 < this.field_z)) {
                var29 = this.getTileScreenPosition(var18, (byte) -108, var17);
                this.field_g.drawWithOpacity(1 + var29.field_c, 1 + var29.field_a, 128 - param6 * 20);
              }
            }
            var20++;
          }
        }
    }

    private final void drawQueuedAttackOverlay(int param0, int param1, boolean param2, CreatureOrder param3) {
        int var9 = 0;
        RuntimeException stackIn_54_0 = null;
        StringBuilder stackIn_54_1 = null;
        String stackIn_55_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        AttackOrder var6 = null;
        BattleCreature var7 = null;
        int var8 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        IntPoint var21 = null;
        IntPoint var24 = null;
        int[][] var29 = null;
        int[][] var30 = null;
        int var12Lifetime1;
        int var13Lifetime1;
        int var15Lifetime1;
        int var15Lifetime2;
        int var16Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        var19 = BachelorFridge.field_y;
        try {
          if (param0 != -64) {
            this.clampBoardOrigin((byte) 70);
          }
          if (param3 instanceof AttackOrder) {
            var6 = (AttackOrder) (param3);
            var7 = this.field_i.field_G[var6.creature.field_f].field_s;
            CreaturePartAnimationReference.findMoveDefinitionById(param0 - 60, var6.moveId);
            var21 = new IntPoint(this.getTileScreenPosition(var7.tileY, (byte) -96, var7.tileX));
            if (!param2) {
              return;
            }
            var8 = (5 - param1) * 4;
            for (var9 = -44; var9 < 44; var9++) {
              var10 = (int)Math.sqrt((double)(1936 - var9 * var9));
              var11 = var10 / 2;
              var12 = var10 * var8 / 44;
              var13 = var9 + 64 + var21.field_c;
              var14 = 32 + var21.field_a;
              SoftwareRasterizer.addVerticalLine(var13, 0, var14 - var11, 65793 * var12);
              if (0 != var11) {
                for (var15 = -var11; var15 <= var11; var15++) {
                  SoftwareRasterizer.addPixel(var13, var14 + var15, var12 * 131329, (var11 - var15 << 8) / (2 * var11));
                }
              }
            }
            var29 = BoardTileDropAnimation.buildMoveAreaMask(param0 ^ -63, var7.getAttackShape(125, var6.moveId), var6.field_j);
            var10Lifetime1 = 17;
            var11Lifetime1 = 17;
            var12Lifetime1 = -1 + var10Lifetime1 >> 1;
            var13Lifetime1 = -1 + var11Lifetime1 >> 1;
            var30 = new int[var10Lifetime1][var11Lifetime1];
            for (var15Lifetime1 = 0; var15Lifetime1 < var10Lifetime1; var15Lifetime1++) {
              for (var16 = 0; var16 < var11Lifetime1; var16++) {
                if (1 == var29[var15Lifetime1][var16]) {
                  var30[var15Lifetime1][var16] = 1;
                }
              }
            }
            for (var15Lifetime2 = 0; var15Lifetime2 < var10Lifetime1; var15Lifetime2++) {
              var20 = 0;
              var16Lifetime1 = var20;
              while (var11Lifetime1 > var20) {
                if (var30[var15Lifetime2][var20] != 0) {
                  var17 = var7.tileX - var12Lifetime1 + var15Lifetime2;
                  var18 = var7.tileY - var13Lifetime1 + var20;
                  if (var6.field_j == 1) {
                    var18 = var18 - var6.field_k;
                  } else {
                    if (var6.field_j == 3) {
                      var18 = var18 + var6.field_k;
                    } else {
                      if (4 == var6.field_j) {
                        var17 = var17 + var6.field_k;
                      } else {
                        if (var6.field_j == 2) {
                          var17 = var17 - var6.field_k;
                        }
                      }
                    }
                  }
                  if (0 <= var17 &&
                    var18 >= 0 &&
                    this.field_a > var17 &&
                    var18 < this.field_z) {
                    var24 = this.getTileScreenPosition(var18, (byte) 106, var17);
                    this.field_g.drawWithOpacity(var24.field_c, var24.field_a, -(param1 * 10) + 64);
                  }
                }
                var20++;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_54_0 = var5;
          stackIn_54_1 = new StringBuilder().append("jo.NA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_55_2 = "null";
          } else {
            stackIn_55_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_54_0), ((StringBuilder) (Object) stackIn_54_1).append(stackIn_55_2).append(')').toString());
        }
    }

    private final void drawTiledBackground(IntPoint param0, int param1) {
        int var4 = 0;
        int var3_int = 0;
        int var5 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var5 = BachelorFridge.field_y;
        try {
          var3_int = -1;
          if (param1 != 1) {
            this.buildTileOverlaySprites((byte) 26);
          }
          while (1 > var3_int) {
            for (var4 = -1; var4 < 2; var4++) {
              ArenaOverlaySpriteAndLabelState.field_b.drawOpaque(ZombiesSpecial.positiveModulo(ArenaOverlaySpriteAndLabelState.field_b.field_q, param1 ^ 1816304478, this.field_b) + var3_int * ArenaOverlaySpriteAndLabelState.field_b.field_q, ZombiesSpecial.positiveModulo(ArenaOverlaySpriteAndLabelState.field_b.field_p, 1816304479, this.field_B) + var4 * ArenaOverlaySpriteAndLabelState.field_b.field_p);
            }
            var3_int++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("jo.N(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void rebuildInitialTerrainCornerMasks(boolean param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        IntPoint var6;
        int var7;
        int var2Lifetime1;
        int var3Lifetime1;
        var5 = BachelorFridge.field_y;
        for (var2 = 0; 2 + this.field_a > var2; var2++) {
          for (var3 = 0; var3 < this.field_z + 2; var3++) {
            this.field_j[var2][var3].terrain = 0;
          }
        }
        for (var2Lifetime1 = 0; this.field_a + 1 > var2Lifetime1; var2Lifetime1++) {
          var7 = 0;
          var3Lifetime1 = var7;
          while (this.field_z + 1 > var7) {
            var4 = 0;
            if (var2Lifetime1 < this.field_a) {
              if (this.field_z > var7) {
                if (this.field_I[var2Lifetime1][var7].field_i) {
                  var4 += 4;
                  if (this.field_z > var7 &&
                    var2Lifetime1 > 0 &&
                    this.field_I[-1 + var2Lifetime1][var7].field_i) {
                    var4 += 8;
                  }
                } else {
                  if (this.field_z > var7 &&
                    var2Lifetime1 > 0 &&
                    this.field_I[-1 + var2Lifetime1][var7].field_i) {
                    var4 += 8;
                  }
                }
              } else {
                if (this.field_z > var7 &&
                  var2Lifetime1 > 0 &&
                  this.field_I[-1 + var2Lifetime1][var7].field_i) {
                  var4 += 8;
                }
              }
            } else {
              if (this.field_z > var7 &&
                var2Lifetime1 > 0 &&
                this.field_I[-1 + var2Lifetime1][var7].field_i) {
                var4 += 8;
              }
            }
            if (var2Lifetime1 > 0) {
              if (var7 > 0) {
                if (this.field_I[-1 + var2Lifetime1][-1 + var7].field_i) {
                  var4++;
                }
                if (this.field_a > var2Lifetime1 &&
                  var7 > 0 &&
                  this.field_I[var2Lifetime1][-1 + var7].field_i) {
                  var4 += 2;
                }
              } else {
                if (this.field_a > var2Lifetime1 &&
                  var7 > 0 &&
                  this.field_I[var2Lifetime1][-1 + var7].field_i) {
                  var4 += 2;
                }
              }
            } else {
              if (this.field_a > var2Lifetime1 &&
                var7 > 0 &&
                this.field_I[var2Lifetime1][-1 + var7].field_i) {
                var4 += 2;
              }
            }
            if (var4 > 0) {
              this.field_j[var2Lifetime1][var7].terrain = 1;
              this.field_j[var2Lifetime1][var7].field_k = var4;
              if ((var7 + var2Lifetime1) % 2 == 1) {
                this.field_j[var2Lifetime1][var7].field_o = true;
              }
            }
            var7++;
          }
        }
        if (!param0) {
          var6 = (IntPoint) null;
          this.drawTargetMarker(false, (IntPoint) null, 63);
        }
    }

    private final void drawPulsingAreaGlow(int param0, int param1, int param2, int param3, int param4, byte param5) {
        int var7 = 0;
        IntPoint var9 = null;
        IntPoint var15 = null;
        IntPoint var16 = null;
        IntPoint var17 = null;
        IntPoint var18 = null;
        int var8 = 0;
        int var10 = BachelorFridge.field_y;
        int var8Lifetime1;
        int var8Lifetime2;
        int var8Lifetime3;
        int var8Lifetime4;
        param0 = param0 * (160 + (RadialSelectorPainter.sampleFixedPointSine(ResourceArchive.field_b << 7, (byte) 58) >> 11));
        param0 = param0 >> 8;
        for (var7 = param3; var7 < param2; var7++) {
          for (var8 = param1; var8 < param4; var8++) {
            var9 = this.getTileScreenPosition(var8, (byte) -119, var7);
            this.field_A.drawAdditive(var9.field_c, var9.field_a, param0);
          }
        }
        IntPoint var11 = this.getTileScreenPosition(param4, (byte) -102, param2);
        this.field_E.drawAdditive(2 + var11.field_c, var11.field_a, param0);
        this.field_E.flipVertically();
        IntPoint var12 = this.getTileScreenPosition(param1 - 1, (byte) -117, -1 + param3);
        this.field_E.drawAdditive(2 + var12.field_c, var12.field_a, param0);
        this.field_E.flipVertically();
        IntPoint var13 = this.getTileScreenPosition(param4, (byte) -128, -1 + param3);
        this.field_l.drawAdditive(var13.field_c + 2, var13.field_a, param0);
        this.field_l.flipHorizontal();
        IntPoint var14 = this.getTileScreenPosition(param1 - 1, (byte) -111, param2);
        this.field_l.drawAdditive(var14.field_c, var14.field_a, param0);
        this.field_l.flipHorizontal();
        for (var8Lifetime1 = param1; param4 > var8Lifetime1; var8Lifetime1++) {
          var15 = this.getTileScreenPosition(var8Lifetime1, (byte) -122, param2);
          this.field_H.drawAdditive(var15.field_c, -1 + var15.field_a, param0);
        }
        this.field_H.flipHorizontal();
        for (var8Lifetime2 = param3; var8Lifetime2 < param2; var8Lifetime2++) {
          var16 = this.getTileScreenPosition(param4, (byte) 106, var8Lifetime2);
          this.field_H.drawAdditive(var16.field_c, var16.field_a, param0);
        }
        this.field_H.flipVertically();
        if (param5 != -106) {
          return;
        }
        for (var8Lifetime3 = param1; param4 > var8Lifetime3; var8Lifetime3++) {
          var17 = this.getTileScreenPosition(var8Lifetime3, (byte) -101, -1 + param3);
          this.field_H.drawAdditive(var17.field_c, var17.field_a, param0);
        }
        this.field_H.flipHorizontal();
        for (var8Lifetime4 = param3; var8Lifetime4 < param2; var8Lifetime4++) {
          var18 = this.getTileScreenPosition(-1 + param1, (byte) 62, var8Lifetime4);
          this.field_H.drawAdditive(var18.field_c, 1 + var18.field_a, param0);
        }
        this.field_H.flipVertically();
    }

    private final void drawControlTileAnimation(int param0, byte param1, int param2) {
        int var11 = 0;
        int var4;
        IntPoint var5;
        double var6;
        int var8;
        int var9;
        int var13;
        CreatureActor var14;
        int[][] var21;
        int[] var22;
        var13 = BachelorFridge.field_y;
        var4 = -1;
        var5 = this.getTileScreenPosition(param2, (byte) 115, param0);
        var6 = 1.5707963267948966 + 0.5 * ((double)((param2 * param0 << 2) + this.field_i.field_L) / 80.0);
        var8 = (int)(Math.sin(0.5 * ((double)(this.field_i.field_L + (param0 * param2 << 2)) / 80.0)) * 32.0);
        var9 = (int)(Math.cos(0.5 * ((double)(this.field_i.field_L + (param0 * param2 << 2)) / 80.0)) * 15.0);
        var21 = this.field_i.field_h.field_i;
        for (var11 = 0; var11 < var21.length; var11++) {
          var22 = var21[var11];
          if (param0 == var22[0] &&
            var22[1] == param2) {
            var4 = var22[2];
          }
        }
        if (param1 != 80) {
          var14 = (CreatureActor) null;
          this.projectCreatureToScreen(-31, (IntPoint) null, (CreatureActor) null);
        }
        if (-1 != var4) {
          this.field_o.drawGrayRampTinted(var5.field_c, var5.field_a, this.field_i.getTeamColor(var4, 2271));
          if (var9 < 0) {
            if (var6 % 3.141592653589793 > 2.0943951023931953) {
              SleepAnimation.field_y[(this.field_i.field_L >> 3) % 5 + 10].drawTinted(var5.field_c + 64 - (18 - var8), -18 + var5.field_a + 32 + var9, this.field_i.getTeamColor(var4, 2271));
            } else {
              if (!(1.0471975511965976 < var6 % 3.141592653589793)) {
                SleepAnimation.field_y[5 + (this.field_i.field_L >> 3) % 5].drawTinted(var8 + 46 + var5.field_c, var9 + var5.field_a + 14, this.field_i.getTeamColor(var4, 2271));
              } else {
                SleepAnimation.field_y[(this.field_i.field_L >> 3) % 5].drawTinted(var8 - 18 + (var5.field_c + 64), var9 + (-18 + (32 + var5.field_a)), this.field_i.getTeamColor(var4, param1 ^ 2191));
              }
            }
          } else {
            if (!(2.0943951023931953 < var6 % 3.141592653589793)) {
              if (1.0471975511965976 < var6 % 3.141592653589793) {
                PlayerContextMenu.field_h[(this.field_i.field_L >> 3) % 5].drawTinted(-18 + (var5.field_c + (64 + var8)), var9 + (var5.field_a + 14), this.field_i.getTeamColor(var4, 2271));
              } else {
                PlayerContextMenu.field_h[(this.field_i.field_L >> 3) % 5 + 10].drawTinted(var5.field_c + 64 + (-18 + var8), 32 + var5.field_a + (-18 + var9), this.field_i.getTeamColor(var4, 2271));
              }
            } else {
              PlayerContextMenu.field_h[(this.field_i.field_L >> 3) % 5 + 5].drawTinted(var8 + 64 + var5.field_c - 18, var9 + (-18 + (32 + var5.field_a)), this.field_i.getTeamColor(var4, 2271));
            }
          }
        } else {
          if (var9 < 0) {
            if (var6 % 3.141592653589793 > 2.0943951023931953) {
              SleepAnimation.field_y[10 + (this.field_i.field_L >> 3) % 5].draw(-18 + (var5.field_c + 64 + var8), var9 - 18 + (32 + var5.field_a));
            } else {
              if (!(var6 % 3.141592653589793 > 1.0471975511965976)) {
                SleepAnimation.field_y[5 + (this.field_i.field_L >> 3) % 5].draw(-18 + var5.field_c + 64 + var8, var5.field_a + 14 + var9);
              } else {
                SleepAnimation.field_y[(this.field_i.field_L >> 3) % 5].draw(var8 + (var5.field_c + 64) - 18, var5.field_a + 14 + var9);
              }
            }
          } else {
            if (!(var6 % 3.141592653589793 > 2.0943951023931953)) {
              if (!(1.0471975511965976 < var6 % 3.141592653589793)) {
                PlayerContextMenu.field_h[(this.field_i.field_L >> 3) % 5 + 10].draw(var8 + 64 + var5.field_c - 18, var9 + (var5.field_a + 14));
              } else {
                PlayerContextMenu.field_h[(this.field_i.field_L >> 3) % 5].draw(var8 - 18 + (64 + var5.field_c), var9 + var5.field_a + 32 - 18);
              }
            } else {
              PlayerContextMenu.field_h[(this.field_i.field_L >> 3) % 5 + 5].draw(64 + (var5.field_c - 18 + var8), var9 + (var5.field_a + 32 - 18));
            }
          }
        }
    }

    private final void drawCreaturesAndStatusOverlays(byte param0, IntPoint param1) {
        int var4 = 0;
        int stackIn_37_0 = 0;
        int stackIn_38_1 = 0;
        RuntimeException stackIn_66_0 = null;
        StringBuilder stackIn_66_1 = null;
        String stackIn_67_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        CreatureActor var5 = null;
        BattleCreature var6 = null;
        int var7_int = 0;
        FloatingNotice var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        double var12 = 0.0;
        double var14_double = 0.0;
        int var14 = 0;
        int var16 = 0;
        IntPoint var17 = null;
        CreatureActor[] var18 = null;
        IntPoint var19 = null;
        int var14Lifetime1;
        var16 = BachelorFridge.field_y;
        try {
          if (param0 >= -93) {
            return;
          }
          if (this.field_i.field_P != null) {
            var17 = this.getTileScreenPosition(this.field_i.field_P.field_s.tileY, (byte) 49, this.field_i.field_P.field_s.tileX);
            param1 = var17;
            this.drawPulsingTileOutline(25443, var17);
            this.field_n.drawScaledAdditive(var17.field_c + 2, var17.field_a - 40 - 12, 32 + this.field_n.field_q, 32 + this.field_n.field_p, 192);
          }
          var18 = this.field_e;
          for (var4 = 0; var4 < var18.length; var4++) {
            var5 = var18[var4];
            if (var5 != null && (!this.field_i.field_h.tiles[var5.field_s.tileX][var5.field_s.tileY].field_d ||
              this.field_i.field_n == var5.field_s.ownerIndex)) {
              var6 = var5.field_s;
              var19 = this.getCreatureScreenPosition((byte) 106, var5);
              param1 = var19;
              if (!var5.field_s.isDown(126)) {
                if (39 == var6.statusId) {
                  BuffVendorAnimation.field_C.draw(var19.field_c, var19.field_a - 64);
                } else {
                  if (var6.statusId == 2) {
                    EmailUpdateMessages.field_a[(this.field_i.field_L >> 2) % 4 + 8].draw(42 + var19.field_c, var19.field_a - 42);
                  } else {
                    if (29 != var6.statusId) {
                      if (var6.statusId == 1) {
                        EmailUpdateMessages.field_a[(this.field_i.field_L >> 2) % 4 + 4].draw(42 + var19.field_c, -42 + var19.field_a);
                      } else {
                        if (var6.statusId != 12) {
                          if (var6.statusId == 37) {
                            EmailUpdateMessages.field_a[(this.field_i.field_L >> 2) % 4 + 16].draw(42 + var19.field_c, -42 + var19.field_a);
                          }
                        } else {
                          EmailUpdateMessages.field_a[12 + (this.field_i.field_L >> 2) % 4].draw(var19.field_c + 42, -42 + var19.field_a);
                        }
                      }
                    } else {
                      EmailUpdateMessages.field_a[(this.field_i.field_L >> 2) % 4 + 0].draw(var19.field_c + 42, -42 + var19.field_a);
                    }
                  }
                }
              }
              this.drawCreatureWithShadowAndEffects(16429, var5, var19);
              if (var5.field_j > 0) {
                var7_int = 50;
                var8 = var19.field_c + (128 - var7_int >> 1);
                var9 = var19.field_a - 14;
                var10 = (int)((double)var5.field_j / (double)var6.field_t * 100.0);
                SoftwareRasterizer.fillCircle(-14 + var8, var9, 13, 65793);
                CircleSectorRasterizer.fillCircularSector(var10, 13574, 14.199999809265137f, var8 - 14, this.field_i.getTeamColor(var6.ownerIndex, 2271), var9);
                var11 = var6.field_t / 10;
                var12 = 6.283185307179586 / (double)var11;
                var14_double = 0.0;
                while (var11 >= 0) {
                  SoftwareRasterizer.drawLine(var8 - 14, var9, (int)((long)(-14 + var8) + Math.round(13.0 * Math.sin(var14_double))), (int)(-Math.round(Math.cos(var14_double) * 13.0) + (long)var9), 65793);
                  var14_double = var14_double + var12;
                  var11--;
                }
                OrbitingCreatureHighlight.field_g.draw(-28 + var8, var9 - 14);
                if (this.field_i.findQueuedCreatureOrder(var5, true) != null &&
                  var5.field_s.ownerIndex == this.field_i.field_n) {
                  CreatureActor.field_h.drawCentred("" + var6.field_v, -16 + var8 + 2, -26 + (30 + var9), 2 + var6.ownerIndex, -1);
                  var14 = this.field_i.findQueuedCreatureOrder(var5, true).moveId;
                  stackIn_37_0 = var9 - 15;
                  if (this.field_i.field_L % 128 >= 64) {
                    stackIn_38_1 = -(this.field_i.field_L % 128) + 127;
                  } else {
                    stackIn_38_1 = this.field_i.field_L % 128;
                  }
                  BagAndTileDropSprites.drawFoodDefinitionIcon(stackIn_37_0, stackIn_38_1 * 4, -29 + var8, var14, -60);
                } else {
                  CreatureActor.field_h.drawCentred("" + var6.field_v, var8 + 2 - 16, var9 + 30 - 26, var6.ownerIndex + 2, -1);
                }
                if (this.field_i.field_h.field_o == 3 &&
                  var6.isCarryingFlag((byte) 85)) {
                  var14Lifetime1 = (int)(15.0 * Math.cos(0.5 * ((double)(this.field_i.field_L + (var6.tileX * var6.tileY << 2)) / 40.0)));
                  IncomingAnimation.field_v[(this.field_i.field_L >> 2) % 2].draw(72 + var19.field_c, var14Lifetime1 + (var19.field_a - 32));
                }
                if (var5.field_s.statusId != 0 &&
                  LobbyActionMenu.field_zb[var5.field_s.statusId].field_i != -1) {
                  FridgeRoutePlanner.field_k.draw(15 + var19.field_c, var19.field_a + 2);
                  ResizableModalDialog.field_M[LobbyActionMenu.field_zb[var5.field_s.statusId].field_i].draw(var19.field_c + 17, var19.field_a + 4);
                }
                if (!var5.field_s.isDown(-89)) {
                  if (var5.field_s.statusId == 39) {
                    DelegatingCanvas.field_c.drawWithOpacity(var19.field_c, var19.field_a - 64, 192);
                  } else {
                    if (var5.field_s.statusId == 2) {
                      SoftwareRasterizer.setClip(var19.field_c + 42, var19.field_a - 28, var19.field_c + 88, var19.field_a);
                      EmailUpdateMessages.field_a[(this.field_i.field_L >> 2) % 4 + 8].draw(42 + var19.field_c, var19.field_a - 42);
                      SoftwareRasterizer.resetClip();
                    } else {
                      if (var5.field_s.statusId == 29) {
                        SoftwareRasterizer.setClip(42 + var19.field_c, -28 + var19.field_a, 88 + var19.field_c, var19.field_a);
                        EmailUpdateMessages.field_a[0 + (this.field_i.field_L >> 2) % 4].draw(var19.field_c + 42, -42 + var19.field_a);
                        SoftwareRasterizer.resetClip();
                      } else {
                        if (1 == var5.field_s.statusId) {
                          SoftwareRasterizer.setClip(var19.field_c + 42, -28 + var19.field_a, var19.field_c + 88, var19.field_a);
                          EmailUpdateMessages.field_a[(this.field_i.field_L >> 2) % 4 + 4].draw(var19.field_c + 42, -42 + var19.field_a);
                          SoftwareRasterizer.resetClip();
                        } else {
                          if (var5.field_s.statusId == 12) {
                            SoftwareRasterizer.setClip(var19.field_c + 42, -28 + var19.field_a, 88 + var19.field_c, var19.field_a);
                            EmailUpdateMessages.field_a[(this.field_i.field_L >> 2) % 4 + 12].draw(42 + var19.field_c, -42 + var19.field_a);
                            SoftwareRasterizer.resetClip();
                          } else {
                            if (var5.field_s.statusId == 37) {
                              SoftwareRasterizer.setClip(var19.field_c + 42, var19.field_a - 28, var19.field_c + 88, var19.field_a);
                              EmailUpdateMessages.field_a[(this.field_i.field_L >> 2) % 4 + 16].draw(42 + var19.field_c, -42 + var19.field_a);
                              SoftwareRasterizer.resetClip();
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
              var7 = (FloatingNotice) (var5.field_t.beginForward((byte) 90));
              while (var7 != null) {
                var7.drawAt(-40 + var19.field_a + 32, var19.field_c + 64, false);
                var7 = (FloatingNotice) (var5.field_t.nextForward(0));
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_66_0 = var3;
          stackIn_66_1 = new StringBuilder().append("jo.EA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_67_2 = "null";
          } else {
            stackIn_67_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_66_0), ((StringBuilder) (Object) stackIn_66_1).append(stackIn_67_2).append(')').toString());
        }
    }

    private final void drawMoveOrderPath(boolean param0, CreatureOrder param1) {
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        CreatureActor var4 = null;
        BattleCreature var5 = null;
        int var6 = 0;
        int var7 = 0;
        IntPoint var8 = null;
        IntPoint var9 = null;
        int var10 = 0;
        MoveOrder var11 = null;
        MoveOrder var12 = null;
        var10 = BachelorFridge.field_y;
        try {
          if (param1 instanceof MoveOrder) {
            var11 = (MoveOrder) (param1);
            var12 = var11;
            var4 = this.field_i.field_G[var11.creature.field_f];
            var5 = var4.field_s;
            var6 = var12.field_l;
            var7 = var12.field_i;
            var8 = new IntPoint(this.getTileScreenPosition(var5.tileY, (byte) 36, var5.tileX));
            if (3 != var7) {
              if (var7 != 1) {
                if (var7 != 2) {
                  if (var7 != 4) {
                    var9 = new IntPoint(this.getTileScreenPosition(var5.tileY, (byte) 86, var5.tileX));
                  } else {
                    var9 = this.getTileScreenPosition(var5.tileY, (byte) -89, var5.tileX + var6);
                  }
                } else {
                  var9 = this.getTileScreenPosition(var5.tileY, (byte) -90, -var6 + var5.tileX);
                }
              } else {
                var9 = this.getTileScreenPosition(-var6 + var5.tileY, (byte) -105, var5.tileX);
              }
            } else {
              var9 = this.getTileScreenPosition(var6 + var5.tileY, (byte) 120, var5.tileX);
            }
            this.drawMovementArrow(var5, var8, -32, var9, var7);
          }
          if (!param0) {
            this.drawUnoccupiedFlag(-107, -63);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_18_0 = var3;
          stackIn_18_1 = new StringBuilder().append("jo.U(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final void panBoardBy(int param0, int param1, int param2) {
        if (param2 != 2962) {
          this.field_E = (Sprite) null;
        }
        this.field_B = this.field_B + param1;
        this.field_b = this.field_b + param0;
        this.clampBoardOrigin((byte) -97);
    }

    final void rebuildCreatureDrawOrder(int param0) {
        int var5 = 0;
        int var8 = 0;
        int[] var2;
        int var3;
        CreatureActor[][] var4;
        CreatureActor[] var6;
        CreatureActor[] var7;
        CreatureActor var9;
        int var10;
        int[] var11;
        int[] var12;
        int[] var13;
        int[] var14;
        int[] var15;
        var10 = BachelorFridge.field_y;
        this.field_e = new CreatureActor[7 * this.field_i.field_h.playerCount];
        var14 = new int[7 * this.field_i.field_h.playerCount];
        var12 = var14;
        var11 = var12;
        var15 = var11;
        var13 = var15;
        var2 = var13;
        if (param0 != -22048) {
          this.field_m = (Sprite) null;
        }
        ArrayOperations.fillInts(var11, 0, var14.length, 2147483646);
        var3 = 0;
        var4 = this.field_i.field_o;
        for (var5 = 0; var4.length > var5; var5++) {
          var6 = var4[var5];
          if (var6 != null) {
            var7 = var6;
            for (var8 = 0; var7.length > var8; var8++) {
              var9 = var7[var8];
              if (var9 != null) {
                this.field_e[var3] = var9;
                var2[var3] = var9.field_s.tileX + var9.field_s.tileY;
                if (var9.field_s.isDown(-122)) {
                  var2[var3] = var2[var3] - 1;
                }
                var3++;
              }
            }
          }
        }
        IncomingSpecial.sortObjectsByIntKeyWithIntGuard(this.field_e, 101, var15);
    }

    private final void drawTargetMarker(boolean param0, IntPoint param1, int param2) {
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          if (this.field_q != -1 &&
            -1 != this.field_r) {
            param1 = this.getTileScreenPosition(this.field_r, (byte) -97, this.field_q);
            if (param0) {
              SetFriendlyEffect.field_k.drawGrayRampTinted(22 + param1.field_c, 10 + param1.field_a, 65376);
            } else {
              SetFriendlyEffect.field_k.drawGrayRampTinted(param1.field_c + 22, param1.field_a + 10, 16711680);
            }
            if (param2 != 18503) {
              this.centerBoardOnTile((byte) -63, -5, -59);
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_11_0 = var4;
          stackIn_11_1 = new StringBuilder().append("jo.JA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(')').toString());
        }
    }

    final IntPoint getFixedPointScreenPosition(boolean param0, int param1, int param2) {
        if (param0) {
          this.field_H = (Sprite) null;
        }
        this.projectFixedPointToScreen(ShoppingBagTutorialLesson.field_l, param1, param2, -80);
        return ShoppingBagTutorialLesson.field_l;
    }

    private final void projectFixedPointToScreen(IntPoint param0, int param1, int param2, int param3) {
        try {
          param0.setCoordinates(-1, ((-param1 + param2) * 128 >> 17) + this.field_b, (64 * (param2 + param1) >> 17) + this.field_B);
          if (param3 > -47) {
            this.field_n = (Sprite) null;
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "jo.V(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void setBoardOrigin(int param0, int param1, boolean param2, byte param3) {
        this.field_b = param0;
        if (param3 != -71) {
          return;
        }
        this.field_B = param1;
        if (param2) {
          this.clampBoardOrigin((byte) 38);
        }
    }

    private final void drawCreatureWithShadowAndEffects(int param0, CreatureActor param1, IntPoint param2) {
        int stackIn_19_0 = 0;
        int stackIn_35_0 = 0;
        RuntimeException stackIn_49_0 = null;
        StringBuilder stackIn_49_1 = null;
        String stackIn_50_2 = null;
        StringBuilder stackIn_52_1 = null;
        String stackIn_53_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        BattleCreature var8 = null;
        CreatureSpriteRenderer var9 = null;
        float var10 = 0.0f;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        Sprite var14 = null;
        Sprite var15 = null;
        int var16 = 0;
        Sprite var17 = null;
        Object var18 = null;
        CreatureStatusVisual var19 = null;
        CreatureStatusVisual var19Lifetime1;
        int var11Lifetime1;
        var18 = null;
        var16 = BachelorFridge.field_y;
        try {
          if (!param1.field_s.field_A &&
            0 >= param1.field_j) {
            return;
          }
          if (this.field_i.field_h.tiles[param1.field_s.tileX][param1.field_s.tileY].terrain == 21 &&
            param1.field_s.isDown(124)) {
            return;
          }
          if (this.field_i.field_h.tiles[param1.field_s.tileX][param1.field_s.tileY].field_d &&
            this.field_i.field_n != param1.field_s.ownerIndex) {
            return;
          }
          var4_int = param2.field_c - 12;
          var5 = -90 + param2.field_a;
          var6 = 48;
          var7 = 32;
          var8 = param1.field_s;
          var9 = param1.field_f;
          var10 = param1.getHoverBlend((byte) -121);
          if (0.0f != var10) {
            var11 = (int)((float)(RadialSelectorPainter.sampleFixedPointSine(50 * ResourceArchive.field_b, (byte) 104) + 65536) * var10);
            var5 = var5 - (int)(var10 * 30.0f);
            var6 = var6 - (var11 * 6 >> 16);
            var7 = var7 - (var11 * 4 >> 16);
            var5 = var5 - (var11 * 4 >> 16);
          }
          if (param1.field_k > 0) {
            if (15 <= param1.field_k) {
              stackIn_19_0 = 15;
            } else {
              stackIn_19_0 = param1.field_k;
            }
            var11Lifetime1 = stackIn_19_0;
            var6 = var6 - (3 * var11Lifetime1 >> 1);
            var7 = var7 - (2 * var11Lifetime1 >> 1);
          }
          if (param0 != 16429) {
            return;
          }
          var19 = (CreatureStatusVisual) (param1.field_n.beginForward((byte) 90));
          while (var19 != null) {
            var19.drawStatusGroundLayer(120 + var5, 76 + var4_int, (byte) -34);
            var19 = (CreatureStatusVisual) (param1.field_n.nextForward(0));
          }
          if (0 < var6 &&
            var7 > 0) {
            ScaledSpriteRasterizer.drawScaledSprite(this.field_y, param2.field_c + 64 - (var6 >> 1), -(var7 >> 1) + param2.field_a - (-param1.field_k - 24), var6, var7);
          }
          if (var8.field_s != 1) {
            stackIn_35_0 = (var8.field_s == 4) ? 1 : 0;
          } else {
            stackIn_35_0 = 1;
          }
          var12 = stackIn_35_0;
          if (param1.field_p == 0) {
            var9.drawCreature(var12 != 0, false, 2048, 2048, 0, -49, 255, var4_int, var5);
          } else {
            var13 = param1.field_p;
            if (var13 < 0) {
              var13 = -var13;
            }
            var13 = AlternateUsernameCredentials.field_i.field_p * (var13 - 128) >> 8;
            var14 = var9.composeAndGetAnimatedSprite(param0 ^ 16465);
            if (var12 != 0) {
              var14.flipHorizontal();
            }
            var17 = ArrayWidgetContainer.buildFramedSprite(this.field_k.field_b[93], 8533, var14, -60 + var13, 0);
            var15 = AlternateUsernameCredentials.field_i;
            AlternateUsernameCredentials.field_i = var17;
            var9.drawCreatureSpriteForTransform(0, 2048, 2048, (byte) 123, false, 255, var5, var4_int);
            AlternateUsernameCredentials.field_i = var15;
          }
          var19Lifetime1 = (CreatureStatusVisual) (param1.field_n.beginForward((byte) 90));
          while (var19Lifetime1 != null) {
            var19Lifetime1.drawStatusOverheadLayer(120 + var5, (byte) 72, 76 + var4_int);
            var19Lifetime1 = (CreatureStatusVisual) (param1.field_n.nextForward(0));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_49_0 = var4;
          stackIn_49_1 = new StringBuilder().append("jo.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_50_2 = "null";
          } else {
            stackIn_50_2 = "{...}";
          }
          stackIn_52_1 = ((StringBuilder) (Object) stackIn_49_1).append(stackIn_50_2).append(',');
          if (param2 == null) {
            stackIn_53_2 = "null";
          } else {
            stackIn_53_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_49_0), ((StringBuilder) (Object) stackIn_52_1).append(stackIn_53_2).append(')').toString());
        }
    }

    private final void drawUnoccupiedFlag(int param0, int param1) {
        int var3;
        int var4;
        int var5;
        IntPoint var6;
        int var7;
        int var8;
        var3 = this.field_i.field_h.field_c[param0][0];
        var5 = -101 % ((18 - param1) / 36);
        var4 = this.field_i.field_h.field_c[param0][1];
        if (-1 == var3) {
          return;
        }
        if (-1 != var4 &&
          this.field_i.field_h.width > var3 &&
          this.field_i.field_h.height > var4) {
          if (this.field_i.field_h.tiles[var3][var4].occupant != null) {
            return;
          }
          var6 = this.getTileScreenPosition(var4, (byte) -95, var3);
          var7 = (int)(Math.sin(0.5 * ((double)(this.field_i.field_L + (var4 * var3 << 2)) / 40.0)) * 30.0);
          var8 = (int)(Math.cos(0.5 * ((double)(this.field_i.field_L + (var3 * var4 << 2)) / 40.0)) * 15.0);
          if (var8 >= 0) {
            MatchingFieldValidator.field_k[(this.field_i.field_L >> 2) % 2].drawTinted(var6.field_c + 56 + var7, var8 + (var6.field_a - 16), this.field_i.getTeamColor(param0, 2271));
          } else {
            IncomingAnimation.field_v[(this.field_i.field_L >> 2) % 2].drawTinted(64 + var6.field_c - (8 - var7), var6.field_a + (-16 + var8), this.field_i.getTeamColor(param0, 2271));
          }
          return;
        }
    }

    private final void drawTerrainAreaGlows(int param0) {
        int var4 = 0;
        int var5 = 0;
        int var2;
        int var3;
        BoardTile var6;
        int var13;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        var13 = BachelorFridge.field_y;
        if (param0 != 24731) {
          this.field_q = -41;
        }
        var2 = this.field_i.field_h.width;
        var3 = this.field_i.field_h.height;
        for (var4 = 0; var4 < var2; var4++) {
          for (var5 = 0; var3 > var5; var5++) {
            var6 = this.field_i.field_h.tiles[var4][var5];
            if (33 == var6.terrain) {
              var7 = 4 - var6.field_j;
              var8 = (2 + var6.field_j) * 32;
              var9 = var4 - var7;
              var10 = 1 + (var7 + var4);
              var11 = -var7 + var5;
              if (var11 < 0) {
                var11 = 0;
              }
              if (var2 < var10) {
                var10 = var2;
              }
              if (var9 < 0) {
                var9 = 0;
              }
              var12 = var7 + (var5 + 1);
              if (var3 < var12) {
                var12 = var3;
              }
              this.drawPulsingAreaGlow(var8, var11, var10, var9, var12, (byte) -106);
            }
          }
        }
    }

    private final void shadeSpriteByLinearDistance(int param0, byte param1, int param2, int param3, Sprite param4) {
        int var7 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        var13 = BachelorFridge.field_y;
        try {
          var6_int = 0;
          if (param1 >= -91) {
            this.field_e = (CreatureActor[]) null;
          }
          for (var7 = 0; var7 < param4.field_p; var7++) {
            var8 = 0;
            while (var8 < param4.field_q) {
              var9 = param4.field_v[var6_int];
              if (0 != var9) {
                var10 = param3 * var7 + (param0 + param2 * var8) >> 1;
                var10 = this.computeLightAttenuation(var10, -16079);
                if (var10 <= 0) {
                  param4.field_v[var6_int] = 0;
                } else {
                  var11 = 16711935 & var9;
                  var11 = var11 * var10;
                  var12 = var9 & 65280;
                  var12 = var12 * var10;
                  param4.field_v[var6_int] = MassPoisonSpecial.bitwiseOr(MissileLaunchTileReveal.bitwiseAnd(var12, 16711680), MissileLaunchTileReveal.bitwiseAnd(-16711936, var11)) >>> 8;
                }
              }
              var8++;
              var6_int++;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_19_0 = var6;
          stackIn_19_1 = new StringBuilder().append("jo.W(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    private final void drawMovementArrow(BattleCreature param0, IntPoint param1, int param2, IntPoint param3, int param4) {
        int var16 = 0;
        int var17 = 0;
        int stackIn_4_0 = 0;
        int stackIn_7_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_13_0 = 0;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        StringBuilder stackIn_46_1 = null;
        String stackIn_47_2 = null;
        StringBuilder stackIn_49_1 = null;
        String stackIn_50_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        var24 = BachelorFridge.field_y;
        try {
          var6_int = param1.field_c + 64;
          var7 = param1.field_a - param2;
          var8 = param3.field_c + 64;
          var9 = param3.field_a + 32;
          stackIn_4_0 = (var7 < var9) ? var7 : var9;
          var10 = stackIn_4_0 - 8;
          stackIn_7_0 = (var7 <= var9) ? var9 : var7;
          var11 = stackIn_7_0 + 8;
          stackIn_10_0 = (var8 > var6_int) ? var6_int : var8;
          var12 = stackIn_10_0 - 16;
          stackIn_13_0 = (var6_int <= var8) ? var8 : var6_int;
          var13 = stackIn_13_0 + 16;
          var14 = 1;
          var15 = 2;
          if (2 == param4) {
            var14 = -1;
            var15 = -2;
          } else {
            if (1 == param4) {
              var15 = -2;
            } else {
              if (param4 == 3) {
                var14 = -1;
              }
            }
          }
          for (var16 = var10; var11 > var16; var16++) {
            for (var17 = var12; var17 < var13; var17++) {
              var18 = (-var7 + var16) * var15 + var14 * (var17 - var6_int);
              var19 = var14 * (var17 - var6_int) - var15 * (-var7 + var16);
              var20 = (var8 - var6_int) * var14 + var15 * (var9 - var7);
              if (32 <= var18 &&
                var18 <= var20) {
                var21 = 16;
                if (var20 - 80 < var18) {
                  var21 = (var20 - var18) / 2;
                }
                var22 = 33023;
                if (var19 >= -var21 &&
                  var21 >= var19) {
                  var23 = (var18 << 7) / var20;
                  var23 += 32;
                  SoftwareRasterizer.addPixel(var17, var16, var22, var23);
                }
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_43_0 = var6;
          stackIn_43_1 = new StringBuilder().append("jo.CA(");
          if (param0 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          stackIn_46_1 = ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(',');
          if (param1 == null) {
            stackIn_47_2 = "null";
          } else {
            stackIn_47_2 = "{...}";
          }
          stackIn_49_1 = ((StringBuilder) (Object) stackIn_46_1).append(stackIn_47_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_50_2 = "null";
          } else {
            stackIn_50_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_49_1).append(stackIn_50_2).append(',').append(param4).append(')').toString());
        }
    }

    final void setClampedBoardOrigin(int param0, int param1, int param2) {
        this.field_b = param2;
        if (param0 <= 0) {
          this.field_G = (int[][]) null;
        }
        this.field_B = param1;
        this.clampBoardOrigin((byte) -96);
    }

    private final void buildTileOverlaySprites(byte param0) {
        int var3 = 0;
        int var4 = BachelorFridge.field_y;
        int var3Lifetime1;
        this.field_p = UiNode.buildGradientControlSprite((byte) 119, 3, 3, 127, 64);
        this.field_o = new Sprite(128, 64);
        this.field_o.bindAsRenderTarget();
        this.field_u = new Sprite(128, 64);
        this.field_u.bindAsRenderTarget();
        this.field_p.drawGrayRampTinted(0, 0, 33023);
        this.field_C = new Sprite(128, 64);
        this.field_C.bindAsRenderTarget();
        this.field_p.drawGrayRampTinted(0, 0, 16776960);
        this.field_m = new Sprite(128, 64);
        this.field_m.bindAsRenderTarget();
        this.field_p.drawGrayRampTinted(0, 0, 16777215);
        this.field_g = new Sprite(128, 64);
        this.field_g.bindAsRenderTarget();
        this.field_p.drawGrayRampTinted(0, 0, 16711680);
        this.field_f = new Sprite(128, 64);
        this.field_f.bindAsRenderTarget();
        this.field_p.drawGrayRampTinted(0, 0, 8454016);
        this.field_y = new Sprite(49, 49);
        int[] var5 = new int[256];
        int[] var10 = var5;
        for (var3 = 0; var3 < 256; var3++) {
          var5[var3] = 65793 * var3;
        }
        this.field_y.bindAsRenderTarget();
        SoftwareRasterizer.addRadialGlow(400, 400, 384, 128, var10);
        this.field_x = new Sprite(128, 64);
        this.field_x.bindAsRenderTarget();
        this.field_p.drawGrayRampTinted(0, 0, 2302755);
        this.field_c = new Sprite(128, 64);
        this.field_c.bindAsRenderTarget();
        this.field_p.drawGrayRampTinted(0, 0, 16711680);
        this.field_w = new Sprite[4];
        if (param0 != -124) {
          this.field_v = (int[]) null;
        }
        int var6 = 0;
        var3Lifetime1 = var6;
        while (var6 < 4) {
          this.field_w[var6] = new Sprite(128, 64);
          this.field_w[var6].bindAsRenderTarget();
          this.field_p.drawGrayRampTinted(0, 0, this.field_i.getTeamColor(var6, 2271));
          var6++;
        }
        this.field_n = new Sprite(84, 84);
        this.field_n.bindAsRenderTarget();
        SoftwareRasterizer.addRadialGlow(672, 672, 672, 128, var10);
        this.field_A = new Sprite(128, 64);
        this.field_A.bindAsRenderTarget();
        this.field_p.drawSilhouette(0, 0, 65280);
        this.field_H = this.field_A.copy();
        this.shadeSpriteByLinearDistance(-64, (byte) -115, 1, 2, this.field_H);
        this.field_E = this.field_A.copy();
        this.shadeSpriteByRadialDistance(64, -1, this.field_E, -64, 1, (byte) -127, 2, 2);
        this.field_l = this.field_A.copy();
        this.shadeSpriteByRadialDistance(192, -1, this.field_l, 64, -1, (byte) -100, 2, -2);
        ProgressDialog.field_U.setAsRasterTarget((byte) 126);
    }

    private final int computeLightAttenuation(int param0, int param1) {
        if (param1 != -16079) {
          this.field_r = -114;
        }
        return (int)(Math.pow(2.0, (double)((float)(-param0) / 10.239999771118164f)) * 256.0);
    }

    private final void shadeSpriteByRadialDistance(int param0, int param1, Sprite param2, int param3, int param4, byte param5, int param6, int param7) {
        int var10 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var9_int = 0;
        RuntimeException var9 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        var18 = BachelorFridge.field_y;
        try {
          var9_int = 0;
          if (param5 > -79) {
            return;
          }
          for (var10 = 0; param2.field_p > var10; var10++) {
            var11 = 0;
            while (param2.field_q > var11) {
              var12 = param2.field_v[var9_int];
              if (var12 != 0) {
                var13 = var10 * param7 + (param1 * var11 + param0);
                var14 = param4 * var11 + param3 + var10 * param6;
                var15 = (int)Math.sqrt((double)(var13 * var13 + var14 * var14)) >> 1;
                var15 = this.computeLightAttenuation(var15, -16079);
                if (var15 <= 0) {
                  param2.field_v[var9_int] = 0;
                } else {
                  var16 = 16711935 & var12;
                  var16 = var16 * var15;
                  var17 = 65280 & var12;
                  var17 = var17 * var15;
                  param2.field_v[var9_int] = MassPoisonSpecial.bitwiseOr(MissileLaunchTileReveal.bitwiseAnd(var17, 16711680), MissileLaunchTileReveal.bitwiseAnd(-16711936, var16)) >>> 8;
                }
              }
              var11++;
              var9_int++;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_19_0 = var9;
          stackIn_19_1 = new StringBuilder().append("jo.GA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    private final void clampBoardOrigin(byte param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        var3 = -16384 + 64 * this.field_b + (128 * this.field_B - 30720);
        var2 = var3;
        var4 = -4096 + this.field_B * 128 + (this.field_b * -64 + 20480) - 30720;
        if (0 < var2) {
          this.field_b = this.field_b - (var2 / 64 >> 1);
          this.field_B = this.field_B - (var2 / 128 >> 1);
        }
        var2Lifetime1 = var3 + 8192 * this.field_a;
        if (var2Lifetime1 < 0) {
          this.field_B = this.field_B - (var2Lifetime1 / 128 >> 1);
          this.field_b = this.field_b - (var2Lifetime1 / 64 >> 1);
        }
        var5 = 68 / ((-31 - param0) / 57);
        var2Lifetime2 = var4;
        if (var2Lifetime2 > 0) {
          this.field_b = this.field_b + (var2Lifetime2 / 64 >> 1);
          this.field_B = this.field_B - (var2Lifetime2 / 128 >> 1);
        }
        var2Lifetime3 = var4 + this.field_z * 8192;
        if (var2Lifetime3 < 0) {
          this.field_b = this.field_b + (var2Lifetime3 / 64 >> 1);
          this.field_B = this.field_B - (var2Lifetime3 / 128 >> 1);
        }
    }

    final void rebuildTerrainCornerMasks(int param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var4Lifetime1;
        int var4Lifetime2;
        var5 = BachelorFridge.field_y;
        for (var2 = 0; 2 + this.field_a > var2; var2++) {
          for (var3 = 0; var3 < 2 + this.field_z; var3++) {
            this.field_j[var2][var3].terrain = 0;
          }
        }
        for (var2Lifetime1 = 0; 1 + this.field_a > var2Lifetime1; var2Lifetime1++) {
          for (var3Lifetime1 = 0; var3Lifetime1 < 1 + this.field_z; var3Lifetime1++) {
            var4 = 0;
            if (var2Lifetime1 < this.field_a &&
              this.field_z > var3Lifetime1 &&
              this.field_I[var2Lifetime1][var3Lifetime1].field_i) {
              var4 += 4;
            }
            if (var3Lifetime1 < this.field_z &&
              var2Lifetime1 > 0 &&
              this.field_I[var2Lifetime1 - 1][var3Lifetime1].field_i) {
              var4 += 8;
            }
            if (0 < var2Lifetime1) {
              if (0 < var3Lifetime1) {
                if (this.field_I[-1 + var2Lifetime1][var3Lifetime1 - 1].field_i) {
                  var4++;
                }
                if (this.field_a > var2Lifetime1 &&
                  0 < var3Lifetime1 &&
                  this.field_I[var2Lifetime1][-1 + var3Lifetime1].field_i) {
                  var4 += 2;
                }
              } else {
                if (this.field_a > var2Lifetime1 &&
                  0 < var3Lifetime1 &&
                  this.field_I[var2Lifetime1][-1 + var3Lifetime1].field_i) {
                  var4 += 2;
                }
              }
            } else {
              if (this.field_a > var2Lifetime1 &&
                0 < var3Lifetime1 &&
                this.field_I[var2Lifetime1][-1 + var3Lifetime1].field_i) {
                var4 += 2;
              }
            }
            if (var4 > 0) {
              this.field_j[var2Lifetime1][var3Lifetime1].terrain = 1;
              this.field_j[var2Lifetime1][var3Lifetime1].field_k = var4;
            }
          }
        }
        if (param0 < 53) {
          this.buildTileOverlaySprites((byte) -3);
        }
        for (var2Lifetime2 = 0; var2Lifetime2 < this.field_a + 1; var2Lifetime2++) {
          for (var3Lifetime2 = 0; this.field_z + 1 > var3Lifetime2; var3Lifetime2++) {
            var4Lifetime1 = 0;
            if (this.field_a > var2Lifetime2) {
              if (this.field_z > var3Lifetime2) {
                if (29 == this.field_I[var2Lifetime2][var3Lifetime2].terrain) {
                  var4Lifetime1 += 4;
                  if (this.field_z > var3Lifetime2 &&
                    var2Lifetime2 > 0 &&
                    this.field_I[var2Lifetime2 - 1][var3Lifetime2].terrain == 29) {
                    var4Lifetime1 += 8;
                  }
                } else {
                  if (this.field_z > var3Lifetime2 &&
                    var2Lifetime2 > 0 &&
                    this.field_I[var2Lifetime2 - 1][var3Lifetime2].terrain == 29) {
                    var4Lifetime1 += 8;
                  }
                }
              } else {
                if (this.field_z > var3Lifetime2 &&
                  var2Lifetime2 > 0 &&
                  this.field_I[var2Lifetime2 - 1][var3Lifetime2].terrain == 29) {
                  var4Lifetime1 += 8;
                }
              }
            } else {
              if (this.field_z > var3Lifetime2 &&
                var2Lifetime2 > 0 &&
                this.field_I[var2Lifetime2 - 1][var3Lifetime2].terrain == 29) {
                var4Lifetime1 += 8;
              }
            }
            if (var2Lifetime2 > 0) {
              if (var3Lifetime2 > 0) {
                if (this.field_I[var2Lifetime2 - 1][-1 + var3Lifetime2].terrain == 29) {
                  var4Lifetime1++;
                }
                if (this.field_a > var2Lifetime2 &&
                  var3Lifetime2 > 0 &&
                  this.field_I[var2Lifetime2][-1 + var3Lifetime2].terrain == 29) {
                  var4Lifetime1 += 2;
                }
              } else {
                if (this.field_a > var2Lifetime2 &&
                  var3Lifetime2 > 0 &&
                  this.field_I[var2Lifetime2][-1 + var3Lifetime2].terrain == 29) {
                  var4Lifetime1 += 2;
                }
              }
            } else {
              if (this.field_a > var2Lifetime2 &&
                var3Lifetime2 > 0 &&
                this.field_I[var2Lifetime2][-1 + var3Lifetime2].terrain == 29) {
                var4Lifetime1 += 2;
              }
            }
            if (var4Lifetime1 > 0) {
              this.field_j[var2Lifetime2][var3Lifetime2].terrain = 29;
              this.field_j[var2Lifetime2][var3Lifetime2].field_k = var4Lifetime1;
            }
          }
        }
        for (var2Lifetime3 = 0; var2Lifetime3 < this.field_a + 1; var2Lifetime3++) {
          for (var3Lifetime3 = 0; var3Lifetime3 < 1 + this.field_z; var3Lifetime3++) {
            var4Lifetime2 = 0;
            if (var2Lifetime3 < this.field_a &&
              var3Lifetime3 < this.field_z &&
              this.field_I[var2Lifetime3][var3Lifetime3].terrain == 30) {
              var4Lifetime2 += 4;
            }
            if (var3Lifetime3 < this.field_z &&
              var2Lifetime3 > 0 &&
              this.field_I[var2Lifetime3 - 1][var3Lifetime3].terrain == 30) {
              var4Lifetime2 += 8;
            }
            if (var2Lifetime3 > 0 &&
              var3Lifetime3 > 0 &&
              30 == this.field_I[-1 + var2Lifetime3][-1 + var3Lifetime3].terrain) {
              var4Lifetime2++;
            }
            if (this.field_a > var2Lifetime3 &&
              var3Lifetime3 > 0 &&
              this.field_I[var2Lifetime3][-1 + var3Lifetime3].terrain == 30) {
              var4Lifetime2 += 2;
            }
            if (0 < var4Lifetime2) {
              this.field_j[var2Lifetime3][var3Lifetime3].terrain = 30;
              this.field_j[var2Lifetime3][var3Lifetime3].field_k = var4Lifetime2;
            }
          }
        }
    }

    final void centerBoardOnCreature(CreatureActor param0, int param1) {
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0 == null) {
            return;
          }
          var3_int = (param0.field_s.tileX << 16) + param0.field_o;
          var4 = (param0.field_s.tileY << 16) + param0.field_r;
          this.field_b = -(128 * (var3_int - var4) >> 17) + 256;
          this.field_B = 208 - ((var4 + var3_int) * 64 >> 17);
          this.field_B = this.field_B + param0.field_k;
          this.clampBoardOrigin((byte) -89);
          if (param1 < 87) {
            this.field_b = -9;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("jo.MA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void drawHoveredTileOutline(int param0, IntPoint param1) {
        RuntimeException runtimeException = null;
        int var3_int = 0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          param1 = this.getTileScreenPosition(this.field_r, (byte) -95, this.field_q);
          if (this.field_i.field_h.tiles[this.field_q][this.field_r].isTraversableTerrain(-97) &&
            !this.field_i.field_h.isFlagBaseTile((byte) -101, this.field_i.field_n, this.field_q, this.field_r)) {
            this.field_m.drawWithOpacity(param1.field_c + 1, param1.field_a + 1, 64);
          } else {
            this.field_g.drawWithOpacity(param1.field_c + 1, 1 + param1.field_a, 64);
          }
          var3_int = this.field_i.field_L >> 2;
          var4 = 16777215;
          var5 = 192;
          if (param0 != 2024848226) {
            this.field_w = (Sprite[]) null;
          }
          var3_int = TutorialLesson.drawDashedLine(5, 64 + param1.field_c, var4, -1 + param1.field_a, param1.field_c + 128, 12175, var3_int, param1.field_a + 32, var5);
          var3_int = TutorialLesson.drawDashedLine(5, 128 + param1.field_c, var4, param1.field_a + 32, 64 + param1.field_c, param0 - 2024836051, var3_int, param1.field_a + 64, var5);
          var3_int = TutorialLesson.drawDashedLine(5, param1.field_c + 64, var4, param1.field_a + 64, param1.field_c, param0 - 2024836051, var3_int, 32 + param1.field_a, var5);
          var3_int = TutorialLesson.drawDashedLine(5, param1.field_c, var4, param1.field_a + 32, param1.field_c + 64, 12175, var3_int, param1.field_a, var5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_10_0 = runtimeException;
          stackIn_10_1 = new StringBuilder().append("jo.IA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final void drawBoard(int param0) {
        Sprite[][] stackIn_67_0 = null;
        int stackIn_68_1 = 0;
        int stackIn_88_0 = 0;
        int stackIn_240_1 = 0;
        int stackIn_240_2 = 0;
        Object stackIn_241_0;
        boolean stackIn_241_3;
        int var2;
        int var3;
        int var4;
        int var5;
        IntPoint var6;
        int var7;
        int var8;
        CreatureOverlayEffect var8_ref_tia;
        int var9;
        int var10;
        int var11_int;
        BasicMoveDefinition var11;
        int var12;
        int var13;
        CreatureMovementDefinition var14_ref_tv;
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
        Object var24;
        IntPoint var25;
        IntPoint var27;
        IntPoint var28;
        IntPoint var29;
        IntPoint var30;
        IntPoint var31;
        IntPoint var34;
        IntPoint var35;
        CreatureActor var36;
        IntPoint var37;
        IntPoint var38;
        IntPoint var39;
        IntPoint var40;
        BattleCreature var41;
        IntPoint var42;
        IntPoint var43;
        IntPoint var44;
        IntPoint var45;
        Object var46;
        SpecialMoveDefinition var46_ref;
        CreatureOrder var47;
        IntPoint var48;
        IntPoint var49;
        IntPoint var50;
        int[] var57;
        int[][] var58;
        int[] var59;
        AnimationNode var60;
        int var7Lifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        int var7Lifetime4;
        int var7Lifetime5;
        int var8Lifetime1;
        int var8Lifetime2;
        int var8Lifetime3;
        int var8Lifetime4;
        int var8Lifetime5;
        int var8Lifetime6;
        int var8Lifetime7;
        int var8Lifetime8;
        int var8Lifetime9;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        int var9Lifetime4;
        int var10Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        int var15Lifetime1;
        int var16Lifetime1;
        int var17Lifetime1;
        var46 = null;
        var24 = null;
        var23 = BachelorFridge.field_y;
        var2 = 0;
        SoftwareRasterizer.fillRectangle(0, 0, 640, 480, 2434341);
        var3 = (int)(Math.sin(0.5 * ((double)this.field_i.field_L / 10.0)) * 5.0);
        var4 = 0;
        var5 = 0;
        if (param0 != -32095) {
          this.drawAttackAreaAtRange(-94, false, 99, 6, 27, -34, -41);
        }
        if (this.field_i.field_U > 0) {
          var5 = this.field_i.field_L % 128;
          var4 = this.field_i.field_L / 128 % (this.field_i.field_U + 1);
          var5 = (int)(Math.cos((double)var5 / 5.0 * 0.5) * 5.0);
        }
        var25 = this.getTileScreenPosition(this.field_r, (byte) 116, this.field_q);
        var6 = var25;
        this.drawTiledBackground(var25, param0 + 32096);
        this.drawArenaBorder(false, var25);
        for (var7 = 0; this.field_G.length > var7; var7++) {
          var57 = this.field_G[var7];
          var27 = this.getTileScreenPosition(var57[2], (byte) 120, var57[1]);
          var6 = var27;
          GameStartedAndIgnoreListState.field_d[var57[0]].draw(var27.field_c, var27.field_a);
        }
        if (this.field_d > 0) {
          var28 = this.getTileScreenPosition(-3, (byte) -97, (this.field_i.field_h.width >> 1) - 1);
          var6 = var28;
          QuickChatParameterType.field_b.draw(-42 + var28.field_c, -this.field_d + 106 + var28.field_a);
          var7Lifetime1 = var3;
          if (CreatureProfileDialog.field_p != -1) {
            var7Lifetime1 = -6 + (6 * CreatureProfileDialog.field_p / 640 + 6 * PointerYAndBoardTileState.field_m / 480);
          }
          PacketBuffer.field_f.draw(-16 + (var28.field_c + var7Lifetime1), var28.field_a - (-106 + this.field_d) + (var7Lifetime1 >> 1));
        }
        this.field_k.drawArenaBorder(this, param0 ^ 18776);
        this.field_k.drawArenaTerrain(this, (byte) 117);
        for (var7Lifetime2 = 0; this.field_a > var7Lifetime2; var7Lifetime2++) {
          for (var8 = 0; this.field_z > var8; var8++) {
            if (this.field_i.field_h.isAdjacentToFlagBase(var7Lifetime2, 120, this.field_i.field_n, var8) &&
              this.field_i.field_h.tiles[var7Lifetime2][var8].isTraversableTerrain(-111)) {
              var29 = this.getTileScreenPosition(var8, (byte) -98, var7Lifetime2);
              var6 = var29;
              this.field_w[this.field_i.field_n].drawWithOpacity(var29.field_c, var29.field_a, 64 - var3 * 10);
            }
          }
        }
        for (var7Lifetime3 = 0; this.field_a > var7Lifetime3; var7Lifetime3++) {
          for (var8Lifetime1 = 0; var8Lifetime1 < this.field_z; var8Lifetime1++) {
            if (this.field_I[var7Lifetime3][var8Lifetime1].terrain == 22) {
              var31 = this.getTileScreenPosition(var8Lifetime1, (byte) 65, var7Lifetime3);
              var6 = var31;
              if (this.field_i.field_h.field_E != 1) {
                if (this.field_i.field_h.field_E == 2) {
                  this.field_k.field_b[95].draw(var31.field_c, var31.field_a - 64);
                } else {
                  if (this.field_i.field_h.field_E == 0) {
                    this.field_k.field_b[95].draw(var31.field_c, var31.field_a - 64);
                  }
                }
              } else {
                this.field_k.field_b[95].draw(var31.field_c, var31.field_a - 64);
              }
            } else {
              if (39 == this.field_I[var7Lifetime3][var8Lifetime1].terrain) {
                var30 = this.getTileScreenPosition(var8Lifetime1, (byte) -90, var7Lifetime3);
                var6 = var30;
                RisingBeamAnimation.field_f[1].draw(var30.field_c + 32, var30.field_a - 32);
              }
            }
          }
        }
        if (this.field_i.field_h.field_o == 2) {
          var58 = this.field_i.field_h.field_i;
          for (var8Lifetime2 = 0; var8Lifetime2 < var58.length; var8Lifetime2++) {
            var59 = var58[var8Lifetime2];
            this.drawControlTileAnimation(var59[0], (byte) 80, var59[1]);
          }
        }
        for (var7Lifetime4 = 0; this.field_a > var7Lifetime4; var7Lifetime4++) {
          for (var8Lifetime3 = 0; var8Lifetime3 < this.field_z; var8Lifetime3++) {
            if (this.field_i.field_h.tiles[var7Lifetime4][var8Lifetime3].field_m &&
              !this.field_i.field_h.tiles[var7Lifetime4][var8Lifetime3].field_d) {
              var9 = BuffVendorAnimation.field_w[this.field_i.field_h.tiles[var7Lifetime4][var8Lifetime3].terrain].field_f;
              var34 = this.getTileScreenPosition(var8Lifetime3, (byte) -100, var7Lifetime4);
              var6 = var34;
              if (var9 != -1) {
                ScaledSpriteRasterizer.drawScaledSprite(this.field_y, 40 + var34.field_c, var34.field_a + 16, 38, 24);
                stackIn_67_0 = AppletPopupFrameState.field_m;
                if (var9 < 4) {
                  stackIn_68_1 = var9;
                } else {
                  stackIn_68_1 = var9 - 4;
                }
                ((Sprite) (Object) stackIn_67_0[stackIn_68_1][(this.field_i.field_L >> 2) % 25]).draw(44 + var34.field_c, -var3 + var34.field_a - 4);
              }
            }
          }
        }
        for (var7Lifetime5 = 0; var7Lifetime5 < this.field_z; var7Lifetime5++) {
          for (var8Lifetime4 = 0; this.field_a > var8Lifetime4; var8Lifetime4++) {
            var35 = this.getTileScreenPosition(var7Lifetime5, (byte) -100, var8Lifetime4);
            var6 = var35;
            if (null != this.field_i.field_D[var8Lifetime4][var7Lifetime5]) {
              this.field_i.field_D[var8Lifetime4][var7Lifetime5].drawTileEffectUnderlay(var35.field_a, 0, var35.field_c);
            }
          }
        }
        this.drawTerrainAreaGlows(24731);
        var36 = this.field_i.field_P;
        if (var36 != null &&
          this.field_i.field_l) {
          var8Lifetime5 = 1;
          var9Lifetime1 = 0;
          var10 = 0;
          var12 = 0;
          var11_int = 0;
          var13 = var36.field_s.getBaseMovementRange((byte) 122);
          var14_ref_tv = (CreatureMovementDefinition) (WhirlpoolDigest.field_e[this.field_i.field_Z.moveId]);
          if (AlphaWidgetContainer.isStandardTargetLayer((byte) 109, this.field_i.field_Z.moveId)) {
            var13 = var13 << 1;
            var13 = var13 + var14_ref_tv.field_l;
          }
          stackIn_88_0 = (var36.field_s.statusId != 32) ? 0 : 1;
          var15 = stackIn_88_0;
          var16 = var36.field_s.tileX;
          var17 = var36.field_s.tileY;
          if (var15 == 0 &&
            this.field_i.field_h.field_E == 0 &&
            !this.field_i.field_h.tiles[var16][var17].field_i) {
            var13 = var13 >> 1;
          }
          while (var8Lifetime5 < var13 + 1) {
            boolean decompiledFrameRemainder3 = true;
            if (var11_int == 0 &&
              var16 - var8Lifetime5 >= 0) {
              if (var15 == 0 && (!this.field_I[var16 - var8Lifetime5][var17].isTraversableTerrain(-53) ||
                this.field_i.field_h.isFlagBaseTile((byte) -98, this.field_i.field_n, -var8Lifetime5 + var16, var17))) {
                var11_int = 1;
              } else {
                var37 = this.getTileScreenPosition(var17, (byte) -100, var16 - var8Lifetime5);
                var6 = var37;
                this.field_u.drawWithOpacity(var37.field_c, var37.field_a, -(10 * var3) + 128);
                if (((-var8Lifetime5 + var16 == this.field_q)) &&
                  ((var17 == this.field_r))) {
                  var2 = 1;
                  this.drawTargetMarker(true, var37, 18503);
                }
              }
              decompiledFrameRemainder3 = false;
            }
            else {
              var11_int = 1;
            }
            boolean decompiledFrameRemainder2 = true;
            if (var9Lifetime1 == 0 &&
              -var8Lifetime5 + var17 >= 0) {
              if (var15 == 0 && (!this.field_I[var16][-var8Lifetime5 + var17].isTraversableTerrain(-30) ||
                this.field_i.field_h.isFlagBaseTile((byte) -127, this.field_i.field_n, var16, -var8Lifetime5 + var17))) {
                var9Lifetime1 = 1;
              } else {
                var38 = this.getTileScreenPosition(var17 - var8Lifetime5, (byte) -100, var16);
                var6 = var38;
                this.field_u.drawWithOpacity(var38.field_c, var38.field_a, 128 - 10 * var3);
                if (((this.field_q == var16)) &&
                  ((this.field_r == var17 - var8Lifetime5))) {
                  this.drawTargetMarker(true, var38, 18503);
                  var2 = 1;
                }
              }
              decompiledFrameRemainder2 = false;
            }
            else {
              var9Lifetime1 = 1;
            }
            boolean decompiledFrameRemainder1 = true;
            if (var12 == 0 &&
              -1 + this.field_a >= var8Lifetime5 + var16) {
              if (var15 == 0 && (!this.field_I[var16 + var8Lifetime5][var17].isTraversableTerrain(param0 + 32003) ||
                this.field_i.field_h.isFlagBaseTile((byte) -100, this.field_i.field_n, var8Lifetime5 + var16, var17))) {
                var12 = 1;
              } else {
                var39 = this.getTileScreenPosition(var17, (byte) -118, var16 + var8Lifetime5);
                var6 = var39;
                this.field_u.drawWithOpacity(var39.field_c, var39.field_a, -(10 * var3) + 128);
                if (((var16 + var8Lifetime5 == this.field_q)) &&
                  ((var17 == this.field_r))) {
                  this.drawTargetMarker(true, var39, param0 + 50598);
                  var2 = 1;
                }
              }
              decompiledFrameRemainder1 = false;
            }
            else {
              var12 = 1;
            }
            boolean decompiledFrameRemainder0 = true;
            if (var10 == 0 &&
              this.field_z - 1 >= var8Lifetime5 + var17 && (var15 != 0 ||
              this.field_I[var16][var17 + var8Lifetime5].isTraversableTerrain(-78) &&
              !this.field_i.field_h.isFlagBaseTile((byte) -121, this.field_i.field_n, var16, var17 + var8Lifetime5))) {
              var40 = this.getTileScreenPosition(var17 + var8Lifetime5, (byte) 83, var16);
              var6 = var40;
              this.field_u.drawWithOpacity(var40.field_c, var40.field_a, -(10 * var3) + 128);
              if (((this.field_q == var16)) &&
                ((var17 + var8Lifetime5 == this.field_r))) {
                var2 = 1;
                this.drawTargetMarker(true, var40, 18503);
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              var10 = 1;
            }
            var8Lifetime5++;
          }
        }
        if (var36 != null &&
          this.field_i.field_ab) {
          var41 = var36.field_s;
          var6 = this.getTileScreenPosition(var41.tileY, (byte) -117, var41.tileX);
          var9Lifetime2 = var41.field_m[this.field_i.field_db];
          var10Lifetime1 = var41.field_o.field_g.field_b[var9Lifetime2];
          var11 = (BasicMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(-83, var10Lifetime1));
          var12Lifetime1 = var41.getMoveMaxRange(87, var10Lifetime1);
          var13Lifetime1 = var11.field_w;
          var14 = 0;
          var15Lifetime1 = -1;
          var16Lifetime1 = 0;
          var18 = 0;
          var17Lifetime1 = 0;
          var20 = 0;
          var19 = 0;
          var21 = var36.field_s.tileX;
          var22 = var36.field_s.tileY;
          while (1 + var12Lifetime1 > var13Lifetime1) {
            if (var19 == 0 &&
              var21 - var13Lifetime1 >= 0) {
              var42 = this.getTileScreenPosition(var22, (byte) 97, -var13Lifetime1 + var21);
              var6 = var42;
              if (var21 - var13Lifetime1 == this.field_q &&
                var22 == this.field_r) {
                var14 = 1;
                var16Lifetime1 = var13Lifetime1;
                var2 = 1;
                var15Lifetime1 = 2;
              }
              this.field_C.drawWithOpacity(var42.field_c, var42.field_a, 64 - var3 * 10);
            } else {
              var19 = 1;
            }
            if (var17Lifetime1 == 0 &&
              0 <= -var13Lifetime1 + var22) {
              var43 = this.getTileScreenPosition(var22 - var13Lifetime1, (byte) 32, var21);
              var6 = var43;
              if (var21 == this.field_q &&
                this.field_r == -var13Lifetime1 + var22) {
                var14 = 1;
                var16Lifetime1 = var13Lifetime1;
                var15Lifetime1 = 1;
                var2 = 1;
              }
              this.field_C.drawWithOpacity(var43.field_c, var43.field_a, -(10 * var3) + 64);
            } else {
              var17Lifetime1 = 1;
            }
            if (var20 == 0 &&
              this.field_a - 1 >= var13Lifetime1 + var21) {
              var44 = this.getTileScreenPosition(var22, (byte) 50, var21 + var13Lifetime1);
              var6 = var44;
              if (this.field_q == var13Lifetime1 + var21 &&
                var22 == this.field_r) {
                var16Lifetime1 = var13Lifetime1;
                var15Lifetime1 = 4;
                var14 = 1;
                var2 = 1;
              }
              this.field_C.drawWithOpacity(var44.field_c, var44.field_a, -(var3 * 10) + 64);
            } else {
              var20 = 1;
            }
            if (var18 == 0 &&
              -1 + this.field_z >= var22 + var13Lifetime1) {
              var45 = this.getTileScreenPosition(var13Lifetime1 + var22, (byte) 104, var21);
              var6 = var45;
              if (this.field_q == var21 &&
                var22 + var13Lifetime1 == this.field_r) {
                var15Lifetime1 = 3;
                var2 = 1;
                var16Lifetime1 = var13Lifetime1;
                var14 = 1;
              }
              this.field_C.drawWithOpacity(var45.field_c, var45.field_a, -(10 * var3) + 64);
            } else {
              var18 = 1;
            }
            var13Lifetime1++;
          }
          if (var14 != 0) {
            if (2 == var11.field_p) {
              var16Lifetime1++;
            }
            if (var11.field_p == 3) {
              var16Lifetime1++;
            }
            this.drawAttackAreaAtRange(var15Lifetime1, true, var11.field_r, var16Lifetime1, var36.field_s.tileX, var36.field_s.tileY, var5);
            this.drawTargetMarker(true, var6, 18503);
          }
        }
        if (var36 != null &&
          this.field_i.field_w) {
          var46_ref = (SpecialMoveDefinition) (WhirlpoolDigest.field_e[this.field_i.field_Z.moveId]);
          if (0 != var46_ref.getSpecialRangeCategory(0)) {
            if (2 != var46_ref.getSpecialRangeCategory(param0 ^ -32095)) {
              if (3 == var46_ref.getSpecialRangeCategory(0)) {
                if (this.field_q != -1 &&
                  -1 != this.field_r &&
                  null != this.field_i.field_h.tiles[this.field_q][this.field_r].occupant) {
                  this.drawTargetMarker(true, var6, param0 + 50598);
                  var2 = 1;
                }
                if (this.field_q != -1 &&
                  this.field_r != -1 &&
                  93 == var46_ref.field_j &&
                  null != this.field_i.field_h.getCreatureAt(this.field_q, this.field_r, 121) &&
                  this.field_i.field_h.getCreatureAt(this.field_q, this.field_r, 116).field_A) {
                  var2 = 1;
                  this.drawTargetMarker(true, var6, 18503);
                }
              }
            } else {
              if (this.field_q == 1 + var36.field_s.tileX &&
                var36.field_s.tileY == this.field_r) {
                var2 = 1;
                this.drawTargetMarker(true, var6, 18503);
              } else {
                if (this.field_q == var36.field_s.tileX - 1 &&
                  this.field_r == var36.field_s.tileY) {
                  var2 = 1;
                  this.drawTargetMarker(true, var6, 18503);
                } else {
                  if (var36.field_s.tileX == this.field_q &&
                    1 + var36.field_s.tileY == this.field_r) {
                    var2 = 1;
                    this.drawTargetMarker(true, var6, 18503);
                  } else {
                    if (var36.field_s.tileX == this.field_q &&
                      -1 + var36.field_s.tileY == this.field_r) {
                      this.drawTargetMarker(true, var6, 18503);
                      var2 = 1;
                    }
                  }
                }
              }
            }
          } else {
            if (this.field_q != -1 &&
              this.field_r != -1 &&
              130 == var46_ref.field_j &&
              this.field_i.field_h.tiles[this.field_q][this.field_r].occupant == null &&
              this.field_i.field_h.tiles[this.field_q][this.field_r].isTraversableTerrain(-52)) {
              var2 = 1;
              this.drawTargetMarker(true, var6, 18503);
            } else {
              if (this.field_q != -1 &&
                this.field_r != -1 &&
                var46_ref.field_j != 130) {
                this.drawTargetMarker(true, var6, 18503);
                var2 = 1;
              }
            }
          }
        }
        for (var8Lifetime6 = 0; this.field_i.field_Y.length > var8Lifetime6; var8Lifetime6++) {
          var47 = this.field_i.field_Y[var8Lifetime6];
          if (var47 != null) {
            stackIn_240_1 = -64;
            stackIn_240_2 = var5;
            if (var8Lifetime6 != var4) {
              stackIn_241_0 = this;
              stackIn_241_3 = false;
            } else {
              stackIn_241_0 = this;
              stackIn_241_3 = true;
            }
            this.drawQueuedAttackOverlay(stackIn_240_1, stackIn_240_2, stackIn_241_3, var47);
            this.drawMoveOrderPath(true, var47);
          }
        }
        if (null != this.field_i.field_Z) {
          this.drawMoveOrderPath(true, this.field_i.field_Z);
        }
        if (this.field_q != -1 &&
          -1 != this.field_r) {
          if (!this.field_i.field_J &&
            null == this.field_i.field_Z &&
            0 != this.field_i.field_M) {
            this.drawHoveredTileOutline(2024848226, var6);
          } else {
            if (this.field_i.field_Z != null &&
              var2 == 0) {
              this.drawTargetMarker(false, var6, param0 + 50598);
            }
          }
        }
        this.drawCreaturesAndStatusOverlays((byte) -116, var6);
        if (3 == this.field_i.field_h.field_o) {
          for (var8Lifetime7 = 0; this.field_i.field_h.field_c.length > var8Lifetime7; var8Lifetime7++) {
            this.drawUnoccupiedFlag(var8Lifetime7, -101);
          }
        }
        for (var8Lifetime8 = 0; var8Lifetime8 < this.field_i.field_h.width; var8Lifetime8++) {
          for (var9Lifetime3 = 0; var9Lifetime3 < this.field_i.field_h.height; var9Lifetime3++) {
            var48 = this.getTileScreenPosition(var9Lifetime3, (byte) 124, var8Lifetime8);
            if (this.field_i.field_h.tiles[var8Lifetime8][var9Lifetime3].field_d) {
              LobbyOptionAndEffectSprites.field_b[4].drawWithOpacity(var48.field_c, -64 + (var48.field_a + (var3 >> 1)), 192);
            }
          }
        }
        for (var8Lifetime9 = 0; this.field_z > var8Lifetime9; var8Lifetime9++) {
          for (var9Lifetime4 = 0; var9Lifetime4 < this.field_a; var9Lifetime4++) {
            var49 = this.getTileScreenPosition(var8Lifetime9, (byte) 115, var9Lifetime4);
            if (this.field_i.field_D[var9Lifetime4][var8Lifetime9] != null) {
              this.field_i.field_D[var9Lifetime4][var8Lifetime9].drawTileEffectOverlay(var49.field_a, true, var49.field_c);
            }
          }
        }
        var8_ref_tia = (CreatureOverlayEffect) (this.field_i.field_fb.beginForward((byte) 90));
        while (var8_ref_tia != null) {
          var50 = this.getCreatureScreenPosition((byte) 126, var8_ref_tia.field_h);
          var8_ref_tia.drawCreatureOverlay(var50.field_a + 32, 25415, 64 + var50.field_c);
          var8_ref_tia = (CreatureOverlayEffect) (this.field_i.field_fb.nextForward(0));
        }
        var60 = (AnimationNode) (this.field_i.field_j.beginForward((byte) 90));
        while (var60 != null) {
          var60.drawBattleAnimation(-59);
          var60 = (AnimationNode) (this.field_i.field_j.nextForward(0));
        }
    }

    final IntPoint findTileAtScreenPoint(int param0, int param1, int param2) {
        int var5 = 0;
        int var6 = 0;
        IntPoint var4;
        int var7;
        CreatureOrder var8;
        var7 = BachelorFridge.field_y;
        if (param1 != 9) {
          var8 = (CreatureOrder) null;
          this.drawMoveOrderPath(true, (CreatureOrder) null);
        }
        for (var5 = -1 + this.field_z; var5 >= 0; var5--) {
          for (var6 = -1 + this.field_a; var6 >= 0; var6--) {
            var4 = this.getTileScreenPosition(var5, (byte) 100, var6);
            if (this.field_p.isOpaqueAt(var4.field_c, var4.field_a, param0, param2)) {
              return new IntPoint(var6, var5);
            }
          }
        }
        return null;
    }

    final void updatePointerTiles(byte param0) {
        int var3 = 0;
        int var4 = 0;
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        int var5;
        IntPoint var6;
        IntPoint var7;
        var5 = BachelorFridge.field_y;
        if (param0 <= 65) {
          var6 = (IntPoint) null;
          this.drawArenaBorder(true, (IntPoint) null);
        }
        this.field_h = -1;
        this.field_s = -1;
        this.field_q = -1;
        this.field_r = -1;
        for (var3 = 0; var3 < this.field_a; var3++) {
          for (var4 = 0; var4 < this.field_z; var4++) {
            var7 = this.getTileScreenPosition(var4, (byte) 52, var3);
            if (FoodListSelectionState.field_c != 0 &&
              this.field_p.isOpaqueAt(var7.field_c, var7.field_a, PointerXState.field_a, QuickChatCategoryDefinition.field_r)) {
              this.field_s = var3;
              this.field_h = var4;
            }
            if (this.field_p.isOpaqueAt(var7.field_c, var7.field_a, CreatureProfileDialog.field_p, PointerYAndBoardTileState.field_m)) {
              this.field_q = var3;
              this.field_r = var4;
            }
          }
        }
        if (this.field_q != -1) {
          if (-1 != this.field_r) {
            if (this.field_i.field_h.tiles[this.field_q][this.field_r].terrain == 21) {
              Crc32Table.handleCurrentTutorialEvent(27, (byte) 103);
            }
            if (22 == this.field_i.field_h.tiles[this.field_q][this.field_r].terrain) {
              Crc32Table.handleCurrentTutorialEvent(28, (byte) 124);
            }
            if (this.field_i.field_h.tiles[this.field_q][this.field_r].terrain == 6 ||
              this.field_i.field_h.tiles[this.field_q][this.field_r].terrain == 8 ||
              10 == this.field_i.field_h.tiles[this.field_q][this.field_r].terrain ||
              12 == this.field_i.field_h.tiles[this.field_q][this.field_r].terrain) {
              Crc32Table.handleCurrentTutorialEvent(26, (byte) 98);
            }
            if (-1 != this.field_F) {
              fieldTemp$0 = this.field_F + 1;
              this.field_F = this.field_F + 1;
              if (fieldTemp$0 >= 120) {
                this.field_F = -1;
              }
            }
          } else {
            if (-1 != this.field_F) {
              fieldTemp$1 = this.field_F + 1;
              this.field_F = this.field_F + 1;
              if (fieldTemp$1 >= 120) {
                this.field_F = -1;
              }
            }
          }
        } else {
          if (-1 != this.field_F) {
            fieldTemp$2 = this.field_F + 1;
            this.field_F = this.field_F + 1;
            if (fieldTemp$2 >= 120) {
              this.field_F = -1;
            }
          }
        }
    }

    private final void drawArenaBorder(boolean param0, IntPoint param1) {
        int var3_int = 0;
        int var4 = 0;
        IntPoint var5 = null;
        IntPoint var6 = null;
        IntPoint var7 = null;
        IntPoint var8 = null;
        IntPoint var9 = null;
        IntPoint var10 = null;
        IntPoint var11 = null;
        IntPoint var12 = null;
        IntPoint var13 = null;
        IntPoint var14 = null;
        IntPoint var15 = null;
        IntPoint var16 = null;
        RuntimeException stackIn_52_0 = null;
        StringBuilder stackIn_52_1 = null;
        String stackIn_53_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        IntPoint var17 = null;
        IntPoint var18 = null;
        IntPoint var19 = null;
        IntPoint var20 = null;
        IntPoint var21 = null;
        IntPoint var22 = null;
        IntPoint var23 = null;
        IntPoint var24 = null;
        IntPoint var25 = null;
        IntPoint var26 = null;
        IntPoint var27 = null;
        IntPoint var28 = null;
        IntPoint var29 = null;
        IntPoint var30 = null;
        IntPoint var31 = null;
        IntPoint var32 = null;
        IntPoint var33 = null;
        IntPoint var34 = null;
        IntPoint var35 = null;
        var4 = BachelorFridge.field_y;
        try {
          if (param0) {
            var5 = (IntPoint) null;
            this.projectTileToScreen((IntPoint) null, -117, -116, -84);
          }
          var3_int = this.field_i.field_h.field_E;
          if (1 == var3_int) {
            for (var3_int = 0; 1 + this.field_a > var3_int; var3_int++) {
              var6 = this.getTileScreenPosition(this.field_z + 1, (byte) 27, var3_int);
              param1 = var6;
              if (var3_int != 0) {
                BoxShadowSpriteState.field_a[5 * this.field_i.field_h.field_E + 2].drawWithOpacity(var6.field_c + 14, var6.field_a + 48, 128);
              } else {
                BoxShadowSpriteState.field_a[1 + 5 * this.field_i.field_h.field_E].drawWithOpacity(var6.field_c + 14, 48 + var6.field_a, 128);
              }
            }
            for (var3_int = 0; this.field_z + 1 > var3_int; var3_int++) {
              var7 = this.getTileScreenPosition(var3_int, (byte) -116, this.field_a + 1);
              param1 = var7;
              if (var3_int == 0) {
                FoodCategoryAndSoundBarAssets.field_a[5 * this.field_i.field_h.field_E + 1].drawWithOpacity(var7.field_c + 14, 48 + var7.field_a, 128);
              } else {
                FoodCategoryAndSoundBarAssets.field_a[2 + this.field_i.field_h.field_E * 5].drawWithOpacity(var7.field_c + 14, var7.field_a + 48, 128);
              }
            }
            var8 = this.getTileScreenPosition(this.field_z + 1, (byte) -114, 1 + this.field_a);
            FoodCategoryAndSoundBarAssets.field_a[5 * this.field_i.field_h.field_E + 3].drawWithOpacity(14 + var8.field_c, 48 + var8.field_a, 128);
            var9 = this.getTileScreenPosition(-1, (byte) -114, this.field_a + 1);
            FoodCategoryAndSoundBarAssets.field_a[5 * this.field_i.field_h.field_E].drawWithOpacity(14 + var9.field_c, var9.field_a + 48, 128);
            var10 = this.getTileScreenPosition(-1, (byte) 32, this.field_a);
            FoodCategoryAndSoundBarAssets.field_a[4 + this.field_i.field_h.field_E * 5].drawWithOpacity(14 + var10.field_c, var10.field_a + 48, 128);
            var11 = this.getTileScreenPosition(-1, (byte) -123, -1 + this.field_a);
            FoodCategoryAndSoundBarAssets.field_a[5 * this.field_i.field_h.field_E + 4].drawWithOpacity(14 + var11.field_c, 48 + var11.field_a, 128);
            var12 = this.getTileScreenPosition(0, (byte) -99, this.field_a);
            FoodCategoryAndSoundBarAssets.field_a[2 + 5 * this.field_i.field_h.field_E].drawWithOpacity(4 + var12.field_c + 14, var12.field_a + 50, 128);
            var13 = this.getTileScreenPosition(1 + this.field_z, (byte) -111, -1);
            BoxShadowSpriteState.field_a[this.field_i.field_h.field_E * 5].drawWithOpacity(14 + var13.field_c, var13.field_a + 48, 128);
            var14 = this.getTileScreenPosition(this.field_z, (byte) -113, -1);
            BoxShadowSpriteState.field_a[4 + 5 * this.field_i.field_h.field_E].drawWithOpacity(var14.field_c + 14, 48 + var14.field_a, 128);
            var15 = this.getTileScreenPosition(this.field_z - 1, (byte) -123, -1);
            BoxShadowSpriteState.field_a[this.field_i.field_h.field_E * 5 + 4].drawWithOpacity(14 + var15.field_c, 48 + var15.field_a, 128);
            var16 = this.getTileScreenPosition(this.field_z, (byte) 105, 0);
            param1 = var16;
            BoxShadowSpriteState.field_a[5 * this.field_i.field_h.field_E + 2].drawWithOpacity(14 + var16.field_c - 4, var16.field_a + 50, 128);
            return;
          }
          if (var3_int == 0) {
            for (var3_int = -1; this.field_a + 1 > var3_int; var3_int++) {
              var17 = this.getTileScreenPosition(this.field_z + 1, (byte) -110, var3_int);
              param1 = var17;
              if (-1 == var3_int) {
                BoxShadowSpriteState.field_a[1 + this.field_i.field_h.field_E * 5].drawWithOpacity(14 + var17.field_c, var17.field_a + 48, 128);
              } else {
                BoxShadowSpriteState.field_a[2 + this.field_i.field_h.field_E * 5].drawWithOpacity(var17.field_c + 14, 48 + var17.field_a, 128);
              }
            }
            for (var3_int = -5; var3_int < -1; var3_int++) {
              var18 = this.getTileScreenPosition(this.field_z + 1, (byte) 74, var3_int);
              param1 = var18;
              BoxShadowSpriteState.field_a[2 + 5 * this.field_i.field_h.field_E].drawWithOpacity(30 + var18.field_c, 40 + var18.field_a, 128);
            }
            for (var3_int = 0; this.field_z + 1 > var3_int; var3_int++) {
              var19 = this.getTileScreenPosition(var3_int, (byte) 72, this.field_a + 1);
              param1 = var19;
              if (var3_int == 0) {
                FoodCategoryAndSoundBarAssets.field_a[1 + 5 * this.field_i.field_h.field_E].drawWithOpacity(14 + var19.field_c, 48 + var19.field_a, 128);
              } else {
                FoodCategoryAndSoundBarAssets.field_a[2 + this.field_i.field_h.field_E * 5].drawWithOpacity(14 + var19.field_c, 48 + var19.field_a, 128);
              }
            }
            var20 = this.getTileScreenPosition(this.field_z + 1, (byte) 70, this.field_a + 1);
            FoodCategoryAndSoundBarAssets.field_a[5 * this.field_i.field_h.field_E + 3].drawWithOpacity(var20.field_c + 14, var20.field_a + 48, 128);
            var21 = this.getTileScreenPosition(-1, (byte) 124, 1 + this.field_a);
            FoodCategoryAndSoundBarAssets.field_a[this.field_i.field_h.field_E * 5].drawWithOpacity(var21.field_c + 14, var21.field_a + 48, 128);
            var22 = this.getTileScreenPosition(-1, (byte) 58, this.field_a);
            FoodCategoryAndSoundBarAssets.field_a[4 + 5 * this.field_i.field_h.field_E].drawWithOpacity(var22.field_c + 14, 48 + var22.field_a, 128);
            var23 = this.getTileScreenPosition(-1, (byte) -95, -1 + this.field_a);
            FoodCategoryAndSoundBarAssets.field_a[this.field_i.field_h.field_E * 5 + 4].drawWithOpacity(var23.field_c + 14, 48 + var23.field_a, 128);
            var24 = this.getTileScreenPosition(0, (byte) 95, this.field_a);
            FoodCategoryAndSoundBarAssets.field_a[this.field_i.field_h.field_E * 5 + 2].drawWithOpacity(14 + var24.field_c + 4, 50 + var24.field_a, 128);
            param1 = this.getTileScreenPosition(1 + this.field_z, (byte) -104, -2);
            param1 = this.getTileScreenPosition(this.field_z, (byte) 70, -1);
            param1 = this.getTileScreenPosition(this.field_z - 1, (byte) -122, -1);
            param1 = this.getTileScreenPosition(this.field_z, (byte) 51, 0);
            return;
          }
          if (var3_int == 2) {
            for (var3_int = 0; var3_int < 1 + this.field_a; var3_int++) {
              var25 = this.getTileScreenPosition(this.field_z + 1, (byte) -110, var3_int);
              param1 = var25;
              if (var3_int == 0) {
                BoxShadowSpriteState.field_a[this.field_i.field_h.field_E * 5 + 1].drawWithOpacity(16 + var25.field_c, var25.field_a - 32, 128);
              } else {
                BoxShadowSpriteState.field_a[2 + this.field_i.field_h.field_E * 5].drawWithOpacity(16 + var25.field_c, var25.field_a - 32, 128);
              }
            }
            for (var3_int = 0; this.field_z + 1 > var3_int; var3_int++) {
              var26 = this.getTileScreenPosition(var3_int, (byte) -112, this.field_a + 1);
              param1 = var26;
              if (0 == var3_int) {
                FoodCategoryAndSoundBarAssets.field_a[5 * this.field_i.field_h.field_E + 1].drawWithOpacity(var26.field_c + 16, -32 + var26.field_a, 128);
              } else {
                FoodCategoryAndSoundBarAssets.field_a[2 + this.field_i.field_h.field_E * 5].drawWithOpacity(16 + var26.field_c, var26.field_a - 32, 128);
              }
            }
            var27 = this.getTileScreenPosition(1 + this.field_z, (byte) -108, 1 + this.field_a);
            FoodCategoryAndSoundBarAssets.field_a[3 + 5 * this.field_i.field_h.field_E].drawWithOpacity(var27.field_c + 16, -32 + var27.field_a, 128);
            var28 = this.getTileScreenPosition(-1, (byte) -114, this.field_a + 1);
            FoodCategoryAndSoundBarAssets.field_a[5 * this.field_i.field_h.field_E].drawWithOpacity(var28.field_c + 16, var28.field_a - 32, 128);
            var29 = this.getTileScreenPosition(-1, (byte) 42, this.field_a);
            FoodCategoryAndSoundBarAssets.field_a[this.field_i.field_h.field_E * 5 + 4].drawWithOpacity(var29.field_c + 16, -32 + var29.field_a, 128);
            var30 = this.getTileScreenPosition(-1, (byte) 101, this.field_a - 1);
            FoodCategoryAndSoundBarAssets.field_a[5 * this.field_i.field_h.field_E + 4].drawWithOpacity(16 + var30.field_c, -32 + var30.field_a, 128);
            var31 = this.getTileScreenPosition(0, (byte) -111, this.field_a);
            FoodCategoryAndSoundBarAssets.field_a[5 * this.field_i.field_h.field_E + 2].drawWithOpacity(var31.field_c + 16, -32 + var31.field_a, 128);
            var32 = this.getTileScreenPosition(this.field_z + 1, (byte) 88, -1);
            BoxShadowSpriteState.field_a[this.field_i.field_h.field_E * 5].drawWithOpacity(var32.field_c + 16, -32 + var32.field_a, 128);
            var33 = this.getTileScreenPosition(this.field_z, (byte) 71, -1);
            BoxShadowSpriteState.field_a[4 + 5 * this.field_i.field_h.field_E].drawWithOpacity(16 + var33.field_c, -32 + var33.field_a, 128);
            var34 = this.getTileScreenPosition(-1 + this.field_z, (byte) -95, -1);
            BoxShadowSpriteState.field_a[this.field_i.field_h.field_E * 5 + 4].drawWithOpacity(16 + var34.field_c, -32 + var34.field_a, 128);
            var35 = this.getTileScreenPosition(this.field_z, (byte) -96, 0);
            param1 = var35;
            BoxShadowSpriteState.field_a[2 + 5 * this.field_i.field_h.field_E].drawWithOpacity(16 + var35.field_c, var35.field_a - 32, 128);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_52_0 = var3;
          stackIn_52_1 = new StringBuilder().append("jo.DA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_53_2 = "null";
          } else {
            stackIn_53_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_52_0), ((StringBuilder) (Object) stackIn_52_1).append(stackIn_53_2).append(')').toString());
        }
    }

    final IntPoint getTileScreenPosition(int param0, byte param1, int param2) {
        int var4 = 9 % ((-31 - param1) / 58);
        this.projectTileToScreen(ShoppingBagTutorialLesson.field_l, param0, -3613, param2);
        return ShoppingBagTutorialLesson.field_l;
    }

    final void centerBoardOnTile(byte param0, int param1, int param2) {
        if (param0 != -57) {
          return;
        }
        this.field_b = 256 - (128 * (param2 - param1) >> 1);
        this.field_B = 208 - ((param1 + param2) * 64 >> 1);
        this.clampBoardOrigin((byte) -127);
    }

    final void shakeBoardOrigin(int param0, int param1) {
        if (param0 != -1907) {
          return;
        }
        this.field_b = this.field_b + (-(param1 >> 1) + DiveBomberAnimation.nextIntBelowBound(param1, BattleSoundAndDisarmState.field_a, -2147483648));
        this.field_B = this.field_B + (-(param1 >> 1) + DiveBomberAnimation.nextIntBelowBound(param1, BattleSoundAndDisarmState.field_a, -2147483648));
    }

    BoardView(BattleScreen param0) {
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int[][] var10 = null;
        int var2_intLifetime1;
        int var2_intLifetime2;
        int var2_intLifetime1Lifetime1;
        this.field_d = 0;
        this.field_F = -1;
        try {
          this.field_i = param0;
          this.field_I = this.field_i.field_h.tiles;
          this.field_k = MovementAnimation.getAudioProviderByIndex(0, (ResourceArchive) null, this.field_i.field_h.field_E);
          ProgressDialog.field_U.setAsRasterTarget((byte) 127);
          this.field_z = this.field_i.field_h.height;
          this.field_a = this.field_i.field_h.width;
          this.field_j = new BoardEdgeTile[this.field_a + 2][2 + this.field_z];
          for (var2_int = 0; this.field_a + 2 > var2_int; var2_int++) {
            for (var3 = 0; var3 < 2 + this.field_z; var3++) {
              this.field_j[var2_int][var3] = new BoardEdgeTile(0);
            }
          }
          this.rebuildInitialTerrainCornerMasks(true);
          this.buildTileOverlaySprites((byte) -124);
          if (this.field_i.field_n < 0) {
            this.centerBoardOnTile((byte) -57, this.field_z >> 1, this.field_a >> 1);
          } else {
            var2_intLifetime1 = 0;
            var3 = 0;
            var10 = this.field_i.field_h.field_L.getBoardCoordinateSet(this.field_i.field_n, -60);
            var3 = var10[0][1];
            var2_intLifetime1Lifetime1 = var10[0][0];
            this.centerBoardOnTile((byte) -57, var3, var2_intLifetime1Lifetime1);
          }
          this.rebuildCreatureDrawOrder(-22048);
          this.field_G = new int[4][3];
          for (var2_intLifetime2 = 0; var2_intLifetime2 < 4; var2_intLifetime2++) {
            var3 = DiveBomberAnimation.nextIntBelowBound(9, this.field_i.field_h.field_w, -2147483648);
            var4 = 0;
            var5 = 0;
            if (var2_intLifetime2 != 0) {
              if (var2_intLifetime2 == 1) {
                var4 = this.field_a + 3;
                var5 = DiveBomberAnimation.nextIntBelowBound(this.field_z, this.field_i.field_h.field_w, -2147483648);
              } else {
                if (2 != var2_intLifetime2) {
                  if (var2_intLifetime2 == 3) {
                    var4 = DiveBomberAnimation.nextIntBelowBound(this.field_a, this.field_i.field_h.field_w, -2147483648);
                    var5 = this.field_z + 3;
                  }
                } else {
                  var4 = DiveBomberAnimation.nextIntBelowBound(this.field_a, this.field_i.field_h.field_w, -2147483648);
                  var5 = -3;
                }
              }
            } else {
              var5 = DiveBomberAnimation.nextIntBelowBound(this.field_z, this.field_i.field_h.field_w, -2147483648);
              var4 = -3;
            }
            this.field_G[var2_intLifetime2] = new int[]{var3, var4, var5};
          }
          this.field_v = PassiveMoveDefinition.interpolateRgbGradient(12889, 64, 16763049, 46335);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_25_0 = var2;
          stackIn_25_1 = new StringBuilder().append("jo.<init>(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    static {
    }
}
