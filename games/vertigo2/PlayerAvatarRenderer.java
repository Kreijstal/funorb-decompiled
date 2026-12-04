/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlayerAvatarRenderer extends LevelRenderable {
    int field_z;
    private Model field_i;
    private Model field_h;
    int field_w;
    private ModelAnimationPlayer field_n;
    private ModelAnimationPlayer field_u;
    static String field_o;
    private boolean field_f;
    private int field_E;
    static Model field_A;
    private boolean field_y;
    static AsyncRequest field_q;
    int field_x;
    private int field_s;
    static UiPanel field_j;
    private int field_v;
    private int field_l;
    private int field_m;
    private boolean field_r;
    private int field_g;
    static UiPanel field_k;
    private Model field_B;
    private Model field_t;
    static UiPanel field_D;
    static int field_p;

    final void setPlayerSlot(int param0, int param1) {
        this.field_m = param0;
        if (param1 != -25196) {
          this.field_i = (Model) null;
        }
    }

    final void drawRenderable(boolean param0, int[] param1, boolean param2, boolean param3) {
        if (this.field_t == null) {
          return;
        }
        try {
          CampaignProgressUpdate.field_q[2] = this.field_z;
          if (param0) {
            this.field_h = (Model) null;
          }
          CampaignProgressUpdate.field_q[3] = 65535;
          CampaignProgressUpdate.field_q[4] = 0;
          CampaignProgressUpdate.field_q[9] = 0;
          CampaignProgressUpdate.field_q[0] = this.field_w;
          CampaignProgressUpdate.field_q[11] = 65535;
          CampaignProgressUpdate.field_q[5] = 0;
          CampaignProgressUpdate.field_q[10] = 0;
          CampaignProgressUpdate.field_q[7] = 65535;
          CampaignProgressUpdate.field_q[6] = 0;
          CampaignProgressUpdate.field_q[1] = this.field_x;
          CampaignProgressUpdate.field_q[8] = 0;
          new SoftwareModelMesh(this.field_t, 110, 1560, 10, -10, -5).drawTransformed(param1, CampaignProgressUpdate.field_q);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "hb.K(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void releaseStartupFontAndImage(int param0) {
        if (param0 != -1) {
          return;
        }
        StatusMessageDialogSupport.field_t = null;
        FrameTimer.field_c = null;
    }

    final void syncPlayerPosition(boolean param0, PlayerState param1) {
        this.field_x = param1.field_k;
        this.field_w = param1.field_E;
        if (param0) {
          return;
        }
        try {
          this.field_z = param1.field_y;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "hb.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static int getMouseIdleTicks(byte param0) {
        int var1 = 125 % ((param0 + 11) / 49);
        return SecondaryNodeDequeIterator.field_a;
    }

    final int getPlayerSlot(int param0) {
        if (param0 <= 97) {
          int[] var3 = (int[]) null;
          this.drawRenderable(true, (int[]) null, false, false);
        }
        return this.field_m;
    }

    final Model createAvatarShadowMesh(byte param0) {
        Model var3 = null;
        Model var2 = null;
        Model var2Lifetime1;
        if (param0 != 4) {
          field_A = (Model) null;
        }
        if (this.field_l == 2) {
          return null;
        }
        if (this.field_l == 20) {
          return null;
        }
        if (!PendingIntegerArrayRequest.field_q) {
          var2 = new Model(SpriteState.field_v, false, false, false, false);
          return var2;
        }
        if (null != this.field_t) {
          var3 = new Model(this.field_t, false, false, false, false);
          var2Lifetime1 = var3;
          var3.field_c = KaleidoscopeTextureFilter.field_D;
          var3.field_o = HorizontalGradientTextureFilter.field_A[6];
          var2Lifetime1.field_D = AccountFormValue.field_b;
          var2Lifetime1.clearGeometryCaches();
          return var2Lifetime1;
        }
        return null;
    }

    final int getAvatarAnimationId(boolean param0) {
        if (param0) {
          this.field_z = 118;
        }
        return this.field_l;
    }

    final static void fillClippedRasterRectangle(int param0, int param1, int param2, int param3, int param4, int param5) {
        int var10 = 0;
        int var6_int = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var11 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param2 <= 88) {
            PlayerAvatarRenderer.clearStaticReferences(105);
          }
          var6_int = TextHotspotBounds.clampToRange((byte) -14, WidgetContainer.field_D, param4, LobbyStyleAndMessageResources.field_e);
          var7 = TextHotspotBounds.clampToRange((byte) -14, WidgetContainer.field_D, param1, LobbyStyleAndMessageResources.field_e);
          var8 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, param5, CanvasInputAndMusicPatchSupport.field_e);
          var9 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, param0, CanvasInputAndMusicPatchSupport.field_e);
          for (var10 = var6_int; var7 >= var10; var10++) {
            RasterSpanAndClientResources.fillRasterSpan(-112, var8, HighscoreSummaryRow.field_e[var10], var9, param3);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var6), "hb.H(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_o = null;
        if (param0 != 2) {
          return;
        }
        field_k = null;
        field_j = null;
        field_A = null;
        field_q = null;
        field_D = null;
    }

    final void requestAvatarAnimation(int param0, byte param1) {
        int stackIn_8_0 = 0;
        int stackIn_27_0 = 0;
        int var3;
        int var4;
        if (param1 != -36) {
          this.prepareAnimatedAvatarMesh(true);
        }
        if (this.field_l >= 0) {
          stackIn_8_0 = (AgeValidator.field_o[this.field_l] <= this.field_g) ? 1 : 0;
        } else {
          stackIn_8_0 = 1;
        }
        var3 = stackIn_8_0;
        if (var3 != 0) {
          if (25 == this.field_l &&
            param0 != 7) {
            return;
          }
          this.field_g = 0;
          this.field_n.startAnimation(CanvasInputAndMusicPatchSupport.field_b[param0], (byte) 71);
          this.field_r = true;
          this.field_l = param0;
          return;
        }
        if (this.field_l == param0) {
          return;
        }
        if (23 == param0) {
          this.field_g = 0;
          this.field_n.startAnimation(CanvasInputAndMusicPatchSupport.field_b[param0], (byte) 71);
          this.field_r = true;
          this.field_l = param0;
          return;
        }
        if (this.field_l != 26 &&
          13 != this.field_l &&
          this.field_l != 5 &&
          2 != this.field_l &&
          20 != this.field_l) {
          if (param0 != 2) {
            stackIn_27_0 = (param0 != 20) ? 1 : 0;
          } else {
            stackIn_27_0 = 0;
          }
          var4 = stackIn_27_0;
          if (this.field_l == 10 &&
            var4 != 0 &&
            this.field_l != 5) {
            return;
          }
          if (this.field_l == 25 &&
            7 != param0) {
            return;
          }
          if (19 == this.field_l &&
            param0 != 25) {
            return;
          }
          if (this.field_l == 22 &&
            param0 != 24 &&
            param0 != 25) {
            return;
          }
          if (this.field_l == 24 &&
            param0 != 25) {
            return;
          }
          if (this.field_l == 9 &&
            var4 != 0 &&
            7 != param0 &&
            param0 != 17 &&
            param0 != 5) {
            return;
          }
          if (this.field_l == 21 &&
            param0 != 15 &&
            param0 != 8 &&
            var4 != 0 &&
            param0 != 5 &&
            param0 != 17) {
            return;
          }
          if (this.field_l == 7 &&
            var4 != 0 &&
            param0 != 5 &&
            10 != param0 &&
            param0 != 26 &&
            param0 != 15) {
            return;
          }
          if (this.field_l == 16 &&
            var4 != 0 &&
            param0 != 5 &&
            param0 != 7) {
            return;
          }
          if (this.field_l == 11 &&
            var4 != 0 &&
            param0 != 5 &&
            param0 != 17) {
            return;
          }
          if (this.field_l == 8 &&
            7 != param0 &&
            var4 != 0 &&
            param0 != 5 &&
            param0 != 9 &&
            param0 != 17) {
            return;
          }
          if (this.field_l == 15 &&
            param0 != 7 &&
            var4 != 0 &&
            param0 != 5 &&
            16 != param0) {
            return;
          }
          if (this.field_l == 17 &&
            param0 != 7 &&
            var4 != 0 &&
            5 != param0 &&
            param0 != 18) {
            return;
          }
          if (this.field_l == 18 &&
            7 != param0 &&
            var4 != 0 &&
            param0 != 5) {
            return;
          }
          if (this.field_l == 1) {
            if (0 == param0) {
              return;
            }
            if (param0 == 4) {
              return;
            }
          }
          this.field_g = 0;
          this.field_n.startAnimation(CanvasInputAndMusicPatchSupport.field_b[param0], (byte) 71);
          this.field_r = true;
          this.field_l = param0;
          return;
        }
    }

    final void advanceAvatarAnimation(PlayerState param0, byte param1) {
        boolean stackIn_8_1 = false;
        boolean stackIn_11_1 = false;
        boolean stackIn_12_2 = false;
        int stackIn_33_0 = 0;
        RuntimeException stackIn_178_0 = null;
        StringBuilder stackIn_178_1 = null;
        String stackIn_179_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8_int = 0;
        Model var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        var12 = Vertigo2.field_L ? 1 : 0;
        try {
          this.field_n.tickAnimation(-660903963);
          this.field_r = this.field_r | this.field_n.field_d;
          var3_int = param0.getPlayerPhase(-1);
          if (param1 >= -36) {
            this.field_g = 92;
          }
          stackIn_8_1 = (param0.hasJetpackCharge(true)) || (9 == var3_int);
          this.field_y = stackIn_8_1;
          this.field_u.tickAnimation(-660903963);
          this.field_g = this.field_g + 1;
          stackIn_11_1 = this.field_r;
          stackIn_12_2 = (this.field_y) && (this.field_u.field_d);
          this.field_r = stackIn_11_1 | stackIn_12_2;
          if (this.field_l != 2 &&
            this.field_l != 20) {
            var4 = param0.getFacingAngle(70);
            var5 = -this.field_s + var4;
            if (var5 < 64 &&
              var5 > -64) {
              this.field_s = var4;
            } else if ((0 >= var5 ||
              var5 >= 1024) &&
              (-1024 <= var5 ||
              -2048 >= var5)) {
              if (this.field_s != var4) {
                this.field_s = this.field_s - 64 & 2047;
                this.field_r = true;
              }
            } else {
              this.field_r = true;
              this.field_s = 64 + this.field_s & 2047;
            }
            if (this.field_E > 0) {
              this.field_E = this.field_E - 64;
              this.field_r = true;
            }
          }
          stackIn_33_0 = (param0.getMovementInput(13289) == 0) ? 0 : 1;
          var4 = stackIn_33_0;
          var5 = 0;
          if (this.field_v == var3_int &&
            var3_int == 0 &&
            this.field_g == 615) {
            AccountNameAndModeSupport.playIndexedGameSound(16, (byte) -55);
          }
          if (var3_int != this.field_v) {
            boolean decompiledFrameRemainder0 = true;
            var8_int = var3_int;
            if (var8_int != 1) {
              if (var8_int == 4) {
                if (this.field_l != 2 &&
                  this.field_l != 20) {
                  var6 = 512;
                  this.field_s = var6 * (this.field_s / var6);
                  LobbyInitializationAndMath.buildEulerRotationTransform(this.field_w, this.field_z, this.field_E, this.field_s, CampaignProgressUpdate.field_q, (byte) -63, this.field_x);
                  var7 = (param0.field_O + param0.field_c) / 10 & 1;
                  var5 = 1;
                  if (!param0.field_G &&
                    !this.field_y && (var7 == 1 ||
                    BrickPatternTextureFilter.field_B == 1)) {
                    AccountNameAndModeSupport.playIndexedGameSound(2, (byte) -55);
                    this.requestAvatarAnimation(20, (byte) -36);
                    var8_int = param0.getSignedPaintRemaining(-1);
                    if (!param0.hasJetpackCharge(true)) {
                      if (var8_int > 0) {
                        this.field_i = HighscoreSummaryRow.field_a[7][this.field_m];
                      } else {
                        if (var8_int < 0) {
                          this.field_i = HighscoreSummaryRow.field_a[8][this.field_m];
                        } else {
                          this.field_i = HighscoreSummaryRow.field_a[6][this.field_m];
                        }
                      }
                    } else {
                      if (var8_int != 0) {
                        if (var8_int <= 0) {
                          this.field_i = HighscoreSummaryRow.field_a[9][this.field_m];
                        } else {
                          this.field_i = HighscoreSummaryRow.field_a[10][this.field_m];
                        }
                      } else {
                        this.field_i = HighscoreSummaryRow.field_a[12][this.field_m];
                      }
                    }
                    FullscreenNoticeType.field_e[2] = TextureMaterialProperties.field_e;
                    FullscreenNoticeType.field_e[0] = this.field_h;
                    FullscreenNoticeType.field_e[1] = this.field_i;
                    this.field_h = new Model(FullscreenNoticeType.field_e, 3);
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    if (param0.field_G) {
                      AccountNameAndModeSupport.playIndexedGameSound(6, (byte) -55);
                    } else {
                      AccountNameAndModeSupport.playIndexedGameSound(24, (byte) -55);
                    }
                    this.requestAvatarAnimation(2, (byte) -36);
                    this.field_f = param0.field_G;
                    var8 = new Model(this.field_h, false, false, true, false);
                    var9 = CampaignProgressUpdate.field_q[0];
                    var10 = CampaignProgressUpdate.field_q[1];
                    CampaignProgressUpdate.field_q[1] = 0;
                    var11 = CampaignProgressUpdate.field_q[2];
                    CampaignProgressUpdate.field_q[0] = 0;
                    CampaignProgressUpdate.field_q[2] = 0;
                    var8.transformVertices(CampaignProgressUpdate.field_q);
                    FullscreenNoticeType.field_e[0] = var8;
                    CampaignProgressUpdate.field_q[0] = var9;
                    CampaignProgressUpdate.field_q[1] = var10;
                    CampaignProgressUpdate.field_q[2] = var11;
                    FullscreenNoticeType.field_e[1] = AccountServiceResult.field_d[this.field_m];
                    FullscreenNoticeType.field_e[2] = RichTextLayout.field_u;
                    if (!this.field_f) {
                      this.field_h = new Model(FullscreenNoticeType.field_e, 3);
                    } else {
                      this.field_h = new Model(FullscreenNoticeType.field_e, 2);
                    }
                  }
                }
              } else {
                switch (var8_int) {
                  case 3:
                    AccountRequestState.playClientSoundEffect(1, -109, 3);
                    var5 = 1;
                    this.requestAvatarAnimation(13, (byte) -36);
                    break;
                  case 10:
                    this.requestAvatarAnimation(10, (byte) -36);
                    FullscreenNoticeType.field_e[1] = ShapeDrawingTextureFilter.field_A;
                    FullscreenNoticeType.field_e[0] = this.field_h;
                    var5 = 1;
                    this.field_h = new Model(FullscreenNoticeType.field_e, 2);
                    break;
                  case 8:
                    var5 = 1;
                    this.requestAvatarAnimation(23, (byte) -36);
                    this.field_h = HighscoreSummaryRow.field_a[11][this.field_m];
                    break;
                  case 0:
                    if (this.field_v == 1) {
                      var5 = 1;
                      if (param0.field_X != -50) {
                        this.requestAvatarAnimation(8, (byte) -36);
                      } else {
                        AccountRequestState.playClientSoundEffect(0, -70, 14);
                        this.requestAvatarAnimation(15, (byte) -36);
                      }
                    }
                    if (this.field_v == 7) {
                      this.resetAvatarAnimation(75);
                    }
                    if (this.field_v == 4) {
                      this.resetAvatarAnimation(9);
                    }
                    break;
                  case 9:
                    this.requestAvatarAnimation(17, (byte) -36);
                    DraggableWidgetContainer.playIndexedGameSample(1, 500, 10, 1);
                    var5 = 1;
                    break;
                  case 2:
                    AccountRequestState.playClientSoundEffect(0, -85, 3);
                    var5 = 1;
                    this.requestAvatarAnimation(5, (byte) -36);
                    break;
                  default:
                    break;
                }
              }
            } else {
              if (-6 == param0.field_X) {
                if (!this.field_y) {
                  AccountNameAndModeSupport.playIndexedGameSound(12, (byte) -55);
                }
                this.requestAvatarAnimation(11, (byte) -36);
              } else {
                AccountNameAndModeSupport.playIndexedGameSound(11, (byte) -55);
                this.requestAvatarAnimation(21, (byte) -36);
              }
              var5 = 1;
            }
            this.field_v = var3_int;
          }
          if (var3_int != 4 &&
            var3_int != 7) {
            if (var3_int != 8 &&
              var3_int != 6) {
              if (this.field_l == 17 &&
                this.field_n.isAnimationFinished(-72)) {
                this.requestAvatarAnimation(18, (byte) -36);
              }
              if (var5 == 0) {
                if (!this.field_y) {
                  ColorImageRowEntry.stopLoopingGameSound(6, 2);
                } else {
                  LoopingGameSoundController.startLoopingSampleIfInactive(2, 76);
                }
                var6 = param0.getSignedPaintRemaining(-1);
                if (this.field_l != 20 &&
                  this.field_l != 10) {
                  if (var6 <= 0) {
                    if (0 <= var6) {
                      if (!this.field_y) {
                        this.field_h = HighscoreSummaryRow.field_a[0][this.field_m];
                      } else {
                        this.field_h = HighscoreSummaryRow.field_a[3][this.field_m];
                      }
                    } else {
                      if (!this.field_y) {
                        this.field_h = HighscoreSummaryRow.field_a[2][this.field_m];
                      } else {
                        this.field_h = HighscoreSummaryRow.field_a[5][this.field_m];
                      }
                    }
                  } else {
                    if (!this.field_y) {
                      this.field_h = HighscoreSummaryRow.field_a[1][this.field_m];
                    } else {
                      this.field_h = HighscoreSummaryRow.field_a[4][this.field_m];
                    }
                  }
                }
                if (this.field_l == 5 &&
                  var3_int != 2) {
                  this.field_l = -1;
                  return;
                }
                var7 = param0.getVerticalVelocity((byte) -128);
                if ((6 == this.field_l ||
                  9 == this.field_l ||
                  this.field_l == 16 ||
                  15 == this.field_l ||
                  25 == this.field_l) && param0.field_z) {
                  this.requestAvatarAnimation(7, (byte) -36);
                  return;
                }
                if (var7 > -10 && (this.field_l == 15 ||
                  8 == this.field_l) && this.field_n.isAnimationFinished(-80)) {
                  if (param0.field_X == -50) {
                    this.requestAvatarAnimation(16, (byte) -36);
                    return;
                  }
                  this.requestAvatarAnimation(9, (byte) -36);
                  return;
                }
                if (var7 > 0) {
                  if (-50 == param0.field_X) {
                    this.requestAvatarAnimation(3, (byte) -36);
                  } else {
                    if (!this.field_y) {
                      this.requestAvatarAnimation(6, (byte) -36);
                    } else {
                      this.requestAvatarAnimation(4, (byte) -36);
                    }
                  }
                } else {
                  if (var4 != 0) {
                    if ((var6 <= 0 ||
                      (1 & param0.field_C) == 0) &&
                      (var6 >= 0 ||
                      0 == (param0.field_C & 2))) {
                      if (this.field_y) {
                        this.requestAvatarAnimation(4, (byte) -36);
                        return;
                      }
                      this.requestAvatarAnimation(0, (byte) -36);
                      return;
                    }
                    if (this.field_l < 0 ||
                      this.field_l == 0 ||
                      !(AgeValidator.field_o[this.field_l] > this.field_g)) {
                      AccountNameAndModeSupport.playIndexedGameSound(9, (byte) -55);
                    }
                    this.requestAvatarAnimation(1, (byte) -36);
                  } else {
                    if (param0.field_X == -50) {
                      this.requestAvatarAnimation(12, (byte) -36);
                    } else {
                      if (!this.field_y) {
                        this.requestAvatarAnimation(0, (byte) -36);
                      } else {
                        this.requestAvatarAnimation(4, (byte) -36);
                      }
                    }
                  }
                }
              }
              return;
            }
            this.requestAvatarAnimation(23, (byte) -36);
            this.field_h = HighscoreSummaryRow.field_a[11][this.field_m];
            return;
          }
          ColorImageRowEntry.stopLoopingGameSound(6, 2);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_178_0 = var3;
          stackIn_178_1 = new StringBuilder().append("hb.U(");
          if (param0 == null) {
            stackIn_179_2 = "null";
          } else {
            stackIn_179_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_178_0), ((StringBuilder) (Object) stackIn_178_1).append(stackIn_179_2).append(',').append(param1).append(')').toString());
        }
    }

    final void prepareAnimatedAvatarMesh(boolean param0) {
        int var2_int = 0;
        int[] var2;
        int[] var3;
        int var4;
        var4 = Vertigo2.field_L ? 1 : 0;
        if (this.field_h != null &&
          this.field_r) {
          this.field_r = false;
          this.field_B.field_z = 0;
          this.field_B.field_G = 0;
          if (this.field_B.field_o != null) {
            for (var2_int = this.field_B.field_o.length - 1; var2_int >= 0; var2_int--) {
              this.field_B.field_o[var2_int] = (byte) 0;
            }
          }
          this.field_B.copyFrom(this.field_h, false, false, true, false);
          var2 = this.field_B.field_d;
          var3 = this.field_B.field_q;
          if (this.field_y &&
            this.field_l != 17 &&
            this.field_l != 18 &&
            4 != this.field_l) {
            this.field_u.applyCurrentAnimationFrame(this.field_B, -875079928);
          }
          this.field_B.field_q = var3;
          this.field_B.field_d = var2;
          this.field_n.applyCurrentAnimationFrame(this.field_B, -875079928);
          this.field_B.field_d = var2;
          this.field_B.field_q = var3;
          LobbyInitializationAndMath.buildEulerRotationTransform(this.field_w, this.field_z, this.field_E, this.field_s, CampaignProgressUpdate.field_q, (byte) -81, this.field_x);
          ArrayBlockSupport.copyIntRange(CampaignProgressUpdate.field_q, 3, LoginDialogState.field_f, 3, 9);
          if (this.field_l == 5 ||
            this.field_l == 13) {
            LoginDialogState.field_f[7] = 65535;
            LoginDialogState.field_f[5] = 0;
            LoginDialogState.field_f[6] = 0;
            LoginDialogState.field_f[9] = 0;
            LoginDialogState.field_f[11] = 65535;
            LoginDialogState.field_f[8] = 0;
            LoginDialogState.field_f[10] = 0;
            LoginDialogState.field_f[4] = 0;
            LoginDialogState.field_f[3] = 65535;
          }
          this.field_B.transformVertices(LoginDialogState.field_f);
          this.field_t = new Model(this.field_B, true, true, param0, true);
          return;
        }
    }

    final int getRenderDepthKey(int param0, int param1, int param2, int param3) {
        int var5 = this.field_w - param0;
        int var6 = -param1 + this.field_z;
        int var7 = -param3 + (-80 + this.field_x);
        if (param2 != 0) {
          PlayerAvatarRenderer.clearStaticReferences(123);
        }
        int var8 = -20000 + (var6 * var6 + var5 * var5) + var7 * var7;
        return var8;
    }

    final int getRenderHeight(int param0) {
        if (param0 != 5) {
          return 52;
        }
        return this.field_x;
    }

    final void drawWithFaceAlpha(int param0, int[] param1, boolean param2, byte[] param3, boolean param4) {
        int var6_int = 0;
        int var7 = 0;
        PlayerState var8 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = Vertigo2.field_L ? 1 : 0;
        try {
          if (this.field_t == null) {
            return;
          }
          if (this.field_t.field_z <= param3.length) {
            for (var6_int = 0; this.field_t.field_z > var6_int; var6_int++) {
              if (this.field_t.field_o[var6_int] >= 0) {
                this.field_t.field_o[var6_int] = param3[var6_int];
              }
            }
          }
          this.drawRenderable(false, param1, param2, param4);
          if (param0 != -30) {
            var8 = (PlayerState) null;
            this.advanceAvatarAnimation((PlayerState) null, (byte) 88);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_15_0 = var6;
          stackIn_15_1 = new StringBuilder().append("hb.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param4).append(')').toString());
        }
    }

    final void resetAvatarAnimation(int param0) {
        this.field_g = 0;
        int var2 = -37 / ((-83 - param0) / 40);
        this.field_n.startAnimation(CanvasInputAndMusicPatchSupport.field_b[0], (byte) 75);
        this.field_f = false;
        this.field_l = 0;
        this.field_v = 0;
    }

    PlayerAvatarRenderer() {
        this.field_B = new Model(4096, 4096, 0, true, true, true, false, false);
        this.field_n = new ModelAnimationPlayer();
        this.field_u = new ModelAnimationPlayer();
        this.field_u.startAnimation(CanvasInputAndMusicPatchSupport.field_b[27], (byte) 87);
        this.field_l = -1;
        this.requestAvatarAnimation(0, (byte) -36);
    }

    static {
        field_o = "To server list";
    }
}
