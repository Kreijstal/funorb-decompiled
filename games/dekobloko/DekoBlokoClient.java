/*
 * Decompiled by CFR-JS 0.4.0.
 */
public final class DekoBlokoClient extends FunOrbClient {
    static byte[] byteArrayState0004;
    static RawSound rawSoundState0005;
    static String stringState0095;
    static String stringState0096;
    static RgbSprite[] rgbSpriteArrayState0006;
    static RgbSprite[] rgbSpriteArrayState0007;
    static String stringState0097;
    public static boolean obfuscationControl;

    private final void initializeAssetArchives(int integerArgument1) {
        RuntimeException caughtExceptionLocal1 = null;
        RuntimeException runtimeExceptionLocal2 = null;
        try {
          if (null != UsernameLoginCredentials.resourceArchiveState0027) {
            GameAssets.loadLocalizedGameTextResources(false, UsernameLoginCredentials.resourceArchiveState0027);
            UsernameLoginCredentials.resourceArchiveState0027 = null;
            NodeDeque.resetClientFrameTiming(true);
          }
          ClientNoticeAndTextTables.initializeStageAndMembershipLabels((byte) -81);
          MultiplayerRankingTable.resourceArchiveState0003 = VertexMesh.openGameResourceArchive(3, 21);
          BirthDateInput.resourceArchiveState0024 = VertexMesh.openGameResourceArchive(4, 44);
          EmailFormatValidator.resourceArchiveState0008 = VertexMesh.openGameResourceArchive(6, 39);
          ChatVisibilityAndOptionSupport.resourceArchiveState0005 = VertexMesh.openGameResourceArchive(11, 102);
          StandardContentDialog.resourceArchiveState0015 = VertexMesh.openGameResourceArchive(7, 50);
          ThemeTips.resourceArchiveState0009 = VertexMesh.openGameResourceArchive(8, 113);
          RootInterfaceState.resourceArchiveState0001 = VertexMesh.openGameResourceArchive(9, integerArgument1 ^ 24867);
          MouseInput.resourceArchiveState0026 = VertexMesh.openGameResourceArchive(10, integerArgument1 ^ 24938);
          GameAssets.mixedSupport014State0001 = new StartupArchiveLoadQueue(65);
          GameAssets.mixedSupport014State0001.enqueueNamedArchiveGroup("basic", RootInterfaceState.resourceArchiveState0002, LobbyActionsAndArtworkSupport.stringState0064, (byte) 95, IntrusiveNodeHashTable.stringState0365);
          GameAssets.mixedSupport014State0001.enqueueNamedArchiveGroup("arial13", RootInterfaceState.resourceArchiveState0002, ModelDecodingAndLobbyLabels.stringState0574, (byte) 112, Js5ArchiveManager.stringState0361);
          GameAssets.mixedSupport014State0001.enqueueNamedArchiveGroup("arial13", GameSession.resourceArchiveState0019, ModelDecodingAndLobbyLabels.stringState0574, (byte) 106, Js5ArchiveManager.stringState0361);
          GameAssets.mixedSupport014State0001.enqueueNamedArchiveGroup("arialbold14", RootInterfaceState.resourceArchiveState0002, ModelDecodingAndLobbyLabels.stringState0574, (byte) -97, Js5ArchiveManager.stringState0361);
          GameAssets.mixedSupport014State0001.enqueueNamedArchiveGroup("arialbold14", GameSession.resourceArchiveState0019, ModelDecodingAndLobbyLabels.stringState0574, (byte) 94, Js5ArchiveManager.stringState0361);
          GameAssets.mixedSupport014State0001.enqueueNamedArchiveGroup("lobby", RootInterfaceState.resourceArchiveState0002, LobbyActionsAndArtworkSupport.stringState0064, (byte) -21, IntrusiveNodeHashTable.stringState0365);
          GameAssets.mixedSupport014State0001.enqueueNamedArchiveGroup("lobby", GameSession.resourceArchiveState0019, ModelDecodingAndLobbyLabels.stringState0574, (byte) 87, Js5ArchiveManager.stringState0361);
          GameAssets.mixedSupport014State0001.enqueueWholeArchive(ProxySocketFactory.stringState0495, (byte) 122, ThemeTips.resourceArchiveState0009, LoginPanel.stringState0224);
          GameAssets.mixedSupport014State0001.enqueueWholeArchive(ProxySocketFactory.stringState0495, (byte) -109, RootInterfaceState.resourceArchiveState0001, LoginPanel.stringState0224);
          if (integerArgument1 != 24903) {
            DekoBlokoClient.getEmailValidationError((String) null, -14);
          }
          GameAssets.mixedSupport014State0001.enqueueWholeArchive(ClientNoticeAndTextTables.stringState0539, (byte) 51, MouseInput.resourceArchiveState0026, AgeValidator.stringState0305);
          GameAssets.mixedSupport014State0001.enqueueNamedArchiveGroup("", EmailFormatValidator.resourceArchiveState0008, LobbyActionsAndArtworkSupport.stringState0064, (byte) 102, IntrusiveNodeHashTable.stringState0365);
          GameAssets.mixedSupport014State0001.enqueueNamedArchiveGroup("", StandardContentDialog.resourceArchiveState0015, ModelDecodingAndLobbyLabels.stringState0574, (byte) -107, Js5ArchiveManager.stringState0361);
          GameAssets.mixedSupport014State0001.enqueueWholeArchive(AlternateUsernameLoginCredentials.stringState0436, (byte) -121, ChatVisibilityAndOptionSupport.resourceArchiveState0005, EmailDomainLabelValidator.stringState0192);
          GameAssets.mixedSupport014State0001.enqueueWholeArchive(QuickChatHelpPanel.stringState0058, (byte) 114, MultiplayerRankingTable.resourceArchiveState0003, ClientThemeSetup.stringState0048);
          GameAssets.mixedSupport014State0001.enqueueWholeArchive(QuickChatHelpPanel.stringState0058, (byte) -45, BirthDateInput.resourceArchiveState0024, ClientThemeSetup.stringState0048);
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal3) {
          caughtExceptionLocal1 = caughtParameterLocal3;
          runtimeExceptionLocal2 = caughtExceptionLocal1;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal2), "client.V(" + integerArgument1 + ')');
        }
    }

    final static EmailValidationError getEmailValidationError(String stringArgument1, int integerArgument2) {
        int integerLocal1 = 0;
        RuntimeException runtimeExceptionLocal2 = null;
        String stringLocal3 = null;
        String stringLocal4 = null;
        EmailValidationError emailValidationErrorLocal5 = null;
        EmailValidationError stackEmailValidationErrorLocal6 = null;
        EmailValidationError stackEmailValidationErrorLocal7 = null;
        EmailValidationError stackEmailValidationErrorLocal8 = null;
        EmailValidationError stackEmailValidationErrorLocal9 = null;
        EmailValidationError stackEmailValidationErrorLocal10 = null;
        RuntimeException stackRuntimeExceptionLocal11 = null;
        StringBuilder stackStringBuilderLocal12 = null;
        String stackStringLocal13 = null;
        RuntimeException caughtExceptionLocal14 = null;
        try {
          if (stringArgument1 != null &&
            0 != stringArgument1.length()) {
            integerLocal1 = stringArgument1.indexOf('@');
            if (-1 == integerLocal1) {
              stackEmailValidationErrorLocal7 = MouseWheelInput.emailValidationErrorState0004;
              return stackEmailValidationErrorLocal7;
            }
            stringLocal3 = stringArgument1.substring(0, integerLocal1);
            stringLocal4 = stringArgument1.substring(1 + integerLocal1);
            if (integerArgument2 != -12828) {
              stackEmailValidationErrorLocal8 = (EmailValidationError) null;
              return stackEmailValidationErrorLocal8;
            }
            emailValidationErrorLocal5 = IntrusiveNodeHashTable.validateEmailLocalPart(integerArgument2 + 12827, stringLocal3);
            if (null != emailValidationErrorLocal5) {
              stackEmailValidationErrorLocal9 = emailValidationErrorLocal5;
              return stackEmailValidationErrorLocal9;
            }
            stackEmailValidationErrorLocal10 = AccountTextUtilities.validateEmailDomain(stringLocal4, -2734);
            return stackEmailValidationErrorLocal10;
          }
          stackEmailValidationErrorLocal6 = Framebuffer.emailValidationErrorState0002;
          return stackEmailValidationErrorLocal6;
        } catch (java.lang.RuntimeException caughtParameterLocal15) {
          caughtExceptionLocal14 = caughtParameterLocal15;
          runtimeExceptionLocal2 = caughtExceptionLocal14;
          stackRuntimeExceptionLocal11 = runtimeExceptionLocal2;
          stackStringBuilderLocal12 = new StringBuilder().append("client.R(");
          if (stringArgument1 == null) {
            stackStringLocal13 = "null";
          } else {
            stackStringLocal13 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal11), ((StringBuilder) (Object) stackStringBuilderLocal12).append(stackStringLocal13).append(',').append(integerArgument2).append(')').toString());
        }
    }

    private final void updateGameAndNetworkState(byte byteArgument1) {
        PlayerBoardUpdateQueue cachedMixedSupport075Local1 = null;
        boolean stackBooleanLocal2 = false;
        boolean stackBooleanLocal3 = false;
        boolean stackBooleanLocal4 = false;
        int stackIntegerLocal5 = 0;
        int stackIntegerLocal6 = 0;
        int stackIntegerLocal7 = 0;
        int stackIntegerLocal8 = 0;
        int stackIntegerLocal9 = 0;
        int stackIntegerLocal10 = 0;
        Object stackObjectLocal11 = null;
        Object stackObjectLocal12 = null;
        Object stackObjectLocal13 = null;
        boolean stackBooleanLocal14 = false;
        int stackIntegerLocal15 = 0;
        int stackIntegerLocal16 = 0;
        int stackIntegerLocal17 = 0;
        int stackIntegerLocal18 = 0;
        int stackIntegerLocal19 = 0;
        int stackIntegerLocal20 = 0;
        int stackIntegerLocal21 = 0;
        RuntimeException caughtExceptionLocal22 = null;
        int integerLocal23 = 0;
        RuntimeException runtimeExceptionLocal24 = null;
        int integerLocal25 = 0;
        Object objectLocal26 = null;
        int integerLocal27 = 0;
        Object objectLocal28 = null;
        Object objectLocal29 = null;
        int integerLocal30 = 0;
        int integerLocal31 = 0;
        BucketBoard bucketBoardLocal32 = null;
        ReturnedShapeUpdate mixedSupport142Local33 = null;
        int integerLocal34 = 0;
        CipherPacketBuffer cipherPacketBufferLocal35 = null;
        int integerLocal36 = 0;
        int integerLocal37 = 0;
        int integerLocal38 = 0;
        ReturnedShape returnedShapeLocal39 = null;
        int integerLocal40 = 0;
        int integerLocal41 = 0;
        int integerLocal42 = 0;
        int integerLocal43 = 0;
        int integerLocal44 = 0;
        String[] stringArrayLocal45 = null;
        int integerLocal46 = 0;
        GameSession gameSessionLocal47 = null;
        int integerLocal48 = 0;
        int integerLocal49 = 0;
        MusicTrack[] musicTrackArrayLocal50 = null;
        int integerLocal51 = 0;
        integerLocal51 = obfuscationControl ? 1 : 0;
        try {
          integerLocal23 = 0;
          if (ComponentContainer.gameSessionState0002 != null &&
            ComponentContainer.gameSessionState0002.mixedSupport028State0001.integerState0168 >= 3) {
            integerLocal23 = 1;
          }
          if (null != UiComponent.gameSessionState0001 &&
            UiComponent.gameSessionState0001.mixedSupport028State0001.integerState0168 >= 3) {
            integerLocal23 = 1;
          }
          if (integerLocal23 != 0) {
            if (ArchiveProvider.integerState0553 > 0) {
              ArchiveProvider.integerState0553 = ArchiveProvider.integerState0553 - 1;
            }
            if (ArchiveProvider.integerState0553 == 0) {
              if (AgeValidator.integerState0361 < 15 &&
                StartupFrameRenderer.integerState0347 < 15 &&
                8 > LobbySocialTabs.integerState0039) {
                LobbySocialTabs.integerState0039 = LobbySocialTabs.integerState0039 + 1;
              }
              if (15 < AgeValidator.integerState0361 &&
                StartupFrameRenderer.integerState0347 > 15 &&
                LobbySocialTabs.integerState0039 > 1) {
                LobbySocialTabs.integerState0039 = LobbySocialTabs.integerState0039 - 1;
              }
              ArchiveProvider.integerState0553 = 50;
              AgeValidator.integerState0361 = StartupFrameRenderer.integerState0347;
              if (integerLocal51 != 0) {
                LobbySocialTabs.integerState0039 = 1;
              }
            }
          } else {
            LobbySocialTabs.integerState0039 = 1;
          }
          UiTextAndColourSupport.getTicksSinceKeyboardInput((byte) -108);
          PointerAndDialogHitTestState.integerState0589 = Js5ArchiveManager.getTicksSinceMouseInput((byte) -40);
          if (ScorePopup.booleanState0166 &&
            null != AccountCreationResultPanel.midiSynthesizerState0001) {
            AccountCreationResultPanel.midiSynthesizerState0001.setMasterVolume(DefaultTextWidgetRenderer.integerState0011 * 50 / 128);
            ScorePopup.booleanState0166 = false;
          }
          if (MultiplayerRankingTable.fullscreenCanvasState0001 != null &&
            MultiplayerRankingTable.fullscreenCanvasState0001.booleanState0156) {
            WidgetStateStyle.exitFullscreen(false);
            VerticalScrollPane.showFullscreenFocusWarningIfDialogActive(54);
          }
          stackBooleanLocal2 = (null != MultiplayerRankingTable.fullscreenCanvasState0001);
          this.serviceFramework(stackBooleanLocal2, -11);
          if (ArchiveProvider.booleanState0127) {
            this.initializeAssetArchives(24903);
            ArchiveProvider.booleanState0127 = false;
          }
          CipherPacketBuffer.integerState0799 = CipherPacketBuffer.integerState0799 + 1;
          if (AccountValidationRequest.shouldDrawStartupSequence((byte) -104)) {
            this.updateLoginFlow(10);
            if (AccountValidationRequest.shouldDrawStartupSequence((byte) -93)) {
              return;
            }
          }
          boolean frameRemainderLocal52 = true;
          if (!GameAssets.booleanState0176) {
            FullscreenCanvas.updateAccountDialogInput(HuffmanCodec.integerState0353, (byte) -115);
            frameRemainderLocal52 = !(!this.advanceGameAssetLoading(0));
            if (frameRemainderLocal52) {
              GameAssets.booleanState0176 = true;
              frameRemainderLocal52 = (integerLocal51 != 0);
            }
          }
          if (frameRemainderLocal52) {
            if (DraggableWidgetContainer.isGameProgressReady(-1)) {
              if (!DialWidget.isClientNoticeVisible((byte) -127)) {
                if (!TextHotspotBounds.refreshReconnectDeadlineAndCheckLoginStage(65)) {
                  if (DisplayNameSelectionPanel.isClientDialogOpen((byte) 123)) {
                    if (PopupActionMenu.integerState0241 != PopupActionMenu.integerState0249) {
                      this.updateScreensAndTransitions(30661, false);
                      frameRemainderLocal52 = (integerLocal51 != 0);
                    }
                    if (frameRemainderLocal52) {
                      integerLocal25 = SocketFactory.pollClientDialogSelection(false);
                      if (integerLocal25 == 1) {
                        ValidatedTextField.setPostLoginRoute(CacheWorkQueue.booleanState0079, ClientStartupRouteState.integerState0224, true);
                      }
                      this.updateScreensAndTransitions(30661, true);
                      frameRemainderLocal52 = (integerLocal51 != 0);
                    }
                  }
                  if (frameRemainderLocal52) {
                    this.updateScreensAndTransitions(30661, false);
                    frameRemainderLocal52 = (integerLocal51 != 0);
                  }
                }
                if (frameRemainderLocal52) {
                  stackBooleanLocal3 = (null != MultiplayerRankingTable.fullscreenCanvasState0001);
                  integerLocal25 = this.pollAccountAndSessionDialogs(stackBooleanLocal3, (byte) 102);
                  if (1 == integerLocal25 ||
                    2 == integerLocal25) {
                    if (MultiplayerRankingTable.fullscreenCanvasState0001 != null) {
                      WidgetStateStyle.exitFullscreen(false);
                    }
                    if (integerLocal25 == 2) {
                      TextHotspotBounds.openQuitPage((byte) -17, DraggableWidgetContainer.getActiveApplet(25144));
                    }
                  }
                  this.updateScreensAndTransitions(30661, true);
                  frameRemainderLocal52 = (integerLocal51 != 0);
                }
              }
              if (frameRemainderLocal52) {
                if (~PopupActionMenu.integerState0241 != ~PopupActionMenu.integerState0249) {
                  this.updateScreensAndTransitions(30661, false);
                  frameRemainderLocal52 = (integerLocal51 != 0);
                }
                if (frameRemainderLocal52) {
                  integerLocal25 = ClientNoticeAndTextTables.pollClientNoticeAction((byte) -117);
                  switch (integerLocal25) {
                    case 2:
                      WidgetStateStyle.exitFullscreen(false);
                    default:
                      break;
                    case 4:
                      ValidatedTextField.setPostLoginRoute(true, 3, true);
                      if (integerLocal51 == 0) {
                        break;
                      }
                    case 3:
                      HuffmanCodec.openFullscreenOrShowNotice(2, true);
                      break;
                  }
                  this.updateScreensAndTransitions(30661, true);
                  if (integerLocal51 != 0) {
                    DisplayMode.pollAccountUnlockAndProgressState(-60);
                  }
                }
              }
            } else {
              DisplayMode.pollAccountUnlockAndProgressState(-60);
            }
          }
          if (!StandardContentDialog.isOfflineMode(-30146)) {
            scanLoop1: while (true) {
              objectLocal26 = (AchievementSubmission) (NodeHashTable.nodeDequeState0031.removeLast(4));
              if (objectLocal26 != null) {
                UiComponent.enqueueAchievementSubmission(4, (AchievementSubmission) (objectLocal26), -697);
                if (integerLocal51 != 0) {
                  break;
                }
                continue;
              }
              do {
                objectLocal26 = (LevelProgressUpdate) (PlayerNameAvailabilityValidator.nodeDequeState0011.removeLast(4));
                if (objectLocal26 == null) {
                  if (integerLocal51 == 0) {
                    break scanLoop1;
                  }
                } else {
                  UsernameLoginCredentials.queueLevelProgressUpdate(3, 5, (LevelProgressUpdate) (objectLocal26));
                }
              } while (integerLocal51 == 0);
              break scanLoop1;
            }
          }
          scanLoop2: while (true) {
            stackBooleanLocal4 = ObjectCacheEntry.pollInboundGamePacket(ByteStorage.integerArrayState0158, 0);
            while (true) {
              if (stackBooleanLocal4) {
                stackIntegerLocal19 = ~HashNode.integerState0070;
                stackIntegerLocal20 = -10;
                if (integerLocal51 == 0) {
                  if (stackIntegerLocal19 == stackIntegerLocal20) {
                    LobbyMatchSetupSupport.booleanState0118 = false;
                    objectLocal26 = LabeledWidgetContainer.cipherPacketBufferState0001.readNullTerminatedString((byte) -38);
                    AccountCreationResultPanel.showClientMessageDialog(1, -86, false, 0, true, (String) (objectLocal26));
                    continue scanLoop2;
                  }
                  if (77 == HashNode.integerState0070) {
                    LobbyMatchSetupSupport.booleanState0118 = false;
                    BirthDateTextFields.startSinglePlayerChallengeSession(true, false, true);
                    continue scanLoop2;
                  }
                  if (HashNode.integerState0070 == 14) {
                    SocketFactory.clearStaleLobbyInterfaceState((byte) 66);
                    AccountValidationResult.clearMainMenuState(true);
                    SecondaryNodeHashTable.initializeLobbyCollections(DropTargetWidgetContainer.getLobbyBrowsePlayerRows(8192), NodeDequeCursor.getLobbyGamePlayerRows(-95), 0, 5, ArrayWidgetContainer.roundUpPowerOfTwo(-10498, 2000), RichTextWidget.getLobbyGamePlayerListWidget((byte) 117), Bzip2State.byteArrayState0040, 150, ArrayWidgetContainer.roundUpPowerOfTwo(-10498, 8), 1024);
                    SecondaryNodeDequeIterator.initializeContactLists(21014, TabbedPane.getLobbyIgnoreListContent((byte) 98), MatchSeedAndInterfaceState.getFriendsListContentWidget(-126));
                    ProgressMessageDialog.booleanState0059 = true;
                    IterableNodeCollection.booleanState0193 = true;
                    LobbyMatchSetupSupport.booleanState0118 = false;
                    objectLocal26 = LobbyConnectionAndDisplaySupport.integerArrayState0111;
                    integerLocal27 = 0;
                    while (integerLocal27 < 8) {
                      ((int[]) (objectLocal26))[integerLocal27] = 0;
                      integerLocal27++;
                    }
                    continue scanLoop2;
                  }
                  if (HashNode.integerState0070 == 15) {
                    if (IterableNodeCollection.booleanState0193) {
                      LobbyAssetsAndLogoEffects.clearChatOverlays(true);
                      SectorCacheStore.clearChatHistoryEntries(true);
                      ComponentContainer.renderingSupport007State0006 = GameMenuAndAccountSupport.buildGameMenu(false, false, 0, false, false, 32357, false, false);
                      DisplayMode.showProgressConfirmationOrContinue(false, 126);
                      ModelDecodingAndLobbyLabels.clearActiveGameSessions((byte) -124);
                      LoginCredentialPayload.booleanState0049 = false;
                      MultiplayerSessionState.booleanState0042 = false;
                      StartupLogoAndNoticeState.booleanState0053 = true;
                      IterableNodeCollection.booleanState0193 = false;
                      LoginCredentials.dismissChatComposerForLoading(-48);
                    }
                    LobbyMatchSetupSupport.booleanState0118 = false;
                    UsernameLoginCredentials.booleanState0227 = false;
                    continue scanLoop2;
                  }
                  if (HashNode.integerState0070 == 10 &&
                    IterableNodeCollection.booleanState0193) {
                    GameMenuPanel.readLobbyRosterUpdate((byte) 113);
                    continue scanLoop2;
                  }
                  if (HashNode.integerState0070 == 75) {
                    objectLocal26 = MarkerSliderWidget.createEmptyOptionMaskArray(-123);
                    objectLocal28 = objectLocal26;
                    objectLocal29 = LabeledWidgetContainer.cipherPacketBufferState0001;
                    integerLocal31 = ((PacketBuffer) (objectLocal29)).readUnsignedByte((byte) -45);
                    integerLocal34 = 0;
                    scanLoop3: while (true) {
                      if (integerLocal34 < integerLocal31) {
                        ((int[]) (objectLocal28))[integerLocal34] = ((PacketBuffer) (objectLocal29)).readInt(7553);
                        integerLocal34++;
                        continue;
                      }
                      if (!VerticalScrollPane.booleanState0123) {
                        break scanLoop3;
                      }
                      objectLocal28 = objectLocal26;
                      objectLocal29 = PopupAndWidgetState.integerArrayState0172;
                      integerLocal31 = 0;
                      while (integerLocal31 < 8) {
                        ((int[]) (objectLocal28))[integerLocal31] = PlayerBoardUpdateQueue.bitwiseAnd(((int[]) (objectLocal28))[integerLocal31], ~((int[]) (objectLocal29))[integerLocal31]);
                        integerLocal31++;
                      }
                      if (null != ComponentContainer.gameSessionState0002 &&
                        ComponentContainer.gameSessionState0002.mixedSupport028State0001.bucketBoardArrayState0001[ComponentContainer.gameSessionState0002.integerState0612] != null) {
                        integerLocal27 = 0;
                        while (integerLocal27 < 31) {
                          stackBooleanLocal4 = AccountDialogAndChatSupport.isPackedBitSet(-18, integerLocal27, (int[]) (objectLocal26));
                          if (stackBooleanLocal4) {
                            ComponentContainer.gameSessionState0002.mixedSupport028State0001.bucketBoardArrayState0001[ComponentContainer.gameSessionState0002.integerState0612].nodeDequeState0017.addFirst(new AchievementPopupEntry(integerLocal27), 2777);
                          }
                          integerLocal27++;
                        }
                      }
                      objectLocal28 = LobbyConnectionAndDisplaySupport.integerArrayState0111;
                      objectLocal29 = objectLocal26;
                      integerLocal31 = 0;
                      while (integerLocal31 < 8) {
                        ((int[]) (objectLocal28))[integerLocal31] = LabeledWidgetContainer.bitwiseOr(((int[]) (objectLocal28))[integerLocal31], ((int[]) (objectLocal29))[integerLocal31]);
                        integerLocal31++;
                      }
                      break;
                    }
                    objectLocal28 = PopupAndWidgetState.integerArrayState0172;
                    objectLocal29 = objectLocal26;
                    integerLocal31 = 0;
                    while (integerLocal31 < 8) {
                      ((int[]) (objectLocal28))[integerLocal31] = LabeledWidgetContainer.bitwiseOr(((int[]) (objectLocal28))[integerLocal31], ((int[]) (objectLocal29))[integerLocal31]);
                      integerLocal31++;
                    }
                    continue scanLoop2;
                  }
                  if (58 == HashNode.integerState0070 ||
                    HashNode.integerState0070 == 59) {
                    integerLocal25 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedShort(3);
                    integerLocal27 = integerLocal25 & 15;
                    integerLocal30 = 3 & integerLocal25 >> 4;
                    integerLocal31 = integerLocal25 >> 6 & 7;
                    integerLocal34 = (integerLocal25 & 3812) >> 9;
                    stackIntegerLocal5 = ((integerLocal25 & 4096) == 0) ? 0 : 1;
                    integerLocal36 = stackIntegerLocal5;
                    stackIntegerLocal6 = ((8192 & integerLocal25) == 0) ? 0 : 1;
                    integerLocal37 = stackIntegerLocal6;
                    stackIntegerLocal7 = ((integerLocal25 & 16384) == 0) ? 0 : 1;
                    integerLocal38 = stackIntegerLocal7;
                    stackIntegerLocal8 = ((integerLocal25 & 32768) == 0) ? 0 : 1;
                    integerLocal40 = stackIntegerLocal8;
                    integerLocal41 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedShort(3);
                    integerLocal42 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -92);
                    integerLocal43 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -116);
                    integerLocal44 = LabeledWidgetContainer.cipherPacketBufferState0001.readByte((byte) -100);
                    if (integerLocal44 < 0) {
                      integerLocal44 = -2;
                    }
                    stringArrayLocal45 = new String[integerLocal43];
                    integerLocal46 = 0;
                    while (integerLocal46 < integerLocal43) {
                      stringArrayLocal45[integerLocal46] = LabeledWidgetContainer.cipherPacketBufferState0001.readNullCircumfixedString(true);
                      integerLocal46++;
                    }
                    integerLocal46 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -27);
                    LoginCredentialKind.mixedSupport072State0001 = null;
                    gameSessionLocal47 = new GameSession(true, integerLocal42, integerLocal36 != 0, integerLocal27, integerLocal30, integerLocal31, integerLocal34, stringArrayLocal45, integerLocal44, integerLocal37 != 0, false, false);
                    gameSessionLocal47.integerState0609 = integerLocal41;
                    gameSessionLocal47.booleanState0143 = integerLocal38 != 0;
                    if (integerLocal38 == 0) {
                      if (integerLocal40 != 0) {
                        gameSessionLocal47.nodeDequeState0024.addFirst(new AnimatedTextPopup(TextLayout.stringState0083, 10, true), 2777);
                      }
                    } else {
                      gameSessionLocal47.nodeDequeState0024.addFirst(new AnimatedTextPopup(LobbyActionsAndArtworkSupport.stringState0062, 8, true), 2777);
                    }
                    integerLocal48 = 0;
                    integerLocal49 = 0;
                    while (integerLocal49 < gameSessionLocal47.mixedSupport028State0001.integerState0173) {
                      stackIntegerLocal9 = -1;
                      stackIntegerLocal10 = ~(integerLocal46 & 1 << integerLocal49);
                      if (stackIntegerLocal9 != stackIntegerLocal10) {
                        gameSessionLocal47.integerArrayState0187[integerLocal49] = 200;
                        integerLocal48++;
                      }
                      integerLocal49++;
                    }
                    stackIntegerLocal9 = -3;
                    stackIntegerLocal10 = ~integerLocal48;
                    if (stackIntegerLocal9 > stackIntegerLocal10) {
                      gameSessionLocal47.integerState0602 = 100;
                    }
                    integerLocal49 = gameSessionLocal47.integerState0612;
                    if (integerLocal49 < 0) {
                      integerLocal49 = 0;
                      while (200 != gameSessionLocal47.integerArrayState0187[integerLocal49]) {
                        integerLocal49++;
                      }
                    }
                    if (2 == integerLocal48) {
                      integerLocal49 = (integerLocal49 + 1) % gameSessionLocal47.mixedSupport028State0001.integerState0173;
                      while (gameSessionLocal47.integerArrayState0187[integerLocal49] != 200) {
                        integerLocal49 = (integerLocal49 + 1) % gameSessionLocal47.mixedSupport028State0001.integerState0173;
                      }
                    }
                    gameSessionLocal47.integerState0616 = integerLocal49;
                    gameSessionLocal47.integerState0620 = integerLocal49;
                    gameSessionLocal47.integerState0605 = integerLocal49;
                    if (HashNode.integerState0070 != 58) {
                      UiComponent.gameSessionState0001 = gameSessionLocal47;
                      MultiplayerSessionState.booleanState0042 = true;
                    } else {
                      ComponentContainer.gameSessionState0002 = gameSessionLocal47;
                      LoginCredentialPayload.booleanState0049 = true;
                      GameBoardSet.initializeInGameChatControls(58);
                    }
                    UsernameLoginCredentials.booleanState0227 = false;
                    HighscoreTableRequests.booleanState0005 = true;
                    if (integerLocal27 != 10) {
                      musicTrackArrayLocal50 = LevelProgressStateRequest.musicTrackArrayArrayState0001[integerLocal42];
                    } else {
                      musicTrackArrayLocal50 = IsaacRandom.musicTrackArrayState0001;
                    }
                    MusicTrackPlayback.startMusicTrack(gameSessionLocal47.getGameMusicVariant(true), musicTrackArrayLocal50[0], true);
                    continue scanLoop2;
                  }
                  if (HashNode.integerState0070 == 60) {
                    if (LoginCredentialPayload.booleanState0049 ||
                      MultiplayerSessionState.booleanState0042) {
                      LoginCredentialPayload.booleanState0049 = false;
                      HighscoreTableRequests.booleanState0005 = false;
                      MultiplayerSessionState.booleanState0042 = false;
                      AccountValidationResult.clearMainMenuState(true);
                      ModelDecodingAndLobbyLabels.clearActiveGameSessions((byte) -125);
                      LoginCredentials.dismissChatComposerForLoading(-111);
                    }
                    UsernameLoginCredentials.booleanState0227 = false;
                    continue scanLoop2;
                  }
                  objectLocal26 = null;
                  if (!LoginCredentialPayload.booleanState0049) {
                    if (MultiplayerSessionState.booleanState0042) {
                      objectLocal26 = UiComponent.gameSessionState0001;
                    }
                  } else {
                    objectLocal26 = ComponentContainer.gameSessionState0002;
                  }
                  stackObjectLocal11 = null;
                  stackObjectLocal12 = objectLocal26;
                  while (stackObjectLocal11 != stackObjectLocal12) {
                    if (61 == HashNode.integerState0070) {
                      integerLocal27 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -92);
                      objectLocal29 = ((GameSession) (objectLocal26)).mixedSupport028State0001.bucketBoardArrayState0001[integerLocal27];
                      stackObjectLocal13 = objectLocal29;
                      stackBooleanLocal14 = (~integerLocal27 == ~((GameSession) (objectLocal26)).integerState0612);
                      ((BucketBoard) stackObjectLocal13).decodeMultiplayerSnapshot(stackBooleanLocal14, LabeledWidgetContainer.cipherPacketBufferState0001, (byte) 118);
                      ((GameSession) (objectLocal26)).advanceBucketShatterAnimation(true, (BucketBoard) (objectLocal29), 600, 200, ((BucketBoard) (objectLocal29)).livesRemaining, integerLocal27, false);
                      if (((GameSession) (objectLocal26)).integerState0612 != integerLocal27) {
                        continue scanLoop2;
                      }
                      SocketFactory.cipherPacketBufferState0002.writeCipheredByte(59, -4);
                      SocketFactory.cipherPacketBufferState0002.writeByte(true, ((BucketBoard) (objectLocal29)).pieceAcknowledgement);
                      ((GameSession) (objectLocal26)).integerState0615 = 7 * ((BucketBoard) (objectLocal29)).dominoDescriptor - 4;
                      continue scanLoop2;
                    }
                    if (HashNode.integerState0070 == 62) {
                      integerLocal27 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -124);
                      integerLocal30 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -116);
                      if (!(((GameSession) (objectLocal26)).mixedSupport028State0001.integerState0173 > integerLocal27) ||
                        ((GameSession) (objectLocal26)).mixedSupport028State0001.bucketBoardArrayState0001[integerLocal27] == null) {
                        NetworkArchiveRequestManager.reportClientError((Throwable) null, 16408, "T4: " + integerLocal27);
                        NodeHashTable.closeGameSocket(85);
                        continue scanLoop2;
                      }
                      bucketBoardLocal32 = ((GameSession) (objectLocal26)).mixedSupport028State0001.bucketBoardArrayState0001[integerLocal27];
                      while (true) {
                        if (bucketBoardLocal32.integerState0486 < bucketBoardLocal32.integerState0444) {
                          integerLocal34 = ((GameSession) (objectLocal26)).applyQueuedPlayerBoardUpdate(-117, integerLocal27) ? 1 : 0;
                          stackIntegerLocal15 = integerLocal34;
                          if (stackIntegerLocal15 == 0) {
                            NetworkArchiveRequestManager.reportClientError((Throwable) null, 16408, "T6");
                            NodeHashTable.closeGameSocket(79);
                            continue scanLoop2;
                          }
                          continue;
                        }
                        break;
                      }
                      ((GameSession) (objectLocal26)).startPlayerEliminationAnimation(18, bucketBoardLocal32, integerLocal27);
                      ((GameSession) (objectLocal26)).mixedSupport028State0001.bucketBoardArrayState0001[integerLocal27] = null;
                      ((GameSession) (objectLocal26)).mixedSupport028State0001.integerState0170 = ((GameSession) (objectLocal26)).mixedSupport028State0001.integerState0170 & ~(1 << integerLocal27);
                      ((GameSession) (objectLocal26)).mixedSupport028State0001.integerState0168 = ((GameSession) (objectLocal26)).mixedSupport028State0001.integerState0168 - 1;
                      stackIntegerLocal15 = ((GameSession) (objectLocal26)).integerState0612;
                      if (stackIntegerLocal15 == integerLocal27) {
                        AccountValidationResult.clearMainMenuState(true);
                        EmailLoginCredentials.booleanState0124 = true;
                        ((GameSession) (objectLocal26)).setGameMusicTrack(ChatInputAndFrameSupport.musicTrackState0006, 0);
                      }
                      ((GameSession) (objectLocal26)).booleanState0143 = false;
                      ContentTransitionDialog.integerState0095 = 1;
                      ContextualClientException.booleanState0082 = false;
                      AccountDialogAndChatSupport.integerState0681 = 0;
                      LobbySocialTabs.integerState0039 = 1;
                      ((GameSession) (objectLocal26)).integerState0607 = integerLocal30;
                      continue scanLoop2;
                    }
                    if (HashNode.integerState0070 == 63) {
                      integerLocal27 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -53);
                      integerLocal30 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -118);
                      integerLocal31 = QuickChatPhraseArchive.integerState0759 - LabeledWidgetContainer.cipherPacketBufferState0001.position;
                      if (0 > integerLocal31) {
                        NetworkArchiveRequestManager.reportClientError((Throwable) null, 16408, "T8: " + integerLocal27 + " " + integerLocal30 + " " + integerLocal31);
                        NodeHashTable.closeGameSocket(65);
                        continue scanLoop2;
                      }
                      cipherPacketBufferLocal35 = new CipherPacketBuffer(integerLocal31 + 1);
                      cipherPacketBufferLocal35.writeByte(true, integerLocal30);
                      cipherPacketBufferLocal35.writeBytes(false, integerLocal31, LabeledWidgetContainer.cipherPacketBufferState0001.payload, LabeledWidgetContainer.cipherPacketBufferState0001.position);
                      cipherPacketBufferLocal35.position = 0;
                      ((GameSession) (objectLocal26)).mixedSupport075ArrayState0001[integerLocal27].nodeDequeState0014.addFirst(cipherPacketBufferLocal35, 2777);
                      cachedMixedSupport075Local1 = ((GameSession) (objectLocal26)).mixedSupport075ArrayState0001[integerLocal27];
                      cachedMixedSupport075Local1.integerState0420 = cachedMixedSupport075Local1.integerState0420 + integerLocal30;
                      continue scanLoop2;
                    }
                    if (HashNode.integerState0070 == 64) {
                      integerLocal27 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -127);
                      objectLocal29 = ((GameSession) (objectLocal26)).mixedSupport028State0001.bucketBoardArrayState0001[integerLocal27];
                      mixedSupport142Local33 = new ReturnedShapeUpdate();
                      mixedSupport142Local33.integerState0882 = LabeledWidgetContainer.cipherPacketBufferState0001.readByte((byte) -88);
                      mixedSupport142Local33.integerState0878 = LabeledWidgetContainer.cipherPacketBufferState0001.readByte((byte) -118);
                      mixedSupport142Local33.integerState0876 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -93);
                      mixedSupport142Local33.integerState0881 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -83);
                      mixedSupport142Local33.returnedShapeState0001 = ((GameSession) (objectLocal26)).returnedShapeCache.readPackedReturnedShape(true, true, LabeledWidgetContainer.cipherPacketBufferState0001);
                      mixedSupport142Local33.integerState0879 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -64);
                      ((GameSession) (objectLocal26)).mixedSupport075ArrayState0001[integerLocal27].nodeDequeState0014.addFirst(mixedSupport142Local33, 2777);
                      integerLocal34 = LabeledWidgetContainer.cipherPacketBufferState0001.readVarInt(117);
                      integerLocal36 = LabeledWidgetContainer.cipherPacketBufferState0001.readVarInt(127) + integerLocal34;
                      if (integerLocal36 > integerLocal34) {
                        integerLocal37 = integerLocal34;
                        while (true) {
                          if (integerLocal36 > integerLocal37) {
                            returnedShapeLocal39 = new ReturnedShape(integerLocal37);
                            stackIntegerLocal16 = ~integerLocal27;
                            stackIntegerLocal17 = ~((GameSession) (objectLocal26)).integerState0612;
                            if (stackIntegerLocal16 == stackIntegerLocal17) {
                              returnedShapeLocal39.integerState0687 = -integerLocal34 + integerLocal37;
                            }
                            ((GameSession) (objectLocal26)).returnedShapeCache.cacheReturnedShape(returnedShapeLocal39, 0);
                            integerLocal37++;
                            continue;
                          }
                          break;
                        }
                        while (true) {
                          stackIntegerLocal16 = ~((BucketBoard) (objectLocal29)).integerState0486;
                          stackIntegerLocal17 = ~((BucketBoard) (objectLocal29)).integerState0444;
                          if (stackIntegerLocal16 <= stackIntegerLocal17) {
                            break;
                          }
                          integerLocal37 = ((GameSession) (objectLocal26)).applyQueuedPlayerBoardUpdate(-126, integerLocal27) ? 1 : 0;
                          stackIntegerLocal18 = integerLocal37;
                          if (stackIntegerLocal18 == 0) {
                            NetworkArchiveRequestManager.reportClientError((Throwable) null, 16408, "T7");
                            NodeHashTable.closeGameSocket(97);
                            continue;
                          }
                        }
                        ((BucketBoard) (objectLocal29)).integerState0444 = integerLocal36;
                        ((BucketBoard) (objectLocal29)).integerState0486 = integerLocal34;
                      }
                      stackIntegerLocal18 = ((GameSession) (objectLocal26)).integerState0612;
                      if (stackIntegerLocal18 != integerLocal27) {
                        continue scanLoop2;
                      }
                      while (mixedSupport142Local33.isLinked((byte) 58)) {
                        ((GameSession) (objectLocal26)).applyQueuedPlayerBoardUpdate(-118, integerLocal27);
                      }
                      SocketFactory.cipherPacketBufferState0002.writeCipheredByte(59, -4);
                      SocketFactory.cipherPacketBufferState0002.writeByte(true, ((GameSession) (objectLocal26)).mixedSupport028State0001.bucketBoardArrayState0001[integerLocal27].pieceAcknowledgement);
                      ((GameSession) (objectLocal26)).integerState0601 = 0;
                      continue scanLoop2;
                    }
                    if (HashNode.integerState0070 == 65) {
                      integerLocal27 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -60);
                      objectLocal29 = ((GameSession) (objectLocal26)).mixedSupport028State0001.bucketBoardArrayState0001[integerLocal27];
                      do {
                        integerLocal31 = ((GameSession) (objectLocal26)).applyQueuedPlayerBoardUpdate(-116, integerLocal27) ? 1 : 0;
                      } while (integerLocal31 != 0);
                      if (~((GameSession) (objectLocal26)).integerState0612 == ~integerLocal27) {
                        integerLocal31 = 0;
                        while (!(((BucketBoard) (objectLocal29)).livesRemaining <= integerLocal31)) {
                          MenuEffectsAndRankingRequests.integerState0232 = MenuEffectsAndRankingRequests.integerState0232 + 30000;
                          EditableTextField.integerState0716 = EditableTextField.integerState0716 + 30000;
                          integerLocal31++;
                        }
                      }
                      ((BucketBoard) (objectLocal29)).livesRemaining = 0;
                      ((BucketBoard) (objectLocal29)).clearFallingPieceWithAnimation(-9897);
                      ((GameSession) (objectLocal26)).integerState0601 = 0;
                      if (~integerLocal27 != ~((GameSession) (objectLocal26)).integerState0612) {
                        continue scanLoop2;
                      }
                      ((GameSession) (objectLocal26)).nodeDequeState0024.addFirst(new AnimatedTextPopup(StartupArchiveLoadQueue.stringState0070, 13, true), 2777);
                      ((GameSession) (objectLocal26)).booleanState0142 = true;
                      continue scanLoop2;
                    }
                    if (HashNode.integerState0070 == 66) {
                      integerLocal27 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -22);
                      integerLocal30 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -76);
                      bucketBoardLocal32 = ((GameSession) (objectLocal26)).mixedSupport028State0001.bucketBoardArrayState0001[integerLocal27];
                      integerLocal34 = 0;
                      while (integerLocal34 < integerLocal30) {
                        bucketBoardLocal32.takeNextUnusedReturnedShape(-19939);
                        integerLocal34++;
                      }
                      continue scanLoop2;
                    }
                    if (67 == HashNode.integerState0070) {
                      integerLocal27 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -50);
                      objectLocal29 = ((GameSession) (objectLocal26)).returnedShapeCache.readPackedReturnedShape(true, true, LabeledWidgetContainer.cipherPacketBufferState0001);
                      ((GameSession) (objectLocal26)).mixedSupport028State0001.bucketBoardArrayState0001[integerLocal27].enqueueReturnedShape((ReturnedShape) (objectLocal29), (byte) -121);
                      continue scanLoop2;
                    }
                    if (HashNode.integerState0070 == 68) {
                      ((GameSession) (objectLocal26)).integerState0607 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -35);
                      ((GameSession) (objectLocal26)).nodeDequeState0024.addFirst(new AnimatedTextPopup(GameBoardSet.stringState0140, 12, false), 2777);
                      continue scanLoop2;
                    }
                    if (HashNode.integerState0070 == 69) {
                      ((GameSession) (objectLocal26)).integerState0607 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -78);
                      ((GameSession) (objectLocal26)).booleanState0143 = true;
                      ((GameSession) (objectLocal26)).nodeDequeState0024.addFirst(new AnimatedTextPopup(LobbyActionsAndArtworkSupport.stringState0062, 8, false), 2777);
                      continue scanLoop2;
                    }
                    if (HashNode.integerState0070 == 76) {
                      ((GameSession) (objectLocal26)).mixedSupport028State0001.integerArrayState0034[((GameSession) (objectLocal26)).mixedSupport028State0001.integerState0167] = LabeledWidgetContainer.cipherPacketBufferState0001.readByte((byte) -89);
                      ((GameSession) (objectLocal26)).mixedSupport028State0001.integerState0167 = ((GameSession) (objectLocal26)).mixedSupport028State0001.integerState0167 + 1;
                      continue scanLoop2;
                    }
                    if (70 == HashNode.integerState0070) {
                      integerLocal27 = LabeledWidgetContainer.cipherPacketBufferState0001.readByte((byte) -104);
                      integerLocal30 = 0;
                      while (integerLocal30 < ((GameSession) (objectLocal26)).mixedSupport028State0001.integerState0173) {
                        stackObjectLocal11 = null;
                        stackObjectLocal12 = objectLocal26;
                        if (stackObjectLocal11 != ((GameSession) (stackObjectLocal12)).mixedSupport028State0001.bucketBoardArrayState0001[integerLocal30]) {
                          while (!((GameSession) (objectLocal26)).mixedSupport075ArrayState0001[integerLocal30].nodeDequeState0014.isEmpty(-24)) {
                            ((GameSession) (objectLocal26)).applyQueuedPlayerBoardUpdate(39, integerLocal30);
                          }
                        }
                        integerLocal30++;
                      }
                      ((GameSession) (objectLocal26)).mixedSupport028State0001.finishGameWithWinner(integerLocal27, (byte) -70);
                      ((GameSession) (objectLocal26)).queueMatchResultBanner(100);
                      if (((GameSession) (objectLocal26)).integerState0612 >= 0) {
                        AccountValidationResult.clearMainMenuState(true);
                      }
                      if (integerLocal27 < 0 ||
                        ((GameSession) (objectLocal26)).booleanState0142) {
                        ((GameSession) (objectLocal26)).setGameMusicTrack(ChatInputAndFrameSupport.musicTrackState0006, 0);
                      } else {
                        ((GameSession) (objectLocal26)).setGameMusicTrack(PlayerNamePrompt.musicTrackState0001, 0);
                      }
                      EmailLoginCredentials.booleanState0124 = true;
                      continue scanLoop2;
                    }
                    if (71 == HashNode.integerState0070) {
                      ((GameSession) (objectLocal26)).mixedSupport028State0001.integerState0170 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -45);
                      continue scanLoop2;
                    }
                    if (HashNode.integerState0070 == 72) {
                      ((GameSession) (objectLocal26)).mixedSupport028State0001.integerState0171 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -19);
                      continue scanLoop2;
                    }
                    if (HashNode.integerState0070 == 73) {
                      ((GameSession) (objectLocal26)).mixedSupport028State0001.integerState0169 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -77);
                      continue scanLoop2;
                    }
                    if (HashNode.integerState0070 == 74) {
                      ((GameSession) (objectLocal26)).integerState0613 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -31);
                      ((GameSession) (objectLocal26)).mixedSupport028State0001.integerState0170 = ((GameSession) (objectLocal26)).mixedSupport028State0001.integerState0170 & ~((GameSession) (objectLocal26)).integerState0613;
                      ((GameSession) (objectLocal26)).mixedSupport028State0001.integerState0169 = ((GameSession) (objectLocal26)).mixedSupport028State0001.integerState0169 & ~((GameSession) (objectLocal26)).integerState0613;
                      continue scanLoop2;
                    }
                    break;
                  }
                  this.dispatchCommonPacket((byte) 126);
                  continue scanLoop2;
                }
              } else {
                AccountCreationResultPanel.flushOutgoingClientPackets(4792, 0);
                stackIntegerLocal19 = byteArgument1;
                stackIntegerLocal20 = 49;
              }
              if (stackIntegerLocal19 < stackIntegerLocal20) {
                DekoBlokoClient.getEmailValidationError((String) null, 33);
              }
              if (null != MenuBackgroundState.rgbSpriteState0020 &&
                AlphaWidgetContainer.integerState0188 <= 0) {
                stackIntegerLocal21 = 0;
              } else {
                stackIntegerLocal21 = 1;
              }
              integerLocal25 = stackIntegerLocal21;
              if (LoginCredentialPayload.booleanState0049) {
                integerLocal25 = SecondaryNodeHashTable.booleanState0122 ? 1 : 0;
              }
              if (MultiplayerSessionState.booleanState0042) {
                integerLocal25 = ValidatedTextField.booleanState0128 ? 1 : 0;
              }
              if (integerLocal25 != 0) {
                ClientThemeSetup.integerState0067 = 0;
              }
              if (RichTextLayout.canAttemptAccountReconnect((byte) -60)) {
                integerLocal27 = this.reconnectAndResendRequests((byte) 125);
                if (integerLocal27 == 0 ||
                  integerLocal27 == 1) {
                  if (1 != integerLocal27) {
                    if (IterableNodeCollection.booleanState0193) {
                      ModelDecodingAndLobbyLabels.clearActiveGameSessions((byte) -123);
                      StartupLogoAndNoticeState.booleanState0053 = true;
                      if (LoginCredentialPayload.booleanState0049) {
                        AccountCreationResultPanel.showClientMessageDialog(1, -99, false, 0, true, AccountFlowStage.stringState0017);
                      }
                      ComponentContainer.renderingSupport007State0006 = GameMenuAndAccountSupport.buildGameMenu(false, false, 0, false, false, 32357, false, false);
                      DisplayMode.showProgressConfirmationOrContinue(false, 96);
                      IterableNodeCollection.booleanState0193 = false;
                      LoginCredentialPayload.booleanState0049 = false;
                      MultiplayerSessionState.booleanState0042 = false;
                      LoginCredentials.dismissChatComposerForLoading(-100);
                      HighscoreTableRequests.booleanState0005 = false;
                    }
                    UsernameLoginCredentials.booleanState0227 = false;
                    LobbyMatchSetupSupport.booleanState0118 = false;
                    if (integerLocal51 != 0) {
                      UsernameLoginCredentials.booleanState0227 = true;
                      LobbyMatchSetupSupport.booleanState0118 = true;
                    }
                  } else {
                    UsernameLoginCredentials.booleanState0227 = true;
                    LobbyMatchSetupSupport.booleanState0118 = true;
                  }
                }
                integerLocal30 = 0;
                if (integerLocal27 == 2) {
                  integerLocal30 = 1;
                }
                if (IterableNodeCollection.booleanState0193 ||
                  LobbyMatchSetupSupport.booleanState0118 ||
                  UsernameLoginCredentials.booleanState0227) {
                  integerLocal30 = 1;
                }
                if (!RichTextLayout.canAttemptAccountReconnect((byte) -88)) {
                  integerLocal30 = 0;
                }
                if (integerLocal30 != 0) {
                  LoginCredentialKind.advanceToAccountLoginStage(false);
                }
              }
              ArchiveProvider.advanceMenuBackgroundAnimation(0);
              if (GameAssets.booleanState0176 &&
                !HighscoreTableRequests.booleanState0005 &&
                LoginCredentials.musicTrackState0004 != PcmPlayerService.musicTrackState0005) {
                MusicTrackPlayback.startMusicTrack(256, LoginCredentials.musicTrackState0004, true);
              }
              return;
            }
          }
        } catch (java.lang.RuntimeException caughtParameterLocal53) {
          caughtExceptionLocal22 = caughtParameterLocal53;
          runtimeExceptionLocal24 = caughtExceptionLocal22;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal24), "client.Q(" + byteArgument1 + ')');
        }
    }

    public static void clearDekoBlokoGlobals(byte byteArgument1) {
        RuntimeException caughtExceptionLocal1 = null;
        RuntimeException runtimeExceptionLocal2 = null;
        try {
          stringState0096 = null;
          byteArrayState0004 = null;
          stringState0095 = null;
          rawSoundState0005 = null;
          rgbSpriteArrayState0007 = null;
          if (byteArgument1 != -56) {
            rgbSpriteArrayState0007 = (RgbSprite[]) null;
          }
          rgbSpriteArrayState0006 = null;
          stringState0097 = null;
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal3) {
          caughtExceptionLocal1 = caughtParameterLocal3;
          runtimeExceptionLocal2 = caughtExceptionLocal1;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal2), "client.U(" + byteArgument1 + ')');
        }
    }

    public DekoBlokoClient() {
    }

    final void prepareGameShutdown(int integerArgument1) {
        RuntimeException caughtExceptionLocal1 = null;
        RuntimeException runtimeExceptionLocal2 = null;
        try {
          if (SceneWidgetNode.pcmPlayerState0002 != null) {
            SceneWidgetNode.pcmPlayerState0002.dispose();
          }
          if (integerArgument1 != 0) {
            return;
          }
          if (null != LobbyMenuAndAudioState.pcmPlayerState0001) {
            LobbyMenuAndAudioState.pcmPlayerState0001.dispose();
          }
          if (null != MultiplayerRankingTable.fullscreenCanvasState0001) {
            WidgetStateStyle.exitFullscreen(false);
          }
          LobbyListPane.shutdownClientInputAndConnection((byte) 88);
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal3) {
          caughtExceptionLocal1 = caughtParameterLocal3;
          runtimeExceptionLocal2 = caughtExceptionLocal1;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal2), "client.I(" + integerArgument1 + ')');
        }
    }

    private final void updateScreensAndTransitions(int integerArgument1, boolean booleanArgument2) {
        GameMenuPanel stackRenderingSupport007Local1 = null;
        int stackIntegerLocal2 = 0;
        boolean stackBooleanLocal3 = false;
        int stackIntegerLocal4 = 0;
        boolean stackBooleanLocal5 = false;
        int stackIntegerLocal6 = 0;
        int stackIntegerLocal7 = 0;
        boolean stackBooleanLocal8 = false;
        RuntimeException caughtExceptionLocal9 = null;
        int integerLocal10 = 0;
        RuntimeException runtimeExceptionLocal11 = null;
        int integerLocal12 = 0;
        int integerLocal13 = 0;
        int integerLocal14 = 0;
        int integerLocal15 = 0;
        int integerLocal16 = 0;
        int integerLocal17 = 0;
        int integerLocal18;
        int integerLocal19;
        int integerLocal20;
        integerLocal17 = obfuscationControl ? 1 : 0;
        try {
          if (integerArgument1 != 30661) {
            return;
          }
          if (PopupActionMenu.integerState0241 != PopupActionMenu.integerState0249) {
            if (LobbyRoomRow.integerState0847 == PopupActionMenu.integerState0249) {
              ReturnedShape.integerState0694 = ReturnedShape.integerState0694 + 1;
              if (ReturnedShape.integerState0694 != 16) {
                return;
              }
              if (!CacheWorkQueue.booleanState0079) {
                ChatAndAccountState.returnToLoginScreen(integerArgument1 - 30553);
                if (integerLocal17 != 0) {
                  AccountFormSupport.returnToAccountLoginView((byte) -126);
                }
              } else {
                AccountFormSupport.returnToAccountLoginView((byte) -126);
              }
              PopupActionMenu.integerState0249 = ValidationStatusIcon.integerState0238;
              if (integerLocal17 == 0) {
                return;
              }
            }
            if (~PopupActionMenu.integerState0249 != ~ValidationStatusIcon.integerState0238) {
              ReturnedShape.integerState0694 = ReturnedShape.integerState0694 - 1;
              if (ReturnedShape.integerState0694 != 0) {
                return;
              }
              PopupActionMenu.integerState0249 = PopupActionMenu.integerState0241;
              if (integerLocal17 == 0) {
                return;
              }
            }
            boolean frameRemainderLocal21 = true;
            if (!StandardContentDialog.isOfflineMode(-30146)) {
              if (null != LoginCredentialKind.mixedSupport072State0001) {
                NetworkArchiveRequestManager.enqueueHighscoreSubmission(3, (byte) 85, LoginCredentialKind.mixedSupport072State0001);
              }
              InteractiveComponent.closeClientMessageDialog(integerArgument1 - 31870);
              if (1 != ClientStartupRouteState.integerState0224) {
                if (2 != ClientStartupRouteState.integerState0224) {
                  if (ClientStartupRouteState.integerState0224 != 3) {
                    if (ClientStartupRouteState.integerState0224 == 4) {
                      DisplayMode.showProgressConfirmationOrContinue(false, integerArgument1 - 30547);
                      frameRemainderLocal21 = (integerLocal17 != 0);
                    }
                    if (frameRemainderLocal21) {
                      if (ClientStartupRouteState.integerState0224 != 5) {
                        if (ClientStartupRouteState.integerState0224 == 6) {
                          MultiplayerRankingTable.renderingSupport007State0003 = MarkerSliderPainter.createChallengeHighscoresMenu(-44, false);
                          frameRemainderLocal21 = (integerLocal17 != 0);
                        }
                        if (frameRemainderLocal21) {
                          if (ClientStartupRouteState.integerState0224 != 8) {
                            if (7 != ClientStartupRouteState.integerState0224) {
                              throw new IllegalStateException(Integer.toString(ClientStartupRouteState.integerState0224));
                            }
                            ContentTransitionDialog.renderingSupport007State0002 = ArchiveHandshakeAndRasterSupport.createMultiplayerRankingsMenu(false, 415);
                            frameRemainderLocal21 = (integerLocal17 != 0);
                          }
                          if (frameRemainderLocal21) {
                            HighscoreTableRequests.renderingSupport007State0001 = FullscreenStatusDialog.createStaminaHighscoresMenu((byte) 82, false);
                            frameRemainderLocal21 = (integerLocal17 != 0);
                          }
                        }
                      }
                      if (frameRemainderLocal21) {
                        LocalPlayerAndMenuState.renderingSupport007State0005 = IterableNodeCollection.createAchievementsMenu(PopupAndWidgetState.integerArrayState0172, false, 0, -111);
                        if (integerLocal17 != 0) {
                          HuffmanCodec.openFullscreenOrShowNotice(2, true);
                          PlayerNameAvailabilityValidator.requestMultiplayerEntry(0, true);
                          GameplayControls.startMasterChallengeOrShowUnlockNotice(true, (byte) -53);
                        }
                      }
                    }
                  } else {
                    HuffmanCodec.openFullscreenOrShowNotice(2, true);
                    if (integerLocal17 != 0) {
                      PlayerNameAvailabilityValidator.requestMultiplayerEntry(0, true);
                      GameplayControls.startMasterChallengeOrShowUnlockNotice(true, (byte) -53);
                    }
                  }
                } else {
                  PlayerNameAvailabilityValidator.requestMultiplayerEntry(0, true);
                  if (integerLocal17 != 0) {
                    GameplayControls.startMasterChallengeOrShowUnlockNotice(true, (byte) -53);
                  }
                }
              } else {
                GameplayControls.startMasterChallengeOrShowUnlockNotice(true, (byte) -53);
              }
            }
            PopupActionMenu.integerState0249 = BucketBoard.integerState0452;
            if (integerLocal17 == 0) {
              return;
            }
          }
          boolean frameCompletedLocal22 = true;
          boolean frameRemainderLocal23 = true;
          integerLocal10 = 0;
          integerLocal12 = 0;
          if (!booleanArgument2) {
            if (null != ComponentContainer.renderingSupport007State0006) {
              if (DebouncedFieldValidator.booleanState0006) {
                ChatHistoryAndReportState.renderingSupport007State0007.updateSaveResultsMenu((byte) -96);
                frameRemainderLocal23 = (integerLocal17 != 0);
              }
              if (frameRemainderLocal23) {
                if (!BucketBoard.booleanState0109) {
                  if (!AbuseReportPanel.booleanState0114) {
                    if (!LoginCredentialPayload.booleanState0048) {
                      if (!LobbyRoomRow.booleanState0203) {
                        if (SecondaryNodeHashTable.booleanState0121) {
                          GameMenuAndAccountSupport.renderingSupport007State0004.updateInstructionsMenu(2824);
                          frameRemainderLocal23 = (integerLocal17 != 0);
                        }
                        if (frameRemainderLocal23) {
                          if (!InterfaceGeometryAndChatSupport.booleanState0058) {
                            ComponentContainer.renderingSupport007State0006.updateMainMenu(128);
                            frameRemainderLocal23 = (integerLocal17 != 0);
                          }
                          if (frameRemainderLocal23) {
                            LocalPlayerAndMenuState.advanceOtherMenuClosingAnimations((GameMenuPanel) null, (byte) 95);
                            SoftwareFramebuffer.prepareMembershipBenefitsAssets(false);
                            integerLocal13 = GuestPlayConfirmationForm.updateMembershipSlides(0, true);
                            if (1 == integerLocal13 ||
                              integerLocal13 == 2) {
                              InterfaceGeometryAndChatSupport.booleanState0058 = false;
                              stackRenderingSupport007Local1 = ComponentContainer.renderingSupport007State0006;
                              stackIntegerLocal2 = integerArgument1 ^ -30662;
                              stackBooleanLocal3 = (integerLocal13 == 2);
                              ((GameMenuPanel) (Object) stackRenderingSupport007Local1).resetMenuPointerSelection(stackIntegerLocal2, stackBooleanLocal3);
                            }
                            if (3 == integerLocal13) {
                              QuickChatPhraseArchive.openSubscriptionPage((byte) -65, DraggableWidgetContainer.getActiveApplet(25144));
                            }
                            frameRemainderLocal23 = (integerLocal17 != 0);
                          }
                        }
                      }
                      if (frameRemainderLocal23) {
                        ContentTransitionDialog.renderingSupport007State0002.updateMultiplayerRankingsMenu(-8622);
                        frameRemainderLocal23 = (integerLocal17 != 0);
                      }
                    }
                    if (frameRemainderLocal23) {
                      HighscoreTableRequests.renderingSupport007State0001.updateStaminaHighscoresMenu((byte) 101);
                      frameRemainderLocal23 = (integerLocal17 != 0);
                    }
                  }
                  if (frameRemainderLocal23) {
                    MultiplayerRankingTable.renderingSupport007State0003.updateChallengeHighscoresMenu((byte) -63);
                    frameRemainderLocal23 = (integerLocal17 != 0);
                  }
                }
                if (frameRemainderLocal23) {
                  LocalPlayerAndMenuState.renderingSupport007State0005.updateAchievementsMenu(-114);
                  frameRemainderLocal23 = (integerLocal17 != 0);
                }
              }
            }
            if (frameRemainderLocal23) {
              if (HighscoreTableRequests.booleanState0005) {
                if (IterableNodeCollection.booleanState0193) {
                  integerLocal10 = 1;
                  if (ComponentContainer.renderingSupport007State0006 == null &&
                    !RichTextLayout.hasBlockingInterfaceOverlay((byte) 92)) {
                    stackIntegerLocal4 = 1;
                  } else {
                    stackIntegerLocal4 = 0;
                  }
                  integerLocal12 = stackIntegerLocal4;
                  frameRemainderLocal23 = (integerLocal17 != 0);
                }
                if (frameRemainderLocal23) {
                  integerLocal20 = ComponentContainer.gameSessionState0002.tickGameSession(2, true) ? 1 : 0;
                  while (integerLocal20 == 0) {
                    stackBooleanLocal5 = DualNodeDeque.pollKeyboardEventWithIntegerArgument(50);
                    if (integerLocal17 != 0) {
                      frameCompletedLocal22 = false;
                      break;
                    }
                    if (stackBooleanLocal5) {
                      integerLocal20 = ComponentContainer.gameSessionState0002.handleGameKeyboardInput(false) ? 1 : 0;
                      continue;
                    }
                    break;
                  }
                  if ((frameCompletedLocal22) &&
                    (integerLocal17 != 0 &&
                    IterableNodeCollection.booleanState0193)) {
                    integerLocal10 = 1;
                  }
                }
              } else {
                if (IterableNodeCollection.booleanState0193) {
                  integerLocal10 = 1;
                }
              }
            }
          }
          if (frameCompletedLocal22) {
            stackBooleanLocal5 = IterableNodeCollection.booleanState0193;
          }
          boolean frameRemainderLocal24 = true;
          boolean frameCompletedLocal25 = true;
          if (stackBooleanLocal5 &&
            !LobbyMatchSetupSupport.booleanState0118 &&
            !UsernameLoginCredentials.booleanState0227) {
            if (LoginCredentialPayload.booleanState0049 &&
              LoginCredentials.booleanState0085) {
              integerLocal10 = 0;
            }
            ModalDialogHost.updateLobbyInterfaceAndFlushActions(integerLocal10 != 0, -3051);
            if (MultiplayerSessionState.booleanState0042) {
              UiComponent.gameSessionState0001.tickGameSession(2, integerLocal12 != 0);
            }
            if (LoginCredentialPayload.booleanState0049) {
              StandardContentDialog.updateChatComposerForLobby(180, 320, false, integerLocal12 != 0);
              if (LoginCredentials.booleanState0085) {
                integerLocal12 = 0;
              }
              ComponentContainer.gameSessionState0002.tickGameSession(2, integerLocal12 != 0);
            }
            while (DualNodeDeque.pollKeyboardEventWithIntegerArgument(-123)) {
              if (integerLocal17 != 0) {
                frameCompletedLocal25 = false;
                break;
              }
              if (null != MenuBackgroundState.rgbSpriteState0020 &&
                AlphaWidgetContainer.integerState0188 <= 0) {
                stackIntegerLocal6 = 0;
              } else {
                stackIntegerLocal6 = 1;
              }
              integerLocal18 = stackIntegerLocal6;
              if (LoginCredentialPayload.booleanState0049) {
                integerLocal18 = SecondaryNodeHashTable.booleanState0122 ? 1 : 0;
              }
              if (MultiplayerSessionState.booleanState0042) {
                integerLocal18 = ValidatedTextField.booleanState0128 ? 1 : 0;
              }
              boolean frameRemainderLocal26 = true;
              if (!booleanArgument2) {
                if ((LoginCredentialPayload.booleanState0049) &&
                  (frameRemainderLocal26 = !(!StartupLogoAndNoticeState.handleChatKeyboardInput(13, 12, 15, (byte) -83)))) {
                  continue;
                }
                if ((frameRemainderLocal26) &&
                  (integerLocal18 != 0)) {
                  QuickChatMenu.handleLobbyOverlayInput(12, 15, 13, (byte) 69);
                }
              }
              if (MultiplayerSessionState.booleanState0042 &&
                integerLocal12 != 0) {
                UiComponent.gameSessionState0001.handleGameKeyboardInput(false);
              }
              if (LoginCredentialPayload.booleanState0049 &&
                integerLocal12 != 0) {
                ComponentContainer.gameSessionState0002.handleGameKeyboardInput(false);
              }
            }
          }
          if ((frameCompletedLocal25) &&
            (frameRemainderLocal24 = !(IterableNodeCollection.booleanState0193))) {
            AppletNavigationContext.advanceMenuScrollAndTransition(-29550);
          }
          if ((frameRemainderLocal24) &&
            (DualNodeDeque.getLongestLobbyTransitionCountdown(integerArgument1 - 58860) == 0)) {
            SocketFactory.clearStaleLobbyInterfaceState((byte) 68);
          }
          if (MenuBackgroundState.rgbSpriteState0020 != null &&
            AlphaWidgetContainer.integerState0188 <= 0) {
            stackIntegerLocal7 = 0;
          } else {
            stackIntegerLocal7 = 1;
          }
          integerLocal19 = stackIntegerLocal7;
          if (LoginCredentialPayload.booleanState0049) {
            integerLocal19 = SecondaryNodeHashTable.booleanState0122 ? 1 : 0;
          }
          if (MultiplayerSessionState.booleanState0042) {
            integerLocal19 = ValidatedTextField.booleanState0128 ? 1 : 0;
          }
          if (integerLocal19 == 0) {
            if (!(AlphaWidgetContainer.integerState0188 <= 0)) {
              AlphaWidgetContainer.integerState0188 = AlphaWidgetContainer.integerState0188 - 1;
              if ((integerLocal17 != 0) &&
                (AlphaWidgetContainer.integerState0188 < CheckboxWidget.integerState0149)) {
                AlphaWidgetContainer.integerState0188 = AlphaWidgetContainer.integerState0188 + 1;
              }
            }
          } else {
            if (AlphaWidgetContainer.integerState0188 < CheckboxWidget.integerState0149) {
              AlphaWidgetContainer.integerState0188 = AlphaWidgetContainer.integerState0188 + 1;
            }
          }
          boolean frameRemainderLocal27 = true;
          integerLocal14 = CheckboxWidget.integerState0149 * CheckboxWidget.integerState0149;
          integerLocal15 = -(AlphaWidgetContainer.integerState0188 * AlphaWidgetContainer.integerState0188) + integerLocal14;
          integerLocal16 = RichTextLayout.integerState0157 + 120 * integerLocal15 / integerLocal14;
          RememberedLoginMethod.positionChatPanelAtVerticalOffset(integerLocal16, -32);
          if (MenuAndChatPrivacySupport.rgbSpriteState0060 == MenuBackgroundState.rgbSpriteState0020 &&
            DualNodeDeque.getLongestLobbyTransitionCountdown(integerArgument1 - 58860) == 0) {
            if (HighscoreTableRequests.booleanState0005) {
              ProxyAuthenticationRequiredException.booleanState0024 = false;
              if (ComponentContainer.gameSessionState0002 != null &&
                ComponentContainer.gameSessionState0002.integerState0623 < 38) {
                MenuAndChatPrivacySupport.rgbSpriteState0060 = NanoFrameTimer.rgbSpriteArrayState0009[ComponentContainer.gameSessionState0002.mixedSupport028State0001.integerState0166];
              }
              if (MultiplayerSessionState.booleanState0042) {
                MenuAndChatPrivacySupport.rgbSpriteState0060 = NanoFrameTimer.rgbSpriteArrayState0009[UiComponent.gameSessionState0001.mixedSupport028State0001.integerState0166];
              }
              stackBooleanLocal8 = !(IterableNodeCollection.booleanState0193);
              MouseInput.booleanState0223 = stackBooleanLocal8;
              frameRemainderLocal27 = (integerLocal17 != 0);
            }
            if (frameRemainderLocal27) {
              if (IterableNodeCollection.booleanState0193) {
                ProxyAuthenticationRequiredException.booleanState0024 = false;
                MouseInput.booleanState0223 = false;
                MenuAndChatPrivacySupport.rgbSpriteState0060 = null;
                if (integerLocal17 != 0) {
                  ProxyAuthenticationRequiredException.booleanState0024 = true;
                  MenuAndChatPrivacySupport.rgbSpriteState0060 = TabbedPane.rgbSpriteState0058;
                  MouseInput.booleanState0223 = true;
                }
              } else {
                ProxyAuthenticationRequiredException.booleanState0024 = true;
                MenuAndChatPrivacySupport.rgbSpriteState0060 = TabbedPane.rgbSpriteState0058;
                MouseInput.booleanState0223 = true;
              }
            }
          }
          if (MenuAndChatPrivacySupport.rgbSpriteState0060 != MenuBackgroundState.rgbSpriteState0020) {
            MenuTransitionTimer.integerState0848 = MenuTransitionTimer.integerState0848 + 1;
            if (30 <= MenuTransitionTimer.integerState0848) {
              MenuTransitionTimer.integerState0848 = 0;
              MenuBackgroundState.rgbSpriteState0020 = MenuAndChatPrivacySupport.rgbSpriteState0060;
              IconLabelWidget.booleanState0151 = MouseInput.booleanState0223;
            }
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal28) {
          caughtExceptionLocal9 = caughtParameterLocal28;
          runtimeExceptionLocal11 = caughtExceptionLocal9;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal11), "client.O(" + integerArgument1 + ',' + booleanArgument2 + ')');
        }
    }

    final void releaseGameResources(int integerArgument1) {
        DekoBlokoClient.clearDekoBlokoGlobals((byte) -56);
        AchievementPopupEntry.clearStaticReferences((byte) 101);
        NodeDeque.clearStaticReferences((byte) 79);
        InterfaceSpriteThemeBuilder.clearStaticReferences(112);
        SceneWidgetNode.clearStaticReferences(710);
        KeyboardInputHandler.clearStaticReferences(128);
        TranslatedUiText.clearLocalizedLobbyWidgetAndLabels((byte) -33);
        KeyboardEventState.clearStaticReferences(true);
        ContextualClientException.resetStaticState((byte) -9);
        GameApplet.clearAppletSharedClientReferences(6);
        AsyncUrlDownload.clearStaticReferences(false);
        MouseInput.clearStaticReferences(true);
        MouseWheelInput.clearStaticReferences(64);
        SoftwareRaster.clearStaticReferences();
        ResourceArchive.clearStaticReferences(127);
        MatchMusicAndLobbyRequests.clearStaticReferences(122);
        LobbyAssetsAndLogoEffects.clearStaticReferences(-117);
        PacketBuffer.clearStaticReferences(8);
        ClientInputAndArtworkState.clearStaticReferences(78);
        AchievementsAndQuickChatState.clearStaticReferences(false);
        ClientStartupRouteState.clearStaticReferences((byte) -108);
        SoundAndChatReportSupport.clearStaticReferences(true);
        LoginAndBoardViewState.clearStaticReferences(121);
        StartupScreenshotAndLobbySupport.clearStaticReferences((byte) 82);
        PopupAndWidgetState.resetStaticState(false);
        MatchSeedAndInterfaceState.resetStaticState(126);
        SessionAndPrivateChatState.resetStaticState(23358);
        ChatMessage.clearStaticReferences(-21128);
        AccountRequestAndQuickChatSupport.clearStaticReferences((byte) -46);
        GameAssets.clearAccountAndMatchResultReferences((byte) -105);
        AnimatedMenuBackground.clearStaticReferences(89);
        StartupFrameRenderer.clearStaticReferences(-114);
        FrameTimer.clearFrameTimerSharedUiReferences((byte) -120);
        Framebuffer.clearStaticReferences(24744);
        StartupArchiveLoadQueue.clearStaticReferences(12623);
        FullscreenCanvas.clearStaticReferences(-100);
        DisplayModeController.clearStaticReferences((byte) -91);
        ArchiveNetworkClient.clearStaticReferences((byte) 115);
        CacheWorkQueue.clearStaticReferences(0);
        Js5ArchiveManager.clearStaticReferences((byte) 0);
        BufferedFile.clearStaticReferences((byte) -73);
        BufferedSocket.clearStaticReferences(-11657);
        SoundCache.clearStaticReferences(113);
        PcmPlayer.clearStaticReferences();
        MusicTrack.clearStaticReferences(31158);
        MidiSynthesizer.clearStaticReferences();
        GameMenuPanel.clearGameMenuPanelStatics(126);
        GameSession.resetStaticState(false);
        RootInterfaceState.clearStaticReferences(8);
        AppletNavigationContext.clearStaticReferences(0);
        MultiplayerRankingResponses.resetStaticState((byte) -75);
        BucketBoard.clearStaticReferences(36);
        HashNode.clearDeclaredStaticReferences(25189);
        QuickChatAndWidgetSupport.clearStaticReferences(18);
        LobbyPanelRenderer.clearStaticReferences(78);
        ContactListState.clearStartupAndValidationAssets(36);
        PcmPlayerService.clearStaticReferences(-120);
        ClientNoticeAndTextTables.clearStaticReferences(103);
        LobbyConnectionAndDisplaySupport.clearStaticReferences(true);
        SceneWidget.clearDeclaredStaticReferences((byte) 77);
        LobbyRoomRow.clearLobbyRoomAndAccountReferences((byte) 116);
        SecondaryNodeHashTable.clearStaticReferences(-121);
        LobbyPlayerRow.discardDeclaredStaticReferences(-18263);
        AbstractSprite.clearStaticReferences(0);
        DualNode.releaseDeclaredStaticReferences(-106);
        PopupLayoutAndChatInputSupport.clearStaticReferences(true);
        AppletResizeAndConnectionState.clearStaticReferences(110);
        ChatAndAccountState.clearStaticReferences(-96);
        ChatFilterAndMembershipState.clearStaticReferences(-114);
        ModalDialogHost.clearStaticReferences((byte) 102);
        AccountCreationResultPanel.clearAccountCreationPanelStaticReferences(0);
        ProgressDialog.clearLoginAndGameNoticeLabels((byte) 89);
        StandardContentDialog.clearStaticReferences((byte) 24);
        ProgressMessageDialog.resetDeclaredStaticReferences(15);
        AccountRegistrationPanel.clearStaticReferences(true);
        GuestPlayConfirmationForm.clearStaticReferences((byte) 1);
        LoginPanel.clearStaticReferences(0);
        DisplayNameSelectionPanel.clearStaticReferences(3);
        LoginCredentials.clearStaticReferences((byte) 101);
        WidgetThemeAndTooltipRenderer.clearStaticReferences(23302);
        LobbyGameAndFriendState.clearStaticReferences(0);
        IntrusiveNodeHashTable.clearStaticReferences(-61);
        PcmResampler.clearStaticReferences(23369);
        AppletSessionCookie.clearStaticReferences(-1);
        ArchiveIndex.clearStaticReferences((byte) -67);
        GzipDecompressor.clearStaticReferences(-13495);
        ArchiveProvider.clearStaticReferences((byte) 91);
        HighscoreTableRequests.clearStaticReferences(119);
        Sprite.clearStaticReferences(-27983);
        BitmapFont.clearStaticReferences();
        ClientNoticeAndOverlaySupport.clearStaticReferences((byte) -32);
        ClientNoticeLayout.resetStaticState(3);
        ChatHistoryAndReportState.clearStaticReferences((byte) -120);
        LocalPlayerAndMenuState.clearStaticReferences((byte) -128);
        LobbyOptionAndOverlaySupport.clearStaticReferences(true);
        LobbyOptionsArtwork.clearStaticReferences(-117);
        SocialPromptAndQuickChatSupport.clearStaticReferences(108);
        IconLabelWidget.clearGameOptionDescriptions(77);
        VerticalScrollPane.discardDeclaredStaticReferences(48);
        LabeledCheckboxWidget.discardDeclaredStaticReferences(3);
        VerticalScrollbar.discardDeclaredStaticReferences(32);
        PopupActionMenu.resetStaticState(-2);
        LobbyListPane.clearStaticReferences((byte) -94);
        PlayerContextMenu.clearStaticReferences((byte) -103);
        AbuseReportPanel.discardDeclaredStaticReferences(256);
        LobbySocialTabs.clearStaticReferences((byte) -112);
        GameMenuOption.clearStaticReferences((byte) 102);
        MenuSelectionInput.clearStaticReferences(-28610);
        GameplayControls.clearLobbyBrowserAndChatReferences((byte) -93);
        ChatHistoryState.clearStaticReferences(-18551);
        MenuTransitionTimer.resetStaticState(27067);
        LobbyLabelsAndMode.resetStaticState(false);
        GameTextResources.resetStaticState(-109);
        HuffmanCodec.clearStaticReferences((byte) -91);
        MenuBackgroundState.clearStaticReferences(-9724);
        NineSliceSprite.clearStaticReferences((byte) -94);
        BoardArtworkAndLabels.clearBoardArtworkAndLabels(-22811);
        LobbyPacketAndAccountSupport.clearLobbyAndAccountAssets(-1);
        MenuEffectsAndRankingRequests.clearStaticReferences(0);
        GameBoardSet.clearStaticReferences(92);
        ReturnedShapeCache.clearStaticReferences(2);
        ScorePopup.clearStaticReferences((byte) -82);
        AnimatedTileRegion.clearStaticReferences(127);
        PlayerMenuAndTooltipSupport.resetStaticState((byte) 110);
        CipherPacketBuffer.resetStaticState((byte) 120);
        MusicTrackPlayback.clearStaticReferences(14925);
        AccountFormSupport.clearLobbyPanelAndTileAssets(2);
        ClientTextAndPackedDataSupport.resetStaticState(-66);
        LoginCredentialKind.clearStaticReferences(98);
        LoginCredentialPayload.clearConnectionStatusLabels(true);
        IsaacRandom.clearStaticReferences((byte) -78);
        LobbyPanelTransitions.clearStaticReferences((byte) 126);
        ReturnedShape.clearSoundLoadingAndChatLabels(false);
        AnimatedTextPopup.clearStaticReferences(123);
        ReturnedShapeUpdate.resetStaticState(121);
        ChatVisibilityAndOptionSupport.clearStaticReferences(10140);
        PointerAndDialogHitTestState.clearStaticReferences(62);
        BirthDateChatEnableForm.clearStaticReferences(-17690);
        StartupLogoAndNoticeState.clearStaticReferences((byte) -118);
        PolygonScanlineRasterizer.clearStaticReferences();
        AppletPageNavigation.clearStaticReferences(0);
        QuickChatHelpPanel.discardDeclaredStaticReferences(15338);
        NetworkArchiveRequestManager.clearStaticReferences(112);
        DualNodeDeque.clearCrcAndAccountNoticeReferences(1);
        NetworkArchiveRequest.clearSocialPromptAndArtworkReferences((byte) 106);
        SectorCacheStore.clearStaticReferences(-1643605936);
        ArchiveRequestManager.clearInvitationAndTextScratchReferences(true);
        CachedArchiveSource.clearStaticReferences(true);
        BoundedRandomAccessFile.clearStaticReferences(12741);
        ChatAndSpriteSupport.clearStaticReferences(-27513);
        ArchiveRequest.clearInputAndSocialMessageReferences((byte) -126);
        LoginResponseAndMatchAssets.clearStaticReferences((byte) 126);
        FullscreenStatusDialog.discardDeclaredStaticReferences(-30);
        DefaultTextWidgetRenderer.clearStaticReferences(-1);
        RasterViewport.clearStaticReferences();
        VorbisSample.clearStaticReferences();
        ArchiveHandshakeAndRasterSupport.clearStaticReferences(3805);
        ClientException.clearClientDialogSharedReferences((byte) -68);
        VertexMesh.clearStaticReferences((byte) 91);
        ChatInputAndFrameSupport.resetStaticState(2);
        ClientPlatformUtilities.clearStaticReferences(38);
        AccountNameState.clearStaticReferences(true);
        AccountAndLobbyLabels.clearStaticReferences(101);
        DelegatingCanvas.clearStaticReferences(16057);
        ModelDecodingAndLobbyLabels.clearStaticReferences((byte) 86);
        IntHashTable.clearStaticReferences(true);
        ByteStorage.clearStaticReferences(false);
        if (integerArgument1 < 75) {
          return;
        }
        try {
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.clearStaticReferences(true);
          ReflectionCheckRequest.clearStaticReferences(true);
          ByteArrayPoolSupport.clearStaticReferences((byte) 111);
          LobbyMatchSetupSupport.clearStaticReferences(-117);
          DiscardPromptAndLobbyOptions.clearStaticReferences((byte) -117);
          StatefulWidgetPainter.clearStaticReferences((byte) -102);
          DialWidgetPainter.clearStaticReferences((byte) -100);
          MarkerSliderPainter.clearStaticReferences((byte) 126);
          TextLayout.clearStaticReferences((byte) 126);
          UiComponent.clearComponentSharedClientReferences(54);
          ComponentDecorator.clearLobbyOptionControlsAndArtwork((byte) -79);
          ResizableModalDialog.clearSharedBoardAndMenuLabels((byte) 94);
          ModalDialog.clearStaticReferences(2);
          ComponentContainer.releaseDeclaredStaticReferences(116);
          NodeDequeCursor.clearStaticReferences((byte) -119);
          LocalIdentityAndFriendsPanel.clearStaticReferences(-5161);
          VorbisFloor.clearStaticReferences();
          MenuAndChatPrivacySupport.clearMenuNoticeAndArtworkReferences((byte) -128);
          UiTextAndColourSupport.clearStaticReferences(29047);
          EmailDomainLabelValidator.clearStaticReferences((byte) -52);
          LobbyMenuAndAudioState.clearStaticReferences(-48);
          QuickChatMenu.clearStaticReferences((byte) 34);
          QuickChatCategoryArchive.clearProgressPanelSprite((byte) 82);
          QuickChatPhraseArchive.resetStaticState(30553);
          QuickChatCategory.clearStaticReferences((byte) -17);
          QuickChatPhrase.resetStaticState(0);
          WeightedObjectCache.clearSocialPanelSharedReferences((byte) 92);
          TileSpriteAssets.clearTileSpriteAndUiReferences((byte) 117);
          ThemeTips.clearStaticReferences(false);
          SocketFactory.clearStaticReferences((byte) -37);
          ProxyAuthenticationRequiredException.clearClientLoginAndWidgetReferences((byte) 91);
          NanoFrameTimer.clearTimerSharedLobbyAndGuideReferences(72);
          SoftwareFramebuffer.clearDeclaredStaticReferences(-119);
          InterfaceGeometryAndChatSupport.clearStaticReferences(79);
          DisplayMode.clearStaticReferences(true);
          WhirlpoolHasher.clearStaticReferences(-20007);
          SynthesizerVoice.clearStaticReferences();
          ClientNoticeAndMenuFrameState.clearStaticReferences(25988);
          TileSpriteRenderer.resetStaticState(124);
          LobbyActionsAndArtworkSupport.clearStaticReferences((byte) 92);
          TooltipAndAccountSupport.clearTooltipAndAccountAssets(1);
          LabeledWidgetContainer.clearStaticReferences(-121);
          ValidatedTextField.clearStaticReferences((byte) 109);
          EditableTextField.clearTextFieldGlobals(81);
          ContentTransitionDialog.discardDeclaredStaticReferences(104);
          NameSuggestionsPanel.clearStaticReferences(1);
          RichTextWidget.clearStaticReferences((byte) 117);
          ValidationStatusIcon.clearStaticReferences(-99);
          AccountFieldStatusIndicator.resetStaticState((byte) 47);
          CheckboxWidget.clearStaticReferences(false);
          TextFieldValidator.clearFullscreenAndLobbyDisplayReferences(18966);
          ClientThemeSetup.clearStaticReferences((byte) 22);
          RegistrationAgreementPane.clearStaticReferences((byte) 106);
          DialWidget.clearStaticReferences(-59);
          MarkerSliderWidget.clearChallengeAndModeReferences(-109);
          TabbedPane.clearStaticReferences((byte) 105);
          PlayerNamePrompt.discardDeclaredStaticReferences(-102);
          AccountTextUtilities.clearStaticReferences((byte) -121);
          AccountDialogAndChatSupport.clearStaticReferences(573767765);
          BirthDateValidator.clearStaticReferences(119);
          BirthDateTextFields.resetStaticState(33);
          ArrayWidgetContainer.clearLobbySortAndWidgetReferences(true);
          BirthDateInput.clearStaticReferences(-20);
          RichTextLayout.clearDeclaredStaticReferences((byte) -37);
          DirectByteStorage.clearCommonInterfaceWidgetAndText(0);
          GrowableIntArray.clearStaticReferences(false);
          DraggableWidgetContainer.clearAppletLobbyWidgetsAndText(11344);
          DropTargetWidgetContainer.clearLobbyPaneSharedReferences(true);
          NodeHashTable.clearStaticReferences(0);
          IterableNodeCollection.clearSharedLobbyActionWidget((byte) 73);
          ObjectCacheEntry.clearLoginBufferAndCaptionSprites((byte) 46);
          QuickChatParameterKind.clearStaticReferences(2);
          StrongObjectCacheEntry.clearStaticReferences(8);
          ProxySocketFactory.clearStaticReferences(false);
          AudioFilter.clearStaticReferences();
          LoginProgressSupport.clearLoginProgressLabel(0);
          NodeHashTableIterator.clearStaticReferences(1714134600);
          SecondaryNodeDequeIterator.clearStaticReferences(8);
          HighscoreTableRequest.clearStaticReferences(93);
          HighscoreSubmission.clearStaticReferences(-1);
          HighscorePlayerNameEntry.clearSharedLobbyAndDrawReferences(3);
          DisplayNameAndMeshSupport.clearDialogOptionIndexesAndText(-21771);
          FramedButtonPainter.clearDeclaredStaticReferences(8);
          LinkWidgetPainter.clearOptionsAndBonusArtworkReferences((byte) 6);
          FramedAccountTextStyle.clearDeclaredStaticReferences(87);
          ChatHistorySupport.releaseDeclaredStaticReferences(38);
          MatchOptionsAndSpecialTileArt.clearStaticReferences(false);
          AlphaWidgetContainer.clearStaticReferences(0);
          LobbyContactRow.discardDeclaredStaticReferences(-78);
          MultiplayerRankingTable.clearStaticReferences((byte) -39);
          StartupArchiveLoadStep.clearStaticReferences((byte) 78);
          PlayerBoardUpdateQueue.clearStaticReferences(-19893);
          GameMenuAndAccountSupport.clearStaticReferences(30061);
          AchievementSubmission.clearAchievementAndNoticeReferences((byte) 22);
          LevelProgressStateRequest.clearStaticReferences(13820388);
          LevelProgressUpdate.clearStaticReferences(-45);
          AccountValidationRequest.clearStaticReferences(false);
          GameConnectionStage.clearStaticReferences(0);
          DelayedInboundPacket.clearStaticReferences(-73);
          AccountFlowStage.clearStaticReferences((byte) -47);
          AccountValidationResult.clearStaticReferences((byte) 121);
          DialogMessagePane.clearStaticReferences(true);
          RasterStateSnapshot.clearRasterSnapshotSharedReferences(2);
          RememberedLoginMethod.clearPlayerLabelAndIcon(-85);
          UsernameLoginCredentials.clearStartupArchiveAndLobbyAssets(7751);
          AlternateUsernameLoginCredentials.clearLobbyOptionControlReferences(-30349);
          EmailLoginCredentials.clearLobbyLookupAndArtwork((byte) 121);
          FullscreenNoticeType.clearStaticReferences((byte) -89);
          LobbyGameContextSupport.resetStaticState(22771);
          MultiplayerSessionState.clearStaticReferences((byte) -74);
          WidgetStateStyle.clearStaticReferences((byte) 86);
          TextLineMetrics.clearStaticReferences(-120);
          PlayerNameAvailabilityValidator.clearStaticReferences(62);
          PasswordValidator.clearStaticReferences(0);
          EmailFormatValidator.clearStaticReferences(9369);
          ConfirmedEmailAvailabilityValidator.clearEmailValidatorResources((byte) -68);
          AgeValidator.clearStaticReferences(127);
          MatchingFieldValidator.clearFullscreenAndQuickChatResources((byte) -112);
          ArchiveContainerDecoder.clearStaticReferences(28180);
          TextHotspotBounds.clearStaticReferences(-59);
          ValidationStatus.clearStaticReferences(20908);
          DebouncedFieldValidator.clearStaticReferences((byte) 127);
          EmailValidationError.clearStaticReferences(true);
          this.stringState0042 = null;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "client.J(" + integerArgument1 + ')');
        }
    }

    final void renderFrame(int integerArgument1) {
        int stackIntegerLocal1 = 0;
        int stackIntegerLocal2 = 0;
        int stackIntegerLocal3 = 0;
        boolean stackBooleanLocal4 = false;
        int stackIntegerLocal5 = 0;
        boolean stackBooleanLocal6 = false;
        RuntimeException caughtExceptionLocal7 = null;
        java.awt.Canvas canvasLocal8 = null;
        RuntimeException runtimeExceptionLocal9 = null;
        int integerLocal10 = 0;
        RgbSprite rgbSpriteLocal11 = null;
        int integerLocal12 = 0;
        int integerLocal13 = 0;
        long longLocal14 = 0L;
        long longLocal15 = 0L;
        int integerLocal16 = 0;
        int integerLocal17;
        integerLocal16 = obfuscationControl ? 1 : 0;
        try {
          canvasLocal8 = Js5ArchiveManager.getActiveCanvas(-86);
          if (AccountValidationRequest.shouldDrawStartupSequence((byte) -56)) {
            StartupFrameRenderer.drawStartupFrame(canvasLocal8, AccountValidationResult.isClientPresentationActive(integerArgument1 ^ 8512), -6351);
            return;
          }
          if (!GameAssets.booleanState0176) {
            DisplayNameSelectionPanel.drawClientStartupOverlay(true, canvasLocal8);
            return;
          }
          if (!DraggableWidgetContainer.isGameProgressReady(-1)) {
            RichTextWidget.setStartupProgress(100.0f, -81, ClientThemeSetup.stringState0048);
            DisplayNameSelectionPanel.drawClientStartupOverlay(true, canvasLocal8);
            return;
          }
          boolean frameRemainderLocal18 = true;
          ProgressDialog.applyRainbowSpriteTint(AgeValidator.rgbSpriteState0026, QuickChatParameterKind.rgbSpriteState0047, (byte) -109);
          if (ComponentContainer.renderingSupport007State0006 == null &&
            !RichTextLayout.hasBlockingInterfaceOverlay((byte) 111) && (!LoginCredentialPayload.booleanState0049 ||
            !LoginCredentials.booleanState0085)) {
            stackIntegerLocal1 = 1;
            frameRemainderLocal18 = false;
          }
          else {
            stackIntegerLocal1 = 0;
          }
          integerLocal10 = stackIntegerLocal1;
          if (0 == AccountDialogAndChatSupport.integerState0681) {
            ContentTransitionDialog.integerState0095 = LobbySocialTabs.integerState0039;
          }
          if (ContentTransitionDialog.integerState0095 <= 1) {
            ContextualClientException.booleanState0082 = false;
            if (integerLocal16 != 0) {
              HighscorePlayerNameEntry.rgbSpriteState0054.bindAsRenderTarget();
            }
          } else {
            HighscorePlayerNameEntry.rgbSpriteState0054.bindAsRenderTarget();
          }
          while (true) {
            if (AccountDialogAndChatSupport.integerState0681 == 0) {
              DialWidget.drawMenuBackgroundTransition((byte) 84);
            }
            if (ComponentContainer.gameSessionState0002 != null) {
              ComponentContainer.gameSessionState0002.drawGameSession(integerLocal10 != 0, AccountDialogAndChatSupport.integerState0681, ContentTransitionDialog.integerState0095, true, false);
            }
            if (null != UiComponent.gameSessionState0001) {
              UiComponent.gameSessionState0001.drawGameSession(integerLocal10 != 0, AccountDialogAndChatSupport.integerState0681, ContentTransitionDialog.integerState0095, true, false);
            }
            if (1 < ContentTransitionDialog.integerState0095) {
              AccountDialogAndChatSupport.integerState0681 = AccountDialogAndChatSupport.integerState0681 + 1;
              if (!ContextualClientException.booleanState0082 &&
                ContentTransitionDialog.integerState0095 > AccountDialogAndChatSupport.integerState0681) {
                continue;
              }
            }
            break;
          }
          if (1 < ContentTransitionDialog.integerState0095) {
            if (AccountDialogAndChatSupport.integerState0681 >= ContentTransitionDialog.integerState0095) {
              rgbSpriteLocal11 = AccountFieldStatusIndicator.rgbSpriteState0038;
              AccountFieldStatusIndicator.rgbSpriteState0038 = HighscorePlayerNameEntry.rgbSpriteState0054;
              ContextualClientException.booleanState0082 = true;
              AccountDialogAndChatSupport.integerState0681 = 0;
              HighscorePlayerNameEntry.rgbSpriteState0054 = rgbSpriteLocal11;
            }
            CachedArchiveSource.framebufferState0001.bindFramebufferRaster((byte) -113);
            AccountFieldStatusIndicator.rgbSpriteState0038.drawOpaque(0, 0);
          }
          if (null != ComponentContainer.gameSessionState0002) {
            ComponentContainer.gameSessionState0002.drawGameSession(integerLocal10 != 0, AccountDialogAndChatSupport.integerState0681, ContentTransitionDialog.integerState0095, false, false);
          }
          if (UiComponent.gameSessionState0001 != null) {
            UiComponent.gameSessionState0001.drawGameSession(integerLocal10 != 0, AccountDialogAndChatSupport.integerState0681, ContentTransitionDialog.integerState0095, false, false);
          }
          if (!HighscoreTableRequests.booleanState0005 &&
            !IterableNodeCollection.booleanState0193) {
            ComponentContainer.renderingSupport007State0006.drawTitleMenu(false);
            integerLocal12 = 0;
            if (null != ChatHistoryAndReportState.renderingSupport007State0007) {
              integerLocal12 = 1;
              ChatHistoryAndReportState.renderingSupport007State0007.drawSaveResultsMenu((byte) -75);
            }
            if (LocalPlayerAndMenuState.renderingSupport007State0005 != null) {
              integerLocal12 = 1;
              LocalPlayerAndMenuState.renderingSupport007State0005.drawAchievementsMenu((byte) 99);
            }
            if (null != MultiplayerRankingTable.renderingSupport007State0003) {
              MultiplayerRankingTable.renderingSupport007State0003.drawChallengeHighscoresMenu((byte) -48);
              integerLocal12 = 1;
            }
            if (null != HighscoreTableRequests.renderingSupport007State0001) {
              HighscoreTableRequests.renderingSupport007State0001.drawStaminaHighscoresMenu(123);
              integerLocal12 = 1;
            }
            if (null != ContentTransitionDialog.renderingSupport007State0002) {
              ContentTransitionDialog.renderingSupport007State0002.drawMultiplayerRankingsMenu((byte) 45);
              integerLocal12 = 1;
            }
            if (GameMenuAndAccountSupport.renderingSupport007State0004 != null) {
              GameMenuAndAccountSupport.renderingSupport007State0004.drawInstructionsMenu(2);
              integerLocal12 = 1;
            }
            if (InterfaceGeometryAndChatSupport.booleanState0058 &&
              MenuBackgroundState.rgbSpriteState0020 == MenuAndChatPrivacySupport.rgbSpriteState0060 &&
              integerLocal12 == 0) {
              StartupArchiveLoadStep.drawMembershipBenefitsScreen(390);
            }
          }
          if (LoginCredentialPayload.booleanState0049 &&
            LoginCredentials.booleanState0085) {
            stackIntegerLocal2 = 1;
          } else {
            stackIntegerLocal2 = 0;
          }
          integerLocal17 = stackIntegerLocal2;
          stackIntegerLocal3 = 88;
          stackBooleanLocal4 = (integerLocal17 == 0) && (ComponentContainer.renderingSupport007State0006 == null) && (StartupArchiveLoadQueue.shouldDrawClientFrame((byte) -128));
          AccountRegistrationPanel.drawClientPanelsAndOverlaysWithIntegerArgument(stackIntegerLocal3, stackBooleanLocal4);
          if (integerLocal17 != 0) {
            AccountTextUtilities.drawChatOverlayAndTooltip(false, StartupArchiveLoadQueue.shouldDrawClientFrame((byte) -128));
          }
          if (integerArgument1 != 320) {
            stringState0097 = (String) null;
          }
          if ((HighscoreTableRequests.booleanState0005 ||
            IterableNodeCollection.booleanState0193) &&
            ComponentContainer.renderingSupport007State0006 != null) {
            SoftwareRaster.darkenRectangleHalf(0, 0, 640, 480);
            ComponentContainer.renderingSupport007State0006.drawOptionsMenu(-26325);
            if (GameMenuAndAccountSupport.renderingSupport007State0004 != null) {
              GameMenuAndAccountSupport.renderingSupport007State0004.drawInstructionsMenu(2);
            }
          }
          if (DisplayNameSelectionPanel.isClientDialogOpen((byte) 99)) {
            SoftwareRaster.fillRectangleAlpha(320 - UsernameLoginCredentials.getDialogContentWidth(3) / 2 - 34, -(NetworkArchiveRequest.getClientDialogContentHeight(20) / 2) + 240 - 24, UsernameLoginCredentials.getDialogContentWidth(3) + 68, NetworkArchiveRequest.getClientDialogContentHeight(126) + 48, 0, 200);
            GameplayControls.drawNineSliceSprites(NetworkArchiveRequest.getClientDialogContentHeight(integerArgument1 - 356) + 60, (byte) 50, DefaultTextWidgetRenderer.rgbSpriteArrayState0001, UsernameLoginCredentials.getDialogContentWidth(3) + 80, 240 - NetworkArchiveRequest.getClientDialogContentHeight(-5) / 2 - 30, 320 - UsernameLoginCredentials.getDialogContentWidth(3) / 2 - 40);
            IterableNodeCollection.drawClientMessageDialogChoices(32659);
          }
          if (!DialWidget.isClientNoticeVisible((byte) 94)) {
            if (TextHotspotBounds.refreshReconnectDeadlineAndCheckLoginStage(67)) {
              stackIntegerLocal5 = 112;
              if (MultiplayerRankingTable.fullscreenCanvasState0001 != null) {
                stackBooleanLocal6 = true;
              } else {
                stackBooleanLocal6 = GameSession.booleanState0141;
              }
              ResizableModalDialog.drawStartupModalBackdrop(stackIntegerLocal5, stackBooleanLocal6);
              if (integerLocal16 != 0) {
                SoftwareRaster.fillRectangleAlpha(-34 - AchievementPopupEntry.getNoticeContentWidth(480) / 2 + 320, -24 + (-(DialogMessagePane.getAccountOverlayContentHeight(110) / 2) + 240), 68 + AchievementPopupEntry.getNoticeContentWidth(480), 48 + DialogMessagePane.getAccountOverlayContentHeight(110), 0, 200);
                GameplayControls.drawNineSliceSprites(DialogMessagePane.getAccountOverlayContentHeight(113) + 60, (byte) 50, DefaultTextWidgetRenderer.rgbSpriteArrayState0001, 80 + AchievementPopupEntry.getNoticeContentWidth(480), 210 - DialogMessagePane.getAccountOverlayContentHeight(108) / 2, 320 - (AchievementPopupEntry.getNoticeContentWidth(integerArgument1 ^ 160) / 2 + 40));
                MultiplayerRankingTable.drawClientNotice(true);
              }
            }
          } else {
            SoftwareRaster.fillRectangleAlpha(-34 - AchievementPopupEntry.getNoticeContentWidth(480) / 2 + 320, -24 + (-(DialogMessagePane.getAccountOverlayContentHeight(110) / 2) + 240), 68 + AchievementPopupEntry.getNoticeContentWidth(480), 48 + DialogMessagePane.getAccountOverlayContentHeight(110), 0, 200);
            GameplayControls.drawNineSliceSprites(DialogMessagePane.getAccountOverlayContentHeight(113) + 60, (byte) 50, DefaultTextWidgetRenderer.rgbSpriteArrayState0001, 80 + AchievementPopupEntry.getNoticeContentWidth(480), 210 - DialogMessagePane.getAccountOverlayContentHeight(108) / 2, 320 - (AchievementPopupEntry.getNoticeContentWidth(integerArgument1 ^ 160) / 2 + 40));
            MultiplayerRankingTable.drawClientNotice(true);
          }
          if (PopupActionMenu.integerState0249 != PopupActionMenu.integerState0241) {
            integerLocal13 = 256 * ReturnedShape.integerState0694 / 16;
            if (integerLocal13 > 0) {
              SoftwareRaster.fillRectangleAlpha(0, 0, SoftwareRaster.integerState0285, SoftwareRaster.integerState0284, 0, integerLocal13);
            }
          }
          if (2 <= PasswordValidator.integerState0776) {
            longLocal14 = Runtime.getRuntime().totalMemory() / 1024L;
            longLocal15 = -(Runtime.getRuntime().freeMemory() / 1024L) + longLocal14;
            DraggableWidgetContainer.renderingSupport009State0005.drawString("FPS: " + StartupFrameRenderer.integerState0347, 12, 38, 16777215, 1);
            DraggableWidgetContainer.renderingSupport009State0005.drawString(longLocal15 + "/" + longLocal14 + " kB", 12, 52, 16777215, 1);
          }
          BirthDateChatEnableForm.drawFramebufferToCanvas(1, 0, 0, canvasLocal8);
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal19) {
          caughtExceptionLocal7 = caughtParameterLocal19;
          runtimeExceptionLocal9 = caughtExceptionLocal7;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal9), "client.F(" + integerArgument1 + ')');
        }
    }

    final void updateGameTick(int integerArgument1) {
        RuntimeException caughtExceptionLocal1 = null;
        int integerLocal2 = 0;
        RuntimeException runtimeExceptionLocal3 = null;
        int integerLocal4 = 0;
        int integerLocal5 = 0;
        int integerLocal6;
        integerLocal5 = obfuscationControl ? 1 : 0;
        try {
          integerLocal2 = 0;
          do {
            if (8 <= integerLocal2) {
              this.updateGameAndNetworkState((byte) 51);
              integerLocal2 = 0;
              break;
            }
            LoginResponseAndMatchAssets.booleanArrayState0008[integerLocal2] = false;
            RootInterfaceState.booleanArrayState0001[integerLocal2] = false;
            AgeValidator.integerArrayArrayState0015[0][integerLocal2] = 9 * AgeValidator.integerArrayArrayState0015[0][integerLocal2] / 10;
            AgeValidator.integerArrayArrayState0015[1][integerLocal2] = 9 * AgeValidator.integerArrayArrayState0015[1][integerLocal2] / 10;
            integerLocal2++;
          } while (integerLocal5 == 0);
          if (integerArgument1 != 11978) {
            return;
          }
          while (8 > integerLocal2) {
            if (integerLocal5 != 0) {
              return;
            }
            if (!LoginResponseAndMatchAssets.booleanArrayState0008[integerLocal2] &&
              SoftwareFramebuffer.rawPcmStreamArrayState0003[integerLocal2] != null) {
              SoftwareFramebuffer.rawPcmStreamArrayState0003[integerLocal2].setLoopCount(0);
              if (!SoftwareFramebuffer.rawPcmStreamArrayState0003[integerLocal2].isLinked((byte) 78)) {
                SoftwareFramebuffer.rawPcmStreamArrayState0003[integerLocal2] = null;
              }
            }
            if (!RootInterfaceState.booleanArrayState0001[integerLocal2] &&
              null != ClientInputAndArtworkState.rawPcmStreamArrayState0002[integerLocal2]) {
              ClientInputAndArtworkState.rawPcmStreamArrayState0002[integerLocal2].fadeOutAndUnlink(PcmPlayer.integerState0209 / 50);
              ClientInputAndArtworkState.rawPcmStreamArrayState0002[integerLocal2] = null;
            }
            if (MenuSelectionInput.rawPcmStreamArrayArrayState0001[0][integerLocal2] != null) {
              integerLocal4 = AgeValidator.integerArrayArrayState0015[0][integerLocal2];
              if (0 == integerLocal4) {
                MenuSelectionInput.rawPcmStreamArrayArrayState0001[0][integerLocal2].fadeOutAndUnlink(PcmPlayer.integerState0209 / 50);
                MenuSelectionInput.rawPcmStreamArrayArrayState0001[0][integerLocal2] = null;
              } else {
                MenuSelectionInput.rawPcmStreamArrayArrayState0001[0][integerLocal2].rampVolume(PcmPlayer.integerState0209 / 50, StartupArchiveLoadStep.integerState0578 * integerLocal4);
              }
            }
            if (null != MenuSelectionInput.rawPcmStreamArrayArrayState0001[1][integerLocal2]) {
              integerLocal6 = AgeValidator.integerArrayArrayState0015[1][integerLocal2];
              if (0 == integerLocal6) {
                MenuSelectionInput.rawPcmStreamArrayArrayState0001[1][integerLocal2].fadeOutAndUnlink(PcmPlayer.integerState0209 / 50);
                MenuSelectionInput.rawPcmStreamArrayArrayState0001[1][integerLocal2] = null;
              } else {
                MenuSelectionInput.rawPcmStreamArrayArrayState0001[1][integerLocal2].rampVolume(PcmPlayer.integerState0209 / 50, integerLocal6 * StartupArchiveLoadStep.integerState0578);
              }
            }
            integerLocal2++;
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal7) {
          caughtExceptionLocal1 = caughtParameterLocal7;
          runtimeExceptionLocal3 = caughtExceptionLocal1;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal3), "client.D(" + integerArgument1 + ')');
        }
    }

    final void initializeGame(boolean booleanArgument1) {
        try {
          this.initializeFramework(5, 94, 31, 0, 1, 12, 2, booleanArgument1);
          PcmPlayer.configureAudio(22050, true, 10);
          SceneWidgetNode.pcmPlayerState0002 = PcmPlayer.createOutput(GzipDecompressor.platformServiceState0003, (java.awt.Component) ((Object) AchievementsAndQuickChatState.canvasState0001), 0, 22050);
          LobbyMenuAndAudioState.pcmPlayerState0001 = PcmPlayer.createOutput(GzipDecompressor.platformServiceState0003, (java.awt.Component) ((Object) AchievementsAndQuickChatState.canvasState0001), 1, 1024);
          SecondaryNodeDequeIterator.pcmStreamMixerState0001 = new PcmStreamMixer();
          LobbyMenuAndAudioState.pcmPlayerState0001.setRootStream(SecondaryNodeDequeIterator.pcmStreamMixerState0001);
          GameAssets.pcmStreamMixerState0004 = new PcmStreamMixer();
          SceneWidgetNode.pcmPlayerState0002.setRootStream(GameAssets.pcmStreamMixerState0004);
          this.configureOptionalPacketHandlers(false, true, true, false, true, true, false);
          ByteStorage.integerArrayState0158[66] = 2;
          ByteStorage.integerArrayState0158[74] = 1;
          ByteStorage.integerArrayState0158[64] = -2;
          ByteStorage.integerArrayState0158[68] = 1;
          ByteStorage.integerArrayState0158[10] = -1;
          ByteStorage.integerArrayState0158[70] = 1;
          ByteStorage.integerArrayState0158[73] = 1;
          ByteStorage.integerArrayState0158[58] = -2;
          ByteStorage.integerArrayState0158[9] = -1;
          ByteStorage.integerArrayState0158[62] = 2;
          ByteStorage.integerArrayState0158[72] = 1;
          StatefulWidgetPainter.integerArrayArrayState0004 = MouseWheelInput.integerArrayArrayState0010;
          ByteStorage.integerArrayState0158[71] = 1;
          ByteStorage.integerArrayState0158[63] = -1;
          ByteStorage.integerArrayState0158[59] = -2;
          ByteStorage.integerArrayState0158[65] = 1;
          ByteStorage.integerArrayState0158[75] = -1;
          ByteStorage.integerArrayState0158[76] = 1;
          ByteStorage.integerArrayState0158[69] = 1;
          ClientInputAndArtworkState.integerArrayArrayState0012 = DialogMessagePane.integerArrayArrayState0007;
          LobbyOptionAndOverlaySupport.booleanState0191 = true;
          AbuseReportPanel.integerArrayArrayState0017 = UiTextAndColourSupport.integerArrayArrayState0008;
          ByteStorage.integerArrayState0158[61] = -2;
          ByteStorage.integerArrayState0158[67] = -1;
          AccountFieldStatusIndicator.rgbSpriteState0038 = new RgbSprite(640, 480);
          HighscorePlayerNameEntry.rgbSpriteState0054 = new RgbSprite(640, 480);
          LobbySocialTabs.integerState0039 = 1;
          AccountDialogAndChatSupport.integerState0681 = 0;
          ContentTransitionDialog.integerState0095 = 1;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "client.G(" + booleanArgument1 + ')');
        }
    }

    final static void updateLobbyRoomRows(int integerArgument1, int integerArgument2, boolean booleanArgument3, int integerArgument4, boolean booleanArgument5, int integerArgument6, byte byteArgument7) {
        SceneWidget cachedSceneWidgetLocal1 = null;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        StringBuilder discarded$4 = null;
        VerticalScrollPane stackSceneWidgetPart008Local6;
        int stackIntegerLocal7;
        int stackIntegerLocal8;
        int stackIntegerLocal9;
        boolean stackBooleanLocal10 = false;
        int stackIntegerLocal11 = 0;
        int stackIntegerLocal12 = 0;
        LobbyRoomRow stackSceneWidgetPart013Local13;
        SceneWidget stackSceneWidgetLocal14;
        SceneWidget stackSceneWidgetLocal15;
        long stackLongLocal16;
        SceneWidget stackSceneWidgetLocal17 = null;
        SceneWidget stackSceneWidgetLocal18 = null;
        SceneWidget stackSceneWidgetLocal19 = null;
        LobbyRoomRow stackSceneWidgetPart013Local20;
        SceneWidget stackSceneWidgetLocal21;
        SceneWidget stackSceneWidgetLocal22;
        long stackLongLocal23;
        SceneWidget stackSceneWidgetLocal24;
        SceneWidget stackSceneWidgetLocal25;
        SceneWidget stackSceneWidgetLocal26;
        int stackIntegerLocal27 = 0;
        int stackIntegerLocal28 = 0;
        RgbSprite[] stackRgbSpriteArrayLocal29 = null;
        int stackIntegerLocal30 = 0;
        RgbSprite[] stackRgbSpriteArrayLocal31 = null;
        int stackIntegerLocal32 = 0;
        RgbSprite[] stackRgbSpriteArrayLocal33 = null;
        int stackIntegerLocal34 = 0;
        String stackStringLocal35 = null;
        boolean stackBooleanLocal36 = false;
        String stackStringLocal37 = null;
        String stackStringLocal38 = null;
        String stackStringLocal39 = null;
        RuntimeException caughtExceptionLocal40 = null;
        int integerLocal41 = 0;
        RuntimeException runtimeExceptionLocal42 = null;
        NodeDeque nodeDequeLocal43 = null;
        long longLocal44 = 0L;
        Object objectLocal45 = null;
        LobbyRoomRow sceneWidgetPart013Local46 = null;
        int integerLocal47 = 0;
        int integerLocal48 = 0;
        SceneWidget sceneWidgetLocal49 = null;
        SceneWidget sceneWidgetLocal50 = null;
        SceneWidget sceneWidgetLocal51 = null;
        int integerLocal52 = 0;
        SceneWidget sceneWidgetLocal53 = null;
        SceneWidget sceneWidgetLocal54 = null;
        SceneWidget sceneWidgetLocal55 = null;
        SceneWidget sceneWidgetLocal56 = null;
        int integerLocal57 = 0;
        SceneWidget sceneWidgetLocal58 = null;
        SceneWidget sceneWidgetLocal59 = null;
        SceneWidget sceneWidgetLocal60 = null;
        SceneWidget sceneWidgetLocal61 = null;
        SceneWidget sceneWidgetLocal62 = null;
        SceneWidget sceneWidgetLocal63 = null;
        SceneWidget sceneWidgetLocal64 = null;
        SceneWidget sceneWidgetLocal65 = null;
        SceneWidget sceneWidgetLocal66 = null;
        int integerLocal67 = 0;
        String stringLocal68 = null;
        int integerLocal69 = 0;
        String stringLocal70 = null;
        int integerLocal71 = 0;
        String stringLocal72 = null;
        RgbSprite rgbSpriteLocal73 = null;
        String stringLocal74 = null;
        int integerLocal75 = 0;
        int integerLocal76 = 0;
        StringBuilder stringBuilderLocal77 = null;
        int integerLocal78 = 0;
        String stringLocal79 = null;
        int integerLocal80 = 0;
        int integerLocal81 = 0;
        int integerLocal82 = 0;
        RgbSprite[] stackRgbSpriteArrayLocal83;
        RgbSprite[] stackRgbSpriteArrayLocal84;
        RgbSprite[] stackRgbSpriteArrayLocal85;
        SceneWidget sceneWidgetLocal86;
        SceneWidget sceneWidgetLocal87;
        SceneWidget sceneWidgetLocal88;
        SceneWidget sceneWidgetLocal89;
        RgbSprite rgbSpriteLocal90;
        RgbSprite rgbSpriteLocal91;
        RgbSprite rgbSpriteLocal92;
        RgbSprite rgbSpriteLocal93;
        RgbSprite rgbSpriteLocal94;
        RgbSprite rgbSpriteLocal95;
        RgbSprite rgbSpriteLocal96;
        RgbSprite rgbSpriteLocal97;
        int stackIntegerLocal98;
        int stackIntegerLocal99;
        int stackIntegerLocal100;
        boolean stackBooleanLocal101;
        int integerLocal102;
        int integerLocal103;
        int integerLocal104;
        int integerLocal105;
        int integerLocal106;
        int integerLocal107;
        int integerLocal108;
        int integerLocal109;
        int integerLocal110;
        integerLocal82 = obfuscationControl ? 1 : 0;
        try {
          stackSceneWidgetPart008Local6 = AccountFormSupport.sceneWidgetPart008State0003;
          stackIntegerLocal7 = 2 * (ComponentContainer.integerState0377 + 2);
          stackIntegerLocal8 = (ComponentContainer.integerState0377 * 4 + 8) * integerArgument1;
          stackIntegerLocal9 = -15230;
          stackBooleanLocal10 = (AchievementSubmission.sceneWidgetPart008State0004 == AccountFormSupport.sceneWidgetPart008State0003);
          integerLocal41 = ((VerticalScrollPane) (Object) stackSceneWidgetPart008Local6).pollScrollPaneInput(stackIntegerLocal7, stackIntegerLocal8, stackIntegerLocal9, stackBooleanLocal10, 2, booleanArgument3) ? 1 : 0;
          nodeDequeLocal43 = AccountFormSupport.sceneWidgetPart008State0003.sceneWidgetState0090.nodeDequeState0034;
          if (byteArgument7 > -48) {
            DekoBlokoClient.clearDekoBlokoGlobals((byte) 82);
          }
          longLocal44 = ClientInputAndArtworkState.correctedCurrentTimeMillis(4);
          objectLocal45 = null;
          sceneWidgetPart013Local46 = (LobbyRoomRow) (nodeDequeLocal43.beginBackward((byte) -101));
          while (null != sceneWidgetPart013Local46) {
            integerLocal47 = 0;
            if (integerLocal82 != 0) {
              return;
            }
            if (null == sceneWidgetPart013Local46.nodeDequeState0034) {
              stackIntegerLocal11 = integerArgument4;
              stackIntegerLocal12 = integerArgument2;
              while (true) {
                integerLocal48 = stackIntegerLocal11 | stackIntegerLocal12;
                sceneWidgetPart013Local46.sceneWidgetState0131 = new SceneWidget(0L, ClientPlatformUtilities.sceneWidgetState0027);
                sceneWidgetPart013Local46.addChild(sceneWidgetPart013Local46.sceneWidgetState0131, -16834);
                sceneWidgetPart013Local46.sceneWidgetState0131.integerState0916 = 1;
                sceneWidgetPart013Local46.sceneWidgetState0141 = new SceneWidget(0L, AbstractSprite.sceneWidgetState0040);
                sceneWidgetPart013Local46.addChild(sceneWidgetPart013Local46.sceneWidgetState0141, -16834);
                sceneWidgetPart013Local46.sceneWidgetState0144 = new SceneWidget(0L, ClientPlatformUtilities.sceneWidgetState0027);
                sceneWidgetPart013Local46.addChild(sceneWidgetPart013Local46.sceneWidgetState0144, -16834);
                sceneWidgetPart013Local46.sceneWidgetState0144.integerState0893 = 0;
                sceneWidgetPart013Local46.sceneWidgetState0132 = new SceneWidget(0L, ClientPlatformUtilities.sceneWidgetState0027);
                sceneWidgetPart013Local46.addChild(sceneWidgetPart013Local46.sceneWidgetState0132, -16834);
                sceneWidgetPart013Local46.sceneWidgetState0132.integerState0893 = 0;
                sceneWidgetPart013Local46.sceneWidgetState0137 = new SceneWidget(0L, AbstractSprite.sceneWidgetState0040);
                sceneWidgetPart013Local46.addChild(sceneWidgetPart013Local46.sceneWidgetState0137, -16834);
                sceneWidgetPart013Local46.sceneWidgetState0137.integerState0916 = 2;
                stackSceneWidgetPart013Local13 = sceneWidgetPart013Local46;
                stackSceneWidgetLocal14 = null;
                stackSceneWidgetLocal15 = null;
                stackLongLocal16 = 0L;
                if (ChatHistoryAndReportState.booleanState0133) {
                  stackSceneWidgetLocal17 = null;
                  stackSceneWidgetLocal18 = null;
                  stackSceneWidgetLocal19 = ClientPlatformUtilities.sceneWidgetState0027;
                } else {
                  stackSceneWidgetLocal17 = null;
                  stackSceneWidgetLocal18 = null;
                  stackSceneWidgetLocal19 = AbstractSprite.sceneWidgetState0040;
                }
                stackSceneWidgetPart013Local13.sceneWidgetState0142 = new SceneWidget(stackLongLocal16, stackSceneWidgetLocal19);
                sceneWidgetPart013Local46.addChild(sceneWidgetPart013Local46.sceneWidgetState0142, -16834);
                sceneWidgetPart013Local46.sceneWidgetArrayState0009 = new SceneWidget[LobbyConnectionAndDisplaySupport.integerState0336];
                sceneWidgetPart013Local46.sceneWidgetState0138 = new SceneWidget(0L, (SceneWidget) null);
                if ((integerLocal48 & 1 << SessionAndPrivateChatState.integerState0791) != 0) {
                  sceneWidgetPart013Local46.sceneWidgetState0142.addChild(sceneWidgetPart013Local46.sceneWidgetState0138, -16834);
                }
                sceneWidgetPart013Local46.sceneWidgetState0143 = new SceneWidget(0L, (SceneWidget) null);
                if ((integerLocal48 & 1 << SessionAndPrivateChatState.integerState0789) != 0) {
                  sceneWidgetPart013Local46.sceneWidgetState0142.addChild(sceneWidgetPart013Local46.sceneWidgetState0143, -16834);
                }
                sceneWidgetPart013Local46.sceneWidgetState0129 = new SceneWidget(0L, (SceneWidget) null);
                if ((1 << ReturnedShape.integerState0696 & integerLocal48) != 0) {
                  sceneWidgetPart013Local46.sceneWidgetState0142.addChild(sceneWidgetPart013Local46.sceneWidgetState0129, -16834);
                }
                sceneWidgetPart013Local46.sceneWidgetState0136 = new SceneWidget(0L, (SceneWidget) null);
                if ((1 << MultiplayerRankingResponses.integerState0820 & integerLocal48) != 0) {
                  sceneWidgetPart013Local46.sceneWidgetState0142.addChild(sceneWidgetPart013Local46.sceneWidgetState0136, -16834);
                }
                sceneWidgetLocal49 = sceneWidgetPart013Local46.sceneWidgetState0138;
                sceneWidgetLocal50 = sceneWidgetPart013Local46.sceneWidgetState0136;
                sceneWidgetPart013Local46.sceneWidgetState0129.integerState0885 = 1;
                sceneWidgetLocal51 = sceneWidgetPart013Local46.sceneWidgetState0143;
                sceneWidgetLocal51.integerState0885 = 1;
                sceneWidgetLocal50.integerState0885 = 1;
                sceneWidgetLocal49.integerState0885 = 1;
                integerLocal52 = 0;
                while (LobbyConnectionAndDisplaySupport.integerState0336 > integerLocal52) {
                  sceneWidgetPart013Local46.sceneWidgetArrayState0009[integerLocal52] = new SceneWidget(0L, (SceneWidget) null);
                  stackIntegerLocal11 = ~(1 << integerLocal52 + GameConnectionStage.integerState0822 & integerLocal48);
                  stackIntegerLocal12 = -1;
                  if (stackIntegerLocal11 != stackIntegerLocal12) {
                    sceneWidgetPart013Local46.sceneWidgetState0142.addChild(sceneWidgetPart013Local46.sceneWidgetArrayState0009[integerLocal52], -16834);
                  }
                  sceneWidgetPart013Local46.sceneWidgetArrayState0009[integerLocal52].integerState0885 = 1;
                  integerLocal52++;
                }
                stackSceneWidgetPart013Local20 = sceneWidgetPart013Local46;
                stackSceneWidgetLocal21 = null;
                stackSceneWidgetLocal22 = null;
                stackLongLocal23 = 0L;
                if (!ChatHistoryAndReportState.booleanState0133) {
                  stackSceneWidgetLocal24 = null;
                  stackSceneWidgetLocal25 = null;
                  stackSceneWidgetLocal26 = ClientPlatformUtilities.sceneWidgetState0027;
                } else {
                  stackSceneWidgetLocal24 = null;
                  stackSceneWidgetLocal25 = null;
                  stackSceneWidgetLocal26 = AbstractSprite.sceneWidgetState0040;
                }
                stackSceneWidgetPart013Local20.sceneWidgetState0133 = new SceneWidget(stackLongLocal23, stackSceneWidgetLocal26);
                sceneWidgetPart013Local46.addChild(sceneWidgetPart013Local46.sceneWidgetState0133, -16834);
                sceneWidgetPart013Local46.sceneWidgetState0133.integerState0916 = 2;
                sceneWidgetPart013Local46.sceneWidgetState0135 = new SceneWidget(0L, AbstractSprite.sceneWidgetState0040);
                sceneWidgetPart013Local46.addChild(sceneWidgetPart013Local46.sceneWidgetState0135, -16834);
                sceneWidgetPart013Local46.sceneWidgetState0130 = new SceneWidget(0L, NameSuggestionsPanel.sceneWidgetState0019);
                sceneWidgetPart013Local46.addChild(sceneWidgetPart013Local46.sceneWidgetState0130, -16834);
                sceneWidgetPart013Local46.sceneWidgetState0134 = new SceneWidget(0L, NameSuggestionsPanel.sceneWidgetState0019);
                sceneWidgetPart013Local46.addChild(sceneWidgetPart013Local46.sceneWidgetState0134, -16834);
                sceneWidgetPart013Local46.sceneWidgetState0145 = new SceneWidget(0L, StrongObjectCacheEntry.sceneWidgetState0125);
                sceneWidgetPart013Local46.addChild(sceneWidgetPart013Local46.sceneWidgetState0145, -16834);
                sceneWidgetPart013Local46.markChildTreeForDrawStateRefresh(-69);
                sceneWidgetPart013Local46.sceneWidgetState0140 = new SceneWidget(0L, AnimatedMenuBackground.sceneWidgetState0076);
                integerLocal47 = 1;
                sceneWidgetPart013Local46.addChild(sceneWidgetPart013Local46.sceneWidgetState0140, -16834);
                break;
              }
            }
            stackIntegerLocal27 = (sceneWidgetPart013Local46.booleanState0204) ? integerArgument4 : integerArgument2;
            integerLocal102 = stackIntegerLocal27;
            sceneWidgetPart013Local46.sceneWidgetState0131.stringState0598 = null;
            sceneWidgetPart013Local46.sceneWidgetState0131.integerState0915 = 0;
            sceneWidgetLocal86 = sceneWidgetPart013Local46.sceneWidgetState0131;
            sceneWidgetLocal86.integerState0896 = 0;
            sceneWidgetPart013Local46.sceneWidgetState0140.stringState0598 = null;
            sceneWidgetPart013Local46.sceneWidgetState0140.integerState0915 = 0;
            sceneWidgetLocal87 = sceneWidgetPart013Local46.sceneWidgetState0140;
            sceneWidgetLocal87.integerState0896 = 0;
            sceneWidgetPart013Local46.sceneWidgetState0141.stringState0598 = null;
            sceneWidgetPart013Local46.sceneWidgetState0141.integerState0915 = 0;
            sceneWidgetLocal88 = sceneWidgetPart013Local46.sceneWidgetState0141;
            sceneWidgetLocal88.integerState0896 = 0;
            sceneWidgetPart013Local46.sceneWidgetState0144.stringState0598 = null;
            sceneWidgetLocal53 = sceneWidgetPart013Local46.sceneWidgetState0144;
            sceneWidgetPart013Local46.sceneWidgetState0144.integerState0915 = 0;
            sceneWidgetLocal53.integerState0896 = 0;
            sceneWidgetPart013Local46.sceneWidgetState0132.stringState0598 = null;
            sceneWidgetLocal54 = sceneWidgetPart013Local46.sceneWidgetState0132;
            sceneWidgetPart013Local46.sceneWidgetState0132.integerState0915 = 0;
            sceneWidgetLocal54.integerState0896 = 0;
            sceneWidgetPart013Local46.sceneWidgetState0137.stringState0598 = null;
            sceneWidgetLocal55 = sceneWidgetPart013Local46.sceneWidgetState0137;
            sceneWidgetPart013Local46.sceneWidgetState0137.integerState0915 = 0;
            sceneWidgetPart013Local46.sceneWidgetState0142.stringState0598 = null;
            sceneWidgetLocal55.integerState0896 = 0;
            sceneWidgetPart013Local46.sceneWidgetState0142.integerState0915 = 0;
            sceneWidgetLocal56 = sceneWidgetPart013Local46.sceneWidgetState0142;
            sceneWidgetLocal56.integerState0896 = 0;
            integerLocal57 = 0;
            while (LobbyConnectionAndDisplaySupport.integerState0336 > integerLocal57) {
              sceneWidgetPart013Local46.sceneWidgetArrayState0009[integerLocal57].rgbSpriteState0070 = null;
              sceneWidgetLocal59 = sceneWidgetPart013Local46.sceneWidgetArrayState0009[integerLocal57];
              sceneWidgetPart013Local46.sceneWidgetArrayState0009[integerLocal57].integerState0915 = 0;
              sceneWidgetLocal59.integerState0896 = 0;
              integerLocal57++;
            }
            sceneWidgetPart013Local46.sceneWidgetState0138.rgbSpriteState0070 = null;
            sceneWidgetPart013Local46.sceneWidgetState0138.integerState0915 = 0;
            sceneWidgetLocal58 = sceneWidgetPart013Local46.sceneWidgetState0138;
            sceneWidgetLocal58.integerState0896 = 0;
            sceneWidgetPart013Local46.sceneWidgetState0136.rgbSpriteState0070 = null;
            sceneWidgetLocal89 = sceneWidgetPart013Local46.sceneWidgetState0136;
            sceneWidgetPart013Local46.sceneWidgetState0136.integerState0915 = 0;
            sceneWidgetPart013Local46.sceneWidgetState0143.rgbSpriteState0070 = null;
            sceneWidgetLocal89.integerState0896 = 0;
            sceneWidgetLocal60 = sceneWidgetPart013Local46.sceneWidgetState0143;
            sceneWidgetPart013Local46.sceneWidgetState0143.integerState0915 = 0;
            sceneWidgetLocal60.integerState0896 = 0;
            sceneWidgetPart013Local46.sceneWidgetState0129.rgbSpriteState0070 = null;
            sceneWidgetPart013Local46.sceneWidgetState0129.integerState0915 = 0;
            sceneWidgetLocal61 = sceneWidgetPart013Local46.sceneWidgetState0129;
            sceneWidgetLocal61.integerState0896 = 0;
            sceneWidgetPart013Local46.sceneWidgetState0133.stringState0598 = null;
            sceneWidgetPart013Local46.sceneWidgetState0133.integerState0915 = 0;
            sceneWidgetLocal62 = sceneWidgetPart013Local46.sceneWidgetState0133;
            sceneWidgetLocal62.integerState0896 = 0;
            sceneWidgetPart013Local46.sceneWidgetState0135.stringState0598 = null;
            sceneWidgetPart013Local46.sceneWidgetState0135.integerState0915 = 0;
            sceneWidgetLocal63 = sceneWidgetPart013Local46.sceneWidgetState0135;
            sceneWidgetPart013Local46.sceneWidgetState0130.stringState0598 = null;
            sceneWidgetLocal63.integerState0896 = 0;
            sceneWidgetPart013Local46.sceneWidgetState0130.integerState0915 = 0;
            sceneWidgetLocal64 = sceneWidgetPart013Local46.sceneWidgetState0130;
            sceneWidgetLocal64.integerState0896 = 0;
            sceneWidgetPart013Local46.sceneWidgetState0134.stringState0598 = null;
            sceneWidgetPart013Local46.sceneWidgetState0134.integerState0915 = 0;
            sceneWidgetLocal65 = sceneWidgetPart013Local46.sceneWidgetState0134;
            sceneWidgetPart013Local46.sceneWidgetState0145.stringState0598 = null;
            sceneWidgetLocal65.integerState0896 = 0;
            sceneWidgetPart013Local46.sceneWidgetState0145.integerState0915 = 0;
            sceneWidgetLocal66 = sceneWidgetPart013Local46.sceneWidgetState0145;
            sceneWidgetLocal66.integerState0896 = 0;
            sceneWidgetPart013Local46.integerState0896 = AccountFormSupport.sceneWidgetPart008State0003.sceneWidgetState0090.integerState0896;
            integerLocal67 = 0;
            stringLocal68 = sceneWidgetPart013Local46.stringState0585;
            if (!sceneWidgetPart013Local46.isLobbyRoomRowUnlinked((byte) 126)) {
              if (sceneWidgetPart013Local46.booleanState0204) {
                if (sceneWidgetPart013Local46.integerState0841 >= 0) {
                  sceneWidgetPart013Local46.sceneWidgetState0131.stringState0598 = CipherPacketBuffer.stringState0558;
                } else if (!sceneWidgetPart013Local46.booleanState0201 ||
                  !sceneWidgetPart013Local46.booleanState0205 &&
                  !sceneWidgetPart013Local46.booleanState0200) {
                  if (sceneWidgetPart013Local46.integerState0845 == 2) {
                    sceneWidgetPart013Local46.sceneWidgetState0140.stringState0598 = StartupLogoAndNoticeState.stringState0196;
                  } else {
                    sceneWidgetPart013Local46.sceneWidgetState0131.stringState0598 = LobbySocialTabs.stringState0032;
                  }
                } else {
                  sceneWidgetPart013Local46.sceneWidgetState0140.stringState0598 = PopupActionMenu.stringState0193;
                }
              } else if (sceneWidgetPart013Local46.booleanState0205 ||
                sceneWidgetPart013Local46.booleanState0200) {
                sceneWidgetPart013Local46.sceneWidgetState0140.stringState0598 = PopupActionMenu.stringState0193;
              } else if (sceneWidgetPart013Local46.booleanState0199) {
                sceneWidgetPart013Local46.sceneWidgetState0131.stringState0598 = AccountValidationResult.stringState0077;
              } else {
                sceneWidgetPart013Local46.sceneWidgetState0131.stringState0598 = AccountRequestAndQuickChatSupport.stringState0408;
              }
              if (null == sceneWidgetPart013Local46.sceneWidgetState0140.stringState0598) {
                sceneWidgetPart013Local46.sceneWidgetState0131.setBoundsAndResetScroll(68, 0, integerLocal67, ComponentContainer.integerState0377, 0);
              } else {
                sceneWidgetPart013Local46.sceneWidgetState0140.setBoundsAndResetScroll(68, 0, integerLocal67, ComponentContainer.integerState0377, 0);
              }
              sceneWidgetPart013Local46.sceneWidgetState0141.stringState0598 = BitmapFont.truncateWithEllipsis(sceneWidgetPart013Local46.sceneWidgetState0141.bitmapFontState0020, stringLocal68, 78);
              sceneWidgetPart013Local46.sceneWidgetState0141.setBoundsAndResetScroll(78, 0, integerLocal67, ComponentContainer.integerState0377, 70);
              if (sceneWidgetPart013Local46.sceneWidgetState0141.booleanState0218 &&
                !sceneWidgetPart013Local46.sceneWidgetState0141.stringState0598.equals(stringLocal68)) {
                PlayerMenuAndTooltipSupport.stringState0515 = stringLocal68;
              }
              sceneWidgetPart013Local46.sceneWidgetState0144.stringState0598 = Integer.toString(sceneWidgetPart013Local46.integerState0843);
              if (sceneWidgetPart013Local46.booleanState0201) {
                sceneWidgetPart013Local46.sceneWidgetState0144.integerState0916 = 2;
                sceneWidgetPart013Local46.sceneWidgetState0132.stringState0598 = "/" + sceneWidgetPart013Local46.integerState0840;
                integerLocal69 = (-sceneWidgetPart013Local46.sceneWidgetState0132.bitmapFontState0020.stringWidth("/") + 348) / 2;
                sceneWidgetPart013Local46.sceneWidgetState0144.setBoundsAndResetScroll(integerLocal69 - 150, 0, integerLocal67, ComponentContainer.integerState0377, 150);
                sceneWidgetPart013Local46.sceneWidgetState0132.setBoundsAndResetScroll(198 - integerLocal69, 0, integerLocal67, ComponentContainer.integerState0377, integerLocal69);
              } else {
                sceneWidgetPart013Local46.sceneWidgetState0144.integerState0916 = 1;
                sceneWidgetPart013Local46.sceneWidgetState0144.setBoundsAndResetScroll(48, 0, integerLocal67, ComponentContainer.integerState0377, 150);
              }
              sceneWidgetPart013Local46.sceneWidgetState0137.stringState0598 = Integer.toString(sceneWidgetPart013Local46.integerState0838);
              sceneWidgetPart013Local46.sceneWidgetState0137.setBoundsAndResetScroll(48, 0, integerLocal67, ComponentContainer.integerState0377, 200);
              stackIntegerLocal28 = (!ChatHistoryAndReportState.booleanState0133) ? 200 : 250;
              regionExit1: {
                boolean frameCompletedLocal111 = true;
                boolean frameCompletedLocal112 = true;
                integerLocal103 = stackIntegerLocal28;
                sceneWidgetPart013Local46.sceneWidgetState0142.setBoundsAndResetScroll(-2 + (-integerLocal103 + 365), 0, integerLocal67, ComponentContainer.integerState0377, integerLocal103);
                integerLocal71 = LobbyConnectionAndDisplaySupport.integerState0335;
                if (0 == (integerLocal102 & 1 << SessionAndPrivateChatState.integerState0791)) {
                  while (true) {
                    if (0 != (integerLocal102 & 1 << SessionAndPrivateChatState.integerState0789)) {
                      if (!sceneWidgetPart013Local46.booleanState0205 &&
                        !sceneWidgetPart013Local46.booleanState0200) {
                        stackIntegerLocal30 = 0;
                      } else {
                        stackIntegerLocal30 = 1;
                      }
                      integerLocal75 = stackIntegerLocal30;
                      stackRgbSpriteArrayLocal31 = (RgbSprite[]) (rgbSpriteArrayState0006);
                      if (integerLocal75 == 0) {
                        stackIntegerLocal32 = 0;
                      } else {
                        stackIntegerLocal32 = 1;
                      }
                      rgbSpriteLocal73 = stackRgbSpriteArrayLocal31[stackIntegerLocal32];
                      sceneWidgetPart013Local46.sceneWidgetState0143.rgbSpriteState0070 = rgbSpriteLocal73;
                      sceneWidgetPart013Local46.sceneWidgetState0143.setBoundsAndResetScroll(rgbSpriteLocal73.integerState0254, 0, 0, sceneWidgetPart013Local46.sceneWidgetState0142.integerState0915, integerLocal71);
                      integerLocal71 = integerLocal71 + (rgbSpriteLocal73.integerState0254 + LobbyConnectionAndDisplaySupport.integerState0335);
                    }
                    if ((1 << ReturnedShape.integerState0696 & integerLocal102) != 0) {
                      rgbSpriteLocal91 = LobbyAssetsAndLogoEffects.rgbSpriteArrayState0002[-1 + sceneWidgetPart013Local46.integerState0845];
                      sceneWidgetPart013Local46.sceneWidgetState0129.rgbSpriteState0070 = rgbSpriteLocal91;
                      sceneWidgetPart013Local46.sceneWidgetState0129.setBoundsAndResetScroll(rgbSpriteLocal91.integerState0254, 0, 0, sceneWidgetPart013Local46.sceneWidgetState0142.integerState0915, integerLocal71);
                      integerLocal71 = integerLocal71 + (LobbyConnectionAndDisplaySupport.integerState0335 + rgbSpriteLocal91.integerState0254);
                    }
                    if ((1 << MultiplayerRankingResponses.integerState0820 & integerLocal102) != 0) {
                      stackRgbSpriteArrayLocal33 = NodeHashTable.rgbSpriteArrayState0026;
                      if (!sceneWidgetPart013Local46.booleanState0208) {
                        stackIntegerLocal34 = 0;
                      } else {
                        stackIntegerLocal34 = 1;
                      }
                      rgbSpriteLocal92 = stackRgbSpriteArrayLocal33[stackIntegerLocal34];
                      sceneWidgetPart013Local46.sceneWidgetState0136.rgbSpriteState0070 = rgbSpriteLocal92;
                      sceneWidgetPart013Local46.sceneWidgetState0136.setBoundsAndResetScroll(rgbSpriteLocal92.integerState0254, 0, 0, sceneWidgetPart013Local46.sceneWidgetState0142.integerState0915, integerLocal71);
                      integerLocal71 = integerLocal71 + (LobbyConnectionAndDisplaySupport.integerState0335 + rgbSpriteLocal92.integerState0254);
                    }
                    if (null == DualNode.rgbSpriteArrayArrayState0003) {
                      frameCompletedLocal112 = false;
                      break;
                    }
                    integerLocal75 = 0;
                    while (!(LobbyConnectionAndDisplaySupport.integerState0336 <= integerLocal75)) {
                      stackRgbSpriteArrayLocal29 = DualNode.rgbSpriteArrayArrayState0003[integerLocal75];
                      if (stackRgbSpriteArrayLocal29 != null &&
                        (integerLocal102 & 1 << GameConnectionStage.integerState0822 + integerLocal75) != 0) {
                        rgbSpriteLocal93 = DualNode.rgbSpriteArrayArrayState0003[integerLocal75][sceneWidgetPart013Local46.byteArrayState0032[integerLocal75] & 255];
                        sceneWidgetPart013Local46.sceneWidgetArrayState0009[integerLocal75].rgbSpriteState0070 = rgbSpriteLocal93;
                        sceneWidgetPart013Local46.sceneWidgetArrayState0009[integerLocal75].setBoundsAndResetScroll(rgbSpriteLocal93.integerState0254, 0, 0, sceneWidgetPart013Local46.sceneWidgetState0142.integerState0915, integerLocal71);
                        integerLocal71 = integerLocal71 + (rgbSpriteLocal93.integerState0254 + LobbyConnectionAndDisplaySupport.integerState0335);
                      }
                      integerLocal75++;
                    }
                    frameCompletedLocal111 = false;
                    break;
                  }
                }
                if ((frameCompletedLocal112) &&
                  (frameCompletedLocal111)) {
                  stackRgbSpriteArrayLocal83 = ClientNoticeAndMenuFrameState.rgbSpriteArrayState0011;
                  while (true) {
                    rgbSpriteLocal90 = stackRgbSpriteArrayLocal83[sceneWidgetPart013Local46.integerState0842];
                    sceneWidgetPart013Local46.sceneWidgetState0138.rgbSpriteState0070 = rgbSpriteLocal90;
                    sceneWidgetPart013Local46.sceneWidgetState0138.setBoundsAndResetScroll(rgbSpriteLocal90.integerState0254, 0, 0, sceneWidgetPart013Local46.sceneWidgetState0142.integerState0915, integerLocal71);
                    integerLocal71 = integerLocal71 + (rgbSpriteLocal90.integerState0254 + LobbyConnectionAndDisplaySupport.integerState0335);
                    if (0 != (integerLocal102 & 1 << SessionAndPrivateChatState.integerState0789)) {
                      if (!sceneWidgetPart013Local46.booleanState0205 &&
                        !sceneWidgetPart013Local46.booleanState0200) {
                        stackIntegerLocal98 = 0;
                      } else {
                        stackIntegerLocal98 = 1;
                      }
                      integerLocal110 = stackIntegerLocal98;
                      stackRgbSpriteArrayLocal84 = (RgbSprite[]) (rgbSpriteArrayState0006);
                      if (integerLocal110 == 0) {
                        stackIntegerLocal99 = 0;
                      } else {
                        stackIntegerLocal99 = 1;
                      }
                      rgbSpriteLocal94 = stackRgbSpriteArrayLocal84[stackIntegerLocal99];
                      sceneWidgetPart013Local46.sceneWidgetState0143.rgbSpriteState0070 = rgbSpriteLocal94;
                      sceneWidgetPart013Local46.sceneWidgetState0143.setBoundsAndResetScroll(rgbSpriteLocal94.integerState0254, 0, 0, sceneWidgetPart013Local46.sceneWidgetState0142.integerState0915, integerLocal71);
                      integerLocal71 = integerLocal71 + (rgbSpriteLocal94.integerState0254 + LobbyConnectionAndDisplaySupport.integerState0335);
                    }
                    if ((1 << ReturnedShape.integerState0696 & integerLocal102) != 0) {
                      rgbSpriteLocal95 = LobbyAssetsAndLogoEffects.rgbSpriteArrayState0002[-1 + sceneWidgetPart013Local46.integerState0845];
                      sceneWidgetPart013Local46.sceneWidgetState0129.rgbSpriteState0070 = rgbSpriteLocal95;
                      sceneWidgetPart013Local46.sceneWidgetState0129.setBoundsAndResetScroll(rgbSpriteLocal95.integerState0254, 0, 0, sceneWidgetPart013Local46.sceneWidgetState0142.integerState0915, integerLocal71);
                      integerLocal71 = integerLocal71 + (LobbyConnectionAndDisplaySupport.integerState0335 + rgbSpriteLocal95.integerState0254);
                    }
                    if ((1 << MultiplayerRankingResponses.integerState0820 & integerLocal102) != 0) {
                      stackRgbSpriteArrayLocal85 = NodeHashTable.rgbSpriteArrayState0026;
                      if (!sceneWidgetPart013Local46.booleanState0208) {
                        stackIntegerLocal100 = 0;
                      } else {
                        stackIntegerLocal100 = 1;
                      }
                      rgbSpriteLocal96 = stackRgbSpriteArrayLocal85[stackIntegerLocal100];
                      sceneWidgetPart013Local46.sceneWidgetState0136.rgbSpriteState0070 = rgbSpriteLocal96;
                      sceneWidgetPart013Local46.sceneWidgetState0136.setBoundsAndResetScroll(rgbSpriteLocal96.integerState0254, 0, 0, sceneWidgetPart013Local46.sceneWidgetState0142.integerState0915, integerLocal71);
                      integerLocal71 = integerLocal71 + (LobbyConnectionAndDisplaySupport.integerState0335 + rgbSpriteLocal96.integerState0254);
                    }
                    if (null == DualNode.rgbSpriteArrayArrayState0003) {
                      break;
                    }
                    integerLocal110 = 0;
                    while (!(LobbyConnectionAndDisplaySupport.integerState0336 <= integerLocal110)) {
                      stackRgbSpriteArrayLocal83 = DualNode.rgbSpriteArrayArrayState0003[integerLocal110];
                      if (stackRgbSpriteArrayLocal83 != null &&
                        (integerLocal102 & 1 << GameConnectionStage.integerState0822 + integerLocal110) != 0) {
                        rgbSpriteLocal97 = DualNode.rgbSpriteArrayArrayState0003[integerLocal110][sceneWidgetPart013Local46.byteArrayState0032[integerLocal110] & 255];
                        sceneWidgetPart013Local46.sceneWidgetArrayState0009[integerLocal110].rgbSpriteState0070 = rgbSpriteLocal97;
                        sceneWidgetPart013Local46.sceneWidgetArrayState0009[integerLocal110].setBoundsAndResetScroll(rgbSpriteLocal97.integerState0254, 0, 0, sceneWidgetPart013Local46.sceneWidgetState0142.integerState0915, integerLocal71);
                        integerLocal71 = integerLocal71 + (rgbSpriteLocal97.integerState0254 + LobbyConnectionAndDisplaySupport.integerState0335);
                      }
                      integerLocal110++;
                    }
                    break;
                  }
                }
              }
              integerLocal106 = (-integerLocal71 + sceneWidgetPart013Local46.sceneWidgetState0142.integerState0896) / 2;
              if (integerLocal106 > 0) {
                sceneWidgetPart013Local46.sceneWidgetState0138.integerState0890 = sceneWidgetPart013Local46.sceneWidgetState0138.integerState0890 + integerLocal106;
                sceneWidgetPart013Local46.sceneWidgetState0143.integerState0890 = sceneWidgetPart013Local46.sceneWidgetState0143.integerState0890 + integerLocal106;
                sceneWidgetPart013Local46.sceneWidgetState0129.integerState0890 = sceneWidgetPart013Local46.sceneWidgetState0129.integerState0890 + integerLocal106;
                sceneWidgetPart013Local46.sceneWidgetState0136.integerState0890 = sceneWidgetPart013Local46.sceneWidgetState0136.integerState0890 + integerLocal106;
                integerLocal76 = 0;
                while (!(LobbyConnectionAndDisplaySupport.integerState0336 <= integerLocal76)) {
                  cachedSceneWidgetLocal1 = sceneWidgetPart013Local46.sceneWidgetArrayState0009[integerLocal76];
                  cachedSceneWidgetLocal1.integerState0890 = cachedSceneWidgetLocal1.integerState0890 + integerLocal106;
                  integerLocal76++;
                }
              }
              if (sceneWidgetPart013Local46.booleanState0204) {
                integerLocal107 = sceneWidgetPart013Local46.integerState0841;
                if (integerLocal107 < 0) {
                  integerLocal107 = (int)(longLocal44 - sceneWidgetPart013Local46.longState0052);
                }
                integerLocal78 = integerLocal107 / 1000;
                integerLocal80 = integerLocal78 / 60;
                integerLocal78 = integerLocal78 % 60;
                if (integerLocal80 >= 60) {
                  integerLocal81 = integerLocal80 / 60;
                  integerLocal80 = integerLocal80 % 60;
                  sceneWidgetPart013Local46.sceneWidgetState0133.stringState0598 = integerLocal81 + ":" + integerLocal80 / 10 + integerLocal80 % 10 + ":" + integerLocal78 / 10 + integerLocal78 % 10;
                } else {
                  sceneWidgetPart013Local46.sceneWidgetState0133.stringState0598 = integerLocal80 + ":" + integerLocal78 / 10 + integerLocal78 % 10;
                }
              }
              sceneWidgetPart013Local46.sceneWidgetState0133.setBoundsAndResetScroll(sceneWidgetPart013Local46.integerState0896 - 365, 0, integerLocal67, ComponentContainer.integerState0377, 365);
              integerLocal67 = integerLocal67 + ComponentContainer.integerState0377;
              if (null != sceneWidgetPart013Local46.stringArrayState0052) {
                integerLocal67 += 2;
                stringBuilderLocal77 = new StringBuilder(64);
                discarded$1 = stringBuilderLocal77.append(LoginCredentials.stringState0282);
                discarded$2 = stringBuilderLocal77.append(sceneWidgetPart013Local46.stringArrayState0052[0]);
                integerLocal108 = 1;
                while (integerLocal108 < sceneWidgetPart013Local46.integerState0843) {
                  discarded$3 = stringBuilderLocal77.append(", ");
                  discarded$4 = stringBuilderLocal77.append(sceneWidgetPart013Local46.stringArrayState0052[integerLocal108]);
                  integerLocal108++;
                }
                stringLocal79 = stringBuilderLocal77.toString();
                sceneWidgetPart013Local46.sceneWidgetState0135.stringState0598 = stringLocal79;
                integerLocal109 = sceneWidgetPart013Local46.sceneWidgetState0135.bitmapFontState0020.lineCount(stringLocal79, sceneWidgetPart013Local46.integerState0896 - 2 * sceneWidgetPart013Local46.sceneWidgetState0135.integerState0893);
                sceneWidgetPart013Local46.sceneWidgetState0135.setBoundsAndResetScroll(sceneWidgetPart013Local46.integerState0896, 0, integerLocal67, integerLocal109 * ComponentContainer.integerState0377, 0);
                integerLocal67 = integerLocal67 + ComponentContainer.integerState0377 * integerLocal109;
              }
              if (sceneWidgetPart013Local46.booleanState0200) {
                sceneWidgetPart013Local46.sceneWidgetState0130.stringState0598 = NodeHashTableIterator.substituteIndexedPlaceholders(121, AccountAndLobbyLabels.stringState0330, new String[]{stringLocal68});
                sceneWidgetPart013Local46.sceneWidgetState0130.setBoundsAndResetScroll(-(2 * SecondaryNodeHashTable.integerState0540) + sceneWidgetPart013Local46.integerState0896, 0, integerLocal67, ComponentContainer.integerState0377, SecondaryNodeHashTable.integerState0540);
                integerLocal67 = integerLocal67 + ComponentContainer.integerState0377;
              }
              if (sceneWidgetPart013Local46.booleanState0206) {
                sceneWidgetPart013Local46.sceneWidgetState0134.stringState0598 = NodeHashTableIterator.substituteIndexedPlaceholders(106, WhirlpoolHasher.stringState0440, new String[]{stringLocal68});
                sceneWidgetPart013Local46.sceneWidgetState0134.setBoundsAndResetScroll(-(SecondaryNodeHashTable.integerState0540 * 2) + sceneWidgetPart013Local46.integerState0896, 0, integerLocal67, ComponentContainer.integerState0377, SecondaryNodeHashTable.integerState0540);
                integerLocal67 = integerLocal67 + ComponentContainer.integerState0377;
              }
            }
            stringLocal70 = GameplayControls.getLobbyRoomStatusMessage(stringLocal68, sceneWidgetPart013Local46.integerState0844, true);
            if (stringLocal70 != null) {
              integerLocal104 = sceneWidgetPart013Local46.sceneWidgetState0145.bitmapFontState0020.lineCount(stringLocal70, -SecondaryNodeHashTable.integerState0540 + (sceneWidgetPart013Local46.integerState0896 - SecondaryNodeHashTable.integerState0540));
              sceneWidgetPart013Local46.sceneWidgetState0145.integerState0917 = sceneWidgetPart013Local46.integerState0846 * 256 / AppletSessionCookie.integerState0547;
              sceneWidgetPart013Local46.sceneWidgetState0145.stringState0598 = stringLocal70;
              sceneWidgetPart013Local46.sceneWidgetState0145.setBoundsAndResetScroll(-(SecondaryNodeHashTable.integerState0540 * 2) + sceneWidgetPart013Local46.integerState0896, 0, integerLocal67, integerLocal104 * ComponentContainer.integerState0377, SecondaryNodeHashTable.integerState0540);
              integerLocal67 = integerLocal67 + ComponentContainer.integerState0377 * integerLocal104;
            }
            if (integerLocal41 == 0) {
              sceneWidgetPart013Local46.integerState0895 = integerLocal67 - sceneWidgetPart013Local46.integerState0915;
            }
            if (integerLocal47 != 0) {
              AccountFormSupport.sceneWidgetPart008State0003.sceneWidgetState0090.positionWidgetBelow((SceneWidget) (objectLocal45), sceneWidgetPart013Local46, 2, 0);
            }
            integerLocal105 = 0;
            while (integerLocal105 < LobbyConnectionAndDisplaySupport.integerState0336) {
              stackBooleanLocal36 = sceneWidgetPart013Local46.sceneWidgetArrayState0009[integerLocal105].booleanState0218;
              if (stackBooleanLocal36) {
                if (PlayerNamePrompt.stringArrayArrayState0003 != null) {
                  if (null == PlayerNamePrompt.stringArrayArrayState0003[integerLocal105]) {
                    stackStringLocal35 = null;
                  } else {
                    stackStringLocal35 = PlayerNamePrompt.stringArrayArrayState0003[integerLocal105][sceneWidgetPart013Local46.byteArrayState0032[integerLocal105] & 255];
                  }
                } else {
                  stackStringLocal35 = null;
                }
                stringLocal74 = stackStringLocal35;
                if (stringLocal74 != null) {
                  PlayerMenuAndTooltipSupport.stringState0515 = AccountFieldStatusIndicator.stringArrayState0026[integerLocal105] + " - " + stringLocal74;
                } else {
                  PlayerMenuAndTooltipSupport.stringState0515 = AccountFieldStatusIndicator.stringArrayState0026[integerLocal105];
                }
              }
              integerLocal105++;
            }
            stackBooleanLocal101 = sceneWidgetPart013Local46.sceneWidgetState0138.booleanState0218;
            if (stackBooleanLocal101) {
              if (sceneWidgetPart013Local46.integerState0842 != 1) {
                stringLocal72 = ChatAndAccountState.stringArrayState0011[sceneWidgetPart013Local46.integerState0842];
              } else {
                stringLocal72 = HashNode.stringState0052;
              }
              PlayerMenuAndTooltipSupport.stringState0515 = ChatMessage.stringState0240 + " - " + stringLocal72;
            }
            if (sceneWidgetPart013Local46.sceneWidgetState0136.booleanState0218) {
              if (sceneWidgetPart013Local46.booleanState0208) {
                stackStringLocal37 = MultiplayerRankingTable.stringState0094;
              } else {
                stackStringLocal37 = NodeHashTable.stringState0508;
              }
              PlayerMenuAndTooltipSupport.stringState0515 = stackStringLocal37;
            }
            if (sceneWidgetPart013Local46.sceneWidgetState0143.booleanState0218) {
              if (!sceneWidgetPart013Local46.booleanState0205 &&
                !sceneWidgetPart013Local46.booleanState0200) {
                if (!sceneWidgetPart013Local46.booleanState0201) {
                  stackStringLocal38 = GameMenuOption.stringState0144;
                } else {
                  stackStringLocal38 = HashNode.stringState0051;
                }
              } else {
                stackStringLocal38 = QuickChatAndWidgetSupport.stringState0602;
              }
              PlayerMenuAndTooltipSupport.stringState0515 = stackStringLocal38;
            }
            if (sceneWidgetPart013Local46.sceneWidgetState0129.booleanState0218) {
              if (sceneWidgetPart013Local46.integerState0845 != 2) {
                stackStringLocal39 = StatefulWidgetPainter.stringState0039;
              } else {
                stackStringLocal39 = ConfirmedEmailAvailabilityValidator.stringState0537;
              }
              PlayerMenuAndTooltipSupport.stringState0515 = stackStringLocal39;
            }
            boolean frameRemainderLocal113 = true;
            if (sceneWidgetPart013Local46.integerState0891 != 0 &&
              !sceneWidgetPart013Local46.isLobbyRoomRowUnlinked((byte) 100)) {
              if (sceneWidgetPart013Local46.sceneWidgetState0140.integerState0891 != 0) {
                if (!sceneWidgetPart013Local46.booleanState0204 ||
                  sceneWidgetPart013Local46.booleanState0201 &&
                  (sceneWidgetPart013Local46.booleanState0205 ||
                  sceneWidgetPart013Local46.booleanState0200)) {
                  TileSpriteRenderer.sendLobbyJoinOrSpectateRequest(sceneWidgetPart013Local46.getRoomId(-36), (byte) -9, integerArgument6);
                } else {
                  EmailDomainLabelValidator.sendLobbyGameEntryRequest(false, sceneWidgetPart013Local46.getRoomId(-87), integerArgument6);
                }
                frameRemainderLocal113 = false;
              }
              else {
                LobbyGameContextSupport.openLobbyGameContextMenu(0, booleanArgument5, sceneWidgetPart013Local46, stringLocal68);
              }
            }
            sceneWidgetPart013Local46 = (LobbyRoomRow) (nodeDequeLocal43.nextBackward(true));
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal114) {
          caughtExceptionLocal40 = caughtParameterLocal114;
          runtimeExceptionLocal42 = caughtExceptionLocal40;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal42), "client.S(" + integerArgument1 + ',' + integerArgument2 + ',' + booleanArgument3 + ',' + integerArgument4 + ',' + booleanArgument5 + ',' + integerArgument6 + ',' + byteArgument7 + ')');
        }
    }

    private final boolean advanceGameAssetLoading(int integerArgument1) {
        RgbSprite[] cachedRgbSpriteArrayLocal1 = null;
        RgbSprite[] cachedRgbSpriteArrayLocal2 = null;
        RgbSprite[] cachedRgbSpriteArrayLocal3 = null;
        RgbSprite[] cachedRgbSpriteArrayLocal4 = null;
        RgbSprite[] cachedRgbSpriteArrayLocal5 = null;
        RgbSprite[] cachedRgbSpriteArrayLocal6 = null;
        RgbSprite[] cachedRgbSpriteArrayLocal7 = null;
        RgbSprite[] cachedRgbSpriteArrayLocal8 = null;
        RuntimeException runtimeExceptionLocal9 = null;
        int integerLocal10 = 0;
        int stackIntegerLocal11 = 0;
        int stackIntegerLocal12 = 0;
        int stackIntegerLocal13 = 0;
        int stackIntegerLocal14 = 0;
        int stackIntegerLocal15 = 0;
        int stackIntegerLocal16 = 0;
        int stackIntegerLocal17 = 0;
        int stackIntegerLocal18 = 0;
        int stackIntegerLocal19 = 0;
        int stackIntegerLocal20 = 0;
        byte[] stackByteArrayLocal21 = null;
        int stackIntegerLocal22 = 0;
        RuntimeException caughtExceptionLocal23 = null;
        PcmResampler pcmResamplerLocal24 = null;
        IndexedSprite[] indexedSpriteArrayLocal25 = null;
        byte[] byteArrayLocal26 = null;
        IndexedSprite[] indexedSpriteArrayLocal27 = null;
        byte[] byteArrayLocal28 = null;
        int integerLocal29 = 0;
        RgbSprite rgbSpriteLocal30 = null;
        Object objectLocal31 = null;
        IndexedSprite indexedSpriteLocal32 = null;
        RgbSprite[] rgbSpriteArrayLocal33 = null;
        byte[] byteArrayLocal34 = null;
        int integerLocal35 = 0;
        int integerLocal36 = 0;
        byte[] byteArrayLocal37 = null;
        int integerLocal38 = 0;
        RgbSprite rgbSpriteLocal39 = null;
        RgbSprite[] rgbSpriteArrayLocal40 = null;
        int integerLocal41 = 0;
        RgbSprite[][] rgbSpriteArrayArrayLocal42 = null;
        int integerLocal43 = 0;
        RgbSprite rgbSpriteLocal44 = null;
        RgbSprite[][] rgbSpriteArrayArrayLocal45 = null;
        IndexedSprite indexedSpriteLocal46 = null;
        int integerLocal47 = 0;
        int integerLocal48 = 0;
        int integerLocal49 = 0;
        int integerLocal50 = 0;
        int integerLocal51 = 0;
        int integerLocal52 = 0;
        byte[] byteArrayLocal53;
        RgbSprite[] rgbSpriteArrayLocal54;
        int integerLocal55;
        integerLocal10 = obfuscationControl ? 1 : 0;
        try {
          if (null != ThemeTips.resourceArchiveState0009) {
            MenuEffectsAndRankingRequests.settleLobbyAccountDialogs((byte) -123);
            RichTextWidget.setStartupProgress(65.0f, integerArgument1 + 98, ReturnedShape.stringState0472);
            this.renderFrame(320);
            ModalDialogHost.networkSupport011State0001 = new SoundCache(ThemeTips.resourceArchiveState0009, RootInterfaceState.resourceArchiveState0001);
            LoginResponseAndMatchAssets.rawSoundState0016 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "fruit_step", integerArgument1 ^ 0);
            rawSoundState0005 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "cooked_fruit_step", 0);
            FullscreenStatusDialog.rawSoundState0010 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_loose_shape_rotate", 0);
            InterfaceSpriteThemeBuilder.rawSoundState0004 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_loose_shape_land_squish", 0);
            MenuEffectsAndRankingRequests.rawSoundState0007 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_group_shape_land", 0);
            MouseWheelInput.rawSoundState0009 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "fruit_move", 0);
            TooltipAndAccountSupport.rawSoundState0023 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_loose_tiles_pop", 0);
            ScorePopup.rawSoundState0020 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_solid_tiles_pop2", 0);
            PlayerNameAvailabilityValidator.rawSoundArrayState0002[0] = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_combo_1", 0);
            PlayerNameAvailabilityValidator.rawSoundArrayState0002[1] = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_combo_2", integerArgument1 + 0);
            PlayerNameAvailabilityValidator.rawSoundArrayState0002[2] = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_combo_3", QuickChatParameterKind.bitwiseXor(integerArgument1, 0));
            PlayerNameAvailabilityValidator.rawSoundArrayState0002[3] = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_combo_4", QuickChatParameterKind.bitwiseXor(integerArgument1, 0));
            DelayedInboundPacket.rawSoundState0002 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_simultaneous_bonus2", 0);
            EmailLoginCredentials.rawSoundState0015 = ModalDialogHost.networkSupport011State0001.getMusicSampleByName((byte) 101, "", "db_loose_drill");
            ClientNoticeAndMenuFrameState.rawSoundState0008 = ModalDialogHost.networkSupport011State0001.getMusicSampleByName((byte) 101, "", "db_bucket_water_capsule2");
            TextHotspotBounds.rawSoundState0017 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_quake", integerArgument1 ^ 0);
            IsaacRandom.rawSoundState0006 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_special_item_explode", integerArgument1 ^ 0);
            pcmResamplerLocal24 = new PcmResampler(22050, 11025);
            TextHotspotBounds.rawSoundState0017 = TextHotspotBounds.rawSoundState0017.resample(pcmResamplerLocal24);
            IsaacRandom.rawSoundState0006 = IsaacRandom.rawSoundState0006.resample(pcmResamplerLocal24);
            SceneWidget.rawSoundState0022 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_poison", integerArgument1 ^ 0);
            AlternateUsernameLoginCredentials.rawSoundState0018 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_glass_lower", 0);
            LabeledCheckboxWidget.rawSoundArrayState0001[2] = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_bucket_glass_crack2_2", integerArgument1 + 0);
            LabeledCheckboxWidget.rawSoundArrayState0001[1] = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_bucket_glass_crack3", integerArgument1 + 0);
            LabeledCheckboxWidget.rawSoundArrayState0001[0] = ModalDialogHost.networkSupport011State0001.getMusicSampleByName((byte) 101, "", "db_bucket_glass_explode");
            FrameTimer.rawSoundState0011 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_bucket_explode", 0);
            LoginCredentials.rawSoundState0013 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_bucket_debris", 0);
            DelayedInboundPacket.rawSoundState0003 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_loose_shape_fall_looped", 0);
            PcmPlayerService.rawSoundState0019 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_loose_shape_fall_quake_looped", 0);
            LobbySocialTabs.rawSoundState0001 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_suck_into_machine", 0);
            ComponentContainer.rawSoundState0014 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "microwave_motor_2", 0);
            MultiplayerRankingResponses.rawSoundState0021 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_shape_out_of_machine2", integerArgument1 ^ 0);
            QuickChatMenu.rawSoundState0012 = ModalDialogHost.networkSupport011State0001.getSoundEffectByName("", "db_last_shape_out", 0);
            ThemeTips.resourceArchiveState0009 = null;
            RootInterfaceState.resourceArchiveState0001 = null;
            NodeDeque.resetClientFrameTiming(true);
            return false;
          }
          if (MouseInput.resourceArchiveState0026 != null) {
            RichTextWidget.setStartupProgress(75.0f, -96, ClientTextAndPackedDataSupport.stringState0577);
            this.renderFrame(320);
            LoginCredentials.musicTrackState0004 = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Deko Bloko Titlescreen");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[0][0] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Ant_and_Deko_remix_NORMAL");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[0][1] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Ant_and_Deko_remix_PANIC");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[0][2] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Ant_and_Deko_remix_REALLY_PANIC");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[0][3] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Ant_and_Deko_remix_FINISH_THEM");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[1][0] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Art_Deko_remix_NORMAL");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[1][1] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Art_Deko_remix_PANIC");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[1][2] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Art_Deko_remix_REALLY_PANIC");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[1][3] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Art_Deko_remix_FINISH_THEM");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[2][0] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Bokonosis!_remix_NORMAL");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[2][1] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Bokonosis!_remix_PANIC");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[2][2] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Bokonosis!_remix_REALLY_PANIC");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[2][3] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Bokonosis!_remix_FINISH_THEM");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[6][0] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Deko_Rating_remix_NORMAL");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[6][1] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Deko_Rating_remix_PANIC");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[6][2] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Deko_Rating_remix_REALLY_PANIC");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[6][3] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Deko_Rating_remix_FINISH_THEM");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[7][0] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/double_deko_NORMAL");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[7][1] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/double_deko_PANIC");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[7][2] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/double_deko_REALLY_PANIC");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[7][3] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/double_deko_FINISH_THEM");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[4][0] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/making_connections_remix_NORMAL");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[4][1] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/making_connections_remix_PANIC");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[4][2] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/making_connections_remix_REALLY_PANIC");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[4][3] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/making_connections_remix_FINISH_THEM");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[3][0] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Oh No Boko!_remix_NORMAL");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[3][1] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Oh No Boko!_remix_PANIC");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[3][2] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Oh No Boko!_remix_REALLY_PANIC");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[3][3] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Oh No Boko!_remix_FINISH_THEM");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[5][0] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Swab the Deks!_remix_NORMAL");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[5][1] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Swab the Deks!_remix_PANIC");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[5][2] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Swab the Deks!_remix_REALLY_PANIC");
            LevelProgressStateRequest.musicTrackArrayArrayState0001[5][3] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Swab the Deks!_remix_FINISH_THEM");
            IsaacRandom.musicTrackArrayState0001[0] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/momentum_remix_NORMAL");
            IsaacRandom.musicTrackArrayState0001[1] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/momentum_remix_PANIC");
            IsaacRandom.musicTrackArrayState0001[2] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/momentum_remix_REALLY_PANIC");
            IsaacRandom.musicTrackArrayState0001[3] = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/momentum_remix_FINISH_THEM");
            PlayerNamePrompt.musicTrackState0001 = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Deko Bloko Game Win");
            ChatInputAndFrameSupport.musicTrackState0006 = AsyncUrlDownload.loadMusicTrackByName(MouseInput.resourceArchiveState0026, 91, "", ModalDialogHost.networkSupport011State0001, "music/Deko Bloko Game Lose");
            MouseInput.resourceArchiveState0026 = null;
            NodeDeque.resetClientFrameTiming(true);
            return false;
          }
          if (null == StandardContentDialog.resourceArchiveState0015) {
            if (MultiplayerRankingTable.resourceArchiveState0003 != null) {
              SoundAndChatReportSupport.setChatHuffmanCodec((byte) -93, new HuffmanCodec(MultiplayerRankingTable.resourceArchiveState0003.getFileByName(0, "huffman", "")));
              MultiplayerRankingTable.resourceArchiveState0003 = null;
              NodeDeque.resetClientFrameTiming(true);
              return false;
            }
            InterfaceSpriteThemeBuilder.configureInterfaceThemeFromSprites(320, LinkWidgetPainter.rgbSpriteArrayState0020, Framebuffer.renderingSupport010State0001, true, SceneWidgetNode.renderingSupport010State0002, 20, integerArgument1, 4, 1, 20, 20, 20, DefaultTextWidgetRenderer.rgbSpriteArrayState0001, 14, 480, 240, CacheWorkQueue.rgbSpriteArrayState0016, 32, 16, 0, 5);
            FrameTimer.configureInterfaceThemeFromFrameSprites(LinkWidgetPainter.rgbSpriteArrayState0020, SceneWidgetNode.renderingSupport010State0002, DefaultTextWidgetRenderer.rgbSpriteArrayState0001, 320, 20, 0, 32, 20, 240, 4, 5, 20, Framebuffer.renderingSupport010State0001, CacheWorkQueue.rgbSpriteArrayState0016, 1, 14, 10406, 0, 16, 20);
            ComponentContainer.renderingSupport007State0006 = GameMenuAndAccountSupport.buildGameMenu(false, false, 0, false, false, 32357, false, false);
            FunOrbClient.setTargetFrameRate(50, -27096);
            CachedArchiveSource.setScreenshotCarouselTiming((byte) 86, 50);
            AccountFlowStage.configureKeyRepeatDelays(integerArgument1 + 4, 50);
            MusicTrackPlayback.startMusicTrack(256, LoginCredentials.musicTrackState0004, true);
            NodeDeque.resetClientFrameTiming(true);
            return true;
          }
          RichTextWidget.setStartupProgress(90.0f, 96, AchievementPopupEntry.stringState0582);
          this.renderFrame(320);
          DraggableWidgetContainer.renderingSupport009State0005 = AccountValidationResult.loadBitmapFontByName("", GameSession.resourceArchiveState0019, RootInterfaceState.resourceArchiveState0002, (byte) 108, "arial13");
          indexedSpriteArrayLocal25 = ResizableModalDialog.loadIndexedSpriteFramesByName("", RootInterfaceState.resourceArchiveState0002, false, "arialbold14");
          byteArrayLocal26 = GameSession.resourceArchiveState0019.getFileByName(0, "", "arialbold14");
          SceneWidget.renderingSupport009State0007 = AbstractSprite.createBitmapFontFromGlyphSprites(indexedSpriteArrayLocal25, 55, byteArrayLocal26);
          SceneWidgetNode.renderingSupport010State0002 = SoundAndChatReportSupport.buildPalettedBitmapFontFromGlyphs((byte) -49, 16777215, 1, indexedSpriteArrayLocal25, byteArrayLocal26, 1);
          indexedSpriteArrayLocal27 = ResizableModalDialog.loadIndexedSpriteFramesByName("tinybloko", EmailFormatValidator.resourceArchiveState0008, false, "");
          byteArrayLocal28 = StandardContentDialog.resourceArchiveState0015.getFileByName(integerArgument1 ^ 0, "tinybloko", "");
          AnimatedTextPopup.renderingSupport009State0003 = AbstractSprite.createBitmapFontFromGlyphSprites(indexedSpriteArrayLocal27, integerArgument1 ^ 111, byteArrayLocal28);
          integerLocal29 = 0;
          while (true) {
            stackIntegerLocal11 = ~indexedSpriteArrayLocal27.length;
            boolean frameRemainderLocal56 = true;
            if (stackIntegerLocal11 < ~integerLocal29) {
              indexedSpriteLocal32 = indexedSpriteArrayLocal27[integerLocal29];
              byteArrayLocal34 = new byte[4 * (indexedSpriteLocal32.integerState0426 * indexedSpriteLocal32.integerState0425)];
              stackIntegerLocal12 = 0;
              frameRemainderLocal56 = (integerLocal10 == 0);
              if (frameRemainderLocal56) {
                integerLocal36 = stackIntegerLocal12;
                while (integerLocal36 < indexedSpriteLocal32.integerState0426) {
                  stackIntegerLocal11 = 0;
                  integerLocal38 = stackIntegerLocal11;
                  while (indexedSpriteLocal32.integerState0425 > integerLocal38) {
                    integerLocal41 = indexedSpriteLocal32.byteArrayState0021[indexedSpriteLocal32.integerState0425 * integerLocal36 + integerLocal38];
                    integerLocal43 = 2 * integerLocal38 + 4 * indexedSpriteLocal32.integerState0425 * integerLocal36;
                    byteArrayLocal34[integerLocal43] = (byte) integerLocal41;
                    byteArrayLocal34[1 + integerLocal43] = (byte) integerLocal41;
                    byteArrayLocal34[integerLocal43 + 2 * indexedSpriteLocal32.integerState0425] = (byte) integerLocal41;
                    byteArrayLocal34[indexedSpriteLocal32.integerState0425 * 2 + integerLocal43 + 1] = (byte) integerLocal41;
                    integerLocal38++;
                  }
                  integerLocal36++;
                }
                indexedSpriteLocal32.integerState0427 = indexedSpriteLocal32.integerState0427 * 2;
                indexedSpriteLocal32.integerState0423 = indexedSpriteLocal32.integerState0423 * 2;
                indexedSpriteLocal32.integerState0422 = indexedSpriteLocal32.integerState0422 * 2;
                indexedSpriteLocal32.integerState0425 = indexedSpriteLocal32.integerState0425 * 2;
                indexedSpriteLocal32.integerState0426 = indexedSpriteLocal32.integerState0426 * 2;
                indexedSpriteLocal32.byteArrayState0021 = byteArrayLocal34;
                indexedSpriteLocal32.integerState0428 = indexedSpriteLocal32.integerState0428 * 2;
                integerLocal29++;
                continue;
              }
            }
            if (frameRemainderLocal56) {
              stackIntegerLocal12 = 0;
            }
            integerLocal29 = stackIntegerLocal12;
            do {
              if (integerLocal29 >= byteArrayLocal28.length) {
                DefaultTextWidgetRenderer.renderingSupport009State0001 = AbstractSprite.createBitmapFontFromGlyphSprites(indexedSpriteArrayLocal27, integerArgument1 ^ 103, byteArrayLocal28);
                Framebuffer.renderingSupport010State0001 = SoundAndChatReportSupport.buildPalettedBitmapFontFromGlyphs((byte) 100, 16694016, 2, indexedSpriteArrayLocal27, byteArrayLocal28, 1);
                Framebuffer.renderingSupport010State0001.integerArrayArrayState0018[1] = new int[]{0, 16777215, 1};
                break;
              }
              byteArrayLocal28[integerLocal29] = (byte)(byteArrayLocal28[integerLocal29] * 2);
              integerLocal29++;
            } while (integerLocal10 == 0);
            integerLocal29 = 0;
            while (true) {
              stackIntegerLocal13 = ~integerLocal29;
              boolean frameRemainderLocal57 = true;
              if (stackIntegerLocal13 > ~indexedSpriteArrayLocal27.length) {
                indexedSpriteLocal32 = indexedSpriteArrayLocal27[integerLocal29];
                byteArrayLocal34 = new byte[indexedSpriteLocal32.integerState0425 * indexedSpriteLocal32.integerState0426 * 9 / 4];
                stackIntegerLocal14 = 0;
                frameRemainderLocal57 = (integerLocal10 == 0);
                if (frameRemainderLocal57) {
                  integerLocal36 = stackIntegerLocal14;
                  while (indexedSpriteLocal32.integerState0426 > integerLocal36) {
                    stackIntegerLocal13 = 0;
                    integerLocal38 = stackIntegerLocal13;
                    while (integerLocal38 < indexedSpriteLocal32.integerState0425) {
                      integerLocal41 = indexedSpriteLocal32.byteArrayState0021[integerLocal38 + indexedSpriteLocal32.integerState0425 * integerLocal36];
                      integerLocal43 = indexedSpriteLocal32.integerState0425 * (integerLocal36 * 9) / 4 + 3 * integerLocal38 / 2;
                      byteArrayLocal34[integerLocal43] = (byte) integerLocal41;
                      byteArrayLocal34[1 + integerLocal43] = (byte) integerLocal41;
                      byteArrayLocal34[2 + integerLocal43] = (byte) integerLocal41;
                      byteArrayLocal34[integerLocal43 + 3 * indexedSpriteLocal32.integerState0425 / 2] = (byte) integerLocal41;
                      byteArrayLocal34[1 + integerLocal43 + indexedSpriteLocal32.integerState0425 * 3 / 2] = (byte) integerLocal41;
                      byteArrayLocal34[2 + (integerLocal43 + 3 * indexedSpriteLocal32.integerState0425 / 2)] = (byte) integerLocal41;
                      byteArrayLocal34[integerLocal43 + 3 * indexedSpriteLocal32.integerState0425] = (byte) integerLocal41;
                      byteArrayLocal34[integerLocal43 + 3 * indexedSpriteLocal32.integerState0425 + 1] = (byte) integerLocal41;
                      byteArrayLocal34[integerLocal43 + (3 * indexedSpriteLocal32.integerState0425 + 2)] = (byte) integerLocal41;
                      integerLocal38 += 2;
                    }
                    integerLocal36 += 2;
                  }
                  indexedSpriteLocal32.integerState0427 = 3 * indexedSpriteLocal32.integerState0427 / 2;
                  indexedSpriteLocal32.integerState0426 = indexedSpriteLocal32.integerState0426 * 3 / 2;
                  indexedSpriteLocal32.byteArrayState0021 = byteArrayLocal34;
                  indexedSpriteLocal32.integerState0428 = indexedSpriteLocal32.integerState0428 * 3 / 2;
                  indexedSpriteLocal32.integerState0423 = indexedSpriteLocal32.integerState0423 * 3 / 2;
                  indexedSpriteLocal32.integerState0425 = indexedSpriteLocal32.integerState0425 * 3 / 2;
                  indexedSpriteLocal32.integerState0422 = indexedSpriteLocal32.integerState0422 * 3 / 2;
                  integerLocal29++;
                  continue;
                }
              }
              if (frameRemainderLocal57) {
                stackIntegerLocal14 = 0;
              }
              integerLocal29 = stackIntegerLocal14;
              do {
                if (byteArrayLocal28.length <= integerLocal29) {
                  GameApplet.renderingSupport009State0002 = AbstractSprite.createBitmapFontFromGlyphSprites(indexedSpriteArrayLocal27, 121, byteArrayLocal28);
                  DefaultTextWidgetRenderer.rgbSpriteArrayState0001 = ProxyAuthenticationRequiredException.loadSymmetricNineSliceSprites("ui_frame_vbrick", "ui_frame_hbrick", EmailFormatValidator.resourceArchiveState0008, true, "ui_frame_corner");
                  LinkWidgetPainter.rgbSpriteArrayState0020 = InteractiveComponent.loadTrimmedNineSliceFramesByName("ui_button_up", "", integerArgument1 ^ -95, EmailFormatValidator.resourceArchiveState0008);
                  CacheWorkQueue.rgbSpriteArrayState0016 = InteractiveComponent.loadTrimmedNineSliceFramesByName("ui_button_highlight", "", -114, EmailFormatValidator.resourceArchiveState0008);
                  UiComponent.rgbSpriteArrayState0005 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "chat_toggle_button");
                  StartupLogoAndNoticeState.rgbSpriteArrayState0015 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "chat_toggle_button_highlight");
                  VertexMesh.rgbSpriteState0063 = DropTargetWidgetContainer.loadNamedRgbSprite(RootInterfaceState.resourceArchiveState0002, "unachieved", "basic", 8192);
                  MouseInput.rgbSpriteState0072 = DropTargetWidgetContainer.loadNamedRgbSprite(RootInterfaceState.resourceArchiveState0002, "locked", "basic", integerArgument1 + 8192);
                  ProxyAuthenticationRequiredException.rgbSpriteState0011 = new RgbSprite(32, 32);
                  ProxyAuthenticationRequiredException.rgbSpriteState0011.bindAsRenderTarget();
                  VertexMesh.rgbSpriteState0063.drawDownscaledAreaAveraged(0, 0, 32, 32);
                  AccountFormSupport.rgbSpriteState0018 = new RgbSprite(32, 32);
                  AccountFormSupport.rgbSpriteState0018.bindAsRenderTarget();
                  MouseInput.rgbSpriteState0072.drawDownscaledAreaAveraged(0, 0, 32, 32);
                  CachedArchiveSource.framebufferState0001.bindFramebufferRaster((byte) -84);
                  break;
                }
                byteArrayLocal28[integerLocal29] = (byte)(byteArrayLocal28[integerLocal29] * 3 / 2);
                integerLocal29++;
              } while (integerLocal10 == 0);
              rgbSpriteLocal30 = DropTargetWidgetContainer.loadNamedRgbSprite(RootInterfaceState.resourceArchiveState0002, "orbcoin", "basic", 8192);
              LobbyOptionsArtwork.rgbSpriteState0052 = new RgbSprite(20, 20);
              LobbyOptionsArtwork.rgbSpriteState0052.bindAsRenderTarget();
              rgbSpriteLocal30.drawDownscaledAreaAveraged(0, 0, 20, 20);
              CachedArchiveSource.framebufferState0001.bindFramebufferRaster((byte) -106);
              objectLocal31 = null;
              AccountFormSupport.indexedSpriteArrayState0003 = ResizableModalDialog.loadIndexedSpriteFramesByName("solid_mask", EmailFormatValidator.resourceArchiveState0008, false, "");
              AppletSessionCookie.rgbSpriteArrayState0019 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "pop");
              BirthDateValidator.rgbSpriteArrayState0022 = NodeHashTable.doubleSpriteFramesWithInterpolation(integerArgument1 ^ 25972, false, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "explode"), false);
              QuickChatParameterKind.rgbSpriteState0047 = QuickChatPhrase.doubleSpriteWithInterpolation(DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "wildcard", "", 8192), false, (byte) -28, false);
              AgeValidator.rgbSpriteState0026 = QuickChatParameterKind.rgbSpriteState0047.copy();
              rgbSpriteArrayLocal33 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "specialitems");
              integerLocal35 = 0;
              scanLoop1: while (true) {
                if (integerLocal35 < 6) {
                  stackIntegerLocal15 = 0;
                  if (integerLocal10 != 0) {
                    break scanLoop1;
                  }
                  integerLocal36 = stackIntegerLocal15;
                  while (4 > integerLocal36) {
                    ClientInputAndArtworkState.rgbSpriteArrayArrayState0008[integerLocal35][integerLocal36] = QuickChatPhrase.doubleSpriteWithInterpolation(rgbSpriteArrayLocal33[integerLocal35 * 4 + integerLocal36], false, (byte) -55, false);
                    integerLocal36++;
                  }
                  integerLocal35++;
                  continue scanLoop1;
                }
                stackIntegerLocal15 = 0;
                break;
              }
              integerLocal35 = stackIntegerLocal15;
              while (true) {
                stackIntegerLocal16 = ~integerLocal35;
                boolean frameRemainderLocal58 = true;
                if (stackIntegerLocal16 > -9) {
                  rgbSpriteArrayLocal33 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(integerArgument1 + 112, EmailFormatValidator.resourceArchiveState0008, "", DisplayModeController.stringArrayState0038[integerLocal35] + "_tiles");
                  stackIntegerLocal20 = 0;
                  frameRemainderLocal58 = (integerLocal10 == 0);
                  if (frameRemainderLocal58) {
                    integerLocal36 = stackIntegerLocal20;
                    while (7 > integerLocal36) {
                      TileSpriteAssets.rgbSpriteArrayArrayState0006[integerLocal35][integerLocal36] = QuickChatPhrase.doubleSpriteWithInterpolation(rgbSpriteArrayLocal33[integerLocal36], false, (byte) -63, false);
                      integerLocal36++;
                    }
                    TileSpriteAssets.rgbSpriteArrayArrayState0006[integerLocal35][7] = AgeValidator.rgbSpriteState0026;
                    integerLocal36 = 0;
                    scanLoop2: while (true) {
                      stackIntegerLocal17 = -8;
                      if (stackIntegerLocal17 < ~integerLocal36) {
                        rgbSpriteLocal39 = QuickChatPhrase.doubleSpriteWithInterpolation(rgbSpriteArrayLocal33[integerLocal36 + 7], true, (byte) -124, true);
                        stackIntegerLocal16 = 0;
                        integerLocal41 = stackIntegerLocal16;
                        scanLoop3: while (true) {
                          stackIntegerLocal18 = -17;
                          stackIntegerLocal19 = ~integerLocal41;
                          if (stackIntegerLocal18 < stackIntegerLocal19) {
                            rgbSpriteLocal44 = rgbSpriteLocal39.copy();
                            rgbSpriteLocal44.bindAsRenderTarget();
                            TileSpriteAssets.rgbSpriteArrayArrayState0006[integerLocal35][integerLocal36].drawDownscaledAreaBlended(6, 6, 24, 24);
                            rgbSpriteLocal39.drawWithOpacity(0, 0, 128);
                            indexedSpriteLocal46 = AccountFormSupport.indexedSpriteArrayState0003[integerLocal41];
                            stackIntegerLocal17 = 0;
                            integerLocal47 = stackIntegerLocal17;
                            while (1296 > integerLocal47) {
                              integerLocal48 = indexedSpriteLocal46.integerArrayState0183[indexedSpriteLocal46.byteArrayState0021[integerLocal47] & 255] & 255;
                              integerLocal49 = rgbSpriteLocal44.integerArrayState0024[integerLocal47];
                              stackIntegerLocal18 = integerLocal48;
                              stackIntegerLocal19 = 128;
                              if (stackIntegerLocal18 > stackIntegerLocal19) {
                                integerLocal50 = 131586 * (integerLocal48 - 128);
                                integerLocal51 = integerLocal49;
                                integerLocal52 = integerLocal51 + integerLocal50;
                                integerLocal50 = (16711935 & integerLocal51) + (16711935 & integerLocal50);
                                integerLocal55 = (-integerLocal50 + integerLocal52 & 65536) + (16777472 & integerLocal50);
                                integerLocal49 = integerLocal52 - integerLocal55 | integerLocal55 - (integerLocal55 >>> 8);
                              } else {
                                integerLocal49 = ((integerLocal49 & 16711935) * integerLocal48 >> 7 & 16711935) + (((65280 & integerLocal49) * integerLocal48 & 8355876) >> 7);
                              }
                              if (integerLocal49 == 0) {
                                integerLocal49 = 1;
                              }
                              rgbSpriteLocal44.integerArrayState0024[integerLocal47] = integerLocal49;
                              integerLocal47++;
                            }
                            EmailLoginCredentials.rgbSpriteArrayArrayArrayState0001[integerLocal35][integerLocal36][integerLocal41] = rgbSpriteLocal44;
                            integerLocal41++;
                            continue scanLoop3;
                          }
                          break;
                        }
                        integerLocal36++;
                        continue scanLoop2;
                      }
                      break;
                    }
                    LobbyListPane.rgbSpriteArrayState0025[integerLocal35] = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, DisplayModeController.stringArrayState0038[integerLocal35] + "_bucketback", "", 8192);
                    LobbyListPane.rgbSpriteArrayState0025[integerLocal35].normalizeCanvas();
                    integerLocal35++;
                    continue;
                  }
                }
                if (frameRemainderLocal58) {
                  CachedArchiveSource.framebufferState0001.bindFramebufferRaster((byte) -114);
                  stackIntegerLocal20 = 0;
                }
                integerLocal35 = stackIntegerLocal20;
                boolean naturalLoopExitLocal59 = false;
                while (!(naturalLoopExitLocal59 = (8 <= integerLocal35))) {
                  stackByteArrayLocal21 = ChatVisibilityAndOptionSupport.resourceArchiveState0005.getFileByName(integerArgument1 + 0, "", DisplayModeController.stringArrayState0038[integerLocal35] + ".jpg");
                  if (integerLocal10 == 0) {
                    byteArrayLocal37 = stackByteArrayLocal21;
                    NanoFrameTimer.rgbSpriteArrayState0009[integerLocal35] = new RgbSprite(byteArrayLocal37, (java.awt.Component) ((Object) AchievementsAndQuickChatState.canvasState0001));
                    integerLocal35++;
                    continue;
                  }
                  break;
                }
                if (naturalLoopExitLocal59) {
                  stackByteArrayLocal21 = ChatVisibilityAndOptionSupport.resourceArchiveState0005.getFileByName(integerArgument1 + 0, "", "menu2.jpg");
                }
                byteArrayLocal34 = stackByteArrayLocal21;
                TabbedPane.rgbSpriteState0058 = new RgbSprite(byteArrayLocal34, (java.awt.Component) ((Object) AchievementsAndQuickChatState.canvasState0001));
                byteArrayLocal53 = ChatVisibilityAndOptionSupport.resourceArchiveState0005.getFileByName(0, "", "achievements.jpg");
                CipherPacketBuffer.rgbSpriteArrayState0030 = ClientPlatformUtilities.splitHorizontalSpriteStrip(31, new RgbSprite(byteArrayLocal53, (java.awt.Component) ((Object) AchievementsAndQuickChatState.canvasState0001)), -10241);
                rgbSpriteArrayLocal40 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "achievements");
                integerLocal41 = 0;
                while (integerLocal41 < 31) {
                  rgbSpriteArrayLocal40[integerLocal41].normalizeCanvas();
                  AbuseReportPanel.applySpriteTransparencyMask(0, rgbSpriteArrayLocal40[integerLocal41], CipherPacketBuffer.rgbSpriteArrayState0030[integerLocal41]);
                  rgbSpriteArrayLocal40[integerLocal41] = null;
                  integerLocal41++;
                  if (integerLocal10 == 0) {
                    continue;
                  }
                  break;
                }
                rgbSpriteArrayLocal54 = null;
                ConfirmedEmailAvailabilityValidator.rgbSpriteArrayState0029 = new RgbSprite[31];
                integerLocal41 = 0;
                do {
                  if (integerLocal41 >= 31) {
                    CachedArchiveSource.framebufferState0001.bindFramebufferRaster((byte) -108);
                    LoginResponseAndMatchAssets.rgbSpriteState0042 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "ui_clouds", "", 8192);
                    DelegatingCanvas.rgbSpriteState0013 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "ui_border_tl", "", 8192);
                    AchievementsAndQuickChatState.rgbSpriteState0024 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "ui_border_t", "", 8192);
                    MenuSelectionInput.rgbSpriteState0056 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "ui_border_tr", "", 8192);
                    UiTextAndColourSupport.rgbSpriteState0016 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "ui_border_l", "", integerArgument1 ^ 8192);
                    TextFieldValidator.rgbSpriteState0076 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "ui_border_r", "", 8192);
                    VertexMesh.rgbSpriteState0064 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "ui_border_bl", "", 8192);
                    LoginResponseAndMatchAssets.rgbSpriteState0041 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "ui_border_b", "", 8192);
                    RasterStateSnapshot.rgbSpriteState0071 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "ui_border_br", "", integerArgument1 ^ 8192);
                    UsernameLoginCredentials.rgbSpriteState0075 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "ui_menu_title", "", 8192);
                    LobbyRoomRow.rgbSpriteState0062 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "ui_lobby_logo", "", 8192);
                    RememberedLoginMethod.rgbSpriteState0021 = AbuseReportPanel.createScaledTextSprite(16776192, 16743168, MultiplayerRankingResponses.stringState0567, AnimatedTextPopup.renderingSupport009State0003, 6, 0, (byte) 107);
                    KeyboardEventState.rgbSpriteState0074 = AbuseReportPanel.createScaledTextSprite(16776192, 16743168, LobbySocialTabs.stringState0028, AnimatedTextPopup.renderingSupport009State0003, 6, 0, (byte) 120);
                    rgbSpriteArrayState0007[0] = AbuseReportPanel.createScaledTextSprite(16776192, 16743168, BirthDateChatEnableForm.stringState0350, AnimatedTextPopup.renderingSupport009State0003, 6, 0, (byte) 120);
                    rgbSpriteArrayState0007[1] = AbuseReportPanel.createScaledTextSprite(16776192, 16743168, BirthDateValidator.stringState0447, AnimatedTextPopup.renderingSupport009State0003, 6, 0, (byte) 114);
                    rgbSpriteArrayState0007[2] = AbuseReportPanel.createScaledTextSprite(16776192, 16743168, ArchiveIndex.stringState0013, AnimatedTextPopup.renderingSupport009State0003, 6, 0, (byte) 104);
                    IntrusiveNodeHashTable.rgbSpriteState0036 = AbuseReportPanel.createScaledTextSprite(16776192, 16743168, LabeledWidgetContainer.stringState0109, AnimatedTextPopup.renderingSupport009State0003, 6, 0, (byte) 102);
                    MatchSeedAndInterfaceState.rgbSpriteState0029 = AbuseReportPanel.createScaledTextSprite(16776192, 16743168, CacheWorkQueue.stringState0265, AnimatedTextPopup.renderingSupport009State0003, 6, 0, (byte) 99);
                    ArchiveIndex.rgbSpriteState0004 = AbuseReportPanel.createScaledTextSprite(16776192, 16743168, SessionAndPrivateChatState.stringState0542, AnimatedTextPopup.renderingSupport009State0003, 6, 0, (byte) 88);
                    LobbyRoomRow.rgbSpriteArrayArrayState0013[0] = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "fruit_buckettop");
                    ByteArrayPoolSupport.rgbSpriteArrayArrayState0012[0] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "fruit_lefttex"), true);
                    LobbyAssetsAndLogoEffects.rgbSpriteArrayArrayState0002[0] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "fruit_leftsidetex"), true);
                    NineSliceSprite.indexedSpriteArrayArrayState0001[0] = ResizableModalDialog.loadIndexedSpriteFramesByName("fruit_leftmask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    AccountDialogAndChatSupport.rgbSpriteArrayArrayState0009[0] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "fruit_righttex"), true);
                    SecondaryNodeDequeIterator.rgbSpriteArrayArrayState0005[0] = NodeHashTable.doubleSpriteFramesWithInterpolation(QuickChatParameterKind.bitwiseXor(integerArgument1, 25972), true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "fruit_rightsidetex"), true);
                    ProxySocketFactory.indexedSpriteArrayArrayState0003[0] = ResizableModalDialog.loadIndexedSpriteFramesByName("fruit_rightmask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    ArchiveIndex.rgbSpriteArrayArrayState0001[0] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "fruit_bottomtex"), true);
                    FramedButtonPainter.indexedSpriteArrayArrayState0002[0] = ResizableModalDialog.loadIndexedSpriteFramesByName("fruit_bottommask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    LobbyRoomRow.rgbSpriteArrayArrayState0013[1] = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "animals_buckettop");
                    cachedRgbSpriteArrayLocal1 = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, false, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "animals_sidespr"), true);
                    AccountDialogAndChatSupport.rgbSpriteArrayArrayState0010[1] = cachedRgbSpriteArrayLocal1;
                    BoundedRandomAccessFile.rgbSpriteArrayArrayState0007[1] = cachedRgbSpriteArrayLocal1;
                    HashNode.rgbSpriteArrayArrayState0004[1] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(integerArgument1 + 112, EmailFormatValidator.resourceArchiveState0008, "", "animals_bottomspecial"), false);
                    FramedButtonPainter.indexedSpriteArrayArrayState0002[1] = ResizableModalDialog.loadIndexedSpriteFramesByName("animals_bottommask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    LobbyRoomRow.rgbSpriteArrayArrayState0013[2] = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "breakfast_buckettop");
                    ByteArrayPoolSupport.rgbSpriteArrayArrayState0012[2] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "breakfast_lefttex"), true);
                    LobbyAssetsAndLogoEffects.rgbSpriteArrayArrayState0002[2] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "breakfast_leftsidetex"), true);
                    NineSliceSprite.indexedSpriteArrayArrayState0001[2] = ResizableModalDialog.loadIndexedSpriteFramesByName("breakfast_leftmask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    AccountDialogAndChatSupport.rgbSpriteArrayArrayState0009[2] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "breakfast_righttex"), true);
                    SecondaryNodeDequeIterator.rgbSpriteArrayArrayState0005[2] = NodeHashTable.doubleSpriteFramesWithInterpolation(QuickChatParameterKind.bitwiseXor(integerArgument1, 25972), true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "breakfast_rightsidetex"), true);
                    ProxySocketFactory.indexedSpriteArrayArrayState0003[2] = ResizableModalDialog.loadIndexedSpriteFramesByName("breakfast_rightmask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    ArchiveIndex.rgbSpriteArrayArrayState0001[2] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "breakfast_bottomtex"), true);
                    FramedButtonPainter.indexedSpriteArrayArrayState0002[2] = ResizableModalDialog.loadIndexedSpriteFramesByName("breakfast_bottommask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    LobbyRoomRow.rgbSpriteArrayArrayState0013[3] = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "bugs_buckettop");
                    cachedRgbSpriteArrayLocal2 = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, false, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "bugs_sidespr"), true);
                    AccountDialogAndChatSupport.rgbSpriteArrayArrayState0010[3] = cachedRgbSpriteArrayLocal2;
                    BoundedRandomAccessFile.rgbSpriteArrayArrayState0007[3] = cachedRgbSpriteArrayLocal2;
                    HashNode.rgbSpriteArrayArrayState0004[3] = NodeHashTable.doubleSpriteFramesWithInterpolation(QuickChatParameterKind.bitwiseXor(integerArgument1, 25972), true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(integerArgument1 + 112, EmailFormatValidator.resourceArchiveState0008, "", "bugs_bottomspecial"), false);
                    FramedButtonPainter.indexedSpriteArrayArrayState0002[3] = ResizableModalDialog.loadIndexedSpriteFramesByName("bugs_bottommask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    LobbyRoomRow.rgbSpriteArrayArrayState0013[4] = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(QuickChatParameterKind.bitwiseXor(integerArgument1, 112), EmailFormatValidator.resourceArchiveState0008, "", "flowers_buckettop");
                    ByteArrayPoolSupport.rgbSpriteArrayArrayState0012[4] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "flowers_lefttex"), true);
                    LobbyAssetsAndLogoEffects.rgbSpriteArrayArrayState0002[4] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(QuickChatParameterKind.bitwiseXor(integerArgument1, 112), EmailFormatValidator.resourceArchiveState0008, "", "flowers_leftsidetex"), true);
                    NineSliceSprite.indexedSpriteArrayArrayState0001[4] = ResizableModalDialog.loadIndexedSpriteFramesByName("flowers_leftmask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    AccountDialogAndChatSupport.rgbSpriteArrayArrayState0009[4] = NodeHashTable.doubleSpriteFramesWithInterpolation(QuickChatParameterKind.bitwiseXor(integerArgument1, 25972), true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "flowers_righttex"), true);
                    SecondaryNodeDequeIterator.rgbSpriteArrayArrayState0005[4] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "flowers_rightsidetex"), true);
                    ProxySocketFactory.indexedSpriteArrayArrayState0003[4] = ResizableModalDialog.loadIndexedSpriteFramesByName("flowers_rightmask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    ArchiveIndex.rgbSpriteArrayArrayState0001[4] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "flowers_bottomtex"), true);
                    FramedButtonPainter.indexedSpriteArrayArrayState0002[4] = ResizableModalDialog.loadIndexedSpriteFramesByName("flowers_bottommask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    LobbyRoomRow.rgbSpriteArrayArrayState0013[5] = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "undersea_buckettop");
                    cachedRgbSpriteArrayLocal3 = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, false, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "undersea_sidespr"), true);
                    AccountDialogAndChatSupport.rgbSpriteArrayArrayState0010[5] = cachedRgbSpriteArrayLocal3;
                    BoundedRandomAccessFile.rgbSpriteArrayArrayState0007[5] = cachedRgbSpriteArrayLocal3;
                    HashNode.rgbSpriteArrayArrayState0004[5] = NodeHashTable.doubleSpriteFramesWithInterpolation(QuickChatParameterKind.bitwiseXor(integerArgument1, 25972), true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "undersea_bottomspecial"), false);
                    FramedButtonPainter.indexedSpriteArrayArrayState0002[5] = ResizableModalDialog.loadIndexedSpriteFramesByName("undersea_bottommask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    LobbyRoomRow.rgbSpriteArrayArrayState0013[6] = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "city_buckettop");
                    ByteArrayPoolSupport.rgbSpriteArrayArrayState0012[6] = NodeHashTable.doubleSpriteFramesWithInterpolation(integerArgument1 + 25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(integerArgument1 + 112, EmailFormatValidator.resourceArchiveState0008, "", "city_lefttex"), true);
                    LobbyAssetsAndLogoEffects.rgbSpriteArrayArrayState0002[6] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "city_leftsidetex"), true);
                    NineSliceSprite.indexedSpriteArrayArrayState0001[6] = ResizableModalDialog.loadIndexedSpriteFramesByName("city_leftmask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    AccountDialogAndChatSupport.rgbSpriteArrayArrayState0009[6] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "city_righttex"), true);
                    SecondaryNodeDequeIterator.rgbSpriteArrayArrayState0005[6] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(QuickChatParameterKind.bitwiseXor(integerArgument1, 112), EmailFormatValidator.resourceArchiveState0008, "", "city_rightsidetex"), true);
                    ProxySocketFactory.indexedSpriteArrayArrayState0003[6] = ResizableModalDialog.loadIndexedSpriteFramesByName("city_rightmask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    ArchiveIndex.rgbSpriteArrayArrayState0001[6] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "city_bottomtex"), true);
                    FramedButtonPainter.indexedSpriteArrayArrayState0002[6] = ResizableModalDialog.loadIndexedSpriteFramesByName("city_bottommask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    LobbyRoomRow.rgbSpriteArrayArrayState0013[7] = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "eightbit_buckettop");
                    ByteArrayPoolSupport.rgbSpriteArrayArrayState0012[7] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "eightbit_lefttex"), true);
                    LobbyAssetsAndLogoEffects.rgbSpriteArrayArrayState0002[7] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(integerArgument1 + 112, EmailFormatValidator.resourceArchiveState0008, "", "eightbit_leftsidetex"), true);
                    NineSliceSprite.indexedSpriteArrayArrayState0001[7] = ResizableModalDialog.loadIndexedSpriteFramesByName("eightbit_leftmask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    AccountDialogAndChatSupport.rgbSpriteArrayArrayState0009[7] = NodeHashTable.doubleSpriteFramesWithInterpolation(25972, true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "eightbit_righttex"), true);
                    SecondaryNodeDequeIterator.rgbSpriteArrayArrayState0005[7] = NodeHashTable.doubleSpriteFramesWithInterpolation(QuickChatParameterKind.bitwiseXor(integerArgument1, 25972), true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(QuickChatParameterKind.bitwiseXor(integerArgument1, 112), EmailFormatValidator.resourceArchiveState0008, "", "eightbit_rightsidetex"), true);
                    ProxySocketFactory.indexedSpriteArrayArrayState0003[7] = ResizableModalDialog.loadIndexedSpriteFramesByName("eightbit_rightmask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    ArchiveIndex.rgbSpriteArrayArrayState0001[7] = NodeHashTable.doubleSpriteFramesWithInterpolation(QuickChatParameterKind.bitwiseXor(integerArgument1, 25972), true, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "eightbit_bottomtex"), true);
                    FramedButtonPainter.indexedSpriteArrayArrayState0002[7] = ResizableModalDialog.loadIndexedSpriteFramesByName("eightbit_bottommask", EmailFormatValidator.resourceArchiveState0008, false, "");
                    break;
                  }
                  ConfirmedEmailAvailabilityValidator.rgbSpriteArrayState0029[integerLocal41] = new RgbSprite(32, 32);
                  ConfirmedEmailAvailabilityValidator.rgbSpriteArrayState0029[integerLocal41].bindAsRenderTarget();
                  CipherPacketBuffer.rgbSpriteArrayState0030[integerLocal41].drawDownscaledAreaAveraged(0, 0, 32, 32);
                  integerLocal41++;
                } while (integerLocal10 == 0);
                integerLocal41 = 0;
                scanLoop4: while (true) {
                  if (integerLocal41 < 8) {
                    LinkWidgetPainter.normalizeSpriteCanvases(ByteArrayPoolSupport.rgbSpriteArrayArrayState0012[integerLocal41], 19264);
                    LinkWidgetPainter.normalizeSpriteCanvases(AccountDialogAndChatSupport.rgbSpriteArrayArrayState0009[integerLocal41], integerArgument1 + 19264);
                    LinkWidgetPainter.normalizeSpriteCanvases(ArchiveIndex.rgbSpriteArrayArrayState0001[integerLocal41], 19264);
                    IterableNodeCollection.normalizeIndexedSpriteCanvases(NineSliceSprite.indexedSpriteArrayArrayState0001[integerLocal41], (byte) 115);
                    IterableNodeCollection.normalizeIndexedSpriteCanvases(ProxySocketFactory.indexedSpriteArrayArrayState0003[integerLocal41], (byte) -118);
                    IterableNodeCollection.normalizeIndexedSpriteCanvases(FramedButtonPainter.indexedSpriteArrayArrayState0002[integerLocal41], (byte) 114);
                    stackIntegerLocal22 = 0;
                    if (integerLocal10 != 0) {
                      break scanLoop4;
                    }
                    integerLocal43 = stackIntegerLocal22;
                    while (integerLocal43 < LobbyRoomRow.rgbSpriteArrayArrayState0013[integerLocal41].length) {
                      LobbyRoomRow.rgbSpriteArrayArrayState0013[integerLocal41][integerLocal43].normalizeCanvas();
                      integerLocal43++;
                    }
                    integerLocal41++;
                    continue scanLoop4;
                  }
                  CipherPacketBuffer.rgbSpriteState0061 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "machine_buttons1", "", 8192);
                  LobbyActionsAndArtworkSupport.rgbSpriteState0007 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "machine_front", "", integerArgument1 ^ 8192);
                  AccountValidationResult.rgbSpriteState0010 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "machine_glass", "", 8192);
                  BoardArtworkAndLabels.rgbSpriteState0014 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "machine_glasslit", "", integerArgument1 ^ 8192);
                  ContentTransitionDialog.rgbSpriteState0009 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "machine_lights1", "", 8192);
                  FullscreenNoticeType.rgbSpriteState0033 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "machine_mouth", "", 8192);
                  AccountNameState.rgbSpriteState0002 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "machine_next", "", integerArgument1 + 8192);
                  EmailValidationError.rgbSpriteState0023 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "machine_nextlit", "", 8192);
                  LobbyAssetsAndLogoEffects.rgbSpriteState0006 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "machine_pipe", "", 8192);
                  SessionAndPrivateChatState.rgbSpriteState0059 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "machine_portal", "", integerArgument1 + 8192);
                  StatefulWidgetPainter.integerArrayState0015 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "blobmatch_scorecols", "", 8192).integerArrayState0024;
                  DefaultTextWidgetRenderer.integerArrayState0002 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "eliminatetile_scorecols", "", integerArgument1 ^ 8192).integerArrayState0024;
                  LoginCredentials.integerArrayState0115 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "simultaneous_scorecols", "", 8192).integerArrayState0024;
                  TextLineMetrics.integerArrayState0167 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "chain_scorecols", "", 8192).integerArrayState0024;
                  AsyncUrlDownload.integerArrayState0176 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "bomb_scorecols", "", integerArgument1 ^ 8192).integerArrayState0024;
                  Bzip2State.integerArrayState0252 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "bombardmessagecols", "", 8192).integerArrayState0024;
                  StandardContentDialog.rgbSpriteArrayState0021 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "instructions_keys");
                  ComponentDecorator.rgbSpriteState0034 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "instructions_arrow", "", 8192);
                  AppletPageNavigation.rgbSpriteState0005 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "instructions_inmultiplayer", "", 8192);
                  AccountAndLobbyLabels.rgbSpriteState0032 = DropTargetWidgetContainer.loadNamedRgbSprite(EmailFormatValidator.resourceArchiveState0008, "instructions_insingleplayer", "", integerArgument1 + 8192);
                  stackIntegerLocal22 = 5;
                  break;
                }
                rgbSpriteArrayArrayLocal42 = new RgbSprite[stackIntegerLocal22][];
                rgbSpriteArrayArrayLocal45 = new RgbSprite[5][];
                cachedRgbSpriteArrayLocal4 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "bucketsize_icons");
                rgbSpriteArrayArrayLocal45[0] = cachedRgbSpriteArrayLocal4;
                rgbSpriteArrayArrayLocal42[0] = cachedRgbSpriteArrayLocal4;
                cachedRgbSpriteArrayLocal5 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "speed_icons");
                rgbSpriteArrayArrayLocal45[1] = cachedRgbSpriteArrayLocal5;
                rgbSpriteArrayArrayLocal42[1] = cachedRgbSpriteArrayLocal5;
                cachedRgbSpriteArrayLocal6 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(integerArgument1 + 112, EmailFormatValidator.resourceArchiveState0008, "", "shapefeedback_icons");
                rgbSpriteArrayArrayLocal45[4] = cachedRgbSpriteArrayLocal6;
                rgbSpriteArrayArrayLocal42[4] = cachedRgbSpriteArrayLocal6;
                GzipDecompressor.rgbSpriteArrayState0018 = cachedRgbSpriteArrayLocal6;
                cachedRgbSpriteArrayLocal7 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "colours_icons");
                rgbSpriteArrayArrayLocal45[2] = cachedRgbSpriteArrayLocal7;
                rgbSpriteArrayArrayLocal42[2] = cachedRgbSpriteArrayLocal7;
                cachedRgbSpriteArrayLocal8 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, EmailFormatValidator.resourceArchiveState0008, "", "specialitems_icons");
                rgbSpriteArrayArrayLocal45[3] = cachedRgbSpriteArrayLocal8;
                rgbSpriteArrayArrayLocal42[3] = cachedRgbSpriteArrayLocal8;
                ClientThemeSetup.configureLobbyInterfaceResources(Bzip2State.byteArrayState0040, ClientNoticeLayout.integerArrayState0166, NodeHashTable.stringArrayState0045, PlayerContextMenu.byteArrayState0020, 8, IconLabelWidget.stringArrayArrayState0007, RootInterfaceState.resourceArchiveState0002, 5, 25150, GameSession.resourceArchiveState0019, rgbSpriteArrayArrayLocal42, rgbSpriteArrayArrayLocal45, true, BirthDateInput.resourceArchiveState0024, MatchOptionsAndSpecialTileArt.stringArrayArrayState0008);
                ChatHistorySupport.initializeChatHistory(-3504, 200);
                BirthDateValidator.setMembershipResourceArchives(RootInterfaceState.resourceArchiveState0002, GameSession.resourceArchiveState0019, -96);
                ReturnedShape.initializeMembershipOffer(QuickChatCategory.stringArrayState0001, 0, 180, -94, 16694016, (java.applet.Applet) (this));
                GameSession.resourceArchiveState0019 = null;
                StandardContentDialog.resourceArchiveState0015 = null;
                NodeDeque.resetClientFrameTiming(true);
                return false;
              }
            }
          }
        } catch (java.lang.RuntimeException caughtParameterLocal60) {
          caughtExceptionLocal23 = caughtParameterLocal60;
          runtimeExceptionLocal9 = caughtExceptionLocal23;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal9), "client.T(" + integerArgument1 + ')');
        }
    }

    final static boolean isPasswordLengthInvalid(int integerArgument1, String stringArgument2) {
        RuntimeException runtimeExceptionLocal1 = null;
        RuntimeException stackRuntimeExceptionLocal2 = null;
        StringBuilder stackStringBuilderLocal3 = null;
        String stackStringLocal4 = null;
        RuntimeException caughtExceptionLocal5 = null;
        try {
          if (integerArgument1 <= 79) {
            DekoBlokoClient.getEmailValidationError((String) null, -100);
          }
          if (null != stringArgument2 &&
            stringArgument2.length() >= LobbyGameAndFriendState.integerState0501 &&
            stringArgument2.length() <= NanoFrameTimer.integerState0153) {
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException caughtParameterLocal6) {
          caughtExceptionLocal5 = caughtParameterLocal6;
          runtimeExceptionLocal1 = caughtExceptionLocal5;
          stackRuntimeExceptionLocal2 = runtimeExceptionLocal1;
          stackStringBuilderLocal3 = new StringBuilder().append("client.P(").append(integerArgument1).append(',');
          if (stringArgument2 == null) {
            stackStringLocal4 = "null";
          } else {
            stackStringLocal4 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal2), ((StringBuilder) (Object) stackStringBuilderLocal3).append(stackStringLocal4).append(')').toString());
        }
    }

    public final void init() {
        try {
          this.startWithDefaultSize(-2990, 32, "dekobloko");
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "client.init()");
        }
    }

    static {
        byteArrayState0004 = new byte[65536];
        ArrayBlockSupport.fillByteArrayRange(byteArrayState0004, 0, 65536, (byte) -128);
        stringState0095 = "Theme <%0> strategy";
        stringState0096 = "Show all private chat";
        rgbSpriteArrayState0007 = new RgbSprite[3];
        stringState0097 = "Use this alternative as your account name";
    }
}
