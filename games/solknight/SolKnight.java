/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

public final class SolKnight extends NetworkGameClient {
    static LoginRetryAndKeyboardState field_D;
    private static Archive field_I;
    static volatile int field_G;
    static int[] field_K;
    static int[] field_E;
    public static boolean field_L;

    final void disposeClient(int param0) {
        int discarded$0 = 0;
        try {
          StandardContentDialog.disposeAudioChannels(0);
          if (null != FullscreenCanvasState.field_k) {
            ProxySocketConnector.restoreCanvasAfterResize(param0 ^ -14996);
          }
          if (param0 != -1) {
            discarded$0 = this.advanceGameAssetLoading(-29, true);
          }
          ValidationStatusWidget.shutdownGameClientServices(false);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "SolKnight.M(" + param0 + ')');
        }
    }

    private final void initializeGameArchives(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != DialogLayoutAndTextState.field_b) {
            LocalizedGameTextLoader.loadLocalizedGameText(DialogLayoutAndTextState.field_b, 0);
            DialogLayoutAndTextState.field_b = null;
            AccountErrorAndProjectionResources.resetFrameTimingHistory(param0 + 8191);
          }
          GameAssetsAndFrameTimerState.field_c = IsaacRandom.createStartupResourceArchive(param0, 89);
          AccountServiceResult.field_g = IsaacRandom.createStartupResourceArchive(2, 74);
          ProxySocketConnector.field_h = IsaacRandom.createStartupResourceArchive(3, 125);
          NetworkArchiveRequest.field_u = IsaacRandom.createStartupResourceArchive(4, 109);
          ValidatedTextField.field_cb = IsaacRandom.createStartupResourceArchive(5, 90);
          field_I = IsaacRandom.createStartupResourceArchive(7, 124);
          FullscreenStatusDialog.setBenefitsArchives(SaveResultsPromptAndUiResources.field_b, -111, AchievementArchiveAndSessionState.field_d);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var2), "SolKnight.Q(" + param0 + ')');
        }
    }

    final void updateClient(int param0) {
        int discarded$0 = 0;
        int stackIn_7_1 = 0;
        boolean stackIn_8_2 = false;
        boolean stackIn_55_0 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        PendingAchievementSubmission var5 = null;
        int var2_intLifetime1;
        int var3Lifetime1;
        var4 = field_L ? 1 : 0;
        try {
          MainMenuSpriteAndAccountReset.serviceAudioAndPruneSoundStreams(200);
          if (FullscreenCanvasState.field_k != null &&
            FullscreenCanvasState.field_k.field_a) {
            ProxySocketConnector.restoreCanvasAfterResize(14995);
            EditableTextField.showActiveAccountOverlay((byte) 80);
          }
          stackIn_7_1 = -3;
          stackIn_8_2 = (null != FullscreenCanvasState.field_k);
          this.serviceFramework(stackIn_7_1, stackIn_8_2);
          if (RasterBuffer.field_c) {
            this.initializeGameArchives(1);
            RasterBuffer.field_c = false;
          }
          if (PendingAchievementSubmission.shouldContinueStartup((byte) -81)) {
            this.updateLoginFlow(true);
            if (PendingAchievementSubmission.shouldContinueStartup((byte) -81)) {
              if (LoginPanel.isLoadingViewReady(119)) {
                discarded$0 = this.advanceGameAssetLoading(0, false);
              }
              return;
            }
            if (!UsernameLoginCredentials.isGuestSessionMode(507)) {
              ConfirmedEmailAvailabilityValidator.field_q = ClientProtocolPhaseAndLevelState.queueAchievementStatusRequest(4, (byte) 106);
            }
          }
          if (AsyncUrlDownload.field_b) {
            if (null != ConfirmedEmailAvailabilityValidator.field_q) {
              if (ConfirmedEmailAvailabilityValidator.field_q.field_k) {
                SecondaryNodeDequeIterator.field_d = SecondaryNodeDequeIterator.field_d & ~ConfirmedEmailAvailabilityValidator.field_q.field_m;
                AccountAndGameInputState.field_f = AccountAndGameInputState.field_f | ConfirmedEmailAvailabilityValidator.field_q.field_m;
                ConfirmedEmailAvailabilityValidator.field_q = null;
                FullscreenFocusCanvas.closeAccountFlow((byte) 81);
                PlayfieldAndMenuResources.initializeMenuScreens((byte) 92);
                if (7 == MenuSelectionAndLevelParameters.currentScreenIndex &&
                  SecondaryNodeDequeIterator.field_d == 0) {
                  MenuSelectionAndLevelParameters.currentScreenIndex = 2;
                  PacketBuffer.switchMenuScreen(false, 2, -127);
                }
              }
            } else {
              if (!RandomAccessCacheFile.isAccountFlowActive((byte) -104)) {
                if (IntrusiveNode.updateProgressViewActivity((byte) 89)) {
                  stackIn_55_0 = (FullscreenCanvasState.field_k != null);
                  var2_int = ByteStorage.pollAccountMenuActions(stackIn_55_0, (byte) 20, (NetworkGameClient) (this));
                  if (var2_int != 2364824) {
                    if (1 == var2_int ||
                      2 == var2_int) {
                      if (FullscreenCanvasState.field_k != null) {
                        ProxySocketConnector.restoreCanvasAfterResize(14995);
                      }
                      if (2 == var2_int) {
                        LevelResultsAndNameSuggestionResources.openQuitPage(-1, ContactListEntry.getActiveApplet(-35));
                      }
                    }
                  } else {
                    GuestPlayConfirmationForm.notifyGuestConfirmationHandled(-109);
                  }
                } else {
                  this.advancePlayfieldState((byte) -108);
                }
              } else {
                if (ClientClockAndMusicLoadingText.field_d != 0) {
                  this.advancePlayfieldState((byte) -108);
                } else {
                  var2_int = BufferedSocket.pollOverlaySelection(119);
                  if (var2_int == 2) {
                    ProxySocketConnector.restoreCanvasAfterResize(14995);
                  } else {
                    if (var2_int == 3) {
                      KeyQueueAndTickInterval.initializeMenuThemeAndFullscreen(false, 320, AchievementQueueAndMenuFrameResources.field_b, 2, SocketConnector.field_g.field_s + SocketConnector.field_g.field_F, SocketConnector.field_g, 8, BufferedSocket.field_b.field_s + BufferedSocket.field_b.field_F, BufferedSocket.field_b.field_F, AchievementQueueAndMenuFrameResources.field_b, 8, 240, BufferedSocket.field_b, SocketConnector.field_g.field_F, true);
                    } else {
                      if (var2_int == 4) {
                        LoginPanel.startMenuTransition((byte) -14, -2, 0);
                      }
                    }
                  }
                }
                if (!RandomAccessCacheFile.isAccountFlowActive((byte) -106)) {
                  MenuScreensAndTextLoading.screens[MenuSelectionAndLevelParameters.currentScreenIndex].initializeMenuLayout(true, 3367);
                }
              }
            }
          } else {
            KeyQueueAndTickInterval.pumpAccountDialogInput((byte) 61, AgeValidator.field_n);
            var2_int = this.advanceGameAssetLoading(0, true);
            if (InputFieldPainterAndLoginFactory.field_c != var2_int) {
              AccountErrorAndProjectionResources.resetFrameTimingHistory(8192);
            }
            if (var2_int == FullscreenNoticeType.field_d) {
              AsyncUrlDownload.field_b = true;
            }
          }
          if (AsyncUrlDownload.field_b &&
            !NameSuggestionsPanel.field_I.isMidiReady(144)) {
            ValidationStatusWidget.selectMusicTrack((byte) -96, 0, true);
          }
          if (!UsernameLoginCredentials.isGuestSessionMode(507)) {
            while (true) {
              var5 = (PendingAchievementSubmission) (AchievementQueueAndMenuFrameResources.field_a.removeLast(0));
              if (var5 == null) {
                break;
              }
              TextLabelFramePainter.sendQueuedAchievementSubmission(4, var5, -7471);
            }
          }
          while (MouseWheelInput.pollIncomingGamePacket(AccountRequestState.field_b, 122)) {
            this.dispatchCommonPacket(true);
          }
          AccountFeedbackAndFrameHistory.flushOutgoingPackets(0, 0);
          var2_intLifetime1 = 0;
          if (PendingScoreSubmission.shouldPollDisconnectedDialog(34)) {
            var3 = this.reconnectAndResendRequests(0);
            if (var3 == 2) {
              var2_intLifetime1 = 1;
            }
          }
          if (var2_intLifetime1 != 0) {
            LoginCredentials.requestReconnectProgressView(BufferedSocket.field_b.field_F, (byte) -93, BufferedSocket.field_b, SocketConnector.field_g.field_F + SocketConnector.field_g.field_s, 8, AchievementQueueAndMenuFrameResources.field_b, 320, 8, BufferedSocket.field_b.field_F + BufferedSocket.field_b.field_s, SocketConnector.field_g, AchievementQueueAndMenuFrameResources.field_b, SocketConnector.field_g.field_F, 2, 240);
          }
          var3Lifetime1 = 55 % ((51 - param0) / 39);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var2), "SolKnight.K(" + param0 + ')');
        }
    }

    final void clearClientResources(byte param0) {
        try {
          SolKnight.clearGameStaticResources(2325);
          MenuAndCacheResources.clearStaticReferences(25850);
          FullscreenAndPlanetResources.clearStaticReferences(3327);
          GameKeyHandler.clearKeyHandlerSupportReferences(1);
          AchievementArchiveAndSessionState.clearStaticReferences(-5045);
          RegistrationAndArchiveErrorText.clearRegistrationAndArchiveText((byte) 113);
          NameValidationAndGameOverResources.clearStaticReferences((byte) -40);
          NetworkGameClient.clearStaticReferences((byte) -99);
          ClientException.resetStaticState((byte) 125);
          GameApplet.clearAppletSupportReferences((byte) -41);
          AsyncUrlDownload.clearDownloadSupportReference(-13357);
          MouseWheelInput.clearInputAndConnectionReferences(18609);
          SoftwareRasterizer.clearStaticReferences();
          Archive.clearStaticReferences(-127);
          BitmapFont.clearStaticReferences();
          DialogTextMetricsAndLoginReply.clearStaticReferences((byte) 84);
          MenuTextAndArchiveResponseState.clearStaticReferences(true);
          PacketBuffer.clearBufferStatics(-11);
          ClientClockAndMusicLoadingText.resetStaticState((byte) 64);
          AccountTimeoutAndPooledRecords.clearStaticReferences(-26497);
          AccountAndGameInputState.clearDeclaredStaticReferences(true);
          AccountErrorAndProjectionResources.clearStaticReferences(92);
          DialogNoticeAndContinueResources.clearStaticReferences(true);
          ReconnectAndVictoryState.resetStaticState(true);
          LoginOptionsAndTextSupport.resetStaticState(-11709);
          AccountReplyAndRasterState.clearStaticReferences(0);
          RegistrationAndAchievementState.clearRegistrationResources(-23354);
          RegistrationTextAndFrameState.clearStaticReferences(99);
          DialogLayoutAndTextState.clearStaticReferences(false);
          FrameTimer.clearDeclaredStaticReferences(0);
          RasterBuffer.clearStaticReferences(0);
          ViewportSizingController.clearStaticReferences((byte) 95);
          SoundCache.clearStaticReferences((byte) 56);
          MenuScreen.clearStaticReferences((byte) 101);
          SavedAccountTextState.clearStaticReferences(117);
          IntrusiveDeque.resetStaticState((byte) -128);
          ArchiveNetworkClient.clearStaticReferences((byte) 0);
          DiskCacheWorker.clearStaticReferences(3);
          ArchiveSourceManager.clearStaticReferences(30731);
          BufferedCacheFile.clearStaticReferences(true);
          BufferedSocket.clearStaticReferences((byte) 84);
          PcmPlayerService.clearStaticReferences();
          MidiPcmStream.clearDeclaredStaticReferences(103);
          CrossfadingMidiPcmStream.clearStaticReferences(false);
          IntrusiveNode.clearStaticReferences(12516);
          IntrusiveNodeHashTable.clearStaticReferences(4);
          MusicPatchNode.clearDeclaredStaticReferences(8192);
          MidiFileReader.clearStaticReferences();
          MusicPatchPcmStream.clearDeclaredStaticReferences(-94);
          RegistrationAndSoundStatusText.clearDeclaredStaticReferences(127);
          AccountServiceAndBytePoolSupport.clearStaticReferences((byte) 123);
          ComboAndScoreRowState.clearStaticReferences(true);
          AchievementQueueAndMenuFrameResources.clearStaticReferences((byte) 53);
          PlayfieldHudAndArchiveSupport.clearPlayfieldSupportReferences(-121);
          MenuScreensAndTextLoading.clearStaticReferences((byte) 57);
          AppletSessionAndPoolState.clearStaticReferences(-1);
          MainMenuSpriteAndAccountReset.clearSharedMenuSprite((byte) -43);
          ArchiveIndex.clearStaticReferences(0);
          GzipDecompressor.clearStaticReferences(false);
          ArchiveSource.resetStaticState(8355711);
          FrameHistoryAndPlayfieldResources.resetStaticState((byte) 127);
          LevelResultsAndNameSuggestionResources.clearLevelResultsResources(false);
          ConnectionLostAndAchievementResources.clearStaticReferences(1731);
          ModalDialogHost.clearStaticReferences((byte) 30);
          AccountCreationResultPanel.discardDeclaredStaticReferences(6);
          ProgressDialog.discardDeclaredStaticReferences(121);
          StandardContentDialog.discardDeclaredStaticReferences(-1);
          ProgressMessageDialog.clearDeclaredStaticReferences((byte) -107);
          AccountRegistrationPanel.clearStaticReferences(false);
          GuestPlayConfirmationForm.clearGuestDialogReferences((byte) -102);
          LoginPanel.clearStaticReferences((byte) 97);
          DisplayNameSelectionPanel.clearNameSelectionSupportReferences(60);
          LoginIdentifier.clearLoginIdentifierSupportReference(-694484242);
          WidgetThemeDefinition.clearStaticReferences((byte) -63);
          VorbisSample.clearStaticReferences();
          VorbisFloor.clearStaticReferences();
          SynthesizerVoice.clearStaticReferences();
          AccountControlsAndOrbCoinResources.clearStaticReferences(2);
          TextArchiveAndMouseSupport.clearStaticReferences(-114);
          OutgoingPacketAndAccountPromptState.clearStaticReferences((byte) 109);
          SpriteState.clearStaticReferences(false);
          DualLinkNode.clearSharedNodeText(-1);
          IndexedSpriteState.clearIndexedSpriteReferences(-20542);
          AudioSetupAndPasswordText.clearStaticReferences(37);
          ResultsAndAccountStatusState.clearStaticReferences(true);
          FiringInstructions.clearFiringInstructionText(-15180);
          LoginCipherSeedState.clearLoginCipherSeedReference(4);
          AppletFocusAndLocalizedStatus.clearStaticReferences(-2);
          LoginCredentialType.clearStaticReferences(-55);
          PendingAchievementNotice.resetStaticState((byte) 74);
          IsaacRandom.clearStaticReferences(-122);
          HighscoreMenuResources.clearStaticReferences(103);
          PcmOutputWorker.clearStaticReferences((byte) -90);
          SocketArchiveNetworkClient.clearArchiveAndMenuResources(false);
          PacketBitMaskTable.clearPacketBitMasks((byte) -113);
          NetworkArchiveRequest.resetStaticState(-74);
          SectorCacheStore.resetStaticState((byte) 102);
          DiskArchiveRequest.releaseDeclaredStaticReferences(80);
          CachedArchiveSource.clearStaticReferences((byte) 0);
          RandomAccessCacheFile.resetStaticState(119);
          StartupMessagesAndFaceOrdering.clearStartupSupportReference(-126);
          ArchiveRequest.clearDeclaredStaticReferences(-106);
          ArchiveDiskAndBenefitsResources.clearStaticReferences((byte) -104);
          FullscreenStatusDialog.discardDeclaredStaticReferences(-1);
          DefaultTextWidgetRenderer.clearStaticReferences(0);
          RasterProjectionTables.clearStaticReferences();
          SaveResultsPromptAndUiResources.clearStaticReferences(-78);
          BitCountAndViewportState.resetStaticState((byte) -87);
          StarSpritesAndAccountText.resetStaticState(-18662);
          FullscreenTimeoutAndFrameRate.clearFullscreenAndQuitText(false);
          ScoreRowAndAchievementSprites.clearStaticReferences((byte) 58);
          SharedWidgetThemeAndValidationText.clearWidgetValidationResources((byte) -102);
          AccountNameAlphabetAndSuggestions.clearStaticReferences(-24856);
          MenuSelectionAndLevelParameters.clearStaticReferences((byte) -95);
          SoundLoadingAndRankingState.clearStaticReferences(95);
          InheritableWidgetStyle.resetStaticState(0);
          SecondaryNodeHashTable.clearStaticReferences(-86);
          DelegatingCanvas.clearStaticReferences(-127);
          FullscreenAndAccountMenuResources.clearStaticReferences(65);
          IntHashTable.clearStaticReferences(false);
          int var2_int = -89 / ((-28 - param0) / 59);
          ByteStorage.clearStaticReferences((byte) 94);
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.clearStaticReferences((byte) -37);
          AccountResponseAndMenuMessages.clearDeclaredStaticReferences(7);
          ByteArrayPoolSupport.clearBytePoolReferences((byte) -108);
          AccountRequestPhaseState.clearStaticReferences(50);
          MenuPainterAndWeaponResources.clearStaticReferences(false);
          StatefulWidgetTheme.clearDeclaredStaticReferences(1);
          TextLabelFramePainter.clearStaticReferences(1);
          TextLayout.clearStaticReferences(-25616);
          UiWidget.clearWidgetSupportReferences(-24922);
          InteractiveWidget.clearDeclaredStaticReferences(85);
          SingleChildWidgetContainer.clearChildContainerSupportReferences(126);
          ResizableModalDialog.releaseDeclaredStaticReferences(73);
          ModalDialog.clearDeclaredStaticReferences(112);
          WidgetContainer.resetStaticState(false);
          WeaponAndMusicMenuLabels.clearStaticReferences(103);
          FrameTimingAndPopupResources.clearStaticReferences((byte) 11);
          QuickChatPhraseDefinition.clearDeclaredStaticReferences(71);
          DisplayNameAndConnectionText.clearDeclaredStaticReferences(8192);
          QuickChatPhraseLoader.clearStaticReferences(255);
          WeightedObjectCache.clearStaticReferences((byte) -97);
          PlayfieldAndMenuResources.clearPlayfieldMenuResources(-94);
          KeyQueueAndTickInterval.clearFrameAndMenuState((byte) 14);
          GameAssetsAndFrameTimerState.clearDeclaredStaticReferences((byte) 58);
          SocketConnector.clearSocketAndMenuSupportReferences(100);
          ProxyAuthenticationRequiredException.clearStaticReferences(-107);
          NanoFrameTimer.clearStaticReferences(-108);
          ImageProducerRasterBuffer.clearImageProducerResources(768);
          DisplayMode.clearStaticReferences(1);
          MidiNoteMask.clearDeclaredStaticReferences(-120);
          WhirlpoolHasher.clearStaticReferences(-18120);
          MusicPatch.clearMusicPatchSupportReferences((byte) 124);
          MusicPatchEnvelope.clearMusicEnvelopeSupportReferences(-6960);
          LabeledWidgetContainer.clearLabeledWidgetResources((byte) -61);
          ValidatedTextField.clearStaticReferences((byte) -80);
          EditableTextField.releaseDeclaredStaticReferences(106);
          ContentTransitionDialog.clearStaticReferences((byte) 87);
          StripedProgressWidget.clearStaticReferences((byte) 113);
          NameSuggestionsPanel.clearStaticReferences((byte) -88);
          RichTextWidget.clearRichTextSupportReferences(2);
          ValidationStatusIcon.clearStaticReferences((byte) 110);
          ValidationStatusWidget.releaseDeclaredStaticReferences(-124);
          ActionLinkButton.releaseDeclaredStaticReferences(22722);
          TextFieldValidator.clearDeclaredStaticReferences(30514);
          NameSuggestionAndLockedAchievementResources.clearStaticReferences(19161);
          RegistrationAgreementPane.clearAgreementPaneStaticReferences(-28528);
          RadialSelectorWidget.clearRadialSelectorReference(-3);
          AccountLinkButton.clearStaticReferences((byte) 54);
          SoundFilter.clearStaticReferences();
          MenuAndAccountFlowState.clearAccountFlowResources(true);
          RichTextLayout.resetStaticState(-14275);
          DirectByteStorage.clearStaticReferences(0);
          GrowableIntArray.resetStaticState(1);
          DraggableWidgetContainer.clearStaticReferences(false);
          DropTargetWidgetContainer.clearDeclaredStaticReferences(114);
          FullscreenAndScoreMenuState.clearStaticReferences(255);
          IterableNodeHashTable.clearStaticReferences(7903);
          SecondaryNodeDeque.clearStaticReferences((byte) -61);
          WeightedCacheEntry.clearDeclaredStaticReferences(99);
          StrongCacheEntry.clearSharedCacheAndTextReferences(123);
          ProxySocketConnector.clearStaticReferences(-25904);
          ContactLookupAndLoadingProgress.clearStaticReferences(-15739);
          NodeHashTableIterator.clearStaticReferences(5);
          SecondaryNodeDequeIterator.clearDequeIteratorResources(0);
          LeaderboardTable.clearStaticReferences((byte) -114);
          PendingScoreSubmission.clearStaticReferences(false);
          LogoSpriteAndProjectionState.resetStaticState(true);
          FinalScoreAndPlayfieldState.resetStaticState(5010);
          AchievementSubmissionQueueSupport.clearDeclaredStaticReferences(0);
          ButtonFrameRenderer.clearDisplayNameChangeLabel(-1);
          MenuPainterAndFontLoadingState.resetStaticState(false);
          InsetInputFieldRenderer.clearDeclaredStaticReferences(22645);
          LoginFieldRenderer.clearLoginFieldRenderingResources(-24631);
          InputFieldPainterAndLoginFactory.clearStaticReferences(83);
          AlphaWidgetContainer.clearStaticReferences((byte) 45);
          FullscreenCanvasState.clearDeclaredStaticReferences(-77);
          MouseAndDialogRasterState.resetStaticState(0);
          AppletInputAndLoginRandomState.clearDeclaredStaticReferences(0);
          PendingAchievementSubmission.clearPendingAchievementReference(0);
          AccountRequestState.clearStaticReferences(11051);
          AccountServiceResult.clearAccountServiceMessage(true);
          AccountValidationResult.clearStaticReferences(true);
          ClientProtocolPhaseAndLevelState.clearStaticReferences((byte) 15);
          NameSuggestionAndMenuLayoutState.clearStaticReferences((byte) -116);
          DialogMessagePane.clearDialogMessageResources((byte) -127);
          LoginRetryAndKeyboardState.clearStaticReferences((byte) -115);
          UsernameLoginCredentials.clearStaticReferences(2113536);
          AlternateUsernameLoginCredentials.clearAlternateLoginReferences(20364);
          EmailLoginCredentials.clearStaticReferences(22174);
          FullscreenNoticeType.clearStaticReferences(0);
          LevelIntroAndArchiveRecord.clearDeclaredStaticReferences(-13);
          ClientRequestAndFrameState.clearClientRequestResources(-53);
          AsteroidSpritesAndRegistrationHints.clearStaticGameAndAccountResources(-26923);
          ComboAndFullscreenStatusState.clearStaticReferences(false);
          SpriteBackedWidgetStyle.clearStaticReferences((byte) 119);
          TextLineMetrics.clearStaticReferences(-3390);
          PasswordValidator.clearPasswordValidationResources(8191);
          EmailFormatValidator.clearStaticReferences((byte) 82);
          ConfirmedEmailAvailabilityValidator.clearStaticReferences(true);
          AgeValidator.clearAgeValidationSupportReferences((byte) -123);
          MatchingFieldValidator.releaseDeclaredStaticReferences(732);
          DialogPhaseAndAppletAudioState.clearStaticReferences(25817);
          TextHotspotBounds.clearStaticHotspotReferences(26333);
          AccountFeedbackAndFrameHistory.clearDeclaredStaticReferences(10351);
          DebouncedFieldValidator.clearStaticReferences(350);
          EmailValidationError.clearStaticReferences((byte) -121);
          this.field_x = null;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "SolKnight.G(" + param0 + ')');
        }
    }

    public final void init() {
        try {
          this.startWithDefaultSize("solknight", 11, 8);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "SolKnight.init()");
        }
    }

    private final int advanceGameAssetLoading(int param0, boolean param1) {
        int var5_int = 0;
        Sprite dupTemp$0 = null;
        int var14 = 0;
        int var16 = 0;
        int stackIn_8_0 = 0;
        int stackIn_13_0 = 0;
        int stackIn_19_0 = 0;
        int stackIn_24_0 = 0;
        int stackIn_29_0 = 0;
        int stackIn_34_0 = 0;
        int stackIn_39_0 = 0;
        int stackIn_44_0 = 0;
        int stackIn_46_0 = 0;
        int stackIn_49_0 = 0;
        int stackIn_56_0 = 0;
        int stackIn_59_0 = 0;
        int stackIn_64_0 = 0;
        int stackIn_76_0 = 0;
        int stackIn_86_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        Sprite[] var4 = null;
        Sprite var5 = null;
        int var6 = 0;
        Sprite var6_ref_o = null;
        Sprite var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        Sprite var11 = null;
        int var12 = 0;
        int var13 = 0;
        Sprite var15 = null;
        Sprite[] var18 = null;
        Sprite var19 = null;
        Sprite var20 = null;
        Sprite var21 = null;
        int var3_intLifetime1;
        int var3_intLifetime1Lifetime1;
        var16 = field_L ? 1 : 0;
        try {
          ClientProtocolPhaseAndLevelState.initializeMenuLabels((byte) -128);
          if (null != AccountServiceResult.field_g) {
            if (AchievementArchiveAndSessionState.field_d.ensureIndexLoaded((byte) -121) &&
              AchievementArchiveAndSessionState.field_d.tryLoadGroupByName(2, "basic")) {
              if (AccountServiceResult.field_g.ensureIndexLoaded((byte) -121) &&
                AccountServiceResult.field_g.tryLoadAllGroups(true)) {
                if (ProxySocketConnector.field_h.ensureIndexLoaded((byte) -121) &&
                  ProxySocketConnector.field_h.tryLoadAllGroups(true)) {
                  if (NetworkArchiveRequest.field_u.ensureIndexLoaded((byte) -121) &&
                    NetworkArchiveRequest.field_u.tryLoadAllGroups(true)) {
                    if (ValidatedTextField.field_cb.ensureIndexLoaded((byte) -121) &&
                      ValidatedTextField.field_cb.tryLoadAllGroups(true)) {
                      if (GameAssetsAndFrameTimerState.field_c.ensureIndexLoaded((byte) -121) &&
                        GameAssetsAndFrameTimerState.field_c.tryLoadAllGroups(true)) {
                        if (field_I.ensureIndexLoaded((byte) -121) &&
                          field_I.tryLoadAllGroups(true)) {
                          TextFieldValidator.setStartupProgressText((byte) 102, SocketConnector.field_e, 65.0f);
                          this.renderClientFrame(-11633);
                          if (!param1) {
                            stackIn_44_0 = InputFieldPainterAndLoginFactory.field_c;
                            return stackIn_44_0;
                          }
                          FullscreenFocusCanvas.closeAccountFlow((byte) 81);
                          PendingScoreSubmission.field_s = new SoundCache(AccountServiceResult.field_g, ProxySocketConnector.field_h);
                          SpriteBackedWidgetStyle.field_b[0] = VorbisSample.loadByName(ProxySocketConnector.field_h, "", "combo_power").decodeAllToPcm();
                          SpriteBackedWidgetStyle.field_b[1] = VorbisSample.loadByName(ProxySocketConnector.field_h, "", "mega_power").decodeAllToPcm();
                          SpriteBackedWidgetStyle.field_b[2] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "load_weapon").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[3] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "rocket_launcher").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[4] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "explosion").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[5] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "laser").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[6] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "asteroid_proximity").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[7] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "scatter_separates").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[8] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "homing_missile_launch").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[9] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "nuke_explode").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[10] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "nuke_load").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[11] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "railgun_fire_and_load").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[12] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "planet_explode").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[13] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "menu_mouseover").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[14] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "menu_select").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[15] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "scatter_launcher").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[16] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "laser_impact_burn").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[17] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "plasma_fire").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[18] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "plasma_charge").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[19] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "fusion_charge").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[20] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "fusion_fire").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[21] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "asteroid_tiny_rotate").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[22] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "asteroid_small_rotate").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[23] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "asteroid_medium_rotate").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[24] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "asteroid_large_rotate").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[25] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "asteroid_huge_rotate").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[26] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "explosion_huge").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[27] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "explosion_large").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[28] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "explosion_medium").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[29] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "explosion_small").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[30] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "explosion_tiny").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[31] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "railgun_impact").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[32] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "plasma_impact").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[33] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "plasma_impact_upgraded").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[34] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "nuke_explode_upgraded").toPcmSample();
                          SpriteBackedWidgetStyle.field_b[35] = SynthesizedSoundEffect.loadByName(AccountServiceResult.field_g, "", "sol_sword").toPcmSample();
                          AccountServiceResult.field_g = null;
                          ProxySocketConnector.field_h = null;
                          stackIn_46_0 = MusicPatch.field_o;
                          return stackIn_46_0;
                        }
                        TextFieldValidator.setStartupProgressText((byte) 102, NetworkGameClient.formatArchiveGroupProgress(field_I, ValidatedTextField.field_bb, MenuPainterAndFontLoadingState.field_d, "", false), 60.0f);
                        stackIn_39_0 = InputFieldPainterAndLoginFactory.field_c;
                        return stackIn_39_0;
                      }
                      TextFieldValidator.setStartupProgressText((byte) 102, NetworkGameClient.formatArchiveGroupProgress(GameAssetsAndFrameTimerState.field_c, AlternateUsernameLoginCredentials.field_i, IsaacRandom.field_e, "", false), 50.0f);
                      stackIn_34_0 = InputFieldPainterAndLoginFactory.field_c;
                      return stackIn_34_0;
                    }
                    TextFieldValidator.setStartupProgressText((byte) 102, NetworkGameClient.formatArchiveGroupProgress(ValidatedTextField.field_cb, DropTargetWidgetContainer.field_L, ClientClockAndMusicLoadingText.field_b, "", false), 40.0f);
                    stackIn_29_0 = InputFieldPainterAndLoginFactory.field_c;
                    return stackIn_29_0;
                  }
                  TextFieldValidator.setStartupProgressText((byte) 102, ContactLookupAndLoadingProgress.formatArchiveGroupLoadingProgress(0, -18884, ClientClockAndMusicLoadingText.field_b, NetworkArchiveRequest.field_u, DropTargetWidgetContainer.field_L), 30.0f);
                  stackIn_24_0 = InputFieldPainterAndLoginFactory.field_c;
                  return stackIn_24_0;
                }
                TextFieldValidator.setStartupProgressText((byte) 102, NetworkGameClient.formatArchiveGroupProgress(ProxySocketConnector.field_h, SoundLoadingAndRankingState.field_b, RegistrationAndSoundStatusText.field_a, "", false), 20.0f);
                stackIn_19_0 = InputFieldPainterAndLoginFactory.field_c;
                return stackIn_19_0;
              }
              TextFieldValidator.setStartupProgressText((byte) 102, NetworkGameClient.formatArchiveGroupProgress(AccountServiceResult.field_g, SoundLoadingAndRankingState.field_b, RegistrationAndSoundStatusText.field_a, "", false), 10.0f);
              stackIn_13_0 = InputFieldPainterAndLoginFactory.field_c;
              return stackIn_13_0;
            }
            TextFieldValidator.setStartupProgressText((byte) 102, NetworkGameClient.formatArchiveGroupProgress(AchievementArchiveAndSessionState.field_d, AlternateUsernameLoginCredentials.field_i, IsaacRandom.field_e, "basic", false), 3.0f);
            stackIn_8_0 = InputFieldPainterAndLoginFactory.field_c;
            return stackIn_8_0;
          }
          if (ValidatedTextField.field_cb != null) {
            TextFieldValidator.setStartupProgressText((byte) 102, AccountRegistrationPanel.field_E, 75.0f);
            this.renderClientFrame(param0 - 11633);
            StripedProgressWidget.field_M[0] = MusicTrack.load(ValidatedTextField.field_cb, "", "sol knight title");
            StripedProgressWidget.field_M[1] = MusicTrack.load(ValidatedTextField.field_cb, "", "sol_ingame_1");
            StripedProgressWidget.field_M[2] = MusicTrack.load(ValidatedTextField.field_cb, "", "sol_ingame_2");
            StripedProgressWidget.field_M[3] = MusicTrack.load(ValidatedTextField.field_cb, "", "sol_ingame_3");
            StripedProgressWidget.field_M[4] = MusicTrack.load(ValidatedTextField.field_cb, "", "sol knight gameover jingle");
            StripedProgressWidget.field_M[5] = MusicTrack.load(ValidatedTextField.field_cb, "", "sol knight victory jingle");
            ValidatedTextField.field_cb = null;
            stackIn_49_0 = MusicPatch.field_o;
            return stackIn_49_0;
          }
          if (null != NetworkArchiveRequest.field_u) {
            for (var3_int = 0; 6 > var3_int; var3_int++) {
              if (null != StripedProgressWidget.field_M[var3_int] &&
                !NameSuggestionsPanel.field_I.prepareTrackSamples(176400, StripedProgressWidget.field_M[var3_int], PendingScoreSubmission.field_s, NetworkArchiveRequest.field_u, -122)) {
                stackIn_56_0 = MusicPatch.field_o;
                return stackIn_56_0;
              }
            }
            NameSuggestionsPanel.field_I.releasePatchSampleIds(true);
            NetworkArchiveRequest.field_u = null;
            PendingScoreSubmission.field_s = null;
            stackIn_59_0 = MusicPatch.field_o;
            return stackIn_59_0;
          }
          if (AchievementArchiveAndSessionState.field_d != null) {
            TextFieldValidator.setStartupProgressText((byte) 102, RichTextWidget.field_N, 90.0f);
            this.renderClientFrame(-11633);
            ConnectionLostAndAchievementResources.field_b = Asteroid.loadRgbSpriteByName("unachieved", "basic", AchievementArchiveAndSessionState.field_d, (byte) -127);
            NameSuggestionAndLockedAchievementResources.field_a = Asteroid.loadRgbSpriteByName("locked", "basic", AchievementArchiveAndSessionState.field_d, (byte) -117);
            AccountControlsAndOrbCoinResources.field_c = Asteroid.loadRgbSpriteByName("orbcoin", "basic", AchievementArchiveAndSessionState.field_d, (byte) -115);
            AccountRequestState.alignSpriteCanvasToFourPixels(124, ConnectionLostAndAchievementResources.field_b);
            AccountRequestState.alignSpriteCanvasToFourPixels(115, NameSuggestionAndLockedAchievementResources.field_a);
            AccountRequestState.alignSpriteCanvasToFourPixels(123, AccountControlsAndOrbCoinResources.field_c);
            AchievementArchiveAndSessionState.field_d = null;
            SaveResultsPromptAndUiResources.field_b = null;
            stackIn_64_0 = MusicPatch.field_o;
            return stackIn_64_0;
          }
          if (GameAssetsAndFrameTimerState.field_c == null) {
            SecondaryNodeHashTable.initializeMainMenuChoices(-1);
            for (var3_intLifetime1 = param0; 10 > var3_intLifetime1; var3_intLifetime1++) {
              MenuScreensAndTextLoading.screens[var3_intLifetime1] = new MenuScreen(var3_intLifetime1);
            }
            MenuSelectionAndLevelParameters.currentScreenIndex = 0;
            FullscreenTimeoutAndFrameRate.setTargetFrameRate(24, 50);
            AccountRequestPhaseState.checkStartupPhaseArgument(50, -127);
            FullscreenStatusDialog.field_W = new int[500];
            for (var3_intLifetime1Lifetime1 = 0; FullscreenStatusDialog.field_W.length > var3_intLifetime1Lifetime1; var3_intLifetime1Lifetime1 += 2) {
              FullscreenStatusDialog.field_W[var3_intLifetime1Lifetime1] = -640 + DialogTextMetricsAndLoginReply.nextBoundedRandomInt(1280, EmailLoginCredentials.field_g, (byte) -108);
              FullscreenStatusDialog.field_W[1 + var3_intLifetime1Lifetime1] = DialogTextMetricsAndLoginReply.nextBoundedRandomInt(720, EmailLoginCredentials.field_g, (byte) 69);
            }
            ReconnectAndVictoryState.field_d = 255;
            FrameHistoryAndPlayfieldResources.field_e = true;
            stackIn_86_0 = FullscreenNoticeType.field_d;
            return stackIn_86_0;
          }
          BufferedSocket.field_b = ClientRequestAndFrameState.loadBitmapFontByName(GameAssetsAndFrameTimerState.field_c, 1, "b24", "", field_I);
          SocketConnector.field_g = ClientRequestAndFrameState.loadBitmapFontByName(GameAssetsAndFrameTimerState.field_c, 1, "b12", "", field_I);
          MenuPainterAndWeaponResources.field_e = SecondaryNodeDeque.loadSpriteStripByName(GameAssetsAndFrameTimerState.field_c, -18362, "guns", "");
          GrowableIntArray.field_d = Asteroid.loadRgbSpriteByName("husk", "", GameAssetsAndFrameTimerState.field_c, (byte) -125);
          StarSpritesAndAccountText.field_l = SecondaryNodeDeque.loadSpriteStripByName(GameAssetsAndFrameTimerState.field_c, -18362, "stars", "");
          AsteroidSpritesAndRegistrationHints.field_i = SecondaryNodeDeque.loadSpriteStripByName(GameAssetsAndFrameTimerState.field_c, param0 - 18362, "asteroids", "");
          AccountReplyAndRasterState.field_c = SecondaryNodeDeque.loadSpriteStripByName(GameAssetsAndFrameTimerState.field_c, -18362, "ammo", "");
          Bzip2State.field_n = Asteroid.loadRgbSpriteByName("sword", "", GameAssetsAndFrameTimerState.field_c, (byte) -124);
          Bzip2State.field_p = RegistrationAndArchiveErrorText.unpackShieldSprite(false, Asteroid.loadRgbSpriteByName("shield_packed", "", GameAssetsAndFrameTimerState.field_c, (byte) -127), 72);
          IntrusiveNodeHashTable.field_f = SecondaryNodeDeque.loadSpriteStripByName(GameAssetsAndFrameTimerState.field_c, -18362, "overlays", "");
          Asteroid.loadRgbSpriteByName("space", "", GameAssetsAndFrameTimerState.field_c, (byte) -128);
          IterableNodeHashTable.field_g = SecondaryNodeDeque.loadSpriteStripByName(GameAssetsAndFrameTimerState.field_c, -18362, "explosion", "");
          NameSuggestionsPanel.field_F = SecondaryNodeDeque.loadSpriteStripByName(GameAssetsAndFrameTimerState.field_c, -18362, "nukeexplosion", "");
          FullscreenAndPlanetResources.field_e = new Sprite[8];
          FullscreenAndPlanetResources.field_e[0] = Asteroid.loadRgbSpriteByName("pluto", "", GameAssetsAndFrameTimerState.field_c, (byte) -123);
          FullscreenAndPlanetResources.field_e[1] = Asteroid.loadRgbSpriteByName("neptune", "", GameAssetsAndFrameTimerState.field_c, (byte) -110);
          FullscreenAndPlanetResources.field_e[2] = Asteroid.loadRgbSpriteByName("uranus", "", GameAssetsAndFrameTimerState.field_c, (byte) -127);
          FullscreenAndPlanetResources.field_e[3] = Asteroid.loadRgbSpriteByName("saturn", "", GameAssetsAndFrameTimerState.field_c, (byte) -125);
          FullscreenAndPlanetResources.field_e[4] = Asteroid.loadRgbSpriteByName("jupiter", "", GameAssetsAndFrameTimerState.field_c, (byte) -117);
          FullscreenAndPlanetResources.field_e[5] = Asteroid.loadRgbSpriteByName("asteroid", "", GameAssetsAndFrameTimerState.field_c, (byte) -113);
          FullscreenAndPlanetResources.field_e[6] = Asteroid.loadRgbSpriteByName("mars", "", GameAssetsAndFrameTimerState.field_c, (byte) -111);
          FullscreenAndPlanetResources.field_e[7] = Asteroid.loadRgbSpriteByName("earth", "", GameAssetsAndFrameTimerState.field_c, (byte) -125);
          WeightedObjectCache.setMembershipOfferArtwork(param0 ^ -98, SaveResultsPromptAndUiResources.field_c, Asteroid.loadRgbSpriteByName("mbfg", "", GameAssetsAndFrameTimerState.field_c, (byte) -121));
          NameValidationAndGameOverResources.setMenuBackgroundScreenshots(SecondaryNodeDeque.loadSpriteStripByName(GameAssetsAndFrameTimerState.field_c, -18362, "mbsshots", ""), -40);
          FullscreenAndPlanetResources.loadMembershipOfferParameters(80, 0, StatefulWidgetTheme.field_s, true, 16776960, ContactListEntry.getActiveApplet(param0 + 113));
          var19 = new Sprite(152, 152);
          var20 = var19;
          var20.bindAsRenderTarget();
          FullscreenAndPlanetResources.field_e[4].drawScaledAveraged(0, 0, 152, 152);
          SaveResultsPromptAndUiResources.configureMenuArtworkAndSpacing(10, SocketConnector.field_g, 31, 132, 132, 16776960, -122, 10, var20, 0, 5500);
          DialogNoticeAndContinueResources.field_c = SecondaryNodeDeque.loadSpriteStripByName(GameAssetsAndFrameTimerState.field_c, param0 ^ -18362, "uberframe", "");
          this.prepareMenuFrameSprites(DialogNoticeAndContinueResources.field_c, (byte) 31);
          DialogNoticeAndContinueResources.field_c = null;
          AchievementQueueAndMenuFrameResources.field_b = SecondaryNodeDeque.loadSpriteStripByName(GameAssetsAndFrameTimerState.field_c, -18362, "buttonframe", "");
          IterableNodeHashTable.field_f = SecondaryNodeDeque.loadSpriteStripByName(GameAssetsAndFrameTimerState.field_c, -18362, "achievements", "");
          var18 = IterableNodeHashTable.field_f;
          var4 = var18;
          for (var5_int = 0; var18.length > var5_int; var5_int++) {
            var6_ref_o = var18[var5_int];
            AccountRequestState.alignSpriteCanvasToFourPixels(param0 + 120, var6_ref_o);
          }
          var21 = Bzip2State.field_p;
          var5 = Bzip2State.field_n;
          var6 = 316 * var21.field_q / var5.field_r;
          dupTemp$0 = new Sprite(var6, 316);
          PlayfieldAndMenuResources.field_b = dupTemp$0;
          var7 = dupTemp$0;
          var7.bindAsRenderTarget();
          var5.drawScaledAveraged(var6 - 316 * var5.field_q / var5.field_r >> 1, 0, var5.field_q * 316 / var5.field_r, 316);
          var21.drawScaledAveraged(0, 3 * (316 - 316 * var21.field_r / var5.field_r) / 5, var6, var21.field_r * 316 / var5.field_r);
          var8 = 40;
          var9 = 191;
          var10 = -8 - var8 * var7.field_q / var7.field_r + var9;
          var11 = new Sprite(var9, var8);
          var11.bindAsRenderTarget();
          var7.drawScaledAveraged(0, 0, var8 * var7.field_q / var7.field_r, var8);
          var12 = var10 * IntrusiveNodeHashTable.field_f[0].field_r / IntrusiveNodeHashTable.field_f[0].field_q;
          IntrusiveNodeHashTable.field_f[0].drawScaledAveraged(var7.field_q * var8 / var7.field_r + 8, -var12 + var8 >> 1, var10, var12);
          AccountAndGameInputState.setMenuTitleSprite(var11, false);
          var13 = BufferedSocket.field_b.field_m;
          FrameHistoryAndPlayfieldResources.field_a = new Sprite(var13, var13);
          FrameHistoryAndPlayfieldResources.field_a.bindAsRenderTarget();
          AccountControlsAndOrbCoinResources.field_c.drawScaledAveraged(0, 0, var13, var13);
          AccountControlsAndOrbCoinResources.field_c = null;
          ScoreRowAndAchievementSprites.field_b = new Sprite[IterableNodeHashTable.field_g.length];
          for (var14 = 0; IterableNodeHashTable.field_g.length > var14; var14++) {
            var15 = IterableNodeHashTable.field_g[var14];
            ScoreRowAndAchievementSprites.field_b[var14] = new Sprite(var15.field_p, var15.field_t);
            ScoreRowAndAchievementSprites.field_b[var14].bindAsRenderTarget();
            var15.drawSilhouette(-var15.field_s, -var15.field_n, 65793);
            var15.drawWithOpacity(-var15.field_s, -var15.field_n, 64);
            SoftwareRasterizer.grayscaleRectangle(0, 0, SoftwareRasterizer.field_a, SoftwareRasterizer.field_d);
          }
          Bzip2State.field_e.setAsRasterTarget(true);
          GameAssetsAndFrameTimerState.field_c = null;
          field_I = null;
          stackIn_76_0 = MusicPatch.field_o;
          return stackIn_76_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var3), "SolKnight.S(" + param0 + ',' + param1 + ')');
        }
    }

    final void initializeClient(int param0) {
        this.initializeFramework(0, false, 6, 9, true, 16, 10, 8);
        MidiPcmStream var2 = new MidiPcmStream();
        var2.setChannelProgram(-4474, 128, 9);
        GameApplet.configureGameAudio(var2, (java.awt.Component) ((Object) EmailFormatValidator.field_q), true, (byte) -40, 22050, DialogPhaseAndAppletAudioState.field_c);
        MenuAndCacheResources.field_d = 16777088;
        if (param0 != -31680) {
          return;
        }
        try {
          FrameTimer.field_c = 16776960;
          InputFieldPainterAndLoginFactory.field_b = 16777215;
          this.configureOptionalPacketHandlers((byte) -38, true, false, false, false);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "SolKnight.H(" + param0 + ')');
        }
    }

    public SolKnight() {
    }

    private final void advancePlayfieldState(byte param0) {
        int fieldTemp$0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var2_intLifetime1;
        var3 = field_L ? 1 : 0;
        try {
          if (0 == (SectorCacheStore.field_i & 1073741824)) {
            SectorCacheStore.field_i = SectorCacheStore.field_i + 2048;
            NetworkArchiveRequest.field_t = NetworkArchiveRequest.field_t + LogoSpriteAndProjectionState.field_f;
          } else {
            var2_int = DialogTextMetricsAndLoginReply.nextBoundedRandomInt(SectorCacheStore.field_i >>> 11, EmailLoginCredentials.field_g, (byte) -102);
            SectorCacheStore.field_i = SectorCacheStore.field_i - (var2_int << 11);
            NetworkArchiveRequest.field_t = NetworkArchiveRequest.field_t - LogoSpriteAndProjectionState.field_f * var2_int;
          }
          if (param0 != -108) {
            return;
          }
          if (LoginCredentialType.field_c != 0) {
            if (0 < (PacketBuffer.field_j << 17) + ClientRequestAndFrameState.field_h) {
              ClientRequestAndFrameState.field_h = ClientRequestAndFrameState.field_h + (PacketBuffer.field_j << 17);
              NetworkArchiveRequest.field_t = NetworkArchiveRequest.field_t + PacketBuffer.field_j * FinalScoreAndPlayfieldState.field_k;
            } else {
              NetworkArchiveRequest.field_t = NetworkArchiveRequest.field_t - PacketBuffer.field_j * FinalScoreAndPlayfieldState.field_k;
              ClientRequestAndFrameState.field_h = ClientRequestAndFrameState.field_h - (PacketBuffer.field_j << 17);
            }
          }
          if (ClientClockAndMusicLoadingText.field_d == 0) {
            if (ClientException.field_b > 0) {
              ClientException.field_b = ClientException.field_b - 1;
              if (ClientException.field_b == 385) {
                LoginIdentifier.playScaledSoundEffect(true, 35, 256);
              }
            }
            if (ClientException.field_b >= 0) {
              SingleChildWidgetContainer.field_E = 240 - ClientException.field_b;
              ArchiveSource.field_c = -160;
              if (SingleChildWidgetContainer.field_E < 0) {
                SingleChildWidgetContainer.field_E = 0;
              }
            }
            if (0 < ReconnectAndVictoryState.field_d) {
              ReconnectAndVictoryState.field_d = ReconnectAndVictoryState.field_d - 1;
              ReconnectAndVictoryState.field_d = ReconnectAndVictoryState.field_d * 9 / 10;
            }
            if (MenuSelectionAndLevelParameters.currentScreenIndex != MenuPainterAndFontLoadingState.field_f) {
              NameSuggestionsPanel.field_H = NameSuggestionsPanel.field_H + 1;
              if (32 == NameSuggestionsPanel.field_H) {
                if (MenuSelectionAndLevelParameters.currentScreenIndex == 2) {
                  ReconnectAndVictoryState.field_c = null;
                }
                if (MenuSelectionAndLevelParameters.currentScreenIndex == 8 &&
                  9 == MenuPainterAndFontLoadingState.field_f) {
                  AccountAndGameInputState.field_f = 0;
                  SecondaryNodeDequeIterator.field_d = 0;
                  AchievementQueueAndMenuFrameResources.field_a.clear(true);
                }
                NameSuggestionsPanel.field_H = 0;
                MenuSelectionAndLevelParameters.currentScreenIndex = MenuPainterAndFontLoadingState.field_f;
              }
            } else {
              if (MenuSelectionAndLevelParameters.currentScreenIndex != -1) {
                MenuScreensAndTextLoading.screens[MenuSelectionAndLevelParameters.currentScreenIndex].processMenuInput(0);
                if (MenuSelectionAndLevelParameters.currentScreenIndex == 0) {
                  BufferedCacheFile.updateGameSessionAndAchievements(true);
                }
              } else {
                BufferedCacheFile.updateGameSessionAndAchievements(true);
              }
            }
            if (!(0 > ClientException.field_b) ||
              FrameHistoryAndPlayfieldResources.field_e &&
              MenuSelectionAndLevelParameters.currentScreenIndex != -1) {
              var4 = 1;
              var2_intLifetime1 = var4;
              while (FullscreenStatusDialog.field_W.length > var4) {
                FullscreenStatusDialog.field_W[var4] = FullscreenStatusDialog.field_W[var4] - 1;
                if (FullscreenStatusDialog.field_W[var4] < 0) {
                  FullscreenStatusDialog.field_W[var4] = FullscreenStatusDialog.field_W[var4] + 720;
                }
                var4 += 2;
              }
            }
            if (ClientRequestAndFrameState.field_t.beginBackward((byte) 51) != null) {
              fieldTemp$0 = DelegatingCanvas.field_e + 1;
              DelegatingCanvas.field_e = DelegatingCanvas.field_e + 1;
              if (290 == fieldTemp$0) {
                DelegatingCanvas.field_e = 0;
                ClientRequestAndFrameState.field_t.removeLast(0);
                return;
              }
            }
          } else {
            if (1 == ClientClockAndMusicLoadingText.field_d) {
              NameSuggestionsPanel.field_H = NameSuggestionsPanel.field_H + 1;
              if (NameSuggestionsPanel.field_H != 32) {
                return;
              }
              if (!RandomAccessCacheFile.isAccountFlowActive((byte) -104)) {
                MenuInputAndSpriteSupport.returnToAccountLoginView((byte) 3);
              } else {
                Archive.showLoginForm(true);
              }
              ClientClockAndMusicLoadingText.field_d = 2;
              return;
            }
            if (ClientClockAndMusicLoadingText.field_d == 2) {
              if (!UsernameLoginCredentials.isGuestSessionMode(507)) {
                if (ResultsAndAccountStatusState.field_e > 0) {
                  AccountAndGameInputState.submitHighscoreIfNeeded(true);
                }
                MenuSelectionAndLevelParameters.currentScreenIndex = PlayfieldAndMenuResources.field_g;
                if (MenuSelectionAndLevelParameters.currentScreenIndex == -2) {
                  MenuSelectionAndLevelParameters.currentScreenIndex = 0;
                  KeyQueueAndTickInterval.initializeMenuThemeAndFullscreen(false, 320, AchievementQueueAndMenuFrameResources.field_b, 2, SocketConnector.field_g.field_s + SocketConnector.field_g.field_F, SocketConnector.field_g, 8, BufferedSocket.field_b.field_F + BufferedSocket.field_b.field_s, BufferedSocket.field_b.field_F, AchievementQueueAndMenuFrameResources.field_b, 8, 240, BufferedSocket.field_b, SocketConnector.field_g.field_F, false);
                }
              } else {
                MenuSelectionAndLevelParameters.currentScreenIndex = SoundCache.field_b;
              }
              MenuPainterAndFontLoadingState.field_f = MenuSelectionAndLevelParameters.currentScreenIndex;
              ClientClockAndMusicLoadingText.field_d = 3;
              return;
            }
            NameSuggestionsPanel.field_H = NameSuggestionsPanel.field_H - 1;
            if (NameSuggestionsPanel.field_H == 0) {
              ClientClockAndMusicLoadingText.field_d = 0;
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var2), "SolKnight.R(" + param0 + ')');
        }
    }

    final void renderClientFrame(int param0) {
        Object stackIn_5_0 = null;
        Object stackIn_9_0 = null;
        int stackIn_9_1 = 0;
        boolean stackIn_10_2 = false;
        int stackIn_79_0 = 0;
        boolean stackIn_80_1 = false;
        RuntimeException decompiledCaughtException = null;
        Object var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4_int = 0;
        PendingAchievementNotice var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var5Lifetime1;
        int var5Lifetime2;
        int var6Lifetime1;
        int var7Lifetime1;
        var8 = field_L ? 1 : 0;
        try {
          if (FullscreenCanvasState.field_k != null) {
            stackIn_5_0 = FullscreenCanvasState.field_k;
          } else {
            stackIn_5_0 = EmailFormatValidator.field_q;
          }
          var2 = stackIn_5_0;
          if (PendingAchievementSubmission.shouldContinueStartup((byte) -81)) {
            stackIn_9_0 = var2;
            stackIn_9_1 = 105;
            if (FullscreenCanvasState.field_k != null) {
              stackIn_10_2 = true;
            } else {
              stackIn_10_2 = DialogPhaseAndAppletAudioState.field_b;
            }
            IntrusiveDeque.drawStartupOrMenuFrame((java.awt.Canvas) (stackIn_9_0), stackIn_9_1, stackIn_10_2);
            return;
          }
          if (!AsyncUrlDownload.field_b) {
            CanvasRenderAndLoginPrefill.presentGameFrame(param0 ^ -31842, (java.awt.Canvas) (var2));
            return;
          }
          if (ConfirmedEmailAvailabilityValidator.field_q != null) {
            TextFieldValidator.setStartupProgressText((byte) 102, LoginFieldRenderer.field_t, 100.0f);
            CanvasRenderAndLoginPrefill.presentGameFrame(20753, (java.awt.Canvas) (var2));
            return;
          }
          SoftwareRasterizer.fillRectangleVerticalGradient(-320 - ArchiveSource.field_c, -SingleChildWidgetContainer.field_E, 1280, 720, 0, UsernameLoginCredentials.field_e[ClientProtocolPhaseAndLevelState.field_b]);
          ValidationStatusIcon.field_O = ValidationStatusIcon.field_O + 1;
          var3 = 0;
          if (FullscreenStatusDialog.field_W.length < ValidationStatusIcon.field_O) {
            ValidationStatusIcon.field_O = 0;
          }
          var4_int = 0;
          if (param0 != -11633) {
            return;
          }
          while (var4_int < FullscreenStatusDialog.field_W.length) {
            var3++;
            if (var3 >= 5) {
              var3 = 0;
            }
            var5 = 320 + (-ArchiveSource.field_c + FullscreenStatusDialog.field_W[var4_int]);
            var6 = -SingleChildWidgetContainer.field_E + FullscreenStatusDialog.field_W[1 + var4_int];
            var7 = var4_int - ValidationStatusIcon.field_O;
            if (-FullscreenStatusDialog.field_W.length / 2 > var7) {
              var7 = var7 + FullscreenStatusDialog.field_W.length;
            }
            if (FullscreenStatusDialog.field_W.length / 2 < var7) {
              var7 = var7 - FullscreenStatusDialog.field_W.length;
            }
            if (var7 < 0) {
              var7 = -var7;
            }
            if (var7 > 255) {
              var7 = 255;
            }
            StarSpritesAndAccountText.field_l[var3].drawAdditive(var5, var6, var7);
            var4_int += 2;
          }
          if (MenuSelectionAndLevelParameters.currentScreenIndex == MenuPainterAndFontLoadingState.field_f) {
            if (MenuSelectionAndLevelParameters.currentScreenIndex == -1) {
              PlayfieldHudAndArchiveSupport.drawPlayfieldAndHud(true, (byte) -48);
            } else {
              MenuScreensAndTextLoading.screens[MenuSelectionAndLevelParameters.currentScreenIndex].drawMenuScreen(582);
            }
          } else {
            if (16 > NameSuggestionsPanel.field_H) {
              if (MenuSelectionAndLevelParameters.currentScreenIndex == -1) {
                PlayfieldHudAndArchiveSupport.drawPlayfieldAndHud(false, (byte) -48);
              } else {
                MenuScreensAndTextLoading.screens[MenuSelectionAndLevelParameters.currentScreenIndex].drawMenuScreen(582);
              }
              PixelBlockEffect.applyPixelBlockEffect(1 + NameSuggestionsPanel.field_H, 256, false, false);
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 16769381, NameSuggestionsPanel.field_H << 4);
            } else {
              if (MenuPainterAndFontLoadingState.field_f != -1) {
                MenuScreensAndTextLoading.screens[MenuPainterAndFontLoadingState.field_f].drawMenuScreen(582);
              } else {
                PlayfieldHudAndArchiveSupport.drawPlayfieldAndHud(false, (byte) -48);
              }
              PixelBlockEffect.applyPixelBlockEffect(1 - NameSuggestionsPanel.field_H + 32, 256, false, false);
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 16769381, 32 - NameSuggestionsPanel.field_H << 4);
            }
          }
          var4 = (PendingAchievementNotice) (ClientRequestAndFrameState.field_t.beginBackward((byte) 51));
          if (var4 != null) {
            var6Lifetime1 = DelegatingCanvas.field_e;
            if (var6Lifetime1 >= 70) {
              if (var6Lifetime1 >= 220) {
                var5Lifetime1 = var6Lifetime1 + 190;
              } else {
                var5Lifetime1 = 410;
              }
            } else {
              var5Lifetime1 = 480 - var6Lifetime1;
            }
            var7Lifetime1 = SocketConnector.field_g.stringWidth(BufferedCacheFile.field_m[var4.field_h]);
            DisplayMode.drawNineSliceFrame(60 + var7Lifetime1, 70, -60 - var7Lifetime1 + 640 >> 1, ContentTransitionDialog.field_fb, var5Lifetime1, 2);
            IterableNodeHashTable.field_f[var4.field_h].drawQuarterSize(304, 10 + SocketConnector.field_g.field_s + (SocketConnector.field_g.field_F + var5Lifetime1));
            SocketConnector.field_g.drawCentred(BufferedCacheFile.field_m[var4.field_h], 320, var5Lifetime1 + SocketConnector.field_g.field_F + 8, 16776960, 1);
          }
          if (RandomAccessCacheFile.isAccountFlowActive((byte) -115)) {
            SoftwareRasterizer.darkenRectangleHalf(0, 0, SoftwareRasterizer.field_a, SoftwareRasterizer.field_d);
            SaveResultsPromptAndUiResources.setPopupFrameSpritesAndDimensions(PlayfieldAndMenuResources.field_d, (byte) -83, PlayfieldAndMenuResources.field_d[0].field_t, PlayfieldAndMenuResources.field_d[0].field_p);
          }
          if (ClientClockAndMusicLoadingText.field_d != 0) {
            var5Lifetime2 = NameSuggestionsPanel.field_H * 256 / 32;
            if (0 < var5Lifetime2) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_a, SoftwareRasterizer.field_d, 0, var5Lifetime2);
            }
          }
          if (ProgressDialog.refreshProgressDialogTimeout((byte) -94) &&
            !RandomAccessCacheFile.isAccountFlowActive((byte) -104)) {
            stackIn_79_0 = 25899;
            if (null != FullscreenCanvasState.field_k) {
              stackIn_80_1 = true;
            } else {
              stackIn_80_1 = DialogPhaseAndAppletAudioState.field_b;
            }
            IndexedSpriteState.drawDimmedAccountDialog(stackIn_79_0, stackIn_80_1);
          }
          InsetInputFieldRenderer.drawRasterToCanvas((byte) 99, 0, 0, (java.awt.Canvas) (var2));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var2_ref), "SolKnight.D(" + param0 + ')');
        }
    }

    public static void clearGameStaticResources(int param0) {
        try {
          field_K = null;
          if (param0 != 2325) {
            SolKnight.clearGameStaticResources(-100);
          }
          field_D = null;
          field_E = null;
          field_I = null;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "SolKnight.T(" + param0 + ')');
        }
    }

    private final void prepareMenuFrameSprites(Sprite[] param0, byte param1) {
        int var3_int = 0;
        Sprite dupTemp$0 = null;
        int var15_int = 0;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        Sprite var4 = null;
        Sprite var5 = null;
        Sprite var6 = null;
        Sprite var7 = null;
        Sprite var8 = null;
        Sprite var9 = null;
        int var10 = 0;
        Sprite[] var11 = null;
        int var12_int = 0;
        Sprite var12 = null;
        Sprite var13 = null;
        Sprite var15 = null;
        Sprite var16 = null;
        int var16_int = 0;
        Sprite var17 = null;
        Sprite var18 = null;
        Sprite var19 = null;
        Sprite var20 = null;
        Sprite var21 = null;
        Sprite var22 = null;
        Sprite var23 = null;
        Sprite var24 = null;
        Sprite var25 = null;
        Sprite var26 = null;
        Sprite var27 = null;
        Sprite var28 = null;
        Sprite var29 = null;
        Sprite var30 = null;
        Sprite var31 = null;
        int var32 = 0;
        Sprite var33 = null;
        Sprite var34 = null;
        Sprite var35 = null;
        Sprite var36 = null;
        Sprite var38 = null;
        Sprite[] var40 = null;
        Sprite var41 = null;
        Sprite var42 = null;
        Sprite var43 = null;
        int[] var48 = null;
        int[] var49 = null;
        int var12_intLifetime1;
        var32 = field_L ? 1 : 0;
        try {
          for (var3_int = 0; var3_int < param0.length; var3_int++) {
            var33 = param0[var3_int];
            var4 = var33;
            var4.field_r = var33.field_t;
            var4.field_q = var33.field_p;
            var5 = var4;
            var4.field_n = 0;
            var5.field_s = 0;
          }
          var34 = param0[0];
          var35 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var34, 0);
          var36 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var35, 0);
          var6 = param0[2];
          var7 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var6, 0);
          var8 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var7, 0);
          var9 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var8, 0);
          PasswordValidator.field_k = param0[3];
          DropTargetWidgetContainer.field_H = DialogLayoutAndTextState.rotateSpriteQuarterTurn(DialogLayoutAndTextState.rotateSpriteQuarterTurn(PasswordValidator.field_k, 0), 0);
          PlayfieldAndMenuResources.field_d = new Sprite[9];
          PlayfieldAndMenuResources.field_d[2] = var7;
          PlayfieldAndMenuResources.field_d[0] = var34;
          PlayfieldAndMenuResources.field_d[1] = param0[1];
          PlayfieldAndMenuResources.field_d[8] = var36;
          PlayfieldAndMenuResources.field_d[6] = var9;
          PlayfieldAndMenuResources.field_d[5] = DialogLayoutAndTextState.rotateSpriteQuarterTurn(PlayfieldAndMenuResources.field_d[1], 0);
          PlayfieldAndMenuResources.field_d[7] = DialogLayoutAndTextState.rotateSpriteQuarterTurn(PlayfieldAndMenuResources.field_d[5], 0);
          PlayfieldAndMenuResources.field_d[3] = DialogLayoutAndTextState.rotateSpriteQuarterTurn(PlayfieldAndMenuResources.field_d[7], 0);
          PlayfieldAndMenuResources.field_d[4] = new Sprite(32, 32);
          var10 = -106 % ((param1 - 77) / 40);
          var48 = PlayfieldAndMenuResources.field_d[4].field_v;
          for (var12_int = 0; var48.length > var12_int; var12_int++) {
            var48[var12_int] = 1;
          }
          GrowableIntArray.field_b = new Sprite[9];
          GrowableIntArray.field_b[2] = var7;
          GrowableIntArray.field_b[0] = var6;
          GrowableIntArray.field_b[5] = PlayfieldAndMenuResources.field_d[5];
          GrowableIntArray.field_b[6] = var9;
          GrowableIntArray.field_b[4] = PlayfieldAndMenuResources.field_d[4];
          GrowableIntArray.field_b[7] = PlayfieldAndMenuResources.field_d[7];
          GrowableIntArray.field_b[8] = var8;
          GrowableIntArray.field_b[1] = PlayfieldAndMenuResources.field_d[1];
          GrowableIntArray.field_b[3] = PlayfieldAndMenuResources.field_d[3];
          var40 = new Sprite[param0.length];
          var11 = var40;
          for (var12_intLifetime1 = 0; var12_intLifetime1 < param0.length; var12_intLifetime1++) {
            dupTemp$0 = param0[var12_intLifetime1].copy();
            var11[var12_intLifetime1] = dupTemp$0;
            var38 = dupTemp$0;
            var13 = var38;
            var49 = var38.field_v;
            for (var15_int = 0; var15_int < var49.length; var15_int++) {
              var16_int = var49[var15_int];
              if (~(65535 & var16_int) != ~(var16_int >> 8 & 65535)) {
                if (var16_int == 1) {
                  var49[var15_int] = 0;
                }
              } else {
                var49[var15_int] = 0;
              }
            }
            var38.trimTransparentBorders();
            var13.field_q = var38.field_p;
            var13.field_r = var38.field_t;
            var13.field_n = 0;
            var15 = var13;
            var15.field_s = 0;
          }
          var12 = new Sprite(29, 29);
          Sprite.copyRegion(var40[0], var12, 4, 0, 0, 0, 29, 29);
          Sprite.copyRegion(var40[0], var12, 0, 4, 0, 0, 10, 29);
          var41 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var12, 0);
          var42 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var41, 0);
          var43 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var42, 0);
          var16 = GuestPlayConfirmationForm.copySpriteRegion(var40[2], 30, 0, 0, 29, 29);
          var17 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var16, 0);
          var18 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var17, 0);
          var19 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var18, 0);
          var20 = var40[1];
          var21 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var20, 0);
          var22 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var21, 0);
          var23 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var22, 0);
          var24 = ProgressDialog.copySpriteWithAdjustedBounds(var12.field_r - var20.field_r, var20, 0, 0, 0, 0);
          var25 = ProgressDialog.copySpriteWithAdjustedBounds(0, var21, var41.field_q - var21.field_q, 0, 0, 0);
          var26 = ProgressDialog.copySpriteWithAdjustedBounds(0, var22, 0, 0, 0, var42.field_r - var22.field_r);
          var27 = ProgressDialog.copySpriteWithAdjustedBounds(0, var23, 0, var43.field_q - var23.field_q, 0, 0);
          var28 = GuestPlayConfirmationForm.copySpriteRegion(var16, 30, 0, 0, var40[1].field_t, var40[1].field_t);
          var29 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var28, 0);
          var30 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var29, 0);
          var31 = DialogLayoutAndTextState.rotateSpriteQuarterTurn(var30, 0);
          ContentTransitionDialog.field_fb = new Sprite[9];
          ContentTransitionDialog.field_fb[5] = var25;
          ContentTransitionDialog.field_fb[2] = var41;
          ContentTransitionDialog.field_fb[0] = var12;
          ContentTransitionDialog.field_fb[3] = var27;
          ContentTransitionDialog.field_fb[1] = var24;
          ContentTransitionDialog.field_fb[6] = GuestPlayConfirmationForm.copySpriteRegion(var19, 30, var19.field_r - var31.field_r, 0, var12.field_q, var31.field_r);
          ContentTransitionDialog.field_fb[7] = var22;
          ContentTransitionDialog.field_fb[8] = GuestPlayConfirmationForm.copySpriteRegion(var18, 30, var18.field_r - var31.field_r, 0, var41.field_q, var31.field_r);
          GameApplet.field_f = new Sprite[9];
          GameApplet.field_f[0] = GuestPlayConfirmationForm.copySpriteRegion(var16, 30, 0, 0, var43.field_q, var29.field_r);
          GameApplet.field_f[3] = var27;
          GameApplet.field_f[7] = var26;
          GameApplet.field_f[2] = var29;
          GameApplet.field_f[1] = var20;
          GameApplet.field_f[6] = var43;
          GameApplet.field_f[5] = var21;
          GameApplet.field_f[8] = GuestPlayConfirmationForm.copySpriteRegion(var18, 30, 0, var18.field_q - var29.field_q, var29.field_q, var43.field_r);
          TextLineMetrics.field_d = new Sprite[9];
          TextLineMetrics.field_d[0] = var28;
          TextLineMetrics.field_d[1] = var20;
          TextLineMetrics.field_d[2] = GuestPlayConfirmationForm.copySpriteRegion(var17, 30, 0, 0, var42.field_q, var28.field_r);
          TextLineMetrics.field_d[3] = var23;
          TextLineMetrics.field_d[5] = var25;
          TextLineMetrics.field_d[6] = GuestPlayConfirmationForm.copySpriteRegion(var19, 30, 0, 0, var28.field_q, var42.field_r);
          TextLineMetrics.field_d[8] = var42;
          TextLineMetrics.field_d[7] = GameApplet.field_f[7];
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_27_0 = var3;
          stackIn_27_1 = new StringBuilder().append("SolKnight.U(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_E = new int[4];
        field_G = 0;
        field_D = new LoginRetryAndKeyboardState("");
    }
}
