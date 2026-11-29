/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRequestText {
    static int field_a;
    static int field_f;
    static String field_b;
    private String field_d;
    static PacketBuffer field_c;
    private boolean field_e;

    final boolean shouldIncludeRequestText(int param0) {
        if (param0 != -10585) {
          this.getRequestText((byte) -67);
        }
        return this.field_e;
    }

    AccountRequestText(String param0) {
        this(param0, false);
    }

    public static void clearAccountRequestSupportText(int param0) {
        if (param0 < 124) {
          AccountRequestText.updateLobbyTabsAndTableActions(true, -55, (byte) 15, true);
        }
        field_b = null;
        field_c = null;
    }

    final static void updateLobbyTabsAndTableActions(boolean param0, int param1, byte param2, boolean param3) {
        int stackIn_11_0 = 0;
        String stackIn_25_0 = null;
        LobbyWidget stackIn_36_0 = null;
        String stackIn_37_1 = null;
        LobbyWidget stackIn_39_0 = null;
        String stackIn_40_1 = null;
        LobbyWidget stackIn_68_0 = null;
        boolean stackIn_69_1 = false;
        LobbyWidget stackIn_73_0 = null;
        boolean stackIn_74_1 = false;
        LobbyWidget stackIn_80_0 = null;
        boolean stackIn_81_1 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        LobbyWidget var5 = null;
        LobbyWidget var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9_int = 0;
        Object var9 = null;
        int var10 = 0;
        int var11_int = 0;
        Object var11 = null;
        String var11_ref = null;
        int var12 = 0;
        int var13 = 0;
        LobbyWidget var15 = null;
        String var16 = null;
        LobbyWidget var17 = null;
        Object var11Lifetime1;
        int var9_intLifetime1;
        int var10Lifetime1;
        var12 = Chess.field_G;
        try {
          ByteStorage.layoutSlidingLobbyTabs(AccountServiceResult.field_c, true);
          if (LobbySelectionState.field_d != null) {
            var15 = ProgressReplyAndPointerSupport.field_j;
            var17 = var15;
            ProgressReplyAndPointerSupport.field_j.field_pb = 0;
            var17.field_M = 0;
            var5 = ChessScreenController.field_g;
            ChessScreenController.field_g.field_pb = 0;
            var5.field_M = 0;
            var6 = ActiveMusicStream.field_j;
            ActiveMusicStream.field_j.field_pb = 0;
            var6.field_M = 0;
            LobbyAssetsAndRequests.field_f.field_db = LoginBootstrapSupport.field_h.toUpperCase();
            var7 = (2 + BirthDateValidator.field_k.field_M) / 2;
            ActiveMusicStream.field_j.setWidgetBounds(0, -2 + var7, -2147483648, 40, BirthDateValidator.field_k.field_pb - 40);
            ChessScreenController.field_g.setWidgetBounds(var7, BirthDateValidator.field_k.field_M - var7, -2147483648, 40, -40 + BirthDateValidator.field_k.field_pb);
            if (SocketConnector.field_d.length == 1 &&
              2 == SocketConnector.field_d[0]) {
              var8 = 0;
            } else {
              var8 = 0;
              var9_int = 0;
              var10 = 0;
              while (true) {
                if (var10 < SocketConnector.field_d.length) {
                  stackIn_11_0 = ((DelegatingCanvas.field_f[var10 / 8] & 1 << (var10 & 7)) == 0) ? 0 : 1;
                  var11_int = stackIn_11_0;
                  if (var11_int != 0) {
                    var9_int++;
                  }
                  if (var11_int != 0 &&
                    SocketConnector.field_d[var10] != 2) {
                    var8 = 1;
                  } else {
                    var10++;
                    continue;
                  }
                }
                if (var9_int != 0) {
                  break;
                }
                var8 = 1;
                break;
              }
            }
            ChessScreenController.field_g.field_tb = true;
            if (!ClientClockAndDisplaySupport.field_b) {
              stackIn_36_0 = ChessScreenController.field_g;
              if (var8 == 0) {
                stackIn_37_1 = MusicPatch.field_m;
              } else {
                stackIn_37_1 = ResizableModalDialog.field_ab;
              }
              stackIn_36_0.field_db = ((String) (Object) stackIn_37_1).toUpperCase();
              stackIn_39_0 = HighscorePlayerEntry.field_b;
              if (var8 != 0) {
                stackIn_40_1 = BitPacketBuffer.field_u;
              } else {
                stackIn_40_1 = LobbyCheckbox.field_Jb;
              }
              stackIn_39_0.field_db = MatchingFieldValidator.substituteIndexedPlaceholders(stackIn_40_1, new String[]{ChessScreenController.field_g.field_db}, (byte) -77);
              LobbyAssetsAndRequests.field_d.field_tb = true;
              ActiveMusicStream.field_j.field_db = AccountReplyFraming.field_b;
              MatchPointerControl.field_g = true;
              if (IndexedSpriteState.field_n != null) {
                LobbyTabbedPanel.field_Gb = false;
                MatchPointerControl.field_g = false;
                if (LobbyTabbedPanel.field_Jb == null) {
                  StartupArchiveAndPanelStyle.field_d = new boolean[LobbySessionSupport.field_e];
                  LobbyTabbedPanel.field_Jb = new byte[LobbySessionSupport.field_e];
                }
                var13 = 0;
                var9_intLifetime1 = var13;
                while (LobbySessionSupport.field_e > var13) {
                  StartupArchiveAndPanelStyle.field_d[var13] = false;
                  var13++;
                }
                SpriteDecodeAndDisplaySupport.searchAllowedGameOptions(-1, -43, 0, -1, LobbySessionSupport.field_e, -1, LobbySelectionState.field_d, true);
                if (!(2 > TypeZeroEncodedNameCredentials.field_t) &&
                  ScrollableLobbyPane.field_Jb[12]) {
                  MatchPointerControl.field_g = true;
                }
              }
              if (!MatchPointerControl.field_g) {
                ChessScreenController.field_g.field_tb = false;
                if (ChessScreenController.field_g.field_Db) {
                  var9 = null;
                  if (LobbyTabbedPanel.field_Gb) {
                    var9 = "<col=A00000>" + DisplayMode.field_h + "</col>";
                    var11 = var9;
                    var9 = var11;
                    var11Lifetime1 = var9;
                    var9 = var11Lifetime1;
                  }
                  for (var10Lifetime1 = 0; var10Lifetime1 < LobbySessionSupport.field_e; var10Lifetime1++) {
                    if (StartupArchiveAndPanelStyle.field_d[var10Lifetime1]) {
                      var11_ref = "<col=A00000>" + MidiNoteMask.field_n[var10Lifetime1] + "</col>";
                      var9 = var11_ref;
                      var9 = var11_ref;
                      if (var9 == null) {
                        var9 = var11_ref;
                      } else {
                        var9 = (String) (var9) + ", " + var11_ref;
                      }
                    }
                  }
                  ReportPlayerPanel.field_Mb = "<col=A00000>" + TypeZeroEncodedNameCredentials.field_q + "<br>" + ChessBoardAndInterfaceAssets.field_b + (String) (var9);
                }
              }
            } else {
              HighscorePlayerEntry.field_b.field_db = MusicPatchNode.field_G;
              LobbyAssetsAndRequests.field_d.field_tb = false;
              if (var8 == 0) {
                stackIn_25_0 = RoundedTextButton.field_t;
              } else {
                stackIn_25_0 = SpriteDecodeAndDisplaySupport.field_g;
              }
              var16 = stackIn_25_0;
              var9 = var16;
              var9 = var16;
              var9 = var16;
              var10Lifetime1 = ActiveMusicStream.field_j.field_xb.stringWidth(var16) + 3 * ActiveMusicStream.field_j.field_xb.charWidth('.');
              if (16 == (DelegatingCanvas.field_c & 48)) {
                var9 = var16 + ".";
              }
              ActiveMusicStream.field_j.field_fb = 0;
              ActiveMusicStream.field_j.field_z = (-var10Lifetime1 + ActiveMusicStream.field_j.field_M) / 2;
              if (32 == (48 & DelegatingCanvas.field_c)) {
                var9 = (String) (var9) + "..";
              }
              if ((DelegatingCanvas.field_c & 48) == 48) {
                var9 = (String) (var9) + "...";
              }
              ActiveMusicStream.field_j.field_db = (String) (var9);
              ChessScreenController.field_g.field_db = LobbyActionPackets.field_b.toUpperCase();
            }
          }
          stackIn_68_0 = ModalDialogHost.field_T;
          stackIn_69_1 = (param3) && (!param0) && (!LobbyOverlayState.field_a);
          ((LobbyWidget) (Object) stackIn_68_0).updateRootWidgetInput(stackIn_69_1, (byte) 88);
          stackIn_73_0 = BirthDateValidator.field_k;
          stackIn_74_1 = (param3) && (!param0) && (!LobbyOverlayState.field_a);
          ((LobbyWidget) (Object) stackIn_73_0).updateRootWidgetInput(stackIn_74_1, (byte) 88);
          if (param2 >= -28) {
            field_a = -76;
          }
          stackIn_80_0 = RichTextLayout.field_i;
          stackIn_81_1 = (param3) && (!param0) && (LobbyOverlayState.field_a);
          ((LobbyWidget) (Object) stackIn_80_0).updateRootWidgetInput(stackIn_81_1, (byte) 88);
          LobbySessionSupport.field_f.field_a.processTabSelection((byte) 109);
          if (null != LobbySelectionState.field_d) {
            if (LobbyAssetsAndRequests.field_d.field_L != 0) {
              SecondaryNodeDequeIterator.writeReturnToLobbyRequest(param1, (byte) -128);
            }
            if (ChessScreenController.field_g.field_L != 0) {
              if (!ClientClockAndDisplaySupport.field_b) {
                NetworkArchiveRequest.writeLobbyMatchFilters((byte) 81, param1);
              } else {
                QuickChatMenuSupport.writeCancelLobbyMatchSearch((byte) 72, param1);
              }
            }
            NameSuggestionsPanel.updateLobbyGameOptionControls(LobbySelectionState.field_d, true, param1, true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var4), "vg.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final String getRequestText(byte param0) {
        if (param0 != -64) {
          AccountRequestText.updateLobbyTabsAndTableActions(false, -87, (byte) 27, false);
        }
        return this.field_d;
    }

    AccountRequestText(String param0, boolean param1) {
        boolean stackIn_6_1 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          this.field_d = param0;
          if (null == this.field_d) {
            this.field_d = "";
          }
          stackIn_6_1 = (param1);
          this.field_e = stackIn_6_1;
          if (this.field_d.length() == 0) {
            this.field_e = false;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("vg.<init>(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_b = "you";
    }
}
