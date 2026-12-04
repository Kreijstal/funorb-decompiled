/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlayerContextMenu {
    static IndexedSprite[] field_h;
    static UiComponent field_i;
    private String field_f;
    UiComponent field_g;
    static Sprite[] field_l;
    LobbyActionMenu field_a;
    private long field_e;
    private int[] field_c;
    private int field_b;
    static int[] field_d;
    String field_j;
    int field_k;

    final void addLobbyInvitationActions(boolean param0) {
        String var3;
        int var4;
        LobbyGameRosterEntry var5;
        var4 = BachelorFridge.field_y;
        if (null == SnowAnimation.field_w) {
          var5 = SuperSpeedAllEvent.findLobbyGameById(-12411, this.field_k);
          if (var5 != null) {
            var3 = var5.field_Jb;
            if (var5.field_Wb) {
              this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(param0, new String[]{var3}, WidgetTheme.field_a), true, 2);
              this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var3}, QuickChatCategoryArchive.field_a), true, 3);
            } else {
              if (var5.field_zb) {
                this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var3}, ChangeAllCreaturesHealthEffect.field_i), true, 2);
              } else {
                if (!var5.field_gc &&
                  var5.field_Fb && (!var5.field_Zb ||
                  var5.field_zb)) {
                  this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(param0, new String[]{var3}, LobbyJoinActionState.field_m), true, 2);
                }
              }
              if (var5.field_gc) {
                this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var3}, MidiNote.field_s), true, 3);
              }
            }
          }
        }
        if (!param0) {
          this.drawPlayerContextMenu((byte) -72, true);
        }
    }

    final void addChatVisibilityActions(int param0, LobbyChatEntry param1) {
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param1.field_i) {
            return;
          }
          if (param0 > -26) {
            this.field_c = (int[]) null;
          }
          this.field_b = param1.field_p;
          if (0 == param1.field_p) {
            if (ShuffleSpecial.field_p == 0) {
              this.field_a.addTextAction(ChatVisibilityState.field_c, true, 12);
            }
            this.field_a.addTextAction(BirthDateChatEnableForm.field_D, true, 13);
          }
          if (param1.field_p == 1) {
            if (IncomingGamePacketState.field_c == 0) {
              this.field_a.addTextAction(RatedMatchSetupPanel.field_i, true, 12);
            }
            this.field_a.addTextAction(GasCloudAnimation.field_B, true, 13);
          }
          if (param1.field_p == 2) {
            if (0 == SavedRasterState.field_g) {
              this.field_a.addTextAction(FoodBasketItemList.field_c, true, 12);
            }
            this.field_a.addTextAction(CreatureFoodSlotEntry.field_f, true, 13);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_22_0 = var3;
          stackIn_22_1 = new StringBuilder().append("ik.N(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final void addReportPlayerAction(int param0) {
        String var3 = null;
        if (null != this.field_j &&
          ~this.field_e != ~LabeledWidgetContainer.field_F) {
          var3 = this.getTargetDisplayName(param0 - 13144);
          String var2 = var3;
          this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var3}, LoginPacketKind.field_d), true, 17);
        }
        if (param0 != 21654) {
          field_l = (Sprite[]) null;
        }
    }

    final void addCurrentGamePlayerActions(int param0, boolean param1) {
        LobbyPlayerEntry var4;
        String var5;
        int var6;
        LobbyPlayerEntry var7;
        var6 = BachelorFridge.field_y;
        if (param0 <= 113) {
          return;
        }
        if (null != this.field_j &&
          this.field_e != LabeledWidgetContainer.field_F &&
          SnowAnimation.field_w != null &&
          ZombiesEvent.isLobbyGameSetupPanelOpen(-117)) {
          var7 = TileSpriteParticleAnimation.lookupLobbyProfileById(this.field_e, false);
          var4 = ImageProducerRasterBuffer.findLobbyPlayerById(this.field_e, 28791);
          var5 = this.getTargetDisplayName(8510);
          if (var4 != null) {
            if (!SnowAnimation.field_w.field_Zb ||
              !(0 > SnowAnimation.field_w.field_Nb)) {
              this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var5}, FlyCaptureAnimation.field_m), true, 1);
            }
          } else {
            if (var7 != null &&
              SnowAnimation.field_w.field_Fb &&
              SnowAnimation.field_w.field_Rb < SnowAnimation.field_w.field_Pb) {
              if (var7.field_wb) {
                this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var5}, HailAnimation.field_w), true, 1);
              } else {
                if (param1 &&
                  var7.field_Ob) {
                  this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var5}, BattleState.field_q), true, 0);
                  this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var5}, CreatureProfile.field_r), true, 1);
                } else {
                  this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var5}, FloatingNotice.field_m), true, 0);
                }
              }
            }
          }
        }

    }

    public static void releaseStatics(byte param0) {
        field_l = null;
        field_d = null;
        field_i = null;
        field_h = null;
        if (param0 <= 34) {
          field_d = (int[]) null;
        }
    }

    final static Sprite createSolidSquareSprite(int param0, int param1, int param2) {
        int var4 = 0;
        int var5 = BachelorFridge.field_y;
        Sprite var6 = new Sprite(param0, param0);
        Sprite var3 = var6;
        if (param2 != 2) {
          return (Sprite) null;
        }
        for (var4 = 0; var4 < var3.field_v.length; var4++) {
          var6.field_v[var4] = param1;
        }
        return var3;
    }

    private final boolean handleLobbyAndTableAction(int param0, int param1, int param2) {
        boolean discarded$1 = false;
        int var5;
        var5 = BachelorFridge.field_y;
        if (param1 != 10960) {
          discarded$1 = this.handleSocialAndChatAction(-100, 21, 18);
        }
        if (param0 == 0) {
          LobbyListAndActionState.sendLobbyActionForPlayer((byte) 35, this.field_e, param2);
        } else {
          if (param0 == 1) {
            BuffVendorAnimation.writePlayerIdActionRequest(this.field_e, param2, 2);
          } else {
            if (2 != param0) {
              if (param0 != 3) {
                if (param0 == 10) {
                  CreatureOrder.writeLobbyGameSelectionRequest(param2, this.field_k, false);
                } else {
                  if (param0 != 15) {
                    if (param0 != 16) {
                      return false;
                    }
                    PacketBuffer.setExpandedLobbyRoom(0, param2, (byte) 87);
                  } else {
                    PacketBuffer.setExpandedLobbyRoom(this.field_k, param2, (byte) -101);
                  }
                }
              } else {
                ChargeAttackAnimation.writeLeaveLobbyGameRequest(param2, this.field_k, param1 - 10959);
              }
            } else {
              FridgeDirtLevelState.writeSpectateLobbyGameRequest(false, param2, this.field_k);
            }
          }
        }
        return true;
    }

    final void drawPlayerContextMenu(byte param0, boolean param1) {
        this.field_a.drawComponentTree(param1, 7802);
        if (param0 >= -119) {
          this.field_g = (UiComponent) null;
        }
    }

    final void addPlayerListAndReplyActions(int[] param0, byte param1, int param2) {
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var4 = null;
        RuntimeException var4_ref = null;
        SocialContactListRow var5 = null;
        int var6 = 0;
        String var7 = null;
        try {
          if (param1 >= -105) {
            this.isPlayerContextMenuOpen(false);
          }
          if (null != this.field_j && (~LabeledWidgetContainer.field_F != ~this.field_e ||
            param2 == 2)) {
            if (PasswordEmailWarningState.field_c != 2) {
              return;
            }
            var7 = this.getTargetDisplayName(8510);
            var4 = var7;
            var5 = DisableAnimation.findFriendByName(-100, this.field_j);
            var6 = DisableAnimation.isPlayerIgnored((byte) 5, this.field_j) ? 1 : 0;
            if (var5 == null &&
              var6 == 0) {
              this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var7}, ClippedThickRectangleRasterizer.field_a), true, 4);
              this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var7}, TargetedAttackEvent.field_v), true, 6);
              if (param0 != null &&
                2 != param2 &&
                !AlphaWidgetContainer.field_I) {
                this.field_c = param0;
                this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var7}, VerticalGradientOperator.field_n), true, 19);
              }
            }
            if (var5 != null) {
              if (!MembershipBenefitsArchiveState.isActivePrivateChatRecipient((byte) -24, this.field_j) &&
                !AlphaWidgetContainer.field_I) {
                if (!ToggleBoxPainter.field_j) {
                  this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var7}, DirectionalCreatureParticleBurst.field_m), true, 8);
                }
                this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var7}, FridgeRoutePlanner.field_i), true, 18);
                if (param0 != null) {
                  this.field_c = param0;
                  this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var7}, VerticalGradientOperator.field_n), true, 19);
                }
              }
              this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var7}, BirthDateValidator.field_g), true, 5);
            }
            if (var6 == 0) {
              return;
            }
            this.field_a.addTextAction(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var7}, MandelbrotOperator.field_n), true, 7);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_31_0 = var4_ref;
          stackIn_31_1 = new StringBuilder().append("ik.D(");
          if (param0 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final boolean handleSocialAndChatAction(int param0, int param1, int param2) {
        boolean discarded$1 = false;
        int var5;
        var5 = BachelorFridge.field_y;
        if (param0 != -14) {
          discarded$1 = this.handlePlayerListAction(35, -60, 45);
        }
        if (8 == param2) {
          BuffVendorAnimation.openPrivateChatConversation(this.field_e, this.field_j, false);
        } else {
          if (param2 != 18) {
            if (param2 != 11) {
              if (param2 != 12) {
                if (param2 != 13) {
                  if (14 != param2) {
                    if (20 != param2) {
                      if (19 != param2) {
                        return false;
                      }
                      NoEffectSpecialEvent.openQuickChatOptions(this.field_c, this.field_e, this.field_b, false, this.field_j);
                      return true;
                    }
                    HomingMissileEvent.resetChatComposer(param0 + 14);
                  } else {
                    LobbyChatHistoryState.setChatComposerActive(true);
                  }
                } else {
                  HomingMissileEvent.updateChatFilterSetting(param0 ^ -108, this.field_b, param1, 2);
                }
              } else {
                HomingMissileEvent.updateChatFilterSetting(123, this.field_b, param1, 1);
              }
            } else {
              HomingMissileEvent.updateChatFilterSetting(param0 ^ -117, this.field_b, param1, 0);
            }
          } else {
            BufferedSocket.openPrivateMessageComposer(this.field_j, (byte) 89, this.field_e);
          }
        }
        return true;
    }

    private final String getTargetDisplayName(int param0) {
        String var2 = null;
        if (param0 != 8510) {
          this.field_k = 101;
        }
        if (null == this.field_f) {
          var2 = this.field_j;
        } else {
          var2 = this.field_f;
        }
        return var2;
    }

    final boolean isPlayerContextMenuOpen(boolean param0) {
        String discarded$1 = null;
        boolean stackIn_6_0 = false;
        if (!param0) {
          discarded$1 = this.getTargetDisplayName(-99);
        }
        stackIn_6_0 = (null != this.field_a) && (this.field_a.cancelOnEscape(0));
        return stackIn_6_0;
    }

    final boolean handlePlayerContextMenuInput(boolean param0, boolean param1, int param2, int param3, int param4) {
        int var6 = this.field_a.pollSelectedAction(param1, 74);
        if (var6 == -2) {
          return false;
        }
        boolean discarded$0 = this.handleLobbyAndTableAction(var6, 10960, param4);
        boolean discarded$3 = this.handlePlayerListAction(param2, var6, 96);
        if (!param0) {
          return false;
        }
        boolean discarded$4 = this.handleSocialAndChatAction(-14, param2, var6);
        boolean discarded$5 = this.openPlayerReportDialog(var6, param3, -12211);
        return true;
    }

    final static void sendFreezeCreatureRequest(int param0, FridgeCreature param1, int param2, int param3) {
        BitPacketBuffer var4 = null;
        int var5 = 0;
        if (AttackUpAllAnimation.isAccountBackActionPending(-29919)) {
          return;
        }
        try {
          var4 = StandardContentDialog.field_fb;
          var4.writeCipheredByte(85, (byte) 117);
          StandardContentDialog.field_fb.position = StandardContentDialog.field_fb.position + 2;
          var5 = StandardContentDialog.field_fb.position;
          IndentedTextBuilder.writeGameOptionEntry(param1.field_g, var4, (byte) -116);
          var4.writeByte(param0, 0);
          var4.writeByte(param3, param2 ^ param2);
          StandardContentDialog.field_fb.writeLengthShort((byte) -88, StandardContentDialog.field_fb.position - var5);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ik.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final boolean openPlayerReportDialog(int param0, int param1, int param2) {
        if (param0 == 17) {
          HslAdjustOperator.field_n = new ReportReasonDialog(this.field_g.field_D, this.field_g.field_M, this.field_g.field_sb, this.field_g.field_p, param1, BoundedRandomAccessFile.field_d, FridgeFoodListState.field_c, SlowAllEvent.field_s, CreatureArtworkAndCatalogState.field_m, RageAnimation.field_v, DefeatedCreatureEntry.field_k, this.field_j, this.field_e);
          return true;
        }
        if (param2 != -12211) {
          return true;
        }
        return false;
    }

    private final boolean handlePlayerListAction(int param0, int param1, int param2) {
        boolean discarded$1 = false;
        Object var4;
        String var4_ref;
        String var5;
        if (param2 <= 12) {
          discarded$1 = this.handleSocialAndChatAction(79, -108, -76);
        }
        var4 = null;
        if (param1 == 4) {
          var4_ref = InterfaceFrameSprites.getSocialActionValidationError(-26181, param0, this.field_j);
        } else {
          if (param1 != 5) {
            if (param1 != 6) {
              if (param1 != 7) {
                return false;
              }
              var4_ref = DreamsSpecial.removeIgnoredPlayer(2, this.field_j, this.field_f, param0);
            } else {
              var4_ref = RisingBeamAnimation.requestAddIgnoredPlayer(this.field_j, (byte) -80, param0);
            }
          } else {
            var4_ref = RadialSelectorPainter.removeFriendByName(param0, this.field_j, -100);
          }
        }
        if (var4_ref == null) {
          return true;
        }
        var5 = (String) null;
        ModalDialog.appendLobbyChatEntry(this.field_j, 0, 124, (String) null, var4_ref, 2);
        return true;
    }

    PlayerContextMenu(UiComponent param0, long param1, String param2, String param3, int param4, int param5, int[] param6) {
        try {
          this.field_a = new LobbyActionMenu(SpecialOrder.field_o);
          this.field_f = param3;
          this.field_j = param2;
          this.field_k = param4;
          this.field_g = param0;
          this.field_b = param5;
          this.field_e = param1;
          this.field_c = param6;
          param0.field_t = true;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ik.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
