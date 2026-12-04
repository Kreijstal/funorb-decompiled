/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class FridgeScreen {
    FridgeGridCell[][] field_i;
    private SingleButtonNoticeDialog field_f;
    private FridgeInterface field_c;
    private IntrusiveDeque field_q;
    FridgeCreature[] field_r;
    static AccountRequestState field_p;
    private int field_d;
    MiniCreatureStatsPanel field_j;
    int field_n;
    boolean field_h;
    private UiComponent field_a;
    static DualLinkNodeHashTable field_g;
    FoodShopPanel field_k;
    UiComponent field_s;
    IntrusiveDeque field_m;
    private int field_o;
    private int field_l;
    static LoginPanel field_e;
    private String field_b;

    final void handleFridgePointerInput(boolean param0) {
        int discarded$0 = 0;
        int var3 = 0;
        int var2;
        int var4;
        FridgeCreature var5;
        int var2Lifetime1;
        var4 = BachelorFridge.field_y;
        if (1 == FoodListSelectionState.field_c &&
          !this.field_h &&
          !this.hasReturningDrag((byte) -77)) {
          if (this.isInsideFridgeDragArea(CreatureProfileDialog.field_p, PointerYAndBoardTileState.field_m, false)) {
            var5 = this.findFridgeCreatureUnderPointer(CreatureProfileDialog.field_p, -4456, PointerYAndBoardTileState.field_m);
            if (var5 != null) {
              discarded$0 = this.getFridgeBandAtY(-1, PointerYAndBoardTileState.field_m);
              var5.unlink(false);
              var5.resetCreatureActions(0);
              this.field_j = new MiniCreatureStatsPanel(CreatureProfileDialog.field_p, PointerYAndBoardTileState.field_m, var5, var5.field_u, var5.field_l);
              this.field_h = true;
            }
          }
        } else {
          if (0 == LevitateEvent.field_t &&
            this.field_h &&
            this.field_j != null) {
            var2 = this.field_k.findFirstEmptyFreezerSlot(50);
            if (this.isPointerOverFreezerDropTarget(-103) &&
              var2 != -1 &&
              null == this.field_r[var2]) {
              RasterBuffer.playBattleSound(3, 7758);
              this.field_r[var2] = this.field_j.field_c;
              PlayerContextMenu.sendFreezeCreatureRequest(this.field_j.field_g, this.field_j.field_c, -6622, var2);
              this.field_j.field_c.field_v.setAnimationSequence(false, 0, 0, true, -1);
              this.field_j = null;
            } else {
              if (this.tryPositionCreatureInFridge(this.field_j.field_c, PointerYAndBoardTileState.field_m, -19906, CreatureProfileDialog.field_p)) {
                RasterBuffer.playBattleSound(2, 7758);
                this.field_m.addLast(this.field_j.field_c, param0);
                this.field_j = null;
              } else {
                if (this.isPointerOverCleanButton(74)) {
                  if (this.field_c.field_s == null &&
                    this.field_c.field_o <= 0) {
                    this.field_c.field_k = this.field_j.field_c;
                    this.field_c.field_s = new CreatureRemovalConfirmationDialog(100, 150, 440, 160, this.hasEnoughCreaturesToDeleteOne(83), this.field_c.field_k);
                  }
                } else {
                  if (null == this.field_c.field_s) {
                    this.field_j.field_d = true;
                  }
                }
              }
            }
            this.field_h = false;
          }
        }
        if (this.field_j != null) {
          this.field_j.advanceCreaturePreviewSlide((byte) 125);
          if (this.field_h) {
            this.field_j.field_a = (float)PointerYAndBoardTileState.field_m;
            this.field_j.field_i = (float)CreatureProfileDialog.field_p;
          } else {
            if (!this.field_j.field_d) {
              this.field_m.addLast(this.field_j.field_c, true);
              this.field_j = null;
            }
          }
        }
        this.updateFridgeNavigation(-11);
        if (null == PerlinNoiseOperator.field_y) {
          return;
        }
        var2Lifetime1 = 0;
        if (!param0) {
          this.field_s = (UiComponent) null;
        }
        while (var2Lifetime1 < this.field_i.length) {
          for (var3 = 0; var3 < this.field_i.length; var3++) {
            if (null != this.field_i[var2Lifetime1][var3].field_f &&
              PerlinNoiseOperator.field_y[this.field_i[var2Lifetime1][var3].field_e].isOpaqueAt(this.field_i[var2Lifetime1][var3].field_f.field_p, this.field_i[var2Lifetime1][var3].field_f.field_j, CreatureProfileDialog.field_p, PointerYAndBoardTileState.field_m)) {
              Crc32Table.handleCurrentTutorialEvent(7, (byte) 119);
            }
          }
          var2Lifetime1++;
        }
    }

    private final void createFridgeNavigationButtons(int param0) {
        UiComponent var2 = FridgeRouteNode.createStyledWidget(13558251, 13558251, 13558251, (byte) -119, TileCaptureFlash.field_g, 13558251, 1118481, 13558251);
        if (param0 <= 40) {
          return;
        }
        var2.field_A = RageSpecial.field_p;
        var2.field_db = BattleState.field_I;
        var2.field_eb = WidgetStyle.field_w;
        this.field_s = new UiComponent("shop", var2, 515, 8, 72, 70, "");
        this.field_a = new UiComponent("arena", var2, 43, 333, 90, 80, "");
    }

    private final boolean isPointerOverFreezerDropTarget(int param0) {
        int var2;
        if (!MeshObject.field_a) {
          return false;
        }
        var2 = 30 % ((param0 - 6) / 58);
        if (!(CreatureProfileDialog.field_p >= this.field_k.field_l.field_kb) ||
          !(this.field_k.field_l.field_kb + this.field_k.field_l.field_sb >= CreatureProfileDialog.field_p) ||
          !(PointerYAndBoardTileState.field_m >= this.field_k.field_l.field_rb) ||
          !(this.field_k.field_l.field_p + this.field_k.field_l.field_rb >= PointerYAndBoardTileState.field_m)) {
          if (CreatureProfileDialog.field_p <= 376) {
            return false;
          }
          if (1 != this.field_k.field_a) {
            return false;
          }
        }
        return true;
    }

    final void drawFridgeScreen(int param0, int param1) {
        int var4_int = 0;
        int var6 = 0;
        Sprite[] stackIn_5_0 = null;
        int stackIn_6_1 = 0;
        FridgeCreature var4;
        int var5;
        int var7;
        FridgeStainPlacement var8;
        int var5Lifetime1;
        var7 = BachelorFridge.field_y;
        var8 = (FridgeStainPlacement) (this.field_q.beginForward((byte) 90));
        while (var8 != null) {
          var8.drawFridgeStain(128, param1);
          var8 = (FridgeStainPlacement) (this.field_q.nextForward(0));
        }
        AxisScrollbar.field_xb.draw(10 + param1, 75);
        TeleportAnimation.field_v.draw(param1 + 14, 79);
        stackIn_5_0 = BattleVictoryWarningAndAssets.field_b;
        if (-1 + this.field_m.countWithOffset(0) == -1) {
          stackIn_6_1 = 9;
        } else {
          stackIn_6_1 = -1 + this.field_m.countWithOffset(0);
        }
        ((Sprite) (Object) stackIn_5_0[stackIn_6_1]).draw(28 + param1, 79);
        if (!this.field_a.field_T) {
          if (8 < this.field_o) {
            AppletPopupFrameState.field_l[0].draw(param1 + 35, 358);
          } else {
            if (this.field_o <= 6) {
              if (this.field_o > 4) {
                AppletPopupFrameState.field_l[2].draw(35 + param1, 358);
              } else {
                if (this.field_o <= 2) {
                  if (this.field_o > 0) {
                    AppletPopupFrameState.field_l[3].draw(param1 + 35, 358);
                  } else {
                    AppletPopupFrameState.field_l[4].draw(param1 + 35, 358);
                  }
                } else {
                  AppletPopupFrameState.field_l[3].draw(35 + param1, 358);
                }
              }
            } else {
              AppletPopupFrameState.field_l[1].draw(35 + param1, 358);
            }
          }
          this.field_o = this.field_o - 1;
          if (this.field_o < 0) {
            this.field_o = 0;
          }
        } else {
          if (2 <= this.field_o) {
            if (4 <= this.field_o) {
              if (this.field_o >= 6) {
                if (this.field_o < 8) {
                  AppletPopupFrameState.field_l[0].draw(param1 + 35, 358);
                } else {
                  if (10 <= this.field_o) {
                    AppletPopupFrameState.field_l[0].draw(param1 + 35, 358);
                  } else {
                    AppletPopupFrameState.field_l[1].draw(param1 + 35, 358);
                  }
                }
              } else {
                AppletPopupFrameState.field_l[1].draw(35 + param1, 358);
              }
            } else {
              AppletPopupFrameState.field_l[2].draw(param1 + 35, 358);
            }
          } else {
            AppletPopupFrameState.field_l[3].draw(param1 + 35, 358);
          }
          this.field_o = this.field_o + 1;
          if (this.field_o > 10) {
            this.field_o = 10;
          }
        }
        if (ResourceArchive.field_b % 200 != 1 &&
          ResourceArchive.field_b % 200 != 4 &&
          this.field_a.field_T) {
          EncodedUsernameCredentials.field_e.draw(param1 + 48, 330);
        } else {
          BattleEffectParticle.field_k.draw(48 + param1, 330);
        }
        for (var4_int = 0; var4_int < 6; var4_int++) {
          for (var5 = 0; var5 < 10; var5++) {
            if (this.field_i[var4_int][var5].field_f != null) {
              this.field_i[var4_int][var5].field_f.drawFoodItem(false, param1);
            }
          }
        }
        var4 = (FridgeCreature) (this.field_m.beginForward((byte) 90));
        while (var4 != null) {
          ScaledSpriteRasterizer.drawScaledSprite(WhiteNoiseOperator.field_k, param1 + (var4.field_n + 22), 9 + var4.field_k, 28, 18);
          var4.drawCreature((byte) 83, param1);
          var4 = (FridgeCreature) (this.field_m.nextForward(0));
        }
        for (var5Lifetime1 = 0; var5Lifetime1 < 6; var5Lifetime1++) {
          for (var6 = 0; var6 < 10; var6++) {
            if (this.field_i[var5Lifetime1][var6].field_f != null &&
              this.field_i[var5Lifetime1][var6].field_f.field_n > 0) {
              StampedeEvent.field_q[-this.field_i[var5Lifetime1][var6].field_f.field_n + 24].draw(param1 + (-6 + this.field_i[var5Lifetime1][var6].field_f.field_p), -32 + this.field_i[var5Lifetime1][var6].field_f.field_j);
            }
          }
        }
        this.field_k.drawFoodShopAndFreezer(param1, 8687);
        if (this.field_j != null) {
          if (this.isPointerOverFreezerDropTarget(-122)) {
            ClientModeAndKeyboardState.field_l[0].draw(param1 + 0, 6);
            if (this.field_l < 2) {
              ClientModeAndKeyboardState.field_l[1].draw(0 + param1, 72);
            } else {
              if (this.field_l >= 4) {
                if (this.field_l < 6) {
                  ClientModeAndKeyboardState.field_l[2].draw(0 + param1, 72);
                } else {
                  if (8 <= this.field_l) {
                    ClientModeAndKeyboardState.field_l[1].draw(0 + param1, 72);
                  } else {
                    ClientModeAndKeyboardState.field_l[3].draw(param1 + 0, 72);
                  }
                }
              } else {
                ClientModeAndKeyboardState.field_l[3].draw(param1 + 0, 72);
              }
            }
            this.field_l = this.field_l + 1;
          } else {
            this.field_l = 0;
          }
          this.field_j.drawSlidingCreaturePreview(-17613);
        }
        if (null != this.field_f) {
          SoftwareRasterizer.darkenRectangle(0, 0, 640, 480);
          this.field_f.drawNoticeDialog((byte) -115);
        }
        if (param0 > -123) {
          this.createFridgeNavigationButtons(97);
        }
    }

    final static void handleHighScoreResponse(byte param0) {
        int var8_int = 0;
        int var19 = 0;
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int incrementValue$2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        QueuedHighscoreSubmission var4 = null;
        QueuedHighscoreQuery var4_ref = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        String[][] var8 = null;
        String[][] var9 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var20 = 0;
        String var21 = null;
        long var22 = 0L;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        BitPacketBuffer var28 = null;
        long[][] var35 = null;
        int[][] var36 = null;
        int var3Lifetime1;
        int var25Lifetime1;
        int var25Lifetime2;
        var26 = BachelorFridge.field_y;
        try {
          if (param0 > -45) {
            field_p = (AccountRequestState) null;
          }
          var28 = BrickPatternOperator.field_m;
          var2 = var28.readUnsignedByte(16711935);
          if (var2 == 0) {
            var3 = var28.readUnsignedShort((byte) 70);
            var4_ref = (QueuedHighscoreQuery) (LoginPacketKind.field_g.beginForward((byte) 90));
            while (var4_ref != null) {
              if (var4_ref.field_f != var3) {
                var4_ref = (QueuedHighscoreQuery) (LoginPacketKind.field_g.nextForward(0));
                continue;
              }
              break;
            }
            if (var4_ref == null) {
              GameStartedAndIgnoreListState.closeAccountTransport((byte) -73);
              return;
            }
            var5 = var28.readUnsignedByte(16711935);
            if (0 == var5) {
              var4_ref.unlink(false);
              return;
            }
            var6 = var4_ref.field_h;
            SequentialTileHighlight.field_l[0].field_e = CreatureViewerTutorialLesson.field_l;
            SequentialTileHighlight.field_l[0].field_b = null;
            var7 = var4_ref.field_i;
            SequentialTileHighlight.field_l[0].field_c = false;
            for (var8_int = 1; var8_int < var5; var8_int++) {
              SequentialTileHighlight.field_l[var8_int].field_e = var28.readString(-82);
              SequentialTileHighlight.field_l[var8_int].field_c = false;
              if (var28.readUnsignedByte(16711935) == 1) {
                SequentialTileHighlight.field_l[var8_int].field_b = var28.readString(-60);
              } else {
                SequentialTileHighlight.field_l[var8_int].field_b = null;
              }
            }
            var8 = new String[3][var6];
            var9 = new String[3][var6];
            var35 = new long[3][var6];
            var36 = new int[3][var6 * var7];
            var12 = 0;
            var13 = 0;
            var14 = 0;
            var15 = 0;
            var16 = 0;
            var17 = 0;
            var18 = var28.readUnsignedByte(16711935);
            if (var18 <= 0) {
              var4_ref.unlink(false);
              return;
            }
            for (var19 = 0; var19 < var18; var19++) {
              var20 = var28.readUnsignedByte(16711935);
              var21 = SequentialTileHighlight.field_l[var20].field_e;
              var22 = var28.readLong(-117);
              var24 = var28.position;
              if (var6 > var19) {
                var8[0][var12] = var21;
                var9[0][var12] = SequentialTileHighlight.field_l[var20].field_b;
                var35[0][var12] = var22;
                for (var25 = 0; var25 < var7; var25++) {
                  incrementValue$0 = var15;
                  var15++;
                  var36[0][incrementValue$0] = var28.readInt(81);
                }
                var12++;
              }
              if (var21 != null &&
                FridgeControlsTutorialLesson.matchesLocalPlayerName((byte) 52, var21)) {
                var8[1][var13] = CreatureViewerTutorialLesson.field_l;
                var9[1][var13] = null;
                var35[1][var13] = var22;
                var28.position = var24;
                var13++;
                for (var25Lifetime1 = 0; var7 > var25Lifetime1; var25Lifetime1++) {
                  incrementValue$1 = var16;
                  var16++;
                  var36[1][incrementValue$1] = var28.readInt(-101);
                }
              }
              if (var6 > var14 &&
                !SequentialTileHighlight.field_l[var20].field_c) {
                SequentialTileHighlight.field_l[var20].field_c = true;
                var8[2][var14] = var21;
                var9[2][var14] = SequentialTileHighlight.field_l[var20].field_b;
                var35[2][var14] = var22;
                var14++;
                var28.position = var24;
                for (var25Lifetime2 = 0; var25Lifetime2 < var7; var25Lifetime2++) {
                  incrementValue$2 = var17;
                  var17++;
                  var36[2][incrementValue$2] = var28.readInt(-127);
                }
              }
            }
            var4_ref.unlink(false);
            return;
          }
          if (var2 == 1) {
            var3Lifetime1 = var28.readUnsignedShort((byte) 46);
            var28.readLong(-109);
            var4 = (QueuedHighscoreSubmission) (StartupTextFontState.field_c.beginForward((byte) 90));
            while (var4 != null) {
              if (var4.field_j != var3Lifetime1) {
                var4 = (QueuedHighscoreSubmission) (StartupTextFontState.field_c.nextForward(0));
                continue;
              }
              break;
            }
            if (var4 != null) {
              var4.unlink(false);
              return;
            }
            GameStartedAndIgnoreListState.closeAccountTransport((byte) -99);
            return;
          }
          SpiltMilkEvent.reportClientError(1, "HS1: " + CreatureFeedingTutorialLesson.formatIncomingPacketDiagnostics((byte) -108), (Throwable) null);
          GameStartedAndIgnoreListState.closeAccountTransport((byte) -76);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "ola.H(" + param0 + ')');
        }
    }

    private final void advanceScrollingLabel(int param0) {
        if (param0 >= -45) {
          this.field_l = 124;
        }
        this.field_b = String.valueOf(50);
        this.field_b = this.field_b + ":: ";
        if (this.field_d < TileCaptureFlash.field_g.stringWidth(this.field_b)) {
          this.field_d = this.field_d + 1;
        } else {
          this.field_d = -TileCaptureFlash.field_g.stringWidth(this.field_b);
        }
    }

    final static void requestQuitToWebsite(byte param0) {
        FridgeDirtLevelState.queueAccountUiAction(17, 8192);
        if (param0 > 0) {
          field_g = (DualLinkNodeHashTable) null;
        }
    }

    final void tickFridgeSimulation(byte param0) {
        int var3 = 0;
        int var4 = 0;
        int var5;
        FridgeCreature var6;
        var5 = BachelorFridge.field_y;
        if (null != this.field_f) {
          if (this.field_f.pollDialogButtonIndex(0) == 0) {
            this.field_f = null;
          }
          return;
        }
        var6 = (FridgeCreature) (this.field_m.beginForward((byte) 90));
        while (var6 != null) {
          var6.tickCreature(108);
          var6 = (FridgeCreature) (this.field_m.nextForward(0));
        }
        for (var3 = 0; 6 > var3; var3++) {
          for (var4 = 0; var4 < 10; var4++) {
            if (null != this.field_i[var3][var4].field_f) {
              if (this.field_i[var3][var4].field_f.field_g) {
                this.field_i[var3][var4].field_f.field_a = false;
              } else {
                this.field_i[var3][var4].field_f.advanceFoodSpoilage(24981);
                if (this.field_i[var3][var4].field_f.field_b <= 12 &&
                  this.field_i[var3][var4].field_f.field_a && (this.field_m.countWithOffset(0) < 7 &&
                  this.field_j != null ||
                  !(this.field_m.countWithOffset(0) >= 8) &&
                  null == this.field_j)) {
                  if (!this.field_i[var3][var4].field_f.field_f) {
                    this.field_i[var3][var4].field_f.field_n = 24;
                  }
                  this.field_i[var3][var4].field_f.field_f = true;
                }
                if (0 >= this.field_i[var3][var4].field_f.field_b &&
                  this.field_i[var3][var4].field_f.field_n <= 12 &&
                  this.field_i[var3][var4].field_f.field_a && (this.field_m.countWithOffset(0) < 7 &&
                  null != this.field_j ||
                  !(this.field_m.countWithOffset(0) >= 8) &&
                  this.field_j == null)) {
                  RasterBuffer.playBattleSound(0, 7758);
                  this.field_m.addLast(new FridgeCreature(new CreatureProfile(CreaturePartTransform.field_a[this.field_i[var3][var4].field_f.field_e]), var3, var4, this.field_i), true);
                  MartyrAnimation.writeFridgeCreaturePlacementRequest(3909, var3, this.field_i[var3][var4].field_f.field_e, (FridgeCreature) (this.field_m.beginBackward(6)), var4);
                  Crc32Table.handleCurrentTutorialEvent(9, (byte) 99);
                  this.field_q.addLast(new FridgeStainPlacement(this.field_i[var3][var4].field_f.field_p, this.field_i[var3][var4].field_f.field_j, DiveBomberAnimation.nextIntBelowBound(6, BattleSoundAndDisarmState.field_a, -2147483648)), true);
                  this.field_i[var3][var4].field_f.field_a = false;
                }
              }
            }
          }
        }
        this.advanceScrollingLabel(-116);
        if (param0 <= 29) {
          this.field_k = (FoodShopPanel) null;
        }
        return;
    }

    private final boolean isPointerOverCleanButton(int param0) {
        if (!FridgeRouteNode.field_j) {
          return false;
        }
        int var2 = -24 / ((param0 + 54) / 43);
        if (BirthDateChatEnableForm.field_H.field_kb <= CreatureProfileDialog.field_p &&
          BirthDateChatEnableForm.field_H.field_sb + BirthDateChatEnableForm.field_H.field_kb >= CreatureProfileDialog.field_p &&
          BirthDateChatEnableForm.field_H.field_rb <= PointerYAndBoardTileState.field_m &&
          PointerYAndBoardTileState.field_m <= BirthDateChatEnableForm.field_H.field_p + BirthDateChatEnableForm.field_H.field_rb) {
          return true;
        }
        return false;
    }

    private final void updateFridgeNavigation(int param0) {
        int var3;
        var3 = BachelorFridge.field_y;
        this.field_s.updateComponentTreeInput(param0 ^ -19849, true);
        if (param0 != -11) {
          this.field_h = true;
        }
        this.field_a.updateComponentTreeInput(19842, true);
        if (this.field_a.field_T) {
          if (AccountRequestState.field_a) {
            Crc32Table.handleCurrentTutorialEvent(6, (byte) -35);
          }
          LeaderboardAndTutorialState.field_c = 5;
        }
        if (1 == this.field_a.field_R &&
          DirectByteStorage.field_k) {
          boolean decompiledFrameRemainder0 = true;
          if (!this.field_m.isEmpty(12917) && (!AttackUpAllAnimation.isAccountBackActionPending(-29919) ||
            AccountRequestState.field_a)) {
            WhiteNoiseOperator.leaveFridgeAndSave(123);
            decompiledFrameRemainder0 = false;
          }
          else {
            if (AttackUpAllAnimation.isAccountBackActionPending(param0 - 29908) &&
              !AccountRequestState.field_a) {
              this.field_f = new SingleButtonNoticeDialog(100, 150, 440, 160, DamageEffect.field_i);
            } else {
              this.field_f = new SingleButtonNoticeDialog(100, 150, 440, 160, BacteriumBubbleAnimation.field_o);
            }
          }
          Crc32Table.handleCurrentTutorialEvent(37, (byte) -115);
        }
        if (this.field_s.field_T) {
          if (AccountRequestState.field_a) {
            Crc32Table.handleCurrentTutorialEvent(1, (byte) 127);
          }
          LeaderboardAndTutorialState.field_c = 2;
        }
        if (this.field_s.field_R == 1 &&
          this.field_k.field_a == 2 && LinkWidgetRenderer.field_f) {
          Crc32Table.handleCurrentTutorialEvent(30, (byte) -35);
          FoodBasketInterface.initializeFoodBasketInterface(true, (byte) 99, 0);
          IndexedBattleSoundAction.createFoodListViewport(37);
          StatusEffectInfo.refreshActiveClientScreen(true);
          OrbitingCreatureHighlight.field_h = false;
          FramedMessageDialog.switchClientScreenMode(true, 12, true);
        }
    }

    private final boolean isInsideFridgeDragArea(int param0, int param1, boolean param2) {
        boolean stackIn_8_0 = false;
        if (param2) {
          this.field_s = (UiComponent) null;
        }
        stackIn_8_0 = (param0 > 20) && (param0 < 355) && (param1 > 0) && (param1 < 480);
        return stackIn_8_0;
    }

    private final int getFridgeBandAtY(int param0, int param1) {
        if (param0 == ~this.field_n) {
          if (0 < param1 &&
            param1 < 146) {
            return 0;
          }
          if (param1 > 152 &&
            param1 < 242) {
            return 1;
          }
          if (param1 > 234 &&
            param1 < 334) {
            return 2;
          }
          if (param1 > 330 &&
            430 > param1) {
            return 3;
          }
        }
        return -1;
    }

    final void decodeSavedFridge(byte param0, PacketBuffer param1) {
        int var5 = 0;
        int var3_int = 0;
        int var4 = 0;
        FridgeFoodItem var5_ref_it = null;
        CreatureProfile var6 = null;
        int var7 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var3_intLifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        var7 = BachelorFridge.field_y;
        try {
          for (var3_int = 0; 6 > var3_int; var3_int++) {
            for (var4 = 0; var4 < 10; var4++) {
              this.field_i[var3_int][var4] = new FridgeGridCell(param1);
            }
          }
          var3_intLifetime1 = param1.readUnsignedByte(16711935);
          for (var4Lifetime1 = 0; var3_intLifetime1 > var4Lifetime1; var4Lifetime1++) {
            var5_ref_it = new FridgeFoodItem(param1);
            this.field_i[var5_ref_it.field_h][var5_ref_it.field_m].field_f = var5_ref_it;
          }
          var4Lifetime2 = param1.readUnsignedByte(16711935);
          this.field_m = new IntrusiveDeque();
          if (param0 > -115) {
            return;
          }
          for (var5 = 0; var5 < var4Lifetime2; var5++) {
            var6 = FlyCaptureAnimation.decodeGameOptionEntry(param1, 255);
            this.field_m.addLast(var6, true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_18_0 = var3;
          stackIn_18_1 = new StringBuilder().append("ola.T(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final boolean hasReturningDrag(byte param0) {
        if (this.field_j != null &&
          this.field_j.field_d) {
          return true;
        }
        if (param0 >= -72) {
          return true;
        }
        if (this.field_k.field_h != null &&
          this.field_k.field_h.field_d) {
          return true;
        }
        if (this.field_k.field_p != null &&
          this.field_k.field_p.field_e) {
          return true;
        }
        return false;
    }

    final void initializeFridgeInterface(boolean param0, FridgeInterface param1) {
        int[] var6 = null;
        int[] var3 = null;
        int var4 = 0;
        int var5 = BachelorFridge.field_y;
        try {
          this.field_c = param1;
          this.field_k = new FoodShopPanel(this);
          this.createFridgeNavigationButtons(59);
          WhiteNoiseOperator.field_k = new Sprite(49, 49);
          var6 = new int[256];
          var3 = var6;
          if (param0) {
            field_g = (DualLinkNodeHashTable) null;
          }
          for (var4 = 0; 256 > var4; var4++) {
            var6[var4] = var4 * 65793;
          }
          WhiteNoiseOperator.field_k.bindAsRenderTarget();
          SoftwareRasterizer.addRadialGlow(400, 400, 384, 77, var3);
          ProgressDialog.field_U.setAsRasterTarget((byte) 122);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ola.P(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean tryPositionCreatureInFridge(FridgeCreature param0, int param1, int param2, int param3) {
        int discarded$1 = 0;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_m.countWithOffset(0) == 8) {
            return false;
          }
          var5_int = (param3 - 10) / 56;
          var6 = (-84 + param1) / 39;
          if (var5_int < 0) {
            return false;
          }
          if (var5_int >= 6) {
            return false;
          }
          if (var6 < 0) {
            return false;
          }
          if (var6 >= 10) {
            return false;
          }
          param0.field_o = null;
          param0.field_l = var6;
          param0.field_u = var5_int;
          param0.field_n = param0.getTileScreenX((byte) -116);
          if (param2 != -19906) {
            discarded$1 = this.getFridgeBandAtY(70, -107);
          }
          param0.field_k = param0.getTileScreenY(true);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_24_0 = var5;
          stackIn_24_1 = new StringBuilder().append("ola.N(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void restoreFridgeFromSavedState(byte param0, FridgeScreen param1) {
        int var4 = 0;
        int var3_int = 0;
        CreatureProfile var3 = null;
        int var5 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var5 = BachelorFridge.field_y;
        try {
          this.field_i = param1.field_i;
          var3_int = 0;
          if (param0 < 74) {
            return;
          }
          while (6 > var3_int) {
            for (var4 = 0; var4 < 10; var4++) {
              if (this.field_i[var3_int][var4].field_f != null) {
                this.field_i[var3_int][var4].field_f.randomizeMouldPattern((byte) -51);
              }
            }
            var3_int++;
          }
          this.field_m = new IntrusiveDeque();
          var3 = (CreatureProfile) (param1.field_m.beginForward((byte) 90));
          while (var3 != null) {
            this.field_m.addLast(new FridgeCreature(var3, DiveBomberAnimation.nextIntBelowBound(6, var3.field_p, -2147483648), DiveBomberAnimation.nextIntBelowBound(10, var3.field_p, -2147483648), this.field_i), true);
            var3 = (CreatureProfile) (param1.field_m.nextForward(0));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("ola.U(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    public static void releaseStatics(byte param0) {
        field_p = null;
        if (param0 != -120) {
          return;
        }
        field_e = null;
        field_g = null;
    }

    final boolean tryPlaceFoodInFridge(byte param0, int param1, int param2, int param3) {
        int var5;
        int var6;
        FridgeFoodItem var7;
        int var8;
        FridgeInterface var9;
        var8 = BachelorFridge.field_y;
        var5 = (param2 - 10) / 56;
        var6 = (-84 + param1) / 39;
        if (var5 >= 0 &&
          var5 < 6) {
          if (var6 < 0) {
            return false;
          }
          if (var6 >= 10) {
            return false;
          }
          if (this.field_i[var5][var6].field_e != 1 &&
            this.field_i[var5][var6].field_e != 2) {
            while (var6 < 10) {
              if (this.field_i[var5][var6].field_e == 1) {
                break;
              }
              if (2 == this.field_i[var5][var6].field_e) {
                break;
              }
              var6++;
            }
          }
          var7 = new FridgeFoodItem(var5, var6, param3);
          if (param0 != -89) {
            var9 = (FridgeInterface) null;
            this.initializeFridgeInterface(true, (FridgeInterface) null);
          }
          if (this.field_i[var5][var6].field_f == null ||
            !this.field_i[var5][var6].field_f.field_a) {
            SlowAllEvent.writeFridgeFoodPlacementRequest(false, param3, var5, var6);
          }
          return this.field_i[var5][var6].placeFoodOnFridgeTile(false, var7);
        }
        return false;
    }

    final FridgeCreature findFridgeCreatureUnderPointer(int param0, int param1, int param2) {
        int var5 = BachelorFridge.field_y;
        FridgeCreature var4 = (FridgeCreature) (this.field_m.beginForward((byte) 90));
        while (var4 != null) {
          if (var4.containsScreenPoint(QuickChatCategoryDefinition.field_r, (byte) 119, PointerXState.field_a)) {
            return var4;
          }
          var4 = (FridgeCreature) (this.field_m.nextForward(0));
        }
        if (param1 == -4456) {
          return null;
        }
        this.findFridgeCreatureUnderPointer(-48, -94, 71);
        return null;
    }

    private final boolean hasEnoughCreaturesToDeleteOne(int param0) {
        int var2 = this.field_m.countWithOffset(0) - (-this.field_k.countFrozenCreatures(62) - 1);
        int var3 = -54 % ((-16 - param0) / 41);
        return var2 > 4 ? true : false;
    }

    public FridgeScreen() {
        this.field_n = 0;
        this.field_r = new FridgeCreature[50];
        this.field_i = BattleSessionController.createDefaultFridgeTiles(1);
        this.field_m = new IntrusiveDeque();
        this.field_q = new IntrusiveDeque();
    }

    static {
    }
}
