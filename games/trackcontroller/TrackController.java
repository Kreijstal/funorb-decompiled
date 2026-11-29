/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

public final class TrackController extends GameShell {
    static OverlayAndLoadingStatus field_G;
    static Sprite[] field_D;
    static String[] field_E;
    static String field_C;
    public static boolean field_F;

    public final void init() {
        this.startWithDefaultSize((byte) -123, "trackcontroller", 12);
    }

    private final void tickGameplayAndScreenTransitions(int param0) {
        int fieldTemp$0 = 0;
        int stackIn_21_0 = 0;
        int stackIn_50_0 = 0;
        int stackIn_69_0 = 0;
        int var2;
        int var3;
        boolean decompiledFrameRemainder0 = true;
        var3 = field_F ? 1 : 0;
        if (HighlightedTextWidgetRenderer.field_o == param0) {
          fieldTemp$0 = NineSliceFrame.field_b + 1;
          NineSliceFrame.field_b = NineSliceFrame.field_b + 1;
          if (fieldTemp$0 < 0 && (0 != SecondaryNodeDeque.mouseButton ||
            MatchingFieldValidator.keyDown[84])) {
            NineSliceFrame.field_b = 0;
          }
          if (NineSliceFrame.field_b >= 80) {
            boolean decompiledFrameRemainder1 = true;
            if (~GameScreenState.field_a == ~EmailLoginCredentials.field_g &&
              0 == NodeHashTable.field_g) {
              if (MatchingFieldValidator.keyDown[85]) {
                SpriteState.field_p = SpriteState.field_p + 1;
              } else {
                SpriteState.field_p = 0;
              }
              if (GameScreenState.field_a != -1) {
                AsyncRequest.field_p[GameScreenState.field_a].tickGameScreen(-99);
                decompiledFrameRemainder1 = (null != ValidationStatusIcon.field_L);
                if ((decompiledFrameRemainder1) &&
                  (decompiledFrameRemainder1 = !(!ValidationStatusIcon.field_L.isLevelComplete(-127)))) {
                  ValidationStatusIcon.field_L.tick(false, 103);
                  decompiledFrameRemainder0 = false;
                }
              }
              if ((decompiledFrameRemainder1) &&
                (decompiledFrameRemainder0)) {
                if (MatchingFieldValidator.keyDown[13]) {
                  IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                  stackIn_50_0 = (SocketConnector.field_d <= 0) ? 13 : 12;
                  EmailLoginCredentials.field_g = stackIn_50_0;
                }
                if (GameScreenState.field_a == -1) {
                  ValidationStatusIcon.field_L.tick(true, 90);
                }
                while (MidiInstrumentPatch.pollKeyboardEvent(127)) {
                }
                decompiledFrameRemainder1 = false;
              }
            }
            if ((decompiledFrameRemainder1) &&
              (decompiledFrameRemainder0)) {
              ModalDialogHost.resetHoverAndTooltipTimers(-27145);
              SavedRasterState.field_p = true;
              NodeHashTable.field_g = NodeHashTable.field_g + 1;
              if (NodeHashTable.field_g == 31) {
                if (EmailLoginCredentials.field_g != -2) {
                  if (EmailLoginCredentials.field_g != -1) {
                    var2 = 0;
                    if (GameScreenState.field_a >= 0 &&
                      AsyncRequest.field_p.length > GameScreenState.field_a) {
                      stackIn_69_0 = (!AsyncRequest.field_p[GameScreenState.field_a].field_e.field_a) ? 0 : 1;
                      var2 = stackIn_69_0;
                    }
                    AsyncRequest.field_p[EmailLoginCredentials.field_g].enterGameScreen(param0 ^ 10412, var2 != 0);
                  }
                } else {
                  EmailLoginCredentials.field_g = -1;
                  ValidationStatusIcon.field_L.restartOrAdvanceLevel(0);
                }
              }
              if (NodeHashTable.field_g == 63) {
                if (GameScreenState.field_a == 11) {
                  SpriteState.field_w = null;
                }
                NodeHashTable.field_g = 0;
                GameScreenState.field_a = EmailLoginCredentials.field_g;
              }
              while (MidiInstrumentPatch.pollKeyboardEvent(127)) {
              }
            }
          } else {
            MenuLevelViews.field_f[GameScreenState.field_a].tick(false, param0 + 83);
          }
        } else {
          if (1 != HighlightedTextWidgetRenderer.field_o) {
            if (HighlightedTextWidgetRenderer.field_o == 2) {
              if (!ProgressMessageDialog.isGuestSession(106)) {
                if (null != ValidationStatusIcon.field_L) {
                  ValidationStatusIcon.field_L.showScoreSubmissionDialog(param0 + 122);
                }
                GameScreenState.field_a = IsaacRandom.field_e;
              } else {
                GameScreenState.field_a = AccountDialogLayout.field_a;
              }
              if (GameScreenState.field_a == -4) {
                stackIn_21_0 = (ProgressMessageDialog.isGuestSession(96)) ? 0 : 1;
                GameScreenState.field_a = stackIn_21_0;
                EmailValidationResult.configureOverlayThemeAndDisplay(26, DualLinkNode.field_l, 26, DisplayNameSelectionPanel.font, DisplayNameSelectionPanel.font, 10, 320, 20, 240, DualLinkNode.field_l, -3748, true, 18, 0, 0);
              }
              if (GameScreenState.field_a == -3) {
                if (ProgressMessageDialog.isGuestSession(123)) {
                  GameScreenState.field_a = 15;
                } else {
                  if (IntHashTable.field_e != 0) {
                    GameScreenState.field_a = 16;
                  } else {
                    if (ValidationStatusIcon.field_L.score == 0) {
                      EmailLoginCredentials.field_g = GameScreenState.field_a;
                      AsyncRequest.field_p[EmailLoginCredentials.field_g].enterGameScreen(10412, false);
                      HighlightedTextWidgetRenderer.field_o = 3;
                      decompiledFrameRemainder0 = false;
                    }
                    else {
                      GameScreenState.field_a = 11;
                    }
                  }
                }
              }
              if (decompiledFrameRemainder0) {
                EmailLoginCredentials.field_g = GameScreenState.field_a;
                AsyncRequest.field_p[EmailLoginCredentials.field_g].enterGameScreen(10412, false);
                HighlightedTextWidgetRenderer.field_o = 3;
              }
            } else {
              NodeHashTable.field_g = NodeHashTable.field_g - 1;
              if (NodeHashTable.field_g == 0) {
                HighlightedTextWidgetRenderer.field_o = 0;
              }
            }
          } else {
            ModalDialogHost.resetHoverAndTooltipTimers(-27145);
            NodeHashTable.field_g = NodeHashTable.field_g + 1;
            if (NodeHashTable.field_g == 32) {
              if (LeaderboardPlayerName.isSessionMenuActive(74)) {
                DelegatingCanvas.leaveGuestSessionForLogin((byte) -89);
              } else {
                DebouncedFieldValidator.leaveGuestSessionForRegistration(6);
              }
              HighlightedTextWidgetRenderer.field_o = 2;
            }
          }
        }

    }

    final void shutdown(int param0) {
        IntrusiveNode.disposeAudioOutputs(false);
        if (param0 != -24452) {
          this.shutdown(-78);
        }
        if (null != AccountCreationResultPanel.field_rb) {
          FullscreenAndProjectionSupport.exitFullscreenAndRestoreCanvas(-111);
        }
        PendingByteArrayWrite.shutDownClientServices(-18601);
    }

    final void drawFrame(int param0) {
        Object stackIn_3_0 = null;
        int stackIn_6_0 = 0;
        boolean stackIn_7_1 = false;
        boolean stackIn_54_0 = false;
        Object var2;
        int var3;
        int var4;
        int var5;
        int var6;
        Object var7;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var4Lifetime1;
        var6 = field_F ? 1 : 0;
        if (null == AccountCreationResultPanel.field_rb) {
          stackIn_3_0 = QuickChatPhraseCache.field_f;
        } else {
          stackIn_3_0 = AccountCreationResultPanel.field_rb;
        }
        var7 = stackIn_3_0;
        var2 = var7;
        if (IterableNodeHashTable.shouldContinueClientStartup(-122)) {
          stackIn_6_0 = -128;
          if (AccountCreationResultPanel.field_rb == null) {
            stackIn_7_1 = EditableTextField.field_M;
          } else {
            stackIn_7_1 = true;
          }
          DisplayMode.drawClientCanvasWithIntGuard(stackIn_6_0, stackIn_7_1, (java.awt.Canvas) (var7));
          return;
        }
        if (param0 != 160) {
          return;
        }
        if (!Model.field_T) {
          EmailFormatValidator.presentClientRaster((byte) 90, (java.awt.Canvas) (var7));
          return;
        }
        if (BufferedCacheFile.field_e == null &&
          null == AccountRegistrationPanel.field_G) {
          if (NineSliceFrame.field_b < 80) {
            MenuSelectionState.field_c.drawOpaque(0, 0);
            var3 = 640 * NineSliceFrame.field_b / 160;
            var4 = 480 * NineSliceFrame.field_b / 160;
            SoftwareRasterizer.setClip(320 - var3, -var4 + 240, var3 + 320, 240 + var4);
          }
          boolean decompiledFrameRemainder0 = true;
          ContentTransitionDialog.drawTiledSprite(480, 0, NineSliceFrame.field_c, 640, 0, (byte) -128);
          CachedArchiveSource.field_x = false;
          if (~EmailLoginCredentials.field_g == ~GameScreenState.field_a && (!(0 < NodeHashTable.field_g) ||
            HighlightedTextWidgetRenderer.field_o != 0)) {
            if (GameScreenState.field_a == -1) {
              ValidationStatusIcon.field_L.drawActiveLevel(24661);
            } else {
              AsyncRequest.field_p[GameScreenState.field_a].drawGameScreen(-1);
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            if (NodeHashTable.field_g >= 32) {
              if (-1 != EmailLoginCredentials.field_g &&
                EmailLoginCredentials.field_g != -2) {
                AsyncRequest.field_p[EmailLoginCredentials.field_g].drawGameScreen(param0 - 161);
              } else {
                ValidationStatusIcon.field_L.drawActiveLevel(24661);
              }
              var3Lifetime1 = -NodeHashTable.field_g + 63;
            } else {
              if (GameScreenState.field_a != -1) {
                AsyncRequest.field_p[GameScreenState.field_a].drawGameScreen(-1);
              } else {
                ValidationStatusIcon.field_L.drawActiveLevel(param0 ^ 24821);
              }
              var3Lifetime1 = NodeHashTable.field_g;
            }
            PixelBlockEffect.pixelate(var3Lifetime1 + 1, -(var3Lifetime1 << 3) + 256, 16769381, false, false);
          }
          if (!CachedArchiveSource.field_x) {
            GamePacketAndLoginState.replaceLinkedSoundEffect(false, 4, 2);
          } else {
            AccountRegistrationPanel.startIndexedSoundEffectLoop(-1, 2, 23636);
          }
          SoftwareRasterizer.resetClip();
          if (LeaderboardPlayerName.isSessionMenuActive(param0 - 142)) {
            SoftwareRasterizer.darkenRectangleHalf(0, 0, SoftwareRasterizer.stride, SoftwareRasterizer.field_k);
            var3Lifetime2 = GameApplet.getSessionMenuWidth(48);
            var4Lifetime1 = var3Lifetime2 % 26;
            if (var4Lifetime1 != 0) {
              var3Lifetime2 = var3Lifetime2 + (26 - var4Lifetime1);
            }
            var5 = TrackTileSprites.getKeyboardIdleTicks(false);
            NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, -(var3Lifetime2 >> 1) + 320 - NameSuggestionsPanel.field_L[0].field_t, NameSuggestionsPanel.field_L[0].field_q + var5 + NameSuggestionsPanel.field_L[6].field_q, -(var5 >> 1) + 240 - NameSuggestionsPanel.field_L[0].field_q, var3Lifetime2 - (-NameSuggestionsPanel.field_L[0].field_t - NameSuggestionsPanel.field_L[2].field_t), 4);
            ClientException.drawSessionMenu(-77);
          }
          if (0 != HighlightedTextWidgetRenderer.field_o) {
            var3Lifetime3 = NodeHashTable.field_g << 3;
            if (var3Lifetime3 > 0) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.stride, SoftwareRasterizer.field_k, 0, var3Lifetime3);
            }
          }
          if (QuickChatPhraseDefinition.beginSessionRetryAndCheckStageEleven(-26998) &&
            !LeaderboardPlayerName.isSessionMenuActive(18)) {
            if (AccountCreationResultPanel.field_rb != null) {
              stackIn_54_0 = true;
            } else {
              stackIn_54_0 = EditableTextField.field_M;
            }
            AgeValidator.drawDimmedDialogOverlay(stackIn_54_0, -131);
          }
          if (IsaacRandom.field_f) {
            DisplayNameSelectionPanel.font.drawString(Integer.toString(PendingProgressSubmission.field_p), 10, 40, 0, -1);
          }
          CanvasAndMusicOutput.drawRasterToCanvas((java.awt.Canvas) (var7), 0, 0, param0 + 2741);
          return;
        }
        OverlayAndLoadingStatus.setLoadingStatus(128, 100.0f, LevelView.field_w);
        EmailFormatValidator.presentClientRaster((byte) 105, (java.awt.Canvas) (var7));
    }

    final void clearStatics(int param0) {
        TrackController.clearStaticReferences(-29224);
        MouseInputHandler.clearMouseAndPromptReferences((byte) 120);
        IntrusiveDeque.clearStaticReferences(false);
        Archive.clearStaticReferences(-1);
        AppletSettingsAndProjectionState.clearStaticReferences(61);
        OverlayAndReflectionConfiguration.clearStaticReferences(true);
        GameScreenState.clearUiSupportReferences((byte) -78);
        TrackTileSprites.clearStaticReferences(-5146);
        ClientRasterAndDialogState.clearStaticReferences(true);
        GameKeyHandler.clearStaticReferences(param0 ^ 5);
        InboundPacketAndTextSupport.clearTooltipAndCancelText(10);
        CameraDepthAndAccountState.clearStaticReferences(8192);
        LeaderboardRequestAndAccountSupport.clearStaticReferences((byte) 57);
        GameShell.clearGameShellReferences(-8511);
        ClientException.clearStaticReferences((byte) -96);
        GameApplet.clearGameAppletReferences((byte) -91);
        AsyncUrlDownload.clearStaticReferences(17);
        MouseWheelInput.clearStaticReferences(-31279);
        SoftwareRasterizer.clearStaticReferences();
        BitmapFont.clearStaticReferences();
        TrackConnectionMasks.clearStaticReferences(-1102);
        AppletAndRankingState.clearStaticReferences((byte) 98);
        PacketBuffer.clearBufferStatics(3);
        ChatHistoryUpdates.clearFullscreenAndQuitText(false);
        FrameTimingAndBoardControlState.clearStaticReferences((byte) 116);
        GameMenuText.clearQuickChatClassReference((byte) 88);
        GameConnectionSetup.clearStaticReferences(param0 ^ 105);
        QuickChatParameterLookup.clearStaticReferences(true);
        EmailAndRasterSupport.clearStaticReferences(-1);
        AchievementResponsesAndAudioSettings.clearStaticReferences(param0 ^ 107);
        ChatMessageRecord.clearStaticReferences(param0 ^ 5);
        CanvasAndMusicOutput.clearAccountNoticeTextReferences(106);
        MenuLevelViews.resetStaticState((byte) -64);
        FullscreenAndProjectionSupport.clearFullscreenAndProxyReferences((byte) -116);
        FrameTimer.clearStaticReferences(param0 ^ -6527);
        ArchiveLoadingProgress.clearStaticReferences((byte) 111);
        ViewportSizingController.resetStaticState((byte) 46);
        SoundCache.clearStaticReferences(-79);
        ActiveLevel.resetStaticState(-107);
        GameScreen.clearStaticReferences(-8381);
        LevelCatalog.clearStaticReferences((byte) -103);
        LevelData.clearStaticReferences((byte) 96);
        LoginAndAchievementPackets.clearLoginPacketReferences(false);
        DiskCacheWorker.resetStaticState((byte) -108);
        ArchiveSourceManager.clearArchiveSourceManagerReferences(param0 + 6778);
        BufferedCacheFile.clearStaticReferences(-1);
        BufferedSocket.clearStaticReferences(32);
        IntrusiveNode.resetStaticState((byte) 118);
        MidiPlayer.clearStaticReferences((byte) 84);
        NodeHashTable.clearStaticReferences(param0 - 104);
        MidiVoice.resetStaticState(4);
        MidiFileReader.clearStaticReferences();
        MusicPatchPcmStream.clearStaticReferences(param0 ^ -109);
        AudioOutput.clearStaticReferences();
        CrossfadingMidiPcmStream.clearStaticReferences(1048576);
        GamePacketAndLoginState.clearPacketAndLoginReferences(14);
        MenuSelectionState.resetStaticState(11352);
        NineSliceFrame.clearStaticReferences(-4775);
        InterfaceFontAndSpriteResources.clearStaticReferences(param0 + 14829);
        ProgressRequestQueue.clearStaticReferences((byte) -125);
        PasswordLengthRules.clearStaticReferences(105);
        ProgressDialogRefresh.clearStaticReferences((byte) 117);
        LevelView.clearStaticReferences(param0 - 208);
        ArchiveIndex.clearStaticReferences(true);
        GzipDecompressor.clearStaticReferences(-25590);
        ArchiveSource.clearStaticReferences(false);
        KeyCodeAndFontSupport.clearStaticReferences(false);
        AchievementIconResources.clearAchievementIconReferences(true);
        HalfBlendRgbTriangleRasterizer.clearStaticReferences(-16723);
        ModalDialogHost.clearDeclaredStaticReferences((byte) 9);
        AccountCreationResultPanel.discardDeclaredStaticReferences(-106);
        ProgressDialog.discardDeclaredStaticReferences(4210752);
        ProgressMessageDialog.clearStaticReferences((byte) 105);
        AccountRegistrationPanel.resetStaticState(false);
        GuestPlayConfirmationForm.clearStaticReferences(false);
        LoginPanel.clearStaticReferences(false);
        DisplayNameSelectionPanel.clearStaticReferences(-122);
        LoginIdentifier.clearStaticReferences(61);
        WidgetThemeAndTooltipStyle.clearWidgetThemeReferences(3);
        RotatedTrackSpriteFrames.clearStaticReferences(-2069072125);
        NamedRgbSpriteLoader.resetStaticState((byte) 98);
        RankingResponseHandler.clearStaticReferences(69);
        DualLinkNode.clearDeclaredStaticReferences(-126);
        IndexedSpriteState.releaseStatics((byte) 111);
        SpriteState.clearStaticReferences((byte) 12);
        LevelGrid.clearLevelGridReferences((byte) 107);
        MovingBlock.clearStaticReferences((byte) 41);
        TrackAnimationParticle.clearStaticReferences((byte) 105);
        SynthesizerVoice.clearStaticReferences();
        AccountNameValidationFactory.clearValidationFactoryReferences((byte) 107);
        PcmOutputWorker.clearStaticReferences(param0 ^ -3863);
        BitPacketBuffer.clearStaticReferences(false);
        OverlayAndSoundEffectState.clearStaticReferences(-99);
        AccountCreationAndLoadingSupport.resetStaticState((byte) -123);
        ProjectedVertexXCoordinates.clearStaticReferences(true);
        AchievementAndResultResources.resetStaticState(18775);
        Cp1252AndAccountSupport.clearStaticReferences(param0 ^ 13730);
        LoginCredentialKind.clearStaticReferences(-104);
        LoginCredentials.clearStaticReferences((byte) 86);
        IntHashTable.clearStaticReferences(-1);
        ByteStorage.clearStaticReferences((byte) 125);
        Bzip2Decompressor.clearStaticReferences();
        IsaacRandom.clearStaticReferences(261211);
        SocketArchiveRequestConnection.clearStaticReferences(80);
        SecondaryNodeQueueWithCursor.clearStaticReferences((byte) -36);
        NetworkArchiveRequest.clearStaticReferences((byte) -81);
        DiskArchiveStore.clearDiskArchiveStoreReferences(6);
        DiskArchiveRequest.clearStaticReferences((byte) -44);
        CachedArchiveSource.clearCachedArchiveSourceReferences(-3);
        RandomAccessCacheFile.clearStaticReferences((byte) -121);
        ClientPlatformState.clearStaticReferences(17883);
        AsyncRequest.clearStaticReferences(48);
        LeaderboardAndDisplayNameSupport.clearStaticReferences(-30877);
        FullscreenStatusDialog.resetStaticState(true);
        QuickChatMenuResources.clearStaticReferences(44);
        DefaultTextWidgetRenderer.clearStaticReferences((byte) -56);
        RasterProjectionViewport.clearStaticReferences();
        VorbisDecoder.clearStaticReferences();
        GameScreenMenuLayout.resetStaticState((byte) -103);
        MeshMaterial.clearStaticReferences((byte) 118);
        Model.clearStaticReferences(110);
        StartupLogoModels.clearStaticReferences(27887);
        MouseYAndWeekdayNames.clearStaticReferences(-14138);
        StartupProgressPainter.resetStaticState(param0 ^ 30493);
        CommonInterfaceAssets.clearStaticReferences(119);
        GameKeyboardAndMusicState.resetStaticState(-1);
        InheritableWidgetStyle.clearWidgetStyleReferences(param0 ^ -13);
        SecondaryNodeHashTableWithCursor.clearRankingTextReference(false);
        DelegatingCanvas.clearStaticReferences(param0 ^ -18);
        PrimaryAudioOutputState.clearStaticReferences((byte) 123);
        PendingReflectionCheck.clearStaticReferences(false);
        ByteArrayPoolSupport.clearStaticReferences(false);
        FullscreenSubscriptionMessage.clearStaticReferences((byte) 49);
        CrossMarkCheckboxRenderer.clearStaticReferences(-18515);
        StatefulWidgetTheme.clearDeclaredStaticReferences((byte) -127);
        RotarySelectorRenderer.clearRotaryRendererReferences(8462);
        SliderWidgetRenderer.clearStaticReferences(-12814);
        TextLayout.clearStaticReferences(-2857);
        UiWidget.clearDeclaredStaticReferences(param0 ^ -59);
        ButtonWidget.clearButtonWidgetReferences(param0 - 222);
        SingleChildWidgetContainer.clearStaticReferences((byte) -7);
        ResizableModalDialog.clearStaticReferences(35);
        ModalDialog.releaseDeclaredStaticReferences(param0 ^ -66);
        IntrusiveDequeCursor.clearStaticReferences(param0 ^ -18);
        AccountIdentifierAndResourceSupport.clearStaticReferences(82);
        VorbisFloor.clearStaticReferences();
        MouseXAndInputSupport.resetStaticState(-1688814815);
        QuickChatPhraseDefinition.clearStaticReferences((byte) -68);
        LogoMaterialsAndBase37Alphabet.clearStaticReferences(16228);
        QuickChatPhraseCache.clearStaticReferences(49);
        WeightedObjectCache.clearStaticReferences(false);
        IndexedSoundEffects.clearStaticReferences((byte) 47);
        HuffmanTextDecoder.clearStaticReferences(-1);
        DisplayModeAndClientState.clearDisplayModeReferences(0);
        SocketConnector.clearSocketConnectorReferences(-88);
        ProxyAuthenticationRequiredException.clearStaticReferences(-60);
        ImageProducerRasterBuffer.clearStaticReferences((byte) 12);
        AccountValidationAndDecoderState.clearStaticReferences(118);
        DisplayMode.clearStaticReferences((byte) -64);
        MidiInstrumentNoteUsage.clearStaticReferences(-99);
        PackedTrackCellDirection.clearStaticReferences((byte) -63);
        WhirlpoolDigest.clearStaticReferences((byte) -125);
        MidiInstrumentPatch.resetStaticState(-24011);
        MidiInstrumentEnvelope.clearStaticReferences((byte) 104);
        LabeledWidgetContainer.clearStaticReferences(true);
        ValidatedTextField.clearValidatedTextFieldReferences((byte) -71);
        EditableTextField.clearStaticReferences(-85);
        StripedProgressWidget.clearStaticReferences((byte) 16);
        NameSuggestionsPanel.clearNameSuggestionsPanelReferences(false);
        RichTextWidget.clearRichTextWidgetReferences(false);
        ValidationStatusIcon.clearStaticReferences(param0 - 219);
        CheckboxButton.clearGameStringArchiveReference(param0 - 3726);
        TextFieldValidator.clearStaticReferences((byte) 73);
        PlayerNameAndScoreState.clearStaticReferences(true);
        RotarySelectionButton.clearLogoResourcesReference(-127);
        SliderWidget.clearStaticReferences((byte) 40);
        SoundFilter.clearStaticReferences();
        AppletEventSupport.resetStaticState((byte) 113);
        DirectByteStorage.clearStaticReferences(param0 - 105);
        RichTextLayout.clearDeclaredStaticReferences(4);
        GrowableIntArray.clearStaticReferences(-51);
        DraggableWidgetContainer.clearDeclaredStaticReferences((byte) 118);
        DropTargetWidgetContainer.clearStaticReferences(false);
        QuickChatParameterType.clearStaticReferences((byte) -14);
        IterableNodeHashTable.clearStaticReferences((byte) 72);
        SecondaryNodeDeque.resetStaticState((byte) 59);
        WeightedObjectCacheEntry.clearStaticReferences(32);
        StrongObjectCacheEntry.releaseDeclaredStaticReferences(param0 ^ 104);
        ProxySocketConnector.clearStaticReferences(true);
        EmailConfirmationResources.clearStaticReferences(119);
        NodeHashTableIterator.clearConnectionPromptReference(31399);
        SecondaryNodeDequeIterator.clearStaticReferences((byte) 52);
        PendingRankingTableRequest.clearStaticReferences((byte) -121);
        LeaderboardPlayerName.clearStaticReferences(10);
        PcmSoundEffectVolumeEntry.clearStaticReferences((byte) 111);
        GameStringTable.clearGameStringTableReferences(2);
        SpriteBackedButtonRenderer.clearDeclaredStaticReferences((byte) 97);
        HyperlinkRenderer.clearStaticReferences(-29615);
        HighlightedTextWidgetRenderer.clearStaticReferences(-3674);
        DefaultFontHighlightedTextRenderer.clearTextWidgetReferences(42);
        CheckmarkCheckboxRenderer.resetStaticState((byte) -50);
        AlphaWidgetContainer.clearStaticReferences(-101);
        PendingBytePairRequest.clearStaticReferences(640);
        ArchiveLoadingStage.clearStaticReferences(-8217);
        PendingProgressQuery.clearStaticReferences(23985);
        PendingProgressSubmission.clearProgressClassReferences(-8);
        PendingAchievementQuery.resetStaticState(0);
        PendingAchievementSubmission.clearStaticReferences(29211);
        AccountRequestState.releaseStatics(-128);
        AccountServiceResult.clearStaticReferences(71);
        AccountNameValidationResult.clearStaticReferences(-75);
        GameServiceMode.clearStaticReferences((byte) 113);
        DelayedInboundPacket.clearStaticReferences(param0 - 202);
        DialogMessagePane.clearStaticReferences(112);
        LoginMethod.clearStaticReferences(-113);
        Base37LoginCredentials.clearDeclaredStaticReferences((byte) -49);
        AlternateBase37LoginCredentials.clearStaticReferences(false);
        EmailLoginCredentials.clearStaticReferences(param0 ^ 150);
        FullscreenNoticeType.clearStaticReferences((byte) -3);
        CanvasInputAndProgressSupport.clearCanvasInputReferences(-1);
        PendingByteArrayWrite.clearStaticReferences(73);
        SpriteBackedWidgetStyle.clearStaticReferences(param0 ^ param0);
        TextLineMetrics.clearTextMetricsAndSoundReferences(20300);
        AccountNameAvailabilityValidator.clearDeclaredStaticReferences((byte) -127);
        PasswordValidator.clearPasswordValidatorReferences(256);
        EmailFormatValidator.clearDeclaredStaticReferences(param0 ^ 105);
        ConfirmedEmailAvailabilityValidator.clearDeclaredStaticReferences((byte) 69);
        MatchingFieldValidator.clearDeclaredStaticReferences(112);
        ClientAudioAndAccountSetup.clearStaticReferences(-111);
        TextHotspotBounds.clearStaticReferences(param0 - 5759);
        OverlayAndLoadingStatus.clearStaticReferences(true);
        DebouncedFieldValidator.clearStaticReferences(0);
        EmailValidationResult.clearStaticReferences(-13);
        this.field_t = null;
    }

    public static void clearStaticReferences(int param0) {
        field_C = null;
        if (param0 != -29224) {
          TrackController.clearStaticReferences(36);
        }
        field_G = null;
        field_E = null;
        field_D = null;
    }

    final void updateClient(boolean param0) {
        boolean discarded$0 = false;
        int stackIn_5_1 = 0;
        boolean stackIn_6_2 = false;
        boolean stackIn_47_1 = false;
        int var2;
        int var3;
        PendingProgressSubmission var4;
        PendingAchievementSubmission var5;
        int var2Lifetime1;
        var3 = field_F ? 1 : 0;
        TrackTileSprites.serviceAudioAndPruneFinishedEffects((byte) -62);
        if (AccountCreationResultPanel.field_rb != null &&
          AccountCreationResultPanel.field_rb.field_b) {
          FullscreenAndProjectionSupport.exitFullscreenAndRestoreCanvas(-78);
          CheckboxButton.refreshSessionMenu((byte) -94);
        }
        stackIn_5_1 = 103;
        stackIn_6_2 = (null != AccountCreationResultPanel.field_rb);
        this.serviceFramework((byte) stackIn_5_1, stackIn_6_2);
        if (LeaderboardPlayerName.field_e) {
          this.openGameArchivesAndLoadText(-23);
          LeaderboardPlayerName.field_e = false;
        }
        if (IterableNodeHashTable.shouldContinueClientStartup(43)) {
          this.updateLoginFlow(-122);
          if (IterableNodeHashTable.shouldContinueClientStartup(114)) {
            if (!DefaultTextWidgetRenderer.isMainUiReady(1)) {
              return;
            }
            discarded$0 = this.loadAssets(467, false);
            return;
          }
          if (!ProgressMessageDialog.isGuestSession(109)) {
            BufferedCacheFile.field_e = LevelGrid.queueAchievementQuery(4, -124);
            AccountRegistrationPanel.field_G = PendingProgressSubmission.createAndQueueProgressQuery(5, -1, 0, 1);
          }
        }
        if (Model.field_T) {
          if (BufferedCacheFile.field_e == null) {
            if (AccountRegistrationPanel.field_G == null) {
              if (!LeaderboardPlayerName.isSessionMenuActive(116)) {
                if (!QuickChatPhraseDefinition.beginSessionRetryAndCheckStageEleven(-26998)) {
                  this.tickGameplayAndScreenTransitions(0);
                } else {
                  stackIn_47_1 = (null != AccountCreationResultPanel.field_rb);
                  var2 = this.pollAccountUiActions(stackIn_47_1, 119);
                  if (var2 == 1) {
                    if (AccountCreationResultPanel.field_rb != null) {
                      FullscreenAndProjectionSupport.exitFullscreenAndRestoreCanvas(-108);
                    }
                  } else {
                    if (var2 == 2) {
                      if (null != AccountCreationResultPanel.field_rb) {
                        FullscreenAndProjectionSupport.exitFullscreenAndRestoreCanvas(-84);
                      }
                      AccountNameAvailabilityValidator.openQuitPage(CachedArchiveSource.getActiveApplet((byte) 77), (byte) -9);
                    }
                  }
                }
              } else {
                if (HighlightedTextWidgetRenderer.field_o != 0) {
                  this.tickGameplayAndScreenTransitions(0);
                } else {
                  var2 = ProgressDialog.pollSessionMenuSelection(-1);
                  if (var2 == 3) {
                    EmailValidationResult.configureOverlayThemeAndDisplay(26, DualLinkNode.field_l, 26, DisplayNameSelectionPanel.font, DisplayNameSelectionPanel.font, 10, 320, 20, 240, DualLinkNode.field_l, -3748, true, 18, 0, 0);
                  } else {
                    if (2 != var2) {
                      if (var2 == 4) {
                        StrongObjectCacheEntry.beginGameScreenTransition(-4, -4, (byte) -110);
                      }
                    } else {
                      FullscreenAndProjectionSupport.exitFullscreenAndRestoreCanvas(-77);
                    }
                  }
                  if (!LeaderboardPlayerName.isSessionMenuActive(45)) {
                    AsyncRequest.field_p[GameScreenState.field_a].enterGameScreen(10412, true);
                  }
                }
              }
            } else {
              if (AccountRegistrationPanel.field_G.field_k) {
                if (AccountRegistrationPanel.field_G.field_m[0] > ArchiveIndex.field_i) {
                  ArchiveIndex.field_i = AccountRegistrationPanel.field_G.field_m[0];
                }
                AccountRegistrationPanel.field_G = null;
                GameScreenMenuLayout.refreshProgressDialogs((byte) 123);
              }
            }
          } else {
            if (BufferedCacheFile.field_e.field_j) {
              PendingAchievementQuery.field_l = PendingAchievementQuery.field_l | BufferedCacheFile.field_e.field_m;
              IntHashTable.field_e = IntHashTable.field_e & ~BufferedCacheFile.field_e.field_m;
              BufferedCacheFile.field_e = null;
              if (IntHashTable.field_e == 0 &&
                16 == GameScreenState.field_a) {
                GameScreenState.field_a = 11;
                EmailLoginCredentials.field_g = 11;
              }
            }
          }
        } else {
          CameraDepthAndAccountState.pollAccountDialogInput((byte) -116, NodeHashTableIterator.field_c);
          if (this.loadAssets(467, true)) {
            Model.field_T = true;
          }
        }
        if (param0) {
          return;
        }
        if (!ProgressMessageDialog.isGuestSession(47)) {
          while (true) {
            var5 = (PendingAchievementSubmission) (PlayerNameAndScoreState.field_d.removeFirst((byte) -105));
            if (var5 != null) {
              PendingRankingTableRequest.enqueueAndWriteAchievementSubmission(4, (byte) 88, var5);
              continue;
            }
            break;
          }
          while (true) {
            var4 = (PendingProgressSubmission) (MenuSelectionState.field_h.removeFirst((byte) -111));
            if (var4 == null) {
              break;
            }
            CrossMarkCheckboxRenderer.enqueueAndWriteProgressSubmission(var4, 5, -126);
          }
        }
        if (Model.field_T &&
          null == GameShell.field_n) {
          RotarySelectionButton.playMidiScore(true, Model.field_P[0], 256);
        }
        while (RegistrationAgreementPane.pollIncomingGamePacket(GameKeyboardAndMusicState.field_b, param0)) {
          this.dispatchCommonPacket((byte) 85);
        }
        MovingBlock.flushPendingGamePackets(-1, 0);
        if (IntrusiveNode.isGameSessionConnected(72)) {
          var2Lifetime1 = this.reconnectAndResendRequests((byte) 103);
          if (2 == var2Lifetime1) {
            SecondaryNodeDequeIterator.beginReconnectFlow(-28717);
          }
        }
    }

    public TrackController() {
    }

    private final void openGameArchivesAndLoadText(int param0) {
        if (null != CheckboxButton.field_I) {
          GameStringTable.loadLocalizedGameText(3, CheckboxButton.field_I);
          CheckboxButton.field_I = null;
          SpriteBackedWidgetStyle.resetFrameTimingHistory(58);
        }
        ArchiveLoadingStage.field_a = GameScreenMenuLayout.openGameResourceArchive(1, (byte) 119);
        ArchiveLoadingProgress.field_j = GameScreenMenuLayout.openGameResourceArchive(2, (byte) 94);
        AccountNameValidationResult.field_h = GameScreenMenuLayout.openGameResourceArchive(3, (byte) 80);
        MidiInstrumentNoteUsage.field_l = GameScreenMenuLayout.openGameResourceArchive(4, (byte) -36);
        DiskArchiveRequest.field_C = GameScreenMenuLayout.openGameResourceArchive(5, (byte) 86);
        IndexedSoundEffects.field_c = GameScreenMenuLayout.openGameResourceArchive(6, (byte) -77);
        LoginPanel.field_D = GameScreenMenuLayout.openGameResourceArchive(8, (byte) -29);
        if (param0 >= -8) {
          return;
        }
        GameMenuText.initializeMenuLabels((byte) -46);
    }

    final void initialise(byte param0) {
        this.initializeFramework(false, 0, 10, 12, 7, (byte) 3, 11, 9);
        MidiPlayer var2 = new MidiPlayer();
        var2.setChannelInitialProgram(false, 128, 9);
        GameScreenMenuLayout.initializeMidiAudioOutput(15, true, 22050, ClientPlatformState.field_c, (java.awt.Component) ((Object) QuickChatPhraseCache.field_f), var2);
        this.configureGamePacketTypes(-1, true, true, false, true);
        int var3 = 10 / ((param0 - 61) / 61);
        AccountNameValidationResult.field_a = 1;
        ContentTransitionDialog.field_db = 5;
        LevelGrid.field_n = 0;
    }

    private final boolean loadAssets(int param0, boolean param1) {
        try {
          int[] array$6 = null;
          Sprite dupTemp$5 = null;
          Sprite dupTemp$0 = null;
          Sprite dupTemp$1 = null;
          Sprite dupTemp$2 = null;
          Sprite dupTemp$3 = null;
          Sprite dupTemp$4 = null;
          int stackIn_90_0 = 0;
          int stackIn_90_1 = 0;
          String stackIn_93_0 = null;
          boolean stackIn_146_0 = false;
          Throwable decompiledCaughtException = null;
          int var3 = 0;
          byte[] var3_ref_byte__ = null;
          byte[] var4_ref_byte__ = null;
          int var4 = 0;
          String var4_ref_String = null;
          IndexedSprite[] var4_ref_ng__ = null;
          int var5 = 0;
          IOException var5_ref_IOException = null;
          BitmapFont var5_ref_oh = null;
          int var6 = 0;
          int[] var6_ref_int__ = null;
          int var7_int = 0;
          Sprite[] var7 = null;
          int var8 = 0;
          Sprite var8_ref_qj = null;
          Sprite var9 = null;
          Sprite var10 = null;
          Sprite var11 = null;
          Sprite var12 = null;
          Sprite var13 = null;
          Sprite var14 = null;
          Sprite var15 = null;
          Sprite var16 = null;
          Sprite var17 = null;
          int var18 = 0;
          int[] var19 = null;
          Sprite[] var20 = null;
          Sprite var21 = null;
          Sprite[] var22 = null;
          Sprite var23 = null;
          Sprite var24 = null;
          Sprite[] var25 = null;
          Sprite var26 = null;
          Sprite var27 = null;
          Sprite var28 = null;
          byte[] var30 = null;
          BufferedReader var32 = null;
          int[] var33 = null;
          byte[] var35 = null;
          byte[] var39 = null;
          byte[] var40 = null;
          Sprite var23Lifetime1;
          Sprite var23Lifetime2;
          int stackIn_90_0Lifetime1;
          int stackIn_90_1Lifetime1;
          int var7_intLifetime1;
          int var8Lifetime1;
          int var8Lifetime2;
          var18 = field_F ? 1 : 0;
          if (null != RichTextWidget.field_L) {
            if (RichTextWidget.field_L.ensureIndexLoaded(111) &&
              RichTextWidget.field_L.tryLoadGroupByName("basic", (byte) -3)) {
              if (!RichTextWidget.field_L.tryLoadGroupByName("comic12", (byte) -3)) {
                OverlayAndLoadingStatus.setLoadingStatus(128, 3.0f, AccountCreationAndLoadingSupport.formatArchiveGroupLoadingProgress("comic12", IndexedSpriteState.field_f, DebouncedFieldValidator.field_c, RichTextWidget.field_L, 43));
                return false;
              }
              if (!RichTextWidget.field_L.tryLoadGroupByName("kartika13", (byte) -3)) {
                OverlayAndLoadingStatus.setLoadingStatus(param0 - 339, 3.0f, AccountCreationAndLoadingSupport.formatArchiveGroupLoadingProgress("kartika13", IndexedSpriteState.field_f, DebouncedFieldValidator.field_c, RichTextWidget.field_L, param0 - 431));
                return false;
              }
              if (!StartupProgressPainter.field_b.tryLoadGroupByName("comic12", (byte) -3)) {
                OverlayAndLoadingStatus.setLoadingStatus(param0 ^ 339, 3.0f, AccountCreationAndLoadingSupport.formatArchiveGroupLoadingProgress("comic12", IndexedSpriteState.field_f, DebouncedFieldValidator.field_c, StartupProgressPainter.field_b, param0 ^ 399));
                return false;
              }
              if (!StartupProgressPainter.field_b.tryLoadGroupByName("kartika13", (byte) -3)) {
                OverlayAndLoadingStatus.setLoadingStatus(128, 3.0f, AccountCreationAndLoadingSupport.formatArchiveGroupLoadingProgress("kartika13", IndexedSpriteState.field_f, DebouncedFieldValidator.field_c, StartupProgressPainter.field_b, 62));
                return false;
              }
              if (LoginPanel.field_D.ensureIndexLoaded(param0 - 374) &&
                LoginPanel.field_D.tryLoadAllGroups((byte) 48)) {
                if (PasswordValidator.isResourceSelectionEnabled(0, true) && (!ArchiveLoadingStage.field_a.ensureIndexLoaded(-115) ||
                  !ArchiveLoadingStage.field_a.tryLoadGroupByName("halloween", (byte) -3))) {
                  OverlayAndLoadingStatus.setLoadingStatus(param0 ^ 339, 11.0f, AccountCreationAndLoadingSupport.formatArchiveGroupLoadingProgress("halloween", LabeledWidgetContainer.field_K, LevelCatalog.field_e, ArchiveLoadingStage.field_a, param0 ^ 479));
                  return false;
                }
                if (ArchiveLoadingStage.field_a.ensureIndexLoaded(91) &&
                  ArchiveLoadingStage.field_a.tryLoadGroupByName("", (byte) -3)) {
                  if (ArchiveLoadingStage.field_a.ensureIndexLoaded(106) &&
                    ArchiveLoadingStage.field_a.tryLoadGroupByName("", (byte) -3)) {
                    if (IndexedSoundEffects.field_c.ensureIndexLoaded(-109) &&
                      IndexedSoundEffects.field_c.tryLoadAllGroups((byte) 48)) {
                      if (AccountNameValidationResult.field_h.ensureIndexLoaded(96) &&
                        AccountNameValidationResult.field_h.tryLoadAllGroups((byte) 48)) {
                        if (MidiInstrumentNoteUsage.field_l.ensureIndexLoaded(121) &&
                          MidiInstrumentNoteUsage.field_l.tryLoadAllGroups((byte) 48) &&
                          DiskArchiveRequest.field_C.ensureIndexLoaded(param0 - 357) &&
                          DiskArchiveRequest.field_C.tryLoadAllGroups((byte) 48)) {
                          if (ArchiveLoadingProgress.field_j.ensureIndexLoaded(-73) &&
                            ArchiveLoadingProgress.field_j.tryLoadAllGroups((byte) 48)) {
                            OverlayAndLoadingStatus.setLoadingStatus(param0 ^ 339, 70.0f, MeshMaterial.field_d);
                            if (!param1) {
                              return false;
                            }
                            GameScreenMenuLayout.refreshProgressDialogs((byte) 114);
                            this.drawFrame(160);
                            AchievementAndResultResources.field_a = NamedRgbSpriteLoader.loadNamedRgbSprite("basic", -15383, "unachieved", RichTextWidget.field_L);
                            PendingByteArrayWrite.padSpriteDimensionsToMultipleOfFour(AchievementAndResultResources.field_a, -1);
                            TrackTileSprites.field_p = NamedRgbSpriteLoader.loadNamedRgbSprite("basic", -15383, "locked", RichTextWidget.field_L);
                            PendingByteArrayWrite.padSpriteDimensionsToMultipleOfFour(TrackTileSprites.field_p, -1);
                            SpriteBackedButtonRenderer.field_p = NamedRgbSpriteLoader.loadNamedRgbSprite("basic", -15383, "orbcoin", RichTextWidget.field_L);
                            var3_ref_byte__ = IndexedSoundEffects.field_c.getFileByName("", param0 ^ -468, "tcfont");
                            var4_ref_ng__ = AccountIdentifierAndResourceSupport.loadNamedIndexedSpriteFrames("", ArchiveLoadingStage.field_a, "tcfont", param0 - 341);
                            var5_ref_oh = (BitmapFont) ((Object) CheckmarkCheckboxRenderer.buildOutlinedBitmapFont(6488064, (byte) -123, 2, var4_ref_ng__, var3_ref_byte__, 15252224));
                            DisplayNameSelectionPanel.font = var5_ref_oh;
                            var33 = ((PalettedBitmapFont) (var5_ref_oh)).field_M[0];
                            var19 = var33;
                            var6_ref_int__ = var19;
                            if (9 > ((PalettedBitmapFont) (var5_ref_oh)).field_M.length) {
                              ((PalettedBitmapFont) ((Object) var5_ref_oh)).field_M = new int[9][];
                            }
                            ((PalettedBitmapFont) (var5_ref_oh)).field_M[0] = var33;
                            for (var7_int = 1; var7_int < 9; var7_int++) {
                              array$6 = new int[var33.length];
                              ((PalettedBitmapFont) (var5_ref_oh)).field_M[var7_int] = array$6;
                              ArrayBlockSupport.copyIntRange(var6_ref_int__, 0, ((PalettedBitmapFont) (var5_ref_oh)).field_M[var7_int], 0, var33.length);
                            }
                            ((PalettedBitmapFont) (var5_ref_oh)).field_M[1][1] = 8110658;
                            ((PalettedBitmapFont) (var5_ref_oh)).field_M[2][1] = 4473924;
                            ((PalettedBitmapFont) (var5_ref_oh)).field_M[2][2] = 12303291;
                            ((PalettedBitmapFont) (var5_ref_oh)).field_M[3][1] = 12303291;
                            ((PalettedBitmapFont) (var5_ref_oh)).field_M[4][1] = 16711680;
                            ((PalettedBitmapFont) (var5_ref_oh)).field_M[5][1] = 16767035;
                            ((PalettedBitmapFont) (var5_ref_oh)).field_M[6][1] = 16777215;
                            ((PalettedBitmapFont) (var5_ref_oh)).field_M[7][1] = 16711680;
                            ((PalettedBitmapFont) (var5_ref_oh)).field_M[8][1] = 15252224;
                            ((PalettedBitmapFont) (var5_ref_oh)).field_M[8][2] = 0;
                            GameServiceMode.field_b = (BitmapFont) ((Object) InboundPacketAndTextSupport.loadBitmapFontByName("comic12", RichTextWidget.field_L, StartupProgressPainter.field_b, "", 8));
                            GameApplet.field_c = (BitmapFont) ((Object) InboundPacketAndTextSupport.loadBitmapFontByName("kartika13", RichTextWidget.field_L, StartupProgressPainter.field_b, "", -43));
                            RichTextWidget.field_L = null;
                            StartupProgressPainter.field_b = null;
                            SpriteBackedWidgetStyle.resetFrameTimingHistory(71);
                            return false;
                          }
                          OverlayAndLoadingStatus.setLoadingStatus(param0 - 339, 65.0f, AccountCreationAndLoadingSupport.formatArchiveGroupLoadingProgress("", QuickChatPhraseDefinition.field_w, DelayedInboundPacket.field_j, ArchiveLoadingProgress.field_j, 4));
                          return false;
                        }
                        OverlayAndLoadingStatus.setLoadingStatus(128, 50.0f, FullscreenNoticeType.formatArchiveGroupLoadingStatus(0, MidiInstrumentNoteUsage.field_l, DelayedInboundPacket.field_j, QuickChatPhraseDefinition.field_w, (byte) 117));
                        return false;
                      }
                      OverlayAndLoadingStatus.setLoadingStatus(128, 40.0f, AccountCreationAndLoadingSupport.formatArchiveGroupLoadingProgress("", IntrusiveNode.field_f, DefaultFontHighlightedTextRenderer.field_q, AccountNameValidationResult.field_h, 23));
                      return false;
                    }
                    OverlayAndLoadingStatus.setLoadingStatus(param0 - 339, 31.0f, AccountCreationAndLoadingSupport.formatArchiveGroupLoadingProgress("", IndexedSpriteState.field_f, DebouncedFieldValidator.field_c, IndexedSoundEffects.field_c, param0 - 394));
                    return false;
                  }
                  OverlayAndLoadingStatus.setLoadingStatus(128, 30.0f, AccountCreationAndLoadingSupport.formatArchiveGroupLoadingProgress("", LabeledWidgetContainer.field_K, LevelCatalog.field_e, ArchiveLoadingStage.field_a, 119));
                  return false;
                }
                OverlayAndLoadingStatus.setLoadingStatus(param0 - 339, 30.0f, AccountCreationAndLoadingSupport.formatArchiveGroupLoadingProgress("", LabeledWidgetContainer.field_K, LevelCatalog.field_e, ArchiveLoadingStage.field_a, 91));
                return false;
              }
              OverlayAndLoadingStatus.setLoadingStatus(128, 6.0f, AccountCreationAndLoadingSupport.formatArchiveGroupLoadingProgress("", ValidatedTextField.field_W, PendingByteArrayWrite.field_k, LoginPanel.field_D, param0 - 413));
              return false;
            }
            OverlayAndLoadingStatus.setLoadingStatus(128, 2.0f, AccountCreationAndLoadingSupport.formatArchiveGroupLoadingProgress("basic", LabeledWidgetContainer.field_K, LevelCatalog.field_e, RichTextWidget.field_L, param0 ^ 413));
            return false;
          }
          if (ArchiveLoadingStage.field_a == null) {
            if (null != AccountNameValidationResult.field_h) {
              OverlayAndLoadingStatus.setLoadingStatus(param0 ^ 339, 75.0f, HalfBlendRgbTriangleRasterizer.field_a);
              this.drawFrame(160);
              CameraDepthAndAccountState.field_d = new SoundCache(AccountNameValidationResult.field_h, DiskArchiveRequest.field_C);
              TextLineMetrics.field_d[0] = SynthesizedSoundEffect.loadByName(AccountNameValidationResult.field_h, "", "track_wrong_password").toPcmSample();
              TextLineMetrics.field_d[1] = SynthesizedSoundEffect.loadByName(AccountNameValidationResult.field_h, "", "track_correct_password").toPcmSample();
              TextLineMetrics.field_d[2] = SynthesizedSoundEffect.loadByName(AccountNameValidationResult.field_h, "", "track_train_loop").toPcmSample();
              TextLineMetrics.field_d[3] = SynthesizedSoundEffect.loadByName(AccountNameValidationResult.field_h, "", "track_train_whistle").toPcmSample();
              TextLineMetrics.field_d[4] = SynthesizedSoundEffect.loadByName(AccountNameValidationResult.field_h, "", "track_train_fade").toPcmSample();
              TextLineMetrics.field_d[6] = SynthesizedSoundEffect.loadByName(AccountNameValidationResult.field_h, "", "track_blockpush_1").toPcmSample();
              TextLineMetrics.field_d[7] = SynthesizedSoundEffect.loadByName(AccountNameValidationResult.field_h, "", "track_blockconnect").toPcmSample();
              TextLineMetrics.field_d[5] = TextLineMetrics.field_d[7];
              TextLineMetrics.field_d[8] = SynthesizedSoundEffect.loadByName(AccountNameValidationResult.field_h, "", "track_footstep_1_and_2").toPcmSample();
              TextLineMetrics.field_d[9] = SynthesizedSoundEffect.loadByName(AccountNameValidationResult.field_h, "", "track_slide_4").toPcmSample();
              TextLineMetrics.field_d[10] = SynthesizedSoundEffect.loadByName(AccountNameValidationResult.field_h, "", "score_count").toPcmSample();
              NameSuggestionsPanel.field_G[10] = 48;
              TextLineMetrics.field_d[11] = SynthesizedSoundEffect.loadByName(AccountNameValidationResult.field_h, "", "block_disconnect_placeholder").toPcmSample();
              TextLineMetrics.field_d[12] = SynthesizedSoundEffect.loadByName(AccountNameValidationResult.field_h, "", "cannot_push_placeholder").toPcmSample();
              var39 = TextLineMetrics.field_d[10].field_j;
              var35 = new byte[AudioOutput.field_h * 5 / 50];
              var30 = var35;
              var4_ref_byte__ = var30;
              for (var5 = 0; var5 < var39.length; var5++) {
                var4_ref_byte__[var5] = var39[var5];
              }
              TextLineMetrics.field_d[10] = new PcmSample(AudioOutput.field_h, var4_ref_byte__, 0, var35.length);
              for (var5 = 0; var5 < 13; var5++) {
                if (NameSuggestionsPanel.field_G[var5] == 0) {
                  NameSuggestionsPanel.field_G[var5] = 96;
                }
              }
              AccountNameValidationResult.field_h = null;
              SpriteBackedWidgetStyle.resetFrameTimingHistory(-123);
              return false;
            }
            if (ArchiveLoadingProgress.field_j != null) {
              OverlayAndLoadingStatus.setLoadingStatus(128, 80.0f, DisplayMode.field_e);
              this.drawFrame(160);
              Model.field_P[0] = MidiFile.load(ArchiveLoadingProgress.field_j, "", "track controller titlescreen");
              Model.field_P[1] = MidiFile.load(ArchiveLoadingProgress.field_j, "", "track controller new");
              Model.field_P[2] = MidiFile.load(ArchiveLoadingProgress.field_j, "", "track controller level complete");
              Model.field_P[3] = MidiFile.load(ArchiveLoadingProgress.field_j, "", "track controller game over");
              ArchiveLoadingProgress.field_j = null;
              SpriteBackedWidgetStyle.resetFrameTimingHistory(param0 - 359);
              return false;
            }
            if (null != MidiInstrumentNoteUsage.field_l) {
              for (var3 = 0; var3 < 4; var3++) {
                stackIn_146_0 = DraggableWidgetContainer.field_P.prepareScoreInstruments(MidiInstrumentNoteUsage.field_l, (byte) -27, 176400, CameraDepthAndAccountState.field_d, Model.field_P[var3]);
                if (!stackIn_146_0) {
                  return false;
                }
              }
              DraggableWidgetContainer.field_P.releasePatchSampleReferences(true);
              CameraDepthAndAccountState.field_d = null;
              MidiInstrumentNoteUsage.field_l = null;
              SpriteBackedWidgetStyle.resetFrameTimingHistory(param0 ^ 399);
              return false;
            }
            if (SocketArchiveRequestConnection.avatarSprites[1][0] == null) {
              OverlayAndLoadingStatus.setLoadingStatus(128, 95.0f, SecondaryNodeDeque.field_f);
              this.drawFrame(160);
              var3 = 208;
              for (var4 = 1; 32 > var4; var4++) {
                var5 = var4 * 65536 / 32;
                for (var6 = 0; var6 < 4; var6++) {
                  SocketArchiveRequestConnection.avatarSprites[var4][var6] = new Sprite(26, 26);
                  SocketArchiveRequestConnection.avatarSprites[var4][var6].bindAsRenderTarget();
                  SocketArchiveRequestConnection.avatarSprites[0][var6].drawRotatedAbout(var3, var3, var3, var3, var5, 4096);
                  SocketArchiveRequestConnection.avatarSprites[32 + var4][var6] = new Sprite(26, 26);
                  SocketArchiveRequestConnection.avatarSprites[var4 + 32][var6].bindAsRenderTarget();
                  SocketArchiveRequestConnection.avatarSprites[32][var6].drawRotatedAbout(var3, var3, var3, var3, var5, 4096);
                }
              }
              ClientRasterAndDialogState.field_b.setAsRasterTarget(-91);
              SpriteBackedWidgetStyle.resetFrameTimingHistory(param0 - 438);
              return false;
            }
            if (param0 != 467) {
              TrackController.clearStaticReferences(109);
            }
            if (null != LoginPanel.field_D) {
              RotatedTrackSpriteFrames.buildRotatedTrackSpriteFrames(208);
              LevelCatalog.levels = new LevelData[31];
              var40 = LoginPanel.field_D.getFileByName("", param0 ^ -468, "levels.txt");
              var32 = new BufferedReader((Reader) ((Object) new InputStreamReader((InputStream) ((Object) new ByteArrayInputStream(var40)))));
              try {
                for (var5 = 0; 31 > var5; var5++) {
                  LevelCatalog.levels[var5] = new LevelData(1 + var5, var32.readLine());
                }
                var32.close();
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var5_ref_IOException = (IOException) (Object) decompiledCaughtException;
                throw new RuntimeException();
              }
              AsyncRequest.field_p = new GameScreen[17];
              GrowableIntArray.field_b = LevelCatalog.levels[0];
              LoginPanel.field_D = null;
              for (var5 = 0; var5 < 17; var5++) {
                AsyncRequest.field_p[var5] = new GameScreen(this, var5);
              }
              if (ProgressMessageDialog.isGuestSession(125)) {
                GameScreenState.field_a = 0;
                EmailLoginCredentials.field_g = 0;
              } else {
                GameScreenState.field_a = 1;
                EmailLoginCredentials.field_g = 1;
              }
              PendingRankingTableRequest.setTargetFrameRate(-123, 50);
              RotarySelectionButton.playMidiScore(true, Model.field_P[0], 256);
              ProgressDialog.initializeMenuLevelViews(13);
            }
            SpriteBackedWidgetStyle.resetFrameTimingHistory(54);
            return true;
          }
          var3 = DisplayNameSelectionPanel.font.field_u + DisplayNameSelectionPanel.font.field_G;
          DropTargetWidgetContainer.field_E = new Sprite(var3, var3);
          DropTargetWidgetContainer.field_E.bindAsRenderTarget();
          SpriteBackedButtonRenderer.field_p.drawDownscaledAreaAveraged(0, 0, var3, var3);
          SpriteBackedButtonRenderer.field_p = null;
          ClientRasterAndDialogState.field_b.setAsRasterTarget(-91);
          AchievementIconResources.field_b = GameScreenState.loadNamedSpriteFrames(10, "", ArchiveLoadingStage.field_a, "achievements");
          var20 = AchievementIconResources.field_b;
          for (var5 = 0; var5 < var20.length; var5++) {
            var21 = var20[var5];
            var23 = var21;
            var23Lifetime2 = var21;
            PendingByteArrayWrite.padSpriteDimensionsToMultipleOfFour(var21, -1);
          }
          NineSliceFrame.field_c = NamedRgbSpriteLoader.loadNamedRgbSprite("", -15383, "bgtile", ArchiveLoadingStage.field_a);
          MenuSelectionState.field_c = new Sprite(640, 480);
          MenuSelectionState.field_c.bindAsRenderTarget();
          for (var4 = 0; var4 < 480; var4 = var4 + NineSliceFrame.field_c.field_v) {
            for (var5 = 0; var5 < 640; var5 = var5 + NineSliceFrame.field_c.field_s) {
              NineSliceFrame.field_c.drawOpaque(var5, var4);
            }
          }
          SoftwareRasterizer.fillRectangleVerticalGradient(20, 30, 600, 383, 3894145, 11980506);
          SoftwareRasterizer.drawRectangleOutline(0, 0, 640, 480, 0);
          NamedRgbSpriteLoader.loadNamedRgbSprite("", -15383, "titlescreen2", ArchiveLoadingStage.field_a).drawTransparent(0, 0);
          ClientRasterAndDialogState.field_b.setAsRasterTarget(-91);
          NameSuggestionsPanel.field_L = GameScreenState.loadNamedSpriteFrames(10, "", ArchiveLoadingStage.field_a, "frame");
          DualLinkNode.field_l = GameScreenState.loadNamedSpriteFrames(param0 - 457, "", ArchiveLoadingStage.field_a, "buttonframe");
          QuickChatParameterType.field_a = GameScreenState.loadNamedSpriteFrames(10, "", ArchiveLoadingStage.field_a, "buttonframe38");
          for (var4 = 0; var4 < 9; var4++) {
            NameSuggestionsPanel.field_L[var4].field_s = NameSuggestionsPanel.field_L[var4].field_t;
            NameSuggestionsPanel.field_L[var4].field_v = NameSuggestionsPanel.field_L[var4].field_q;
            DualLinkNode.field_l[var4].field_s = DualLinkNode.field_l[var4].field_t;
            DualLinkNode.field_l[var4].field_v = DualLinkNode.field_l[var4].field_q;
          }
          TrackTileSprites.tileSprites = GameScreenState.loadNamedSpriteFrames(10, "", ArchiveLoadingStage.field_a, "tiles");
          MidiVoice.field_m = new Sprite[9];
          MidiVoice.field_m[4] = TrackTileSprites.tileSprites[0];
          var4 = 0;
          while (var4 < 9) {
            stackIn_90_0 = var4;
            stackIn_90_1 = 4;
            if (stackIn_90_0 != stackIn_90_1) {
              MidiVoice.field_m[var4] = NameSuggestionsPanel.field_L[var4].copy();
              MidiVoice.field_m[var4].bindAsRenderTarget();
              var5 = 0;
              var6 = 0;
              var7_intLifetime1 = 2;
              if (0 == var4 % 3) {
                var5 = -2 + SoftwareRasterizer.stride;
              }
              if (3 > var4) {
                var6 = SoftwareRasterizer.field_k - 2;
              }
              var8 = 2;
              if (var4 % 3 == 1) {
                var7_intLifetime1 = SoftwareRasterizer.stride;
              }
              if (3 == var4 ||
                5 == var4) {
                var8 = SoftwareRasterizer.field_k;
              }
              SoftwareRasterizer.fillRectangle(var5, var6, var7_intLifetime1, var8, 9073738);
            }
            var4++;
          }
          stackIn_90_0Lifetime1 = 0;
          stackIn_90_1Lifetime1 = 1;
          if (PasswordValidator.isResourceSelectionEnabled(stackIn_90_0Lifetime1, stackIn_90_1Lifetime1 != 0)) {
            stackIn_93_0 = "halloween";
          } else {
            stackIn_93_0 = "";
          }
          var4_ref_String = stackIn_93_0;
          var22 = GameScreenState.loadNamedSpriteFrames(10, var4_ref_String, ArchiveLoadingStage.field_a, "man");
          SocketArchiveRequestConnection.avatarSprites = new Sprite[64][4];
          ArrayBlockSupport.copyObjectRange(var22, 0, SocketArchiveRequestConnection.avatarSprites[0], 0, 4);
          ArrayBlockSupport.copyObjectRange(var22, 4, SocketArchiveRequestConnection.avatarSprites[32], 0, 4);
          AccountNameValidationResult.field_b = GameScreenState.loadNamedSpriteFrames(param0 ^ 473, var4_ref_String, ArchiveLoadingStage.field_a, "man_face");
          SocketConnector.field_a = GameScreenState.loadNamedSpriteFrames(10, "", ArchiveLoadingStage.field_a, "smoke");
          GameKeyboardAndMusicState.field_e = GameScreenState.loadNamedSpriteFrames(10, "", ArchiveLoadingStage.field_a, "tickbox");
          var25 = GameScreenState.loadNamedSpriteFrames(10, "", ArchiveLoadingStage.field_a, "titlebg");
          var7 = GameScreenState.loadNamedSpriteFrames(10, "", ArchiveLoadingStage.field_a, "titles");
          UiWidget.field_z = new Sprite[1 + var7.length];
          for (var8Lifetime1 = 0; var7.length > var8Lifetime1; var8Lifetime1++) {
            var23Lifetime1 = var7[var8Lifetime1];
            dupTemp$5 = new Sprite(var23Lifetime1.field_s, var23Lifetime1.field_v);
            UiWidget.field_z[var8Lifetime1] = dupTemp$5;
            var24 = dupTemp$5;
            var24.bindAsRenderTarget();
            NineSliceFramePainter.drawNineSliceFrame(var25, 0, var23Lifetime1.field_v, 0, var23Lifetime1.field_s, 4);
            var23Lifetime1.drawTransparent(0, 0);
          }
          var8_ref_qj = NamedRgbSpriteLoader.loadNamedRgbSprite("", -15383, "titlegameach", ArchiveLoadingStage.field_a);
          dupTemp$0 = new Sprite(var8_ref_qj.field_s, var8_ref_qj.field_v);
          UiWidget.field_z[var7.length] = dupTemp$0;
          var26 = dupTemp$0;
          var26.bindAsRenderTarget();
          NineSliceFramePainter.drawNineSliceFrame(var25, 0, var8_ref_qj.field_v, 0, var8_ref_qj.field_s, param0 ^ 471);
          var8_ref_qj.drawTransparent(0, 0);
          IndexedSpriteState.field_d = NamedRgbSpriteLoader.loadNamedRgbSprite("", -15383, "exhibit", ArchiveLoadingStage.field_a);
          var8Lifetime2 = GameServiceMode.field_b.field_G + 26;
          dupTemp$1 = new Sprite(156, var8Lifetime2);
          FrameTimingAndBoardControlState.field_a = dupTemp$1;
          var27 = dupTemp$1;
          var9 = var27;
          dupTemp$2 = new Sprite(156, var8Lifetime2);
          UiWidget.field_t = dupTemp$2;
          var28 = dupTemp$2;
          var10 = var28;
          dupTemp$3 = new Sprite(156, var8Lifetime2);
          WhirlpoolDigest.field_o = dupTemp$3;
          var11 = dupTemp$3;
          dupTemp$4 = new Sprite(156, var8Lifetime2);
          ModalDialogHost.field_K = dupTemp$4;
          var12 = dupTemp$4;
          var13 = var9;
          var14 = var10;
          var12.field_r = 467;
          var15 = var11;
          var15.field_r = 467;
          var14.field_r = 467;
          var13.field_r = 467;
          var10.field_o = 138;
          var16 = var9;
          var16.field_o = 138;
          var17 = var11;
          var12.field_o = 178;
          var17.field_o = 178;
          var27.bindAsRenderTarget();
          NineSliceFramePainter.drawNineSliceFrame(QuickChatParameterType.field_a, 0, var8Lifetime2, 0, 156, 4);
          DisplayNameSelectionPanel.font.drawCentred(NineSliceFrame.field_d, 78, DisplayNameSelectionPanel.font.field_G, 0, -1);
          GameServiceMode.field_b.drawCentred(LoginMethod.field_d, 78, GameServiceMode.field_b.field_G + DisplayNameSelectionPanel.font.field_G, 15252224, -1);
          var28.bindAsRenderTarget();
          NineSliceFramePainter.drawNineSliceFrame(QuickChatParameterType.field_a, 0, var8Lifetime2, 0, 156, 4);
          DisplayNameSelectionPanel.font.drawCentred(NineSliceFrame.field_d, 78, DisplayNameSelectionPanel.font.field_G, 1, -1);
          GameServiceMode.field_b.drawCentred(LoginMethod.field_d, 78, DisplayNameSelectionPanel.font.field_G + GameServiceMode.field_b.field_G, 15252224, -1);
          var11.bindAsRenderTarget();
          NineSliceFramePainter.drawNineSliceFrame(QuickChatParameterType.field_a, 0, var8Lifetime2, 0, 156, 4);
          DisplayNameSelectionPanel.font.drawCentred(AccountValidationAndDecoderState.field_d, 78, DisplayNameSelectionPanel.font.field_G, 0, -1);
          GameServiceMode.field_b.drawCentred(PendingAchievementQuery.field_i, 78, GameServiceMode.field_b.field_G + DisplayNameSelectionPanel.font.field_G, 15252224, -1);
          var12.bindAsRenderTarget();
          NineSliceFramePainter.drawNineSliceFrame(QuickChatParameterType.field_a, 0, var8Lifetime2, 0, 156, 4);
          DisplayNameSelectionPanel.font.drawCentred(AccountValidationAndDecoderState.field_d, 78, DisplayNameSelectionPanel.font.field_G, 1, -1);
          GameServiceMode.field_b.drawCentred(PendingAchievementQuery.field_i, 78, DisplayNameSelectionPanel.font.field_G + GameServiceMode.field_b.field_G, 15252224, -1);
          ClientRasterAndDialogState.field_b.setAsRasterTarget(-91);
          ArchiveLoadingStage.field_a = null;
          SpriteBackedWidgetStyle.resetFrameTimingHistory(param0 - 407);
          return false;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_G = new OverlayAndLoadingStatus();
        field_E = new String[]{"Connecting to update server", "Verbinde mit Aktualisierungsserver", "Connexion au serveur de mise à jour", "Conectando ao servidor de atualização", "Met updateserver verbinden", "Connecting to update server (untranslated)"};
        field_C = "Continue";
    }
}
