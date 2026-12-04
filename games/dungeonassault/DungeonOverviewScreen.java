/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DungeonOverviewScreen extends DungeonAssaultScreen {
    private FlickeringFlameEffect field_r;
    static String field_u;
    private MenuSelectionInput field_w;
    private TexturedTitleSprite[] field_s;
    private FlickeringFlameEffect field_t;
    static BinaryBitmapFont field_v;

    private final void drawProfileTitleSelection(int param0) {
        int var2;
        int var3;
        String var4;
        String var5;
        int var6;
        int var7;
        int var8_int;
        String var8;
        String var9;
        int var10;
        int[] var11;
        String var12;
        int var8_intLifetime1;
        var10 = DungeonAssault.field_K;
        if (param0 > -20) {
          this.processOverviewPointerInput((byte) 115);
        }
        var2 = 241;
        field_v.drawCentred(LoginRequestType.field_a, 213, var2, 16777215, -1);
        var3 = DungeonProfileState.field_d.field_w;
        if (null != DungeonGridAndButtonResources.field_d.field_l) {
          var3 = ((Integer) (DungeonGridAndButtonResources.field_d.field_l.field_u)).intValue();
        }
        regionExit1: {
          var11 = (int[]) null;
          if (DungeonSoundEffectPlayback.hasEarnedTitle(FrameTimer.field_c, (int[]) null, var3, DungeonProfileState.field_d, true)) {
            var12 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{CombatState.formatPlayerNameWithTitle((byte) 66, DungeonProfileState.field_d.field_w, CrossfadingMidiPcmStream.field_u)}, DungeonAssault.field_G, 30496);
            ChatMessage.field_b.drawParagraph(var12, 70, 338, 270, 180, 16760960, -1, 1, 0, ChatMessage.field_b.field_H + ChatMessage.field_b.field_E);
            if (var10 == 0) {
              break regionExit1;
            }
          }
          var4 = DungeonGridDimensions.applyDefaultTextColor((byte) -15, 16760960, CombatState.formatPlayerNameWithTitle((byte) 66, var3, CrossfadingMidiPcmStream.field_u));
          var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{var4}, CheckboxRenderer.field_e, 30496);
          var6 = 127 & var3;
          if (VolumeAdjustedMusicTrack.field_a > var6) {
            regionExit2: {
              if (var6 < RoomConstructionOptionWidget.field_R) {
                if (WidgetTreeNode.field_z <= var6) {
                  var7 = -WidgetTreeNode.field_z + var6;
                  if (ArchiveLoadStep.field_n.length > var7) {
                    var8_int = ArchiveLoadStep.field_n[var7];
                    var9 = DungeonGridDimensions.applyDefaultTextColor((byte) 6, 16760960, FindDragonDialog.field_o[var8_int]);
                    var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{var9, var4}, TextLayout.field_c, 30496);
                  }
                  if (var10 == 0) {
                    break regionExit2;
                  }
                }
                if (TutorialMessagePage.field_d > var6) {
                  if (MeshPriorityBucketSupport.field_a <= var6) {
                    var7 = -MeshPriorityBucketSupport.field_a + var6;
                    if (var7 < Raider.field_m.length) {
                      var8_intLifetime1 = Raider.field_m[var7];
                      var9 = DungeonGridDimensions.applyDefaultTextColor((byte) -128, 16760960, Integer.toString(var8_intLifetime1));
                      if (1 != var8_intLifetime1) {
                        var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{var9, var4}, WeightedCacheEntry.field_y, 30496);
                        if (var10 != 0) {
                          var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{var9, var4}, AsyncUrlDownload.field_c, 30496);
                        }
                      } else {
                        var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{var9, var4}, AsyncUrlDownload.field_c, 30496);
                      }
                    }
                    if (var10 == 0) {
                      break regionExit2;
                    }
                  }
                  if (!(PackedBitSet.field_a > var6)) {
                    var7 = -PackedBitSet.field_a + var6;
                    if (var7 < Bzip2State.field_p.length) {
                      var8_intLifetime1 = Bzip2State.field_p[var7];
                      var9 = DungeonGridDimensions.applyDefaultTextColor((byte) -125, 16760960, Integer.toString(var8_intLifetime1));
                      if (var8_intLifetime1 == 1) {
                        var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{var9, var4}, MatchingFieldValidator.field_m, 30496);
                        if (var10 != 0) {
                          var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{var9, var4}, ScreenWipeTransition.field_i, 30496);
                        }
                      } else {
                        var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{var9, var4}, ScreenWipeTransition.field_i, 30496);
                      }
                    }
                    if (var10 != 0) {
                      var7 = var6 - TutorialMessagePage.field_d;
                      if (var7 < TextHotspotBounds.field_s.length) {
                        var8_intLifetime1 = TextHotspotBounds.field_s[var7];
                        var9 = DungeonGridDimensions.applyDefaultTextColor((byte) 91, 16760960, Integer.toString(var8_intLifetime1));
                        var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{var9, var4}, DungeonRoomType.field_f, 30496);
                      }
                      var7 = -RoomConstructionOptionWidget.field_R + var6;
                      if (var7 < SecondaryNodeDequeIterator.field_j.length) {
                        var8 = DungeonGridDimensions.applyDefaultTextColor((byte) 115, 16760960, EmailValidationError.field_d[var7]);
                        var9 = DungeonGridDimensions.applyDefaultTextColor((byte) 115, 16760960, KeyboardEventState.field_b[var7]);
                        var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{var9, var8, var4}, GzipDecompressor.field_b, 30496);
                      }
                    }
                  }
                } else {
                  var7 = var6 - TutorialMessagePage.field_d;
                  if (var7 < TextHotspotBounds.field_s.length) {
                    var8_intLifetime1 = TextHotspotBounds.field_s[var7];
                    var9 = DungeonGridDimensions.applyDefaultTextColor((byte) 91, 16760960, Integer.toString(var8_intLifetime1));
                    var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{var9, var4}, DungeonRoomType.field_f, 30496);
                  }
                  if (var10 != 0) {
                    var7 = -RoomConstructionOptionWidget.field_R + var6;
                    if (var7 < SecondaryNodeDequeIterator.field_j.length) {
                      var8 = DungeonGridDimensions.applyDefaultTextColor((byte) 115, 16760960, EmailValidationError.field_d[var7]);
                      var9 = DungeonGridDimensions.applyDefaultTextColor((byte) 115, 16760960, KeyboardEventState.field_b[var7]);
                      var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{var9, var8, var4}, GzipDecompressor.field_b, 30496);
                    }
                  }
                }
              } else {
                var7 = -RoomConstructionOptionWidget.field_R + var6;
                if (var7 < SecondaryNodeDequeIterator.field_j.length) {
                  var8 = DungeonGridDimensions.applyDefaultTextColor((byte) 115, 16760960, EmailValidationError.field_d[var7]);
                  var9 = DungeonGridDimensions.applyDefaultTextColor((byte) 115, 16760960, KeyboardEventState.field_b[var7]);
                  var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{var9, var8, var4}, GzipDecompressor.field_b, 30496);
                }
              }
            }
            ChatMessage.field_b.drawParagraph(var5, 75, 338, 260, 180, 8421504, -1, 1, 0, ChatMessage.field_b.field_E + ChatMessage.field_b.field_H);
          } else {
            ChatMessage.field_b.drawParagraph(var5, 75, 338, 260, 180, 8421504, -1, 1, 0, ChatMessage.field_b.field_E + ChatMessage.field_b.field_H);
          }
        }
    }

    private final void cacheHighlightedOverviewLabel(int param0, byte param1) {
        int var3 = TextLineMetrics.field_f[3][param0];
        String var4 = this.getOverviewMenuLabel(var3, 0);
        int var5 = IntrusiveNode.field_c.stringWidth(var4);
        int var6 = IntrusiveNode.field_c.field_E + IntrusiveNode.field_c.field_H;
        RgbSprite var7 = new RgbSprite(var5, var6);
        NormalMappedRenderTargetStack.pushColorRenderTarget(var7);
        IntrusiveNode.field_c.drawString(var4, 0, IntrusiveNode.field_c.field_H, 16760960, -1);
        NormalMappedRenderTargetStack.restoreRenderTarget();
        if (param1 != -121) {
          DungeonOverviewScreen.clearStaticReferences((byte) 98);
        }
        ConfirmedEmailAvailabilityValidator.field_r = CheckboxWidget.createColoredSpriteOutline(8, var7, 16760960, (byte) 109);
        DiskArchiveRequest.field_F = CheckboxWidget.createColoredSpriteOutline(16, var7, 6307840, (byte) -111);
        QuickChatPhraseDefinition.field_y = param0;
    }

    private final void drawOverviewMenuLabel(boolean param0, int param1, int param2) {
        int var4;
        String var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int[] var12;
        int var13;
        if (param2 <= 69) {
          this.constructMasteryOrb((byte) 8, 36);
        }
        var4 = TextLineMetrics.field_f[3][param1];
        var5 = this.getOverviewMenuLabel(var4, 0);
        var6 = IntrusiveNode.field_c.stringWidth(var5);
        var7 = RichTextWidget.getMenuOptionLeft(param1, 3, false);
        var8 = RaidPartySelectionState.getMenuChoiceWidth(param1, 380, 3);
        var9 = DungeonSoundEffectPlayback.getMenuOptionTop(3, (byte) 101, param1);
        var10 = -var6 + (var7 + var8) >> 1;
        if (!SocialListConnectionState.isSpecialMenuOption(97, var4)) {
          var9 += 4;
        }
        var11 = ClientSecureRandomState.isDungeonOverviewActionEnabled(15204376, var4) ? 1 : 0;
        if (!param0) {
          if (var11 != 0) {
            var12 = MasteryOrbTheme.field_c;
          } else {
            var12 = TexturedTitleSprite.field_k;
          }
        } else {
          if (var11 == 0) {
            var12 = MidiPcmStream.field_E;
          } else {
            var12 = RotatedInterfaceArtwork.field_b;
          }
        }
        regionExit1: {
          if (var11 == 0) {
            if (MusicPatchEnvelope.field_k) {
              if (var4 != 22) {
                break regionExit1;
              }
            } else {
              if (23 != var4) {
                break regionExit1;
              }
            }
            var12 = DungeonGridAndButtonResources.field_c;
          }
        }
        if (null == this.field_s[param1] ||
          this.field_s[param1].field_f != var5 ||
          this.field_s[param1].field_h != var12) {
          this.field_s[param1] = new TexturedTitleSprite(IntrusiveNode.field_c, var5, var12);
        }
        this.field_s[param1].drawAt(var9, 32, var10);
        if (var4 == 22 &&
          AchievementSubmission.field_o[0] > DungeonProfileState.field_d.field_m) {
          RaiderSelectionWidget.field_T.draw(-20 + var10, IntrusiveNode.field_c.field_H + var9 - 15);
        }
        if (param0) {
          if (param1 != QuickChatPhraseDefinition.field_y) {
            this.cacheHighlightedOverviewLabel(param1, (byte) -121);
          }
          ConfirmedEmailAvailabilityValidator.field_r.drawAdditive(var10, var9, 64);
          var13 = (int)((1.0 + ProceduralTextureGenerator.sampleOctaveNoise1D(RaidActionResult.field_a)) * 128.0);
          if (var13 < 0) {
            var13 = 0;
          }
          if (var13 > 256) {
            var13 = 256;
          }
          DiskArchiveRequest.field_F.drawAdditive(var10, var9, var13);
        }
    }

    final void releaseScreenResources() {
        super.releaseScreenResources();
        this.field_s = null;
    }

    final void updateScreen(boolean param0) {
        int stackIn_35_0 = 0;
        MultiStateSpriteButton stackIn_39_0 = null;
        boolean stackIn_40_1 = false;
        GlowingOrbAnimation[] var2 = null;
        int var2_int = 0;
        MultiStateSpriteButton var2_ref = null;
        int var3 = 0;
        GlowingOrbAnimation var4_ref_bf = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int[] var7 = null;
        GlowingOrbAnimation[] var8 = null;
        DungeonConfirmationDialog var9 = null;
        int var2_intLifetime1;
        int var3Lifetime1;
        var6 = DungeonAssault.field_K;
        super.updateScreen(param0);
        var8 = SpriteAnimationPlayer.field_l;
        var2 = var8;
        var3 = 0;
        scanLoop1: while (true) {
          boolean decompiledFrameRemainder0 = true;
          if (var8.length > var3) {
            var4_ref_bf = var8[var3];
            var4_ref_bf.advanceOrbParticles(-87);
            var3++;
            if (var6 == 0) {
              continue;
            }
          } else {
            if (AccountNameAvailabilityValidator.field_s) {
              decompiledFrameRemainder0 = !(param0);
              if (decompiledFrameRemainder0) {
                this.processOverviewPointerInput((byte) -50);
              }
            } else {
              this.processOverviewPointerInput((byte) -50);
            }
          }
          if (decompiledFrameRemainder0) {
            if (DefaultTextWidgetRenderer.field_s != null &&
              DefaultTextWidgetRenderer.field_s.field_u instanceof Integer) {
              var2_int = ((Integer) (DefaultTextWidgetRenderer.field_s.field_u)).intValue();
              var7 = (int[]) null;
              if (DungeonSoundEffectPlayback.hasEarnedTitle(FrameTimer.field_c, (int[]) null, var2_int, DungeonProfileState.field_d, true)) {
                DungeonProfileState.field_d.field_w = var2_int;
                DungeonRoomType.field_B.writeCipheredByte((byte) -106, 59);
                DungeonRoomType.field_B.writeByte(6, var2_int);
              }
            }
            while (ProxySocketConnector.pollKeyboardEvent((byte) 47)) {
              this.handleScreenKeyPress();
              if (var6 != 0) {
                break scanLoop1;
              }
            }
          }
          if (this.field_b != null &&
            this.field_b.field_d) {
            if (this.field_b instanceof DungeonConfirmationDialog) {
              var9 = (DungeonConfirmationDialog) (this.field_b);
              if (var9.field_r) {
                this.constructMasteryOrb((byte) 111, var9.field_u);
              }
            }
            this.field_b.disposeDialogWidgets(-123);
            this.field_b = null;
          }
          break;
        }
        if (null != MidiNoteMask.field_j.field_l) {
          var2_intLifetime1 = ((MasteryOrbWidget) (MidiNoteMask.field_j.field_l)).field_O;
          var3Lifetime1 = DungeonProfileState.field_d.field_J[var2_intLifetime1] + DungeonProfileState.field_d.field_F[var2_intLifetime1];
          var4 = (var3Lifetime1 * 1 + 10) * AchievementScreenEffects.field_g[var2_intLifetime1] / 10;
          if (FixedPointVector3.usesStandardClientDisplay(false)) {
            if (var3Lifetime1 >= 5) {
              stackIn_35_0 = (AchievementIconEntry.field_m[var2_intLifetime1]) ? 1 : 0;
            } else {
              stackIn_35_0 = 0;
            }
          } else {
            stackIn_35_0 = 0;
          }
          var5 = stackIn_35_0;
          ContentTransitionDialog.field_mb.field_D = KeyboardInput.field_e.field_N;
          stackIn_39_0 = ContentTransitionDialog.field_mb;
          stackIn_40_1 = (ContentTransitionDialog.field_mb.field_D) && (var5 == 0) && (var4 <= DungeonProfileState.field_d.field_s);
          stackIn_39_0.field_w = stackIn_40_1;
          if (var6 == 0) {
            return;
          }
        }
        ContentTransitionDialog.field_mb.field_w = false;
        var2_ref = ContentTransitionDialog.field_mb;
        var2_ref.field_D = false;
        return;
    }

    private final String getOverviewMenuLabel(int param0, int param1) {
        String var3;
        if (param1 != 0) {
          this.drawMasteryOrbDetails(false);
        }
        var3 = DualLinkNode.field_m[param0];
        if (param0 == 10 && (PacketBuffer.field_p == 0 ||
          Bzip2State.field_z == 0 ||
          12 == PacketBuffer.field_p ||
          Bzip2State.field_z == 12 ||
          PacketBuffer.field_p == 1 ||
          Bzip2State.field_z == 1)) {
          var3 = DualLinkNode.field_m[9];
        }
        return var3;
    }

    private final void drawOverviewOptionFrame(int param0, int param1) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        var3 = TextLineMetrics.field_f[3][param1];
        var4 = RichTextWidget.getMenuOptionLeft(param1, 3, false);
        var5 = RaidPartySelectionState.getMenuChoiceWidth(param1, 380, 3);
        if (param0 < 60) {
          this.processOverviewPointerInput((byte) -57);
        }
        var6 = DungeonSoundEffectPlayback.getMenuOptionTop(3, (byte) 110, param1);
        var7 = ImageProducerRasterBuffer.getMenuOptionWidth(param1, 3, -114);
        if (SocialListConnectionState.isSpecialMenuOption(76, var3)) {
          SoftwareRasterizer.drawRectangleOutline(-4 + var4, -6 + var6, 8 + var5 - var4, var7 + 8, 0);
          DungeonOverviewScreen.blendFilledRectangleWithStoredAlpha(var4, var6 - 2, var5 - var4, var7, 8421504, 128, 128);
          ClientSecureRandomState.drawBeveledPanelBorder(4, var5 - var4, (byte) 108, var4, var7, DialogMessagePane.field_S, var6 - 2);
          DungeonOverviewScreen.drawInsetPanelShadow(var4, -2 + var6, var5 - var4, var7, 224, 64, 3, 128);
          if (DungeonAssault.field_K != 0) {
            MusicPatchEnvelope.field_j.draw(-MusicPatchEnvelope.field_j.field_y + (var4 + var5) >> 1, var6);
            var6 += 4;
          }
        } else {
          MusicPatchEnvelope.field_j.draw(-MusicPatchEnvelope.field_j.field_y + (var4 + var5) >> 1, var6);
          var6 += 4;
        }
    }

    private final void initializeOverviewControls(byte param0) {
        int stackIn_5_0 = 0;
        boolean stackIn_6_0 = false;
        int stackIn_10_0 = 0;
        int stackIn_16_0 = 0;
        boolean stackIn_17_0 = false;
        int stackIn_24_0 = 0;
        int stackIn_29_0 = 0;
        boolean stackIn_30_0 = false;
        int stackIn_36_0 = 0;
        int stackIn_41_0 = 0;
        boolean stackIn_42_0 = false;
        int stackIn_49_0 = 0;
        int stackIn_54_0 = 0;
        boolean stackOut_5_0;
        boolean stackOut_16_0;
        boolean stackOut_29_0;
        boolean stackOut_41_0;
        int var2 = 0;
        int var3 = 0;
        int var5_int = 0;
        ScrollableWidgetContainer var5 = null;
        int var6_int = 0;
        MultiStateSpriteButton var6 = null;
        int var7 = 0;
        int var8 = 0;
        MasteryOrbWidget var9 = null;
        int var10 = 0;
        int[] var11 = null;
        int[] var12 = null;
        int[] var13 = null;
        int[] var14 = null;
        int[] var15 = null;
        DungeonImageButton var16 = null;
        DungeonImageButton var17 = null;
        DungeonImageButton var18 = null;
        DungeonImageButton var19 = null;
        DungeonImageButton var20 = null;
        DungeonImageButton var21 = null;
        DungeonImageButton var22 = null;
        DungeonImageButton var23 = null;
        DungeonImageButton var24 = null;
        DungeonImageButton var25 = null;
        DungeonImageButton var26 = null;
        int var3Lifetime1;
        int var5_intLifetime1;
        int var5_intLifetime2;
        int var5_intLifetime3;
        int var6_intLifetime1;
        int var6_intLifetime2;
        int var6_intLifetime3;
        int var6_intLifetime4;
        int var7Lifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        int var7Lifetime4;
        int var7Lifetime5;
        var10 = DungeonAssault.field_K;
        var2 = 241;
        this.resetScreenWidgets();
        var3 = 0;
        DungeonGridAndButtonResources.field_d = new ButtonSelectionGroup(true);
        SpriteAnimation.field_o = new ScrollableWidgetContainer(90, var2 + 7, 250, -var2 + 328);
        this.field_p.addFirst(SpriteAnimation.field_o, false);
        var16 = this.createPlayerTitleOptionButton(var3, -1, -111, true);
        var3 = var3 + (var16.field_x + 3);
        var5_int = 0;
        boolean decompiledNaturalLoopExit1 = false;
        while (!(decompiledNaturalLoopExit1 = (!(ArchiveLoadStep.field_n.length > var5_int)))) {
          var6_int = WidgetTreeNode.field_z + var5_int;
          var11 = (int[]) null;
          stackIn_5_0 = (!DungeonSoundEffectPlayback.hasEarnedTitle(FrameTimer.field_c, (int[]) null, var6_int, DungeonProfileState.field_d, true)) ? 0 : 1;
          var7 = stackIn_5_0;
          var17 = this.createPlayerTitleOptionButton(var3, var6_int, 32, var7 != 0);
          var3 = var3 + (3 + var17.field_x);
          stackOut_5_0 = RichTextWidget.getIndexedMenuChoiceText(126, var6_int).equals(RichTextWidget.getIndexedMenuChoiceText(123, var6_int + DungeonWidget.field_l));
          stackIn_10_0 = stackOut_5_0 ? 1 : 0;
          stackIn_6_0 = stackOut_5_0;
          if (var10 == 0) {
            if (!stackIn_6_0) {
              var18 = this.createPlayerTitleOptionButton(var3, DungeonWidget.field_l + var6_int, -7, var7 != 0);
              var3 = var3 + (3 + var18.field_x);
            }
            var5_int++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit1) {
          var5_int = 0;
          stackIn_10_0 = param0;
        }
        if (stackIn_10_0 >= -65) {
          field_u = (String) null;
        }
        scanLoop1: while (true) {
          if (Bzip2State.field_p.length > var5_int) {
            var6_intLifetime1 = var5_int + PackedBitSet.field_a;
            var12 = (int[]) null;
            stackIn_16_0 = (!DungeonSoundEffectPlayback.hasEarnedTitle(FrameTimer.field_c, (int[]) null, var6_intLifetime1, DungeonProfileState.field_d, true)) ? 0 : 1;
            var7Lifetime1 = stackIn_16_0;
            var19 = this.createPlayerTitleOptionButton(var3, var6_intLifetime1, 2, var7Lifetime1 != 0);
            var3 = var3 + (var19.field_x + 3);
            stackOut_16_0 = RichTextWidget.getIndexedMenuChoiceText(117, var6_intLifetime1).equals(RichTextWidget.getIndexedMenuChoiceText(122, DungeonWidget.field_l + var6_intLifetime1));
            stackIn_24_0 = stackOut_16_0 ? 1 : 0;
            stackIn_17_0 = stackOut_16_0;
            if (var10 != 0) {
              break scanLoop1;
            }
            if (!stackIn_17_0) {
              var20 = this.createPlayerTitleOptionButton(var3, var6_intLifetime1 + DungeonWidget.field_l, 99, var7Lifetime1 != 0);
              var3 = var3 + (3 + var20.field_x);
            }
            if (var7Lifetime1 != 0) {
              var5_int++;
              continue;
            }
          }
          stackIn_24_0 = 0;
          break;
        }
        var5_intLifetime1 = stackIn_24_0;
        scanLoop2: while (true) {
          if (Raider.field_m.length > var5_intLifetime1) {
            var6_intLifetime2 = MeshPriorityBucketSupport.field_a + var5_intLifetime1;
            var13 = (int[]) null;
            stackIn_29_0 = (!DungeonSoundEffectPlayback.hasEarnedTitle(FrameTimer.field_c, (int[]) null, var6_intLifetime2, DungeonProfileState.field_d, true)) ? 0 : 1;
            var7Lifetime2 = stackIn_29_0;
            var21 = this.createPlayerTitleOptionButton(var3, var6_intLifetime2, -117, var7Lifetime2 != 0);
            var3 = var3 + (var21.field_x + 3);
            stackOut_29_0 = RichTextWidget.getIndexedMenuChoiceText(120, var6_intLifetime2).equals(RichTextWidget.getIndexedMenuChoiceText(120, var6_intLifetime2 + DungeonWidget.field_l));
            stackIn_36_0 = stackOut_29_0 ? 1 : 0;
            stackIn_30_0 = stackOut_29_0;
            if (var10 != 0) {
              break scanLoop2;
            }
            if (!stackIn_30_0) {
              var22 = this.createPlayerTitleOptionButton(var3, DungeonWidget.field_l + var6_intLifetime2, 47, var7Lifetime2 != 0);
              var3 = var3 + (var22.field_x + 3);
            }
            if (var7Lifetime2 != 0) {
              var5_intLifetime1++;
              continue;
            }
          }
          stackIn_36_0 = 0;
          break;
        }
        var5_intLifetime2 = stackIn_36_0;
        scanLoop3: while (true) {
          if (var5_intLifetime2 < TextHotspotBounds.field_s.length) {
            var6_intLifetime3 = var5_intLifetime2 + TutorialMessagePage.field_d;
            var14 = (int[]) null;
            stackIn_41_0 = (!DungeonSoundEffectPlayback.hasEarnedTitle(FrameTimer.field_c, (int[]) null, var6_intLifetime3, DungeonProfileState.field_d, true)) ? 0 : 1;
            var7Lifetime3 = stackIn_41_0;
            var23 = this.createPlayerTitleOptionButton(var3, var6_intLifetime3, -112, var7Lifetime3 != 0);
            var3 = var3 + (var23.field_x + 3);
            stackOut_41_0 = RichTextWidget.getIndexedMenuChoiceText(120, var6_intLifetime3).equals(RichTextWidget.getIndexedMenuChoiceText(119, DungeonWidget.field_l + var6_intLifetime3));
            stackIn_49_0 = stackOut_41_0 ? 1 : 0;
            stackIn_42_0 = stackOut_41_0;
            if (var10 != 0) {
              break scanLoop3;
            }
            if (!stackIn_42_0) {
              var24 = this.createPlayerTitleOptionButton(var3, var6_intLifetime3 + DungeonWidget.field_l, 18, var7Lifetime3 != 0);
              var3 = var3 + (var24.field_x + 3);
            }
            if (var7Lifetime3 != 0) {
              var5_intLifetime2++;
              continue;
            }
          }
          stackIn_49_0 = 0;
          break;
        }
        var5_intLifetime3 = stackIn_49_0;
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (!(SecondaryNodeDequeIterator.field_j.length > var5_intLifetime3)))) {
          var6_intLifetime4 = RoomConstructionOptionWidget.field_R + var5_intLifetime3;
          var15 = (int[]) null;
          stackIn_54_0 = (!DungeonSoundEffectPlayback.hasEarnedTitle(FrameTimer.field_c, (int[]) null, var6_intLifetime4, DungeonProfileState.field_d, true)) ? 0 : 1;
          var7Lifetime4 = stackIn_54_0;
          var25 = this.createPlayerTitleOptionButton(var3, var6_intLifetime4, -121, var7Lifetime4 != 0);
          var3 = var3 + (3 + var25.field_x);
          if (var10 == 0) {
            if (!RichTextWidget.getIndexedMenuChoiceText(122, var6_intLifetime4).equals(RichTextWidget.getIndexedMenuChoiceText(121, DungeonWidget.field_l + var6_intLifetime4))) {
              var26 = this.createPlayerTitleOptionButton(var3, DungeonWidget.field_l + var6_intLifetime4, -111, var7Lifetime4 != 0);
              var3 = var3 + (3 + var26.field_x);
            }
            var5_intLifetime3++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          MidiNoteMask.field_j = new ButtonSelectionGroup(true);
          KeyboardInput.field_e = new ScrollableWidgetContainer(90, 7 + var2, 250, -var2 + 328);
        }
        var5 = KeyboardInput.field_e;
        KeyboardInput.field_e.field_N = false;
        var5.field_w = false;
        this.field_p.addFirst(KeyboardInput.field_e, false);
        ContentTransitionDialog.field_mb = ValidationStatusWidget.createLabeledMenuButton(-(GameAppletShell.field_a.field_y / 2) + (363 + (200 - DeferredGamePacket.field_n.field_E >> 1)) + DeferredGamePacket.field_n.field_E / 2, 337, field_v, GameAppletShell.field_a, -81, RenownRankingsScreen.field_x.toUpperCase());
        var6 = ContentTransitionDialog.field_mb;
        ContentTransitionDialog.field_mb.field_D = false;
        var6.field_w = false;
        var3Lifetime1 = 0;
        this.field_p.addFirst(ContentTransitionDialog.field_mb, false);
        var7Lifetime5 = 1;
        var8 = 0;
        while (var8 < 6) {
          if (var10 != 0) {
            return;
          }
          if (DungeonProfileState.field_d.field_m >= AchievementSubmission.field_o[var8] && (SoundEffect.field_b[var8] ||
            var10 != 0)) {
            var9 = new MasteryOrbWidget(0, var3Lifetime1, 200, 40, var8);
            KeyboardInput.field_e.addChildWidget(var9, (byte) -101);
            var3Lifetime1 += 40;
            MidiNoteMask.field_j.addButtonToGroup((DungeonImageButton) (var9), (byte) -20);
            if (var7Lifetime5 != 0) {
              var7Lifetime5 = 0;
              MidiNoteMask.field_j.selectButton(var9, -256);
            }
          }
          var8++;
        }
        KeyboardInput.field_e.synchronizeScrollLayout(49);
        KeyboardInput.field_e.setScrollPixelOffset(107, 8);
        return;
    }

    private final void processOverviewPointerInput(byte param0) {
        int var2;
        if (super.dispatchModalOrPointerInput()) {
          return;
        }
        this.field_w.updatePointerSelection(-7734, this.findOverviewMenuOptionAt(AchievementIconEntry.field_k, SoundCache.field_c, (byte) -117), this.findOverviewMenuOptionAt(SpriteAnimation.field_h, RaiderSelectionWidget.field_S, (byte) -117));
        if (param0 != -50) {
          this.field_w = (MenuSelectionInput) null;
        }
        if (this.field_w.field_b != -1) {
          this.activateOverviewMenuOption(this.field_w.field_b, -1, true);
        }
        if (DefaultTextWidgetRenderer.field_s == ContentTransitionDialog.field_mb) {
          var2 = ((MasteryOrbWidget) (MidiNoteMask.field_j.field_l)).field_O;
          if (0 == DungeonProfileState.field_d.field_e) {
            this.field_b = (DungeonModalDialog) ((Object) new DungeonConfirmationDialog(MasteryOrbTheme.field_b, MenuTextAndBackdropSupport.field_c, var2));
            if (DungeonAssault.field_K != 0) {
              this.constructMasteryOrb((byte) 88, var2);
            }
          } else {
            this.constructMasteryOrb((byte) 88, var2);
          }
        }
    }

    private final void constructMasteryOrb(byte param0, int param1) {
        int var4 = 0;
        DungeonProfileState.field_d.field_F[param1] = DungeonProfileState.field_d.field_F[param1] + 1;
        DungeonProfileState.field_d.field_e = DungeonProfileState.field_d.field_e + 1;
        int var3 = DungeonProfileState.field_d.field_F[param1] + DungeonProfileState.field_d.field_J[param1];
        if (param0 > 29) {
          var4 = AchievementScreenEffects.field_g[param1] * (var3 * 1 + 10) / 10;
          DungeonProfileState.field_d.field_s = DungeonProfileState.field_d.field_s - var4;
          if (DungeonProfileState.field_d.field_A != -1) {
            DungeonProfileState.field_d.field_A = TextTemplateVariables.field_i + (int)(-16912800L + DungeonAssetInitialization.correctedCurrentTimeMillis(-2456) / 60000L);
          }
          DungeonRoomType.field_B.writeCipheredByte((byte) -79, 73);
          DungeonRoomType.field_B.writeByte(6, param1);
          DungeonSelectionWidgets.refreshMasteryOrbWidgets(1);
          return;
        }
    }

    private final void drawDungeonProfileStats(int param0) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        String var9 = null;
        String var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var18 = 0;
        PlayerDungeonProfile var19 = null;
        PlayerDungeonProfile var20 = null;
        int stackIn_21_0 = 0;
        int var13 = 0;
        int var14 = 0;
        long var15 = 0L;
        String var17 = null;
        String var10Lifetime1;
        int var12Lifetime1;
        int var12Lifetime2;
        int var12Lifetime3;
        int var14Lifetime1;
        long var15Lifetime1;
        var18 = DungeonAssault.field_K;
        var19 = DungeonProfileState.field_d;
        var20 = var19;
        var3 = 370;
        var4 = 130;
        var5 = MusicPatch.field_l.field_E + MusicPatch.field_l.field_H;
        var6 = 40;
        SoftwareRasterizer.fillRectangleAlpha(var3 - 3, var4 - 16, 186, 70, 16777215, var6);
        field_v.drawString(StandardContentDialog.substituteIndexedPlaceholders(new String[]{DungeonRoomDefinitions.formatSignedTenths(var19.field_N, (byte) -118)}, MusicPatch.field_s, 30496), var3, var4, 0, -1);
        var4 += 16;
        field_v.drawString(StandardContentDialog.substituteIndexedPlaceholders(new String[]{DungeonRoomDefinitions.formatSignedTenths(var19.field_m, (byte) -101)}, ProgressUpdateRequest.field_j, 30496), var3, var4, 0, -1);
        var4 += 16;
        field_v.drawString(StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(var19.field_s / 10)}, GrowableIntArray.field_h, 30496), var3, var4, 0, -1);
        var4 += 16;
        var7 = 60 * (int)(0.5 + Math.pow(2.0, (double)(-var20.field_N) / 10000.0) * 250.0) / 60;
        var7 = var7 + 10 * DungeonProfileState.field_d.field_J[2];
        MusicPatch.field_l.drawString(StandardContentDialog.substituteIndexedPlaceholders(new String[]{DungeonRoomDefinitions.formatSignedTenths(var7, (byte) -112)}, ChatMessage.field_j, 30496), var3, var4, 0, -1);
        if (param0 != 197376) {
          field_v = (BinaryBitmapFont) null;
        }
        var8 = 9;
        var4 = var4 + (var8 + 16);
        boolean decompiledSharedTail0 = !(var20.field_B <= 0);
        if (!decompiledSharedTail0) {
          var9 = IntrusiveNodeHashTable.field_f;
          decompiledSharedTail0 = (var18 != 0);
        }
        if (decompiledSharedTail0) {
          var9 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(var19.field_B), Integer.toString(var19.field_h), Integer.toString(var19.field_D)}, TextFieldValidator.field_k, 30496);
          var10 = var9;
          var10 = var9;
        }
        if (var20.field_y <= 0) {
          var10Lifetime1 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(var19.field_y), Integer.toString(var19.field_r), Integer.toString(var19.field_I)}, ValidatedTextField.field_V, param0 ^ 226336);
          if (var18 != 0) {
            var10Lifetime1 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(var19.field_y), Integer.toString(var19.field_r), Integer.toString(var19.field_I)}, TextFieldValidator.field_k, param0 ^ 226336);
          }
        } else {
          var10Lifetime1 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(var19.field_y), Integer.toString(var19.field_r), Integer.toString(var19.field_I)}, TextFieldValidator.field_k, param0 ^ 226336);
        }
        boolean decompiledFrameCompleted3 = true;
        boolean decompiledFrameCompleted2 = true;
        boolean decompiledFrameCompleted1 = true;
        boolean decompiledFrameCompleted0 = true;
        var11 = -55 + ArchiveLoadStep.field_s.field_y;
        var12 = 2 + MusicPatch.field_l.lineCount(var9, var11) + MusicPatch.field_l.lineCount(var10Lifetime1, var11);
        SoftwareRasterizer.fillRectangleAlpha(-3 + var3, -16 + var4, 186, 6 + var12 * 16, 16777215, var6);
        field_v.drawString(DungeonBuilderScreen.field_r, var3, var4, 0, -1);
        var4 += 16;
        var12Lifetime1 = MusicPatch.field_l.drawParagraph(var9, 10 + var3, -var5 + var4, var11, 100, 0, -1, 0, 0, var5);
        var4 = var4 + 16 * var12Lifetime1;
        field_v.drawString(CheckboxWidget.field_M, var3, var4, 0, -1);
        var4 += 16;
        var12Lifetime2 = MusicPatch.field_l.drawParagraph(var10Lifetime1, var3 + 10, -var5 + var4, var11, 100, 0, -1, 0, 0, var5);
        var4 = var4 + (16 * var12Lifetime2 + var8);
        if (var19.field_t[0] != -1L) {
          var12Lifetime3 = 0;
          var13 = var4;
          var14 = 0;
          scanLoop1: while (true) {
            if (10 > var14) {
              var15 = var19.field_t[var14];
              stackIn_21_0 = compareLongs(-1L, var15);
              if (var18 != 0) {
                break scanLoop1;
              }
              if (stackIn_21_0 != 0) {
                var12Lifetime3++;
                var4 = var4 + MusicPatch.field_l.field_H;
                if (var4 <= 350 ||
                  var18 != 0) {
                  var14++;
                  continue;
                }
              }
            }
            var4 = var13;
            SoftwareRasterizer.fillRectangleAlpha(var3 - 3, var4 - 16, 186, 20 + MusicPatch.field_l.field_H * 6, 16777215, var6);
            field_v.drawString(InsetIconLabelRenderer.field_o, var3, var4, 0, -1);
            var4 += 16;
            stackIn_21_0 = 0;
            break;
          }
          var14Lifetime1 = stackIn_21_0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var14Lifetime1 >= 10))) {
            var15Lifetime1 = var19.field_t[var14Lifetime1];
            if (var18 != 0) {
              decompiledFrameCompleted2 = false;
              break;
            }
            if (var15Lifetime1 == -1L) {
              this.drawProfileTitleSelection(-121);
              decompiledFrameCompleted1 = false;
              break;
            }
            var17 = BoundedRandomSupport.decodeBase37DisplayName(var15Lifetime1, param0 - 197377);
            MusicPatch.field_l.drawString(var17, var3 + 10, var4, 14352640, -1);
            var4 = var4 + MusicPatch.field_l.field_H;
            if (var4 > 350 &&
              var18 == 0) {
              this.drawProfileTitleSelection(-121);
              decompiledFrameCompleted0 = false;
              break;
            }
            var14Lifetime1++;
          }
          if (decompiledNaturalLoopExit0) {
            this.drawProfileTitleSelection(-121);
            decompiledFrameCompleted3 = false;
          }
        }
        if ((decompiledFrameCompleted3) &&
          (decompiledFrameCompleted2) &&
          (decompiledFrameCompleted1) &&
          (decompiledFrameCompleted0)) {
          this.drawProfileTitleSelection(-121);
        }

    }

    final void initializeScreen(boolean param0) {
        int[] var2 = null;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        int[] var6 = null;
        int[] var7 = null;
        var4 = DungeonAssault.field_K;
        super.initializeScreen(param0);
        TextLineMetrics.field_f[3] = ChatMessageBuffer.field_e;
        this.field_w = new MenuSelectionInput(TextLineMetrics.field_f[3].length);
        RaidPartySelectionDialog.transitionMenuMusic((byte) 121, SaveChangesDialog.field_w);
        NormalMappedRenderTargetStack.pushNormalMappedRenderTarget(this.field_e);
        GlowingOrbAnimation.drawDecoratedInterfaceFrame(false, -128);
        var7 = new int[4];
        var6 = var7;
        var5 = var6;
        var2 = var5;
        SoftwareRasterizer.saveClip(var7);
        SoftwareRasterizer.setClip(41, 48, 599, 416);
        MenuFrameState.field_a.draw(-(MenuFrameState.field_a.field_E / 2) + 320, 48);
        SoftwareRasterizer.restoreClip(var7);
        NormalMappedRenderTargetStack.restoreRenderTarget();
        this.field_s = new TexturedTitleSprite[this.field_w.field_i];
        this.initializeOverviewControls((byte) -127);
        SpriteAnimationPlayer.field_l = new GlowingOrbAnimation[6];
        var3 = 0;
        while (var3 < 6) {
          SpriteAnimationPlayer.field_l[var3] = new GlowingOrbAnimation(OverheadDungeonViewport.field_b[var3]);
          var3++;
          if (var4 != 0) {
            return;
          }
        }
        this.field_r = new FlickeringFlameEffect(58, 394, 80, 160, 255, 197376, 240);
        this.field_t = new FlickeringFlameEffect(580, 394, 80, 160, 255, 197376, 240);
        MouseInput.showDungeonTitleOverview(-1);
        return;
    }

    private final DungeonImageButton createPlayerTitleOptionButton(int param0, int param1, int param2, boolean param3) {
        int stackIn_3_0 = 0;
        int stackIn_6_0 = 0;
        int stackIn_9_0 = 0;
        int var5;
        int var6;
        int var7;
        String var8;
        int var9;
        int var10;
        RgbSprite var11;
        RgbSprite var12;
        RgbSprite var13;
        int var14;
        RgbSprite var15;
        RgbSprite var16;
        DungeonImageButton var17;
        stackIn_3_0 = (param3) ? 16777215 : 8421504;
        var5 = stackIn_3_0;
        stackIn_6_0 = (param3) ? 8421616 : 4210816;
        var6 = stackIn_6_0;
        stackIn_9_0 = (!param3) ? 65793 : 12690143;
        var7 = stackIn_9_0;
        var8 = RaiderTypeImageButton.formatColoredPlayerTitleToWidth(field_v, (byte) 68, CrossfadingMidiPcmStream.field_u, param1, var5, SpriteAnimation.field_o.field_q - 25);
        var9 = field_v.stringWidth(var8);
        var10 = field_v.field_H + ChatMessage.field_b.field_E;
        var11 = new RgbSprite(var9, var10);
        var12 = new RgbSprite(var9, var10);
        var13 = new RgbSprite(var9, var10);
        NormalMappedRenderTargetStack.saveRenderTarget();
        var11.bindAsRenderTarget();
        field_v.drawString(var8, 0, ChatMessage.field_b.field_H, var6, -1);
        var12.bindAsRenderTarget();
        SoftwareRasterizer.clearRaster();
        var11.drawSilhouette(0, 0, 16744448);
        var13.bindAsRenderTarget();
        SoftwareRasterizer.clearRaster();
        var11.drawSilhouette(0, 0, var7);
        var14 = -55 % ((-49 - param2) / 36);
        NormalMappedRenderTargetStack.restoreRenderTarget();
        var15 = CheckboxWidget.createColoredSpriteOutline(16, var12, 255, (byte) 81);
        var16 = CheckboxWidget.createColoredSpriteOutline(16, var12, 16711680, (byte) -44);
        var17 = new DungeonImageButton(var11, var13, var15, var12, var16, 0, param0);
        var17.field_u = new Integer(param1);
        SpriteAnimation.field_o.addChildWidget(var17, (byte) -49);
        DungeonGridAndButtonResources.field_d.addButtonToGroup(var17, (byte) -20);
        if (DungeonProfileState.field_d.field_w == param1) {
          DungeonGridAndButtonResources.field_d.selectButton(var17, -256);
        }
        return var17;
    }

    final void renderScreen(boolean param0) {
        boolean stackIn_3_0 = false;
        int stackIn_8_0 = 0;
        boolean stackIn_24_1 = false;
        boolean stackIn_27_0 = false;
        boolean stackOut_2_0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        DungeonWidget var5 = null;
        int var6 = 0;
        int var7 = 0;
        int[] var11 = null;
        DungeonWidget var5Lifetime1;
        var7 = DungeonAssault.field_K;
        this.field_e.drawOpaque(0, 0);
        var2 = 0;
        boolean decompiledNaturalLoopExit1 = false;
        while (!(decompiledNaturalLoopExit1 = (!(this.field_w.field_i > var2)))) {
          stackOut_2_0 = GouraudTriangleDrawing.isMenuOptionUnlocked(3, 3, var2);
          stackIn_8_0 = stackOut_2_0 ? 1 : 0;
          stackIn_3_0 = stackOut_2_0;
          if (var7 == 0) {
            if (stackIn_3_0) {
              this.drawOverviewOptionFrame(83, var2);
            }
            var2++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit1) {
          stackIn_8_0 = 4;
        }
        var11 = new int[stackIn_8_0];
        SoftwareRasterizer.saveClip(var11);
        SoftwareRasterizer.setClip(41, 48, 599, 416);
        var3 = 10;
        var4 = 88;
        DungeonTutorialPages.field_f.draw(40 + var3, var4 - 28);
        SecondaryNodeDeque.drawTutorialPanelBackdrop(32, 360, 220, 120);
        SoftwareRasterizer.restoreClip(var11);
        SoftwareRasterizer.fillRectangleAlpha(80, 250, 256, 85, 1118481, 128);
        SoftwareRasterizer.drawRectangleOutlineAlpha(80, 250, 256, 85, 5592405, 128);
        var5 = (DungeonWidget) (this.field_p.beginBackward(-24172));
        scanLoop1: while (true) {
          if (var5 != null) {
            var5.drawWidgetBackgroundAtOrigin(102);
            var5 = (DungeonWidget) (this.field_p.nextBackward(4));
            if (var7 == 0) {
              continue;
            }
          } else {
            if (null == this.field_b) {
              break scanLoop1;
            }
          }
          this.field_b.renderDialogBackgroundBuffer((byte) -118);
          break;
        }
        ReflectionCheckRequest.field_m.draw(24, 383);
        ReflectionCheckRequest.field_m.drawFlippedHorizontal(560, 383);
        DungeonOverviewScreen.applyScreenLighting();
        this.field_r.advanceTorchFlame();
        this.field_t.advanceTorchFlame();
        var6 = 0;
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (!(this.field_w.field_i > var6)))) {
          stackIn_27_0 = GouraudTriangleDrawing.isMenuOptionUnlocked(3, 3, var6);
          if (var7 == 0) {
            if (stackIn_27_0) {
              stackIn_24_1 = (this.field_w.field_b == var6);
              this.drawOverviewMenuLabel(stackIn_24_1, var6, 123);
            }
            var6++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          stackIn_27_0 = MusicPatchEnvelope.field_k;
        }
        if (stackIn_27_0) {
          this.drawMasteryOrbDetails(true);
          if (var7 != 0) {
            this.drawDungeonProfileStats(197376);
          }
        } else {
          this.drawDungeonProfileStats(197376);
        }
        var5Lifetime1 = (DungeonWidget) (this.field_p.beginBackward(-24172));
        while (var5Lifetime1 != null) {
          var5Lifetime1.drawWidgetAtHorizontalOffset(0);
          var5Lifetime1 = (DungeonWidget) (this.field_p.nextBackward(4));
          if (var7 != 0) {
            return;
          }
        }
        if (null != this.field_b) {
          this.field_b.drawDialog(117);
        }
        GlowingOrbAnimation.field_m.drawCentered(320, 25, 1699);
        return;
    }

    private final void drawMasteryOrbDetails(boolean param0) {
        int stackIn_11_0 = 0;
        int stackIn_15_0 = 0;
        int var2;
        int var3;
        int var4_int;
        String var4;
        int var5;
        int var6_int;
        String var6;
        int var7;
        int var8;
        int var9;
        int var5Lifetime1;
        var9 = DungeonAssault.field_K;
        var2 = 461;
        if (!param0) {
          this.field_t = (FlickeringFlameEffect) null;
        }
        var3 = 170;
        if (null != MidiNoteMask.field_j.field_l) {
          SoftwareRasterizer.fillRectangleAlpha(370, 110, 182, 124, 0, 208);
          var4_int = ((MasteryOrbWidget) (MidiNoteMask.field_j.field_l)).field_O;
          SpriteAnimationPlayer.field_l[var4_int].drawGlowingOrb(var3, var2, true, 100);
          field_v.drawCentred(RaidRankingsQueue.field_b[var4_int], var2, var3 + 90, 0, -1);
          var5 = DungeonProfileState.field_d.field_J[var4_int] + DungeonProfileState.field_d.field_F[var4_int];
          if (FixedPointVector3.usesStandardClientDisplay(false)) {
            if (AchievementIconEntry.field_m[var4_int]) {
              stackIn_11_0 = (var5 >= 5) ? 1 : 0;
            } else {
              stackIn_11_0 = 0;
            }
          } else {
            stackIn_11_0 = 0;
          }
          var6_int = stackIn_11_0;
          if (var6_int == 0) {
            var7 = (10 + 1 * var5) * AchievementScreenEffects.field_g[var4_int] / 10;
            stackIn_15_0 = (var7 <= DungeonProfileState.field_d.field_s) ? 0 : 16711680;
            var8 = stackIn_15_0;
            field_v.drawCentred(StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(var7 / 10)}, NodeHashTableIterator.field_c, 30496), var2, 105 + var3, var8, -1);
            ChatMessage.field_b.drawParagraph(ByteStorage.field_a[var4_int], -80 + var2, var3 + 120, 160, 100, 0, -1, 1, 0, ChatMessage.field_b.field_H);
            if (var9 != 0) {
              ChatMessage.field_b.drawParagraph(ArchiveLoadStep.field_b, -80 + var2, var3 + 120, 160, 100, 0, -1, 1, 0, ChatMessage.field_b.field_H);
            }
          } else {
            ChatMessage.field_b.drawParagraph(ArchiveLoadStep.field_b, -80 + var2, var3 + 120, 160, 100, 0, -1, 1, 0, ChatMessage.field_b.field_H);
          }
        }
        var4 = ValidationStatusIcon.field_L;
        var5Lifetime1 = 16777215;
        if (0 < DungeonProfileState.field_d.field_e) {
          if (1 >= DungeonProfileState.field_d.field_e) {
            var4 = RaidEncounterDialog.field_v;
            if (var9 != 0) {
              var4 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(DungeonProfileState.field_d.field_e)}, LabeledWidgetContainer.field_G, 30496);
            }
          } else {
            var4 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(DungeonProfileState.field_d.field_e)}, LabeledWidgetContainer.field_G, 30496);
          }
          var5Lifetime1 = 16711680;
          var6 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{StandardContentDialog.formatGameDateAndTime(120, DungeonProfileState.field_d.field_A)}, ScaledAnimationFrameCache.field_n, 30496);
          ChatMessage.field_b.drawParagraph(var6, 80, 338, 250, 180, var5Lifetime1, -1, 1, 0, field_v.field_H);
        }
        ChatMessage.field_b.drawParagraph(var4, 80, -ChatMessage.field_b.field_H + 211, 250, 45, var5Lifetime1, -1, 1, 2, field_v.field_H);
    }

    private final void activateOverviewMenuOption(int param0, int param1, boolean param2) {
        int var4;
        var4 = TextLineMetrics.field_f[3][param0];
        if (param1 != -1) {
          field_u = (String) null;
        }
        if (this.field_w.isActivationRequested(97) &&
          GouraudTriangleDrawing.isMenuOptionUnlocked(3, 3, param0) && ClientSecureRandomState.isDungeonOverviewActionEnabled(param1 ^ -15204377, var4)) {
          AchievementIconEntry.applyMenuChoiceAction(var4, param0, param2, -64);
        }
    }

    final void handleScreenKeyPress() {
        if (ProgressUpdateRequest.field_t == 13) {
          DungeonImageButton.switchDungeonScreen(PacketBuffer.field_p, 0, PacketBuffer.field_p, false);
          return;
        }
        if (DualLinkNode.field_k &&
          ProgressUpdateRequest.field_t == 1) {
          DungeonPreviewSelection.field_b = !DungeonPreviewSelection.field_b ? true : false;
        }
        if (null != this.field_b) {
          this.field_b.handleDialogKey(false);
          return;
        }
        this.field_w.handleVerticalNavigation(0);
        if (this.field_w.field_b == -1) {
          return;
        }
        this.activateOverviewMenuOption(this.field_w.field_b, -1, false);
        if (DungeonAssault.field_K == 0) {
          return;
        }
        this.field_b.handleDialogKey(false);
    }

    private final int findOverviewMenuOptionAt(int param0, int param1, byte param2) {
        int var4;
        int var5;
        int var6;
        boolean stackIn_7_0 = false;
        var6 = DungeonAssault.field_K;
        if (param2 != -117) {
          this.updateScreen(true);
        }
        var4 = 0;
        while (true) {
          if (TextLineMetrics.field_f[3].length <= var4) {
            return -1;
          }
          var5 = DungeonSoundEffectPlayback.getMenuOptionTop(3, (byte) 95, var4);
          stackIn_7_0 = GouraudTriangleDrawing.isMenuOptionUnlocked(3, 3, var4);
          if (var6 != 0) {
            return stackIn_7_0 ? 1 : 0;
          }
          if (stackIn_7_0 &&
            param1 >= RichTextWidget.getMenuOptionLeft(var4, 3, false) &&
            RaidPartySelectionState.getMenuChoiceWidth(var4, param2 ^ -265, 3) > param1 &&
            param0 >= var5 &&
            param0 < var5 + ImageProducerRasterBuffer.getMenuOptionWidth(var4, 3, -100)) {
            return var4;
          }
          var4++;
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_v = null;
        if (param0 < 87) {
          field_u = (String) null;
        }
        field_u = null;
    }

    DungeonOverviewScreen() {
    }

    static {
        field_u = "Quit to website";
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
