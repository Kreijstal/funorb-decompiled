/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreatureDetailsPanel {
    private IndexedGameOptionWidget field_a;
    private IndexedGameOptionWidget[] field_e;
    private CreatureActor field_f;
    static IndexedSprite field_g;
    private BattleScreen field_c;
    private UiComponent field_d;
    boolean field_b;

    final static int getMessagePanelWidth(int param0) {
        if (param0 != 26858) {
          return -90;
        }
        return TextureCubicCurve.field_i - RaiseSpecial.field_p;
    }

    final static void drawMessagePanelRows(int param0) {
        int var3 = 0;
        int stackIn_16_0 = 0;
        String stackIn_22_0 = null;
        int stackIn_26_0 = 0;
        String stackIn_32_0 = null;
        InterfaceFrameSprites stackIn_43_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        long var3_long = 0L;
        int var4 = 0;
        int var5 = 0;
        String var6 = null;
        int var7 = 0;
        int var8 = 0;
        InterfaceFrameSprites var9 = null;
        int var10 = 0;
        int var7Lifetime1;
        int var8Lifetime1;
        var10 = BachelorFridge.field_y;
        try {
          var1_int = HailSpecial.field_s;
          var2 = 0;
          if (2 == BoardChangeAnimation.field_j) {
            var3_long = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73) - LoginPanel.field_P;
            var2 = (int)((-var3_long + 10999L) / 1000L);
            if (0 > var2) {
              var2 = 0;
            }
          }
          for (var3 = 0; var3 < SingleButtonNoticeDialog.field_h.length; var3++) {
            var4 = LobbyConnectionMessages.field_l[var3];
            if (var4 < 0) {
              var5 = CreatureHitFlashAnimation.field_f;
            } else {
              if (ShoppingBagTutorialLesson.field_o.field_g != var4) {
                var5 = QuickChatCategoryDefinition.field_t;
              } else {
                var5 = LobbyTimerAndSpriteDecodeState.field_a;
              }
            }
            var6 = SingleButtonNoticeDialog.field_h[var3];
            if (BoardChangeAnimation.field_j == 2 &&
              var2 == 1) {
              if (GasCloudSpecial.field_p.length < SmallFoodCategoryIcons.field_a.length) {
                stackIn_16_0 = SmallFoodCategoryIcons.field_a.length;
              } else {
                stackIn_16_0 = GasCloudSpecial.field_p.length;
              }
              var7 = stackIn_16_0;
              if (var3 >= 6 &&
                var7 + 6 > var3) {
                if (var3 - 6 + GasCloudSpecial.field_p.length - var7 >= 0) {
                  stackIn_22_0 = GasCloudSpecial.field_p[-6 + var3 + GasCloudSpecial.field_p.length - var7];
                } else {
                  stackIn_22_0 = "";
                }
                var6 = stackIn_22_0;
              }
              if (LoginPacketKind.field_a.length < SectorCacheStore.field_b.length) {
                stackIn_26_0 = SectorCacheStore.field_b.length;
              } else {
                stackIn_26_0 = LoginPacketKind.field_a.length;
              }
              var8 = stackIn_26_0;
              if (var3 >= var7 + 7 &&
                var3 < var8 + 7 + var7) {
                if (-var7 - 7 + var3 >= LoginPacketKind.field_a.length) {
                  stackIn_32_0 = "";
                } else {
                  stackIn_32_0 = LoginPacketKind.field_a[-var7 - 7 + var3];
                }
                var6 = stackIn_32_0;
              }
            }
            if (-2 == var4) {
              var6 = Integer.toString(var2);
            }
            var7Lifetime1 = FreezerPadlockSprite.measureMenuTextWidth(!(0 > var4), -59, var6);
            var8Lifetime1 = -(var7Lifetime1 >> 1) + CreatureBounceAnimation.field_k;
            if (var4 >= 0) {
              if (var4 != ShoppingBagTutorialLesson.field_o.field_g) {
                stackIn_43_0 = MembershipBenefitsPriceSpriteState.field_b;
              } else {
                stackIn_43_0 = KeyboardSnapshotUpdater.field_a;
              }
              var9 = stackIn_43_0;
              var1_int = var1_int + BagAndTileDropSprites.field_d;
              if (var9 != null) {
                var9.drawFrame((PasswordEmailWarningState.field_d << 1) + DialogMessagePane.field_D, 28, var8Lifetime1 - CreatureSpriteParticleEmitter.field_k, var1_int, (CreatureSpriteParticleEmitter.field_k << 1) + var7Lifetime1);
              }
              var1_int = var1_int + PasswordEmailWarningState.field_d;
            }
            if (var4 < 0) {
              CreaturePoseAnimation.field_o.drawText(var6, var8Lifetime1, CreatureRemovalConfirmationDialog.field_k + var1_int, var5, -1);
              var1_int = var1_int + FlyAnimation.field_z;
            } else {
              CachedArchiveSource.field_f.drawText(var6, var8Lifetime1, var1_int + JaggrabDownloader.field_f, var5, -1);
              var1_int = var1_int + (PasswordEmailWarningState.field_d + (BagAndTileDropSprites.field_d + DialogMessagePane.field_D));
            }
          }
          if (param0 != 1) {
            CreatureDetailsPanel.releaseStatics(false);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "pfa.I(" + param0 + ')');
        }
    }

    final void setCreature(int param0, CreatureActor param1) {
        try {
          this.field_f = param1;
          if (param0 != 0) {
            this.field_a = (IndexedGameOptionWidget) null;
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "pfa.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void buildPanelControls(byte param0) {
        int var3_int = 0;
        int var2;
        int var5;
        IndexedGameOptionWidget var3;
        UiComponent var4;
        var5 = BachelorFridge.field_y;
        this.field_e = new IndexedGameOptionWidget[this.field_f.field_s.field_m.length];
        var2 = 0;
        for (var3_int = 0; this.field_e.length > var3_int; var3_int++) {
          if (this.field_f.field_s.field_m[var3_int] != -1) {
            this.field_e[var2] = new IndexedGameOptionWidget(this.field_f.field_s.field_o.field_g.field_b[this.field_f.field_s.field_m[var3_int]]);
            this.field_e[var2].field_kb = var3_int * 46 + 287;
            this.field_e[var2].field_rb = 306;
            this.field_e[var2].field_sb = 32;
            this.field_e[var2].field_p = 32;
            var2++;
          }
        }
        this.field_a = new IndexedGameOptionWidget(-1);
        this.field_a.field_rb = 254;
        this.field_a.field_kb = 220;
        var3 = this.field_a;
        this.field_a.field_p = 42;
        var3.field_sb = 42;
        this.field_d = new UiComponent();
        this.field_d.field_rb = 142;
        if (param0 <= 20) {
          this.field_f = (CreatureActor) null;
        }
        this.field_d.field_kb = 510;
        var4 = this.field_d;
        this.field_d.field_p = 36;
        var4.field_sb = 36;
    }

    private final void drawClippedStatBar(Sprite param0, int param1, int param2, int param3, int param4, int param5) {
        int var7_int = 0;
        int var8 = 0;
        int var9 = BachelorFridge.field_y;
        try {
          var7_int = 0;
          if (param2 > -127) {
            Sprite var10 = (Sprite) null;
            this.drawClippedStatBar((Sprite) null, -51, -127, -118, 95, -32);
          }
          for (var8 = 0; param1 > var8; var8++) {
            var7_int = var7_int + ResizableModalDialog.field_Q[var8];
          }
          SoftwareRasterizer.setClip(param3, param4, param3 + var7_int, 28 + param4);
          param0.draw(param3, param4);
          SoftwareRasterizer.resetClip();
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "pfa.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final void close(int param0) {
        this.field_b = false;
        if (param0 != 15204352) {
          this.field_f = (CreatureActor) null;
        }
    }

    public static void releaseStatics(boolean param0) {
        field_g = null;
        if (param0) {
          CreatureDetailsPanel.releaseStatics(false);
        }
    }

    final boolean updateControls(int param0) {
        int var2 = 0;
        int var3;
        var3 = BachelorFridge.field_y;
        if (param0 != -214844415) {
          this.field_c = (BattleScreen) null;
        }
        if (!this.field_b) {
          return false;
        }
        this.field_d.updateComponentTreeInput(19842, true);
        if (1 == this.field_d.field_R) {
          this.field_c.closeCreatureDetails(7955);
          FoodListSelectionState.field_c = 0;
          this.field_d.field_R = 0;
        }
        for (var2 = 0; var2 < this.field_e.length; var2++) {
          if (this.field_e[var2] != null) {
            this.field_e[var2].updateComponentTreeInput(19842, true);
          }
        }
        this.field_a.updateComponentTreeInput(param0 ^ -214830717, true);
        return true;
    }

    final void draw(boolean param0) {
        Sprite stackIn_42_0 = null;
        int stackIn_42_1 = 0;
        int stackIn_42_2 = 0;
        int stackIn_43_3;
        int var3_int;
        String var3;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        BattleCreature var10;
        MoveDefinition var11;
        int var12;
        BattleCreature var13;
        MoveDefinition var14;
        MoveDefinition var15;
        String var16;
        int var3_intLifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        var9 = BachelorFridge.field_y;
        if (this.field_f == null) {
          return;
        }
        if (this.field_c.field_h.field_A == 0) {
          SoftwareRasterizer.darkenRectangle(0, 0, 640, 480);
        }
        var10 = this.field_f.field_s;
        var13 = var10;
        MiniCreatureStatsPanel.field_h.draw(120, 120);
        this.field_f.field_f.drawCreature(this.field_f.field_f.field_x, param0, 2048, 2048, 0, -119, 256, 130, 104);
        MassPoisonSpecial.field_s.draw(280, 180);
        TileCaptureFlash.field_g.drawCentred(AlphaWidgetContainer.field_G[2], 334, 194, 15204352, -1);
        WidgetWrapper.field_z.drawCentred(AlphaWidgetContainer.field_G[2], 334, 194, 65793, -1);
        TileCaptureFlash.field_g.drawCentred(AlphaWidgetContainer.field_G[3], 330, 224, 818659, -1);
        WidgetWrapper.field_z.drawCentred(AlphaWidgetContainer.field_G[3], 330, 224, 65793, -1);
        TileCaptureFlash.field_g.drawCentred(AlphaWidgetContainer.field_G[0], 334, 252, 16769792, -1);
        WidgetWrapper.field_z.drawCentred(AlphaWidgetContainer.field_G[0], 334, 252, 65793, -1);
        TileCaptureFlash.field_g.drawCentred(AlphaWidgetContainer.field_G[1], 328, 280, 51233, -1);
        WidgetWrapper.field_z.drawCentred(AlphaWidgetContainer.field_G[1], 328, 280, 65793, -1);
        this.drawClippedStatBar(FisticuffsModeAssets.field_a, var10.field_k[2], -128, 400, 174, 2);
        this.drawClippedStatBar(DualLinkDeque.field_b, var10.field_k[3], -128, 400, 204, 3);
        this.drawClippedStatBar(HomingMissileEvent.field_s, var10.field_k[0], -128, 400, 236, 0);
        this.drawClippedStatBar(GzipDecompressor.field_b, var10.field_k[1], -128, 400, 263, 1);
        ChargeAttackEvent.renderCenteredMessageArtwork(true, 16776960, 155, var13.field_n, 320, true);
        TileCaptureFlash.field_g.drawCentred(DelegatingCanvas.field_a, 390, 368, 16776960, -1);
        WidgetWrapper.field_z.drawCentred(DelegatingCanvas.field_a, 390, 368, 65793, -1);
        for (var3_int = 0; var3_int < this.field_e.length; var3_int++) {
          if (this.field_e[var3_int] != null &&
            this.field_e[var3_int].field_zb != -1) {
            regionExit1: {
              var11 = CreaturePartAnimationReference.findMoveDefinitionById(-113, this.field_e[var3_int].field_zb);
              var14 = var11;
              OneAnimation.field_E.draw(this.field_e[var3_int].field_kb, this.field_e[var3_int].field_rb);
              if (!(var14 instanceof CreatureMovementDefinition)) {
                if (!(var14 instanceof SpecialMoveDefinition)) {
                  if (var14 instanceof PassiveMoveDefinition) {
                    if (var14.field_b == 3) {
                      CreatureFeedingTutorialLesson.field_l[var14.field_b].drawGrayRampTinted(-1 + this.field_e[var3_int].field_kb, this.field_e[var3_int].field_rb - 1, 16769792);
                    } else {
                      if (4 != var14.field_b) {
                        if (var14.field_b == 2) {
                          CreatureFeedingTutorialLesson.field_l[var14.field_b].drawGrayRampTinted(this.field_e[var3_int].field_kb - 1, this.field_e[var3_int].field_rb - 1, 15204352);
                        } else {
                          if (var14.field_b == 1) {
                            CreatureFeedingTutorialLesson.field_l[var14.field_b].drawGrayRampTinted(this.field_e[var3_int].field_kb - 1, this.field_e[var3_int].field_rb - 1, 818659);
                          }
                        }
                      } else {
                        CreatureFeedingTutorialLesson.field_l[var14.field_b].drawGrayRampTinted(this.field_e[var3_int].field_kb - 1, -1 + this.field_e[var3_int].field_rb, 51233);
                      }
                    }
                  } else {
                    if (var14 instanceof BasicMoveDefinition) {
                      if (((BasicMoveDefinition) (var14)).field_p != 1 &&
                        ((BasicMoveDefinition) (var14)).field_p != 2) {
                        if (4 != ((BasicMoveDefinition) (var14)).field_p) {
                          CreatureFeedingTutorialLesson.field_l[var14.field_b].drawGrayRampTinted(-1 + this.field_e[var3_int].field_kb, -1 + this.field_e[var3_int].field_rb, 15204352);
                        } else {
                          CreatureFeedingTutorialLesson.field_l[var14.field_b].drawGrayRampTinted(this.field_e[var3_int].field_kb - 1, this.field_e[var3_int].field_rb - 1, 16754688);
                        }
                        break regionExit1;
                      }
                      CreatureFeedingTutorialLesson.field_l[var14.field_b].drawGrayRampTinted(-1 + this.field_e[var3_int].field_kb, this.field_e[var3_int].field_rb - 1, 818659);
                    }
                  }
                } else {
                  CreatureFeedingTutorialLesson.field_l[var14.field_b].drawGrayRampTinted(-1 + this.field_e[var3_int].field_kb, this.field_e[var3_int].field_rb - 1, 14964736);
                }
              } else {
                CreatureFeedingTutorialLesson.field_l[var11.field_b].drawGrayRampTinted(this.field_e[var3_int].field_kb - 1, -1 + this.field_e[var3_int].field_rb, 51233);
              }
            }
            CreatureType.drawMoveIcon(true, this.field_e[var3_int].field_rb, this.field_e[var3_int].field_kb, this.field_e[var3_int].field_zb, 117);
            if (!this.field_f.field_s.isMoveAllowedByStatus((byte) -10, this.field_e[var3_int].field_zb)) {
              SoftwareRasterizer.drawThickLine(4 + this.field_e[var3_int].field_kb, 4 + this.field_e[var3_int].field_rb, (this.field_e[var3_int].field_sb >> 1) + (this.field_e[var3_int].field_kb + 15), this.field_e[var3_int].field_rb + (this.field_e[var3_int].field_p >> 1) + 15, 65793, 4);
              SoftwareRasterizer.drawThickLine(5 + this.field_e[var3_int].field_kb, 5 + this.field_e[var3_int].field_rb, (this.field_e[var3_int].field_sb >> 1) + (this.field_e[var3_int].field_kb + 14), 14 + this.field_e[var3_int].field_rb + (this.field_e[var3_int].field_p >> 1), 16711680, 2);
            }
          }
        }
        stackIn_42_0 = CloseButtonSpriteState.field_m;
        stackIn_42_1 = 510;
        stackIn_42_2 = 142;
        stackIn_43_3 = (!this.field_d.field_T) ? 16764160 : 16777215;
        ((Sprite) (Object) stackIn_42_0).drawGrayRampTinted(stackIn_42_1, stackIn_42_2, stackIn_43_3);
        var12 = 0;
        var3_intLifetime1 = var12;
        while (var12 < this.field_e.length) {
          if (null != this.field_e[var12] &&
            this.field_e[var12].field_zb != -1 &&
            this.field_e[var12].field_T) {
            var15 = CreaturePartAnimationReference.findMoveDefinitionById(109, this.field_e[var12].field_zb);
            var5 = 640;
            var6 = 480;
            var7 = 4 + CreatureProfileDialog.field_p;
            var8 = PointerYAndBoardTileState.field_m + 4;
            ByteArrayPoolSupport.drawMoveTooltip(this.field_f.field_s.getAttackDamageMultiplier(var15, -5313), var7, var15, (byte) 74, var8, var5, var6);
          }
          var12++;
        }
        if (this.field_a.field_T &&
          this.field_f.field_s.statusId != 0) {
          var3 = LobbyActionMenu.field_zb[this.field_f.field_s.statusId].name;
          var16 = LobbyActionMenu.field_zb[this.field_f.field_s.statusId].description;
          var5Lifetime1 = CreatureActor.field_h.maxLineWidth(var16, 200) + 10;
          var6Lifetime1 = CreatureActor.field_h.measureWrappedHeight(var16, 200, 0) + (CreatureActor.field_h.field_F << 1);
          SoftwareRasterizer.fillRoundedRectangleAlpha(CreatureProfileDialog.field_p + 17, 4 + PointerYAndBoardTileState.field_m, var5Lifetime1 + 6, var6Lifetime1, 10, 65793, 128);
          CreatureActor.field_h.drawText(var3, 20 + (CreatureProfileDialog.field_p + 4), 20 + PointerYAndBoardTileState.field_m, 0, -1);
          CreatureActor.field_h.drawParagraph(var16, 4 + (CreatureProfileDialog.field_p + 20), PointerYAndBoardTileState.field_m + 24, 200, 200, 0, -1, 0, 0, 0);
        }
        return;
    }

    CreatureDetailsPanel(BattleScreen param0, UiComponent param1, CreatureActor param2) {
        try {
          this.field_c = param0;
          this.setCreature(0, param2);
          this.field_b = true;
          this.buildPanelControls((byte) 26);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "pfa.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
