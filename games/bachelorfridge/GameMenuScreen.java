/*
 * Decompiled by CFR-JS 0.4.0.
 */
class GameMenuScreen {
    static MonochromeCacheRowSlot field_a;
    int field_b;
    private MenuSelectionState field_e;
    static IndexedSprite field_d;
    static String field_c;
    static String field_f;

    private final void drawFlyAndMaggotHelpAnimation(byte param0) {
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        double var9 = 0.0;
        int var11 = 0;
        int var5Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        boolean decompiledFrameCompleted0 = true;
        var11 = BachelorFridge.field_y;
        if (SuperSpeedAllAnimation.field_z == null) {
          if (null == IncomingAnimation.field_v) {
            SuperSpeedAllAnimation.field_z = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "fly_small", IterableNodeHashTable.field_a);
            TimedAreaAttackAnimation.field_r = new IndexedSprite[2];
            var2 = 0;
            while (true) {
              if (SuperSpeedAllAnimation.field_z.length > var2) {
                TimedAreaAttackAnimation.field_r[var2] = SuperSpeedAllAnimation.field_z[var2].copyFlippedHorizontal();
                var2++;
                if (var11 == 0) {
                  continue;
                }
              } else {
                AttackUpAllAnimation.field_y = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "maggot_small", IterableNodeHashTable.field_a);
                BacteriumBubbleAnimation.field_k = new IndexedSprite[AttackUpAllAnimation.field_y.length];
              }
              break;
            }
            var2 = 0;
            while (var2 < AttackUpAllAnimation.field_y.length) {
              BacteriumBubbleAnimation.field_k[var2] = AttackUpAllAnimation.field_y[var2].copyFlippedHorizontal();
              var2++;
              if (var11 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
            if ((decompiledFrameCompleted0) &&
              (var11 != 0)) {
              AttackUpAllAnimation.field_y = SleepAnimation.field_y;
              TimedAreaAttackAnimation.field_r = MatchingFieldValidator.field_k;
              BacteriumBubbleAnimation.field_k = PlayerContextMenu.field_h;
              SuperSpeedAllAnimation.field_z = IncomingAnimation.field_v;
            }
          } else {
            AttackUpAllAnimation.field_y = SleepAnimation.field_y;
            TimedAreaAttackAnimation.field_r = MatchingFieldValidator.field_k;
            BacteriumBubbleAnimation.field_k = PlayerContextMenu.field_h;
            SuperSpeedAllAnimation.field_z = IncomingAnimation.field_v;
          }
        }
        if (decompiledFrameCompleted0) {
          var2 = 590;
        }
        var3 = 0;
        LinkTextWidget.field_D.drawText(EventAnimation.field_o[0], 25, 30, FullHealAnimation.field_v, -1);
        var3++;
        var3 = var3 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_o[1], 25, 30 + MidiNoteMask.field_g.field_u * var3, var2, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var3 += 2;
        LinkTextWidget.field_D.drawText(EventAnimation.field_o[2], 25, var3 * MidiNoteMask.field_g.field_u + 40, FullHealAnimation.field_v, -1);
        var3 += 2;
        if (param0 != -56) {
          field_d = (IndexedSprite) null;
        }
        MidiNoteMask.field_g.drawText(EventAnimation.field_o[3], 25, 40 + MidiNoteMask.field_g.field_u * var3, 3518976, -1);
        var3 += 2;
        MidiNoteMask.field_g.drawText(EventAnimation.field_o[4], 25, 40 + MidiNoteMask.field_g.field_u * var3, 3518976, -1);
        var3++;
        var2 -= 90;
        var3 = var3 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_o[5], 25, (var3 + 1) * MidiNoteMask.field_g.field_u + 40, var2, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var4 = 570;
        var5 = 20 + var3 * MidiNoteMask.field_g.field_u;
        AppletContainerAndAudioProviderState.field_a[2].field_b[102].draw(-(AppletContainerAndAudioProviderState.field_a[0].field_b[0].field_d / 2) + var4, 16 + var5);
        var6 = ResourceArchive.field_b;
        var7 = (int)(Math.sin(0.5 * ((double)((var5 * var4 << 2) + var6) / 40.0)) * 30.0);
        var8 = (int)(Math.cos((double)(var6 + (var4 * var5 << 2)) / 40.0 * 0.5) * 15.0);
        var3 += 7;
        if (var8 < 0) {
          SuperSpeedAllAnimation.field_z[(var6 >> 2) % 2].drawTinted(var7 + var4 - 7, var5 + var8, 16711680);
        }
        if (var8 >= 0 ||
          var11 != 0) {
          TimedAreaAttackAnimation.field_r[(var6 >> 2) % 2].drawTinted(-7 + var4 + var7, var5 + var8, 16711680);
        }
        boolean decompiledFrameRemainder1 = true;
        boolean decompiledFrameRemainder0 = true;
        var3 = var3 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_o[6], 25, MidiNoteMask.field_g.field_u * var3 + 40, var2, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var5Lifetime1 = MidiNoteMask.field_g.field_u * (-2 + var3) + 40;
        AppletContainerAndAudioProviderState.field_a[1].field_b[102].draw(-(AppletContainerAndAudioProviderState.field_a[0].field_b[0].field_d / 2) + var4, var5Lifetime1 - 14);
        var7Lifetime1 = (int)(32.0 * Math.sin((double)(var6 + (var4 * var5Lifetime1 << 2)) / 80.0 * 0.5));
        var8Lifetime1 = (int)(Math.cos(0.5 * ((double)((var5Lifetime1 * var4 << 2) + var6) / 80.0)) * 15.0);
        var9 = 0.5 * ((double)(var6 + (var4 * var5Lifetime1 << 2)) / 80.0) + 1.5707963267948966;
        if (var8Lifetime1 >= 0) {
          if (2.0943951023931953 < var9 % 3.141592653589793) {
            BacteriumBubbleAnimation.field_k[5 + (var6 >> 3) % 5].draw(-(AttackUpAllAnimation.field_y[0].field_a / 2) + (var7Lifetime1 + var4), var5Lifetime1 + var8Lifetime1);
            decompiledFrameRemainder1 = (var11 != 0);
          }
          if (decompiledFrameRemainder1) {
            if (var9 % 3.141592653589793 > 1.0471975511965976) {
              BacteriumBubbleAnimation.field_k[(var6 >> 3) % 5].draw(-(AttackUpAllAnimation.field_y[0].field_a / 2) + (var4 + var7Lifetime1), var5Lifetime1 + var8Lifetime1);
              decompiledFrameRemainder0 = (var11 != 0);
            }
            if (decompiledFrameRemainder0) {
              BacteriumBubbleAnimation.field_k[10 + (var6 >> 3) % 5].draw(-(AttackUpAllAnimation.field_y[0].field_a / 2) + var7Lifetime1 + var4, var5Lifetime1 + var8Lifetime1);
            }
          }
        }
        if ((decompiledFrameRemainder1) &&
          (decompiledFrameRemainder0) &&
          (!(var8Lifetime1 >= 0) ||
          var11 != 0)) {
          if (var9 % 3.141592653589793 > 2.0943951023931953) {
            AttackUpAllAnimation.field_y[(var6 >> 3) % 5 + 10].draw(var4 + (var7Lifetime1 - AttackUpAllAnimation.field_y[0].field_a / 2), var5Lifetime1 + var8Lifetime1);
            if (var11 != 0) {
              if (1.0471975511965976 < var9 % 3.141592653589793) {
                AttackUpAllAnimation.field_y[(var6 >> 3) % 5].draw(var7Lifetime1 + var4 - AttackUpAllAnimation.field_y[0].field_a / 2, var8Lifetime1 + var5Lifetime1);
                AttackUpAllAnimation.field_y[(var6 >> 3) % 5 + 5].draw(var4 + (var7Lifetime1 - AttackUpAllAnimation.field_y[0].field_a / 2), var5Lifetime1 + var8Lifetime1);
              } else {
                AttackUpAllAnimation.field_y[(var6 >> 3) % 5 + 5].draw(var4 + (var7Lifetime1 - AttackUpAllAnimation.field_y[0].field_a / 2), var5Lifetime1 + var8Lifetime1);
              }
            }
          } else {
            if (1.0471975511965976 < var9 % 3.141592653589793) {
              AttackUpAllAnimation.field_y[(var6 >> 3) % 5].draw(var7Lifetime1 + var4 - AttackUpAllAnimation.field_y[0].field_a / 2, var8Lifetime1 + var5Lifetime1);
              if (var11 != 0) {
                AttackUpAllAnimation.field_y[(var6 >> 3) % 5 + 5].draw(var4 + (var7Lifetime1 - AttackUpAllAnimation.field_y[0].field_a / 2), var5Lifetime1 + var8Lifetime1);
              }
            } else {
              AttackUpAllAnimation.field_y[(var6 >> 3) % 5 + 5].draw(var4 + (var7Lifetime1 - AttackUpAllAnimation.field_y[0].field_a / 2), var5Lifetime1 + var8Lifetime1);
            }
          }
        }

    }

    final boolean canUseMenuButton(int param0, int param1) {
        if (param1 != 26891) {
          GameMenuScreen.updateFoodShopControls(false, -112);
        }
        return this.isMenuButtonEnabled(param0, 19950);
    }

    private final void drawMatchRewardsHelp(byte param0) {
        int var2 = 590;
        int var3 = 0;
        LinkTextWidget.field_D.drawText(EventAnimation.field_u[0], 25, 30, FullHealAnimation.field_v, -1);
        var3++;
        var3 = var3 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_u[1], 25, MidiNoteMask.field_g.field_u * var3 + 30, var2, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var3++;
        if (param0 <= 103) {
          return;
        }
        var3 = var3 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_u[2], 25, 30 + MidiNoteMask.field_g.field_u * var3, var2, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var3++;
        var3 = var3 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_u[3], 25, var3 * MidiNoteMask.field_g.field_u + 30, var2, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
    }

    int getButtonLeft(int param0, boolean param1) {
        if (6 == this.field_b) {
          if (0 == param0) {
            return StripedProgressWidget.field_I;
          }
          if (param0 == 2) {
            return CreatureTableEntry.field_d;
          }
          if (DirectionalCreatureParticleSweep.field_o == 0 ||
            ClientModeAndKeyboardState.field_m == 0) {
            return DefaultWidgetRenderer.field_e;
          }
          return QuickChatParameterIndex.field_a;
        }
        if (!param1) {
          this.handleHelpPageSelectionKeys(true);
        }
        return BufferedSocket.field_c[this.field_b];
    }

    private final static void updateFoodShopControls(boolean param0, int param1) {
        int stackIn_11_0 = 0;
        int stackIn_11_1 = 0;
        RuntimeException decompiledCaughtException = null;
        FridgeFoodListTile var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        var3 = BachelorFridge.field_y;
        try {
          RasterBuffer.field_d.updateComponentTreeInput(param1 - 8260, true);
          RasterBuffer.field_d.updateTwoAxisScrollPosition(GameStartedAndIgnoreListState.field_a * 32, false, 32, 105);
          BacteriumHorizontalSlideAnimation.field_q.updateComponentTreeInput(19842, true);
          BacteriumHorizontalSlideAnimation.field_q.updateTwoAxisScrollPosition(GameStartedAndIgnoreListState.field_a * 32, false, 32, 121);
          var2 = (FridgeFoodListTile) (FridgeFoodListState.field_b.children.beginForward((byte) 90));
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var2 == null))) {
            stackIn_11_0 = ~var2.field_R;
            stackIn_11_1 = -2;
            if (var3 == 0) {
              if (stackIn_11_0 == stackIn_11_1) {
                if (ProxySocketConnector.field_f <= 0 &&
                  !FoodDefinitionTableState.field_h[var2.field_Cb].field_e) {
                  var2 = (FridgeFoodListTile) (FridgeFoodListState.field_b.children.nextForward(0));
                  continue;
                }
                Crc32Table.handleCurrentTutorialEvent(32, (byte) 121);
                RasterBuffer.playBattleSound(7, param1 ^ 29576);
                ImageProducerRasterBuffer.incrementPendingFoodPurchase(param1 - 28204, var2.field_Cb, 1);
              }
              var2 = (FridgeFoodListTile) (FridgeFoodListState.field_b.children.nextForward(0));
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_11_0 = param1;
            stackIn_11_1 = 28102;
          }
          if (stackIn_11_0 != stackIn_11_1) {
            return;
          }
          regionExit1: {
            IntrusiveNode.field_a.updateComponentTreeInput(19842, true);
            if (IntrusiveNode.field_a.field_R == 1) {
              if (!(ArenaBasicsTutorialLesson.field_n <= CreatureBounceAnimation.field_m.field_a) ||
                !(LoginBufferAndProfileNoticeState.field_d > 0) ||
                !DisableEvent.canApplyPendingFoodCountChanges(false)) {
                RasterBuffer.playBattleSound(32, 7758);
                if (var3 == 0) {
                  break regionExit1;
                }
              }
              if (TileClipScratch.field_a != 0) {
                if (TileClipScratch.field_a == 1 &&
                  ~(1 + LobbyChatEntry.field_f.field_d.field_c.field_n) == ~StickyAnimation.field_v) {
                  LobbyChatEntry.field_f.handleAlternateFoodCheckout((byte) 8);
                  StickyAnimation.field_v = -1;
                  if (var3 == 0) {
                    break regionExit1;
                  }
                } else {
                  if (((TileClipScratch.field_a == 1)) &&
                    (~(LobbyChatEntry.field_f.field_d.field_c.field_n + 1) != ~StickyAnimation.field_v)) {
                    return;
                  }
                  break regionExit1;
                }
              }
              RasterBuffer.playBattleSound(6, 7758);
              boolean decompiledSharedTail0 = (AccountRequestState.field_a ||
                AttackUpAllAnimation.isAccountBackActionPending(-29919));
              if (!decompiledSharedTail0) {
                LobbyChatEntry.field_f.sendFoodPurchaseRequest(false, FoodBasketItemList.field_d);
                FoodBasketItemList.field_d = new IntrusiveDeque();
                CreatureBounceAnimation.field_m.field_a = CreatureBounceAnimation.field_m.field_a - ArenaBasicsTutorialLesson.field_n;
                LoginBufferAndProfileNoticeState.field_d = 0;
                ArenaBasicsTutorialLesson.field_n = 0;
                decompiledSharedTail0 = (var3 != 0);
              }
              if (decompiledSharedTail0) {
                LobbyChatEntry.field_f.applyLocalFoodPurchase(FoodBasketItemList.field_d, 50);
                LinkWidgetRenderer.closeFridgeAndResetPendingState((byte) -107, true);
              }
              Crc32Table.handleCurrentTutorialEvent(33, (byte) 98);
            }
          }
          CrossedSineBandsOperator.field_l.updateComponentTreeInput(19842, true);
          if (CrossedSineBandsOperator.field_l.field_R == 1) {
            StatusEffectInfo.refreshActiveClientScreen(true);
            OrbitingCreatureHighlight.field_h = true;
            FramedMessageDialog.switchClientScreenMode(true, -3, true);
          }
          EffectBatch.field_l.updateComponentTreeInput(19842, true);
          if (1 == EffectBatch.field_l.field_R) {
            RasterBuffer.playBattleSound(7, param1 ^ 29576);
            DreamsSpecial.field_p = DreamsSpecial.field_p - 1;
            if (DreamsSpecial.field_p < 0) {
              DreamsSpecial.field_p = 0;
            }
          }
          LoginIdentifierType.field_c.updateComponentTreeInput(param1 - 8260, true);
          if (LoginIdentifierType.field_c.field_R == 1) {
            RasterBuffer.playBattleSound(7, 7758);
            DreamsSpecial.field_p = DreamsSpecial.field_p + 1;
            if (DreamsSpecial.field_p > LoginBufferAndProfileNoticeState.field_d - 1) {
              DreamsSpecial.field_p = LoginBufferAndProfileNoticeState.field_d - 1;
            }
          }
          CreatureBounceAnimation.field_l.updateComponentTreeInput(param1 - 8260, true);
          if (CreatureBounceAnimation.field_l.field_R == 1) {
            Crc32Table.handleCurrentTutorialEvent(31, (byte) -127);
            RasterBuffer.playBattleSound(31, 7758);
            BananarangAnimation.field_Q = 1;
            FoodListSelectionState.initializeFridgeFoodList(param1 ^ 28154);
          }
          LocalizedTextResources.field_l.updateComponentTreeInput(19842, true);
          if (LocalizedTextResources.field_l.field_R == 1) {
            Crc32Table.handleCurrentTutorialEvent(31, (byte) -87);
            RasterBuffer.playBattleSound(31, 7758);
            BananarangAnimation.field_Q = 2;
            FoodListSelectionState.initializeFridgeFoodList(106);
          }
          FisticuffsModeAssets.field_b.updateComponentTreeInput(19842, true);
          if (FisticuffsModeAssets.field_b.field_R == 1) {
            Crc32Table.handleCurrentTutorialEvent(31, (byte) -10);
            RasterBuffer.playBattleSound(31, param1 ^ 29576);
            BananarangAnimation.field_Q = 3;
            FoodListSelectionState.initializeFridgeFoodList(82);
          }
          ClamsEvent.field_u.updateComponentTreeInput(19842, true);
          if (ClamsEvent.field_u.field_R == 1) {
            Crc32Table.handleCurrentTutorialEvent(31, (byte) 105);
            RasterBuffer.playBattleSound(31, 7758);
            BananarangAnimation.field_Q = 4;
            FoodListSelectionState.initializeFridgeFoodList(97);
          }
          ToggleBoxPainter.field_k.updateComponentTreeInput(19842, true);
          if (ToggleBoxPainter.field_k.field_R == 1) {
            Crc32Table.handleCurrentTutorialEvent(31, (byte) -91);
            RasterBuffer.playBattleSound(31, param1 ^ 29576);
            BananarangAnimation.field_Q = 5;
            FoodListSelectionState.initializeFridgeFoodList(76);
          }
          CreatureProfileDialog.field_h.updateComponentTreeInput(param1 ^ 8260, true);
          if (1 == CreatureProfileDialog.field_h.field_R) {
            Crc32Table.handleCurrentTutorialEvent(31, (byte) -62);
            RasterBuffer.playBattleSound(31, 7758);
            BananarangAnimation.field_Q = 6;
            FoodListSelectionState.initializeFridgeFoodList(114);
          }
          StampedeSpecial.field_q.updateComponentTreeInput(param1 ^ 8260, true);
          if (StampedeSpecial.field_q.field_R == 1) {
            Crc32Table.handleCurrentTutorialEvent(31, (byte) -65);
            RasterBuffer.playBattleSound(31, 7758);
            BananarangAnimation.field_Q = 7;
            FoodListSelectionState.initializeFridgeFoodList(param1 ^ 28154);
          }
          MagnifierHoverSpriteState.field_b.updateComponentTreeInput(19842, true);
          if (1 == MagnifierHoverSpriteState.field_b.field_R) {
            Crc32Table.handleCurrentTutorialEvent(31, (byte) 120);
            RasterBuffer.playBattleSound(31, param1 ^ 29576);
            BananarangAnimation.field_Q = 8;
            FoodListSelectionState.initializeFridgeFoodList(103);
          }
          WelcomeTutorialLesson.updateFoodPurchaseAnimations((byte) -87);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2_ref), "jla.RA(" + param0 + ',' + param1 + ')');
        }
    }

    private final void drawWaitingForSavegame(int param0) {
        SoftwareRasterizer.fillVerticalGradient(0, 0, 640, 480, 65280, 4227136);
        LinkTextWidget.field_D.drawCentred(AlphaWidgetContainer.field_E, 320, 240, 16777215, -1);
        if (param0 >= -120) {
          this.field_e = (MenuSelectionState) null;
        }
    }

    void drawMenuBackground(int param0) {
        int var2;
        ColorGradientOperator.field_p.drawOpaque(0, 0);
        DirectByteStorage.field_j.drawOpaque(137, 0);
        FridgeDoorArtworkAndPackedState.field_a.drawOpaque(127, 0);
        var2 = 137;
        VoronoiNoiseOperator.field_r.draw(418 + var2, 41);
        if (FloodEvent.field_q &&
          GasCloudEvent.field_u) {
          CreatureStatusVisual.field_g.draw(var2 + 410, 148);
          if (BachelorFridge.field_y != 0) {
            BagAndTileDropSprites.field_a.draw(var2 + 410, 148);
          }
        } else {
          BagAndTileDropSprites.field_a.draw(var2 + 410, 148);
        }
        ReportRulesAndMenuArtworkState.field_p.draw(154, 17);
        if (param0 != -12988) {
          this.onMenuExit(-44);
        }
    }

    private final void drawSaveProgressPrompt(int param0) {
        if (param0 != 10) {
          field_f = (String) null;
        }
        int var2 = CreaturePartAnimationSequence.hasEnabledOption(false, TextureLine.field_i) ? 1 : 0;
        String var3 = TextureLine.field_j;
        var3 = var3 + " " + BoardChange.replaceCharacter((byte) 75, FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{CreaturePartAnimationPose.field_c}, ResetSpecial.getAlternateClickHint((byte) -48, false, false, var2 != 0)), '#', "<br><br>");
        LinkTextWidget.field_D.drawParagraph(var3, 80, 200, 480, 300, 3518976, -1, 1, 0, 30);
    }

    private final void drawCreatureStatsHelp(int param0) {
        int var2;
        int var3;
        int var4;
        if (TwoAxisScrollPane.field_yb == null) {
          boolean decompiledSharedTail0 = (AppletPopupFrameState.field_m == null);
          if (!decompiledSharedTail0) {
            TwoAxisScrollPane.field_yb = AppletPopupFrameState.field_m;
            decompiledSharedTail0 = (BachelorFridge.field_y != 0);
          }
          if (decompiledSharedTail0) {
            TwoAxisScrollPane.field_yb = new Sprite[4][];
            TwoAxisScrollPane.field_yb[0] = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(IterableNodeHashTable.field_a, -8845, "basic", "powerup_hp");
            TwoAxisScrollPane.field_yb[1] = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(IterableNodeHashTable.field_a, -8845, "basic", "powerup_speed");
            TwoAxisScrollPane.field_yb[2] = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(IterableNodeHashTable.field_a, param0 - 9140, "basic", "powerup_attack");
            TwoAxisScrollPane.field_yb[3] = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(IterableNodeHashTable.field_a, param0 - 9140, "basic", "powerup_special");
          }
        }
        var2 = 590;
        LinkTextWidget.field_D.drawText(EventAnimation.field_s[0], 25, 30, FullHealAnimation.field_v, -1);
        var3 = 0;
        var3++;
        var3 = var3 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_s[1], 25, MidiNoteMask.field_g.field_u * var3 + 30, var2, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var3 += 2;
        LinkTextWidget.field_D.drawText(EventAnimation.field_s[2], 25, 40 + var3 * MidiNoteMask.field_g.field_u, FullHealAnimation.field_v, -1);
        var3++;
        var3 = var3 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_s[3], 25, 40 + var3 * MidiNoteMask.field_g.field_u, var2, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var3++;
        var4 = ResourceArchive.field_b % (TwoAxisScrollPane.field_yb[0].length * 4);
        TwoAxisScrollPane.field_yb[2][var4 / 4].draw(25, 40 + MidiNoteMask.field_g.field_u * var3);
        MidiNoteMask.field_g.drawText(EventAnimation.field_s[4], TwoAxisScrollPane.field_yb[0][0].field_q + 35, TwoAxisScrollPane.field_yb[0][0].field_p / 2 + MidiNoteMask.field_g.field_u * var3 + (40 + MidiNoteMask.field_g.field_u / 4), 3518976, -1);
        var3 += 3;
        TwoAxisScrollPane.field_yb[3][var4 / 4].draw(25, MidiNoteMask.field_g.field_u * var3 + 40);
        MidiNoteMask.field_g.drawText(EventAnimation.field_s[5], 10 + (25 + TwoAxisScrollPane.field_yb[0][0].field_q), TwoAxisScrollPane.field_yb[0][0].field_p / 2 + (MidiNoteMask.field_g.field_u * var3 + 40) + MidiNoteMask.field_g.field_u / 4, 3518976, -1);
        if (param0 != 295) {
          this.field_b = -24;
        }
        var3 += 3;
        TwoAxisScrollPane.field_yb[0][var4 / 4].draw(25, 40 + var3 * MidiNoteMask.field_g.field_u);
        MidiNoteMask.field_g.drawText(EventAnimation.field_s[6], TwoAxisScrollPane.field_yb[0][0].field_q + 25 + 10, TwoAxisScrollPane.field_yb[0][0].field_p / 2 + MidiNoteMask.field_g.field_u * var3 + 40 + MidiNoteMask.field_g.field_u / 4, 3518976, -1);
        var3 += 3;
        TwoAxisScrollPane.field_yb[1][var4 / 4].draw(25, 40 + var3 * MidiNoteMask.field_g.field_u);
        MidiNoteMask.field_g.drawParagraph(EventAnimation.field_s[7], 25 - (-TwoAxisScrollPane.field_yb[0][0].field_q - 10), -(MidiNoteMask.field_g.field_u * 5 / 4) + TwoAxisScrollPane.field_yb[0][0].field_p / 2 + (var3 * MidiNoteMask.field_g.field_u + 40), -10 + (var2 - TwoAxisScrollPane.field_yb[0][0].field_q), 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
    }

    private final void drawMenuTransitionHeader(int param0) {
        int var2;
        int var3;
        int var4;
        var4 = BachelorFridge.field_y;
        if (param0 != 25428) {
          this.isMenuButtonEnabled(-43, -128);
        }
        if (this.field_b == 15 ||
          this.field_b == 1 ||
          this.field_b == 2 ||
          this.field_b == 4) {
          var2 = 255;
          if (~OhNoEvent.field_s != ~ClientModeAndKeyboardState.field_m) {
            var2 = SplitAnimation.field_v * 255 / 32;
            if (~this.field_b != ~ClientModeAndKeyboardState.field_m) {
              var2 = -var2 + 255;
            }
          }
          var3 = 2;
          if (15 != this.field_b) {
            if (this.field_b == 1) {
              var3 = (-HslAdjustOperator.field_q.field_p + 480) / 2;
              if (var4 != 0) {
                var3 = 180;
              }
            }
          } else {
            var3 = 180;
          }
          if (var2 != 255) {
            HslAdjustOperator.field_q.drawWithOpacity((640 - HslAdjustOperator.field_q.field_q) / 2, var3, var2);
          }
          if (var2 == 255 ||
            var4 != 0) {
            HslAdjustOperator.field_q.draw((640 - HslAdjustOperator.field_q.field_q) / 2, var3);
          }
          if (this.field_b == 2 ||
            this.field_b == 4) {
            if (var2 == 255) {
              GasCloudEvent.field_q.draw((-GasCloudEvent.field_q.field_q + 640) / 2, 480 - GasCloudEvent.field_q.field_p - 2);
              if (var4 != 0) {
                GasCloudEvent.field_q.drawWithOpacity((-GasCloudEvent.field_q.field_q + 640) / 2, -2 + (-GasCloudEvent.field_q.field_p + 480), var2);
              }
            } else {
              GasCloudEvent.field_q.drawWithOpacity((-GasCloudEvent.field_q.field_q + 640) / 2, -2 + (-GasCloudEvent.field_q.field_p + 480), var2);
            }
          }
        }
    }

    private final void dispatchMenuButtonAction(byte param0, int param1, boolean param2) {
        int stackIn_95_0 = 0;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        String var12;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        var9 = BachelorFridge.field_y;
        if (OhNoEvent.field_s != 12) {
          if (this.field_e.field_b) {
            RasterBuffer.playBattleSound(17, 7758);
          }
          if (this.field_e.isSelectionActivated(0)) {
            RasterBuffer.playBattleSound(18, param0 ^ -7788);
          }
        }
        if (!this.canUseMenuButton(param1, 26891)) {
          return;
        }
        if (MatchingFieldValidator.field_j) {
          return;
        }
        if (param0 != -38) {
          field_c = (String) null;
        }
        regionExit1: {
          regionExit2: {
            boolean decompiledFrameRemainder23 = true;
            boolean decompiledFrameRemainder22 = true;
            boolean decompiledFrameRemainder21 = true;
            boolean decompiledFrameRemainder20 = true;
            boolean decompiledFrameRemainder19 = true;
            boolean decompiledFrameRemainder18 = true;
            boolean decompiledFrameRemainder17 = true;
            boolean decompiledFrameRemainder16 = true;
            boolean decompiledFrameRemainder15 = true;
            boolean decompiledFrameRemainder14 = true;
            boolean decompiledFrameRemainder13 = true;
            boolean decompiledFrameRemainder12 = true;
            boolean decompiledFrameRemainder11 = true;
            boolean decompiledFrameRemainder10 = true;
            boolean decompiledFrameRemainder9 = true;
            boolean decompiledFrameRemainder8 = true;
            boolean decompiledFrameRemainder7 = true;
            boolean decompiledFrameRemainder6 = true;
            boolean decompiledFrameRemainder5 = true;
            boolean decompiledFrameRemainder4 = true;
            boolean decompiledFrameRemainder3 = true;
            boolean decompiledFrameRemainder2 = true;
            boolean decompiledFrameRemainder1 = true;
            boolean decompiledFrameRemainder0 = true;
            var4 = BufferedSocket.field_b[this.field_b][param1];
            var6 = var4;
            if (0 == var6 &&
              var9 == 0) {
              if (!(!this.field_e.isSelectionActivated(0))) {
                if (CreatureBounceAnimation.field_m != null &&
                  !CreatureBounceAnimation.field_m.hasCompletedFridgeTutorial((byte) 118)) {
                  if (!AttackUpAllAnimation.isAccountBackActionPending(param0 ^ 29947)) {
                    SpiltMilkSpecial.writeLobbyServiceResetRequest((byte) -69);
                  }
                  CreatureBounceAnimation.field_m.resetToDefaultProfile(27185);
                }
                TileEffect.startFridgeTutorialSession((byte) -88);
              }
              break regionExit1;
            } else if (var6 != 33 ||
              var9 != 0) {
              decompiledFrameRemainder0 = (var6 != 1);
              if ((decompiledFrameRemainder0) &&
                (decompiledFrameRemainder1 = (var6 != 2 ||
                var9 != 0)) &&
                (decompiledFrameRemainder2 = (var6 != 7)) &&
                (decompiledFrameRemainder3 = (var6 != 24 ||
                var9 != 0)) &&
                (decompiledFrameRemainder4 = (var6 != 22)) &&
                (decompiledFrameRemainder5 = (var6 != 5 ||
                var9 != 0)) &&
                (decompiledFrameRemainder6 = (var6 != 8)) &&
                (decompiledFrameRemainder7 = (var6 != 4 ||
                var9 != 0)) &&
                (decompiledFrameRemainder8 = (var6 != 20)) &&
                (decompiledFrameRemainder9 = (var6 != 21)) &&
                (decompiledFrameRemainder10 = (6 != var6)) &&
                (decompiledFrameRemainder11 = (var6 != 9 ||
                var9 != 0)) &&
                (decompiledFrameRemainder12 = (var6 != 10 ||
                var9 != 0)) &&
                (decompiledFrameRemainder13 = (var6 != 11)) &&
                (decompiledFrameRemainder14 = (12 != var6 ||
                var9 != 0)) &&
                (decompiledFrameRemainder15 = (var6 != 13)) &&
                (decompiledFrameRemainder16 = (34 != var6)) &&
                (decompiledFrameRemainder17 = (17 != var6 ||
                var9 != 0)) &&
                (decompiledFrameRemainder18 = (var6 != 18 ||
                var9 != 0)) &&
                (decompiledFrameRemainder19 = (var6 != 23)) &&
                (decompiledFrameRemainder20 = (25 != var6 ||
                var9 != 0)) &&
                (decompiledFrameRemainder21 = (var6 != 26 ||
                var9 != 0)) &&
                (decompiledFrameRemainder22 = (var6 != 19)) &&
                (decompiledFrameRemainder23 = (27 != var6))) {
                if (28 == var6) {
                  if (this.field_e.isSelectionActivated(0)) {
                    break regionExit2;
                  }
                  break regionExit1;
                }
                if (var6 == 29 &&
                  var9 == 0) {
                  if (!this.field_e.isSelectionActivated(0)) {
                    break regionExit2;
                  }
                  break regionExit1;
                }
                if (var6 == 30 &&
                  var9 == 0) {
                  if (this.field_e.isSelectionActivated(0)) {
                    break regionExit2;
                  }
                  break regionExit1;
                }
                if (var6 == 31) {
                  if (this.field_e.isSelectionActivated(0)) {
                    break regionExit2;
                  }
                  break regionExit1;
                }
                if (32 != var6) {
                  break regionExit1;
                }
                if (!this.field_e.isSelectionActivated(0)) {
                  break regionExit1;
                }
                if (!this.field_e.isSelectionActivated(0)) {
                  break regionExit1;
                }
                FramedMessageDialog.switchClientScreenMode(true, 14, param2);
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16) &&
              (decompiledFrameRemainder15) &&
              (decompiledFrameRemainder14) &&
              (decompiledFrameRemainder13) &&
              (decompiledFrameRemainder12) &&
              (decompiledFrameRemainder11) &&
              (decompiledFrameRemainder10) &&
              (decompiledFrameRemainder9) &&
              (decompiledFrameRemainder8) &&
              (decompiledFrameRemainder7) &&
              (decompiledFrameRemainder6) &&
              (decompiledFrameRemainder5) &&
              (decompiledFrameRemainder4) &&
              (decompiledFrameRemainder3) &&
              (decompiledFrameRemainder2) &&
              (decompiledFrameRemainder1) &&
              (decompiledFrameRemainder0)) {
              if (!(!this.field_e.isSelectionActivated(0))) {
                FramedMessageDialog.switchClientScreenMode(true, 15, param2);
              }
              break regionExit2;
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16) &&
              (decompiledFrameRemainder15) &&
              (decompiledFrameRemainder14) &&
              (decompiledFrameRemainder13) &&
              (decompiledFrameRemainder12) &&
              (decompiledFrameRemainder11) &&
              (decompiledFrameRemainder10) &&
              (decompiledFrameRemainder9) &&
              (decompiledFrameRemainder8) &&
              (decompiledFrameRemainder7) &&
              (decompiledFrameRemainder6) &&
              (decompiledFrameRemainder5) &&
              (decompiledFrameRemainder4) &&
              (decompiledFrameRemainder3) &&
              (decompiledFrameRemainder2) &&
              (decompiledFrameRemainder1)) {
              if (!this.field_e.isSelectionActivated(0)) {
                break regionExit1;
              }
              if (null == CreatureBounceAnimation.field_m) {
                break regionExit2;
              }
              if (!CreatureBounceAnimation.field_m.hasCompletedFridgeTutorial((byte) 122)) {
                break regionExit2;
              }
              if (CreatureBounceAnimation.field_m.field_e.field_m.countWithOffset(0) == 0) {
                break regionExit2;
              }
              if (AttackUpAllAnimation.isAccountBackActionPending(-29919)) {
                stackIn_95_0 = (!AttackUpAllAnimation.isAccountBackActionPending(param0 - 29881)) ? 1 : 0;
                var6Lifetime3 = stackIn_95_0;
                LoginBufferAndProfileNoticeState.configureProfileSignInNotice(8, param2, 6106, LinkTextWidget.field_D, LinkTextWidget.field_D.field_B + LinkTextWidget.field_D.field_v, MultiplayerAccessMessages.field_n, LinkTextWidget.field_D.field_v, true, (Sprite[]) null, 8, 240, 320, (Sprite[]) null, var6Lifetime3, 2);
                if (var9 == 0) {
                  break regionExit2;
                }
              }
              FramedMessageDialog.switchClientScreenMode(true, -4, param2);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16) &&
              (decompiledFrameRemainder15) &&
              (decompiledFrameRemainder14) &&
              (decompiledFrameRemainder13) &&
              (decompiledFrameRemainder12) &&
              (decompiledFrameRemainder11) &&
              (decompiledFrameRemainder10) &&
              (decompiledFrameRemainder9) &&
              (decompiledFrameRemainder8) &&
              (decompiledFrameRemainder7) &&
              (decompiledFrameRemainder6) &&
              (decompiledFrameRemainder5) &&
              (decompiledFrameRemainder4) &&
              (decompiledFrameRemainder3) &&
              (decompiledFrameRemainder2)) {
              if (!this.field_e.isSelectionActivated(0)) {
                break regionExit2;
              }
              if (ActiveBattleScreenState.field_c == null &&
                UiComponent.field_fb == null) {
                FramedMessageDialog.switchClientScreenMode(true, -3, param2);
                if (var9 == 0) {
                  break regionExit2;
                }
              }
              FramedMessageDialog.switchClientScreenMode(true, -1, param2);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16) &&
              (decompiledFrameRemainder15) &&
              (decompiledFrameRemainder14) &&
              (decompiledFrameRemainder13) &&
              (decompiledFrameRemainder12) &&
              (decompiledFrameRemainder11) &&
              (decompiledFrameRemainder10) &&
              (decompiledFrameRemainder9) &&
              (decompiledFrameRemainder8) &&
              (decompiledFrameRemainder7) &&
              (decompiledFrameRemainder6) &&
              (decompiledFrameRemainder5) &&
              (decompiledFrameRemainder4) &&
              (decompiledFrameRemainder3)) {
              if (!this.field_e.isSelectionActivated(0)) {
                break regionExit2;
              }
              FramedMessageDialog.switchClientScreenMode(true, 0, param2);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16) &&
              (decompiledFrameRemainder15) &&
              (decompiledFrameRemainder14) &&
              (decompiledFrameRemainder13) &&
              (decompiledFrameRemainder12) &&
              (decompiledFrameRemainder11) &&
              (decompiledFrameRemainder10) &&
              (decompiledFrameRemainder9) &&
              (decompiledFrameRemainder8) &&
              (decompiledFrameRemainder7) &&
              (decompiledFrameRemainder6) &&
              (decompiledFrameRemainder5) &&
              (decompiledFrameRemainder4)) {
              if (!this.field_e.isSelectionActivated(0)) {
                break regionExit2;
              }
              FramedMessageDialog.switchClientScreenMode(true, 11, param2);
              BattleSoundAndArtworkState.field_c = true;
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16) &&
              (decompiledFrameRemainder15) &&
              (decompiledFrameRemainder14) &&
              (decompiledFrameRemainder13) &&
              (decompiledFrameRemainder12) &&
              (decompiledFrameRemainder11) &&
              (decompiledFrameRemainder10) &&
              (decompiledFrameRemainder9) &&
              (decompiledFrameRemainder8) &&
              (decompiledFrameRemainder7) &&
              (decompiledFrameRemainder6) &&
              (decompiledFrameRemainder5)) {
              if (!this.field_e.isSelectionActivated(0)) {
                break regionExit1;
              }
              FramedMessageDialog.switchClientScreenMode(true, 7, param2);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16) &&
              (decompiledFrameRemainder15) &&
              (decompiledFrameRemainder14) &&
              (decompiledFrameRemainder13) &&
              (decompiledFrameRemainder12) &&
              (decompiledFrameRemainder11) &&
              (decompiledFrameRemainder10) &&
              (decompiledFrameRemainder9) &&
              (decompiledFrameRemainder8) &&
              (decompiledFrameRemainder7) &&
              (decompiledFrameRemainder6)) {
              if (!this.field_e.isSelectionActivated(param0 ^ -38)) {
                break regionExit2;
              }
              RasterClipScratch.field_a = 0;
              FramedMessageDialog.switchClientScreenMode(true, 6, param2);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16) &&
              (decompiledFrameRemainder15) &&
              (decompiledFrameRemainder14) &&
              (decompiledFrameRemainder13) &&
              (decompiledFrameRemainder12) &&
              (decompiledFrameRemainder11) &&
              (decompiledFrameRemainder10) &&
              (decompiledFrameRemainder9) &&
              (decompiledFrameRemainder8) &&
              (decompiledFrameRemainder7)) {
              if (!this.field_e.isSelectionActivated(0)) {
                break regionExit2;
              }
              FramedMessageDialog.switchClientScreenMode(true, DirectionalCreatureParticleSweep.field_o, param2);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16) &&
              (decompiledFrameRemainder15) &&
              (decompiledFrameRemainder14) &&
              (decompiledFrameRemainder13) &&
              (decompiledFrameRemainder12) &&
              (decompiledFrameRemainder11) &&
              (decompiledFrameRemainder10) &&
              (decompiledFrameRemainder9) &&
              (decompiledFrameRemainder8)) {
              if (!this.field_e.isSelectionActivated(param0 ^ -38)) {
                break regionExit2;
              }
              FramedMessageDialog.switchClientScreenMode(true, 5, param2);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16) &&
              (decompiledFrameRemainder15) &&
              (decompiledFrameRemainder14) &&
              (decompiledFrameRemainder13) &&
              (decompiledFrameRemainder12) &&
              (decompiledFrameRemainder11) &&
              (decompiledFrameRemainder10) &&
              (decompiledFrameRemainder9)) {
              var5 = 0;
              if (this.field_e.isHomeKey(param0 - 9869) &&
                AnimatedSpriteParticle.field_u > 0) {
                var5 = 1;
                MembershipBenefitsAssets.setSoundEffectsVolume(true, 0);
              }
              if (this.field_e.isEndKey(param0 ^ 37) &&
                AnimatedSpriteParticle.field_u < 256) {
                MembershipBenefitsAssets.setSoundEffectsVolume(true, 256);
                var5 = 1;
              }
              if (this.field_e.isPointerPressed(0)) {
                var6Lifetime2 = this.getButtonLeft(param1, true) + this.getButtonRight(param1, 40) - (-CreatureAttackAnimation.field_n + 89) >> 1;
                var7 = CreatureProfileDialog.field_p - var6Lifetime2;
                var8 = 256 * var7 / 89;
                if (0 >= var8) {
                  MembershipBenefitsAssets.setSoundEffectsVolume(true, 0);
                  if (var9 != 0) {
                    if (256 > var8) {
                      MembershipBenefitsAssets.setSoundEffectsVolume(true, var8);
                      MembershipBenefitsAssets.setSoundEffectsVolume(true, 256);
                    } else {
                      MembershipBenefitsAssets.setSoundEffectsVolume(true, 256);
                    }
                  }
                } else {
                  if (256 > var8) {
                    MembershipBenefitsAssets.setSoundEffectsVolume(true, var8);
                    if (var9 != 0) {
                      MembershipBenefitsAssets.setSoundEffectsVolume(true, 256);
                    }
                  } else {
                    MembershipBenefitsAssets.setSoundEffectsVolume(true, 256);
                  }
                }
                var5 = 1;
              }
              if (this.field_e.isLeftKey(-27) &&
                AnimatedSpriteParticle.field_u > 0) {
                var5 = 1;
                QueuedByteAndShortPacket.decreaseSoundEffectVolume(-9372);
              }
              if (this.field_e.isRightKey((byte) -73) &&
                256 > AnimatedSpriteParticle.field_u) {
                var5 = 1;
                CreatureEvent.increaseSoundEffectsVolume((byte) 62);
              }
              if (var5 == 0) {
                break regionExit2;
              }
              if (this.field_e.isPointerPressed(param0 ^ -38) &&
                LevitateEvent.field_q >= ResourceArchive.field_b) {
                break regionExit2;
              }
              EmailDomainAndSampleSupport.playSoundEffect(AirstrikeSpecial.field_r[0], true);
              LevitateEvent.field_q = 20 + ResourceArchive.field_b;
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16) &&
              (decompiledFrameRemainder15) &&
              (decompiledFrameRemainder14) &&
              (decompiledFrameRemainder13) &&
              (decompiledFrameRemainder12) &&
              (decompiledFrameRemainder11) &&
              (decompiledFrameRemainder10)) {
              if (this.field_e.isHomeKey(-9907)) {
                FlyCaptureAnimation.setSharedAudioVolume(-119, 0);
              }
              if (this.field_e.isEndKey(param0 + 37)) {
                FlyCaptureAnimation.setSharedAudioVolume(-52, 230);
              }
              if (this.field_e.isPointerPressed(param0 ^ -38)) {
                var6Lifetime1 = -89 + (this.getButtonLeft(param1, true) + this.getButtonRight(param1, 40)) + CreatureAttackAnimation.field_n >> 1;
                var7Lifetime1 = -var6Lifetime1 + CreatureProfileDialog.field_p;
                var8Lifetime1 = var7Lifetime1 * 230 / 89;
                if (var8Lifetime1 > 0) {
                  if (230 > var8Lifetime1) {
                    FlyCaptureAnimation.setSharedAudioVolume(81, var8Lifetime1);
                    if (var9 != 0) {
                      FlyCaptureAnimation.setSharedAudioVolume(param0 ^ -87, 230);
                      FlyCaptureAnimation.setSharedAudioVolume(-97, 0);
                    }
                  } else {
                    FlyCaptureAnimation.setSharedAudioVolume(param0 ^ -87, 230);
                    if (var9 != 0) {
                      FlyCaptureAnimation.setSharedAudioVolume(-97, 0);
                    }
                  }
                } else {
                  FlyCaptureAnimation.setSharedAudioVolume(-97, 0);
                }
              }
              if (this.field_e.isLeftKey(param0 ^ 88)) {
                MusicVolumeAndLocalizedStartupState.decreaseMusicVolume((byte) -107);
              }
              if (!this.field_e.isRightKey((byte) -73)) {
                break regionExit2;
              }
              Bzip2State.increaseSoundEffectsVolume(16964);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16) &&
              (decompiledFrameRemainder15) &&
              (decompiledFrameRemainder14) &&
              (decompiledFrameRemainder13) &&
              (decompiledFrameRemainder12) &&
              (decompiledFrameRemainder11)) {
              if (!this.field_e.isSelectionActivated(0)) {
                break regionExit1;
              }
              if (null == GameOptionValueList.field_c) {
                AccountDialogAndTextJoinState.resetAccountDialogTheme(param2, false);
                if (var9 == 0) {
                  break regionExit2;
                }
              }
              FridgeRoutePlanner.leaveFullscreen((byte) 119);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16) &&
              (decompiledFrameRemainder15) &&
              (decompiledFrameRemainder14) &&
              (decompiledFrameRemainder13) &&
              (decompiledFrameRemainder12)) {
              if (!this.field_e.isSelectionActivated(0)) {
                break regionExit2;
              }
              if (null != ActiveBattleScreenState.field_c) {
                ((BattleScreenBase) ((Object) ActiveBattleScreenState.field_c)).leaveBattleView(8, param2);
              }
              if (LobbyChatEntry.field_f != null) {
                LobbyChatEntry.field_f.resetFridgeView(param2, false);
              }
              PasswordSubstringAndLoginState.field_d = false;
              OrbitingCreatureHighlight.field_h = false;
              ByteStorage.field_b = true;
              if (CreatureBounceAnimation.field_m.hasCompletedFridgeTutorial((byte) 102)) {
                break regionExit1;
              }
              if (!AttackUpAllAnimation.isAccountBackActionPending(param0 - 29881)) {
                SpiltMilkSpecial.writeLobbyServiceResetRequest((byte) -69);
              }
              CreatureBounceAnimation.field_m.resetToDefaultProfile(param0 ^ -27157);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16) &&
              (decompiledFrameRemainder15) &&
              (decompiledFrameRemainder14) &&
              (decompiledFrameRemainder13)) {
              if (!this.field_e.isSelectionActivated(param0 + 38)) {
                break regionExit1;
              }
              ActiveBattleScreenState.field_c.field_e.sendOnlineBattleCommand(param0 + 97);
              FramedMessageDialog.switchClientScreenMode(true, -1, param2);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16) &&
              (decompiledFrameRemainder15) &&
              (decompiledFrameRemainder14)) {
              if (!this.field_e.isSelectionActivated(0)) {
                break regionExit1;
              }
              ActiveBattleScreenState.field_c.field_e.markPlayerExitedBattle(-111);
              FramedMessageDialog.switchClientScreenMode(true, -1, param2);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16) &&
              (decompiledFrameRemainder15)) {
              if (!this.field_e.isSelectionActivated(0)) {
                break regionExit2;
              }
              if (null != UiComponent.field_fb) {
                break regionExit2;
              }
              ActiveBattleScreenState.field_c.field_e.sendBattleExitCommand((byte) 27);
              FramedMessageDialog.switchClientScreenMode(true, -1, param2);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17) &&
              (decompiledFrameRemainder16)) {
              if (!this.field_e.isSelectionActivated(0)) {
                break regionExit2;
              }
              if (!this.canUseMenuButton(param1, param0 ^ -26927)) {
                break regionExit1;
              }
              this.openAccountScreenFromMenu(param2, param0 - 17769);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder17)) {
              if ((null == UiComponent.field_fb ||
                !UiComponent.field_fb.field_e.field_a) &&
                (ActiveBattleScreenState.field_c == null ||
                !ActiveBattleScreenState.field_c.field_e.field_a)) {
                if (!this.field_e.isSelectionActivated(0)) {
                  break regionExit2;
                }
                if (!this.canUseMenuButton(param1, 26891)) {
                  break regionExit2;
                }
                FridgeViewProgressState.field_c = -3;
                ((BattleScreenBase) ((Object) ActiveBattleScreenState.field_c)).leaveBattleView(8, param2);
                PasswordSubstringAndLoginState.field_d = false;
                Crc32Table.handleCurrentTutorialEvent(39, (byte) -97);
                if (var9 == 0) {
                  break regionExit2;
                }
              }
              if (!this.field_e.isSelectionActivated(0)) {
                break regionExit2;
              }
              if (!this.canUseMenuButton(param1, param0 ^ -26927)) {
                break regionExit1;
              }
              this.openAccountScreenFromMenu(param2, -17807);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18)) {
              if (!this.field_e.isSelectionActivated(param0 ^ -38)) {
                break regionExit1;
              }
              ClearCreatureStatusEffect.field_i = 0;
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19)) {
              if (!this.field_e.isSelectionActivated(0)) {
                break regionExit2;
              }
              ClearCreatureStatusEffect.field_i = 1;
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20)) {
              if (!this.field_e.isSelectionActivated(0)) {
                break regionExit1;
              }
              if (9 == this.field_b) {
                var12 = (String) null;
                LeaderboardAndTutorialState.setClientTransitionTarget(8, (String) null, false);
                if (var9 == 0) {
                  break regionExit2;
                }
              }
              if (7 != this.field_b &&
                OhNoEvent.field_s != 5) {
                break regionExit2;
              }
              LeaderboardAndTutorialState.setClientTransitionTarget(this.field_b, AxisScrollbar.field_Ib, false);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21)) {
              if (!this.field_e.isSelectionActivated(0)) {
                break regionExit2;
              }
              if (!this.canUseMenuButton(param1, 26891)) {
                break regionExit1;
              }
              RasterClipScratch.field_a = RasterClipScratch.field_a - 1;
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22)) {
              if (!this.field_e.isSelectionActivated(param0 ^ -38)) {
                break regionExit2;
              }
              if (!this.canUseMenuButton(param1, param0 + 26929)) {
                break regionExit1;
              }
              RasterClipScratch.field_a = RasterClipScratch.field_a + 1;
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if (decompiledFrameRemainder23) {
              if (!this.field_e.isSelectionActivated(param0 + 38)) {
                break regionExit1;
              }
              ArmPetAttackEffect.openQuitPage(CreatureFeedingTutorialLesson.getActiveClientApplet(-31768), 124);
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if (!this.field_e.isSelectionActivated(param0 + 38)) {
            }
          }
        }
    }

    private final void openAccountScreenFromMenu(boolean param0, int param1) {
        if (PasswordSubstringAndLoginState.field_d) {
          FramedMessageDialog.switchClientScreenMode(true, -5, param0);
        }
        if (param1 != -17807) {
          field_d = (IndexedSprite) null;
        }
        if (DirectionalCreatureSpriteReveal.field_n) {
          CreatureOrder.writeLobbyGameSelectionRequest(11, 0, false);
        }
    }

    final void drawEnabledMenuButtons(boolean param0) {
        int var2;
        int var3;
        boolean stackIn_10_1 = false;
        var3 = BachelorFridge.field_y;
        if (!param0) {
          this.field_b = 117;
        }
        var2 = 0;
        while (this.field_e.field_e > var2) {
          if (var3 == 0) {
            if (this.isMenuButtonEnabled(var2, 19950)) {
              stackIn_10_1 = (~this.field_e.field_g == ~var2);
              this.drawMenuButton(stackIn_10_1, var2, 0);
            }
            var2++;
            continue;
          }
          break;
        }
    }

    final String getMenuButtonLabel(boolean param0, int param1) {
        String var3;
        int var4;
        var4 = BachelorFridge.field_y;
        var3 = ArenaBoardLayout.field_k[param1];
        if (param0) {
          field_d = (IndexedSprite) null;
        }
        boolean decompiledFrameRemainder0 = true;
        if (param1 == 8) {
          if (DirectionalCreatureParticleSweep.field_o == 0 ||
            ClientModeAndKeyboardState.field_m == 0 ||
            11 == DirectionalCreatureParticleSweep.field_o ||
            ClientModeAndKeyboardState.field_m == 11) {
            var3 = ArenaBoardLayout.field_k[7];
            decompiledFrameRemainder0 = (var4 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (1 != DirectionalCreatureParticleSweep.field_o &&
              ClientModeAndKeyboardState.field_m != 1) {
              if (2 != DirectionalCreatureParticleSweep.field_o &&
                ClientModeAndKeyboardState.field_m != 2 &&
                DirectionalCreatureParticleSweep.field_o != 3 &&
                ClientModeAndKeyboardState.field_m != 3 &&
                4 != DirectionalCreatureParticleSweep.field_o &&
                ClientModeAndKeyboardState.field_m != 4) {
                if (~ClientModeAndKeyboardState.field_m == ~DirectionalCreatureParticleSweep.field_o) {
                  var3 = ArenaBoardLayout.field_k[7];
                  if (var4 != 0) {
                    var3 = MassPoisonSpecial.field_t;
                    var3 = BananarangAnimation.field_E;
                  }
                }
              } else {
                var3 = MassPoisonSpecial.field_t;
                if (var4 != 0) {
                  var3 = BananarangAnimation.field_E;
                }
              }
            } else {
              var3 = BananarangAnimation.field_E;
            }
          }
        }
        return var3;
    }

    private final void drawCreatureSkillsHelp(byte param0) {
        Sprite dupTemp$1 = null;
        int var2;
        int var3;
        int var4;
        int var5;
        if (null == ChatVisibilityState.field_a) {
          boolean decompiledSharedTail0 = (null == ColorizeOperator.field_k);
          if (!decompiledSharedTail0) {
            ChatVisibilityState.field_a = ColorizeOperator.field_k;
            decompiledSharedTail0 = (BachelorFridge.field_y != 0);
          }
          if (decompiledSharedTail0) {
            dupTemp$1 = FullHealEvent.loadFirstColorSpriteByName("creatureviewer_bg", IterableNodeHashTable.field_a, "basic", (byte) 58);
            ColorizeOperator.field_k = dupTemp$1;
            ChatVisibilityState.field_a = dupTemp$1;
          }
          BoardChange.field_i = new CreatureSpriteRenderer(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
          BoardChange.field_i.setAnimationSequence(false, 1, 1, true, 0);
          SoundCache.field_d = new CreatureSpriteRenderer(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
          SoundCache.field_d.setAnimationSequence(false, 1, 1, true, 0);
        }
        var2 = 590;
        LinkTextWidget.field_D.drawText(EventAnimation.field_k[0], 25, 30, FullHealAnimation.field_v, -1);
        var3 = 0;
        var3++;
        var3 = var3 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_k[1], 25, 30 + var3 * MidiNoteMask.field_g.field_u, var2, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var4 = 35 + MidiNoteMask.field_g.field_u * var3 + ChatVisibilityState.field_a.field_p / 4;
        VoronoiNoiseOperator.field_r.draw(25, var4 - VoronoiNoiseOperator.field_r.field_p / 2);
        BoardChange.field_i.advanceAnimation(11);
        SoundCache.field_d.advanceAnimation(11);
        BoardChange.field_i.drawCreature(false, false, 2048, 2048, 0, -121, 256, VoronoiNoiseOperator.field_r.field_q + 45, -(3 * AlternateUsernameCredentials.field_i.field_p / 8) + var4);
        ChatVisibilityState.field_a.drawScaled(615 - ChatVisibilityState.field_a.field_q / 2, -(ChatVisibilityState.field_a.field_p / 4) + var4, ChatVisibilityState.field_a.field_q / 2, ChatVisibilityState.field_a.field_p / 2);
        SoundCache.field_d.drawCreature(false, false, 2048, 2048, 0, -46, 256, 615 - ChatVisibilityState.field_a.field_q * 15 / 32, var4 - AlternateUsernameCredentials.field_i.field_p * 29 / 64);
        SoftwareRasterizer.fillRectangle(45 + VoronoiNoiseOperator.field_r.field_q, var4 - 5, 20, 4, 3518976);
        SoftwareRasterizer.fillRectangle(53 + VoronoiNoiseOperator.field_r.field_q, var4 - 13, 4, 20, 3518976);
        SoftwareRasterizer.fillRectangle(163 + VoronoiNoiseOperator.field_r.field_q, -8 + var4, 20, 4, 3518976);
        SoftwareRasterizer.fillRectangle(VoronoiNoiseOperator.field_r.field_q + 163, var4 - 2, 20, 4, 3518976);
        var5 = -116 % ((-51 - param0) / 57);
        var3 += 16;
        LinkTextWidget.field_D.drawText(EventAnimation.field_k[2], 25, 40 + MidiNoteMask.field_g.field_u * var3, FullHealAnimation.field_v, -1);
        var3++;
        var3 = var3 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_k[3], 25, 40 + MidiNoteMask.field_g.field_u * var3, var2, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
    }

    private final void moveKeyboardSelection(int param0) {
        int var2;
        int var3;
        int var4;
        int stackIn_5_0 = 0;
        int stackIn_8_0 = 0;
        var4 = BachelorFridge.field_y;
        if (param0 != 89) {
          this.drawSelectedHelpPage(57);
        }
        stackIn_5_0 = (!this.canUseMenuButton(0, 26891)) ? 1 : 0;
        var2 = stackIn_5_0;
        stackIn_8_0 = (this.canUseMenuButton(2, 26891)) ? 2 : 1;
        boolean decompiledFrameRemainder0 = true;
        var3 = stackIn_8_0;
        if (!this.field_e.isPointerPressed(0)) {
          if (TileSpriteParticleAnimation.field_k == 96) {
            if (this.field_e.field_g <= var2) {
              this.field_e.setKeyboardSelection(114, var3);
              if (var4 != 0) {
                this.field_e.setKeyboardSelection(param0 ^ 56, -1 + this.field_e.field_g);
              }
            } else {
              this.field_e.setKeyboardSelection(param0 ^ 56, -1 + this.field_e.field_g);
            }
          }
          if (97 != TileSpriteParticleAnimation.field_k) {
            this.field_e.resetSelectionEvents(true);
            decompiledFrameRemainder0 = false;
          }
          else {
            if (!(this.field_e.field_g >= 0) ||
              !(this.field_e.field_g < var3)) {
              this.field_e.setKeyboardSelection(param0 ^ 2, var2);
              if (var4 != 0) {
                this.field_e.setKeyboardSelection(118, this.field_e.field_g + 1);
              }
            } else {
              this.field_e.setKeyboardSelection(118, this.field_e.field_g + 1);
            }
          }
        }
        if (decompiledFrameRemainder0) {
          this.field_e.resetSelectionEvents(true);
        }

    }

    int getButtonTop(int param0, byte param1) {
        int var3;
        int var4;
        int stackIn_14_0 = 0;
        if (this.field_b == 6) {
          if (0 != param0 &&
            2 != param0) {
            return DiscreteSliderWidget.field_F;
          }
          return BufferedSocket.field_h[this.field_b];
        }
        if (param1 >= -38) {
          this.field_b = -66;
        }
        if (2 != this.field_b &&
          this.field_b != 4) {
          return BufferedSocket.field_h[this.field_b] + BufferedSocket.field_o[this.field_b] * param0;
        }
        var3 = BufferedSocket.field_h[this.field_b] + param0 * BufferedSocket.field_o[this.field_b];
        stackIn_14_0 = (MoveInfoPanel.usesLimitedContent((byte) -24)) ? 4 : 5;
        var4 = stackIn_14_0;
        if (param0 >= var4) {
          var3 = BufferedSocket.field_o[this.field_b] * (-var4 + param0) + 294;
        }
        return var3;
    }

    boolean isMenuButtonEnabled(int param0, int param1) {
        if (this.field_b == 6) {
          if (0 == param0 &&
            RasterClipScratch.field_a == 0) {
            return false;
          }
          if (param0 == 2 &&
            RasterClipScratch.field_a == 5) {
            return false;
          }
        }
        if (param1 != 19950) {
          field_d = (IndexedSprite) null;
        }
        if (this.field_b != 3) {
          return true;
        }
        if (param0 == 0 &&
          UiComponent.field_fb != null) {
          return false;
        }
        return true;
    }

    private final void drawHelpPageBackground(int param0) {
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int stackIn_11_0 = 0;
        int var2Lifetime1;
        var4 = BachelorFridge.field_y;
        var2 = 0;
        scanLoop1: while (true) {
          if (var2 < 640) {
            stackIn_11_0 = 0;
            if (var4 != 0) {
              break scanLoop1;
            }
            var3 = stackIn_11_0;
            while (480 > var3) {
              FlyCaptureFollowupAnimation.field_f.draw(var2, var3);
              var3 = var3 + FlyCaptureFollowupAnimation.field_f.field_p;
            }
            var2 = var2 + FlyCaptureFollowupAnimation.field_f.field_q;
            continue scanLoop1;
          }
          SoftwareRasterizer.fillRoundedRectangleAlpha(10, 10, 620, 460, 10, 0, 192);
          stackIn_11_0 = -124 % ((param0 - 65) / 33);
          break;
        }
        var2Lifetime1 = stackIn_11_0;
        MidiNoteMask.field_g.drawRightAligned(BoardChange.formatSixStepProgress((byte) -117, RasterClipScratch.field_a), 600, 460, FullHealAnimation.field_v, -1);
        return;
    }

    int getButtonRight(int param0, int param1) {
        if (this.field_b == 6) {
          if (param0 != 0 &&
            param0 != 2) {
            if (DirectionalCreatureParticleSweep.field_o != 0 &&
              ClientModeAndKeyboardState.field_m != 0) {
              return this.getButtonLeft(param0, true) + 150;
            }
            return 60 + this.getButtonLeft(param0, true);
          }
          return this.getButtonLeft(param0, true) + OrbitingCreatureHighlight.field_j.field_p / 2;
        }
        if (param1 != 40) {
          this.field_e = (MenuSelectionState) null;
        }
        return BufferedSocket.field_l[this.field_b];
    }

    public static void releaseStatics(boolean param0) {
        field_d = null;
        field_f = null;
        if (!param0) {
          return;
        }
        field_a = null;
        field_c = null;
    }

    private final void drawSelectedHelpPage(int param0) {
        int var2;
        int var3;
        regionExit1: {
          regionExit2: {
            regionExit3: {
              regionExit4: {
                regionExit5: {
                  boolean decompiledFrameRemainder0 = true;
                  var3 = BachelorFridge.field_y;
                  this.drawHelpPageBackground(116);
                  this.drawEnabledMenuButtons(true);
                  var2 = RasterClipScratch.field_a;
                  if ((0 != var2 ||
                    var3 != 0) &&
                    (decompiledFrameRemainder0 = (var2 != 1))) {
                    if (var2 == 2 &&
                      var3 == 0) {
                      break regionExit5;
                    }
                    if (var2 == 3 &&
                      var3 == 0) {
                      break regionExit4;
                    }
                    if (4 == var2) {
                      break regionExit3;
                    }
                    if (var2 != 5) {
                      break regionExit1;
                    }
                    if (var3 == 0) {
                      break regionExit2;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    this.drawFridgeOverviewHelp(2);
                    if (var3 == 0) {
                      break regionExit1;
                    }
                  }
                  this.drawCreatureStatsHelp(295);
                  if (var3 == 0) {
                    break regionExit1;
                  }
                }
                this.drawCreatureSkillsHelp((byte) -124);
                if (var3 == 0) {
                  break regionExit1;
                }
              }
              this.drawFlyAndMaggotHelpAnimation((byte) -56);
              if (var3 == 0) {
                break regionExit1;
              }
            }
            this.drawArenaTerrainHelp(-46);
            if (var3 == 0) {
              break regionExit1;
            }
          }
          this.drawMatchRewardsHelp((byte) 110);
        }
        if (param0 != 4) {
          this.onMenuExit(-58);
        }
    }

    void updateMenu(int param0) {
        boolean stackIn_6_0 = false;
        int var2 = 0;
        int var3 = 0;
        var3 = BachelorFridge.field_y;
        if (param0 != 8456) {
          return;
        }
        if (this.field_b == 11) {
          stackIn_6_0 = !(RefreshingAnimation.scheduleDefaultReconnect(-8774));
          var2 = FullscreenStatusDialog.updateMembershipSlides(stackIn_6_0, param0 ^ 8456);
          if (var2 == 3) {
            if (null != GameOptionValueList.field_c) {
              FridgeRoutePlanner.leaveFullscreen((byte) 119);
            }
            TextureCubicCurve.openSubscriptionPage(param0 - 38592, CreatureFeedingTutorialLesson.getActiveClientApplet(-31768));
          }
          if (1 == var2) {
            FramedMessageDialog.switchClientScreenMode(true, 0, false);
          }
          if (var2 == 2) {
            FramedMessageDialog.switchClientScreenMode(true, 0, true);
          }
          return;
        }
        if (12 == this.field_b) {
          GameMenuScreen.updateFoodShopControls(true, param0 ^ 19662);
        }
        if (!SliderTickRenderer.field_h &&
          !WeightedObjectCache.field_a &&
          ~this.field_b == ~ClientModeAndKeyboardState.field_m) {
          while (true) {
            if (ClientModeAndKeyboardState.pollKeyboardSnapshotEvent(127)) {
              if (13 == TileSpriteParticleAnimation.field_k) {
                if (this.field_b == 3) {
                  continue;
                }
                if (this.field_b != 1 &&
                  2 != this.field_b &&
                  this.field_b != 4 &&
                  this.field_b != 13 ||
                  (ClientModeAndKeyboardState.field_m == 0 ||
                  OhNoEvent.field_s == 0 ||
                  OhNoEvent.field_s == 7 ||
                  OhNoEvent.field_s == 8 ||
                  10 == OhNoEvent.field_s ||
                  OhNoEvent.field_s == 3)) {
                  if (OhNoEvent.field_s == 9) {
                    continue;
                  }
                  if (OhNoEvent.field_s == 0) {
                    continue;
                  }
                  MatchingFieldValidator.selectClientScreen(2, DirectionalCreatureParticleSweep.field_o, DirectionalCreatureParticleSweep.field_o, false);
                  if (var3 == 0) {
                    continue;
                  }
                }
                if (null == ActiveBattleScreenState.field_c &&
                  UiComponent.field_fb == null) {
                  if (this.field_b != 13 ||
                    LobbyChatEntry.field_f != null) {
                    FramedMessageDialog.switchClientScreenMode(true, -3, false);
                    if (var3 == 0) {
                      continue;
                    }
                  }
                  MatchingFieldValidator.selectClientScreen(2, DirectionalCreatureParticleSweep.field_o, DirectionalCreatureParticleSweep.field_o, false);
                  if (var3 == 0) {
                    continue;
                  }
                }
                FramedMessageDialog.switchClientScreenMode(true, -1, false);
                if (var3 == 0) {
                  continue;
                }
              }
              this.handleMenuKeyboardNavigation(false);
              if (this.field_e.field_g == -1) {
                continue;
              }
              this.dispatchMenuButtonAction((byte) -38, this.field_e.field_g, false);
              if (var3 == 0) {
                continue;
              }
            } else {
              this.field_e.updatePointerSelection(this.findMenuButtonAtPoint(false, PointerXState.field_a, QuickChatCategoryDefinition.field_r), -128, this.findMenuButtonAtPoint(false, CreatureProfileDialog.field_p, PointerYAndBoardTileState.field_m));
            }
            if (-1 == this.field_e.field_g) {
              break;
            }
            this.dispatchMenuButtonAction((byte) -38, this.field_e.field_g, true);
            break;
          }
        }

    }

    private final int findMenuButtonAtPoint(boolean param0, int param1, int param2) {
        int var4;
        int var5;
        int var6;
        boolean stackIn_14_0 = false;
        var6 = BachelorFridge.field_y;
        if (param0) {
          GameMenuScreen.releaseStatics(false);
        }
        var4 = 0;
        while (BufferedSocket.field_b[this.field_b].length > var4) {
          var5 = this.getButtonTop(var4, (byte) -115);
          stackIn_14_0 = this.isMenuButtonEnabled(var4, 19950);
          if (var6 != 0) {
            return stackIn_14_0 ? 1 : 0;
          }
          if (stackIn_14_0 &&
            this.getButtonLeft(var4, true) <= param1 &&
            param1 < this.getButtonRight(var4, 40) &&
            var5 <= param2 &&
            param2 < (this.getButtonHeight(105, var4) + var5)) {
            return var4;
          }
          var4++;
        }
        return -1;
    }

    private final void handleMenuKeyboardNavigation(boolean param0) {
        int var3;
        var3 = BachelorFridge.field_y;
        if (OhNoEvent.field_s != 6) {
          if (OhNoEvent.field_s == 5 &&
            !AttackUpAllAnimation.isAccountBackActionPending(-29919)) {
            this.handleHelpPageSelectionKeys(true);
            if (var3 != 0) {
              this.field_e.handleVerticalMenuKeys(true);
              this.moveKeyboardSelection(89);
            }
          } else {
            this.field_e.handleVerticalMenuKeys(true);
            if (var3 != 0) {
              this.moveKeyboardSelection(89);
            }
          }
        } else {
          this.moveKeyboardSelection(89);
        }
        if (param0) {
          this.field_b = 31;
        }
    }

    void onMenuExit(int param0) {
        if (this.field_b == 5) {
          IncomingGamePacketState.field_b = null;
        }
        if (param0 != -5) {
          field_c = (String) null;
        }
    }

    int getButtonHeight(int param0, int param1) {
        int var3 = -128 / ((param0 + 64) / 38);
        return 36;
    }

    GameMenuScreen(int param0) {
        this.field_b = param0;
        this.field_e = new MenuSelectionState(BufferedSocket.field_b[this.field_b].length);
    }

    void drawMenuButton(boolean param0, int param1, int param2) {
        int stackIn_36_0 = 0;
        int var4;
        int var5_int;
        String var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var15;
        int var16;
        int[] var20;
        int var4Lifetime1;
        int var6Lifetime1;
        var16 = BachelorFridge.field_y;
        if (this.field_b == 6 && (param1 == 0 ||
          param1 == 2)) {
          var4 = this.getButtonLeft(param1, true) + OrbitingCreatureHighlight.field_j.field_p / 4;
          var5_int = this.getButtonTop(param1, (byte) -88) + OrbitingCreatureHighlight.field_j.field_q / 4;
          var6 = 16384;
          if (2 == param1) {
            var6 = -16384;
          }
          if (param0) {
            WaveformOperator.field_p.drawRotated(var6, var5_int, var4, -1049413117, 2048);
            if (var16 == 0) {
              return;
            }
          }
          OrbitingCreatureHighlight.field_j.drawRotated(var6, var5_int, var4, -1049413117, 2048);
          return;
        }
        var4Lifetime1 = BufferedSocket.field_b[this.field_b][param1];
        var5 = this.getMenuButtonLabel(false, var4Lifetime1);
        var6Lifetime1 = FridgeFontState.field_l.stringWidth(var5);
        var7 = this.getButtonLeft(param1, true);
        var8 = this.getButtonRight(param1, 40);
        var9 = this.getButtonTop(param1, (byte) -121);
        if (var4Lifetime1 == 20 ||
          var4Lifetime1 == 21) {
          var6Lifetime1 = CreatureAttackAnimation.field_n + 103;
        }
        boolean decompiledFrameRemainder0 = true;
        var10 = -var6Lifetime1 + (var7 + var8) >> 1;
        var11 = this.getButtonHeight(-22, param1);
        this.getButtonHeight(param2 ^ param2, param1);
        var12 = 0;
        var13 = 0;
        if (this.field_b != 15 &&
          this.field_b != 1 &&
          this.field_b != 2 &&
          this.field_b != 4) {
          if (1 == var4Lifetime1 &&
            null != CreatureBounceAnimation.field_m && (!CreatureBounceAnimation.field_m.hasCompletedFridgeTutorial((byte) 103) ||
            CreatureBounceAnimation.field_m.field_e.field_m.countWithOffset(0) == 0)) {
            var12 = 5921370;
            var13 = 5921370;
            decompiledFrameRemainder0 = (var16 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (param0) {
              var13 = 4500243;
              var12 = 6939164;
              decompiledFrameRemainder0 = (var16 != 0);
            }
            if (decompiledFrameRemainder0) {
              var12 = 3260416;
              var13 = 1789952;
              if (var16 != 0) {
                if (param0) {
                  var13 = 15854080;
                  var12 = 15854080;
                  var12 = 16763392;
                  var13 = 16763392;
                } else {
                  var12 = 16763392;
                  var13 = 16763392;
                }
              }
            }
          }
        } else {
          if (param0) {
            var13 = 15854080;
            var12 = 15854080;
            if (var16 != 0) {
              var12 = 16763392;
              var13 = 16763392;
            }
          } else {
            var12 = 16763392;
            var13 = 16763392;
          }
        }
        var20 = PassiveMoveDefinition.interpolateRgbGradient(var12, 32, param2 + 16763049, var13);
        LobbyOptionWidget.renderMessageLineToSprite(true, var20, var5, var10, false, var9 + LinkTextWidget.field_D.field_u);
        if (20 == var4Lifetime1 ||
          var4Lifetime1 == 21) {
          var10 = var10 + CreatureAttackAnimation.field_n;
          FoodCategoryAndSoundBarAssets.field_c.drawOpaque(var10, var9);
          SoftwareRasterizer.saveClip(BattleScreenBase.field_c);
          if (var4Lifetime1 != 20) {
            stackIn_36_0 = 89 * DelayedGamePacket.field_k / 230;
          } else {
            stackIn_36_0 = 89 * AnimatedSpriteParticle.field_u / 256;
          }
          var15 = stackIn_36_0;
          var15 += 7;
          SoftwareRasterizer.setClip(var10, var9, var15 + var10, var9 + var11);
          BacteriumLandingAnimation.field_j.drawOpaque(var10, var9);
          SoftwareRasterizer.restoreClip(BattleScreenBase.field_c);
          ClientCanvasLayoutState.field_c.draw(-ClientCanvasLayoutState.field_c.field_q + 2 * var15 + 2 * var10 >> 1, -var11 + (2 * ClientCanvasLayoutState.field_c.field_p + var9 * 2) >> 1);
        }
    }

    private final void handleHelpPageSelectionKeys(boolean param0) {
        int var3;
        var3 = BachelorFridge.field_y;
        if (TileSpriteParticleAnimation.field_k == 96) {
          if (this.field_e.field_g <= 0) {
            this.field_e.setKeyboardSelection(105, 1);
            if ((var3 != 0) &&
              (this.field_e.field_g != 2)) {
              this.field_e.setKeyboardSelection(115, 0);
            }
          } else {
            if (this.field_e.field_g != 2) {
              this.field_e.setKeyboardSelection(115, 0);
            }
          }
        }
        if (97 == TileSpriteParticleAnimation.field_k) {
          if (this.field_e.field_g != 1) {
            if (this.field_e.field_g != 2) {
              this.field_e.setKeyboardSelection(109, 1);
              if (var3 != 0) {
                this.field_e.setKeyboardSelection(106, 0);
              }
            }
          } else {
            this.field_e.setKeyboardSelection(106, 0);
          }
        }
        if (TileSpriteParticleAnimation.field_k == 99) {
          if (this.field_e.field_g >= 0 &&
            this.field_e.field_g <= 1) {
            this.field_e.setKeyboardSelection(89, 2);
            if (var3 != 0) {
              this.field_e.setKeyboardSelection(108, ClearCreatureStatusEffect.field_i);
            }
          } else {
            this.field_e.setKeyboardSelection(108, ClearCreatureStatusEffect.field_i);
          }
        }
        if (98 == TileSpriteParticleAnimation.field_k) {
          if (this.field_e.field_g != 2) {
            this.field_e.setKeyboardSelection(91, 2);
            if (var3 != 0) {
              this.field_e.setKeyboardSelection(100, ClearCreatureStatusEffect.field_i);
            }
          } else {
            this.field_e.setKeyboardSelection(100, ClearCreatureStatusEffect.field_i);
          }
        }
        this.field_e.resetSelectionEvents(param0);
    }

    void onMenuEnter(boolean param0, int param1) {
        int var3 = 0;
        if (11 == this.field_b) {
          var3 = -1;
        }
        if (this.field_e.field_g != -1) {
          var3 = this.field_e.field_g;
        }
        this.field_e.initializeMenuSelection(param0, 115, this.findMenuButtonAtPoint(false, CreatureProfileDialog.field_p, PointerYAndBoardTileState.field_m), var3);
        LevitateEvent.field_q = ResourceArchive.field_b;
        if (param1 != 32) {
          this.drawCreatureSkillsHelp((byte) -76);
        }
    }

    private final void drawArenaTerrainHelp(int param0) {
        int var2 = 590;
        LinkTextWidget.field_D.drawText(EventAnimation.field_t[0], 25, 30, FullHealAnimation.field_v, -1);
        int var3 = 0;
        var3 += 2;
        MidiNoteMask.field_g.drawText(EventAnimation.field_t[1], 25, 30 + MidiNoteMask.field_g.field_u * var3, 3518976, -1);
        var3++;
        AppletContainerAndAudioProviderState.field_a[0].field_b[80].drawScaled(25, 30 + var3 * MidiNoteMask.field_g.field_u, 64, 32);
        var3 = var3 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_t[2], 99, var3 * MidiNoteMask.field_g.field_u + 30, -64 + (var2 - 10), 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var3++;
        AppletContainerAndAudioProviderState.field_a[2].field_b[80].drawScaled(25, 30 + var3 * MidiNoteMask.field_g.field_u, 64, 32);
        var3 = var3 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_t[3], 99, 30 + MidiNoteMask.field_g.field_u * var3, -10 + var2 - 64, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var3++;
        AppletContainerAndAudioProviderState.field_a[1].field_b[80].drawScaled(25, var3 * MidiNoteMask.field_g.field_u + 30, 64, 32);
        var3 = var3 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_t[4], 99, MidiNoteMask.field_g.field_u * var3 + 30, var2 - 64 - 10, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var3 += 4;
        if (param0 > -20) {
          this.drawMatchRewardsHelp((byte) 26);
        }
        LinkTextWidget.field_D.drawText(EventAnimation.field_t[5], 25, 30 + MidiNoteMask.field_g.field_u * var3, FullHealAnimation.field_v, -1);
        var3++;
        AppletContainerAndAudioProviderState.field_a[0].field_b[120].drawScaled(25, 30 + var3 * MidiNoteMask.field_g.field_u, 64, 32);
        AppletContainerAndAudioProviderState.field_a[2].field_b[120].drawScaled(89, MidiNoteMask.field_g.field_u * var3 + 30, 64, 32);
        AppletContainerAndAudioProviderState.field_a[1].field_b[120].drawScaled(153, 30 + MidiNoteMask.field_g.field_u * var3, 64, 32);
        MidiNoteMask.field_g.drawText(EventAnimation.field_t[6], 227, 30 + (MidiNoteMask.field_g.field_u * (var3 + 1) + 3 * MidiNoteMask.field_g.field_u / 8), 3518976, -1);
        var3 += 3;
        AppletContainerAndAudioProviderState.field_a[0].field_b[88].drawScaled(25, 30 + MidiNoteMask.field_g.field_u * var3, 64, 32);
        AppletContainerAndAudioProviderState.field_a[2].field_b[88].drawScaled(89, MidiNoteMask.field_g.field_u * var3 + 30, 64, 32);
        AppletContainerAndAudioProviderState.field_a[1].field_b[88].drawScaled(153, 30 + MidiNoteMask.field_g.field_u * var3, 64, 32);
        var3 = var3 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_t[7], 227, 30 + MidiNoteMask.field_g.field_u * var3, -10 + (-192 + var2), 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var3 += 2;
        AppletContainerAndAudioProviderState.field_a[0].field_b[80].drawScaled(25, 30 + MidiNoteMask.field_g.field_u * var3, 64, 32);
        AppletContainerAndAudioProviderState.field_a[0].field_b[103].drawScaled(25, 30 + MidiNoteMask.field_g.field_u * var3, 64, 32);
        AppletContainerAndAudioProviderState.field_a[0].field_b[95].drawScaled(25, -32 + (30 + var3 * MidiNoteMask.field_g.field_u), 64, 32);
        AppletContainerAndAudioProviderState.field_a[2].field_b[80].drawScaled(89, 30 + var3 * MidiNoteMask.field_g.field_u, 64, 32);
        AppletContainerAndAudioProviderState.field_a[2].field_b[103].drawScaled(89, var3 * MidiNoteMask.field_g.field_u + 30, 64, 32);
        AppletContainerAndAudioProviderState.field_a[2].field_b[95].drawScaled(89, var3 * MidiNoteMask.field_g.field_u + 30 - 32, 64, 32);
        AppletContainerAndAudioProviderState.field_a[1].field_b[80].drawScaled(153, MidiNoteMask.field_g.field_u * var3 + 30, 64, 32);
        AppletContainerAndAudioProviderState.field_a[1].field_b[103].drawScaled(153, 30 + MidiNoteMask.field_g.field_u * var3, 64, 32);
        AppletContainerAndAudioProviderState.field_a[1].field_b[95].drawScaled(153, 30 + var3 * MidiNoteMask.field_g.field_u - 32, 64, 32);
        var3 = var3 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_t[8], 227, 30 + (var3 * MidiNoteMask.field_g.field_u - MidiNoteMask.field_g.field_u / 2), -192 + var2 - 10, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var3++;
        AppletContainerAndAudioProviderState.field_a[0].field_b[80].drawScaled(25, 30 + MidiNoteMask.field_g.field_u * var3, 64, 32);
        AppletContainerAndAudioProviderState.field_a[0].field_b[109].drawScaled(25, 30 + var3 * MidiNoteMask.field_g.field_u, 64, 32);
        AppletContainerAndAudioProviderState.field_a[2].field_b[80].drawScaled(89, MidiNoteMask.field_g.field_u * var3 + 30, 64, 32);
        AppletContainerAndAudioProviderState.field_a[2].field_b[109].drawScaled(89, 30 + var3 * MidiNoteMask.field_g.field_u, 64, 32);
        AppletContainerAndAudioProviderState.field_a[1].field_b[80].drawScaled(153, 30 + var3 * MidiNoteMask.field_g.field_u, 64, 32);
        AppletContainerAndAudioProviderState.field_a[1].field_b[109].drawScaled(153, 30 + var3 * MidiNoteMask.field_g.field_u, 64, 32);
        MidiNoteMask.field_g.drawText(EventAnimation.field_t[9], 227, (1 + var3) * MidiNoteMask.field_g.field_u + 30 + 3 * MidiNoteMask.field_g.field_u / 8, 3518976, -1);
    }

    void drawMenu(int param0) {
        int var2;
        int var3;
        var3 = BachelorFridge.field_y;
        if (11 == this.field_b) {
          if (!MembershipBenefitsAssets.ensureMembershipBenefitsAssetsLoaded(40)) {
            return;
          }
          TextLinkRegion.loadMembershipInterfaceAssets((byte) -112);
          return;
        }
        if (this.field_b == 12) {
          FishRainSpecial.drawFridgeFoodList(true, 36);
          return;
        }
        if (this.field_b != 6) {
          this.releaseHelpPageGraphics(2);
        }
        if (OhNoEvent.field_s == 0 ||
          OhNoEvent.field_s == 15 ||
          ClientModeAndKeyboardState.field_m == 0 ||
          ClientModeAndKeyboardState.field_m == 15 ||
          ClientModeAndKeyboardState.field_m == 10) {
          this.drawMenuBackground(-12988);
        }
        this.drawMenuTransitionHeader(25428);
        if (param0 != 9) {
          return;
        }
        boolean decompiledFrameRemainder1 = true;
        this.drawEnabledMenuButtons(true);
        if (this.field_b == 6) {
          this.drawSelectedHelpPage(4);
          decompiledFrameRemainder1 = (var3 != 0);
        }
        if (decompiledFrameRemainder1) {
          boolean decompiledFrameRemainder0 = true;
          if (9 == this.field_b) {
            this.drawSaveProgressPrompt(10);
            decompiledFrameRemainder0 = (var3 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (this.field_b == 14) {
              this.drawWaitingForSavegame(param0 - 137);
              if ((var3 != 0) &&
                (this.field_b == 10)) {
                var2 = LinkTextWidget.field_D.lineCount(LevitateEvent.field_s, 480);
                FridgeViewProgressState.drawNineSliceFrame(NumericDateInputWidget.field_J[0].field_n + 480 + NumericDateInputWidget.field_J[2].field_n, -NumericDateInputWidget.field_J[0].field_n + 80, (byte) 113, 30 * var2 + (NumericDateInputWidget.field_J[0].field_o + NumericDateInputWidget.field_J[6].field_o), NumericDateInputWidget.field_J, -NumericDateInputWidget.field_J[0].field_o + (200 - LinkTextWidget.field_D.field_u));
                LinkTextWidget.field_D.drawParagraph(LevitateEvent.field_s, 80, 188, 480, 1000, 3518976, -1, 0, 0, 30);
              }
            } else {
              if (this.field_b == 10) {
                var2 = LinkTextWidget.field_D.lineCount(LevitateEvent.field_s, 480);
                FridgeViewProgressState.drawNineSliceFrame(NumericDateInputWidget.field_J[0].field_n + 480 + NumericDateInputWidget.field_J[2].field_n, -NumericDateInputWidget.field_J[0].field_n + 80, (byte) 113, 30 * var2 + (NumericDateInputWidget.field_J[0].field_o + NumericDateInputWidget.field_J[6].field_o), NumericDateInputWidget.field_J, -NumericDateInputWidget.field_J[0].field_o + (200 - LinkTextWidget.field_D.field_u));
                LinkTextWidget.field_D.drawParagraph(LevitateEvent.field_s, 80, 188, 480, 1000, 3518976, -1, 0, 0, 30);
              }
            }
          }
        }

    }

    private final void releaseHelpPageGraphics(int param0) {
        TwoAxisScrollPane.field_yb = (Sprite[][]) null;
        ChatVisibilityState.field_a = null;
        if (param0 != 2) {
          this.field_e = (MenuSelectionState) null;
        }
        TimedAreaAttackAnimation.field_r = null;
        BacteriumBubbleAnimation.field_k = null;
        BoardChange.field_i = null;
        SoundCache.field_d = null;
        SuperSpeedAllAnimation.field_z = null;
        AttackUpAllAnimation.field_y = null;
    }

    private final void drawFridgeOverviewHelp(int param0) {
        int var2 = 0;
        LinkTextWidget.field_D.drawText(EventAnimation.field_j[0], 25, 30, FullHealAnimation.field_v, -1);
        var2++;
        var2 = var2 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_j[1], 25, -10 + (MidiNoteMask.field_g.field_u * var2 + 40), 590, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var2 += 2;
        MidiNoteMask.field_g.drawText(EventAnimation.field_j[2], 25, 40 - (-(var2 * MidiNoteMask.field_g.field_u) + 10), 3518976, -1);
        FridgeTutorialAndAssetState.field_n.draw(25, 40 + var2 * MidiNoteMask.field_g.field_u);
        int var4 = 10 + (25 + FridgeTutorialAndAssetState.field_n.field_q);
        int var3 = -FridgeTutorialAndAssetState.field_n.field_q + 590;
        var2 = var2 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_j[4], var4, 40 + MidiNoteMask.field_g.field_u * var2, var3, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        FrameAndConfirmButtonPainter.drawBeveledRectangleOutline(315, 3518976, 145, true, var2 * MidiNoteMask.field_g.field_u + 40 - MidiNoteMask.field_g.field_u / 2, 180, 5, (byte) 111, 350);
        var2++;
        WidgetTheme.drawConnectorBrackets(180, 270, -1271, 234, MidiNoteMask.field_g.field_u * (1 + var2) + 40, 350, 5, 3518976);
        var2 = var2 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_j[5], var4, 40 + MidiNoteMask.field_g.field_u * var2, var3, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var2++;
        FrameAndConfirmButtonPainter.drawBeveledRectangleOutline(283, 3518976, 215, true, (var2 + 1) * MidiNoteMask.field_g.field_u + 40, 280, 5, (byte) 53, 350);
        var2 = var2 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_j[6], var4, 40 + MidiNoteMask.field_g.field_u * var2, var3, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var2++;
        FrameAndConfirmButtonPainter.drawBeveledRectangleOutline(322, 3518976, 295, true, 40 + MidiNoteMask.field_g.field_u * (var2 + 1), 360, 10, (byte) 64, 350);
        var2 = var2 + MidiNoteMask.field_g.drawParagraph(EventAnimation.field_j[7], var4, var2 * MidiNoteMask.field_g.field_u + 40, var3, 430, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        var3 = FridgeTutorialAndAssetState.field_n.field_q;
        int var5 = 1;
        if (SetMoveSlotCooldownEffect.field_k == 0) {
          var5 = 0;
        }
        MidiNoteMask.field_g.drawParagraph(EventAnimation.field_j[3], 125, -((var5 + 11) * MidiNoteMask.field_g.field_u / param0) + 470, var3, 2 * MidiNoteMask.field_g.field_u, 3518976, -1, 0, 0, MidiNoteMask.field_g.field_u);
        WidgetTheme.drawConnectorBrackets(180, 198, -1271, 32, (-var5 + 3) * MidiNoteMask.field_g.field_u / 2 + 385, 120, 10, 3518976);
        var3 = MidiNoteMask.field_g.stringWidth(EventAnimation.field_j[8]);
        MidiNoteMask.field_g.drawText(EventAnimation.field_j[8], 25, 470 - 3 * MidiNoteMask.field_g.field_u / 2, 3518976, -1);
        WidgetTheme.drawConnectorBrackets(362, 91, -1271, 45, 435, 68, 5, 3518976);
    }

    static {
        field_a = new MonochromeCacheRowSlot(0, 0);
        field_c = "Wallet: ";
        field_f = "Welcome. Click the tooltips to continue.";
    }
}
