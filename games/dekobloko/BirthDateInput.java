/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class BirthDateInput extends ComponentContainer implements FieldValidatorProvider {
    private BirthDateValidator inputAdapter002State0001;
    static ResourceArchive resourceArchiveState0024;
    static boolean booleanState0198;
    static int[] integerArrayState0238;
    static String[] stringArrayState0051;
    static int integerState0835;
    static String stringState0580;
    static String stringState0581;

    abstract int getDayOfMonth(int integerArgument1);

    public static void clearStaticReferences(int integerArgument1) {
        integerArrayState0238 = null;
        stringArrayState0051 = null;
        resourceArchiveState0024 = null;
        if (integerArgument1 > -17) {
          BirthDateInput.clearStaticReferences(-12);
        }
        stringState0580 = null;
        stringState0581 = null;
    }

    abstract boolean hasMissingDateFields(int integerArgument1);

    final static void resetLoginPanel(byte byteArgument1) {
        if (byteArgument1 != 105) {
          booleanState0198 = true;
        }
        String stringLocal1 = (String) null;
        BirthDateValidator.replaceAccountContentWithLoginForm("", -99, (String) null);
    }

    public final FieldValidator getFieldValidator(int integerArgument1) {
        if (integerArgument1 > -86) {
          BirthDateInput.clearStaticReferences(-30);
        }
        return (FieldValidator) ((Object) this.inputAdapter002State0001);
    }

    abstract int getYear(byte byteArgument1);

    void attachDateValidator(byte byteArgument1, BirthDateValidator inputAdapter002Argument2) {
        try {
          if (byteArgument1 < 74) {
            resourceArchiveState0024 = (ResourceArchive) null;
          }
          this.inputAdapter002State0001 = inputAdapter002Argument2;
          this.inputAdapter002State0001.uiComponentPart032State0001 = this;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "vb.H(" + byteArgument1 + ',' + (inputAdapter002Argument2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void layoutLobbyRoomAndChatPanels(boolean booleanArgument1, int integerArgument2) {
        int integerLocal1 = 0;
        int integerLocal2 = 0;
        int stackIntegerLocal3 = 0;
        SceneWidget stackSceneWidgetLocal4 = null;
        int stackIntegerLocal5 = 0;
        int stackIntegerLocal6 = 0;
        int stackIntegerLocal7 = 0;
        RuntimeException caughtExceptionLocal8 = null;
        int integerLocal9 = 0;
        RuntimeException runtimeExceptionLocal10 = null;
        int integerLocal11 = 0;
        int integerLocal12 = 0;
        int integerLocal13 = 0;
        int integerLocal14 = 0;
        int integerLocal15 = 0;
        SceneWidget sceneWidgetLocal16 = null;
        IconLabelWidget sceneWidgetPart009Local17 = null;
        int integerLocal18 = 0;
        int integerLocal19 = 0;
        IconLabelWidget sceneWidgetPart009Local20 = null;
        int integerLocal21 = 0;
        int integerLocal22 = 0;
        SceneWidget sceneWidgetLocal23 = null;
        SceneWidget sceneWidgetLocal24 = null;
        integerLocal22 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          AccountCreationResultPanel.integerState0934 = SoftwareRaster.integerState0285;
          GameplayControls.integerState0859 = SoftwareRaster.integerState0284;
          if (!booleanArgument1) {
            stackIntegerLocal3 = MatchOptionsAndSpecialTileArt.integerState0778;
          } else {
            stackIntegerLocal3 = DelayedInboundPacket.integerState0064;
          }
          BirthDateValidator.layoutSlidingLobbyRoomPanels(stackIntegerLocal3, 97);
          PcmResampler.mixedSupport006State0002.layoutLobbySocialTabs(-42 + IsaacRandom.sceneWidgetState0023.integerState0915, IsaacRandom.sceneWidgetState0023.integerState0896, 0, integerArgument2 + 117, 0);
          LoginPanel.sceneWidgetState0048.setBoundsAndResetScroll(AnimatedTextPopup.sceneWidgetState0056.integerState0896, integerArgument2 ^ -2, 0, ComponentContainer.integerState0377, 0);
          stackSceneWidgetLocal4 = ReflectionCheckRequest.sceneWidgetState0070;
          stackIntegerLocal5 = AnimatedTextPopup.sceneWidgetState0056.integerState0896;
          if (!ChatHistoryAndReportState.booleanState0133) {
            stackIntegerLocal6 = 0;
          } else {
            stackIntegerLocal6 = 2 + (40 + PopupLayoutAndChatInputSupport.integerState0855 + 2);
          }
          ((SceneWidget) (Object) stackSceneWidgetLocal4).setBoundsAndResetScroll(stackIntegerLocal5 - stackIntegerLocal6, 0, 2 + ComponentContainer.integerState0377, 18, 0);
          RichTextLayout.sceneWidgetState0020.setBoundsAndResetScroll(42 + PopupLayoutAndChatInputSupport.integerState0855, 0, ComponentContainer.integerState0377 - integerArgument2, 18, -40 + (-2 + AnimatedTextPopup.sceneWidgetState0056.integerState0896 - PopupLayoutAndChatInputSupport.integerState0855));
          ValidationStatus.sceneWidgetPart008State0006.setScrollPaneBounds(6, ComponentContainer.integerState0377 + 22, PopupLayoutAndChatInputSupport.integerState0855, 0, -2 + (-ComponentContainer.integerState0377 + AnimatedTextPopup.sceneWidgetState0056.integerState0915) - 20, AnimatedTextPopup.sceneWidgetState0056.integerState0896, 2);
          ComponentDecorator.sceneWidgetState0078.setBoundsAndResetScroll(IsaacRandom.sceneWidgetState0023.integerState0896, 0, -40 + IsaacRandom.sceneWidgetState0023.integerState0915, 40, 0);
          UiTextAndColourSupport.sceneWidgetState0033.setBoundsAndResetScroll(AsyncUrlDownload.sceneWidgetState0093.integerState0896, 0, 0, 30, 0);
          QuickChatParameterKind.sceneWidgetState0102.setBoundsAndResetScroll(AsyncUrlDownload.sceneWidgetState0093.integerState0896, 0, 30, -2 + AsyncUrlDownload.sceneWidgetState0093.integerState0915 - 70, 0);
          integerLocal9 = LobbyConnectionAndDisplaySupport.integerState0336 + 3;
          if (MarkerSliderWidget.integerArrayState0014.length < 2) {
            integerLocal9--;
          }
          if (booleanArgument1) {
            integerLocal9--;
          }
          integerLocal11 = (-10 + (-5 + (QuickChatParameterKind.sceneWidgetState0102.integerState0915 - 5) + 2 + (integerLocal9 + 1) / 2)) / (1 + integerLocal9) - 2;
          if (integerLocal11 > 30) {
            integerLocal11 = 30;
          }
          integerLocal12 = -((2 + integerLocal11) * integerLocal9) - 5 + QuickChatParameterKind.sceneWidgetState0102.integerState0915 - 5;
          if (integerLocal12 > 40) {
            integerLocal12 = 40;
          }
          AccountAndLobbyLabels.sceneWidgetState0075.setBoundsAndResetScroll(-5 + QuickChatParameterKind.sceneWidgetState0102.integerState0896 - 5, 0, 5, integerLocal12, 5);
          integerLocal13 = integerLocal12 + 5 + 2;
          for (integerLocal1 = 0; integerLocal1 < 4 + LobbyConnectionAndDisplaySupport.integerState0336; integerLocal1++) {
            if ((1 != integerLocal1 ||
              !(MarkerSliderWidget.integerArrayState0014.length < 2)) && (3 != integerLocal1 ||
              !(AbuseReportPanel.integerState0506 <= 1))) {
              if (!booleanArgument1 &&
                integerLocal1 == 3) {
                sceneWidgetLocal24 = GameConnectionStage.sceneWidgetArrayState0008[integerLocal1];
                GameConnectionStage.sceneWidgetArrayState0008[integerLocal1].integerState0915 = 0;
                sceneWidgetLocal24.integerState0896 = 0;
                for (integerLocal15 = 0; AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1].length > integerLocal15; integerLocal15++) {
                  if (AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1][integerLocal15] != null) {
                    sceneWidgetPart009Local17 = AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1][integerLocal15];
                    AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1][integerLocal15].integerState0915 = 0;
                    sceneWidgetPart009Local17.integerState0896 = 0;
                  }
                }
              } else if (booleanArgument1 &&
                integerLocal1 == 0) {
                sceneWidgetLocal23 = GameConnectionStage.sceneWidgetArrayState0008[integerLocal1];
                GameConnectionStage.sceneWidgetArrayState0008[integerLocal1].integerState0915 = 0;
                sceneWidgetLocal23.integerState0896 = 0;
                for (integerLocal15 = 0; AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1].length > integerLocal15; integerLocal15++) {
                  if (AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1][integerLocal15] != null) {
                    sceneWidgetPart009Local17 = AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1][integerLocal15];
                    AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1][integerLocal15].integerState0915 = 0;
                    sceneWidgetPart009Local17.integerState0896 = 0;
                  }
                }
              } else {
                if (booleanArgument1) {
                  if (integerLocal1 >= 4) {
                    if (null != LobbyActionsAndArtworkSupport.booleanArrayState0003) {
                      stackIntegerLocal7 = (LobbyActionsAndArtworkSupport.booleanArrayState0003[-4 + integerLocal1]) ? 1 : 0;
                    } else {
                      stackIntegerLocal7 = 0;
                    }
                  } else {
                    stackIntegerLocal7 = 0;
                  }
                } else {
                  stackIntegerLocal7 = 0;
                }
                integerLocal14 = stackIntegerLocal7;
                if (integerLocal14 != 0) {
                  sceneWidgetLocal16 = GameConnectionStage.sceneWidgetArrayState0008[integerLocal1];
                  GameConnectionStage.sceneWidgetArrayState0008[integerLocal1].integerState0915 = 0;
                  sceneWidgetLocal16.integerState0896 = 0;
                  for (integerLocal18 = 0; AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1].length > integerLocal18; integerLocal18++) {
                    if (AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1][integerLocal18] != null) {
                      sceneWidgetPart009Local20 = AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1][integerLocal18];
                      AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1][integerLocal18].integerState0915 = 0;
                      sceneWidgetPart009Local20.integerState0896 = 0;
                    }
                  }
                } else {
                  GameConnectionStage.sceneWidgetArrayState0008[integerLocal1].setBoundsAndResetScroll(103, 0, integerLocal13, integerLocal11, 5);
                  integerLocal15 = 110;
                  if (!booleanArgument1) {
                    if (AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1][0] != null) {
                      sceneWidgetPart009Local17 = AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1][0];
                      AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1][0].integerState0915 = 0;
                      sceneWidgetPart009Local17.integerState0896 = 0;
                    }
                  } else {
                    AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1][0].setBoundsAndLayoutChildren(integerLocal11, 2, integerLocal15, integerLocal13, 38, LobbyConnectionAndDisplaySupport.integerState0335, 500);
                    integerLocal15 += 40;
                  }
                  integerLocal18 = 2 + (-integerLocal15 - 5) + AsyncUrlDownload.sceneWidgetState0093.integerState0896;
                  integerLocal19 = AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1].length - 1;
                  for (integerLocal2 = 0; integerLocal19 > integerLocal2; integerLocal2++) {
                    integerLocal21 = integerLocal18 * integerLocal2 / integerLocal19;
                    AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal1][integerLocal2 + 1].setBoundsAndLayoutChildren(integerLocal11, 2, integerLocal15 + integerLocal21, integerLocal13, -integerLocal21 + ((1 + integerLocal2) * integerLocal18 / integerLocal19 - 2), LobbyConnectionAndDisplaySupport.integerState0335, integerArgument2 + 502);
                  }
                  integerLocal13 = integerLocal13 + (2 + integerLocal11);
                }
              }
            }
          }
          LobbyMatchSetupSupport.sceneWidgetState0087.setBoundsAndResetScroll(360, integerArgument2 ^ -2, 10, -10 + (-120 + SoftwareRaster.integerState0284 - 14), SoftwareRaster.integerState0285 - 360 >> 1);
          FrameTimer.sceneWidgetState0054.setBoundsAndResetScroll(LobbyMatchSetupSupport.sceneWidgetState0087.integerState0896, 0, 0, 24, 0);
          MultiplayerRankingTable.sceneWidgetState0013.setBoundsAndResetScroll(LobbyMatchSetupSupport.sceneWidgetState0087.integerState0896, 0, 24, LobbyMatchSetupSupport.sceneWidgetState0087.integerState0915 - 24, 0);
          MultiplayerRankingTable.sceneWidgetState0013.rgbSpriteArrayState0033 = RichTextLayout.buildGradientNineSliceFrame(1, -20982, 3, MultiplayerRankingTable.sceneWidgetState0013.integerState0915, 8421504, 11579568);
          AbstractSprite.sceneWidgetState0039.setBoundsAndResetScroll(-10 + MultiplayerRankingTable.sceneWidgetState0013.integerState0896, 0, 5, -10 + MultiplayerRankingTable.sceneWidgetState0013.integerState0915 - 24 - 2, 5);
          GameSession.sceneWidgetState0099.setBoundsAndResetScroll(80, 0, -29 + MultiplayerRankingTable.sceneWidgetState0013.integerState0915, 24, (-80 + MultiplayerRankingTable.sceneWidgetState0013.integerState0896) / 2);
          DelayedInboundPacket.layoutLobbyGameList((byte) -81);
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal25) {
          caughtExceptionLocal8 = caughtParameterLocal25;
          runtimeExceptionLocal10 = caughtExceptionLocal8;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal10), "vb.G(" + booleanArgument1 + ',' + integerArgument2 + ')');
        }
    }

    BirthDateInput(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4, WidgetRenderer callbackContract004Argument5) {
        super(integerArgument1, integerArgument2, integerArgument3, integerArgument4, callbackContract004Argument5);
    }

    final static int integerPower(int integerArgument1, int integerArgument2, boolean booleanArgument3) {
        int integerLocal1 = 0;
        RuntimeException runtimeExceptionLocal2 = null;
        int integerLocal3 = 0;
        int stackIntegerLocal4 = 0;
        int stackIntegerLocal5 = 0;
        RuntimeException caughtExceptionLocal6 = null;
        integerLocal3 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          integerLocal1 = 1;
          if (booleanArgument3) {
            integerArrayState0238 = (int[]) null;
          }
          while (integerArgument2 > 1) {
            if ((1 & integerArgument2) != 0) {
              integerLocal1 = integerLocal1 * integerArgument1;
            }
            integerArgument1 = integerArgument1 * integerArgument1;
            integerArgument2 = integerArgument2 >> 1;
          }
          if (integerArgument2 != 1) {
            stackIntegerLocal5 = integerLocal1;
            return stackIntegerLocal5;
          }
          stackIntegerLocal4 = integerArgument1 * integerLocal1;
          return stackIntegerLocal4;
        } catch (java.lang.RuntimeException caughtParameterLocal7) {
          caughtExceptionLocal6 = caughtParameterLocal7;
          runtimeExceptionLocal2 = caughtExceptionLocal6;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal2), "vb.E(" + integerArgument1 + ',' + integerArgument2 + ',' + booleanArgument3 + ')');
        }
    }

    final static String buildCharacterFilledString(char characterArgument1, int integerArgument2, int integerArgument3) {
        int integerLocal1 = 0;
        int integerLocal2 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        char[] characterArrayLocal3 = new char[integerArgument2];
        char[] characterArrayLocal4 = characterArrayLocal3;
        if (integerArgument3 != -12681) {
          integerArrayState0238 = (int[]) null;
        }
        for (integerLocal1 = 0; integerLocal1 < integerArgument2; integerLocal1++) {
          characterArrayLocal3[integerLocal1] = characterArgument1;
        }
        return new String(characterArrayLocal3);
    }

    abstract int getZeroBasedMonth(boolean booleanArgument1);

    static {
        stringState0581 = "Show tutorial again";
        stringState0580 = "To Customer Support";
        integerArrayState0238 = new int[]{2, 1, 2, 3, 2, 10, 2, 10, 3, 5, 5, 1, 1, 2, 5, 2, 3, 10, 1, 2, 5, 3, 5, 5, 1, 1, 1, 1, 2, 2, 3};
    }
}
