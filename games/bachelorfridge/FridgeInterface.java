/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FridgeInterface {
    CreatureRemovalConfirmationDialog field_s;
    private CreatureProfileDialog field_q;
    boolean field_p;
    private boolean field_c;
    private int field_e;
    int field_o;
    private int field_g;
    private int field_m;
    EmailLoginLabelState field_d;
    private int field_l;
    private boolean field_h;
    FridgeCreature field_k;
    static String field_u;
    static UiComponent field_f;
    static PcmStreamMixer field_a;
    static int field_b;
    private boolean field_j;
    static String field_r;
    private boolean field_t;
    boolean field_i;
    private int field_n;

    private final void restoreSavedFridgeContents(byte param0) {
        int var2_int = 0;
        RuntimeException decompiledCaughtException = null;
        FridgeCreature var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        var3 = BachelorFridge.field_y;
        try {
          if (CreatureBounceAnimation.field_m != null) {
            this.field_d.field_c.field_r = new FridgeCreature[50];
            this.field_d.field_c.restoreFridgeFromSavedState((byte) 103, CreatureBounceAnimation.field_m.field_e);
            for (var2_int = 0; var2_int < 50; var2_int++) {
              if (CreatureBounceAnimation.field_m.field_i[var2_int] != null) {
                this.field_d.field_c.field_r[var2_int] = new FridgeCreature(CreatureBounceAnimation.field_m.field_i[var2_int], 0, 0, this.field_d.field_c.field_i);
                this.field_d.field_c.field_r[var2_int].field_g.clearAdvancedMoveSlots((byte) -121, ProxySocketConnector.field_f);
              }
            }
            var2 = (FridgeCreature) (this.field_d.field_c.field_m.beginForward((byte) 90));
            while (var2 != null) {
              var2.field_g.clearAdvancedMoveSlots((byte) 13, ProxySocketConnector.field_f);
              var2 = (FridgeCreature) (this.field_d.field_c.field_m.nextForward(0));
            }
            this.field_d.field_c.field_n = CreatureBounceAnimation.field_m.field_c;
            this.field_d.field_c.field_k.addFoodStock(false, CreatureBounceAnimation.field_m.field_f);
          }
          if (param0 != 13) {
            this.field_p = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2_ref), "saa.C(" + param0 + ')');
        }
    }

    final void requestFridgeTransitionWhenReady(byte param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_intLifetime1;
        try {
          if (TileSpriteParticleAnimation.field_k == 13 &&
            ClientModeAndKeyboardState.field_m != 0 &&
            0 != OhNoEvent.field_s) {
            var2_int = 1;
            FramedMessageDialog.switchClientScreenMode(true, var2_int, false);
            return;
          }
          var2_intLifetime1 = 52 % ((param0 + 13) / 62);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "saa.I(" + param0 + ')');
        }
    }

    final void copyFridgeIdToSaveState(int param0) {
        if (param0 >= -43) {
          return;
        }
        try {
          CreatureBounceAnimation.field_m.field_c = this.field_d.field_c.field_n;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "saa.L(" + param0 + ')');
        }
    }

    final void refreshFoodStockFromSave(int param0) {
        try {
          this.field_d.field_c.field_k.addFoodStock(false, CreatureBounceAnimation.field_m.field_f);
          if (param0 != 11) {
            this.field_q = (CreatureProfileDialog) null;
          }
          LobbyPlayerPanelAndNoiseState.updateFridgeProfileAvailabilityFlags(CreatureBounceAnimation.field_m, (byte) 58);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "saa.H(" + param0 + ')');
        }
    }

    private final void updateFridgeControlsAndDialogs(byte param0) {
        boolean stackIn_37_1 = false;
        boolean stackIn_117_0 = false;
        boolean stackIn_119_0 = false;
        boolean stackIn_120_0 = false;
        boolean stackIn_120_1 = false;
        boolean stackIn_142_0 = false;
        Object stackIn_156_0;
        CreatureProfileDialog stackIn_156_1;
        CreatureProfileDialog stackIn_156_2;
        FridgeCreature stackIn_156_3;
        boolean stackIn_156_4;
        Object stackIn_158_0;
        CreatureProfileDialog stackIn_158_1;
        CreatureProfileDialog stackIn_158_2;
        FridgeCreature stackIn_158_3;
        boolean stackIn_158_4;
        Object stackIn_159_0;
        CreatureProfileDialog stackIn_159_1;
        CreatureProfileDialog stackIn_159_2;
        FridgeCreature stackIn_159_3;
        boolean stackIn_159_4;
        int stackIn_159_5;
        Object stackIn_167_0;
        CreatureProfileDialog stackIn_167_1;
        CreatureProfileDialog stackIn_167_2;
        FridgeCreature stackIn_167_3;
        boolean stackIn_167_4;
        Object stackIn_169_0;
        CreatureProfileDialog stackIn_169_1;
        CreatureProfileDialog stackIn_169_2;
        FridgeCreature stackIn_169_3;
        boolean stackIn_169_4;
        Object stackIn_170_0;
        CreatureProfileDialog stackIn_170_1;
        CreatureProfileDialog stackIn_170_2;
        FridgeCreature stackIn_170_3;
        boolean stackIn_170_4;
        int stackIn_170_5;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        FridgeCreature var5 = null;
        FridgeCreature var6 = null;
        int var2_intLifetime1;
        int var2_intLifetime2;
        int var2_intLifetime3;
        var4 = BachelorFridge.field_y;
        try {
          FullscreenFocusCanvas.field_e.updateComponentTreeInput(19842, true);
          if (!this.field_i &&
            FullscreenFocusCanvas.field_e.field_R == 1 &&
            FullscreenFocusCanvas.field_e.field_T &&
            this.field_d.field_c.field_k.field_a != 2) {
          }
          if (param0 > -31) {
            return;
          }
          LoginRetryGate.field_m.updateComponentTreeInput(19842, true);
          BirthDateChatEnableForm.field_H.updateComponentTreeInput(19842, true);
          if (this.field_d.field_c.field_k.field_a == 2) {
            if (LoginRetryGate.field_m.field_T &&
              AccountRequestState.field_a) {
              Crc32Table.handleCurrentTutorialEvent(3, (byte) 124);
            }
            if (LoginRetryGate.field_m.field_T) {
              LeaderboardAndTutorialState.field_c = 1;
            }
            if (!this.field_i &&
              LoginRetryGate.field_m.field_R == 1 &&
              this.field_o <= 0) {
              stackIn_37_1 = !(this.field_p);
              this.field_p = stackIn_37_1;
              var2_int = -1;
              var2_intLifetime3 = (this.field_p) ? 1 : 0;
              OneEvent.setHoveredFoodIconIndex(var2_intLifetime3, -123);
              this.field_o = 5;
            }
            if (BirthDateChatEnableForm.field_H.field_T &&
              AccountRequestState.field_a) {
              Crc32Table.handleCurrentTutorialEvent(4, (byte) -41);
            }
          }
          if (null != this.field_s) {
            var2_intLifetime1 = this.field_s.pollDialogButtonIndex(0);
            if (var2_intLifetime1 != -1) {
              this.field_h = false;
              if (var2_intLifetime1 == 0 &&
                this.field_s.field_j) {
                if (null == this.field_k) {
                  this.field_k = null;
                  CreatureBounceAnimation.field_m.field_e.field_j.field_d = true;
                } else {
                  RasterBuffer.playBattleSound(11, 7758);
                  TileOperator.writeFridgeCreatureOptions(this.field_k, (byte) -104);
                  this.field_n = 12;
                  this.field_k.unlink(false);
                  CreatureBounceAnimation.field_m.field_e.field_j = null;
                }
                OneEvent.setHoveredFoodIconIndex(0, -114);
                this.field_s = null;
              } else {
                if (var2_intLifetime1 == 1) {
                  this.field_s = null;
                }
              }
            }
          }
          if (this.field_j &&
            FoodListSelectionState.field_c == 1) {
            var5 = this.field_d.field_c.findFridgeCreatureUnderPointer(CreatureProfileDialog.field_p, -4456, PointerYAndBoardTileState.field_m);
            var6 = var5;
            if (var6 != null) {
              var3 = this.field_d.field_c.field_k.findFirstEmptyFreezerSlot(50);
              if (var3 != -1) {
                var6.unlink(false);
                this.field_d.field_c.field_r[var3] = var5;
                PlayerContextMenu.sendFreezeCreatureRequest(0, var6, -6622, var3);
              }
            }
          }
          if (this.field_p &&
            FoodListSelectionState.field_c == 2) {
            this.field_p = false;
            OneEvent.setHoveredFoodIconIndex(0, -123);
            this.field_o = 5;
            this.field_t = false;
          }
          if (this.field_h &&
            FoodListSelectionState.field_c == 2) {
            this.field_h = false;
            OneEvent.setHoveredFoodIconIndex(0, -124);
          }
          if (this.field_j &&
            FoodListSelectionState.field_c == 2) {
            this.field_j = false;
            OneEvent.setHoveredFoodIconIndex(0, -127);
          }
          boolean decompiledFrameRemainder0 = true;
          if (!this.field_h) {
            if (null != this.field_d.field_c.findFridgeCreatureUnderPointer(CreatureProfileDialog.field_p, -4456, PointerYAndBoardTileState.field_m) &&
              CreatureProfileDialog.field_p != -1 &&
              -1 != PointerYAndBoardTileState.field_m) {
              this.field_t = false;
            }
            if (FontColorPalette.field_a) {
              if (null == this.field_q &&
                null != this.field_d.field_c.findFridgeCreatureUnderPointer(CreatureProfileDialog.field_p, -4456, PointerYAndBoardTileState.field_m)) {
                stackIn_119_0 = this.field_p;
                if (FoodListSelectionState.field_c != 1) {
                  stackIn_120_0 = stackIn_119_0;
                  stackIn_120_1 = false;
                } else {
                  stackIn_117_0 = stackIn_119_0;
                  stackIn_120_0 = stackIn_117_0;
                  stackIn_120_1 = true;
                }
                if (!(stackIn_120_0 & !stackIn_120_1) ||
                  4 == ShieldTileAnimation.field_h &&
                  2 == FoodListSelectionState.field_c) {
                  this.field_t = false;
                  FoodListSelectionState.field_c = 0;
                  this.field_c = true;
                  if ((this.field_d.field_c.findFridgeCreatureUnderPointer(CreatureProfileDialog.field_p, -4456, PointerYAndBoardTileState.field_m) != null)) {
                    this.field_i = true;
                    stackIn_169_0 = this;
                    stackIn_169_1 = null;
                    stackIn_169_2 = null;
                    stackIn_169_3 = this.field_d.field_c.findFridgeCreatureUnderPointer(CreatureProfileDialog.field_p, -4456, PointerYAndBoardTileState.field_m);
                    stackIn_169_4 = this.field_t;
                    if (this.field_t) {
                      stackIn_170_0 = this;
                      stackIn_170_1 = null;
                      stackIn_170_2 = null;
                      stackIn_170_3 = stackIn_169_3;
                      stackIn_170_4 = stackIn_169_4;
                      stackIn_170_5 = this.field_l;
                    } else {
                      stackIn_167_0 = this;
                      stackIn_167_1 = null;
                      stackIn_167_2 = null;
                      stackIn_167_3 = stackIn_169_3;
                      stackIn_167_4 = stackIn_169_4;
                      stackIn_170_0 = this;
                      stackIn_170_1 = null;
                      stackIn_170_2 = null;
                      stackIn_170_3 = stackIn_167_3;
                      stackIn_170_4 = stackIn_167_4;
                      stackIn_170_5 = this.field_g;
                    }
                    this.field_q = new CreatureProfileDialog(stackIn_170_3, stackIn_170_4, stackIn_170_5);
                  }
                  decompiledFrameRemainder0 = false;
                }
              }
              if ((decompiledFrameRemainder0) && (this.field_q == null &&
                this.field_d.field_c.field_k.isPointerInShopColumn(-22263) &&
                this.field_d.field_c.field_k.field_a == 1)) {
                stackIn_142_0 = (1 == FoodListSelectionState.field_c);
                if ((!stackIn_142_0 & this.field_p) &&
                  (decompiledFrameRemainder0 = (ShieldTileAnimation.field_h == 4))) {
                  decompiledFrameRemainder0 = (2 == FoodListSelectionState.field_c);
                }
                if (decompiledFrameRemainder0) {
                  FoodListSelectionState.field_c = 0;
                  var2_intLifetime2 = this.field_d.field_c.field_k.findFreezerSlotUnderPointer(false);
                  if (var2_intLifetime2 != -1) {
                    this.field_l = var2_intLifetime2;
                    this.field_c = true;
                    this.field_t = true;
                    if (this.field_d.field_c.field_k.findFrozenCreatureUnderPointer(-97) != null) {
                      this.field_i = true;
                      stackIn_158_0 = this;
                      stackIn_158_1 = null;
                      stackIn_158_2 = null;
                      stackIn_158_3 = this.field_d.field_c.field_k.findFrozenCreatureUnderPointer(125);
                      stackIn_158_4 = this.field_t;
                      if (!this.field_t) {
                        stackIn_159_0 = this;
                        stackIn_159_1 = null;
                        stackIn_159_2 = null;
                        stackIn_159_3 = stackIn_158_3;
                        stackIn_159_4 = stackIn_158_4;
                        stackIn_159_5 = this.field_g;
                      } else {
                        stackIn_156_0 = this;
                        stackIn_156_1 = null;
                        stackIn_156_2 = null;
                        stackIn_156_3 = stackIn_158_3;
                        stackIn_156_4 = stackIn_158_4;
                        stackIn_159_0 = this;
                        stackIn_159_1 = null;
                        stackIn_159_2 = null;
                        stackIn_159_3 = stackIn_156_3;
                        stackIn_159_4 = stackIn_156_4;
                        stackIn_159_5 = this.field_l;
                      }
                      this.field_q = new CreatureProfileDialog(stackIn_159_3, stackIn_159_4, stackIn_159_5);
                    }
                  }
                }
              }
            }
          }
          if (this.field_c &&
            FoodListSelectionState.field_c == 2) {
            this.field_t = false;
            this.field_g = -1;
            this.field_c = false;
            this.field_l = -1;
          }
          RatedQueueAndKeyboardState.field_b.updateComponentTreeInput(19842, true);
          HomingMissilePhase.field_b.updateComponentTreeInput(19842, true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "saa.P(" + param0 + ')');
        }
    }

    final void receiveFridgeFlagsPacket(int param0, boolean[] param1) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 10) {
            this.field_o = 115;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("saa.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    private final boolean isPointerInsideCleanControl(boolean param0) {
        boolean stackIn_10_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (!param0) {
            return false;
          }
          stackIn_10_0 = (CreatureProfileDialog.field_p > BirthDateChatEnableForm.field_H.field_kb) && (PointerYAndBoardTileState.field_m > BirthDateChatEnableForm.field_H.field_rb) && (BirthDateChatEnableForm.field_H.field_kb + BirthDateChatEnableForm.field_H.field_sb > CreatureProfileDialog.field_p) && (PointerYAndBoardTileState.field_m < BirthDateChatEnableForm.field_H.field_p + BirthDateChatEnableForm.field_H.field_rb);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "saa.J(" + param0 + ')');
        }
    }

    public static void releaseStatics(byte param0) {
        try {
          field_r = null;
          field_u = null;
          int var1_int = -41 / ((-47 - param0) / 59);
          field_f = null;
          field_a = null;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "saa.D(" + param0 + ')');
        }
    }

    final void sendFoodPurchaseRequest(boolean param0, IntrusiveDeque param1) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          CreatureReadyMessageState.writeFridgeStateUpdate(param0, param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("saa.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final void applyLocalFoodPurchase(IntrusiveDeque param0, int param1) {
        int[] var3 = null;
        PendingFoodItemCount var4 = null;
        int var5 = 0;
        int[] var6 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var5 = BachelorFridge.field_y;
        try {
          var6 = new int[param1];
          var3 = var6;
          var4 = (PendingFoodItemCount) (param0.beginForward((byte) 90));
          while (var4 != null) {
            var6[var4.field_h] = var6[var4.field_h] + var4.field_g;
            var4 = (PendingFoodItemCount) (param0.nextForward(0));
          }
          CreatureBounceAnimation.field_m.field_f = var3;
          this.field_d.field_c.field_k.addFoodStock(false, CreatureBounceAnimation.field_m.field_f);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("saa.A(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void createFridgeControls(boolean param0) {
        UiComponent var2 = null;
        UiComponent discarded$0 = null;
        UiComponent discarded$1 = null;
        try {
          var2 = FridgeRouteNode.createStyledWidget(13558251, 13558251, 13558251, (byte) -124, TileCaptureFlash.field_g, 13558251, 16777215, 13558251);
          var2.field_eb = WidgetStyle.field_w;
          var2.field_A = RageSpecial.field_p;
          var2.field_db = BattleState.field_I;
          if (param0) {
            field_a = (PcmStreamMixer) null;
          }
          FullscreenFocusCanvas.field_e = new UiComponent("shopbutton", var2, 433, 87, 195, 42, "");
          LoginRetryGate.field_m = new UiComponent("getmagnify", var2, 420, 32, 80, 62, "");
          BirthDateChatEnableForm.field_H = new UiComponent("clean", var2, 526, 318, 82, 124, "");
          discarded$0 = new UiComponent("freeze", var2, 576, 430, 50, 42, "");
          discarded$1 = new UiComponent("throwin", var2, 580, 380, 80, 20, "Throw in");
          RatedQueueAndKeyboardState.field_b = new UiComponent("viewstats", var2, -50, -50, 50, 20, "View");
          RatedQueueAndKeyboardState.field_b.field_L = 10;
          HomingMissilePhase.field_b = new UiComponent("close", var2, -50, -50, 50, 20, "Close");
          HomingMissilePhase.field_b.field_L = 10;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "saa.G(" + param0 + ')');
        }
    }

    final void tickFridgeInterface(boolean param0, boolean param1) {
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        FridgeCreature var4 = null;
        int var5 = 0;
        var5 = BachelorFridge.field_y;
        try {
          if (param1) {
            if (AccountRequestState.field_a) {
              ClearPendingPetAttackEffect.updateTutorialAndBattleResults(74);
            }
            if (!this.field_i &&
              this.field_s == null) {
              var3_int = 0;
              var4 = (FridgeCreature) (this.field_d.field_c.field_m.beginForward((byte) 90));
              while (var4 != null) {
                if (var4.containsScreenPoint(PointerYAndBoardTileState.field_m, (byte) 116, CreatureProfileDialog.field_p)) {
                  var3_int = 1;
                  if (FoodBasketIconWidget.field_vb <= 3) {
                    OneEvent.setHoveredFoodIconIndex(4 + FoodBasketIconWidget.field_vb, -113);
                  }
                }
                var4 = (FridgeCreature) (this.field_d.field_c.field_m.nextForward(0));
              }
              if (!this.field_j &&
                !this.field_h &&
                !this.field_p &&
                !this.field_i) {
                this.field_d.field_c.handleFridgePointerInput(true);
                this.field_d.field_c.field_k.updateShopAndFreezer(false);
              }
              if (var3_int == 0 &&
                !(FoodBasketIconWidget.field_vb <= 3)) {
                OneEvent.setHoveredFoodIconIndex(-4 + FoodBasketIconWidget.field_vb, -126);
              }
            }
            this.updateFridgeControlsAndDialogs((byte) -85);
          }
          if (!this.field_i &&
            this.field_s == null) {
            this.field_d.field_c.tickFridgeSimulation((byte) 46);
          }
          if (this.field_e != WeightedObjectCache.field_g &&
            ResourceArchive.field_b % this.field_e == 0) {
            this.copyFridgeIdToSaveState(-91);
          }
          if (!this.field_i) {
            this.field_l = -1;
            this.field_g = -1;
            this.field_q = null;
          }
          if (this.field_i &&
            this.field_q != null &&
            0 >= this.field_o) {
            this.field_q.handleProfileDialogInput(true);
          }
          if (this.field_n > 0) {
            this.field_n = this.field_n - 1;
          }
          if (this.field_o > 0) {
            this.field_o = this.field_o - 1;
          }
          if (this.field_m != LeaderboardAndTutorialState.field_c) {
            if (1 != LeaderboardAndTutorialState.field_c) {
              if (LeaderboardAndTutorialState.field_c == 5) {
                RasterBuffer.playBattleSound(19, 7758);
              } else {
                if (LeaderboardAndTutorialState.field_c == 2) {
                  RasterBuffer.playBattleSound(27, 7758);
                } else {
                  if (LeaderboardAndTutorialState.field_c != 3) {
                    if (-1 == LeaderboardAndTutorialState.field_c &&
                      this.field_m == 5) {
                      RasterBuffer.playBattleSound(20, 7758);
                    }
                  } else {
                    RasterBuffer.playBattleSound(22, 7758);
                  }
                }
              }
            } else {
              RasterBuffer.playBattleSound(28, 7758);
            }
            this.field_m = LeaderboardAndTutorialState.field_c;
          }
          if (param0) {
            return;
          }
          LeaderboardAndTutorialState.field_c = -1;
          if (!param1) {
            this.field_d.field_c.field_k.advancePanelClosingAnimation(-21060);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var3), "saa.N(" + param0 + ',' + param1 + ')');
        }
    }

    final void drawFridgeInterface(int param0, int param1, boolean param2) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        int var5 = 0;
        var5 = BachelorFridge.field_y;
        try {
          DirectByteStorage.field_j.drawOpaque(param1, 0);
          Math.sin(0.5 * ((double)ResourceArchive.field_b / 10.0));
          if (!this.field_p) {
            if (LoginRetryGate.field_m.field_T &&
              this.field_d.field_c.field_k.field_a != 0) {
              MagnifierHoverSpriteState.field_a.draw(param1 + 418, 31);
            } else {
              VoronoiNoiseOperator.field_r.draw(param1 + 418, 41);
            }
          }
          FoodBasketItemList.field_a.drawWithOpacity(param1 + 524, 420, 64);
          BattleState.field_u.draw(param1 + 540, 424);
          ShoppingBagTutorialLesson.field_n[5].draw(524 + param1, 300);
          if (this.field_n <= 0) {
            if ((BirthDateChatEnableForm.field_H.field_T ||
              this.isPointerInsideCleanControl(true)) &&
              (this.field_d.field_c.field_k.field_a != 0 &&
              !this.field_i)) {
              ShoppingBagTutorialLesson.field_n[0].draw(param1 + 524, 300);
            } else {
              ShoppingBagTutorialLesson.field_n[2].draw(param1 + 524, 300);
            }
          } else {
            if (8 >= this.field_n) {
              if (this.field_n > 4) {
                ShoppingBagTutorialLesson.field_n[4].draw(param1 + 524, 300);
              } else {
                if (this.field_n > 0) {
                  ShoppingBagTutorialLesson.field_n[0].draw(524 + param1, 300);
                }
              }
            } else {
              ShoppingBagTutorialLesson.field_n[3].draw(param1 + 524, 300);
            }
          }
          this.field_d.field_c.drawFridgeScreen(-125, param1);
          if (this.field_i &&
            this.field_q != null) {
            SoftwareRasterizer.darkenRectangle(0, 0, 640, 480);
            this.field_q.drawCreatureProfile(param2, 117);
          }
          if (this.field_s != null) {
            SoftwareRasterizer.darkenRectangle(0, 0, 640, 480);
            this.field_s.drawCreatureRemovalConfirmation(param0 - 2);
          }
          if (AccountRequestState.field_a &&
            param2) {
            DiveBomberAnimation.drawCurrentTutorialHighlights(true);
          }
          if (param0 != 2) {
            this.updateFridgeControlsAndDialogs((byte) 60);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var4), "saa.K(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void snapshotFridgeForSave(byte param0) {
        boolean discarded$0 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        FridgeCreature var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var3Lifetime1;
        var4 = BachelorFridge.field_y;
        try {
          CreatureBounceAnimation.field_m.field_e.field_i = this.field_d.field_c.field_i;
          var2_int = 0;
          if (param0 < 29) {
            discarded$0 = this.isPointerInsideCleanControl(false);
          }
          while (6 > var2_int) {
            for (var3 = 0; var3 < 10; var3++) {
              if (CreatureBounceAnimation.field_m.field_e.field_i[var2_int][var3].field_f != null) {
                CreatureBounceAnimation.field_m.field_e.field_i[var2_int][var3].field_f.checkFoodItemLayoutGuard(true);
              }
            }
            var2_int++;
          }
          CreatureBounceAnimation.field_m.field_e.field_m = new IntrusiveDeque();
          var2 = (FridgeCreature) (this.field_d.field_c.field_m.beginForward((byte) 90));
          while (var2 != null) {
            CreatureBounceAnimation.field_m.field_e.field_m.addLast(var2.field_g, true);
            var2 = (FridgeCreature) (this.field_d.field_c.field_m.nextForward(0));
          }
          CreatureBounceAnimation.field_m.field_i = new CreatureProfile[50];
          var5 = 0;
          var3Lifetime1 = var5;
          while (var5 < 50) {
            if (null != this.field_d.field_c.field_r[var5]) {
              CreatureBounceAnimation.field_m.field_i[var5] = this.field_d.field_c.field_r[var5].field_g;
            }
            var5++;
          }
          CreatureBounceAnimation.field_m.field_c = this.field_d.field_c.field_n;
          CreatureBounceAnimation.field_m.field_f = this.field_d.field_c.field_k.field_o;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2_ref), "saa.B(" + param0 + ')');
        }
    }

    final void resetFridgeView(boolean param0, boolean param1) {
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = BachelorFridge.field_y;
        try {
          if (param1) {
            return;
          }
          this.field_d.field_c.field_k.closeShopAndFreezer(-123);
          this.field_q = null;
          TeleportAnimation.requestFridgeSave(-122);
          CranberryAnimation.playFridgeSaveSound((byte) 90);
          if (AttackUpAllAnimation.isAccountBackActionPending(-29919)) {
            if (!CreaturePartAnimationSequence.hasEnabledOption(false, TextureLine.field_i)) {
              FramedMessageDialog.switchClientScreenMode(true, 0, param0);
            } else {
              FramedMessageDialog.switchClientScreenMode(!param1, 9, param0);
            }
          } else {
            if (CreaturePartAnimationSequence.hasEnabledOption(false, TextureLine.field_i)) {
              FramedMessageDialog.switchClientScreenMode(!param1, 8, param0);
            } else {
              FramedMessageDialog.switchClientScreenMode(!param1, 0, param0);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var3), "saa.O(" + param0 + ',' + param1 + ')');
        }
    }

    final void handleAlternateFoodCheckout(byte param0) {
        try {
          if (param0 != 8) {
            field_u = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "saa.E(" + param0 + ')');
        }
    }

    FridgeInterface(String param0) {
        PrivateMessagePreviewExplanation discarded$1 = null;
        int var3 = 0;
        int[] var2 = null;
        int[] var5 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        this.field_e = DiskCacheWorker.field_d;
        try {
          this.field_d = new EmailLoginLabelState(param0, CreatureBounceAnimation.field_m);
          this.field_d.field_c.initializeFridgeInterface(false, this);
          this.restoreSavedFridgeContents((byte) 13);
          discarded$1 = new PrivateMessagePreviewExplanation(this.field_d.field_c);
          this.createFridgeControls(false);
          this.field_g = -1;
          this.field_l = -1;
          var5 = TextureLine.field_i;
          var2 = var5;
          for (var3 = 0; var3 < 8; var3++) {
            var5[var3] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_8_0 = var2_ref;
          stackIn_8_1 = new StringBuilder().append("saa.<init>(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    static {
        field_b = 20;
        field_u = "Player names can be up to 12 letters, numbers and underscores";
        field_r = "Disruptive behaviour";
    }
}
