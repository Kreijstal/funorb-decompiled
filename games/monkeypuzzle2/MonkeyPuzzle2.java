/*
 * Decompiled by CFR-JS 0.4.0.
 */
public final class MonkeyPuzzle2 extends NetworkGameClient {
    static GameConnectionPhase field_C;
    static GamePacketBuffer field_D;
    static PacketBuffer field_A;
    static String field_E;
    public static boolean field_F;

    final void initializeClient(int param0) {
        try {
          this.initializeFramework(24, 10, 0, 9, -25172, false, 11, 8);
          LevelArchiveAndAudioSupport.initializeGameAudioOutputs(22050, true, 512, TextAccountCredentials.field_k, (java.awt.Component) ((Object) IntHashTable.field_e));
          this.configureOptionalPacketHandlers(true, 4472, true, false, false);
          AchievementNotificationEntry.initializePuzzlePiecePools(0);
          int var2_int = 56 / ((param0 - 32) / 33);
          DelayedIncomingPacket.initializeVinePhysics((byte) 62);
          UnderlinedLinkPainter.field_e = 7829367;
          DiscreteSliderWidget.field_D = 1;
          PuzzlePiece.field_s = 5683782;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "MonkeyPuzzle2.AA(" + param0 + ')');
        }
    }

    public final void init() {
        try {
          this.startWithDefaultSize(12, 126, "monkeypuzzle2");
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "MonkeyPuzzle2.init()");
        }
    }

    public MonkeyPuzzle2() {
    }

    final void disposeClient(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          TextLayout.disposeClientFrames(-11449);
          if (AwtRasterBuffer.field_f != null) {
            ValidationStatusIcon.detachCanvasInputListeners(AwtRasterBuffer.field_f, (byte) -117);
            AwtRasterBuffer.field_f.exitFullscreen((byte) -107, TextAccountCredentials.field_k);
          }
          if (param0) {
            MonkeyPuzzle2.clearGameStaticReferences((byte) -20);
          }
          RiverAssetsAndShutdownSupport.shutdownClientServices(0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var2), "MonkeyPuzzle2.BA(" + param0 + ')');
        }
    }

    final void clearClientResources(byte param0) {
        try {
          MonkeyPuzzle2.clearGameStaticReferences((byte) -127);
          GameApplet.clearAppletStaticReferences(false);
          SpriteFontAndIntroLayoutSupport.clearStaticReferences(-104);
          ClientNoticeAndMenuTransitions.clearNoticeSupportReferences(1);
          LoginDialogAndPreviewState.clearLoginDialogReferences((byte) -54);
          NetworkGameClient.clearStaticReferences((byte) -35);
          ClientException.clearStaticReferences((byte) -123);
          AsyncUrlDownload.clearAccountSupportStatics((byte) 115);
          KeyboardInputHandler.clearStaticReferences(119);
          MouseInputHandler.clearStaticReferences(8);
          MouseWheelInput.clearStaticReferences(256);
          SoftwareRasterizer.clearStaticReferences();
          ResourceArchive.clearStaticReferences((byte) 123);
          SceneModeSupport.resetStaticState(true);
          ClientNoticeAndLevelHeaderSupport.clearSharedReferences(17812);
          PacketBuffer.clearBufferStatics(-74);
          ClientClockAndRandomSupport.clearStaticReferences((byte) -118);
          AchievementQueueAndSpriteState.clearStaticReferences(-128);
          GameSocketAndFullscreenSupport.clearStaticReferences(1);
          ClientNoticeTextResources.clearStaticReferences(47);
          RankingAndMusicSupport.clearStaticReferences(-32);
          AchievementNoticeAndErrorSupport.clearStaticReferences(false);
          SharedInterfaceAssets.clearStaticReferences(0);
          NoticeLayoutAndBrowserLinks.clearStaticReferences(640);
          ChatMessage.clearStaticReferences(2);
          DistortionFalloffTables.clearStaticReferences(9050);
          SoundEffectsAndAccountTextSupport.clearStaticReferences(203);
          DomainValidationAndNoticeSupport.resetStaticState((byte) -17);
          AwtRasterBuffer.clearStaticReferences(false);
          ArchiveLoadingProgress.clearStaticReferences((byte) 105);
          FullscreenFocusCanvas.clearStaticReferences((byte) -124);
          ViewportSizingController.resetStaticState(-12248);
          GameMenuPage.clearStaticReferences((byte) -104);
          MonkeyPuzzleGame.clearClientSeedFileReference(1903697041);
          ArchiveNetworkClient.clearStaticReferences((byte) 126);
          DiskCacheWorker.resetStaticState(10);
          ArchiveSourceManager.clearStaticReferences(true);
          BufferedRandomAccessFile.clearStaticReferences((byte) -73);
          BufferedSocket.clearStaticReferences(1);
          IntrusiveDeque.resetStaticState(83);
          SpriteState.clearStaticReferences((byte) -69);
          IntrusiveNode.clearStaticReferences(-1733);
          ActiveSoundEffect.clearStaticReferences((byte) 85);
          TrackerModulePlayer.clearStaticReferences();
          AudioOutput.clearStaticReferences();
          TrackerMusicModule.clearStaticReferences(-24358);
          ConfirmPasswordLabel.clearStaticReferences(65);
          DualLinkNodeDeque.clearStaticReferences((byte) 54);
          PuzzlePiece.clearDeclaredStaticReferences(12950);
          GameSocketAndFontSupport.clearStaticReferences((byte) 8);
          VineParticle.clearStaticReferences(false);
          VineDistanceConstraint.clearVineSupportReferences((byte) -123);
          ArchiveShutdownAndResponseSupport.clearStaticReferences(-21718);
          MenuSelectionController.clearStaticReferences(27303);
          MenuAndReconnectSupport.clearDeclaredStaticReferences(-76);
          NineSliceFrame.clearStaticReferences(38);
          RasterBufferAndIntroSupport.clearRasterSupportReferences(false);
          BitmapFont.clearStaticReferences();
          StartupLogoMeshCenters.clearStaticReferences((byte) -118);
          ArchiveRetryAndInputState.clearStaticReferences(-14955);
          ArchiveIndex.clearStaticReferences(0);
          GzipDecompressor.clearStaticReferences(-32);
          ArchiveProvider.clearVectorSupportStatics(true);
          IntegerRecordResponseSupport.clearStaticReferences(-81);
          int var2_int = 32 % ((param0 + 60) / 56);
          RiverAssetsAndShutdownSupport.clearStaticReferences(-128);
          SessionAndAudioSupport.clearStaticReferences(-82);
          ModalDialogHost.clearDeclaredStaticReferences((byte) 121);
          AccountCreationResultPanel.releaseDeclaredStaticReferences(-249);
          ProgressDialog.releaseDeclaredStaticReferences(-105);
          StandardContentDialog.clearStaticReferences((byte) -96);
          ProgressMessageDialog.resetStaticState((byte) -128);
          AccountRegistrationPanel.releaseDeclaredStaticReferences(20660);
          GuestPlayConfirmationForm.clearStaticReferences((byte) 86);
          LoginPanel.clearLoginFormStatics((byte) 98);
          DisplayNameSelectionPanel.releaseDeclaredStaticReferences(-109);
          AccountFormTextValue.clearStaticReferences(-14958);
          TooltipAndWidgetTheme.clearStaticReferences(117);
          EmailAndMembershipTextSupport.clearStaticReferences(false);
          ArchiveSocketRequestState.clearStaticReferences((byte) 91);
          PcmResampler.clearStaticReferences((byte) 112);
          SoundCache.clearStaticReferences(-93);
          SceneDistortionAndSpriteSupport.clearStaticReferences((byte) 94);
          IntroAndAchievementSupport.clearStaticReferences((byte) 31);
          HighscoreAndMeshSupport.clearStaticReferences(52);
          PasswordPolicySupport.clearStaticReferences(1);
          ArchivePollingAndRegistrationSupport.clearStaticReferences(106);
          ClientRasterAndVectorSupport.clearStaticReferences((byte) 79);
          LoginCredentialKind.clearStaticReferences((byte) -113);
          LoginCredentials.clearStaticReferences(4);
          GamePacketBuffer.clearPacketSupportReferences((byte) 126);
          CompressedChatTextSupport.resetStaticState(0);
          ConnectionAndSpriteSupport.clearStaticReferences((byte) 126);
          SpriteDecodeAndCanvasSupport.clearStaticReferences(-119);
          AchievementNotificationEntry.clearDeclaredStaticReferences(4);
          EmailQueryAndPieceConnectionSupport.clearStaticReferences(336);
          LevelArchiveAndAudioSupport.clearStaticReferences(false);
          IndexedSpriteState.clearStaticReferences(-8765);
          ArchiveConnectionSupport.clearStaticReferences(false);
          TooltipStateSupport.resetStaticState(true);
          BoundedRandomAccessFile.clearNameAndFontSupportStatics((byte) -77);
          DelegatingCanvas.clearStaticReferences(-101);
          ClientStartupAndDialogSupport.clearStaticReferences((byte) 123);
          IsaacRandom.clearStaticReferences(120);
          NetworkArchiveRequest.clearDeclaredStaticReferences(8364);
          SectorCacheStore.clearStaticReferences(-4435);
          DiskArchiveRequest.clearClientResourceStatics((byte) 20);
          CachedArchiveSource.clearStaticReferences(-1);
          ArchiveRequest.clearStaticReferences((byte) -61);
          IntrusiveNodeHashTable.resetStaticState((byte) -115);
          TutorialAndRasterBlendSupport.clearStaticReferences((byte) -17);
          FullscreenStatusDialog.releaseDeclaredStaticReferences(7993);
          RadixParsingAndLoginState.clearStaticReferences(false);
          DefaultTextWidgetRenderer.clearStaticReferences(true);
          MeshViewport.clearStaticReferences();
          VorbisSample.clearStaticReferences();
          NoticeAndStartupArtwork.clearMenuArtworkAndSupportReferences(5);
          LogoMeshMaterial.clearStaticReferences(false);
          ModelMesh.clearMeshSupportStatics(-21);
          MenuArtworkAndPointerTiming.clearStaticReferences(2872);
          SignInPromptTextSupport.clearStaticReferences(1000);
          HighscoreAndAccountResponseSupport.clearStaticReferences(-14);
          LoginNoticeAndSpriteState.clearStaticReferences(2762);
          HighscoreAndArchiveState.clearStaticReferences(0);
          CanvasInputAndNoticeSupport.clearStaticReferences((byte) 122);
          PreviousPageTextSupport.clearStaticReferences((byte) -99);
          AccountNameAndNoticeHitTesting.resetStaticState((byte) 74);
          WidgetStyleProperties.clearStaticReferences((byte) 120);
          SecondaryNodeHashTable.clearStaticReferences(112);
          IntHashTable.clearStaticReferences((byte) -107);
          ByteStorage.clearStaticReferences(-123);
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.resetStaticState(0);
          ReflectionCheckRequest.clearStaticReferences(true);
          ByteArrayPoolSupport.clearStaticReferences(-151);
          AccountDialogAndFishSupport.clearStaticReferences(0);
          LabeledCheckboxPainter.clearStaticReferences((byte) 88);
          StatefulStyledWidget.clearStaticReferences(-1);
          CircularSelectorPainter.clearStaticReferences((byte) -36);
          SliderPainter.clearRasterSupportStatics(-74);
          TextLayout.resetStaticState(-1);
          UiWidget.resetStaticState(0);
          ButtonWidget.clearButtonStatics(-64);
          SingleChildWidgetContainer.clearStaticReferences((byte) 77);
          ResizableModalDialog.clearAccountDialogStatics(-4110);
          WidgetContainer.clearDeclaredStaticReferences(0);
          DequeCursor.clearStaticReferences(110);
          GameAssetsAndSpriteSupport.clearGameAssetReferences((byte) -66);
          VorbisFloor.clearStaticReferences();
          AppletAndLocalizedTextSupport.clearAppletAndTextSupportReferences((byte) 115);
          QuickChatPhraseDefinition.clearDeclaredStaticReferences(-13739);
          StartupLogoAndLoginSupport.clearStaticReferences(124);
          QuickChatPhraseArchive.clearStaticReferences(-18728);
          WeightedObjectCache.clearStaticReferences((byte) 12);
          BitmapFontAndProjectileSupport.clearStaticReferences(-6991);
          HuffmanDecoder.clearStaticReferences(16711680);
          HighscoreSubmissionAndStartupSupport.clearStaticReferences(false);
          MouseAndClearanceState.clearStaticReferences(-114);
          ProxyAuthenticationRequiredException.clearStaticReferences((byte) 114);
          NanoFrameTimer.clearStaticReferences((byte) -107);
          ImageProducerRasterBuffer.clearSharedReferences((byte) 74);
          RasterRestoreAndSpriteSupport.clearStaticReferences(89);
          DisplayMode.clearStaticReferences((byte) -108);
          RasterCanvasAndPointerSupport.clearStaticReferences((byte) 4);
          StartupStatusAndSpriteResources.clearStaticReferences(16384);
          PointerAndAppletSupport.clearStaticReferences(-22787);
          GameMenuAndGuestPlaySupport.clearStaticReferences((byte) 123);
          RasterAndAppletSupport.clearStaticReferences(-2355);
          WhirlpoolHasher.clearLogoMeshSupportStatics(8);
          PcmOutputWorker.clearStaticReferences((byte) -7);
          PuzzlePieceConnection.clearStaticReferences(false);
          VineAndMenuLayoutSupport.clearStaticReferences((byte) -128);
          LabeledWidgetContainer.clearDeclaredStaticReferences((byte) 99);
          ValidatedTextField.releaseDeclaredStaticReferences(125);
          EditableTextField.clearDeclaredStaticReferences(0);
          ContentTransitionDialog.resetStaticState(true);
          StripedProgressWidget.clearDeclaredStaticReferences(7434);
          NameSuggestionsPanel.clearStaticReferences((byte) 111);
          RichTextWidget.clearPiecePhysicsStatics((byte) 117);
          ValidationStatusIcon.clearDeclaredStaticReferences(-9473);
          ValidationStatusWidget.clearDeclaredStaticReferences(-3114);
          CheckboxWidget.resetDeclaredStaticState(-27714);
          TextFieldValidator.clearValidatorSupportStatics((byte) -95);
          VineAndMusicSupport.clearStaticReferences((byte) -45);
          RegistrationAgreementPane.clearStaticReferences(false);
          RadialSelectorWidget.clearAccountCreationStatics((byte) 62);
          DiscreteSliderWidget.clearDeclaredStaticReferences(4201);
          SynthesizerVoice.clearStaticReferences();
          EmailQueryState.clearStaticReferences(true);
          RichTextLayout.clearStaticReferences(12817);
          GrowableIntArray.clearIntegerListSupportStatics((byte) -90);
          DropTargetWidgetContainer.clearStaticReferences(false);
          QuickChatParameterType.clearStaticReferences((byte) -88);
          IterableNodeHashTable.clearIdleDisconnectMessage(24);
          SecondaryNodeDeque.clearStaticReferences((byte) 101);
          CacheValueEntry.clearCacheSupportReferences(116);
          ProxySocketConnector.clearStaticReferences((byte) -125);
          ArchiveIndexAndRegistrationSupport.clearStaticReferences((byte) 56);
          SoundFilter.clearStaticReferences();
          NodeHashTableIterator.clearStaticReferences((byte) 67);
          SecondaryNodeDequeIterator.clearStaticReferences(127);
          HighscoreTableRequest.clearDeclaredStaticReferences(-6742);
          HighscoreSubmission.resetStaticState(true);
          ShortValueWriteRequest.clearStaticReferences(true);
          MenuButtonPainter.clearStaticReferences(0);
          UnderlinedLinkPainter.resetStaticState(-115);
          BeveledTextWidget.clearStaticReferences(-1);
          PasswordFieldPainter.clearStaticReferences((byte) 15);
          CheckboxPainter.clearStaticReferences(256);
          AlphaWidgetContainer.clearDeclaredStaticReferences(8443);
          SocialContactEntry.resetStaticState(-121);
          PlayerStatsRequest.clearDeclaredStaticReferences(49);
          ArchiveLoadStage.clearStaticReferences(10);
          AccountRequestState.clearStaticReferences(true);
          AccountServiceResult.clearStaticReferences(50);
          EmailAvailabilityQuery.clearStaticReferences((byte) 85);
          GameConnectionPhase.clearStaticReferences(55);
          DelayedIncomingPacket.clearDeclaredStaticReferences(-19931);
          DialogMessagePane.clearStaticReferences(false);
          AccountIdCredentials.clearAccountIdSupportReferences((byte) -77);
          AlternateAccountIdCredentials.clearStaticReferences((byte) -57);
          TextAccountCredentials.clearStaticReferences((byte) 117);
          ProgressMarkerRequest.clearStaticReferences((byte) -85);
          PendingGameProgressWrite.clearStaticReferences(false);
          FullscreenNoticeType.clearStaticReferences((byte) 0);
          RasterStateSnapshot.clearRasterSnapshotStatics(-51);
          PendingIntegerRecordWrite.clearMusicAndLayoutReferences((byte) -47);
          BytePayloadReadRequest.clearTitleMusicReference(true);
          BytePayloadRequest.clearDeclaredStaticReferences(8134);
          WidgetAppearanceState.clearStaticReferences((byte) -105);
          TextLineMetrics.clearStaticReferences(true);
          AccountNameAvailabilityValidator.clearValidatorStatics(-17202);
          PasswordValidator.clearDeclaredStaticReferences(0);
          EmailFormatValidator.clearDeclaredStaticReferences(98);
          ConfirmedEmailAvailabilityValidator.clearDeclaredStaticReferences(-28970);
          AgeValidator.clearStaticReferences((byte) -107);
          MatchingFieldValidator.resetStaticState(10396);
          AccountNameEncodingAndStartupState.clearStaticReferences((byte) 122);
          TextHotspotBounds.clearDeclaredStaticReferences(0);
          DebouncedFieldValidator.clearStaticReferences(-122);
          this.field_u = null;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "MonkeyPuzzle2.JA(" + param0 + ')');
        }
    }

    final void renderClientFrame(int param0) {
        Object stackIn_5_0 = null;
        Object stackIn_14_0 = null;
        int stackIn_14_1 = 0;
        boolean stackIn_15_2 = false;
        int stackIn_50_0 = 0;
        boolean stackIn_51_1 = false;
        RuntimeException decompiledCaughtException = null;
        Object var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        Object var5 = null;
        var4 = field_F ? 1 : 0;
        try {
          if (null == AwtRasterBuffer.field_f) {
            stackIn_5_0 = IntHashTable.field_e;
          } else {
            stackIn_5_0 = AwtRasterBuffer.field_f;
          }
          var5 = stackIn_5_0;
          var2 = var5;
          if (param0 != -25976) {
            field_A = (PacketBuffer) null;
          }
          if (UnderlinedLinkPainter.field_d) {
            if (!WeightedObjectCache.field_h) {
              return;
            }
          } else {
            if (TextFieldValidator.shouldDrawStartupFrame(109)) {
              stackIn_14_0 = var5;
              stackIn_14_1 = 44;
              if (AwtRasterBuffer.field_f == null) {
                stackIn_15_2 = AchievementNoticeAndErrorSupport.field_a;
              } else {
                stackIn_15_2 = true;
              }
              PacketBuffer.drawStartupAndLoginFrame((java.awt.Canvas) (stackIn_14_0), stackIn_14_1, stackIn_15_2);
              return;
            }
            if (!WeightedObjectCache.field_h) {
              LoginPanel.drawAccountProgressToCanvas((java.awt.Canvas) (var5), (byte) -128);
              return;
            }
            if (!this.isGameplaySessionReady(0)) {
              ResourceArchive.setLoadingStatus(EmailAvailabilityQuery.field_f, -24119, 100.0f);
              LoginPanel.drawAccountProgressToCanvas((java.awt.Canvas) (var5), (byte) -111);
              return;
            }
          }
          boolean decompiledFrameRemainder0 = true;
          if (Bzip2State.field_f != MouseInputHandler.field_b && (-1 == MouseInputHandler.field_b ||
            Bzip2State.field_f == -1)) {
            if (MouseInputHandler.field_b != -1) {
              ProxyAuthenticationRequiredException.field_d[MouseInputHandler.field_b].drawMenuPage((byte) 124);
            } else {
              if (-1 != Bzip2State.field_f) {
                ProxyAuthenticationRequiredException.field_d[Bzip2State.field_f].drawMenuPage((byte) 125);
              }
            }
            ArrayBlockSupport.copyIntRange(SoftwareRasterizer.field_i, 0, GuestPlayConfirmationForm.field_H.field_s, 0, 307200);
            DebouncedFieldValidator.field_f.drawGameplayScene(-76);
            EmailFormatValidator.drawBackgroundTileReveal(PreviousPageTextSupport.field_b, (byte) 123, GuestPlayConfirmationForm.field_H);
            decompiledFrameRemainder0 = false;
          }
          else {
            if (DistortionFalloffTables.field_f) {
              IntroAndAchievementSupport.drawAnimatedTitleScene((byte) 117);
            } else {
              if (MouseInputHandler.field_b != -1) {
                ProxyAuthenticationRequiredException.field_d[MouseInputHandler.field_b].drawMenuPage((byte) 122);
              } else {
                DebouncedFieldValidator.field_f.drawGameplayScene(-106);
              }
            }
          }
          if (ResourceArchive.isMessageDialogActive(false)) {
            CanvasInputAndNoticeSupport.configureNoticePanelFrame(15, NodeHashTableIterator.field_e, 15, -3);
          } else {
            if (FullscreenNoticeType.refreshConnectionLostTimeout((byte) 90)) {
              stackIn_50_0 = param0 + 25905;
              if (null != AwtRasterBuffer.field_f) {
                stackIn_51_1 = true;
              } else {
                stackIn_51_1 = AchievementNoticeAndErrorSupport.field_a;
              }
              GamePacketBuffer.drawDimmedAccountDialogBackdrop(stackIn_50_0, stackIn_51_1);
            }
          }
          if (ArchiveShutdownAndResponseSupport.field_e != 0) {
            var3 = 256 * PreviousPageTextSupport.field_b / 25;
            if (0 < var3) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_h, SoftwareRasterizer.field_g, 0, var3);
            }
          }
          RasterCanvasAndPointerSupport.drawRasterToCanvas(0, (byte) 16, 0, (java.awt.Canvas) (var5));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var2_ref), "MonkeyPuzzle2.HA(" + param0 + ')');
        }
    }

    final void updateClient(int param0) {
        boolean discarded$0 = false;
        int stackIn_9_1 = 0;
        boolean stackIn_10_2 = false;
        boolean stackIn_33_0 = false;
        int stackIn_60_0 = 0;
        boolean stackIn_61_1 = false;
        boolean stackIn_88_0 = false;
        boolean stackIn_130_0 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var3 = field_F ? 1 : 0;
        try {
          SessionAndAudioSupport.serviceAudioAndPruneStreams(false);
          if (AwtRasterBuffer.field_f != null &&
            AwtRasterBuffer.field_f.focusLost) {
            SocialContactEntry.exitFullscreen(3591);
            NameSuggestionsPanel.configureActiveClientNotice(param0 - 15241);
          }
          stackIn_9_1 = 99;
          stackIn_10_2 = (null != AwtRasterBuffer.field_f);
          this.serviceFramework((byte) stackIn_9_1, stackIn_10_2);
          if (BoundedRandomAccessFile.field_d) {
            this.openGameplayResourceArchives((byte) -32);
            BoundedRandomAccessFile.field_d = false;
          }
          if (TextFieldValidator.shouldDrawStartupFrame(-26)) {
            this.updateLoginFlow(250);
            if (TextFieldValidator.shouldDrawStartupFrame(-76)) {
              if (ValidationStatusWidget.isGameViewReady(false)) {
                discarded$0 = this.pollGameplayAssetLoading((byte) 36, false);
              }
              return;
            }
          }
          boolean decompiledFrameRemainder1 = true;
          if (!WeightedObjectCache.field_h) {
            CacheValueEntry.pollAccountDialogInput(-21342, DirectByteStorage.field_d);
            WeightedObjectCache.field_h = this.pollGameplayAssetLoading((byte) 36, true);
          } else {
            if (this.isGameplaySessionReady(param0 ^ 15245)) {
              if (MouseAndClearanceState.pollConnectionLostState((byte) 25) &&
                !ResourceArchive.isMessageDialogActive(false)) {
                stackIn_33_0 = (null != AwtRasterBuffer.field_f);
                var2_int = PcmOutputWorker.pollAccountMenuActions(stackIn_33_0, -32323, (NetworkGameClient) (this));
                if (var2_int == 2364824) {
                  DirectByteStorage.setFallbackPointerActionOnGuardMismatch(-18753);
                } else {
                  if ((var2_int == 1 ||
                    var2_int == 2)) {
                    if (AwtRasterBuffer.field_f != null) {
                      ValidationStatusIcon.detachCanvasInputListeners(AwtRasterBuffer.field_f, (byte) 47);
                      AwtRasterBuffer.field_f.exitFullscreen((byte) -107, TextAccountCredentials.field_k);
                      AwtRasterBuffer.field_f = null;
                    }
                    if ((var2_int == 2)) {
                      MenuButtonPainter.openQuitPage(true, WidgetStyleProperties.getActiveApplet(false));
                    }
                  }
                }
                decompiledFrameRemainder1 = false;
              }
              else {
                if (ArchiveShutdownAndResponseSupport.field_e == 0) {
                  boolean decompiledFrameRemainder0 = true;
                  if (MouseInputHandler.field_b != Bzip2State.field_f && (MouseInputHandler.field_b == -1 ||
                    Bzip2State.field_f == -1)) {
                    if (-1 == Bzip2State.field_f) {
                      if (PreviousPageTextSupport.field_b == 50) {
                        AccountServiceResult.playSoundEffect((byte) -28, AchievementNoticeAndErrorSupport.field_h[13]);
                      }
                      PreviousPageTextSupport.field_b = PreviousPageTextSupport.field_b - 1;
                      if ((PreviousPageTextSupport.field_b == 0)) {
                        PreviousPageTextSupport.field_b = 0;
                        MouseInputHandler.field_b = Bzip2State.field_f;
                      }
                    } else {
                      if (PreviousPageTextSupport.field_b == 0) {
                        AccountServiceResult.playSoundEffect((byte) 119, AchievementNoticeAndErrorSupport.field_h[12]);
                      }
                      PreviousPageTextSupport.field_b = PreviousPageTextSupport.field_b + 1;
                      if ((PreviousPageTextSupport.field_b == 50)) {
                        if (MouseInputHandler.field_b == 2) {
                          FullscreenStatusDialog.field_S = null;
                        }
                        MouseInputHandler.field_b = Bzip2State.field_f;
                        if ((MouseInputHandler.field_b == 2 ||
                          MouseInputHandler.field_b == 6 ||
                          MouseInputHandler.field_b == 10)) {
                          PendingGameProgressWrite.field_g = 0;
                        }
                      }
                    }
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    if (DistortionFalloffTables.field_f) {
                      stackIn_88_0 = !(QuickChatPhraseDefinition.tickTitleIntroUntilFinished((byte) 124));
                      DistortionFalloffTables.field_f = stackIn_88_0;
                      if (!DistortionFalloffTables.field_f) {
                        TextHotspotBounds.playTrackerMusicImmediately(50, BytePayloadReadRequest.field_e);
                      }
                    } else {
                      if (!ResourceArchive.isMessageDialogActive(false) &&
                        !MouseAndClearanceState.pollConnectionLostState((byte) -126)) {
                        if (MouseInputHandler.field_b != -1) {
                          ProxyAuthenticationRequiredException.field_d[MouseInputHandler.field_b].tickMenuPage(-23);
                        } else {
                          DebouncedFieldValidator.field_f.tickGameplay((byte) 85);
                        }
                      }
                    }
                  }
                  if (!DistortionFalloffTables.field_f && (-1 != MouseInputHandler.field_b ||
                    Bzip2State.field_f != -1)) {
                    MenuAndReconnectSupport.tickMenuAnimation(param0 ^ 15323);
                  }
                } else {
                  if (ArchiveShutdownAndResponseSupport.field_e == 1) {
                    PreviousPageTextSupport.field_b = PreviousPageTextSupport.field_b + 1;
                    if (PreviousPageTextSupport.field_b == 25) {
                      if (ResourceArchive.isMessageDialogActive(false)) {
                        PasswordValidator.transitionFromGuestPlayToLogin(param0 ^ -15328);
                      } else {
                        DialogMessagePane.openLoginFromGuestPlayWithAccountOption(false);
                      }
                      ArchiveShutdownAndResponseSupport.field_e = 2;
                    }
                  } else {
                    if (ArchiveShutdownAndResponseSupport.field_e == 2) {
                      if (GameMenuAndGuestPlaySupport.isGuestPlay(false)) {
                        MouseInputHandler.field_b = HighscoreSubmissionAndStartupSupport.field_c;
                      } else {
                        IntrusiveNodeHashTable.requestProgressMarkersIfNeeded(false);
                        if (null != DebouncedFieldValidator.field_f) {
                          DebouncedFieldValidator.field_f.submitScoreIfEligible((byte) 4);
                        }
                        stackIn_60_0 = 44;
                        stackIn_61_1 = !(CanvasInputAndNoticeSupport.field_c <= 0);
                        RichTextLayout.configureMenuActionIdsWithIntGuard(stackIn_60_0, stackIn_61_1);
                        ProxyAuthenticationRequiredException.field_d[1] = new GameMenuPage(1);
                        MouseInputHandler.field_b = ArchiveRetryAndInputState.field_c;
                        BytePayloadReadRequest.setMenuPageDefaultAction((byte) -101, MouseInputHandler.field_b);
                        if (ResourceArchive.isMessageDialogActive(false)) {
                          AlphaWidgetContainer.configureGameNoticeDisplay((byte) 122, false);
                        }
                      }
                      ArchiveShutdownAndResponseSupport.field_e = 3;
                      Bzip2State.field_f = MouseInputHandler.field_b;
                    } else {
                      PreviousPageTextSupport.field_b = PreviousPageTextSupport.field_b - 1;
                      if (PreviousPageTextSupport.field_b == 0) {
                        ArchiveShutdownAndResponseSupport.field_e = 0;
                      }
                    }
                  }
                }
              }
            } else {
              IntrusiveNodeHashTable.requestProgressMarkersIfNeeded(false);
              IntrusiveDeque.updateAchievementUiAndSyncProgress(false, 31645);
              if (this.isGameplaySessionReady(0) &&
                FrameTimer.field_b <= 0) {
                if (ArchiveRetryAndInputState.field_c == 6) {
                  ArchiveRetryAndInputState.field_c = 2;
                } else {
                  if (ArchiveRetryAndInputState.field_c == 10) {
                    ArchiveRetryAndInputState.field_c = 0;
                  }
                }
              }
            }
          }
          stackIn_130_0 = (MouseInputHandler.field_b == 6) || (MouseInputHandler.field_b == 10);
          IntrusiveDeque.updateAchievementUiAndSyncProgress(stackIn_130_0, 31645);
          if (ResourceArchive.isMessageDialogActive(false)) {
            var2_intLifetime1 = NoticeAndStartupArtwork.pollClientNoticeAction(5);
            if (var2_intLifetime1 == 2) {
              SocialContactEntry.exitFullscreen(3591);
            } else {
              if (var2_intLifetime1 == 3) {
                AlphaWidgetContainer.configureGameNoticeDisplay((byte) 122, true);
              } else {
                if (var2_intLifetime1 == 4) {
                  ClientNoticeAndMenuTransitions.beginMenuPageTransition(0, 0, 0);
                }
              }
            }
            if (!ResourceArchive.isMessageDialogActive(false)) {
              ProxyAuthenticationRequiredException.field_d[MouseInputHandler.field_b].updatePointerSelection(true, false);
            }
          }
          if (param0 != 15245) {
            field_E = (String) null;
          }
          while (ValidationStatusIcon.pollIncomingGamePacket(GameMenuAndGuestPlaySupport.field_c, (byte) 125)) {
            this.dispatchCommonPacket(-28710);
          }
          SocketConnector.flushGamePackets((byte) -71, 0);
          if (SessionAndAudioSupport.isOnlineGameSessionActive(true)) {
            var2_intLifetime2 = this.reconnectAndResendRequests(param0 ^ 15246);
            if (2 == var2_intLifetime2) {
              ProgressMessageDialog.showConnectionLostNotice(8, 126, 8, BoundedRandomAccessFile.field_e.field_j, (Sprite[]) null, (Sprite[]) null, 2, 320, BoundedRandomAccessFile.field_e.field_j + BoundedRandomAccessFile.field_e.field_D, 240, BoundedRandomAccessFile.field_e);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var2), "MonkeyPuzzle2.NA(" + param0 + ')');
        }
    }

    private final void openGameplayResourceArchives(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != BufferedRandomAccessFile.field_j) {
            ModalDialog.loadLocalizedGameText(-9585, BufferedRandomAccessFile.field_j);
            BufferedRandomAccessFile.field_j = null;
            ViewportSizingController.resetFrameTiming((byte) 103);
          }
          ActiveSoundEffect.field_k = IsaacRandom.openCachedArchiveById(-92, 1);
          HighscoreAndMeshSupport.field_a = IsaacRandom.openCachedArchiveById(-106, 2);
          CheckboxPainter.field_d = IsaacRandom.openCachedArchiveById(-89, 3);
          if (param0 != -32) {
            field_C = (GameConnectionPhase) null;
          }
          RiverAssetsAndShutdownSupport.field_b = IsaacRandom.openCachedArchiveById(param0 - 92, 5);
          PasswordValidator.field_p = TextLineMetrics.openConfiguredResourceArchive(false, true, param0 + 13303, 6, false);
          ProgressMessageDialog.field_fb = IsaacRandom.openCachedArchiveById(-117, 7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var2), "MonkeyPuzzle2.RA(" + param0 + ')');
        }
    }

    private final boolean isGameplaySessionReady(int param0) {
        boolean stackIn_8_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0 != 0) {
            this.clearClientResources((byte) -92);
          }
          stackIn_8_0 = (ProgressMarkerRequest.field_i) || (GameMenuAndGuestPlaySupport.isGuestPlay(false));
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var2), "MonkeyPuzzle2.TA(" + param0 + ')');
        }
    }

    private final boolean pollGameplayAssetLoading(byte param0, boolean param1) {
        int var3_int = 0;
        int stackIn_69_0 = 0;
        boolean stackIn_70_1 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var4 = 0;
        var4 = field_F ? 1 : 0;
        try {
          boolean decompiledFrameRemainder0 = true;
          if (null != HighscoreAndMeshSupport.field_a) {
            if (HighscoreAndMeshSupport.field_a.ensureIndexLoaded(-94) &&
              HighscoreAndMeshSupport.field_a.tryLoadAllGroups(0)) {
              if (CheckboxPainter.field_d.ensureIndexLoaded(param0 - 121) &&
                CheckboxPainter.field_d.tryLoadAllGroups(param0 ^ 36)) {
                if (RiverAssetsAndShutdownSupport.field_b.ensureIndexLoaded(param0 ^ -77) &&
                  RiverAssetsAndShutdownSupport.field_b.tryLoadAllGroups(0)) {
                  if (ActiveSoundEffect.field_k.ensureIndexLoaded(85) &&
                    ActiveSoundEffect.field_k.tryLoadAllGroups(param0 ^ 36)) {
                    if (ProgressMessageDialog.field_fb.ensureIndexLoaded(param0 - 126) &&
                      ProgressMessageDialog.field_fb.tryLoadAllGroups(0)) {
                      if (PasswordValidator.field_p.ensureIndexLoaded(65) &&
                        PasswordValidator.field_p.tryLoadAllGroups(0)) {
                        if (TextFieldValidator.field_j.ensureIndexLoaded(123) &&
                          TextFieldValidator.field_j.tryLoadGroupByName(0, "basic")) {
                          if (TextFieldValidator.field_j.ensureIndexLoaded(param0 ^ -117) &&
                            TextFieldValidator.field_j.tryLoadGroupByName(0, "kartika13")) {
                            if ((GameAssetsAndSpriteSupport.field_a.ensureIndexLoaded(param0 - 59) &&
                              GameAssetsAndSpriteSupport.field_a.tryLoadGroupByName(0, "kartika13")) &&
                              (decompiledFrameRemainder0 = !(param1))) {
                              ResourceArchive.setLoadingStatus(LoginDialogAndPreviewState.field_a, -24119, 65.0f);
                              return false;
                            }
                            if (decompiledFrameRemainder0) {
                              ResourceArchive.setLoadingStatus(KeyboardInputHandler.formatArchiveGroupLoadingProgress(TextFieldValidator.field_j, "basic", LogoMeshMaterial.field_a, 1, MenuAndReconnectSupport.field_i), -24119, 59.0f);
                              return false;
                            }
                          }
                          if (decompiledFrameRemainder0) {
                            ResourceArchive.setLoadingStatus(KeyboardInputHandler.formatArchiveGroupLoadingProgress(TextFieldValidator.field_j, "basic", LogoMeshMaterial.field_a, param0 - 35, MenuAndReconnectSupport.field_i), -24119, 58.0f);
                            return false;
                          }
                        }
                        if (decompiledFrameRemainder0) {
                          ResourceArchive.setLoadingStatus(KeyboardInputHandler.formatArchiveGroupLoadingProgress(TextFieldValidator.field_j, "basic", LogoMeshMaterial.field_a, 1, MenuAndReconnectSupport.field_i), -24119, 56.0f);
                          return false;
                        }
                      }
                      if (decompiledFrameRemainder0) {
                        ResourceArchive.setLoadingStatus(KeyboardInputHandler.formatArchiveGroupLoadingProgress(ActiveSoundEffect.field_k, "", PacketBuffer.field_f, param0 ^ 37, TutorialAndRasterBlendSupport.field_a), param0 - 24155, 55.0f);
                        return false;
                      }
                    }
                    if (decompiledFrameRemainder0) {
                      ResourceArchive.setLoadingStatus(KeyboardInputHandler.formatArchiveGroupLoadingProgress(ProgressMessageDialog.field_fb, "", MouseAndClearanceState.field_e, 1, DiskCacheWorker.field_b), param0 - 24155, 51.0f);
                      return false;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    ResourceArchive.setLoadingStatus(KeyboardInputHandler.formatArchiveGroupLoadingProgress(ActiveSoundEffect.field_k, "", LogoMeshMaterial.field_a, 1, MenuAndReconnectSupport.field_i), param0 - 24155, 50.0f);
                    return false;
                  }
                }
                if (decompiledFrameRemainder0) {
                  ResourceArchive.setLoadingStatus(KeyboardInputHandler.formatArchiveGroupLoadingProgress(RiverAssetsAndShutdownSupport.field_b, "", RasterCanvasAndPointerSupport.field_a, 1, NodeHashTableIterator.field_a), -24119, 35.0f);
                  return false;
                }
              }
              if (decompiledFrameRemainder0) {
                ResourceArchive.setLoadingStatus(KeyboardInputHandler.formatArchiveGroupLoadingProgress(CheckboxPainter.field_d, "", ClientNoticeTextResources.field_b, 1, ButtonWidget.field_y), -24119, 25.0f);
                return false;
              }
            }
            if (decompiledFrameRemainder0) {
              ResourceArchive.setLoadingStatus(KeyboardInputHandler.formatArchiveGroupLoadingProgress(HighscoreAndMeshSupport.field_a, "", ClientNoticeTextResources.field_b, 1, ButtonWidget.field_y), param0 ^ -24083, 15.0f);
              return false;
            }
          }
          if (RiverAssetsAndShutdownSupport.field_b != null &&
            null != HighscoreAndMeshSupport.field_a &&
            null != CheckboxPainter.field_d) {
            AchievementNotificationEntry.resetDialogsForLoading(param0 - 36);
            ResourceArchive.setLoadingStatus(LoginDialogAndPreviewState.field_a, -24119, 65.0f);
            this.renderClientFrame(-25976);
            GameAssetsAndSpriteSupport.loadGameAudioAssets(RiverAssetsAndShutdownSupport.field_b, 0, HighscoreAndMeshSupport.field_a, CheckboxPainter.field_d);
            RiverAssetsAndShutdownSupport.field_b = null;
            CheckboxPainter.field_d = null;
            HighscoreAndMeshSupport.field_a = null;
            ViewportSizingController.resetFrameTiming((byte) 125);
            return false;
          }
          if (null != ActiveSoundEffect.field_k &&
            ProgressMessageDialog.field_fb != null) {
            ResourceArchive.setLoadingStatus(IntegerRecordResponseSupport.field_a, -24119, 75.0f);
            this.renderClientFrame(param0 ^ -25940);
            ModelMesh.loadGameplayArt(ProgressMessageDialog.field_fb, TextFieldValidator.field_j, GameAssetsAndSpriteSupport.field_a, ActiveSoundEffect.field_k, 0);
            ProgressMessageDialog.field_fb = null;
            ActiveSoundEffect.field_k = null;
            ViewportSizingController.resetFrameTiming((byte) 101);
            return false;
          }
          if (PasswordValidator.field_p != null) {
            ResourceArchive.setLoadingStatus(AccountNameAndNoticeHitTesting.field_b, param0 - 24155, 90.0f);
            this.renderClientFrame(-25976);
            LevelArchiveAndAudioSupport.initializeLevelArchive((byte) -121, PasswordValidator.field_p);
            PasswordValidator.field_p = null;
            ViewportSizingController.resetFrameTiming((byte) 109);
            return false;
          }
          GameMenuAndGuestPlaySupport.initializeMenuLabels(-29387);
          CircularSelectorPainter.initializeMenuPageLayouts((byte) 80);
          stackIn_69_0 = 119;
          stackIn_70_1 = !(CanvasInputAndNoticeSupport.field_c <= 0);
          RichTextLayout.configureMenuActionIdsWithIntGuard(stackIn_69_0, stackIn_70_1);
          if (param0 != 36) {
            field_D = (GamePacketBuffer) null;
          }
          for (var3_int = 0; var3_int < 11; var3_int++) {
            ProxyAuthenticationRequiredException.field_d[var3_int] = new GameMenuPage(var3_int);
          }
          MouseInputHandler.field_b = 0;
          KeyboardInputHandler.setTargetFrameRate(50, true);
          RichTextWidget.initializeIntroPieces((byte) 60);
          VineParticle.buildTutorialHintSprites(-106);
          ClientNoticeAndMenuTransitions.allocateAchievementPanelBuffers((byte) -31);
          if (!GameMenuAndGuestPlaySupport.isGuestPlay(false)) {
            FullscreenStatusDialog.field_S = PcmResampler.getOrRequestHighscoreTable(41, 10, 3, 1, -46);
            IntrusiveNodeHashTable.requestProgressMarkersIfNeeded(false);
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var3), "MonkeyPuzzle2.SA(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearGameStaticReferences(byte param0) {
        try {
          field_A = null;
          field_D = null;
          if (param0 > -124) {
            field_D = (GamePacketBuffer) null;
          }
          field_E = null;
          field_C = null;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "MonkeyPuzzle2.QA(" + param0 + ')');
        }
    }

    static {
        field_C = new GameConnectionPhase();
    }
}
