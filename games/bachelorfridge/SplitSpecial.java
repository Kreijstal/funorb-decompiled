/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SplitSpecial extends SpecialOrder {
    static UiComponent field_p;

    final static BattleUpdate decodeBoardChangeBatch(byte param0, PacketBuffer param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        BoardChangeBatch stackIn_1_0 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -55 % ((-47 - param0) / 55);
          stackIn_1_0 = new BoardChangeBatch(param1);
          return (BattleUpdate) ((Object) stackIn_1_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_5_0 = var2;
          stackIn_5_1 = new StringBuilder().append("hj.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final static SocialContactListRow updateAndPickLobbyContact(int param0, int param1, boolean param2) {
        SocialContactListRow stackIn_3_0 = null;
        VerticalScrollPane stackIn_7_0;
        int stackIn_7_1;
        int stackIn_7_2;
        int stackIn_7_3;
        boolean stackIn_8_4 = false;
        SocialContactListRow stackIn_12_0 = null;
        UiComponent stackIn_35_0 = null;
        String stackIn_36_1 = null;
        UiComponent stackIn_39_0 = null;
        String stackIn_40_1 = null;
        int stackIn_44_0 = 0;
        Object stackIn_91_0 = null;
        Object stackIn_104_0 = null;
        RuntimeException decompiledCaughtException = null;
        SocialContactListRow stackOut_11_0;
        int var3_int = 0;
        RuntimeException var3 = null;
        IntrusiveDeque var4 = null;
        Object var5 = null;
        Object var6 = null;
        SocialContactListRow var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        String var16 = null;
        PlayerContextMenu var17 = null;
        String var18 = null;
        int var19 = 0;
        PlayerContextMenu var17Lifetime1;
        String var18Lifetime1;
        var19 = BachelorFridge.field_y;
        try {
          if (param0 != 0) {
            stackIn_3_0 = (SocialContactListRow) null;
            return stackIn_3_0;
          }
          stackIn_7_0 = LobbyPlayerPanelAndNoiseState.field_a.field_xb;
          stackIn_7_1 = LeaderboardRequestAndNoticeState.field_h + 2;
          stackIn_7_2 = 2;
          stackIn_7_3 = (LeaderboardRequestAndNoticeState.field_h * 3 + 6) * param1;
          stackIn_8_4 = (QuickChatAndRetryState.field_m == LobbyPlayerPanelAndNoiseState.field_a.field_xb);
          boolean decompiledFrameRemainder0 = true;
          var3_int = ((VerticalScrollPane) (Object) stackIn_7_0).handleVerticalScrollInput(stackIn_7_1, stackIn_7_2, stackIn_7_3, stackIn_8_4, param2, true) ? 1 : 0;
          var4 = LobbyPlayerPanelAndNoiseState.field_a.field_wb.children;
          var5 = null;
          if (PasswordEmailWarningState.field_c == 2) {
            LoginCredentialsAndAppletState.field_d.field_u = true;
            FullscreenFocusCanvas.field_d.field_Z = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{StandardContentDialog.field_gb}, FoodBasketWidgetState.field_c);
            LobbyPlayerPanelAndNoiseState.field_a.field_xb.field_wb.field_Z = null;
            var6 = null;
            var7 = (SocialContactListRow) (var4.beginForward((byte) 90));
            boolean decompiledNaturalLoopExit0 = false;
            while (!(decompiledNaturalLoopExit0 = (null == var7))) {
              var8 = 0;
              stackOut_11_0 = var7;
              stackIn_91_0 = stackOut_11_0;
              stackIn_12_0 = stackOut_11_0;
              if (var19 == 0) {
                if (stackIn_12_0.children == null) {
                  var7.field_Db = new UiComponent(0L, ClientException.field_c);
                  var7.addChildComponent(~param0, var7.field_Db);
                  var7.field_Eb = new UiComponent(0L, CreatureTypeCatalogAndRowStyle.field_l);
                  var7.addChildComponent(-1, var7.field_Eb);
                  var7.field_zb = new UiComponent(0L, ClientException.field_c);
                  var7.addChildComponent(-1, var7.field_zb);
                  var7.field_Eb.field_N = 2;
                  var8 = 1;
                  var7.markChildComponentsDirty((byte) 121);
                }
                var7.field_sb = LobbyPlayerPanelAndNoiseState.field_a.field_wb.field_sb;
                var9 = 0;
                if (var7.field_vb != null) {
                  if (var7.field_vb == StandardContentDialog.field_gb) {
                    var10 = 52224;
                    var11 = 6750054;
                  } else {
                    var10 = 13421568;
                    var11 = 16777062;
                  }
                } else {
                  var10 = 13369344;
                  var11 = 16737894;
                }
                var12 = 0;
                if (var7.field_Ab != null &&
                  !var7.field_Ab.equals("")) {
                  var7.field_zb.field_ab = var11;
                  var7.field_zb.field_v = TeleportAnimation.field_x;
                  var12 = 1;
                  var7.field_zb.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, 3 + TeleportAnimation.field_x.field_n, 0, var9);
                }
                var7.field_Eb.field_gb = var10;
                var7.field_Db.field_gb = var10;
                var7.field_Eb.field_w = var11;
                var7.field_Db.field_w = var11;
                var7.field_Eb.field_G = var11;
                var7.field_Db.field_G = var11;
                var7.field_Eb.field_ab = var11;
                var7.field_Db.field_ab = var11;
                var13 = 0;
                var14 = -82 + var7.field_sb;
                if (var12 != 0) {
                  var13 = TeleportAnimation.field_x.field_n + 3;
                  var14 = var14 - var13;
                }
                stackIn_35_0 = var7.field_Db;
                if (var14 > 0) {
                  stackIn_36_1 = BitmapFont.truncateWithEllipsis(var7.field_Db.field_jb, var7.field_xb, var14);
                } else {
                  stackIn_36_1 = var7.field_xb;
                }
                stackIn_35_0.field_Z = stackIn_36_1;
                var7.field_Db.setBounds(LeaderboardRequestAndNoticeState.field_h, param0 + 31407, var14, var13, var9);
                stackIn_39_0 = var7.field_Eb;
                if (null != var7.field_vb) {
                  stackIn_40_1 = var7.field_vb;
                } else {
                  stackIn_40_1 = HomingMissileAnimation.field_y;
                }
                stackIn_39_0.field_Z = stackIn_40_1;
                var7.field_Eb.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, 80, var7.field_sb - 80, var9);
                stackIn_44_0 = (var7.field_Db.field_Z.equals(var7.field_xb)) ? 0 : 1;
                var15 = stackIn_44_0;
                var9 = var9 + LeaderboardRequestAndNoticeState.field_h;
                if (var3_int == 0) {
                  var7.field_hb = var9 - var7.field_p;
                }
                if (var8 != 0) {
                  LobbyPlayerPanelAndNoiseState.field_a.field_wb.positionComponentBelow(false, var7, (UiComponent) (var6), 2);
                }
                var6 = var7;
                if (null != var7.field_zb &&
                  var7.field_zb.field_T) {
                  MusicPatchPcmStream.field_m = var7.field_Ab;
                } else if (0 == var7.field_R) {
                  if (var7.field_Db.field_T &&
                    var15 != 0) {
                    MusicPatchPcmStream.field_m = var7.field_xb;
                  }
                } else {
                  var16 = var7.field_xb;
                  SleepEvent.openPlayerContextMenu(-1, (int[]) null, 0L, (String) null, var16, -1, -123, LobbyPlayerPanelAndNoiseState.field_a.field_xb, var7);
                  if (var7.field_vb != null &&
                    !MembershipBenefitsArchiveState.isActivePrivateChatRecipient((byte) -24, NetworkGameClient.field_u.field_j) &&
                    !AlphaWidgetContainer.field_I) {
                    if (!ToggleBoxPainter.field_j) {
                      var17 = NetworkGameClient.field_u;
                      var18 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var16}, DirectionalCreatureParticleBurst.field_m);
                      var17.field_a.addTextAction(var18, true, 8);
                    }
                    var17Lifetime1 = NetworkGameClient.field_u;
                    var18Lifetime1 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var16}, FridgeRoutePlanner.field_i);
                    var17Lifetime1.field_a.addTextAction(var18Lifetime1, true, 18);
                  }
                  var5 = var7;
                }
                var7 = (SocialContactListRow) (var4.nextForward(0));
                continue;
              }
              break;
            }
            if (decompiledNaturalLoopExit0) {
              if (LobbyPlayerPanelAndNoiseState.field_a.field_Ab.field_R != 0) {
                RefreshingSpecial.field_p = new ChatInputPrompt(LobbyPlayerPanelAndNoiseState.field_a.field_Ab.field_D, LobbyPlayerPanelAndNoiseState.field_a.field_Ab.field_M, LobbyPlayerPanelAndNoiseState.field_a.field_Ab.field_sb, LobbyPlayerPanelAndNoiseState.field_a.field_Ab.field_p, ColoredTilePulseEffect.field_g, PendingFoodItemCount.field_i, CreatureArtworkAndCatalogState.field_m, CreatureArtworkAndCatalogState.field_m);
                GzipDecompressor.field_f = 0;
              }
              stackIn_91_0 = LobbyPlayerPanelAndNoiseState.field_a.field_yb;
            }
            if (((UiComponent) (stackIn_91_0)).field_R != 0) {
              RefreshingSpecial.field_p = new ChatInputPrompt(LobbyPlayerPanelAndNoiseState.field_a.field_yb.field_D, LobbyPlayerPanelAndNoiseState.field_a.field_yb.field_M, LobbyPlayerPanelAndNoiseState.field_a.field_yb.field_sb, LobbyPlayerPanelAndNoiseState.field_a.field_yb.field_p, GameStartedAndIgnoreListState.field_f, PendingFoodItemCount.field_i, CreatureArtworkAndCatalogState.field_m, CreatureArtworkAndCatalogState.field_m);
              GzipDecompressor.field_f = 1;
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            FullscreenFocusCanvas.field_d.field_Z = QuickChatMenuRoot.field_b;
            LoginCredentialsAndAppletState.field_d.field_u = false;
            if (PasswordEmailWarningState.field_c == 1) {
              LobbyPlayerPanelAndNoiseState.field_a.field_xb.field_wb.field_Z = DamagePopupAnimation.field_m;
              if (var19 != 0) {
                LobbyPlayerPanelAndNoiseState.field_a.field_xb.field_wb.field_Z = LobbyPlayerEntry.field_Ab;
              }
            } else {
              LobbyPlayerPanelAndNoiseState.field_a.field_xb.field_wb.field_Z = LobbyPlayerEntry.field_Ab;
            }
            MouseInputHandler.resetChildWidgetInputState((byte) -126, LobbyPlayerPanelAndNoiseState.field_a.field_wb);
          }
          stackIn_104_0 = var5;
          return (SocialContactListRow) (stackIn_104_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var3), "hj.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    SplitSpecial(int param0, BattleCreature param1) {
        super(param0, param1);
    }

    final CreatureEvent createEvent(BattleState param0, int param1) {
        BattleCreature var3 = null;
        RuntimeException var3_ref = null;
        SplitEvent var4 = null;
        SplitEvent stackIn_4_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 3) {
            field_p = (UiComponent) null;
          }
          var3 = this.creature.resolveCreature(15, param0);
          var4 = new SplitEvent(this.moveId, new CreatureRef(var3));
          stackIn_4_0 = var4;
          return (CreatureEvent) ((Object) stackIn_4_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_8_0 = var3_ref;
          stackIn_8_1 = new StringBuilder().append("hj.A(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearSharedSplitWidget(byte param0) {
        try {
          field_p = null;
          if (param0 >= -80) {
            field_p = (UiComponent) null;
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "hj.D(" + param0 + ')');
        }
    }

    static {
    }
}
