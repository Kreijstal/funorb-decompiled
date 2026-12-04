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
          qq.a((byte) -100);
          if (OpenGlDynamicVertexResources.synthesizedSoundArchive != null) {
            if (DraggableWidgetContainer.sharedSpriteArchive.ensureIndexLoaded((byte) 95) &&
              DraggableWidgetContainer.sharedSpriteArchive.tryLoadGroupByName("basic", -14012)) {
              if (!DraggableWidgetContainer.sharedSpriteArchive.tryLoadGroupByName("arialbold14", -14012)) {
                PasswordValidator.setLoadingProgress(-124, 4.0f, qo.a(OpenGlAnimatedTextureProgramEffect.field_g, "arialbold14", DraggableWidgetContainer.sharedSpriteArchive, 13525, QuickChatParameterTypes.field_c));
                return false;
              }
              if (CachedArchiveProvider.sharedFontMetricsArchive.ensureIndexLoaded((byte) -119) &&
                CachedArchiveProvider.sharedFontMetricsArchive.tryLoadGroupByName("arialbold14", -14012)) {
                if (!DraggableWidgetContainer.sharedSpriteArchive.tryLoadGroupByName("arial13", -14012)) {
                  PasswordValidator.setLoadingProgress(-65, 4.0f, qo.a(OpenGlAnimatedTextureProgramEffect.field_g, "arial13", DraggableWidgetContainer.sharedSpriteArchive, 13525, QuickChatParameterTypes.field_c));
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
                          if (wi.gameSpriteArchive.ensureIndexLoaded((byte) 92) &&
                            wi.gameSpriteArchive.tryLoadAllGroups(0)) {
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
                              PasswordValidator.setLoadingProgress(-117, 55.0f, qo.a(OpenGlAnimatedTextureProgramEffect.field_g, "", IntegerPayloadNode.gameFontMetricsArchive, 13525, QuickChatParameterTypes.field_c));
                              return false;
                            }
                          }
                          if (decompiledFrameRemainder0) {
                            PasswordValidator.setLoadingProgress(-91, 45.0f, qo.a(TextLineMetrics.field_j, "", wi.gameSpriteArchive, 13525, HardwareQuadBuffers.field_b));
                            return false;
                          }
                        }
                        if (decompiledFrameRemainder0) {
                          PasswordValidator.setLoadingProgress(-65, 40.0f, qo.a(MouseInputHandler.field_a, "", OpenGlRidgedNoiseVolume.musicTrackArchive, 13525, GzipInflater.field_c));
                          return false;
                        }
                      }
                      if (decompiledFrameRemainder0) {
                        PasswordValidator.setLoadingProgress(-117, 30.0f, SmokeParticle.a(ff.field_a, 0, LoginCredentials.field_b, GrowableIntArray.musicPatchArchive, 81));
                        return false;
                      }
                    }
                    if (decompiledFrameRemainder0) {
                      PasswordValidator.setLoadingProgress(-99, 20.0f, qo.a(pr.field_a, "", MidiNoteMask.vorbisSoundArchive, 13525, ResourceArchive.field_c));
                      return false;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    PasswordValidator.setLoadingProgress(-86, 10.0f, qo.a(pr.field_a, "", OpenGlDynamicVertexResources.synthesizedSoundArchive, 13525, ResourceArchive.field_c));
                    return false;
                  }
                }
                if (decompiledFrameRemainder0) {
                  PasswordValidator.setLoadingProgress(-46, 5.0f, qo.a(OpenGlAnimatedTextureProgramEffect.field_g, "arial13", CachedArchiveProvider.sharedFontMetricsArchive, 13525, QuickChatParameterTypes.field_c));
                  return false;
                }
              }
              if (decompiledFrameRemainder0) {
                PasswordValidator.setLoadingProgress(-86, 5.0f, qo.a(OpenGlAnimatedTextureProgramEffect.field_g, "arialbold14", CachedArchiveProvider.sharedFontMetricsArchive, 13525, QuickChatParameterTypes.field_c));
                return false;
              }
            }
            if (decompiledFrameRemainder0) {
              PasswordValidator.setLoadingProgress(-110, 3.0f, qo.a(TextLineMetrics.field_j, "basic", DraggableWidgetContainer.sharedSpriteArchive, 13525, HardwareQuadBuffers.field_b));
              return false;
            }
          }
          if (OpenGlDynamicVertexResources.synthesizedSoundArchive != null) {
            OpenGlTextureCombineMode.a(-110);
            GameAudioAndLoadingImageState.loadingSoundCache = new SoundCache(OpenGlDynamicVertexResources.synthesizedSoundArchive, MidiNoteMask.vorbisSoundArchive);
            jf.a(-4, MidiNoteMask.vorbisSoundArchive, OpenGlDynamicVertexResources.synthesizedSoundArchive);
            OpenGlDynamicVertexResources.synthesizedSoundArchive = null;
            MidiNoteMask.vorbisSoundArchive = null;
            te.resetFrameTiming(34);
            return false;
          }
          if (OpenGlRidgedNoiseVolume.musicTrackArchive != null) {
            tg.musicTracks = new MusicTrack[3];
            tg.musicTracks[0] = MusicTrack.load(OpenGlRidgedNoiseVolume.musicTrackArchive, "", "aos_main_title");
            tg.musicTracks[1] = MusicTrack.load(OpenGlRidgedNoiseVolume.musicTrackArchive, "", "aos level_channels_v2");
            tg.musicTracks[2] = MusicTrack.load(OpenGlRidgedNoiseVolume.musicTrackArchive, "", "aos boss level");
            OpenGlRidgedNoiseVolume.musicTrackArchive = null;
            te.resetFrameTiming(102);
            return false;
          }
          if (null == GrowableIntArray.musicPatchArchive) {
            if (DraggableWidgetContainer.sharedSpriteArchive != null) {
              NodeHashTableIterator.decodeGameImagesAndFonts(IntegerPayloadNode.gameFontMetricsArchive, (byte) 77, DraggableWidgetContainer.sharedSpriteArchive, wi.gameSpriteArchive);
              MenuScreen.decodeMenuResources((byte) -56, wi.gameSpriteArchive, IntegerPayloadNode.gameFontMetricsArchive);
              IntegerPayloadNode.gameFontMetricsArchive = null;
              DraggableWidgetContainer.sharedSpriteArchive = null;
              wi.gameSpriteArchive = null;
              AffineTransform3D.a(10, 10, ka.field_a, 40, hn.field_a, RenderStateStack.menuBitmapFont, so.field_b, ResizableModalDialog.field_F, DualLinkNode.field_h, DropTargetWidgetContainer.field_u >> 1, NetworkArchiveRequest.field_w >> 1, 92, SpriteState.field_t, 10, 20);
              te.resetFrameTiming(62);
              return false;
            }
            if (ReflectionCheckQueueAndPalette.a(true)) {
              int var4 = 0;
              while (true) {
                if (var4 < 8) {
                  GlyphMask.menuScreens[var4] = new MenuScreen(var4);
                  var4++;
                  if (!var5) {
                    continue;
                  }
                } else {
                  po.activeMenuId = 0;
                  OpenGlRenderSprite.setTargetFrameRate(50, -113);
                }
                break;
              }
              OpenGlEffectTextureData.a(10536, 50);
            }
            if (FlightSession.rendererManager.a((byte) 113) == null) {
              FlightSession.rendererManager.a(-23);
              return false;
            }
            ScoreSubmission.createRendererResources(118);
            sg.flightSession = new FlightSession();
            QueuedArchivePayload.playClientMusicTrack(tg.musicTracks[0], 27966, true);
            return true;
          }
          int var4Lifetime1 = 0;
          while (true) {
            if (var4Lifetime1 >= 3) {
              var4Lifetime1 = 0;
              break;
            }
            if (!var5) {
              if (tg.musicTracks[var4Lifetime1] != null &&
                !DualLinkNode.field_e.field_n.prepareTrackSamples(-1, 176400, tg.musicTracks[var4Lifetime1], GrowableIntArray.musicPatchArchive, GameAudioAndLoadingImageState.loadingSoundCache)) {
                te.resetFrameTiming(74);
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
              if (stackIn_109_0 != tg.musicTracks[var4Lifetime1] &&
                !DualLinkNode.field_e.field_p.prepareTrackSamples(-1, 176400, tg.musicTracks[var4Lifetime1], GrowableIntArray.musicPatchArchive, GameAudioAndLoadingImageState.loadingSoundCache)) {
                te.resetFrameTiming(120);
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
          te.resetFrameTiming(77);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var3), "AceOfSkies.J(" + obfuscationGuard + ',' + initializeAfterDownload + ')');
        }
    }

    final static void a(int param0, boolean param1, LoginCredentials param2, boolean param3, int param4) {
        String stackIn_32_2 = null;
        try {
          if (param4 != -12209) {
            return;
          }
          EditableTextField.field_w[0] = OpenGlMaterialEffectManager.field_h.nextInt();
          EditableTextField.field_w[1] = OpenGlMaterialEffectManager.field_h.nextInt();
          fa.field_c.position = 0;
          EditableTextField.field_w[3] = (int)of.field_a;
          EditableTextField.field_w[2] = (int)(of.field_a >> 32);
          fa.field_c.writeInt((byte) 50, EditableTextField.field_w[0]);
          fa.field_c.writeInt((byte) 41, EditableTextField.field_w[1]);
          fa.field_c.writeInt((byte) 113, EditableTextField.field_w[2]);
          fa.field_c.writeInt((byte) 45, EditableTextField.field_w[3]);
          LayeredWidgetStyle.a((byte) -1, fa.field_c);
          fa.field_c.writeShort(param0, 23385);
          param2.writeLoginCredentials(fa.field_c, true);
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
          if (te.field_h) {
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
          String var7 = RendererTransform.readSavedAppletSettings(EditableTextField.m(114), false);
          if (null == var7) {
            var7 = "";
          }
          LegacyOpenGlCubeTexture.outgoingPacket.writeString(param4 ^ 12191, var7);
          if (ClientInputSnapshot.field_b != null) {
            LegacyOpenGlCubeTexture.outgoingPacket.writePrefixedString(false, ClientInputSnapshot.field_b);
          }
          ScorchSpriteDataState.a(FloatFramebufferEffect.field_j, pb.field_a, LegacyOpenGlCubeTexture.outgoingPacket, fa.field_c, param4 + 12313);
          LegacyOpenGlCubeTexture.outgoingPacket.backpatchShortLength(false, LegacyOpenGlCubeTexture.outgoingPacket.position - var5_int);
          AccountServiceResult.a(param4 + 12171, -1);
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
          if (ln.field_d >= 2 &&
            FramePresentationException.heldKeys[41]) {
            tt.field_a = true;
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
            FlightSession stackIn_23_0 = sg.flightSession;
            boolean stackIn_23_1 = true;
            boolean stackIn_24_2 = (po.activeMenuId == -1);
            ((FlightSession) (Object) stackIn_23_0).advanceSession(stackIn_23_1, stackIn_24_2);
            if (po.activeMenuId != OpenGlFoamWaterReflectionEffect.nextMenuId) {
              AffineTransform3D.menuTransitionTicks = AffineTransform3D.menuTransitionTicks + 1;
              if (AffineTransform3D.menuTransitionTicks != 40) {
                return;
              }
              if (po.activeMenuId == 2) {
                PerlinNoiseGenerator.activeHighscoreQuery = null;
              }
              po.activeMenuId = OpenGlFoamWaterReflectionEffect.nextMenuId;
              AffineTransform3D.menuTransitionTicks = 0;
              if (!var3) {
                return;
              }
            }
            if (-1 == po.activeMenuId) {
              return;
            }
            GlyphMask.menuScreens[po.activeMenuId].advanceMenu(-25039);
            if (!var3) {
              return;
            }
          }
          if (MenuTransitionAndNameHash.field_b == 1) {
            AffineTransform3D.menuTransitionTicks = AffineTransform3D.menuTransitionTicks + 1;
            if (40 != AffineTransform3D.menuTransitionTicks) {
              return;
            }
            if (HardwareRendererNativeHeap.a(true)) {
              OpenGlAssemblyProgram.beginLoginFromGuest(-1316);
              if (var3) {
                StrongCacheReference.c((byte) 9);
              }
            } else {
              StrongCacheReference.c((byte) 9);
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
          if (!RadialSelectorWidget.b(true)) {
            fa.field_b = WidgetAppearanceLayer.a(false, 4);
            if (sg.flightSession != null) {
              sg.flightSession.submitFinalScore(-8);
            }
            po.activeMenuId = qo.field_c;
            if (po.activeMenuId == -2) {
              po.activeMenuId = 0;
              PerlinNoiseGenerator.a((byte) -103, false);
              if (var3) {
                po.activeMenuId = ru.field_b;
              }
            }
          } else {
            po.activeMenuId = ru.field_b;
          }
          AffineTransform3D.menuTransitionTicks = 39;
          OpenGlFoamWaterReflectionEffect.nextMenuId = po.activeMenuId;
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
          this.a(-13, 2, 18, 10, 3, 0, 1);
          MidiPcmStream var2 = new MidiPcmStream();
          MidiPcmStream var3 = new MidiPcmStream();
          var2.setChannelProgram(128, false, 9);
          var3.setChannelProgram(128, false, 9);
          ModelMeshGeometry.a(22050, true, (java.awt.Component) ((Object) OpenGlFoamWaterReflectionEffect.field_f), pt.field_b, 32767, new CrossfadingMidiPcmStream(var2, var3));
          if (obfuscationGuard != 28060) {
            AceOfSkies.a(-33, true, (LoginCredentials) null, true, 99);
          }
          so.field_b = 16777215;
          hn.field_a = 15632639;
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
          pd.clearStaticReferences(62);
          RendererManager.clearStaticReferences(true);
          vl.clearStaticReferences(8664);
          ru.clearStaticReferences((byte) 76);
          jp.clearStaticReferences(true);
          CommonUiArchiveAndFontState.clearStaticReferences(2801);
          CurrentAppletReference.clearStaticReferences((byte) -118);
          GameKeyHandler.clearStaticReferences(127);
          tr.clearStaticReferences(-79);
          NetworkGameClient.clearStaticReferences(obfuscationGuard ^ -31983);
          ClientException.a(false);
          GameAppletShell.b((byte) 104);
          JaggrabDownloader.clearStaticReferences(obfuscationGuard ^ -19469);
          MouseInputHandler.a(obfuscationGuard ^ 19471);
          MouseWheelInput.clearStaticReferences(obfuscationGuard ^ 19558);
          SoftwareRasterizer.clearStaticReferences();
          ResourceArchive.clearStaticReferences((byte) -73);
          TitleFontSpriteDataState.clearStaticReferences(480);
          so.clearStaticReferences((byte) -108);
          PacketBuffer.clearStaticReferences(true);
          qh.clearStaticReferences(-92);
          LevelRingSpriteDataState.clearStaticReferences(2483);
          dt.clearStaticReferences(13748);
          uj.clearStaticReferences((byte) 34);
          ic.a((byte) -122);
          ut.clearStaticReferences((byte) 105);
          ho.clearStaticReferences((byte) -90);
          CommonUiAssetLoader.a(18567);
          s.clearStaticReferences((byte) 125);
          fj.resetStaticState(obfuscationGuard - 31434);
          RenderbufferIdScratch.clearStaticReferences(-7978);
          RasterBuffer.clearStaticReferences((byte) 48);
          ArchiveLoadingProgress.clearStaticReferences(0);
          ViewportSizingController.clearViewportStaticReferences(0);
          SoundCache.resetStaticState(false);
          MenuScreen.clearStaticReferences((byte) 85);
          FlightSession.releaseStaticReferences(32458);
          ji.clearStaticReferences(0);
          IntrusiveNode.clearDeclaredStaticReferences(-45);
          ArchiveNetworkClient.d(6);
          DiskCacheWorker.a(obfuscationGuard - 19473);
          ArchiveSourceManager.clearStaticReferences(obfuscationGuard - 34460);
          BufferedRandomAccessFile.clearStaticReferences(0);
          BufferedSocket.clearStaticReferences((byte) -128);
          RendererBitmapFont.clearStaticReferences(5);
          BitmapFontMetrics.a(126);
          MidiPcmStream.clearStaticReferences(-543142776);
          IntrusiveNodeHashTable.clearStaticReferences(82);
          MidiNote.clearStaticReferences((byte) 101);
          MidiFileReader.clearStaticReferences();
          MusicPatchPcmStream.clearStaticReferences((byte) 113);
          AudioOutput.clearStaticReferences();
          rn.clearStaticReferences(false);
          MenuInputState.clearStaticReferences(-126);
          ou.clearStaticReferences(108);
          mg.clearStaticReferences(0);
          mf.clearStaticReferences((byte) -56);
          BitmapFont.releaseTextScratchStorage();
          OpenGlVolumeTextureData.clearStaticReferences((byte) 89);
          mm.clearStaticReferences((byte) 104);
          ArchiveIndex.clearStaticReferences(0);
          GzipInflater.clearStaticReferences(false);
          ArchiveProvider.clearStaticReferences(-61);
          ln.clearStaticReferences((byte) -109);
          vu.clearStaticReferences(true);
          ur.a(8192);
          QuickChatParameterTypes.clearStaticReferences((byte) 109);
          se.a((byte) 123);
          ModalDialogHost.clearStaticReferences(110);
          AccountCreationResultPanel.clearStaticReferences(85);
          ProgressDialog.j(11617);
          StandardContentDialog.resetStaticState(false);
          ProgressMessageDialog.clearDeclaredStaticReferences((byte) 105);
          AccountRegistrationPanel.h(11663);
          GuestPlayConfirmationForm.clearStaticReferences((byte) -110);
          LoginPanel.clearStaticReferences(96);
          DisplayNameSelectionPanel.clearStaticReferences(-33);
          LoginIdentifierInput.clearStaticReferences(0);
          ClientWidgetTheme.clearStaticReferences(-128);
          ld.clearStaticReferences((byte) 62);
          VorbisSample.clearStaticReferences();
          GameAudioAndLoadingImageState.clearStaticReferences(-122);
          Bullet.clearStaticReferences(24);
          ScorchMark.clearStaticReferences((byte) -44);
          FlightBody.a(true);
          Aircraft.clearStaticReferences(20);
          Pickup.clearStaticReferences(256);
          SmokeParticle.b(0);
          ClientInputSnapshot.clearStaticReferences((byte) 52);
          CipherPacketBuffer.clearStaticReferences((byte) 122);
          we.resetStaticState(obfuscationGuard - 19469);
          pu.resetStaticState(240);
          sg.clearStaticReferences((byte) 110);
          tt.clearStaticReferences(20525);
          ScorchSpriteDataState.clearStaticReferences((byte) -72);
          eo.clearStaticReferences((byte) 50);
          LoginCredentials.clearStaticReferences((byte) -5);
          GlyphMask.clearGlyphMaskStatics(0);
          hn.clearStaticReferences(0);
          pr.clearStaticReferences(obfuscationGuard - 19552);
          mr.clearStaticReferences(0);
          ve.clearStaticReferences((byte) 64);
          ReflectionAndCountryListState.a(-12029);
          PcmOutputWorker.resetStaticState(9);
          SynthesizedSoundInstrument.clearStaticReferences();
          VorbisFloor.clearStaticReferences();
          DualLinkNode.releaseDeclaredStaticReferences(14349);
          IndexedSpriteState.clearStaticReferences(-103);
          SecondaryNodeDeque.clearStaticReferences(-61);
          NetworkArchiveRequest.clearStaticReferences((byte) 78);
          SectorCacheStore.clearStaticReferences(-126);
          CachedArchiveProvider.b((byte) 122);
          BoundedRandomAccessFile.clearStaticReferences((byte) 117);
          pb.clearStaticReferences((byte) -53);
          ArchiveRequest.resetStaticState((byte) 34);
          PowerIconSpriteDataState.clearStaticReferences(false);
          TriangleRasterViewport.clearStaticReferences();
          nh.resetStaticState(-101);
          me.resetStaticState((byte) 127);
          ModelMeshGeometry.a(true);
          rr.clearStaticReferences(6537);
          qs.resetStaticState((byte) 118);
          wi.clearStaticReferences(-80);
          b.a((byte) 28);
          dd.clearStaticReferences(obfuscationGuard ^ -14224);
          v.clearStaticReferences(32342);
          td.clearStaticReferences(-12546);
          di.clearStaticReferences(false);
          SecondaryKeyHashTable.clearStaticReferences(1020);
          GameCanvas.resetStaticState(true);
          KeyboardIconAndPasswordTextState.clearStaticReferences(-7);
          IntKeyLookup.clearStaticReferences(88);
          ByteStorage.clearStaticReferences(-124);
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.clearStaticReferences(16);
          ReflectionCheckRequest.clearStaticReferences(-15388);
          kn.clearStaticReferences(-1);
          lj.a(true);
          LayeredWidgetStyle.clearStaticReferences(false);
          InteractiveWidget.g(111);
          SingleChildWidgetContainer.resetStaticState(0);
          ResizableModalDialog.clearStaticReferences(true);
          ModalDialog.clearStaticReferences((byte) -76);
          DequeWidgetContainer.c(true);
          IntrusiveDequeCursor.clearStaticReferences(32041);
          MenuTransitionAndNameHash.a(2334);
          wc.a(false);
          QuickChatPhraseDefinition.clearStaticReferences(false);
          op.a(6337);
          WeightedObjectCache.a(6408);
          HuffmanDecodeTree.clearStaticReferences(obfuscationGuard - 18291);
          BackgroundRenderSprites.clearStaticReferences(-92);
          tg.clearStaticReferences((byte) 109);
          SocketConnector.clearStaticReferences(105);
          ImageProducerRasterBuffer.clearDeclaredStaticReferences((byte) -55);
          DisplayMode.clearStaticReferences((byte) 127);
          MidiNoteMask.a(false);
          WhirlpoolHasher.clearStaticReferences(true);
          InstrumentPatch.clearStaticReferences(0);
          InstrumentEnvelope.clearStaticReferences((byte) -116);
          bt.clearStaticReferences(4);
          nq.clearStaticReferences(true);
          uh.clearStaticReferences(-102);
          LabeledWidgetContainer.clearStaticReferences(14912);
          ValidatedTextField.clearStaticReferences(true);
          EditableTextField.d((byte) -106);
          ContentTransitionDialog.k(12);
          NameSuggestionsPanel.clearStaticReferences(false);
          ValidationStatusIcon.clearStaticReferences(4096);
          ValidationStatusWidget.clearStaticReferences(obfuscationGuard + 1927864887);
          TextFieldValidator.clearStaticReferences(14695);
          fk.a((byte) 28);
          RegistrationAgreementPane.clearStaticReferences((byte) 105);
          RadialSelectorWidget.a(-96);
          pf.clearStaticReferences(true);
          SoundFilter.clearStaticReferences();
          rj.clearStaticReferences(true);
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
          OpenGlRenderSprite.a(-128);
          OpenGlAffineTransform.clearStaticReferences((byte) -95);
          FixedFunctionOpenGlTexture.clearStaticReferences((byte) -63);
          ee.a(false);
          LegacyOpenGlCubeTexture.clearStaticReferences(-107);
          VertexAttributeFormat.clearStaticReferences(obfuscationGuard - 32254);
          BufferElementType.a((byte) -86);
          HardwareWaterTextureResources.clearStaticReferences(true);
          AffineTransform3D.clearStaticReferences(0);
          qo.clearStaticReferences((byte) 23);
          st.clearDeclaredStaticReferences((byte) -112);
          OpenGlTextureCombineMode.resetStaticState(obfuscationGuard - 19344);
          sb.a(126);
          RenderEffect.clearDeclaredStaticReferences((byte) 91);
          hr.clearStaticReferences(true);
          HardwareQuadBuffers.clearStaticReferences(-8192);
          fa.clearStaticReferences(false);
          po.resetStaticState(-30534);
          TextureComponentLayout.clearStaticReferences(30714);
          TextureCombineSource.clearTextureCombineSourceStatics(obfuscationGuard - 46603);
          PrimitiveTopology.a(-6411);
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
          iu.resetStaticState((byte) 119);
          ff.a((byte) 8);
          ScrollingSoftwareTexture.clearStaticReferences();
          SoftwareDepthBuffer.clearStaticReferences(-28819);
          ka.clearStaticReferences((byte) -126);
          NativeResourceNodeBase.f(27354);
          VertexDataBuffer.clearStaticReferences(obfuscationGuard - 19583);
          OpenGlRendererShaderProgram.clearStaticReferences(true);
          FramebufferEffect.clearStaticReferences(-118);
          OpenGlMaterialEffect.clearStaticReferences(30);
          qe.clearStaticReferences(5575);
          OpenGlEffectTextureData.clearStaticReferences(126);
          OpenGlPbuffer.clearPbufferStatics(obfuscationGuard ^ -19569);
          OpenGlDisplayListBlock.a(true);
          or.clearStaticReferences((byte) 63);
          OpenGlVertexArrayBuffer.clearStaticReferences(34962);
          OpenGlVertexBufferObject.clearVertexBufferStatics((byte) 89);
          OpenGlClientVertexSource.clearStaticReferences(-21649);
          OpenGlAnimatedTextureProgramEffect.resetStaticState(66);
          ud.clearStaticReferences(false);
          PerlinNoiseGenerator.clearStaticReferences((byte) -58);
          uf.clearStaticReferences((byte) -77);
          OpenGlAnimatedDepthTextureEffect.clearDeclaredStaticReferences(1822);
          LegacyOpenGlTexture1D.clearStaticReferences(122);
          OpenGlScrollingTextureEffect.clearDeclaredStaticReferences(obfuscationGuard ^ -15995);
          OpenGlUnlitMaterialEffect.c(9216);
          OpenGlReflectionCubeMapEffect.clearDeclaredStaticReferences(obfuscationGuard - 19447);
          OpenGlWaterFogVertexEffect.clearDeclaredStaticReferences(103);
          OpenGlWaterReflectionEffect.b(0);
          OpenGlFoamWaterReflectionEffect.resetStaticState((byte) -47);
          OpenGlRendererShader.clearStaticReferences(32683);
          pg.clearStaticReferences(true);
          TextureFilter.clearStaticReferences(obfuscationGuard - 19345);
          HardwareRendererNativeHeap.a(-12085);
          ns.clearStaticReferences(-24169);
          SeededGradientNoiseSampler.clearDeclaredStaticReferences(127);
          HardwareRenderSprite.a(16523);
          HardwareUnlitEffect.clearStaticReferences(-95);
          HardwareAnimatedVolumeEffect.clearStaticReferences(true);
          HardwareReflectionCubeMapEffect.clearStaticReferences(true);
          HardwareTextureFallbackEffect.clearStaticReferences((byte) 15);
          RidgedNoiseVolume.clearStaticReferences((byte) -75);
          FixedPointNoiseVolumeGenerator.clearNoiseGeneratorStatics(true);
          TurbulenceNoiseVolume.clearTurbulenceVolumeStatics(obfuscationGuard - 12162);
          NoisePlaneSampler.clearStaticReferences(-28739);
          na.clearStaticReferences(obfuscationGuard ^ 21852);
          OpenGlRectangleTexture.resetStaticState(true);
          OpenGlCubeTexture.clearStaticReferences(true);
          OpenGlVolumeTexture.clearStaticReferences(126);
          OpenGlUnderwaterEffect.clearStaticReferences(obfuscationGuard + 5851);
          OpenGlAssemblyProgram.clearAssemblyProgramStatics(39);
          OpenGlEnvironmentWaterEffect.clearStaticReferences((byte) 125);
          OpenGlShaderProgram.clearStaticReferences(obfuscationGuard - 52006);
          OpenGlBuffer.clearDeclaredStaticReferences(107);
          OpenGlIndexBuffer.clearStaticReferences((byte) 80);
          tq.clearStaticReferences(400);
          NodeHashTableIterator.clearStaticReferences(19592);
          DualLinkDequeIterator.clearStaticReferences((byte) 116);
          SoftwareScanlineMask.clearStaticReferences((byte) -59);
          OpenGlTextureMask.clearTextureMaskStatics(obfuscationGuard ^ -19509);
          qk.clearStaticReferences(0);
          OpenGlShaderObject.clearStaticReferences(1);
          RendererAuxiliaryCacheEntry.clearStaticReferences(20370);
          RenderStateSnapshot.clearRenderStateStatics(25613);
          HighscoreQuery.clearStaticReferences((byte) 35);
          HighscoreNameEntry.b(-11760);
          SoundPlayback.clearStaticReferences(32081);
          qb.clearStaticReferences(true);
          wg.clearStaticReferences(true);
          sl.clearStaticReferences(111);
          ul.clearStaticReferences((byte) -128);
          jf.clearStaticReferences((byte) -50);
          AlphaWidgetContainer.clearStaticReferences(-86);
          ContactListEntry.clearStaticReferences((byte) -98);
          ht.clearStaticReferences(-91);
          qq.clearStaticReferences((byte) 116);
          HudMessage.clearStaticReferences((byte) 117);
          AchievementSubmission.clearAchievementSubmissionStatics((byte) 121);
          RendererStateSnapshot.clearStaticReferences(3);
          AccountRequestState.releaseStatics(122);
          id.clearStaticReferences((byte) 106);
          QueuedArchivePayload.clearStaticReferences(256);
          DialogMessagePane.h(-89);
          SteeringMode.clearStaticReferences(false);
          LoginIdentifierKind.clearStaticReferences(false);
          NumericLoginCredentials.clearStaticReferences(93);
          AlternateNumericLoginCredentials.c(0);
          NameBasedLoginCredentials.clearStaticReferences(64);
          FullscreenNoticeType.clearStaticReferences(obfuscationGuard ^ 18173);
          RasterStateSnapshot.clearStaticReferences(-125);
          uk.resetStaticState(250);
          te.clearStaticReferences(false);
          ds.clearStaticReferences(-93);
          WidgetAppearanceLayer.clearStaticReferences(126);
          TextLineMetrics.a(-13392);
          AccountNameAvailabilityValidator.clearStaticReferences((byte) -11);
          PasswordValidator.clearStaticReferences(true);
          ConfirmedEmailAvailabilityValidator.clearStaticReferences((byte) -22);
          AgeValidator.c((byte) 101);
          MatchingFieldValidator.e(obfuscationGuard ^ 27864);
          TextHotspotBounds.a((byte) -125);
          pt.resetStaticState(0);
          DebouncedFieldValidator.b((byte) -90);
          HardwareTurbulenceVolume.clearStaticReferences((byte) -27);
          IndexBufferBinding.clearStaticReferences((byte) -15);
          OpenGlRidgedNoiseVolume.d((byte) -96);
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
            ModelMeshGeometry.a(-113, LoginCredentials.field_a);
            LoginCredentials.field_a = null;
            te.resetFrameTiming(38);
          }
          ClientException.field_e = true;
          wi.gameSpriteArchive = GrowableIntArray.a(-28, 4);
          IntegerPayloadNode.gameFontMetricsArchive = GrowableIntArray.a(-65, 5);
          OpenGlDynamicVertexResources.synthesizedSoundArchive = GrowableIntArray.a(-31, 6);
          MidiNoteMask.vorbisSoundArchive = GrowableIntArray.a(-76, 7);
          GrowableIntArray.musicPatchArchive = GrowableIntArray.a(-62, 8);
          OpenGlRidgedNoiseVolume.musicTrackArchive = GrowableIntArray.a(-81, 9);
          if (obfuscationGuard <= 43) {
            return;
          }
          OpenGlFoamWaterReflectionEffect.gameRandom = new Random(kh.correctedCurrentTimeMillis(-99));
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
            java.awt.Canvas var2 = fa.a(-8213);
            SoftwareRasterizer.clearFramebuffer();
            boolean var3 = false;
            if (OpenGlRendererNativeHeap.a(true)) {
              pu.a((byte) 21, var2, FullscreenNoticeType.a((byte) -94));
              return;
            }
            if (!WeightedObjectCache.field_f) {
              FullscreenFocusCanvas.a(var2, -12);
              return;
            }
            if (!b.b((byte) -94)) {
              PasswordValidator.setLoadingProgress(-42, 100.0f, Bzip2State.field_I);
              FullscreenFocusCanvas.a(var2, -12);
              return;
            }
            if (FlightSession.rendererManager.a(122)) {
              ScoreSubmission.createRendererResources(39);
            }
            GraphicsRenderer var4 = FlightSession.rendererManager.a((byte) 127);
            sg.flightSession.renderSession(-16711936, false, var4);
            if (~po.activeMenuId != ~OpenGlFoamWaterReflectionEffect.nextMenuId) {
              if (po.activeMenuId != -1 &&
                AffineTransform3D.menuTransitionTicks < 30) {
                int var5_int = AffineTransform3D.menuTransitionTicks;
                var5_int = (int)(480.0 * Math.cos(3.141592653589793 * (double)var5_int / 2.0 / 30.0));
                GlyphMask.menuScreens[po.activeMenuId].drawMenu(-var5_int + 480, var4, -4);
              }
              if (OpenGlFoamWaterReflectionEffect.nextMenuId != -1 &&
                !(AffineTransform3D.menuTransitionTicks <= 10)) {
                int var5_intLifetime2 = AffineTransform3D.menuTransitionTicks - 40;
                var5_intLifetime2 = (int)(480.0 * Math.cos(3.141592653589793 * (double)var5_intLifetime2 / 2.0 / 30.0));
                GlyphMask.menuScreens[OpenGlFoamWaterReflectionEffect.nextMenuId].drawMenu(-var5_intLifetime2 + 480, var4, obfuscationGuard - 154);
                if (var10 &&
                  po.activeMenuId != -1) {
                  GlyphMask.menuScreens[po.activeMenuId].drawMenu(0, var4, -4);
                }
              }
            } else if (po.activeMenuId != -1) {
              GlyphMask.menuScreens[po.activeMenuId].drawMenu(0, var4, -4);
            }
            if (HardwareRendererNativeHeap.a(true)) {
              var3 = true;
              SoftwareRasterizer.darkenRectangleHalf(0, 0, SoftwareRasterizer.stride, SoftwareRasterizer.framebufferHeight);
              ee.c((byte) 14);
            }
            if (0 != MenuTransitionAndNameHash.field_b) {
              var3 = true;
              int var5_intLifetime1 = 256 * AffineTransform3D.menuTransitionTicks / 40;
              if (var5_intLifetime1 > 0) {
                SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.stride, SoftwareRasterizer.framebufferHeight, 0, var5_intLifetime1);
              }
            }
            if (jf.a(obfuscationGuard + 14850) &&
              !HardwareRendererNativeHeap.a(true)) {
              var3 = true;
              if (jf.field_a != null) {
                stackIn_54_0 = true;
              } else {
                stackIn_54_0 = OpenGlRendererNativeHeap.field_e;
              }
              ProxyAuthenticationRequiredException.a(stackIn_54_0, (byte) -37);
            }
            if (ln.field_d >= 2 &&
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
              if (0 == MenuTransitionAndNameHash.field_b && (!jf.a(15000) ||
                HardwareRendererNativeHeap.a(true))) {
                mg.a(var4, obfuscationGuard ^ 1150040055);
                if (var10) {
                  OpenGlMaterialEffect.a(obfuscationGuard ^ 105, var4);
                }
              } else {
                OpenGlMaterialEffect.a(obfuscationGuard ^ 105, var4);
              }
            }
            if (RendererStateSnapshot.field_b &&
              ln.field_d >= 2) {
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
          we.a(200);
          if (obfuscationGuard != 5883) {
            AceOfSkies.encodeBase37AccountName((CharSequence) null, -79);
          }
          if (null != jf.field_a &&
            jf.field_a.field_b) {
            tt.b(-32546);
            AlphaWidgetContainer.j(8585);
          }
          boolean stackIn_15_1 = (jf.field_a != null);
          this.serviceFramework(stackIn_15_1, (byte) 95);
          if (DialogMessagePane.field_t) {
            this.initializeGameResources((byte) 124);
            DialogMessagePane.field_t = false;
          }
          if (OpenGlRendererNativeHeap.a(true)) {
            this.updateLoginFlow(4);
            if (OpenGlRendererNativeHeap.a(true)) {
              if (QuickChatPhraseDefinition.a((byte) 32)) {
                boolean discarded$0 = this.advanceResourceLoading((byte) 59, false);
              }
              return;
            }
          }
          boolean decompiledFrameRemainder0 = true;
          if (!WeightedObjectCache.field_f) {
            ic.a(nh.field_e, false);
            decompiledFrameRemainder0 = !(!this.advanceResourceLoading((byte) -62, true));
            if (decompiledFrameRemainder0) {
              WeightedObjectCache.field_f = true;
              decompiledFrameRemainder0 = ((var3));
            }
          }
          if (decompiledFrameRemainder0) {
            boolean decompiledSharedTail0 = !(b.b((byte) -119));
            if (!decompiledSharedTail0) {
              if (HardwareRendererNativeHeap.a(true)) {
                if (0 == MenuTransitionAndNameHash.field_b) {
                  var2_int = HardwareNormalCubeMapEffect.f(5);
                  switch (var2_int) {
                    case 3:
                      PerlinNoiseGenerator.a((byte) -81, true);
                    default:
                      break;
                    case 4:
                      OpenGlAssemblyProgram.beginLoginFromGuest(-1316);
                      if (!var3) {
                        break;
                      }
                    case 2:
                      tt.b(-32546);
                      break;
                  }
                  if (!HardwareRendererNativeHeap.a(true)) {
                    GlyphMask.menuScreens[po.activeMenuId].open(true, 1);
                  }
                  decompiledFrameRemainder0 = ((var3));
                }
                if (decompiledFrameRemainder0) {
                  this.advanceGame(obfuscationGuard + 3163);
                  decompiledFrameRemainder0 = ((var3));
                }
              }
              if (decompiledFrameRemainder0) {
                if (!jf.a(obfuscationGuard + 9117)) {
                  this.advanceGame(obfuscationGuard ^ 13741);
                  decompiledFrameRemainder0 = ((var3));
                }
                if (decompiledFrameRemainder0) {
                  boolean stackIn_78_1 = (null != jf.field_a);
                  var2_int = this.pollAccountUiActions(stackIn_78_1, obfuscationGuard - 5990);
                  if (var2_int == 1 ||
                    2 == var2_int) {
                    if (jf.field_a != null) {
                      tt.b(-32546);
                    }
                    if (var2_int == 2) {
                      rr.openQuitPage((byte) -77, EditableTextField.m(114));
                    }
                  }
                  decompiledSharedTail0 = ((var3));
                }
              }
            }
            if (decompiledFrameRemainder0 &&
              decompiledSharedTail0) {
              DialogMessagePane.g(4);
              if (b.b((byte) -127)) {
                OpenGlVertexAttributeDescription.a(-1889);
                tq.b(true);
                if (po.activeMenuId == 5 &&
                  NativeResourceNodeBase.field_n == 0) {
                  po.activeMenuId = 2;
                  Bullet.requestMenu((byte) -92, 2, false);
                }
                if (HardwareRendererNativeHeap.a(true)) {
                  PerlinNoiseGenerator.a((byte) -88, true);
                }
              }
            }
          }
          if (!RadialSelectorWidget.b(true)) {
            do {
              AchievementSubmission var2 = (AchievementSubmission) (sb.field_c.removeFirst(121));
              if (null != var2) {
                PcmOutputWorker.enqueueAndWriteAchievementSubmission(var2, (byte) -117, 4);
              } else if (!var3) {
                break;
              }
            } while (!var3);
          }
          do {
            if (!ka.a((byte) 93, ho.field_d)) {
              AccountServiceResult.a(-100, 0);
              break;
            }
            this.dispatchCommonPacket((byte) -106);
          } while (!var3);
          if (ContentTransitionDialog.j(obfuscationGuard ^ 31428)) {
            var2_int = this.reconnectAndResendRequests(16637);
            if (var2_int == 2) {
              OpenGlScrollingTextureEffect.c((byte) 127);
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
          dt.a(0);
          if (jf.field_a != null) {
            tt.b(-32546);
          }
          vl.a(-26317);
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
