/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyContextMenu extends LobbyWidget {
    private int field_Mb;
    private int field_Pb;
    static int field_Lb;
    private LobbyWidget field_Qb;
    private int field_Rb;
    static StartupProgressSupport field_Tb;
    static long field_Jb;
    static boolean field_Nb;
    private int[] field_Kb;
    private int field_Sb;
    private LobbyWidget field_Hb;
    private int field_Fb;
    private int field_Ib;
    private RgbSprite[] field_Ob;
    private int field_Eb;
    private LobbyTextIconWidget[] field_Gb;

    final static AccountServiceResult createAccountSuccessResult(int param0, boolean param1) {
        if (param0 != 18621) {
          return (AccountServiceResult) null;
        }
        AccountServiceResult var2 = new AccountServiceResult(true);
        var2.field_f = param1 ? true : false;
        return var2;
    }

    final boolean checkContextMenuDismissal(int param0) {
        if (param0 != 3) {
          LobbyContextMenu.createAccountSuccessResult(55, true);
        }
        if (this.field_Pb != -2) {
          return false;
        }
        if (13 != AccountRequestText.field_a) {
          return true;
        }
        this.field_Pb = -1;
        return true;
    }

    final static void layoutLobbyInterface(int param0, boolean param1) {
        int var6 = 0;
        int var11 = 0;
        int stackIn_4_0 = 0;
        LobbyWidget stackIn_6_0 = null;
        int stackIn_6_1 = 0;
        int stackIn_7_2 = 0;
        Object stackIn_32_0 = null;
        LobbyTextIconWidget stackIn_32_1 = null;
        int stackIn_47_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        LobbyWidget var7 = null;
        int var7_int = 0;
        int var8 = 0;
        LobbyWidget var8_ref_ci = null;
        LobbyTextIconWidget var9 = null;
        int var9_int = 0;
        LobbyTextIconWidget var10 = null;
        int var10_int = 0;
        int var12 = 0;
        int var13 = 0;
        LobbyWidget var14 = null;
        int var15 = 0;
        var13 = Chess.field_G;
        try {
          PcmOutputWorker.field_d = SoftwareRasterizer.field_h;
          LogoMaterialRecord.field_c = SoftwareRasterizer.field_c;
          if (param1) {
            stackIn_4_0 = AccountServiceResult.field_c;
          } else {
            stackIn_4_0 = AccountRequestState.field_c;
          }
          ByteStorage.layoutSlidingLobbyTabs(stackIn_4_0, true);
          LobbySessionSupport.field_f.layoutLobbyTabContents(ModalDialogHost.field_T.field_M, 0, 0, -2 + (-40 + ModalDialogHost.field_T.field_pb), true);
          PasswordLoginCredentials.field_j.setWidgetBounds(0, ChessScreenTransitionSupport.field_d.field_M, -2147483648, SoundCache.field_g, 0);
          stackIn_6_0 = LobbyTableRow.field_vc;
          stackIn_6_1 = 0;
          if (AccountSessionState.field_c) {
            stackIn_7_2 = LobbyAssetsAndRequests.field_e + 44;
          } else {
            stackIn_7_2 = 0;
          }
          ((LobbyWidget) (Object) stackIn_6_0).setWidgetBounds(stackIn_6_1, -stackIn_7_2 + ChessScreenTransitionSupport.field_d.field_M, -2147483648, 18, SoundCache.field_g + 2);
          ScrollableLobbyPanel.field_Ib.setWidgetBounds(-2 + (ChessScreenTransitionSupport.field_d.field_M - LobbyAssetsAndRequests.field_e - 40), 42 + LobbyAssetsAndRequests.field_e, -2147483648, 18, 2 + SoundCache.field_g);
          RichTextWidget.field_S.setScrollablePanelBounds(2, -20 + (ChessScreenTransitionSupport.field_d.field_pb - SoundCache.field_g) - 2, 20 + (SoundCache.field_g + 2), -3, LobbyAssetsAndRequests.field_e, 0, ChessScreenTransitionSupport.field_d.field_M);
          LobbyAssetsAndRequests.field_d.setWidgetBounds(0, ModalDialogHost.field_T.field_M, -2147483648, 40, ModalDialogHost.field_T.field_pb - 40);
          LobbyAssetsAndRequests.field_f.setWidgetBounds(0, BirthDateValidator.field_k.field_M, -2147483648, 30, 0);
          ChatContextAndLeaderboardSupport.field_d.setWidgetBounds(0, BirthDateValidator.field_k.field_M, -2147483648, -2 + (-40 + BirthDateValidator.field_k.field_pb - 30), 30);
          var2_int = 3 + LobbySessionSupport.field_e;
          if (SocketConnector.field_d.length < 2) {
            var2_int--;
          }
          if (param1) {
            var2_int--;
          }
          var3 = -2 + (-10 + (-5 + ChatContextAndLeaderboardSupport.field_d.field_pb) - 5 + (2 + (1 + var2_int) / 2)) / (var2_int + 1);
          if (var3 > 30) {
            var3 = 30;
          }
          var4 = -5 + ChatContextAndLeaderboardSupport.field_d.field_pb + (-5 - var2_int * (var3 + 2));
          if (var4 > 40) {
            var4 = 40;
          }
          DisplayNameSelectionPanel.field_M.setWidgetBounds(5, -5 + ChatContextAndLeaderboardSupport.field_d.field_M - 5, -2147483648, var4, 5);
          var5 = 2 + (var4 + 5);
          for (var6 = 0; 4 + LobbySessionSupport.field_e > var6; var6++) {
            if ((var6 != 1 ||
              !(2 > SocketConnector.field_d.length)) && (3 != var6 ||
              !(1 >= ChessMatchSession.field_q))) {
              if (!param1 &&
                var6 == 3) {
                var7 = DefaultWidgetThemeSupport.field_c[var6];
                DefaultWidgetThemeSupport.field_c[var6].field_pb = 0;
                var7.field_M = 0;
                for (var8 = 0; var8 < RegistrationAgreementPane.field_P[var6].length; var8++) {
                  if (null != RegistrationAgreementPane.field_P[var6][var8]) {
                    var9 = RegistrationAgreementPane.field_P[var6][var8];
                    RegistrationAgreementPane.field_P[var6][var8].field_pb = 0;
                    var9.field_M = 0;
                  }
                }
              } else if (param1 &&
                var6 == 0) {
                var14 = DefaultWidgetThemeSupport.field_c[var6];
                var7 = var14;
                DefaultWidgetThemeSupport.field_c[var6].field_pb = 0;
                var14.field_M = 0;
                for (var8 = 0; RegistrationAgreementPane.field_P[var6].length > var8; var8++) {
                  stackIn_32_0 = null;
                  stackIn_32_1 = RegistrationAgreementPane.field_P[var6][var8];
                  if (stackIn_32_0 != stackIn_32_1) {
                    var9 = RegistrationAgreementPane.field_P[var6][var8];
                    RegistrationAgreementPane.field_P[var6][var8].field_pb = 0;
                    var9.field_M = 0;
                  }
                }
              } else {
                if (param1) {
                  if (var6 >= 4) {
                    if (AccountActionButtonRenderer.field_v != null) {
                      stackIn_47_0 = (AccountActionButtonRenderer.field_v[var6 - 4]) ? 1 : 0;
                    } else {
                      stackIn_47_0 = 0;
                    }
                  } else {
                    stackIn_47_0 = 0;
                  }
                } else {
                  stackIn_47_0 = 0;
                }
                var7_int = stackIn_47_0;
                if (var7_int != 0) {
                  var8_ref_ci = DefaultWidgetThemeSupport.field_c[var6];
                  DefaultWidgetThemeSupport.field_c[var6].field_pb = 0;
                  var8_ref_ci.field_M = 0;
                  var15 = 0;
                  var9_int = var15;
                  while (var15 < RegistrationAgreementPane.field_P[var6].length) {
                    if (RegistrationAgreementPane.field_P[var6][var15] != null) {
                      var10 = RegistrationAgreementPane.field_P[var6][var15];
                      RegistrationAgreementPane.field_P[var6][var15].field_pb = 0;
                      var10.field_M = 0;
                    }
                    var15++;
                  }
                } else {
                  DefaultWidgetThemeSupport.field_c[var6].setWidgetBounds(5, 103, -2147483648, var3, var5);
                  var8 = 110;
                  if (param1) {
                    RegistrationAgreementPane.field_P[var6][0].setBoundsAndLayoutContents(38, QuickChatPhraseCache.field_e, var3, var8, var5, (byte) -22, 2);
                    var8 += 40;
                  } else {
                    if (RegistrationAgreementPane.field_P[var6][0] != null) {
                      var9 = RegistrationAgreementPane.field_P[var6][0];
                      RegistrationAgreementPane.field_P[var6][0].field_pb = 0;
                      var9.field_M = 0;
                    }
                  }
                  var9_int = 2 + (-var8 + BirthDateValidator.field_k.field_M) - 5;
                  var10_int = RegistrationAgreementPane.field_P[var6].length - 1;
                  for (var11 = 0; var10_int > var11; var11++) {
                    var12 = var9_int * var11 / var10_int;
                    RegistrationAgreementPane.field_P[var6][1 + var11].setBoundsAndLayoutContents(-var12 + ((1 + var11) * var9_int / var10_int - 2), QuickChatPhraseCache.field_e, var3, var12 + var8, var5, (byte) -22, 2);
                  }
                  var5 = var5 + (2 + var3);
                }
              }
            }
          }
          if (param0 <= 121) {
            field_Nb = true;
          }
          RichTextLayout.field_i.setWidgetBounds(SoftwareRasterizer.field_h - 360 >> 1, 360, -2147483648, -10 + (-120 + SoftwareRasterizer.field_c - 14), 10);
          LobbyChatMenuState.field_f.setWidgetBounds(0, RichTextLayout.field_i.field_M, -2147483648, 24, 0);
          QuickChatMenuSupport.field_c.setWidgetBounds(0, RichTextLayout.field_i.field_M, -2147483648, -24 + RichTextLayout.field_i.field_pb, 24);
          QuickChatMenuSupport.field_c.field_Ab = ChatColorAndFrameSupport.createGradientNineSliceFrame(67, QuickChatMenuSupport.field_c.field_pb, 3, 11579568, 8421504, 1);
          ArrayWidgetContainer.field_G.setWidgetBounds(5, -10 + QuickChatMenuSupport.field_c.field_M, -2147483648, -2 + (-24 + (-10 + QuickChatMenuSupport.field_c.field_pb)), 5);
          BufferedSocket.field_d.setWidgetBounds((-80 + QuickChatMenuSupport.field_c.field_M) / 2, 80, -2147483648, 24, -24 + QuickChatMenuSupport.field_c.field_pb - 5);
          QuickChatPhraseDefinition.layoutLobbyContactPane(2);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2), "cf.A(" + param0 + ',' + param1 + ')');
        }
    }

    final static void processAccountDialogInput(int param0, byte param1) {
        ContactListRow.pollAccountDialogAction((byte) -76);
        if (param1 >= -77) {
          field_Nb = false;
        }
    }

    final int pollContextMenuAction(boolean param0, int param1) {
        int var3 = 0;
        int var4 = Chess.field_G;
        this.updateRootWidgetInput(param0, (byte) 88);
        if (!param0) {
          return -2;
        }
        for (var3 = 0; this.field_Sb > var3; var3++) {
          if (this.field_Gb[var3].field_L != 0) {
            return this.field_Kb[var3];
          }
        }
        if (param1 > -11) {
          return -5;
        }
        if (0 != QuickChatCacheSupport.field_d) {
          return -1;
        }
        return this.field_Pb;
    }

    LobbyContextMenu(LobbyContextMenu param0) {
        this(param0, param0.field_Ob, param0.field_Hb, param0.field_Qb, param0.field_Ib, param0.field_Rb, param0.field_Mb, param0.field_Eb, param0.field_Fb);
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_Tb = null;
        if (param0 != 5) {
          LobbyContextMenu.clearDeclaredStaticReferences(-58);
        }
    }

    LobbyContextMenu(LobbyWidget param0, RgbSprite[] param1, LobbyWidget param2, LobbyWidget param3, int param4, int param5, int param6, int param7, int param8) {
        super(0L, param0);
        this.field_Pb = -2;
        this.field_Kb = new int[256];
        this.field_Gb = new LobbyTextIconWidget[256];
        try {
          this.field_Ob = param1;
          this.field_Eb = param7;
          this.field_Fb = param8;
          this.field_Rb = param5;
          this.field_Qb = param3;
          this.field_Mb = param6;
          this.field_Hb = param2;
          this.field_Ib = param4;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "cf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    final void addContextMenuItem(byte param0, String param1, int param2) {
        try {
          this.field_Gb[this.field_Sb] = new LobbyTextIconWidget(0L, (LobbyWidget) null, (LobbyWidget) null, this.field_Qb, (RgbSprite) null, param1);
          this.field_Gb[this.field_Sb].field_Q = this.field_Ob;
          this.field_Gb[this.field_Sb].field_w = true;
          this.field_Gb[this.field_Sb].field_cb = 1;
          if (param0 != -12) {
            this.field_Ib = 65;
          }
          this.addChildWidget((byte) 127, this.field_Gb[this.field_Sb]);
          this.field_Kb[this.field_Sb] = param2;
          this.field_Sb = this.field_Sb + 1;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "cf.L(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static String getAccountNameCharacterError(CharSequence param0, int param1, boolean param2) {
        String var3 = null;
        int var4 = 0;
        int var5 = 0;
        String stackIn_3_0 = null;
        String stackIn_11_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var5 = Chess.field_G;
        try {
          var3 = QuickChatPhraseCache.getDisplayNameStructureError(param0, param2, (byte) 109);
          if (var3 != null) {
            stackIn_3_0 = var3;
            return stackIn_3_0;
          }
          if (param1 > -48) {
            field_Nb = true;
          }
          var4 = 0;
          while (true) {
            if (param0.length() <= var4) {
              return null;
            }
            if (LobbyContactSupport.isAllowedPlayerNameCharacter(-16, param0.charAt(var4))) {
              var4++;
              continue;
            }
            break;
          }
          stackIn_11_0 = StartupArchiveAndPanelStyle.field_b;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_16_0 = var3_ref;
          stackIn_16_1 = new StringBuilder().append("cf.G(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void drawLobbyOverlayBackdrop(int param0, boolean param1, boolean param2) {
        if (param0 <= 69) {
          CharSequence var4 = (CharSequence) null;
          LobbyContextMenu.getAccountNameCharacterError((CharSequence) null, -29, false);
        }
        if (!param1) {
          SoftwareRasterizer.clearRaster();
        } else {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_h, SoftwareRasterizer.field_c, 0, 192);
        }
        ChessBoardRenderer.drawChessOverlayLayers((byte) -31, param1);
    }

    final void addContextMenuItemWithIcon(byte param0, String param1, RgbSprite param2, int param3) {
        try {
          this.field_Gb[this.field_Sb] = new LobbyTextIconWidget(0L, (LobbyWidget) null, (LobbyWidget) null, this.field_Qb, param2, param1);
          this.field_Gb[this.field_Sb].field_Q = this.field_Ob;
          this.field_Gb[this.field_Sb].field_w = true;
          this.field_Gb[this.field_Sb].field_cb = 1;
          this.addChildWidget((byte) 127, this.field_Gb[this.field_Sb]);
          this.field_Kb[this.field_Sb] = param3;
          if (param0 != -110) {
            LobbyContextMenu.processAccountDialogInput(-53, (byte) 21);
          }
          this.field_Sb = this.field_Sb + 1;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "cf.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static void pushAndIntersectClip(int param0, int param1, int param2, int param3, int param4) {
        LobbyPlayerRow.pushRasterTarget(param3 + 2949);
        SoftwareRasterizer.intersectClip(param4, param2, param1, param0);
        if (param3 != 80) {
          LobbyContextMenu.createAccountSuccessResult(77, false);
        }
    }

    final void layoutContextMenu(boolean param0, int param1, int param2, int param3, int param4) {
        int var10 = 0;
        int var6;
        int var7;
        int var8;
        int var11;
        int var9;
        int var7Lifetime1;
        int var8Lifetime1;
        var11 = Chess.field_G;
        if (this.field_Sb == 0) {
          this.field_Gb[this.field_Sb] = new LobbyTextIconWidget(0L, (LobbyWidget) null, (LobbyWidget) null, this.field_Hb, (RgbSprite) null, QuickChatHelpOverlay.field_Gb);
          this.field_Gb[this.field_Sb].field_cb = 1;
          this.addChildWidget((byte) 127, this.field_Gb[this.field_Sb]);
          this.field_Kb[this.field_Sb] = -1;
          this.field_Sb = this.field_Sb + 1;
        }
        var6 = 0;
        for (var7 = 0; this.field_Sb > var7; var7++) {
          var8 = this.field_Gb[var7].measureCombinedContentWidth(this.field_Mb, this.field_Rb, true);
          if (var8 > var6) {
            var6 = var8;
          }
        }
        var6 = var6 + 2 * this.field_Ib;
        var7Lifetime1 = this.field_Eb - (-(this.field_Fb * this.field_Sb) - this.field_Eb);
        var8Lifetime1 = HighscorePlayerEntry.fitPopupWidth(var6, param0, param1, param4);
        var9 = ChatTextAndNavigationSupport.fitPopupVerticalPosition(param3, var7Lifetime1, param2, 0);
        this.setWidgetBounds(var8Lifetime1, var6, -2147483648, var7Lifetime1, var9);
        for (var10 = 0; this.field_Sb > var10; var10++) {
          this.field_Gb[var10].setBoundsAndLayoutContents(-(2 * this.field_Ib) + var6, this.field_Mb, this.field_Fb, this.field_Ib, this.field_Fb * var10 + this.field_Eb, (byte) -22, this.field_Rb);
        }
    }

    static {
        field_Tb = new StartupProgressSupport();
        field_Nb = false;
    }
}
