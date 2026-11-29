/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RegistrationAgreementPane extends DequeWidgetContainer implements TextHotspotListener, WidgetActivationListener {
    static String field_M;
    private RichTextWidget field_S;
    static java.applet.Applet field_L;
    static DiskCacheWorker field_O;
    private InteractiveWidget field_T;
    private AccountCreationResultPanel field_K;
    static byte[] field_Q;
    static String field_N;
    static String field_R;
    static LobbyTextIconWidget[][] field_P;

    private final String getAgreementLinkOpeningTag(int param0) {
        if (param0 != 29917) {
          field_Q = (byte[]) null;
          return "<u=2164A2><col=2164A2>";
        }
        return "<u=2164A2><col=2164A2>";
    }

    public static void clearDialogFrameStatics(boolean param0) {
        field_L = null;
        field_N = null;
        if (!param0) {
          field_O = null;
          field_M = null;
          field_P = (LobbyTextIconWidget[][]) null;
          field_Q = null;
          field_R = null;
          return;
        }
        ChessMatchStatsSubmission var2 = (ChessMatchStatsSubmission) null;
        RegistrationAgreementPane.queueHighscoreSubmission((ChessMatchStatsSubmission) null, -29, 127);
        field_O = null;
        field_M = null;
        field_P = (LobbyTextIconWidget[][]) null;
        field_Q = null;
        field_R = null;
    }

    final static void queueHighscoreSubmission(ChessMatchStatsSubmission param0, int param1, int param2) {
        try {
          MultiMarkerSliderWidget.field_O.addFirst((IntrusiveNode) (param0), (byte) 114);
          if (param1 > -58) {
            field_Q = (byte[]) null;
          }
          MarkerSliderRenderer.writeHighscoreSubmissionPacket(0, param2, param0);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ba.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static boolean handleChatTextKey(int param0, int param1, int param2) {
        StringBuilder discarded$0 = null;
        int var3;
        int var4;
        int var5;
        String var5_ref_String;
        int var6;
        String var8;
        String var9;
        int var10;
        int var11;
        int var12;
        String var13;
        String var14;
        String var15;
        String var16;
        String var17;
        String var18;
        String var19;
        String var21;
        String var22;
        String var23;
        String var24;
        String var25;
        String var26;
        String var27;
        String var28;
        String var29;
        String var30;
        String var31;
        Object var32;
        CharSequence var33;
        int var6Lifetime1;
        var32 = null;
        var12 = Chess.field_G;
        var4 = 24 / ((param2 + 31) / 58);
        var3 = 1;
        if (!ReflectionCheckRequest.field_j &&
          ChessAchievementSubmission.field_l == null) {
          var3 = 0;
        }
        if (ChatAndSpriteState.field_g == 0 &&
          LobbySelectionState.field_d != null) {
          var3 = 0;
        }
        if (2 == ChatAndSpriteState.field_g &&
          !BrowserLoginMethod.isCurrentPrivateChatRecipientAvailable((byte) 75)) {
          var3 = 0;
        }
        if (AccountRequestText.field_a == 84) {
          if (var3 == 0) {
            if (ChatAndSpriteState.field_g == 0) {
              return true;
            }
          } else {
            if (ChatTextAndNavigationSupport.field_c.length() > 0) {
              var5_ref_String = ChatTextAndNavigationSupport.field_c.toString();
              if (!EncodedNameLoginCredentials.containsCurrentPassword((byte) -125, var5_ref_String)) {
                var6 = ChatAndSpriteState.field_g;
                if (var6 == 0 &&
                  LobbyScrollbar.field_Rb != null) {
                  var6 = 1;
                }
                if (ChatVisibilityAndAccountResultState.getChatVisibilityPreference(-74, var6) == 2) {
                  ChessMoveRecord.setContactVisibilityPreference(var6, (byte) -99, 1, param1);
                }
                IsaacCipher.writeLobbyChatPacket(9822, ChatAndSpriteState.field_g, FullscreenNoticeType.field_c, param0, -1, var5_ref_String);
              } else {
                var14 = (String) null;
                var13 = (String) null;
                BufferedRandomAccessFile.addLocalChatMessage((String) null, (String) null, 2, 0, ChessMatchState.field_b, false);
                var16 = (String) null;
                var15 = (String) null;
                BufferedRandomAccessFile.addLocalChatMessage((String) null, (String) null, 2, 0, ContactNamePrompt.field_Eb, false);
              }
            }
          }
          GrowableIntArray.resetChatTextInput(0);
          return true;
        }
        if (85 == AccountRequestText.field_a) {
          if (var3 != 0 &&
            ChatTextAndNavigationSupport.field_c.length() > 0) {
            AccountUiAndPackedDataSupport.resizeBuilderWithPadding(' ', ChatTextAndNavigationSupport.field_c, ChatTextAndNavigationSupport.field_c.length() - 1, (byte) 104);
          }
          return true;
        }
        var5 = LobbyTabbedPanel.field_Ib;
        if (!MarkerSliderRenderer.isAcceptedTextInputCharacter((byte) -122, (char) var5)) {
          return false;
        }
        if (var3 == 0) {
          return true;
        }
        if (80 <= ChatTextAndNavigationSupport.field_c.length()) {
          return true;
        }
        discarded$0 = ChatTextAndNavigationSupport.field_c.append((char) var5);
        var6Lifetime1 = 485;
        var18 = LobbyWidget.field_J;
        var17 = DiskCacheWorker.prependAccountBadge(-11307, var18);
        var19 = var17;
        if (2 == ChatAndSpriteState.field_g) {
          var33 = (CharSequence) ((Object) FullscreenNoticeType.field_c);
          var21 = MatchingFieldValidator.substituteIndexedPlaceholders(AccountCheckboxRenderer.field_d, new String[]{MouseInputHandler.canonicalizeDisplayName(var33, (byte) -70)}, (byte) -80);
          var9 = MatchingFieldValidator.substituteIndexedPlaceholders(EmailSyntaxResult.field_d, new String[]{var17}, (byte) -74);
          var10 = LobbyAssetsAndRequests.field_a.stringWidth(var21);
          var11 = LobbyAssetsAndRequests.field_a.stringWidth(var9);
          if (var10 <= var11) {
            var6Lifetime1 = var6Lifetime1 - var11;
            if (var6Lifetime1 >= LobbyAssetsAndRequests.field_a.stringWidth(ChatTextAndNavigationSupport.field_c.toString())) {
              return true;
            }
            AccountUiAndPackedDataSupport.resizeBuilderWithPadding(' ', ChatTextAndNavigationSupport.field_c, -1 + ChatTextAndNavigationSupport.field_c.length(), (byte) 116);
            return true;
          }
          var6Lifetime1 = var6Lifetime1 - var10;
        } else {
          var8 = "";
          if (ChatAndSpriteState.field_g == 0) {
            if (null == LobbyScrollbar.field_Rb) {
              if (!QuickChatMenuSupport.field_b) {
                if (null == LobbyScrollbar.field_Rb) {
                  var23 = var8 + var19 + ": ";
                  var6Lifetime1 = var6Lifetime1 - LobbyAssetsAndRequests.field_a.stringWidth(var23);
                  if (var6Lifetime1 < LobbyAssetsAndRequests.field_a.stringWidth(ChatTextAndNavigationSupport.field_c.toString())) {
                    AccountUiAndPackedDataSupport.resizeBuilderWithPadding(' ', ChatTextAndNavigationSupport.field_c, -1 + ChatTextAndNavigationSupport.field_c.length(), (byte) 116);
                  }
                  return true;
                }
                if (!IntrusiveDequeIterator.field_d) {
                  var8 = "[" + MatchingFieldValidator.substituteIndexedPlaceholders(InteractiveWidget.field_D, new String[]{LobbyScrollbar.field_Rb.field_Gb}, (byte) -125) + "] ";
                } else {
                  if (null == DraggableWidgetContainer.field_P) {
                    var24 = "[" + MatchingFieldValidator.substituteIndexedPlaceholders(InteractiveWidget.field_D, new String[]{LobbyScrollbar.field_Rb.field_Gb}, (byte) -125) + "] ";
                    var25 = var24 + var19 + ": ";
                    var6Lifetime1 = var6Lifetime1 - LobbyAssetsAndRequests.field_a.stringWidth(var25);
                    if (var6Lifetime1 < LobbyAssetsAndRequests.field_a.stringWidth(ChatTextAndNavigationSupport.field_c.toString())) {
                      AccountUiAndPackedDataSupport.resizeBuilderWithPadding(' ', ChatTextAndNavigationSupport.field_c, -1 + ChatTextAndNavigationSupport.field_c.length(), (byte) 116);
                    }
                    return true;
                  }
                  var8 = "[" + DraggableWidgetContainer.field_P + "] ";
                }
                var26 = var8 + var19 + ": ";
                var6Lifetime1 = var6Lifetime1 - LobbyAssetsAndRequests.field_a.stringWidth(var26);
                if (var6Lifetime1 >= LobbyAssetsAndRequests.field_a.stringWidth(ChatTextAndNavigationSupport.field_c.toString())) {
                  return true;
                }
                AccountUiAndPackedDataSupport.resizeBuilderWithPadding(' ', ChatTextAndNavigationSupport.field_c, -1 + ChatTextAndNavigationSupport.field_c.length(), (byte) 116);
                return true;
              }
              var8 = "[" + DirectByteStorage.field_c + "] ";
            }
            if (null != LobbyScrollbar.field_Rb) {
              if (!IntrusiveDequeIterator.field_d) {
                var29 = "[" + MatchingFieldValidator.substituteIndexedPlaceholders(InteractiveWidget.field_D, new String[]{LobbyScrollbar.field_Rb.field_Gb}, (byte) -125) + "] ";
                var30 = var29 + var19 + ": ";
                var6Lifetime1 = var6Lifetime1 - LobbyAssetsAndRequests.field_a.stringWidth(var30);
                if (var6Lifetime1 >= LobbyAssetsAndRequests.field_a.stringWidth(ChatTextAndNavigationSupport.field_c.toString())) {
                  return true;
                }
                AccountUiAndPackedDataSupport.resizeBuilderWithPadding(' ', ChatTextAndNavigationSupport.field_c, -1 + ChatTextAndNavigationSupport.field_c.length(), (byte) 116);
                return true;
              }
              if (null == DraggableWidgetContainer.field_P) {
                var27 = "[" + MatchingFieldValidator.substituteIndexedPlaceholders(InteractiveWidget.field_D, new String[]{LobbyScrollbar.field_Rb.field_Gb}, (byte) -125) + "] ";
                var28 = var27 + var19 + ": ";
                var6Lifetime1 = var6Lifetime1 - LobbyAssetsAndRequests.field_a.stringWidth(var28);
                if (var6Lifetime1 >= LobbyAssetsAndRequests.field_a.stringWidth(ChatTextAndNavigationSupport.field_c.toString())) {
                  return true;
                }
                AccountUiAndPackedDataSupport.resizeBuilderWithPadding(' ', ChatTextAndNavigationSupport.field_c, -1 + ChatTextAndNavigationSupport.field_c.length(), (byte) 116);
                return true;
              }
              var8 = "[" + DraggableWidgetContainer.field_P + "] ";
            }
            var31 = var8 + var19 + ": ";
            var6Lifetime1 = var6Lifetime1 - LobbyAssetsAndRequests.field_a.stringWidth(var31);
            if (var6Lifetime1 >= LobbyAssetsAndRequests.field_a.stringWidth(ChatTextAndNavigationSupport.field_c.toString())) {
              return true;
            }
            AccountUiAndPackedDataSupport.resizeBuilderWithPadding(' ', ChatTextAndNavigationSupport.field_c, -1 + ChatTextAndNavigationSupport.field_c.length(), (byte) 116);
            return true;
          }
          var22 = var8 + var19 + ": ";
          var6Lifetime1 = var6Lifetime1 - LobbyAssetsAndRequests.field_a.stringWidth(var22);
        }
        if (var6Lifetime1 >= LobbyAssetsAndRequests.field_a.stringWidth(ChatTextAndNavigationSupport.field_c.toString())) {
          return true;
        }
        AccountUiAndPackedDataSupport.resizeBuilderWithPadding(' ', ChatTextAndNavigationSupport.field_c, -1 + ChatTextAndNavigationSupport.field_c.length(), (byte) 116);
        return true;
    }

    RegistrationAgreementPane(AccountCreationResultPanel param0) {
        super(0, 0, 288, 0, (WidgetRenderer) null);
        String var7 = null;
        int var3 = 0;
        DefaultTextWidgetRenderer var4 = null;
        int var5 = 0;
        int var6 = 0;
        try {
          this.field_K = param0;
          this.field_T = new InteractiveWidget(ChatTextAndNavigationSupport.field_e, (WidgetEventListener) null);
          this.field_T.field_n = (WidgetRenderer) ((Object) new AccountActionButtonRenderer());
          var7 = MatchingFieldValidator.substituteIndexedPlaceholders(IntrusiveNodeHashTable.field_g, new String[]{this.getAgreementLinkOpeningTag(29917), this.getAgreementLinkClosingTag((byte) -11)}, (byte) -114);
          var3 = 20;
          var4 = new DefaultTextWidgetRenderer(AccountUiAndPackedDataSupport.field_b, 0, 0, 0, 0, 16777215, -1, 3, 0, AccountUiAndPackedDataSupport.field_b.field_C, -1, 2147483647, true);
          this.field_S = new RichTextWidget(var7, var4);
          this.field_S.field_j = "";
          this.field_S.setHotspotTooltip(-23750, 0, ScrollableLobbyPane.field_Gb);
          this.field_S.setHotspotTooltip(-23750, 1, ScrollableLobbyPane.field_Gb);
          this.field_S.field_p = (WidgetEventListener) (this);
          this.field_S.field_y = -40 + this.field_y;
          this.field_S.setTextBounds(26, var3, 1, -40 + this.field_y);
          var3 = var3 + (15 + this.field_S.field_C);
          this.addChild(this.field_S, 95);
          var5 = 4;
          var6 = 200;
          this.field_T.setBounds(var3, 34, 40, var6, 300 - var6 >> 1);
          this.field_T.field_p = (WidgetEventListener) (this);
          this.addChild(this.field_T, 95);
          this.setBounds(0, 34, var5 + 55 + var3, 300, 0);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ba.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, int param4) {
        if (param4 != -24221) {
          return;
        }
        try {
          if (param0 == this.field_T) {
            FullscreenNoticeType.startLoginWithPendingAccountDetails(-128);
            this.field_K.closeDialog((byte) -123);
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ba.DA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    private final String getAgreementLinkClosingTag(byte param0) {
        int var2 = 98 / ((param0 - 46) / 41);
        return "</col></u>";
    }

    final boolean handleKey(char param0, int param1, int param2, UiWidget param3) {
        RuntimeException var5 = null;
        boolean stackIn_7_0 = false;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param1 == 98) {
            stackIn_7_0 = this.focusPreviousChild(param3, 27964);
            return stackIn_7_0;
          }
          if (param1 != 99) {
            return false;
          }
          stackIn_10_0 = this.focusNextChild(param3, (byte) -73);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_15_0 = var5;
          stackIn_15_1 = new StringBuilder().append("ba.KA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    public final void onTextHotspotActivated(int param0, byte param1, RichTextWidget param2, int param3) {
        int var6 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = Chess.field_G;
        try {
          if (0 != param0) {
            if (param0 == 1) {
              LoginMethodsAndMeshSupport.selectLegalDocument("privacy.ws", (byte) -118);
            } else {
              if (param0 == 2) {
                LoginMethodsAndMeshSupport.selectLegalDocument("conduct.ws", (byte) -118);
              }
            }
          } else {
            LoginMethodsAndMeshSupport.selectLegalDocument("terms.ws", (byte) -118);
          }
          if (param1 != -108) {
            RegistrationAgreementPane.handleChatTextKey(55, 20, -68);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("ba.CA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_M = "Offline";
        field_N = "Selected piece cannot move";
        field_R = "Elapsed time";
    }
}
