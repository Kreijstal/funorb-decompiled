/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayMode {
    static ValidationStatus validationStatusState0001;
    static boolean booleanState0025;
    static String stringState0103;
    static String stringState0104;
    static String stringState0105;
    int integerState0126;
    int integerState0127;
    int integerState0128;
    int integerState0129;
    static LobbySocialTabs mixedSupport006State0001;
    static String stringState0106;

    final static boolean handleChatComposerCommandKey(int integerArgument1, int integerArgument2, int integerArgument3) {
        if (integerArgument3 != 6774) {
          stringState0104 = (String) null;
        }
        int integerLocal1 = ValidationStatusIcon.sceneWidgetPart013State0002 != null ? 1 : 0;
        if (KeyboardEventState.integerState0931 == 9 &&
          AccountRequestAndQuickChatSupport.canOpenQuickChatShortcuts(IterableNodeCollection.integerState0802, integerArgument3 - 6772, IntrusiveNodeHashTable.longState0032, LoginPanel.stringState0226, SoftwareFramebuffer.integerArrayState0259)) {
          if (2 != IterableNodeCollection.integerState0802 &&
            integerLocal1 != 0) {
            return false;
          }
          return ReturnedShapeUpdate.openQuickChatShortcuts(SoftwareFramebuffer.integerArrayState0259, IntrusiveNodeHashTable.longState0032, LoginPanel.stringState0226, -12, IterableNodeCollection.integerState0802);
        }
        if (KeyboardEventState.integerState0931 == 10) {
          if (integerLocal1 != 0) {
            return false;
          }
          AppletPageNavigation.openDefaultQuickChatMenu(-1045);
          return true;
        }
        if (11 == KeyboardEventState.integerState0931) {
          if (!LobbyPanelRenderer.booleanState0020) {
            return false;
          }
          if (AlternateUsernameLoginCredentials.integerState0596 == 2 &&
            !HighscorePlayerNameEntry.canSendPrivateQuickChatTo(MultiplayerSessionState.stringState0164, integerArgument3 ^ 6671, AccountAndLobbyLabels.longState0029)) {
            return false;
          }
          if (AlternateUsernameLoginCredentials.integerState0596 != 2 &&
            integerLocal1 != 0) {
            return false;
          }
          if (PopupLayoutAndChatInputSupport.tryAcquireChatSendSlot((byte) 70)) {
            String stringLocal2 = (String) null;
            UiComponent.sendChatOrQuickChatMessage(integerArgument2, (byte) -85, AlternateUsernameLoginCredentials.integerState0596, MultiplayerSessionState.stringState0164, AccountValidationResult.integerState0102, (String) null);
          }
          return true;
        }
        return false;
    }

    final static void showProgressConfirmationOrContinue(boolean booleanArgument1, int integerArgument2) {
        boolean stackBooleanLocal1 = false;
        boolean stackBooleanLocal2 = false;
        boolean stackBooleanLocal3 = false;
        if (StandardContentDialog.isOfflineMode(-30146) && (AccountRegistrationPanel.containsEnabledOption((byte) 38, LobbyConnectionAndDisplaySupport.integerArrayState0111) ||
          LoginCredentialKind.mixedSupport072State0001 != null ||
          !(DropTargetWidgetContainer.integerState0319 <= 0))) {
          DebouncedFieldValidator.booleanState0006 = true;
          stackBooleanLocal1 = true;
          stackBooleanLocal2 = !(DropTargetWidgetContainer.integerState0319 <= 0);
          stackBooleanLocal3 = (null != LoginCredentialKind.mixedSupport072State0001);
          ChatHistoryAndReportState.renderingSupport007State0007 = PcmPlayerService.createProgressConfirmationMenu(stackBooleanLocal1, stackBooleanLocal2, stackBooleanLocal3, (byte) -61, booleanArgument1);
          return;
        }
        DebouncedFieldValidator.booleanState0006 = false;
        EmailLoginCredentials.booleanState0124 = false;
        if (AccountRegistrationPanel.containsEnabledOption((byte) 64, LobbyConnectionAndDisplaySupport.integerArrayState0111)) {
          BucketBoard.booleanState0109 = true;
        }
        if (SoundAndChatReportSupport.booleanState0056) {
          SoundAndChatReportSupport.booleanState0056 = false;
          LoginCredentialPayload.booleanState0048 = true;
        }
        if (AppletNavigationContext.booleanState0065) {
          AbuseReportPanel.booleanState0114 = true;
          AppletNavigationContext.booleanState0065 = false;
        }
        if (integerArgument2 <= 75) {
          stringState0106 = (String) null;
        }
        RichTextWidget.openSelectedProgressOrLobbyScreen(booleanArgument1, (byte) -108);
    }

    final static boolean isValidDisplayName(CharSequence charSequenceArgument1, byte byteArgument2) {
        int integerLocal1 = 0;
        RuntimeException runtimeExceptionLocal2 = null;
        int integerLocal3 = 0;
        RuntimeException stackRuntimeExceptionLocal4 = null;
        StringBuilder stackStringBuilderLocal5 = null;
        String stackStringLocal6 = null;
        RuntimeException caughtExceptionLocal7 = null;
        integerLocal3 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (!StartupArchiveLoadQueue.hasValidDisplayNameStructure(true, charSequenceArgument1, 4564)) {
            return false;
          }
          for (integerLocal1 = 0; charSequenceArgument1.length() > integerLocal1; integerLocal1++) {
            if (!ArrayWidgetContainer.isAllowedDisplayNameCharacter(charSequenceArgument1.charAt(integerLocal1), -6237)) {
              return false;
            }
          }
          if (byteArgument2 == -70) {
            return true;
          }
          stringState0106 = (String) null;
          return true;
        } catch (java.lang.RuntimeException caughtParameterLocal8) {
          caughtExceptionLocal7 = caughtParameterLocal8;
          runtimeExceptionLocal2 = caughtExceptionLocal7;
          stackRuntimeExceptionLocal4 = runtimeExceptionLocal2;
          stackStringBuilderLocal5 = new StringBuilder().append("dc.A(");
          if (charSequenceArgument1 == null) {
            stackStringLocal6 = "null";
          } else {
            stackStringLocal6 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal4), ((StringBuilder) (Object) stackStringBuilderLocal5).append(stackStringLocal6).append(',').append(byteArgument2).append(')').toString());
        }
    }

    final static void pollAccountUnlockAndProgressState(int integerArgument1) {
        RuntimeException caughtExceptionLocal1 = null;
        int[] integerArrayLocal2 = null;
        int integerLocal3 = 0;
        RuntimeException runtimeExceptionLocal4 = null;
        int integerLocal5 = 0;
        int integerLocal6 = 0;
        int[] integerArrayLocal7 = null;
        int[] integerArrayLocal8 = null;
        int integerLocal9 = 0;
        int[] integerArrayLocal10 = null;
        int[] integerArrayLocal11 = null;
        int[] integerArrayLocal12 = null;
        int[] integerArrayLocal13 = null;
        int[] integerArrayLocal14 = null;
        int[] integerArrayLocal15 = null;
        int[] integerArrayLocal16;
        int integerLocal17;
        integerLocal6 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (!VerticalScrollPane.booleanState0123) {
            if (null == LoginAndBoardViewState.mixedSupport033State0001) {
              LoginAndBoardViewState.mixedSupport033State0001 = NineSliceSprite.requestAccountUnlockMasks(4, (byte) -115);
            }
            if (LoginAndBoardViewState.mixedSupport033State0001.booleanState0041) {
              integerArrayLocal12 = PopupAndWidgetState.integerArrayState0172;
              integerArrayLocal10 = integerArrayLocal12;
              integerArrayLocal7 = integerArrayLocal10;
              integerArrayLocal2 = integerArrayLocal7;
              integerArrayLocal14 = LoginAndBoardViewState.mixedSupport033State0001.integerArrayState0042;
              for (integerLocal5 = 0; integerLocal5 < 8; integerLocal5++) {
                integerArrayLocal7[integerLocal5] = LabeledWidgetContainer.bitwiseOr(integerArrayLocal12[integerLocal5], integerArrayLocal14[integerLocal5]);
              }
              integerArrayLocal13 = LobbyConnectionAndDisplaySupport.integerArrayState0111;
              integerArrayLocal11 = integerArrayLocal13;
              integerArrayLocal8 = integerArrayLocal11;
              integerArrayLocal16 = integerArrayLocal8;
              integerArrayLocal15 = LoginAndBoardViewState.mixedSupport033State0001.integerArrayState0042;
              integerLocal9 = 0;
              integerLocal17 = integerLocal9;
              while (integerLocal9 < 8) {
                integerArrayLocal8[integerLocal9] = PlayerBoardUpdateQueue.bitwiseAnd(integerArrayLocal13[integerLocal9], ~integerArrayLocal15[integerLocal9]);
                integerLocal9++;
              }
              VerticalScrollPane.booleanState0123 = true;
              LoginAndBoardViewState.mixedSupport033State0001 = null;
            }
          }
          if (!MarkerSliderPainter.booleanState0153) {
            if (null == BirthDateChatEnableForm.mixedSupport113State0001) {
              BirthDateChatEnableForm.mixedSupport113State0001 = ClientNoticeAndOverlaySupport.requestLevelProgressState(1, 5, 0, 107);
            }
            if (BirthDateChatEnableForm.mixedSupport113State0001.booleanState0168) {
              integerLocal3 = BirthDateChatEnableForm.mixedSupport113State0001.integerArrayState0202[0];
              BirthDateChatEnableForm.mixedSupport113State0001 = null;
              MarkerSliderPainter.booleanState0153 = true;
              if (DropTargetWidgetContainer.integerState0319 < integerLocal3) {
                DropTargetWidgetContainer.integerState0319 = integerLocal3;
              }
            }
          }
          if (integerArgument1 > -59) {
            DisplayMode.showProgressConfirmationOrContinue(true, 110);
          }
          if (VerticalScrollPane.booleanState0123 &&
            MarkerSliderPainter.booleanState0153) {
            MenuEffectsAndRankingRequests.settleLobbyAccountDialogs((byte) -125);
            return;
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal18) {
          caughtExceptionLocal1 = caughtParameterLocal18;
          runtimeExceptionLocal4 = caughtExceptionLocal1;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal4), "dc.D(" + integerArgument1 + ')');
        }
    }

    public static void clearStaticReferences(boolean booleanArgument1) {
        if (!booleanArgument1) {
          return;
        }
        stringState0106 = null;
        stringState0104 = null;
        mixedSupport006State0001 = null;
        validationStatusState0001 = null;
        stringState0105 = null;
        stringState0103 = null;
    }

    static {
        stringState0103 = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled.";
        stringState0104 = "Shortcut Reference";
        booleanState0025 = false;
        stringState0105 = "You cannot chat to <%0> because <%0> is offline in your friend list.";
        validationStatusState0001 = new ValidationStatus();
        stringState0106 = "You have withdrawn your request to join.";
    }
}
