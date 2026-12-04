/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StandardContentDialog extends ContentTransitionDialog {
    static String stringState0422;
    static String[] stringArrayState0030;
    static ResourceArchive resourceArchiveState0015;
    static String stringState0423;
    static ResourceArchive resourceArchiveState0016;
    static RgbSprite[] rgbSpriteArrayState0021;
    static String stringState0424;
    static GameConnectionStage mixedSupport132State0009;
    static boolean booleanState0134;
    static String stringState0425;
    static String stringState0426;

    final void replaceContent(UiComponent uiComponentArgument1, byte byteArgument2) {
        try {
          super.replaceContent(uiComponentArgument1, (byte) 31);
          if (byteArgument2 < 10) {
            StandardContentDialog.isOfflineMode(39);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "ph.T(" + (uiComponentArgument1 != null ? "{...}" : "null") + ',' + byteArgument2 + ')');
        }
    }

    final static boolean isOfflineMode(int integerArgument1) {
        if (integerArgument1 != -30146) {
          StandardContentDialog.updateLobbyPanelLayoutAndInput(false, -84, 71, true, false, false, false, -53, -127, 124);
          return ClientTextAndPackedDataSupport.booleanState0194;
        }
        return ClientTextAndPackedDataSupport.booleanState0194;
    }

    StandardContentDialog(ModalDialogHost uiComponentPart016Argument1, UiComponent uiComponentArgument2) {
        super(uiComponentPart016Argument1, uiComponentArgument2, 33, 20, 30);
    }

    public static void clearStaticReferences(byte byteArgument1) {
        stringState0422 = null;
        resourceArchiveState0015 = null;
        stringState0426 = null;
        stringState0425 = null;
        mixedSupport132State0009 = null;
        resourceArchiveState0016 = null;
        stringArrayState0030 = null;
        int integerLocal1 = -79 / ((-72 - byteArgument1) / 41);
        rgbSpriteArrayState0021 = null;
        stringState0423 = null;
        stringState0424 = null;
    }

    final static void updateChatComposerForLobby(int integerArgument1, int integerArgument2, boolean booleanArgument3, boolean booleanArgument4) {
        LobbyOptionAndOverlaySupport.updateLobbyChatComposer(integerArgument1, true, booleanArgument4, integerArgument2);
        if (booleanArgument3) {
          stringState0425 = (String) null;
        }
    }

    final static void updateLobbyPanelLayoutAndInput(boolean booleanArgument1, int integerArgument2, int integerArgument3, boolean booleanArgument4, boolean booleanArgument5, boolean booleanArgument6, boolean booleanArgument7, int integerArgument8, int integerArgument9, int integerArgument10) {
        int integerLocal1;
        integerLocal1 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        if (booleanArgument6) {
          PopupLayoutAndChatInputSupport.integerState0857 = RichTextLayout.integerState0162;
          LobbyPanelTransitions.advanceLobbyPanelTransitions(booleanArgument6, -1843);
          if (integerArgument8 > ~GuestPlayConfirmationForm.integerState0437) {
            QuickChatParameterKind.updateLobbyBrowserControls(booleanArgument5, integerArgument10, booleanArgument6, (byte) -8);
          }
          MatchOptionsAndSpecialTileArt.sceneWidgetState0117.integerState0916 = 1;
          MatchOptionsAndSpecialTileArt.sceneWidgetState0117.integerState0893 = ClientPlatformUtilities.sceneWidgetState0028.integerState0893;
          if (DelayedInboundPacket.integerState0064 > 0) {
            VertexMesh.updateMatchmakingSearchPanel(integerArgument10, booleanArgument5, booleanArgument6, 48);
          }
          if (0 < MatchOptionsAndSpecialTileArt.integerState0778) {
            LobbyMatchSetupSupport.updateLobbyMatchSetup(0, booleanArgument7, booleanArgument5, booleanArgument6, integerArgument10);
          }
          if (NanoFrameTimer.booleanState0028 &&
            AccountValidationResult.sceneWidgetPart013State0001.integerState0840 <= AccountValidationResult.sceneWidgetPart013State0001.integerState0843) {
            AbstractSprite.sceneWidgetState0039.booleanState0212 = false;
            GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.stringState0598 = StartupArchiveLoadQueue.stringState0066;
            ProgressMessageDialog.resetWidgetVerticalLayout(GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0090, true);
          } else {
            AbstractSprite.sceneWidgetState0039.booleanState0212 = true;
            GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.stringState0598 = null;
            MultiplayerRankingTable.updateLobbyPlayerRows(integerArgument2, -17339, integerArgument10, GameMenuOption.sceneWidgetPart008State0002, booleanArgument1);
          }
        } else {
          if (AccountCreationResultPanel.integerState0934 == SoftwareRaster.integerState0285 &&
            GameplayControls.integerState0859 == SoftwareRaster.integerState0284) {
            if (!booleanArgument6) {
              PopupLayoutAndChatInputSupport.integerState0857 = (-640 + AccountCreationResultPanel.integerState0934) / 2;
              LobbyPanelTransitions.advanceLobbyPanelTransitions(booleanArgument6, -1843);
              if (integerArgument8 > ~GuestPlayConfirmationForm.integerState0437) {
                QuickChatParameterKind.updateLobbyBrowserControls(booleanArgument5, integerArgument10, booleanArgument6, (byte) -8);
              }
              MatchOptionsAndSpecialTileArt.sceneWidgetState0117.integerState0916 = 1;
              MatchOptionsAndSpecialTileArt.sceneWidgetState0117.integerState0893 = ClientPlatformUtilities.sceneWidgetState0028.integerState0893;
              if (DelayedInboundPacket.integerState0064 > 0) {
                VertexMesh.updateMatchmakingSearchPanel(integerArgument10, booleanArgument5, booleanArgument6, 48);
              }
              if (0 < MatchOptionsAndSpecialTileArt.integerState0778) {
                LobbyMatchSetupSupport.updateLobbyMatchSetup(0, booleanArgument7, booleanArgument5, booleanArgument6, integerArgument10);
              }
              if (NanoFrameTimer.booleanState0028 &&
                AccountValidationResult.sceneWidgetPart013State0001.integerState0840 <= AccountValidationResult.sceneWidgetPart013State0001.integerState0843) {
                AbstractSprite.sceneWidgetState0039.booleanState0212 = false;
                GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.stringState0598 = StartupArchiveLoadQueue.stringState0066;
                ProgressMessageDialog.resetWidgetVerticalLayout(GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0090, true);
              } else {
                AbstractSprite.sceneWidgetState0039.booleanState0212 = true;
                GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.stringState0598 = null;
                MultiplayerRankingTable.updateLobbyPlayerRows(integerArgument2, -17339, integerArgument10, GameMenuOption.sceneWidgetPart008State0002, booleanArgument1);
              }
            } else {
              PopupLayoutAndChatInputSupport.integerState0857 = RichTextLayout.integerState0162;
              LobbyPanelTransitions.advanceLobbyPanelTransitions(booleanArgument6, -1843);
              if (integerArgument8 > ~GuestPlayConfirmationForm.integerState0437) {
                QuickChatParameterKind.updateLobbyBrowserControls(booleanArgument5, integerArgument10, booleanArgument6, (byte) -8);
              }
              MatchOptionsAndSpecialTileArt.sceneWidgetState0117.integerState0916 = 1;
              MatchOptionsAndSpecialTileArt.sceneWidgetState0117.integerState0893 = ClientPlatformUtilities.sceneWidgetState0028.integerState0893;
              if (DelayedInboundPacket.integerState0064 > 0) {
                VertexMesh.updateMatchmakingSearchPanel(integerArgument10, booleanArgument5, booleanArgument6, 48);
              }
              if (0 < MatchOptionsAndSpecialTileArt.integerState0778) {
                LobbyMatchSetupSupport.updateLobbyMatchSetup(0, booleanArgument7, booleanArgument5, booleanArgument6, integerArgument10);
              }
              if (NanoFrameTimer.booleanState0028 &&
                AccountValidationResult.sceneWidgetPart013State0001.integerState0840 <= AccountValidationResult.sceneWidgetPart013State0001.integerState0843) {
                AbstractSprite.sceneWidgetState0039.booleanState0212 = false;
                GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.stringState0598 = StartupArchiveLoadQueue.stringState0066;
                ProgressMessageDialog.resetWidgetVerticalLayout(GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0090, true);
              } else {
                AbstractSprite.sceneWidgetState0039.booleanState0212 = true;
                GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.stringState0598 = null;
                MultiplayerRankingTable.updateLobbyPlayerRows(integerArgument2, -17339, integerArgument10, GameMenuOption.sceneWidgetPart008State0002, booleanArgument1);
              }
            }
            DekoBlokoClient.updateLobbyRoomRows(integerArgument2, integerArgument3, booleanArgument1, integerArgument9, booleanArgument4, integerArgument10, (byte) -119);
            MultiplayerRankingTable.updateLobbyPlayerRows(integerArgument2, -17339, integerArgument10, ValidationStatus.sceneWidgetPart008State0006, booleanArgument1);
            ArrayWidgetContainer.integerState0552 = ArrayWidgetContainer.integerState0552 + 1;
            return;
          }
          if (SoftwareRaster.integerState0284 == CachedArchiveSource.framebufferState0001.integerState0191 &&
            CachedArchiveSource.framebufferState0001.integerState0190 == SoftwareRaster.integerState0285) {
            if (AccountValidationResult.sceneWidgetPart013State0001 == null) {
              if (ValidationStatusIcon.sceneWidgetPart013State0002 != null) {
                BirthDateInput.layoutLobbyRoomAndChatPanels(true, -2);
                if (booleanArgument6) {
                  PopupLayoutAndChatInputSupport.integerState0857 = RichTextLayout.integerState0162;
                } else {
                  PopupLayoutAndChatInputSupport.integerState0857 = (-640 + AccountCreationResultPanel.integerState0934) / 2;
                }
                LobbyPanelTransitions.advanceLobbyPanelTransitions(booleanArgument6, -1843);
                if (integerArgument8 > ~GuestPlayConfirmationForm.integerState0437) {
                  QuickChatParameterKind.updateLobbyBrowserControls(booleanArgument5, integerArgument10, booleanArgument6, (byte) -8);
                }
                MatchOptionsAndSpecialTileArt.sceneWidgetState0117.integerState0916 = 1;
                MatchOptionsAndSpecialTileArt.sceneWidgetState0117.integerState0893 = ClientPlatformUtilities.sceneWidgetState0028.integerState0893;
                if (DelayedInboundPacket.integerState0064 > 0) {
                  VertexMesh.updateMatchmakingSearchPanel(integerArgument10, booleanArgument5, booleanArgument6, 48);
                }
                if (0 < MatchOptionsAndSpecialTileArt.integerState0778) {
                  LobbyMatchSetupSupport.updateLobbyMatchSetup(0, booleanArgument7, booleanArgument5, booleanArgument6, integerArgument10);
                }
                if (NanoFrameTimer.booleanState0028 &&
                  AccountValidationResult.sceneWidgetPart013State0001.integerState0840 <= AccountValidationResult.sceneWidgetPart013State0001.integerState0843) {
                  AbstractSprite.sceneWidgetState0039.booleanState0212 = false;
                  GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.stringState0598 = StartupArchiveLoadQueue.stringState0066;
                  ProgressMessageDialog.resetWidgetVerticalLayout(GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0090, true);
                } else {
                  AbstractSprite.sceneWidgetState0039.booleanState0212 = true;
                  GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.stringState0598 = null;
                  MultiplayerRankingTable.updateLobbyPlayerRows(integerArgument2, -17339, integerArgument10, GameMenuOption.sceneWidgetPart008State0002, booleanArgument1);
                }
                DekoBlokoClient.updateLobbyRoomRows(integerArgument2, integerArgument3, booleanArgument1, integerArgument9, booleanArgument4, integerArgument10, (byte) -119);
                MultiplayerRankingTable.updateLobbyPlayerRows(integerArgument2, -17339, integerArgument10, ValidationStatus.sceneWidgetPart008State0006, booleanArgument1);
                ArrayWidgetContainer.integerState0552 = ArrayWidgetContainer.integerState0552 + 1;
                return;
              }
              BirthDateChatEnableForm.layoutLobbyPanels(5);
            } else {
              BirthDateInput.layoutLobbyRoomAndChatPanels(false, -2);
            }
          }
          if (!booleanArgument6) {
            PopupLayoutAndChatInputSupport.integerState0857 = (-640 + AccountCreationResultPanel.integerState0934) / 2;
            LobbyPanelTransitions.advanceLobbyPanelTransitions(booleanArgument6, -1843);
            if (integerArgument8 > ~GuestPlayConfirmationForm.integerState0437) {
              QuickChatParameterKind.updateLobbyBrowserControls(booleanArgument5, integerArgument10, booleanArgument6, (byte) -8);
            }
            MatchOptionsAndSpecialTileArt.sceneWidgetState0117.integerState0916 = 1;
            MatchOptionsAndSpecialTileArt.sceneWidgetState0117.integerState0893 = ClientPlatformUtilities.sceneWidgetState0028.integerState0893;
            if (DelayedInboundPacket.integerState0064 > 0) {
              VertexMesh.updateMatchmakingSearchPanel(integerArgument10, booleanArgument5, booleanArgument6, 48);
            }
            if (0 < MatchOptionsAndSpecialTileArt.integerState0778) {
              LobbyMatchSetupSupport.updateLobbyMatchSetup(0, booleanArgument7, booleanArgument5, booleanArgument6, integerArgument10);
            }
            if (NanoFrameTimer.booleanState0028 &&
              AccountValidationResult.sceneWidgetPart013State0001.integerState0840 <= AccountValidationResult.sceneWidgetPart013State0001.integerState0843) {
              AbstractSprite.sceneWidgetState0039.booleanState0212 = false;
              GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.stringState0598 = StartupArchiveLoadQueue.stringState0066;
              ProgressMessageDialog.resetWidgetVerticalLayout(GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0090, true);
            } else {
              AbstractSprite.sceneWidgetState0039.booleanState0212 = true;
              GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.stringState0598 = null;
              MultiplayerRankingTable.updateLobbyPlayerRows(integerArgument2, -17339, integerArgument10, GameMenuOption.sceneWidgetPart008State0002, booleanArgument1);
            }
          } else {
            PopupLayoutAndChatInputSupport.integerState0857 = RichTextLayout.integerState0162;
            LobbyPanelTransitions.advanceLobbyPanelTransitions(booleanArgument6, -1843);
            if (integerArgument8 > ~GuestPlayConfirmationForm.integerState0437) {
              QuickChatParameterKind.updateLobbyBrowserControls(booleanArgument5, integerArgument10, booleanArgument6, (byte) -8);
              MatchOptionsAndSpecialTileArt.sceneWidgetState0117.integerState0916 = 1;
              MatchOptionsAndSpecialTileArt.sceneWidgetState0117.integerState0893 = ClientPlatformUtilities.sceneWidgetState0028.integerState0893;
              if (DelayedInboundPacket.integerState0064 > 0) {
                VertexMesh.updateMatchmakingSearchPanel(integerArgument10, booleanArgument5, booleanArgument6, 48);
              }
              if (0 < MatchOptionsAndSpecialTileArt.integerState0778) {
                LobbyMatchSetupSupport.updateLobbyMatchSetup(0, booleanArgument7, booleanArgument5, booleanArgument6, integerArgument10);
              }
              if (NanoFrameTimer.booleanState0028 &&
                AccountValidationResult.sceneWidgetPart013State0001.integerState0840 <= AccountValidationResult.sceneWidgetPart013State0001.integerState0843) {
                AbstractSprite.sceneWidgetState0039.booleanState0212 = false;
                GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.stringState0598 = StartupArchiveLoadQueue.stringState0066;
                ProgressMessageDialog.resetWidgetVerticalLayout(GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0090, true);
              } else {
                AbstractSprite.sceneWidgetState0039.booleanState0212 = true;
                GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.stringState0598 = null;
                MultiplayerRankingTable.updateLobbyPlayerRows(integerArgument2, -17339, integerArgument10, GameMenuOption.sceneWidgetPart008State0002, booleanArgument1);
              }
            } else {
              MatchOptionsAndSpecialTileArt.sceneWidgetState0117.integerState0916 = 1;
              MatchOptionsAndSpecialTileArt.sceneWidgetState0117.integerState0893 = ClientPlatformUtilities.sceneWidgetState0028.integerState0893;
              if (DelayedInboundPacket.integerState0064 > 0) {
                VertexMesh.updateMatchmakingSearchPanel(integerArgument10, booleanArgument5, booleanArgument6, 48);
              }
              if (0 < MatchOptionsAndSpecialTileArt.integerState0778) {
                LobbyMatchSetupSupport.updateLobbyMatchSetup(0, booleanArgument7, booleanArgument5, booleanArgument6, integerArgument10);
              }
              if (!NanoFrameTimer.booleanState0028) {
                AbstractSprite.sceneWidgetState0039.booleanState0212 = true;
                GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.stringState0598 = null;
                MultiplayerRankingTable.updateLobbyPlayerRows(integerArgument2, -17339, integerArgument10, GameMenuOption.sceneWidgetPart008State0002, booleanArgument1);
              } else {
                if (AccountValidationResult.sceneWidgetPart013State0001.integerState0840 <= AccountValidationResult.sceneWidgetPart013State0001.integerState0843) {
                  AbstractSprite.sceneWidgetState0039.booleanState0212 = false;
                  GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.stringState0598 = StartupArchiveLoadQueue.stringState0066;
                  ProgressMessageDialog.resetWidgetVerticalLayout(GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0090, true);
                } else {
                  AbstractSprite.sceneWidgetState0039.booleanState0212 = true;
                  GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.stringState0598 = null;
                  MultiplayerRankingTable.updateLobbyPlayerRows(integerArgument2, -17339, integerArgument10, GameMenuOption.sceneWidgetPart008State0002, booleanArgument1);
                }
              }
            }
          }
        }
        DekoBlokoClient.updateLobbyRoomRows(integerArgument2, integerArgument3, booleanArgument1, integerArgument9, booleanArgument4, integerArgument10, (byte) -119);
        MultiplayerRankingTable.updateLobbyPlayerRows(integerArgument2, -17339, integerArgument10, ValidationStatus.sceneWidgetPart008State0006, booleanArgument1);
        ArrayWidgetContainer.integerState0552 = ArrayWidgetContainer.integerState0552 + 1;
    }

    static {
        stringState0423 = "To report a player, click on the most suitable option from the Rules of Conduct. Please do not abuse this form.";
        stringState0422 = "<%0> is already on your ignore list.";
        booleanState0134 = false;
        stringState0424 = "\"I think it's shaping up quite nicely!\" - Ian T";
        stringState0425 = "Deko Bloko";
        stringState0426 = "No adverts";
    }
}
