/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreatureSelectPanel {
    private int field_e;
    private UiComponent field_g;
    private UiComponent[] field_a;
    private BattleScreen field_f;
    private boolean field_d;
    private CreatureActor[] field_b;
    private int field_c;

    final void drawCreatureSelectionPanel(int param0) {
        String stackIn_17_0 = null;
        BinaryBitmapFont stackIn_22_0;
        String stackIn_22_1;
        int stackIn_22_2;
        int stackIn_22_3;
        int stackIn_23_4 = 0;
        int var2 = 0;
        String var3 = null;
        int var4 = 0;
        CreatureActor var5 = null;
        String var6 = null;
        String var7 = null;
        var4 = BachelorFridge.field_y;
        ByteStorage.field_e.draw(0, 0);
        ShieldAnimation.field_v.draw(77, 44);
        TileCaptureFlash.field_g.drawCentred(InsanoSauceSpecial.field_p, 320, 68, 16776960, -1);
        WidgetWrapper.field_z.drawCentred(InsanoSauceSpecial.field_p, 320, 68, 65793, -1);
        var2 = 0;
        while (var2 < 8) {
          var5 = this.field_b[var2];
          if (var5 != null ||
            var4 != 0) {
            if (0 != (1 << var2 & this.field_e)) {
              StickyAnimation.field_x.draw(FridgeItemGridPositions.field_a[var2][0] + 2, FridgeItemGridPositions.field_a[var2][1] + 2);
            }
            if (4 > var2) {
              if (var5 != null) {
                var5.field_f.drawCreature(true, false, 2048, 2048, 0, -52, 256, 58 + var2 * 126, 64);
                if ((var4 != 0) &&
                  (var5 != null)) {
                  var5.field_f.drawCreature(true, false, 2048, 2048, 0, -118, 256, 58 + (var2 - 4) * 126, 200);
                }
              }
            } else {
              if (var5 != null) {
                var5.field_f.drawCreature(true, false, 2048, 2048, 0, -118, 256, 58 + (var2 - 4) * 126, 200);
              }
            }
          }
          var2++;
          if (var4 == 0) {
            continue;
          }
          break;
        }
        var6 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{Integer.toString(this.field_c), Integer.toString(this.field_f.field_h.field_k)}, BacteriumBubbleAnimation.field_l);
        WidgetWrapper.field_z.drawText(MartyrEvent.field_r, 105, 380, 65793, -1);
        TileCaptureFlash.field_g.drawText(MartyrEvent.field_r, 105, 380, 16777215, -1);
        WidgetWrapper.field_z.drawText(var6, 180, 380, param0, -1);
        TileCaptureFlash.field_g.drawText(var6, 180, 380, 16776960, -1);
        SnowAnimation.field_y.draw(490, 430);
        if (this.field_d) {
          stackIn_17_0 = FridgeGridCell.field_g;
        } else {
          stackIn_17_0 = VoronoiNoiseOperator.field_p;
        }
        var7 = stackIn_17_0;
        var3 = var7;
        WidgetWrapper.field_z.drawCentred(var7, 542, 452, 65793, -1);
        stackIn_22_0 = TileCaptureFlash.field_g;
        stackIn_22_1 = var7;
        stackIn_22_2 = 542;
        stackIn_22_3 = 452;
        if (this.field_g.field_u &&
          !this.field_d) {
          if (!this.field_g.field_T) {
            stackIn_23_4 = 16777215;
          } else {
            stackIn_23_4 = 16776960;
          }
        } else {
          stackIn_23_4 = 11250603;
        }
        ((BinaryBitmapFont) (Object) stackIn_22_0).drawCentred(stackIn_22_1, stackIn_22_2, stackIn_22_3, stackIn_23_4, -1);
        TileCaptureFlash.field_g.drawParagraph(MembershipBenefitsPriceSpriteState.field_e, 300, 360, 300, 100, 16776960, -1, 1, 0, 14);
        WidgetWrapper.field_z.drawParagraph(MembershipBenefitsPriceSpriteState.field_e, 300, 340, 300, 100, 65793, -1, 1, 0, 14);
    }

    final void updateCreatureSelectionPanel(byte param0) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int incrementValue$2 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        int stackIn_23_0 = 0;
        int stackIn_23_1 = 0;
        int stackIn_54_0 = 0;
        CreatureActor[] stackIn_63_0 = null;
        int stackIn_63_1 = 0;
        int stackIn_87_0 = 0;
        CreatureActor[] stackIn_96_0 = null;
        int stackIn_96_1 = 0;
        int stackIn_121_0 = 0;
        CreatureActor[] stackIn_130_0 = null;
        int stackIn_130_1 = 0;
        int stackIn_148_0 = 0;
        CreatureActor[] stackIn_157_0 = null;
        int stackIn_157_1 = 0;
        int stackIn_174_0 = 0;
        CreatureActor[] stackIn_183_0 = null;
        int stackIn_183_1 = 0;
        int stackIn_199_0 = 0;
        CreatureActor[] stackIn_208_0 = null;
        int stackIn_208_1 = 0;
        int var2_int = 0;
        CreatureActor[] var2 = null;
        int var3 = 0;
        CreatureActor var3_ref_ad = null;
        int var4_int = 0;
        int[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        CreatureActor[] var7 = null;
        CreatureActor var8 = null;
        int[] var9 = null;
        CreatureActor[] var10 = null;
        int[] var11 = null;
        CreatureActor[] stackIn_208_0Lifetime1;
        CreatureActor[] var2Lifetime1;
        CreatureActor[] var2Lifetime2;
        CreatureActor[] var2Lifetime3;
        int[] var4Lifetime1;
        int[] var4Lifetime2;
        int[] var4Lifetime3;
        int[] var9Lifetime1;
        int[] var9Lifetime2;
        int[] var9Lifetime3;
        CreatureActor[] var10Lifetime1;
        CreatureActor[] var10Lifetime2;
        CreatureActor[] var10Lifetime3;
        int[] var11Lifetime1;
        int[] var11Lifetime2;
        int[] var11Lifetime3;
        CreatureActor[] var2Lifetime4;
        int[] var4Lifetime4;
        int[] var9Lifetime4;
        CreatureActor[] var10Lifetime4;
        int[] var11Lifetime4;
        CreatureActor[] var2Lifetime1Lifetime1;
        int[] var4Lifetime1Lifetime1;
        int[] var9Lifetime1Lifetime1;
        CreatureActor[] var10Lifetime1Lifetime1;
        CreatureActor[] var10Lifetime2Lifetime1;
        CreatureActor[] var10Lifetime2Lifetime2;
        CreatureActor[] var10Lifetime3Lifetime1;
        CreatureActor[] var10Lifetime3Lifetime2;
        int[] var11Lifetime1Lifetime1;
        int[] var11Lifetime2Lifetime1;
        int[] var11Lifetime2Lifetime2;
        int[] var11Lifetime3Lifetime1;
        int[] var11Lifetime3Lifetime2;
        int stackIn_208_1Lifetime1;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var4_intLifetime1;
        int var4_intLifetime2;
        int var4_intLifetime3;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int stackIn_199_0Lifetime1;
        int var4_intLifetime4;
        int var5Lifetime4;
        int var3Lifetime1Lifetime1;
        int var4_intLifetime1Lifetime1;
        int var5Lifetime1Lifetime1;
        var6 = BachelorFridge.field_y;
        if (param0 <= 69) {
          this.drawCreatureSelectionPanel(-49);
        }
        var7 = this.field_b;
        var3 = 0;
        while (true) {
          if (var7.length > var3) {
            var8 = var7[var3];
            if (var6 == 0) {
              if (var8 != null) {
                var8.advanceCreatureVisualState(106);
                var8.field_f.advanceAnimation(11);
              }
              var3++;
              continue;
            }
          } else {
            if (!this.field_f.isCreatureDetailsOpen((byte) 115) && (FoodListSelectionState.field_c == 1 ||
              2 == FoodListSelectionState.field_c)) {
              var2_int = -1;
              var3 = 0;
              while (true) {
                if (var3 < 8) {
                  this.field_a[var3].updateComponentTreeInput(19842, true);
                  stackIn_23_0 = 1;
                  stackIn_23_1 = this.field_a[var3].field_R;
                  if (var6 == 0) {
                    if (stackIn_23_0 == stackIn_23_1 ||
                      this.field_a[var3].field_R == 2) {
                      var2_int = var3;
                    }
                    var3++;
                    continue;
                  }
                } else {
                  stackIn_23_0 = -1;
                  stackIn_23_1 = var2_int;
                }
                if (stackIn_23_0 == stackIn_23_1) {
                  break;
                }
                var3_ref_ad = this.field_b[var2_int];
                if (var3_ref_ad == null) {
                  break;
                }
                if (FoodListSelectionState.field_c == 1) {
                  boolean decompiledFrameRemainder0 = true;
                  var4_int = 1 << var2_int;
                  if ((this.field_e & var4_int) != 0) {
                    this.field_c = this.field_c - 1;
                    this.field_e = this.field_e & ~var4_int;
                    decompiledFrameRemainder0 = (var6 != 0);
                  }
                  if (decompiledFrameRemainder0) {
                    if (this.field_c >= this.field_f.field_h.field_k) {
                      if (var6 != 0) {
                        this.field_f.showCreatureDetails(var3_ref_ad, (byte) -52);
                      }
                      if (this.field_c == 0 ||
                        !MartyrAnimation.field_x) {
                        this.field_g.field_u = false;
                        if (var6 != 0) {
                          this.field_g.field_u = true;
                        }
                      } else {
                        this.field_g.field_u = true;
                      }
                      this.field_g.updateComponentTreeInput(19842, true);
                      if (!this.field_d &&
                        this.field_g.field_R == 1 &&
                        0 < this.field_c &&
                        this.field_c <= this.field_f.field_h.field_k) {
                        var10 = new CreatureActor[this.field_c];
                        var2 = var10;
                        var3 = 0;
                        var4_int = 0;
                        boolean decompiledNaturalLoopExit4 = false;
                        while (!(decompiledNaturalLoopExit4 = (8 <= var4_int))) {
                          stackIn_54_0 = ~(this.field_e & 1 << var4_int);
                          if (var6 == 0) {
                            if (stackIn_54_0 != -1) {
                              incrementValue$0 = var3;
                              var3++;
                              var2[incrementValue$0] = this.field_b[var4_int];
                            }
                            var4_int++;
                            continue;
                          }
                          break;
                        }
                        if (decompiledNaturalLoopExit4) {
                          stackIn_54_0 = this.field_c;
                        }
                        var11 = new int[stackIn_54_0];
                        var9 = var11;
                        var4 = var9;
                        var5 = 0;
                        boolean decompiledNaturalLoopExit3 = false;
                        while (!(decompiledNaturalLoopExit3 = (this.field_c <= var5))) {
                          stackIn_63_0 = var2;
                          stackIn_63_1 = var5;
                          if (var6 == 0) {
                            if (stackIn_63_0[stackIn_63_1] == null) {
                              var10 = var2;
                              var11 = var9;
                              var11[var5] = 2147483647;
                            } else {
                              var10 = var2;
                              var11 = var9;
                              var4[var5] = -var10[var5].field_s.field_k[1];
                            }
                            var5++;
                            continue;
                          }
                          break;
                        }
                        if (decompiledNaturalLoopExit3) {
                          var10 = var2;
                          var11 = var9;
                          stackIn_63_0 = var10;
                          stackIn_63_1 = 109;
                        }
                        var10 = var2;
                        var11 = var9;
                        IncomingSpecial.sortObjectsByIntKeyWithIntGuard(stackIn_63_0, stackIn_63_1, var11);
                        this.field_f.placePlayerRoster(this.field_e, var10, false);
                        System.gc();
                        this.field_d = true;
                        this.field_g.field_u = false;
                        Crc32Table.handleCurrentTutorialEvent(18, (byte) 119);
                      }
                      FoodListSelectionState.field_c = 0;
                      return;
                    }
                    this.field_c = this.field_c + 1;
                    this.field_e = this.field_e | var4_int;
                  }
                  if (var6 == 0) {
                    break;
                  }
                }
                this.field_f.showCreatureDetails(var3_ref_ad, (byte) -52);
                if (this.field_c == 0 ||
                  !MartyrAnimation.field_x) {
                  this.field_g.field_u = false;
                  if (var6 != 0) {
                    this.field_g.field_u = true;
                  }
                } else {
                  this.field_g.field_u = true;
                }
                this.field_g.updateComponentTreeInput(19842, true);
                if (!this.field_d &&
                  this.field_g.field_R == 1 &&
                  0 < this.field_c &&
                  this.field_c <= this.field_f.field_h.field_k) {
                  var10Lifetime4 = new CreatureActor[this.field_c];
                  var2Lifetime4 = var10Lifetime4;
                  var3 = 0;
                  var4_intLifetime4 = 0;
                  boolean decompiledNaturalLoopExit2 = false;
                  while (!(decompiledNaturalLoopExit2 = (8 <= var4_intLifetime4))) {
                    stackIn_87_0 = ~(this.field_e & 1 << var4_intLifetime4);
                    if (var6 == 0) {
                      if (stackIn_87_0 != -1) {
                        incrementValue$1 = var3;
                        var3++;
                        var2Lifetime4[incrementValue$1] = this.field_b[var4_intLifetime4];
                      }
                      var4_intLifetime4++;
                      continue;
                    }
                    break;
                  }
                  if (decompiledNaturalLoopExit2) {
                    stackIn_87_0 = this.field_c;
                  }
                  var11Lifetime4 = new int[stackIn_87_0];
                  var9Lifetime4 = var11Lifetime4;
                  var4Lifetime4 = var9Lifetime4;
                  var5Lifetime4 = 0;
                  while (true) {
                    if (this.field_c <= var5Lifetime4) {
                      var10Lifetime4 = var2Lifetime4;
                      var11Lifetime4 = var9Lifetime4;
                      stackIn_96_0 = var10Lifetime4;
                      stackIn_96_1 = 109;
                      break;
                    }
                    stackIn_96_0 = var2Lifetime4;
                    stackIn_96_1 = var5Lifetime4;
                    if (var6 == 0) {
                      if (stackIn_96_0[stackIn_96_1] == null) {
                        var10Lifetime4 = var2Lifetime4;
                        var11Lifetime4 = var9Lifetime4;
                        var11Lifetime4[var5Lifetime4] = 2147483647;
                      } else {
                        var10Lifetime4 = var2Lifetime4;
                        var11Lifetime4 = var9Lifetime4;
                        var4Lifetime4[var5Lifetime4] = -var10Lifetime4[var5Lifetime4].field_s.field_k[1];
                      }
                      var5Lifetime4++;
                      continue;
                    }
                    break;
                  }
                  var10Lifetime4 = var2Lifetime4;
                  var11Lifetime4 = var9Lifetime4;
                  IncomingSpecial.sortObjectsByIntKeyWithIntGuard(stackIn_96_0, stackIn_96_1, var11Lifetime4);
                  this.field_f.placePlayerRoster(this.field_e, var10Lifetime4, false);
                  System.gc();
                  this.field_d = true;
                  this.field_g.field_u = false;
                  Crc32Table.handleCurrentTutorialEvent(18, (byte) 119);
                }
                FoodListSelectionState.field_c = 0;
                return;
              }
            }
          }
          break;
        }
        if (this.field_c == 0) {
          this.field_g.field_u = false;
          if (var6 == 0) {
            this.field_g.updateComponentTreeInput(19842, true);
            if (!this.field_d && this.field_g.field_R == 1 && (0 < this.field_c &&
              this.field_c <= this.field_f.field_h.field_k)) {
              var10Lifetime1 = new CreatureActor[this.field_c];
              var2Lifetime1 = var10Lifetime1;
              var3Lifetime1 = 0;
              var4_intLifetime1 = 0;
              while (8 > var4_intLifetime1) {
                stackIn_199_0 = ~(this.field_e & 1 << var4_intLifetime1);
                if (stackIn_199_0 != -1) {
                  incrementValue$2 = var3Lifetime1;
                  var3Lifetime1++;
                  var2Lifetime1[incrementValue$2] = this.field_b[var4_intLifetime1];
                }
                var4_intLifetime1++;
              }
              stackIn_199_0Lifetime1 = this.field_c;
              var11Lifetime1 = new int[stackIn_199_0Lifetime1];
              var9Lifetime1 = var11Lifetime1;
              var4Lifetime1 = var9Lifetime1;
              var5Lifetime1 = 0;
              while (this.field_c > var5Lifetime1) {
                stackIn_208_0 = var2Lifetime1;
                stackIn_208_1 = var5Lifetime1;
                if (stackIn_208_0[stackIn_208_1] == null) {
                  var10Lifetime1 = var2Lifetime1;
                  var11Lifetime1 = var9Lifetime1;
                  var11Lifetime1[var5Lifetime1] = 2147483647;
                } else {
                  var10Lifetime1 = var2Lifetime1;
                  var11Lifetime1 = var9Lifetime1;
                  var4Lifetime1[var5Lifetime1] = -var10Lifetime1[var5Lifetime1].field_s.field_k[1];
                }
                var5Lifetime1++;
              }
              var10Lifetime1 = var2Lifetime1;
              var11Lifetime1 = var9Lifetime1;
              stackIn_208_0Lifetime1 = var10Lifetime1;
              stackIn_208_1Lifetime1 = 109;
              var10Lifetime1 = var2Lifetime1;
              var11Lifetime1 = var9Lifetime1;
              IncomingSpecial.sortObjectsByIntKeyWithIntGuard(stackIn_208_0Lifetime1, stackIn_208_1Lifetime1, var11Lifetime1);
              this.field_f.placePlayerRoster(this.field_e, var10Lifetime1, false);
              System.gc();
              this.field_d = true;
              this.field_g.field_u = false;
              Crc32Table.handleCurrentTutorialEvent(18, (byte) 119);
            }
            FoodListSelectionState.field_c = 0;
            return;
          }
          this.field_g.field_u = true;
          this.field_g.updateComponentTreeInput(19842, true);
          if (!this.field_d && this.field_g.field_R == 1 && (0 < this.field_c &&
            this.field_c <= this.field_f.field_h.field_k)) {
            var10Lifetime1Lifetime1 = new CreatureActor[this.field_c];
            var2Lifetime1Lifetime1 = var10Lifetime1Lifetime1;
            var3Lifetime1Lifetime1 = 0;
            var4_intLifetime1Lifetime1 = 0;
            scanLoop1: while (true) {
              if (8 > var4_intLifetime1Lifetime1) {
                stackIn_148_0 = ~(this.field_e & 1 << var4_intLifetime1Lifetime1);
              } else {
                stackIn_148_0 = this.field_c;
              }
              var11Lifetime1Lifetime1 = new int[stackIn_148_0];
              var9Lifetime1Lifetime1 = var11Lifetime1Lifetime1;
              var4Lifetime1Lifetime1 = var9Lifetime1Lifetime1;
              var5Lifetime1Lifetime1 = 0;
              while (true) {
                if (this.field_c > var5Lifetime1Lifetime1) {
                  stackIn_157_0 = var2Lifetime1Lifetime1;
                  stackIn_157_1 = var5Lifetime1Lifetime1;
                } else {
                  var10Lifetime1Lifetime1 = var2Lifetime1Lifetime1;
                  var11Lifetime1Lifetime1 = var9Lifetime1Lifetime1;
                  stackIn_157_0 = var10Lifetime1Lifetime1;
                  stackIn_157_1 = 109;
                }
                var10Lifetime1Lifetime1 = var2Lifetime1Lifetime1;
                var11Lifetime1Lifetime1 = var9Lifetime1Lifetime1;
                IncomingSpecial.sortObjectsByIntKeyWithIntGuard(stackIn_157_0, stackIn_157_1, var11Lifetime1Lifetime1);
                this.field_f.placePlayerRoster(this.field_e, var10Lifetime1Lifetime1, false);
                System.gc();
                this.field_d = true;
                this.field_g.field_u = false;
                Crc32Table.handleCurrentTutorialEvent(18, (byte) 119);
                break scanLoop1;
              }
            }
          }
          FoodListSelectionState.field_c = 0;
          return;
        }
        if (MartyrAnimation.field_x) {
          this.field_g.field_u = true;
          this.field_g.updateComponentTreeInput(19842, true);
          if (!this.field_d && this.field_g.field_R == 1 && (0 < this.field_c &&
            this.field_c <= this.field_f.field_h.field_k)) {
            var10Lifetime2 = new CreatureActor[this.field_c];
            var2Lifetime2 = var10Lifetime2;
            var3Lifetime2 = 0;
            var4_intLifetime2 = 0;
            boolean decompiledNaturalLoopExit1 = false;
            while (!(decompiledNaturalLoopExit1 = (8 <= var4_intLifetime2))) {
              stackIn_174_0 = ~(this.field_e & 1 << var4_intLifetime2);
              if (var6 == 0) {
                if (stackIn_174_0 != -1) {
                  incrementValue$4 = var3Lifetime2;
                  var3Lifetime2++;
                  var2Lifetime2[incrementValue$4] = this.field_b[var4_intLifetime2];
                }
                var4_intLifetime2++;
                continue;
              }
              break;
            }
            if (decompiledNaturalLoopExit1) {
              stackIn_174_0 = this.field_c;
            }
            var11Lifetime2 = new int[stackIn_174_0];
            var9Lifetime2 = var11Lifetime2;
            var4Lifetime2 = var9Lifetime2;
            var5Lifetime2 = 0;
            while (true) {
              if (this.field_c <= var5Lifetime2) {
                var10Lifetime2Lifetime1 = var2Lifetime2;
                var11Lifetime2Lifetime1 = var9Lifetime2;
                stackIn_183_0 = var10Lifetime2Lifetime1;
                stackIn_183_1 = 109;
                break;
              }
              stackIn_183_0 = var2Lifetime2;
              stackIn_183_1 = var5Lifetime2;
              if (var6 == 0) {
                if (stackIn_183_0[stackIn_183_1] == null) {
                  var10Lifetime2Lifetime1 = var2Lifetime2;
                  var11Lifetime2Lifetime1 = var9Lifetime2;
                  var11Lifetime2Lifetime1[var5Lifetime2] = 2147483647;
                } else {
                  var10Lifetime2Lifetime1 = var2Lifetime2;
                  var11Lifetime2Lifetime1 = var9Lifetime2;
                  var4Lifetime2[var5Lifetime2] = -var10Lifetime2Lifetime1[var5Lifetime2].field_s.field_k[1];
                }
                var5Lifetime2++;
                continue;
              }
              break;
            }
            var10Lifetime2Lifetime2 = var2Lifetime2;
            var11Lifetime2Lifetime2 = var9Lifetime2;
            IncomingSpecial.sortObjectsByIntKeyWithIntGuard(stackIn_183_0, stackIn_183_1, var11Lifetime2Lifetime2);
            this.field_f.placePlayerRoster(this.field_e, var10Lifetime2Lifetime2, false);
            System.gc();
            this.field_d = true;
            this.field_g.field_u = false;
            Crc32Table.handleCurrentTutorialEvent(18, (byte) 119);
          }
          FoodListSelectionState.field_c = 0;
          return;
        }
        this.field_g.field_u = false;
        if (var6 != 0) {
          this.field_g.field_u = true;
        }
        this.field_g.updateComponentTreeInput(19842, true);
        if (this.field_d) {
          FoodListSelectionState.field_c = 0;
          return;
        }
        if (this.field_g.field_R != 1) {
          FoodListSelectionState.field_c = 0;
          return;
        }
        if (0 >= this.field_c) {
          FoodListSelectionState.field_c = 0;
          return;
        }
        if (this.field_c <= this.field_f.field_h.field_k) {
          var10Lifetime3 = new CreatureActor[this.field_c];
          var2Lifetime3 = var10Lifetime3;
          var3Lifetime3 = 0;
          var4_intLifetime3 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (8 <= var4_intLifetime3))) {
            stackIn_121_0 = ~(this.field_e & 1 << var4_intLifetime3);
            if (var6 == 0) {
              if (stackIn_121_0 != -1) {
                incrementValue$5 = var3Lifetime3;
                var3Lifetime3++;
                var2Lifetime3[incrementValue$5] = this.field_b[var4_intLifetime3];
              }
              var4_intLifetime3++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_121_0 = this.field_c;
          }
          var11Lifetime3 = new int[stackIn_121_0];
          var9Lifetime3 = var11Lifetime3;
          var4Lifetime3 = var9Lifetime3;
          var5Lifetime3 = 0;
          while (true) {
            if (this.field_c <= var5Lifetime3) {
              var10Lifetime3Lifetime1 = var2Lifetime3;
              var11Lifetime3Lifetime1 = var9Lifetime3;
              stackIn_130_0 = var10Lifetime3Lifetime1;
              stackIn_130_1 = 109;
              break;
            }
            stackIn_130_0 = var2Lifetime3;
            stackIn_130_1 = var5Lifetime3;
            if (var6 == 0) {
              if (stackIn_130_0[stackIn_130_1] == null) {
                var10Lifetime3Lifetime1 = var2Lifetime3;
                var11Lifetime3Lifetime1 = var9Lifetime3;
                var11Lifetime3Lifetime1[var5Lifetime3] = 2147483647;
              } else {
                var10Lifetime3Lifetime1 = var2Lifetime3;
                var11Lifetime3Lifetime1 = var9Lifetime3;
                var4Lifetime3[var5Lifetime3] = -var10Lifetime3Lifetime1[var5Lifetime3].field_s.field_k[1];
              }
              var5Lifetime3++;
              continue;
            }
            break;
          }
          var10Lifetime3Lifetime2 = var2Lifetime3;
          var11Lifetime3Lifetime2 = var9Lifetime3;
          IncomingSpecial.sortObjectsByIntKeyWithIntGuard(stackIn_130_0, stackIn_130_1, var11Lifetime3Lifetime2);
          this.field_f.placePlayerRoster(this.field_e, var10Lifetime3Lifetime2, false);
          System.gc();
          this.field_d = true;
          this.field_g.field_u = false;
          Crc32Table.handleCurrentTutorialEvent(18, (byte) 119);
        }
        FoodListSelectionState.field_c = 0;
        return;
    }

    CreatureSelectPanel(BattleScreen param0, UiComponent param1, CreatureProfile[] param2) {
        int incrementValue$0 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        CreatureProfile[] var5_ref_rk__ = null;
        int var5 = 0;
        int var6 = 0;
        CreatureProfile var7 = null;
        BattleCreature var8 = null;
        CreatureActor var9 = null;
        int var10 = 0;
        var10 = BachelorFridge.field_y;
        this.field_e = 0;
        try {
          this.field_f = param0;
          this.field_b = new CreatureActor[8];
          var4_int = 0;
          var5_ref_rk__ = param2;
          var6 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var6 >= var5_ref_rk__.length))) {
            var7 = var5_ref_rk__[var6];
            if (var10 == 0) {
              if (var7 != null) {
                var8 = new BattleCreature(var7, this.field_f.field_h, this.field_f.field_n, -1);
                var9 = new CreatureActor(var8);
                var9.restoreCreatureRestingPose(false);
                incrementValue$0 = var4_int;
                var4_int++;
                this.field_b[incrementValue$0] = var9;
              }
              var6++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            this.field_g = new UiComponent("commit", param1, 490, 430, 100, 40, VoronoiNoiseOperator.field_p);
            this.field_a = new UiComponent[8];
          }
          var5 = 0;
          while (true) {
            if (var5 >= 8) {
              return;
            }
            this.field_a[var5] = new UiComponent("" + var5, param1, FridgeItemGridPositions.field_a[var5][0], FridgeItemGridPositions.field_a[var5][1], 100, 100, "");
            var5++;
            if (var10 != 0) {
              return;
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_18_0 = var4;
          stackIn_18_1 = new StringBuilder().append("up.<init>(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param2 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    static {
    }
}
