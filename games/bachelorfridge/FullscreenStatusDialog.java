/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenStatusDialog extends ResizableModalDialog implements WidgetActionListener {
    private InteractiveWidget field_U;
    static Sprite field_S;
    static String field_V;
    static ResourceArchive field_T;

    final static int updateMembershipSlides(boolean param0, int param1) {
        int stackIn_61_0 = 0;
        int stackIn_64_0 = 0;
        int stackIn_71_0 = 0;
        int stackIn_74_0 = 0;
        int stackIn_78_0 = 0;
        int stackIn_80_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = BachelorFridge.field_y;
        try {
          ArenaTheme.field_f = ArenaTheme.field_f + 65536;
          while (HoveringStatusVisual.multiplyFixedPoint16(LoginPanel.field_D, ArenaTheme.field_f, false) >= 65536) {
            InvincibleEvent.field_s = InvincibleEvent.field_s + 1;
            ArenaTheme.field_f = ArenaTheme.field_f - LoginPanel.field_D;
          }
          var2_int = -1;
          if (null == AccountNameSuggestionsAndClanText.field_f) {
            if (null != ActorAnimation.field_m) {
              var2_int = ActorAnimation.field_m.length;
            }
          } else {
            var2_int = AccountNameSuggestionsAndClanText.field_f.length;
          }
          if (-1 != var2_int) {
            boolean decompiledFrameRemainder0 = true;
            if (LoginPanel.field_G > DreamsAnimation.field_A) {
              DreamsAnimation.field_A = DreamsAnimation.field_A + 1;
              if (LoginPanel.field_E < DreamsAnimation.field_A && (AccountNameSuggestionsAndClanText.field_f == null ||
                null == AccountNameSuggestionsAndClanText.field_f[FirstBattleTutorialLesson.field_l])) {
                DreamsAnimation.field_A = DreamsAnimation.field_A - 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                if (DreamsAnimation.field_A >= LoginPanel.field_G &&
                  AccountNameSuggestionsAndClanText.field_f[(FirstBattleTutorialLesson.field_l + 1) % var2_int] == null) {
                  DreamsAnimation.field_A = DreamsAnimation.field_A - 1;
                }
              }
            }
            if (DreamsAnimation.field_A >= LoginPanel.field_G) {
              ReportRulesAndMenuArtworkState.field_n = FirstBattleTutorialLesson.field_l;
              if (!ResetSpecial.field_p) {
                FirstBattleTutorialLesson.field_l = FirstBattleTutorialLesson.field_l - 1;
                if (FirstBattleTutorialLesson.field_l < 0) {
                  FirstBattleTutorialLesson.field_l = FirstBattleTutorialLesson.field_l + var2_int;
                }
              } else {
                FirstBattleTutorialLesson.field_l = FirstBattleTutorialLesson.field_l + 1;
                if (FirstBattleTutorialLesson.field_l >= var2_int) {
                  FirstBattleTutorialLesson.field_l = FirstBattleTutorialLesson.field_l - var2_int;
                }
              }
              DreamsAnimation.field_A = DreamsAnimation.field_A - LoginPanel.field_G;
            }
            if (LoginPanel.field_E < DreamsAnimation.field_A) {
              ResetSpecial.field_p = true;
            }
          }
          if (param1 != 0) {
            field_V = (String) null;
          }
          if (PizzaArenaTheme.field_h != null) {
            var3 = 357 - PizzaArenaTheme.field_h.field_o / 2;
            var4 = 0;
            if (0 != FoodListSelectionState.field_c &&
              var3 < QuickChatCategoryDefinition.field_r &&
              QuickChatCategoryDefinition.field_r < PizzaArenaTheme.field_h.field_p + var3) {
              if (269 - PizzaArenaTheme.field_h.field_q < PointerXState.field_a &&
                PointerXState.field_a < 269) {
                var4 = 1;
                ResetSpecial.field_p = false;
                DreamsAnimation.field_A = LoginPanel.field_G;
              }
              if (586 < PointerXState.field_a &&
                PointerXState.field_a < 586 + PizzaArenaTheme.field_h.field_q) {
                var4 = 1;
                ResetSpecial.field_p = true;
                DreamsAnimation.field_A = LoginPanel.field_G;
              }
            }
            if (var4 == 0 &&
              LoginPanel.field_E < DreamsAnimation.field_A &&
              PointerYAndBoardTileState.field_m > var3 &&
              PizzaArenaTheme.field_h.field_p + var3 > PointerYAndBoardTileState.field_m) {
              if (-PizzaArenaTheme.field_h.field_q + 269 < CreatureProfileDialog.field_p &&
                CreatureProfileDialog.field_p < 269) {
                DreamsAnimation.field_A = LoginPanel.field_E;
              }
              if (586 < CreatureProfileDialog.field_p &&
                CreatureProfileDialog.field_p < 586 + PizzaArenaTheme.field_h.field_q) {
                DreamsAnimation.field_A = LoginPanel.field_E;
              }
            }
          }
          if (param0) {
            ClearPendingPetAttackEffect.field_i.updatePointerSelection(EquipmentRequirementAndFriendIndexState.findMembershipButtonAt(QuickChatCategoryDefinition.field_r, PointerXState.field_a, false), -121, EquipmentRequirementAndFriendIndexState.findMembershipButtonAt(PointerYAndBoardTileState.field_m, CreatureProfileDialog.field_p, false));
            if (ClearPendingPetAttackEffect.field_i.isSelectionActivated(0)) {
              if (ClearPendingPetAttackEffect.field_i.field_g == 0) {
                stackIn_61_0 = 3;
                return stackIn_61_0;
              }
              if (ClearPendingPetAttackEffect.field_i.field_g == 1) {
                stackIn_64_0 = 2;
                return stackIn_64_0;
              }
            }
            while (ClientModeAndKeyboardState.pollKeyboardSnapshotEvent(param1 + 127)) {
              ClearPendingPetAttackEffect.field_i.handleHorizontalMenuKeys(0, -128);
              if (ClearPendingPetAttackEffect.field_i.isSelectionActivated(0)) {
                if (ClearPendingPetAttackEffect.field_i.field_g == 0) {
                  stackIn_71_0 = 3;
                  return stackIn_71_0;
                }
                if (1 == ClearPendingPetAttackEffect.field_i.field_g) {
                  stackIn_74_0 = 1;
                  return stackIn_74_0;
                }
              }
              if (TileSpriteParticleAnimation.field_k != 13) {
                continue;
              }
              stackIn_78_0 = 1;
              return stackIn_78_0;
            }
          }
          stackIn_80_0 = 0;
          return stackIn_80_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "em.T(" + param0 + ',' + param1 + ')');
        }
    }

    final static void unpackChatFilterSettings(int param0, int param1) {
        ShuffleSpecial.field_p = param1 >> 4 & 3;
        if (!(ShuffleSpecial.field_p <= 2)) {
          ShuffleSpecial.field_p = 2;
        }
        IncomingGamePacketState.field_c = param1 >> 2 & 3;
        if (2 < IncomingGamePacketState.field_c) {
          IncomingGamePacketState.field_c = 2;
          SavedRasterState.field_g = 3 & param1;
          if (param0 < SavedRasterState.field_g) {
            SavedRasterState.field_g = 2;
            return;
          }
          return;
        }
        SavedRasterState.field_g = 3 & param1;
        if (param0 < SavedRasterState.field_g) {
          SavedRasterState.field_g = 2;
          return;
        }
    }

    private final InteractiveWidget createCloseButton(int param0, String param1, WidgetListener param2) {
        InteractiveWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        int var6 = 0;
        InteractiveWidget stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new InteractiveWidget(param1, param2);
          var4.renderer = (WidgetRenderer) ((Object) new ThreePieceButtonRenderer());
          var6 = -85 % ((param0 + 69) / 54);
          var5 = this.height - 6;
          this.height = this.height + 38;
          var4.setBounds(15, 30, (byte) 59, this.width - 14 - 16, var5);
          this.addChild(var4, 61);
          this.refreshLayout(6);
          stackIn_1_0 = var4;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_4_0 = var4_ref;
          stackIn_4_1 = new StringBuilder().append("em.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    FullscreenStatusDialog(ModalDialogHost param0, FullscreenNoticeType param1) {
        super(param0, 200, 150);
        Object var3 = null;
        UiWidget var4 = null;
        Object stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = null;
          if (LobbyGameCreationState.field_b != param1) {
            if (FridgeTutorialAndAssetState.field_m == param1) {
              var3 = PlaceCreatureEffect.field_k;
              this.height = this.height + 10;
              if (BuffVendorAnimation.hasActiveGameConnection((byte) -127)) {
                this.height = this.height + 20;
                var3 = ProxySocketConnector.field_e;
              }
            } else {
              if (param1 == SplitAnimation.field_x) {
                this.height = this.height + 30;
                var3 = BoxBlurOperator.field_l;
              }
            }
          } else {
            var3 = LineNoiseOperator.field_l;
          }
          var4 = new UiWidget((String) (var3), (WidgetListener) null);
          var4.y = 50;
          var4.height = 80;
          var4.x = 0;
          var4.width = this.width;
          var4.renderer = (WidgetRenderer) ((Object) new DefaultWidgetRenderer(LoginBrowserState.field_l, 10, 10, 0, 10, 16777215, -1, 1, 0, 16, 0, 0, true));
          this.addChild(var4, 70);
          this.field_U = this.createCloseButton(-2, EmailUpdateMessages.field_d, (WidgetListener) (this));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("em.<init>(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) (stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    private final void closeStatusNotice(int param0) {
        if (!this.field_C) {
          return;
        }
        if (param0 != 0) {
          field_T = (ResourceArchive) null;
          this.field_C = false;
          return;
        }
        this.field_C = false;
    }

    final static boolean hasPendingChatInputPrompt(byte param0) {
        if (param0 > -26) {
          return true;
        }
        return null != RefreshingSpecial.field_p ? true : false;
    }

    public final void onWidgetActivated(int param0, InteractiveWidget param1, int param2, byte param3, int param4) {
        RuntimeException var6 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_U == param1) {
            this.closeStatusNotice(0);
          }
          if (param3 >= 50) {
            return;
          }
          field_T = (ResourceArchive) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_7_0 = var6;
          stackIn_7_1 = new StringBuilder().append("em.AA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void releaseStatics(int param0) {
        field_T = null;
        field_S = null;
        field_V = null;
        if (param0 == -22799) {
          return;
        }
        FullscreenStatusDialog.releaseStatics(95);
    }

    static {
    }
}
