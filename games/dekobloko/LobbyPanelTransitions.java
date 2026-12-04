/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyPanelTransitions {
    static java.awt.Frame frameState0001;
    static SecondaryNodeHashTable secondaryNodeHashTableState0001;
    static int integerState0277;
    static String stringState0233;
    static RgbSprite rgbSpriteState0019;

    final static void advanceLobbyPanelTransitions(boolean booleanArgument1, int integerArgument2) {
        RuntimeException caughtExceptionLocal1 = null;
        RuntimeException runtimeExceptionLocal2 = null;
        int integerLocal3 = 0;
        integerLocal3 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (booleanArgument1 ||
            null == AccountValidationResult.sceneWidgetPart013State0001) {
            NanoFrameTimer.booleanState0028 = false;
          }
          if (booleanArgument1) {
            if (0 < GuestPlayConfirmationForm.integerState0437) {
              GuestPlayConfirmationForm.integerState0437 = GuestPlayConfirmationForm.integerState0437 - 1;
            } else {
              if (DelayedInboundPacket.integerState0064 > 0) {
                DelayedInboundPacket.integerState0064 = DelayedInboundPacket.integerState0064 - 1;
              } else {
                if (MatchOptionsAndSpecialTileArt.integerState0778 > 0) {
                  MatchOptionsAndSpecialTileArt.integerState0778 = MatchOptionsAndSpecialTileArt.integerState0778 - 1;
                }
              }
            }
          } else {
            if (null == AccountValidationResult.sceneWidgetPart013State0001) {
              if (null == ValidationStatusIcon.sceneWidgetPart013State0002) {
                NanoFrameTimer.booleanState0028 = false;
                if (DelayedInboundPacket.integerState0064 > 0) {
                  DelayedInboundPacket.integerState0064 = DelayedInboundPacket.integerState0064 - 1;
                } else {
                  if (MatchOptionsAndSpecialTileArt.integerState0778 > 0) {
                    MatchOptionsAndSpecialTileArt.integerState0778 = MatchOptionsAndSpecialTileArt.integerState0778 - 1;
                  } else {
                    if (CheckboxWidget.integerState0149 > GuestPlayConfirmationForm.integerState0437) {
                      if (GuestPlayConfirmationForm.integerState0437 == 0) {
                        LobbyPlayerRow.initializeLobbyGameListTabs((byte) -40);
                      }
                      GuestPlayConfirmationForm.integerState0437 = GuestPlayConfirmationForm.integerState0437 + 1;
                    }
                  }
                }
              } else {
                if (GuestPlayConfirmationForm.integerState0437 > 0) {
                  GuestPlayConfirmationForm.integerState0437 = GuestPlayConfirmationForm.integerState0437 - 1;
                } else {
                  if (MatchOptionsAndSpecialTileArt.integerState0778 > 0) {
                    MatchOptionsAndSpecialTileArt.integerState0778 = MatchOptionsAndSpecialTileArt.integerState0778 - 1;
                  } else {
                    if (CheckboxWidget.integerState0149 > DelayedInboundPacket.integerState0064) {
                      if (0 == DelayedInboundPacket.integerState0064) {
                        AbuseReportPanel.buildInGameSocialPanels(integerArgument2 + 1843, true);
                      }
                      DelayedInboundPacket.integerState0064 = DelayedInboundPacket.integerState0064 + 1;
                    }
                  }
                }
              }
            } else {
              if (0 < GuestPlayConfirmationForm.integerState0437) {
                GuestPlayConfirmationForm.integerState0437 = GuestPlayConfirmationForm.integerState0437 - 1;
              } else {
                if (0 < DelayedInboundPacket.integerState0064) {
                  DelayedInboundPacket.integerState0064 = DelayedInboundPacket.integerState0064 - 1;
                } else {
                  if (MatchOptionsAndSpecialTileArt.integerState0778 < CheckboxWidget.integerState0149) {
                    if (MatchOptionsAndSpecialTileArt.integerState0778 == 0) {
                      AbuseReportPanel.buildInGameSocialPanels(0, false);
                    }
                    MatchOptionsAndSpecialTileArt.integerState0778 = MatchOptionsAndSpecialTileArt.integerState0778 + 1;
                  }
                }
              }
            }
          }
          if (integerArgument2 == -1843) {
            return;
          }
          integerState0277 = -111;
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal4) {
          caughtExceptionLocal1 = caughtParameterLocal4;
          runtimeExceptionLocal2 = caughtExceptionLocal1;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal2), "hg.B(" + booleanArgument1 + ',' + integerArgument2 + ')');
        }
    }

    final static void queueDepthSortedTileSprite(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4, int integerArgument5, int integerArgument6) {
        int integerLocal1 = 0;
        int integerLocal2 = 0;
        int integerLocal3 = 0;
        int integerLocal4 = 0;
        int integerLocal5 = 0;
        int integerLocal6 = 0;
        RuntimeException caughtExceptionLocal7 = null;
        int integerLocal8 = 0;
        RuntimeException runtimeExceptionLocal9 = null;
        int[] integerArrayLocal10 = null;
        int integerLocal11 = 0;
        integerLocal11 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (integerArgument1 < 59) {
            LobbyPanelTransitions.advanceLobbyPanelTransitions(true, -112);
          }
          if (null == AppletNavigationContext.integerArrayState0052 ||
            !(AppletNavigationContext.integerArrayState0052.length > PasswordValidator.integerState0774)) {
            integerLocal8 = PasswordValidator.integerState0774 * 2;
            if (integerLocal8 == 0) {
              integerLocal8 = 80;
            }
            integerArrayLocal10 = new int[integerLocal8];
            for (integerLocal1 = 0; PasswordValidator.integerState0774 > integerLocal1; integerLocal1++) {
              integerArrayLocal10[integerLocal1] = AppletNavigationContext.integerArrayState0052[integerLocal1];
            }
            AppletNavigationContext.integerArrayState0052 = integerArrayLocal10;
          }
          integerLocal2 = PasswordValidator.integerState0774;
          PasswordValidator.integerState0774 = PasswordValidator.integerState0774 + 1;
          AppletNavigationContext.integerArrayState0052[integerLocal2] = integerArgument3;
          integerLocal3 = PasswordValidator.integerState0774;
          PasswordValidator.integerState0774 = PasswordValidator.integerState0774 + 1;
          AppletNavigationContext.integerArrayState0052[integerLocal3] = integerArgument2;
          integerLocal4 = PasswordValidator.integerState0774;
          PasswordValidator.integerState0774 = PasswordValidator.integerState0774 + 1;
          AppletNavigationContext.integerArrayState0052[integerLocal4] = integerArgument6;
          integerLocal5 = PasswordValidator.integerState0774;
          PasswordValidator.integerState0774 = PasswordValidator.integerState0774 + 1;
          AppletNavigationContext.integerArrayState0052[integerLocal5] = integerArgument5;
          integerLocal6 = PasswordValidator.integerState0774;
          PasswordValidator.integerState0774 = PasswordValidator.integerState0774 + 1;
          AppletNavigationContext.integerArrayState0052[integerLocal6] = integerArgument4;
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal12) {
          caughtExceptionLocal7 = caughtParameterLocal12;
          runtimeExceptionLocal9 = caughtExceptionLocal7;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal9), "hg.C(" + integerArgument1 + ',' + integerArgument2 + ',' + integerArgument3 + ',' + integerArgument4 + ',' + integerArgument5 + ',' + integerArgument6 + ')');
        }
    }

    public static void clearStaticReferences(byte byteArgument1) {
        secondaryNodeHashTableState0001 = null;
        if (byteArgument1 <= 87) {
          return;
        }
        try {
          stringState0233 = null;
          frameState0001 = null;
          rgbSpriteState0019 = null;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "hg.A(" + byteArgument1 + ')');
        }
    }

    static {
        stringState0233 = "Activating Special Items";
    }
}
