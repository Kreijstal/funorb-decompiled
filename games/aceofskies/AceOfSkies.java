/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

public final class AceOfSkies extends NetworkGameClient {
    static volatile boolean field_J;
    public static boolean obfuscationControl;

    public final void init() {
        try {
          this.startWithDefaultSize((byte) -60, "aceofskies", 13);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "AceOfSkies.init()");
        }
    }

    private final boolean advanceResourceLoading(byte obfuscationGuard, boolean initializeAfterDownload) {
        Object stackIn_109_0 = null;
        boolean var5 = (obfuscationControl);
        try {
          boolean decompiledFrameRemainder0 = true;
          int var3_int = -35 / ((obfuscationGuard - 1) / 48);
          MenuLabelAndSoundRandomState.initializeMenuLabels((byte) -100);
          if (OpenGlDynamicVertexResources.synthesizedSoundArchive != null) {
            if (DraggableWidgetContainer.sharedSpriteArchive.ensureIndexLoaded((byte) 95) &&
              DraggableWidgetContainer.sharedSpriteArchive.tryLoadGroupByName("basic", -14012)) {
              if (!DraggableWidgetContainer.sharedSpriteArchive.tryLoadGroupByName("arialbold14", -14012)) {
                PasswordValidator.setLoadingProgress(-124, 4.0f, DialogFontAndRenderState.formatArchiveGroupLoadingProgress(OpenGlAnimatedTextureProgramEffect.field_g, "arialbold14", DraggableWidgetContainer.sharedSpriteArchive, 13525, QuickChatParameterTypes.field_c));
                return false;
              }
              if (CachedArchiveProvider.sharedFontMetricsArchive.ensureIndexLoaded((byte) -119) &&
                CachedArchiveProvider.sharedFontMetricsArchive.tryLoadGroupByName("arialbold14", -14012)) {
                if (!DraggableWidgetContainer.sharedSpriteArchive.tryLoadGroupByName("arial13", -14012)) {
                  PasswordValidator.setLoadingProgress(-65, 4.0f, DialogFontAndRenderState.formatArchiveGroupLoadingProgress(OpenGlAnimatedTextureProgramEffect.field_g, "arial13", DraggableWidgetContainer.sharedSpriteArchive, 13525, QuickChatParameterTypes.field_c));
                  return false;
                }
                if (CachedArchiveProvider.sharedFontMetricsArchive.ensureIndexLoaded((byte) -127) &&
                  CachedArchiveProvider.sharedFontMetricsArchive.tryLoadGroupByName("arial13", -14012)) {
                  if (OpenGlDynamicVertexResources.synthesizedSoundArchive.ensureIndexLoaded((byte) 100) &&
                    OpenGlDynamicVertexResources.synthesizedSoundArchive.tryLoadAllGroups(0)) {
                    if (MidiNoteMask.vorbisSoundArchive.ensureIndexLoaded((byte) -73) &&
                      MidiNoteMask.vorbisSoundArchive.tryLoadAllGroups(0)) {
                      if (GrowableIntArray.musicPatchArchive.ensureIndexLoaded((byte) 87) &&
                        GrowableIntArray.musicPatchArchive.tryLoadAllGroups(0)) {
                        if (OpenGlRidgedNoiseVolume.musicTrackArchive.ensureIndexLoaded((byte) -57) &&
                          OpenGlRidgedNoiseVolume.musicTrackArchive.tryLoadAllGroups(0)) {
                          if (PlayerNameCharacterWarningState.gameSpriteArchive.ensureIndexLoaded((byte) 92) &&
                            PlayerNameCharacterWarningState.gameSpriteArchive.tryLoadAllGroups(0)) {
                            if (IntegerPayloadNode.gameFontMetricsArchive.ensureIndexLoaded((byte) -111) &&
                              IntegerPayloadNode.gameFontMetricsArchive.tryLoadAllGroups(0)) {
                              PasswordValidator.setLoadingProgress(-112, 65.0f, SecondaryNodeDeque.field_c);
                              this.renderGame(150);
                              decompiledFrameRemainder0 = !(initializeAfterDownload);
                              if (decompiledFrameRemainder0) {
                                return false;
                              }
                            }
                            if (decompiledFrameRemainder0) {
                              PasswordValidator.setLoadingProgress(-117, 55.0f, DialogFontAndRenderState.formatArchiveGroupLoadingProgress(OpenGlAnimatedTextureProgramEffect.field_g, "", IntegerPayloadNode.gameFontMetricsArchive, 13525, QuickChatParameterTypes.field_c));
                              return false;
                            }
                          }
                          if (decompiledFrameRemainder0) {
                            PasswordValidator.setLoadingProgress(-91, 45.0f, DialogFontAndRenderState.formatArchiveGroupLoadingProgress(TextLineMetrics.field_j, "", PlayerNameCharacterWarningState.gameSpriteArchive, 13525, HardwareQuadBuffers.field_b));
                            return false;
                          }
                        }
                        if (decompiledFrameRemainder0) {
                          PasswordValidator.setLoadingProgress(-65, 40.0f, DialogFontAndRenderState.formatArchiveGroupLoadingProgress(MouseInputHandler.field_a, "", OpenGlRidgedNoiseVolume.musicTrackArchive, 13525, GzipInflater.field_c));
                          return false;
                        }
                      }
                      if (decompiledFrameRemainder0) {
                        PasswordValidator.setLoadingProgress(-117, 30.0f, SmokeParticle.formatArchiveGroupProgressById(BalancedNoticeTextWrapper.field_a, 0, LoginCredentials.field_b, GrowableIntArray.musicPatchArchive, 81));
                        return false;
                      }
                    }
                    if (decompiledFrameRemainder0) {
                      PasswordValidator.setLoadingProgress(-99, 20.0f, DialogFontAndRenderState.formatArchiveGroupLoadingProgress(MenuInputAndCaptionState.field_a, "", MidiNoteMask.vorbisSoundArchive, 13525, ResourceArchive.field_c));
                      return false;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    PasswordValidator.setLoadingProgress(-86, 10.0f, DialogFontAndRenderState.formatArchiveGroupLoadingProgress(MenuInputAndCaptionState.field_a, "", OpenGlDynamicVertexResources.synthesizedSoundArchive, 13525, ResourceArchive.field_c));
                    return false;
                  }
                }
                if (decompiledFrameRemainder0) {
                  PasswordValidator.setLoadingProgress(-46, 5.0f, DialogFontAndRenderState.formatArchiveGroupLoadingProgress(OpenGlAnimatedTextureProgramEffect.field_g, "arial13", CachedArchiveProvider.sharedFontMetricsArchive, 13525, QuickChatParameterTypes.field_c));
                  return false;
                }
              }
              if (decompiledFrameRemainder0) {
                PasswordValidator.setLoadingProgress(-86, 5.0f, DialogFontAndRenderState.formatArchiveGroupLoadingProgress(OpenGlAnimatedTextureProgramEffect.field_g, "arialbold14", CachedArchiveProvider.sharedFontMetricsArchive, 13525, QuickChatParameterTypes.field_c));
                return false;
              }
            }
            if (decompiledFrameRemainder0) {
              PasswordValidator.setLoadingProgress(-110, 3.0f, DialogFontAndRenderState.formatArchiveGroupLoadingProgress(TextLineMetrics.field_j, "basic", DraggableWidgetContainer.sharedSpriteArchive, 13525, HardwareQuadBuffers.field_b));
              return false;
            }
          }
          if (OpenGlDynamicVertexResources.synthesizedSoundArchive != null) {
            OpenGlTextureCombineMode.refreshDialogAndTooltipState(-110);
            GameAudioAndLoadingImageState.loadingSoundCache = new SoundCache(OpenGlDynamicVertexResources.synthesizedSoundArchive, MidiNoteMask.vorbisSoundArchive);
            CheckboxPainter.loadSharedGameSoundBanks(-4, MidiNoteMask.vorbisSoundArchive, OpenGlDynamicVertexResources.synthesizedSoundArchive);
            OpenGlDynamicVertexResources.synthesizedSoundArchive = null;
            MidiNoteMask.vorbisSoundArchive = null;
            ClientTimingAndSocketCleanupState.resetFrameTiming(34);
            return false;
          }
          if (OpenGlRidgedNoiseVolume.musicTrackArchive != null) {
            FlightMusicTrackBank.musicTracks = new MusicTrack[3];
            FlightMusicTrackBank.musicTracks[0] = MusicTrack.load(OpenGlRidgedNoiseVolume.musicTrackArchive, "", "aos_main_title");
            FlightMusicTrackBank.musicTracks[1] = MusicTrack.load(OpenGlRidgedNoiseVolume.musicTrackArchive, "", "aos level_channels_v2");
            FlightMusicTrackBank.musicTracks[2] = MusicTrack.load(OpenGlRidgedNoiseVolume.musicTrackArchive, "", "aos boss level");
            OpenGlRidgedNoiseVolume.musicTrackArchive = null;
            ClientTimingAndSocketCleanupState.resetFrameTiming(102);
            return false;
          }
          if (null == GrowableIntArray.musicPatchArchive) {
            if (DraggableWidgetContainer.sharedSpriteArchive != null) {
              NodeHashTableIterator.decodeGameImagesAndFonts(IntegerPayloadNode.gameFontMetricsArchive, (byte) 77, DraggableWidgetContainer.sharedSpriteArchive, PlayerNameCharacterWarningState.gameSpriteArchive);
              MenuScreen.decodeMenuResources((byte) -56, PlayerNameCharacterWarningState.gameSpriteArchive, IntegerPayloadNode.gameFontMetricsArchive);
              IntegerPayloadNode.gameFontMetricsArchive = null;
              DraggableWidgetContainer.sharedSpriteArchive = null;
              PlayerNameCharacterWarningState.gameSpriteArchive = null;
              AffineTransform3D.configureSharedDialogTheme(10, 10, ClientConnectionAndThemeState.field_a, 40, AchievementDescriptionsAndLogoMeshes.field_a, RenderStateStack.menuBitmapFont, AchievementsAndPreviousLabels.field_b, ResizableModalDialog.field_F, DualLinkNode.field_h, DropTargetWidgetContainer.field_u >> 1, NetworkArchiveRequest.field_w >> 1, 92, SpriteState.field_t, 10, 20);
              ClientTimingAndSocketCleanupState.resetFrameTiming(62);
              return false;
            }
            if (ReflectionCheckQueueAndPalette.registerGameMenuLayouts(true)) {
              int var4 = 0;
              while (true) {
                if (var4 < 8) {
                  GlyphMask.menuScreens[var4] = new MenuScreen(var4);
                  var4++;
                  if (!var5) {
                    continue;
                  }
                } else {
                  HardwareMeshRenderer.activeMenuId = 0;
                  OpenGlRenderSprite.setTargetFrameRate(50, -113);
                }
                break;
              }
              OpenGlEffectTextureData.checkRendererSetupGuard(10536, 50);
            }
            if (FlightSession.rendererManager.getActiveRenderer((byte) 113) == null) {
              FlightSession.rendererManager.updateRendererForActiveCanvas(-23);
              return false;
            }
            ScoreSubmission.createRendererResources(118);
            FlightGameAndAccountPacketState.flightSession = new FlightSession();
            QueuedArchivePayload.playClientMusicTrack(FlightMusicTrackBank.musicTracks[0], 27966, true);
            return true;
          }
          int var4Lifetime1 = 0;
          while (true) {
            if (var4Lifetime1 >= 3) {
              var4Lifetime1 = 0;
              break;
            }
            if (!var5) {
              if (FlightMusicTrackBank.musicTracks[var4Lifetime1] != null &&
                !DualLinkNode.field_e.field_n.prepareTrackSamples(-1, 176400, FlightMusicTrackBank.musicTracks[var4Lifetime1], GrowableIntArray.musicPatchArchive, GameAudioAndLoadingImageState.loadingSoundCache)) {
                ClientTimingAndSocketCleanupState.resetFrameTiming(74);
                return false;
              }
              var4Lifetime1++;
              continue;
            }
            break;
          }
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var4Lifetime1 >= 3))) {
            stackIn_109_0 = null;
            if (!var5) {
              if (stackIn_109_0 != FlightMusicTrackBank.musicTracks[var4Lifetime1] &&
                !DualLinkNode.field_e.field_p.prepareTrackSamples(-1, 176400, FlightMusicTrackBank.musicTracks[var4Lifetime1], GrowableIntArray.musicPatchArchive, GameAudioAndLoadingImageState.loadingSoundCache)) {
                ClientTimingAndSocketCleanupState.resetFrameTiming(120);
                return false;
              }
              var4Lifetime1++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            DualLinkNode.field_e.field_n.releasePatchSampleIds(0);
            DualLinkNode.field_e.field_p.releasePatchSampleIds(0);
            GameAudioAndLoadingImageState.loadingSoundCache = null;
            stackIn_109_0 = null;
          }
          GrowableIntArray.musicPatchArchive = (ResourceArchive) (stackIn_109_0);
          ClientTimingAndSocketCleanupState.resetFrameTiming(77);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var3), "AceOfSkies.J(" + obfuscationGuard + ',' + initializeAfterDownload + ')');
        }
    }

    final static void writeLoginRequest(int param0, boolean param1, LoginCredentials param2, boolean param3, int param4) {
        String stackIn_32_2 = null;
        try {
          if (param4 != -12209) {
            return;
          }
          EditableTextField.field_w[0] = OpenGlMaterialEffectManager.field_h.nextInt();
          EditableTextField.field_w[1] = OpenGlMaterialEffectManager.field_h.nextInt();
          HardwareVertexLayout.field_c.position = 0;
          EditableTextField.field_w[3] = (int)FixedPointOrientationSupport.field_a;
          EditableTextField.field_w[2] = (int)(FixedPointOrientationSupport.field_a >> 32);
          HardwareVertexLayout.field_c.writeInt((byte) 50, EditableTextField.field_w[0]);
          HardwareVertexLayout.field_c.writeInt((byte) 41, EditableTextField.field_w[1]);
          HardwareVertexLayout.field_c.writeInt((byte) 113, EditableTextField.field_w[2]);
          HardwareVertexLayout.field_c.writeInt((byte) 45, EditableTextField.field_w[3]);
          LayeredWidgetStyle.writeClientRandomSeed((byte) -1, HardwareVertexLayout.field_c);
          HardwareVertexLayout.field_c.writeShort(param0, 23385);
          param2.writeLoginCredentials(HardwareVertexLayout.field_c, true);
          LegacyOpenGlCubeTexture.outgoingPacket.position = 0;
          if (param1) {
            LegacyOpenGlCubeTexture.outgoingPacket.writeByte(-1336879960, 18);
          }
          if (!param1 ||
            obfuscationControl) {
            LegacyOpenGlCubeTexture.outgoingPacket.writeByte(-1336879960, 16);
          }
          LegacyOpenGlCubeTexture.outgoingPacket.position = LegacyOpenGlCubeTexture.outgoingPacket.position + 2;
          int var5_int = LegacyOpenGlCubeTexture.outgoingPacket.position;
          LegacyOpenGlCubeTexture.outgoingPacket.writeInt((byte) 126, MidiNoteMask.field_g);
          LegacyOpenGlCubeTexture.outgoingPacket.writeLong((byte) -102, BoundedRandomAccessFile.field_a);
          int var6 = 0;
          if (ClientTimingAndSocketCleanupState.field_h) {
            var6 = var6 | 1;
          }
          if (HighscoreNameEntry.field_a) {
            var6 = var6 | 4;
          }
          if (param3) {
            var6 = var6 | 8;
          }
          if (ClientInputSnapshot.field_b != null) {
            var6 = var6 | 16;
          }
          LegacyOpenGlCubeTexture.outgoingPacket.writeByte(-1336879960, var6);
          String var7 = RendererTransform.readSavedAppletSettings(EditableTextField.getActiveApplet(114), false);
          if (null == var7) {
            var7 = "";
          }
          LegacyOpenGlCubeTexture.outgoingPacket.writeString(param4 ^ 12191, var7);
          if (ClientInputSnapshot.field_b != null) {
            LegacyOpenGlCubeTexture.outgoingPacket.writePrefixedString(false, ClientInputSnapshot.field_b);
          }
          ScorchSpriteDataState.writeRsaPacketPayload(FloatFramebufferEffect.field_j, UpdateConnectionTextAndLoginModulus.field_a, LegacyOpenGlCubeTexture.outgoingPacket, HardwareVertexLayout.field_c, param4 + 12313);
          LegacyOpenGlCubeTexture.outgoingPacket.backpatchShortLength(false, LegacyOpenGlCubeTexture.outgoingPacket.position - var5_int);
          AccountServiceResult.flushOutgoingGamePackets(param4 + 12171, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_31_0 = var5;
          StringBuilder stackIn_31_1 = new StringBuilder().append("AceOfSkies.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final void advanceGame(int obfuscationGuard) {
        boolean var3 = (obfuscationControl);
        try {
          if (PasswordInstructionsAndReloadLabels.field_d >= 2 &&
            FramePresentationException.heldKeys[41]) {
            FullscreenFocusNoticeAndAudioState.field_a = true;
            DraggableWidgetContainer.field_D = 16777215;
          }
          if (obfuscationGuard != 9046) {
            this.initializeGameResources((byte) -122);
          }
          if (MenuScreen.field_g.first(obfuscationGuard + 268426409) != null) {
            int fieldTemp$0 = FloatFramebufferEffect.field_h + 1;
            FloatFramebufferEffect.field_h = FloatFramebufferEffect.field_h + 1;
            if (fieldTemp$0 == 256) {
              FloatFramebufferEffect.field_h = 0;
              MenuScreen.field_g.removeFirst(obfuscationGuard ^ 9001);
            }
          }
          if (MenuTransitionAndNameHash.field_b == 0) {
            FlightSession stackIn_23_0 = FlightGameAndAccountPacketState.flightSession;
            boolean stackIn_23_1 = true;
            boolean stackIn_24_2 = (HardwareMeshRenderer.activeMenuId == -1);
            ((FlightSession) (Object) stackIn_23_0).advanceSession(stackIn_23_1, stackIn_24_2);
            if (HardwareMeshRenderer.activeMenuId != OpenGlFoamWaterReflectionEffect.nextMenuId) {
              AffineTransform3D.menuTransitionTicks = AffineTransform3D.menuTransitionTicks + 1;
              if (AffineTransform3D.menuTransitionTicks != 40) {
                return;
              }
              if (HardwareMeshRenderer.activeMenuId == 2) {
                PerlinNoiseGenerator.activeHighscoreQuery = null;
              }
              HardwareMeshRenderer.activeMenuId = OpenGlFoamWaterReflectionEffect.nextMenuId;
              AffineTransform3D.menuTransitionTicks = 0;
              if (!var3) {
                return;
              }
            }
            if (-1 == HardwareMeshRenderer.activeMenuId) {
              return;
            }
            GlyphMask.menuScreens[HardwareMeshRenderer.activeMenuId].advanceMenu(-25039);
            if (!var3) {
              return;
            }
          }
          if (MenuTransitionAndNameHash.field_b == 1) {
            AffineTransform3D.menuTransitionTicks = AffineTransform3D.menuTransitionTicks + 1;
            if (40 != AffineTransform3D.menuTransitionTicks) {
              return;
            }
            if (HardwareRendererNativeHeap.isSessionOverlayVisible(true)) {
              OpenGlAssemblyProgram.beginLoginFromGuest(-1316);
              if (var3) {
                StrongCacheReference.leaveOfflineEntryForLogin((byte) 9);
              }
            } else {
              StrongCacheReference.leaveOfflineEntryForLogin((byte) 9);
            }
            MenuTransitionAndNameHash.field_b = 2;
            if (!var3) {
              return;
            }
          }
          if (MenuTransitionAndNameHash.field_b != 2) {
            AffineTransform3D.menuTransitionTicks = AffineTransform3D.menuTransitionTicks - 1;
            if (AffineTransform3D.menuTransitionTicks != 0) {
              return;
            }
            MenuTransitionAndNameHash.field_b = 0;
            if (!var3) {
              return;
            }
          }
          if (!RadialSelectorWidget.isOfflineEntrySelected(true)) {
            HardwareVertexLayout.field_b = WidgetAppearanceLayer.queueAchievementStateRequest(false, 4);
            if (FlightGameAndAccountPacketState.flightSession != null) {
              FlightGameAndAccountPacketState.flightSession.submitFinalScore(-8);
            }
            HardwareMeshRenderer.activeMenuId = DialogFontAndRenderState.field_c;
            if (HardwareMeshRenderer.activeMenuId == -2) {
              HardwareMeshRenderer.activeMenuId = 0;
              PerlinNoiseGenerator.updateFullscreenDisplayMode((byte) -103, false);
              if (var3) {
                HardwareMeshRenderer.activeMenuId = ModulateTextureOperationState.field_b;
              }
            }
          } else {
            HardwareMeshRenderer.activeMenuId = ModulateTextureOperationState.field_b;
          }
          AffineTransform3D.menuTransitionTicks = 39;
          OpenGlFoamWaterReflectionEffect.nextMenuId = HardwareMeshRenderer.activeMenuId;
          MenuTransitionAndNameHash.field_b = 3;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var2), "AceOfSkies.G(" + obfuscationGuard + ')');
        }
    }

    final void initializeClient(int obfuscationGuard) {
        try {
          this.initializeClientFramework(-13, 2, 18, 10, 3, 0, 1);
          MidiPcmStream var2 = new MidiPcmStream();
          MidiPcmStream var3 = new MidiPcmStream();
          var2.setChannelProgram(128, false, 9);
          var3.setChannelProgram(128, false, 9);
          ModelMeshGeometry.initializeClientAudio(22050, true, (java.awt.Component) ((Object) OpenGlFoamWaterReflectionEffect.field_f), AccountValidationOutcome.field_b, 32767, new CrossfadingMidiPcmStream(var2, var3));
          if (obfuscationGuard != 28060) {
            AceOfSkies.writeLoginRequest(-33, true, (LoginCredentials) null, true, 99);
          }
          AchievementsAndPreviousLabels.field_b = 16777215;
          AchievementDescriptionsAndLogoMeshes.field_a = 15632639;
          SpriteState.field_t = 16777215;
          this.configureOptionalPacketHandlers((byte) 62, false, true, true, false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException runtimeException = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "AceOfSkies.I(" + obfuscationGuard + ')');
        }
    }

    final void releaseClientStatics(int obfuscationGuard) {
        boolean var3 = (obfuscationControl);
        try {
          IntegerPayloadNode.clearStaticReferences((byte) -126);
          IntrusiveDeque.clearStaticReferences(obfuscationGuard - 39323);
          FramePresentationException.clearStaticReferences((byte) -70);
          RenderStateStack.clearStaticReferences(18598);
          GraphicsRenderer.clearStaticReferences(true);
          DefaultSteeringModeState.clearStaticReferences(62);
          RendererManager.clearStaticReferences(true);
          CancelCaptionAndSpriteAssets.clearStaticReferences(8664);
          ModulateTextureOperationState.clearStaticReferences((byte) 76);
          NearestTextureFilterState.clearStaticReferences(true);
          CommonUiArchiveAndFontState.clearStaticReferences(2801);
          CurrentAppletReference.clearStaticReferences((byte) -118);
          GameKeyHandler.clearStaticReferences(127);
          SavedGameListAndBlendState.clearStaticReferences(-79);
          NetworkGameClient.clearStaticReferences(obfuscationGuard ^ -31983);
          ClientException.clearClientExceptionSharedReferences(false);
          GameAppletShell.clearAppletSharedReferences((byte) 104);
          JaggrabDownloader.clearStaticReferences(obfuscationGuard ^ -19469);
          MouseInputHandler.clearMouseInputSharedText(obfuscationGuard ^ 19471);
          MouseWheelInput.clearStaticReferences(obfuscationGuard ^ 19558);
          SoftwareRasterizer.clearStaticReferences();
          ResourceArchive.clearStaticReferences((byte) -73);
          TitleFontSpriteDataState.clearStaticReferences(480);
          AchievementsAndPreviousLabels.clearStaticReferences((byte) -108);
          PacketBuffer.clearStaticReferences(true);
          NoiseOctavesAndDiscardPrompts.clearStaticReferences(-92);
          LevelRingSpriteDataState.clearStaticReferences(2483);
          MusicAndSampleBankState.clearStaticReferences(13748);
          CommonUiArchiveAndFullscreenState.clearStaticReferences((byte) 34);
          EndGameCaptionState.clearEndGameCaption((byte) -122);
          ClientUpdateNoticeState.clearStaticReferences((byte) 105);
          PointerListenerState.clearStaticReferences((byte) -90);
          CommonUiAssetLoader.clearUiAssetLoaderCaption(18567);
          SavedGameEntry.clearStaticReferences((byte) 125);
          PasswordEmailWarningState.resetStaticState(obfuscationGuard - 31434);
          RenderbufferIdScratch.clearStaticReferences(-7978);
          RasterBuffer.clearStaticReferences((byte) 48);
          ArchiveLoadingProgress.clearStaticReferences(0);
          ViewportSizingController.clearViewportStaticReferences(0);
          SoundCache.resetStaticState(false);
          MenuScreen.clearStaticReferences((byte) 85);
          FlightSession.releaseStaticReferences(32458);
          SpriteWidthAndTextureCoordinateState.clearStaticReferences(0);
          IntrusiveNode.clearDeclaredStaticReferences(-45);
          ArchiveNetworkClient.clearArchiveNetworkSharedReferences(6);
          DiskCacheWorker.clearDiskCacheWorkerSharedReferences(obfuscationGuard - 19473);
          ArchiveSourceManager.clearStaticReferences(obfuscationGuard - 34460);
          BufferedRandomAccessFile.clearStaticReferences(0);
          BufferedSocket.clearStaticReferences((byte) -128);
          RendererBitmapFont.clearStaticReferences(5);
          BitmapFontMetrics.clearFontMetricsSharedReferences(126);
          MidiPcmStream.clearStaticReferences(-543142776);
          IntrusiveNodeHashTable.clearStaticReferences(82);
          MidiNote.clearStaticReferences((byte) 101);
          MidiFileReader.clearStaticReferences();
          MusicPatchPcmStream.clearStaticReferences((byte) 113);
          AudioOutput.clearStaticReferences();
          PlayerNameLengthWarningState.clearStaticReferences(false);
          MenuInputState.clearStaticReferences(-126);
          PlayerNameValidationNode.clearStaticReferences(108);
          SoftwareViewportPanel.clearStaticReferences(0);
          MenuCaptionState.clearStaticReferences((byte) -56);
          BitmapFont.releaseTextScratchStorage();
          OpenGlVolumeTextureData.clearStaticReferences((byte) 89);
          ActiveWidgetDragState.clearStaticReferences((byte) 104);
          ArchiveIndex.clearStaticReferences(0);
          GzipInflater.clearStaticReferences(false);
          ArchiveProvider.clearStaticReferences(-61);
          PasswordInstructionsAndReloadLabels.clearStaticReferences((byte) -109);
          RendererContextState.clearStaticReferences(true);
          FullscreenTimeoutNoticeState.clearFullscreenTimeoutSharedReferences(8192);
          QuickChatParameterTypes.clearStaticReferences((byte) 109);
          ContactUpdatesAndLoginState.clearLoginAndAudioReferences((byte) 123);
          ModalDialogHost.clearStaticReferences(110);
          AccountCreationResultPanel.clearStaticReferences(85);
          ProgressDialog.clearProgressDialogMessages(11617);
          StandardContentDialog.resetStaticState(false);
          ProgressMessageDialog.clearDeclaredStaticReferences((byte) 105);
          AccountRegistrationPanel.clearRegistrationPanelSharedReferences(11663);
          GuestPlayConfirmationForm.clearStaticReferences((byte) -110);
          LoginPanel.clearStaticReferences(96);
          DisplayNameSelectionPanel.clearStaticReferences(-33);
          LoginIdentifierInput.clearStaticReferences(0);
          ClientWidgetTheme.clearStaticReferences(-128);
          AccountResultAndClientResetState.clearStaticReferences((byte) 62);
          VorbisSample.clearStaticReferences();
          GameAudioAndLoadingImageState.clearStaticReferences(-122);
          Bullet.clearStaticReferences(24);
          ScorchMark.clearStaticReferences((byte) -44);
          FlightBody.clearFlightBodySharedAssets(true);
          Aircraft.clearStaticReferences(20);
          Pickup.clearStaticReferences(256);
          SmokeParticle.clearSmokeParticleSharedReference(0);
          ClientInputSnapshot.clearStaticReferences((byte) 52);
          CipherPacketBuffer.clearStaticReferences((byte) 122);
          AccountTermsNoticeState.resetStaticState(obfuscationGuard - 19469);
          SpriteDecodeWidthAndCanvasPaintState.resetStaticState(240);
          FlightGameAndAccountPacketState.clearStaticReferences((byte) 110);
          FullscreenFocusNoticeAndAudioState.clearStaticReferences(20525);
          ScorchSpriteDataState.clearStaticReferences((byte) -72);
          TaggedUiOptionAndLogoState.clearStaticReferences((byte) 50);
          LoginCredentials.clearStaticReferences((byte) -5);
          GlyphMask.clearGlyphMaskStatics(0);
          AchievementDescriptionsAndLogoMeshes.clearStaticReferences(0);
          MenuInputAndCaptionState.clearStaticReferences(obfuscationGuard - 19552);
          PasswordPlayerNameWarningState.clearStaticReferences(0);
          LoginIdentifierAndAudioState.clearStaticReferences((byte) 64);
          ReflectionAndCountryListState.clearReflectionAndCountryListReference(-12029);
          PcmOutputWorker.resetStaticState(9);
          SynthesizedSoundInstrument.clearStaticReferences();
          VorbisFloor.clearStaticReferences();
          DualLinkNode.releaseDeclaredStaticReferences(14349);
          IndexedSpriteState.clearStaticReferences(-103);
          SecondaryNodeDeque.clearStaticReferences(-61);
          NetworkArchiveRequest.clearStaticReferences((byte) 78);
          SectorCacheStore.clearStaticReferences(-126);
          CachedArchiveProvider.clearCachedArchiveProviderSharedReferences((byte) 122);
          BoundedRandomAccessFile.clearStaticReferences((byte) 117);
          UpdateConnectionTextAndLoginModulus.clearStaticReferences((byte) -53);
          ArchiveRequest.resetStaticState((byte) 34);
          PowerIconSpriteDataState.clearStaticReferences(false);
          TriangleRasterViewport.clearStaticReferences();
          AccountInputAndTooltipState.resetStaticState(-101);
          InstructionsCaptionAndCounter.resetStaticState((byte) 127);
          ModelMeshGeometry.clearMeshGeometrySharedReferences(true);
          AppletSessionCookieAndExit.clearStaticReferences(6537);
          TooltipTimingAndCalendarState.resetStaticState((byte) 118);
          PlayerNameCharacterWarningState.clearStaticReferences(-80);
          AccountDialogInputState.clearAccountDialogInputReferences((byte) 28);
          AgeAndCancelLabels.clearStaticReferences(obfuscationGuard ^ -14224);
          ClientErrorAndReconnectState.clearStaticReferences(32342);
          GuestPlayPromptState.clearStaticReferences(-12546);
          ContactRecordBase.clearStaticReferences(false);
          SecondaryKeyHashTable.clearStaticReferences(1020);
          GameCanvas.resetStaticState(true);
          KeyboardIconAndPasswordTextState.clearStaticReferences(-7);
          IntKeyLookup.clearStaticReferences(88);
          ByteStorage.clearStaticReferences(-124);
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.clearStaticReferences(16);
          ReflectionCheckRequest.clearStaticReferences(-15388);
          GameAudioAndFullscreenSupport.clearStaticReferences(-1);
          ToggleBoxPainter.clearTogglePainterSharedResources(true);
          LayeredWidgetStyle.clearStaticReferences(false);
          InteractiveWidget.clearInteractiveWidgetReference(111);
          SingleChildWidgetContainer.resetStaticState(0);
          ResizableModalDialog.clearStaticReferences(true);
          ModalDialog.clearStaticReferences((byte) -76);
          DequeWidgetContainer.clearDequeWidgetSharedText(true);
          IntrusiveDequeCursor.clearStaticReferences(32041);
          MenuTransitionAndNameHash.clearMenuTransitionReference(2334);
          ExternalUrlLauncher.clearExternalUrlSharedReference(false);
          QuickChatPhraseDefinition.clearStaticReferences(false);
          LoginCredentialsAndLogoAudio.clearPublisherAudioPreference(6337);
          WeightedObjectCache.clearWeightedCacheSharedReference(6408);
          HuffmanDecodeTree.clearStaticReferences(obfuscationGuard - 18291);
          BackgroundRenderSprites.clearStaticReferences(-92);
          FlightMusicTrackBank.clearStaticReferences((byte) 109);
          SocketConnector.clearStaticReferences(105);
          ImageProducerRasterBuffer.clearDeclaredStaticReferences((byte) -55);
          DisplayMode.clearStaticReferences((byte) 127);
          MidiNoteMask.clearMidiNoteMaskSharedReferences(false);
          WhirlpoolHasher.clearStaticReferences(true);
          InstrumentPatch.clearStaticReferences(0);
          InstrumentEnvelope.clearStaticReferences((byte) -116);
          InstructionsAndAccountPromptText.clearStaticReferences(4);
          ConfirmPasswordLabelState.clearStaticReferences(true);
          TextureMaterialDefinition.clearStaticReferences(-102);
          LabeledWidgetContainer.clearStaticReferences(14912);
          ValidatedTextField.clearStaticReferences(true);
          EditableTextField.clearEditableTextFieldSharedReferences((byte) -106);
          ContentTransitionDialog.clearContentTransitionDialogReferences(12);
          NameSuggestionsPanel.clearStaticReferences(false);
          ValidationStatusIcon.clearStaticReferences(4096);
          ValidationStatusWidget.clearStaticReferences(obfuscationGuard + 1927864887);
          TextFieldValidator.clearStaticReferences(14695);
          IndexedSpritePixelScratch.clearDecodedSpriteScratch((byte) 28);
          RegistrationAgreementPane.clearStaticReferences((byte) 105);
          RadialSelectorWidget.clearRadialSelectorSharedReference(-96);
          TickScaleInputWidget.clearStaticReferences(true);
          SoundFilter.clearStaticReferences();
          NativeLibraryArchiveAndMembershipState.clearStaticReferences(true);
          CanvasImageBuffer.clearStaticReferences(obfuscationGuard ^ 21630);
          SoftwareFramebuffer.clearStaticReferences(24);
          RendererTransform.clearDeclaredStaticReferences(obfuscationGuard - 19411);
          OpenGlRenderer.clearStaticReferences(32598);
          OpenGlTextureCache.clearStaticReferences(64);
          OpenGlMaterialEffectManager.clearStaticReferences(116);
          OpenGlFramebufferEffectManager.clearStaticReferences((byte) -3);
          FloatFramebufferEffect.clearStaticReferences((byte) -66);
          OpenGlDynamicVertexResources.clearDynamicVertexResourceStatics(obfuscationGuard ^ 14407);
          OpenGlNormalMapGenerator.clearStaticReferences(true);
          OpenGlRenderSprite.clearOpenGlSpriteSharedAssets(-128);
          OpenGlAffineTransform.clearStaticReferences((byte) -95);
          FixedFunctionOpenGlTexture.clearStaticReferences((byte) -63);
          LegacyOpenGlCubeTextureProvider.clearSharedSpriteDecodeDimensions(false);
          LegacyOpenGlCubeTexture.clearStaticReferences(-107);
          VertexAttributeFormat.clearStaticReferences(obfuscationGuard - 32254);
          BufferElementType.clearBufferElementTypeState((byte) -86);
          HardwareWaterTextureResources.clearStaticReferences(true);
          AffineTransform3D.clearStaticReferences(0);
          DialogFontAndRenderState.clearStaticReferences((byte) 23);
          BlendFactorAndModelDecodeSupport.clearDeclaredStaticReferences((byte) -112);
          OpenGlTextureCombineMode.resetStaticState(obfuscationGuard - 19344);
          HardwareTextureCache.clearTextureCacheSharedReference(126);
          RenderEffect.clearDeclaredStaticReferences((byte) 91);
          HardwareCubeTextureProvider.clearStaticReferences(true);
          HardwareQuadBuffers.clearStaticReferences(-8192);
          HardwareVertexLayout.clearStaticReferences(false);
          HardwareMeshRenderer.resetStaticState(-30534);
          TextureComponentLayout.clearStaticReferences(30714);
          TextureCombineSource.clearTextureCombineSourceStatics(obfuscationGuard - 46603);
          PrimitiveTopology.clearTopologySharedData(-6411);
          HardwareOpenGlRenderer.clearStaticReferences(obfuscationGuard ^ 19581);
          OpenGlVertexBuffer.clearStaticReferences(-33);
          RichTextLayout.clearStaticReferences(0);
          DirectByteStorage.clearDeclaredStaticReferences(85);
          GrowableIntArray.clearStaticReferences((byte) -44);
          DraggableWidgetContainer.resetDeclaredStaticState(65793);
          DropTargetWidgetContainer.clearStaticReferences((byte) -66);
          QuickChatParameterType.clearStaticReferences(-29373);
          IterableNodeHashTable.clearStaticReferences(true);
          IterableDualLinkDeque.clearStaticReferences((byte) -127);
          CacheReference.resetStaticState(obfuscationGuard ^ obfuscationGuard);
          StrongCacheReference.clearStaticReferences((byte) -122);
          SoftCacheReference.clearStaticReferences(255);
          ReflectionCheckQueueAndPalette.clearStaticReferences((byte) -44);
          LoginCaptionsAndSpriteLoader.resetStaticState((byte) 119);
          BalancedNoticeTextWrapper.clearInstrumentLoadingCaption((byte) 8);
          ScrollingSoftwareTexture.clearStaticReferences();
          SoftwareDepthBuffer.clearStaticReferences(-28819);
          ClientConnectionAndThemeState.clearStaticReferences((byte) -126);
          NativeResourceNodeBase.clearNativeResourceNodeSharedText(27354);
          VertexDataBuffer.clearStaticReferences(obfuscationGuard - 19583);
          OpenGlRendererShaderProgram.clearStaticReferences(true);
          FramebufferEffect.clearStaticReferences(-118);
          OpenGlMaterialEffect.clearStaticReferences(30);
          LegacyOpenGlWaterTextureBank.clearStaticReferences(5575);
          OpenGlEffectTextureData.clearStaticReferences(126);
          OpenGlPbuffer.clearPbufferStatics(obfuscationGuard ^ -19569);
          OpenGlDisplayListBlock.clearDisplayListSharedReference(true);
          TextureProviderBase.clearStaticReferences((byte) 63);
          OpenGlVertexArrayBuffer.clearStaticReferences(34962);
          OpenGlVertexBufferObject.clearVertexBufferStatics((byte) 89);
          OpenGlClientVertexSource.clearStaticReferences(-21649);
          OpenGlAnimatedTextureProgramEffect.resetStaticState(66);
          ProceduralTextureNode.clearStaticReferences(false);
          PerlinNoiseGenerator.clearStaticReferences((byte) -58);
          WidgetMenuEntryAndDisplayState.clearStaticReferences((byte) -77);
          OpenGlAnimatedDepthTextureEffect.clearDeclaredStaticReferences(1822);
          LegacyOpenGlTexture1D.clearStaticReferences(122);
          OpenGlScrollingTextureEffect.clearDeclaredStaticReferences(obfuscationGuard ^ -15995);
          OpenGlUnlitMaterialEffect.clearUnlitMaterialSharedReferences(9216);
          OpenGlReflectionCubeMapEffect.clearDeclaredStaticReferences(obfuscationGuard - 19447);
          OpenGlWaterFogVertexEffect.clearDeclaredStaticReferences(103);
          OpenGlWaterReflectionEffect.clearWaterReflectionSharedAssets(0);
          OpenGlFoamWaterReflectionEffect.resetStaticState((byte) -47);
          OpenGlRendererShader.clearStaticReferences(32683);
          CanvasListenerRegistration.clearStaticReferences(true);
          TextureFilter.clearStaticReferences(obfuscationGuard - 19345);
          HardwareRendererNativeHeap.clearNativeHeapSharedReferences(-12085);
          RendererSelectionState.clearStaticReferences(-24169);
          SeededGradientNoiseSampler.clearDeclaredStaticReferences(127);
          HardwareRenderSprite.clearHardwareSpriteSharedText(16523);
          HardwareUnlitEffect.clearStaticReferences(-95);
          HardwareAnimatedVolumeEffect.clearStaticReferences(true);
          HardwareReflectionCubeMapEffect.clearStaticReferences(true);
          HardwareTextureFallbackEffect.clearStaticReferences((byte) 15);
          RidgedNoiseVolume.clearStaticReferences((byte) -75);
          FixedPointNoiseVolumeGenerator.clearNoiseGeneratorStatics(true);
          TurbulenceNoiseVolume.clearTurbulenceVolumeStatics(obfuscationGuard - 12162);
          NoisePlaneSampler.clearStaticReferences(-28739);
          CloudSpriteAndClientFlagState.clearStaticReferences(obfuscationGuard ^ 21852);
          OpenGlRectangleTexture.resetStaticState(true);
          OpenGlCubeTexture.clearStaticReferences(true);
          OpenGlVolumeTexture.clearStaticReferences(126);
          OpenGlUnderwaterEffect.clearStaticReferences(obfuscationGuard + 5851);
          OpenGlAssemblyProgram.clearAssemblyProgramStatics(39);
          OpenGlEnvironmentWaterEffect.clearStaticReferences((byte) 125);
          OpenGlShaderProgram.clearStaticReferences(obfuscationGuard - 52006);
          OpenGlBuffer.clearDeclaredStaticReferences(107);
          OpenGlIndexBuffer.clearStaticReferences((byte) 80);
          OpenGlVertexLayout.clearStaticReferences(400);
          NodeHashTableIterator.clearStaticReferences(19592);
          DualLinkDequeIterator.clearStaticReferences((byte) 116);
          SoftwareScanlineMask.clearStaticReferences((byte) -59);
          OpenGlTextureMask.clearTextureMaskStatics(obfuscationGuard ^ -19509);
          FixedCapacityNodeCache.clearStaticReferences(0);
          OpenGlShaderObject.clearStaticReferences(1);
          RendererAuxiliaryCacheEntry.clearStaticReferences(20370);
          RenderStateSnapshot.clearRenderStateStatics(25613);
          HighscoreQuery.clearStaticReferences((byte) 35);
          HighscoreNameEntry.clearHighscoreNameEntryAssets(-11760);
          SoundPlayback.clearStaticReferences(32081);
          FramedButtonPainter.clearStaticReferences(true);
          UnderlinedActionTextPainter.clearStaticReferences(true);
          FramedTextFieldPainter.clearStaticReferences(111);
          MaskedPasswordFieldPainter.clearStaticReferences((byte) -128);
          CheckboxPainter.clearStaticReferences((byte) -50);
          AlphaWidgetContainer.clearStaticReferences(-86);
          ContactListEntry.clearStaticReferences((byte) -98);
          FullscreenUnavailableAndAccountState.clearStaticReferences(-91);
          MenuLabelAndSoundRandomState.clearStaticReferences((byte) 116);
          HudMessage.clearStaticReferences((byte) 117);
          AchievementSubmission.clearAchievementSubmissionStatics((byte) 121);
          RendererStateSnapshot.clearStaticReferences(3);
          AccountRequestState.releaseStatics(122);
          EmailAvailabilityRequest.clearStaticReferences((byte) 106);
          QueuedArchivePayload.clearStaticReferences(256);
          DialogMessagePane.clearDialogMessagePaneReference(-89);
          SteeringMode.clearStaticReferences(false);
          LoginIdentifierKind.clearStaticReferences(false);
          NumericLoginCredentials.clearStaticReferences(93);
          AlternateNumericLoginCredentials.clearAlternateLoginReference(0);
          NameBasedLoginCredentials.clearStaticReferences(64);
          FullscreenNoticeType.clearStaticReferences(obfuscationGuard ^ 18173);
          RasterStateSnapshot.clearStaticReferences(-125);
          LogoIntroAndResourceState.resetStaticState(250);
          ClientTimingAndSocketCleanupState.clearStaticReferences(false);
          QueuedBinaryRequest.clearStaticReferences(-93);
          WidgetAppearanceLayer.clearStaticReferences(126);
          TextLineMetrics.clearTextLineMetricsSharedReferences(-13392);
          AccountNameAvailabilityValidator.clearStaticReferences((byte) -11);
          PasswordValidator.clearStaticReferences(true);
          ConfirmedEmailAvailabilityValidator.clearStaticReferences((byte) -22);
          AgeValidator.clearAgeValidatorSharedReferences((byte) 101);
          MatchingFieldValidator.clearMatchingFieldValidatorMessages(obfuscationGuard ^ 27864);
          TextHotspotBounds.clearTextHotspotSharedReferences((byte) -125);
          AccountValidationOutcome.resetStaticState(0);
          DebouncedFieldValidator.clearDebouncedValidatorMessage((byte) -90);
          HardwareTurbulenceVolume.clearStaticReferences((byte) -27);
          IndexBufferBinding.clearStaticReferences((byte) -15);
          OpenGlRidgedNoiseVolume.clearRidgedNoiseVolumeSharedReferences((byte) -96);
          OpenGlTurbulenceVolume.clearStaticReferences((byte) 113);
          CachedArchiveBytes.clearStaticReferences(false);
          this.field_w = null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException runtimeException = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "AceOfSkies.C(" + obfuscationGuard + ')');
        }
        if (GameAppletShell.field_a != 0) {
          obfuscationControl = ((!(var3)));
        }
    }

    private final void initializeGameResources(byte obfuscationGuard) {
        try {
          if (null != LoginCredentials.field_a) {
            ModelMeshGeometry.loadLocalizedGameText(-113, LoginCredentials.field_a);
            LoginCredentials.field_a = null;
            ClientTimingAndSocketCleanupState.resetFrameTiming(38);
          }
          ClientException.field_e = true;
          PlayerNameCharacterWarningState.gameSpriteArchive = GrowableIntArray.openMasterIndexArchive(-28, 4);
          IntegerPayloadNode.gameFontMetricsArchive = GrowableIntArray.openMasterIndexArchive(-65, 5);
          OpenGlDynamicVertexResources.synthesizedSoundArchive = GrowableIntArray.openMasterIndexArchive(-31, 6);
          MidiNoteMask.vorbisSoundArchive = GrowableIntArray.openMasterIndexArchive(-76, 7);
          GrowableIntArray.musicPatchArchive = GrowableIntArray.openMasterIndexArchive(-62, 8);
          OpenGlRidgedNoiseVolume.musicTrackArchive = GrowableIntArray.openMasterIndexArchive(-81, 9);
          if (obfuscationGuard <= 43) {
            return;
          }
          OpenGlFoamWaterReflectionEffect.gameRandom = new Random(MonotonicClientClock.correctedCurrentTimeMillis(-99));
          FlightSession.rendererManager = new RendererManager(11, 12, (TextureProvider) null);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException runtimeException = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "AceOfSkies.F(" + obfuscationGuard + ')');
        }
    }

    final static long encodeBase37AccountName(CharSequence param0, int param1) {
        long stackIn_47_0 = 0L;
        String stackIn_52_2 = null;
        boolean var7 = (obfuscationControl);
        try {
          if (param1 > -12) {
            AceOfSkies.encodeBase37AccountName((CharSequence) null, -113);
          }
          long var2_long = 0L;
          int var4 = param0.length();
          int var5 = 0;
          scanLoop1: while (true) {
            boolean decompiledFrameRemainder0 = true;
            if (var4 > var5) {
              var2_long = var2_long * 37L;
              int var6 = param0.charAt(var5);
              int stackIn_38_0 = var6;
              if (var7) {
                if (stackIn_38_0 == 0) {
                  stackIn_47_0 = var2_long;
                  break scanLoop1;
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                if (stackIn_38_0 >= 65 &&
                  var6 <= 90) {
                  var2_long = var2_long + (long)(-65 + (1 + var6));
                } else if (97 <= var6 &&
                  var6 <= 122) {
                  var2_long = var2_long + (long)(-97 + (var6 + 1));
                } else {
                  if (var6 >= 48 &&
                    57 >= var6) {
                    var2_long = var2_long + (long)(var6 - 21);
                  }
                }
                if (var2_long < 177917621779460413L ||
                  var7) {
                  var5++;
                  continue;
                }
              }
            }
            if (decompiledFrameRemainder0) {
              while (true) {
                int stackIn_38_0Lifetime1 = compareLongs(0L, var2_long % 37L);
                if (stackIn_38_0Lifetime1 != 0) {
                  break;
                }
                stackIn_47_0 = var2_long;
                if (var7) {
                  break scanLoop1;
                }
                if (stackIn_47_0 == 0L) {
                  break;
                }
                var2_long = var2_long / 37L;
              }
            }
            stackIn_47_0 = var2_long;
            break;
          }
          return stackIn_47_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_51_0 = var2;
          StringBuilder stackIn_51_1 = new StringBuilder().append("AceOfSkies.D(");
          if (param0 == null) {
            stackIn_52_2 = "null";
          } else {
            stackIn_52_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_51_0), ((StringBuilder) (Object) stackIn_51_1).append(stackIn_52_2).append(',').append(param1).append(')').toString());
        }
    }

    final void renderGame(int obfuscationGuard) {
        try {
          boolean stackIn_54_0 = false;
          Throwable decompiledCaughtException = null;
          int var6_int = 0;
          String var9 = null;
          boolean var10 = (obfuscationControl);
          try {
            java.awt.Canvas var2 = HardwareVertexLayout.getActiveRenderCanvas(-8213);
            SoftwareRasterizer.clearFramebuffer();
            boolean var3 = false;
            if (OpenGlRendererNativeHeap.shouldShowClientLoadingView(true)) {
              SpriteDecodeWidthAndCanvasPaintState.drawClientStartupFrame((byte) 21, var2, FullscreenNoticeType.isFullscreenActive((byte) -94));
              return;
            }
            if (!WeightedObjectCache.field_f) {
              FullscreenFocusCanvas.drawStartupLoadingScreen(var2, -12);
              return;
            }
            if (!AccountDialogInputState.isAccountInterfaceReady((byte) -94)) {
              PasswordValidator.setLoadingProgress(-42, 100.0f, Bzip2State.field_I);
              FullscreenFocusCanvas.drawStartupLoadingScreen(var2, -12);
              return;
            }
            if (FlightSession.rendererManager.updateRendererForActiveCanvas(122)) {
              ScoreSubmission.createRendererResources(39);
            }
            GraphicsRenderer var4 = FlightSession.rendererManager.getActiveRenderer((byte) 127);
            FlightGameAndAccountPacketState.flightSession.renderSession(-16711936, false, var4);
            if (~HardwareMeshRenderer.activeMenuId != ~OpenGlFoamWaterReflectionEffect.nextMenuId) {
              if (HardwareMeshRenderer.activeMenuId != -1 &&
                AffineTransform3D.menuTransitionTicks < 30) {
                int var5_int = AffineTransform3D.menuTransitionTicks;
                var5_int = (int)(480.0 * Math.cos(3.141592653589793 * (double)var5_int / 2.0 / 30.0));
                GlyphMask.menuScreens[HardwareMeshRenderer.activeMenuId].drawMenu(-var5_int + 480, var4, -4);
              }
              if (OpenGlFoamWaterReflectionEffect.nextMenuId != -1 &&
                !(AffineTransform3D.menuTransitionTicks <= 10)) {
                int var5_intLifetime2 = AffineTransform3D.menuTransitionTicks - 40;
                var5_intLifetime2 = (int)(480.0 * Math.cos(3.141592653589793 * (double)var5_intLifetime2 / 2.0 / 30.0));
                GlyphMask.menuScreens[OpenGlFoamWaterReflectionEffect.nextMenuId].drawMenu(-var5_intLifetime2 + 480, var4, obfuscationGuard - 154);
                if (var10 &&
                  HardwareMeshRenderer.activeMenuId != -1) {
                  GlyphMask.menuScreens[HardwareMeshRenderer.activeMenuId].drawMenu(0, var4, -4);
                }
              }
            } else if (HardwareMeshRenderer.activeMenuId != -1) {
              GlyphMask.menuScreens[HardwareMeshRenderer.activeMenuId].drawMenu(0, var4, -4);
            }
            if (HardwareRendererNativeHeap.isSessionOverlayVisible(true)) {
              var3 = true;
              SoftwareRasterizer.darkenRectangleHalf(0, 0, SoftwareRasterizer.stride, SoftwareRasterizer.framebufferHeight);
              LegacyOpenGlCubeTextureProvider.drawMenuOverlayBackdrop((byte) 14);
            }
            if (0 != MenuTransitionAndNameHash.field_b) {
              var3 = true;
              int var5_intLifetime1 = 256 * AffineTransform3D.menuTransitionTicks / 40;
              if (var5_intLifetime1 > 0) {
                SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.stride, SoftwareRasterizer.framebufferHeight, 0, var5_intLifetime1);
              }
            }
            if (CheckboxPainter.scheduleSessionReconnect(obfuscationGuard + 14850) &&
              !HardwareRendererNativeHeap.isSessionOverlayVisible(true)) {
              var3 = true;
              if (CheckboxPainter.field_a != null) {
                stackIn_54_0 = true;
              } else {
                stackIn_54_0 = OpenGlRendererNativeHeap.field_e;
              }
              ProxyAuthenticationRequiredException.drawLoginOverlayBackdrop(stackIn_54_0, (byte) -37);
            }
            if (PasswordInstructionsAndReloadLabels.field_d >= 2 &&
              SoftwareFramebuffer.field_e) {
              PacketBuffer.gameFont.drawText(16777215, 1, 20, Integer.toString(OpenGlNormalCubeMapEffect.field_f), obfuscationGuard ^ 18877, 20);
            }
            IntegerPayloadNode var5 = (IntegerPayloadNode) (MenuScreen.field_g.first(268435455));
            if (null != var5) {
              int var7 = FloatFramebufferEffect.field_h;
              if (var7 < 64) {
                var6_int = var7 * 255 / 64;
                if (var10) {
                  if (var7 <= 192) {
                    var6_int = 255;
                    var6_int = (192 - var7) * 255 / 64;
                  } else {
                    var6_int = (192 - var7) * 255 / 64;
                  }
                }
              } else if (var7 <= 192) {
                var6_int = 255;
                if (var10) {
                  var6_int = (192 - var7) * 255 / 64;
                }
              } else {
                var6_int = (192 - var7) * 255 / 64;
              }
              int var8 = 45;
              boolean decompiledSharedTail0 = !(var5.field_f < 0);
              if (!decompiledSharedTail0) {
                var9 = DequeWidgetContainer.field_r;
                decompiledSharedTail0 = ((var10));
              }
              if (decompiledSharedTail0) {
                var9 = SoftwareFramebuffer.field_a[var5.field_f];
                GlyphMask.achievementSprites[var5.field_f].drawScaled(53 + (-180 + DropTargetWidgetContainer.field_u), 45, 64, 64, 0, var6_int << 24 | 16777215, 1);
                var8 += 65;
              }
              PacketBuffer.gameFont.drawParagraph(0, -180 + DropTargetWidgetContainer.field_u, var6_int << 24, true, var6_int << 24, 1, var8 - 1, 18, 0, (RenderSprite[]) null, (GlyphMask) null, 0, (int[]) null, 170, 150, var9);
              PacketBuffer.gameFont.drawParagraph(0, -180 + DropTargetWidgetContainer.field_u, var6_int << 24, true, var6_int << 24, 1, 1 + var8, 18, 0, (RenderSprite[]) null, (GlyphMask) null, 0, (int[]) null, 170, 150, var9);
              PacketBuffer.gameFont.drawParagraph(0, DropTargetWidgetContainer.field_u - 180, 16777215 | var6_int << 24, true, -1, 1, var8, 18, 0, (RenderSprite[]) null, (GlyphMask) null, 0, (int[]) null, 170, 150, var9);
            }
            if (var3) {
              if (0 == MenuTransitionAndNameHash.field_b && (!CheckboxPainter.scheduleSessionReconnect(15000) ||
                HardwareRendererNativeHeap.isSessionOverlayVisible(true))) {
                SoftwareViewportPanel.presentCenteredSoftwareViewport(var4, obfuscationGuard ^ 1150040055);
                if (var10) {
                  OpenGlMaterialEffect.drawMenuViewportComposite(obfuscationGuard ^ 105, var4);
                }
              } else {
                OpenGlMaterialEffect.drawMenuViewportComposite(obfuscationGuard ^ 105, var4);
              }
            }
            if (RendererStateSnapshot.field_b &&
              PasswordInstructionsAndReloadLabels.field_d >= 2) {
              String var6 = (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1024L + "kb/" + Runtime.getRuntime().totalMemory() / 1024L + "kb";
              PacketBuffer.gameFont.drawRightAlignedText(var6, -1, -16777216, DropTargetWidgetContainer.field_u - 10, 45, (byte) 92);
              PacketBuffer.gameFont.drawRightAlignedText(Integer.toString(OpenGlNormalCubeMapEffect.field_f), -1, -16777216, DropTargetWidgetContainer.field_u - 10, 60, (byte) 92);
            }
            if (obfuscationGuard != 150) {
              field_J = false;
            }
            try {
              var4.releaseRendererSharedScratch(obfuscationGuard - 239);
            } catch (FramePresentationException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              FramePresentationException var6_ref = (FramePresentationException) (Object) decompiledCaughtException;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            RuntimeException var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var2_ref), "AceOfSkies.A(" + obfuscationGuard + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void updateClient(int obfuscationGuard) {
        int var2_int = 0;
        boolean var3 = (obfuscationControl);
        try {
          AccountTermsNoticeState.serviceAudioOutputsAndPruneEffects(200);
          if (obfuscationGuard != 5883) {
            AceOfSkies.encodeBase37AccountName((CharSequence) null, -79);
          }
          if (null != CheckboxPainter.field_a &&
            CheckboxPainter.field_a.field_b) {
            FullscreenFocusNoticeAndAudioState.exitFullscreen(-32546);
            AlphaWidgetContainer.activateSessionOverlayMenu(8585);
          }
          boolean stackIn_15_1 = (CheckboxPainter.field_a != null);
          this.serviceFramework(stackIn_15_1, (byte) 95);
          if (DialogMessagePane.field_t) {
            this.initializeGameResources((byte) 124);
            DialogMessagePane.field_t = false;
          }
          if (OpenGlRendererNativeHeap.shouldShowClientLoadingView(true)) {
            this.updateLoginFlow(4);
            if (OpenGlRendererNativeHeap.shouldShowClientLoadingView(true)) {
              if (QuickChatPhraseDefinition.hasReachedGameplayState((byte) 32)) {
                boolean discarded$0 = this.advanceResourceLoading((byte) 59, false);
              }
              return;
            }
          }
          boolean decompiledFrameRemainder0 = true;
          if (!WeightedObjectCache.field_f) {
            EndGameCaptionState.pollAndDiscardAccountDialogResult(AccountInputAndTooltipState.field_e, false);
            decompiledFrameRemainder0 = !(!this.advanceResourceLoading((byte) -62, true));
            if (decompiledFrameRemainder0) {
              WeightedObjectCache.field_f = true;
              decompiledFrameRemainder0 = ((var3));
            }
          }
          if (decompiledFrameRemainder0) {
            boolean decompiledSharedTail0 = !(AccountDialogInputState.isAccountInterfaceReady((byte) -119));
            if (!decompiledSharedTail0) {
              if (HardwareRendererNativeHeap.isSessionOverlayVisible(true)) {
                if (0 == MenuTransitionAndNameHash.field_b) {
                  var2_int = HardwareNormalCubeMapEffect.pollSessionOverlayInput(5);
                  switch (var2_int) {
                    case 3:
                      PerlinNoiseGenerator.updateFullscreenDisplayMode((byte) -81, true);
                    default:
                      break;
                    case 4:
                      OpenGlAssemblyProgram.beginLoginFromGuest(-1316);
                      if (!var3) {
                        break;
                      }
                    case 2:
                      FullscreenFocusNoticeAndAudioState.exitFullscreen(-32546);
                      break;
                  }
                  if (!HardwareRendererNativeHeap.isSessionOverlayVisible(true)) {
                    GlyphMask.menuScreens[HardwareMeshRenderer.activeMenuId].open(true, 1);
                  }
                  decompiledFrameRemainder0 = ((var3));
                }
                if (decompiledFrameRemainder0) {
                  this.advanceGame(obfuscationGuard + 3163);
                  decompiledFrameRemainder0 = ((var3));
                }
              }
              if (decompiledFrameRemainder0) {
                if (!CheckboxPainter.scheduleSessionReconnect(obfuscationGuard + 9117)) {
                  this.advanceGame(obfuscationGuard ^ 13741);
                  decompiledFrameRemainder0 = ((var3));
                }
                if (decompiledFrameRemainder0) {
                  boolean stackIn_78_1 = (null != CheckboxPainter.field_a);
                  var2_int = this.pollAccountUiActions(stackIn_78_1, obfuscationGuard - 5990);
                  if (var2_int == 1 ||
                    2 == var2_int) {
                    if (CheckboxPainter.field_a != null) {
                      FullscreenFocusNoticeAndAudioState.exitFullscreen(-32546);
                    }
                    if (var2_int == 2) {
                      AppletSessionCookieAndExit.openQuitPage((byte) -77, EditableTextField.getActiveApplet(114));
                    }
                  }
                  decompiledSharedTail0 = ((var3));
                }
              }
            }
            if (decompiledFrameRemainder0 &&
              decompiledSharedTail0) {
              DialogMessagePane.queueStartupAchievementStateRequest(4);
              if (AccountDialogInputState.isAccountInterfaceReady((byte) -127)) {
                OpenGlVertexAttributeDescription.refreshActiveInterfaceState(-1889);
                OpenGlVertexLayout.registerSessionOverlayMenu(true);
                if (HardwareMeshRenderer.activeMenuId == 5 &&
                  NativeResourceNodeBase.field_n == 0) {
                  HardwareMeshRenderer.activeMenuId = 2;
                  Bullet.requestMenu((byte) -92, 2, false);
                }
                if (HardwareRendererNativeHeap.isSessionOverlayVisible(true)) {
                  PerlinNoiseGenerator.updateFullscreenDisplayMode((byte) -88, true);
                }
              }
            }
          }
          if (!RadialSelectorWidget.isOfflineEntrySelected(true)) {
            do {
              AchievementSubmission var2 = (AchievementSubmission) (HardwareTextureCache.field_c.removeFirst(121));
              if (null != var2) {
                PcmOutputWorker.enqueueAndWriteAchievementSubmission(var2, (byte) -117, 4);
              } else if (!var3) {
                break;
              }
            } while (!var3);
          }
          do {
            if (!ClientConnectionAndThemeState.pollIncomingGamePacket((byte) 93, PointerListenerState.field_d)) {
              AccountServiceResult.flushOutgoingGamePackets(-100, 0);
              break;
            }
            this.dispatchCommonPacket((byte) -106);
          } while (!var3);
          if (ContentTransitionDialog.shouldAttemptGameReconnect(obfuscationGuard ^ 31428)) {
            var2_int = this.reconnectAndResendRequests(16637);
            if (var2_int == 2) {
              OpenGlScrollingTextureEffect.startReconnectFlow((byte) 127);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2_ref = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var2_ref), "AceOfSkies.H(" + obfuscationGuard + ')');
        }
    }

    public AceOfSkies() {
    }

    final void shutdownClient(int obfuscationGuard) {
        try {
          MusicAndSampleBankState.stopActiveMusicStreams(0);
          if (CheckboxPainter.field_a != null) {
            FullscreenFocusNoticeAndAudioState.exitFullscreen(-32546);
          }
          CancelCaptionAndSpriteAssets.releaseCanvasAndSessionResources(-26317);
          if (obfuscationGuard > -95) {
            field_J = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var2), "AceOfSkies.E(" + obfuscationGuard + ')');
        }
    }

    static {
        field_J = true;
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
