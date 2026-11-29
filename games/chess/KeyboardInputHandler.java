/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardInputHandler implements java.awt.event.KeyListener, java.awt.event.FocusListener {
    static String field_a;
    static String field_b;
    static String field_c;

    public final void keyTyped(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        int var3 = 0;
        try {
          if (ChatVisibilityAndAccountResultState.field_d != null) {
            var2_int = param0.getKeyChar();
            if (0 != var2_int &&
              var2_int != 65535 &&
              DisplayNameSelectionPanel.isSupportedCp1252KeyCharacter((char) var2_int, 0)) {
              var3 = 127 & ChatContextAndLeaderboardSupport.field_e + 1;
              if (EncodedNameLoginCredentials.field_h != var3) {
                StartupProgressSupport.field_a[ChatContextAndLeaderboardSupport.field_e] = -1;
                ArchiveSourceManager.field_a[ChatContextAndLeaderboardSupport.field_e] = (char)var2_int;
                ChatContextAndLeaderboardSupport.field_e = var3;
              }
            }
          }
          param0.consume();
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "vc.keyTyped(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void keyReleased(java.awt.event.KeyEvent param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != ChatVisibilityAndAccountResultState.field_d) {
            ImageProducerRasterBuffer.field_o = 0;
            var2_int = param0.getKeyCode();
            if (0 <= var2_int &&
              IntrusiveNode.field_a.length > var2_int) {
              var2_int = -129 & IntrusiveNode.field_a[var2_int];
            } else {
              var2_int = -1;
            }
            if (0 <= AccountAndLobbyOverlaySupport.field_e &&
              0 <= var2_int) {
              IntrusiveNodeHashTable.field_h[AccountAndLobbyOverlaySupport.field_e] = ~var2_int;
              AccountAndLobbyOverlaySupport.field_e = 1 + AccountAndLobbyOverlaySupport.field_e & 127;
              if (LobbyAssetsAndRequests.field_i == AccountAndLobbyOverlaySupport.field_e) {
                AccountAndLobbyOverlaySupport.field_e = -1;
              }
            }
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_14_0 = runtimeException;
          stackIn_14_1 = new StringBuilder().append("vc.keyReleased(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final synchronized void keyPressed(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3Lifetime1;
        try {
          if (null != ChatVisibilityAndAccountResultState.field_d) {
            ImageProducerRasterBuffer.field_o = 0;
            var2_int = param0.getKeyCode();
            if (var2_int >= 0 &&
              var2_int < IntrusiveNode.field_a.length) {
              var2_int = IntrusiveNode.field_a[var2_int];
              if ((var2_int & 128) != 0) {
                var2_int = -1;
              }
            } else {
              var2_int = -1;
            }
            if (AccountAndLobbyOverlaySupport.field_e >= 0 &&
              var2_int >= 0) {
              IntrusiveNodeHashTable.field_h[AccountAndLobbyOverlaySupport.field_e] = var2_int;
              AccountAndLobbyOverlaySupport.field_e = AccountAndLobbyOverlaySupport.field_e + 1 & 127;
              if (LobbyAssetsAndRequests.field_i == AccountAndLobbyOverlaySupport.field_e) {
                AccountAndLobbyOverlaySupport.field_e = -1;
              }
            }
            if (var2_int >= 0) {
              var3 = 127 & 1 + ChatContextAndLeaderboardSupport.field_e;
              if (var3 != EncodedNameLoginCredentials.field_h) {
                StartupProgressSupport.field_a[ChatContextAndLeaderboardSupport.field_e] = var2_int;
                ArchiveSourceManager.field_a[ChatContextAndLeaderboardSupport.field_e] = (char)0;
                ChatContextAndLeaderboardSupport.field_e = var3;
              }
            }
            var3Lifetime1 = param0.getModifiers();
            if ((10 & var3Lifetime1) == 0 &&
              var2_int != 85 &&
              var2_int != 10) {
              return;
            }
            param0.consume();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_25_0 = var2;
          stackIn_25_1 = new StringBuilder().append("vc.keyPressed(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        try {
          if (null != ChatVisibilityAndAccountResultState.field_d) {
            AccountAndLobbyOverlaySupport.field_e = -1;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "vc.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static PendingAccountFlagQuery requestAccountFlags(int param0, int param1) {
        int var2 = -56 % ((param0 + 30) / 39);
        PendingAccountFlagQuery var3 = new PendingAccountFlagQuery();
        ArrayWidgetContainer.field_D.addFirst((IntrusiveNode) (var3), (byte) 109);
        StrongCacheEntry.writeAccountFlagQuery(4, param1);
        return var3;
    }

    public static void clearKeyboardInputSupportReferences(int param0) {
        field_b = null;
        if (param0 != 0) {
          QuickChatCategoryDefinition var2 = (QuickChatCategoryDefinition) null;
          KeyboardInputHandler.buildQuickChatCategoryMenu((byte) 113, (LobbyWidget) null, (LobbyWidget) null, (LobbyWidget) null, (QuickChatCategoryDefinition) null);
        }
        field_c = null;
        field_a = null;
    }

    final static void updateLobbyIgnoreRoster(byte param0, boolean param1, int param2) {
        ScrollableLobbyPanel stackIn_5_0 = null;
        boolean stackIn_6_1 = false;
        LobbyWidget stackIn_22_0 = null;
        String stackIn_23_1 = null;
        int stackIn_26_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        IntrusiveDeque var4 = null;
        Object var5 = null;
        ContactListRow var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        String var13_ref_String = null;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        LobbyContextMenuController var16 = null;
        LobbyContextMenuController var17 = null;
        var15 = Chess.field_G;
        try {
          if (param0 != 68) {
            field_c = (String) null;
          }
          stackIn_5_0 = ClientErrorAndIgnoreListSupport.field_d.field_Kb;
          stackIn_6_1 = (ClientErrorAndIgnoreListSupport.field_d.field_Kb == ClientClockAndDisplaySupport.field_d);
          var3_int = ((ScrollableLobbyPanel) (Object) stackIn_5_0).updateScrollablePanel(stackIn_6_1, param1, 2, param2 * (6 + 3 * SoundCache.field_g), 2 + SoundCache.field_g, param0 ^ 68) ? 1 : 0;
          var4 = ClientErrorAndIgnoreListSupport.field_d.field_Fb.field_I;
          if (2 != LobbyChatMessage.field_g &&
            LobbyChatMessage.field_g != 1) {
            ClientErrorAndIgnoreListSupport.field_d.field_Kb.field_Jb.field_db = LobbyRosterAndInterfaceSupport.field_c;
            ClientErrorAndIgnoreListSupport.field_d.field_tb = false;
            ModalDialogHost.collapseChildWidgetHeights(ClientErrorAndIgnoreListSupport.field_d.field_Fb, -120);
            return;
          }
          ClientErrorAndIgnoreListSupport.field_d.field_Kb.field_Jb.field_db = null;
          ClientErrorAndIgnoreListSupport.field_d.field_tb = true;
          var5 = null;
          var6 = (ContactListRow) (var4.beginBackward(-18110));
          while (var6 != null) {
            var7 = 0;
            if (var6.field_I == null) {
              var6.field_Mb = new LobbyWidget(0L, QuickChatParameterType.field_f);
              var6.addChildWidget((byte) 127, var6.field_Mb);
              var6.field_Eb = new LobbyWidget(0L, QuickChatParameterType.field_f);
              var6.addChildWidget((byte) 126, var6.field_Eb);
              var7 = 1;
              var6.hideDescendantAppearances(0);
            }
            var6.field_M = ClientErrorAndIgnoreListSupport.field_d.field_Fb.field_M;
            var6.field_Mb.setWidgetBounds(0, var6.field_M, -2147483648, SoundCache.field_g, 0);
            var8 = 0;
            if (null != var6.field_Ob &&
              !var6.field_Ob.equals("")) {
              var6.field_Eb.field_jb = NamedSpriteAndAccountUiSupport.field_g;
              var6.field_Eb.field_O = 16737894;
              var8 = 1;
              var6.field_Eb.setWidgetBounds(0, 3 + NamedSpriteAndAccountUiSupport.field_g.field_v, -2147483648, SoundCache.field_g, 0);
            }
            var9 = 0;
            var10 = var6.field_M;
            if (var8 != 0) {
              var9 = 3 + NamedSpriteAndAccountUiSupport.field_g.field_v;
              var10 = var10 - var9;
            }
            stackIn_22_0 = var6.field_Mb;
            if (var10 <= 0) {
              stackIn_23_1 = var6.field_Fb;
            } else {
              stackIn_23_1 = BitmapFont.truncateWithEllipsis(var6.field_Mb.field_xb, var6.field_Fb, var10);
            }
            stackIn_22_0.field_db = stackIn_23_1;
            stackIn_26_0 = (var6.field_Mb.field_db.equals(var6.field_Fb)) ? 0 : 1;
            var11 = stackIn_26_0;
            var6.field_Mb.setWidgetBounds(var9, var10, -2147483648, SoundCache.field_g, 0);
            if (var3_int == 0) {
              var6.field_N = -var6.field_pb + SoundCache.field_g;
            }
            if (var7 != 0) {
              ClientErrorAndIgnoreListSupport.field_d.field_Fb.positionWidgetBelow(true, (LobbyWidget) (var5), 2, var6);
            }
            if (null != var6.field_Eb &&
              var6.field_Eb.field_F) {
              ReportPlayerPanel.field_Mb = var6.field_Ob;
            } else {
              if (var6.field_Mb.field_F &&
                var11 != 0) {
                ReportPlayerPanel.field_Mb = var6.field_Fb;
              }
            }
            var5 = var6;
            if (var6.field_L != 0) {
              DirectByteStorage.createPlayerActionContextWithIntGuard(0L, var6.field_Fb, -97, ClientErrorAndIgnoreListSupport.field_d.field_Kb, -1, var6, (int[]) null, -1, var6.field_Kb);
              var16 = LobbyMenuAndLeaderboardState.field_d;
              var13_ref_String = field_b;
              var16.field_b.addContextMenuItem((byte) -12, var13_ref_String, 7);
              var17 = LobbyMenuAndLeaderboardState.field_d;
              var13 = TextHotspotBounds.field_m;
              var14 = StartupProgressSupport.field_f;
              var17.field_b.layoutContextMenu(true, var13, 0, var14, 0);
            }
            var6 = (ContactListRow) (var4.nextBackward((byte) -106));
          }
          if (ClientErrorAndIgnoreListSupport.field_d.field_Hb.field_L != 0) {
            ContactRosterAndTextSupport.field_a = new ContactNamePrompt(ClientErrorAndIgnoreListSupport.field_d.field_Hb.field_U, ClientErrorAndIgnoreListSupport.field_d.field_Hb.field_wb, ClientErrorAndIgnoreListSupport.field_d.field_Hb.field_M, ClientErrorAndIgnoreListSupport.field_d.field_Hb.field_pb, ToggleCheckboxWidget.field_N, WhirlpoolAndBrowserSupport.field_V, EditableTextField.field_P, EditableTextField.field_P);
            MatchPointerControl.field_b = 2;
          }
          if (ClientErrorAndIgnoreListSupport.field_d.field_Mb.field_L == 0) {
            return;
          }
          ContactRosterAndTextSupport.field_a = new ContactNamePrompt(ClientErrorAndIgnoreListSupport.field_d.field_Mb.field_U, ClientErrorAndIgnoreListSupport.field_d.field_Mb.field_wb, ClientErrorAndIgnoreListSupport.field_d.field_Mb.field_M, ClientErrorAndIgnoreListSupport.field_d.field_Mb.field_pb, LobbyAssetsAndRequests.field_b, WhirlpoolAndBrowserSupport.field_V, EditableTextField.field_P, EditableTextField.field_P);
          MatchPointerControl.field_b = 3;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var3), "vc.D(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static QuickChatMenu buildQuickChatCategoryMenu(byte param0, LobbyWidget param1, LobbyWidget param2, LobbyWidget param3, QuickChatCategoryDefinition param4) {
        int var14 = 0;
        int stackIn_7_0 = 0;
        int stackIn_10_0 = 0;
        QuickChatMenu stackIn_26_0 = null;
        QuickChatMenu stackIn_28_0 = null;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        StringBuilder stackIn_37_1 = null;
        String stackIn_38_2 = null;
        StringBuilder stackIn_40_1 = null;
        String stackIn_41_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        String[] var8 = null;
        char[] var9 = null;
        int[] var10 = null;
        QuickChatMenu[] var11 = null;
        int var12 = 0;
        QuickChatCategoryDefinition var13_ref_j = null;
        int var13 = 0;
        int var15 = 0;
        QuickChatPhraseDefinition var16 = null;
        int var17 = 0;
        int[] var18 = null;
        char[] var19 = null;
        int[] var20 = null;
        char[] var21 = null;
        int var12Lifetime1;
        var17 = Chess.field_G;
        try {
          if (param4 == null) {
            return null;
          }
          if (param4.field_q == null) {
            stackIn_7_0 = 0;
          } else {
            stackIn_7_0 = param4.field_q.length;
          }
          var5_int = stackIn_7_0;
          if (null != param4.field_t) {
            stackIn_10_0 = param4.field_t.length;
          } else {
            stackIn_10_0 = 0;
          }
          var6 = stackIn_10_0;
          var7 = var5_int + var6;
          var8 = new String[var7];
          var21 = new char[var7];
          var19 = var21;
          var9 = var19;
          var20 = new int[var7];
          var18 = var20;
          var10 = var18;
          var11 = new QuickChatMenu[var7];
          if (null != param4.field_q) {
            for (var12 = 0; var12 < param4.field_q.length; var12++) {
              var13_ref_j = ChessMatchStatsSubmission.field_u.getQuickChatCategoryDefinition(param4.field_q[var12], 0);
              var8[var12] = var13_ref_j.field_x;
              var9[var12] = param4.field_r[var12];
              var11[var12] = KeyboardInputHandler.buildQuickChatCategoryMenu((byte) 88, param1, param2, param3, var13_ref_j);
            }
          }
          if (null != param4.field_t) {
            var12Lifetime1 = var5_int;
            var13 = 49;
            for (var14 = 0; param4.field_t.length > var14; var14++) {
              var15 = param4.field_t[var14];
              if (-1 != var15) {
                var16 = ProxyAuthenticationRequiredException.field_b.getQuickChatPhraseDefinition((byte) 79, var15);
                var8[var12Lifetime1 + var14] = var16.getPhrasePreviewText((byte) -119);
                var9[var12Lifetime1 + var14] = param4.field_s[var14];
                if (var9[var12Lifetime1 + var14] <= 0) {
                  var13 = (char)(var13 + 1);
                  var9[var12Lifetime1 + var14] = (char)var13;
                }
                var10[var12Lifetime1 + var14] = param4.field_t[var14];
              } else {
                var8[var14 + var12Lifetime1] = SocketArchiveNetworkClient.field_y;
                var9[var12Lifetime1 + var14] = param4.field_s[var14];
                var10[var12Lifetime1 + var14] = param4.field_t[var14];
              }
            }
          }
          if (param0 == 88) {
            stackIn_28_0 = new QuickChatMenu(0L, param2, param1, param3, var11, var20, var8, var21);
            return stackIn_28_0;
          }
          stackIn_26_0 = (QuickChatMenu) null;
          return stackIn_26_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_31_0 = var5;
          stackIn_31_1 = new StringBuilder().append("vc.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          stackIn_34_1 = ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',');
          if (param2 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          stackIn_37_1 = ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(',');
          if (param3 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          stackIn_40_1 = ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(',');
          if (param4 == null) {
            stackIn_41_2 = "null";
          } else {
            stackIn_41_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_40_1).append(stackIn_41_2).append(')').toString());
        }
    }

    static {
        field_a = "Enter the name you'd prefer. This is the name displayed to other players.";
        field_b = "Remove name";
        field_c = "Fullscreen";
    }
}
