/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

public final class DrPhlogistonSavesTheEarth extends GameClientShell {
    static RgbSprite field_J;
    static IntrusiveDeque field_F;
    static long field_I;
    static String field_L;
    static int field_K;
    private int field_H;
    static String field_E;
    private boolean field_C;
    static IndexedSprite[] field_G;
    public static boolean field_D;

    public final void init() {
        try {
          this.startWithDefaultSize(12, "drphlogistonsavestheearth", (byte) 12);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "DrPhlogistonSavesTheEarth.init()");
        }
    }

    private final IndexedSprite[] buildMirroredSceneryFrame(IndexedSprite param0, byte param1) {
        IndexedSprite[] var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        IndexedSprite[] stackIn_1_0 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new IndexedSprite[1];
          var4 = -95 / ((param1 - 56) / 32);
          var3[0] = SpriteAndRasterEffects.mirrorIndexedSpriteSideBySide(param0);
          var3[0].normalizeCanvas();
          stackIn_1_0 = var3;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_5_0 = var3_ref;
          stackIn_5_1 = new StringBuilder().append("DrPhlogistonSavesTheEarth.PA(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void loadWeaponVisualAssets(boolean param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = field_D ? 1 : 0;
        try {
          StartupProgressState.setLoadingProgress(RichTextWidget.field_O, -106, 82.0f);
          ModalDialog.field_P = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "weapongattlinggun", true);
          GameLoginPacketSupport.field_d = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "weapongattlinggun2", true);
          IntHashTable.field_b = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "weapongattlinggun3", param0);
          BitPacketBuffer.field_p = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "weaponhomingmissile", true);
          CheckboxWidget.field_K = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "weaponbomb", true);
          GameProgressQuery.field_i = SocketArchiveNetworkClient.loadRgbSpriteFramesByName("", GameResourceArchive.field_d, -116, "weaponmegacannonshot");
          ClientLookupTables.field_c = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("bulletspark", (byte) 96, GameResourceArchive.field_d, "");
          CheckboxPainter.field_a = new RgbSprite(15, 15);
          CheckboxPainter.field_a.bindAsRenderTarget();
          SoftwareRasterizer.fillCircle(7, 7, 7, 8388608);
          ArchiveRequest.field_C.setAsRasterTarget(123);
          MouseWheelInput.field_d = new RgbSprite(20, 20);
          MouseWheelInput.field_d.bindAsRenderTarget();
          SoftwareRasterizer.fillCircle(9, 9, 6, 61568);
          ArchiveRequest.field_C.setAsRasterTarget(119);
          GameAppletShell.field_i = new RgbSprite(10, 10);
          GameAppletShell.field_i.bindAsRenderTarget();
          SoftwareRasterizer.fillCircle(5, 5, 5, 8421504);
          ArchiveRequest.field_C.setAsRasterTarget(122);
          ClientResourceFactories.field_b = new RgbSprite(800, 32);
          ClientResourceFactories.field_b.bindAsRenderTarget();
          SoftwareRasterizer.drawHorizontalLine(0, 7, 800, 16711680);
          SoftwareRasterizer.drawHorizontalLine(0, 8, 800, 16776960);
          SoftwareRasterizer.drawHorizontalLine(0, 9, 800, 16777215);
          SoftwareRasterizer.drawHorizontalLine(0, 10, 800, 16777215);
          SoftwareRasterizer.drawHorizontalLine(0, 11, 800, 16776960);
          SoftwareRasterizer.drawHorizontalLine(0, 12, 800, 16711680);
          ArchiveRequest.field_C.setAsRasterTarget(101);
          ProgressQuery.field_p = new RgbSprite(32, 430);
          ProgressQuery.field_p.bindAsRenderTarget();
          var2_int = 0;
          do {
            if (var2_int >= 16) {
              ArchiveRequest.field_C.setAsRasterTarget(98);
              ProgressQuery.field_q = new RgbSprite(800, 20);
              ProgressQuery.field_q.bindAsRenderTarget();
              SoftwareRasterizer.drawHorizontalLine(0, 6, 800, 65280);
              SoftwareRasterizer.drawHorizontalLine(0, 7, 800, 65280);
              SoftwareRasterizer.drawHorizontalLine(0, 8, 800, 65535);
              SoftwareRasterizer.drawHorizontalLine(0, 9, 800, 16777215);
              SoftwareRasterizer.drawHorizontalLine(0, 10, 800, 16777215);
              SoftwareRasterizer.drawHorizontalLine(0, 11, 800, 65535);
              SoftwareRasterizer.drawHorizontalLine(0, 12, 800, 65280);
              SoftwareRasterizer.drawHorizontalLine(0, 13, 800, 65280);
              ArchiveRequest.field_C.setAsRasterTarget(127);
              RichTextWidget.field_M = new RgbSprite(20, 20);
              RichTextWidget.field_M.bindAsRenderTarget();
              SoftwareRasterizer.fillCircle(9, 9, 6, 8421376);
              ArchiveRequest.field_C.setAsRasterTarget(104);
              RadialSelectorWidget.field_L = new RgbSprite(20, 20);
              RadialSelectorWidget.field_L.bindAsRenderTarget();
              SoftwareRasterizer.fillCircle(9, 9, 6, 8421376);
              ArchiveRequest.field_C.setAsRasterTarget(97);
              QuickChatParameterType.field_c = new RgbSprite(20, 20);
              QuickChatParameterType.field_c.bindAsRenderTarget();
              SoftwareRasterizer.fillCircle(9, 9, 6, 8388736);
              ArchiveRequest.field_C.setAsRasterTarget(110);
              field_J = QuickChatParameterType.field_c;
              LevelArchiveSupport.field_c = RadialSelectorWidget.field_L;
              MenuArtworkSupport.field_c = new RgbSprite(800, 32);
              MenuArtworkSupport.field_c.bindAsRenderTarget();
              break;
            }
            SoftwareRasterizer.drawVerticalLine(var2_int, 430 * (-var2_int + 16) / 16, 430, 16711680 + var2_int * 4096);
            SoftwareRasterizer.drawVerticalLine(-var2_int + 31, (6880 - 430 * var2_int) / 16, 430, 16711680 + 4096 * var2_int);
            var2_int++;
          } while (var3 == 0);
          var2_int = 0;
          while (var2_int < 16) {
            SoftwareRasterizer.drawHorizontalLine(0, var2_int, 800, 4096 * var2_int + 16711680);
            SoftwareRasterizer.drawHorizontalLine(0, 32 - var2_int, 800, 16711680 + 4096 * var2_int);
            var2_int++;
            if (var3 != 0) {
              return;
            }
          }
          SoftwareRasterizer.drawHorizontalLine(0, 16, 800, 16777215);
          ArchiveRequest.field_C.setAsRasterTarget(117);
          MusicPatchPcmStream.field_o = new RgbSprite(8, 8);
          MusicPatchPcmStream.field_o.bindAsRenderTarget();
          SoftwareRasterizer.fillCircle(4, 4, 4, 65535);
          ArchiveRequest.field_C.setAsRasterTarget(111);
          SectorCacheStore.field_b = new RgbSprite(3, 3);
          SectorCacheStore.field_b.bindAsRenderTarget();
          SoftwareRasterizer.fillCircle(1, 1, 1, 65408);
          ArchiveRequest.field_C.setAsRasterTarget(105);
          GameplayPresentationSupport.field_d = new RgbSprite(256, 256);
          ArchiveRequest.field_C.setAsRasterTarget(111);
          LoginPacketMethod.field_e = new RgbSprite(1, 1);
          PlayerSpawnAnimationAssets.field_b = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("playerfxspawn", (byte) 78, GameResourceArchive.field_d, "");
          AccountNameEncoding.initializeMenuSpriteTable(0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "DrPhlogistonSavesTheEarth.GB(" + param0 + ')');
        }
    }

    private final IndexedSprite[] repeatIndexedSpriteFrames(int param0, int param1, IndexedSprite param2) {
        IndexedSprite[] var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        int var6 = 0;
        IndexedSprite[] stackIn_11_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = field_D ? 1 : 0;
        try {
          if (param0 != -1745) {
            field_G = (IndexedSprite[]) null;
          }
          var4 = new IndexedSprite[param1];
          var5 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (param1 <= var5))) {
            stackIn_11_0 = var4;
            if (var6 == 0) {
              stackIn_11_0[var5] = param2;
              var5++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_11_0 = var4;
          }
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_15_0 = var4_ref;
          stackIn_15_1 = new StringBuilder().append("DrPhlogistonSavesTheEarth.MB(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final void updateClient(byte param0) {
        boolean discarded$0 = false;
        boolean stackIn_21_1 = false;
        int stackIn_82_1 = 0;
        boolean stackIn_83_2 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        AchievementSubmission var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = field_D ? 1 : 0;
        try {
          FullscreenNoticeType.serviceAudioAndPruneStreams((byte) 9);
          if (this.field_C &&
            !StartupPresentation.field_a.hasMidiData(16)) {
            ByteArrayPoolSupport.switchMusicTrack(-1, true, PasswordValidator.field_q);
          }
          if (ArchiveSourceManager.field_l != null &&
            ArchiveSourceManager.field_l.focusLost) {
            ProxyAuthenticationRequiredException.exitFullscreen(true);
            ResourceArchive.showFullscreenFocusWarningIfDialogActive((byte) 72);
          }
          if (param0 != 35) {
            this.padFramesAgainstReferenceHeights((IndexedSprite[]) null, 93, (IndexedSprite[]) null);
          }
          stackIn_21_1 = (ArchiveSourceManager.field_l != null);
          this.serviceFramework(stackIn_21_1, 55);
          if (RadialSelectorWidget.field_Q) {
            this.initializeGameResourceArchives(-119);
            RadialSelectorWidget.field_Q = false;
          }
          EmailFormatValidator.field_x = EmailFormatValidator.field_x + 1;
          Base37TextSupport.field_b = Base37TextSupport.field_b + 1;
          if (ArchiveIndex.shouldContinueStartup(false)) {
            this.updateLoginFlow(-128);
            if (ArchiveIndex.shouldContinueStartup(false)) {
              if (ProgressPacketAndFixedPointSupport.isClientAndArchiveStartupReady(13)) {
                discarded$0 = this.pollGameResourceInitialization(false, -111);
              }
              return;
            }
          }
          boolean decompiledFrameRemainder0 = true;
          if (!this.field_C) {
            StartupLogoSupport.pollAccountDialog(ProgressMessageDialog.field_sb, param0 - 34);
            decompiledFrameRemainder0 = !(!this.pollGameResourceInitialization(true, param0 ^ -88));
            if (decompiledFrameRemainder0) {
              this.field_C = true;
              decompiledFrameRemainder0 = (var5 != 0);
            }
          }
          if (decompiledFrameRemainder0) {
            boolean decompiledSharedTail0 = !(AccountCredentialValue.isGuestOrProgressReady(param0 ^ -27336));
            if (!decompiledSharedTail0) {
              if (BoundedRandomAccessFile.isClientPopupOpen((byte) 97)) {
                var2_int = (int)(32.0 * KeyboardAndHudState.sampleSine(65535, (double)EmailFormatValidator.field_x / 25.0) + 224.0);
                var3 = 3 * var2_int / 4;
                DequeWidgetContainer.field_E = var2_int + ((var3 << 16) + (var3 << 8));
                var2_int = (int)(224.0 + DequeWidgetContainer.sampleCosine((double)EmailFormatValidator.field_x / 25.0, param0 ^ 32803) * 32.0);
                AccountCredentialValue.field_i = var2_int << 16;
                if (GameMenuLayout.field_a == 0) {
                  var4 = ValidatedTextField.pollClientNoticeAction((byte) 46);
                  switch (var4) {
                    case 2:
                      ProxyAuthenticationRequiredException.exitFullscreen(true);
                    default:
                      break;
                    case 4:
                      MenuTransitionState.startMenuPageTransition(-2, 0, 108);
                      if (var5 == 0) {
                        break;
                      }
                    case 3:
                      StartupPresentation.configureStartupMenuPresentation(true, (byte) -121);
                      break;
                  }
                  if (var5 != 0) {
                    this.advanceGameScreenTransition(-8755);
                  }
                } else {
                  this.advanceGameScreenTransition(-8755);
                }
                if (!BoundedRandomAccessFile.isClientPopupOpen((byte) 97)) {
                  ClientFrameQueues.field_a[CursorBackedSecondaryDeque.field_f].initializeMenuPageSelection(true, (byte) 98);
                }
                decompiledFrameRemainder0 = (var5 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (!ClientConnectionPhase.isLoginScreenActive((byte) -103)) {
                  this.advanceGameScreenTransition(param0 - 8790);
                  decompiledFrameRemainder0 = (var5 != 0);
                }
                if (decompiledFrameRemainder0) {
                  stackIn_82_1 = 5017;
                  stackIn_83_2 = (null != ArchiveSourceManager.field_l);
                  var2_int = this.pollAccountUiActions(stackIn_82_1, stackIn_83_2);
                  if (var2_int == 1 ||
                    var2_int == 2) {
                    if (null != ArchiveSourceManager.field_l) {
                      CheckboxPainter.detachCanvasInputListeners(-5, ArchiveSourceManager.field_l);
                      ArchiveSourceManager.field_l.exitFullscreen(ResourceLoadingProgress.field_d, true);
                      ArchiveSourceManager.field_l = null;
                    }
                    if (var2_int == 2) {
                      DrPhlogistonSavesTheEarth.openQuitPage(AppletAccess.getActiveApplet(-106), -117);
                    }
                  }
                  decompiledSharedTail0 = (var5 != 0);
                }
              }
            }
            if ((decompiledFrameRemainder0) &&
              (decompiledSharedTail0)) {
              WidgetStyle.pollAchievementAndProgressLoads((byte) -51);
              if (AccountCredentialValue.isGuestOrProgressReady(-27365)) {
                ByteStorage.finishAccountDialogTransitions(-95);
                LevelProjectile.initializeMenuPageLayouts((byte) 86);
                if (CursorBackedSecondaryDeque.field_f == 9 &&
                  StartupMeshMaterial.field_h == 0) {
                  CursorBackedSecondaryDeque.field_f = 2;
                  RasterStateSnapshot.switchGameMenuPage(-114, false, 2);
                }
              }
            }
          }
          boolean decompiledFrameCompleted1 = true;
          boolean decompiledFrameCompleted0 = true;
          if (!GuestSessionSupport.isGuestSession(0)) {
            while (true) {
              var2 = (AchievementSubmission) (MatchingFieldValidator.field_x.removeFirst(180479896));
              if (var2 == null) {
                break;
              }
              MembershipOfferSupport.queueAndSendAchievementSubmission(true, 4, var2);
              if (var5 != 0) {
                decompiledFrameCompleted1 = false;
                break;
              }
            }
          }
          if (decompiledFrameCompleted1) {
            while (ClientFrameQueues.pollIncomingGamePacket(false, EmailValidationError.field_a)) {
              this.dispatchCommonPacket(true);
              if (var5 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
            if (decompiledFrameCompleted0) {
              OutgoingClientTraffic.flushOutgoingClientPackets(0, 14656);
            }
          }
          if (ResourceLoadingProgress.canAttemptAutomaticReconnect(-11)) {
            var2_int = this.attemptReconnect(false);
            if (var2_int == 0 ||
              var2_int == 1) {
              StandardContentDialog.resendPendingProgressQueries(false, 2);
              ProxySocketConnector.resendQueuedHighscoreRequests(3, (byte) -40);
              ClientPacketSupport.resendPendingGameProgressRequests(4, 0);
              DialogMessagePane.resendPendingProgressRequests(false, 5);
            }
            if (var2_int == 2) {
              MusicPatchPcmStream.showLoginAfterConnectionReset(11);
            }
          }
          if (EmailValidationError.field_c != null &&
            EmailValidationError.field_c.field_i) {
            if (LevelProjectile.field_D < EmailValidationError.field_c.field_j[0]) {
              LevelProjectile.field_D = EmailValidationError.field_c.field_j[0];
            }
            EmailValidationError.field_c = null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var2_ref), "DrPhlogistonSavesTheEarth.BA(" + param0 + ')');
        }
    }

    private final void loadPickupAndBackgroundAssets(int param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = field_D ? 1 : 0;
        try {
          StartupProgressState.setLoadingProgress(RichTextWidget.field_O, -89, 88.0f);
          ConnectionTimingSupport.field_x = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -61, GameResourceArchive.field_d, "poweruplife");
          PacketBuffer.field_k = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -66, GameResourceArchive.field_d, "poweruppoints100");
          MenuLabelResources.field_a = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -56, GameResourceArchive.field_d, "poweruppoints1000");
          Cp1252TextSupport.field_e = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -31, GameResourceArchive.field_d, "poweruppoints5000");
          MultiplierPickupSprites.field_a[0] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -47, GameResourceArchive.field_d, "powerupx2");
          MultiplierPickupSprites.field_a[1] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -23, GameResourceArchive.field_d, "powerupx3");
          MultiplierPickupSprites.field_a[2] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -96, GameResourceArchive.field_d, "powerupx4");
          MultiplierPickupSprites.field_a[3] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -92, GameResourceArchive.field_d, "powerupx5");
          MultiplierPickupSprites.field_a[4] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -55, GameResourceArchive.field_d, "powerupx6");
          MusicPatchEnvelope.field_b = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -71, GameResourceArchive.field_d, "powerupshield");
          NodeHashTableIterator.field_d = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -110, GameResourceArchive.field_d, "powerupweapon");
          SingleChildWidgetContainer.initializePickupSpriteTable(10);
          AchievementArtwork.field_b = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("awardarray_big", (byte) 63, GameResourceArchive.field_d, "");
          var2_int = 0;
          do {
            if (!(AchievementArtwork.field_b.length > var2_int)) {
              MarkerSliderWidget.field_P = IndexedSpriteLoader.loadIndexedSpriteByName("basic", (byte) -53, TitleScreenResources.field_b, "unachieved");
              ArchiveContainerDecoder.field_b = IndexedSpriteLoader.loadIndexedSpriteByName("basic", (byte) -39, TitleScreenResources.field_b, "orbcoin");
              BufferedRandomAccessFile.field_d = IndexedSpriteLoader.loadIndexedSpriteByName("basic", (byte) -55, TitleScreenResources.field_b, "locked");
              WeightedReferenceCache.collectGameSpriteFrameSets(false);
              break;
            }
            AchievementArtwork.field_b[var2_int].normalizeCanvas();
            var2_int++;
          } while (var3 == 0);
          var2_int = 0;
          while (9 > var2_int) {
            AccountLoginSupport.field_e[var2_int] = new RgbSprite(64, 64);
            var2_int++;
            if (var3 != 0) {
              return;
            }
          }
          AccountLoginSupport.field_e[0].bindAsRenderTarget();
          SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 64, 64, 10836, 21672);
          MouseWheelInput.field_f.drawScaled(0, 0, 256, 64);
          AccountLoginSupport.field_e[1].bindAsRenderTarget();
          SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 64, 64, 262656, 11754240);
          AppletSessionSupport.field_e.drawScaled(0, 0, 256, 64);
          AccountLoginSupport.field_e[2].bindAsRenderTarget();
          SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 64, 64, 258, 13932);
          HyperlinkPainter.field_h.drawScaled(0, 0, 256, 64);
          AccountLoginSupport.field_e[3].bindAsRenderTarget();
          AppletAccess.field_b.drawOpaque(0, 0);
          EditableTextField.field_R[0].draw(0, 0);
          AccountLoginSupport.field_e[4].bindAsRenderTarget();
          AppletAccess.field_b.drawOpaque(0, 0);
          ClientOverlayState.field_b.draw(-715, -185);
          PacketBuffer.field_i[0].draw(10, 5);
          AccountLoginSupport.field_e[5].bindAsRenderTarget();
          AppletAccess.field_b.drawOpaque(0, 0);
          SpriteAndRasterEffects.drawGreenChannelMask(ClientOverlayState.field_b, -715, -75);
          AccountLoginSupport.field_e[6].bindAsRenderTarget();
          SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 64, 64, 7091712, 131328);
          EmailValidationError.field_g.drawScaled(0, 0, 256, 64);
          var2_int = -13 % ((param0 - 56) / 56);
          AccountLoginSupport.field_e[7].bindAsRenderTarget();
          SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 64, 64, 27648, 512);
          EmailValidationError.field_g.drawScaled(0, 0, 256, 64);
          AccountLoginSupport.field_e[8].bindAsRenderTarget();
          SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 64, 64, 27648, 512);
          EmailValidationError.field_g.drawScaled(-30, 0, 256, 64);
          MembershipTextResources.field_f = new RgbSprite(64, 64);
          MembershipTextResources.field_f.bindAsRenderTarget();
          SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 64, 64, 2897296, 0);
          ScriptFontResources.field_b.drawCentred("?", 32, 32, 16777215, 1);
          AccountAndArchiveServices.field_a = new RgbSprite(64, 64);
          AccountAndArchiveServices.field_a.bindAsRenderTarget();
          SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 64, 64, 2897296, 0);
          ScriptFontResources.field_b.drawCentred("?", 32, 32, 16777215, 1);
          BufferedRandomAccessFile.field_d.drawQuarterSizeAveraged(32, 32);
          ArchiveRequest.field_C.setAsRasterTarget(103);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "DrPhlogistonSavesTheEarth.VA(" + param0 + ')');
        }
    }

    final void clearClientResources(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          DrPhlogistonSavesTheEarth.clearGameStaticResources(-16387);
          IntrusiveDeque.clearStaticReferences(true);
          ClientInputAndLoginState.clearStaticReferences(24);
          KeyboardListenerRemoval.clearStaticReferences((byte) 35);
          GameMenuLayout.clearStaticReferences((byte) 8);
          ButtonSpriteResources.clearStaticReferences((byte) 52);
          MembershipBenefitsState.clearStaticReferences(-27770);
          GameMenuPage.clearStaticReferences((byte) 39);
          IndexedSpriteFrameLoader.clearStaticReferences(15596);
          GameClientShell.clearStaticReferences(26395);
          ClientException.clearStaticReferences(false);
          GameAppletShell.clearAppletShellStatics(-1);
          AsyncUrlDownload.clearStaticReferences(125);
          KeyboardInput.resetStaticState((byte) 119);
          MouseInput.clearStaticReferences(45);
          MouseWheelInput.clearStaticReferences((byte) 86);
          SoftwareRasterizer.clearStaticReferences();
          ResourceArchive.clearStaticReferences(0);
          AccountFormSupport.clearStaticReferences(13302);
          EmailAddressValidator.clearStaticReferences(66);
          PacketBuffer.clearDeclaredStaticReferences(4);
          InterfaceThemeAndRosterSupport.clearThemeSupportSprite((byte) 0);
          Base37TextSupport.clearStaticReferences(-127);
          GameLoginPacketSupport.clearStaticReferences(param0);
          ClientInterfaceState.clearStaticReferences(5);
          GameResourceArchive.clearStaticReferences(23050);
          ClientFrameQueues.clearStaticReferences((byte) 111);
          ClientResourceFactories.clearStaticReferences(false);
          GuestSessionSupport.clearStaticReferences(false);
          ProgressPacketAndFixedPointSupport.clearProgressPacketStatics(true);
          StartupProgressState.clearStaticReferences((byte) 120);
          LevelMenuProgressState.clearStaticReferences(1);
          BalancedTextWrapper.clearStaticReferences(false);
          FrameTimer.clearStaticReferences(!param0);
          AwtRasterBuffer.clearArchiveSupportResources((byte) -33);
          ResourceLoadingProgress.clearStaticReferences((byte) 33);
          FullscreenFocusCanvas.clearGameCanvasResources(25270);
          ViewportSizingController.clearStaticReferences(2);
          PcmResampler.clearStaticReferences(0);
          SoundCache.clearStaticReferences(-127);
          LevelDefinition.clearStaticReferences(0);
          LevelSession.clearStaticReferences(24342);
          AppletAccess.clearStaticReferences((byte) 76);
          ClientPacketSupport.clearStaticReferences((byte) -118);
          ArchiveNetworkClient.clearStaticReferences(6);
          DiskCacheWorker.clearCanvasAndAchievementReferences(-31553);
          ArchiveSourceManager.clearStaticReferences(110);
          BufferedRandomAccessFile.clearStaticReferences(false);
          BufferedSocket.clearStaticReferences(0);
          ClientLookupTables.clearStaticReferences(false);
          AchievementNotification.clearDeclaredStaticReferences(57);
          LevelProjectile.clearStaticReferences(param0);
          PowerUpPickup.clearStaticReferences(9);
          LevelActor.clearActorSharedResources((byte) -114);
          LevelImpactEffect.clearStaticReferences(869637800);
          ParticleTrail.clearStaticReferences(7268);
          IntrusiveNode.clearStaticReferences(10589);
          MidiPcmStream.clearDeclaredStaticReferences(-921185753);
          IntrusiveNodeHashTable.clearStaticReferences(0);
          MusicPatchNode.clearStaticReferences((byte) -8);
          MidiFileReader.clearStaticReferences();
          MusicPatchPcmStream.clearDeclaredStaticReferences(-112);
          TrackedSoundEffect.clearStaticReferences(!param0);
          AudioOutput.clearStaticReferences();
          AccountLoginSupport.clearStaticReferences(5);
          MenuSelectionInput.clearStaticReferences((byte) -114);
          ConnectionTimingSupport.clearDeclaredStaticReferences(1024);
          NineSliceFrame.clearFrameSharedReferences(false);
          DisplayNameValidation.clearStaticReferences((byte) 39);
          BitmapFont.clearStaticReferences();
          StartupLogoSupport.clearStaticReferences(-19662);
          PunctuationKeyMappings.clearStaticReferences((byte) -20);
          AchievementArtwork.clearStaticReferences((byte) 27);
          GameplayHudResources.clearStaticReferences(0);
          ArchiveIndex.clearStaticReferences((byte) -63);
          GzipDecompressor.clearStaticReferences((byte) 5);
          ArchiveProvider.clearStaticReferences(99);
          ClientSocketSupport.clearStaticReferences(-1);
          OutgoingClientTraffic.clearStaticReferences((byte) -126);
          ModalDialogHost.clearStaticReferences((byte) 52);
          AccountCreationResultPanel.releaseDeclaredStaticReferences(9791);
          ProgressDialog.resetStaticState(false);
          StandardContentDialog.releaseDeclaredStaticReferences(20);
          ProgressMessageDialog.resetStaticState(19678);
          AccountRegistrationPanel.releaseDeclaredStaticReferences(3);
          GuestPlayConfirmationForm.clearSoundAndArchiveReferences(-1);
          LoginPanel.clearLoginPanelReferences(-11179);
          DisplayNameSelectionPanel.resetStaticState(-988);
          AccountCredentialValue.clearStaticReferences(2);
          TooltipAndWidgetTheme.resetStaticState(param0);
          AccountNameEncoding.clearStaticReferences((byte) -119);
          StartupPresentation.clearStaticReferences(7);
          PcmOutputWorker.clearStaticReferences(256);
          ScriptFontResources.clearStaticReferences((byte) 122);
          SpriteGeometry.clearLevelAndLoginSupportReferences(-62);
          DualLinkNode.clearSharedWidgetResources(-24338);
          BitPacketBuffer.releaseDeclaredStaticReferences(0);
          MenuArtworkSupport.resetStaticState(111);
          SynthesizerVoice.clearStaticReferences();
          AppletSessionSupport.clearStaticReferences((byte) -57);
          VorbisSample.clearStaticReferences();
          VorbisFloor.clearStaticReferences();
          AlienBackgroundArtwork.clearStaticReferences((byte) 69);
          IndexedSpriteState.clearStaticReferences(0);
          SpriteAndRasterEffects.clearStaticReferences();
          ActorParticleTrail.resetStaticState(109);
          GameSoundArchive.clearStaticReferences(1);
          RasterHighlightSupport.resetStaticState(1);
          PlayerSpawnAnimationAssets.clearStaticReferences(110);
          LoginPacketMethod.clearStaticReferences((byte) 89);
          LoginCredentials.clearStaticReferences((byte) 50);
          StartupProgressPainter.clearStartupProgressAssets((byte) -114);
          IsaacRandom.clearStaticReferences(1441320386);
          SocketArchiveNetworkClient.clearDeclaredStaticReferences(0);
          CursorBackedSecondaryDeque.clearDequeSharedReferences(108);
          NetworkArchiveRequest.clearStaticReferences((byte) -113);
          SectorCacheStore.clearLogoAndActorResources(0);
          DiskArchiveRequest.clearStaticReferences((byte) 119);
          CachedArchiveSource.clearDeclaredStaticReferences(117);
          BoundedRandomAccessFile.clearStaticReferences(-79);
          MultiplierPickupSprites.clearStaticReferences((byte) -58);
          ArchiveRequest.clearDeclaredStaticReferences(30);
          DisplayMode.resetStaticState(118);
          MenuLabelResources.clearStaticReferences(24937);
          FullscreenStatusDialog.clearGameArtworkReferences(1);
          CommonInterfaceResources.clearStaticReferences((byte) 44);
          DefaultTextWidgetRenderer.clearStaticReferences(0);
          RasterProjectionViewport.clearStaticReferences();
          ClientOverlayState.clearStaticReferences((byte) 119);
          StartupMeshMaterial.clearStaticReferences(12018);
          MutableModelMesh.clearStaticReferences(93);
          LogoSpecularTable.clearStaticReferences(-60);
          ClientDisplaySupport.clearStaticReferences(4);
          EmailDomainValidator.clearStaticReferences(false);
          LevelArchiveSupport.clearStaticReferences((byte) -9);
          GouraudRasterizer.clearStaticReferences((byte) 11);
          ArchiveContainerDecoder.clearStaticReferences(-105);
          WidgetStyle.clearStaticReferences((byte) -98);
          SecondaryNodeHashTable.clearHashTableSharedReference(-99);
          DelegatingCanvas.clearStaticReferences((byte) 50);
          RankingAndProgressState.clearRankingAndProgressReferences(2);
          IntHashTable.clearStaticReferences((byte) 64);
          ByteStorage.clearStaticReferences(67);
          Bzip2Decompressor.clearStaticReferences();
          PendingReflectionCheck.resetStaticState((byte) 111);
          ByteArrayPoolSupport.clearSharedSoundAndMenuAssets(-63);
          DelimiterTextSupport.clearStaticReferences(true);
          CheckboxPainter.clearStaticReferences((byte) 101);
          StatefulWidgetStyle.clearStaticReferences((byte) 94);
          DialPainter.resetStaticState((byte) -119);
          TickMarkSliderPainter.clearStaticReferences(-109);
          UiWidget.clearDeclaredStaticReferences((byte) -102);
          InteractiveWidget.clearDeclaredStaticReferences(7966);
          SingleChildWidgetContainer.clearPickupAndAccountResources(6714);
          ResizableModalDialog.clearPromptAndSpriteReferences(-2110416344);
          ModalDialog.releaseDeclaredStaticReferences((byte) -120);
          DequeWidgetContainer.clearDeclaredStaticReferences(-86);
          DequeCursor.clearStaticReferences(-2);
          ClientPreferencesSupport.clearStaticReferences((byte) 52);
          GameplayPresentationSupport.clearStaticReferences(-95);
          QuickChatPhrase.clearQuickChatPhraseStatics(-30463);
          Cp1252TextSupport.clearStaticReferences(-29912);
          QuickChatPhraseRepository.clearStaticReferences((byte) -91);
          WeightedReferenceCache.clearCacheAndDialogStatics((byte) -116);
          IndexedSpriteLoader.clearStaticReferences((byte) -84);
          AccountAndArchiveServices.clearStaticReferences(2);
          KeyboardAndHudState.clearStaticReferences(true);
          TitleScreenResources.clearStaticReferences(1);
          SocketConnector.clearStaticReferences(-20385);
          ProxyAuthenticationRequiredException.clearStaticReferences(65280);
          NanoFrameTimer.clearStaticReferences(66);
          ImageProducerRasterBuffer.clearStaticReferences(-57);
          MidiNoteMask.clearStaticReferences((byte) -4);
          MembershipOfferSupport.clearMembershipOfferReferences(34);
          BranchingArcEffect.clearArcEffectStatics(-339514552);
          WhirlpoolHasher.clearClientConnectionReferences(0);
          MusicPatch.clearDeclaredStaticReferences(-15877);
          MusicPatchEnvelope.clearStaticReferences(param0);
          LabeledWidgetContainer.resetStaticState(3);
          ValidatedTextField.clearTextFieldSpriteStatics(-1);
          EditableTextField.clearStaticReferences((byte) 78);
          ContentTransitionDialog.clearStaticReferences((byte) 127);
          StripedProgressWidget.clearStaticReferences(false);
          NameSuggestionsPanel.clearAppWidgetReferences((byte) 108);
          RichTextWidget.clearStaticReferences((byte) 122);
          ValidationStatusIcon.releaseDeclaredStaticReferences(-112);
          ValidationStatusWidget.resetStaticState(-76);
          CheckboxWidget.clearStaticReferences((byte) 126);
          TextFieldValidator.clearStaticReferences(1);
          MembershipTextResources.clearStaticReferences(75);
          RegistrationAgreementPane.releaseDeclaredStaticReferences(288);
          RadialSelectorWidget.resetStaticState(true);
          MarkerSliderWidget.clearStaticReferences((byte) -39);
          SoundFilter.clearStaticReferences();
          ActCompletionArtwork.clearActArtworkReferences(false);
          RichTextLayout.clearStaticReferences((byte) 99);
          DirectByteStorage.resetStaticState((byte) 56);
          GrowableIntArray.clearStaticReferences(0);
          DraggableWidgetContainer.clearDeclaredStaticReferences(2147483647);
          DropTargetWidgetContainer.clearDeclaredStaticReferences(7624);
          QuickChatParameterType.clearStaticReferences(250);
          IterableNodeHashTable.clearStaticReferences(-9292);
          SecondaryNodeDeque.clearConnectionErrorText(true);
          WeightedCacheEntry.clearCacheEntrySharedReferences((byte) -86);
          StrongCacheEntry.clearRasterAndCacheEntryStatics(-125);
          ProxySocketConnector.clearDeclaredStaticReferences(26713);
          DisplayNameSupport.resetStaticState(-1);
          NodeHashTableIterator.clearStaticReferences(967);
          SecondaryNodeDequeIterator.clearLocalDisplayNameReferences(71);
          HighscoreTableRequest.resetStaticState(4);
          HighscoreSubmissionRequest.resetStaticState((byte) 102);
          HighscoreDisplayName.clearRankingAndSpriteCaches(true);
          ProgressQuery.clearProgressQuerySupportReferences((byte) -1);
          TextButtonPainter.clearButtonPainterSharedReferences(78);
          HyperlinkPainter.clearStaticReferences(false);
          BeveledTextFieldPainter.clearTextFieldPainterSharedReferences(2147483647);
          MaskedTextFieldPainter.clearStaticReferences((byte) -126);
          ValidationIndicatorPainter.clearStaticReferences(117);
          AlphaWidgetContainer.clearDeclaredStaticReferences(0);
          SocialContact.releaseDeclaredStaticReferences(-15);
          RankingQuery.clearSharedSpriteAndTimer(-382);
          ResourceLoadingStep.clearStaticReferences((byte) -60);
          GameProgressQuery.clearLoginSpriteReferences(-1);
          AchievementSubmission.clearAchievementSubmissionReferences((byte) 19);
          GameProgressUpdate.resetStaticState((byte) -106);
          EmailAvailabilityQuery.clearStaticReferences(0);
          ClientConnectionPhase.clearStaticReferences(param0);
          DeferredGamePacket.clearDeclaredStaticReferences(80);
          AccountRequestState.clearStaticReferences(false);
          AccountServiceResult.clearStaticReferences(120);
          LoginMethod.resetStaticState(2);
          UsernameLoginCredentials.clearStaticReferences(-27996);
          AlternateUsernameLoginCredentials.clearAlternateLoginStatics((byte) 104);
          EmailLoginCredentials.clearStaticReferences(false);
          FullscreenNoticeType.clearStaticReferences(27174);
          RasterStateSnapshot.clearDeclaredStaticReferences(-126);
          PendingPayloadRequest.clearDeclaredStaticReferences(1);
          PendingIndexedRequest.clearProgressAndPromptReferences(65535);
          WidgetStyleLayer.clearStaticReferences(14970);
          TextLineMetrics.clearStaticReferences((byte) 91);
          PasswordValidator.clearDeclaredStaticReferences(0);
          EmailFormatValidator.clearStaticReferences((byte) 125);
          AgeValidator.clearStaticReferences(true);
          MatchingFieldValidator.clearMenuAndContactResources((byte) -95);
          DialogTransitionPhase.clearStaticReferences((byte) -47);
          TextHotspotBounds.clearStaticReferences((byte) 111);
          TextValidationStatus.clearValidationAndRenderingResources(84);
          DebouncedFieldValidator.clearCommonInterfaceReferences(88);
          EmailValidationError.clearStaticReferences(2823);
          this.field_z = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var2), "DrPhlogistonSavesTheEarth.W(" + param0 + ')');
        }
    }

    final static boolean canUseAdaptiveCanvasResize(int param0) {
        RuntimeException var1 = null;
        boolean stackIn_10_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 18137) {
            return true;
          }
          stackIn_10_0 = (PendingPayloadRequest.field_j != null) && (MarkerSliderWidget.field_O.isAuthenticatedOrAwaitingLoginDetails(false));
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1), "DrPhlogistonSavesTheEarth.IB(" + param0 + ')');
        }
    }

    private final void initializeGameResourceArchives(int param0) {
        int var2_int = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != ArchiveSourceManager.field_m) {
            FullscreenFocusCanvas.loadGameTextResources(ArchiveSourceManager.field_m, 255);
            ArchiveSourceManager.field_m = null;
            IterableNodeHashTable.resetFrameTimingAndInputHistory((byte) 86);
          }
          GameResourceArchive.field_d = ClientResourceFactories.createGameArchive(3, 1);
          GameSoundArchive.field_b = ClientResourceFactories.createGameArchive(3, 2);
          DelegatingCanvas.field_b = ClientResourceFactories.createGameArchive(3, 3);
          StartupLogoSupport.field_a = ClientResourceFactories.createGameArchive(3, 4);
          ArchiveSourceManager.field_a = ClientResourceFactories.createGameArchive(3, 5);
          LevelArchiveSupport.field_a = ClientResourceFactories.createGameArchive(3, 6);
          GuestPlayConfirmationForm.field_P = ClientResourceFactories.createGameArchive(3, 7);
          StartupPresentation.initializeMenuOptionLabels((byte) 126);
          var2_int = -107 % ((-65 - param0) / 41);
          MembershipBenefitsState.setMembershipBenefitsArchives(SingleChildWidgetContainer.field_E, 255, TitleScreenResources.field_b);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var2), "DrPhlogistonSavesTheEarth.RA(" + param0 + ')');
        }
    }

    final static int positiveModulo(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 176) {
            stackIn_2_0 = -7;
            return stackIn_2_0;
          }
          var3_int = param0 >> 31 & param1 - 1;
          stackIn_4_0 = (param0 + (param0 >>> 31)) % param1 + var3_int;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var3), "DrPhlogistonSavesTheEarth.SA(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final IndexedSprite[] copyVerticallyFlippedFrames(IndexedSprite[] param0, int param1) {
        IndexedSprite[] var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        int var5 = 0;
        IndexedSprite[] stackIn_11_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = field_D ? 1 : 0;
        try {
          var3 = new IndexedSprite[param0.length];
          if (param1 != 65793) {
            this.renderClientFrame(-112);
          }
          var4 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var4 >= var3.length))) {
            var3[var4] = param0[var4].copy();
            stackIn_11_0 = var3;
            if (var5 == 0) {
              ((IndexedSprite) (Object) stackIn_11_0[var4]).rotateCounterclockwise();
              var4++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_11_0 = var3;
          }
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("DrPhlogistonSavesTheEarth.CB(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void normalizeSpriteFrameCanvases(int param0, IndexedSprite[] param1) {
        RuntimeException runtimeException = null;
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = field_D ? 1 : 0;
        try {
          if (param1 == null) {
            return;
          }
          var3_int = 0;
          if (param0 < 80) {
            field_J = (RgbSprite) null;
          }
          while (param1.length > var3_int) {
            param1[var3_int].normalizeCanvas();
            var3_int++;
            if (var4 != 0) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_16_0 = runtimeException;
          stackIn_16_1 = new StringBuilder().append("DrPhlogistonSavesTheEarth.WA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final void renderClientFrame(int param0) {
        Object stackIn_5_0 = null;
        boolean stackIn_12_0 = false;
        int stackIn_86_0 = 0;
        boolean stackIn_87_1 = false;
        RuntimeException decompiledCaughtException = null;
        Object var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        var4 = field_D ? 1 : 0;
        try {
          if (ArchiveSourceManager.field_l != null) {
            stackIn_5_0 = ArchiveSourceManager.field_l;
          } else {
            stackIn_5_0 = DiskCacheWorker.field_g;
          }
          var2 = stackIn_5_0;
          if (ArchiveIndex.shouldContinueStartup(false)) {
            if (null == ArchiveSourceManager.field_l) {
              stackIn_12_0 = DequeWidgetContainer.field_C;
            } else {
              stackIn_12_0 = true;
            }
            RichTextLayout.drawClientStartupFrame(stackIn_12_0, 320, (java.awt.Canvas) (var2));
            return;
          }
          if (!this.field_C) {
            LabeledWidgetContainer.drawAccountInterfaceToCanvas(41, (java.awt.Canvas) (var2));
            return;
          }
          if (!AccountCredentialValue.isGuestOrProgressReady(-27365)) {
            StartupProgressState.setLoadingProgress(FullscreenNoticeType.field_b, -119, 100.0f);
            LabeledWidgetContainer.drawAccountInterfaceToCanvas(21, (java.awt.Canvas) (var2));
            return;
          }
          boolean decompiledFrameRemainder0 = true;
          if (GouraudRasterizer.field_d == CursorBackedSecondaryDeque.field_f) {
            if (CursorBackedSecondaryDeque.field_f == -1) {
              LoginMethod.field_a.drawLevelFrame(6212);
              decompiledFrameRemainder0 = (var4 != 0);
            }
            if (decompiledFrameRemainder0) {
              ClientFrameQueues.field_a[CursorBackedSecondaryDeque.field_f].drawMenuPage(-8448);
              decompiledFrameRemainder0 = (var4 != 0);
            }
          }
          if (decompiledFrameRemainder0) {
            if (16 > ValidationIndicatorPainter.field_b) {
              if (CursorBackedSecondaryDeque.field_f != -1) {
                ClientFrameQueues.field_a[CursorBackedSecondaryDeque.field_f].drawMenuPage(-8448);
                if (var4 != 0) {
                  LoginMethod.field_a.drawLevelFrame(6212);
                }
              } else {
                LoginMethod.field_a.drawLevelFrame(6212);
              }
              SpriteAndRasterEffects.interpolateRasterRows(ValidationIndicatorPainter.field_b * 15 + 1);
              SpriteAndRasterEffects.blendRasterRegionWithLuminanceTint(0, 0, 640, 480, 14713896, ValidationIndicatorPainter.field_b * 10);
              if (var4 != 0) {
                Base37TextSupport.field_b = 0;
                if (GouraudRasterizer.field_d != -1) {
                  ClientFrameQueues.field_a[GouraudRasterizer.field_d].drawMenuPage(-8448);
                  LoginMethod.field_a.drawLevelFrame(6212);
                } else {
                  LoginMethod.field_a.drawLevelFrame(6212);
                }
                SpriteAndRasterEffects.interpolateRasterRows(15 * (-ValidationIndicatorPainter.field_b + 32 + 1));
                SpriteAndRasterEffects.blendRasterRegionWithLuminanceTint(0, 0, 640, 480, 22070844, -(10 * ValidationIndicatorPainter.field_b) + 320);
              }
            } else {
              Base37TextSupport.field_b = 0;
              if (GouraudRasterizer.field_d != -1) {
                ClientFrameQueues.field_a[GouraudRasterizer.field_d].drawMenuPage(-8448);
                if (var4 != 0) {
                  LoginMethod.field_a.drawLevelFrame(6212);
                }
              } else {
                LoginMethod.field_a.drawLevelFrame(6212);
              }
              SpriteAndRasterEffects.interpolateRasterRows(15 * (-ValidationIndicatorPainter.field_b + 32 + 1));
              SpriteAndRasterEffects.blendRasterRegionWithLuminanceTint(0, 0, 640, 480, 22070844, -(10 * ValidationIndicatorPainter.field_b) + 320);
            }
            if (ValidationIndicatorPainter.field_b == 0 &&
              GouraudRasterizer.field_d == 11) {
              AppletNavigationSupport.initializeMembershipOfferSelection(true, 0);
            }
          }
          if (BoundedRandomAccessFile.isClientPopupOpen((byte) 97)) {
            SoftwareRasterizer.darkenRectangleHalf(0, 0, SoftwareRasterizer.field_k, SoftwareRasterizer.field_c);
            MidiPcmStream.setMenuFrameStyle(ResizableModalDialog.field_W[0].field_y, ResizableModalDialog.field_W[0].field_w, ResizableModalDialog.field_W, 37);
          }
          if (0 != GameMenuLayout.field_a) {
            var3 = 256 * ValidationIndicatorPainter.field_b / 32;
            if (var3 > 0) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_k, SoftwareRasterizer.field_c, 0, var3);
            }
          }
          if (!ClientConnectionPhase.isLoginScreenActive((byte) -103) ||
            BoundedRandomAccessFile.isClientPopupOpen((byte) 97)) {
            if ((DisplayMode.isGameOverlayOpen(73)) &&
              (!BoundedRandomAccessFile.isClientPopupOpen((byte) 97))) {
              SoftwareRasterizer.darkenRectangleHalf(0, 0, SoftwareRasterizer.field_k, SoftwareRasterizer.field_c);
              BufferedSocket.configureMembershipBadge(ResizableModalDialog.field_W[0].field_y, ResizableModalDialog.field_W[0].field_w, ResizableModalDialog.field_W, (byte) -76);
              if (var4 != 0) {
                stackIn_86_0 = 91;
                if (ArchiveSourceManager.field_l != null) {
                  stackIn_87_1 = true;
                } else {
                  stackIn_87_1 = DequeWidgetContainer.field_C;
                }
                LabeledWidgetContainer.drawModalOverlayWithIntGuard(stackIn_86_0, stackIn_87_1);
              }
            }
          } else {
            stackIn_86_0 = 91;
            if (ArchiveSourceManager.field_l != null) {
              stackIn_87_1 = true;
            } else {
              stackIn_87_1 = DequeWidgetContainer.field_C;
            }
            LabeledWidgetContainer.drawModalOverlayWithIntGuard(stackIn_86_0, stackIn_87_1);
          }
          if (WhirlpoolHasher.field_j >= 2) {
            AccountCredentialValue.field_g.drawString(OutgoingClientTraffic.field_c + " lps", 15, 15, 16777215, 65793);
          }
          DrPhlogistonSavesTheEarth.drawRasterToCanvas(param0, -74, (java.awt.Canvas) (var2), 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var2_ref), "DrPhlogistonSavesTheEarth.LA(" + param0 + ')');
        }
    }

    private final void advanceGameScreenTransition(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = field_D ? 1 : 0;
        try {
          if (param0 != -8755) {
            field_F = (IntrusiveDeque) null;
          }
          if (GameMenuLayout.field_a == 0) {
            if (~GouraudRasterizer.field_d != ~CursorBackedSecondaryDeque.field_f) {
              ValidationIndicatorPainter.field_b = ValidationIndicatorPainter.field_b + 1;
              if (ValidationIndicatorPainter.field_b != 32) {
                return;
              }
              if (CursorBackedSecondaryDeque.field_f == 2) {
                ClientPreferencesSupport.field_b = null;
              }
              CursorBackedSecondaryDeque.field_f = GouraudRasterizer.field_d;
              ValidationIndicatorPainter.field_b = 0;
              if (var3 == 0) {
                return;
              }
            }
            if (CursorBackedSecondaryDeque.field_f == -1) {
              LoginMethod.field_a.tickLevelSession(param0 ^ 8794);
              if (var3 == 0) {
                return;
              }
            }
            ClientFrameQueues.field_a[CursorBackedSecondaryDeque.field_f].updateMenuPage(-14689);
            if (var3 == 0) {
              return;
            }
          }
          if (GameMenuLayout.field_a == 1) {
            ValidationIndicatorPainter.field_b = ValidationIndicatorPainter.field_b + 1;
            if (ValidationIndicatorPainter.field_b != 32) {
              return;
            }
            if (!BoundedRandomAccessFile.isClientPopupOpen((byte) 97)) {
              GameplayPresentationSupport.openGuestLoginDialog(8227);
              if (var3 != 0) {
                AccountServiceResult.openGuestAccountScreen((byte) 78);
              }
            } else {
              AccountServiceResult.openGuestAccountScreen((byte) 78);
            }
            GameMenuLayout.field_a = 2;
            if (var3 == 0) {
              return;
            }
          }
          if (GameMenuLayout.field_a != 2) {
            if (ValidationIndicatorPainter.field_b <= 0) {
              GameMenuLayout.field_a = 0;
            }
            ValidationIndicatorPainter.field_b = ValidationIndicatorPainter.field_b - 1;
            if (var3 == 0) {
              return;
            }
          }
          if (!GuestSessionSupport.isGuestSession(param0 + 8755)) {
            MusicPatchEnvelope.field_f = BufferedRandomAccessFile.queueAndSendGameProgressQuery(4, (byte) -125);
            if (null != LoginMethod.field_a) {
              LevelActor.field_h = LoginMethod.field_a.buildRunScoreSubmission((byte) -68);
            }
            CursorBackedSecondaryDeque.field_f = SocialContact.field_sb;
            AccountLoginSupport.sendDeferredProgressAndQueueLoad((byte) 20);
            GameAppletShell.requestGameProgressLoad(param0 + 8638);
            if (CursorBackedSecondaryDeque.field_f == -2) {
              CursorBackedSecondaryDeque.field_f = 0;
              StartupPresentation.configureStartupMenuPresentation(false, (byte) -122);
              if (var3 != 0) {
                CursorBackedSecondaryDeque.field_f = ProgressDialog.field_jb;
              }
            }
          } else {
            CursorBackedSecondaryDeque.field_f = ProgressDialog.field_jb;
          }
          RasterStateSnapshot.switchGameMenuPage(-114, false, CursorBackedSecondaryDeque.field_f);
          GameMenuLayout.field_a = 3;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var2), "DrPhlogistonSavesTheEarth.LB(" + param0 + ')');
        }
    }

    private final void loadActIntroAssets(byte param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = field_D ? 1 : 0;
        try {
          StartupProgressState.setLoadingProgress(RichTextWidget.field_O, -80, 68.0f);
          LevelDefinition.field_g[0] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -66, GameResourceArchive.field_d, "act_screen_intro_1_part_1");
          LevelDefinition.field_g[1] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -90, GameResourceArchive.field_d, "act_screen_intro_1_part_2");
          LevelDefinition.field_g[2] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -99, GameResourceArchive.field_d, "act_screen_intro_1_part_3");
          LevelDefinition.field_g[3] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -90, GameResourceArchive.field_d, "act_screen_intro_1_part_4");
          LevelDefinition.field_g[4] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -110, GameResourceArchive.field_d, "act_screen_intro_1_part_5");
          LevelDefinition.field_g[5] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -75, GameResourceArchive.field_d, "act_screen_intro_1_part_6");
          LevelDefinition.field_g[6] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -23, GameResourceArchive.field_d, "act_screen_intro_1_part_7");
          LevelDefinition.field_g[7] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -65, GameResourceArchive.field_d, "act_screen_intro_1_part_8");
          MembershipOfferSupport.field_a[0] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -92, GameResourceArchive.field_d, "act_screen_intro_2");
          ClientException.field_b[0] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -127, GameResourceArchive.field_d, "act_screen_intro_3");
          AccountFormSupport.field_b[0] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -35, GameResourceArchive.field_d, "act_screen_intro_4_part_1");
          AccountFormSupport.field_b[1] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -102, GameResourceArchive.field_d, "act_screen_intro_4_part_2");
          AccountFormSupport.field_b[2] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -61, GameResourceArchive.field_d, "act_screen_intro_4_part_3");
          BufferedRandomAccessFile.field_p[0] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -93, GameResourceArchive.field_d, "act_screen_intro_5");
          ClientFrameQueues.field_b[0] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -31, GameResourceArchive.field_d, "act_screen_intro_6");
          AccountRegistrationPanel.field_W[0] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -100, GameResourceArchive.field_d, "act_screen_intro_7_part_1");
          AccountRegistrationPanel.field_W[1] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -75, GameResourceArchive.field_d, "act_screen_intro_7_part_2");
          AccountRegistrationPanel.field_W[2] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -50, GameResourceArchive.field_d, "act_screen_intro_7_part_3");
          TextButtonPainter.field_x[0] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -122, GameResourceArchive.field_d, "act_screen_intro_8");
          PunctuationKeyMappings.field_c[0] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -84, GameResourceArchive.field_d, "act_screen_intro_9");
          if (param0 != 22) {
            return;
          }
          DefaultTextWidgetRenderer.field_f[0][0] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -78, GameResourceArchive.field_d, "act_screen_death_1");
          DefaultTextWidgetRenderer.field_f[1][0] = DefaultTextWidgetRenderer.field_f[0][0];
          DefaultTextWidgetRenderer.field_f[2][0] = DefaultTextWidgetRenderer.field_f[0][0];
          DefaultTextWidgetRenderer.field_f[3][0] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -105, GameResourceArchive.field_d, "act_screen_death_4");
          DefaultTextWidgetRenderer.field_f[4][0] = DefaultTextWidgetRenderer.field_f[3][0];
          DefaultTextWidgetRenderer.field_f[5][0] = DefaultTextWidgetRenderer.field_f[3][0];
          DefaultTextWidgetRenderer.field_f[6][0] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -49, GameResourceArchive.field_d, "act_screen_death_7");
          DefaultTextWidgetRenderer.field_f[7][0] = DefaultTextWidgetRenderer.field_f[6][0];
          DefaultTextWidgetRenderer.field_f[8][0] = DefaultTextWidgetRenderer.field_f[6][0];
          DefaultTextWidgetRenderer.field_f[0][1] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -101, GameResourceArchive.field_d, "act_screen_death_boss_123");
          DefaultTextWidgetRenderer.field_f[1][1] = DefaultTextWidgetRenderer.field_f[0][1];
          DefaultTextWidgetRenderer.field_f[2][1] = DefaultTextWidgetRenderer.field_f[0][1];
          DefaultTextWidgetRenderer.field_f[3][1] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -96, GameResourceArchive.field_d, "act_screen_death_boss_456");
          DefaultTextWidgetRenderer.field_f[4][1] = DefaultTextWidgetRenderer.field_f[3][1];
          DefaultTextWidgetRenderer.field_f[5][1] = DefaultTextWidgetRenderer.field_f[3][1];
          DefaultTextWidgetRenderer.field_f[6][1] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -34, GameResourceArchive.field_d, "act_screen_death_boss_789");
          DefaultTextWidgetRenderer.field_f[7][1] = DefaultTextWidgetRenderer.field_f[6][1];
          DefaultTextWidgetRenderer.field_f[8][1] = DefaultTextWidgetRenderer.field_f[6][1];
          ActCompletionArtwork.field_d[2] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -114, GameResourceArchive.field_d, "act_screen_completion_1");
          ActCompletionArtwork.field_d[5] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -83, GameResourceArchive.field_d, "act_screen_completion_2");
          ActCompletionArtwork.field_d[8] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -111, GameResourceArchive.field_d, "act_screen_completion_3");
          ClientResourceFactories.field_c = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -95, GameResourceArchive.field_d, "act_screen_completion_4");
          var2_int = 0;
          while (9 > var2_int) {
            if (var4 != 0) {
              return;
            }
            var3 = 0;
            while (2 > var3) {
              RankingAndProgressState.field_a[var2_int][var3] = new RgbSprite(DefaultTextWidgetRenderer.field_f[var2_int][var3].field_h / 4, DefaultTextWidgetRenderer.field_f[var2_int][var3].field_c / 4);
              RankingAndProgressState.field_a[var2_int][var3].bindAsRenderTarget();
              DefaultTextWidgetRenderer.field_f[var2_int][var3].drawQuarterSizeAveraged(0, 0);
              var3++;
            }
            var2_int++;
          }
          DebouncedFieldValidator.field_a = new RgbSprite(ClientResourceFactories.field_c.field_h / 4, ClientResourceFactories.field_c.field_c / 4);
          DebouncedFieldValidator.field_a.bindAsRenderTarget();
          ClientResourceFactories.field_c.drawQuarterSizeAveraged(0, 0);
          ArchiveRequest.field_C.setAsRasterTarget(98);
          DequeCursor.field_h = ActCompletionArtwork.field_d[2];
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "DrPhlogistonSavesTheEarth.TA(" + param0 + ')');
        }
    }

    private final void padFramesAgainstReferenceHeights(IndexedSprite[] param0, int param1, IndexedSprite[] param2) {
        int var4_int = 0;
        int var5 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var5 = field_D ? 1 : 0;
        try {
          if (param1 != 0) {
            field_E = (String) null;
          }
          var4_int = param2.length - 1;
          while (0 <= var4_int) {
            param2[var4_int].padWithinSpriteCanvas(param0[var4_int].field_k - param2[var4_int].field_k);
            var4_int--;
            if (var5 != 0) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_14_0 = var4;
          stackIn_14_1 = new StringBuilder().append("DrPhlogistonSavesTheEarth.UA(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final static void drawRasterToCanvas(int param0, int param1, java.awt.Canvas param2, int param3) {
        java.awt.Graphics var4 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var4_ref = null;
        RuntimeException var4_ref2 = null;
        try {
          try {
            var4 = param2.getGraphics();
            ArchiveRequest.field_C.drawImage(var4, param3, param0, 255);
            var4.dispose();
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var4_ref = (Exception) (Object) decompiledCaughtException;
            param2.repaint();
          }
          if (param1 > -67) {
            field_G = (IndexedSprite[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_10_0 = var4_ref2;
          stackIn_10_1 = new StringBuilder().append("DrPhlogistonSavesTheEarth.OB(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(')').toString());
        }
    }

    private final void loadGameSoundEffects(byte param0) {
        RuntimeException decompiledCaughtException = null;
        SynthesizedSoundEffect var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        SynthesizedSoundEffect var2Lifetime1;
        SynthesizedSoundEffect var2Lifetime2;
        SynthesizedSoundEffect var2Lifetime3;
        SynthesizedSoundEffect var2Lifetime4;
        SynthesizedSoundEffect var2Lifetime5;
        SynthesizedSoundEffect var2Lifetime6;
        SynthesizedSoundEffect var2Lifetime7;
        SynthesizedSoundEffect var2Lifetime8;
        SynthesizedSoundEffect var2Lifetime9;
        SynthesizedSoundEffect var2Lifetime10;
        SynthesizedSoundEffect var2Lifetime11;
        SynthesizedSoundEffect var2Lifetime12;
        SynthesizedSoundEffect var2Lifetime13;
        SynthesizedSoundEffect var2Lifetime14;
        SynthesizedSoundEffect var2Lifetime15;
        SynthesizedSoundEffect var2Lifetime16;
        SynthesizedSoundEffect var2Lifetime17;
        SynthesizedSoundEffect var2Lifetime18;
        SynthesizedSoundEffect var2Lifetime19;
        SynthesizedSoundEffect var2Lifetime20;
        SynthesizedSoundEffect var2Lifetime21;
        SynthesizedSoundEffect var2Lifetime22;
        SynthesizedSoundEffect var2Lifetime23;
        SynthesizedSoundEffect var2Lifetime24;
        SynthesizedSoundEffect var2Lifetime25;
        SynthesizedSoundEffect var2Lifetime26;
        SynthesizedSoundEffect var2Lifetime27;
        SynthesizedSoundEffect var2Lifetime28;
        SynthesizedSoundEffect var2Lifetime29;
        SynthesizedSoundEffect var2Lifetime30;
        SynthesizedSoundEffect var2Lifetime31;
        SynthesizedSoundEffect var2Lifetime32;
        SynthesizedSoundEffect var2Lifetime33;
        SynthesizedSoundEffect var2Lifetime34;
        SynthesizedSoundEffect var2Lifetime35;
        SynthesizedSoundEffect var2Lifetime36;
        SynthesizedSoundEffect var2Lifetime37;
        SynthesizedSoundEffect var2Lifetime38;
        SynthesizedSoundEffect var2Lifetime39;
        SynthesizedSoundEffect var2Lifetime40;
        SynthesizedSoundEffect var2Lifetime41;
        SynthesizedSoundEffect var2Lifetime42;
        SynthesizedSoundEffect var2Lifetime43;
        SynthesizedSoundEffect var2Lifetime44;
        SynthesizedSoundEffect var2Lifetime45;
        SynthesizedSoundEffect var2Lifetime46;
        SynthesizedSoundEffect var2Lifetime47;
        SynthesizedSoundEffect var2Lifetime48;
        SynthesizedSoundEffect var2Lifetime49;
        SynthesizedSoundEffect var2Lifetime50;
        SynthesizedSoundEffect var2Lifetime51;
        try {
          StartupProgressState.setLoadingProgress(GameClientShell.field_s, -79, 50.0f);
          this.renderClientFrame(0);
          GameProgressUpdate.field_r[0] = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "menu_select").toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          var2 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_1_gatling_gun_fire");
          if (null != var2) {
            GameProgressUpdate.field_r[1] = var2.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime1 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_2_drop_bomb");
          if (var2Lifetime1 != null) {
            GameProgressUpdate.field_r[2] = var2Lifetime1.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime2 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_3_sonic_canon_fire");
          if (null != var2Lifetime2) {
            GameProgressUpdate.field_r[3] = var2Lifetime2.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime3 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_4_homing_missile_fire");
          if (var2Lifetime3 != null) {
            GameProgressUpdate.field_r[4] = var2Lifetime3.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          GameProgressUpdate.field_r[5] = AccountAndArchiveServices.generateSineWaveSample(2205, 100, 100);
          var2Lifetime4 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_6_mega_canon_fire");
          if (var2Lifetime4 != null) {
            GameProgressUpdate.field_r[6] = var2Lifetime4.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime5 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_7_loose_life");
          if (var2Lifetime5 != null) {
            GameProgressUpdate.field_r[7] = var2Lifetime5.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          GameProgressUpdate.field_r[8] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_8_respawn").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          var2Lifetime6 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_9_final_death");
          if (null != var2Lifetime6) {
            GameProgressUpdate.field_r[9] = var2Lifetime6.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime7 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_10_tripod_hit");
          if (null != var2Lifetime7) {
            GameProgressUpdate.field_r[10] = var2Lifetime7.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime8 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_11_tripod_fire");
          if (var2Lifetime8 != null) {
            GameProgressUpdate.field_r[11] = var2Lifetime8.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime9 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_12_probes_hit");
          if (var2Lifetime9 != null) {
            GameProgressUpdate.field_r[12] = var2Lifetime9.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          GameProgressUpdate.field_r[13] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_13_probes_die").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          var2Lifetime10 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_14_glider_fire");
          if (null != var2Lifetime10) {
            GameProgressUpdate.field_r[14] = var2Lifetime10.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime11 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_15_glider_die");
          if (var2Lifetime11 != null) {
            GameProgressUpdate.field_r[15] = var2Lifetime11.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime12 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_16_shredder_hit");
          if (null != var2Lifetime12) {
            GameProgressUpdate.field_r[16] = var2Lifetime12.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime13 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_17_shredder_die");
          if (var2Lifetime13 != null) {
            GameProgressUpdate.field_r[17] = var2Lifetime13.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime14 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_18_as_bot_hit");
          if (var2Lifetime14 != null) {
            GameProgressUpdate.field_r[18] = var2Lifetime14.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime15 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_19_as_bot_fire");
          if (null != var2Lifetime15) {
            GameProgressUpdate.field_r[19] = var2Lifetime15.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          GameProgressUpdate.field_r[20] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_20_as_bot_die").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          GameProgressUpdate.field_r[21] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_21_dropship_move").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          GameProgressUpdate.field_r[22] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_22_dropship_chrg").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          var2Lifetime16 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_23_dropship_spawn");
          if (var2Lifetime16 != null) {
            GameProgressUpdate.field_r[23] = var2Lifetime16.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime17 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_24_dropship_fire");
          if (var2Lifetime17 != null) {
            GameProgressUpdate.field_r[24] = var2Lifetime17.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime18 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_25_dropship_hit");
          if (null != var2Lifetime18) {
            GameProgressUpdate.field_r[25] = var2Lifetime18.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          GameProgressUpdate.field_r[26] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_26_dropship_die").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          var2Lifetime19 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_27_spacemine_exp");
          if (null != var2Lifetime19) {
            GameProgressUpdate.field_r[27] = var2Lifetime19.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime20 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_28_miner_hit");
          if (var2Lifetime20 != null) {
            GameProgressUpdate.field_r[28] = var2Lifetime20.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          GameProgressUpdate.field_r[29] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_29_miner_move").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          var2Lifetime21 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_30_miner_die");
          if (null != var2Lifetime21) {
            GameProgressUpdate.field_r[30] = var2Lifetime21.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime22 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_31_asteroid_hit");
          if (var2Lifetime22 != null) {
            GameProgressUpdate.field_r[31] = var2Lifetime22.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime23 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_32b_asteroid_dest");
          if (null != var2Lifetime23) {
            GameProgressUpdate.field_r[32] = var2Lifetime23.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          GameProgressUpdate.field_r[33] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_33_battlecarr_move").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          GameProgressUpdate.field_r[34] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_34_battlecarr_charge").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          var2Lifetime24 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_35_battlecarr_fire");
          if (var2Lifetime24 != null) {
            GameProgressUpdate.field_r[35] = var2Lifetime24.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime25 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_36_battlecarr_spawn");
          if (null != var2Lifetime25) {
            GameProgressUpdate.field_r[36] = var2Lifetime25.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime26 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_37_battlecarr_hit");
          if (var2Lifetime26 != null) {
            GameProgressUpdate.field_r[37] = var2Lifetime26.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          GameProgressUpdate.field_r[38] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_38_battlecarr_die").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          GameProgressUpdate.field_r[39] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_39_bunkers_hit").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          var2Lifetime27 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_40_bunkers_die");
          if (null != var2Lifetime27) {
            GameProgressUpdate.field_r[40] = var2Lifetime27.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime28 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_41_combtank_fire");
          if (var2Lifetime28 != null) {
            GameProgressUpdate.field_r[41] = var2Lifetime28.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime29 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_42_combtank_hit");
          if (var2Lifetime29 != null) {
            GameProgressUpdate.field_r[42] = var2Lifetime29.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime30 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_43_combtank_die");
          if (var2Lifetime30 != null) {
            GameProgressUpdate.field_r[43] = var2Lifetime30.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime31 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_44_battank_fire");
          if (var2Lifetime31 != null) {
            GameProgressUpdate.field_r[44] = var2Lifetime31.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime32 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_45_battank_hit");
          if (var2Lifetime32 != null) {
            GameProgressUpdate.field_r[45] = var2Lifetime32.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime33 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_46_battank_die");
          if (var2Lifetime33 != null) {
            GameProgressUpdate.field_r[46] = var2Lifetime33.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          GameProgressUpdate.field_r[47] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_47_attackcop_move").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          var2Lifetime34 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_48_attackcop_fire");
          if (null != var2Lifetime34) {
            GameProgressUpdate.field_r[48] = var2Lifetime34.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime35 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_49_attackcop_hit");
          if (var2Lifetime35 != null) {
            GameProgressUpdate.field_r[49] = var2Lifetime35.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          GameProgressUpdate.field_r[50] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_50_attackcop_die").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          GameProgressUpdate.field_r[51] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_51_doomcop_move").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          var2Lifetime36 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_52_doomcop_fire");
          if (var2Lifetime36 != null) {
            GameProgressUpdate.field_r[52] = var2Lifetime36.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime37 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_53_doomcop_hit");
          if (null != var2Lifetime37) {
            GameProgressUpdate.field_r[53] = var2Lifetime37.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          GameProgressUpdate.field_r[54] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_54_doomcop_die").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          var2Lifetime38 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_55_floatbat_move");
          if (null != var2Lifetime38) {
            GameProgressUpdate.field_r[55] = var2Lifetime38.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          GameProgressUpdate.field_r[56] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_56_floatbat_chrg").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          var2Lifetime39 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_57_floatbat_fire");
          if (null != var2Lifetime39) {
            GameProgressUpdate.field_r[57] = var2Lifetime39.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime40 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_58_floatbat_spawn");
          if (null != var2Lifetime40) {
            GameProgressUpdate.field_r[58] = var2Lifetime40.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime41 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_59_floatbat_hit");
          if (null != var2Lifetime41) {
            GameProgressUpdate.field_r[59] = var2Lifetime41.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          GameProgressUpdate.field_r[60] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_60_floatbat_die").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          var2Lifetime42 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_61_alcomship_move");
          if (var2Lifetime42 != null) {
            GameProgressUpdate.field_r[61] = var2Lifetime42.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          GameProgressUpdate.field_r[62] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_62_alcomship_chrg").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          var2Lifetime43 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_63_alcomship_fire");
          if (null != var2Lifetime43) {
            GameProgressUpdate.field_r[63] = var2Lifetime43.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime44 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_64_alcomship_spawn");
          if (null != var2Lifetime44) {
            GameProgressUpdate.field_r[64] = var2Lifetime44.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime45 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_65_alcomship_fire2");
          if (var2Lifetime45 != null) {
            GameProgressUpdate.field_r[65] = var2Lifetime45.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime46 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_66_alcomship_hit");
          if (null != var2Lifetime46) {
            GameProgressUpdate.field_r[66] = var2Lifetime46.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          GameProgressUpdate.field_r[67] = VorbisSample.loadByName(DelegatingCanvas.field_b, "", "DrP_67_alcomship_die").decodeAllToPcm().resample(ProxyAuthenticationRequiredException.field_g);
          var2Lifetime47 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_68_humbuild_hit");
          if (var2Lifetime47 != null) {
            GameProgressUpdate.field_r[68] = var2Lifetime47.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          if (var2Lifetime47 != null) {
            GameProgressUpdate.field_r[69] = var2Lifetime47.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime48 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_70_allpowerups");
          if (var2Lifetime48 != null) {
            GameProgressUpdate.field_r[70] = var2Lifetime48.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime49 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_32c_asteroid_dest");
          var3 = 47 / ((param0 - 19) / 45);
          if (var2Lifetime49 != null) {
            GameProgressUpdate.field_r[71] = var2Lifetime49.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime50 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "DrP_32a_asteroid_dest");
          if (var2Lifetime50 != null) {
            GameProgressUpdate.field_r[72] = var2Lifetime50.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          var2Lifetime51 = SynthesizedSoundEffect.loadByName(GameSoundArchive.field_b, "", "drp_71_tesla_coil");
          if (var2Lifetime51 != null) {
            GameProgressUpdate.field_r[73] = var2Lifetime51.toPcmSample().resample(ProxyAuthenticationRequiredException.field_g);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var2_ref), "DrPhlogistonSavesTheEarth.KB(" + param0 + ')');
        }
    }

    final static void openQuitPage(java.applet.Applet param0, int param1) {
        try {
          java.net.URL var2 = null;
          RuntimeException stackIn_10_0 = null;
          StringBuilder stackIn_10_1 = null;
          String stackIn_11_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            try {
              if (param1 > -92) {
                DrPhlogistonSavesTheEarth.canUseAdaptiveCanvasResize(-37);
              }
              var2 = new java.net.URL(param0.getCodeBase(), "quit.ws");
              param0.getAppletContext().showDocument(CommonInterfaceResources.applyAppletContextToNavigationUrl(var2, param0, 4767999), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_10_0 = var2_ref2;
            stackIn_10_1 = new StringBuilder().append("DrPhlogistonSavesTheEarth.JB(");
            if (param0 == null) {
              stackIn_11_2 = "null";
            } else {
              stackIn_11_2 = "{...}";
            }
            throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void loadGameFonts(byte param0) {
        StartupProgressState.setLoadingProgress(RichTextWidget.field_O, -77, 60.0f);
        EmailFormatValidator.field_q = ProgressQuery.loadBinaryBitmapFontByName(GuestPlayConfirmationForm.field_P, GameResourceArchive.field_d, "", param0 ^ -116, "font");
        if (param0 != -83) {
          return;
        }
        try {
          AccountCredentialValue.field_g = ProgressQuery.loadBinaryBitmapFontByName(GuestPlayConfirmationForm.field_P, GameResourceArchive.field_d, "", 85, "small_font");
          KeyboardAndHudState.field_d = ProgressQuery.loadBinaryBitmapFontByName(GuestPlayConfirmationForm.field_P, GameResourceArchive.field_d, "", -101, "bottomheavy32");
          ScriptFontResources.field_b = ProgressQuery.loadBinaryBitmapFontByName(GuestPlayConfirmationForm.field_P, GameResourceArchive.field_d, "", -95, "scriptfont");
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "DrPhlogistonSavesTheEarth.NB(" + param0 + ')');
        }
    }

    private final void loadMembershipAndMenuAssets(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          StartupProgressState.setLoadingProgress(RichTextWidget.field_O, -111, 95.0f);
          CheckboxWidget.field_M = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "mb_foreground", true);
          AccountLoginSupport.field_g = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "mb_logo", true);
          ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "mb_transparency_layer", true);
          ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "mb_signup_button_frame", true);
          AccountRegistrationPanel.field_Y = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "mb_price_background", true);
          ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "mb_menu_button_frame", true);
          NetworkArchiveRequest.field_R = new RgbSprite[8];
          NetworkArchiveRequest.field_R[0] = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "mb_screenshot_1", true);
          NetworkArchiveRequest.field_R[1] = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "mb_screenshot_2", true);
          NetworkArchiveRequest.field_R[2] = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "mb_screenshot_3", true);
          NetworkArchiveRequest.field_R[3] = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "mb_screenshot_4", true);
          NetworkArchiveRequest.field_R[4] = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "mb_screenshot_5", true);
          if (param0 != -23796) {
            this.loadMembershipAndMenuAssets(-63);
          }
          NetworkArchiveRequest.field_R[5] = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "mb_screenshot_6", true);
          NetworkArchiveRequest.field_R[6] = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "mb_screenshot_7", true);
          NetworkArchiveRequest.field_R[7] = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "mb_screenshot_8", true);
          AppletSessionSupport.field_e.encodeTransparentRuns();
          HyperlinkPainter.field_h.encodeTransparentRuns();
          MouseWheelInput.field_f.encodeTransparentRuns();
          WhirlpoolHasher.field_o.encodeTransparentRuns();
          MusicPatchNode.field_w.encodeTransparentRuns();
          RankingQuery.field_k.encodeTransparentRuns();
          ArchiveRequest.field_C.setAsRasterTarget(107);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var2), "DrPhlogistonSavesTheEarth.EB(" + param0 + ')');
        }
    }

    final void disposeClient(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          RasterStateSnapshot.disposeAudioOutputs(-2);
          if (null != ArchiveSourceManager.field_l) {
            CheckboxPainter.detachCanvasInputListeners(-5, ArchiveSourceManager.field_l);
            ArchiveSourceManager.field_l.exitFullscreen(ResourceLoadingProgress.field_d, true);
          }
          ResourceLoadingProgress.shutDownDisplayAndSession((byte) 67);
          if (param0 > -120) {
            field_I = 81L;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var2), "DrPhlogistonSavesTheEarth.AA(" + param0 + ')');
        }
    }

    final void initializeClient(int param0) {
        MidiPcmStream var2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        try {
          if (param0 != 32) {
            field_J = (RgbSprite) null;
          }
          this.initializeFramework(8, 4, false, 7320, 0, 11, 10, 9);
          var2 = new MidiPcmStream();
          var2.setChannelProgram(9, 128, param0 ^ 85);
          var2.setMidiMasterVolume(SecondaryNodeDequeIterator.field_b, (byte) -13);
          DebouncedFieldValidator.initializeGameAudioOutputs(ResourceLoadingProgress.field_d, 22050, true, var2, (byte) -92, (java.awt.Component) ((Object) DiskCacheWorker.field_g));
          AccountCredentialValue.field_i = 16711680;
          DequeWidgetContainer.field_E = 11184895;
          RankingQuery.field_h = 16777215;
          this.configureOptionalPacketHandlers(true, false, true, true, -6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var2_ref), "DrPhlogistonSavesTheEarth.MA(" + param0 + ')');
        }
    }

    private final IndexedSprite[] copyHorizontallyFlippedFrames(byte param0, IndexedSprite[] param1) {
        IndexedSprite[] var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        int var5 = 0;
        IndexedSprite[] stackIn_11_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = field_D ? 1 : 0;
        try {
          var3 = new IndexedSprite[param1.length];
          if (param0 != -105) {
            this.loadWeaponVisualAssets(true);
          }
          var4 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var4 >= param1.length))) {
            stackIn_11_0 = var3;
            if (var5 == 0) {
              stackIn_11_0[var4] = param1[var4].copyFlippedHorizontal();
              var4++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_11_0 = var3;
          }
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("DrPhlogistonSavesTheEarth.AB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    public static void clearGameStaticResources(int param0) {
        field_E = null;
        field_F = null;
        if (param0 != -16387) {
          return;
        }
        try {
          field_J = null;
          field_L = null;
          field_G = null;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "DrPhlogistonSavesTheEarth.QA(" + param0 + ')');
        }
    }

    private final void loadHudAndInterfaceAssets(int param0) {
        try {
          StartupProgressState.setLoadingProgress(RichTextWidget.field_O, -126, 62.0f);
          GameplayHudResources.field_c = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -92, GameResourceArchive.field_d, "gameinterface");
          TextHotspotBounds.field_m = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -78, GameResourceArchive.field_d, "get_ready_window");
          TitleScreenResources.field_h = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -40, GameResourceArchive.field_d, "title_screen");
          OutgoingClientTraffic.field_f = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -126, GameResourceArchive.field_d, "title_screen_chars");
          ButtonSpriteResources.field_a = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -99, GameResourceArchive.field_d, "slider_background");
          MouseWheelInput.field_h = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -100, GameResourceArchive.field_d, "slider_foreground");
          BranchingArcEffect.field_d = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -84, GameResourceArchive.field_d, "title_text_highscore_screen");
          StartupProgressState.field_g = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -61, GameResourceArchive.field_d, "title_text_instructions_screen");
          BufferedSocket.field_k = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -87, GameResourceArchive.field_d, "title_text_achievements_screen");
          StandardContentDialog.field_ub = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -23, GameResourceArchive.field_d, "title_text_achievements_this_game_screen");
          DropTargetWidgetContainer.field_L = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -100, GameResourceArchive.field_d, "title_text_level_select_screen");
          GameplayPresentationSupport.field_g = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -24, GameResourceArchive.field_d, "title_text_world_complete");
          IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -91, GameResourceArchive.field_d, "title_text_members_benefits");
          ClientLookupTables.field_d = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -54, GameResourceArchive.field_d, "title_text_log_in");
          DraggableWidgetContainer.field_S = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("numbers", (byte) 111, GameResourceArchive.field_d, "");
          StartupProgressPainter.field_a = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -65, GameResourceArchive.field_d, "claw");
          ClientConnectionPhase.field_b = StartupProgressPainter.field_a.copy();
          ClientConnectionPhase.field_b.flipHorizontally();
          InterfaceThemeAndRosterSupport.field_a = StartupProgressPainter.field_a.copy();
          InterfaceThemeAndRosterSupport.field_a.flipVertically();
          MusicPatchEnvelope.field_o = ClientConnectionPhase.field_b.copy();
          MusicPatchEnvelope.field_o.flipVertically();
          RasterStateSnapshot.field_m = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -115, GameResourceArchive.field_d, "claw_h_bar");
          SocketArchiveNetworkClient.field_t = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -57, GameResourceArchive.field_d, "claw_v_bar");
          KeyboardListenerRemoval.field_d = SocketArchiveNetworkClient.field_t.copy();
          KeyboardListenerRemoval.field_d.flipHorizontally();
          PendingIndexedRequest.field_h = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -89, GameResourceArchive.field_d, "help_key_shift");
          ViewportSizingController.field_c = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -49, GameResourceArchive.field_d, "help_key_ctrl");
          AwtRasterBuffer.field_c = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -33, GameResourceArchive.field_d, "help_key_space");
          GameMenuLayout.field_h = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -82, GameResourceArchive.field_d, "help_key_z");
          AccountRequestState.field_d = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -72, GameResourceArchive.field_d, "help_key_x");
          UsernameLoginCredentials.field_k = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -98, GameResourceArchive.field_d, "help_key_c");
          ArchiveRequest.field_D = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -69, GameResourceArchive.field_d, "help_key_v");
          DelimiterTextSupport.field_b = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -40, GameResourceArchive.field_d, "help_key_up");
          SingleChildWidgetContainer.field_D = DelimiterTextSupport.field_b.copy();
          SingleChildWidgetContainer.field_D.rotateClockwise();
          TextHotspotBounds.field_l = SingleChildWidgetContainer.field_D.copy();
          TextHotspotBounds.field_l.rotateClockwise();
          PendingReflectionCheck.field_s = TextHotspotBounds.field_l.copy();
          PendingReflectionCheck.field_s.rotateClockwise();
          LabeledWidgetContainer.field_R[0] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -66, GameResourceArchive.field_d, "game_interface_weapon_gatling_gun");
          LabeledWidgetContainer.field_R[1] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -33, GameResourceArchive.field_d, "game_interface_weapon_bomb");
          LabeledWidgetContainer.field_R[param0] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -45, GameResourceArchive.field_d, "game_interface_weapon_sonic");
          LabeledWidgetContainer.field_R[3] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -25, GameResourceArchive.field_d, "game_interface_weapon_missile");
          ClientResourceFactories.field_a[0] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -48, GameResourceArchive.field_d, "tutorial_dp_happy");
          ClientResourceFactories.field_a[1] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -27, GameResourceArchive.field_d, "tutorial_dp_det");
          ClientResourceFactories.field_a[2] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -103, GameResourceArchive.field_d, "tutorial_cp_happy");
          ClientResourceFactories.field_a[3] = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -113, GameResourceArchive.field_d, "tutorial_cp_det");
          ResizableModalDialog.field_W = InterfaceThemeAndRosterSupport.loadTrimmedNineSliceFramesByName("", GameResourceArchive.field_d, "frame", -82);
          StatefulWidgetStyle.field_z = InterfaceThemeAndRosterSupport.loadTrimmedNineSliceFramesByName("", GameResourceArchive.field_d, "frame_button", -53);
          RasterHighlightSupport.field_c = InterfaceThemeAndRosterSupport.loadTrimmedNineSliceFramesByName("", GameResourceArchive.field_d, "frame_button_dn", -54);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "DrPhlogistonSavesTheEarth.BB(" + param0 + ')');
        }
    }

    private final void loadAlienAndScenerySpriteSets(byte param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = field_D ? 1 : 0;
        try {
          StartupProgressState.setLoadingProgress(RichTextWidget.field_O, -105, 78.0f);
          TitleScreenResources.field_a = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alientripod", (byte) 69, GameResourceArchive.field_d, "");
          ClientDisplaySupport.field_e = new IndexedSprite[TitleScreenResources.field_a.length];
          var2_int = 0;
          do {
            if (!(TitleScreenResources.field_a.length > var2_int)) {
              PowerUpPickup.field_u = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienprobe", (byte) 77, GameResourceArchive.field_d, "");
              HighscoreSubmissionRequest.field_t = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("aliendeathprobe", (byte) 73, GameResourceArchive.field_d, "");
              LabeledWidgetContainer.field_S = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("aliendeathglider", (byte) 113, GameResourceArchive.field_d, "");
              BeveledTextFieldPainter.field_w = this.copyHorizontallyFlippedFrames((byte) -105, LabeledWidgetContainer.field_S);
              ArchiveProvider.field_f = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("aliendoomglider", (byte) 114, GameResourceArchive.field_d, "");
              ImageProducerRasterBuffer.field_n = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienshredder", (byte) 118, GameResourceArchive.field_d, "");
              StartupProgressPainter.field_c = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienassaultbot", (byte) 127, GameResourceArchive.field_d, "");
              NetworkArchiveRequest.field_Q = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("aliendropship", (byte) 58, GameResourceArchive.field_d, "");
              PacketBuffer.field_i = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienspacemine", (byte) 101, GameResourceArchive.field_d, "");
              ResourceLoadingStep.field_j = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienspacemineseeking", (byte) 89, GameResourceArchive.field_d, "");
              PcmResampler.field_f = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienparamine", (byte) 112, GameResourceArchive.field_d, "");
              NameSuggestionsPanel.field_M = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienminer", (byte) 77, GameResourceArchive.field_d, "");
              IntrusiveDeque.field_g = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienminer_door", (byte) 63, GameResourceArchive.field_d, "");
              StartupProgressState.field_b = SpriteAndRasterEffects.buildRotatedSpriteFrames(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -36, GameResourceArchive.field_d, "alienasteroid_1"), 64);
              RasterHighlightSupport.field_b = SpriteAndRasterEffects.buildRotatedSpriteFrames(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -92, GameResourceArchive.field_d, "alienasteroid_2"), 64);
              FullscreenStatusDialog.field_lb = SpriteAndRasterEffects.buildRotatedSpriteFrames(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -81, GameResourceArchive.field_d, "alienasteroid_3"), 64);
              PasswordValidator.field_s = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienbattlecarrier", (byte) 54, GameResourceArchive.field_d, "");
              PowerUpPickup.field_r = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienbattlecarrier_side_arms", (byte) 85, GameResourceArchive.field_d, "");
              TextLineMetrics.field_i = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienbattlecarrier_middle_arms", (byte) 90, GameResourceArchive.field_d, "");
              ImageProducerRasterBuffer.field_k = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienbunker", (byte) 123, GameResourceArchive.field_d, "");
              AccountNameEncoding.field_a = SpriteAndRasterEffects.repeatSpriteReference(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -111, GameResourceArchive.field_d, "alienbunker_rubble"), ImageProducerRasterBuffer.field_k.length);
              PowerUpPickup.field_j = new IndexedSprite[ImageProducerRasterBuffer.field_k.length];
              DequeCursor.field_l = new IndexedSprite[ImageProducerRasterBuffer.field_k.length];
              break;
            }
            TitleScreenResources.field_a[var2_int].normalizeCanvas();
            ClientDisplaySupport.field_e[var2_int] = TitleScreenResources.field_a[var2_int].copyFlippedHorizontal();
            var2_int++;
          } while (var3 == 0);
          var2_int = 0;
          do {
            if (!(var2_int < PowerUpPickup.field_j.length)) {
              ArchiveRequest.field_C.setAsRasterTarget(100);
              DeferredGamePacket.field_m = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienbunker_big", (byte) 123, GameResourceArchive.field_d, "");
              this.normalizeSpriteFrameCanvases(99, DeferredGamePacket.field_m);
              break;
            }
            ImageProducerRasterBuffer.field_k[var2_int].normalizeCanvas();
            AccountNameEncoding.field_a[var2_int].normalizeCanvas();
            PowerUpPickup.field_j[var2_int] = ImageProducerRasterBuffer.field_k[var2_int].copy();
            PowerUpPickup.field_j[var2_int].scalePaletteBrightness(128);
            DequeCursor.field_l[var2_int] = AccountNameEncoding.field_a[var2_int].copy();
            DequeCursor.field_l[var2_int].scalePaletteBrightness(128);
            var2_int++;
          } while (var3 == 0);
          if (param0 >= -110) {
            this.field_C = false;
          }
          AccountRequestState.field_a = SpriteAndRasterEffects.repeatSpriteReference(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -80, GameResourceArchive.field_d, "alienbunker_big_rubble"), DeferredGamePacket.field_m.length);
          this.normalizeSpriteFrameCanvases(85, AccountRequestState.field_a);
          HyperlinkPainter.field_b = SpriteAndRasterEffects.repeatSpriteReference(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -34, GameResourceArchive.field_d, "alienbunker_big_fire_mask"), DeferredGamePacket.field_m.length);
          this.normalizeSpriteFrameCanvases(99, HyperlinkPainter.field_b);
          LevelSession.field_db = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("aliencombattank", (byte) 105, GameResourceArchive.field_d, "");
          var2_int = 0;
          do {
            if (!(LevelSession.field_db.length > var2_int)) {
              MenuArtworkSupport.field_a = SpriteAndRasterEffects.repeatSpriteReference(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -110, GameResourceArchive.field_d, "aliencombattank_rubble"), LevelSession.field_db.length);
              break;
            }
            LevelSession.field_db[var2_int].normalizeCanvas();
            var2_int++;
          } while (var3 == 0);
          var2_int = 0;
          do {
            if (!(var2_int < MenuArtworkSupport.field_a.length)) {
              LevelDefinition.field_e = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienbattletank", (byte) 62, GameResourceArchive.field_d, "");
              break;
            }
            MenuArtworkSupport.field_a[var2_int].normalizeCanvas();
            var2_int++;
          } while (var3 == 0);
          var2_int = 0;
          do {
            if (!(var2_int < LevelDefinition.field_e.length)) {
              CheckboxWidget.field_I = SpriteAndRasterEffects.repeatSpriteReference(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -42, GameResourceArchive.field_d, "alienbattletank_rubble"), LevelDefinition.field_e.length);
              break;
            }
            LevelDefinition.field_e[var2_int].normalizeCanvas();
            var2_int++;
          } while (var3 == 0);
          var2_int = 0;
          while (CheckboxWidget.field_I.length > var2_int) {
            CheckboxWidget.field_I[var2_int].normalizeCanvas();
            var2_int++;
            if (var3 != 0) {
              return;
            }
          }
          BoundedRandomAccessFile.field_c = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienattackcopter", (byte) 113, GameResourceArchive.field_d, "");
          ArchiveProvider.field_a = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("aliendoomcopter", (byte) 118, GameResourceArchive.field_d, "");
          LoginMethod.field_c = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienflyingbattlestation", (byte) 111, GameResourceArchive.field_d, "");
          GuestPlayConfirmationForm.field_R = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alienalienbattleship", (byte) 84, GameResourceArchive.field_d, "");
          WhirlpoolHasher.field_d = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alien_meteor", (byte) 82, GameResourceArchive.field_d, "");
          AccountAndArchiveServices.field_c = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alien_abductor", (byte) 94, GameResourceArchive.field_d, "");
          LoginPanel.field_O = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_tesla_coil", (byte) 64, GameResourceArchive.field_d, "");
          LoginCredentials.field_a = this.repeatIndexedSpriteFrames(-1745, 2, IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -55, GameResourceArchive.field_d, "scenery_tile_tesla_coil_broken"));
          this.normalizeSpriteFrameCanvases(122, LoginCredentials.field_a);
          DropTargetWidgetContainer.field_H = this.copyVerticallyFlippedFrames(LoginPanel.field_O, 65793);
          SingleChildWidgetContainer.field_G = this.copyVerticallyFlippedFrames(LoginCredentials.field_a, 65793);
          IndexedSpriteLoader.field_b = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("alien_cargo_ship", (byte) 101, GameResourceArchive.field_d, "");
          DequeWidgetContainer.field_B[0] = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_girder_1", (byte) 89, GameResourceArchive.field_d, "");
          DequeWidgetContainer.field_B[1] = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_girder_2", (byte) 110, GameResourceArchive.field_d, "");
          DequeWidgetContainer.field_B[2] = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_girder_3", (byte) 116, GameResourceArchive.field_d, "");
          GameProgressUpdate.field_n[0] = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_background_1", (byte) 72, GameResourceArchive.field_d, "");
          GameProgressUpdate.field_n[1] = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_window", (byte) 78, GameResourceArchive.field_d, "");
          GameProgressUpdate.field_n[2] = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_background_3", (byte) 107, GameResourceArchive.field_d, "");
          ProgressQuery.field_l = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_antennae_yagi", (byte) 54, GameResourceArchive.field_d, "");
          IsaacRandom.field_d = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_antennae_parabolic", (byte) 109, GameResourceArchive.field_d, "");
          FrameTimer.field_a = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_antennae_yagi_broken", (byte) 90, GameResourceArchive.field_d, "");
          DelimiterTextSupport.field_a = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_antennae_parabolic_broken", (byte) 83, GameResourceArchive.field_d, "");
          WidgetStyle.field_M[0] = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_platform_1", (byte) 110, GameResourceArchive.field_d, "");
          WidgetStyle.field_M[1] = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_platform_2", (byte) 102, GameResourceArchive.field_d, "");
          WidgetStyle.field_M[2] = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_platform_3", (byte) 72, GameResourceArchive.field_d, "");
          CommonInterfaceResources.field_b[0] = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_scenery_1", (byte) 64, GameResourceArchive.field_d, "");
          CommonInterfaceResources.field_b[1] = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_scenery_2", (byte) 82, GameResourceArchive.field_d, "");
          Base37TextSupport.field_e[0] = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_scenery_1_broken", (byte) 118, GameResourceArchive.field_d, "");
          Base37TextSupport.field_e[1] = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_scenery_2_broken", (byte) 68, GameResourceArchive.field_d, "");
          this.padFramesAgainstReferenceHeights(CommonInterfaceResources.field_b[0], 0, Base37TextSupport.field_e[0]);
          this.padFramesAgainstReferenceHeights(CommonInterfaceResources.field_b[1], 0, Base37TextSupport.field_e[1]);
          ResizableModalDialog.field_bb = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_docking_platform", (byte) 82, GameResourceArchive.field_d, "");
          TooltipAndWidgetTheme.field_m = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_gun_turret_base", (byte) 83, GameResourceArchive.field_d, "");
          TooltipAndWidgetTheme.field_m[0].normalizeCanvas();
          PendingReflectionCheck.field_i = SpriteAndRasterEffects.buildRotatedSpriteFrames(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -26, GameResourceArchive.field_d, "scenery_tile_mothership_gun_turret"), 32);
          ByteStorage.field_b = new IndexedSprite[1];
          ByteStorage.field_b[0] = TooltipAndWidgetTheme.field_m[0].copy();
          ByteStorage.field_b[0].flipVertically();
          ByteStorage.field_b[0].normalizeCanvas();
          HighscoreDisplayName.field_f = TooltipAndWidgetTheme.field_m;
          DropTargetWidgetContainer.field_I = SpriteAndRasterEffects.buildRotatedSpriteFrames(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -47, GameResourceArchive.field_d, "scenery_tile_mothership_missile_launcher"), 32);
          IntHashTable.field_g = this.repeatIndexedSpriteFrames(-1745, 4, IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -78, GameResourceArchive.field_d, "scenery_tile_mothership_docking_platform_broken"));
          ValidatedTextField.field_W = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_mothership_gun_turret_broken", (byte) 114, GameResourceArchive.field_d, "");
          MarkerSliderWidget.field_I = new IndexedSprite[1];
          MarkerSliderWidget.field_I[0] = ValidatedTextField.field_W[0].copy();
          MarkerSliderWidget.field_I[0].flipVertically();
          ClientSocketSupport.field_f = ValidatedTextField.field_W;
          GameLoginPacketSupport.field_b = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_smokestack", (byte) 114, GameResourceArchive.field_d, "");
          ParticleTrail.field_k = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_smokestack_broken", (byte) 59, GameResourceArchive.field_d, "");
          GameLoginPacketSupport.field_b[0].normalizeCanvas();
          ParticleTrail.field_k[0].normalizeCanvas();
          PasswordValidator.field_v = new IndexedSprite[1];
          ByteStorage.field_e = new IndexedSprite[1];
          PasswordValidator.field_v[0] = GameLoginPacketSupport.field_b[0].copyFlippedHorizontal();
          ByteStorage.field_e[0] = ParticleTrail.field_k[0].copyFlippedHorizontal();
          this.normalizeSpriteFrameCanvases(124, DequeWidgetContainer.field_B[0]);
          this.normalizeSpriteFrameCanvases(97, DequeWidgetContainer.field_B[1]);
          this.normalizeSpriteFrameCanvases(97, DequeWidgetContainer.field_B[2]);
          this.normalizeSpriteFrameCanvases(98, GameProgressUpdate.field_n[0]);
          this.normalizeSpriteFrameCanvases(91, GameProgressUpdate.field_n[1]);
          this.normalizeSpriteFrameCanvases(118, GameProgressUpdate.field_n[2]);
          this.normalizeSpriteFrameCanvases(118, ProgressQuery.field_l);
          this.normalizeSpriteFrameCanvases(99, IsaacRandom.field_d);
          this.normalizeSpriteFrameCanvases(107, FrameTimer.field_a);
          this.normalizeSpriteFrameCanvases(121, DelimiterTextSupport.field_a);
          this.normalizeSpriteFrameCanvases(82, WidgetStyle.field_M[0]);
          this.normalizeSpriteFrameCanvases(98, WidgetStyle.field_M[1]);
          this.normalizeSpriteFrameCanvases(127, WidgetStyle.field_M[2]);
          this.normalizeSpriteFrameCanvases(95, TitleScreenResources.field_c[0]);
          this.normalizeSpriteFrameCanvases(98, TitleScreenResources.field_c[1]);
          this.normalizeSpriteFrameCanvases(82, TitleScreenResources.field_c[2]);
          this.normalizeSpriteFrameCanvases(102, ResizableModalDialog.field_bb);
          this.normalizeSpriteFrameCanvases(86, TooltipAndWidgetTheme.field_m);
          this.normalizeSpriteFrameCanvases(107, HighscoreDisplayName.field_f);
          this.normalizeSpriteFrameCanvases(81, IntHashTable.field_g);
          this.normalizeSpriteFrameCanvases(99, ValidatedTextField.field_W);
          this.normalizeSpriteFrameCanvases(98, ClientSocketSupport.field_f);
          MouseWheelInput.field_a = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("human_abductee_male", (byte) 67, GameResourceArchive.field_d, "");
          MusicPatchNode.field_y = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("human_abductee_female", (byte) 87, GameResourceArchive.field_d, "");
          AccountServiceResult.field_e = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("human_abductee_baby", (byte) 95, GameResourceArchive.field_d, "");
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "DrPhlogistonSavesTheEarth.DB(" + param0 + ')');
        }
    }

    public DrPhlogistonSavesTheEarth() {
        this.field_H = 0;
        this.field_C = false;
    }

    private final boolean pollGameResourceInitialization(boolean param0, int param1) {
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = field_D ? 1 : 0;
        try {
          if (null != GameSoundArchive.field_b) {
            if (GameSoundArchive.field_b.ensureIndexLoaded(0) &&
              GameSoundArchive.field_b.tryLoadAllGroups((byte) 79)) {
              if (DelegatingCanvas.field_b.ensureIndexLoaded(0) &&
                DelegatingCanvas.field_b.tryLoadAllGroups((byte) 21)) {
                if (StartupLogoSupport.field_a.ensureIndexLoaded(0) &&
                  StartupLogoSupport.field_a.tryLoadAllGroups((byte) 56)) {
                  if (ArchiveSourceManager.field_a.ensureIndexLoaded(0) &&
                    ArchiveSourceManager.field_a.tryLoadAllGroups((byte) 53)) {
                    if (GameResourceArchive.field_d.ensureIndexLoaded(0) &&
                      GameResourceArchive.field_d.tryLoadAllGroups((byte) 84)) {
                      if (LevelArchiveSupport.field_a.ensureIndexLoaded(0) &&
                        LevelArchiveSupport.field_a.tryLoadAllGroups((byte) 64)) {
                        if (GuestPlayConfirmationForm.field_P.ensureIndexLoaded(0) &&
                          GuestPlayConfirmationForm.field_P.tryLoadAllGroups((byte) 109)) {
                          if (TitleScreenResources.field_b.ensureIndexLoaded(0) &&
                            TitleScreenResources.field_b.tryLoadGroupByName(255, "basic")) {
                            if (!param0) {
                              return false;
                            }
                            ByteStorage.finishAccountDialogTransitions(77);
                            SoundCache.field_c = new SoundCache(GameSoundArchive.field_b, DelegatingCanvas.field_b);
                            ProxyAuthenticationRequiredException.field_g = new PcmResampler(22050, AudioOutput.field_d);
                            this.loadGameSoundEffects((byte) -30);
                            GameSoundArchive.field_b = null;
                            return false;
                          }
                          StartupProgressState.setLoadingProgress(ValidatedTextField.formatArchiveGroupLoadingProgress(LevelImpactEffect.field_o, QuickChatParameterType.field_b, 34, "basic", TitleScreenResources.field_b), -118, 48.0f);
                          return false;
                        }
                        StartupProgressState.setLoadingProgress(ValidatedTextField.formatArchiveGroupLoadingProgress(ByteStorage.field_d, IndexedSpriteFrameLoader.field_a, 34, "", GuestPlayConfirmationForm.field_P), -127, 45.0f);
                        return false;
                      }
                      StartupProgressState.setLoadingProgress(ValidatedTextField.formatArchiveGroupLoadingProgress(DefaultTextWidgetRenderer.field_s, CursorBackedSecondaryDeque.field_e, 34, "", LevelArchiveSupport.field_a), -115, 40.0f);
                      return false;
                    }
                    StartupProgressState.setLoadingProgress(ValidatedTextField.formatArchiveGroupLoadingProgress(LevelImpactEffect.field_o, QuickChatParameterType.field_b, 34, "", GameResourceArchive.field_d), -118, 18.0f);
                    return false;
                  }
                  StartupProgressState.setLoadingProgress(ValidatedTextField.formatArchiveGroupLoadingProgress(AccountCreationResultPanel.field_Fb, GouraudRasterizer.field_a, 34, "", ArchiveSourceManager.field_a), -105, 13.0f);
                  return false;
                }
                StartupProgressState.setLoadingProgress(SocketConnector.formatArchiveGroupProgressById(AccountCreationResultPanel.field_Fb, StartupLogoSupport.field_a, GouraudRasterizer.field_a, 0, 17733), -83, 10.0f);
                return false;
              }
              StartupProgressState.setLoadingProgress(ValidatedTextField.formatArchiveGroupLoadingProgress(AccountAndArchiveServices.field_h, MusicPatch.field_o, 34, "", DelegatingCanvas.field_b), -105, 8.0f);
              return false;
            }
            StartupProgressState.setLoadingProgress(ValidatedTextField.formatArchiveGroupLoadingProgress(AccountAndArchiveServices.field_h, MusicPatch.field_o, 34, "", GameSoundArchive.field_b), -88, 5.0f);
            return false;
          }
          if (null != DelegatingCanvas.field_b) {
            ProxyAuthenticationRequiredException.field_g = null;
            DelegatingCanvas.field_b = null;
            IterableNodeHashTable.resetFrameTimingAndInputHistory((byte) 86);
            return false;
          }
          if (null != ArchiveSourceManager.field_a) {
            StartupProgressState.setLoadingProgress(QuickChatPhrase.field_x, -83, 55.0f);
            this.renderClientFrame(0);
            PasswordValidator.field_q = MusicTrack.load(ArchiveSourceManager.field_a, "", "Dr_Phlogiston_Title");
            StartupPresentation.field_a.prepareTrackSamples(0, StartupLogoSupport.field_a, 0, PasswordValidator.field_q, SoundCache.field_c);
            DelimiterTextSupport.field_c = MusicTrack.load(ArchiveSourceManager.field_a, "", "Dr_Phlogiston_Earth");
            StartupPresentation.field_a.prepareTrackSamples(0, StartupLogoSupport.field_a, 0, DelimiterTextSupport.field_c, SoundCache.field_c);
            ActorParticleTrail.field_l = MusicTrack.load(ArchiveSourceManager.field_a, "", "Dr_Phlogiston_Space");
            StartupPresentation.field_a.prepareTrackSamples(0, StartupLogoSupport.field_a, 0, ActorParticleTrail.field_l, SoundCache.field_c);
            GameLoginPacketSupport.field_e = MusicTrack.load(ArchiveSourceManager.field_a, "", "Dr_Phlogiston_Alien");
            StartupPresentation.field_a.prepareTrackSamples(0, StartupLogoSupport.field_a, 0, GameLoginPacketSupport.field_e, SoundCache.field_c);
            BitPacketBuffer.field_l = MusicTrack.load(ArchiveSourceManager.field_a, "", "Dr_Phlogiston_Boss_Break");
            MaskedTextFieldPainter.field_x = MusicTrack.load(ArchiveSourceManager.field_a, "", "Dr_Phlogiston_GameOver_jingle");
            StartupPresentation.field_a.prepareTrackSamples(0, StartupLogoSupport.field_a, 0, MaskedTextFieldPainter.field_x, SoundCache.field_c);
            TrackedSoundEffect.field_l = MusicTrack.load(ArchiveSourceManager.field_a, "", "Dr_Phlogiston_GameComplete_jingle");
            StartupPresentation.field_a.prepareTrackSamples(0, StartupLogoSupport.field_a, 0, TrackedSoundEffect.field_l, SoundCache.field_c);
            StartupPresentation.field_a.releasePatchSampleIds((byte) 47);
            SoundCache.field_c = null;
            ArchiveSourceManager.field_a = null;
            StartupLogoSupport.field_a = null;
            IterableNodeHashTable.resetFrameTimingAndInputHistory((byte) 86);
            return false;
          }
          if (null != GameResourceArchive.field_d) {
            if (this.field_H == 0) {
              this.loadGameFonts((byte) -83);
            }
            if (this.field_H == 1) {
              this.loadHudAndInterfaceAssets(2);
            }
            if (2 == this.field_H) {
              this.loadActIntroAssets((byte) 22);
            }
            if (this.field_H == 3) {
              this.buildEffectsAndSceneryAssets(-11666);
            }
            if (this.field_H == 4) {
              this.loadAlienAndScenerySpriteSets((byte) -125);
            }
            if (this.field_H == 5) {
              this.loadWeaponVisualAssets(true);
            }
            if (this.field_H == 6) {
              this.loadPickupAndBackgroundAssets(125);
            }
            if (this.field_H == 7) {
              this.loadMembershipAndMenuAssets(-23796);
            }
            if (this.field_H == 8) {
              GameResourceArchive.field_d = null;
            }
            this.field_H = this.field_H + 1;
            IterableNodeHashTable.resetFrameTimingAndInputHistory((byte) 86);
            return false;
          }
          if (null != LevelArchiveSupport.field_a) {
            var3_int = 0;
            do {
              if (var3_int >= 9) {
                LevelArchiveSupport.field_a = null;
                IterableNodeHashTable.resetFrameTimingAndInputHistory((byte) 86);
                break;
              }
              DiskArchiveRequest.field_K[var3_int] = new LevelDefinition(LevelArchiveSupport.field_a.getFileByName("", "AchirdAttacks_level_" + (1 + var3_int) + ".lvl", 24874), var3_int % 3 + 1);
              var3_int++;
            } while (var10 == 0);
            return false;
          }
          var3_int = 0;
          do {
            if (13 <= var3_int) {
              CursorBackedSecondaryDeque.field_f = 0;
              StartupPresentation.initializeMenuOptionLabels((byte) 88);
              var3_int = 3072;
              break;
            }
            ClientFrameQueues.field_a[var3_int] = new GameMenuPage(var3_int);
            var3_int++;
          } while (var10 == 0);
          var4 = 30;
          var5 = 15;
          var6 = 10;
          var7 = -2;
          var8 = AccountRegistrationPanel.field_Y.field_y - 20;
          var9 = AccountRegistrationPanel.field_Y.field_w - 20;
          ClientException.configureMembershipBenefitsLayout(var9, var8, (byte) -96, var5, var4, AccountRegistrationPanel.field_Y, var7, var6, var3_int);
          BranchingArcEffect.setMembershipSlideshowSprites(1000, NetworkArchiveRequest.field_R);
          DiskArchiveRequest.setMembershipForeground(TrackedSoundEffect.field_j, 121, CheckboxWidget.field_M);
          if (param1 > -91) {
            field_L = (String) null;
          }
          DraggableWidgetContainer.setMembershipLogoSprite(AccountLoginSupport.field_g, 21914);
          MembershipOfferSupport.configureMembershipOffers((java.applet.Applet) (this), 2, 1052688, 150, StartupMeshMaterial.field_e, 15488514);
          DisplayNameSelectionPanel.configureMembershipSlideTiming((byte) 109, 50);
          ModalDialogHost.setTargetFrameRate(0, 50);
          if (!GuestSessionSupport.isGuestSession(0)) {
            MusicPatchEnvelope.field_f = BufferedRandomAccessFile.queueAndSendGameProgressQuery(4, (byte) -79);
            EmailValidationError.field_c = ParticleTrail.queueProgressLoadRequest(0, 5, 1, true);
          }
          IterableNodeHashTable.resetFrameTimingAndInputHistory((byte) 86);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var3), "DrPhlogistonSavesTheEarth.FB(" + param0 + ',' + param1 + ')');
        }
    }

    private final void buildEffectsAndSceneryAssets(int param0) {
        RgbSprite dupTemp$1 = null;
        RuntimeException runtimeException = null;
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        RuntimeException decompiledCaughtException = null;
        var6 = field_D ? 1 : 0;
        try {
          StartupProgressState.setLoadingProgress(RichTextWidget.field_O, -103, 73.0f);
          EmailAddressValidator.field_d = new RgbSprite(50, 300);
          FullscreenFocusCanvas.field_f = new IndexedSprite(50, 300, 2);
          var2_int = FullscreenFocusCanvas.field_f.field_d * 260;
          var3 = -1 + FullscreenFocusCanvas.field_f.field_m.length;
          var4 = var2_int;
          do {
            if (var3 < var4) {
              AccountRegistrationPanel.field_O = new RgbSprite(640, 430);
              AccountRegistrationPanel.field_O.bindAsRenderTarget();
              var4 = 336 * SoftwareRasterizer.field_k;
              break;
            }
            FullscreenFocusCanvas.field_f.field_m[var4] = (byte) 1;
            var4++;
          } while (var6 == 0);
          var5 = 0;
          do {
            if (var5 >= 2000) {
              var5 = 0;
              break;
            }
            SoftwareRasterizer.field_l[ActorParticleTrail.nextBoundedRandomInt(var4, param0 + 11670, EmailDomainValidator.field_c)] = 65793 * (ActorParticleTrail.nextBoundedRandomInt(254, 4, EmailDomainValidator.field_c) + 1);
            var5++;
          } while (var6 == 0);
          do {
            if (430 <= var5) {
              ArchiveRequest.field_C.setAsRasterTarget(125);
              AppletAccess.field_b = new RgbSprite(640, 430);
              AppletAccess.field_b.bindAsRenderTarget();
              break;
            }
            SoftwareRasterizer.drawHorizontalLineAlpha(0, var5, 640, 258 * ((9 + var5) / 7), (var5 + 435) / 3);
            var5++;
          } while (var6 == 0);
          var5 = 0;
          do {
            if (var5 >= 1500) {
              var5 = 0;
              break;
            }
            SoftwareRasterizer.field_l[ActorParticleTrail.nextBoundedRandomInt(SoftwareRasterizer.field_l.length, ProxyAuthenticationRequiredException.bitwiseXor(param0, -11670), EmailDomainValidator.field_c)] = ActorParticleTrail.nextBoundedRandomInt(256, 4, EmailDomainValidator.field_c) * 65793;
            var5++;
          } while (var6 == 0);
          do {
            if (var5 >= 500) {
              var5 = 0;
              break;
            }
            SoftwareRasterizer.field_l[ActorParticleTrail.nextBoundedRandomInt(SoftwareRasterizer.field_l.length, 4, EmailDomainValidator.field_c)] = 131329 * ActorParticleTrail.nextBoundedRandomInt(128, 4, EmailDomainValidator.field_c);
            var5++;
          } while (var6 == 0);
          do {
            if (var5 >= 500) {
              ArchiveRequest.field_C.setAsRasterTarget(96);
              AppletSessionSupport.field_e = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -103, GameResourceArchive.field_d, "background_bath");
              HyperlinkPainter.field_h = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -52, GameResourceArchive.field_d, "background_london");
              MouseWheelInput.field_f = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -121, GameResourceArchive.field_d, "background_brighton");
              WhirlpoolHasher.field_o = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -97, GameResourceArchive.field_d, "midground_earth");
              WidgetStyle.field_K = SocketArchiveNetworkClient.loadRgbSpriteFramesByName("", GameResourceArchive.field_d, -116, "background_space");
              dupTemp$1 = WidgetStyle.field_K[1];
              dupTemp$1.field_D = dupTemp$1.field_D + 800;
              break;
            }
            SoftwareRasterizer.field_l[ActorParticleTrail.nextBoundedRandomInt(SoftwareRasterizer.field_l.length, 4, EmailDomainValidator.field_c)] = ActorParticleTrail.nextBoundedRandomInt(128, 4, EmailDomainValidator.field_c) * 65794;
            var5++;
          } while (var6 == 0);
          if (param0 != -11666) {
            return;
          }
          ClientOverlayState.field_b = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "midground_space", true);
          EmailValidationError.field_g = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -111, GameResourceArchive.field_d, "background_alien");
          ArchiveNetworkClient.field_e = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -79, GameResourceArchive.field_d, "background_alien_8");
          AlienBackgroundArtwork.field_b = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -112, GameResourceArchive.field_d, "background_alien_9");
          FullscreenFocusCanvas.field_e = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "scenery_earth_background_clouds_lit", true);
          EditableTextField.field_R[0] = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "scenery_space_background_asteroid_1", true);
          EditableTextField.field_R[1] = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "scenery_space_background_asteroid_2", true);
          EditableTextField.field_R[2] = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "scenery_space_background_asteroid_3", true);
          EditableTextField.field_R[3] = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "scenery_space_background_asteroid_4", true);
          EditableTextField.field_R[4] = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "scenery_space_background_asteroid_5", true);
          SingleChildWidgetContainer.field_F = ProxyAuthenticationRequiredException.loadRgbSpriteByName("", GameResourceArchive.field_d, "background_space_comet", true);
          MusicPatchNode.field_w = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -89, GameResourceArchive.field_d, "midground_alien");
          RankingQuery.field_k = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -45, GameResourceArchive.field_d, "midground_alien_8");
          MatchingFieldValidator.field_v = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -77, GameResourceArchive.field_d, "midground_alien_9");
          ArchiveIndex.field_e = IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -116, GameResourceArchive.field_d, "playership");
          ArchiveIndex.field_e.padWithinSpriteCanvas(3);
          MusicPatchEnvelope.field_e = ArchiveIndex.field_e.field_k;
          MusicPatchPcmStream.field_l = ArchiveIndex.field_e.field_d;
          MusicPatchPcmStream.field_p = MusicPatchPcmStream.field_l / 2;
          MusicPatchEnvelope.field_q = MusicPatchEnvelope.field_e / 2;
          ArchiveSourceManager.field_f = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -85, GameResourceArchive.field_d, "scenery_tile_earth_1"), (byte) 88);
          DisplayNameSelectionPanel.field_L = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -118, GameResourceArchive.field_d, "scenery_tile_earth_2"), (byte) 103);
          LevelDefinition.field_f = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -120, GameResourceArchive.field_d, "scenery_tile_earth_3"), (byte) -60);
          ValidatedTextField.field_U = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -126, GameResourceArchive.field_d, "scenery_tile_earth_4"), (byte) 24);
          LevelActor.field_v = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -106, GameResourceArchive.field_d, "scenery_tile_earth_5"), (byte) 113);
          UiWidget.field_h = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -55, GameResourceArchive.field_d, "scenery_tile_earth_6"), (byte) -124);
          PunctuationKeyMappings.field_a = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -29, GameResourceArchive.field_d, "scenery_tile_earth_7"), (byte) 120);
          AsyncUrlDownload.field_e = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -127, GameResourceArchive.field_d, "scenery_tile_earth_8"), (byte) -29);
          NameSuggestionsPanel.field_Q = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -82, GameResourceArchive.field_d, "scenery_tile_earth_9"), (byte) 118);
          GouraudRasterizer.field_e = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -49, GameResourceArchive.field_d, "scenery_tile_earth_10"), (byte) 127);
          MatchingFieldValidator.field_s = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_11", (byte) 99, GameResourceArchive.field_d, "");
          MatchingFieldValidator.field_s[0].normalizeCanvas();
          AccountFormSupport.field_c = new IndexedSprite[1];
          AccountFormSupport.field_c[0] = MatchingFieldValidator.field_s[0].copy();
          AccountFormSupport.field_c[0].flipHorizontally();
          DequeCursor.field_f = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -109, GameResourceArchive.field_d, "scenery_tile_earth_1_rubble"), (byte) -34);
          LoginMethod.field_d = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -112, GameResourceArchive.field_d, "scenery_tile_earth_2_rubble"), (byte) 110);
          KeyboardListenerRemoval.field_b = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -78, GameResourceArchive.field_d, "scenery_tile_earth_3_rubble"), (byte) -20);
          IntHashTable.field_e = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -36, GameResourceArchive.field_d, "scenery_tile_earth_4_rubble"), (byte) -48);
          MaskedTextFieldPainter.field_z = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -76, GameResourceArchive.field_d, "scenery_tile_earth_5_rubble"), (byte) -23);
          AccountCreationResultPanel.field_Cb = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -107, GameResourceArchive.field_d, "scenery_tile_earth_6_rubble"), (byte) 90);
          ValidationStatusIcon.field_L = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -77, GameResourceArchive.field_d, "scenery_tile_earth_7_rubble"), (byte) -97);
          GrowableIntArray.field_c = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -57, GameResourceArchive.field_d, "scenery_tile_earth_8_rubble"), (byte) -40);
          ByteArrayPoolSupport.field_a = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -61, GameResourceArchive.field_d, "scenery_tile_earth_9_rubble"), (byte) 103);
          StrongCacheEntry.field_A = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -29, GameResourceArchive.field_d, "scenery_tile_earth_10_rubble"), (byte) -77);
          NodeHashTableIterator.field_i = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_11_rubble", (byte) 84, GameResourceArchive.field_d, "");
          NodeHashTableIterator.field_i[0].normalizeCanvas();
          NodeHashTableIterator.field_h = new IndexedSprite[1];
          NodeHashTableIterator.field_h[0] = NodeHashTableIterator.field_i[0].copy();
          NodeHashTableIterator.field_h[0].flipHorizontally();
          MaskedTextFieldPainter.field_y = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -69, GameResourceArchive.field_d, "scenery_tile_earth_1_fire_mask"), (byte) 105);
          WeightedCacheEntry.field_u = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -31, GameResourceArchive.field_d, "scenery_tile_earth_2_fire_mask"), (byte) -120);
          PcmResampler.field_b = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -68, GameResourceArchive.field_d, "scenery_tile_earth_3_fire_mask"), (byte) 17);
          AgeValidator.field_q = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -70, GameResourceArchive.field_d, "scenery_tile_earth_4_fire_mask"), (byte) -124);
          DequeWidgetContainer.field_z = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -123, GameResourceArchive.field_d, "scenery_tile_earth_5_fire_mask"), (byte) 98);
          MarkerSliderWidget.field_Q = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -108, GameResourceArchive.field_d, "scenery_tile_earth_6_fire_mask"), (byte) -7);
          GameMenuPage.field_d = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -71, GameResourceArchive.field_d, "scenery_tile_earth_7_fire_mask"), (byte) 1);
          AccountLoginSupport.field_c = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -61, GameResourceArchive.field_d, "scenery_tile_earth_8_fire_mask"), (byte) -28);
          MusicPatchEnvelope.field_h = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -53, GameResourceArchive.field_d, "scenery_tile_earth_9_fire_mask"), (byte) 119);
          StandardContentDialog.field_vb = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -25, GameResourceArchive.field_d, "scenery_tile_earth_10_fire_mask"), (byte) -126);
          NanoFrameTimer.field_j = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_11_fire_mask", (byte) 73, GameResourceArchive.field_d, "");
          NanoFrameTimer.field_j[0].normalizeCanvas();
          SectorCacheStore.field_f = new IndexedSprite[1];
          SectorCacheStore.field_f[0] = NanoFrameTimer.field_j[0].copy();
          SectorCacheStore.field_f[0].flipHorizontally();
          ImageProducerRasterBuffer.field_m = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -30, GameResourceArchive.field_d, "scenery_tile_earth_bath_01"), (byte) -35);
          StartupProgressState.field_c = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -107, GameResourceArchive.field_d, "scenery_tile_earth_bath_02"), (byte) -7);
          DisplayNameValidation.field_c = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_03", (byte) 115, GameResourceArchive.field_d, "");
          DisplayNameValidation.field_c[0].normalizeCanvas();
          RasterStateSnapshot.field_l = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -89, GameResourceArchive.field_d, "scenery_tile_earth_bath_04"), (byte) -110);
          ClientLookupTables.field_g = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -117, GameResourceArchive.field_d, "scenery_tile_earth_bath_05"), (byte) -24);
          LevelArchiveSupport.field_g = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -58, GameResourceArchive.field_d, "scenery_tile_earth_bath_06"), (byte) 101);
          LoginCredentials.field_c = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -93, GameResourceArchive.field_d, "scenery_tile_earth_bath_07"), (byte) 112);
          QuickChatPhrase.field_y = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -43, GameResourceArchive.field_d, "scenery_tile_earth_bath_08"), (byte) 117);
          NanoFrameTimer.field_d = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -80, GameResourceArchive.field_d, "scenery_tile_earth_bath_09"), (byte) 23);
          RasterStateSnapshot.field_t = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -59, GameResourceArchive.field_d, "scenery_tile_earth_bath_10"), (byte) 103);
          ActCompletionArtwork.field_c = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_11", (byte) 71, GameResourceArchive.field_d, "");
          ActCompletionArtwork.field_c[0].normalizeCanvas();
          UsernameLoginCredentials.field_m = new IndexedSprite[1];
          UsernameLoginCredentials.field_m[0] = ActCompletionArtwork.field_c[0].copy();
          UsernameLoginCredentials.field_m[0].flipHorizontally();
          IntrusiveNode.field_d = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_01_broken", (byte) 108, GameResourceArchive.field_d, "");
          IntrusiveNode.field_d[0].normalizeCanvas();
          PendingReflectionCheck.field_q = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_02_broken", (byte) 92, GameResourceArchive.field_d, "");
          PendingReflectionCheck.field_q[0].normalizeCanvas();
          ResizableModalDialog.field_V = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_03_broken", (byte) 86, GameResourceArchive.field_d, "");
          ResizableModalDialog.field_V[0].normalizeCanvas();
          QuickChatPhraseRepository.field_g = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_04_broken", (byte) 109, GameResourceArchive.field_d, "");
          QuickChatPhraseRepository.field_g[0].normalizeCanvas();
          ArchiveSourceManager.field_k = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -59, GameResourceArchive.field_d, "scenery_tile_earth_bath_05_broken"), (byte) -88);
          GameClientShell.field_x = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_06_broken", (byte) 80, GameResourceArchive.field_d, "");
          GameClientShell.field_x[0].normalizeCanvas();
          OutgoingClientTraffic.field_a = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -81, GameResourceArchive.field_d, "scenery_tile_earth_bath_07_broken"), (byte) 102);
          AccountServiceResult.field_c = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_08_broken", (byte) 120, GameResourceArchive.field_d, "");
          AccountServiceResult.field_c[0].normalizeCanvas();
          ParticleTrail.field_d = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -39, GameResourceArchive.field_d, "scenery_tile_earth_bath_09_broken"), (byte) 89);
          field_G = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -71, GameResourceArchive.field_d, "scenery_tile_earth_bath_10_broken"), (byte) 7);
          RichTextWidget.field_S = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_11_broken", (byte) 61, GameResourceArchive.field_d, "");
          RichTextWidget.field_S[0].normalizeCanvas();
          MatchingFieldValidator.field_p = new IndexedSprite[1];
          MatchingFieldValidator.field_p[0] = ActCompletionArtwork.field_c[0].copy();
          MatchingFieldValidator.field_p[0].flipHorizontally();
          AccountLoginSupport.field_a = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_01_fire_mask", (byte) 121, GameResourceArchive.field_d, "");
          AccountLoginSupport.field_a[0].normalizeCanvas();
          MembershipOfferSupport.field_b = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_02_fire_mask", (byte) 108, GameResourceArchive.field_d, "");
          MembershipOfferSupport.field_b[0].normalizeCanvas();
          NetworkArchiveRequest.field_L = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_03_fire_mask", (byte) 75, GameResourceArchive.field_d, "");
          NetworkArchiveRequest.field_L[0].normalizeCanvas();
          ResizableModalDialog.field_Y = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_04_fire_mask", (byte) 106, GameResourceArchive.field_d, "");
          ResizableModalDialog.field_Y[0].normalizeCanvas();
          ClientLookupTables.field_f = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_05_fire_mask", (byte) 114, GameResourceArchive.field_d, "");
          ClientLookupTables.field_f[0].normalizeCanvas();
          GameMenuPage.field_f = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_06_fire_mask", (byte) 60, GameResourceArchive.field_d, "");
          GameMenuPage.field_f[0].normalizeCanvas();
          SoundCache.field_g = this.buildMirroredSceneryFrame(IndexedSpriteLoader.loadIndexedSpriteByName("", (byte) -48, GameResourceArchive.field_d, "scenery_tile_earth_bath_07_fire_mask"), (byte) 101);
          SoundCache.field_g[0].normalizeCanvas();
          MusicPatchEnvelope.field_r = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_08_fire_mask", (byte) 62, GameResourceArchive.field_d, "");
          MusicPatchEnvelope.field_r[0].normalizeCanvas();
          SocketArchiveNetworkClient.field_n = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_09_fire_mask", (byte) 102, GameResourceArchive.field_d, "");
          SocketArchiveNetworkClient.field_n[0].normalizeCanvas();
          WidgetStyleLayer.field_g = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_10_fire_mask", (byte) 120, GameResourceArchive.field_d, "");
          WidgetStyleLayer.field_g[0].normalizeCanvas();
          TextFieldValidator.field_k = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_earth_bath_11_fire_mask", (byte) 125, GameResourceArchive.field_d, "");
          TextFieldValidator.field_k[0].normalizeCanvas();
          IndexedSpriteFrameLoader.field_e = new IndexedSprite[1];
          IndexedSpriteFrameLoader.field_e[0] = TextFieldValidator.field_k[0].copy();
          IndexedSpriteFrameLoader.field_e[0].flipHorizontally();
          EmailAvailabilityQuery.field_b = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_alien_1", (byte) 107, GameResourceArchive.field_d, "");
          IndexedSpriteFrameLoader.field_d = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_alien_2", (byte) 103, GameResourceArchive.field_d, "");
          LoginPacketMethod.field_b = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_alien_3", (byte) 112, GameResourceArchive.field_d, "");
          GameResourceArchive.field_e = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("scenery_tile_alien_4", (byte) 72, GameResourceArchive.field_d, "");
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "DrPhlogistonSavesTheEarth.HB(" + param0 + ')');
        }
    }

    static {
        field_L = "Resume Game";
        field_E = "Retry";
        field_F = new IntrusiveDeque();
    }
}
