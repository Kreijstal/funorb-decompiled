/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyContextMenuController {
    private int field_a;
    private String field_f;
    LobbyContextMenu field_b;
    static String field_g;
    int field_d;
    private int[] field_e;
    private long field_j;
    String field_i;
    LobbyWidget field_k;
    static String field_h;
    static int field_c;

    private final boolean openPlayerReportIfRequested(int param0, int param1, int param2) {
        if (17 == param1) {
          GzipInflater.field_h = new ReportPlayerPanel(this.field_k.field_U, this.field_k.field_wb, this.field_k.field_M, this.field_k.field_pb, param0, ToggleCheckboxWidget.field_P, PendingProgressSubmission.field_s, SectorCacheStore.field_b, EditableTextField.field_P, QuickChatCategoryCache.field_g, MarkerSliderRenderer.field_k, this.field_i, this.field_j);
          return true;
        }
        if (param2 == 13563) {
          return false;
        }
        field_g = (String) null;
        return false;
    }

    final static void openQuitPage(java.applet.Applet param0, boolean param1) {
        try {
          java.net.URL var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (!param1) {
              field_c = -94;
            }
            try {
              var2 = new java.net.URL(param0.getCodeBase(), "quit.ws");
              param0.getAppletContext().showDocument(ArchiveLoadingProgress.applyAppletContextToNavigationUrl(var2, param0, (byte) -87), "_top");
              return;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("dh.R(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -75) {
          return;
        }
        field_h = null;
        field_g = null;
    }

    final void addPlayerTableActions(int param0, boolean param1) {
        LobbyPlayerRow var4;
        String var5;
        int var6;
        LobbyPlayerRow var7;
        LobbyPlayerRow var8;
        LobbyPlayerRow var9;
        LobbyPlayerRow var4Lifetime1;
        var6 = Chess.field_G;
        if (param0 != 0) {
          this.field_j = 17L;
          if (null == this.field_i) {
            return;
          }
          if (this.field_j == NetworkGameClient.field_t) {
            return;
          }
          if (LobbyScrollbar.field_Rb == null) {
            return;
          }
          if (LobbyWidget.isLocalLobbyTableHost(-52)) {
            var9 = LoginCredentialType.findLobbyPlayerById((byte) -86, this.field_j);
            var4 = MusicPatchPcmStream.findTablePlayerById(134217727, this.field_j);
            var5 = this.getTargetDisplayName(28);
            if (var4 != null) {
              if (LobbyScrollbar.field_Rb.field_Vb &&
                LobbyScrollbar.field_Rb.field_pc < 0) {
                return;
              }
              this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbyContactSupport.field_b, new String[]{var5}, (byte) -124), 1);
              return;
            }
            if (var9 != null &&
              LobbyScrollbar.field_Rb.field_ac) {
              if (LobbyScrollbar.field_Rb.field_Xb >= LobbyScrollbar.field_Rb.field_hc) {
                return;
              }
              if (var9.field_ac) {
                this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(AccountAndArchiveBootstrapSupport.field_a, new String[]{var5}, (byte) -92), 1);
              } else {
                if (!param1) {
                  this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbyMenuAndLeaderboardState.field_b, new String[]{var5}, (byte) -102), 0);
                } else {
                  if (!var9.field_Qb) {
                    this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbyMenuAndLeaderboardState.field_b, new String[]{var5}, (byte) -102), 0);
                  } else {
                    this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(TextLayout.field_c, new String[]{var5}, (byte) -127), 0);
                    this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(QuickChatHelpOverlay.field_Fb, new String[]{var5}, (byte) -81), 1);
                  }
                }
              }
              return;
            }
          }
          return;
        }
        if (null == this.field_i) {
          return;
        }
        if (this.field_j == NetworkGameClient.field_t) {
          return;
        }
        if (LobbyScrollbar.field_Rb == null) {
          return;
        }
        if (!LobbyWidget.isLocalLobbyTableHost(-52)) {
          return;
        }
        var8 = LoginCredentialType.findLobbyPlayerById((byte) -86, this.field_j);
        var7 = var8;
        var4Lifetime1 = MusicPatchPcmStream.findTablePlayerById(134217727, this.field_j);
        var5 = this.getTargetDisplayName(28);
        if (var4Lifetime1 != null) {
          if (LobbyScrollbar.field_Rb.field_Vb &&
            LobbyScrollbar.field_Rb.field_pc < 0) {
            return;
          }
          this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbyContactSupport.field_b, new String[]{var5}, (byte) -124), 1);
          return;
        }
        if (var8 == null) {
          return;
        }
        if (!LobbyScrollbar.field_Rb.field_ac) {
          return;
        }
        if (LobbyScrollbar.field_Rb.field_Xb >= LobbyScrollbar.field_Rb.field_hc) {
          return;
        }
        if (var8.field_ac) {
          this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(AccountAndArchiveBootstrapSupport.field_a, new String[]{var5}, (byte) -92), 1);
        } else {
          if (!param1) {
            this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbyMenuAndLeaderboardState.field_b, new String[]{var5}, (byte) -102), 0);
          } else {
            if (!var8.field_Qb) {
              this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbyMenuAndLeaderboardState.field_b, new String[]{var5}, (byte) -102), 0);
            } else {
              this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(TextLayout.field_c, new String[]{var5}, (byte) -127), 0);
              this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(QuickChatHelpOverlay.field_Fb, new String[]{var5}, (byte) -81), 1);
            }
          }
        }
    }

    final static void setUnknownQuickChatPhrase(int param0, QuickChatCategoryDefinition param1) {
        try {
          int var2_int = 22 / ((35 - param0) / 41);
          param1.field_s = new char[]{(char)63};
          param1.field_t = new int[]{-1};
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "dh.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final boolean handleChatContextAction(int param0, int param1, int param2) {
        int var5;
        var5 = Chess.field_G;
        if (param1 <= 63) {
          return false;
        }
        if (param0 == 8) {
          HorizontalSpriteSlider.beginPrivateChatWithPlayer(this.field_i, (byte) -118, this.field_j);
          return true;
        }
        if (param0 == 18) {
          ArchiveIndex.openPrivateQuickChat(this.field_i, this.field_j, 112);
          return true;
        }
        if (param0 == 11) {
          ChessMoveRecord.setContactVisibilityPreference(this.field_a, (byte) -99, 0, param2);
          return true;
        }
        if (param0 == 12) {
          ChessMoveRecord.setContactVisibilityPreference(this.field_a, (byte) -99, 1, param2);
          return true;
        }
        if (13 == param0) {
          ChessMoveRecord.setContactVisibilityPreference(this.field_a, (byte) -99, 2, param2);
          return true;
        }
        if (param0 == 14) {
          BirthDateChatEnableForm.enableLobbyChatInput(-66);
          return true;
        }
        if (param0 == 20) {
          AccountAndArchiveBootstrapSupport.openDefaultQuickChatChannel(false);
          return true;
        }
        if (param0 != 19) {
          return false;
        }
        ReflectionCheckRequest.openQuickChatPhraseMenu(this.field_e, this.field_j, this.field_a, this.field_i, (byte) 113);
        return true;
    }

    final void addChatVisibilityMenuItems(int param0, LobbyChatMessage param1) {
        if (param1.field_d) {
          return;
        }
        try {
          this.field_a = param1.field_k;
          if (0 == param1.field_k) {
            if (ChatTextAndNavigationSupport.field_d == 0) {
              this.field_b.addContextMenuItem((byte) -12, MusicPatchEnvelope.field_m, 12);
            }
            this.field_b.addContextMenuItem((byte) -12, ArchiveProvider.field_e, 13);
          }
          int var3_int = -49 % ((param0 - 3) / 36);
          if (param1.field_k == 1) {
            if (GuestPlayConfirmationForm.field_Q == 0) {
              this.field_b.addContextMenuItem((byte) -12, BitPacketBuffer.field_v, 12);
            }
            this.field_b.addContextMenuItem((byte) -12, ChessMatchSession.field_i, 13);
          }
          if (param1.field_k == 2) {
            if (WeightedLruCache.field_d == 0) {
              this.field_b.addContextMenuItem((byte) -12, LoginPanel.field_X, 12);
            }
            this.field_b.addContextMenuItem((byte) -12, FullscreenAndMenuSupport.field_e, 13);
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "dh.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void consumeLobbyRequestAcknowledgment(byte param0) {
        PendingLobbyRequest var1 = (PendingLobbyRequest) (ModalDialog.field_R.beginBackward(-18110));
        if (var1 == null) {
          ImageProducerRasterBuffer.closeLobbySocket(65280);
          return;
        }
        BitPacketBuffer var2 = GameConnectionStage.field_h;
        var2.readInt((byte) -96);
        var2.readInt((byte) -92);
        var2.readInt((byte) -99);
        if (param0 == 49) {
          var2.readInt((byte) -109);
          var1.unlink(-2193);
          return;
        }
        field_c = -36;
        var2.readInt((byte) -109);
        var1.unlink(-2193);
    }

    final void drawContextMenuOverlay(int param0, boolean param1) {
        this.field_b.drawWidgetFromRoot(false, param1);
        if (param0 > -58) {
          this.field_f = (String) null;
        }
    }

    final void addContactAndChatActions(int param0, int[] param1, int param2) {
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var4 = null;
        RuntimeException var4_ref = null;
        ContactListRow var5 = null;
        int var6 = 0;
        PacketBuffer var7 = null;
        String var8 = null;
        try {
          if (this.field_i != null && (~this.field_j != ~NetworkGameClient.field_t ||
            param2 == 2) && LobbyChatMessage.field_g == 2) {
            var8 = this.getTargetDisplayName(param0 + 106);
            var4 = var8;
            var5 = ProxySocketConnector.findFriendByName(param0 - 18, this.field_i);
            var6 = AccountAndContactSupport.isIgnoredPlayerName(this.field_i, -19554) ? 1 : 0;
            if (var5 == null &&
              var6 == 0) {
              this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(AccountReplyFraming.field_a, new String[]{var8}, (byte) -71), 4);
              this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbyInterfaceSupport.field_c, new String[]{var8}, (byte) -62), 6);
              if (param1 != null &&
                param2 != 2 &&
                !LobbyChatMenuState.field_b) {
                this.field_e = param1;
                this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbyWidget.field_x, new String[]{var8}, (byte) -93), 19);
              }
            }
            if (var5 != null) {
              if (!LobbyContactSupport.isActivePrivateChatRecipient(false, this.field_i) &&
                !LobbyChatMenuState.field_b) {
                if (!NanoFrameTimer.field_o) {
                  this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(AudioVolumeAndLobbyText.field_c, new String[]{var8}, (byte) -57), 8);
                }
                this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(CheckboxWidgetRenderer.field_b, new String[]{var8}, (byte) -89), 18);
                if (param1 != null) {
                  this.field_e = param1;
                  this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbyWidget.field_x, new String[]{var8}, (byte) -62), 19);
                }
              }
              this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(ChessMatchSession.field_h, new String[]{var8}, (byte) -100), 5);
            }
            if (var6 != 0) {
              this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(ConnectionStageAndAccountUiSupport.field_b, new String[]{var8}, (byte) -119), 7);
            }
          }
          if (param0 == 17) {
            return;
          }
          var7 = (PacketBuffer) null;
          LobbyContextMenuController.writeLobbyConnectionHandshake(29, -33, -123, 35, (PacketBuffer) null);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_31_0 = var4_ref;
          stackIn_31_1 = new StringBuilder().append("dh.U(").append(param0).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param2).append(')').toString());
        }
    }

    final boolean dispatchSelectedContextAction(int param0, boolean param1, int param2, int param3, int param4) {
        boolean discarded$3 = false;
        boolean discarded$4 = false;
        boolean discarded$5 = false;
        int var6 = this.field_b.pollContextMenuAction(param1, -19);
        if (var6 == -2) {
          return false;
        }
        boolean discarded$2 = this.handleLobbyTableAction(5069, var6, param0);
        if (param4 == -11) {
          discarded$3 = this.handleContactListAction(false, var6, param2);
          discarded$4 = this.handleChatContextAction(var6, param4 + 120, param2);
          discarded$5 = this.openPlayerReportIfRequested(param3, var6, 13563);
          return true;
        }
        QuickChatCategoryDefinition var7 = (QuickChatCategoryDefinition) null;
        LobbyContextMenuController.setUnknownQuickChatPhrase(113, (QuickChatCategoryDefinition) null);
        boolean discarded$6 = this.handleContactListAction(false, var6, param2);
        boolean discarded$7 = this.handleChatContextAction(var6, param4 + 120, param2);
        boolean discarded$8 = this.openPlayerReportIfRequested(param3, var6, 13563);
        return true;
    }

    final void addInvitationAndTableActions(byte param0) {
        LobbyTableRow var5 = null;
        String var3 = null;
        int var4 = Chess.field_G;
        if (param0 >= -67) {
          return;
        }
        if (null == LobbyScrollbar.field_Rb) {
          var5 = PendingAccountFlagQuery.findLobbyTableById(-118, this.field_d);
          if (var5 == null) {
            return;
          }
          var3 = var5.field_Gb;
          if (var5.field_dc) {
            this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(MarkerSliderRenderer.field_p, new String[]{var3}, (byte) -76), 2);
            this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(NanoFrameTimer.field_p, new String[]{var3}, (byte) -101), 3);
            return;
          }
          if (!var5.field_Pb) {
            if (var5.field_Tb) {
              if (!var5.field_Tb) {
                return;
              }
              this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbySessionSupport.field_g, new String[]{var3}, (byte) -96), 3);
              return;
            }
            if (!var5.field_ac) {
              if (!var5.field_Tb) {
                return;
              }
              this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbySessionSupport.field_g, new String[]{var3}, (byte) -96), 3);
              return;
            }
            if (!var5.field_Vb) {
              this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(ToggleCheckboxWidget.field_O, new String[]{var3}, (byte) -68), 2);
              if (!var5.field_Tb) {
                return;
              }
              this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbySessionSupport.field_g, new String[]{var3}, (byte) -96), 3);
              return;
            }
            if (var5.field_Pb) {
              this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(ToggleCheckboxWidget.field_O, new String[]{var3}, (byte) -68), 2);
              if (!var5.field_Tb) {
                return;
              }
              this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbySessionSupport.field_g, new String[]{var3}, (byte) -96), 3);
              return;
            }
            if (!var5.field_Tb) {
              return;
            }
            this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbySessionSupport.field_g, new String[]{var3}, (byte) -96), 3);
            return;
          }
          this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(ArchiveIndex.field_d, new String[]{var3}, (byte) -46), 2);
          if (!var5.field_Tb) {
            return;
          }
          this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbySessionSupport.field_g, new String[]{var3}, (byte) -96), 3);
          return;
        }
    }

    final static void clearMeshFaceDepthBuckets(byte param0) {
        int[] var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Chess.field_G;
        try {
          var5 = BufferedRandomAccessFile.field_n;
          var1 = var5;
          var2 = 0;
          var3 = var5.length;
          while (var3 > var2) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          if (param0 > 61) {
            return;
          }
          LobbyContextMenuController.clearStaticReferences((byte) 5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1_ref), "dh.N(" + param0 + ')');
        }
    }

    final static void writeLobbyConnectionHandshake(int param0, int param1, int param2, int param3, PacketBuffer param4) {
        param4.writeByte(12, (byte) -81);
        param4.writeShort(17, 91);
        param4.writeShort(param0, param1 + 78);
        param4.writeShort(param2, param1 ^ 118);
        if (param1 != 11) {
          return;
        }
        try {
          param4.writeByte(param3, (byte) 109);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "dh.S(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final void addReportPlayerAction(int param0) {
        String var4 = null;
        String var2 = null;
        String var2Lifetime1;
        if (param0 < -6) {
          if (this.field_i != null &&
            this.field_j != NetworkGameClient.field_t) {
            var4 = this.getTargetDisplayName(72);
            var2 = var4;
            this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbyActionAndArchiveSupport.field_c, new String[]{var4}, (byte) -127), 17);
          }
          return;
        }
        QuickChatCategoryDefinition var3 = (QuickChatCategoryDefinition) null;
        LobbyContextMenuController.setUnknownQuickChatPhrase(57, (QuickChatCategoryDefinition) null);
        if (this.field_i != null &&
          this.field_j != NetworkGameClient.field_t) {
          var4 = this.getTargetDisplayName(72);
          var2Lifetime1 = var4;
          this.field_b.addContextMenuItem((byte) -12, MatchingFieldValidator.substituteIndexedPlaceholders(LobbyActionAndArchiveSupport.field_c, new String[]{var4}, (byte) -127), 17);
        }
    }

    private final static void selectLobbyTableForDetails(int param0, int param1, int param2) {
        LobbyTableRow var6 = null;
        LobbyTableRow var7 = null;
        BitPacketBuffer var4 = null;
        BitPacketBuffer var4Lifetime1;
        if (param2 != SecondaryNodeDeque.field_g) {
          var6 = (LobbyTableRow) (ClientContextException.field_f.get((long)SecondaryNodeDeque.field_g, 3000));
          var7 = var6;
          SecondaryNodeDeque.field_g = param2;
          if (var7 != null) {
            var7.field_ec = null;
          } else {
            var4 = EditableTextField.field_U;
            var4.writeCipheredByte(param1, -94);
            var4.writeByte(3, (byte) 82);
            var4.writeByte(11, (byte) 76);
            var4.writeShort(param2, 117);
            if (param0 <= 107) {
              field_g = (String) null;
              return;
            }
            return;
          }
          var4Lifetime1 = EditableTextField.field_U;
          var4Lifetime1.writeCipheredByte(param1, -94);
          var4Lifetime1.writeByte(3, (byte) 82);
          var4Lifetime1.writeByte(11, (byte) 76);
          var4Lifetime1.writeShort(param2, 117);
          if (param0 <= 107) {
            field_g = (String) null;
            return;
          }
          return;
        }
        if (param0 > 107) {
          return;
        }
        field_g = (String) null;
    }

    private final boolean handleLobbyTableAction(int param0, int param1, int param2) {
        int var5 = Chess.field_G;
        if (param0 != 5069) {
          return false;
        }
        if (param1 == 0) {
          LobbyActionPackets.writeInviteOrAcceptPlayer(this.field_j, 16581, param2);
        } else {
          if (param1 == 1) {
            HighscoreQuery.writeRemovePlayerTableAction(param2, -125, this.field_j);
            return true;
          }
          if (param1 == 2) {
            TextLineMetrics.writeAcceptTableInvitation(param2, 3, this.field_d);
            return true;
          }
          if (param1 == 3) {
            ConfirmedEmailAvailabilityValidator.writeCancelTableAction(param2, this.field_d, param0 ^ 32284);
            return true;
          }
          if (10 == param1) {
            AccountAndClientServiceSupport.writeSpectateTableRequest(param2, (byte) 127, this.field_d);
            return true;
          }
          if (param1 == 15) {
            LobbyContextMenuController.selectLobbyTableForDetails(114, param2, this.field_d);
            return true;
          }
          if (16 == param1) {
            LobbyContextMenuController.selectLobbyTableForDetails(113, param2, 0);
            return true;
          }
          return false;
        }
        return true;
    }

    final boolean shouldDismissContextMenu(int param0) {
        if (param0 != 4) {
          return true;
        }
        if (this.field_b == null) {
          return false;
        }
        if (this.field_b.checkContextMenuDismissal(3)) {
          return true;
        }
        return false;
    }

    private final boolean handleContactListAction(boolean param0, int param1, int param2) {
        Object var4;
        String var5;
        String var6;
        String var7;
        String var8;
        String var9;
        String var5Lifetime1;
        String var5Lifetime2;
        String var5Lifetime3;
        if (param0) {
          return true;
        }
        var4 = null;
        if (param1 == 4) {
          var6 = ArchiveLoadingTask.requestAddFriend(param2, 107, this.field_i);
          if (var6 == null) {
            return true;
          }
          var5 = (String) null;
          BufferedRandomAccessFile.addLocalChatMessage(this.field_i, (String) null, 2, 0, var6, false);
          return true;
        }
        if (5 == param1) {
          var9 = ArchiveRequest.removeFriendByName(param2, 21250, this.field_i);
          if (var9 != null) {
            var5Lifetime1 = (String) null;
            BufferedRandomAccessFile.addLocalChatMessage(this.field_i, (String) null, 2, 0, var9, false);
          }
          return true;
        }
        if (param1 == 6) {
          var7 = FullscreenFocusCanvas.requestAddIgnore(param2, this.field_i, (byte) 64);
          if (var7 != null) {
            var5Lifetime2 = (String) null;
            BufferedRandomAccessFile.addLocalChatMessage(this.field_i, (String) null, 2, 0, var7, false);
          }
          return true;
        }
        if (param1 != 7) {
          return false;
        }
        var8 = MenuSelectionInput.removeIgnoredPlayer(this.field_f, param2, this.field_i, -1);
        if (var8 != null) {
          var5Lifetime3 = (String) null;
          BufferedRandomAccessFile.addLocalChatMessage(this.field_i, (String) null, 2, 0, var8, false);
        }
        return true;
    }

    private final String getTargetDisplayName(int param0) {
        String var2 = null;
        String var2Lifetime1;
        if (param0 > 17) {
          if (this.field_f == null) {
            var2 = this.field_i;
          } else {
            var2 = this.field_f;
          }
          return var2;
        }
        this.field_d = -57;
        if (this.field_f == null) {
          var2Lifetime1 = this.field_i;
        } else {
          var2Lifetime1 = this.field_f;
        }
        return var2Lifetime1;
    }

    final static void enterAccountProgressStage(int param0) {
        if (StripedProgressWidget.field_Q == 10) {
          AccountAndArchiveBootstrapSupport.openAccountProgressDialog((byte) -59);
          StripedProgressWidget.field_Q = 11;
        } else {
          if (!ConnectionStageAndAccountUiSupport.useDefaultAccountProgressFlow((byte) 87)) {
            AccountAndArchiveBootstrapSupport.openAccountProgressDialog((byte) -59);
            StripedProgressWidget.field_Q = 11;
          }
        }
        if (param0 != 12) {
          return;
        }
        ViewportSizingController.field_n = true;
    }

    LobbyContextMenuController(LobbyWidget param0, long param1, String param2, String param3, int param4, int param5, int[] param6) {
        try {
          this.field_b = new LobbyContextMenu(LobbyMenuAndPiecePreviewResources.field_a);
          this.field_j = param1;
          this.field_a = param5;
          param0.field_gb = true;
          this.field_e = param6;
          this.field_k = param0;
          this.field_f = param3;
          this.field_i = param2;
          this.field_d = param4;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "dh.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_h = "Discard";
        field_g = "<%0> is already on your ignore list.";
    }
}
