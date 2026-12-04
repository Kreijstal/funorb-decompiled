/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RaiderRecruitmentScreen extends DungeonAssaultScreen {
    private RgbSprite field_I;
    private RgbSprite field_z;
    private TexturedTitleSprite field_B;
    private boolean field_E;
    private RgbSprite field_A;
    private RgbSprite field_u;
    static int[] field_r;
    static String field_s;
    private int field_C;
    static int[] field_J;
    private int field_t;
    static TriangleMesh[] field_w;
    private int field_G;
    static TexturedTitleSprite field_x;
    private FlickeringFlameEffect field_D;
    static String field_v;
    private SpriteAnimationPlayer field_F;
    private FlickeringFlameEffect field_y;

    private final int findStableSlotAt(int param0, int param1, int param2) {
        int var5 = 0;
        int var4;
        int var6;
        int var9;
        int var7;
        int var8;
        var9 = DungeonAssault.field_K;
        var4 = 0;
        for (var5 = 0; var5 < 2; var5++) {
          var6 = 0;
          while (var6 < 4) {
            var7 = var6 * 102 + 195;
            var8 = 104 * var5 + 60;
            if (var5 == 2) {
              var7 += 51;
            }
            if (var7 <= param2 &&
              param1 >= var8 &&
              param2 < 96 + var7 &&
              var8 + 96 > param1) {
              return var4;
            }
            if (var4 != 7) {
              var6++;
              var4++;
              continue;
            }
            break;
          }
        }
        if (param0 == -1) {
          return -1;
        }
        return 95;
    }

    final void releaseScreenResources() {
        this.field_A = null;
        this.field_u = null;
        RadialSelectorWidget.field_Q = null;
        DungeonPreviewSelection.field_e = null;
        this.field_z = null;
        this.field_I = null;
        System.gc();
    }

    private final void saveRaiderRecruitment(boolean param0) {
        int var2;
        int var3;
        int var4;
        int var2Lifetime1;
        var3 = DungeonAssault.field_K;
        if (DungeonProfileState.field_d.field_s >= DungeonRoomType.field_s) {
          if (!ScrollableWidgetContainer.isOfflineMode(true)) {
            DungeonRoomType.field_B.writeCipheredByte((byte) -112, 56);
            for (var2 = 0; var2 < 8; var2++) {
              if (SocketConnector.field_i[var2] == DungeonProfileState.field_d.field_a[var2]) {
                DungeonRoomType.field_B.writeByte(6, -1);
              } else {
                if (SocketConnector.field_i[var2] == null) {
                  DungeonRoomType.field_B.writeByte(6, 0);
                } else {
                  DungeonRoomType.field_B.writeByte(6, SocketConnector.field_i[var2].field_c);
                }
              }
            }
          }
          var4 = 0;
          var2Lifetime1 = var4;
          while (8 > var4) {
            DungeonProfileState.field_d.field_a[var4] = SocketConnector.field_i[var4];
            var4++;
          }
          DungeonProfileState.field_d.field_s = DungeonProfileState.field_d.field_s - DungeonRoomType.field_s;
          this.reloadRecruitmentRoster(1793);
        }
        if (!param0) {
          field_r = (int[]) null;
        }
        NodeHashTableIterator.recalculateRaiderRecruitmentCost((byte) -36);
    }

    final void renderScreen(boolean param0) {
        int var5_int = 0;
        RgbSprite stackIn_36_0 = null;
        Object var2;
        Object var3;
        DungeonWidget var4;
        RaiderDefinition var5;
        int var6;
        int var7;
        RgbSprite var8;
        int var9;
        DungeonWidget var4Lifetime1;
        var9 = DungeonAssault.field_K;
        super.renderScreen(param0);
        this.field_e.drawOpaque(0, 0);
        this.drawStableSlotFrames(-123);
        var2 = null;
        if (this.field_t != -1 &&
          null != SocketConnector.field_i[this.field_t]) {
          var2 = SocketConnector.field_i[this.field_t];
        } else {
          if (this.field_C != -1 &&
            SocketConnector.field_i[this.field_C] != null) {
            var2 = SocketConnector.field_i[this.field_C];
          }
        }
        var3 = null;
        if (var2 == null) {
          if (AccountCreationService.field_d.field_l != null) {
            var3 = ((RaiderTypeImageButton) (AccountCreationService.field_d.field_l)).field_Q;
          }
        } else {
          var3 = ((Raider) (var2)).field_n;
        }
        if (var2 != null) {
          RaiderRecruitmentScreen.drawRaiderPreview(216, 275, (Raider) (var2));
        } else {
          RaiderRecruitmentScreen.drawFramedSpriteAnimation(216, 275, this.field_F, DialogMessagePane.field_S);
        }
        if (var2 == null) {
          RaiderRecruitmentScreen.drawRaiderTypeStatBars(339, 289, (RaiderDefinition) (var3));
        } else {
          RaiderRecruitmentScreen.drawRaiderStatBars(339, 289, (Raider) (var2), 0);
        }
        this.drawRecruitmentCosts(286, 144, 476);
        var4 = (DungeonWidget) (this.field_p.beginBackward(-24172));
        while (var4 != null) {
          var4.drawWidgetBackgroundAtOrigin(93);
          var4 = (DungeonWidget) (this.field_p.nextBackward(4));
        }
        QuickChatParameterType.field_e.draw(188, 48);
        QuickChatParameterType.field_e.drawFlippedVertical(188, -QuickChatParameterType.field_e.field_b + 40);
        QuickChatParameterType.field_e.drawFlippedVertical(460, -QuickChatParameterType.field_e.field_b + 40);
        QuickChatParameterType.field_e.drawFlippedBothAxes(-QuickChatParameterType.field_e.field_d - MatchingFieldValidator.field_o.field_d + 460, -QuickChatParameterType.field_e.field_b + 40);
        ReflectionCheckRequest.field_m.draw(171, 360);
        ReflectionCheckRequest.field_m.drawFlippedHorizontal(-ReflectionCheckRequest.field_m.field_d + 620, 360);
        if (null != this.field_b) {
          this.field_b.renderDialogBackgroundBuffer((byte) -101);
        }
        RaiderRecruitmentScreen.applyScreenLighting();
        this.field_q.drawTooltipTransition((byte) -40);
        var4Lifetime1 = (DungeonWidget) (this.field_p.beginBackward(-24172));
        while (var4Lifetime1 != null) {
          var4Lifetime1.drawWidgetAtHorizontalOffset(0);
          var4Lifetime1 = (DungeonWidget) (this.field_p.nextBackward(4));
        }
        this.drawStableRaiderPortraits(0);
        this.field_y.advanceTorchFlame();
        this.field_D.advanceTorchFlame();
        if (this.field_b != null) {
          for (var5_int = 0; SoftwareRasterizer.field_b.length > var5_int; var5_int++) {
            SoftwareRasterizer.field_b[var5_int] = ChatMessageBuffer.bitwiseAnd(-50529028, SoftwareRasterizer.field_b[var5_int]) >>> 2;
          }
          this.field_b.drawDialog(108);
        }
        if (ByteArrayPoolSupport.field_g) {
          EmailValidationError.drawTutorialOverlay(0);
        }
        if (null != AccountCreationService.field_d.field_l) {
          var5 = ((RaiderTypeImageButton) (AccountCreationService.field_d.field_l)).field_Q;
          var6 = RaiderSelectionWidget.field_S;
          var7 = SpriteAnimation.field_h - 40;
          ClientSecureRandomState.drawBeveledPanelBorder(8, 40, (byte) 108, var6, 40, DialogMessagePane.field_S, var7);
          if (null != var5.field_e) {
            stackIn_36_0 = var5.field_e.getScaledAnimationFrame(40, 0, 40, 0);
          } else {
            stackIn_36_0 = null;
          }
          var8 = stackIn_36_0;
          if (var8 == null) {
            SoftwareRasterizer.fillRectangleAlpha(var6, var7, 40, 40, 0, 128);
          } else {
            var8.drawWithOpacity(var6, var7, 128);
          }
        }
        InsetIconLabelRenderer.drawHoveredTooltipOverlay((byte) 99);
    }

    final static String[] splitOnCharacter(int param0, char param1, String param2) {
        int var7 = 0;
        int incrementValue$1 = 0;
        int var3_int = 0;
        RuntimeException var3 = null;
        String[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        CharSequence var10 = null;
        String[] stackIn_3_0 = null;
        String[] stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var9 = DungeonAssault.field_K;
        try {
          var10 = (CharSequence) ((Object) param2);
          var3_int = EditableTextField.countCharacterOccurrences((byte) 105, var10, param1);
          var4 = new String[1 + var3_int];
          var5 = 0;
          var6 = 0;
          if (param0 < 18) {
            stackIn_3_0 = (String[]) null;
            return stackIn_3_0;
          }
          for (var7 = 0; var7 < var3_int; var7++) {
            for (var8 = var6; param1 != param2.charAt(var8); var8++) {
            }
            incrementValue$1 = var5;
            var5++;
            var4[incrementValue$1] = param2.substring(var6, var8);
            var6 = var8 + 1;
          }
          var4[var3_int] = param2.substring(var6);
          stackIn_11_0 = var4;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_14_0 = var3;
          stackIn_14_1 = new StringBuilder().append("ih.J(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    private final void updateHoveredStableSlot(int param0) {
        Raider stackIn_30_0 = null;
        int stackIn_49_0 = 0;
        int var2;
        Raider var2_ref_hb;
        StatusEffectIndicator[] var3;
        Raider var3_ref;
        DungeonTooltip var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        StatusEffectIndicator var13;
        int var14;
        Raider var15;
        StatusEffectIndicator[] var16;
        Raider var17;
        RaiderDefinition var18;
        RaiderDefinition var19;
        Raider var20;
        RaiderDefinition var21;
        var14 = DungeonAssault.field_K;
        this.field_t = -1;
        if (ByteArrayPoolSupport.field_g &&
          FieldValidationState.handleTutorialPanelInput((byte) -52)) {
          return;
        }
        if (param0 != -24900) {
          this.updateScreen(true);
        }
        if (super.dispatchModalOrPointerInput()) {
          return;
        }
        this.field_t = this.findStableSlotAt(-1, SpriteAnimation.field_h, RaiderSelectionWidget.field_S);
        if (this.field_t != -1 &&
          null != SocketConnector.field_i[this.field_t]) {
          var15 = SocketConnector.field_i[this.field_t];
          if (DungeonPreviewSelection.field_e != var15) {
            RadialSelectorWidget.field_Q = (DungeonTooltip) ((Object) new RaiderDetailsTooltip((CombatState) null, var15));
            DungeonPreviewSelection.field_e = var15;
          }
          var16 = var15.field_i;
          var3 = var16;
          var4 = RadialSelectorWidget.field_Q;
          if (var3 != null) {
            var5 = this.field_t / 4;
            var6 = 3 & this.field_t;
            var7 = 102 * var6 + 195;
            var8 = 60 + var5 * 104;
            var8 += 78;
            var9 = 7;
            var7 += 78;
            var10 = var7;
            var11 = var8;
            var12 = 0;
            while (var12 < var16.length) {
              var13 = var16[var12];
              if (FixedPointCosineLookup.isPointerInsideRectangle(false, var10, 12, 12, var11)) {
                var4 = var13.getTooltip();
              }
              var10 -= 16;
              var12++;
              if (var12 % var9 != 0) {
                continue;
              }
              var11 -= 16;
              var10 = var7;
            }
          }
          BoundedRandomSupport.setCurrentTooltipContent(var4, 95);
        }
        regionExit1: {
          if (DefaultTextWidgetRenderer.field_s != DungeonFrameDrawing.field_b) {
            if (DefaultTextWidgetRenderer.field_s == MouseWheelInput.field_a) {
              this.reloadRecruitmentRoster(param0 + 26693);
              this.leaveStableOrPromptToSave((byte) -125, true);
            } else {
              if (NetworkGameClient.field_y != DefaultTextWidgetRenderer.field_s) {
                if (DefaultTextWidgetRenderer.field_s != null &&
                  DefaultTextWidgetRenderer.field_s instanceof RaiderTypeImageButton) {
                  var18 = ((RaiderTypeImageButton) (DefaultTextWidgetRenderer.field_s)).field_Q;
                  this.selectStableSlot((byte) -112, -1);
                  if (null == this.field_F ||
                    var18.field_t != this.field_F.field_n) {
                    this.field_F = new SpriteAnimationPlayer(var18.field_e, var18.field_t, ModalDialog.field_M);
                    if (null == var18.field_p) {
                      break regionExit1;
                    }
                    DungeonImageButton.playDungeonSoundEffect(64, var18.field_p);
                  }
                  break regionExit1;
                }
                if (DefaultTextWidgetRenderer.field_s == LoginCredentials.field_b) {
                  this.sortRaiderRecruitmentOptions(0, 0);
                } else {
                  if (DefaultTextWidgetRenderer.field_s == DungeonSelectionWidgets.field_a) {
                    this.sortRaiderRecruitmentOptions(1, 0);
                  } else {
                    if (DefaultTextWidgetRenderer.field_s != DungeonModalDialog.field_h) {
                      if (LoginIdentifier.field_d == DefaultTextWidgetRenderer.field_s) {
                        this.sortRaiderRecruitmentOptions(5, 0);
                      } else {
                        if (DefaultTextWidgetRenderer.field_s == MenuFrameState.field_f) {
                          this.sortRaiderRecruitmentOptions(6, 0);
                        } else {
                          stackIn_49_0 = ClientTooltipState.field_d;
                          if (stackIn_49_0 != 1) {
                            if (2 == ClientTooltipState.field_d) {
                              var2 = this.findStableSlotAt(-1, AchievementIconEntry.field_k, SoundCache.field_c);
                              if (var2 != -1) {
                                SocketConnector.field_i[var2] = DungeonProfileState.field_d.field_a[var2];
                                if (null != SocketConnector.field_i[var2] &&
                                  SocketConnector.field_i[var2].field_b == null) {
                                  SocketConnector.field_i[var2].field_b = new SpriteAnimationPlayer(SocketConnector.field_i[var2].field_n.field_e);
                                }
                                NodeHashTableIterator.recalculateRaiderRecruitmentCost((byte) -36);
                              }
                              this.field_F = null;
                              this.selectStableSlot((byte) -112, -1);
                              AccountCreationService.field_d.clearButtonSelection((byte) 80);
                            }
                          } else {
                            var2 = this.findStableSlotAt(-1, AchievementIconEntry.field_k, SoundCache.field_c);
                            if (-1 != var2) {
                              if (AccountCreationService.field_d.field_l == null) {
                                if (SocketConnector.field_i[var2] != null) {
                                  AccountCreationService.field_d.clearButtonSelection((byte) 80);
                                  this.field_F = null;
                                  this.selectStableSlot((byte) -112, var2);
                                  var20 = SocketConnector.field_i[this.field_C];
                                  var3_ref = var20;
                                  var21 = var20.field_n;
                                  if (var3_ref != null &&
                                    var20.field_p != 255 &&
                                    var21.field_u != var20.field_b.field_n) {
                                    var20.field_b.playOnceThenIdle(124, var21.field_u);
                                    if (var20.field_n.field_p != null) {
                                      DungeonImageButton.playDungeonSoundEffect(param0 ^ -24836, var21.field_p);
                                    }
                                  }
                                }
                              } else {
                                var19 = ((RaiderTypeImageButton) (AccountCreationService.field_d.field_l)).field_Q;
                                SocketConnector.field_i[var2] = new Raider(var2, var19.field_w);
                                SocketConnector.field_i[var2].field_b = new SpriteAnimationPlayer(var19.field_e);
                                NodeHashTableIterator.recalculateRaiderRecruitmentCost((byte) -36);
                                AccountCreationService.field_d.clearButtonSelection((byte) 80);
                              }
                            }
                          }
                        }
                      }
                    } else {
                      this.sortRaiderRecruitmentOptions(2, param0 ^ -24900);
                    }
                  }
                }
              } else {
                if (-1 == this.field_C) {
                  stackIn_30_0 = null;
                } else {
                  stackIn_30_0 = SocketConnector.field_i[this.field_C];
                }
                var17 = stackIn_30_0;
                var2_ref_hb = var17;
                if (var2_ref_hb != null) {
                  SocketConnector.field_i[this.field_C] = new Raider(this.field_C, var17.field_c);
                  SocketConnector.field_i[this.field_C].field_b = new SpriteAnimationPlayer(var17.field_n.field_e);
                  NodeHashTableIterator.recalculateRaiderRecruitmentCost((byte) -36);
                  this.selectStableSlot((byte) -112, -1);
                }
              }
            }
          } else {
            this.saveRaiderRecruitment(true);
            this.leaveStableOrPromptToSave((byte) -92, true);
          }
        }
    }

    final void initializeScreen(boolean param0) {
        super.initializeScreen(param0);
        RaidPartySelectionDialog.transitionMenuMusic((byte) 121, SaveChangesDialog.field_w);
        ArchiveLoadStep.clearDungeonAnimationFrameCaches((byte) 123);
        RaiderRecruitmentScreen.tintPanelRegionGreen(this.field_e, 188, 48, 605, 279);
        RaiderRecruitmentScreen.tintPanelRegionGreen(this.field_e, 188, 364, 605, 378);
        RaiderRecruitmentScreen.tintPanelRegionGreen(this.field_e, 188, 401, 605, 407);
        NormalMappedRenderTargetStack.pushNormalMappedRenderTarget(this.field_e);
        ProceduralTextureGenerator.drawHorizontalNoiseLine(188, 280, 423, DialogMessagePane.field_M);
        ProceduralTextureGenerator.drawHorizontalNoiseLine(188, 362, 423, DialogMessagePane.field_M);
        ProceduralTextureGenerator.drawHorizontalNoiseLine(188, 378, 423, DialogMessagePane.field_M);
        ProceduralTextureGenerator.drawHorizontalNoiseLine(188, 399, 423, DialogMessagePane.field_M);
        ProceduralTextureGenerator.drawHorizontalNoiseLine(188, 408, 423, DialogMessagePane.field_M);
        RaiderRecruitmentScreen.drawInsetPanelShadow(188, 281, 433, 80, 256, 32, 8, 128);
        RaiderRecruitmentScreen.drawInsetPanelShadow(188, 379, 433, 20, 256, 32, 8, 128);
        RaiderRecruitmentScreen.drawInsetPanelShadow(8, 8, 172, 32, 256, 64, 4, 128);
        RaiderRecruitmentScreen.drawInsetPanelShadow(188, 8, 264, 32, 256, 64, 4, 128);
        RaiderRecruitmentScreen.drawInsetPanelShadow(460, 8, 172, 32, 256, 64, 4, 128);
        this.field_B.drawAt(12, 32, 640 - this.field_B.field_i >> 1);
        RaiderDefinition.drawTiledPanelBorder(false, 425, 618, true, PcmOutputWorker.field_e.field_b + 40);
        SocialListConnectionState.drawUncappedVerticalFrameTrim(55, 180, 480, 0);
        SocialListConnectionState.drawUncappedVerticalFrameTrim(51, 605, 480, PcmOutputWorker.field_e.field_b + 40);
        SocialListConnectionState.drawUncappedVerticalFrameTrim(106, 640 - MatchingFieldValidator.field_o.field_d, 480, 0);
        SocialListConnectionState.drawUncappedVerticalFrameTrim(66, 0, 480, 0);
        AwtRasterBuffer.drawHorizontalFrameTrim(0, 640, 0, (byte) 30);
        AwtRasterBuffer.drawHorizontalFrameTrim(0, 640, 40, (byte) 55);
        DecodedSpriteMetrics.drawVerticalFrameTrim(32, 460 - MatchingFieldValidator.field_o.field_d, 8, 1, 2, 1);
        AwtRasterBuffer.drawHorizontalFrameTrim(0, 640, 480 - PcmOutputWorker.field_e.field_b, (byte) 110);
        RaiderRecruitmentScreen.blendFilledRectangleWithStoredAlpha(MatchingFieldValidator.field_o.field_d, 40 + PcmOutputWorker.field_e.field_b, 170, 425, 16777215, 32, 128);
        RaiderDefinition.drawTiledPanelBorder(false, 425, 20, true, PcmOutputWorker.field_e.field_b + 40);
        RaiderRecruitmentScreen.drawInsetPanelShadow(8, 47, 172, 425, 256, 32, 8, 128);
        RaiderRecruitmentScreen.drawRecessedPanelFrame(14, 55, 161, 36);
        NormalMappedRenderTargetStack.restoreRenderTarget();
        this.initializeRecruitmentControls(65);
        PlayerDungeonProfile var3 = (PlayerDungeonProfile) null;
        RaiderTypeImageButton.updateRaiderRosterAnimations(1, (PlayerDungeonProfile) null);
        this.field_F = null;
        this.field_A = DungeonMaskArtwork.createGradientHighlightFrame(10449103, 96, 6, 96, (byte) 72);
        this.field_u = DungeonMaskArtwork.createGradientHighlightFrame(255, 96, 12, 96, (byte) 85);
        this.field_z = DungeonMaskArtwork.createGradientHighlightFrame(16711680, 96, 12, 96, (byte) -87);
        this.field_I = DungeonMaskArtwork.createGradientHighlightFrame(8454143, 96, 12, 96, (byte) -43);
        this.field_y = new FlickeringFlameEffect(205, 371, 80, 160, 16711680, 768, 249);
        this.field_D = new FlickeringFlameEffect(-ReflectionCheckRequest.field_m.field_d + 640, 371, 80, 160, 16711680, 768, 249);
        TriangleMesh.advanceTutorialForEvent(-13716, SaveChangesDialog.field_y[1], 20);
    }

    final static void readLocalDisplayNamePacket(byte param0) {
        CrossfadingMidiPcmStream.field_u = IntHashTable.field_c.readString(param0 ^ -92);
        CharSequence var2 = (CharSequence) ((Object) CrossfadingMidiPcmStream.field_u);
        ButtonSelectionGroup.field_k = ClientSocialListSupport.normalizeDisplayName(param0, var2);
    }

    private final void drawRecruitmentCosts(int param0, int param1, int param2) {
        RaiderRecruitmentScreen.drawRecessedPanelFrame(param2, param0, param1, 30);
        RaiderRecruitmentScreen.drawRecessedPanelFrame(param2, 40 + param0, 144, 30);
        int var4 = 8 + param0 + ChatMessage.field_b.field_H;
        DungeonOverviewScreen.field_v.drawString(StrongCacheEntry.field_I, param2 + 7, var4, 16777215, -1);
        DungeonOverviewScreen.field_v.drawRightAligned(Integer.toString(DungeonProfileState.field_d.field_s / 10), 133 + param2, var4, 16777215, -1);
        var4 += 40;
        int var5 = DungeonRoomType.field_s > DungeonProfileState.field_d.field_s ? 16711680 : 16777215;
        DungeonOverviewScreen.field_v.drawString(ConnectionStage.field_f, 7 + param2, var4, var5, -1);
        int var6 = DungeonRoomType.field_s / 10;
        if (DungeonRoomType.field_s % 10 != 0) {
          var6++;
        }
        DungeonOverviewScreen.field_v.drawRightAligned(Integer.toString(var6), param2 + 133, var4, var5, -1);
    }

    private final void initializeRecruitmentControls(int param0) {
        this.resetScreenWidgets();
        AccountCreationService.field_d = new ButtonSelectionGroup(true);
        SpriteAnimationPlayer.field_f = new ButtonSelectionGroup(false);
        IntroSequenceScreen.field_t = new ScrollableWidgetContainer(8, 90, 180, 382);
        DungeonFrameDrawing.field_b = ValidationStatusWidget.createLabeledMenuButton(16, 12, IntrusiveNode.field_c, ClientSocialListSupport.field_i, -107, MasteryOrbWidget.field_P);
        MouseWheelInput.field_a = ValidationStatusWidget.createLabeledMenuButton(472, 12, IntrusiveNode.field_c, ClientSocialListSupport.field_i, -76, MatchingFieldValidator.field_r.toUpperCase());
        NetworkGameClient.field_y = ValidationStatusWidget.createLabeledMenuButton((164 - ClientSocialListSupport.field_i.field_y >> 1) + 340, 376, IntrusiveNode.field_c, ClientSocialListSupport.field_i, -100, AnimatedTooltipDisplay.field_e);
        LoginCredentials.field_b = ResizableModalDialog.createGroupedImageButton(22, param0 ^ 38, 65, BoundedRandomSupport.field_c, SpriteAnimationPlayer.field_f);
        DungeonSelectionWidgets.field_a = ResizableModalDialog.createGroupedImageButton(55, 109, 65, DungeonImageButton.field_E, SpriteAnimationPlayer.field_f);
        DungeonModalDialog.field_h = ResizableModalDialog.createGroupedImageButton(86, 104, 65, DungeonConstructionBudget.field_b, SpriteAnimationPlayer.field_f);
        LoginIdentifier.field_d = ResizableModalDialog.createGroupedImageButton(117, 87, 65, ProxyAuthenticationRequiredException.field_d, SpriteAnimationPlayer.field_f);
        MenuFrameState.field_f = ResizableModalDialog.createGroupedImageButton(148, param0 + 54, param0, DungeonConfirmationDialog.field_o, SpriteAnimationPlayer.field_f);
        this.field_p.addFirst(IntroSequenceScreen.field_t, false);
        this.field_p.addFirst(DungeonFrameDrawing.field_b, false);
        this.field_p.addFirst(MouseWheelInput.field_a, false);
        this.field_p.addFirst(NetworkGameClient.field_y, false);
        this.field_p.addFirst(LoginCredentials.field_b, false);
        this.field_p.addFirst(DungeonSelectionWidgets.field_a, false);
        this.field_p.addFirst(DungeonModalDialog.field_h, false);
        this.field_p.addFirst(LoginIdentifier.field_d, false);
        this.field_p.addFirst(MenuFrameState.field_f, false);
        this.buildRecruitmentOptions(-122);
        this.field_G = 0;
        this.field_E = false;
        SpriteAnimationPlayer.field_f.selectButton(LoginCredentials.field_b, -256);
        this.sortRaiderRecruitmentOptions(0, 0);
        this.field_q = new AnimatedTooltipDisplay(262, 412, 280, 56);
        this.field_q.displayFormattedTooltipText(true, IndexedParticleEmitter.field_h, (byte) 91, IntegerListNode.field_m, 16777215);
        LoginCredentials.field_b.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip(StandardContentDialog.substituteIndexedPlaceholders(new String[]{ValidationStatusWidget.field_U}, DungeonGridDimensions.field_c, 30496)));
        DungeonSelectionWidgets.field_a.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip(StandardContentDialog.substituteIndexedPlaceholders(new String[]{SpriteFrameSkin.field_d}, DungeonGridDimensions.field_c, 30496)));
        DungeonModalDialog.field_h.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip(StandardContentDialog.substituteIndexedPlaceholders(new String[]{IntrusiveDequeCursor.field_c}, DungeonGridDimensions.field_c, param0 ^ 30561)));
        LoginIdentifier.field_d.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip(StandardContentDialog.substituteIndexedPlaceholders(new String[]{RaidRankingsRequest.field_n}, DungeonGridDimensions.field_c, 30496)));
        MenuFrameState.field_f.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip(StandardContentDialog.substituteIndexedPlaceholders(new String[]{QuickChatPhraseDefinition.field_x}, DungeonGridDimensions.field_c, 30496)));
        MouseWheelInput.field_a.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip((String) null, RaidRankingsRequest.field_o, ProgressMessageDialog.field_Lb));
        DungeonFrameDrawing.field_b.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip((String) null, IntroSequenceScreen.field_u, DraggableWidgetContainer.field_M));
        this.selectStableSlot((byte) -112, -1);
    }

    private final void drawStableRaiderPortraits(int param0) {
        int var3 = 0;
        int var4 = 0;
        int var2;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        var9 = DungeonAssault.field_K;
        var2 = param0;
        for (var3 = 0; 2 > var3; var3++) {
          for (var4 = 0; var4 < 4; var4++) {
            var5 = 195 + 102 * var4;
            var6 = 104 * var3 + 60;
            if (null != SocketConnector.field_i[var2]) {
              SocketConnector.field_i[var2].field_b.drawAnimation(86, var6 + 5, (byte) 102, 5 + var5, 86);
              RaiderRecruitmentScreen.drawRaiderStatusIndicators(var5 + 96, 96 + var6, 3, SocketConnector.field_i[var2], 0);
            }
            var7 = (int)((ProceduralTextureGenerator.sampleOctaveNoise2D(RaidActionResult.field_a, var2 * 10273, 0.015625) + 2.0) * 64.0);
            if (var7 < 0) {
              var7 = 0;
            }
            if (this.field_C != var2) {
              if (var2 != this.field_t) {
                if (SocketConnector.field_i[var2] != DungeonProfileState.field_d.field_a[var2]) {
                  var8 = (int)((1.0 + Math.cos((double)((float)RaidActionResult.field_a / 20.0f))) * 64.0) + 128;
                  this.field_I.drawAdditive(var5, var6, var8);
                }
              } else {
                this.field_A.drawAdditive(var5, var6, 64);
                this.field_u.drawAdditive(var5, var6, var7);
              }
            } else {
              this.field_z.drawAdditive(var5, var6, var7);
            }
            if (var2 != 7) {
              var2++;
              continue;
            }
            break;
          }
        }
    }

    private final void leaveStableOrPromptToSave(byte param0, boolean param1) {
        int var3 = 0;
        int var5 = DungeonAssault.field_K;
        int var3Lifetime1;
        for (var3 = 0; var3 < 8; var3++) {
          if (SocketConnector.field_i[var3] != DungeonProfileState.field_d.field_a[var3]) {
            break;
          }
        }
        if (var3 != 8) {
          this.field_b = (DungeonModalDialog) ((Object) new SaveChangesDialog(TextLinkRenderer.field_h, StrongCacheEntry.field_F));
          return;
        }
        if (ByteArrayPoolSupport.field_g &&
          DungeonProfileState.field_d.field_K == 0) {
          for (var3Lifetime1 = 0; var3Lifetime1 < 8; var3Lifetime1++) {
            if (null != DungeonProfileState.field_d.field_a[var3Lifetime1]) {
              break;
            }
          }
          if (var3Lifetime1 == 8) {
            TextTemplateVariables.showTutorialStep(80, 21);
            return;
          }
          DungeonImageButton.switchDungeonScreen(RaidPresentationResources.field_Hb, 0, 2, param1);
          return;
        }
        int var4 = -29 / ((3 - param0) / 59);
        DungeonImageButton.switchDungeonScreen(RaidPresentationResources.field_Hb, 0, RaidPresentationResources.field_Hb, param1);
    }

    public static void clearStaticReferences(int param0) {
        field_s = null;
        field_x = null;
        field_J = null;
        field_v = null;
        field_r = null;
        field_w = null;
        if (param0 != -2431) {
          field_x = (TexturedTitleSprite) null;
        }
    }

    private final void sortRaiderRecruitmentOptions(int param0, int param1) {
        int var6 = 0;
        boolean stackIn_49_1 = false;
        int[] var3;
        int var4;
        RaiderTypeImageButton[] var5;
        RaiderTypeImageButton var7;
        int var8;
        int[] var9;
        int[] var10;
        int[] var11;
        int[] var12;
        int[] var13;
        int var4Lifetime1;
        int var4Lifetime2;
        int[] var9Lifetime1;
        int[] var13Lifetime1;
        var8 = DungeonAssault.field_K;
        var13 = new int[RaiderTypeDefinitions.field_b.length];
        var11 = var13;
        var9 = var11;
        var12 = var9;
        var10 = var12;
        var3 = var10;
        var4 = param0;
        if (var4 == 0) {
          var9Lifetime1 = var12;
          var12 = var10;
          var13Lifetime1 = var11;
          for (var4 = 0; var4 < var12.length; var4++) {
            if (null != RaiderTypeDefinitions.field_b[var4]) {
              var3[var4] = RaiderTypeDefinitions.field_b[var4].field_B;
            }
          }
        } else if (var4 == 1) {
          var9Lifetime1 = var12;
          var12 = var10;
          var13Lifetime1 = var11;
          for (var4 = 0; var13Lifetime1.length > var4; var4++) {
            if (RaiderTypeDefinitions.field_b[var4] != null) {
              var9Lifetime1[var4] = RaiderTypeDefinitions.field_b[var4].field_m;
            }
          }
        } else if (2 == var4) {
          var9Lifetime1 = var12;
          var12 = var10;
          var13Lifetime1 = var11;
          for (var4 = 0; var12.length > var4; var4++) {
            if (RaiderTypeDefinitions.field_b[var4] != null) {
              var3[var4] = RaiderTypeDefinitions.field_b[var4].field_r;
            }
          }
        } else if (var4 == 5) {
          var9Lifetime1 = var12;
          var12 = var10;
          var13Lifetime1 = var11;
          for (var4 = 0; var4 < var12.length; var4++) {
            if (RaiderTypeDefinitions.field_b[var4] != null) {
              var3[var4] = RaiderTypeDefinitions.field_b[var4].field_b;
            }
          }
        } else {
          if (var4 == 6) {
            var9Lifetime1 = var12;
            var12 = var10;
            var13Lifetime1 = var11;
            for (var4 = 0; var12.length > var4; var4++) {
              if (null != RaiderTypeDefinitions.field_b[var4]) {
                var3[var4] = RaiderTypeDefinitions.field_b[var4].field_o;
              }
            }
          }
        }
        if (this.field_G != param0) {
          this.field_E = false;
        } else {
          stackIn_49_1 = !(this.field_E);
          this.field_E = stackIn_49_1;
        }
        this.field_G = param0;
        if (!this.field_E) {
          for (var4Lifetime1 = 0; var12.length > var4Lifetime1; var4Lifetime1++) {
            var3[var4Lifetime1] = -var12[var4Lifetime1];
          }
        }
        if (SaveChangesDialog.field_y != null) {
          EmailFormatValidator.field_r = (RaiderTypeImageButton[]) ((Object) SaveChangesDialog.field_y.clone());
          CurrentRaidView.sortObjectsByParallelKeys(EmailFormatValidator.field_r, -88, var12);
        }
        IntroSequenceScreen.field_t.field_J = null;
        IntroSequenceScreen.field_t.scrollToTop(true);
        var4Lifetime2 = param1;
        var5 = EmailFormatValidator.field_r;
        for (var6 = 0; var5.length > var6; var6++) {
          var7 = var5[var6];
          if (var7 != null) {
            var7.moveWidgetTo(10, var4Lifetime2, (byte) 4);
            var4Lifetime2 = var4Lifetime2 + (8 + var7.field_x);
            IntroSequenceScreen.field_t.addChildWidget(var7, (byte) -78);
          }
        }
    }

    private final void reloadRecruitmentRoster(int param0) {
        int var2 = 0;
        int var4;
        SpriteAnimation stackIn_10_0 = null;
        SpriteAnimation var3;
        var4 = DungeonAssault.field_K;
        if (param0 != 1793) {
          this.field_t = 120;
        }
        for (var2 = 0; var2 < 8; var2++) {
          SocketConnector.field_i[var2] = DungeonProfileState.field_d.field_a[var2];
          if (null != SocketConnector.field_i[var2]) {
            if (SocketConnector.field_i[var2].field_p == 255) {
              stackIn_10_0 = TextTemplateBinding.field_c;
            } else {
              stackIn_10_0 = SocketConnector.field_i[var2].field_n.field_e;
            }
            var3 = stackIn_10_0;
            SocketConnector.field_i[var2].field_b = new SpriteAnimationPlayer(var3);
          }
        }
        NodeHashTableIterator.recalculateRaiderRecruitmentCost((byte) -36);
    }

    private final void drawStableSlotFrames(int param0) {
        int var3 = 0;
        int var2;
        int var4;
        int var8;
        int var5;
        int var6;
        int var7;
        var8 = DungeonAssault.field_K;
        if (param0 >= -100) {
          field_w = (TriangleMesh[]) null;
        }
        var2 = 0;
        for (var3 = 0; var3 < 2; var3++) {
          var4 = 0;
          while (4 > var4) {
            var5 = 195 + 102 * var4;
            var6 = 60 + 104 * var3;
            SoftwareRasterizer.drawRectangleOutline(var5, var6, 96, 96, 0);
            var7 = 0;
            SoftwareRasterizer.fillRectangle(var5 + 4, 4 + var6, 88, 88, var7);
            ClientSecureRandomState.drawBeveledPanelBorder(4, 88, (byte) 108, var5 + 4, 88, DialogMessagePane.field_S, 4 + var6);
            if (7 != var2) {
              var4++;
              var2++;
              continue;
            }
            break;
          }
        }
    }

    private final void selectStableSlot(byte param0, int param1) {
        Object var3;
        RaiderDefinition var4;
        int var5;
        var5 = DungeonAssault.field_K;
        this.field_C = param1;
        if (param0 != -112) {
          return;
        }
        var3 = null;
        if (this.field_C != -1) {
          var3 = SocketConnector.field_i[this.field_C];
        }
        if (var3 == null) {
          DungeonMusicAndMenuResources.updateTextButtonArtwork(NetworkGameClient.field_y, AnimatedTooltipDisplay.field_e, IntrusiveNode.field_c, 13195, ClientSocialListSupport.field_i);
          NetworkGameClient.field_y.field_w = false;
        } else {
          var4 = ((Raider) (var3)).field_n;
          if (255 != ((Raider) (var3)).field_p) {
            if (var4.field_m <= ((Raider) (var3)).field_e &&
              ((Raider) (var3)).field_g >= var4.field_r &&
              ((Raider) (var3)).field_f >= var4.field_b &&
              ((Raider) (var3)).field_k >= var4.field_o) {
              DungeonMusicAndMenuResources.updateTextButtonArtwork(NetworkGameClient.field_y, AnimatedTooltipDisplay.field_e, IntrusiveNode.field_c, 13195, ClientSocialListSupport.field_i);
              NetworkGameClient.field_y.field_w = false;
              return;
            }
            DungeonMusicAndMenuResources.updateTextButtonArtwork(NetworkGameClient.field_y, MenuSelectionInput.field_e, IntrusiveNode.field_c, 13195, ClientSocialListSupport.field_i);
            NetworkGameClient.field_y.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip((String) null, StandardContentDialog.substituteIndexedPlaceholders(new String[]{var4.field_F.toUpperCase(), DungeonRoomDefinitions.formatSignedTenths(FrameTimer.getRaiderRecruitmentCost(-1704798751, var4), (byte) -111)}, RaidMusicPlayback.field_c, 30496), (String) null));
            NetworkGameClient.field_y.field_w = true;
          } else {
            DungeonMusicAndMenuResources.updateTextButtonArtwork(NetworkGameClient.field_y, AnimatedTooltipDisplay.field_e, IntrusiveNode.field_c, 13195, ClientSocialListSupport.field_i);
            NetworkGameClient.field_y.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip((String) null, StandardContentDialog.substituteIndexedPlaceholders(new String[]{var4.field_F.toUpperCase(), DungeonRoomDefinitions.formatSignedTenths(FrameTimer.getRaiderRecruitmentCost(-1704798751, var4), (byte) -102)}, PlainTextTooltip.field_g, 30496), (String) null));
            NetworkGameClient.field_y.field_w = true;
          }
        }
        return;
    }

    private final void buildRecruitmentOptions(int param0) {
        int var3 = 0;
        int var2;
        RaiderDefinition var4;
        int var6;
        RaiderTypeImageButton var5;
        var6 = DungeonAssault.field_K;
        if (param0 > -119) {
          this.drawRecruitmentCosts(-128, -72, -101);
        }
        SaveChangesDialog.field_y = new RaiderTypeImageButton[RaiderTypeDefinitions.field_b.length];
        var2 = 0;
        for (var3 = 0; RaiderTypeDefinitions.field_b.length > var3; var3++) {
          var4 = RaiderTypeDefinitions.field_b[var3];
          if (var4 != null &&
            var4.field_x != -1 &&
            null != var4.field_F &&
            var4.field_c <= DungeonProfileState.field_d.field_m) {
            var5 = new RaiderTypeImageButton(10, var2, var4);
            var2 = var2 + (10 + var5.field_x);
            SaveChangesDialog.field_y[var3] = var5;
            var5.field_n = (DungeonTooltip) ((Object) new RaiderDetailsTooltip(var4));
            AccountCreationService.field_d.addButtonToGroup((DungeonImageButton) (var5), (byte) -20);
          }
        }
    }

    final void updateScreen(boolean param0) {
        int var3 = 0;
        int var5;
        Raider[] var2;
        Raider var4;
        Raider[] var6;
        SaveChangesDialog var7;
        var5 = DungeonAssault.field_K;
        super.updateScreen(param0);
        if (AccountNameAvailabilityValidator.field_s) {
          return;
        }
        if (!param0) {
          return;
        }
        while (ProxySocketConnector.pollKeyboardEvent((byte) 47)) {
          if (13 == ProgressUpdateRequest.field_t) {
            this.leaveStableOrPromptToSave((byte) -61, false);
            continue;
          }
          super.handleScreenKeyPress();
        }
        this.updateHoveredStableSlot(-24900);
        if (this.field_b != null &&
          this.field_b.field_d) {
          var7 = (SaveChangesDialog) (this.field_b);
          if (var7.field_u) {
            this.saveRaiderRecruitment(true);
          } else {
            this.reloadRecruitmentRoster(1793);
          }
          this.field_b.disposeDialogWidgets(-127);
          this.field_b = null;
          DungeonImageButton.switchDungeonScreen(RaidPresentationResources.field_Hb, 0, RaidPresentationResources.field_Hb, false);
        }
        if (ByteArrayPoolSupport.field_g) {
          ArchiveLoadStep.updateTutorialPanelPositionAndButtons(0);
        }
        var6 = SocketConnector.field_i;
        var2 = var6;
        for (var3 = 0; var6.length > var3; var3++) {
          var4 = var6[var3];
          if (var4 != null) {
            var4.field_b.advanceAnimation((byte) 109, 20);
          }
        }
        if (this.field_F != null) {
          this.field_F.advanceAnimation((byte) 109, 20);
        }
        return;
    }

    RaiderRecruitmentScreen() {
        this.field_B = new TexturedTitleSprite(IntrusiveNode.field_c, IndexedParticleEmitter.field_h, RegistrationAgreementPane.field_M);
        TexturedTitleSprite discarded$0 = new TexturedTitleSprite(DungeonOverviewScreen.field_v, AchievementSubmission.field_m.toUpperCase(), RegistrationAgreementPane.field_M);
    }

    static {
        int var1 = 0;
        int var2 = 0;
        int var0;
        field_J = new int[256];
        field_r = new int[128];
        field_s = "Spectre";
        for (var1 = 0; var1 < 256; var1++) {
          var0 = var1;
          for (var2 = 0; var2 < 8; var2++) {
            if ((var0 & 1) == 1) {
              var0 = -306674912 ^ var0 >>> 1;
            } else {
              var0 = var0 >>> 1;
            }
          }
          field_J[var1] = var0;
        }
        field_v = "Chaos Champion";
    }
}
