/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuScreen extends DungeonAssaultScreen {
    private FlickeringFlameEffect field_r;
    static RgbSprite field_z;
    private FlickeringFlameEffect field_v;
    private RgbSprite[] field_s;
    static boolean field_t;
    private int field_B;
    static int field_w;
    private RgbSprite[] field_A;
    private MenuSelectionInput field_x;
    static int field_y;
    private TexturedTitleSprite[] field_u;

    private final void drawMenuOptionFrame(boolean param0, int param1) {
        int stackIn_10_0 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        var3 = TextLineMetrics.field_f[this.field_B][param1];
        var4 = RichTextWidget.getMenuOptionLeft(param1, this.field_B, param0);
        var5 = RaidPartySelectionState.getMenuChoiceWidth(param1, 380, this.field_B);
        var6 = DungeonSoundEffectPlayback.getMenuOptionTop(this.field_B, (byte) 122, param1);
        var7 = ImageProducerRasterBuffer.getMenuOptionWidth(param1, this.field_B, -96);
        if (!SocialListConnectionState.isSpecialMenuOption(105, var3) &&
          this.field_B != 3) {
          MusicPatchEnvelope.field_j.draw(640 - MusicPatchEnvelope.field_j.field_y >> 1, var6);
          var6 += 4;
        } else {
          SoftwareRasterizer.drawRectangleOutline(var4 - 4, var6 - 6, var5 + (-var4 + 8), var7 + 8, 0);
          MenuScreen.blendFilledRectangleWithStoredAlpha(var4, -2 + var6, var5 - var4, var7, 8421504, 128, 128);
          ClientSecureRandomState.drawBeveledPanelBorder(4, var5 - var4, (byte) 108, var4, var7, DialogMessagePane.field_S, -2 + var6);
          MenuScreen.drawInsetPanelShadow(var4, var6 - 2, var5 - var4, var7, 224, 64, 3, 128);
        }
        if (var3 == 13 ||
          var3 == 14) {
          var8 = IterableNodeHashTable.field_b + 120;
          var9 = var5 - (-var4 + var8) >> 1;
          var9 = var9 + IterableNodeHashTable.field_b;
          if (var3 != 13) {
            stackIn_10_0 = 120 * DelegatingCanvas.field_d / 256;
          } else {
            stackIn_10_0 = SoundEffectVolumeSettings.field_d * 120 / 256;
          }
          var10 = stackIn_10_0;
          var11 = (var7 - PcmOutputWorker.field_e.field_b) / 2;
          RaidTargetSelectionState.drawTiledHorizontalFrame(120, 2, -14561, 2, var9, var11 + var6);
          DecodedSpriteMetrics.drawVerticalFrameTrim(var7 - 6, var10 + var9 - 1, var6 + 3, 2, 2, 2);
        }
    }

    final void handleScreenKeyPress() {
        int stackIn_10_0 = 0;
        if (this.field_b != null) {
          this.field_b.handleDialogKey(false);
          return;
        }
        if (DualLinkNode.field_k &&
          SpriteFrameSkin.field_e[82] &&
          ProgressUpdateRequest.field_t == 49) {
          stackIn_10_0 = (!FixedPointVector3.usesStandardClientDisplay(false)) ? 0 : 12;
          DungeonImageButton.switchDungeonScreen(stackIn_10_0, 0, -2, false);
        } else {
          this.field_x.handleVerticalNavigation(0);
        }
    }

    private final int getMenuOptionTop(int param0, int param1) {
        int var3 = -74 % ((58 - param1) / 60);
        return DungeonSoundEffectPlayback.getMenuOptionTop(this.field_B, (byte) 109, param0);
    }

    private final void blendBlackMenuPanel(int param0, int param1, int param2, int param3, int param4) {
        SoftwareRasterizer.fillRectangleAlpha(param3, param1, param4, param2, 1, param0);
    }

    private final void setMenuAmbienceVolume(int param0, int param1) {
        OverheadDungeonViewport.setGlobalSoundEffectVolume(-101, param0);
        DungeonRaidScreen var3 = CurrentRaidView.field_e;
        if (var3 == null) {
          return;
        }
        if (param1 != -2) {
          this.field_v = (FlickeringFlameEffect) null;
        }
        var3.field_D.setScaledVolume(param0);
        var3.field_L.setScaledVolume(param0);
    }

    final void renderScreen(boolean param0) {
        int stackIn_42_1 = 0;
        int stackIn_42_2 = 0;
        Object stackIn_43_0;
        boolean stackIn_43_3;
        int var2;
        int var3;
        int var4;
        int var5;
        int var4Lifetime1;
        var5 = DungeonAssault.field_K;
        super.renderScreen(param0);
        if (this.field_B == 12) {
          SoftwareRasterizer.clearRaster();
          if (!MembershipBenefitsResources.loadMembershipBenefitsArtwork(124)) {
            return;
          }
          AgeValidator.loadMembershipInterfaceAssets((byte) 87);
          return;
        }
        this.checkMenuFrameDrawingGuard((byte) -107);
        var2 = TextLineMetrics.field_h[this.field_B];
        var3 = 640 - ArchiveIndex.field_p.field_y >> 1;
        for (var4 = 0; this.field_x.field_i > var4; var4++) {
          if (this.isMenuOptionVisible(var4, -7228)) {
            this.drawMenuOptionFrame(false, var4);
          }
        }
        if (8 != ClientScreenTransitionState.field_b &&
          ClientScreenTransitionState.field_b != 9) {
          DungeonTutorialPages.field_f.draw(4 + var3, -28 + var2);
          PlainTextTooltip.field_j.draw(var3 + 198, -28 + var2);
          CipherPacketBuffer.field_w.draw(var3 + 214, (-3 + this.field_x.field_i) * TextLineMetrics.field_d[this.field_B] + (var2 - 5));
          MenuTextAndBackdropSupport.field_a.draw(var3 + 4, 293 + var2);
        } else {
          MenuFrameState.field_a.draw(-(MenuFrameState.field_a.field_E / 2) + 320, 48);
        }
        if (8 != this.field_B) {
          if (9 != this.field_B) {
            if (this.field_B == 10) {
              this.drawGuestSaveResultsNotice((byte) 59);
            } else {
              if (this.field_B == 11) {
                IntrusiveNode.field_c.drawParagraph(ChatHistory.field_d, 80, 80, 480, 1000, 16777215, -1, 0, 0, IntrusiveNode.field_c.field_R);
              } else {
                if (this.field_B == 0) {
                  MainMenuTitleArtwork.field_d.drawCentered(320, 25, 1699);
                  if (DualLinkNode.field_k) {
                    MusicPatch.field_l.drawCentred("Press CTRL-S to start a random single player debug test game", 320, 44, 16777215, 0);
                  }
                }
              }
            }
          } else {
            this.drawAchievementScreenFrame(true, -11931);
          }
        } else {
          this.drawAchievementScreenFrame(false, -11931);
        }
        if (this.field_b != null) {
          this.field_b.renderDialogBackgroundBuffer((byte) -61);
        }
        ReflectionCheckRequest.field_m.draw(24, 383);
        ReflectionCheckRequest.field_m.drawFlippedHorizontal(560, 383);
        if (!DungeonGridDimensions.isClientNoticeVisible((byte) 40)) {
          MenuScreen.applyScreenLighting();
        }
        for (var4Lifetime1 = 0; this.field_x.field_i > var4Lifetime1; var4Lifetime1++) {
          if (this.isMenuOptionVisible(var4Lifetime1, -7228)) {
            stackIn_42_1 = var4Lifetime1;
            stackIn_42_2 = -31;
            if (this.field_x.field_b != var4Lifetime1) {
              stackIn_43_0 = this;
              stackIn_43_3 = false;
            } else {
              stackIn_43_0 = this;
              stackIn_43_3 = true;
            }
            this.drawMenuOptionLabel(stackIn_42_1, (byte) stackIn_42_2, stackIn_43_3);
          }
        }
        if (this.field_B == 8) {
          this.drawAchievementList(false, 127);
        } else {
          if (this.field_B == 9) {
            this.drawAchievementList(true, 127);
          }
        }
        if (this.field_b != null) {
          SoftwareRasterizer.darkenRectangleHalf(0, 0, 640, 480);
          this.field_b.drawDialog(-113);
        }
        InsetIconLabelRenderer.drawHoveredTooltipOverlay((byte) 113);
        this.field_r.advanceTorchFlame();
        this.field_v.advanceTorchFlame();
        return;
    }

    private final void activateMenuOption(byte param0, int param1, boolean param2) {
        int var4;
        int var5;
        int var6;
        SoundEffect[] var6_ref_cf__;
        int var7;
        int var8;
        SoundEffect var8_ref_cf;
        int var9;
        var9 = DungeonAssault.field_K;
        var4 = TextLineMetrics.field_f[this.field_B][param1];
        if (param0 >= -101) {
          field_w = 68;
        }
        if (this.field_x.isActivationRequested(31) &&
          this.isMenuOptionVisible(param1, -7228) &&
          ClientSecureRandomState.isDungeonOverviewActionEnabled(15204376, var4)) {
          AchievementIconEntry.applyMenuChoiceAction(var4, param1, param2, -28);
        }
        var6 = var4;
        if (var6 == 13) {
          var5 = 0;
          if (this.field_x.isHomePressed(-1) &&
            SoundEffectVolumeSettings.field_d > 0) {
            var5 = 1;
            this.setMenuAmbienceVolume(0, -2);
          }
          if (this.field_x.isEndPressed(false) &&
            256 > SoundEffectVolumeSettings.field_d) {
            var5 = 1;
            this.setMenuAmbienceVolume(256, -2);
          }
          if (this.field_x.isPointerHeld((byte) -48)) {
            var6 = -120 + (this.getMenuOptionLeft(param1, 82) + this.getMenuOptionRight(-77, param1)) + IterableNodeHashTable.field_b >> 1;
            var7 = RaiderSelectionWidget.field_S - var6;
            var8 = 256 * var7 / 120;
            if (var8 <= 0) {
              this.setMenuAmbienceVolume(0, -2);
            } else {
              if (var8 >= 256) {
                this.setMenuAmbienceVolume(256, -2);
              } else {
                this.setMenuAmbienceVolume(var8, -2);
              }
            }
            var5 = 1;
          }
          if (this.field_x.isLeftPressed(0) &&
            SoundEffectVolumeSettings.field_d > 0) {
            ColoredTextLineSupport.lowerSoundVolumeOneStep(-89);
            var5 = 1;
          }
          if (this.field_x.isRightPressed((byte) 109) &&
            256 > SoundEffectVolumeSettings.field_d) {
            DebouncedFieldValidator.increaseSoundEffectVolumeStep((byte) 64);
            var5 = 1;
          }
          if (var5 != 0 && (!this.field_x.isPointerHeld((byte) 127) ||
            !(RaidActionResult.field_a <= GuestPlayConfirmationForm.field_X))) {
            var6_ref_cf__ = MarkerSliderWidget.field_O;
            var7 = DraggableWidgetContainer.nextDungeonRandomInt(0, var6_ref_cf__.length);
            var8_ref_cf = var6_ref_cf__[var7];
            SoundEffect.playSoundEffectSample(100, var8_ref_cf.field_e, var8_ref_cf.field_a << 2);
            GuestPlayConfirmationForm.field_X = 20 + RaidActionResult.field_a;
          }
        } else {
          if (var6 == 14) {
            if (this.field_x.isHomePressed(-1)) {
              SocketConnector.setMusicVolume(0, false);
            }
            if (this.field_x.isEndPressed(false)) {
              SocketConnector.setMusicVolume(256, false);
            }
            if (this.field_x.isPointerHeld((byte) -87)) {
              var6 = -120 + (this.getMenuOptionLeft(param1, 82) + (this.getMenuOptionRight(76, param1) + IterableNodeHashTable.field_b)) >> 1;
              var7 = RaiderSelectionWidget.field_S - var6;
              var8 = 256 * var7 / 120;
              if (var8 > 0) {
                if (var8 >= 256) {
                  SocketConnector.setMusicVolume(256, false);
                } else {
                  SocketConnector.setMusicVolume(var8, false);
                }
              } else {
                SocketConnector.setMusicVolume(0, false);
              }
            }
            if (this.field_x.isLeftPressed(0)) {
              QueuedGameServiceRequest.decreaseMusicVolumeStep(true);
            }
            if (this.field_x.isRightPressed((byte) 66)) {
              DungeonMusicAndMenuResources.increaseMusicVolumeStep(210041889);
            }
          }
        }
    }

    private final RgbSprite buildSmallAchievementIcon(int param0, IndexedSprite param1) {
        RuntimeException var3 = null;
        RgbSprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 120) {
            this.handleScreenKeyPress();
          }
          stackIn_3_0 = this.buildMaskedHalfSizeIcon(param1.toRgbSprite(), 320);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("qc.P(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    private final int findMenuOptionAt(int param0, boolean param1, int param2) {
        int var4 = 0;
        int var5;
        int var6;
        var6 = DungeonAssault.field_K;
        for (var4 = 0; var4 < TextLineMetrics.field_f[this.field_B].length; var4++) {
          var5 = this.getMenuOptionTop(var4, 125);
          if (this.isMenuOptionVisible(var4, -7228) &&
            this.getMenuOptionLeft(var4, 82) <= param2 &&
            this.getMenuOptionRight(97, var4) > param2 &&
            var5 <= param0 &&
            param0 < var5 + this.getMenuOptionHeight(394, var4)) {
            return var4;
          }
        }
        if (!param1) {
          this.drawAchievementScreenFrame(true, -7);
        }
        return -1;
    }

    private final void checkMenuFrameDrawingGuard(byte param0) {
        if (param0 > -91) {
          this.activateMenuOption((byte) 26, 60, true);
        }
        this.field_e.drawOpaque(0, 0);
    }

    private final boolean isMenuOptionVisible(int param0, int param1) {
        if (param1 != -7228) {
          return false;
        }
        return GouraudTriangleDrawing.isMenuOptionUnlocked(3, this.field_B, param0);
    }

    private final void cacheHighlightedMenuLabel(byte param0, int param1) {
        int var3 = TextLineMetrics.field_f[this.field_B][param1];
        String var4 = HighscoreServiceReplies.getMenuChoiceLabel(var3, 19435);
        int var5 = IntrusiveNode.field_c.stringWidth(var4);
        int var6 = IntrusiveNode.field_c.field_H + IntrusiveNode.field_c.field_E;
        RgbSprite var7 = new RgbSprite(var5, var6);
        NormalMappedRenderTargetStack.pushColorRenderTarget(var7);
        if (param0 != -125) {
          return;
        }
        IntrusiveNode.field_c.drawString(var4, 0, IntrusiveNode.field_c.field_H, 16760960, -1);
        NormalMappedRenderTargetStack.restoreRenderTarget();
        this.field_A[param1] = CheckboxWidget.createColoredSpriteOutline(8, var7, 16760960, (byte) 105);
        this.field_s[param1] = CheckboxWidget.createColoredSpriteOutline(16, var7, 6307840, (byte) -124);
    }

    private final void drawAchievementScreenFrame(boolean param0, int param1) {
        this.blendBlackMenuPanel(param1 ^ -11995, 90, 94, 82, 476);
        this.blendBlackMenuPanel(64, 186, 180, 82, 142);
        if (param1 != -11931) {
          return;
        }
        this.blendBlackMenuPanel(param1 + 11995, 186, 180, 226, 332);
        AchievementTitleArtwork.field_a.drawCentered(320, 25, 1699);
    }

    final void releaseScreenResources() {
        super.releaseScreenResources();
        SocketConnector.field_g = null;
        this.field_s = null;
        AchievementScreenEffects.field_f = null;
        this.field_A = null;
        IntroSequenceScreen.field_s = null;
        this.field_u = null;
        if (HorizontalScrollbar.field_E != null) {
          HorizontalScrollbar.field_E.detachWidget((byte) 30);
          HorizontalScrollbar.field_E = null;
        }
        if (AchievementDisplayState.field_f != null) {
          AchievementDisplayState.field_f.clear(-4);
          AchievementDisplayState.field_f = null;
        }
        RaiderTypeImageButton.field_P = -1;
        TexturedTitleSprite.field_j = null;
    }

    private final RgbSprite buildMaskedHalfSizeIcon(RgbSprite param0, int param1) {
        RuntimeException var3 = null;
        RgbSprite var4 = null;
        RgbSprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          NormalMappedRenderTargetStack.saveRenderTarget();
          var4 = new RgbSprite(param0.field_E >> 1, param0.field_G >> 1);
          var4.bindAsRenderTarget();
          param0.drawScaledSilhouette(param0.field_E >> 3, param0.field_G >> 3, param0.field_E >> 2, param0.field_G >> 2, 16777215);
          if (param1 != 320) {
            this.field_A = (RgbSprite[]) null;
          }
          var4.addOutline(16777215);
          var4.bindAsRenderTarget();
          param0.drawScaledSilhouette(param0.field_E >> 3, param0.field_G >> 3, param0.field_E >> 2, param0.field_G >> 2, 0);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("qc.BA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static int getMinimumAdjacentRoomDistance(int param0, int param1, int[] param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int stackIn_6_0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = -117 % ((46 - param1) / 42);
          if (param0 >= DungeonGridDimensions.field_d * (-1 + DungeonGridDimensions.field_j)) {
            var4 = param0 - (-1 + DungeonGridDimensions.field_j) * DungeonGridDimensions.field_d;
            var5 = var4 + DungeonGridDimensions.field_j;
          } else {
            var4 = param0 % (-1 + DungeonGridDimensions.field_j) + param0 / (-1 + DungeonGridDimensions.field_j) * DungeonGridDimensions.field_j;
            var5 = var4 + 1;
          }
          if (param2[var4] < param2[var5]) {
            stackIn_6_0 = param2[var4];
          } else {
            stackIn_6_0 = param2[var5];
          }
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("qc.K(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        field_z = null;
        if (param0 != 0) {
          field_w = 61;
        }
    }

    private final int getMenuOptionHeight(int param0, int param1) {
        if (param0 != 394) {
          return 54;
        }
        return ImageProducerRasterBuffer.getMenuOptionWidth(param1, this.field_B, -116);
    }

    private final void drawAchievementList(boolean param0, int param1) {
        int discarded$0 = 0;
        String[] array$1 = null;
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        int var16 = 0;
        int stackIn_31_0 = 0;
        int[] stackIn_34_0 = null;
        int stackIn_40_0 = 0;
        String[] stackIn_42_0 = null;
        String[] stackIn_42_1 = null;
        int stackIn_42_2 = 0;
        int stackIn_43_3 = 0;
        int stackIn_45_2 = 0;
        String stackIn_46_3 = null;
        String[] stackIn_63_0 = null;
        String stackIn_64_1 = null;
        int var3;
        AchievementIconEntry var4;
        int[] var4_array;
        RgbSprite var5_ref_cn;
        int var5;
        RgbSprite var6_ref_cn;
        int var6;
        String var7;
        int var8;
        StringBuilder var9;
        Object var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var17;
        String[] var18;
        int[] var19;
        int[] var20;
        String[] var21;
        int[] var22;
        int var3Lifetime1;
        int var12Lifetime1;
        Object var10Lifetime1;
        Object var10Lifetime2;
        var17 = DungeonAssault.field_K;
        if (param1 < 114) {
          discarded$0 = this.getMenuOptionLeft(6, 36);
        }
        if (AchievementDisplayState.field_f != null) {
          SoftwareRasterizer.saveClip(DungeonAssetInitialization.field_g);
          SoftwareRasterizer.setClip(94, 90, 546, 184);
          var3 = ColoredTextLineSupport.getAchievementListScrollOffset(31131);
          var4 = (AchievementIconEntry) (AchievementDisplayState.field_f.beginBackward(-24172));
          while (var4 != null) {
            var5_ref_cn = DungeonBuilderInterfaceSupport.field_a;
            if (var4.field_r) {
              if (var4.field_i != RaiderTypeImageButton.field_P) {
                TexturedTitleSprite.field_j = PacketBuffer.field_j[var4.field_i].toRgbSprite();
                RaiderTypeImageButton.field_P = var4.field_i;
              }
              var5_ref_cn = TexturedTitleSprite.field_j;
            }
            var5_ref_cn.drawQuarterSizeAveraged(94 + var4.field_o - var3, var4.field_p);
            if (var4.field_r) {
              var6_ref_cn = IntroSequenceScreen.field_s[var4.field_i];
            } else {
              var6_ref_cn = IntroSequenceScreen.field_s[46];
            }
            if (var4.field_i == GameAppletShell.field_f) {
              SocketConnector.field_g.field_g = -var3 + 94 + (16 + var4.field_o);
              SocketConnector.field_g.field_b = var4.field_p + 32;
              if (0 == (RaidRankingsQueue.field_k & 1)) {
                SocketConnector.field_g.igniteSpriteSilhouette(var6_ref_cn, -12, 32);
              } else {
                SocketConnector.field_g.drawFlames();
              }
            }
            if (AchievementSubmission.field_n == var4.field_i) {
              AchievementScreenEffects.field_f.field_b = 32 + var4.field_p;
              AchievementScreenEffects.field_f.field_g = 94 - var3 + 16 + var4.field_o;
              if ((1 & RaidRankingsQueue.field_k) != 0) {
                AchievementScreenEffects.field_f.drawFlames();
              } else {
                AchievementScreenEffects.field_f.igniteSpriteSilhouette(var6_ref_cn, -12, 32);
              }
            }
            var4 = (AchievementIconEntry) (AchievementDisplayState.field_f.nextBackward(4));
          }
          SoftwareRasterizer.restoreClip(DungeonAssetInitialization.field_g);
        }
        if (null != HorizontalScrollbar.field_E &&
          HorizontalScrollbar.field_E.field_w) {
          HorizontalScrollbar.field_E.drawWidgetAtHorizontalOffset(0);
        }
        if (GameAppletShell.field_f == -1) {
          stackIn_31_0 = AchievementSubmission.field_n;
        } else {
          stackIn_31_0 = GameAppletShell.field_f;
        }
        var3Lifetime1 = stackIn_31_0;
        if (param0) {
          stackIn_34_0 = GrowableIntArray.field_e;
        } else {
          stackIn_34_0 = FrameTimer.field_c;
        }
        var22 = stackIn_34_0;
        var20 = var22;
        var19 = var20;
        var4_array = var19;
        if (var3Lifetime1 != -1) {
          stackIn_40_0 = (!EmailLoginCredentials.isPackedBitSet(var3Lifetime1, -121, var22)) ? 0 : 1;
          var5 = stackIn_40_0;
          var6 = ChatMessage.field_b.field_E + ChatMessage.field_b.field_H;
          array$1 = new String[3];
          stackIn_42_0 = array$1;
          stackIn_42_1 = array$1;
          stackIn_42_2 = 1;
          if (var5 != 0) {
            stackIn_43_3 = 8454016;
          } else {
            stackIn_43_3 = 16744576;
          }
          stackIn_42_1[stackIn_42_2] = Integer.toString(stackIn_43_3, 16);
          stackIn_45_2 = 2;
          if (var5 != 0) {
            stackIn_46_3 = SoundEffectHandle.field_m;
          } else {
            stackIn_46_3 = InstructionsScreen.field_x;
          }
          stackIn_42_0[stackIn_45_2] = stackIn_46_3;
          var7 = StandardContentDialog.substituteIndexedPlaceholders(stackIn_42_0, DungeonBuilderInterfaceSupport.field_b, 30496);
          var10 = var7;
          var10Lifetime1 = var7;
          DungeonOverviewScreen.field_v.drawString(var7, 239, var6 + 195, 16777215, -1);
          var8 = 210;
          if (var5 != 0) {
            PacketBuffer.field_j[var3Lifetime1].draw(89, var8);
          } else {
            DungeonBuilderInterfaceSupport.field_a.draw(89, var8);
          }
          var8 = var8 + ChatMessage.field_b.field_H;
          var8 = var8 + ChatMessage.field_b.field_H;
          var9 = new StringBuilder(ArchiveNetworkClient.field_k[var3Lifetime1]);
          if (null != DungeonProfileState.field_d &&
            var5 == 0) {
            var10Lifetime2 = null;
            if (var3Lifetime1 == 18) {
              if (0 < DungeonProfileState.field_d.field_u) {
                stackIn_63_0 = new String[]{Integer.toString(DungeonProfileState.field_d.field_u)};
                if (DungeonProfileState.field_d.field_u == 1) {
                  stackIn_64_1 = SavedRasterState.field_y;
                } else {
                  stackIn_64_1 = ModalDialogHost.field_H;
                }
                var10Lifetime2 = StandardContentDialog.substituteIndexedPlaceholders(stackIn_63_0, stackIn_64_1, 30496);
              }
            } else {
              if (var3Lifetime1 != 41) {
                if (var3Lifetime1 == 42 &&
                  LogoMeshDecoder.getMinutesSinceGameEpoch((byte) -38) < DungeonProfileState.field_d.field_p &&
                  DungeonProfileState.field_d.field_p >= DungeonProfileState.field_d.field_i) {
                  var10Lifetime2 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{DungeonWidgetContainer.formatDungeonTimestamp(3, DungeonProfileState.field_d.field_p), DungeonWidgetContainer.formatDungeonTimestamp(3, DungeonProfileState.field_d.field_i)}, ProxyAuthenticationRequiredException.field_b, 30496);
                }
              } else {
                var10Lifetime2 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{FixedPointVector3.formatLocalizedFixedPointNumber(1, (long)DungeonProfileState.field_d.field_g, -17311, IncomingGamePacketState.field_d, true)}, HighscoreSubmission.field_q, 30496);
              }
            }
            if (var10Lifetime2 != null) {
              discarded$2 = var9.append("<br><br>");
              discarded$3 = var9.append((String) (var10Lifetime2));
            }
          }
          var18 = new String[16];
          var21 = var18;
          var11 = ChatMessage.field_b.wrapText(var9.toString(), new int[]{306}, var21);
          for (var12 = 0; var12 < var11; var12++) {
            ChatMessage.field_b.drawString(var18[var12], 239, var8, 16777215, -1);
            var8 = var8 + var6;
          }
          var12Lifetime1 = 355 - SoundEffect.field_f.field_G;
          var13 = (2 * var12Lifetime1 + SoundEffect.field_f.field_G) / 2 + IntrusiveNode.field_c.field_E;
          SoftwareRasterizer.drawHorizontalLine(239, var12Lifetime1 - 6, 306, 8421504);
          ChatMessage.field_b.drawString(AccountCreationService.field_a + GouraudTriangleDrawing.field_c[var3Lifetime1], 239, var13, 16777215, -1);
          var14 = 120;
          ChatMessage.field_b.drawString(ClientSoundAndTextSupport.field_f, var14 + 239, var13, 16777215, -1);
          var15 = 239 + var14 + ChatMessage.field_b.stringWidth(ClientSoundAndTextSupport.field_f);
          for (var16 = 0; GouraudTriangleDrawing.field_d[var3Lifetime1] > var16; var16++) {
            SoundEffect.field_f.draw(var15, var12Lifetime1);
            var15 = var15 + SoundEffect.field_f.field_y / 3;
          }
        } else {
          ChatMessage.field_b.drawCentred(DelegatingCanvas.field_h, 392, 260, 16777215, -1);
          if (ScrollableWidgetContainer.isOfflineMode(true)) {
            var5 = 300;
            DungeonOverviewScreen.field_v.drawParagraph(DungeonPreviewSelection.field_a, 239, var5, 306, 100, 16777215, -1, 1, 0, DungeonOverviewScreen.field_v.field_H);
          }
        }
    }

    private final void drawMenuOptionLabel(int param0, byte param1, boolean param2) {
        boolean stackIn_16_0 = false;
        boolean stackIn_17_1 = false;
        int var4;
        String var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12_int;
        int[] var12;
        int var13;
        var4 = TextLineMetrics.field_f[this.field_B][param0];
        var5 = HighscoreServiceReplies.getMenuChoiceLabel(var4, 19435);
        var6 = IntrusiveNode.field_c.stringWidth(var5);
        if (param1 != -31) {
          this.field_x = (MenuSelectionInput) null;
        }
        var7 = RichTextWidget.getMenuOptionLeft(param0, this.field_B, false);
        var8 = RaidPartySelectionState.getMenuChoiceWidth(param0, 380, this.field_B);
        var9 = DungeonSoundEffectPlayback.getMenuOptionTop(this.field_B, (byte) 105, param0);
        if (var4 == 13 ||
          var4 == 14) {
          var6 = 120 + IterableNodeHashTable.field_b;
        }
        ImageProducerRasterBuffer.getMenuOptionWidth(param0, this.field_B, param1 - 46);
        var10 = -var6 + var8 + var7 >> 1;
        if (!SocialListConnectionState.isSpecialMenuOption(param1 + 105, var4) &&
          this.field_B != 3) {
          var9 += 4;
        }
        var11 = ClientSecureRandomState.isDungeonOverviewActionEnabled(param1 + 15204407, var4) ? 1 : 0;
        if (20 == var4 &&
          -1 != this.field_x.field_b &&
          TextLineMetrics.field_f[this.field_B].length > this.field_x.field_b) {
          var12_int = TextLineMetrics.field_f[this.field_B][this.field_x.field_b];
          stackIn_16_0 = param2;
          stackIn_17_1 = (ClientSecureRandomState.isDungeonOverviewActionEnabled(15204376, var12_int)) ? false : true;
          param2 = stackIn_16_0 | stackIn_17_1;
        }
        if (!param2) {
          if (var11 == 0) {
            var12 = TexturedTitleSprite.field_k;
          } else {
            var12 = MasteryOrbTheme.field_c;
          }
        } else {
          if (var11 != 0) {
            var12 = RotatedInterfaceArtwork.field_b;
          } else {
            var12 = MidiPcmStream.field_E;
          }
        }
        if (null == this.field_u[param0] ||
          this.field_u[param0].field_f != var5 &&
          !this.field_u[param0].field_f.equals(var5) ||
          this.field_u[param0].field_h != var12) {
          this.field_u[param0] = new TexturedTitleSprite(IntrusiveNode.field_c, var5, var12);
          this.field_A[param0] = null;
        }
        this.field_u[param0].drawAt(var9, 32, var10);
        if (var11 == 0) {
          RaiderSelectionWidget.field_T.draw(-20 + var10, IntrusiveNode.field_c.field_H + (var9 - 15));
        }
        if (param2) {
          if (null == this.field_A[param0]) {
            this.cacheHighlightedMenuLabel((byte) -125, param0);
          }
          this.field_A[param0].drawAdditive(var10, var9, 64);
          var13 = (int)(128.0 * (1.0 + ProceduralTextureGenerator.sampleOctaveNoise1D(RaidActionResult.field_a)));
          if (0 > var13) {
            var13 = 0;
          }
          if (var13 > 256) {
            var13 = 256;
          }
          this.field_s[param0].drawAdditive(var10, var9, var13);
        }
    }

    private final int getMenuOptionRight(int param0, int param1) {
        int var3 = -3 % ((param0 + 21) / 56);
        return RaidPartySelectionState.getMenuChoiceWidth(param1, 380, this.field_B);
    }

    final void initializeScreen(boolean param0) {
        int var3_int = 0;
        int stackIn_6_0 = 0;
        int stackIn_18_0 = 0;
        int[] stackIn_21_0 = null;
        int stackIn_26_0 = 0;
        int stackIn_35_0 = 0;
        int stackIn_45_0 = 0;
        int stackIn_48_0 = 0;
        boolean stackIn_67_0 = false;
        int var2;
        RgbSprite var3;
        int var4;
        int[] var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        AchievementIconEntry var14;
        int var15;
        int[] var16;
        int[] var17;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        var15 = DungeonAssault.field_K;
        super.initializeScreen(param0);
        if (this.field_B == 0) {
          DungeonSoundEffectPlayback.hideTutorialPanel(121);
          if (ScrollableWidgetContainer.isOfflineMode(true)) {
            DungeonProfileState.field_d = null;
          }
        }
        RaidPartySelectionDialog.transitionMenuMusic((byte) 121, SaveChangesDialog.field_w);
        stackIn_6_0 = (this.field_x.field_i > 0) ? 0 : -1;
        var2 = stackIn_6_0;
        if (-1 != this.field_x.field_b) {
          var2 = this.field_x.field_b;
        }
        this.field_x.initializeSelection(false, param0, var2, this.findMenuOptionAt(SpriteAnimation.field_h, true, RaiderSelectionWidget.field_S));
        GameAppletShell.field_f = -1;
        SocketConnector.field_g = null;
        AchievementScreenEffects.field_f = null;
        GuestPlayConfirmationForm.field_X = RaidActionResult.field_a;
        AchievementSubmission.field_n = -1;
        if (this.field_B == 8 ||
          this.field_B == 9) {
          IntroSequenceScreen.field_s = new RgbSprite[47];
          RaiderTypeImageButton.field_P = -1;
          for (var3_int = 0; var3_int < 46; var3_int++) {
            IntroSequenceScreen.field_s[var3_int] = this.buildSmallAchievementIcon(120, PacketBuffer.field_j[var3_int]);
          }
          NormalMappedRenderTargetStack.saveRenderTarget();
          var3 = new RgbSprite(64, 64);
          var3.bindAsRenderTarget();
          SoftwareRasterizer.drawCircleOutline(32, 31, 14, 16777215);
          IntroSequenceScreen.field_s[46] = var3;
          NormalMappedRenderTargetStack.restoreRenderTarget();
          stackIn_18_0 = (9 != this.field_B) ? 0 : 1;
          var4 = stackIn_18_0;
          if (var4 != 0) {
            stackIn_21_0 = GrowableIntArray.field_e;
          } else {
            stackIn_21_0 = FrameTimer.field_c;
          }
          var17 = stackIn_21_0;
          var16 = var17;
          var5 = var16;
          AchievementDisplayState.field_f = new IntrusiveDeque();
          var6 = 0;
          for (var7 = 0; var7 < 46; var7++) {
            stackIn_26_0 = (!EmailLoginCredentials.isPackedBitSet(var7, -124, var17)) ? 0 : 1;
            var8 = stackIn_26_0;
            if (var4 == 0) {
              stackIn_35_0 = (EmailLoginCredentials.isPackedBitSet(var7, -63, GuestPlayConfirmationForm.field_P)) ? 0 : 1;
              var9 = stackIn_35_0;
              if (var9 != 0 ||
                var8 != 0) {
                var6++;
                AchievementDisplayState.field_f.addFirst(new AchievementIconEntry(var7, var8 != 0), false);
              }
            } else {
              if (var8 != 0) {
                AchievementDisplayState.field_f.addFirst(new AchievementIconEntry(var7, var8 != 0), false);
                var6++;
              }
            }
          }
          if (var6 >= 8) {
            stackIn_45_0 = (1 + var6) / 2;
          } else {
            stackIn_45_0 = var6;
          }
          var7Lifetime1 = stackIn_45_0;
          stackIn_48_0 = (0 == (var6 & 1)) ? 0 : 1;
          var8Lifetime1 = stackIn_48_0;
          var9Lifetime1 = 0;
          if (var7Lifetime1 <= 11) {
            var9Lifetime2 = (8 + (-(var7Lifetime1 * 40) + 452)) / 2;
          } else {
            HorizontalScrollbar.field_E = new HorizontalScrollbar(82, 176, 0, 476, 65536, 0);
            var9Lifetime2 = 12;
          }
          MusicPatchEnvelope.field_l = 0;
          var10 = var9Lifetime2;
          var11 = 100;
          var12 = 0;
          var13 = 0;
          var14 = (AchievementIconEntry) (AchievementDisplayState.field_f.beginBackward(-24172));
          while (var14 != null) {
            var14.field_o = var10;
            var14.field_p = var11;
            var13 += 40;
            var10 += 40;
            if (var13 > MusicPatchEnvelope.field_l) {
              MusicPatchEnvelope.field_l = var13;
            }
            var14 = (AchievementIconEntry) (AchievementDisplayState.field_f.nextBackward(4));
            var12++;
            if (var12 != var7Lifetime1) {
              continue;
            }
            var13 = 0;
            var10 = var9Lifetime2;
            if (var8Lifetime1 != 0) {
              var10 += 20;
              var13 += 20;
            }
            var11 += 40;
          }
        }
        this.field_r = new FlickeringFlameEffect(58, 394, 80, 160, 255, 197376, 240);
        this.field_v = new FlickeringFlameEffect(580, 394, 80, 160, 255, 197376, 240);
        this.field_s = new RgbSprite[this.field_x.field_i];
        this.field_u = new TexturedTitleSprite[this.field_x.field_i];
        this.field_A = new RgbSprite[this.field_x.field_i];
        NormalMappedRenderTargetStack.pushNormalMappedRenderTarget(this.field_e);
        stackIn_67_0 = (ClientScreenTransitionState.field_b != 8) && (9 != ClientScreenTransitionState.field_b);
        GlowingOrbAnimation.drawDecoratedInterfaceFrame(stackIn_67_0, -128);
        SoftwareRasterizer.saveClip(DungeonAssetInitialization.field_g);
        SoftwareRasterizer.setClip(41, 48, 599, 416);
        if (ClientScreenTransitionState.field_b != 8 &&
          ClientScreenTransitionState.field_b != 9) {
          ArchiveIndex.field_p.draw(640 - ArchiveIndex.field_p.field_y >> 1, 0);
        }
        SoftwareRasterizer.restoreClip(DungeonAssetInitialization.field_g);
        NormalMappedRenderTargetStack.restoreRenderTarget();
    }

    final void updateScreen(boolean param0) {
        boolean stackIn_5_0 = false;
        int stackIn_28_0 = 0;
        int stackIn_44_0 = 0;
        int var2;
        int var3;
        int var4;
        DungeonConfirmationDialog var5;
        var4 = DungeonAssault.field_K;
        super.updateScreen(param0);
        if (12 == this.field_B) {
          stackIn_5_0 = !(MusicPatch.scheduleReconnectTimeout(0));
          var2 = AchievementIconEntry.updateMembershipSlides(stackIn_5_0, (byte) -20);
          if (var2 == 3) {
            if (null != RegistrationAgreementPane.field_R) {
              DungeonGridDimensions.exitFullscreen(930);
            }
            OverheadDungeonViewport.openSubscriptionPage(false, DebouncedFieldValidator.getActiveApplet(true));
          }
          if (var2 == 1) {
            DungeonImageButton.switchDungeonScreen(Bzip2State.field_z, 0, 0, false);
          }
          if (var2 == 2) {
            DungeonImageButton.switchDungeonScreen(Bzip2State.field_z, 0, 0, true);
          }
          return;
        }
        if (!AccountNameAvailabilityValidator.field_s ||
          !param0) {
          while (ProxySocketConnector.pollKeyboardEvent((byte) 47)) {
            if (ProgressUpdateRequest.field_t != 13) {
              this.handleScreenKeyPress();
              if (this.field_x.field_b == -1) {
                continue;
              }
              this.activateMenuOption((byte) -127, this.field_x.field_b, false);
              continue;
            }
            if (this.field_B == 1) {
              stackIn_28_0 = (FixedPointVector3.usesStandardClientDisplay(false)) ? 12 : 0;
              DungeonImageButton.switchDungeonScreen(stackIn_28_0, 0, -1, false);
              continue;
            }
            if (ClientScreenTransitionState.field_b == 10) {
              continue;
            }
            if (0 == ClientScreenTransitionState.field_b) {
              continue;
            }
            DungeonImageButton.switchDungeonScreen(RaidPresentationResources.field_Hb, 0, RaidPresentationResources.field_Hb, false);
          }
          if (!this.dispatchModalOrPointerInput()) {
            this.field_x.updatePointerSelection(-7734, this.findMenuOptionAt(AchievementIconEntry.field_k, true, SoundCache.field_c), this.findMenuOptionAt(SpriteAnimation.field_h, true, RaiderSelectionWidget.field_S));
            if (this.field_x.field_b != -1) {
              this.activateMenuOption((byte) -112, this.field_x.field_b, true);
            }
          }
        }
        if (null != this.field_b &&
          this.field_b.field_d) {
          var5 = (DungeonConfirmationDialog) (this.field_b);
          var3 = var5.field_r ? 1 : 0;
          this.field_b.disposeDialogWidgets(-121);
          this.field_b = null;
          if (var3 == 0) {
            stackIn_44_0 = (!FixedPointVector3.usesStandardClientDisplay(false)) ? 0 : 12;
            DungeonImageButton.switchDungeonScreen(stackIn_44_0, 0, -3, false);
          } else {
            AsyncUrlDownload.field_d = false;
            CurrentRaidView.setLoadingPhase(FixedPointVector3.field_c, 89, -3);
          }
        }
        if (this.field_B == 8 ||
          this.field_B == 9 ||
          10 == ClientScreenTransitionState.field_b) {
          IntHashTable.updateAchievementHoverEffects(0);
        }
    }

    private final void drawGuestSaveResultsNotice(byte param0) {
        int discarded$0 = 0;
        int var2 = DungeonTooltip.hasNonzeroOption(-1, GrowableIntArray.field_e) ? 1 : 0;
        String var3 = ClientShutdownSupport.field_d;
        if (param0 <= 49) {
          discarded$0 = this.getMenuOptionTop(-114, 14);
        }
        var3 = var3 + " " + TextLineMetrics.replaceCharacter('#', StandardContentDialog.substituteIndexedPlaceholders(new String[]{FixedPointCosineLookup.field_e}, RaidPresentationResources.getSaveResultsPrompt(false, false, (byte) -111, var2 != 0), 30496), 3, "<br><br>");
        IntrusiveNode.field_c.drawParagraph(var3, 80, 80, 480, 10 * IntrusiveNode.field_c.field_R, 16777215, -1, 1, 0, IntrusiveNode.field_c.field_R);
    }

    private final int getMenuOptionLeft(int param0, int param1) {
        if (param1 != 82) {
          this.field_u = (TexturedTitleSprite[]) null;
        }
        return RichTextWidget.getMenuOptionLeft(param0, this.field_B, false);
    }

    MenuScreen(int param0) {
        this.field_B = param0;
        this.field_x = new MenuSelectionInput(TextLineMetrics.field_f[this.field_B].length);
    }

    static {
        field_y = -1;
    }
}
