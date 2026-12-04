/*
 * Decompiled by CFR-JS 0.4.0.
 */
public final class Vertigo2 extends GameShell {
    static ConnectionPhase field_E;
    static int[][] field_J;
    static String[] field_H;
    static String field_K;
    static String field_D;
    static String[] field_I;
    static String field_F;
    static ArgbSprite field_C;
    static UiPanel field_M;
    static String[] field_G;
    public static boolean field_L;

    private final void initializeTimeAttackLevelList(int param0) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = field_L ? 1 : 0;
        try {
          if (param0 != 50) {
            return;
          }
          CanvasInputAndMusicPatchSupport.field_d = new LevelSelectionList(40, 100, 260, 300, DefaultTextWidgetRenderer.field_s, RectangleTexturePrimitive.field_h, IntrusiveNode.field_m, ArchiveTextureSource.field_d, SpriteOffsetsAndLobbyNotice.field_c);
          CanvasInputAndMusicPatchSupport.field_d.field_K = ViewportSizingController.field_a;
          CanvasInputAndMusicPatchSupport.field_d.field_J = 0;
          CanvasInputAndMusicPatchSupport.field_d.field_F = 16777215;
          CanvasInputAndMusicPatchSupport.field_d.field_y = new boolean[50];
          CanvasInputAndMusicPatchSupport.field_d.field_m = 5921370;
          CanvasInputAndMusicPatchSupport.field_d.field_P = 16777215;
          CanvasInputAndMusicPatchSupport.field_d.field_x = 15637810;
          CanvasInputAndMusicPatchSupport.field_d.field_k = new String[50];
          CanvasInputAndMusicPatchSupport.field_d.field_I = 16777215;
          for (var2_int = 0; var2_int < CanvasInputAndMusicPatchSupport.field_d.field_k.length; var2_int++) {
            CanvasInputAndMusicPatchSupport.field_d.field_k[var2_int] = Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(1 + var2_int)}, ClientException.field_b, 103);
          }
          CanvasInputAndMusicPatchSupport.field_d.field_u = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "Vertigo2.F(" + param0 + ')');
        }
    }

    final void updateClient(int param0) {
        boolean discarded$0 = false;
        int var12_int = 0;
        boolean stackIn_8_1 = false;
        boolean stackIn_37_1 = false;
        int stackIn_125_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        Object var3_ref = null;
        int var4 = 0;
        IncomingPlayerInputBatch var4_ref_pp = null;
        int var5 = 0;
        int var6 = 0;
        Object var7 = null;
        int var7_int = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        String[] var11 = null;
        GameplayScreen var12 = null;
        int var13 = 0;
        int var14 = 0;
        LevelScoreSubmission var15 = null;
        Object var16 = null;
        CampaignProgressUpdate var16_ref = null;
        int var3Lifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var5Lifetime1;
        int var6Lifetime1;
        int var3Lifetime1Lifetime1;
        int var3Lifetime1Lifetime2;
        int var3Lifetime1Lifetime3;
        var16 = null;
        var14 = field_L ? 1 : 0;
        try {
          TextureDrawingPrimitive.getKeyboardIdleTicks((byte) 29);
          AccountRegistrationPanel.field_M = PlayerAvatarRenderer.getMouseIdleTicks((byte) 119);
          ArrayWidgetContainer.serviceClientAudio(0);
          var2_int = -90 % ((-13 - param0) / 47);
          if (CellularNoiseTextureFilter.field_L != null &&
            CellularNoiseTextureFilter.field_L.field_e) {
            FullscreenAndNameEntrySupport.leaveAlternateDisplayFrame((byte) 126);
            DelegatingCanvas.showFullscreenFocusProblemNotice(96);
          }
          stackIn_8_1 = (CellularNoiseTextureFilter.field_L != null);
          this.serviceFramework(stackIn_8_1, -6);
          if (QuickChatAndRotationSupport.field_c) {
            this.requestStartupResourceArchives((byte) 123);
            QuickChatAndRotationSupport.field_c = false;
          }
          ProxyAuthenticationRequiredException.field_f = ProxyAuthenticationRequiredException.field_f + 1;
          if (FullscreenAndNameEntrySupport.shouldShowStartupScreen(-109)) {
            this.updateLoginFlow(-105);
            if (FullscreenAndNameEntrySupport.shouldShowStartupScreen(-1)) {
              if (ArchiveNetworkClient.isClientStartupReady((byte) -94)) {
                discarded$0 = this.advanceGameResourceLoading(16777215, false);
              }
              return;
            }
          }
          if (!ProxyAuthenticationRequiredException.field_a) {
            UiWidget.pollLoginPanelInput((byte) -107, QuickChatCategoryArchive.field_h);
            if (this.advanceGameResourceLoading(16777215, true)) {
              ProxyAuthenticationRequiredException.field_a = true;
            }
          } else {
            if (!SpriteState.isClientStartupReady(11)) {
              DiskCacheWorker.pollCampaignProgressAndLevelUnlocks((byte) 44);
            } else {
              if (!FractalNoiseTextureFilter.isAccountCreationPromptActive(114)) {
                if (!IntHashTable.scheduleLoginRetry(0)) {
                  if (!DialogMessagePane.isAccountNoticeVisible((byte) 99)) {
                    this.updateGameSessionAndMenus(false, -97);
                  } else {
                    if (DiskCacheWorker.field_a != DiskCacheWorker.field_f) {
                      this.updateGameSessionAndMenus(false, -104);
                    } else {
                      var3 = Vertigo2.pollNoticeMenuSelection((byte) -78);
                      if (var3 == 1) {
                        MultiplayerStatusMessages.field_h = true;
                        StartupProgressAndChatButton.setStartupProgress((byte) -71, ReflectionCheckRequest.field_x, 0);
                      }
                      this.updateGameSessionAndMenus(true, -110);
                    }
                  }
                } else {
                  stackIn_37_1 = (CellularNoiseTextureFilter.field_L != null);
                  var3 = this.pollAccountUiActions(stackIn_37_1, 125);
                  if (var3 == 1 ||
                    var3 == 2) {
                    if (null != CellularNoiseTextureFilter.field_L) {
                      FullscreenAndNameEntrySupport.leaveAlternateDisplayFrame((byte) 127);
                    }
                    if (var3 == 2) {
                      MedalTimeAndNameStatus.openQuitPage((java.applet.Applet) (this), -85);
                    }
                  }
                  this.updateGameSessionAndMenus(true, -107);
                }
              } else {
                if (DiskCacheWorker.field_a != DiskCacheWorker.field_f) {
                  this.updateGameSessionAndMenus(false, -111);
                } else {
                  var3 = ValidationStatusIcon.pollGameNoticeMenuAction((byte) -116);
                  if (var3 != 2) {
                    if (var3 == 3) {
                      SocketConnector.requestGameFullscreen(9790, true);
                    } else {
                      if (var3 == 4) {
                        TickMarkSliderStyle.field_d = true;
                        StartupProgressAndChatButton.setStartupProgress((byte) -65, LoginPanel.field_I, 0);
                      }
                    }
                  } else {
                    FullscreenAndNameEntrySupport.leaveAlternateDisplayFrame((byte) 125);
                  }
                  this.updateGameSessionAndMenus(true, -93);
                }
              }
            }
          }
          if (!QuickChatMenuBuilder.isGuestMode(49)) {
            while (true) {
              var16_ref = (CampaignProgressUpdate) (ProgressDialog.field_eb.removeLast((byte) -43));
              if (var16_ref != null) {
                DebouncedFieldValidator.storeAndSubmitCampaignProgress(4, var16_ref, 4);
                continue;
              }
              break;
            }
            while (true) {
              var15 = (LevelScoreSubmission) (WidgetWrapper.field_D.removeLast((byte) -43));
              if (var15 == null) {
                break;
              }
              ChatRankAndRasterSupport.storeAndSubmitLevelScore(5, (byte) 44, var15);
            }
          }
          while (true) {
            if (!IncomingGamePacketReader.pollIncomingGamePacket(0, GamePanelPresentation.field_d)) {
              HorizontalGradientTextureFilter.flushGamePacketsAndSendKeepalive(75, 0);
              if (RetryAndFullscreenState.field_o) {
                ModelAnimationPlayer.field_g = 0;
              }
              if (DefaultTextWidgetRenderer.canAttemptLogin((byte) -81)) {
                var3Lifetime1 = this.reconnectAndResendRequests((byte) -127);
                if (var3Lifetime1 == 0 ||
                  var3Lifetime1 == 1) {
                  GameTextAndContactActions.resetReflectionCheckQueue(true);
                  if (1 == var3Lifetime1) {
                    FlipTextureFilter.field_C = true;
                    ProxyAuthenticationRequiredException.field_b = true;
                  } else {
                    if (NameSuggestionsPanel.field_P) {
                      AnimatedMenuBackdrop.field_c = true;
                      AccountCreationSupport.field_g = true;
                      SpriteSheetDecoder.field_d = false;
                      if (LevelRenderer.field_b) {
                        HuffmanCodec.field_i = AccountPacketAndNumericSupport.field_c;
                        MaskBlendTextureFilter.requestGameMenuTransition((byte) -103, false, LevelRenderer.field_n, 11);
                      } else {
                        MaskBlendTextureFilter.requestGameMenuTransition((byte) 124, false, LevelRenderer.field_n, 0);
                      }
                      FaceNormal.switchActiveGameScreen(7);
                      StatusMessageDialogSupport.field_y[SpriteSheetDecoder.field_b].restoreMenuSelection(-91, false, 0);
                      PacketBuffer.field_q = false;
                      LevelRenderer.field_b = false;
                      NameSuggestionsPanel.field_P = false;
                      HighscoreSummaryRow.dismissChatComposerOnSessionTransition(-115);
                      RasterSpanAndClientResources.dismissTransientChatMenus((byte) -72);
                      LobbyStyleAndMessageResources.clearChatMessageHistory(-5141);
                    }
                    FlipTextureFilter.field_C = false;
                    ProxyAuthenticationRequiredException.field_b = false;
                  }
                }
                var4 = 0;
                if (2 == var3Lifetime1) {
                  var4 = 1;
                }
                if (NameSuggestionsPanel.field_P ||
                  ProxyAuthenticationRequiredException.field_b ||
                  FlipTextureFilter.field_C) {
                  var4 = 1;
                }
                if (!DefaultTextWidgetRenderer.canAttemptLogin((byte) -81)) {
                  var4 = 0;
                }
                if (var4 != 0) {
                  DomainValidationStatus.beginConnectionRecovery(10);
                }
              }
              return;
            }
            if (SpriteSheetDecoder.field_f == 69) {
              if (SocketConnector.field_c == null) {
                SocketConnector.field_c = new short[50];
              }
              for (var3Lifetime1Lifetime1 = 0; var3Lifetime1Lifetime1 < 50; var3Lifetime1Lifetime1++) {
                SocketConnector.field_c[var3Lifetime1Lifetime1] = (short)SoundCache.field_f.readUnsignedShort((byte) -11);
                if (0 == SocketConnector.field_c[var3Lifetime1Lifetime1]) {
                  SocketConnector.field_c[var3Lifetime1Lifetime1] = (short)30000;
                }
              }
              continue;
            }
            if (9 == SpriteSheetDecoder.field_f) {
              FaceNormal.switchActiveGameScreen(7);
              ProxyAuthenticationRequiredException.field_b = false;
              LevelRenderer.field_n = 11;
              FlipTextureFilter.field_C = false;
              ProxyAuthenticationRequiredException.field_b = false;
              HuffmanCodec.field_i = SoundCache.field_f.readString(128);
              continue;
            }
            if (SpriteSheetDecoder.field_f == 14) {
              FaceNormal.switchActiveGameScreen(7);
              InvertTextureFilter.initializeLobbyCollections(ContactNamePrompt.getCurrentRoomPlayerRows((byte) 114), 3, 150, 1024, GrowableIntArray.getLobbyRoomListContent(-1087), TileTextureFilter.field_A, StartupProgressTracker.getLobbyPlayerListContent(true), AccountPacketAndNumericSupport.roundUpPowerOfTwo(2000, 70), 113, AccountPacketAndNumericSupport.roundUpPowerOfTwo(8, 72));
              RasterTextOverlay.initializeSocialListContainers(-122, SecondaryNodeDequeIterator.getFriendsListRowsWidget(true), IncomingPlayerInputBatch.getIgnoreListRowsWidget(12));
              ProxyAuthenticationRequiredException.field_b = false;
              NameSuggestionsPanel.field_P = true;
              LevelRenderer.field_n = -2;
              continue;
            }
            if (SpriteSheetDecoder.field_f == 15) {
              if (NameSuggestionsPanel.field_P) {
                FaceNormal.switchActiveGameScreen(7);
                RasterSpanAndClientResources.dismissTransientChatMenus((byte) -128);
                LobbyStyleAndMessageResources.clearChatMessageHistory(-5141);
                LevelRenderer.field_b = false;
                PacketBuffer.field_q = false;
                LevelRenderer.field_n = 0;
                NameSuggestionsPanel.field_P = false;
                SpriteSheetDecoder.field_d = false;
                AccountCreationSupport.field_g = true;
                AnimatedMenuBackdrop.field_c = true;
                HighscoreSummaryRow.dismissChatComposerOnSessionTransition(-127);
              }
              FlipTextureFilter.field_C = false;
              ProxyAuthenticationRequiredException.field_b = false;
              continue;
            }
            if (SpriteSheetDecoder.field_f == 10 &&
              NameSuggestionsPanel.field_P) {
              LoginMethodPreference.readLobbyStateUpdate((byte) -66);
              continue;
            }
            if (SpriteSheetDecoder.field_f == 67) {
              var3Lifetime1Lifetime2 = SoundCache.field_f.readInt(true);
              var3Lifetime1Lifetime2 = var3Lifetime1Lifetime2 & ~TextFieldStyle.field_z;
              if (ResizableModalDialog.field_V) {
                for (var4Lifetime1 = 0; BlastDebrisModel.field_i.length > var4Lifetime1; var4Lifetime1++) {
                  if ((1 << var4Lifetime1 & var3Lifetime1Lifetime2) != 0) {
                    LevelRenderable.field_b.addFirst(new QueuedPlayerSlot(var4Lifetime1), false);
                  }
                }
              }
              TextFieldStyle.field_z = TextFieldStyle.field_z | var3Lifetime1Lifetime2;
              TextureDrawingPrimitive.field_e = TextureDrawingPrimitive.field_e | var3Lifetime1Lifetime2;
              continue;
            }
            if (SpriteSheetDecoder.field_f != 57 &&
              58 != SpriteSheetDecoder.field_f) {
              if (SpriteSheetDecoder.field_f == 59) {
                if (LevelRenderer.field_b ||
                  PacketBuffer.field_q) {
                  FaceNormal.switchActiveGameScreen(7);
                  if (LevelRenderer.field_b) {
                    LobbyAndRasterUtilities.field_d.leaveGameAndSelectResultsScreen(2, false);
                  }
                  AnimatedMenuBackdrop.field_c = true;
                  ModelAnimationPlayer.field_g = 0;
                  RetryAndFullscreenState.field_o = true;
                  SpriteSheetDecoder.field_d = false;
                  PacketBuffer.field_q = false;
                  LevelRenderer.field_n = -2;
                  LevelRenderer.field_b = false;
                  HighscoreSummaryRow.dismissChatComposerOnSessionTransition(-118);
                }
                FlipTextureFilter.field_C = false;
                continue;
              }
              var3_ref = null;
              if (LevelRenderer.field_b) {
                var3_ref = LobbyAndRasterUtilities.field_d;
              } else {
                if (PacketBuffer.field_q) {
                  var3_ref = AccountCreationResultPanel.field_pb;
                }
              }
              if (var3_ref != null) {
                if (SpriteSheetDecoder.field_f == 70) {
                  var4_ref_pp = new IncomingPlayerInputBatch(((GameplayScreen) (var3_ref)).field_D.field_z);
                  var4_ref_pp.decodePlayerInputBatch((byte) -8, ((GameplayScreen) (var3_ref)).field_B, SoundCache.field_f);
                  ((GameplayScreen) (var3_ref)).enqueueMatchInputBatch(10, var4_ref_pp);
                  continue;
                }
                if (SpriteSheetDecoder.field_f == 62) {
                  var4Lifetime2 = SoundCache.field_f.readSignedByte(88);
                  var5 = SoundCache.field_f.readUnsignedByte(-11);
                  var6 = SoundCache.field_f.readUnsignedByte(-11);
                  ((GameplayScreen) (var3_ref)).field_D.finishMatch((byte) 2, var4Lifetime2);
                  ((GameplayScreen) (var3_ref)).field_D.field_g = var6;
                  ((GameplayScreen) (var3_ref)).field_D.field_f = var5;
                  var7 = var3_ref;
                  if (2 != ((GameplayScreen) (var7)).field_D.field_j) {
                    MaskBlendTextureFilter.requestGameMenuTransition((byte) -81, true, LevelRenderer.field_n, 15);
                    continue;
                  }
                  MaskBlendTextureFilter.requestGameMenuTransition((byte) 63, true, LevelRenderer.field_n, 16);
                  continue;
                }
                if (SpriteSheetDecoder.field_f == 63) {
                  ((GameplayScreen) (var3_ref)).field_D.field_d = SoundCache.field_f.readUnsignedByte(-11);
                  if (LobbyAndRasterUtilities.field_d == null) {
                    continue;
                  }
                  UnderlinedLinkStyle.updateDrawOfferActionLabel(10);
                  continue;
                }
                if (SpriteSheetDecoder.field_f == 64) {
                  ((GameplayScreen) (var3_ref)).field_D.field_u = SoundCache.field_f.readUnsignedByte(-11);
                  continue;
                }
                if (SpriteSheetDecoder.field_f == 65) {
                  ((GameplayScreen) (var3_ref)).field_D.field_t = SoundCache.field_f.readUnsignedByte(-11);
                  if (LobbyAndRasterUtilities.field_d == null) {
                    continue;
                  }
                  StatefulWidgetRenderer.updateRematchActionLabel(true);
                  continue;
                }
                if (SpriteSheetDecoder.field_f == 66) {
                  ((GameplayScreen) (var3_ref)).field_h = SoundCache.field_f.readUnsignedByte(-11);
                  if (null == LobbyAndRasterUtilities.field_d) {
                    continue;
                  }
                  StatefulWidgetRenderer.updateRematchActionLabel(true);
                  continue;
                }
              }
              this.dispatchCommonPacket(-109);
              continue;
            }
            FaceNormal.switchActiveGameScreen(7);
            var3Lifetime1Lifetime3 = SoundCache.field_f.readUnsignedByte(-11);
            var4Lifetime3 = SoundCache.field_f.readUnsignedByte(-11);
            var5Lifetime1 = SoundCache.field_f.readUnsignedByte(-11);
            var6Lifetime1 = SoundCache.field_f.readUnsignedByte(-11);
            var7_int = SoundCache.field_f.readUnsignedShort((byte) -11);
            var8 = SoundCache.field_f.readUnsignedShort((byte) -11);
            stackIn_125_0 = (SoundCache.field_f.readUnsignedByte(-11) == 0) ? 0 : 1;
            var9 = stackIn_125_0;
            var10 = -2 + SoundCache.field_f.readUnsignedByte(-11);
            var11 = new String[SoundCache.field_f.readUnsignedByte(-11)];
            for (var12_int = 0; var12_int < var11.length; var12_int++) {
              var11[var12_int] = SoundCache.field_f.readString(128);
            }
            LobbyRoom.field_Xb = null;
            IncomingGamePacketReader.field_n = null;
            var12 = new GameplayScreen(true, var11, var10, var9 != 0, var3Lifetime1Lifetime3, var4Lifetime3, var5Lifetime1, var6Lifetime1);
            var12.field_D.field_f = var7_int;
            var12.field_D.field_g = var8;
            var13 = SoundCache.field_f.readUnsignedByte(-11);
            if (var13 == 1) {
              var12.setPendingSimulationTicks(16, SoundCache.field_f.readUnsignedByte(-11));
              var12.field_D.field_q = SoundCache.field_f.readInt(true);
              var12.applyNetworkSimulationSnapshot(SoundCache.field_f, 101);
            }
            if (AnimatedMenuBackdrop.field_c) {
              LobbyAndRasterUtilities.field_d = null;
              AccountCreationResultPanel.field_pb = null;
              AnimatedMenuBackdrop.field_c = false;
            }
            if (SpriteSheetDecoder.field_f == 57) {
              LevelRenderer.field_b = true;
              LobbyAndRasterUtilities.field_d = var12;
              UnderlinedLinkStyle.updateDrawOfferActionLabel(10);
              StatefulWidgetRenderer.updateRematchActionLabel(true);
              AnimationSkeleton.initializeClientOverlay((byte) -110);
            } else {
              AccountCreationResultPanel.field_pb = var12;
              PacketBuffer.field_q = true;
            }
            SpriteSheetDecoder.field_d = true;
            FlipTextureFilter.field_C = false;
            LevelRenderer.field_n = -1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "Vertigo2.G(" + param0 + ')');
        }
    }

    private final void loadBackgroundImages(byte param0) {
        AccountRequestState.loadLevelMaps(11579, RasterStateSnapshot.field_y);
        Sprite var7 = new Sprite(RasterStateSnapshot.field_y.getFileByName("", "nebula_2_v2.jpg", 0), (java.awt.Component) ((Object) DisplayNameSelectionPanel.field_F));
        Sprite var8 = var7;
        Sprite var3 = new Sprite(RasterStateSnapshot.field_y.getFileByName("", "nebula_1.jpg", 0), (java.awt.Component) ((Object) DisplayNameSelectionPanel.field_F));
        Sprite var4 = new Sprite(RasterStateSnapshot.field_y.getFileByName("", "planet_1.jpg", 0), (java.awt.Component) ((Object) DisplayNameSelectionPanel.field_F));
        Sprite var5 = new Sprite(RasterStateSnapshot.field_y.getFileByName("", "stars.jpg", 0), (java.awt.Component) ((Object) DisplayNameSelectionPanel.field_F));
        Sprite var6 = new Sprite(RasterStateSnapshot.field_y.getFileByName("", "asteroids.jpg", 0), (java.awt.Component) ((Object) DisplayNameSelectionPanel.field_F));
        RectangleTexturePrimitive.field_l = new SpriteTextureMeshRenderer(true, new Sprite[]{var7, var3, var4, var5, var7.copy(), var6});
        RegistrationAgreementPane.field_N = new Sprite(640, 480);
        RegistrationAgreementPane.field_N.bindAsRenderTarget();
        var8.drawOpaque(0, 0);
        if (param0 > -89) {
          return;
        }
        try {
          var3.drawOpaque(var8.field_y, 0);
          var4.drawOpaque(0, var8.field_t);
          var5.drawOpaque(var8.field_y, var8.field_t);
          TextLayout.field_g.setAsRasterTarget(-128);
          RasterStateSnapshot.field_y = null;
          this.renderClientFrame(-17);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "Vertigo2.L(" + param0 + ')');
        }
    }

    final void disposeClient(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          ModalDialog.disposeAudioOutputs(8);
          if (param0 >= -113) {
            this.disposeClient((byte) 27);
          }
          if (null != CellularNoiseTextureFilter.field_L) {
            FullscreenAndNameEntrySupport.leaveAlternateDisplayFrame((byte) 124);
          }
          StripedProgressWidget.shutdownClientConnectionAndInput(-1733144127);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "Vertigo2.Q(" + param0 + ')');
        }
    }

    private final void loadSoundEffects(int param0) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = field_L ? 1 : 0;
        try {
          LobbyThemeAndLeaderboardSupport.field_b[0][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_menu_select").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[1][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_explode").toPcmSample();
          if (param0 != 19804) {
            return;
          }
          LobbyThemeAndLeaderboardSupport.field_b[2][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_deflate").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[3] = new PcmSample[2];
          LobbyThemeAndLeaderboardSupport.field_b[3][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_teleport").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[3][1] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_teleport_2").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[5][0] = VorbisSample.loadByName(LobbyInitializationAndMath.field_b, "", "whee").decodeAllToPcm();
          LobbyThemeAndLeaderboardSupport.field_b[6][0] = VorbisSample.loadByName(LobbyInitializationAndMath.field_b, "", "v_fall").decodeAllToPcm();
          LobbyThemeAndLeaderboardSupport.field_b[7][0] = VorbisSample.loadByName(LobbyInitializationAndMath.field_b, "", "v_extra_life").decodeAllToPcm();
          LobbyThemeAndLeaderboardSupport.field_b[8][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_paint_collect").toPcmSample();
          this.loadSoundEffectVariants(1, "v_brush", 4, 9);
          LobbyThemeAndLeaderboardSupport.field_b[10] = new PcmSample[4];
          LobbyThemeAndLeaderboardSupport.field_b[10][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_rocket_pack_start").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[10][1] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_rocket_pack_end").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[10][2] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_rocket_pack_ready").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[10][3] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_rocket_pack_loop").toPcmSample();
          this.loadSoundEffectVariants(1, "v_jump", 3, 11);
          LobbyThemeAndLeaderboardSupport.field_b[12][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_sticky_block").toPcmSample();
          this.loadSoundEffectVariants(1, "v_land", 2, 13);
          LobbyThemeAndLeaderboardSupport.field_b[14][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_trampoline_jump").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[15][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_spring_jump").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[16][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_flip_brush").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[17][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_coin_collect").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[18][0] = LobbyThemeAndLeaderboardSupport.field_b[5][0];
          LobbyThemeAndLeaderboardSupport.field_b[19][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_spring_jump_power_up").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[20][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_dynamite_collect").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[21][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_crumble_platform").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[22][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_teleporter_loop").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[23][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_fan_loop").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[24][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_spikes").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[25] = new PcmSample[3];
          LobbyThemeAndLeaderboardSupport.field_b[25][0] = VorbisSample.loadByName(LobbyInitializationAndMath.field_b, "", "v_hmm_easy").decodeAllToPcm();
          LobbyThemeAndLeaderboardSupport.field_b[25][1] = VorbisSample.loadByName(LobbyInitializationAndMath.field_b, "", "v_yeah").decodeAllToPcm();
          LobbyThemeAndLeaderboardSupport.field_b[25][2] = VorbisSample.loadByName(LobbyInitializationAndMath.field_b, "", "v_phew").decodeAllToPcm();
          LobbyThemeAndLeaderboardSupport.field_b[26][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_paint_runout").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[27] = new PcmSample[3];
          LobbyThemeAndLeaderboardSupport.field_b[27][0] = VorbisSample.loadByName(LobbyInitializationAndMath.field_b, "", "v_near_edge_1").decodeAllToPcm();
          LobbyThemeAndLeaderboardSupport.field_b[27][1] = VorbisSample.loadByName(LobbyInitializationAndMath.field_b, "", "v_near_edge_2").decodeAllToPcm();
          LobbyThemeAndLeaderboardSupport.field_b[27][2] = VorbisSample.loadByName(LobbyInitializationAndMath.field_b, "", "v_near_edge_3").decodeAllToPcm();
          LobbyThemeAndLeaderboardSupport.field_b[28][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_last_block").toPcmSample();
          LobbyThemeAndLeaderboardSupport.field_b[29][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", "v_level_select").toPcmSample();
          KaleidoscopeTextureFilter.field_B[0] = SamplePlaybackStream.createForPlaybackRate(LobbyThemeAndLeaderboardSupport.field_b[23][0], 100, 96);
          KaleidoscopeTextureFilter.field_B[1] = SamplePlaybackStream.createForPlaybackRate(LobbyThemeAndLeaderboardSupport.field_b[22][0], 100, 96);
          KaleidoscopeTextureFilter.field_B[0].setLoopCount(-1);
          KaleidoscopeTextureFilter.field_B[1].setLoopCount(-1);
          KaleidoscopeTextureFilter.field_B[2] = SamplePlaybackStream.createForPlaybackRate(LobbyThemeAndLeaderboardSupport.field_b[10][3], 100, 96);
          KaleidoscopeTextureFilter.field_B[2].setLoopCount(-1);
          ControlGuideIconResources.field_d = MusicTrack.load(GameHelpAndAccountText.field_f, "", "vertigo2_theme");
          WeaveTextureFilter.field_B[0] = MusicTrack.load(GameHelpAndAccountText.field_f, "", "vertigo2_level_1");
          WeaveTextureFilter.field_B[1] = MusicTrack.load(GameHelpAndAccountText.field_f, "", "vertigo2_level_2");
          WeaveTextureFilter.field_B[2] = MusicTrack.load(GameHelpAndAccountText.field_f, "", "vertigo2_level_3");
          LevelCompletionAndScoreResources.field_b = MusicTrack.load(GameHelpAndAccountText.field_f, "", "vertigo2_lvl_complete_jingle");
          MatchingFieldValidator.field_o = MusicTrack.load(GameHelpAndAccountText.field_f, "", "vertigo2_lvl_start_jingle");
          DiskArchiveRequest.field_D = MusicTrack.load(GameHelpAndAccountText.field_f, "", "vertigo2_game_over_jingle");
          MusicTrack.load(GameHelpAndAccountText.field_f, "", "vertigo2_multiplayer_lvl_lost_jingle");
          MusicTrack.load(GameHelpAndAccountText.field_f, "", "vertigo2_time_running_out_jingle");
          WeightedCacheEntry.field_v.prepareTrackSamples(0, ChatRankAndRasterSupport.field_b, ControlGuideIconResources.field_d, GrowableIntArray.field_d, (byte) 75);
          for (var2_int = 0; var2_int < WeaveTextureFilter.field_B.length; var2_int++) {
            WeightedCacheEntry.field_v.prepareTrackSamples(0, ChatRankAndRasterSupport.field_b, WeaveTextureFilter.field_B[var2_int], GrowableIntArray.field_d, (byte) 56);
          }
          LobbyInitializationAndMath.field_b = null;
          DualLinkNode.field_s = null;
          this.renderClientFrame(-17);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "Vertigo2.N(" + param0 + ')');
        }
    }

    private final void initializeStandardLevelList(byte param0) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = field_L ? 1 : 0;
        try {
          FullscreenFocusCanvas.field_d = new LevelSelectionList(40, 100, 260, 300, DefaultTextWidgetRenderer.field_s, RectangleTexturePrimitive.field_h, IntrusiveNode.field_m, ArchiveTextureSource.field_d, SpriteOffsetsAndLobbyNotice.field_c);
          if (param0 < 80) {
            field_C = (ArgbSprite) null;
          }
          FullscreenFocusCanvas.field_d.field_F = 16777215;
          FullscreenFocusCanvas.field_d.field_P = 16777215;
          FullscreenFocusCanvas.field_d.field_I = 16777215;
          FullscreenFocusCanvas.field_d.field_m = 5921370;
          FullscreenFocusCanvas.field_d.field_y = new boolean[50];
          FullscreenFocusCanvas.field_d.field_k = new String[50];
          FullscreenFocusCanvas.field_d.field_x = 15637810;
          FullscreenFocusCanvas.field_d.field_J = 0;
          for (var2_int = 0; var2_int < FullscreenFocusCanvas.field_d.field_k.length; var2_int++) {
            FullscreenFocusCanvas.field_d.field_k[var2_int] = Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(var2_int + 1)}, LevelSelectionList.field_o, -121);
          }
          FullscreenFocusCanvas.field_d.field_u = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "Vertigo2.E(" + param0 + ')');
        }
    }

    final void initializeClient(int param0) {
        MidiPcmStream var3 = null;
        try {
          this.initializeFramework(4, 0, 19, 1, false, -16, 2, 64);
          var3 = new MidiPcmStream();
          var3.setChannelProgram(9, true, 128);
          CachedMaterialTextureSource.initializeGameAudio(true, var3, 22050, ClientRuntimeState.field_s, 1024, (java.awt.Component) ((Object) DisplayNameSelectionPanel.field_F));
          DiskCacheWorker.field_c = 4473924;
          ViewportAndTextDrawing.field_b = 16777215;
          SecondaryNodeDeque.field_a = 16777215;
          BitmapFontAndDateSupport.field_d = 128;
          ImageProducerRasterBuffer.field_m = 16777215;
          CanvasInputAndViewportState.field_b = param0;
          this.configureOptionalPacketHandlers(true, false, true, true, false, false, true);
          GamePanelPresentation.field_d[9] = -1;
          GamePanelPresentation.field_d[65] = 1;
          GamePanelPresentation.field_d[64] = 1;
          GamePanelPresentation.field_d[63] = 1;
          GamePanelPresentation.field_d[58] = -2;
          GamePanelPresentation.field_d[10] = -1;
          GamePanelPresentation.field_d[66] = 1;
          GamePanelPresentation.field_d[57] = -2;
          GamePanelPresentation.field_d[67] = 4;
          GamePanelPresentation.field_d[62] = 3;
          GamePanelPresentation.field_d[70] = -2;
          GamePanelPresentation.field_d[69] = 100;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "Vertigo2.S(" + param0 + ')');
        }
    }

    private final void loadFonts(byte param0) {
        IndexedSprite[] var2 = null;
        int var3 = 0;
        int var4_int = 0;
        int var9 = 0;
        IndexedSprite[] var11 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        Sprite[][] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        Sprite[] var10 = null;
        int var4_intLifetime1;
        int var4_intLifetime2;
        int var4_intLifetime3;
        int var4_intLifetime4;
        int var4_intLifetime5;
        var9 = field_L ? 1 : 0;
        try {
          ArchiveNetworkClient.field_c = (BitmapFont) ((Object) VerticalGradientTextureFilter.loadCoverageBitmapFontByName(DropTargetWidgetContainer.field_G, TextFieldStyle.field_y, "", "kartika13", 119));
          DisplayNameSuggestionSupport.field_b = BitPacketBuffer.loadSpriteFramesByName("achievementsgame", MovingLevelTile.field_u, (byte) 34, "");
          var11 = new IndexedSprite[19];
          var2 = var11;
          var11[0] = HighscoreSummaryRow.loadIndexedSpriteByName(0, "", MovingLevelTile.field_u, "keys_esc");
          var11[1] = HighscoreSummaryRow.loadIndexedSpriteByName(0, "", MovingLevelTile.field_u, "keys_right");
          var2[2] = HighscoreSummaryRow.loadIndexedSpriteByName(ArchiveNetworkClient.bitwiseXor((int) param0, 31), "", MovingLevelTile.field_u, "keys_left");
          var11[3] = HighscoreSummaryRow.loadIndexedSpriteByName(0, "", MovingLevelTile.field_u, "keys_down");
          var11[4] = HighscoreSummaryRow.loadIndexedSpriteByName(0, "", MovingLevelTile.field_u, "keys_up");
          var11[5] = HighscoreSummaryRow.loadIndexedSpriteByName(0, "", MovingLevelTile.field_u, "keys_space");
          var11[6] = HighscoreSummaryRow.loadIndexedSpriteByName(0, "", MovingLevelTile.field_u, "keys_ctrl");
          var11[7] = HighscoreSummaryRow.loadIndexedSpriteByName(0, "", MovingLevelTile.field_u, "keys_enter");
          var11[8] = HighscoreSummaryRow.loadIndexedSpriteByName(0, "", MovingLevelTile.field_u, "keys_shift");
          var2[9] = HighscoreSummaryRow.loadIndexedSpriteByName(ArchiveNetworkClient.bitwiseXor((int) param0, 31), "", MovingLevelTile.field_u, "keys_w");
          var11[10] = HighscoreSummaryRow.loadIndexedSpriteByName(0, "", MovingLevelTile.field_u, "keys_a");
          var11[11] = HighscoreSummaryRow.loadIndexedSpriteByName(0, "", MovingLevelTile.field_u, "keys_s");
          var11[12] = HighscoreSummaryRow.loadIndexedSpriteByName(0, "", MovingLevelTile.field_u, "keys_d");
          var11[13] = HighscoreSummaryRow.loadIndexedSpriteByName(0, "", MovingLevelTile.field_u, "keys_f1");
          var11[14] = HighscoreSummaryRow.loadIndexedSpriteByName(0, "", MovingLevelTile.field_u, "keys_q");
          var11[15] = HighscoreSummaryRow.loadIndexedSpriteByName(0, "", MovingLevelTile.field_u, "keys_e");
          var11[16] = HighscoreSummaryRow.loadIndexedSpriteByName(0, "", MovingLevelTile.field_u, "keys_lt");
          var2[17] = HighscoreSummaryRow.loadIndexedSpriteByName(param0 - 31, "", MovingLevelTile.field_u, "keys_gt");
          var2[18] = HighscoreSummaryRow.loadIndexedSpriteByName(ArchiveNetworkClient.bitwiseXor((int) param0, 31), "", MovingLevelTile.field_u, "keys_f12");
          ArchiveNetworkClient.field_c.setInlineSprites(var2, (int[]) null);
          QueuedPlayerSlot.field_s = IrregularBrickTextureFilter.loadTrimmedNineSliceFramesByName("", param0 + 23078, "button_purple_frame", MovingLevelTile.field_u);
          CachedArchiveSource.field_r = IrregularBrickTextureFilter.loadTrimmedNineSliceFramesByName("", 23109, "button_blue_frame", MovingLevelTile.field_u);
          ColorImageRowEntry.field_o = new Sprite[3];
          ColorImageRowEntry.field_o[0] = ChatMessage.loadFirstRgbSpriteByName("button_start_blue", MovingLevelTile.field_u, -117, "");
          ColorImageRowEntry.field_o[1] = ChatMessage.loadFirstRgbSpriteByName("button_middle_blue", MovingLevelTile.field_u, -108, "");
          ColorImageRowEntry.field_o[2] = ChatMessage.loadFirstRgbSpriteByName("button_end_blue", MovingLevelTile.field_u, ArchiveNetworkClient.bitwiseXor((int) param0, -102), "");
          if (param0 != 31) {
            field_I = (String[]) null;
          }
          LobbyRosterAndAchievementLabels.field_a = new Sprite[3];
          LobbyRosterAndAchievementLabels.field_a[0] = ChatMessage.loadFirstRgbSpriteByName("button_start_grey", MovingLevelTile.field_u, -111, "");
          LobbyRosterAndAchievementLabels.field_a[1] = ChatMessage.loadFirstRgbSpriteByName("button_middle_grey", MovingLevelTile.field_u, -114, "");
          LobbyRosterAndAchievementLabels.field_a[2] = ChatMessage.loadFirstRgbSpriteByName("button_end_grey", MovingLevelTile.field_u, -128, "");
          LobbyAndRasterUtilities.field_b = new Sprite[3];
          LobbyAndRasterUtilities.field_b[0] = ChatMessage.loadFirstRgbSpriteByName("button_start_purple", MovingLevelTile.field_u, -126, "");
          LobbyAndRasterUtilities.field_b[1] = ChatMessage.loadFirstRgbSpriteByName("button_middle_purple", MovingLevelTile.field_u, ArchiveNetworkClient.bitwiseXor((int) param0, -83), "");
          LobbyAndRasterUtilities.field_b[2] = ChatMessage.loadFirstRgbSpriteByName("button_end_purple", MovingLevelTile.field_u, ArchiveNetworkClient.bitwiseXor((int) param0, -84), "");
          IntrusiveDequeCursor.field_b = ChatMessage.loadFirstRgbSpriteByName("unachieved", TextFieldStyle.field_y, -94, "basic");
          IsaacCipher.field_f = ChatMessage.loadFirstRgbSpriteByName("orbcoin", TextFieldStyle.field_y, -83, "basic");
          LobbyRoom.alignSpriteCanvasToFourPixels(false, IntrusiveDequeCursor.field_b);
          LobbyRoom.alignSpriteCanvasToFourPixels(false, IsaacCipher.field_f);
          MeshMaterial.field_a = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "menu_base", "", (byte) 98));
          VerticalScrollbar.field_Hb = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "game_complete", "", (byte) 98));
          FixedCapacityNodeCache.field_a = (BitmapFont) ((Object) ContentTransitionDialog.loadBitmapFontByName(MovingLevelTile.field_u, 12, CampaignScoreSubmission.field_n, "", "title_font"));
          DefaultTextWidgetRenderer.field_s = new RasterTextOverlay(VerticalGradientTextureFilter.loadCoverageBitmapFontByName(CampaignScoreSubmission.field_n, MovingLevelTile.field_u, "interface_font", "", param0 + 96));
          ResignationAndConnectionState.field_b = ChatMessage.loadFirstRgbSpriteByName("options_brush_01", MovingLevelTile.field_u, -94, "");
          RotationQuaternion.field_b = ChatMessage.loadFirstRgbSpriteByName("options_brush_02", MovingLevelTile.field_u, -103, "");
          ArchiveTextureSource.field_d = ChatMessage.loadFirstRgbSpriteByName("levelselect_tab", MovingLevelTile.field_u, -110, "");
          RectangleTexturePrimitive.field_h = ChatMessage.loadFirstRgbSpriteByName("levelselect_arrow_normal", MovingLevelTile.field_u, -126, "");
          IntrusiveNode.field_m = ChatMessage.loadFirstRgbSpriteByName("levelselect_arrow_pressed", MovingLevelTile.field_u, -121, "");
          SpriteOffsetsAndLobbyNotice.field_c = null;
          AccountPacketAndNumericSupport.field_h = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "interface_box_mid", "", (byte) 98));
          ValidationStatusWidget.field_W = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "interface_box_end", "", (byte) 98));
          LobbyAndRasterUtilities.field_f = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "interface_box_rend", "", (byte) 98));
          var3 = ArchiveNetworkClient.field_c.field_z + ArchiveNetworkClient.field_c.field_M;
          GzipDecompressor.field_c = new Sprite(var3, var3);
          GzipDecompressor.field_c.bindAsRenderTarget();
          IsaacCipher.field_f.drawDownscaledAreaAveraged(0, 0, var3, var3);
          IsaacCipher.field_f = null;
          TextLayout.field_g.setAsRasterTarget(param0 + 77);
          for (var4_int = 0; var4_int < AnimationSkeleton.field_q.length; var4_int++) {
            if (null != AnimationSkeleton.field_q[var4_int]) {
              StartupProgressTracker.field_f[var4_int] = AnimatedMenuBackdrop.createDecoratedLevelLabelSprite(118, AnimationSkeleton.field_q[var4_int]);
            }
          }
          for (var4_intLifetime1 = 0; var4_intLifetime1 < DialWidgetStyle.field_l.length; var4_intLifetime1++) {
            GameOverlayResources.field_d[var4_intLifetime1] = AnimatedMenuBackdrop.createDecoratedLevelLabelSprite(119, DialWidgetStyle.field_l[var4_intLifetime1]);
          }
          ChatMessage.field_i = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "interface_lives", "", (byte) 98));
          RandomAccessCacheFile.field_j = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "interface_jetpack", "", (byte) 98));
          PendingIntegerArrayRequest.field_n = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "interface_dynamite", "", (byte) 98));
          QuickChatCategoryArchive.field_e = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "interface_bucket_6", "", (byte) 98));
          NameSuggestionsPanel.field_L = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "lobby_logo", "", (byte) 98));
          BufferedRandomAccessFile.field_c = new ArgbSprite[5];
          LevelSimulation.field_y = new ArgbSprite[5];
          for (var4_intLifetime2 = 0; 5 > var4_intLifetime2; var4_intLifetime2++) {
            BufferedRandomAccessFile.field_c[var4_intLifetime2] = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "interface_bucket_" + (-var4_intLifetime2 + 5), "", (byte) 98));
          }
          for (var4_intLifetime3 = 0; var4_intLifetime3 < 5; var4_intLifetime3++) {
            LevelSimulation.field_y[var4_intLifetime3] = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "interface_bucket_blue_" + (-var4_intLifetime3 + 5), "", (byte) 98));
          }
          MedalTimeAndNameStatus.field_b = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "star", "", (byte) 98));
          LevelRenderer.field_o = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "cloud", "", (byte) 98));
          field_C = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "planet1", "", (byte) 98));
          TextureOperator.field_p = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "planet2", "", (byte) 98));
          TickMarkSlider.field_M = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "nebula", "", (byte) 98));
          NineSliceFrame.field_a = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "instructions_how_to_play", "", (byte) 98));
          IntrusiveNode.field_i = new ArgbSprite[QuickChatMenu.field_Sb.length];
          for (var4_intLifetime4 = 0; QuickChatMenu.field_Sb.length > var4_intLifetime4; var4_intLifetime4++) {
            IntrusiveNode.field_i[var4_intLifetime4] = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "instructions_block_" + var4_intLifetime4, "", (byte) 98));
          }
          DisplayNameSuggestionSupport.field_g = new ArgbSprite[LevelRenderable.field_e.length];
          for (var4_intLifetime5 = 0; LevelRenderable.field_e.length > var4_intLifetime5; var4_intLifetime5++) {
            DisplayNameSuggestionSupport.field_g[var4_intLifetime5] = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "instructions_item_" + var4_intLifetime5, "", (byte) 98));
          }
          ClampTextureFilter.field_F = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "maintitle", "", (byte) 98));
          MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "timeattack_complete", "", (byte) 98);
          QuickChatAndRotationSupport.field_a = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "timeattack_bronze", "", (byte) 98));
          ContextMenuWidget.field_Kb = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "timeattack_silver", "", (byte) 98));
          MouseWheelInput.field_c = (ArgbSprite) (MusicPatchPcmStream.loadSpriteByName(MovingLevelTile.field_u, "timeattack_gold", "", (byte) 98));
          var4 = new Sprite[][]{new Sprite[]{ChatMessage.loadFirstRgbSpriteByName("coop_icon", MovingLevelTile.field_u, -79, ""), ChatMessage.loadFirstRgbSpriteByName("versus_icon", MovingLevelTile.field_u, -108, "")}, SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(MovingLevelTile.field_u, "", "start_icon", true), SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(MovingLevelTile.field_u, "", "end_icon", true)};
          SpriteWidthsAndLobbySetup.configureLobbyFromStartupAssets(true, var4, PixelCacheSlot.field_q, 3, DropTargetWidgetContainer.field_G, GrayscaleAverageTextureFilter.field_z, true, BlastDebrisBatch.field_e, PlayerState.field_V, IsaacCipher.field_e, var4, 2, IsaacCipher.field_e, TileTextureFilter.field_A, TextFieldStyle.field_y);
          IntrusiveNodeHashTable.field_g = (Sprite) ((Object) NameSuggestionsPanel.field_L);
          FullscreenNoticeType.initializeChatHistory((byte) -111, 200);
          DirectByteStorage.field_g = true;
          FullscreenStatusDialog.field_W = SocketArchiveNetworkClient.field_s;
          AccountResponseAndPendingRequests.field_b = BitmapFontAndDateSupport.field_c;
          PendingIntegerArrayRequest.configureThemeFromFontMetrics(-103, CachedArchiveSource.field_r, 320, 20, 16766751, 10, 5, 16777215, (Sprite[]) null, 8, QueuedPlayerSlot.field_s, 8, DefaultTextWidgetRenderer.field_s.field_f, 280, 16777215);
          var5 = ArchiveNetworkClient.field_c.field_t + ArchiveNetworkClient.field_c.field_M;
          var6 = ArchiveNetworkClient.field_c.field_t;
          var7 = DefaultTextWidgetRenderer.field_s.field_f.field_t + DefaultTextWidgetRenderer.field_s.field_f.field_M;
          var8 = DefaultTextWidgetRenderer.field_s.field_f.field_t;
          var10 = (Sprite[]) null;
          LobbyStyleAndMessageResources.configureMenuThemeFromSprites(12, CachedArchiveSource.field_r, 320, var7, 480, 240, 10, QueuedPlayerSlot.field_s, 12, DefaultTextWidgetRenderer.field_s.field_f, 0, var5, 16777215, 16777215, 16777215, var6, (Sprite[]) null, 0, var8, (byte) 92, ArchiveNetworkClient.field_c);
          BoxBlurTextureFilter.resetClientTickTiming((byte) -90);
          MovingLevelTile.field_u = null;
          this.renderClientFrame(param0 - 48);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2_ref), "Vertigo2.H(" + param0 + ')');
        }
    }

    public final void init() {
        try {
          this.startWithDefaultSize(20, 0, "vertigo2");
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "Vertigo2.init()");
        }
    }

    final void clearClientResources(byte param0) {
        try {
          Vertigo2.clearGameStaticResources((byte) 25);
          GameKeyHandler.clearStaticReferences((byte) 92);
          PacketDelayAndLobbyResources.clearStaticReferences(false);
          NineSliceRenderer.clearStaticReferences(7);
          PlayerNameAndMenuSupport.clearStaticReferences(true);
          GameApplet.clearAppletStaticText((byte) 26);
          MouseInputHandler.clearStaticReferences(-31417);
          TriangleRasterizer.clearStaticReferences();
          CachedMaterialTextureSource.clearPromptAndCharacterTables((byte) 120);
          QueuedPlayerSlot.clearStaticReferences((byte) -128);
          IntrusiveDeque.clearStaticReferences(0);
          SoftwareRasterizer.clearStaticReferences();
          RulesHelpResources.clearStaticReferences(true);
          Archive.clearStaticReferences(-54);
          BitmapFont.clearStaticReferences();
          LobbyConnectionState.clearStaticReferences((byte) 41);
          MidiPcmStream.clearStaticReferences(97);
          SpriteWidthsAndLobbySetup.clearStaticReferences(-1);
          VorbisSample.clearStaticReferences();
          SoundCache.clearStaticReferences((byte) 76);
          HuffmanCodec.clearStaticReferences((byte) -125);
          SpectatorOverlayResources.clearStaticReferences(69);
          BitAndTextureDimensions.resetStaticState((byte) -35);
          LoopingGameSoundController.clearStaticReferences(false);
          LobbyPreviewResources.clearStaticReferences(false);
          LevelCompletionAndScoreResources.clearStaticReferences(false);
          LoginFlowResources.resetStaticState(104);
          ChatPanelTransitionState.clearStaticReferences(64);
          GameShell.clearStaticReferences(true);
          MouseSnapshotSupport.clearFlagAndSignLinkReferences(true);
          LobbyAndLoginResources.clearStaticReferences((byte) 37);
          SpriteLookupAndChatRateLimit.clearFontAndCaption(9000);
          CanvasInputAndViewportState.resetStaticState(-586);
          ChatMenuActions.clearStaticReferences((byte) 121);
          GameOverlayResources.clearPanelArtworkAndText((byte) -28);
          PlayerContextMenuResources.clearStaticReferences(-92);
          QuickChatMenuBuilder.clearStaticReferences(-2883);
          SharedPanelAndClientSettingsResources.clearStaticReferences(16363);
          MeshProjectionAndLobbyResources.clearWidgetAndCaption(24260);
          QuickChatAndAccountResources.clearStaticReferences(false);
          IncomingPlayerInputBatch.clearStaticReferences(87);
          YawTransformConfiguration.clearSharedDialogAndTextResources(4);
          ClientException.clearStaticReferences(0);
          JaggrabClient.clearSharedLayoutTables((byte) -3);
          MouseWheelInput.clearStaticReferences(0);
          AccountCreationSupport.resetStaticState((byte) 0);
          PacketBuffer.clearStaticReferences(105);
          SpriteArchiveAndClientClock.clearStaticReferences(-1060);
          GameHelpAndAccountText.clearStaticReferences((byte) -87);
          StartupProgressAndChatButton.clearStaticReferences(-1423419167);
          HighscoreAndChatSupport.clearSharedCaption((byte) 114);
          RasterSpanAndClientResources.clearStaticReferences(-7);
          LoginDialogState.clearStaticReferences((byte) 15);
          LobbyTabAndPlayerListState.clearStaticReferences(127);
          ChatMessage.clearStaticReferences(-101);
          FrameTimer.clearStaticReferences(0);
          RasterBuffer.clearStaticReferences(-18390);
          StartupProgressTracker.clearStaticReferences((byte) -123);
          FullscreenFocusCanvas.clearStaticReferences(8462);
          ViewportSizingController.clearStaticReferences(0);
          RasterTextOverlay.clearStaticReferences(23744);
          LevelSelectionList.clearStaticReferences((byte) -50);
          GameMenuScreen.clearStaticReferences((byte) 123);
          GameplayScreen.clearGameplayScreenResources(false);
          SpriteTextureMeshRenderer.clearAppletLinkResources(-78);
          AnimatedMenuBackdrop.clearSharedTextTables(true);
          IntrusiveNode.clearDeclaredStaticReferences(55);
          IntrusiveNodeHashTable.clearStaticReferences(6);
          MusicPatchNode.clearStaticReferences(true);
          MidiFileReader.clearStaticReferences();
          MusicPatchPcmStream.resetStaticState(0);
          AudioOutput.clearStaticReferences();
          CrossfadingMidiPcmStream.clearSharedClientLabels(-257);
          MenuSelectionCursor.clearStaticReferences(true);
          StatusMessageDialogSupport.discardDeclaredStaticReferences(-90);
          NineSliceFrame.clearStaticReferences(-127);
          LobbyLayoutAndPacketState.clearStaticReferences((byte) -90);
          UiPanel.clearStaticReferences(false);
          LobbyRoom.clearStaticReferences((byte) -69);
          SecondaryNodeHashTable.clearStaticReferences(0);
          LobbyPlayerRow.clearSharedPanelAndLabels((byte) 100);
          BitPacketBuffer.releaseDeclaredStaticReferences(116);
          RegistrationAndRespawnUi.clearStaticReferences(-109);
          ArchiveNetworkClient.clearStaticReferences((byte) 95);
          DiskCacheWorker.clearFullscreenDialogAndText(false);
          ArchiveSourceManager.clearPacketAndSignLinkReferences(5);
          BufferedRandomAccessFile.clearStaticReferences(33);
          ArchiveIndex.resetStaticState((byte) 120);
          GzipDecompressor.clearStaticReferences(-102);
          ArchiveProvider.resetStaticState(0);
          MusicTransitionSupport.clearStaticReferences(1000000);
          ModalDialogHost.clearStaticReferences(-25849);
          AccountCreationResultPanel.releaseDeclaredStaticReferences(12705);
          ProgressDialog.clearStaticReferences(-15691);
          StandardContentDialog.clearDialogResourceReferences(11840);
          ProgressMessageDialog.clearStaticReferences(-74);
          AccountRegistrationPanel.resetStaticState(4);
          GuestPlayConfirmationForm.clearStaticReferences(-120);
          LoginPanel.clearLoginPanelResources((byte) -103);
          DisplayNameSelectionPanel.clearDisplayNamePanelResources((byte) -125);
          AccountFormValue.clearStaticReferences((byte) 56);
          ClientWidgetTheme.resetStaticState(-119);
          GamePanelPresentation.clearStaticReferences(2);
          ArchiveTextureSource.clearStaticReferences(30272);
          FixedCapacityNodeCache.clearStaticReferences(false);
          TextureMaterialProperties.clearSharedWidgetReferences(64);
          ProceduralTextureGraph.clearStaticReferences((byte) -125);
          AchievementLabelsAndKeyboardState.clearStaticReferences(-112);
          ModelAnimationPlayer.clearLobbyEntryQueue(-900429434);
          CharacterAnimationSequence.clearStaticReferences(-128);
          PlayerState.clearStaticReferences(511);
          LevelRenderer.clearStaticReferences(1);
          LevelSimulation.clearStaticReferences(0);
          MatchSession.clearStaticReferences(1);
          GameOptionsAndLoadingMessages.clearStaticReferences(6457);
          RotationQuaternion.clearStaticReferences((byte) 87);
          SynthesizerVoice.clearStaticReferences();
          VorbisFloor.clearStaticReferences();
          DualLinkNode.releaseDeclaredStaticReferences(52);
          IndexedSpriteState.clearStaticReferences(-126);
          SpriteState.clearChatAndInterfaceResources((byte) 115);
          LobbyStyleAndMessageResources.clearStaticReferences((byte) 114);
          RoomPlayerListAndSpriteSupport.clearStaticReferences(-115);
          ToggleOptionWidget.clearStaticReferences((byte) 76);
          VerticalScrollbar.clearStaticReferences(-115);
          ContextMenuWidget.clearAccountAndClientResources(112);
          SocialListPane.clearSharedClientText(-1);
          PlayerContextMenu.clearStaticReferences(-90);
          ScrollableWidgetPane.clearStaticReferences(-23936);
          AbuseReportDialog.clearDeclaredStaticReferences(false);
          AccountNameAndModeSupport.clearStaticReferences(0);
          IconLabelWidget.clearStaticReferences((byte) -67);
          LobbyTabLayout.clearStaticReferences((byte) -120);
          LobbyInitializationAndMath.clearStaticReferences(18641);
          ScrollableListLayout.clearStaticReferences(false);
          SoftwareModelMesh.clearStaticReferences();
          Model.clearStaticReferences();
          ControlGuideIconResources.clearStaticReferences(0);
          LevelTile.clearLevelTileGlobals(false);
          ResignationAndConnectionState.clearResignationResources(123);
          LevelRenderable.clearStaticReferences((byte) 9);
          AccountResponseAndPendingRequests.clearStaticReferences((byte) -119);
          PlayerAvatarRenderer.clearStaticReferences(2);
          LoadingProgressBar.clearStaticReferences((byte) -123);
          ChatHistoryAndClientUi.clearStaticReferences(0);
          SpriteSheetDecoder.clearStaticReferences(30015);
          CanvasInputAndMusicPatchSupport.clearClientArtworkAndText((byte) 25);
          GameTextAndContactActions.clearStaticReferences(4096);
          LoginMethodPreference.clearStaticReferences(13597);
          LoginCredentialRequest.clearStaticReferences(-18);
          IsaacCipher.clearStaticReferences(124);
          LobbyThemeAndLeaderboardSupport.clearThemeAndLobbyChatReferences(true);
          PlayerInputBatch.clearDisruptiveBehaviorLabel(103);
          OutgoingPlayerInputQueue.clearStaticReferences(1);
          BirthDateChatEnableForm.releaseDeclaredStaticReferences(30560);
          QuickChatHelpPanel.clearStaticReferences((byte) 123);
          MovingLevelTile.clearStaticReferences(107);
          ChatInputAndLoginNotice.clearStaticReferences(0);
          PlayerListAndMusicLoadingResources.clearStaticReferences(127);
          SocketArchiveNetworkClient.clearStaticReferences(3);
          DualLinkNodeDeque.clearStaticReferences(-56);
          NetworkArchiveRequest.resetStaticState(-20657);
          SectorCacheStore.clearStaticReferences(115);
          DiskArchiveRequest.clearRenderScratchReferences(-124);
          CachedArchiveSource.clearStaticReferences((byte) -101);
          RandomAccessCacheFile.clearStaticReferences(false);
          LobbyAndRasterUtilities.clearStaticReferences(-47);
          DisplayNameSuggestionSupport.clearRegistrationResources(-11590);
          ArchiveRequest.resetStaticState(false);
          DelegatingCanvas.resetStaticState(4);
          DisplayNameAndLobbySupport.clearStaticReferences(true);
          TextureOperator.clearStaticReferences(true);
          IntHashTable.clearStaticReferences(-1);
          ByteStorage.clearStaticReferences(-1);
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.clearStaticReferences((byte) 111);
          MusicPatch.clearTextAndIntegerTables(-1216);
          MusicPatchEnvelope.clearStaticReferences(true);
          PcmOutputWorker.clearStaticReferences((byte) -100);
          ReflectionCheckRequest.clearStaticReferences(-27171);
          SoundFilter.clearStaticReferences();
          DefaultTextWidgetRenderer.clearStaticReferences(60);
          StartupLogoLightingResources.clearStaticReferences(91);
          CheckboxLabelStyle.clearStaticReferences(true);
          StatefulWidgetRenderer.clearStaticReferences(true);
          DialWidgetStyle.clearStaticReferences((byte) 122);
          TickMarkSliderStyle.clearStaticReferences(2);
          IntrusiveDequeCursor.clearStaticReferences(-98);
          UiWidget.clearLayoutSupportReferences((byte) -73);
          WidgetWrapper.clearWidgetWrapperResources((byte) -122);
          TextLayout.clearMenuLabelResources((byte) 76);
          LabeledWidgetContainer.clearLobbySettingsWidgets(2);
          ValidatedTextField.clearStaticReferences(-17131);
          ResizableModalDialog.resetStaticState(-6);
          StripedProgressWidget.clearStaticReferences(false);
          NameSuggestionsPanel.clearStaticReferences((byte) -110);
          RichTextWidget.clearRichTextWidgetResources((byte) -53);
          ValidationStatusIcon.clearStaticReferences((byte) -45);
          ValidationStatusWidget.clearStaticReferences(111);
          ToggleButton.clearStaticReferences(true);
          TextFieldValidator.clearDeclaredStaticReferences((byte) -124);
          MultiplayerStatusMessages.resetStaticState(true);
          RegistrationAgreementPane.clearStaticReferences(1);
          ChatRankAndRasterSupport.clearStaticReferences(2);
          FullscreenStatusDialog.clearStaticReferences((byte) 123);
          MeshMaterial.clearStaticReferences(-6872);
          SoftwareMesh.clearStaticReferences(true);
          MeshRasterAndLobbyResources.clearMeshSupportResources(16711935);
          BitmapFontAndDateSupport.clearStaticReferences(0);
          ServerReplyDispatcher.clearStaticReferences(84);
          MedalTimeAndNameStatus.clearStaticReferences((byte) 4);
          TextureFilterFactory.clearPrivateChatFilterLabel((byte) -126);
          QuickChatAndRotationSupport.clearStaticReferences(-72);
          QuickChatMenu.clearStaticReferences(-29238);
          QuickChatCategoryArchive.clearStaticReferences((byte) -122);
          QuickChatPhraseArchive.clearStaticReferences(54);
          QuickChatCategoryDefinition.clearStaticReferences((byte) -37);
          BirthDateValidator.clearDeclaredStaticReferences(-3);
          NumericDateInputWidget.clearDeclaredStaticReferences(false);
          ArrayWidgetContainer.clearStaticReferences(46);
          TabbedWidgetPane.clearDeclaredStaticReferences(true);
          ContactNamePrompt.clearStaticReferences(-67);
          PauseMenuResources.clearStaticReferences((byte) -43);
          MultiplayerLobbyState.clearStaticReferences((byte) -111);
          FullscreenAndNameEntrySupport.clearStaticReferences((byte) -128);
          ByteArrayPoolSupport.clearStaticReferences(0);
          MouseClickAndLobbyFrameState.clearStaticReferences(61);
          FixedPointTrigAndRasterSupport.clearStaticReferences((byte) -84);
          QuickChatPhraseDefinition.clearStaticReferences(0);
          WeightedObjectCache.clearStaticReferences((byte) -102);
          SocketConnector.clearConnectorSupportResources(-1);
          ProxyAuthenticationRequiredException.clearStaticReferences((byte) 127);
          NanoFrameTimer.clearDeclaredStaticReferences(116);
          ImageProducerRasterBuffer.clearDeclaredStaticReferences(-48);
          MenuProjectionAndPointerState.clearStaticFontAndWidgetReferences(19199);
          DisplayMode.clearStaticReferences((byte) 124);
          ChatPanelSetup.clearArtworkAndInterfaceReferences((byte) 72);
          ViewportAndTextDrawing.clearStaticReferences((byte) 88);
          AnimationSkeleton.clearStaticReferences(-26523);
          FaceNormal.clearStaticReferences(false);
          VertexNormalAccumulator.clearFontAndCaption((byte) -49);
          MultiplayerRejectionOverlayState.clearStaticReferences(110);
          AnimationFrame.clearStaticReferences();
          WhirlpoolHasher.clearStaticReferences(4);
          RadialSelectorWidget.clearStaticReferences(0);
          TickMarkSlider.clearStaticReferences(false);
          ColorImageRowCache.clearChatAndWidgetReferences(true);
          MonochromeImageRowCache.clearStaticReferences(-121);
          SpriteImageTextureFilter.clearStaticReferences(9724);
          ExternalTextureFilter.clearStaticReferences(1);
          SpriteOffsetsAndLobbyNotice.clearStaticReferences(0);
          GameOptionUnlockResources.clearStaticReferences(1151);
          ChatPanelAndBackButtonResources.clearStaticReferences(118);
          DateInputWidget.clearStaticReferences(false);
          ConstantMonochromeTextureFilter.clearStaticReferences(86);
          ConstantColorTextureFilter.clearStaticReferences(-30443);
          HorizontalGradientTextureFilter.clearStaticReferences((byte) 107);
          VerticalGradientTextureFilter.clearStaticReferences(2);
          BrickPatternTextureFilter.clearWidgetAndTextResources(127);
          BoxBlurTextureFilter.clearStaticReferences(0);
          ClampTextureFilter.clearStaticReferences(11902);
          ArithmeticCombineTextureFilter.clearStaticReferences((byte) 36);
          CurveTextureFilter.clearStaticReferences(93);
          FlipTextureFilter.clearStaticReferences((byte) -96);
          ColorGradientTextureFilter.clearStaticReferences((byte) 43);
          GrayscaleTintTextureFilter.clearStaticReferences(-88);
          WavePatternTextureFilter.clearStaticReferences((byte) 60);
          HashNoiseTextureFilter.clearStaticReferences(4096);
          CrossPatternTextureFilter.clearClientDialogResources(0);
          CellularNoiseTextureFilter.clearStaticInterfaceResources(64);
          WeaveTextureFilter.clearStaticReferences(-3144);
          HslAdjustmentTextureFilter.resetStaticState((byte) -118);
          TiledSpriteTextureFilter.clearDeclaredStaticReferences(true);
          DisplacementTextureFilter.clearStaticReferences(7750);
          TileTextureFilter.clearStaticReferences(16145);
          MaskBlendTextureFilter.clearStaticReferences((byte) -70);
          InvertTextureFilter.resetStaticState(-13533);
          KaleidoscopeTextureFilter.clearStaticReferences((byte) 123);
          GrayscaleAverageTextureFilter.clearArchiveAndTextResources(2);
          SelectiveColorScaleTextureFilter.clearStaticReferences((byte) 76);
          RangeMaskTextureFilter.clearStaticReferences((byte) -98);
          StripePatternTextureFilter.clearStaticReferences(-102);
          IrregularBrickTextureFilter.clearStaticReferences((byte) 121);
          ShapeDrawingTextureFilter.clearStaticReferences((byte) -128);
          LinearRemapTextureFilter.clearDeclaredStaticReferences(true);
          MandelbrotTextureFilter.clearStaticReferences(125);
          BumpLightingTextureFilter.clearBenefitsAndRegistrationResources(true);
          NormalMapTextureFilter.clearStaticReferences(13);
          FractalNoiseTextureFilter.clearStaticReferences((byte) -118);
          EllipsePrimitiveDecoder.clearStaticReferences(true);
          SlopeMagnitudeTextureFilter.clearDeclaredStaticReferences(true);
          DiagonalWaveTextureFilter.clearStaticReferences((byte) -33);
          RandomLineTextureFilter.clearStaticReferences(-101);
          DirectByteStorage.resetStaticState((byte) -54);
          RichTextLayout.clearStaticReferences((byte) 53);
          GrowableIntArray.resetStaticState(-124);
          DropTargetWidgetContainer.clearStaticReferences((byte) 101);
          MeshMaterialDecoder.clearSharedCaption(16952);
          IterableNodeHashTable.clearStaticReferences(false);
          SecondaryNodeDeque.clearStaticReferences(true);
          WeightedCacheEntry.clearStaticReferences(0);
          QuickChatParameterType.clearStaticReferences((byte) -126);
          StrongCacheEntry.resetStaticState(false);
          ProxySocketConnector.clearStaticReferences(false);
          LobbyAndChatMessages.clearStaticReferences(92);
          LocalizedGameText.clearSharedClientText((byte) -128);
          ClientRuntimeState.clearStaticReferences(false);
          RetryAndFullscreenState.clearDeclaredStaticReferences(0);
          ChatPacketAndOverlaySupport.clearDeclaredStaticReferences(84);
          KeyboardAndQuickChatResources.clearCacheAndIntegerTable(86);
          NodeHashTableIterator.resetStaticState(-24);
          SecondaryNodeDequeIterator.clearStaticReferences(116);
          AudioAndDisplayState.clearSharedResourceReferences((byte) -123);
          EmailLocalPartValidation.clearStaticReferences((byte) 54);
          SpriteSheetLoader.resetStaticState(false);
          CampaignProgressUpdate.clearInputAndCaptionTables((byte) -90);
          AccountTextValidationRequest.clearStaticReferences(0);
          ConnectionPhase.clearStaticReferences(true);
          DelayedIncomingPacket.clearStaticReferences((byte) -118);
          PendingIntegerArrayRequest.clearSharedCacheAndText(-1);
          LevelScoreSubmission.clearStaticReferences(false);
          AccountRequestState.releaseStatics(0);
          AccountServiceResult.clearStaticReferences(-81);
          LeaderboardRequest.clearStaticReferences((byte) -118);
          if (param0 <= 103) {
            field_J = (int[][]) null;
          }
          CampaignScoreSubmission.clearStaticReferences((byte) -92);
          HighscoreSummaryRow.clearStaticReferences((byte) -11);
          SocialListPlayerRow.clearStaticReferences(-10045);
          MatchResultsRequest.clearStaticReferences(7139);
          SamplePlaybackEntry.clearStaticReferences((byte) -83);
          ThreeSliceButtonStyle.clearStaticReferences(true);
          UnderlinedLinkStyle.clearStaticReferences(28373);
          TextFieldStyle.clearDeclaredStaticReferences(-15);
          PasswordFieldStyle.clearSharedCaption((byte) 122);
          CheckboxSpriteStyle.clearStaticReferences(96);
          AlphaWidgetContainer.clearStaticReferences(-12477);
          AccountPacketAndNumericSupport.clearSharedCacheAndText(-19721);
          DialogMessagePane.clearStaticReferences((byte) -126);
          BlastDebrisModel.resetStaticState((byte) -114);
          BlastDebrisBatch.clearBlastDebrisBatchGlobals(11579568);
          RasterStateSnapshot.clearStaticReferences(5);
          SavedLoginMethod.clearStaticReferences(113);
          AccountNameLoginRequest.clearSharedClientText(122);
          AlternateAccountNameLoginRequest.clearDeclaredStaticReferences(-44);
          EmailAndPasswordLoginRequest.clearDeclaredStaticReferences(93);
          WidgetAppearance.clearStaticReferences(-120);
          TextLineMetrics.clearTextLayoutResources(false);
          AccountNameAvailabilityValidator.clearWidgetAndLayoutReferences((byte) -114);
          PasswordValidator.clearPasswordValidatorResources(3);
          EmailFormatValidator.clearStaticReferences((byte) -73);
          ConfirmedEmailAvailabilityValidator.resetStaticState(-118);
          AgeValidator.clearDeclaredStaticReferences(-27799);
          MatchingFieldValidator.clearDeclaredStaticReferences(29492);
          LobbyRosterAndAchievementLabels.clearSpriteFramesAndCaption(26371);
          TextHotspotBounds.clearStaticReferences(-8105);
          BirthDateValidationStatus.clearStaticReferences(3);
          DebouncedFieldValidator.clearStaticReferences(21283);
          FullscreenNoticeType.clearStaticReferences(3);
          IncomingGamePacketReader.clearStaticReferences(0);
          PendingConnectionRequest.clearStaticReferences((byte) 72);
          ColorImageRowEntry.clearStaticReferences(6);
          PixelCacheSlot.clearStaticReferences(-16836);
          CachedNoisePermutation.clearLoginAndPlayTimeResources(83);
          TextureDrawingPrimitive.clearStaticReferences(-113);
          LineTexturePrimitive.clearStaticReferences(false);
          BezierTexturePrimitive.resetStaticState(true);
          RectangleTexturePrimitive.clearStaticReferences(false);
          EllipseTexturePrimitive.clearStaticReferences(true);
          DomainValidationStatus.resetStaticState(10);
          this.field_u = null;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "Vertigo2.J(" + param0 + ')');
        }
    }

    public Vertigo2() {
    }

    final void renderClientFrame(int param0) {
        int stackIn_53_0 = 0;
        boolean stackIn_82_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4_int = 0;
        QueuedPlayerSlot var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        java.awt.Canvas var8 = null;
        int var5Lifetime1;
        int var5Lifetime2;
        int var6Lifetime1;
        var7 = field_L ? 1 : 0;
        try {
          var8 = LobbyAndLoginResources.getActiveGameCanvas(param0 - 22781);
          if (FullscreenAndNameEntrySupport.shouldShowStartupScreen(96)) {
            DisplacementTextureFilter.drawClientStartupFrame(240, RichTextLayout.isFullscreenOrDisplayFlagSet(param0 ^ -108), var8);
            return;
          }
          if (param0 != -17) {
            this.loadBackgroundImages((byte) 108);
          }
          if (!ProxyAuthenticationRequiredException.field_a) {
            AnimatedMenuBackdrop.drawLoadingOverlayToCanvas(-1243, var8);
            return;
          }
          if (!SpriteState.isClientStartupReady(param0 + 28)) {
            ProxySocketConnector.setClientLoadingProgress(false, 100.0f, EmailFormatValidator.field_n);
            AnimatedMenuBackdrop.drawLoadingOverlayToCanvas(-1243, var8);
            return;
          }
          var3 = 1;
          if (SpriteSheetDecoder.field_b != -1 ||
            LevelRenderer.field_n != -1) {
            var3 = 0;
          }
          if (LevelRenderer.field_n == SpriteSheetDecoder.field_b) {
            if (SpriteSheetDecoder.field_b >= 0) {
              if (IntrusiveDequeCursor.usesGameplayScreenRenderer(18055, SpriteSheetDecoder.field_b)) {
                LobbyLayoutAndPacketState.drawGamePanelsAndOverlays(var3 != 0, -16237);
              } else {
                RasterTextOverlay.field_b.drawAnimatedBackdrop(0);
              }
              if (SpriteSheetDecoder.field_b >= 0) {
                StatusMessageDialogSupport.field_y[SpriteSheetDecoder.field_b].drawMenuScreen((byte) -114);
              }
            } else {
              if (IntrusiveDequeCursor.usesGameplayScreenRenderer(param0 + 18072, SpriteSheetDecoder.field_b)) {
                LobbyLayoutAndPacketState.drawGamePanelsAndOverlays(var3 != 0, -16237);
              } else {
                RasterTextOverlay.field_b.drawAnimatedBackdrop(0);
              }
            }
          } else {
            if (HighscoreSummaryRow.field_c >= 16) {
              if (IntrusiveDequeCursor.usesGameplayScreenRenderer(18055, SpriteSheetDecoder.field_b)) {
                LobbyLayoutAndPacketState.drawGamePanelsAndOverlays(var3 != 0, -16237);
              } else {
                RasterTextOverlay.field_b.drawAnimatedBackdrop(0);
              }
              if (0 <= LevelRenderer.field_n) {
                StatusMessageDialogSupport.field_y[LevelRenderer.field_n].drawMenuScreen((byte) -114);
              }
            } else {
              if (IntrusiveDequeCursor.usesGameplayScreenRenderer(param0 ^ -18072, SpriteSheetDecoder.field_b)) {
                LobbyLayoutAndPacketState.drawGamePanelsAndOverlays(var3 != 0, param0 - 16220);
              } else {
                RasterTextOverlay.field_b.drawAnimatedBackdrop(0);
              }
              if (SpriteSheetDecoder.field_b >= 0) {
                StatusMessageDialogSupport.field_y[SpriteSheetDecoder.field_b].drawMenuScreen((byte) -114);
              }
            }
          }
          if (HighscoreSummaryRow.field_c != 0 ||
            0 != Bzip2State.field_r) {
            if (HighscoreSummaryRow.field_c == 0) {
              stackIn_53_0 = Bzip2State.field_r;
            } else {
              stackIn_53_0 = HighscoreSummaryRow.field_c;
            }
            var4_int = stackIn_53_0;
            if (var4_int > 16) {
              var4_int = -var4_int + 32;
            }
            if (0 > var4_int) {
              var4_int = -var4_int;
            }
            var4_int = var4_int << 2;
            SoftwareRasterizer.blurRectangle(var4_int, var4_int, 0, 0, 640, 480);
            SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 1, var4_int << 2);
          }
          if (!SectorCacheStore.field_g ||
            !SpriteSheetDecoder.field_d) {
            ArchiveIndex.drawLobbyInterface(GrayscaleAverageTextureFilter.shouldUpdateFocusedLobbyInput(-124), 11182);
          }
          var4 = (QueuedPlayerSlot) (LevelRenderable.field_b.beginBackward((byte) 100));
          if (var4 != null) {
            var6 = ConfirmedEmailAvailabilityValidator.field_l;
            if (var6 < 80) {
              var5 = -32 + var6 / 2;
            } else {
              if (var6 < 230) {
                var5 = 8;
              } else {
                var5 = -(var6 / 2) + 123;
              }
            }
            DisplayNameSuggestionSupport.field_b[var4.field_n].drawQuarterSizeAveraged(158, var5);
            DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 85, -1, 198, BlastDebrisModel.field_i[var4.field_n], var5 + DefaultTextWidgetRenderer.field_s.field_j);
          }
          if (FractalNoiseTextureFilter.isAccountCreationPromptActive(param0 ^ -111)) {
            var5Lifetime1 = ViewportAndTextDrawing.getViewportWidth(-110) + 30;
            var6Lifetime1 = 30 + AccountNameAvailabilityValidator.getNoticeMenuHeight(true);
            MusicPatchPcmStream.drawTranslucentDialogFrame(var6Lifetime1, var5Lifetime1, -(var6Lifetime1 / 2) + 240, -(var5Lifetime1 / 2) + 320, 82, 210);
            LoginDialogState.drawNoticeMenuWithCountdown(-14732);
          } else {
            if (IntHashTable.scheduleLoginRetry(0)) {
              if (null == CellularNoiseTextureFilter.field_L) {
                stackIn_82_0 = MenuSelectionCursor.field_g;
              } else {
                stackIn_82_0 = true;
              }
              CurveTextureFilter.drawAccountOverlay(stackIn_82_0, true);
            } else {
              if (DialogMessagePane.isAccountNoticeVisible((byte) 99)) {
                var5Lifetime1 = 30 + IterableNodeHashTable.getAccountNoticeWidth((byte) -72);
                var6Lifetime1 = RangeMaskTextureFilter.getAccountNoticeHeight(false) + 30;
                MusicPatchPcmStream.drawTranslucentDialogFrame(var6Lifetime1, var5Lifetime1, -(var6Lifetime1 / 2) + 270, 320 - var5Lifetime1 / 2, -77, 210);
                AccountTextValidationRequest.drawNoticeMenuRows((byte) -101);
              }
            }
          }
          if (DiskCacheWorker.field_a != DiskCacheWorker.field_f) {
            var5Lifetime2 = 256 * GamePanelPresentation.field_c / 16;
            if (0 < var5Lifetime2) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_e, SoftwareRasterizer.field_j, 0, var5Lifetime2);
            }
          }
          ByteStorage.drawRasterToCanvas(0, (byte) -88, var8, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "Vertigo2.B(" + param0 + ')');
        }
    }

    public static void clearGameStaticResources(byte param0) {
        field_D = null;
        field_E = null;
        field_K = null;
        field_M = null;
        field_I = null;
        field_G = null;
        if (param0 <= 18) {
          return;
        }
        try {
          field_F = null;
          field_J = (int[][]) null;
          field_C = null;
          field_H = null;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "Vertigo2.M(" + param0 + ')');
        }
    }

    private final static int pollNoticeMenuSelection(byte param0) {
        int var1_int = 0;
        int var3 = 0;
        int stackIn_17_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        var3 = field_L ? 1 : 0;
        try {
          if (param0 != -78) {
            field_G = (String[]) null;
          }
          var1_int = 0;
          while (NodeHashTableIterator.pollKeyEvent(false)) {
            FractalNoiseTextureFilter.field_G.handleVerticalNavigation((byte) 88);
            if (!FractalNoiseTextureFilter.field_G.isActivationRequested(84)) {
              continue;
            }
            var1_int = 1;
          }
          FractalNoiseTextureFilter.field_G.updatePointerSelection((byte) -29, StripedProgressWidget.hitTestNoticeOverlayRow(MenuProjectionAndPointerState.field_d, true, PacketBuffer.field_n), StripedProgressWidget.hitTestNoticeOverlayRow(MultiplayerLobbyState.field_e, true, ModalDialogHost.field_N));
          if (FractalNoiseTextureFilter.field_G.isActivationRequested(84)) {
            var1_int = 1;
          }
          var2 = 0;
          if (var1_int != 0 &&
            FractalNoiseTextureFilter.field_G.selectedIndex >= 0) {
            var2 = PlayerNameAndMenuSupport.field_c[FractalNoiseTextureFilter.field_G.selectedIndex];
            if (var2 == 2) {
              LobbyTabLayout.dismissGameNoticeOverlay(11141);
            }
          }
          stackIn_17_0 = var2;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1), "Vertigo2.R(" + param0 + ')');
        }
    }

    private final void requestStartupResourceArchives(byte param0) {
        try {
          if (IntrusiveDequeCursor.field_c != null) {
            LocalizedGameText.loadGameInterfaceText(98, IntrusiveDequeCursor.field_c);
            IntrusiveDequeCursor.field_c = null;
            BoxBlurTextureFilter.resetClientTickTiming((byte) -44);
          }
          ClientRuntimeState.field_p = BufferedSocket.openClientResourceArchive(3, 124);
          MovingLevelTile.field_u = BufferedSocket.openClientResourceArchive(5, 125);
          CampaignScoreSubmission.field_n = BufferedSocket.openClientResourceArchive(6, 123);
          DualLinkNode.field_s = BufferedSocket.openClientResourceArchive(7, 123);
          LobbyInitializationAndMath.field_b = BufferedSocket.openClientResourceArchive(8, 127);
          GrowableIntArray.field_d = BufferedSocket.openClientResourceArchive(9, 126);
          GameHelpAndAccountText.field_f = BufferedSocket.openClientResourceArchive(10, 124);
          IncomingPlayerInputBatch.field_s = BufferedSocket.openClientResourceArchive(11, 124);
          RasterStateSnapshot.field_y = BufferedSocket.openClientResourceArchive(12, 123);
          GrayscaleAverageTextureFilter.field_z = BufferedSocket.openClientResourceArchive(13, 126);
          QuickChatHelpPanel.field_Kb = BufferedSocket.openClientResourceArchive(14, 123);
          TextFieldStyle.field_u = BufferedSocket.openClientResourceArchive(15, 123);
          RulesHelpResources.field_c = BufferedSocket.openClientResourceArchive(16, 124);
          int var2_int = -39 / ((param0 - 70) / 42);
          MandelbrotTextureFilter.field_C = BufferedSocket.openClientResourceArchive(17, 124);
          BlastDebrisModel.field_o = BufferedSocket.openClientResourceArchive(18, 123);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "Vertigo2.O(" + param0 + ')');
        }
    }

    private final void initializeAndReleaseStartupArchive(byte param0) {
        try {
          int var2_int = -22 / ((48 - param0) / 60);
          AnimationFrameSet.loadGameplayModels(IncomingPlayerInputBatch.field_s, (byte) -81);
          IncomingPlayerInputBatch.field_s = null;
          this.renderClientFrame(-17);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "Vertigo2.P(" + param0 + ')');
        }
    }

    private final void loadSoundEffectVariants(int param0, String param1, int param2, int param3) {
        PcmSample[] array$1 = null;
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = field_L ? 1 : 0;
        try {
          array$1 = new PcmSample[param0 + param2];
          LobbyThemeAndLeaderboardSupport.field_b[param3] = array$1;
          LobbyThemeAndLeaderboardSupport.field_b[param3][0] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", param1).toPcmSample();
          for (var5_int = 1; param2 >= var5_int; var5_int++) {
            LobbyThemeAndLeaderboardSupport.field_b[param3][var5_int] = SynthesizedSoundEffect.loadByName(DualLinkNode.field_s, "", param1 + var5_int).toPcmSample();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("Vertigo2.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final boolean advanceGameResourceLoading(int param0, boolean param1) {
        int var3_int = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var4 = 0;
        var4 = field_L ? 1 : 0;
        try {
          TextLayout.initializeMenuActionLabels((byte) -52);
          if (null == DualLinkNode.field_s) {
            ColorImageRowEntry.buildRendererBrightnessPalettes(false);
            if (null != MovingLevelTile.field_u) {
              ProxySocketConnector.setClientLoadingProgress(false, 86.0f, LineTexturePrimitive.field_p);
              this.renderClientFrame(-17);
              TriangleRasterizer.setTextureProvider(new CachedMaterialTextureSource(BlastDebrisModel.field_o, MandelbrotTextureFilter.field_C, MovingLevelTile.field_u, 13, false));
              MandelbrotTextureFilter.field_C = null;
              this.loadFonts((byte) 31);
            }
            if (null != IncomingPlayerInputBatch.field_s) {
              ProxySocketConnector.setClientLoadingProgress(false, 90.0f, FullscreenAndNameEntrySupport.field_a);
              this.renderClientFrame(param0 ^ -16777200);
              this.initializeAndReleaseStartupArchive((byte) 109);
            }
            if (RasterStateSnapshot.field_y != null) {
              ProxySocketConnector.setClientLoadingProgress(false, 92.0f, RasterBuffer.field_g);
              this.renderClientFrame(-17);
              this.loadBackgroundImages((byte) -121);
            }
            if (null != RulesHelpResources.field_c) {
              ProxySocketConnector.setClientLoadingProgress(false, 95.0f, ByteStorage.field_f);
              this.renderClientFrame(param0 - 16777232);
              VerticalGradientTextureFilter.initializeCharacterAnimations(TextFieldStyle.field_u, QuickChatHelpPanel.field_Kb, RulesHelpResources.field_c, (byte) 59);
              RulesHelpResources.field_c = null;
              TextFieldStyle.field_u = null;
              QuickChatHelpPanel.field_Kb = null;
            }
            if (null != ClientRuntimeState.field_p) {
              ProxySocketConnector.setClientLoadingProgress(false, 98.0f, QueuedPlayerSlot.field_v);
              this.renderClientFrame(-17);
              AccountServiceResult.setChatHuffmanCodec(new HuffmanCodec(ClientRuntimeState.field_p.getFileByName("", "huffman", 0)), (byte) 98);
              ClientRuntimeState.field_p = null;
              BoxBlurTextureFilter.resetClientTickTiming((byte) 126);
              return false;
            }
            ArchiveSourceManager.measureAudioOptionLabels(-3645);
            if (param0 != 16777215) {
              this.loadBackgroundImages((byte) 93);
            }
            for (var3_int = 0; var3_int < 23; var3_int++) {
              StatusMessageDialogSupport.field_y[var3_int] = new GameMenuScreen(var3_int);
            }
            SpriteSheetDecoder.field_b = 0;
            ByteArrayPoolSupport.initializeDebugShortcutLabels(0);
            DefaultTextWidgetRenderer.setTargetFrameRate(50, (byte) 119);
            ProxyAuthenticationRequiredException.field_a = true;
            this.initializeStandardLevelList((byte) 117);
            this.initializeTimeAttackLevelList(50);
            BoxBlurTextureFilter.resetClientTickTiming((byte) 91);
            MovingLevelTile.playMusicTrackLooped(108, ControlGuideIconResources.field_d);
            AudioAndDisplayState.setMusicPlaybackVolume(128, (byte) 126);
            RasterTextOverlay.field_b = new AnimatedMenuBackdrop();
            MeshMaterialDecoder.selectStartupGraphicsPreset(-10236);
            return true;
          }
          if (TextFieldStyle.field_y.ensureIndexLoaded(0) &&
            TextFieldStyle.field_y.tryLoadGroupByName("basic", 0)) {
            if (!TextFieldStyle.field_y.tryLoadGroupByName("roman20", param0 ^ 16777215)) {
              ProxySocketConnector.setClientLoadingProgress(false, 4.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(ByteArrayPoolSupport.field_a, (byte) 66, TextFieldStyle.field_y, RoomPlayerListAndSpriteSupport.field_c, "roman20"));
              return false;
            }
            if (DropTargetWidgetContainer.field_G.ensureIndexLoaded(0) &&
              DropTargetWidgetContainer.field_G.tryLoadGroupByName("roman20", 0)) {
              if (!TextFieldStyle.field_y.tryLoadGroupByName("kartika13", 0)) {
                ProxySocketConnector.setClientLoadingProgress(false, 6.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(ByteArrayPoolSupport.field_a, (byte) 103, TextFieldStyle.field_y, RoomPlayerListAndSpriteSupport.field_c, "kartika13"));
                return false;
              }
              if (DropTargetWidgetContainer.field_G.ensureIndexLoaded(param0 ^ 16777215) &&
                DropTargetWidgetContainer.field_G.tryLoadGroupByName("kartika13", 0)) {
                if (!TextFieldStyle.field_y.tryLoadGroupByName("comic20", param0 ^ 16777215)) {
                  ProxySocketConnector.setClientLoadingProgress(false, 8.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(ByteArrayPoolSupport.field_a, (byte) 47, TextFieldStyle.field_y, RoomPlayerListAndSpriteSupport.field_c, "comic20"));
                  return false;
                }
                if (DropTargetWidgetContainer.field_G.ensureIndexLoaded(param0 ^ 16777215) &&
                  DropTargetWidgetContainer.field_G.tryLoadGroupByName("comic20", param0 ^ 16777215)) {
                  if (TextFieldStyle.field_y.ensureIndexLoaded(0) &&
                    TextFieldStyle.field_y.tryLoadGroupByName("lobby", 0)) {
                    if (DropTargetWidgetContainer.field_G.ensureIndexLoaded(0) &&
                      DropTargetWidgetContainer.field_G.tryLoadGroupByName("lobby", 0)) {
                      if (DualLinkNode.field_s.ensureIndexLoaded(0) &&
                        DualLinkNode.field_s.tryLoadGroupByName("", 0)) {
                        if (LobbyInitializationAndMath.field_b.ensureIndexLoaded(0) &&
                          LobbyInitializationAndMath.field_b.tryLoadGroupByName("", 0)) {
                          if (GrowableIntArray.field_d.ensureIndexLoaded(param0 - 16777215) &&
                            GrowableIntArray.field_d.tryLoadAllGroups((byte) -112)) {
                            if (GameHelpAndAccountText.field_f.ensureIndexLoaded(param0 - 16777215) &&
                              GameHelpAndAccountText.field_f.tryLoadGroupByName("", 0)) {
                              if (MovingLevelTile.field_u.ensureIndexLoaded(param0 - 16777215) &&
                                MovingLevelTile.field_u.tryLoadGroupByName("", param0 ^ 16777215)) {
                                if (CampaignScoreSubmission.field_n.ensureIndexLoaded(0) &&
                                  CampaignScoreSubmission.field_n.tryLoadGroupByName("", 0)) {
                                  if (ClientRuntimeState.field_p.ensureIndexLoaded(param0 ^ 16777215) &&
                                    ClientRuntimeState.field_p.tryLoadGroupByName("", param0 ^ 16777215)) {
                                    if (IncomingPlayerInputBatch.field_s.ensureIndexLoaded(param0 ^ 16777215) &&
                                      IncomingPlayerInputBatch.field_s.tryLoadGroupByName("", param0 ^ 16777215)) {
                                      if (QuickChatHelpPanel.field_Kb.ensureIndexLoaded(0) &&
                                        QuickChatHelpPanel.field_Kb.tryLoadAllGroups((byte) -112)) {
                                        if (RulesHelpResources.field_c.ensureIndexLoaded(param0 ^ 16777215) &&
                                          RulesHelpResources.field_c.tryLoadAllGroups((byte) -112)) {
                                          if (TextFieldStyle.field_u.ensureIndexLoaded(0) &&
                                            TextFieldStyle.field_u.tryLoadAllGroups((byte) -112)) {
                                            if (MandelbrotTextureFilter.field_C.ensureIndexLoaded(0) &&
                                              MandelbrotTextureFilter.field_C.tryLoadAllGroups((byte) -112)) {
                                              if (BlastDebrisModel.field_o.ensureIndexLoaded(param0 - 16777215) &&
                                                BlastDebrisModel.field_o.tryLoadAllGroups((byte) -112)) {
                                                if (RasterStateSnapshot.field_y.ensureIndexLoaded(0) &&
                                                  RasterStateSnapshot.field_y.tryLoadGroupByName("", 0)) {
                                                  if (GrayscaleAverageTextureFilter.field_z.ensureIndexLoaded(param0 ^ 16777215) &&
                                                    GrayscaleAverageTextureFilter.field_z.tryLoadAllGroups((byte) -112)) {
                                                    ProxySocketConnector.setClientLoadingProgress(false, 78.0f, AccountCreationResultPanel.field_sb);
                                                    if (!param1) {
                                                      return false;
                                                    }
                                                    GameHelpAndAccountText.resetClientLoginWidgets(468713154);
                                                    this.renderClientFrame(-17);
                                                    ChatRankAndRasterSupport.field_b = new SoundCache(DualLinkNode.field_s, LobbyInitializationAndMath.field_b);
                                                    this.loadSoundEffects(19804);
                                                    DualLinkNode.field_s = null;
                                                    BoxBlurTextureFilter.resetClientTickTiming((byte) 109);
                                                    return false;
                                                  }
                                                  ProxySocketConnector.setClientLoadingProgress(false, 73.0f, ProgressDialog.formatArchiveLoadingProgress(GrayscaleAverageTextureFilter.field_z, EmailFormatValidator.field_n, DisplayNameSuggestionSupport.field_a, 274));
                                                  return false;
                                                }
                                                ProxySocketConnector.setClientLoadingProgress(false, 72.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(ClampTextureFilter.field_E, (byte) 109, RasterStateSnapshot.field_y, LinearRemapTextureFilter.field_D, ""));
                                                return false;
                                              }
                                              ProxySocketConnector.setClientLoadingProgress(false, 68.0f, ProgressDialog.formatArchiveLoadingProgress(MandelbrotTextureFilter.field_C, LobbyStyleAndMessageResources.field_g, AccountRequestState.field_d, 274));
                                              return false;
                                            }
                                            ProxySocketConnector.setClientLoadingProgress(false, 67.0f, ProgressDialog.formatArchiveLoadingProgress(MandelbrotTextureFilter.field_C, LobbyStyleAndMessageResources.field_g, AccountRequestState.field_d, param0 ^ 16776941));
                                            return false;
                                          }
                                          ProxySocketConnector.setClientLoadingProgress(false, 66.0f, ProgressDialog.formatArchiveLoadingProgress(TextFieldStyle.field_u, ContextMenuWidget.field_Vb, SelectiveColorScaleTextureFilter.field_G, 274));
                                          return false;
                                        }
                                        ProxySocketConnector.setClientLoadingProgress(false, 65.0f, ProgressDialog.formatArchiveLoadingProgress(RulesHelpResources.field_c, ContextMenuWidget.field_Vb, SelectiveColorScaleTextureFilter.field_G, param0 - 16776941));
                                        return false;
                                      }
                                      ProxySocketConnector.setClientLoadingProgress(false, 60.0f, ProgressDialog.formatArchiveLoadingProgress(QuickChatHelpPanel.field_Kb, ContextMenuWidget.field_Vb, SelectiveColorScaleTextureFilter.field_G, 274));
                                      return false;
                                    }
                                    ProxySocketConnector.setClientLoadingProgress(false, 56.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(StandardContentDialog.field_ib, (byte) 52, IncomingPlayerInputBatch.field_s, WavePatternTextureFilter.field_D, ""));
                                    return false;
                                  }
                                  ProxySocketConnector.setClientLoadingProgress(false, 55.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(DisplayNameSuggestionSupport.field_a, (byte) 114, ClientRuntimeState.field_p, EmailFormatValidator.field_n, ""));
                                  return false;
                                }
                                ProxySocketConnector.setClientLoadingProgress(false, 54.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(ByteArrayPoolSupport.field_a, (byte) 54, CampaignScoreSubmission.field_n, RoomPlayerListAndSpriteSupport.field_c, ""));
                                return false;
                              }
                              ProxySocketConnector.setClientLoadingProgress(false, 50.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(BitAndTextureDimensions.field_b, (byte) 112, MovingLevelTile.field_u, GameOptionsAndLoadingMessages.field_b, ""));
                              return false;
                            }
                            ProxySocketConnector.setClientLoadingProgress(false, 40.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(PlayerListAndMusicLoadingResources.field_c, (byte) 109, GameHelpAndAccountText.field_f, WeightedObjectCache.field_b, ""));
                            return false;
                          }
                          ProxySocketConnector.setClientLoadingProgress(false, 35.0f, GameTextAndContactActions.formatIndexedArchiveGroupProgress(false, PlayerListAndMusicLoadingResources.field_c, GrowableIntArray.field_d, 0, WeightedObjectCache.field_b));
                          return false;
                        }
                        ProxySocketConnector.setClientLoadingProgress(false, 30.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(SpriteSheetDecoder.field_c, (byte) 35, LobbyInitializationAndMath.field_b, DebouncedFieldValidator.field_a, ""));
                        return false;
                      }
                      ProxySocketConnector.setClientLoadingProgress(false, 12.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(SpriteSheetDecoder.field_c, (byte) 95, DualLinkNode.field_s, DebouncedFieldValidator.field_a, ""));
                      return false;
                    }
                    ProxySocketConnector.setClientLoadingProgress(false, 11.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(ByteArrayPoolSupport.field_a, (byte) 119, DropTargetWidgetContainer.field_G, RoomPlayerListAndSpriteSupport.field_c, "lobby"));
                    return false;
                  }
                  ProxySocketConnector.setClientLoadingProgress(false, 10.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(BitAndTextureDimensions.field_b, (byte) 50, TextFieldStyle.field_y, GameOptionsAndLoadingMessages.field_b, "lobby"));
                  return false;
                }
                ProxySocketConnector.setClientLoadingProgress(false, 9.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(ByteArrayPoolSupport.field_a, (byte) 39, DropTargetWidgetContainer.field_G, RoomPlayerListAndSpriteSupport.field_c, "comic20"));
                return false;
              }
              ProxySocketConnector.setClientLoadingProgress(false, 7.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(ByteArrayPoolSupport.field_a, (byte) 64, DropTargetWidgetContainer.field_G, RoomPlayerListAndSpriteSupport.field_c, "kartika13"));
              return false;
            }
            ProxySocketConnector.setClientLoadingProgress(false, 5.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(ByteArrayPoolSupport.field_a, (byte) 37, DropTargetWidgetContainer.field_G, RoomPlayerListAndSpriteSupport.field_c, "roman20"));
            return false;
          }
          ProxySocketConnector.setClientLoadingProgress(false, 1.0f, FullscreenStatusDialog.formatArchiveGroupLoadingProgress(BitAndTextureDimensions.field_b, (byte) 60, TextFieldStyle.field_y, GameOptionsAndLoadingMessages.field_b, "basic"));
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var3), "Vertigo2.K(" + param0 + ',' + param1 + ')');
        }
    }

    private final void updateGameSessionAndMenus(boolean param0, int param1) {
        int fieldTemp$0 = 0;
        int stackIn_105_0 = 0;
        int stackIn_113_0 = 0;
        int stackIn_133_0 = 0;
        int stackIn_145_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        String var6 = null;
        int var7 = 0;
        PlayerState var7_ref_wo = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var6_intLifetime1;
        int var7Lifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        int var8Lifetime1;
        int var7Lifetime2Lifetime1;
        var10 = field_L ? 1 : 0;
        try {
          RasterTextOverlay.field_b.advanceBackdropRotation(8);
          var3_int = 0;
          if (DiskCacheWorker.field_f != DiskCacheWorker.field_a) {
            if (DiskCacheWorker.field_f == MultiplayerLobbyState.field_c) {
              GamePanelPresentation.field_c = GamePanelPresentation.field_c + 1;
              if (16 == GamePanelPresentation.field_c) {
                if (!TickMarkSliderStyle.field_d) {
                  SoundCache.openLoginForGuestSession(-5);
                } else {
                  BlastDebrisBatch.openStartupLogin(-106);
                }
                DiskCacheWorker.field_f = CharacterAnimationSequence.field_h;
              }
            } else {
              if (CharacterAnimationSequence.field_h == DiskCacheWorker.field_f) {
                if (!QuickChatMenuBuilder.isGuestMode(49)) {
                  if (LobbyRoom.field_Xb != null) {
                    CachedMaterialTextureSource.storeAndSubmitHighscore(3, -22754, LobbyRoom.field_Xb);
                  }
                  if (IncomingGamePacketReader.field_n != null) {
                    CachedMaterialTextureSource.storeAndSubmitHighscore(3, -22754, IncomingGamePacketReader.field_n);
                  }
                  LobbyTabLayout.dismissGameNoticeOverlay(11141);
                  LevelRenderer.field_n = ConstantMonochromeTextureFilter.field_C;
                  if (TickMarkSliderStyle.field_d) {
                    SocketConnector.requestGameFullscreen(9790, false);
                  }
                  if (MultiplayerStatusMessages.field_h) {
                    MaskBlendTextureFilter.requestGameMenuTransition((byte) 61, false, LevelRenderer.field_n, -4);
                  }
                  if (MusicPatch.hasSelectedMenuIndex(LevelRenderer.field_n, (byte) -94)) {
                    FaceNormal.switchActiveGameScreen(7);
                  }
                }
                DiskCacheWorker.field_f = DualLinkNodeDeque.field_e;
              } else {
                GamePanelPresentation.field_c = GamePanelPresentation.field_c - 1;
                if (GamePanelPresentation.field_c == 0) {
                  DiskCacheWorker.field_f = DiskCacheWorker.field_a;
                }
              }
            }
          } else {
            var4 = 0;
            var5 = 0;
            if (!param0) {
              if (LevelRenderer.field_n == SpriteSheetDecoder.field_b) {
                if (SpriteSheetDecoder.field_b == -1) {
                  if (!NameSuggestionsPanel.field_P) {
                    LobbyAndRasterUtilities.field_d.updateGameplayInputAndSimulation(true, true);
                    var3_int = 1;
                    while (NodeHashTableIterator.pollKeyEvent(false)) {
                      LobbyAndRasterUtilities.field_d.handleGameplayKeyEvent((byte) 115);
                    }
                  } else {
                    var4 = 1;
                    var5 = 1;
                  }
                } else {
                  if (SpriteSheetDecoder.field_b != -2) {
                    if (MusicPatch.hasSelectedMenuIndex(SpriteSheetDecoder.field_b, (byte) -94)) {
                      StatusMessageDialogSupport.field_y[SpriteSheetDecoder.field_b].processMenuInputAndUpdates((byte) -125);
                    }
                  } else {
                    var4 = 1;
                  }
                }
              } else {
                HighscoreSummaryRow.field_c = HighscoreSummaryRow.field_c + 1;
                if (32 == HighscoreSummaryRow.field_c) {
                  FaceNormal.switchActiveGameScreen(7);
                }
              }
            }
            if (NameSuggestionsPanel.field_P &&
              !ProxyAuthenticationRequiredException.field_b &&
              !FlipTextureFilter.field_C) {
              if (LevelRenderer.field_b &&
                MouseWheelInput.field_a) {
                var4 = 0;
              }
              AudioAndDisplayState.updateInGameLobbyAndPlayerMenus(1726, var4 != 0);
              if (PacketBuffer.field_q) {
                AccountCreationResultPanel.field_pb.updateGameplayInputAndSimulation(var5 != 0, true);
                var3_int = 1;
              }
              if (LevelRenderer.field_b) {
                FixedCapacityNodeCache.updateInGameChatComposer(180, var5 != 0, (byte) -120, 320);
                LobbyAndRasterUtilities.field_d.updateGameplayInputAndSimulation(var5 != 0, true);
                var3_int = 1;
              }
              while (NodeHashTableIterator.pollKeyEvent(false)) {
                if (RetryAndFullscreenState.field_o) {
                  if (!LevelRenderer.field_b) {
                    ChatMenuActions.handleChatOverlayInput(12, 12, 13, 15);
                  } else {
                    if (ColorGradientTextureFilter.dispatchChatKeyboardInput(15, 13, 915, 12)) {
                      continue;
                    }
                  }
                }
                if (PacketBuffer.field_q) {
                  AccountCreationResultPanel.field_pb.handleGameplayKeyEvent((byte) 115);
                }
                if (!LevelRenderer.field_b) {
                  continue;
                }
                LobbyAndRasterUtilities.field_d.handleGameplayKeyEvent((byte) 115);
              }
            }
            if (!NameSuggestionsPanel.field_P) {
              RasterTextOverlay.updateClosingChatPanel(-2618);
            }
            if (RetryAndFullscreenState.field_o) {
              if (GameOptionUnlockResources.field_b > VertexNormalAccumulator.field_e) {
                VertexNormalAccumulator.field_e = VertexNormalAccumulator.field_e + 1;
              }
            } else {
              if (0 < VertexNormalAccumulator.field_e) {
                VertexNormalAccumulator.field_e = VertexNormalAccumulator.field_e - 1;
              }
            }
            var6_int = GameOptionUnlockResources.field_b * GameOptionUnlockResources.field_b;
            var7 = -(VertexNormalAccumulator.field_e * VertexNormalAccumulator.field_e) + var6_int;
            var8 = AccountRegistrationPanel.field_E + 120 * var7 / var6_int;
            TickMarkSlider.positionAnimatedChatPanel(var8, 91);
            if (LevelRenderable.field_b.beginBackward((byte) 100) != null) {
              fieldTemp$0 = ConfirmedEmailAvailabilityValidator.field_l + 1;
              ConfirmedEmailAvailabilityValidator.field_l = ConfirmedEmailAvailabilityValidator.field_l + 1;
              if (335 == fieldTemp$0) {
                ConfirmedEmailAvailabilityValidator.field_l = 0;
                LevelRenderable.field_b.removeLast((byte) -43);
              }
            }
          }
          if (-3 == LevelRenderer.field_n) {
            LobbyRoom.field_Xb = null;
            IncomingGamePacketReader.field_n = null;
            var4Lifetime1 = FullscreenFocusCanvas.field_d.field_t;
            if (var4Lifetime1 < 0) {
              var4Lifetime1 = 0;
            }
            var5Lifetime1 = 0;
            if (ValidationStatusWidget.field_V == null) {
              var6 = PacketBuffer.field_o;
            } else {
              var6 = ValidationStatusWidget.field_V;
            }
            LobbyAndRasterUtilities.field_d = new GameplayScreen(false, new String[]{var6}, 0, false, var5Lifetime1, var4Lifetime1, var4Lifetime1, -1);
            stackIn_105_0 = (!BufferedSocket.field_d) ? 0 : 1;
            var7Lifetime1 = stackIn_105_0;
            MaskBlendTextureFilter.requestGameMenuTransition((byte) 54, var7Lifetime1 != 0, LevelRenderer.field_n, -1);
            SpriteSheetDecoder.field_d = false;
          }
          if (param1 > -92) {
            return;
          }
          if (LevelRenderer.field_n == -7) {
            if (!LobbyAndRasterUtilities.field_d.field_D.field_r.field_f[0].isOutOfLives((byte) 117)) {
              var4Lifetime2 = LobbyAndRasterUtilities.field_d.field_D.field_l[0].field_p;
              var5Lifetime2 = LobbyAndRasterUtilities.field_d.field_D.field_l[0].field_W;
              var6_intLifetime1 = -var5Lifetime2 + var4Lifetime2;
              LobbyAndRasterUtilities.field_d.field_D.field_l[0].field_W = var4Lifetime2;
              if (var6_intLifetime1 != 0) {
                var7Lifetime2 = var6_intLifetime1;
                if (null != LobbyAndRasterUtilities.field_d &&
                  LobbyAndRasterUtilities.field_d.field_B >= 0 &&
                  null == AccountCreationResultPanel.field_pb) {
                  var8Lifetime1 = LobbyAndRasterUtilities.field_d.field_s % 3;
                  if (0 == var8Lifetime1) {
                    ClientRuntimeState.field_u = ClientRuntimeState.field_u + var7Lifetime2;
                  } else {
                    if (var8Lifetime1 == 1) {
                      RichTextWidget.field_R = RichTextWidget.field_R - var7Lifetime2;
                    } else {
                      var9 = var7Lifetime2 / 3;
                      RichTextWidget.field_R = RichTextWidget.field_R - (-var9 + var7Lifetime2);
                      ClientRuntimeState.field_u = ClientRuntimeState.field_u + var9;
                    }
                  }
                }
              }
              LobbyAndRasterUtilities.field_d.field_D.advanceOrReloadLevel(30113, true);
              LobbyAndRasterUtilities.field_d.resetAvatarEffects(-111);
              if (LobbyAndRasterUtilities.field_d.field_D.field_j == 0) {
                var7_ref_wo = LobbyAndRasterUtilities.field_d.field_D.field_r.field_f[0];
                var7_ref_wo.setLives(true, var7_ref_wo.getLives(-32768) - 1);
              }
              stackIn_133_0 = (!BufferedSocket.field_d) ? 0 : 1;
              var7Lifetime2Lifetime1 = stackIn_133_0;
              MaskBlendTextureFilter.requestGameMenuTransition((byte) -70, var7Lifetime2Lifetime1 != 0, LevelRenderer.field_n, -1);
              SpriteSheetDecoder.field_d = false;
            } else {
              stackIn_113_0 = (!BufferedSocket.field_d) ? 0 : 1;
              var4Lifetime2 = stackIn_113_0;
              MaskBlendTextureFilter.requestGameMenuTransition((byte) -112, var4Lifetime2 != 0, LevelRenderer.field_n, -1);
              SpriteSheetDecoder.field_d = false;
            }
          }
          if (-6 == LevelRenderer.field_n) {
            LobbyRoom.field_Xb = null;
            IncomingGamePacketReader.field_n = null;
            var4Lifetime3 = CanvasInputAndMusicPatchSupport.field_d.field_t;
            if (var4Lifetime3 < 0) {
              var4Lifetime3 = 0;
            }
            var5Lifetime3 = 3;
            if (null == ValidationStatusWidget.field_V) {
              var6 = PacketBuffer.field_o;
            } else {
              var6 = ValidationStatusWidget.field_V;
            }
            LobbyAndRasterUtilities.field_d = new GameplayScreen(false, new String[]{var6}, 0, false, var5Lifetime3, var4Lifetime3, var4Lifetime3, 1);
            stackIn_145_0 = (!BufferedSocket.field_d) ? 0 : 1;
            var7Lifetime3 = stackIn_145_0;
            MaskBlendTextureFilter.requestGameMenuTransition((byte) 91, var7Lifetime3 != 0, LevelRenderer.field_n, -1);
            SpriteSheetDecoder.field_d = false;
          }
          if (LevelRenderer.field_n == -4) {
            LobbyRoom.field_Wb.writeCipheredByte(9, 127);
            VertexNormalAccumulator.field_e = GameOptionUnlockResources.field_b;
            ProxyAuthenticationRequiredException.field_b = true;
            LevelRenderer.field_n = SpriteSheetDecoder.field_b;
          }
          if (LevelRenderer.field_n == -5) {
            TiledSpriteTextureFilter.sendLobbyRoomCommand(BezierTexturePrimitive.field_j.getLobbyRoomId((byte) -38), 11, 18964);
            FlipTextureFilter.field_C = true;
            LevelRenderer.field_n = SpriteSheetDecoder.field_b;
          }
          if (var3_int == 0) {
            AccountRequestState.stopAllLoopingGameSounds(-11747);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var3), "Vertigo2.A(" + param0 + ',' + param1 + ')');
        }
    }

    final static String substituteIndexedPlaceholders(String[] args, String param1, int param2) {
        StringBuilder discarded$2 = null;
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        int stackIn_6_0 = 0;
        String stackIn_35_0 = null;
        RuntimeException stackIn_39_0 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        RuntimeException stackIn_44_0 = null;
        String stackIn_44_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        StringBuilder var6 = null;
        String var7_ref_String = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        String var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var5Lifetime1;
        int var8Lifetime1;
        var12 = field_L ? 1 : 0;
        try {
          var3_int = param1.length();
          var4 = var3_int;
          var5 = 0;
          while (true) {
            var6_int = param1.indexOf("<%", var5);
            if (var6_int >= 0) {
              stackIn_6_0 = var6_int + 2;
              for (var5 = stackIn_6_0; var5 < var3_int; var5++) {
                if (ArchiveProvider.isAsciiDigit(false, param1.charAt(var5))) {
                  continue;
                }
                break;
              }
              var7_ref_String = param1.substring(var6_int + 2, var5);
              if (!JaggrabClient.canParseDecimalInt((CharSequence) ((Object) var7_ref_String), -124)) {
                continue;
              }
              if (var5 >= var3_int) {
                continue;
              }
              if (param1.charAt(var5) != 62) {
                continue;
              }
              var5++;
              var8 = SecondaryNodeDequeIterator.parseDecimalInt(109, (CharSequence) ((Object) var7_ref_String));
              var4 = var4 + (-var5 + var6_int + args[var8].length());
              continue;
            }
            break;
          }
          var8Lifetime1 = -43 % ((-70 - param2) / 42);
          var6 = new StringBuilder(var4);
          var7 = 0;
          var5Lifetime1 = 0;
          while (true) {
            var9 = param1.indexOf("<%", var5Lifetime1);
            if (0 > var9) {
              discarded$2 = var6.append(param1.substring(var7));
              stackIn_35_0 = var6.toString();
              return stackIn_35_0;
            }
            for (var5Lifetime1 = 2 + var9; var3_int > var5Lifetime1; var5Lifetime1++) {
              if (ArchiveProvider.isAsciiDigit(false, param1.charAt(var5Lifetime1))) {
                continue;
              }
              break;
            }
            var10 = param1.substring(2 + var9, var5Lifetime1);
            if (!JaggrabClient.canParseDecimalInt((CharSequence) ((Object) var10), 112)) {
              continue;
            }
            if (var3_int <= var5Lifetime1) {
              continue;
            }
            if (param1.charAt(var5Lifetime1) != 62) {
              continue;
            }
            var5Lifetime1++;
            var11 = SecondaryNodeDequeIterator.parseDecimalInt(92, (CharSequence) ((Object) var10));
            discarded$0 = var6.append(param1.substring(var7, var9));
            var7 = var5Lifetime1;
            discarded$1 = var6.append(args[var11]);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_39_0 = var3;
          stackIn_39_1 = new StringBuilder().append("Vertigo2.D(");
          if (args == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          stackIn_43_0 = stackIn_39_0;
          stackIn_43_1 = ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(',');
          if (param1 == null) {
            stackIn_44_0 = stackIn_43_0;
            stackIn_44_2 = "null";
          } else {
            stackIn_44_0 = stackIn_39_0;
            stackIn_44_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void detachCanvasInputListeners(java.awt.Canvas param0, byte param1) {
        java.awt.Canvas var3 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          TileTextureFilter.detachKeyboardListeners((byte) -89, (java.awt.Component) ((Object) param0));
          AccountRequestState.detachMouseListeners((java.awt.Component) ((Object) param0), param1 + 140);
          if (param1 != -35) {
            var3 = (java.awt.Canvas) null;
            Vertigo2.detachCanvasInputListeners((java.awt.Canvas) null, (byte) 15);
          }
          if (StartupProgressTracker.field_g != null) {
            StartupProgressTracker.field_g.detach((java.awt.Component) ((Object) param0), param1 + 35);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("Vertigo2.I(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_E = new ConnectionPhase();
        field_I = new String[255];
        field_D = "<%0> won!";
        field_K = "You cannot add yourself!";
        field_J = new int[16][65536];
        field_G = new String[]{"&***", "none", "colt", "dna", "loopy", "portal", "bassoon", "toxic", "kebab", "diesel", "focus", "moss", "quay", "oink", "rook", "coal", "fly", "harp", "driver", "blunt", "flash", "plum", "drill", "potter", "walking", "trim", "cluster", "fry", "bumpy", "belize", "hive"};
        field_H = new String[]{"Loading text", "Lade Text", "Chargement du texte", "Carregando textos", "Tekst laden", "Cargando texto"};
    }
}
