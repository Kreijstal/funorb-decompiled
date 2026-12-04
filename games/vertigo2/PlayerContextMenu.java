/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlayerContextMenu {
    UiPanel field_l;
    private int field_c;
    private int[] field_g;
    int field_j;
    static int[] field_m;
    private long field_o;
    static FullscreenNoticeType field_d;
    static int field_i;
    static String field_a;
    static UiPanel field_h;
    static String field_f;
    static String field_b;
    private String field_e;
    ContextMenuWidget field_n;
    String field_k;

    final void addPlayerContactActions(int[] param0, int param1, byte param2) {
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var4 = null;
        int var4_int = 0;
        RuntimeException var4_ref = null;
        SocialListPlayerRow var5 = null;
        int var6 = 0;
        String var7 = null;
        try {
          if (null != this.field_k && ((RadialSelectorWidget.field_N != this.field_o ||
            param1 == 2) &&
            2 == BirthDateValidationStatus.field_d)) {
            var7 = this.getTargetDisplayName(true);
            var4 = var7;
            var5 = ThreeSliceButtonStyle.findFriendByName(this.field_k, 0);
            var6 = UiWidget.hasIgnoredPlayerWithName(this.field_k, 100) ? 1 : 0;
            if (var5 == null &&
              var6 == 0) {
              this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var7}, LobbyAndRasterUtilities.field_e, 69), 4, 0);
              this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var7}, BitPacketBuffer.field_x, 103), 6, 0);
              if (param0 != null &&
                param1 != 2 &&
                !MusicPatchNode.field_r) {
                this.field_g = param0;
                this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var7}, DomainValidationStatus.field_b, -124), 19, 0);
              }
            }
            if (var5 != null) {
              if (!DualLinkNodeDeque.isActivePrivateChatRecipient(-89, this.field_k) &&
                !MusicPatchNode.field_r) {
                if (!AudioAndDisplayState.field_b) {
                  this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var7}, YawTransformConfiguration.field_b, -116), 8, 0);
                }
                this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var7}, QuickChatAndRotationSupport.field_d, 76), 18, 0);
                if (param0 != null) {
                  this.field_g = param0;
                  this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var7}, DomainValidationStatus.field_b, -128), 19, 0);
                }
              }
              this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var7}, ProgressDialog.field_X, -115), 5, 0);
            }
            if (var6 != 0) {
              this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var7}, RangeMaskTextureFilter.field_J, -121), 7, 0);
            }
          }
          var4_int = -4 / ((param2 + 17) / 33);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_27_0 = var4_ref;
          stackIn_27_1 = new StringBuilder().append("b.M(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final void addLobbyRoomActions(int param0) {
        String var3 = null;
        int var4 = Vertigo2.field_L ? 1 : 0;
        if (null != BezierTexturePrimitive.field_j) {
          if (param0 == 2) {
            return;
          }
          this.field_j = 36;
          return;
        }
        LobbyRoom var5 = LobbyAndRasterUtilities.findLobbyGameById(0, this.field_j);
        if (var5 != null) {
          var3 = var5.field_Nb;
          if (!var5.field_Sb) {
            if (!var5.field_dc) {
              if (var5.field_qc) {
                if (!var5.field_qc) {
                  if (param0 == 2) {
                    return;
                  }
                  this.field_j = 36;
                  return;
                }
                this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var3}, StripedProgressWidget.field_L, param0 ^ -114), 3, 0);
                if (param0 != 2) {
                  this.field_j = 36;
                  return;
                }
                return;
              }
              if (!var5.field_vc) {
                if (!var5.field_qc) {
                  if (param0 != 2) {
                    this.field_j = 36;
                    return;
                  }
                  return;
                }
                this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var3}, StripedProgressWidget.field_L, param0 ^ -114), 3, 0);
                if (param0 != 2) {
                  this.field_j = 36;
                  return;
                }
                return;
              }
              if (!var5.field_kc) {
                this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var3}, AccountFormValue.field_a, -117), 2, 0);
                if (!var5.field_qc) {
                  if (param0 != 2) {
                    this.field_j = 36;
                    return;
                  }
                  return;
                }
                this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var3}, StripedProgressWidget.field_L, param0 ^ -114), 3, 0);
                if (param0 != 2) {
                  this.field_j = 36;
                  return;
                }
                return;
              }
              if (var5.field_dc) {
                this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var3}, AccountFormValue.field_a, -117), 2, 0);
                if (!var5.field_qc) {
                  if (param0 != 2) {
                    this.field_j = 36;
                    return;
                  }
                  return;
                }
                this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var3}, StripedProgressWidget.field_L, param0 ^ -114), 3, 0);
                if (param0 != 2) {
                  this.field_j = 36;
                  return;
                }
                return;
              }
              if (!var5.field_qc) {
                if (param0 != 2) {
                  this.field_j = 36;
                  return;
                }
                return;
              }
              this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var3}, StripedProgressWidget.field_L, param0 ^ -114), 3, 0);
              if (param0 != 2) {
                this.field_j = 36;
                return;
              }
              return;
            }
            this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var3}, ContextMenuWidget.field_Ub, -123), 2, 0);
            if (!var5.field_qc) {
              if (param0 != 2) {
                this.field_j = 36;
                return;
              }
              return;
            }
            this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var3}, StripedProgressWidget.field_L, param0 ^ -114), 3, 0);
            if (param0 != 2) {
              this.field_j = 36;
              return;
            }
            return;
          }
          this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var3}, DateInputWidget.field_G, 87), 2, param0 - 2);
          this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var3}, MonochromeImageRowCache.field_b, -124), 3, 0);
          if (param0 != 2) {
            this.field_j = 36;
            return;
          }
          return;
        }
        if (param0 != 2) {
          this.field_j = 36;
          return;
        }
    }

    final void addReportPlayerAction(int param0) {
        String var3 = null;
        if (null != this.field_k &&
          this.field_o != RadialSelectorWidget.field_N) {
          var3 = this.getTargetDisplayName(true);
          String var2 = var3;
          this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var3}, PlayerContextMenuResources.field_c, -121), 17, 0);
        }
        if (param0 == -24634) {
          return;
        }
        field_f = (String) null;
    }

    final void addChatVisibilityActions(boolean param0, ChatMessage param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1.field_n) {
            return;
          }
          this.field_c = param1.field_s;
          if (param1.field_s == 0) {
            if (TileTextureFilter.field_B == 0) {
              this.field_n.addTextMenuAction(ChatRankAndRasterSupport.field_a, 12, 0);
            }
            this.field_n.addTextMenuAction(LobbyThemeAndLeaderboardSupport.field_d, 13, 0);
          }
          if (param1.field_s == 1) {
            if (ConfirmedEmailAvailabilityValidator.field_p == 0) {
              this.field_n.addTextMenuAction(MeshMaterialDecoder.field_b, 12, 0);
            }
            this.field_n.addTextMenuAction(ResizableModalDialog.field_P, 13, 0);
          }
          if (param1.field_s == 2) {
            if (SpriteLookupAndChatRateLimit.field_b == 0) {
              this.field_n.addTextMenuAction(AccountNameAndModeSupport.field_b, 12, 0);
            }
            this.field_n.addTextMenuAction(LobbyAndChatMessages.field_d, 13, 0);
          }
          if (param0) {
            return;
          }
          this.field_j = 116;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_22_0 = var3;
          stackIn_22_1 = new StringBuilder().append("b.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    private final boolean handleReportPlayerAction(int param0, int param1, int param2) {
        int var4 = 92 % ((param0 + 53) / 50);
        if (param1 != 17) {
          return false;
        }
        WeaveTextureFilter.field_z = new AbuseReportDialog(this.field_l.field_ob, this.field_l.field_C, this.field_l.field_Fb, this.field_l.field_db, param2, PlayerAvatarRenderer.field_D, TextureOperator.field_s, FixedPointTrigAndRasterSupport.field_a, AccountRequestState.field_b, LoopingGameSoundController.field_a, LobbyTabAndPlayerListState.field_e, this.field_k, this.field_o);
        return true;
    }

    private final boolean dispatchChatContextAction(int param0, int param1, byte param2) {
        int var5;
        var5 = Vertigo2.field_L ? 1 : 0;
        if (param2 < 102) {
          this.field_j = 28;
        }
        if (param1 == 8) {
          BoxBlurTextureFilter.selectPrivateChatRecipient((byte) 119, this.field_o, this.field_k);
          return true;
        }
        if (param1 == 18) {
          ValidationStatusIcon.openPrivateChatConversation(-57, this.field_k, this.field_o);
          return true;
        }
        if (param1 == 11) {
          SecondaryNodeDequeIterator.setChatChannelFilter(this.field_c, 0, param0, (byte) 53);
          return true;
        }
        if (12 == param1) {
          SecondaryNodeDequeIterator.setChatChannelFilter(this.field_c, 1, param0, (byte) 63);
          return true;
        }
        if (param1 == 13) {
          SecondaryNodeDequeIterator.setChatChannelFilter(this.field_c, 2, param0, (byte) 104);
          return true;
        }
        if (14 == param1) {
          LobbyInitializationAndMath.openPublicChatComposer((byte) 4);
          return true;
        }
        if (param1 == 20) {
          FaceNormal.resetChatToPublicChannel((byte) -10);
          return true;
        }
        if (param1 != 19) {
          return false;
        }
        GuestPlayConfirmationForm.prepareQuickChatReply(this.field_g, this.field_k, (byte) 114, this.field_c, this.field_o);
        return true;
    }

    private final String getTargetDisplayName(boolean param0) {
        String var2 = null;
        if (!param0) {
          return (String) null;
        }
        if (this.field_e != null) {
          var2 = this.field_e;
        } else {
          var2 = this.field_k;
        }
        return var2;
    }

    static int bitwiseAnd(int param0, int param1) {
        return param0 & param1;
    }

    final void drawContextMenu(boolean param0, int param1) {
        this.field_n.drawWidgetAtYOffset(param0, 0);
        if (param1 > -49) {
          int[] var4 = (int[]) null;
          this.addPlayerContactActions((int[]) null, 63, (byte) 0);
        }
    }

    final boolean dispatchSelectedMenuAction(int param0, boolean param1, int param2, int param3, int param4) {
        boolean discarded$0 = false;
        boolean discarded$1 = false;
        boolean discarded$2 = false;
        boolean discarded$3 = false;
        int var6 = this.field_n.updateAndPollMenuAction(false, param1);
        if (var6 == -2) {
          return false;
        }
        if (param4 == 2) {
          discarded$0 = this.dispatchPlayerRoomAction(var6, param0, (byte) 41);
          discarded$1 = this.dispatchPlayerContactAction(param2, var6, 0);
          discarded$2 = this.dispatchChatContextAction(param2, var6, (byte) 110);
          discarded$3 = this.handleReportPlayerAction(59, var6, param3);
          return true;
        }
        this.field_n = (ContextMenuWidget) null;
        boolean discarded$4 = this.dispatchPlayerRoomAction(var6, param0, (byte) 41);
        boolean discarded$5 = this.dispatchPlayerContactAction(param2, var6, 0);
        boolean discarded$6 = this.dispatchChatContextAction(param2, var6, (byte) 110);
        boolean discarded$7 = this.handleReportPlayerAction(59, var6, param3);
        return true;
    }

    final boolean shouldDismissContextMenu(int param0) {
        if (param0 != 2) {
          this.field_l = (UiPanel) null;
          if (this.field_n == null) {
            return false;
          }
          if (this.field_n.handleMenuDismissal((byte) 81)) {
            return true;
          }
          return false;
        }
        if (this.field_n == null) {
          return false;
        }
        if (this.field_n.handleMenuDismissal((byte) 81)) {
          return true;
        }
        return false;
    }

    private final boolean dispatchPlayerContactAction(int param0, int param1, int param2) {
        boolean discarded$7 = false;
        boolean discarded$6 = false;
        boolean discarded$4 = false;
        boolean discarded$5 = false;
        boolean discarded$2 = false;
        boolean discarded$3 = false;
        boolean discarded$0 = false;
        boolean discarded$1 = false;
        Object var4;
        String var5;
        String var9;
        String var13;
        String var14;
        var4 = null;
        if (param1 == 4) {
          var5 = NetworkArchiveRequest.addPlayerToFriendList(-96, param0, this.field_k);
          if (var5 == null) {
            if (param2 == 0) {
              return true;
            }
            discarded$7 = this.dispatchChatContextAction(-26, 104, (byte) -5);
            return true;
          }
          ByteStorage.postLocalChatMessage((byte) -52, var5, 2, (String) null, 0, this.field_k);
          if (param2 == 0) {
            return true;
          }
          discarded$6 = this.dispatchChatContextAction(-26, 104, (byte) -5);
          return true;
        }
        if (param1 == 5) {
          var9 = RasterBuffer.removePlayerFromFriendList((byte) -41, param0, this.field_k);
          if (var9 == null) {
            if (param2 == 0) {
              return true;
            }
            discarded$4 = this.dispatchChatContextAction(-26, 104, (byte) -5);
            return true;
          }
          ByteStorage.postLocalChatMessage((byte) -52, var9, 2, (String) null, 0, this.field_k);
          if (param2 == 0) {
            return true;
          }
          discarded$5 = this.dispatchChatContextAction(-26, 104, (byte) -5);
          return true;
        }
        if (param1 == 6) {
          var13 = ValidatedTextField.addPlayerToIgnoreList(this.field_k, param0, 100);
          if (var13 == null) {
            if (param2 == 0) {
              return true;
            }
            discarded$2 = this.dispatchChatContextAction(-26, 104, (byte) -5);
            return true;
          }
          ByteStorage.postLocalChatMessage((byte) -52, var13, 2, (String) null, 0, this.field_k);
          if (param2 == 0) {
            return true;
          }
          discarded$3 = this.dispatchChatContextAction(-26, 104, (byte) -5);
          return true;
        }
        if (param1 != 7) {
          return false;
        }
        var14 = GameTextAndContactActions.removePlayerFromIgnoreList(this.field_k, (byte) 67, this.field_e, param0);
        if (var14 == null) {
          if (param2 == 0) {
            return true;
          }
          discarded$0 = this.dispatchChatContextAction(-26, 104, (byte) -5);
          return true;
        }
        ByteStorage.postLocalChatMessage((byte) -52, var14, 2, (String) null, 0, this.field_k);
        if (param2 == 0) {
          return true;
        }
        discarded$1 = this.dispatchChatContextAction(-26, 104, (byte) -5);
        return true;
    }

    public static void clearStaticReferences(int param0) {
        field_m = null;
        field_a = null;
        field_f = null;
        field_h = null;
        if (param0 >= -68) {
          return;
        }
        field_d = null;
        field_b = null;
    }

    final void addPlayerRoomActions(int param0, boolean param1) {
        LobbyPlayerRow var4;
        String var5;
        int var6;
        LobbyPlayerRow var7;
        var6 = Vertigo2.field_L ? 1 : 0;
        if (this.field_k == null) {
          if (param0 == 0) {
            return;
          }
          this.field_j = -69;
          return;
        }
        if (RadialSelectorWidget.field_N == this.field_o) {
          if (param0 == 0) {
            return;
          }
          this.field_j = -69;
          return;
        }
        if (null == BezierTexturePrimitive.field_j) {
          if (param0 == 0) {
            return;
          }
          this.field_j = -69;
          return;
        }
        if (!LevelCamera.isLocalPlayerLobbyHost(false)) {
          if (param0 == 0) {
            return;
          }
          this.field_j = -69;
          return;
        }
        var7 = LevelTile.findLobbyPlayerById(this.field_o, -119);
        var4 = ClampTextureFilter.findLobbyPlayerRowById(this.field_o, (byte) 84);
        var5 = this.getTargetDisplayName(true);
        if (var4 != null) {
          if (!BezierTexturePrimitive.field_j.field_kc) {
            this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var5}, CampaignScoreSubmission.field_s, -126), 1, 0);
          } else {
            if (BezierTexturePrimitive.field_j.field_Yb >= 0) {
              this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var5}, CampaignScoreSubmission.field_s, -126), 1, 0);
            }
          }
        } else {
          if (var7 != null &&
            BezierTexturePrimitive.field_j.field_vc &&
            BezierTexturePrimitive.field_j.field_Qb < BezierTexturePrimitive.field_j.field_uc) {
            if (var7.field_Yb) {
              this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var5}, LobbyPreviewResources.field_a, param0 ^ -118), 1, 0);
            } else {
              if (!param1) {
                this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var5}, IncomingPlayerInputBatch.field_v, -118), 0, 0);
              } else {
                if (!var7.field_Ob) {
                  this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var5}, IncomingPlayerInputBatch.field_v, -118), 0, 0);
                } else {
                  this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var5}, ConstantColorTextureFilter.field_y, param0 ^ 9), 0, param0 + 0);
                  this.field_n.addTextMenuAction(Vertigo2.substituteIndexedPlaceholders(new String[]{var5}, MultiplayerRejectionOverlayState.field_a, -7), 1, 0);
                }
              }
            }
          }
        }
        if (param0 == 0) {
          return;
        }
        this.field_j = -69;
        return;
    }

    private final boolean dispatchPlayerRoomAction(int param0, int param1, byte param2) {
        int var5;
        var5 = Vertigo2.field_L ? 1 : 0;
        if (param2 < 19) {
          return true;
        }
        if (0 == param0) {
          TextureMaterialProperties.sendLobbyPlayerIdAction(this.field_o, param1, (byte) 103);
          return true;
        }
        if (1 == param0) {
          PacketBuffer.writeLongPayloadPacket(this.field_o, param1, (byte) -96);
          return true;
        }
        if (param0 == 2) {
          AccountNameAvailabilityValidator.sendJoinRoomRequest(param1, (byte) 60, this.field_j);
          return true;
        }
        if (param0 == 3) {
          TiledSpriteTextureFilter.sendLobbyRoomCommand(this.field_j, param1, 18964);
          return true;
        }
        if (param0 == 10) {
          LobbyPlayerRow.sendSpectateGameRequest(param1, (byte) -47, this.field_j);
          return true;
        }
        if (param0 == 15) {
          QueuedPlayerSlot.setExpandedLobbyRoomPlayers(param1, this.field_j, true);
          return true;
        }
        if (16 != param0) {
          return false;
        }
        QueuedPlayerSlot.setExpandedLobbyRoomPlayers(param1, 0, true);
        return true;
    }

    PlayerContextMenu(UiPanel param0, long param1, String param2, String param3, int param4, int param5, int[] param6) {
        try {
          this.field_n = new ContextMenuWidget(ViewportSizingController.field_c);
          this.field_l = param0;
          this.field_e = param3;
          this.field_o = param1;
          this.field_c = param5;
          this.field_j = param4;
          param0.field_V = true;
          this.field_g = param6;
          this.field_k = param2;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "b.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = new FullscreenNoticeType();
        field_i = -1;
        field_a = "Collect the dynamite. This is a bomb you can carry with you and detonate where you like! Press <img=6> or <img=13> to detonate it. To complete this level, use the dynamite to destroy the last blue block. The spinning save star is a checkpoint; if you die on a level after collecting a save star, you'll start the level again from the point at which you collected it. It's usually a good idea to leave save stars until you want to attempt something tricky.";
        field_f = "Please wait...";
        field_b = "The small blob is a 1-UP (an extra life), so it's well worth collecting! Platforms with skulls on them are traps - if you stand on one, you'll lose a life. Some blocks here are moving, so make sure to get your timing right.";
    }
}
