/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MineEntity {
    private int field_d;
    private int field_k;
    static String[] field_a;
    private int field_o;
    private int field_j;
    int field_i;
    private int field_m;
    private int field_f;
    int field_g;
    private int field_c;
    int field_p;
    int field_h;
    int field_b;
    private boolean field_e;
    private int field_l;
    int field_n;

    final void drawEntityGlow(boolean param0) {
        int var8 = 0;
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        int var9 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        var9 = MinerDisturbance.field_ab;
        try {
          if (param0) {
            this.field_m = -58;
          }
          var2_int = 16 + (this.field_k / 10 + this.field_n * 32) - ToggleEndGameScreenAction.field_c;
          var3 = 16 + (this.field_f / 10 + this.field_p * 32) - ClientException.field_d;
          var4 = MineGridAndClientState.field_b[this.field_n][this.field_p].field_i;
          if (var4 < 1) {
            var4 = 1;
          }
          if (255 < var4) {
            var4 = 255;
          }
          if (this.field_d < var4) {
            this.field_d = this.field_d + 1;
          }
          if (var4 < this.field_d) {
            this.field_d = this.field_d - 1;
          }
          var5 = this.field_k / 10 + (32 * this.field_n - 32 * NanoFrameTimer.field_k) - PlaceSnowEditorTool.field_d / 10;
          var6 = -(SavedDataWriteRequest.field_t * 32) - (IsaacRandom.field_i / 10 - this.field_p * 32 - this.field_f / 10);
          var7 = (int)Math.sqrt((double)(var6 * var6 + var5 * var5)) / this.field_d;
          var2_int = (int)((double)var2_int + (double)var7 * Math.sin((double)LoadingStatusDisplay.field_d * 3.14 / 16384.0) / 3.0);
          var3 = (int)((double)var3 + Math.cos((double)LoadingStatusDisplay.field_d * 3.14 / 16384.0) * (double)var7 / 3.0);
          for (var8 = 0; var8 < 4; var8++) {
            SoftwareRasterizer.fillCircleAlpha(var2_int, var3, -(var8 * 8) + 64, 16777215, 16);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "gf.H(" + param0 + ')');
        }
    }

    final void drawEntityThroughVisibleSubtiles(int param0) {
        int var12 = 0;
        int var14 = 0;
        int stackIn_18_0 = 0;
        Sprite stackIn_27_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Sprite var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var13 = 0;
        int var15 = 0;
        Sprite var16 = null;
        int var2_intLifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        int var7Lifetime1;
        int var10Lifetime1;
        var15 = MinerDisturbance.field_ab;
        try {
          if (this.field_h != 19 &&
            this.field_h != 9) {
            return;
          }
          if (MineGridAndClientState.field_b[this.field_n][this.field_p].field_V) {
            if (!MineTile.field_O.hasOilInTile(this.field_p, 2, this.field_n) &&
              !MineGridAndClientState.field_b[this.field_n][this.field_p].field_A) {
              return;
            }
            if (this.field_d > 0) {
              var2_int = 32 * this.field_n + (this.field_k / 10 - PlaceSnowEditorTool.field_d / 10 - 32 * NanoFrameTimer.field_k);
              var3 = this.field_f / 10 + (32 * this.field_p + (-(IsaacRandom.field_i / 10) - 32 * SavedDataWriteRequest.field_t));
              var4 = (int)Math.sqrt((double)(var2_int * var2_int + var3 * var3)) / this.field_d;
              if (var4 > 100) {
                return;
              }
            }
            var2_intLifetime1 = -ToggleEndGameScreenAction.field_c + 32 * this.field_n + this.field_k / 10;
            var3Lifetime1 = -ClientException.field_d + (this.field_p * 32 + this.field_f / 10);
            stackIn_18_0 = (!MineTile.hasWaterAtTileOffset(this.field_n, this.field_p, 1, 1)) ? 0 : 1;
            var4Lifetime1 = stackIn_18_0;
            var5 = (this.field_c & 63) / 16;
            if (this.field_i == 0) {
              var5 = 0;
            }
            if (19 != this.field_h) {
              var7 = 91 + this.field_j / 10 % 5;
              if (0 > this.field_m) {
                var7 = 59;
              }
              if (this.field_m > 0) {
                var7 = 60;
              }
              if (this.field_m > 10) {
                var7 = 61;
              }
              var6 = DisplaySupport.field_h[var7];
            } else {
              if (var4Lifetime1 != 0) {
                stackIn_27_0 = MusicPatch.field_o[var5 + 4];
              } else {
                stackIn_27_0 = MusicPatch.field_o[var5 + 0];
              }
              var16 = stackIn_27_0;
              var6 = var16;
              var3Lifetime1 = var3Lifetime1 + (-var16.field_A + 32);
            }
            if (MineGridAndClientState.field_b[this.field_n][this.field_p].field_A) {
              var3Lifetime1 += 8;
              if (this.field_i < 0) {
                var6.copyMirroredHorizontally().drawGrayModulated(var2_intLifetime1, 32 + var3Lifetime1 - var6.field_A, 9348351);
              } else {
                var6.drawGrayModulated(var2_intLifetime1, 32 + var3Lifetime1 - var6.field_A, 9348351);
              }
              var3Lifetime1 -= 8;
            }
            var7Lifetime1 = 4 * this.field_n - (-(this.field_k / 80) + 1);
            var8 = -1 + (this.field_f / 80 + this.field_p * 4);
            var11 = -68 % ((-35 - param0) / 44);
            var9 = -ToggleEndGameScreenAction.field_c + var7Lifetime1 * 8;
            var10 = var8 * 8 - ClientException.field_d;
            for (var12 = 0; var12 <= 6; var12++) {
              var10Lifetime1 = -ClientException.field_d + 8 * var8;
              var13 = var8;
              for (var14 = 0; var14 <= 5; var14++) {
                if (MineTile.field_O.hasOilAtSubtile(var7Lifetime1, var13, (byte) 61)) {
                  SoftwareRasterizer.setClip(var9, var10Lifetime1, var9 + 8, var10Lifetime1 + 8);
                  if (this.field_i >= 0) {
                    var6.draw(var2_intLifetime1, var3Lifetime1);
                  } else {
                    var6.drawHorizontalFlip(var2_intLifetime1, var3Lifetime1);
                  }
                }
                var13++;
                var10Lifetime1 += 8;
              }
              var9 += 8;
              var7Lifetime1++;
            }
            SoftwareRasterizer.resetClip();
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "gf.C(" + param0 + ')');
        }
    }

    final void drawEntitySprite(int param0) {
        int stackIn_51_0 = 0;
        Sprite stackIn_55_0 = null;
        int stackIn_81_0 = 0;
        Sprite stackIn_87_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Sprite var5_ref_ea = null;
        Sprite var6 = null;
        int var7 = 0;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        var7 = MinerDisturbance.field_ab;
        try {
          var2_int = this.field_k / 10 + (this.field_n * 32 - ToggleEndGameScreenAction.field_c);
          var3 = -ClientException.field_d + (32 * this.field_p + this.field_f / 10);
          if (this.isGemstone((byte) 103)) {
            AccountDialogHostState.field_d[this.field_h].draw(var2_int, var3);
          }
          if (param0 != -12) {
            this.drawEntityGlow(false);
          }
          if (17 == this.field_h) {
            PlaceWalrusEditorTool.field_d[0].drawTransparentWithIntensity(-16 + var2_int, var3, 128);
          } else {
            if (6 != this.field_h) {
              if (this.field_h != 7 &&
                this.field_h != 15 &&
                this.field_h != 18 &&
                this.field_h != 22) {
                if (20 == this.field_h) {
                  if (this.field_g == 0) {
                    if (this.field_b >= 250) {
                      ArchiveIndex.field_j[4].draw(var2_int, var3);
                      return;
                    }
                    ArchiveIndex.field_j[5 * this.field_b / 250].draw(var2_int, var3);
                    return;
                  }
                  if (5 > this.field_g) {
                    WeightedLruCache.field_a[this.field_g].draw(-16 + var2_int, var3);
                    return;
                  }
                } else {
                  if (this.field_h == 8) {
                    AgeValidator.field_k[this.field_g].draw(-16 + var2_int, var3 - 48);
                    return;
                  }
                  if (9 == this.field_h) {
                    var4 = 91 + this.field_j / 10 % 5;
                    if (this.field_m < 0) {
                      var4 = 59;
                    }
                    if (0 < this.field_m) {
                      var4 = 60;
                    }
                    if (this.field_m > 10) {
                      var4 = 61;
                    }
                    if (0 <= this.field_i) {
                      MineScoreAndPlayerAssets.field_a[var4].draw(var2_int, var3);
                      return;
                    }
                    MineScoreAndPlayerAssets.field_a[var4].drawHorizontalFlip(var2_int, var3);
                    return;
                  }
                  if (21 == this.field_h) {
                    stackIn_51_0 = (!MineTile.hasWaterAtTileOffset(this.field_n, this.field_p, 1, 1)) ? 0 : 1;
                    var4Lifetime1 = stackIn_51_0;
                    if (var4Lifetime1 == 0) {
                      stackIn_55_0 = MineIntroAndHintSupport.field_b[0];
                    } else {
                      stackIn_55_0 = MineIntroAndHintSupport.field_b[1];
                    }
                    var5_ref_ea = stackIn_55_0;
                    if (0 > this.field_i) {
                      var5_ref_ea.drawHorizontalFlip(var2_int, -var5_ref_ea.field_A + (32 + var3));
                      return;
                    }
                    var5_ref_ea.draw(var2_int, var3 + (32 - var5_ref_ea.field_A));
                    return;
                  }
                  if (this.field_h == 19) {
                    stackIn_81_0 = (!MineTile.hasWaterAtTileOffset(this.field_n, this.field_p, 1, 1)) ? 0 : 1;
                    var4Lifetime2 = stackIn_81_0;
                    var5 = (this.field_c & 63) / 16;
                    if (this.field_i == 0) {
                      var5 = 0;
                    }
                    if (var4Lifetime2 != 0) {
                      stackIn_87_0 = TitleMusicAndTextSupport.field_e[var5 + 4];
                    } else {
                      stackIn_87_0 = TitleMusicAndTextSupport.field_e[var5 + 0];
                    }
                    var6 = stackIn_87_0;
                    if (this.field_i < 0) {
                      var6.drawHorizontalFlip(var2_int, -var6.field_A + 32 + var3);
                      return;
                    }
                    var6.draw(var2_int, 32 + (var3 - var6.field_A));
                    return;
                  }
                  if (10 != this.field_h) {
                    if (12 <= this.field_h &&
                      this.field_h < 16) {
                      var4Lifetime3 = MineGridAndClientState.field_b[this.field_n][this.field_p].field_i;
                      if (0 > var4Lifetime3) {
                        var4Lifetime3 = 0;
                      }
                      if (var4Lifetime3 > 255) {
                        var4Lifetime3 = 255;
                      }
                      MineScoreAndPlayerAssets.field_a[-12 + (this.field_h + 37)].drawTransparentWithIntensity(var2_int, var3, var4Lifetime3);
                      return;
                    }
                  } else {
                    if (MineGridAndClientState.field_b[this.field_n][this.field_p].field_i == 0) {
                      if (this.field_g != 1 &&
                        this.field_b / 25 % 2 != 0) {
                        return;
                      }
                      if (!MineGridAndClientState.field_b[this.field_n][this.field_p].field_V) {
                        MineScoreAndPlayerAssets.field_a[62].draw(var2_int, var3);
                        return;
                      }
                    }
                  }
                }
                return;
              }
              if (0 != this.field_g) {
                PlaceWalrusEditorTool.field_d[4 + this.field_g].draw(-16 + var2_int, var3);
              } else {
                if (this.field_b < 250) {
                  MarkerSlider.field_O[this.field_b * 5 / 250].draw(var2_int, var3);
                } else {
                  MarkerSlider.field_O[4].draw(var2_int, var3);
                }
              }
            } else {
              if (this.field_g != 0) {
                PlaceWalrusEditorTool.field_d[4 + this.field_g].draw(-16 + var2_int, var3);
              } else {
                if (!MineTile.hasWaterAtTileOffset(this.field_n, this.field_p, 3, 3)) {
                  if (this.field_b >= 240) {
                    PlaceWalrusEditorTool.field_d[1].draw(-16 + var2_int, var3);
                  } else {
                    PlaceWalrusEditorTool.field_d[0].draw(-16 + var2_int, var3);
                    PlaceWalrusEditorTool.field_d[this.field_b / 10 % 3 + 2].draw(-16 + var2_int - 3 * this.field_b / 250, this.field_b * 3 / 250 + var3);
                  }
                } else {
                  PlaceWalrusEditorTool.field_d[0].drawTransparentWithIntensity(var2_int - 16, var3, 128);
                }
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "gf.F(" + param0 + ')');
        }
    }

    final boolean usesGlowRenderPass(boolean param0) {
        boolean stackIn_10_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0) {
            return false;
          }
          stackIn_10_0 = (this.field_h == 9) || (19 == this.field_h) || (this.field_h == 21);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "gf.A(" + param0 + ')');
        }
    }

    private final boolean isGemstone(byte param0) {
        boolean stackIn_6_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0 < 92) {
            this.field_f = -74;
          }
          stackIn_6_0 = !(this.field_h >= 6);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "gf.I(" + param0 + ')');
        }
    }

    private final void updateMythMovement(int param0, boolean param1) {
        int fieldTemp$0 = 0;
        int stackIn_14_0 = 0;
        int stackIn_15_1 = 0;
        int stackIn_29_0 = 0;
        int stackIn_30_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        var7 = MinerDisturbance.field_ab;
        try {
          this.field_j = this.field_j + 1;
          if (this.field_j > 100) {
            this.field_j = this.field_j - 100;
          }
          if (MineTile.hasWaterAtTileOffset(this.field_n, this.field_p, 1, 1)) {
            if (MineGridAndClientState.field_b[this.field_n][this.field_p + 1].isSolidTile()) {
              this.field_m = this.field_m - 40;
            } else {
              this.field_m = this.field_m - 20;
            }
          }
          if (MineGridAndClientState.field_b[1 + this.field_n][this.field_p].field_a) {
            this.field_b = this.field_b + 1;
            if (this.field_b > 250) {
              if (100.0 * Math.random() < 50.0) {
                stackIn_14_0 = 1;
                if (MineGridAndClientState.field_b[1 + this.field_n][1 + this.field_p].field_b) {
                  stackIn_15_1 = 0;
                } else {
                  stackIn_15_1 = 1;
                }
                if (stackIn_14_0 == stackIn_15_1) {
                  MineGridAndClientState.field_b[this.field_n + 1][1 + this.field_p].field_a = false;
                  SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 97)] = new MineEntity(this.field_n + 1, this.field_p + 1, 8);
                }
              }
              if (100.0 * Math.random() < 50.0 &&
                !MineGridAndClientState.field_b[1 + this.field_n][this.field_p - 1].field_b) {
                MineGridAndClientState.field_b[1 + this.field_n][-1 + this.field_p].field_a = false;
                SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 59)] = new MineEntity(this.field_n + 1, this.field_p - 1, 8);
              }
              if (100.0 * Math.random() < 50.0 &&
                this.field_n < 30) {
                stackIn_29_0 = 0;
                if (MineGridAndClientState.field_b[this.field_n + 1][this.field_p].field_b) {
                  stackIn_30_1 = 0;
                } else {
                  stackIn_30_1 = 1;
                }
                if (stackIn_29_0 == stackIn_30_1) {
                  this.field_m = -40;
                } else {
                  MineGridAndClientState.field_b[1 + this.field_n][this.field_p].field_a = false;
                  SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 95)] = new MineEntity(this.field_n + 1, this.field_p, 8);
                }
              }
            }
          }
          if (MineGridAndClientState.field_b[this.field_n - 1][this.field_p].field_a) {
            this.field_b = this.field_b + 1;
            if (this.field_b > 250) {
              if (50.0 > 100.0 * Math.random() &&
                !MineGridAndClientState.field_b[-1 + this.field_n][this.field_p + 1].field_b) {
                MineGridAndClientState.field_b[this.field_n - 1][1 + this.field_p].field_a = false;
                SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 114)] = new MineEntity(this.field_n + 1, this.field_p + 1, 8);
              }
              if (50.0 > Math.random() * 100.0 &&
                !MineGridAndClientState.field_b[this.field_n - 1][this.field_p - 1].field_b) {
                MineGridAndClientState.field_b[this.field_n - 1][this.field_p - 1].field_a = false;
                SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 76)] = new MineEntity(1 + this.field_n, this.field_p - 1, 8);
              }
              if (50.0 > 100.0 * Math.random() &&
                this.field_n > 1) {
                if (MineGridAndClientState.field_b[this.field_n - 1][this.field_p].field_b) {
                  this.field_m = -40;
                } else {
                  MineGridAndClientState.field_b[-1 + this.field_n][this.field_p].field_a = false;
                  SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 64)] = new MineEntity(this.field_n - 1, this.field_p, 8);
                }
              }
            }
          }
          if (this.field_b > 250) {
            if (!MineGridAndClientState.field_b[this.field_n][this.field_p + 1].field_a) {
              if (this.field_k > 20) {
                this.field_k = this.field_k - 10;
              } else {
                if (this.field_k < -20) {
                  this.field_k = this.field_k + 10;
                }
              }
            }
            this.field_b = this.field_b - 250;
          }
          fieldTemp$0 = this.field_o;
          this.field_o = this.field_o + 1;
          if (600 < fieldTemp$0 &&
            MineGridAndClientState.field_b[this.field_n][this.field_p].field_i < 120) {
            var3_int = 0;
            var4 = 0;
            scanLoop1: while (true) {
              if (var4 < SocketArchiveNetworkClient.field_p.length) {
                if (null != SocketArchiveNetworkClient.field_p[var4] &&
                  SocketArchiveNetworkClient.field_p[var4].field_h == 10) {
                  var5 = -this.field_n + SocketArchiveNetworkClient.field_p[var4].field_n;
                  var6 = SocketArchiveNetworkClient.field_p[var4].field_p - this.field_p;
                  if (var5 * var5 + var6 * var6 < 36) {
                    SocketArchiveNetworkClient.field_p[var4].field_n = this.field_n;
                    SocketArchiveNetworkClient.field_p[var4].field_p = this.field_p;
                    var3_int = 1;
                    break scanLoop1;
                  }
                }
                var4++;
                continue;
              }
              break;
            }
            if (var3_int == 0) {
              SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 117)] = new MineEntity(this.field_n, this.field_p, 10);
            }
            this.field_o = 0;
          }
          if (MineGridAndClientState.field_b[this.field_n][this.field_p].field_i > 120) {
            if (NanoFrameTimer.field_k > this.field_n &&
              this.field_i < 40) {
              this.field_i = this.field_i + 2;
            }
            if (SavedDataWriteRequest.field_t < this.field_p &&
              param1) {
              this.field_m = -40;
            }
            if (this.field_n > NanoFrameTimer.field_k &&
              this.field_i > -40) {
              this.field_i = this.field_i - 2;
            }
            if (BeveledFrameFactory.field_b &&
              MineGridAndClientState.field_b[this.field_n][this.field_p].field_V) {
              MineHintAndSpriteState.queueMineHintIfEligible(true, 1, 32 * this.field_p, 32 * this.field_n);
            }
            if (NanoFrameTimer.field_k == this.field_n &&
              this.field_p == SavedDataWriteRequest.field_t &&
              !ProgressRecordSubmission.isOutsideMineRun(param0 ^ -10296)) {
              PlaceRockEditorTool.setMineRunEndState((byte) -38, 7);
            }
          } else {
            if (this.field_g != 0) {
              if (-10 < this.field_i) {
                this.field_i = this.field_i - 2;
              }
              if (MineGridAndClientState.field_b[-1 + this.field_n][this.field_p].field_a) {
                this.field_g = 0;
              }
            } else {
              if (10 > this.field_i) {
                this.field_i = this.field_i + 2;
              }
              if (MineGridAndClientState.field_b[1 + this.field_n][this.field_p].field_a) {
                this.field_g = 1;
              }
            }
          }
          if (param0 != 21161) {
            return;
          }
          if (!MineGridAndClientState.field_b[this.field_n][this.field_p].field_a &&
            !MineTile.field_O.hasBurningOilInTile(this.field_n, this.field_p, (byte) 50)) {
            if (!(MineTile.getLavaLevelAtTileOffset(this.field_n, this.field_p, 1, 1) <= 0)) {
              this.field_b = 0;
              this.field_h = 8;
              this.field_g = 0;
            }
          } else {
            this.field_b = 250;
            this.field_h = 16;
            this.field_g = 0;
          }
          if (this.field_m < -40) {
            this.field_m = -40;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var3), "gf.G(" + param0 + ',' + param1 + ')');
        }
    }

    private final void updateWalrusMovement(boolean param0) {
        int fieldTemp$0 = 0;
        int stackIn_10_0 = 0;
        boolean stackIn_23_1 = false;
        int stackIn_29_0 = 0;
        int stackIn_40_0 = 0;
        int stackIn_41_1 = 0;
        int stackIn_106_0 = 0;
        int stackIn_113_0 = 0;
        int stackIn_121_0 = 0;
        int stackIn_125_0 = 0;
        int stackIn_129_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        double var8 = 0.0;
        int var8_int = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var4Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        var11 = MinerDisturbance.field_ab;
        try {
          this.field_c = this.field_c + 1;
          if (BeveledFrameFactory.field_b &&
            MineGridAndClientState.field_b[this.field_n][this.field_p].field_V) {
            MineHintAndSpriteState.queueMineHintIfEligible(true, 32, this.field_p * 32, 32 * this.field_n);
          }
          stackIn_10_0 = (120 >= MineGridAndClientState.field_b[this.field_n][this.field_p].field_i) ? 0 : 1;
          var2_int = stackIn_10_0;
          if (this.field_l > 32) {
            if (var2_int != 0 &&
              !this.field_e) {
              MarkerSlider.playMineSound(44, 58);
            } else {
              if (var2_int == 0 &&
                this.field_e) {
                MarkerSlider.playMineSound(45, 69);
              }
            }
            this.field_l = 0;
          }
          stackIn_23_1 = (var2_int != 0);
          this.field_e = stackIn_23_1;
          if (var2_int != 0) {
            stackIn_29_0 = (this.field_p < SavedDataWriteRequest.field_t) ? 1 : 0;
          } else {
            stackIn_29_0 = 0;
          }
          var3 = stackIn_29_0;
          if (MineGridAndClientState.field_b[this.field_n + 1][this.field_p].field_a) {
            this.field_b = this.field_b + 1;
            if (this.field_b > 150 &&
              50.0 > Math.random() * 100.0 &&
              this.field_n < 30 &&
              !MineGridAndClientState.field_b[1 + this.field_n][this.field_p].field_b) {
              MineGridAndClientState.field_b[1 + this.field_n][this.field_p].field_a = false;
              SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 71)] = new MineEntity(this.field_n + 1, this.field_p, 8);
            }
          } else {
            if (var3 != 0 &&
              MineGridAndClientState.field_b[this.field_n + 1][1 + this.field_p].field_a) {
              this.field_b = this.field_b + 1;
              if (150 < this.field_b &&
                50.0 > Math.random() * 100.0 &&
                this.field_n < 30) {
                stackIn_40_0 = 1;
                if (MineGridAndClientState.field_b[this.field_n + 1][1 + this.field_p].field_b) {
                  stackIn_41_1 = 0;
                } else {
                  stackIn_41_1 = 1;
                }
                if (stackIn_40_0 == stackIn_41_1) {
                  MineGridAndClientState.field_b[1 + this.field_n][this.field_p + 1].field_a = false;
                  SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 95)] = new MineEntity(this.field_n + 1, this.field_p + 1, 8);
                }
              }
            }
          }
          if (MineGridAndClientState.field_b[-1 + this.field_n][this.field_p].field_a) {
            this.field_b = this.field_b + 1;
            if (this.field_b > 150 &&
              50.0 > Math.random() * 100.0 &&
              this.field_n > 1 &&
              !MineGridAndClientState.field_b[-1 + this.field_n][this.field_p].field_b) {
              MineGridAndClientState.field_b[-1 + this.field_n][this.field_p].field_a = false;
              SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 63)] = new MineEntity(this.field_n - 1, this.field_p, 8);
            }
          } else {
            if (var3 != 0 &&
              MineGridAndClientState.field_b[this.field_n - 1][this.field_p + 1].field_a) {
              this.field_b = this.field_b + 1;
              if (150 < this.field_b &&
                50.0 > Math.random() * 100.0 &&
                this.field_n < 30 &&
                !MineGridAndClientState.field_b[this.field_n - 1][1 + this.field_p].field_b) {
                MineGridAndClientState.field_b[this.field_n - 1][1 + this.field_p].field_a = false;
                SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 111)] = new MineEntity(-1 + this.field_n, 1 + this.field_p, 8);
              }
            }
          }
          if (this.field_b > 150) {
            if (!MineGridAndClientState.field_b[this.field_n][this.field_p + 1].field_a) {
              if (this.field_k > 20) {
                this.field_k = this.field_k - 10;
              } else {
                if (this.field_k < -20) {
                  this.field_k = this.field_k + 10;
                }
              }
            }
            this.field_b = this.field_b - 150;
          }
          fieldTemp$0 = this.field_o;
          this.field_o = this.field_o + 1;
          if (fieldTemp$0 > 600 &&
            MineGridAndClientState.field_b[this.field_n][this.field_p].field_i < 120) {
            var4 = 0;
            var5 = 0;
            scanLoop1: while (true) {
              if (var5 < SocketArchiveNetworkClient.field_p.length) {
                if (null != SocketArchiveNetworkClient.field_p[var5] &&
                  10 == SocketArchiveNetworkClient.field_p[var5].field_h) {
                  var6 = SocketArchiveNetworkClient.field_p[var5].field_n - this.field_n;
                  var7 = SocketArchiveNetworkClient.field_p[var5].field_p - this.field_p;
                  if (var6 * var6 + var7 * var7 < 36) {
                    SocketArchiveNetworkClient.field_p[var5].field_n = this.field_n;
                    var4 = 1;
                    SocketArchiveNetworkClient.field_p[var5].field_p = this.field_p;
                    break scanLoop1;
                  }
                }
                var5++;
                continue;
              }
              break;
            }
            if (var4 == 0) {
              SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 93)] = new MineEntity(this.field_n, this.field_p, 10);
            }
            this.field_o = 0;
          }
          var4Lifetime1 = 40;
          var5Lifetime1 = 2;
          stackIn_106_0 = (!MineTile.hasWaterAtTileOffset(this.field_n, this.field_p, 1, 2)) ? 0 : 1;
          var6Lifetime1 = stackIn_106_0;
          if (var6Lifetime1 == 0) {
            var4Lifetime1 = 6;
          }
          stackIn_113_0 = (!MineTile.hasWaterAtTileOffset(this.field_n, this.field_p - 1, 1, 1)) ? 0 : 1;
          var7Lifetime1 = stackIn_113_0;
          if (!param0) {
            return;
          }
          if (var2_int == 0) {
            if (0 == this.field_g) {
              if (this.field_i < 10) {
                this.field_i = this.field_i + var5Lifetime1;
              }
              if (MineGridAndClientState.field_b[this.field_n + 1][this.field_p].field_a ||
                MineGridAndClientState.field_b[1 + this.field_n][this.field_p].field_b) {
                this.field_g = 1;
              }
            } else {
              if (-10 < this.field_i) {
                this.field_i = this.field_i - var5Lifetime1;
              }
              if (MineGridAndClientState.field_b[-1 + this.field_n][this.field_p].field_a ||
                MineGridAndClientState.field_b[this.field_n - 1][this.field_p].field_b) {
                this.field_g = 0;
              }
            }
            if (var6Lifetime1 != 0) {
              var8 = Math.sin((double)(100 * this.field_c));
              if (0.0 < var8) {
                if (-var4Lifetime1 < this.field_m) {
                  this.field_m = this.field_m - 1;
                }
                if (var7Lifetime1 == 0) {
                  this.field_m = 0;
                }
              } else {
                if (var4Lifetime1 > this.field_m) {
                  this.field_m = this.field_m + 1;
                }
              }
            }
          } else {
            if (-1 + this.field_p > SavedDataWriteRequest.field_t &&
              var6Lifetime1 == 0) {
              stackIn_121_0 = 1;
            } else {
              stackIn_121_0 = 0;
            }
            var8_int = stackIn_121_0;
            stackIn_125_0 = (3 <= Math.abs(NanoFrameTimer.field_k - this.field_n)) ? 0 : 1;
            var9 = stackIn_125_0;
            stackIn_129_0 = (Math.abs(NanoFrameTimer.field_k - this.field_n) < 5) ? 0 : 1;
            var10 = stackIn_129_0;
            if (NanoFrameTimer.field_k > this.field_n &&
              this.field_i < var4Lifetime1) {
              if (var8_int == 0) {
                this.field_i = this.field_i + var5Lifetime1;
              } else {
                if (var9 != 0) {
                  this.field_i = this.field_i - var5Lifetime1;
                }
              }
            }
            if (this.field_n > NanoFrameTimer.field_k &&
              this.field_i > -var4Lifetime1) {
              if (var8_int != 0) {
                if (var9 != 0) {
                  this.field_i = this.field_i + var5Lifetime1;
                }
              } else {
                this.field_i = this.field_i - var5Lifetime1;
              }
            }
            if (var8_int != 0 &&
              this.field_i == 0) {
              if (var10 != 0) {
                if (this.field_n > NanoFrameTimer.field_k &&
                  -var4Lifetime1 < this.field_i) {
                  this.field_i = this.field_i - var5Lifetime1;
                }
                if (NanoFrameTimer.field_k > this.field_n &&
                  this.field_i < var4Lifetime1) {
                  this.field_i = this.field_i + var5Lifetime1;
                }
              }
              if (var9 != 0) {
                if (NanoFrameTimer.field_k < this.field_n &&
                  this.field_i < var4Lifetime1) {
                  this.field_i = this.field_i + var5Lifetime1;
                }
                if (this.field_n < NanoFrameTimer.field_k &&
                  -var4Lifetime1 < this.field_i) {
                  this.field_i = this.field_i - var5Lifetime1;
                }
              }
            }
            if (-var4Lifetime1 > this.field_i) {
              this.field_i = -var4Lifetime1;
            }
            if (var4Lifetime1 < this.field_i) {
              this.field_i = var4Lifetime1;
            }
            if (SavedDataWriteRequest.field_t < this.field_p &&
              var6Lifetime1 != 0 &&
              this.field_m > -var4Lifetime1) {
              this.field_m = this.field_m - 1;
              if (var7Lifetime1 == 0) {
                if (-SavedDataWriteRequest.field_t + this.field_p <= 2 &&
                  Math.abs(NanoFrameTimer.field_k - this.field_n) <= 3) {
                  this.field_m = 3 * -var4Lifetime1 / 2;
                } else {
                  this.field_m = 0;
                }
              }
            }
            if (this.field_m < -var4Lifetime1 * 4) {
              this.field_m = 4 * -var4Lifetime1;
            }
            if (SavedDataWriteRequest.field_t > this.field_p &&
              var6Lifetime1 != 0 &&
              var4Lifetime1 > this.field_m) {
              this.field_m = this.field_m + 1;
            }
            if (BeveledFrameFactory.field_b &&
              MineGridAndClientState.field_b[this.field_n][this.field_p].field_V) {
              MineHintAndSpriteState.queueMineHintIfEligible(true, 32, this.field_p * 32, 32 * this.field_n);
            }
            if (this.field_n == NanoFrameTimer.field_k &&
              SavedDataWriteRequest.field_t == this.field_p &&
              !ProgressRecordSubmission.isOutsideMineRun(-31391)) {
              PlaceRockEditorTool.setMineRunEndState((byte) -38, 10);
            }
          }
          if (!MineGridAndClientState.field_b[this.field_n][this.field_p].field_a &&
            !MineTile.field_O.hasBurningOilInTile(this.field_n, this.field_p, (byte) 120)) {
            return;
          }
          LoginCredentials.field_c = true;
          this.field_h = 16;
          this.field_b = 250;
          this.field_g = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "gf.D(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 >= -90) {
          return;
        }
        try {
          field_a = null;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "gf.E(" + param0 + ')');
        }
    }

    final MineEntity tickMineEntity(boolean param0) {
        boolean discarded$0 = false;
        MineEntity stackIn_42_0 = null;
        boolean stackIn_43_1 = false;
        int stackIn_196_0 = 0;
        Object stackIn_220_0 = null;
        Object stackIn_225_0 = null;
        int stackIn_246_0 = 0;
        boolean stackIn_257_1 = false;
        int stackIn_260_0 = 0;
        int stackIn_263_0 = 0;
        int stackIn_271_0 = 0;
        int stackIn_275_0 = 0;
        Object stackIn_320_0 = null;
        Object stackIn_354_0 = null;
        Object stackIn_377_0 = null;
        MineTile stackIn_513_0 = null;
        boolean stackIn_514_1 = false;
        Object stackIn_620_0 = null;
        Object stackIn_650_0 = null;
        MineEntity stackIn_675_0 = null;
        boolean stackIn_676_1 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        MineEntity var8_ref_gf = null;
        int var9 = 0;
        MineTile var9_ref_je = null;
        int var10 = 0;
        double var11_double = 0.0;
        int var11_int = 0;
        MineTile var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var3Lifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var4Lifetime5;
        int var4Lifetime6;
        int var4Lifetime7;
        int var4Lifetime8;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var5Lifetime4;
        int var5Lifetime5;
        int var5Lifetime6;
        int var5Lifetime7;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var6Lifetime4;
        int var6Lifetime5;
        int var6Lifetime6;
        int var7Lifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        int var7Lifetime4;
        int var7Lifetime5;
        int var7Lifetime6;
        int var8Lifetime1;
        int var8Lifetime2;
        int var9Lifetime1;
        int var9Lifetime2;
        int var10Lifetime1;
        int var10Lifetime2;
        int var11_intLifetime1;
        int var5Lifetime8;
        int var4Lifetime1Lifetime1;
        int var4Lifetime3Lifetime1;
        int var4Lifetime7Lifetime1;
        int var5Lifetime2Lifetime1;
        int var5Lifetime6Lifetime1;
        int var6Lifetime2Lifetime1;
        int var7Lifetime2Lifetime1;
        int var7Lifetime6Lifetime1;
        int var8Lifetime1Lifetime1;
        int var9Lifetime1Lifetime1;
        int var10Lifetime1Lifetime1;
        var16 = MinerDisturbance.field_ab;
        try {
          if (this.field_n < 1) {
            return null;
          }
          if (31 <= this.field_n) {
            return null;
          }
          if (this.field_p < 1) {
            return null;
          }
          if (MineTile.field_t - 1 <= this.field_p) {
            return null;
          }
          this.field_l = this.field_l + 1;
          this.field_c = this.field_c + 1;
          var2_int = 0;
          if (8 == this.field_h) {
            this.field_b = this.field_b + 1;
            if (this.field_b > 5) {
              this.field_g = this.field_g + 1;
              this.field_b = 0;
              if (3 < this.field_g) {
                return null;
              }
            }
          }
          if (this.field_h == 11) {
            this.field_b = 0;
            var3 = 0;
            {
              while ((var3 == 0)) {
                this.field_n = this.field_n + this.field_i;
                this.field_b = this.field_b + 1;
                if (this.field_n <= 0 ||
                  this.field_n >= 31) {
                  var3 = 1;
                }
                if (MineTile.field_I[this.field_n][this.field_p].field_a) {
                  var3 = 1;
                }
                if (this.field_b > 6) {
                  var3 = 1;
                }
                if (0 > this.field_g) {
                  continue;
                }
                for (var4 = 0; var4 < 1000; var4++) {
                  if (null != SocketArchiveNetworkClient.field_p[var4]) {
                    stackIn_42_0 = SocketArchiveNetworkClient.field_p[var4];
                    stackIn_43_1 = !(param0);
                    if (((MineEntity) (Object) stackIn_42_0).usesGlowRenderPass(stackIn_43_1) &&
                      SocketArchiveNetworkClient.field_p[var4].field_n >= this.field_n - 1 &&
                      this.field_p - 1 <= SocketArchiveNetworkClient.field_p[var4].field_p &&
                      SocketArchiveNetworkClient.field_p[var4].field_n <= 1 + this.field_n &&
                      this.field_p + 1 >= SocketArchiveNetworkClient.field_p[var4].field_p) {
                      var3 = 1;
                      if (SocketArchiveNetworkClient.field_p[var4].field_h == 19) {
                        LoginCredentials.field_c = true;
                      }
                      SocketArchiveNetworkClient.field_p[var4].field_h = 6;
                      SocketArchiveNetworkClient.field_p[var4].field_b = 250;
                    }
                  }
                }
              }
              {
                if (0 <= this.field_g) {
                  this.field_h = 6;
                  this.field_b = 250;
                } else {
                  this.field_b = 0;
                  this.field_h = 8;
                }
                this.field_g = 0;
              }
            }
          }
          if (this.field_f >= 0 &&
            this.field_m >= 0) {
            if (MineGridAndClientState.field_b[this.field_n][this.field_p + 1].isSolidTile()) {
              var2_int = 1;
            }
            if (-80 > this.field_k &&
              MineGridAndClientState.field_b[-1 + this.field_n][this.field_p + 1].isSolidTile()) {
              var2_int = 1;
            }
            if (this.field_k > 80 &&
              MineGridAndClientState.field_b[this.field_n + 1][this.field_p + 1].isSolidTile()) {
              var2_int = 1;
            }
          }
          var3Lifetime1 = MarkerSlider.getGameScoreMultiplier(false);
          if ((this.isGemstone((byte) 122) ||
            this.field_h >= 12) && this.field_h < 15) {
            if (12 <= this.field_h &&
              15 != this.field_h &&
              !ByteStorage.isMineHintShownOrSaved(13, 11764)) {
              var4Lifetime1 = -this.field_n + NanoFrameTimer.field_k;
              var5 = -this.field_p + SavedDataWriteRequest.field_t;
              if (var4Lifetime1 * var4Lifetime1 + var5 * var5 < 25) {
                MineHintAndSpriteState.queueMineHintIfEligible(true, 13, 32 * this.field_p, this.field_n * 32);
              }
            }
            if (this.field_n == NanoFrameTimer.field_k &&
              SavedDataWriteRequest.field_t == this.field_p) {
              LoginPanel.field_I = 0;
              if (!this.isGemstone((byte) 125)) {
                MidiNoteMask.field_p = MidiNoteMask.field_p + 1;
                if (ValidatedTextField.field_V &&
                  MidiNoteMask.field_p == 5) {
                  DelimitedTextRecord.unlockMineAchievement(9, 246, 3);
                }
                this.field_h = 4;
                stackIn_196_0 = (AchievementPopupEntry.field_o != 1) ? 0 : 1;
                var4Lifetime1Lifetime1 = stackIn_196_0;
                for (var5Lifetime8 = 0; var5Lifetime8 < 21; var5Lifetime8++) {
                  if ((var4Lifetime1Lifetime1 != 0 ||
                    !WidgetStyleProperties.field_mb[var5Lifetime8]) && (var5Lifetime8 != 10 &&
                    12 != var5Lifetime8 &&
                    var5Lifetime8 != 13) && (var5Lifetime8 != 1 ||
                    MineEquipmentState.field_b[0]) && (var5Lifetime8 != 19 ||
                    MineEquipmentState.field_b[2]) && (var5Lifetime8 != 0 ||
                    !MineEquipmentState.field_b[1]) && (var5Lifetime8 != 2 ||
                    !MineEquipmentState.field_b[19]) && (!MineEquipmentState.field_b[var5Lifetime8] &&
                    100.0 * Math.random() < 25.0)) {
                    MineEquipmentState.field_b[var5Lifetime8] = true;
                    MineEditorTools.field_d = 0;
                    ArchiveNetworkClient.field_h = -var5Lifetime8 * 3 - 3;
                    LoadingStatusDisplay.field_c = var5Lifetime8;
                    stackIn_220_0 = null;
                    return (MineEntity) (stackIn_220_0);
                  }
                }
                return this;
              }
              if (ArchiveNetworkClient.field_h >= -1) {
                ArchiveNetworkClient.field_h = this.field_h;
              }
              var4Lifetime1Lifetime1 = 0;
              if (0 == this.field_h) {
                MarkerSlider.playMineSound(12, 91);
                var4Lifetime1Lifetime1 = var3Lifetime1 * 100;
              }
              if (this.field_h == 1) {
                var4Lifetime1Lifetime1 = 250 * var3Lifetime1;
                MarkerSlider.playMineSound(13, -124);
              }
              if (2 == this.field_h) {
                var4Lifetime1Lifetime1 = 500 * var3Lifetime1;
                MarkerSlider.playMineSound(14, -77);
              }
              if (this.field_h == 3) {
                MarkerSlider.playMineSound(15, 98);
                var4Lifetime1Lifetime1 = var3Lifetime1 * 750;
              }
              if (this.field_h == 4) {
                var4Lifetime1Lifetime1 = var3Lifetime1 * 2500;
                MarkerSlider.playMineSound(16, -69);
              }
              if (this.field_h == 5) {
                MarkerSlider.playMineSound(61, -69);
                var4Lifetime1Lifetime1 = var3Lifetime1 * 1000;
              }
              if (ValidatedTextField.field_V) {
                if (MineEditorShortcut.field_s > 0) {
                  ClientStartupSupport.field_b = ClientStartupSupport.field_b + var4Lifetime1Lifetime1;
                  if (ClientStartupSupport.field_b > 100000 &&
                    AchievementPopupEntry.field_o == 1) {
                    DelimitedTextRecord.unlockMineAchievement(19, 236, 3);
                  }
                }
                if (!LoginCredentials.field_c) {
                  ClientStartupSupport.field_e = ClientStartupSupport.field_e + var4Lifetime1Lifetime1;
                  if (ClientStartupSupport.field_e > 100000 &&
                    1 == AchievementPopupEntry.field_o) {
                    DelimitedTextRecord.unlockMineAchievement(21, 234, 3);
                  }
                }
                MineScoreAndPlayerAssets.field_c = MineScoreAndPlayerAssets.field_c + var4Lifetime1Lifetime1;
                if (6 == var3Lifetime1 ||
                  3 == var3Lifetime1 ||
                  var3Lifetime1 == 2 ||
                  1 == var3Lifetime1) {
                  var5Lifetime8 = var4Lifetime1Lifetime1;
                  var6 = ProgressMessageDialog.field_sb % 3;
                  if (var6 != 0) {
                    if (1 == var6) {
                      FillOilEditorTool.field_g = FillOilEditorTool.field_g - var5Lifetime8;
                    } else {
                      var7 = var5Lifetime8 / 3;
                      MidiPcmStream.field_X = MidiPcmStream.field_X + var7;
                      FillOilEditorTool.field_g = FillOilEditorTool.field_g - (var5Lifetime8 - var7);
                    }
                  } else {
                    MidiPcmStream.field_X = MidiPcmStream.field_X + var5Lifetime8;
                  }
                }
              }
              if (this.field_h >= 0 &&
                5 >= this.field_h) {
                if (ValidatedTextField.field_V) {
                  DiskCacheWorker.field_g[this.field_h] = DiskCacheWorker.field_g[this.field_h] + 1;
                }
                if (MineTile.hasWaterAtTileOffset(this.field_n, this.field_p, 1, 1)) {
                  WidgetTheme.field_q = WidgetTheme.field_q + 1;
                  if (WidgetTheme.field_q == 25 &&
                    ValidatedTextField.field_V) {
                    DelimitedTextRecord.unlockMineAchievement(11, 244, 3);
                  }
                }
                if (ValidatedTextField.field_V &&
                  25 == DiskCacheWorker.field_g[this.field_h] &&
                  0 == this.field_h) {
                  DelimitedTextRecord.unlockMineAchievement(4, 251, 3);
                }
                if (ValidatedTextField.field_V &&
                  DiskCacheWorker.field_g[this.field_h] == 25 &&
                  this.field_h == 1) {
                  DelimitedTextRecord.unlockMineAchievement(5, 250, 3);
                }
                if (ValidatedTextField.field_V &&
                  DiskCacheWorker.field_g[this.field_h] == 25 &&
                  this.field_h == 2) {
                  DelimitedTextRecord.unlockMineAchievement(6, 249, 3);
                }
                if (ValidatedTextField.field_V &&
                  DiskCacheWorker.field_g[this.field_h] == 25 &&
                  3 == this.field_h) {
                  DelimitedTextRecord.unlockMineAchievement(7, 248, 3);
                }
                if (ValidatedTextField.field_V &&
                  DiskCacheWorker.field_g[this.field_h] == 25 &&
                  this.field_h == 5) {
                  DelimitedTextRecord.unlockMineAchievement(18, 237, 3);
                }
                if (ValidatedTextField.field_V &&
                  10 == DiskCacheWorker.field_g[this.field_h] &&
                  this.field_h == 4) {
                  DelimitedTextRecord.unlockMineAchievement(8, 247, 3);
                }
              }
              stackIn_225_0 = null;
              return (MineEntity) (stackIn_225_0);
            }
          }
          if (!param0) {
            discarded$0 = this.isGemstone((byte) -116);
          }
          if (var2_int != 0) {
            if (this.field_i > 0) {
              this.field_i = this.field_i - 1;
            }
            if (this.field_i < 0) {
              this.field_i = this.field_i + 1;
            }
          }
          if (this.field_h == 9) {
            this.updateMythMovement(21161, var2_int != 0);
          } else {
            if (this.field_h == 19) {
              this.updateWalrusMovement(true);
            } else {
              if (this.field_h == 21) {
                var4Lifetime2 = (SavedDataWriteRequest.field_t - this.field_p) * (SavedDataWriteRequest.field_t - this.field_p) + (-this.field_n + NanoFrameTimer.field_k) * (NanoFrameTimer.field_k - this.field_n);
                if (120 < MineGridAndClientState.field_b[this.field_n][this.field_p].field_i) {
                  stackIn_246_0 = (25 > var4Lifetime2) ? 1 : 0;
                } else {
                  stackIn_246_0 = 0;
                }
                var5Lifetime1 = stackIn_246_0;
                if (this.field_l > 32) {
                  if (var5Lifetime1 != 0) {
                    MarkerSlider.playMineSound(BufferedSocket.nextGameRandomInt((byte) -73, 4) + 37, -96);
                  }
                  this.field_l = -10;
                }
                stackIn_257_1 = (var5Lifetime1 != 0);
                this.field_e = stackIn_257_1;
                var6Lifetime1 = 40;
                var7Lifetime1 = 4;
                stackIn_260_0 = (!MineTile.hasWaterAtTileOffset(this.field_n, this.field_p, 1, 2)) ? 0 : 1;
                var8 = stackIn_260_0;
                stackIn_263_0 = (!MineTile.hasWaterAtTileOffset(this.field_n, this.field_p - 1, 1, 1)) ? 0 : 1;
                var9 = stackIn_263_0;
                if (var8 == 0) {
                  var6Lifetime1 = 6;
                }
                if (var5Lifetime1 == 0) {
                  var10 = 4 * (this.field_k + 160) / 320 + (this.field_n << 2);
                  if (this.field_g != 0) {
                    if (!MineTile.blocksWaterAndGasAtSubtile(var10, this.field_p << 2)) {
                      if (-10 < this.field_i) {
                        this.field_i = this.field_i - var7Lifetime1;
                      }
                    } else {
                      this.field_g = 0;
                    }
                  } else {
                    if (MineTile.blocksWaterAndGasAtSubtile(var10, this.field_p << 2)) {
                      this.field_g = 1;
                    } else {
                      if (this.field_i < 10) {
                        this.field_i = this.field_i + var7Lifetime1;
                      }
                    }
                  }
                  if (var8 != 0) {
                    var11_double = Math.sin((double)(100 * this.field_c));
                    if (!(0.0 < var11_double)) {
                      if (this.field_m < var6Lifetime1) {
                        this.field_m = this.field_m + 1;
                      }
                    } else {
                      if (-var6Lifetime1 < this.field_m) {
                        this.field_m = this.field_m - 1;
                      }
                      if (var9 == 0) {
                        this.field_m = 0;
                      }
                    }
                  }
                } else {
                  if (-1 + this.field_p > SavedDataWriteRequest.field_t &&
                    var8 == 0) {
                    stackIn_271_0 = 1;
                  } else {
                    stackIn_271_0 = 0;
                  }
                  var10 = stackIn_271_0;
                  stackIn_275_0 = (Math.abs(NanoFrameTimer.field_k - this.field_n) > 4) ? 0 : 1;
                  var11_int = stackIn_275_0;
                  if (this.field_n < NanoFrameTimer.field_k &&
                    this.field_i < var6Lifetime1 && (var10 != 0 ||
                    var11_int != 0)) {
                    this.field_i = this.field_i - var7Lifetime1;
                  }
                  if (NanoFrameTimer.field_k < this.field_n &&
                    -var6Lifetime1 < this.field_i && (var10 != 0 ||
                    var11_int != 0)) {
                    this.field_i = this.field_i + var7Lifetime1;
                  }
                  if (this.field_i < -var6Lifetime1) {
                    this.field_i = -var6Lifetime1;
                  }
                  if (var6Lifetime1 < this.field_i) {
                    this.field_i = var6Lifetime1;
                  }
                  if (this.field_p > SavedDataWriteRequest.field_t &&
                    var8 != 0 &&
                    this.field_m < var6Lifetime1) {
                    this.field_m = this.field_m + 1;
                  } else {
                    if (this.field_p < SavedDataWriteRequest.field_t &&
                      var8 != 0 &&
                      this.field_m > -var6Lifetime1) {
                      this.field_m = this.field_m - 1;
                    }
                  }
                  if (-var6Lifetime1 * 4 > this.field_m) {
                    this.field_m = 4 * -var6Lifetime1;
                  }
                  if (NanoFrameTimer.field_k == this.field_n &&
                    this.field_p == SavedDataWriteRequest.field_t) {
                    DelimitedTextRecord.unlockMineAchievement(23, 232, 3);
                    var12 = 1000 * var3Lifetime1;
                    MineScoreAndPlayerAssets.field_c = MineScoreAndPlayerAssets.field_c + var12;
                    var13 = var12;
                    var14 = ProgressMessageDialog.field_sb % 3;
                    if (0 == var14) {
                      MidiPcmStream.field_X = MidiPcmStream.field_X + var13;
                    } else {
                      if (var14 == 1) {
                        FillOilEditorTool.field_g = FillOilEditorTool.field_g - var13;
                      } else {
                        var15 = var13 / 3;
                        FillOilEditorTool.field_g = FillOilEditorTool.field_g - (var13 - var15);
                        MidiPcmStream.field_X = MidiPcmStream.field_X + var15;
                      }
                    }
                    MarkerSlider.playMineSound(BufferedSocket.nextGameRandomInt((byte) -73, 4) + 37, 122);
                    stackIn_320_0 = null;
                    return (MineEntity) (stackIn_320_0);
                  }
                }
                if (MineGridAndClientState.field_b[this.field_n][this.field_p].field_a) {
                  return null;
                }
                if (MineTile.field_O.hasBurningOilInTile(this.field_n, this.field_p, (byte) 15)) {
                  stackIn_354_0 = null;
                  return (MineEntity) (stackIn_354_0);
                }
              }
            }
          }
          if (this.field_h == 17) {
            this.field_b = this.field_b + 1;
            if (this.field_b > 250) {
              this.field_g = 0;
              this.field_h = 8;
              this.field_b = 0;
              if (BeveledFrameFactory.field_b) {
                MineHintAndSpriteState.queueMineHintIfEligible(true, 11, this.field_p * 32, 32 * this.field_n);
              }
              return this;
            }
            if (this.field_g >= 1 &&
              this.field_b > 5) {
              this.field_g = this.field_g + 1;
              this.field_b = 0;
              if (this.field_g > 5) {
                stackIn_377_0 = null;
                return (MineEntity) (stackIn_377_0);
              }
            }
          }
          if (6 == this.field_h ||
            7 == this.field_h ||
            this.field_h == 16) {
            this.field_b = this.field_b + 1;
            if (MineTile.hasWaterAtTileOffset(this.field_n, this.field_p, 1, 3) && (this.field_h == 6 ||
              this.field_h == 17) && 250 < this.field_b) {
              this.field_g = 0;
              this.field_h = 8;
              this.field_b = 0;
              return this;
            }
            if (this.field_g == 0 &&
              this.field_h == 6 &&
              MineTile.hasWaterAtTileOffset(this.field_n, this.field_p, 3, 3) &&
              this.field_b < 250) {
              this.field_h = 17;
              for (var4Lifetime3 = 0; var4Lifetime3 < 1000; var4Lifetime3++) {
                if (null != SocketArchiveNetworkClient.field_p[var4Lifetime3] &&
                  SocketArchiveNetworkClient.field_p[var4Lifetime3] == this) {
                  MineAudioAndAssetSupport.stopTrackedMineSound(var4Lifetime3, (byte) 85, true);
                  break;
                }
              }
            }
            if (this.field_b < 250 &&
              MineTile.field_O.hasBurningOilInTile(this.field_n, this.field_p, (byte) 80)) {
              this.field_b = 251;
            }
            if (0 == this.field_g &&
              this.field_b > 250) {
              MarkerSlider.playMineSound(8, -74);
              MouseWheelInput.field_b = true;
              if (this.field_h == 16) {
                this.field_h = 6;
              }
              DelimitedTextField.field_r = DelimitedTextField.field_r + 25;
              this.field_b = 0;
              this.field_g = 1;
              ProgressMessageDialog.field_sb = ProgressMessageDialog.field_sb - 40;
              for (var4Lifetime3Lifetime1 = 0; var4Lifetime3Lifetime1 < 1000; var4Lifetime3Lifetime1++) {
                if (null != SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1]) {
                  if (SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].usesGlowRenderPass(false)) {
                    if (-1 + this.field_n <= SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_n &&
                      this.field_p - 1 <= SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_p &&
                      SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_n <= this.field_n + 1 &&
                      SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_p <= this.field_p + 1) {
                      if (19 == SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_h) {
                        LoginCredentials.field_c = true;
                      }
                      SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_h = 16;
                      SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_b = 250;
                    }
                  } else {
                    if (7 == SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_h) {
                      if (SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_n >= this.field_n - 1 &&
                        SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_p >= -1 + this.field_p &&
                        SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_n <= this.field_n + 1 &&
                        this.field_p + 1 >= SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_p) {
                        SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_b = 250;
                        MineAudioAndAssetSupport.stopTrackedMineSound(var4Lifetime3Lifetime1, (byte) 85, false);
                      }
                    } else {
                      if (SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_h == 6) {
                        if (SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_n >= -1 + this.field_n &&
                          SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_p >= this.field_p - 1 &&
                          SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_n <= this.field_n + 1 &&
                          SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_p <= this.field_p + 1) {
                          SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_b = 250;
                          MineAudioAndAssetSupport.stopTrackedMineSound(var4Lifetime3Lifetime1, (byte) 85, true);
                        }
                      } else {
                        if (SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_h == 17 &&
                          SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_n >= this.field_n - 1 &&
                          SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_p >= this.field_p - 1 &&
                          SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_n <= this.field_n + 1 &&
                          SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_p <= 1 + this.field_p) {
                          SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_h = 6;
                          SocketArchiveNetworkClient.field_p[var4Lifetime3Lifetime1].field_b = 250;
                        }
                      }
                    }
                  }
                }
              }
              var4Lifetime3Lifetime1 = 1;
              if (BoundedRandomAccessFile.field_d) {
                var4Lifetime3Lifetime1 = 2;
              }
              for (var5Lifetime2 = -var4Lifetime3Lifetime1 + this.field_n; var5Lifetime2 <= this.field_n + var4Lifetime3Lifetime1; var5Lifetime2++) {
                for (var6Lifetime2 = this.field_p - var4Lifetime3Lifetime1; var4Lifetime3Lifetime1 + this.field_p >= var6Lifetime2; var6Lifetime2++) {
                  if (~var5Lifetime2 == ~NanoFrameTimer.field_k &&
                    SavedDataWriteRequest.field_t == var6Lifetime2 &&
                    !ProgressRecordSubmission.isOutsideMineRun(-31391)) {
                    if (LoginAndMineState.shouldUseBurningJetpackSprites(13) &&
                      NanoFrameTimer.isMinerInJetpackState(-2302)) {
                      PlaceRockEditorTool.setMineRunEndState((byte) -38, 13);
                    } else {
                      PlaceRockEditorTool.setMineRunEndState((byte) -38, 5);
                    }
                  }
                  var7Lifetime2 = -16 + var5Lifetime2;
                  if (var7Lifetime2 < 0) {
                    var7Lifetime2 = -var7Lifetime2;
                  }
                  if (var6Lifetime2 > 0 &&
                    0 < var5Lifetime2 &&
                    var5Lifetime2 < 31 &&
                    -1 + MineTile.field_t > var6Lifetime2 &&
                    var6Lifetime2 > var7Lifetime2 / 2) {
                    if (MineGridAndClientState.field_b[var5Lifetime2][var6Lifetime2].field_a) {
                      var8Lifetime1 = 1;
                      if (!MineGridAndClientState.field_b[var5Lifetime2][var6Lifetime2].field_b) {
                        if (MineGridAndClientState.field_b[var5Lifetime2][var6Lifetime2].field_S) {
                          MineGridAndClientState.field_b[var5Lifetime2][var6Lifetime2].field_a = false;
                        }
                      } else {
                        var8Lifetime1 = 0;
                        MineGridAndClientState.field_b[var5Lifetime2][var6Lifetime2].field_b = false;
                        if (MineGridAndClientState.field_b[var5Lifetime2][var6Lifetime2].field_U != -1) {
                          SingleChildWidgetContainer.field_H = SingleChildWidgetContainer.field_H + 1;
                        }
                      }
                      if (!MineGridAndClientState.field_b[var5Lifetime2][var6Lifetime2].field_E &&
                        !MineGridAndClientState.field_b[var5Lifetime2][var6Lifetime2].field_v) {
                        stackIn_513_0 = MineGridAndClientState.field_b[var5Lifetime2][var6Lifetime2];
                        stackIn_514_1 = (var8Lifetime1 != 0);
                        stackIn_513_0.field_S = stackIn_514_1;
                        MineGridAndClientState.field_b[var5Lifetime2][var6Lifetime2].field_r = 1000;
                      } else {
                        MineGridAndClientState.field_b[var5Lifetime2][var6Lifetime2].field_a = false;
                        MineGridAndClientState.field_b[var5Lifetime2][var6Lifetime2].field_E = false;
                        MineGridAndClientState.field_b[var5Lifetime2][var6Lifetime2].field_v = false;
                        MineTile.field_O.fillTileWithWater(var5Lifetime2, 4, var6Lifetime2);
                        if (BeveledFrameFactory.field_b) {
                          MineHintAndSpriteState.queueMineHintIfEligible(param0, 25, 32 * var6Lifetime2, var5Lifetime2 * 32);
                        }
                      }
                    } else {
                      if (MineGridAndClientState.field_b[var5Lifetime2][var6Lifetime2].field_b) {
                        MineGridAndClientState.field_b[var5Lifetime2][var6Lifetime2].field_b = false;
                        if (MineGridAndClientState.field_b[var5Lifetime2][var6Lifetime2].field_U != -1) {
                          SingleChildWidgetContainer.field_H = SingleChildWidgetContainer.field_H + 1;
                        }
                      }
                    }
                  }
                }
              }
              var5Lifetime2Lifetime1 = -8 + 4 * this.field_n;
              if (var5Lifetime2Lifetime1 < 0) {
                var5Lifetime2Lifetime1 = 0;
              }
              var6Lifetime2Lifetime1 = 8 + (1 + this.field_n) * 4;
              if (var6Lifetime2Lifetime1 > 124) {
                var6Lifetime2Lifetime1 = 124;
              }
              var7Lifetime2Lifetime1 = -8 + 4 * this.field_p;
              var8Lifetime1Lifetime1 = 4 * this.field_p + 4 + 8;
              if (var7Lifetime2Lifetime1 < 0) {
                var7Lifetime2Lifetime1 = 0;
              }
              if (4 * MineTile.field_t - 4 < var8Lifetime1Lifetime1) {
                var8Lifetime1Lifetime1 = 4 * (MineTile.field_t - 1);
              }
              for (var9Lifetime1 = var5Lifetime2Lifetime1; var6Lifetime2Lifetime1 > var9Lifetime1; var9Lifetime1++) {
                for (var10Lifetime1 = var7Lifetime2Lifetime1; var10Lifetime1 < var8Lifetime1Lifetime1; var10Lifetime1++) {
                  if (MineTile.field_O.hasGasAtSubtile(-120, var9Lifetime1, var10Lifetime1) &&
                    !MineTile.field_O.hasWaterAtSubtile(var9Lifetime1, var10Lifetime1, 2)) {
                    DelimitedTextField.field_r = DelimitedTextField.field_r + 25;
                    if ((3 & var9Lifetime1) == 1 &&
                      1 == (3 & var10Lifetime1)) {
                      ProgressMessageDialog.field_sb = ProgressMessageDialog.field_sb - 15;
                      var11_intLifetime1 = EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 114);
                      SocketArchiveNetworkClient.field_p[var11_intLifetime1] = new MineEntity(var9Lifetime1 / 4, var10Lifetime1 / 4, 16);
                      SocketArchiveNetworkClient.field_p[var11_intLifetime1].field_g = 0;
                      SocketArchiveNetworkClient.field_p[var11_intLifetime1].field_b = 244;
                    }
                    MineTile.field_O.setGasAtSubtile(117, false, var9Lifetime1, var10Lifetime1);
                    MineTile.field_O.setGasTrailIntensity(-122, var10Lifetime1, 0, var9Lifetime1);
                  }
                }
              }
              if (1 == AchievementPopupEntry.field_o) {
                for (var9Lifetime1Lifetime1 = var5Lifetime2Lifetime1; var6Lifetime2Lifetime1 > var9Lifetime1Lifetime1; var9Lifetime1Lifetime1++) {
                  for (var10Lifetime1Lifetime1 = var7Lifetime2Lifetime1; var10Lifetime1Lifetime1 < var8Lifetime1Lifetime1; var10Lifetime1Lifetime1++) {
                    if (!MineTile.field_O.hasOilAtSubtile(var9Lifetime1Lifetime1, var10Lifetime1Lifetime1, (byte) 61)) {
                      continue;
                    }
                    DelimitedTextField.field_r = DelimitedTextField.field_r + 10;
                    MineTile.field_O.igniteOilAcrossTile(false, (byte) 63, var9Lifetime1Lifetime1 >> 2, var10Lifetime1Lifetime1 >> 2);
                    break;
                  }
                }
              }
            }
            if (this.field_g >= 1 &&
              this.field_b > 5) {
              this.field_g = this.field_g + 1;
              this.field_b = 0;
              if (this.field_g > 5) {
                return null;
              }
            }
          }
          if (this.field_h == 15) {
            this.field_b = this.field_b + 1;
            if (this.field_g == 0 &&
              this.field_b > 250) {
              MarkerSlider.playMineSound(8, 109);
              this.field_b = 0;
              this.field_g = 1;
              var4Lifetime4 = 2;
              for (var5Lifetime3 = this.field_n - var4Lifetime4; var5Lifetime3 <= var4Lifetime4 + this.field_n; var5Lifetime3++) {
                for (var6Lifetime3 = this.field_p - var4Lifetime4; var6Lifetime3 <= this.field_p + var4Lifetime4; var6Lifetime3++) {
                  var7Lifetime3 = -16 + var5Lifetime3;
                  if (var7Lifetime3 < 0) {
                    var7Lifetime3 = -var7Lifetime3;
                  }
                  if (var6Lifetime3 > 0 &&
                    var5Lifetime3 > 0 &&
                    31 > var5Lifetime3 &&
                    var6Lifetime3 < MineTile.field_t - 1 &&
                    var6Lifetime3 > var7Lifetime3 / 2) {
                    MineTile.field_O.fillTileWithWater(var5Lifetime3, 4, var6Lifetime3);
                  }
                  MineGridAndClientState.field_b[var5Lifetime3][var6Lifetime3].field_b = false;
                  MineGridAndClientState.field_b[var5Lifetime3][var6Lifetime3].field_a = false;
                }
              }
            }
            if (this.field_g >= 1 &&
              this.field_b > 5) {
              this.field_g = this.field_g + 1;
              this.field_b = 0;
              if (this.field_g > 5) {
                return null;
              }
            }
          }
          if (this.field_h == 18) {
            this.field_b = this.field_b + 1;
            if (0 == this.field_g &&
              this.field_b > 250) {
              MarkerSlider.playMineSound(8, -115);
              this.field_g = 1;
              this.field_b = 0;
              var4Lifetime5 = 2;
              for (var5Lifetime4 = -var4Lifetime5 + this.field_n; var4Lifetime5 + this.field_n >= var5Lifetime4; var5Lifetime4++) {
                for (var6Lifetime4 = -var4Lifetime5 + this.field_p; var6Lifetime4 <= this.field_p + var4Lifetime5; var6Lifetime4++) {
                  var7Lifetime4 = var5Lifetime4 - 16;
                  if (var7Lifetime4 < 0) {
                    var7Lifetime4 = -var7Lifetime4;
                  }
                  if (0 < var6Lifetime4 &&
                    var5Lifetime4 > 0 &&
                    var5Lifetime4 < 31 &&
                    var6Lifetime4 < -1 + MineTile.field_t &&
                    var7Lifetime4 / 2 < var6Lifetime4) {
                    MineTile.field_O.fillTileWithGas(var6Lifetime4, var5Lifetime4, (byte) -48);
                  }
                  MineGridAndClientState.field_b[var5Lifetime4][var6Lifetime4].field_b = false;
                  MineGridAndClientState.field_b[var5Lifetime4][var6Lifetime4].field_a = false;
                }
              }
            }
            if (this.field_g >= 1 &&
              5 < this.field_b) {
              this.field_g = this.field_g + 1;
              this.field_b = 0;
              if (this.field_g > 5) {
                stackIn_620_0 = null;
                return (MineEntity) (stackIn_620_0);
              }
            }
          }
          if (this.field_h == 22) {
            this.field_b = this.field_b + 1;
            if (this.field_g == 0 &&
              this.field_b > 250) {
              MarkerSlider.playMineSound(8, 120);
              this.field_g = 1;
              this.field_b = 0;
              var4Lifetime6 = 2;
              for (var5Lifetime5 = -var4Lifetime6 + this.field_n; var5Lifetime5 <= var4Lifetime6 + this.field_n; var5Lifetime5++) {
                for (var6Lifetime5 = this.field_p - var4Lifetime6; this.field_p + var4Lifetime6 >= var6Lifetime5; var6Lifetime5++) {
                  var7Lifetime5 = var5Lifetime5 - 16;
                  if (var7Lifetime5 < 0) {
                    var7Lifetime5 = -var7Lifetime5;
                  }
                  if (var6Lifetime5 > 0 &&
                    0 < var5Lifetime5 &&
                    31 > var5Lifetime5 &&
                    MineTile.field_t - 1 > var6Lifetime5 &&
                    var7Lifetime5 / 2 < var6Lifetime5) {
                    MineTile.field_O.fillTileWithOil(var6Lifetime5, var5Lifetime5, -5);
                  }
                  MineGridAndClientState.field_b[var5Lifetime5][var6Lifetime5].field_b = false;
                  MineGridAndClientState.field_b[var5Lifetime5][var6Lifetime5].field_a = false;
                }
              }
            }
            if (this.field_g >= 1 &&
              this.field_b > 5) {
              this.field_g = this.field_g + 1;
              this.field_b = 0;
              if (this.field_g > 5) {
                stackIn_650_0 = null;
                return (MineEntity) (stackIn_650_0);
              }
            }
          }
          if (this.field_h == 20) {
            if (BeveledFrameFactory.field_b &&
              MineGridAndClientState.field_b[this.field_n][this.field_p].field_V) {
              MineHintAndSpriteState.queueMineHintIfEligible(param0, 26, 32 * this.field_p, this.field_n * 32);
            }
            this.field_b = this.field_b + 1;
            if (this.field_g == 0 &&
              this.field_b > 250) {
              MarkerSlider.playMineSound(33, -69);
              this.field_g = 1;
              this.field_b = 0;
              var4Lifetime7 = NanoFrameTimer.field_k - this.field_n;
              var5Lifetime6 = -this.field_p + SavedDataWriteRequest.field_t;
              if (var4Lifetime7 * var4Lifetime7 <= 1 &&
                1 >= var5Lifetime6 * var5Lifetime6 &&
                !ProgressRecordSubmission.isOutsideMineRun(-31391)) {
                PlaceRockEditorTool.setMineRunEndState((byte) -38, 9);
                MineGridAndClientState.field_b[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a = true;
                MineGridAndClientState.field_b[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_E = true;
                MineGridAndClientState.field_b[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_q = -400;
              }
              var6Lifetime6 = 0;
              for (var7Lifetime6 = 0; var7Lifetime6 < 1000; var7Lifetime6++) {
                var8_ref_gf = SocketArchiveNetworkClient.field_p[var7Lifetime6];
                if (null != var8_ref_gf) {
                  stackIn_675_0 = var8_ref_gf;
                  stackIn_676_1 = !(param0);
                  if (((MineEntity) (Object) stackIn_675_0).usesGlowRenderPass(stackIn_676_1)) {
                    var4Lifetime7Lifetime1 = var8_ref_gf.field_n - this.field_n;
                    if (var4Lifetime7Lifetime1 * var4Lifetime7Lifetime1 <= 1) {
                      var5Lifetime6Lifetime1 = var8_ref_gf.field_p - this.field_p;
                      if (var5Lifetime6Lifetime1 * var5Lifetime6Lifetime1 <= 1) {
                        var9_ref_je = PlaceSilverOreEditorTool.field_e[var8_ref_gf.field_n][var8_ref_gf.field_p];
                        if (19 == var8_ref_gf.field_h) {
                          LoginCredentials.field_c = true;
                        }
                        var9_ref_je.field_a = true;
                        var9_ref_je.field_E = true;
                        SocketArchiveNetworkClient.field_p[var7Lifetime6] = null;
                        PlaceIronOreEditorTool.field_d = PlaceIronOreEditorTool.field_d + 1;
                        var6Lifetime6++;
                      }
                    }
                  }
                }
              }
              if (3 <= var6Lifetime6) {
                DelimitedTextRecord.unlockMineAchievement(20, 235, 3);
              }
              for (var7Lifetime6Lifetime1 = -1 + this.field_n; 1 + this.field_n >= var7Lifetime6Lifetime1; var7Lifetime6Lifetime1++) {
                for (var8Lifetime2 = this.field_p - 1; var8Lifetime2 <= this.field_p + 1; var8Lifetime2++) {
                  var9Lifetime2 = var7Lifetime6Lifetime1 - 16;
                  if (0 > var9Lifetime2) {
                    var9Lifetime2 = -var9Lifetime2;
                  }
                  if (0 < var8Lifetime2 &&
                    0 < var7Lifetime6Lifetime1 &&
                    31 > var7Lifetime6Lifetime1 &&
                    var8Lifetime2 < MineTile.field_t - 1 &&
                    var8Lifetime2 > var9Lifetime2 / 2) {
                    var10Lifetime2 = 0;
                    if (MineGridAndClientState.field_b[var7Lifetime6Lifetime1][var8Lifetime2].field_a) {
                      if (!MineGridAndClientState.field_b[var7Lifetime6Lifetime1][var8Lifetime2].field_E) {
                        PlaceIronOreEditorTool.field_d = PlaceIronOreEditorTool.field_d + 1;
                      }
                      MineGridAndClientState.field_b[var7Lifetime6Lifetime1][var8Lifetime2].field_E = true;
                      MineGridAndClientState.field_b[var7Lifetime6Lifetime1][var8Lifetime2].field_v = false;
                      MineGridAndClientState.field_b[var7Lifetime6Lifetime1][var8Lifetime2].field_q = -400;
                    } else {
                      if (MineTile.field_O.hasWaterInTile(var7Lifetime6Lifetime1, (byte) -87, var8Lifetime2)) {
                        MineTile.field_O.clearWaterInTile(122, var7Lifetime6Lifetime1, var8Lifetime2);
                        var10Lifetime2 = 1;
                      }
                      if (var10Lifetime2 != 0) {
                        var11 = PlaceSilverOreEditorTool.field_e[var7Lifetime6Lifetime1][var8Lifetime2];
                        var11.field_q = -400;
                        PlaceIronOreEditorTool.field_d = PlaceIronOreEditorTool.field_d + 1;
                        var11.field_E = true;
                        var11.field_a = true;
                      }
                    }
                  }
                }
              }
              if (!(PlaceIronOreEditorTool.field_d < 500)) {
                DelimitedTextRecord.unlockMineAchievement(28, 227, 3);
              }
            }
            if (1 <= this.field_g &&
              this.field_b > 5) {
              this.field_b = 0;
              this.field_g = this.field_g + 1;
              if (this.field_g > 5) {
                return null;
              }
            }
          }
          if (10 == this.field_h) {
            this.field_b = this.field_b + 1;
            if (this.field_b > 250) {
              this.field_b = (int)(200.0 * Math.random());
              this.field_g = this.field_g + 1;
            }
            if (3 == this.field_g) {
              this.field_g = 0;
            }
            if (BeveledFrameFactory.field_b &&
              MineGridAndClientState.field_b[this.field_n][this.field_p].field_i == 0) {
              var4Lifetime8 = NanoFrameTimer.field_k - this.field_n;
              var5Lifetime7 = -this.field_p + SavedDataWriteRequest.field_t;
              if (64 > var4Lifetime8 * var4Lifetime8 + var5Lifetime7 * var5Lifetime7) {
                MineHintAndSpriteState.queueMineHintIfEligible(param0, 21, this.field_p * 32, this.field_n * 32);
              }
            }
          }
          if (this.field_h != 8 &&
            this.field_h != 10 &&
            19 != this.field_h &&
            21 != this.field_h) {
            if (!MineTile.hasWaterAtTileOffset(this.field_n, this.field_p, 1, 1)) {
              if (this.field_m < 40) {
                this.field_m = this.field_m + 1;
              }
            } else {
              if (this.field_m < (int)(Math.random() * 5.0 + 1.0)) {
                this.field_m = this.field_m + 1;
              }
              if (this.field_m > (int)(5.0 * Math.random() + 1.0)) {
                this.field_m = this.field_m - 1;
              }
              if (this.field_i < (int)(-2.0 + 5.0 * Math.random())) {
                this.field_i = this.field_i + 1;
              }
              if (this.field_i > (int)(-2.0 + Math.random() * 5.0)) {
                this.field_i = this.field_i - 1;
              }
            }
          } else if ((this.field_h == 19 ||
            this.field_h == 21) && (!MineTile.hasWaterAtTileOffset(this.field_n, this.field_p, 1, 1) &&
            this.field_m < 40)) {
            this.field_m = this.field_m + 1;
          }
          if (16 != this.field_h) {
            this.field_k = this.field_k + this.field_i;
            this.field_f = this.field_f + this.field_m;
            if (!(this.field_p <= -1 + MineTile.field_t) ||
              0 < this.field_f &&
              MineGridAndClientState.field_b[this.field_n][1 + this.field_p].isSolidTile()) {
              this.field_m = 0;
              this.field_f = 0;
            }
            if (this.field_f < 0 &&
              this.field_m < 0 &&
              MineGridAndClientState.field_b[this.field_n][-1 + this.field_p].isSolidTile()) {
              this.field_m = 0;
              this.field_f = 0;
            }
            if (Math.abs(this.field_k) >= Math.abs(this.field_f)) {
              if (this.field_k > 80 &&
                this.field_f < 0 &&
                this.field_m <= 0 &&
                MineGridAndClientState.field_b[this.field_n + 1][-1 + this.field_p].isSolidTile()) {
                this.field_m = 0;
                this.field_f = 0;
              }
              if (this.field_k < -80 &&
                this.field_f < 0 &&
                this.field_m <= 0 &&
                MineGridAndClientState.field_b[-1 + this.field_n][-1 + this.field_p].isSolidTile()) {
                this.field_f = 0;
                this.field_m = 0;
              }
              if (this.field_k > 80 &&
                this.field_f > 0 &&
                this.field_m >= 0 &&
                MineGridAndClientState.field_b[this.field_n + 1][this.field_p + 1].isSolidTile()) {
                this.field_m = 0;
                this.field_f = 0;
              }
              if (-80 > this.field_k &&
                0 < this.field_f &&
                this.field_m >= 0 &&
                MineGridAndClientState.field_b[-1 + this.field_n][this.field_p + 1].isSolidTile()) {
                this.field_f = 0;
                this.field_m = 0;
              }
            } else {
              if (80 < this.field_k &&
                this.field_f < 0 &&
                0 <= this.field_i &&
                MineGridAndClientState.field_b[1 + this.field_n][-1 + this.field_p].isSolidTile()) {
                this.field_k = 80;
                this.field_i = -this.field_i;
              }
              if (this.field_k < -80 &&
                this.field_f < 0 &&
                this.field_i <= 0 &&
                MineGridAndClientState.field_b[this.field_n - 1][-1 + this.field_p].isSolidTile()) {
                this.field_i = -this.field_i;
                this.field_k = -80;
              }
              if (80 < this.field_k &&
                this.field_f > 0 &&
                this.field_i >= 0 &&
                MineGridAndClientState.field_b[1 + this.field_n][1 + this.field_p].isSolidTile()) {
                this.field_k = 80;
                this.field_i = -this.field_i;
              }
              if (this.field_k < -80 &&
                this.field_f > 0 &&
                this.field_i <= 0 &&
                MineGridAndClientState.field_b[this.field_n - 1][1 + this.field_p].isSolidTile()) {
                this.field_i = -this.field_i;
                this.field_k = -80;
              }
            }
            if (this.field_k > 40 &&
              MineGridAndClientState.field_b[this.field_n + 1][this.field_p].isSolidTile()) {
              this.field_k = 40;
            }
            if (this.field_k < -40 &&
              MineGridAndClientState.field_b[-1 + this.field_n][this.field_p].isSolidTile()) {
              this.field_k = -40;
            }
            if (this.field_k > 160) {
              this.field_k = this.field_k - 320;
              this.field_n = this.field_n + 1;
            }
            if (this.field_k < -160) {
              this.field_n = this.field_n - 1;
              this.field_k = this.field_k + 320;
            }
            if (this.field_f > 160) {
              this.field_f = this.field_f - 320;
              this.field_p = this.field_p + 1;
            }
            if (this.field_f < -160) {
              this.field_f = this.field_f + 320;
              this.field_p = this.field_p - 1;
            }
          }
          return this;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "gf.J(" + param0 + ')');
        }
    }

    final static void sleepMillis(long param0, int param1) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0 <= 0L) {
            return;
          }
          if (param0 % 10L == 0L) {
            MusicPatchEnvelope.sleepIgnoringInterrupts(-1L + param0, 1855635080);
            MusicPatchEnvelope.sleepIgnoringInterrupts(1L, param1 + 1855645389);
          } else {
            MusicPatchEnvelope.sleepIgnoringInterrupts(param0, 1855635080);
          }
          if (param1 != -10309) {
            field_a = (String[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var3), "gf.B(" + param0 + ',' + param1 + ')');
        }
    }

    MineEntity(int param0, int param1, int param2) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        this.field_d = 0;
        try {
          this.field_i = 0;
          this.field_m = 0;
          this.field_k = 0;
          this.field_h = param2;
          this.field_n = param0;
          this.field_f = 0;
          this.field_b = 0;
          this.field_p = param1;
          this.field_o = 0;
          this.field_g = 0;
          if (param2 < 5) {
            this.field_i = (int)(Math.random() * 40.0 - 20.0);
            this.field_m = (int)(-25.0 + 20.0 * -Math.random());
          }
          if (this.usesGlowRenderPass(false)) {
            this.field_i = 1;
            MineGridAndClientState.field_b[this.field_n][this.field_p].field_a = false;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var4), "gf.<init>(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_a = new String[11];
    }
}
