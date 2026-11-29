/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameMenuDialog {
    int field_b;
    boolean field_t;
    int field_c;
    GameMenuOption[] field_h;
    boolean field_i;
    boolean field_m;
    boolean field_n;
    int field_k;
    private HighscoresRequest field_f;
    boolean field_a;
    int field_l;
    private int field_g;
    static String field_r;
    MenuSelectionInput field_p;
    int field_s;
    int field_e;
    private int field_j;
    private HighscoresRequest field_d;
    private int field_q;
    static String field_o;

    final void initializeSelection(boolean param0, int param1, int param2) {
        if (param1 != 26206) {
          this.updateAchievementsMenu((byte) 95);
        }
        this.field_p.initializeSelection(param0, 0, param2, this.findOptionAt((byte) -118, IndexedSpriteState.field_l, RadialSelectorWidget.field_R));
    }

    final void drawHelpMenu(byte param0) {
        this.drawHelpNavigation(0);
        this.drawHelpContent(120);
        if (param0 > -47) {
          this.drawLoginRequiredDialog(108);
        }
    }

    final void updateAchievementsMenu(byte param0) {
        boolean discarded$2 = false;
        int discarded$3 = 0;
        int var2;
        int var3;
        var3 = Confined.field_J ? 1 : 0;
        ClientException.advanceOtherMenuClosingAnimations(this, 0);
        while (BeamSoundSource.pollKeyboardEvent((byte) -96)) {
          if (13 == SpatialSoundSource.field_r) {
            this.playActivationSound((byte) -126);
            UiTheme.field_o = false;
            FullscreenStatusDialog.openActiveOptionsMenu(param0 - 238, false);
            return;
          }
          this.field_p.handleVerticalNavigation(param0 ^ -119);
          if (!this.handleAchievementsMenuInput(-91, false)) {
            continue;
          }
          return;
        }
        this.field_p.updatePointerSelection(true, this.findOptionAt((byte) -118, ChargeCannonProjectile.field_hb, SoundCache.field_a), this.findOptionAt((byte) -118, IndexedSpriteState.field_l, RadialSelectorWidget.field_R));
        var2 = this.handleAchievementsMenuInput(param0 ^ -22, true) ? 1 : 0;
        if (param0 != 118) {
          discarded$2 = this.handleLoginRequiredDialogInput(-22, true);
        }
        if (var2 != 0) {
          return;
        }
        if (0 != ValidationStatusWidget.field_X) {
          discarded$3 = this.drawOrSelectAchievementIcons(true, (byte) 116);
        }
        return;
    }

    final boolean advanceClosingAnimation(boolean param0) {
        int var2 = 0;
        int var3;
        boolean stackIn_16_0 = false;
        var3 = Confined.field_J ? 1 : 0;
        if (param0) {
          this.drawLoginRequiredDialog(104);
        }
        for (var2 = 0; var2 < 2; var2++) {
          if (this.field_e != 0) {
            if (this.field_e >= 14) {
              this.field_e = (this.field_e + 1) % 28;
            } else {
              this.field_e = this.field_e - 1;
            }
          }
        }
        stackIn_16_0 = (this.field_e == 0);
        return stackIn_16_0;
    }

    final void updateLoginRequiredDialog(byte param0) {
        int var2;
        int var3;
        var3 = Confined.field_J ? 1 : 0;
        ClientException.advanceOtherMenuClosingAnimations(this, param0 ^ 68);
        while (BeamSoundSource.pollKeyboardEvent((byte) -96)) {
          this.field_p.handleVerticalNavigation(-1);
          var2 = this.handleLoginRequiredDialogInput(-98, false) ? 1 : 0;
          if (var2 != 0) {
            return;
          }
        }
        if (param0 != 68) {
          this.field_q = -126;
        }
        this.field_p.updatePointerSelection(true, this.findOptionAt((byte) -118, ChargeCannonProjectile.field_hb, SoundCache.field_a), this.findOptionAt((byte) -118, IndexedSpriteState.field_l, RadialSelectorWidget.field_R));
        if (!this.handleLoginRequiredDialogInput(param0 - 150, true)) {
        }
    }

    private final void advanceHelpPage(int param0) {
        if (this.field_q < param0) {
          this.field_q = this.field_q + 1;
          this.playActivationSound((byte) -124);
        }
    }

    private final int findOptionAt(byte param0, int param1, int param2) {
        int var4 = 0;
        GameMenuOption var5;
        int var6;
        var6 = Confined.field_J ? 1 : 0;
        if (param0 != -118) {
          this.updateAchievementsMenu((byte) 99);
        }
        param1 += 0;
        for (var4 = 0; this.field_p.field_k > var4; var4++) {
          var5 = this.field_h[var4];
          if (param1 >= var5.field_j &&
            param1 < var5.field_f + var5.field_j &&
            var5.field_b <= param2 &&
            param2 < var5.field_b + var5.field_i) {
            return var4;
          }
        }
        return -1;
    }

    private final void drawHelpNavigation(int param0) {
        int var4 = 0;
        int stackIn_5_0 = 0;
        int stackIn_8_0 = 0;
        int var2;
        int var3;
        int var5;
        GameMenuOption var6;
        String var7;
        int var8;
        var8 = Confined.field_J ? 1 : 0;
        if (this.field_e != 14) {
          return;
        }
        stackIn_5_0 = (this.field_q > 0) ? 0 : 1;
        var2 = stackIn_5_0;
        if (8 <= this.field_q) {
          stackIn_8_0 = this.field_p.field_k - 1;
        } else {
          stackIn_8_0 = this.field_p.field_k;
        }
        var3 = stackIn_8_0;
        if (param0 != 0) {
          this.field_h = (GameMenuOption[]) null;
        }
        for (var4 = var2; var4 < var3; var4++) {
          var5 = 9805732;
          if (this.field_p.field_i != var4) {
            DialogFrameAndHudResources.drawNineSliceFrame(this.field_h[var4].field_f, 0 + this.field_h[var4].field_j, this.field_h[var4].field_b, AcceleratingProjectile.field_T, 208, -7992, this.field_h[var4].field_i);
          } else {
            DialogFrameAndHudResources.drawNineSliceFrame(this.field_h[var4].field_f, 0 + this.field_h[var4].field_j, this.field_h[var4].field_b, RaisedMenuButtonResources.field_c, 208, param0 ^ -7992, this.field_h[var4].field_i);
            var5 = 16777215;
          }
          var6 = this.field_h[var4];
          var7 = var6.field_a;
          WidgetAppearance.field_a.drawParagraph(var7, var6.field_j - 0, var6.field_b, var6.field_f, var6.field_i, var5, -1, 1, 1, 1);
        }
        return;
    }

    private final void drawAnimatedDialogFrame(int param0) {
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var2Lifetime1;
        int var2Lifetime2;
        int var3Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        if (this.field_e < 14) {
          var2 = this.field_e;
          if (var2 <= 0) {
            return;
          }
          var3 = (1 + var2) * this.field_b * (var2 + 1) / 225;
          var4 = this.field_k * 18 / (4 + var2);
          var5 = (-var4 + this.field_k) / 2 + this.field_s;
          var6 = (-var3 + this.field_b) / 2 + this.field_c;
          SoftwareRasterizer.fillRectangleAlpha(var5 + 4, 4 + var6, -8 + var4, -8 + var3, 0, 150);
          NineSliceAndAchievementSupport.drawNineSliceFrame(var3, BeveledCheckboxRenderer.field_a, (byte) -56, var5, var4, var6);
          return;
        }
        if (14 < this.field_e) {
          var2Lifetime1 = 28 - this.field_e;
          if (var2Lifetime1 <= 0) {
            return;
          }
          var3Lifetime1 = this.field_b * 18 / (var2Lifetime1 + 4);
          var4Lifetime1 = (1 + var2Lifetime1) * (var2Lifetime1 + 1) * this.field_k / 225;
          var5Lifetime1 = this.field_s + (-var4Lifetime1 + this.field_k) / 2;
          var6Lifetime1 = (this.field_b - var3Lifetime1) / 2 + this.field_c;
          SoftwareRasterizer.fillRectangleAlpha(var5Lifetime1 + 4, 4 + var6Lifetime1, var4Lifetime1 - 8, var3Lifetime1 - 8, 0, 150);
          NineSliceAndAchievementSupport.drawNineSliceFrame(var3Lifetime1, BeveledCheckboxRenderer.field_a, (byte) -94, var5Lifetime1, var4Lifetime1, var6Lifetime1);
          return;
        }
        var2Lifetime2 = -5 / ((param0 + 48) / 34);
        SoftwareRasterizer.fillRectangleAlpha(0 + (this.field_s + 4), this.field_c + 4, this.field_k - 8, -8 + this.field_b, 0, 150);
        NineSliceAndAchievementSupport.drawNineSliceFrame(this.field_b, BeveledCheckboxRenderer.field_a, (byte) -49, this.field_s - 0, this.field_k, this.field_c);
    }

    private final void drawHelpContent(int param0) {
        this.drawAnimatedDialogFrame(-5);
        if (this.field_e != 14) {
          return;
        }
        WidgetAppearance.field_a.drawRightAligned(1 + this.field_q + "/" + 9, 560, 312, 16777215, -1);
        if (param0 < 76) {
          return;
        }
        UiWidget.drawHelpPage(this.field_q, -126);
    }

    final void drawHighscoresMenu(byte param0) {
        int var4_int = 0;
        BinaryBitmapFont stackIn_33_0 = null;
        String stackIn_34_1 = null;
        BinaryBitmapFont stackIn_41_0 = null;
        String stackIn_42_1 = null;
        HighscoresRequest var2;
        int var3;
        Object var4;
        int var5;
        String[] var6_ref_String__;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int[] var17;
        int var5Lifetime1;
        int var8Lifetime1;
        var13 = Confined.field_J ? 1 : 0;
        this.drawDialog((byte) -120);
        if (param0 != 62) {
          this.previousHelpPage(20);
        }
        if (this.field_e != 14) {
          return;
        }
        if (RememberedLoginMethod.field_d != 1) {
          if (null == this.field_f &&
            !CachedArchiveSource.isGuestSessionActive(true)) {
            this.field_f = IntRecordWriteRequest.getOrRequestHighscores(0, 1, 3, 10, (byte) -30);
          }
          var2 = this.field_f;
        } else {
          if (null == this.field_d &&
            !CachedArchiveSource.isGuestSessionActive(true)) {
            this.field_d = IntRecordWriteRequest.getOrRequestHighscores(1, 1, 3, 10, (byte) -30);
          }
          var2 = this.field_d;
        }
        var3 = DiskCacheWorker.findSubmittedHighscoreRow(WingPod.field_W, var2, 113, TunnelMesh.field_J);
        WidgetAppearance.field_a.drawString(IntrusiveNodeHashTable.field_b, 125, 29 + this.field_c, 4243584, -1);
        WidgetAppearance.field_a.drawRightAligned(ArchiveProvider.field_d, 400, 29 + this.field_c, 4243584, -1);
        WidgetAppearance.field_a.drawRightAligned(QuickChatParameterType.field_d, 545, this.field_c + 29, 4243584, -1);
        for (var4_int = 0; var4_int < 10; var4_int++) {
          var5 = 4243584;
          if (var3 == var4_int) {
            var5 = 16777215;
          }
          WidgetAppearance.field_a.drawRightAligned(var4_int + 1 + ".", 115, this.field_c + var4_int * 20 + 54, var5, -1);
        }
        var4 = BitMathAndGameText.field_b;
        var5Lifetime1 = 1;
        if (var2 != null) {
          if (!var2.field_t) {
            var4 = LightningArc.field_W;
          } else {
            if (var2.field_u != null) {
              var6_ref_String__ = var2.field_u[WingPod.field_W];
              var17 = var2.field_q[WingPod.field_W];
              for (var8 = 0; var8 < 10; var8++) {
                if (var6_ref_String__[var8] != null) {
                  var4 = null;
                  var9 = 9805732;
                  var10 = var17[var8];
                  var11 = var10 / 25;
                  var12 = 1 + var10 % 25;
                  if (var8 == var3) {
                    var9 = 16777215;
                  }
                  WidgetAppearance.field_a.drawString(BitmapFont.escapeMarkup(var6_ref_String__[var8]), 125, 54 + (this.field_c + var8 * 20), var9, -1);
                  stackIn_33_0 = WidgetAppearance.field_a;
                  if (var12 != 25) {
                    stackIn_34_1 = Integer.toString(var12);
                  } else {
                    stackIn_34_1 = UiTheme.field_q;
                  }
                  ((BinaryBitmapFont) (Object) stackIn_33_0).drawRightAligned(stackIn_34_1, 400, this.field_c + 54 + 20 * var8, var9, -1);
                  WidgetAppearance.field_a.drawRightAligned(Integer.toString(var11), 545, 20 * var8 + this.field_c + 54, var9, -1);
                }
              }
            } else {
              var4 = ParticleCloud.field_H;
            }
            if (var3 < 0 &&
              null != TunnelMesh.field_J &&
              var2.field_w == TunnelMesh.field_J.field_r) {
              WidgetAppearance.field_a.drawString(BitmapFont.escapeMarkup(ConfirmedEmailAvailabilityValidator.field_m), 125, 259 + this.field_c, 16777215, -1);
              var6 = TunnelMesh.field_J.field_s[0];
              var7 = var6 / 25;
              var8Lifetime1 = var6 % 25 + 1;
              stackIn_41_0 = WidgetAppearance.field_a;
              if (25 == var8Lifetime1) {
                stackIn_42_1 = UiTheme.field_q;
              } else {
                stackIn_42_1 = Integer.toString(var8Lifetime1);
              }
              ((BinaryBitmapFont) (Object) stackIn_41_0).drawRightAligned(stackIn_42_1, 400, this.field_c + 259, 16777215, -1);
              WidgetAppearance.field_a.drawRightAligned(Integer.toString(var7), 545, this.field_c + 259, 16777215, -1);
              var5Lifetime1 = 0;
            }
          }
        }
        if (var4 != null) {
          WidgetAppearance.field_a.drawCentred((String) (var4), 320, 144 + this.field_c, 4243584, -1);
        }
        if (CachedArchiveSource.isGuestSessionActive(true)) {
          WidgetAppearance.field_a.drawCentred(IncomingChatMessage.field_b, 320, this.field_c + 259, 4243584, -1);
        } else {
          if (var5Lifetime1 != 0) {
            WidgetAppearance.field_a.drawCentred(SkeletalAnimationFrameSet.field_s, 320, 259 + this.field_c, 4243584, -1);
          }
        }
        return;
    }

    final void updateMainMenu(int param0) {
        int discarded$2 = 0;
        boolean discarded$3 = false;
        int var3;
        var3 = Confined.field_J ? 1 : 0;
        ClientException.advanceOtherMenuClosingAnimations(this, param0 + 1);
        do {
          if (!BeamSoundSource.pollKeyboardEvent((byte) -96)) {
            if (param0 != -1) {
              discarded$2 = this.drawOrSelectAchievementIcons(true, (byte) -54);
            }
            this.field_p.updatePointerSelection(true, this.findOptionAt((byte) -118, ChargeCannonProjectile.field_hb, SoundCache.field_a), this.findOptionAt((byte) -118, IndexedSpriteState.field_l, RadialSelectorWidget.field_R));
            discarded$3 = this.handleMainMenuInput(0, true);
            return;
          }
          if (SpatialSoundSource.field_r == 13 &&
            this.field_a) {
            this.playActivationSound((byte) -128);
            OverlayStateSupport.resetOverlayState(false);
            return;
          }
          this.field_p.handleVerticalNavigation(-1);
        } while (!this.handleMainMenuInput(0, false));
        return;
    }

    final void resetPointerSelection(boolean param0, byte param1) {
        int discarded$0 = 0;
        if (param1 >= -114) {
          discarded$0 = this.drawOrSelectAchievementIcons(false, (byte) -46);
        }
        this.field_p.resetPointerSelection(this.findOptionAt((byte) -118, IndexedSpriteState.field_l, RadialSelectorWidget.field_R), param0, -110);
    }

    private final void previousHelpPage(int param0) {
        if (param0 != 320) {
          return;
        }
        if (this.field_q > 0) {
          this.field_q = this.field_q - 1;
          this.playActivationSound((byte) -124);
        }
    }

    final void updateHighscoresMenu(int param0) {
        boolean discarded$0 = false;
        int var3;
        var3 = Confined.field_J ? 1 : 0;
        if (param0 != 3678) {
          return;
        }
        ClientException.advanceOtherMenuClosingAnimations(this, 0);
        do {
          if (!BeamSoundSource.pollKeyboardEvent((byte) -96)) {
            this.field_p.updatePointerSelection(true, this.findOptionAt((byte) -118, ChargeCannonProjectile.field_hb, SoundCache.field_a), this.findOptionAt((byte) -118, IndexedSpriteState.field_l, RadialSelectorWidget.field_R));
            discarded$0 = this.handleHighscoresMenuInput(param0 - 3795, true);
            return;
          }
          if (SpatialSoundSource.field_r == 13) {
            this.playActivationSound((byte) -126);
            HighscoreSubmissionRequest.field_m = false;
            FullscreenStatusDialog.openActiveOptionsMenu(param0 ^ -3649, false);
            return;
          }
          boolean decompiledFrameRemainder0 = true;
          if (!CachedArchiveSource.isGuestSessionActive(true)) {
            this.field_p.captureCurrentKey((byte) -128);
            if (this.field_p.field_i != 0 &&
              1 != this.field_p.field_i) {
              if (96 == SpatialSoundSource.field_r) {
                WingPod.field_W = (3 + (WingPod.field_W - 1)) % 3;
                this.field_p.selectOption(WingPod.field_W + 2, -1);
                this.playActivationSound((byte) -123);
                this.field_p.field_b = false;
              }
              if (SpatialSoundSource.field_r == 97) {
                WingPod.field_W = (1 + WingPod.field_W) % 3;
                this.field_p.selectOption(2 + WingPod.field_W, param0 - 3679);
                this.playActivationSound((byte) -125);
                this.field_p.field_b = false;
              }
            } else if (96 == SpatialSoundSource.field_r ||
              SpatialSoundSource.field_r == 97) {
              RememberedLoginMethod.field_d = RememberedLoginMethod.field_d ^ 1;
              this.field_p.selectOption(RememberedLoginMethod.field_d, param0 - 3679);
              this.playActivationSound((byte) -128);
              this.field_p.field_b = false;
            }
            if (SpatialSoundSource.field_r == 98) {
              if (2 <= this.field_p.field_i) {
                if (this.field_p.field_i < 5) {
                  this.field_p.selectOption(RememberedLoginMethod.field_d, -1);
                } else {
                  if (this.field_p.field_i == 5) {
                    this.field_p.selectOption(WingPod.field_W + 2, -1);
                  } else {
                    this.field_p.selectOption(-1 + this.field_p.field_i, -1);
                  }
                }
              } else {
                this.field_p.selectOption(this.field_p.field_k - 1, param0 - 3679);
              }
            }
            if (SpatialSoundSource.field_r == 99) {
              if (this.field_p.field_i >= 0 &&
                this.field_p.field_k - 1 != this.field_p.field_i) {
                if (this.field_p.field_i < 2) {
                  this.field_p.selectOption(2 + WingPod.field_W, param0 - 3679);
                } else {
                  if (this.field_p.field_i >= 5) {
                    this.field_p.selectOption(1 + this.field_p.field_i, -1);
                  } else {
                    this.field_p.selectOption(5, param0 - 3679);
                  }
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                this.field_p.selectOption(RememberedLoginMethod.field_d, param0 - 3679);
              }
            }
          } else {
            this.field_p.handleVerticalNavigation(-1);
          }
        } while (!this.handleHighscoresMenuInput(-117, false));
        return;
    }

    private final void drawDialog(byte param0) {
        boolean discarded$0 = false;
        this.drawAnimatedDialogFrame(-82);
        if (param0 >= -113) {
          discarded$0 = this.handleMainMenuInput(19, false);
        }
        if (this.field_e != 14) {
          return;
        }
        this.drawOptionRows(36);
    }

    private final void playSelectionSound(byte param0) {
        int var2 = 0;
        if (param0 <= 124) {
          this.playActivationSound((byte) -109);
        }
        if (this.field_p.field_b) {
          var2 = 128;
          if (!(this.field_p.field_i < 0)) {
            var2 = 256 * (this.field_h[this.field_p.field_i].field_f / 2 + this.field_h[this.field_p.field_i].field_j) / 640;
          }
          BeveledCheckboxRenderer.rampScaledVolumeAndPan(12, 50, 2, SectorCacheStore.field_f, var2);
        }
    }

    private final boolean handleHelpMenuInput(boolean param0, int param1) {
        int var3;
        int var4;
        int var5;
        int stackIn_5_0 = 0;
        int stackIn_8_0 = 0;
        var3 = -1;
        if (0 <= this.field_p.field_i) {
          var3 = this.field_h[this.field_p.field_i].field_d;
        }
        stackIn_5_0 = (this.field_q > 0) ? 0 : 1;
        var4 = stackIn_5_0;
        if (this.field_q < 8) {
          stackIn_8_0 = this.field_p.field_k;
        } else {
          stackIn_8_0 = this.field_p.field_k - 1;
        }
        var5 = stackIn_8_0;
        if (this.field_p.field_i >= var4 &&
          var5 > this.field_p.field_i) {
          this.playSelectionSound((byte) 126);
        }
        if ((var3 == 14 ||
          !param0) &&
          this.field_p.isActivationRequested((byte) 55)) {
          IntrusiveNodeHashTable.field_k = false;
          Quaternion.field_e.resetPointerSelection(param0, (byte) -123);
          this.playActivationSound((byte) -120);
          return true;
        }
        if (param1 <= 17) {
          this.field_k = -19;
        }
        if (var3 == 20 &&
          this.field_p.isActivationRequested((byte) 55)) {
          this.previousHelpPage(320);
        }
        if (var3 == 21 &&
          this.field_p.isActivationRequested((byte) 55)) {
          this.advanceHelpPage(8);
        }
        return false;
    }

    private final boolean handleHighscoresMenuInput(int param0, boolean param1) {
        int var3;
        this.playSelectionSound((byte) 125);
        var3 = -1;
        if (0 <= this.field_p.field_i) {
          var3 = this.field_h[this.field_p.field_i].field_d;
        }
        if (var3 == 16 &&
          this.field_p.isActivationRequested((byte) 55)) {
          ClientHudAndSessionSupport.requestGameModeChange(4, (byte) 107, false);
          this.playActivationSound((byte) -126);
          return true;
        }
        if ((var3 == 14 ||
          !param1) &&
          this.field_p.isActivationRequested((byte) 55)) {
          HighscoreSubmissionRequest.field_m = false;
          FullscreenStatusDialog.openActiveOptionsMenu(-46, param1);
          this.playActivationSound((byte) -120);
          return true;
        }
        boolean decompiledFrameRemainder0 = true;
        if (param1 &&
          0 != ValidationStatusWidget.field_X &&
          this.field_p.field_i != -1) {
          if ((this.field_p.field_i != 0 &&
            this.field_p.field_i != 1) &&
            (decompiledFrameRemainder0 = !(2 > this.field_p.field_i)) &&
            (decompiledFrameRemainder0 = !(5 <= this.field_p.field_i))) {
            WingPod.field_W = this.field_p.field_i - 2;
            this.field_p.selectOption(WingPod.field_W + 2, -1);
            this.playActivationSound((byte) -122);
            return true;
          }
          if (decompiledFrameRemainder0) {
            RememberedLoginMethod.field_d = this.field_p.field_i;
            this.field_p.selectOption(RememberedLoginMethod.field_d, -1);
            this.playActivationSound((byte) -127);
            return true;
          }
        }
        if (param0 < -114) {
        }
        return false;
    }

    final void drawAchievementsMenu(byte param0) {
        this.drawDialog((byte) -117);
        if (param0 <= 79) {
          this.field_d = (HighscoresRequest) null;
        }
        if (this.field_e != 14) {
          return;
        }
        int var2 = this.drawOrSelectAchievementIcons(false, (byte) 121);
        if (var2 >= 0) {
          EntityMotionSnapshot.drawAchievementDetails((byte) 59, var2, this.field_c, this.field_l);
        } else {
          WidgetAppearance.field_a.drawCentred(InteractiveWidget.field_J, 320, this.field_c + 36, 4243584, -1);
        }
        if (CachedArchiveSource.isGuestSessionActive(true)) {
          WidgetAppearance.field_a.drawCentred(IncomingChatMessage.field_b, 320, 190 + this.field_c, 4243584, -1);
        }
        if (var2 == 5 &&
          0 != (32 & this.field_l)) {
          WidgetAppearance.field_a.drawCentred(AccountConnectionState.field_a, 320, this.field_c + 190, 4243584, -1);
        }
    }

    final void drawMainMenu(byte param0) {
        this.drawDialog((byte) -124);
        if (param0 != 126) {
          this.field_g = -27;
        }
    }

    final void layoutMenuOptions(int param0, int param1, int param2, int param3) {
        int var5;
        int var6;
        GameMenuOption var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var6Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var10Lifetime1Lifetime1;
        int var10Lifetime1Lifetime2;
        var11 = Confined.field_J ? 1 : 0;
        var5 = 0;
        for (var6 = 0; var6 < this.field_p.field_k; var6++) {
          var7 = this.field_h[var6];
          var8 = var7.field_f;
          if (var7.field_d == 7 ||
            var7.field_d == 8 ||
            var7.field_d == 9) {
            var8 += 133;
          }
          if (var7.field_d == 4) {
            var9 = WidgetAppearance.field_a.stringWidth(ClusterMine.field_Z);
            var10 = WidgetAppearance.field_a.stringWidth(ContentTransitionDialog.field_pb);
            if (var9 < var10) {
              var9 = var10;
            }
            var8 = var8 + var9;
          }
          if (var7.field_d == 5 ||
            var7.field_d == 6) {
            var9Lifetime1 = WidgetAppearance.field_a.stringWidth(DiskCacheWorker.field_k);
            var10Lifetime1 = WidgetAppearance.field_a.stringWidth(DelegatingCanvas.field_c);
            if (var10Lifetime1 > var9Lifetime1) {
              var9Lifetime1 = var10Lifetime1;
            }
            var10Lifetime1Lifetime1 = WidgetAppearance.field_a.stringWidth(RememberedLoginMethod.field_a.toUpperCase());
            if (var9Lifetime1 < var10Lifetime1Lifetime1) {
              var9Lifetime1 = var10Lifetime1Lifetime1;
            }
            var10Lifetime1Lifetime2 = WidgetAppearance.field_a.stringWidth(NineSliceAndAchievementSupport.field_c.toUpperCase());
            if (var9Lifetime1 < var10Lifetime1Lifetime2) {
              var9Lifetime1 = var10Lifetime1Lifetime2;
            }
            var8 = var8 + var9Lifetime1;
          }
          var7.field_b = param0 + param1 * var6;
          if (var5 < var8) {
            var5 = var8;
          }
        }
        if (param2 <= 27) {
          GameMenuDialog.clearStaticReferences(-8);
        }
        var12 = 0;
        var6Lifetime1 = var12;
        while (this.field_p.field_k > var12) {
          this.field_h[var12].field_f = var5;
          this.field_h[var12].field_j = param3 - var5 / 2;
          var12++;
        }
    }

    private final int drawOrSelectAchievementIcons(boolean param0, byte param1) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var7Lifetime1;
        var9 = Confined.field_J ? 1 : 0;
        var3 = -1;
        if (param1 <= 108) {
          this.field_p = (MenuSelectionInput) null;
        }
        var4 = ~this.field_l & 525312;
        var5 = 133;
        var6 = -76 + this.field_c;
        if (this.field_m) {
          var7 = 1023 & this.field_l;
          var5 = 304 - (-19 + DefaultTextWidgetRenderer.countSetBits(var7, -29047) * 19);
          if (0 == var7) {
            var6 -= 19;
          }
          if (var7 == this.field_l) {
            var6 += 19;
          }
        }
        var5 += 0;
        var10 = 0;
        var7Lifetime1 = var10;
        while (var10 < 20) {
          if (10 == var10) {
            var5 = 133;
            var6 += 38;
            if (this.field_m) {
              var8 = this.field_l & 1047552;
              var5 = 304 - (DefaultTextWidgetRenderer.countSetBits(var8, -29047) * 19 - 19);
            }
            var5 += 0;
          }
          if (!this.field_m ||
            0 != (this.field_l & 1 << var10)) {
            boolean decompiledFrameRemainder0 = true;
            if ((var4 & 1 << var10) == 0) {
              if (!param0) {
                if (this.field_j == var10) {
                  if ((1 << var10 & this.field_l) != 0) {
                    AccountTextFieldRenderer.field_w[var10].drawDownscaledAreaBlended(var5 - 4, -4 + var6, 40, 40);
                  } else {
                    TunnelStarfield.field_g.drawDownscaledAreaBlended(var5 - 4, -4 + var6, 40, 40);
                  }
                } else {
                  if (IndexedSpriteState.field_l >= var5 &&
                    var5 + 32 > IndexedSpriteState.field_l &&
                    var6 <= RadialSelectorWidget.field_R &&
                    RadialSelectorWidget.field_R < var6 + 32) {
                    var3 = var10;
                    if ((1 << var10 & this.field_l) == 0) {
                      TunnelStarfield.field_g.drawDownscaledAreaBlended(var5 - 2, -2 + var6, 36, 36);
                    } else {
                      AccountTextFieldRenderer.field_w[var10].drawDownscaledAreaBlended(var5 - 2, -2 + var6, 36, 36);
                    }
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    if (0 != (this.field_l & 1 << var10)) {
                      AccountTextFieldRenderer.field_w[var10].drawDownscaledAreaBlended(var5, var6, 32, 32);
                    } else {
                      TunnelStarfield.field_g.drawDownscaledAreaBlended(var5, var6, 32, 32);
                    }
                  }
                }
              } else {
                if (ChargeCannonProjectile.field_hb >= var5 &&
                  32 + var5 > ChargeCannonProjectile.field_hb &&
                  var6 <= SoundCache.field_a &&
                  var6 + 32 > SoundCache.field_a) {
                  if (var10 != this.field_j) {
                    this.field_j = var10;
                  } else {
                    this.field_j = -1;
                  }
                }
              }
            }
            var5 += 38;
          }
          var10++;
        }
        if (this.field_j >= 0) {
          var3 = this.field_j;
        }
        return var3;
    }

    private final boolean handleAchievementsMenuInput(int param0, boolean param1) {
        this.playSelectionSound((byte) 126);
        int var3 = -1;
        int var4 = 111 / ((param0 + 36) / 38);
        if (0 <= this.field_p.field_i) {
          var3 = this.field_h[this.field_p.field_i].field_d;
        }
        if (var3 == 16 &&
          this.field_p.isActivationRequested((byte) 55)) {
          ClientHudAndSessionSupport.requestGameModeChange(3, (byte) 118, false);
          this.playActivationSound((byte) -121);
          return true;
        }
        if ((var3 == 11 || 14 == var3 || !param1) &&
          this.field_p.isActivationRequested((byte) 55)) {
          UiTheme.field_o = false;
          if (var3 == 14) {
            HighscoreSubmissionRequest.field_m = false;
          }
          FullscreenStatusDialog.openActiveOptionsMenu(-103, param1);
          this.playActivationSound((byte) -122);
          return true;
        }
        return false;
    }

    final void addOption(byte param0, GameMenuOption param1) {
        int fieldTemp$0 = 0;
        if (param0 >= -50) {
          return;
        }
        try {
          fieldTemp$0 = this.field_p.field_k;
          this.field_p.field_k = this.field_p.field_k + 1;
          this.field_h[fieldTemp$0] = param1;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "jb.T(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_r = null;
        field_o = null;
        if (param0 != 320) {
          double[] var2 = (double[]) null;
          GameMenuDialog.scaleArrayInPlace((byte) 25, 2.354534812504287, (double[]) null);
        }
    }

    private final void drawOptionRows(int param0) {
        String stackIn_37_0 = null;
        String stackIn_43_0 = null;
        String stackIn_48_0 = null;
        int var2;
        GameMenuOption var3;
        String var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        String var11_ref_String;
        int var11;
        int var12;
        var12 = Confined.field_J ? 1 : 0;
        var2 = 0;
        if (param0 != 36) {
          this.drawHighscoresMenu((byte) 95);
        }
        while (var2 < this.field_p.field_k) {
          var3 = this.field_h[var2];
          var4 = var3.field_a;
          var5 = var3.field_b;
          var6 = var3.field_i;
          var7 = 9805732;
          if (var2 == this.field_p.field_i) {
            var7 = 16777215;
            DialogFrameAndHudResources.drawNineSliceFrame(var3.field_f, 0 + var3.field_j, var5, RaisedMenuButtonResources.field_c, 208, param0 - 8028, var6);
          } else {
            DialogFrameAndHudResources.drawNineSliceFrame(var3.field_f, var3.field_j + 0, var5, AcceleratingProjectile.field_T, 208, -7992, var6);
          }
          if (7 != var3.field_d &&
            var3.field_d != 8 &&
            var3.field_d != 9) {
            if (var3.field_d != 4 &&
              var3.field_d != 5 &&
              var3.field_d != 6) {
              if (var3.field_d == 18 &&
                var2 == RememberedLoginMethod.field_d) {
                var7 = 16777215;
              }
              if (var3.field_d == 19 &&
                WingPod.field_W == -2 + var2) {
                var7 = 16777215;
              }
              WidgetAppearance.field_a.drawParagraph(var4, 0 + var3.field_j, var5, var3.field_f, var6, var7, -1, 1, 1, 20);
            } else {
              if (4 == var3.field_d) {
                var8 = WidgetAppearance.field_a.stringWidth(StandardContentDialog.field_ub);
                var9 = WidgetAppearance.field_a.stringWidth(ClusterMine.field_Z);
                var10 = WidgetAppearance.field_a.stringWidth(ContentTransitionDialog.field_pb);
                if (var10 > var9) {
                  var9 = var10;
                }
              } else {
                var8 = WidgetAppearance.field_a.stringWidth(StartupAndHudText.field_e);
                var10 = WidgetAppearance.field_a.stringWidth(MatchStatisticsRequest.field_p);
                var9 = WidgetAppearance.field_a.stringWidth(DiskCacheWorker.field_k);
                if (var10 > var8) {
                  var8 = var10;
                }
                var10 = WidgetAppearance.field_a.stringWidth(DelegatingCanvas.field_c);
                if (var9 < var10) {
                  var9 = var10;
                }
                var10 = WidgetAppearance.field_a.stringWidth(RememberedLoginMethod.field_a.toUpperCase());
                if (var10 > var9) {
                  var9 = var10;
                }
                var10 = WidgetAppearance.field_a.stringWidth(NineSliceAndAchievementSupport.field_c.toUpperCase());
                if (var10 > var9) {
                  var9 = var10;
                }
              }
              var10 = (var8 - var9 + var3.field_f) / 2;
              WidgetAppearance.field_a.drawParagraph(var4, 0 + var3.field_j, var5, var10, var6, var7, -1, 2, 1, 20);
              if (var3.field_d != 4) {
                if (var3.field_d == 5) {
                  if (ConfirmedEmailAvailabilityValidator.field_n) {
                    stackIn_48_0 = DiskCacheWorker.field_k;
                  } else {
                    stackIn_48_0 = DelegatingCanvas.field_c;
                  }
                  var11_ref_String = stackIn_48_0;
                } else {
                  if (6 != var3.field_d) {
                    throw new IllegalStateException();
                  }
                  if (AlternateNameLoginCredentials.field_l) {
                    stackIn_43_0 = RememberedLoginMethod.field_a;
                  } else {
                    stackIn_43_0 = NineSliceAndAchievementSupport.field_c;
                  }
                  var11_ref_String = ((String) (Object) stackIn_43_0).toUpperCase();
                }
              } else {
                if (!ProjectedSpriteSupport.field_c) {
                  stackIn_37_0 = ClusterMine.field_Z;
                } else {
                  stackIn_37_0 = ContentTransitionDialog.field_pb;
                }
                var11_ref_String = stackIn_37_0;
              }
              WidgetAppearance.field_a.drawParagraph(var11_ref_String, var10 + (var3.field_j - 0), var5, -var10 + var3.field_f, var6, var7, -1, 0, 1, 20);
            }
          } else {
            var8 = WidgetAppearance.field_a.stringWidth(AwtRasterBuffer.field_h);
            var9 = WidgetAppearance.field_a.stringWidth(ArchiveNameHashAndStartupState.field_d);
            if (var8 < var9) {
              var8 = var9;
            }
            var9 = WidgetAppearance.field_a.stringWidth(TunnelEntity.field_u);
            if (var8 < var9) {
              var8 = var9;
            }
            var10 = var3.field_j + (var8 + (var3.field_f - 128 + 5)) / 2;
            if (this.field_p.field_i == var2) {
              SoftwareRasterizer.drawVerticalLine(-1 + var10, var5 + 14, 2, 12384);
              SoftwareRasterizer.drawVerticalLine(128 + var10, var5 + 14, 2, 12384);
              SoftwareRasterizer.drawHorizontalLine(var10 + 0, 13 + var5, 128, 12384);
              SoftwareRasterizer.drawHorizontalLine(0 + var10, 16 + var5, 128, 12384);
              SoftwareRasterizer.fillRectangle(0 + var10, var5 + 14, 128, 2, 3178608);
            } else {
              SoftwareRasterizer.fillRectangle(0 + var10, 14 + var5, 128, 2, 2121792);
            }
            if (7 != var3.field_d) {
              if (var3.field_d != 8) {
                if (var3.field_d != 9) {
                  throw new IllegalStateException();
                }
                var11 = 128 * SoundCache.field_l / 128;
              } else {
                var11 = 128 * AccountNameDecodingSupport.field_f / 128;
              }
            } else {
              var11 = CheckboxWidget.field_S * 128 / 128;
            }
            WidgetAppearance.field_a.drawParagraph(var4, var3.field_j + 0, var5, -5 + (var10 - var3.field_j), var6, var7, -1, 2, 1, 20);
            SoftwareRasterizer.fillRectangle(var11 - 2 + var10 - 0, var5 + 7, 3, 8, var7);
            SoftwareRasterizer.fillRectangle(-2 + (var10 + var11), 8 + (7 + var5), 4, 2, var7);
            SoftwareRasterizer.fillRectangle(0 + var11 + (var10 - 2), var5 + 7 + 10, 5, 6, var7);
          }
          var2++;
        }
        SoftwareRasterizer.resetClip();
    }

    final static void scaleArrayInPlace(byte param0, double param1, double[] param2) {
        int var4_int = 0;
        int var5 = 0;
        double[] var6 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var5 = Confined.field_J ? 1 : 0;
        try {
          for (var4_int = 0; var4_int < param2.length; var4_int++) {
            param2[var4_int] = param2[var4_int] * param1;
          }
          if (param0 >= -79) {
            var6 = (double[]) null;
            GameMenuDialog.scaleArrayInPlace((byte) 115, 0.45560042226598313, (double[]) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("jb.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void updateHelpMenu(int param0) {
        boolean discarded$1 = false;
        int var3;
        var3 = Confined.field_J ? 1 : 0;
        ClientException.advanceOtherMenuClosingAnimations(this, param0);
        do {
          if (!BeamSoundSource.pollKeyboardEvent((byte) -96)) {
            this.field_p.updatePointerSelection(true, this.findOptionAt((byte) -118, ChargeCannonProjectile.field_hb, SoundCache.field_a), this.findOptionAt((byte) -118, IndexedSpriteState.field_l, RadialSelectorWidget.field_R));
            discarded$1 = this.handleHelpMenuInput(true, 34);
            return;
          }
          this.field_p.captureCurrentKey((byte) -128);
          if (SpatialSoundSource.field_r == 13) {
            this.playActivationSound((byte) -125);
            IntrusiveNodeHashTable.field_k = false;
            Quaternion.field_e.resetPointerSelection(false, (byte) -126);
            return;
          }
          if ((SpatialSoundSource.field_r == 96 ||
            SpatialSoundSource.field_r == 98) &&
            this.field_q > 0) {
            this.previousHelpPage(320);
            this.field_p.selectOption(1, -1);
            this.field_p.field_b = false;
          }
          if ((SpatialSoundSource.field_r == 97 ||
            99 == SpatialSoundSource.field_r) &&
            this.field_q < 8) {
            this.advanceHelpPage(8);
            this.field_p.selectOption(1, -1);
            this.field_p.field_b = false;
          }
        } while (!this.handleHelpMenuInput(false, param0 + 84));
        return;
    }

    final void drawLoginRequiredDialog(int param0) {
        this.drawDialog((byte) -116);
        if (this.field_e != 14) {
          return;
        }
        WidgetAppearance.field_a.drawCentred(AccountMessagesAndResultFactory.field_b, 320, 120, 4243584, -1);
        WidgetAppearance.field_a.drawCentred(AccountFormAndClientSupport.getProgressStoragePrompt(this.field_t, this.field_n, 0, this.field_i), 320, 140, 4243584, -1);
        WidgetAppearance.field_a.drawCentred(ConfirmedEmailAvailabilityValidator.getDiscardProgressPrompt(this.field_n, this.field_i, 2, this.field_t), 320, 240, 4243584, -1);
        WidgetAppearance.field_a.drawCentred(AcceleratingProjectile.getDiscardResultsSuffix(this.field_i, this.field_n, -125, this.field_t), 320, 300, param0, -1);
    }

    final void calculateDialogBounds(int param0) {
        int var6 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var7;
        var7 = Confined.field_J ? 1 : 0;
        if (param0 <= 71) {
          field_o = (String) null;
        }
        var2 = 2147483647;
        var3 = 2147483647;
        var4 = -2147483648;
        var5 = -2147483648;
        for (var6 = 0; this.field_p.field_k > var6; var6++) {
          if (this.field_h[var6].field_j < var2) {
            var2 = this.field_h[var6].field_j;
          }
          if (this.field_h[var6].field_b < var3) {
            var3 = this.field_h[var6].field_b;
          }
          if (this.field_h[var6].field_j + this.field_h[var6].field_f > var4) {
            var4 = this.field_h[var6].field_j + this.field_h[var6].field_f;
          }
          if (var5 < this.field_h[var6].field_b + this.field_h[var6].field_i) {
            var5 = this.field_h[var6].field_i + this.field_h[var6].field_b;
          }
        }
        this.field_s = -30 + var2;
        this.field_c = -20 + var3;
        this.field_b = var5 + (20 - this.field_c);
        this.field_k = var4 + (30 - this.field_s);
    }

    private final void playActivationSound(byte param0) {
        if (param0 > -119) {
          return;
        }
        int var2 = 128;
        if (!(this.field_p.field_i < 0)) {
          var2 = 256 * (this.field_h[this.field_p.field_i].field_j + this.field_h[this.field_p.field_i].field_f / 2) / 640;
        }
        BeveledCheckboxRenderer.rampScaledVolumeAndPan(16, 50, 4, Quaternion.field_j, var2);
    }

    private final boolean handleMainMenuInput(int param0, boolean param1) {
        boolean stackIn_20_0 = false;
        boolean stackIn_28_0 = false;
        boolean stackIn_36_0 = false;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var4Lifetime1;
        int var4Lifetime2;
        int var5Lifetime1;
        int var5Lifetime2;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime1;
        int var8Lifetime2;
        int var5Lifetime3;
        int var5Lifetime1Lifetime1;
        int var5Lifetime2Lifetime1;
        var9 = Confined.field_J ? 1 : 0;
        this.playSelectionSound((byte) 126);
        var3 = -1;
        if (this.field_p.field_i >= 0) {
          var3 = this.field_h[this.field_p.field_i].field_d;
        }
        if (var3 == 1 &&
          this.field_p.isActivationRequested((byte) 55)) {
          this.playActivationSound((byte) -125);
          WingPod.resetRunAndStageState((byte) -6, param1);
          return true;
        }
        if (2 == var3 &&
          this.field_p.isActivationRequested((byte) 55)) {
          IntrusiveNodeHashTable.field_k = true;
          EmailValidationError.field_b = SliderWidget.createHelpNavigationMenu(param1, this.field_a, (byte) -119);
          this.playActivationSound((byte) -124);
          return true;
        }
        if (3 == var3 &&
          this.field_p.isActivationRequested((byte) 55)) {
          ServerResponseHandlers.resetOpeningStory(-124);
          this.playActivationSound((byte) -128);
          return true;
        }
        if (4 == var3 && (this.field_p.isPreviousOptionRequested((byte) -121) ||
          this.field_p.isNextOptionRequested((byte) 36))) {
          stackIn_20_0 = !(ProjectedSpriteSupport.field_c);
          ProjectedSpriteSupport.field_c = stackIn_20_0;
          this.playActivationSound((byte) -127);
        }
        if (var3 == 5 && (this.field_p.isPreviousOptionRequested((byte) 4) ||
          this.field_p.isNextOptionRequested((byte) 36))) {
          stackIn_28_0 = !(ConfirmedEmailAvailabilityValidator.field_n);
          ConfirmedEmailAvailabilityValidator.field_n = stackIn_28_0;
          this.playActivationSound((byte) -122);
        }
        if (6 == var3 && (this.field_p.isPreviousOptionRequested((byte) 14) ||
          this.field_p.isNextOptionRequested((byte) 36))) {
          stackIn_36_0 = !(AlternateNameLoginCredentials.field_l);
          AlternateNameLoginCredentials.field_l = stackIn_36_0;
          this.playActivationSound((byte) -126);
        }
        if (var3 == 7) {
          boolean decompiledFrameRemainder0 = true;
          if (this.field_p.isPointerHeld((byte) -79)) {
            var4 = WidgetAppearance.field_a.stringWidth(AwtRasterBuffer.field_h);
            var5 = WidgetAppearance.field_a.stringWidth(ArchiveNameHashAndStartupState.field_d);
            if (var4 < var5) {
              var4 = var5;
            }
            var5Lifetime3 = WidgetAppearance.field_a.stringWidth(TunnelEntity.field_u);
            if (var5Lifetime3 > var4) {
              var4 = var5Lifetime3;
            }
            var6 = this.field_h[this.field_p.field_i].field_j + (var4 + (5 + (this.field_h[this.field_p.field_i].field_f - 128))) / 2;
            var7 = IndexedSpriteState.field_l - var6;
            var8 = var7 * 128 / 128;
            if (var8 >= 0) {
              if (var8 <= 128) {
                if ((var8 != CheckboxWidget.field_S)) {
                  CheckboxWidget.field_S = var8;
                  if (!(5 > -this.field_g + HighscoresRequest.field_r)) {
                    MenuHitAndAudioSupport.playMenuSelectionSample(2026);
                    this.field_g = HighscoresRequest.field_r;
                  }
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                var8 = 128;
              }
            } else {
              var8 = 0;
            }
            if ((decompiledFrameRemainder0) &&
              (var8 != CheckboxWidget.field_S)) {
              CheckboxWidget.field_S = var8;
              if (5 <= -this.field_g + HighscoresRequest.field_r) {
                MenuHitAndAudioSupport.playMenuSelectionSample(2026);
                this.field_g = HighscoresRequest.field_r;
              }
            }
          } else {
            if (this.field_p.isActivationRequested((byte) 55)) {
              MenuHitAndAudioSupport.playMenuSelectionSample(2026);
            }
          }
          if (this.field_p.isHomePressed(0)) {
            CheckboxWidget.field_S = 0;
            MenuHitAndAudioSupport.playMenuSelectionSample(param0 ^ 2026);
          }
          if (this.field_p.isEndPressed((byte) 61)) {
            CheckboxWidget.field_S = 128;
            MenuHitAndAudioSupport.playMenuSelectionSample(2026);
          }
          if (this.field_p.isLeftPressed((byte) 105)) {
            if (CheckboxWidget.field_S > 0) {
              CheckboxWidget.field_S = -1 + CheckboxWidget.field_S & -16;
            }
            MenuHitAndAudioSupport.playMenuSelectionSample(2026);
          }
          if (this.field_p.isRightPressed(-80)) {
            if (CheckboxWidget.field_S < 128) {
              CheckboxWidget.field_S = CheckboxWidget.field_S + 16 & -16;
            }
            MenuHitAndAudioSupport.playMenuSelectionSample(param0 + 2026);
          }
        }
        if (var3 == 8) {
          if (this.field_p.isPointerHeld((byte) -57)) {
            if (this.field_p.isActivationRequested((byte) 55)) {
              this.playActivationSound((byte) -128);
            }
            var4Lifetime1 = WidgetAppearance.field_a.stringWidth(AwtRasterBuffer.field_h);
            var5Lifetime1 = WidgetAppearance.field_a.stringWidth(ArchiveNameHashAndStartupState.field_d);
            if (var5Lifetime1 > var4Lifetime1) {
              var4Lifetime1 = var5Lifetime1;
            }
            var5Lifetime1Lifetime1 = WidgetAppearance.field_a.stringWidth(TunnelEntity.field_u);
            if (var4Lifetime1 < var5Lifetime1Lifetime1) {
              var4Lifetime1 = var5Lifetime1Lifetime1;
            }
            var6Lifetime1 = this.field_h[this.field_p.field_i].field_j + (-128 + this.field_h[this.field_p.field_i].field_f + (5 + var4Lifetime1)) / 2;
            var7Lifetime1 = -var6Lifetime1 + IndexedSpriteState.field_l;
            var8Lifetime1 = var7Lifetime1 * 128 / 128;
            if (0 <= var8Lifetime1) {
              if (var8Lifetime1 > 128) {
                AccountNameDecodingSupport.field_f = 128;
              } else {
                AccountNameDecodingSupport.field_f = var8Lifetime1;
              }
            } else {
              AccountNameDecodingSupport.field_f = 0;
            }
            WingPod.field_R.setPlaybackVolume(AccountNameDecodingSupport.field_f * 64 >> 7);
          }
          if (this.field_p.isHomePressed(0)) {
            AccountNameDecodingSupport.field_f = 0;
            WingPod.field_R.setPlaybackVolume(AccountNameDecodingSupport.field_f * 64 >> 7);
            this.playActivationSound((byte) -126);
          }
          if (this.field_p.isEndPressed((byte) -128)) {
            AccountNameDecodingSupport.field_f = 128;
            WingPod.field_R.setPlaybackVolume(64 * AccountNameDecodingSupport.field_f >> 7);
            this.playActivationSound((byte) -128);
          }
          if (this.field_p.isLeftPressed((byte) 105)) {
            AccountNameDecodingSupport.field_f = -16 & -1 + AccountNameDecodingSupport.field_f;
            if (0 > AccountNameDecodingSupport.field_f) {
              AccountNameDecodingSupport.field_f = 0;
            }
            WingPod.field_R.setPlaybackVolume(64 * AccountNameDecodingSupport.field_f >> 7);
            this.playActivationSound((byte) -124);
          }
          if (this.field_p.isRightPressed(114)) {
            AccountNameDecodingSupport.field_f = 16 + AccountNameDecodingSupport.field_f & -16;
            if (128 < AccountNameDecodingSupport.field_f) {
              AccountNameDecodingSupport.field_f = 128;
            }
            WingPod.field_R.setPlaybackVolume(64 * AccountNameDecodingSupport.field_f >> 7);
            this.playActivationSound((byte) -128);
          }
        }
        if (var3 == 9) {
          if (this.field_p.isPointerHeld((byte) -55)) {
            if (this.field_p.isActivationRequested((byte) 55)) {
              this.playActivationSound((byte) -122);
            }
            var4Lifetime2 = WidgetAppearance.field_a.stringWidth(AwtRasterBuffer.field_h);
            var5Lifetime2 = WidgetAppearance.field_a.stringWidth(ArchiveNameHashAndStartupState.field_d);
            if (var5Lifetime2 > var4Lifetime2) {
              var4Lifetime2 = var5Lifetime2;
            }
            var5Lifetime2Lifetime1 = WidgetAppearance.field_a.stringWidth(TunnelEntity.field_u);
            if (var5Lifetime2Lifetime1 > var4Lifetime2) {
              var4Lifetime2 = var5Lifetime2Lifetime1;
            }
            var6Lifetime2 = (-128 + (this.field_h[this.field_p.field_i].field_f + 5) + var4Lifetime2) / 2 + this.field_h[this.field_p.field_i].field_j;
            var7Lifetime2 = IndexedSpriteState.field_l - var6Lifetime2;
            var8Lifetime2 = 128 * var7Lifetime2 / 128;
            if (var8Lifetime2 < 0) {
              var8Lifetime2 = 0;
            } else {
              if (var8Lifetime2 > 128) {
                var8Lifetime2 = 128;
              }
            }
            if (var8Lifetime2 != SoundCache.field_l) {
              SoundCache.field_l = var8Lifetime2;
              IntrusiveNodeHashTableIterator.applyDisplayBrightness((byte) -106);
            }
          }
          if (this.field_p.isHomePressed(0)) {
            if (SoundCache.field_l != 0) {
              SoundCache.field_l = 0;
              IntrusiveNodeHashTableIterator.applyDisplayBrightness((byte) -123);
            }
            this.playActivationSound((byte) -127);
          }
          if (this.field_p.isEndPressed((byte) -120)) {
            if (SoundCache.field_l != 128) {
              SoundCache.field_l = 128;
              IntrusiveNodeHashTableIterator.applyDisplayBrightness((byte) -125);
            }
            this.playActivationSound((byte) -122);
          }
          if (this.field_p.isLeftPressed((byte) 105)) {
            if (SoundCache.field_l > 0) {
              SoundCache.field_l = -16 & SoundCache.field_l - 1;
              IntrusiveNodeHashTableIterator.applyDisplayBrightness((byte) -117);
            }
            this.playActivationSound((byte) -127);
          }
          if (this.field_p.isRightPressed(124)) {
            if (SoundCache.field_l < 128) {
              SoundCache.field_l = -16 & 16 + SoundCache.field_l;
              IntrusiveNodeHashTableIterator.applyDisplayBrightness((byte) -127);
            }
            this.playActivationSound((byte) -121);
          }
        }
        if (var3 == 10 &&
          this.field_p.isActivationRequested((byte) 55)) {
          if (null != DialogFrameAndHudResources.field_d) {
            StatefulWidgetStyle.exitFullscreenCanvas(param0 + 4);
          } else {
            CachedArchiveSource.switchToFullscreenOrPopup(param1, 480);
          }
          this.playActivationSound((byte) -128);
          return true;
        }
        if (var3 == 11 &&
          this.field_p.isActivationRequested((byte) 55)) {
          HighscoreSubmissionRequest.field_m = true;
          NineSliceFrame.field_e = StatefulWidgetStyle.createDisplayOptionsMenu(param1, (byte) 104);
          this.playActivationSound((byte) -127);
          return true;
        }
        if (var3 == 12 &&
          this.field_p.isActivationRequested((byte) 55)) {
          UiTheme.field_o = true;
          KeyboardInput.field_a = EmailFormatValidator.createMainMenu(320, false, param1, NetworkGameClient.field_o);
          this.playActivationSound((byte) -128);
          return true;
        }
        if (var3 == 13 &&
          this.field_p.isActivationRequested((byte) 55)) {
          this.playActivationSound((byte) -125);
          StatefulWidgetStyle.exitFullscreenCanvas(4);
          DialogMessagePane.openQuitPage(false, EmailLoginCredentials.getActiveApplet(false));
        }
        if (var3 == 14 &&
          this.field_p.isActivationRequested((byte) 55)) {
          this.playActivationSound((byte) -127);
          OverlayStateSupport.resetOverlayState(false);
          return true;
        }
        if (param0 != 0) {
          this.drawLoginRequiredDialog(99);
        }
        if (var3 != 15) {
          return false;
        }
        if (!this.field_p.isActivationRequested((byte) 55)) {
          return false;
        }
        this.playActivationSound((byte) -123);
        PacketBuffer.resetOverlayAndHideMenu(false);
        return true;
    }

    private final boolean handleLoginRequiredDialogInput(int param0, boolean param1) {
        this.playSelectionSound((byte) 127);
        if (param0 > -9) {
          return true;
        }
        int var3 = -1;
        if (!(this.field_p.field_i < 0)) {
          var3 = this.field_h[this.field_p.field_i].field_d;
        }
        if (var3 == 16 &&
          this.field_p.isActivationRequested((byte) 55)) {
          ClientHudAndSessionSupport.requestGameModeChange(2, (byte) 102, false);
          this.playActivationSound((byte) -127);
          return true;
        }
        if (17 == var3 &&
          this.field_p.isActivationRequested((byte) 55)) {
          IntrusiveNode.resetOverlayAndPendingRunResults((byte) -61);
          ByteStorage.field_e = false;
          FullscreenStatusDialog.openActiveOptionsMenu(-54, param1);
          this.playActivationSound((byte) -121);
          return true;
        }
        return false;
    }

    GameMenuDialog(int param0) {
        this.field_j = -1;
        this.field_h = new GameMenuOption[param0];
        this.field_p = new MenuSelectionInput();
    }

    static {
        field_r = "Unpacking sound effects";
    }
}
