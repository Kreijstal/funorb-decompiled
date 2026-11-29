/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;
import java.io.PrintStream;

public final class Lexicominos extends NetworkGameClient {
    static RgbSprite field_I;
    static String field_H;
    private boolean field_K;
    static boolean field_M;
    static int field_G;
    static boolean field_E;
    static String field_F;
    private int field_J;
    public static boolean field_L;

    private final boolean loadGameResources(byte param0, boolean param1) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        RgbSprite dupTemp$2 = null;
        RgbSprite dupTemp$3 = null;
        int stackIn_127_0 = 0;
        int stackIn_127_1 = 0;
        int stackIn_150_0 = 0;
        int stackIn_159_0 = 0;
        int stackIn_159_1 = 0;
        int[] stackIn_170_0 = null;
        int stackIn_180_0 = 0;
        int stackIn_189_0 = 0;
        int stackIn_189_1 = 0;
        int stackIn_203_0 = 0;
        int stackIn_205_0 = 0;
        int stackIn_205_1 = 0;
        int stackIn_219_0 = 0;
        PackedWordDictionary[] stackIn_241_0 = null;
        PackedWordDictionary[] stackIn_251_0 = null;
        boolean stackIn_254_0 = false;
        boolean stackIn_261_0 = false;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_253_0;
        PackedWordDictionary[] var3 = null;
        int var3_int = 0;
        RgbSprite[] var3_array = null;
        PcmSample var3_ref = null;
        RuntimeException var3_ref2 = null;
        int var4 = 0;
        PcmSample var4_ref_ke = null;
        int var5_int = 0;
        PackedWordDictionary[] var5 = null;
        int var6 = 0;
        RgbSprite var6_ref_db = null;
        int var7_int = 0;
        RgbSprite var7 = null;
        int[] var7_array = null;
        RgbSprite[] var7_array2 = null;
        int[] var8_ref_int__ = null;
        int var8 = 0;
        int[] var9 = null;
        int var9_int = 0;
        int var10_int = 0;
        int[] var10 = null;
        int var11_int = 0;
        int[] var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int[] var10Lifetime1;
        int[] var11Lifetime1;
        int stackIn_127_0Lifetime1;
        int stackIn_127_1Lifetime1;
        int var6Lifetime1;
        int var8Lifetime1;
        var17 = field_L ? 1 : 0;
        try {
          if (WhirlpoolHasher.field_m[0] == null) {
            if (BitPacketBuffer.field_p.ensureIndexLoaded(-61) &&
              BitPacketBuffer.field_p.tryLoadGroupByName("basic", 10762)) {
              if (!BitPacketBuffer.field_p.tryLoadGroupByName("roman20", param0 + 10848)) {
                ModalDialog.setStartupProgressText(16, WeightedCacheEntry.formatArchiveGroupLoadingProgress(BitPacketBuffer.field_p, (byte) 68, "roman20", TintedButtonPainter.field_t, ValidationStatusWidget.field_P), 0.0f);
                return false;
              }
              if (!BitPacketBuffer.field_p.tryLoadGroupByName("roman12", 10762)) {
                ModalDialog.setStartupProgressText(16, WeightedCacheEntry.formatArchiveGroupLoadingProgress(BitPacketBuffer.field_p, (byte) 94, "roman12", TintedButtonPainter.field_t, ValidationStatusWidget.field_P), 0.0f);
                return false;
              }
              if (ConnectedGameState.field_d.ensureIndexLoaded(106) &&
                ConnectedGameState.field_d.tryLoadGroupByName("roman20", 10762)) {
                if (!ConnectedGameState.field_d.tryLoadGroupByName("roman12", param0 ^ -10848)) {
                  ModalDialog.setStartupProgressText(16, WeightedCacheEntry.formatArchiveGroupLoadingProgress(ConnectedGameState.field_d, (byte) 124, "roman12", TintedButtonPainter.field_t, ValidationStatusWidget.field_P), 0.0f);
                  return false;
                }
                if (GrowableIntArray.field_a.ensureIndexLoaded(81) &&
                  GrowableIntArray.field_a.tryLoadAllGroups((byte) -124)) {
                  if (SocialContactEntry.field_gb.ensureIndexLoaded(79) &&
                    SocialContactEntry.field_gb.tryLoadAllGroups((byte) 120)) {
                    if (ClientCanvasRenderer.field_a.ensureIndexLoaded(-114) &&
                      ClientCanvasRenderer.field_a.tryLoadAllGroups((byte) -118)) {
                      if (SecondaryNodeDequeIterator.field_b.ensureIndexLoaded(113) &&
                        SecondaryNodeDequeIterator.field_b.tryLoadAllGroups((byte) 70)) {
                        if (SectorCacheStore.field_d.ensureIndexLoaded(87) &&
                          SectorCacheStore.field_d.tryLoadAllGroups((byte) -118)) {
                          if (DualLinkDeque.field_e.ensureIndexLoaded(param0 ^ -5) &&
                            DualLinkDeque.field_e.tryLoadAllGroups((byte) 55)) {
                            if (DraggableWidgetContainer.field_L.ensureIndexLoaded(99) &&
                              DraggableWidgetContainer.field_L.tryLoadAllGroups((byte) -127)) {
                              if (DualLinkDeque.field_a.ensureIndexLoaded(118) &&
                                DualLinkDeque.field_a.tryLoadAllGroups((byte) 15)) {
                                ModalDialog.setStartupProgressText(param0 + 102, ArchiveContainerDecoder.field_b, 90.0f);
                                this.renderClientFrame(18380);
                                if (!param1) {
                                  return false;
                                }
                                MusicPatchPcmStream.finishClientDialogTransitions(true);
                                WhirlpoolHasher.field_m[0] = VorbisSample.loadByName(GrowableIntArray.field_a, "", "turnover_page").decodeAllToPcm();
                                WhirlpoolHasher.field_m[1] = VorbisSample.loadByName(GrowableIntArray.field_a, "", "drop_book").decodeAllToPcm();
                                WhirlpoolHasher.field_m[4] = VorbisSample.loadByName(GrowableIntArray.field_a, "", "x2").decodeAllToPcm();
                                WhirlpoolHasher.field_m[5] = VorbisSample.loadByName(GrowableIntArray.field_a, "", "x3").decodeAllToPcm();
                                WhirlpoolHasher.field_m[6] = VorbisSample.loadByName(GrowableIntArray.field_a, "", "x4").decodeAllToPcm();
                                WhirlpoolHasher.field_m[7] = VorbisSample.loadByName(GrowableIntArray.field_a, "", "x5").decodeAllToPcm();
                                var3_ref = VorbisSample.loadByName(GrowableIntArray.field_a, "", "score_increase_loop").decodeAllToPcm();
                                var4_ref_ke = VorbisSample.loadByName(GrowableIntArray.field_a, "", "score_increase_stop").decodeAllToPcm();
                                WhirlpoolHasher.field_m[2] = QuickChatParameterType.joinAndAmplifyPcmSamples((byte) -42, var4_ref_ke, var3_ref);
                                BitPacketBuffer.field_o[2] = PcmSampleStream.createForPlaybackRate(WhirlpoolHasher.field_m[2], 100, 128);
                                WhirlpoolHasher.field_m[8] = SoundEffect.loadByName(SocialContactEntry.field_gb, "", "lexi_block_stop").toPcmSample();
                                PendingAchievementSubmission.field_r = new SoundCache(SocialContactEntry.field_gb, GrowableIntArray.field_a);
                                WhirlpoolHasher.field_m[9] = PendingAchievementSubmission.field_r.getMusicSampleByName((byte) -80, "drum_075_claves");
                                BitPacketBuffer.field_o[9] = PcmSampleStream.createForPlaybackRate(WhirlpoolHasher.field_m[9], 100, 128);
                                SectorCacheStore.resetFrameTiming(5);
                                return false;
                              }
                              ModalDialog.setStartupProgressText(16, WeightedCacheEntry.formatArchiveGroupLoadingProgress(DualLinkDeque.field_a, (byte) 97, "index", GamePacketLengthTable.field_a, GameMenuController.field_f), 86.0f);
                              return false;
                            }
                            ModalDialog.setStartupProgressText(16, WeightedCacheEntry.formatArchiveGroupLoadingProgress(DraggableWidgetContainer.field_L, (byte) 119, "", AlphaWidgetContainer.field_F, MouseWheelInput.field_e), (float)(10 + DraggableWidgetContainer.field_L.getGroupLoadPercentByName("", (byte) 112) * 76 / 100));
                            return false;
                          }
                          ModalDialog.setStartupProgressText(16, WeightedCacheEntry.formatArchiveGroupLoadingProgress(DualLinkDeque.field_e, (byte) 113, "", TintedButtonPainter.field_t, ValidationStatusWidget.field_P), 10.0f);
                          return false;
                        }
                        ModalDialog.setStartupProgressText(16, WeightedCacheEntry.formatArchiveGroupLoadingProgress(SectorCacheStore.field_d, (byte) 98, "", IsaacRandom.field_e, SocketArchiveNetworkClient.field_s), 9.0f);
                        return false;
                      }
                      ModalDialog.setStartupProgressText(16, WeightedCacheEntry.formatArchiveGroupLoadingProgress(SecondaryNodeDequeIterator.field_b, (byte) 42, "", AccountTextSupport.field_d, DiskArchiveRequest.field_y), 6.0f);
                      return false;
                    }
                    ModalDialog.setStartupProgressText(16, MeshDepthBuckets.formatArchiveGroupProgressById((byte) 100, ClientCanvasRenderer.field_a, AccountTextSupport.field_d, 0, DiskArchiveRequest.field_y), 5.0f);
                    return false;
                  }
                  ModalDialog.setStartupProgressText(param0 + 102, WeightedCacheEntry.formatArchiveGroupLoadingProgress(SocialContactEntry.field_gb, (byte) 37, "", MusicPatchPcmStream.field_p, ArchiveIndex.field_h), 4.0f);
                  return false;
                }
                ModalDialog.setStartupProgressText(param0 + 102, WeightedCacheEntry.formatArchiveGroupLoadingProgress(GrowableIntArray.field_a, (byte) 122, "", MusicPatchPcmStream.field_p, ArchiveIndex.field_h), 1.0f);
                return false;
              }
              ModalDialog.setStartupProgressText(16, WeightedCacheEntry.formatArchiveGroupLoadingProgress(ConnectedGameState.field_d, (byte) 37, "roman20", TintedButtonPainter.field_t, ValidationStatusWidget.field_P), 0.0f);
              return false;
            }
            ModalDialog.setStartupProgressText(16, WeightedCacheEntry.formatArchiveGroupLoadingProgress(BitPacketBuffer.field_p, (byte) 55, "basic", IsaacRandom.field_e, SocketArchiveNetworkClient.field_s), 0.0f);
            return false;
          }
          if (SecondaryNodeDequeIterator.field_b != null) {
            ModalDialog.setStartupProgressText(16, OfflineStartupSupport.field_b, 91.0f);
            this.renderClientFrame(param0 + 18466);
            SocialContactEntry.field_gb = null;
            GrowableIntArray.field_a = null;
            ImageProducerRasterBuffer.field_i[0] = MusicTrack.load(SecondaryNodeDequeIterator.field_b, "", "game");
            ImageProducerRasterBuffer.field_i[1] = MusicTrack.load(SecondaryNodeDequeIterator.field_b, "", "game2");
            ImageProducerRasterBuffer.field_i[2] = MusicTrack.load(SecondaryNodeDequeIterator.field_b, "", "game3");
            ImageProducerRasterBuffer.field_i[3] = MusicTrack.load(SecondaryNodeDequeIterator.field_b, "", "game4");
            ImageProducerRasterBuffer.field_i[4] = MusicTrack.load(SecondaryNodeDequeIterator.field_b, "", "game5");
            ImageProducerRasterBuffer.field_i[5] = MusicTrack.load(SecondaryNodeDequeIterator.field_b, "", "panic");
            ImageProducerRasterBuffer.field_i[6] = MusicTrack.load(SecondaryNodeDequeIterator.field_b, "", "titlescreen");
            ImageProducerRasterBuffer.field_i[7] = MusicTrack.load(SecondaryNodeDequeIterator.field_b, "", "gameover");
            var3_int = 0;
            boolean decompiledNaturalLoopExit4 = false;
            while (!(decompiledNaturalLoopExit4 = (!(ImageProducerRasterBuffer.field_i.length > var3_int)))) {
              if (var17 == 0) {
                if (ImageProducerRasterBuffer.field_i[var3_int] != null) {
                  CrossfadingMidiPcmStream.field_n.field_A.loadTrackInstruments(0, ImageProducerRasterBuffer.field_i[var3_int], (byte) 102, PendingAchievementSubmission.field_r, ClientCanvasRenderer.field_a);
                }
                var3_int++;
                continue;
              }
              break;
            }
            if (decompiledNaturalLoopExit4) {
              CrossfadingMidiPcmStream.field_n.field_A.releasePatchSampleIds(-94);
              ClientCanvasRenderer.field_a = null;
              PendingAchievementSubmission.field_r = null;
              SecondaryNodeDequeIterator.field_b = null;
              SectorCacheStore.resetFrameTiming(5);
            }
            return false;
          }
          if (null != BitPacketBuffer.field_p) {
            OrbCoinArtwork.field_e = ChatMessage.loadRgbSpriteByName("basic", "orbcoin", BitPacketBuffer.field_p, (byte) -70);
            ArchiveIndex.field_u = ChatMessage.loadRgbSpriteByName("basic", "unachieved", BitPacketBuffer.field_p, (byte) -41);
            KeyboardInputHandler.field_a = NamedFontLoader.loadBinaryBitmapFontByName(ConnectedGameState.field_d, 246, "roman20", "", BitPacketBuffer.field_p);
            TileFallConstraint.field_h = NamedFontLoader.loadBinaryBitmapFontByName(ConnectedGameState.field_d, 246, "roman12", "", BitPacketBuffer.field_p);
            FrameTimer.field_a = NamedFontLoader.loadCoverageBitmapFontByName(SectorCacheStore.field_d, "scorefont", "", DualLinkDeque.field_e, -2569);
            AppletRuntimeResources.field_d = NamedFontLoader.loadBinaryBitmapFontByName(DualLinkDeque.field_e, 246, "", "lexfont", SectorCacheStore.field_d);
            BitPacketBuffer.field_p = null;
            ConnectedGameState.field_d = null;
          }
          if (AccountDialogState.field_f != null) {
            if (param0 != -86) {
              return true;
            }
            if (DraggableWidgetContainer.field_L != null) {
              ModalDialog.setStartupProgressText(16, HuffmanCodec.field_b, 93.0f);
              this.renderClientFrame(param0 + 18466);
              DialWidgetPainter.field_a = IntroAnimationDecoder.decodeIntroAnimationFrames(DraggableWidgetContainer.field_L.getFileByName((byte) 127, "introanim.acp", ""), -66);
              DraggableWidgetContainer.field_L = null;
            }
            if (DualLinkDeque.field_a == null) {
              if (MenuLayoutTables.field_d == null) {
                MenuLayoutTables.field_d = IntHashTable.buildRotatedTileSprites(0, AlphaWidgetContainer.field_H);
                TintedButtonPainter.field_B.setAsRasterTarget(1);
                SectorCacheStore.resetFrameTiming(5);
                return false;
              }
              if (null == LocalizedStartupState.field_b) {
                LocalizedStartupState.field_b = IntHashTable.buildRotatedTileSprites(0, SocketConnector.field_c);
                TintedButtonPainter.field_B.setAsRasterTarget(1);
                SectorCacheStore.resetFrameTiming(param0 ^ -81);
                return false;
              }
              var3_int = 0;
              do {
                if (var3_int >= 15) {
                  BitPacketBuffer.field_r = 0;
                  SpriteGeometry.field_v = 90;
                  PendingControlRequest.field_j = -1;
                  ImageProducerRasterBuffer.field_j = -2;
                  break;
                }
                BrowserNavigationSupport.field_d[var3_int] = new GameMenuController(this, var3_int);
                var3_int++;
              } while (var17 == 0);
              return true;
            }
            boolean decompiledFrameCompleted0 = true;
            ModalDialog.setStartupProgressText(16, DisplayMode.field_j, 99.0f);
            this.renderClientFrame(param0 ^ -18330);
            if (GradientPanelPainter.field_w == null) {
              var3 = SpriteGeometry.loadDictionaryIndexAndWordTables(DualLinkDeque.field_a, true);
              var4 = 0;
              var5_int = 0;
              boolean decompiledNaturalLoopExit3 = false;
              while (!(decompiledNaturalLoopExit3 = (var3.length <= var5_int))) {
                stackIn_241_0 = var3;
                if (var17 == 0) {
                  if (stackIn_241_0[var5_int] != null) {
                    var4++;
                  }
                  var5_int++;
                  continue;
                }
                break;
              }
              if (decompiledNaturalLoopExit3) {
                incrementValue$0 = var4;
                var4--;
                stackIn_241_0 = new PackedWordDictionary[incrementValue$0];
              }
              var5 = stackIn_241_0;
              var6 = var3.length - 1;
              boolean decompiledNaturalLoopExit2 = false;
              while (!(decompiledNaturalLoopExit2 = (var6 < 0))) {
                stackIn_251_0 = var3;
                if (var17 == 0) {
                  if (stackIn_251_0[var6] != null) {
                    incrementValue$1 = var4;
                    var4--;
                    var5[incrementValue$1] = var3[var6];
                  }
                  var6--;
                  continue;
                }
                break;
              }
              if (decompiledNaturalLoopExit2) {
                stackIn_251_0 = var5;
              }
              GradientPanelPainter.field_w = new WordBoardDictionary[stackIn_251_0.length];
              var6Lifetime1 = 0;
              while (!(GradientPanelPainter.field_w.length <= var6Lifetime1)) {
                GradientPanelPainter.field_w[var6Lifetime1] = new WordBoardDictionary(SectorCacheStore.field_d, DualLinkDeque.field_e, var5[var6Lifetime1]);
                stackOut_253_0 = CachedArchiveSource.field_s.equals(GradientPanelPainter.field_w[var6Lifetime1].field_k);
                stackIn_261_0 = stackOut_253_0;
                stackIn_254_0 = stackOut_253_0;
                if (var17 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                if (stackIn_254_0) {
                  StartupLogoRenderer.field_b = var6Lifetime1;
                }
                var6Lifetime1++;
              }
            }
            if (decompiledFrameCompleted0) {
              SectorCacheStore.field_d = null;
              DualLinkDeque.field_a = null;
              DualLinkDeque.field_e = null;
              SectorCacheStore.resetFrameTiming(5);
              stackIn_261_0 = false;
            }
            return stackIn_261_0;
          }
          ModalDialog.setStartupProgressText(param0 ^ -70, ViewportSizingController.field_q, 92.0f);
          this.renderClientFrame(18380);
          MusicPatchNode.field_n = ChatMessage.loadRgbSpriteByName("", "bookbg", SectorCacheStore.field_d, (byte) -69);
          SocialUpdateHandler.field_a = ChatMessage.loadRgbSpriteByName("", "leftpage", SectorCacheStore.field_d, (byte) -83);
          PasswordValidator.field_m = ChatMessage.loadRgbSpriteByName("", "rightpage", SectorCacheStore.field_d, (byte) -64);
          var3_array = ArchiveLoadingProgress.loadRgbSpriteFramesByName("", "frame", SectorCacheStore.field_d, 22306);
          var4 = 150;
          var5_int = 100;
          var6_ref_db = new RgbSprite(var4, var5_int);
          var6_ref_db.bindAsRenderTarget();
          PasswordValidator.field_m.drawOpaque(-104, -198);
          var3_array[4] = new RgbSprite(var4 << 1, var5_int << 1);
          var3_array[4].bindAsRenderTarget();
          var6_ref_db.drawOpaque(0, 0);
          var6_ref_db.drawFlippedHorizontal(var4, 0);
          var6_ref_db.flipVertically();
          var6_ref_db.drawOpaque(0, var5_int);
          var6_ref_db.drawFlippedHorizontal(var4, var5_int);
          GameMusicSelector.field_c = new RgbSprite[9];
          GameAppletShell.field_o = new RgbSprite[9];
          var7_int = 0;
          scanLoop1: while (true) {
            boolean decompiledFrameRemainder0 = true;
            if (var7_int < 9) {
              stackIn_127_0 = -5;
              stackIn_127_1 = ~var7_int;
              if (var17 != 0) {
                if (stackIn_127_0 < stackIn_127_1) {
                  break scanLoop1;
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                if (stackIn_127_0 == stackIn_127_1) {
                  GameAppletShell.field_o[var7_int] = var3_array[var7_int];
                  GameMusicSelector.field_c[var7_int] = null;
                } else {
                  GameAppletShell.field_o[var7_int] = new RgbSprite(var3_array[var7_int].field_p, var3_array[var7_int].field_u);
                  GameAppletShell.field_o[var7_int].bindAsRenderTarget();
                  var3_array[var7_int].drawGrayModulated(0, 0, 11345438);
                  GameMusicSelector.field_c[var7_int] = new RgbSprite(var3_array[var7_int].field_p, var3_array[var7_int].field_u);
                  GameMusicSelector.field_c[var7_int].bindAsRenderTarget();
                  var3_array[var7_int].drawGrayModulated(0, 0, 13343019);
                }
                var7_int++;
                continue;
              }
            }
            if (decompiledFrameRemainder0) {
              var3_array = ArchiveLoadingProgress.loadRgbSpriteFramesByName("", "frame2", SectorCacheStore.field_d, param0 + 22392);
              AppletRuntimeResources.field_b = new RgbSprite[9];
              var7_int = 0;
              while (true) {
                stackIn_127_0Lifetime1 = -10;
                stackIn_127_1Lifetime1 = ~var7_int;
                if (stackIn_127_0Lifetime1 >= stackIn_127_1Lifetime1) {
                  break;
                }
                if (var17 != 0) {
                  break scanLoop1;
                }
                if (var7_int == 4) {
                  AppletRuntimeResources.field_b[var7_int] = null;
                } else {
                  AppletRuntimeResources.field_b[var7_int] = new RgbSprite(var3_array[var7_int].field_p, var3_array[var7_int].field_u);
                  AppletRuntimeResources.field_b[var7_int].bindAsRenderTarget();
                  var3_array[var7_int].drawGrayModulated(0, 0, 13343019);
                }
                var7_int++;
              }
            }
            LoginCredentialsFactory.field_d = ArchiveLoadingProgress.loadRgbSpriteFramesByName("", "achievements_lrg", SectorCacheStore.field_d, 22306);
            break;
          }
          var7 = ChatMessage.loadRgbSpriteByName("", "glass_case", SectorCacheStore.field_d, (byte) -54);
          var7.normalizeCanvas();
          var8_ref_int__ = var7.field_y;
          LoginCredentialsFactory.field_d[10].normalizeCanvas();
          var9 = LoginCredentialsFactory.field_d[10].field_y;
          var10_int = 0;
          boolean decompiledNaturalLoopExit1 = false;
          while (!(decompiledNaturalLoopExit1 = (var10_int >= 16384))) {
            var11_int = var8_ref_int__[var10_int];
            stackIn_150_0 = 0;
            if (var17 == 0) {
              if (stackIn_150_0 != var11_int) {
                var12 = var11_int >> 3 & 31 | var11_int >> 6 & 1020;
                var13 = 256 - var12;
                var14 = var9[var10_int];
                var15 = var14 & 16711935;
                var16 = 65280 & var14;
                var9[var10_int] = FrameTimer.bitwiseOr(BrowserNavigationSupport.bitwiseAnd(var13 * var15 + var12 * 16711935 >> 8, 16711935), BrowserNavigationSupport.bitwiseAnd(65280, var13 * var16 + var12 * 65280 >> 8));
              }
              var10_int++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit1) {
            LoginCredentialsFactory.field_d[10].trimTransparentBorders();
            stackIn_150_0 = 0;
          }
          var7_int = stackIn_150_0;
          do {
            if (!(LoginCredentialsFactory.field_d.length > var7_int)) {
              MouseWheelInput.padSpriteToFourPixelAlignment((byte) -102, ArchiveIndex.field_u);
              WordBoard.field_e = new RgbSprite[LoginCredentialsFactory.field_d.length];
              StripedProgressWidget.field_A = new RgbSprite[LoginCredentialsFactory.field_d.length];
              break;
            }
            MouseWheelInput.padSpriteToFourPixelAlignment((byte) -102, LoginCredentialsFactory.field_d[var7_int]);
            var7_int++;
          } while (var17 == 0);
          var7_int = 0;
          while (true) {
            stackIn_159_0 = var7_int;
            stackIn_159_1 = WordBoard.field_e.length;
            if (stackIn_159_0 < stackIn_159_1) {
              WordBoard.field_e[var7_int] = this.buildPaddedSpriteOutline(-128, LoginCredentialsFactory.field_d[var7_int]);
              StripedProgressWidget.field_A[var7_int] = WordBoard.field_e[var7_int].copy();
              var8_ref_int__ = StripedProgressWidget.field_A[var7_int].field_y;
              stackIn_170_0 = var8_ref_int__;
              if (var17 == 0) {
                var9_int = stackIn_170_0.length - 1;
                while (0 <= var9_int) {
                  stackIn_159_0 = var8_ref_int__[var9_int];
                  stackIn_159_1 = 16777215;
                  if (stackIn_159_0 == stackIn_159_1) {
                    var8_ref_int__[var9_int] = 9639960;
                  }
                  var9_int--;
                }
                var7_int++;
                continue;
              }
            } else {
              DebouncedFieldValidator.field_b = this.buildPaddedSpriteOutline(param0 ^ -62, ArchiveIndex.field_u);
              CoverageFontBuilder.field_c = DebouncedFieldValidator.field_b.copy();
              stackIn_170_0 = CoverageFontBuilder.field_c.field_y;
            }
            var7_array = stackIn_170_0;
            var8 = -1 + var7_array.length;
            boolean decompiledNaturalLoopExit0 = false;
            while (!(decompiledNaturalLoopExit0 = (var8 < 0))) {
              stackIn_180_0 = var7_array[var8];
              if (var17 == 0) {
                if (stackIn_180_0 == 16777215) {
                  var7_array[var8] = 9639960;
                }
                var8--;
                continue;
              }
              break;
            }
            if (decompiledNaturalLoopExit0) {
              GamePacketLengthTable.field_e = new RgbSprite[LoginCredentialsFactory.field_d.length];
              stackIn_180_0 = 0;
            }
            var7_int = stackIn_180_0;
            do {
              if (!(var7_int < GamePacketLengthTable.field_e.length)) {
                TintedButtonPainter.field_B.setAsRasterTarget(1);
                AlphaWidgetContainer.field_H = ChatMessage.loadRgbSpriteByName("", "letterBkgnd", SectorCacheStore.field_d, (byte) -47);
                SocketConnector.field_c = ChatMessage.loadRgbSpriteByName("", "letterBkgndGrey", SectorCacheStore.field_d, (byte) -56);
                AccountDialogState.field_f = ArchiveLoadingProgress.loadRgbSpriteFramesByName("", "highlight", SectorCacheStore.field_d, 22306);
                BitPacketBuffer.field_l = ArchiveLoadingProgress.loadRgbSpriteFramesByName("", "multipliers", SectorCacheStore.field_d, 22306);
                OrbCoinArtwork.field_d = ChatMessage.loadRgbSpriteByName("", "ingameleft", SectorCacheStore.field_d, (byte) -108);
                InteractiveWidget.field_A = ArchiveLoadingProgress.loadRgbSpriteFramesByName("", "ingameright", SectorCacheStore.field_d, 22306);
                EncryptedBufferWriter.field_c = ArchiveLoadingProgress.loadRgbSpriteFramesByName("", "deleasy", SectorCacheStore.field_d, 22306);
                TileDropComponent.field_n[0] = ChatMessage.loadRgbSpriteByName("", "mmleft", SectorCacheStore.field_d, (byte) -53);
                TileDropComponent.field_n[2] = ChatMessage.loadRgbSpriteByName("", "pauseleft", SectorCacheStore.field_d, (byte) -97);
                TileDropComponent.field_n[14] = TileDropComponent.field_n[2];
                TileDropComponent.field_n[1] = ChatMessage.loadRgbSpriteByName("", "hsleft", SectorCacheStore.field_d, (byte) -117);
                dupTemp$2 = ChatMessage.loadRgbSpriteByName("", "instleft", SectorCacheStore.field_d, (byte) -104);
                TileDropComponent.field_n[3] = dupTemp$2;
                TileDropComponent.field_n[12] = dupTemp$2;
                TileDropComponent.field_n[5] = ChatMessage.loadRgbSpriteByName("", "achleft", SectorCacheStore.field_d, (byte) -91);
                TileDropComponent.field_n[7] = ChatMessage.loadRgbSpriteByName("", "achgameleft", SectorCacheStore.field_d, (byte) -93);
                TileDropComponent.field_n[6] = TileDropComponent.field_n[0];
                dupTemp$3 = ChatMessage.loadRgbSpriteByName("", "instright", SectorCacheStore.field_d, (byte) -40);
                IntrusiveNodeHashTable.field_a[3] = dupTemp$3;
                IntrusiveNodeHashTable.field_a[12] = dupTemp$3;
                break;
              }
              GamePacketLengthTable.field_e[var7_int] = new RgbSprite(32, 32);
              GamePacketLengthTable.field_e[var7_int].bindAsRenderTarget();
              LoginCredentialsFactory.field_d[var7_int].drawDownscaledAreaAveraged(0, 0, 32, 32);
              GamePacketLengthTable.field_e[var7_int].trimTransparentBorders();
              var7_int++;
            } while (var17 == 0);
            var7_array2 = ArchiveLoadingProgress.loadRgbSpriteFramesByName("", "mmoutlined", SectorCacheStore.field_d, 22306);
            ConnectedGameState.field_a = new RgbSprite[var7_array2.length];
            ReflectionCheckReplyWriter.field_b = new RgbSprite[var7_array2.length];
            var8Lifetime1 = 0;
            while (true) {
              stackIn_189_0 = ~var8Lifetime1;
              stackIn_189_1 = ~var7_array2.length;
              if (stackIn_189_0 > stackIn_189_1) {
                ConnectedGameState.field_a[var8Lifetime1] = var7_array2[var8Lifetime1].copy();
                ReflectionCheckReplyWriter.field_b[var8Lifetime1] = var7_array2[var8Lifetime1].copy();
                var9 = var7_array2[var8Lifetime1].field_y;
                var10 = ConnectedGameState.field_a[var8Lifetime1].field_y;
                var11 = ReflectionCheckReplyWriter.field_b[var8Lifetime1].field_y;
                stackIn_203_0 = -1 + var9.length;
                if (var17 == 0) {
                  var12 = stackIn_203_0;
                  while (var12 >= 0) {
                    stackIn_189_0 = ~var9[var12];
                    stackIn_189_1 = -16777216;
                    if (stackIn_189_0 == stackIn_189_1) {
                      var10[var12] = 0;
                    } else {
                      var11[var12] = 0;
                    }
                    var12--;
                  }
                  ConnectedGameState.field_a[var8Lifetime1].trimTransparentBorders();
                  var8Lifetime1++;
                  continue;
                }
              } else {
                var7_array2 = ArchiveLoadingProgress.loadRgbSpriteFramesByName("", "hsmodeconcise", SectorCacheStore.field_d, 22306);
                GameOverlayRenderer.field_b = new RgbSprite[var7_array2.length];
                NetworkArchiveRequest.field_z = new RgbSprite[var7_array2.length];
                stackIn_203_0 = 0;
              }
              var8Lifetime1 = stackIn_203_0;
              while (true) {
                stackIn_205_0 = ~var7_array2.length;
                stackIn_205_1 = ~var8Lifetime1;
                if (stackIn_205_0 < stackIn_205_1) {
                  GameOverlayRenderer.field_b[var8Lifetime1] = var7_array2[var8Lifetime1].copy();
                  NetworkArchiveRequest.field_z[var8Lifetime1] = var7_array2[var8Lifetime1].copy();
                  var9 = var7_array2[var8Lifetime1].field_y;
                  var10Lifetime1 = GameOverlayRenderer.field_b[var8Lifetime1].field_y;
                  var11Lifetime1 = NetworkArchiveRequest.field_z[var8Lifetime1].field_y;
                  stackIn_219_0 = var9.length - 1;
                  if (var17 == 0) {
                    var12 = stackIn_219_0;
                    while (var12 >= 0) {
                      stackIn_205_0 = ~var9[var12];
                      stackIn_205_1 = -16777216;
                      if (stackIn_205_0 == stackIn_205_1) {
                        var10Lifetime1[var12] = 0;
                      } else {
                        var11Lifetime1[var12] = 0;
                      }
                      var12--;
                    }
                    GameOverlayRenderer.field_b[var8Lifetime1].trimTransparentBorders();
                    var8Lifetime1++;
                    continue;
                  }
                } else {
                  LabeledWidgetContainer.field_N = ChatMessage.loadRgbSpriteByName("", "slider", SectorCacheStore.field_d, (byte) -121);
                  AlphaWidgetContainer.field_G = ChatMessage.loadRgbSpriteByName("", "cursors", SectorCacheStore.field_d, (byte) -43);
                  SectorCacheStore.resetFrameTiming(5);
                  stackIn_219_0 = 0;
                }
                return stackIn_219_0 != 0;
              }
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref2 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var3_ref2), "Lexicominos.BB(" + param0 + ',' + param1 + ')');
        }
    }

    final static void setOverlayCenter(int param0, int param1, int param2) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param1 <= 57) {
            Lexicominos.clearAppletSupportReferences(111);
          }
          CrossfadingMidiPcmStream.field_D = param0;
          TileDropComponent.field_p = param2;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var3), "Lexicominos.AB(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final void renderBoardAndMenuLayers(int param0, RgbSprite param1, RgbSprite param2, int param3) {
        RuntimeException runtimeException = null;
        int[] var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = field_L ? 1 : 0;
        try {
          var5 = SoftwareRasterizer.field_b;
          var6 = SoftwareRasterizer.field_f;
          var7 = SoftwareRasterizer.field_a;
          param2.bindAsRenderTarget();
          SocialUpdateHandler.field_a.drawOpaque(0, 0);
          if (param3 >= 0) {
            BrowserNavigationSupport.field_d[param3].drawMenuBackdropAndBoard(48);
          }
          if (param3 < 0 ||
            var8 != 0) {
            IntHashTable.field_c.drawWordBoard(param0 ^ 22018);
          }
          param1.bindAsRenderTarget();
          if (param0 != 22110) {
            field_G = -106;
          }
          PasswordValidator.field_m.drawOpaque(0, 0);
          if (0 > param3) {
            IntHashTable.field_c.drawBoardStatusPanel((byte) 62);
          }
          if (0 <= param3 ||
            var8 != 0) {
            BrowserNavigationSupport.field_d[param3].drawMenuContent(param0 - 22109);
          }
          SoftwareRasterizer.setRasterBuffer(var5, var6, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_21_0 = runtimeException;
          stackIn_21_1 = new StringBuilder().append("Lexicominos.KA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param2 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param3).append(')').toString());
        }
    }

    private final void composeProjectedLayers(int param0, int[] param1, int param2, int param3, int[] param4, int param5, int[] param6, byte param7, int[] param8) {
        int stackIn_102_0 = 0;
        RuntimeException stackIn_109_0 = null;
        StringBuilder stackIn_109_1 = null;
        String stackIn_110_2 = null;
        StringBuilder stackIn_113_1 = null;
        String stackIn_114_2 = null;
        StringBuilder stackIn_117_1 = null;
        String stackIn_118_2 = null;
        StringBuilder stackIn_121_1 = null;
        String stackIn_122_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var10_int = 0;
        RuntimeException var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var10_intLifetime1;
        int var10_intLifetime2;
        int var11Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        int var14Lifetime1;
        int var15Lifetime1;
        int var16Lifetime1;
        int var11Lifetime1Lifetime1;
        int var11Lifetime1Lifetime2;
        int var12Lifetime1Lifetime1;
        int var12Lifetime1Lifetime2;
        int var13Lifetime1Lifetime1;
        int var13Lifetime1Lifetime2;
        int var14Lifetime1Lifetime1;
        int var14Lifetime1Lifetime2;
        var17 = field_L ? 1 : 0;
        try {
          if (this.field_J == 2 &&
            TextFieldValidator.field_i < 20) {
            this.field_J = 1;
          }
          if (this.field_J == 1) {
            if (TextFieldValidator.field_i < 12) {
              this.field_J = 0;
            }
            if (TextFieldValidator.field_i > 28) {
              this.field_J = 2;
            }
          }
          if (0 == this.field_J &&
            16 < TextFieldValidator.field_i) {
            this.field_J = 1;
          }
          if (0 == this.field_J) {
            param5 = 307199;
            while (0 <= param5) {
              var10_int = param6[param5];
              if (var10_int != -1) {
                param3 = 311 * ((2044 & var10_int) >> 2) + (var10_int >> 13 & 511);
                if (var10_int < 0) {
                  param4[param5] = param1[param3];
                  if (var17 != 0) {
                    param4[param5] = param8[param3];
                  }
                } else {
                  param4[param5] = param8[param3];
                }
              }
              param5--;
              if (var17 == 0) {
                continue;
              }
              break;
            }
            return;
          }
          if (this.field_J == 1) {
            param5 = 307199;
            while (0 <= param5) {
              var10_intLifetime1 = param6[param5];
              if (var10_intLifetime1 != -1) {
                param2 = var10_intLifetime1 >> 11 & 3;
                param3 = 311 * ((var10_intLifetime1 & 2044) >> 2) + ((var10_intLifetime1 & 4193849) >> 13);
                if (0 <= var10_intLifetime1) {
                  if (param2 != 0) {
                    var11 = param8[param3];
                    var12 = param8[1 + param3];
                    var13 = param2 * (16711935 & var12) + (4 - param2) * (var11 & 16711935) >> 2;
                    var14 = (var11 & 65280) * (4 - param2) + param2 * (var12 & 65280) >> 2;
                    param4[param5] = FrameTimer.bitwiseOr(BrowserNavigationSupport.bitwiseAnd(var14, 65280), BrowserNavigationSupport.bitwiseAnd(16711935, var13));
                  }
                  if (param2 == 0 ||
                    var17 != 0) {
                    param4[param5] = param8[param3];
                    if (var17 != 0) {
                      if (param2 != 0) {
                        var11 = param1[param3];
                        var12 = param1[1 + param3];
                        var13 = (4 - param2) * (var11 & 16711935) + (var12 & 16711935) * param2 >> 2;
                        var14 = (65280 & var12) * param2 + (4 - param2) * (var11 & 65280) >> 2;
                        param4[param5] = FrameTimer.bitwiseOr(BrowserNavigationSupport.bitwiseAnd(16711935, var13), BrowserNavigationSupport.bitwiseAnd(65280, var14));
                        param4[param5] = param1[param3];
                      } else {
                        param4[param5] = param1[param3];
                      }
                    }
                  }} else {
                  if (param2 != 0) {
                    var11 = param1[param3];
                    var12 = param1[1 + param3];
                    var13 = (4 - param2) * (var11 & 16711935) + (var12 & 16711935) * param2 >> 2;
                    var14 = (65280 & var12) * param2 + (4 - param2) * (var11 & 65280) >> 2;
                    param4[param5] = FrameTimer.bitwiseOr(BrowserNavigationSupport.bitwiseAnd(16711935, var13), BrowserNavigationSupport.bitwiseAnd(65280, var14));
                    if (var17 != 0) {
                      param4[param5] = param1[param3];
                    }
                  } else {
                    param4[param5] = param1[param3];
                  }
                }
              }
              param5--;
              if (var17 == 0) {
                continue;
              }
              break;
            }
            return;
          }
          param5 = 307199;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (param5 < 0))) {
            var10_intLifetime2 = param6[param5];
            stackIn_102_0 = ~var10_intLifetime2;
            if (var17 == 0) {
              boolean decompiledFrameRemainder0 = true;
              if (stackIn_102_0 != 0) {
                param0 = 3 & var10_intLifetime2;
                param2 = var10_intLifetime2 >> 11 & 3;
                param3 = ((var10_intLifetime2 & 4186687) >> 13) + ((2044 & var10_intLifetime2) >> 2) * 311;
                if (var10_intLifetime2 < 0) {
                  if (param2 != 0 &&
                    param0 != 0) {
                    var11Lifetime1 = param1[param3];
                    var12Lifetime1 = param1[param3 + 1];
                    var13Lifetime1 = param1[param3 + 311];
                    var14Lifetime1 = param1[312 + param3];
                    var15 = param0 * ((16711935 & var14Lifetime1) * param2 + (-param2 + 4) * (var13Lifetime1 & 16711935)) + ((16711935 & var11Lifetime1) * (4 - param2) + param2 * (var12Lifetime1 & 16711935)) * (4 - param0) >> 4;
                    var16 = (4 - param0) * ((var11Lifetime1 & 65280) * (-param2 + 4) + param2 * (var12Lifetime1 & 65280)) + param0 * (param2 * (var14Lifetime1 & 65280) + (4 - param2) * (var13Lifetime1 & 65280)) >> 4;
                    param4[param5] = FrameTimer.bitwiseOr(BrowserNavigationSupport.bitwiseAnd(65280, var16), BrowserNavigationSupport.bitwiseAnd(16711935, var15));
                  } else {
                    if (param2 == 0) {
                      if (param0 == 0) {
                        param4[param5] = param1[param3];
                      } else {
                        var11Lifetime1 = param1[param3];
                        var12Lifetime1 = param1[param3 + 311];
                        var13Lifetime1 = (16711935 & var11Lifetime1) * (-param0 + 4) + param0 * (var12Lifetime1 & 16711935) >> 2;
                        var14Lifetime1 = param0 * (var12Lifetime1 & 65280) + (65280 & var11Lifetime1) * (-param0 + 4) >> 2;
                        param4[param5] = FrameTimer.bitwiseOr(BrowserNavigationSupport.bitwiseAnd(var14Lifetime1, 65280), BrowserNavigationSupport.bitwiseAnd(var13Lifetime1, 16711935));
                      }
                    } else {
                      var11Lifetime1 = param1[param3];
                      var12Lifetime1 = param1[param3 + 1];
                      var13Lifetime1 = (16711935 & var12Lifetime1) * param2 + (4 - param2) * (16711935 & var11Lifetime1) >> 2;
                      var14Lifetime1 = (65280 & var12Lifetime1) * param2 + (65280 & var11Lifetime1) * (4 - param2) >> 2;
                      param4[param5] = FrameTimer.bitwiseOr(BrowserNavigationSupport.bitwiseAnd(var13Lifetime1, 16711935), BrowserNavigationSupport.bitwiseAnd(var14Lifetime1, 65280));
                    }
                  }
                  decompiledFrameRemainder0 = false;
                }
                else {
                  if (param2 == 0 ||
                    param0 == 0) {
                    if (param2 == 0) {
                      if (param0 != 0) {
                        var11Lifetime1Lifetime1 = param8[param3];
                        var12Lifetime1Lifetime1 = param8[311 + param3];
                        var13Lifetime1Lifetime1 = (16711935 & var11Lifetime1Lifetime1) * (4 - param0) + (var12Lifetime1Lifetime1 & 16711935) * param0 >> 2;
                        var14Lifetime1Lifetime1 = (65280 & var11Lifetime1Lifetime1) * (-param0 + 4) + param0 * (65280 & var12Lifetime1Lifetime1) >> 2;
                        param4[param5] = FrameTimer.bitwiseOr(BrowserNavigationSupport.bitwiseAnd(65280, var14Lifetime1Lifetime1), BrowserNavigationSupport.bitwiseAnd(16711935, var13Lifetime1Lifetime1));
                      } else {
                        param4[param5] = param8[param3];
                      }
                    } else {
                      var11Lifetime1Lifetime1 = param8[param3];
                      var12Lifetime1Lifetime1 = param8[1 + param3];
                      var13Lifetime1Lifetime1 = param2 * (var12Lifetime1Lifetime1 & 16711935) + (16711935 & var11Lifetime1Lifetime1) * (-param2 + 4) >> 2;
                      var14Lifetime1Lifetime1 = (-param2 + 4) * (var11Lifetime1Lifetime1 & 65280) + param2 * (var12Lifetime1Lifetime1 & 65280) >> 2;
                      param4[param5] = FrameTimer.bitwiseOr(BrowserNavigationSupport.bitwiseAnd(var14Lifetime1Lifetime1, 65280), BrowserNavigationSupport.bitwiseAnd(16711935, var13Lifetime1Lifetime1));
                    }
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    var11Lifetime1Lifetime2 = param8[param3];
                    var12Lifetime1Lifetime2 = param8[param3 + 1];
                    var13Lifetime1Lifetime2 = param8[311 + param3];
                    var14Lifetime1Lifetime2 = param8[311 + param3 + 1];
                    var15Lifetime1 = (4 - param0) * (param2 * (16711935 & var12Lifetime1Lifetime2) + (4 - param2) * (var11Lifetime1Lifetime2 & 16711935)) + param0 * ((16711935 & var13Lifetime1Lifetime2) * (4 - param2) + (16711935 & var14Lifetime1Lifetime2) * param2) >> 4;
                    var16Lifetime1 = ((var13Lifetime1Lifetime2 & 65280) * (4 - param2) + (65280 & var14Lifetime1Lifetime2) * param2) * param0 + ((4 - param2) * (65280 & var11Lifetime1Lifetime2) + param2 * (var12Lifetime1Lifetime2 & 65280)) * (-param0 + 4) >> 4;
                    param4[param5] = FrameTimer.bitwiseOr(BrowserNavigationSupport.bitwiseAnd(var16Lifetime1, 65280), BrowserNavigationSupport.bitwiseAnd(var15Lifetime1, 16711935));
                  }
                }
              }
              param5--;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_102_0 = param7;
          }
          if (stackIn_102_0 <= 109) {
            field_E = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_109_0 = var10;
          stackIn_109_1 = new StringBuilder().append("Lexicominos.WA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_110_2 = "null";
          } else {
            stackIn_110_2 = "{...}";
          }
          stackIn_113_1 = ((StringBuilder) (Object) stackIn_109_1).append(stackIn_110_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_114_2 = "null";
          } else {
            stackIn_114_2 = "{...}";
          }
          stackIn_117_1 = ((StringBuilder) (Object) stackIn_113_1).append(stackIn_114_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_118_2 = "null";
          } else {
            stackIn_118_2 = "{...}";
          }
          stackIn_121_1 = ((StringBuilder) (Object) stackIn_117_1).append(stackIn_118_2).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_122_2 = "null";
          } else {
            stackIn_122_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_109_0), ((StringBuilder) (Object) stackIn_121_1).append(stackIn_122_2).append(')').toString());
        }
    }

    final void clearClientResources(byte param0) {
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = field_L ? 1 : 0;
        try {
          Lexicominos.clearAppletSupportReferences(2);
          LitMeshRenderer.clearStaticReferences(param0 ^ -43);
          DisplayModeController.resetStaticState((byte) 111);
          PackedWordDictionary.clearDictionarySupportReferences((byte) -100);
          NamedFontLoader.clearStaticReferences((byte) 76);
          CrossfadingMidiPcmStream.clearMusicSupportReferences((byte) 120);
          KeyboardInputHandler.clearKeyboardSupportReference(-1);
          TileDropGraphBuilder.clearStaticReferences(param0 ^ -80);
          AccountDialogInput.clearStaticReferences((byte) -81);
          NetworkGameClient.clearStaticReferences((byte) 89);
          ClientRuntimeException.clearStaticReferences(param0 ^ 73);
          GameAppletShell.clearAppletRasterReferences(439);
          AsyncUrlDownload.resetStaticState(param0 + 37);
          MouseInputHandler.clearFullscreenServiceReference((byte) 123);
          MouseWheelInput.clearStaticReferences(param0 + 35);
          SoftwareRasterizer.clearStaticReferences();
          ResourceArchive.clearStaticReferences(1);
          BitmapFont.clearStaticReferences();
          DisplayNameValidator.clearNameValidatorSupportArray((byte) 11);
          ChatPacketDecoder.clearStaticReferences(false);
          ClientTimingSupport.clearStaticReferences(0);
          MenuLayoutTables.clearStaticReferences(225);
          ClientCanvasRenderer.clearCanvasSupportReferences(param0 - 79);
          StartupLogoSprite.clearStaticReferences(12307);
          AppletRuntimeResources.clearStaticReferences(false);
          EmailLocalPartValidator.clearStaticReferences((byte) -95);
          CachedArchiveFactory.clearStaticReferences(0);
          ChatMessage.resetStaticState(true);
          FullscreenExitController.clearStaticReferences(param0 ^ 25);
          GameOverlayRenderer.clearStaticReferences(5);
          IntroAnimationDecoder.clearStaticReferences(-71);
          FrameTimer.clearScoreFontReference(255);
          AwtRasterBuffer.clearRasterSupportReferences(1);
          ArchiveLoadingProgress.clearStaticReferences(0);
          FullscreenFocusCanvas.clearFullscreenCanvasSupportReferences(20);
          ViewportSizingController.clearStaticReferences(-78);
          ArchiveContainerDecoder.clearContainerSupportText(false);
          AudioOutput.clearStaticReferences();
          SoundCache.clearStaticReferences((byte) -36);
          WordBoardDictionary.clearWordBoardSupportReferences((byte) -26);
          WordBoard.clearStaticReferences(-265);
          GameMenuController.clearMenuSupportReferences(0);
          ArchiveNetworkClient.clearStaticReferences(5);
          ArchiveSourceManager.resetStaticState(-8413);
          BufferedRandomAccessFile.clearStaticReferences((byte) -116);
          BufferedSocket.clearStaticReferences((byte) -59);
          SpriteGeometry.resetStaticState(-43);
          DualLinkNode.clearDeclaredStaticReferences(param0 - 163);
          IntrusiveNode.clearDeclaredStaticReferences(true);
          BrowserNavigationSupport.resetStaticState(0);
          PcmOutputWorker.resetStaticState((byte) -61);
          MidiPcmStream.clearMidiSupportReferences(true);
          IntrusiveNodeHashTable.clearStaticReferences(true);
          MusicPatchNode.clearStaticReferences(param0 + 29073);
          MidiTrackReader.clearStaticReferences();
          MusicPatchPcmStream.clearStaticReferences((byte) 37);
          GamePacketLengthTable.clearStaticReferences(param0 - 55);
          NineSliceFrame.clearStaticReferences(param0 - 167);
          AccountCreationState.resetStaticState((byte) 98);
          OrbCoinArtwork.clearStaticReferences(122);
          ArchiveIndex.resetStaticState(param0 - 78);
          GzipDecompressor.clearStaticReferences(11);
          ArchiveProvider.clearDeclaredStaticReferences(param0 - 16006);
          AchievementSubmissionQueue.clearStaticReferences(-15699);
          CoverageFontBuilder.clearStaticReferences(false);
          AccountDialogState.clearStaticReferences(100);
          ModalDialogHost.clearStaticReferences(-102);
          AccountCreationResultPanel.clearArchiveServiceReference((byte) -50);
          ProgressDialog.clearStaticReferences(78);
          StandardContentDialog.clearStaticReferences(true);
          ProgressMessageDialog.clearStaticReferences(param0 + 11252);
          AccountRegistrationPanel.clearStaticReferences((byte) 71);
          GuestPlayConfirmationForm.clearStaticReferences((byte) 119);
          LoginPanel.clearStaticReferences(false);
          DisplayNameSelectionPanel.clearStaticReferences(param0 ^ -45);
          VorbisSample.clearStaticReferences();
          VorbisFloor.clearStaticReferences();
          SynthInstrument.clearStaticReferences();
          FullscreenFrameSupport.clearStaticReferences(param0 - 204);
          PayloadRequestWriter.clearStaticReferences(-127);
          IntegerDequeNode.clearStaticReferences(84);
          FloatingScoreLabel.clearStaticReferences((byte) -62);
          BitPacketBuffer.clearStaticReferences((byte) 120);
          ReflectionCheckReplyWriter.clearStaticReferences(param0 ^ -77);
          if (param0 != 79) {
            this.field_K = false;
          }
          LogoRotationTransform.clearStaticReferences((byte) -108);
          GameMusicSelector.clearStaticReferences(60);
          ConnectedGameState.clearStaticReferences(true);
          MeshDepthBuckets.resetStaticState((byte) 105);
          LoginCredentialKind.clearStaticReferences(true);
          LoginCredentials.clearCredentialSupportReference(false);
          IndexedSpriteState.clearStaticReferences((byte) 70);
          ByteArrayPoolSupport.clearMouseSupportText(87);
          IsaacRandom.clearStaticReferences((byte) -81);
          SocketArchiveNetworkClient.clearMenuSupportArrays((byte) -15);
          DualLinkDeque.clearStaticReferences((byte) -127);
          NetworkArchiveRequest.clearStaticReferences((byte) -63);
          SectorCacheStore.resetStaticState(param0 ^ 72);
          DiskArchiveRequest.clearClientSupportText((byte) -12);
          CachedArchiveSource.clearStaticReferences(64);
          PendingGameQueryQueue.clearGameQueryQueue((byte) 119);
          ArchiveRequest.clearStaticReferences(false);
          LocalizedGameTextLoader.clearLocalizedTextSupportReferences(-5602);
          LoginCredentialsFactory.clearStaticReferences(param0 ^ 79);
          DefaultTextWidgetRenderer.clearWidgetPainterSupportReferences((byte) -108);
          MeshRasterState.clearStaticReferences();
          LocalizedStartupState.clearStaticReferences(338);
          LogoMaterial.clearStaticReferences((byte) -5);
          TriangleMesh.clearMeshSupportReferences(15569);
          TileLetterRenderer.clearStaticReferences((byte) 99);
          StartupLogoRenderer.clearLogoSupportReferences(0);
          SocialUpdateHandler.clearSocialSupportReferences(param0 - 77);
          EncryptedBufferWriter.resetStaticState((byte) -50);
          RankingRequestQueue.clearStaticReferences(-45);
          WidgetStyleProperties.clearStaticReferences(-1);
          DualLinkHashTable.clearHashTableSupportReferences(-1);
          DelegatingCanvas.clearStaticReferences(-63);
          IntHashTable.clearStaticReferences(true);
          ByteStorage.clearStaticReferences((byte) -125);
          Bzip2Decoder.clearStaticReferences();
          Bzip2State.clearStaticReferences((byte) 28);
          ReflectionCheckRequest.clearStaticReferences(118);
          ClientRasterPresenter.clearStaticReferences(0);
          CheckboxLabelPainter.clearStaticReferences(2);
          DialWidgetPainter.clearStaticReferences(false);
          SliderWidgetPainter.clearStaticReferences((byte) 124);
          TextLayout.resetStaticState(true);
          UiWidget.releaseDeclaredStaticReferences(false);
          InteractiveWidget.clearStaticReferences(-85);
          SingleChildWidgetContainer.clearStaticReferences(false);
          ResizableModalDialog.resetStaticState((byte) 42);
          ModalDialog.clearStaticReferences((byte) 102);
          DequeWidgetContainer.clearWidgetThemeReferences(false);
          IntrusiveDequeCursor.clearDequeCursorSupportReferences(0);
          TypedCommandBuffer.clearStaticReferences(82);
          HalfBlendTriangleRasterizer.clearChatTextReference(param0 + 32034);
          QuickChatPhrase.clearStaticReferences(80);
          OverlayMenuInput.clearStaticReferences(-128);
          QuickChatPhraseLoader.clearStaticReferences((byte) 114);
          WeightedLruCache.clearCacheSupportReferences((byte) -118);
          LoginSessionState.clearStaticReferences(param0 + 829);
          HuffmanCodec.clearStaticReferences(param0 + 48);
          ClientSocketTiming.clearStaticReferences(96);
          AccountTextSupport.clearStaticReferences((byte) 65);
          SocketConnector.clearStaticReferences(21745);
          ProxyAuthenticationRequiredException.clearStaticReferences((byte) -18);
          NanoFrameTimer.clearStaticReferences(true);
          ImageProducerRasterBuffer.clearStaticReferences((byte) -126);
          AppletCanvasSupport.resetStaticState((byte) -118);
          DisplayMode.clearStaticReferences((byte) -128);
          WordTileAnimation.clearWordAnimationSupportReferences((byte) -53);
          HorizontalFrameRenderer.clearFrameSupportText(param0 - 75);
          WhirlpoolHasher.clearStaticReferences(0);
          MusicPatch.clearMusicPatchSupportReferences(false);
          MusicPatchEnvelope.clearStaticReferences(870040769);
          LabeledWidgetContainer.clearSessionSupportReferences(-127);
          ValidatedTextField.clearDeclaredStaticReferences(-60);
          EditableTextField.clearStaticReferences((byte) 93);
          ContentTransitionDialog.clearDeclaredStaticReferences((byte) -27);
          StripedProgressWidget.clearBytePoolAndTextReferences(344066273);
          NameSuggestionsPanel.clearStaticReferences((byte) -26);
          RichTextWidget.clearStaticReferences(false);
          ValidationStatusIcon.clearDeclaredStaticReferences(6977);
          ValidationStatusWidget.clearLoginLayoutReferences((byte) 81);
          CheckboxWidget.clearStaticReferences((byte) -122);
          TextFieldValidator.clearStaticReferences(0);
          OfflineStartupSupport.clearStaticReferences(0);
          RegistrationAgreementPane.clearStaticReferences(300);
          RadialSelectorWidget.clearDeclaredStaticReferences(-126);
          AudioFilter.clearStaticReferences();
          StartupProgressRenderer.clearStartupProgressPanel(-115);
          RichTextLayout.resetStaticState(param0 - 159);
          GrowableIntArray.clearStaticReferences(-116);
          DraggableWidgetContainer.clearStaticReferences(225);
          DropTargetWidgetContainer.clearStaticReferences(4);
          IterableNodeHashTable.clearStaticReferences((byte) -70);
          SecondaryNodeDeque.clearStaticReferences((byte) 70);
          WeightedCacheEntry.clearStaticReferences(-119);
          StrongCacheEntry.releaseDeclaredStaticReferences(-8601);
          ProxySocketConnector.clearDeclaredStaticReferences(-123);
          ClientConnectionSetup.resetStaticState(16478);
          NodeHashTableIterator.clearIteratorSupportString(param0 ^ -30299);
          SecondaryNodeDequeIterator.clearStaticReferences(true);
          HighScoreTable.clearStaticReferences((byte) 5);
          PendingHighScoreSubmission.clearStaticReferences((byte) 88);
          HighScoreNameEntry.clearStaticReferences(false);
          PendingControlRequest.clearStaticReferences((byte) -119);
          TintedButtonPainter.clearStaticReferences(-13714);
          HyperlinkWidgetPainter.clearHyperlinkSupportReferences(true);
          GradientPanelPainter.clearStaticReferences((byte) 96);
          PasswordFieldPainter.clearStaticReferences(false);
          AlphaWidgetContainer.clearStaticReferences(0);
          SocialContactEntry.releaseDeclaredStaticReferences(-1);
          PendingRankingRequest.clearStaticReferences((byte) 69);
          ArchiveLoadStep.clearStaticReferences(0);
          PendingAchievementQuery.clearStaticReferences(112);
          PendingAchievementSubmission.clearStaticReferences(109);
          AccountRequestState.releaseStatics(-119);
          AccountServiceResult.clearStaticReferences(-26);
          LoginIdentifier.clearStaticReferences((byte) 122);
          DelayedGamePacket.clearStaticReferences(117);
          DialogMessagePane.clearStaticReferences(-16531);
          PieceAxisMotion.clearMotionSupportReference(3);
          LoginMethod.clearStaticReferences(1000);
          Base37LoginCredentials.clearStaticReferences(false);
          AlternateBase37LoginCredentials.clearDeclaredStaticReferences(false);
          EmailLoginCredentials.clearEmailLoginSupportStrings(true);
          FullscreenNoticeType.clearStaticReferences(-123);
          PendingIntArrayQuery.clearUnreadMessageText(29407);
          PendingGameSubmission.clearStaticReferences((byte) 102);
          PendingLookupQuery.clearStaticReferences((byte) -48);
          PendingPayloadRequest.clearRequestSupportApplet(0);
          WidgetStateStyle.clearStaticReferences(23887);
          TextLineMetrics.clearStaticReferences((byte) 88);
          TileDropComponent.clearStaticReferences((byte) 66);
          TileFallConstraint.clearStaticReferences((byte) -101);
          AccountNameAvailabilityValidator.clearStaticReferences(false);
          PasswordValidator.clearStaticReferences((byte) -113);
          EmailFormatValidator.clearStaticReferences((byte) -82);
          ConfirmedEmailAvailabilityValidator.clearDeclaredStaticReferences(param0 - 25127);
          AgeValidator.clearStaticReferences(false);
          MatchingFieldValidator.clearCountryListRequest(-17779);
          DialogTransitionPhase.clearStaticReferences((byte) 50);
          FieldValidationState.clearStaticReferences(-70);
          DebouncedFieldValidator.clearDeclaredStaticReferences((byte) 117);
          EmailValidationError.resetStaticState(-3082);
          this.field_B = null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var2), "Lexicominos.I(" + param0 + ')');
        }
        if (GameAppletShell.field_k) {
          field_L = (var3 == 0);
        }
    }

    private final void initializeLoadedGame(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          GameMusicSelector.switchToGameMusicTrack(0, 1000000, 6, true);
          if (!AccountRequestState.isOfflineMode((byte) -118)) {
            DialogMessagePane.field_D = LocalizedGameTextLoader.queueAchievementQuery(4, 109);
            DraggableWidgetContainer.field_N = HighScoreTableRequests.getOrRequestHighScoreTable(1, -108, 10, 3, 9);
            ModalDialog.setStartupProgressText(16, LoginCredentialsFactory.field_c, 100.0f);
          }
          if (param0 != -83) {
            this.initializeClient(true);
          }
          MenuSelectionInput.buildBoardHitTestRaster(false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var2), "Lexicominos.PA(" + param0 + ')');
        }
    }

    final void initializeClient(boolean param0) {
        try {
          this.initializeFramework(12, 13, false, 10, 5000, 0, 11, 2);
          AudioOutput.configureAudio(22050, true, 10);
          LocalizedGameTextLoader.field_b = AudioOutput.createOutput(AppletRuntimeResources.field_a, (java.awt.Component) ((Object) CachedArchiveSource.field_y), 0, 4096);
          DefaultTextWidgetRenderer.field_h = AudioOutput.createOutput(AppletRuntimeResources.field_a, (java.awt.Component) ((Object) CachedArchiveSource.field_y), 1, 2048);
          MusicPatch.field_j = new PcmStreamMixer();
          DefaultTextWidgetRenderer.field_h.setRootStream(MusicPatch.field_j);
          CrossfadingMidiPcmStream.field_n = new CrossfadingMidiPcmStream();
          CrossfadingMidiPcmStream.field_n.field_s = new MidiPcmStream(CrossfadingMidiPcmStream.field_n.field_A);
          CrossfadingMidiPcmStream.field_n.field_A.setInitialChannelProgram(128, true, 9);
          CrossfadingMidiPcmStream.field_n.field_s.setInitialChannelProgram(128, true, 9);
          LocalizedGameTextLoader.field_b.setRootStream(CrossfadingMidiPcmStream.field_n);
          this.configureEnabledPacketTypes(false, param0, true, (byte) 18, false);
          BoundedRandomAccessFile.field_b = 0;
          MatchingFieldValidator.field_n = 10640990;
          SecondaryNodeDequeIterator.field_c = 3941155;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "Lexicominos.F(" + param0 + ')');
        }
    }

    private final boolean canRenderGameView(int param0) {
        RuntimeException var2 = null;
        boolean stackIn_10_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 0) {
            return true;
          }
          stackIn_10_0 = (AccountRequestState.isOfflineMode((byte) -120)) || (this.field_K);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var2), "Lexicominos.TA(" + param0 + ')');
        }
    }

    private final void processGameConnection(boolean param0) {
        RuntimeException runtimeException = null;
        PendingAchievementSubmission var2 = null;
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = field_L ? 1 : 0;
        try {
          if (!AccountRequestState.isOfflineMode((byte) -119)) {
            do {
              var2 = (PendingAchievementSubmission) (DialogTransitionPhase.field_b.removeFirst((byte) 56));
              if (var2 == null) {
                if (var4 == 0) {
                  break;
                }
              } else {
                TileLetterRenderer.queueAchievementUnlock(var2, 4, (byte) -4);
              }
            } while (var4 == 0);
          }
          do {
            if (!ArchiveLoadingProgress.pollIncomingGamePacket(GamePacketLengthTable.field_f, param0)) {
              WhirlpoolHasher.flushGameSocketWrites(0, -1);
              break;
            }
            this.dispatchCommonPacket(-6721);
          } while (var4 == 0);
          var2_int = param0 ? 1 : 0;
          if (HighScoreNameEntry.shouldReconnectGameSocket((byte) -56)) {
            var3 = this.reconnectAndResendRequests(6);
            if (var3 == 2) {
              var2_int = 1;
            }
          }
          if (var2_int != 0) {
            SliderWidget.requestClientLoadingOverlay(12, KeyboardInputHandler.field_a.field_E * 3 >> 1, (byte) -123, KeyboardInputHandler.field_a, 4, 4, KeyboardInputHandler.field_a.field_E + 1, 240, 320, AppletRuntimeResources.field_b, GameMusicSelector.field_c);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "Lexicominos.NA(" + param0 + ')');
        }
    }

    private final void openGameResourceArchives(byte param0) {
        boolean discarded$1 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != ModalDialogHost.field_C) {
            LocalizedGameTextLoader.loadLocalizedGameText(false, ModalDialogHost.field_C);
            ModalDialogHost.field_C = null;
            SectorCacheStore.resetFrameTiming(5);
          }
          SectorCacheStore.field_d = WordBoardDictionary.openStartupResourceArchive(false, 1);
          DualLinkDeque.field_a = WordBoardDictionary.openStartupResourceArchive(false, 2);
          GrowableIntArray.field_a = WordBoardDictionary.openStartupResourceArchive(false, 3);
          DraggableWidgetContainer.field_L = WordBoardDictionary.openStartupResourceArchive(false, 5);
          ClientCanvasRenderer.field_a = WordBoardDictionary.openStartupResourceArchive(false, 6);
          SecondaryNodeDequeIterator.field_b = WordBoardDictionary.openStartupResourceArchive(false, 7);
          if (param0 <= 77) {
            discarded$1 = this.canRenderGameView(71);
          }
          SocialContactEntry.field_gb = WordBoardDictionary.openStartupResourceArchive(false, 8);
          DualLinkDeque.field_e = WordBoardDictionary.openStartupResourceArchive(false, 9);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var2), "Lexicominos.RA(" + param0 + ')');
        }
    }

    final void disposeClient(byte param0) {
        boolean discarded$1 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0 != 40) {
            discarded$1 = this.canRenderGameView(56);
          }
          LocalizedGameTextLoader.field_b.dispose();
          DefaultTextWidgetRenderer.field_h.dispose();
          if (LitMeshRenderer.field_b != null) {
            FullscreenExitController.exitFullscreen(-65);
          }
          DualLinkNode.closeClientServices(false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var2), "Lexicominos.K(" + param0 + ')');
        }
    }

    public final void init() {
        try {
          this.startWithDefaultSize(14, "lexicominos", (byte) -107);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "Lexicominos.init()");
        }
    }

    final void renderClientFrame(int param0) {
        Object stackIn_5_0 = null;
        int stackIn_11_0 = 0;
        boolean stackIn_12_1 = false;
        int stackIn_64_0 = 0;
        int stackIn_87_0 = 0;
        boolean stackIn_88_1 = false;
        RuntimeException decompiledCaughtException = null;
        Object var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var3Lifetime1;
        var4 = field_L ? 1 : 0;
        try {
          if (LitMeshRenderer.field_b != null) {
            stackIn_5_0 = LitMeshRenderer.field_b;
          } else {
            stackIn_5_0 = CachedArchiveSource.field_y;
          }
          var2 = stackIn_5_0;
          if (StatefulSpriteWidgetStyle.shouldContinueClientStartup(-24921)) {
            stackIn_11_0 = 57;
            if (LitMeshRenderer.field_b != null) {
              stackIn_12_1 = true;
            } else {
              stackIn_12_1 = PendingAchievementQuery.field_j;
            }
            ClientCanvasRenderer.drawClientCanvasWithIntGuard(stackIn_11_0, stackIn_12_1, (java.awt.Canvas) (var2));
            return;
          }
          if (!WordBoardDictionary.field_g) {
            HyperlinkWidgetPainter.drawLoadingFrame(106, (java.awt.Canvas) (var2));
            return;
          }
          if (!this.canRenderGameView(param0 - 18380)) {
            HyperlinkWidgetPainter.drawLoadingFrame(-101, (java.awt.Canvas) (var2));
            return;
          }
          if (ImageProducerRasterBuffer.field_j != -2 &&
            BitPacketBuffer.field_r != -2) {
            SoftwareRasterizer.setClip(0, 0, 640, 20);
            MusicPatchNode.field_n.drawOpaque(0, 0);
            SoftwareRasterizer.setClip(0, 460, 640, 480);
            MusicPatchNode.field_n.drawOpaque(0, 0);
            SoftwareRasterizer.setClip(0, 20, 24, 460);
            MusicPatchNode.field_n.drawOpaque(0, 0);
            SoftwareRasterizer.setClip(616, 20, 640, 460);
            MusicPatchNode.field_n.drawOpaque(0, 0);
            SoftwareRasterizer.resetClip();
          }
          boolean decompiledFrameRemainder0 = true;
          if (ImageProducerRasterBuffer.field_j != -2 &&
            BitPacketBuffer.field_r != -2) {
            if (~ImageProducerRasterBuffer.field_j == ~BitPacketBuffer.field_r) {
              this.renderBoardAndMenuLayers(param0 + 3730, ValidatedTextField.field_S, LabeledWidgetContainer.field_O, ImageProducerRasterBuffer.field_j);
              this.drawProjectedLayers(LabeledWidgetContainer.field_O.field_y, ValidatedTextField.field_S.field_y, false);
              decompiledFrameRemainder0 = (var4 != 0);
            }
            if (decompiledFrameRemainder0) {
              boolean decompiledSharedTail0 = !(PendingControlRequest.field_j > 0);
              if (!decompiledSharedTail0) {
                this.renderBoardAndMenuLayers(param0 ^ 4498, ValidatedTextField.field_S, LabeledWidgetContainer.field_O, ImageProducerRasterBuffer.field_j);
                this.renderBoardAndMenuLayers(22110, TintedButtonPainter.field_z, NameSuggestionsPanel.field_C, BitPacketBuffer.field_r);
                decompiledSharedTail0 = (var4 != 0);
              }
              if (decompiledSharedTail0) {
                this.renderBoardAndMenuLayers(22110, ValidatedTextField.field_S, LabeledWidgetContainer.field_O, BitPacketBuffer.field_r);
                this.renderBoardAndMenuLayers(22110, TintedButtonPainter.field_z, NameSuggestionsPanel.field_C, ImageProducerRasterBuffer.field_j);
              }
              if (SpriteGeometry.field_v == 0) {
                this.drawProjectedLayers(LabeledWidgetContainer.field_O.field_y, ValidatedTextField.field_S.field_y, false);
                decompiledFrameRemainder0 = (var4 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (SpriteGeometry.field_v != 40) {
                  this.drawProjectedLayers(LabeledWidgetContainer.field_O.field_y, TintedButtonPainter.field_z.field_y, false);
                  this.drawProjectedMenuTransition(SpriteGeometry.field_v, NameSuggestionsPanel.field_C, (byte) 34, ValidatedTextField.field_S);
                  if (var4 != 0) {
                    this.drawProjectedLayers(NameSuggestionsPanel.field_C.field_y, TintedButtonPainter.field_z.field_y, false);
                    this.renderBoardAndMenuLayers(22110, TintedButtonPainter.field_z, LabeledWidgetContainer.field_O, 0);
                    if (SpriteGeometry.field_v > 40) {
                      stackIn_64_0 = 40;
                    } else {
                      stackIn_64_0 = SpriteGeometry.field_v;
                    }
                    var3 = stackIn_64_0;
                    this.drawProjectedBoardSurface(-102, GzipDecompressor.field_f[var3], TintedButtonPainter.field_z, DelayedGamePacket.field_i[var3], GameAppletShell.field_l[var3]);
                    DialWidgetPainter.field_a[var3].draw(0, 0);
                  }
                } else {
                  this.drawProjectedLayers(NameSuggestionsPanel.field_C.field_y, TintedButtonPainter.field_z.field_y, false);
                  if (var4 != 0) {
                    this.renderBoardAndMenuLayers(22110, TintedButtonPainter.field_z, LabeledWidgetContainer.field_O, 0);
                    if (SpriteGeometry.field_v > 40) {
                      stackIn_64_0 = 40;
                    } else {
                      stackIn_64_0 = SpriteGeometry.field_v;
                    }
                    var3 = stackIn_64_0;
                    this.drawProjectedBoardSurface(-102, GzipDecompressor.field_f[var3], TintedButtonPainter.field_z, DelayedGamePacket.field_i[var3], GameAppletShell.field_l[var3]);
                    DialWidgetPainter.field_a[var3].draw(0, 0);
                  }
                }
              }
            }
          } else {
            this.renderBoardAndMenuLayers(22110, TintedButtonPainter.field_z, LabeledWidgetContainer.field_O, 0);
            if (SpriteGeometry.field_v > 40) {
              stackIn_64_0 = 40;
            } else {
              stackIn_64_0 = SpriteGeometry.field_v;
            }
            var3 = stackIn_64_0;
            this.drawProjectedBoardSurface(-102, GzipDecompressor.field_f[var3], TintedButtonPainter.field_z, DelayedGamePacket.field_i[var3], GameAppletShell.field_l[var3]);
            DialWidgetPainter.field_a[var3].draw(0, 0);
          }
          if (2 <= PendingAchievementSubmission.field_i) {
            KeyboardInputHandler.field_a.drawRightAligned(Integer.toString(TextFieldValidator.field_i), 630, 25, 16711680, -1);
          }
          if (FullscreenFocusCanvas.isGameOverlayOpen(-17977)) {
            SoftwareRasterizer.darkenRectangleHalf(0, 0, SoftwareRasterizer.field_f, SoftwareRasterizer.field_a);
            StartupLogoRenderer.configurePopupFrame(GameAppletShell.field_o, 10, (byte) -105, 10);
          }
          if (SessionFadeState.field_a != 0) {
            var3Lifetime1 = SpriteGeometry.field_v << 3;
            if (var3Lifetime1 > 0) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_f, SoftwareRasterizer.field_a, 0, var3Lifetime1);
            }
          }
          if (PendingLookupQuery.scheduleReconnectCheck(true) &&
            !FullscreenFocusCanvas.isGameOverlayOpen(-17977)) {
            stackIn_87_0 = 0;
            if (null != LitMeshRenderer.field_b) {
              stackIn_88_1 = true;
            } else {
              stackIn_88_1 = PendingAchievementQuery.field_j;
            }
            DirectByteStorage.drawDimmedAccountOverlay(stackIn_87_0, stackIn_88_1);
          }
          if (param0 != 18380) {
            return;
          }
          ClientRasterPresenter.drawRasterToCanvas(0, (java.awt.Canvas) (var2), 0, (byte) -128);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var2_ref), "Lexicominos.D(" + param0 + ')');
        }
    }

    private final void drawProjectedLayers(int[] param0, int[] param1, boolean param2) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.composeProjectedLayers(0, param1, 0, 0, SoftwareRasterizer.field_b, 0, GameAppletShell.field_b, (byte) 121, param0);
          if (param2) {
            field_I = (RgbSprite) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("Lexicominos.MA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(')').toString());
        }
    }

    final void updateClient(boolean param0) {
        boolean discarded$0 = false;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        StringBuilder discarded$3 = null;
        boolean stackIn_12_1 = false;
        boolean stackIn_94_1 = false;
        boolean stackIn_265_0 = false;
        PrintStream stackIn_296_0 = null;
        StringBuilder stackIn_296_1 = null;
        char stackIn_296_2 = 0;
        boolean stackIn_297_3 = false;
        WordBoard stackIn_333_0 = null;
        boolean stackIn_334_1 = false;
        int stackIn_336_0 = 0;
        int stackIn_336_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        var4 = field_L ? 1 : 0;
        try {
          LocalizedGameTextLoader.field_b.serviceOutput();
          DefaultTextWidgetRenderer.field_h.serviceOutput();
          if (null != LitMeshRenderer.field_b &&
            LitMeshRenderer.field_b.focusLost) {
            FullscreenExitController.exitFullscreen(-53);
            LocalizedGameTextLoader.showGameOverlayIfEnabled(4);
          }
          stackIn_12_1 = (null != LitMeshRenderer.field_b);
          this.serviceFramework(stackIn_12_1, -1);
          if (LocalizedStartupState.field_e) {
            this.openGameResourceArchives((byte) 121);
            LocalizedStartupState.field_e = false;
          }
          if (StatefulSpriteWidgetStyle.shouldContinueClientStartup(-24921)) {
            this.updateLoginFlow((byte) 49);
            if (StatefulSpriteWidgetStyle.shouldContinueClientStartup(-24921)) {
              if (FallingLetterPiece.isMainUiReady(89) &&
                !WordBoardDictionary.field_g) {
                discarded$0 = this.loadGameResources((byte) -86, false);
              }
              return;
            }
          }
          boolean decompiledFrameRemainder0 = true;
          var2_int = 0;
          if (WordBoardDictionary.field_g) {
            if (!this.canRenderGameView(0)) {
              if (DialogMessagePane.field_D != null &&
                DialogMessagePane.field_D.field_h) {
                this.field_K = true;
                FieldValidationState.field_g = FieldValidationState.field_g | DialogMessagePane.field_D.field_i;
                MouseWheelInput.field_a = MouseWheelInput.field_a & ~DialogMessagePane.field_D.field_i;
                DialogMessagePane.field_D = null;
                MusicPatchPcmStream.finishClientDialogTransitions(!param0);
                SocketArchiveNetworkClient.configureOnlineMenus(this, 117);
                decompiledFrameRemainder0 = (ImageProducerRasterBuffer.field_j == 7);
                if ((decompiledFrameRemainder0) &&
                  (decompiledFrameRemainder0 = (MouseWheelInput.field_a == 0))) {
                  ImageProducerRasterBuffer.field_j = 1;
                  BitPacketBuffer.field_r = 1;
                  decompiledFrameRemainder0 = (var4 != 0);
                }
              }
              if ((decompiledFrameRemainder0) &&
                (decompiledFrameRemainder0 = (null == DialogMessagePane.field_D))) {
                DialogMessagePane.field_D = LocalizedGameTextLoader.queueAchievementQuery(4, 76);
                decompiledFrameRemainder0 = (var4 != 0);
              }
            }
            if (decompiledFrameRemainder0) {
              if (FullscreenFocusCanvas.isGameOverlayOpen(-17977)) {
                if (SessionFadeState.field_a != 0) {
                  var2_int = 1;
                  decompiledFrameRemainder0 = (var4 != 0);
                }
                if (decompiledFrameRemainder0) {
                  var3 = OverlayMenuInput.pollOverlayMenuSelection(-30187);
                  switch (var3) {
                    default:
                      break;
                    case 4:
                      MenuLayoutTables.startSessionFade(-3, -3, 42);
                      if (var4 == 0) {
                        break;
                      }
                    case 2:
                      FullscreenExitController.exitFullscreen(-61);
                      if (var4 == 0) {
                        break;
                      }
                    case 3:
                      DiskCacheWorker.applyAccountOverlayTheme(KeyboardInputHandler.field_a.field_E * 3 >> 1, 4, 320, AppletRuntimeResources.field_b, 12, KeyboardInputHandler.field_a, 4, (byte) -103, GameMusicSelector.field_c, true, 1 + KeyboardInputHandler.field_a.field_E, 240);
                      break;
                  }
                  if (!FullscreenFocusCanvas.isGameOverlayOpen(-17977)) {
                    BrowserNavigationSupport.field_d[ImageProducerRasterBuffer.field_j].initializeMenuSelection(true, true);
                  }
                  decompiledFrameRemainder0 = (var4 != 0);
                }
              }
              if (decompiledFrameRemainder0) {
                if (RadialSelectorWidget.isReconnectFlowActive(0)) {
                  stackIn_94_1 = (LitMeshRenderer.field_b != null);
                  var3 = ImageProducerRasterBuffer.pollAccountMenuActions((NetworkGameClient) (this), stackIn_94_1, -96);
                  boolean decompiledSharedTail0 = (var3 != 2364824);
                  if (!decompiledSharedTail0) {
                    SecondaryNodeDeque.clearStaticReferences(482);
                    decompiledSharedTail0 = (var4 != 0);
                  }
                  if ((decompiledSharedTail0) && (1 == var3 ||
                    var3 == 2)) {
                    if (LitMeshRenderer.field_b != null) {
                      FullscreenExitController.exitFullscreen(-108);
                    }
                    if (var3 == 2) {
                      BufferedSocket.openQuitPage(0, RichTextLayout.getHostApplet(-14047));
                    }
                  }
                  if (var4 != 0) {
                    var2_int = 1;
                    NamedFontLoader.processAccountDialogInput(FloatingScoreLabel.field_l, true);
                    if (this.loadGameResources((byte) -86, true)) {
                      MusicPatchPcmStream.finishClientDialogTransitions(!param0);
                      this.initializeLoadedGame((byte) -83);
                      SectorCacheStore.resetFrameTiming(5);
                      WordBoardDictionary.field_g = true;
                    }
                  }
                } else {
                  var2_int = 1;
                  if (var4 != 0) {
                    NamedFontLoader.processAccountDialogInput(FloatingScoreLabel.field_l, true);
                    if (this.loadGameResources((byte) -86, true)) {
                      MusicPatchPcmStream.finishClientDialogTransitions(!param0);
                      this.initializeLoadedGame((byte) -83);
                      SectorCacheStore.resetFrameTiming(5);
                      WordBoardDictionary.field_g = true;
                    }
                  }
                }
              }
            }
          } else {
            NamedFontLoader.processAccountDialogInput(FloatingScoreLabel.field_l, true);
            if (this.loadGameResources((byte) -86, true)) {
              MusicPatchPcmStream.finishClientDialogTransitions(!param0);
              this.initializeLoadedGame((byte) -83);
              SectorCacheStore.resetFrameTiming(5);
              WordBoardDictionary.field_g = true;
            }
          }
          regionExit1: {
            if (var2_int != 0) {
              if (SessionFadeState.field_a != 0) {
                if (SessionFadeState.field_a == 1) {
                  fieldTemp$1 = SpriteGeometry.field_v + 1;
                  SpriteGeometry.field_v = SpriteGeometry.field_v + 1;
                  if (fieldTemp$1 != 32) {
                    break regionExit1;
                  }
                  if (FullscreenFocusCanvas.isGameOverlayOpen(-17977)) {
                    OfflineStartupSupport.completeOfflineLoginTransition((byte) -85);
                    if (var4 != 0) {
                      TileFallConstraint.finishOfflineStartup(14891);
                    }
                  } else {
                    TileFallConstraint.finishOfflineStartup(14891);
                  }
                  SessionFadeState.field_a = 2;
                  if (var4 == 0) {
                    break regionExit1;
                  }
                }
                if (2 != SessionFadeState.field_a) {
                  fieldTemp$2 = SpriteGeometry.field_v - 1;
                  SpriteGeometry.field_v = SpriteGeometry.field_v - 1;
                  if (fieldTemp$2 != 0) {
                    break regionExit1;
                  }
                  SessionFadeState.field_a = 0;
                  if (var4 == 0) {
                    break regionExit1;
                  }
                }
                if (!AccountRequestState.isOfflineMode((byte) -115)) {
                  if (IntHashTable.field_c != null &&
                    IntHashTable.field_c.field_J > 0 &&
                    !IntHashTable.field_c.field_h) {
                    AccountRequestState.field_d = GrowableIntArray.queueHighScoreSubmission(65526, 9, IntHashTable.field_c.field_i, 3, IntHashTable.field_c.field_f, (byte) 56, IntHashTable.field_c.field_R, new int[]{IntHashTable.field_c.field_J * 64 + IntHashTable.field_c.field_m.field_i}, IntHashTable.field_c.field_a);
                  }
                  DraggableWidgetContainer.field_N = HighScoreTableRequests.getOrRequestHighScoreTable(1, -118, 10, 3, 9);
                  ImageProducerRasterBuffer.field_j = ArchiveProvider.field_a;
                  if (7 == ImageProducerRasterBuffer.field_j &&
                    MouseWheelInput.field_a == 0) {
                    ImageProducerRasterBuffer.field_j = 1;
                  }
                  ModalDialog.setStartupProgressText(16, LoginCredentialsFactory.field_c, 100.0f);
                  if (var4 != 0) {
                    ImageProducerRasterBuffer.field_j = SocialContactEntry.field_db;
                  }
                } else {
                  ImageProducerRasterBuffer.field_j = SocialContactEntry.field_db;
                }
                if (ImageProducerRasterBuffer.field_j == -3) {
                  ImageProducerRasterBuffer.field_j = 0;
                  DiskCacheWorker.applyAccountOverlayTheme(3 * KeyboardInputHandler.field_a.field_E >> 1, 4, 320, AppletRuntimeResources.field_b, 12, KeyboardInputHandler.field_a, 4, (byte) 86, GameMusicSelector.field_c, false, 1 + KeyboardInputHandler.field_a.field_E, 240);
                }
                SessionFadeState.field_a = 3;
                BitPacketBuffer.field_r = ImageProducerRasterBuffer.field_j;
                if (var4 == 0) {
                  break regionExit1;
                }
              }
              if (~BitPacketBuffer.field_r == ~ImageProducerRasterBuffer.field_j) {
                if (ImageProducerRasterBuffer.field_j != -1) {
                  BrowserNavigationSupport.field_d[ImageProducerRasterBuffer.field_j].updateMenuAndBoard((byte) -88);
                  if (IntHashTable.field_c == null) {
                    break regionExit1;
                  }
                  IntHashTable.field_c.advanceScoreDisplayAndBoardEffects(2);
                  if (var4 == 0) {
                    break regionExit1;
                  }
                }
                boolean decompiledNaturalLoopExit0 = false;
                while (!(decompiledNaturalLoopExit0 = (!IterableNodeHashTable.pollKeyboardEvent((byte) -72)))) {
                  if (MouseInputHandler.field_b == 13) {
                    if (PendingAchievementSubmission.field_i >= 2) {
                      OrbCoinArtwork.resizeBuilderWithPadding(0, TypedCommandBuffer.field_a, (byte) 22, ' ');
                    }
                    this.startMenuTransition((byte) -77, false, 2, -1);
                    if (var4 == 0) {
                      continue;
                    }
                  }
                  if (2 > PendingAchievementSubmission.field_i) {
                    continue;
                  }
                  stackIn_336_0 = MouseInputHandler.field_b;
                  stackIn_336_1 = 84;
                  if (var4 == 0) {
                    if (stackIn_336_0 == stackIn_336_1) {
                      OrbCoinArtwork.resizeBuilderWithPadding(0, TypedCommandBuffer.field_a, (byte) 22, ' ');
                    } else {
                      if (DualLinkDeque.isAcceptedTextInputCharacter(true, IsaacRandom.field_b)) {
                        discarded$3 = TypedCommandBuffer.field_a.append(IsaacRandom.field_b);
                        if (IntrusiveNodeHashTable.hashCp1252Text(1048576, (CharSequence) ((Object) TypedCommandBuffer.field_a)) == -26658124) {
                          stackIn_265_0 = !(SingleChildWidgetContainer.field_B);
                          SingleChildWidgetContainer.field_B = stackIn_265_0;
                          OrbCoinArtwork.resizeBuilderWithPadding(0, TypedCommandBuffer.field_a, (byte) 22, ' ');
                        } else {
                          if (IntrusiveNodeHashTable.hashCp1252Text(1048576, (CharSequence) ((Object) TypedCommandBuffer.field_a)) == -1039745817) {
                            SingleChildWidgetContainer.field_B = false;
                            OrbCoinArtwork.resizeBuilderWithPadding(0, TypedCommandBuffer.field_a, (byte) 22, ' ');
                          }
                        }
                      }
                    }
                    if (null != IntHashTable.field_c &&
                      MouseInputHandler.field_b == 50 &&
                      IntHashTable.field_c.field_d < 16) {
                      IntHashTable.field_c.field_t = IntHashTable.field_c.field_t + 8;
                      var3 = (IntHashTable.field_c.field_t >> 3) + 1;
                      if (IntHashTable.field_c.field_d < var3) {
                        IntHashTable.field_c.field_d = IntHashTable.field_c.field_d + 1;
                        IntHashTable.field_c.field_s = 0;
                        if (1 == (IntHashTable.field_c.field_d & 1)) {
                          AccountRequestState.pickNextGameplayTrack(40000 * IntHashTable.field_c.field_d + 960000, IntHashTable.field_c.field_I, -127);
                        }
                      }
                    }
                    if (null != IntHashTable.field_c &&
                      IntHashTable.field_c.field_T) {
                      stackIn_296_0 = System.out;
                      stackIn_296_1 = new StringBuilder().append("keycode=").append(MouseInputHandler.field_b).append("; keychar=");
                      stackIn_296_2 = IsaacRandom.field_b;
                      stackIn_297_3 = !(param0);
                      ((PrintStream) (Object) stackIn_296_0).println(((StringBuilder) (Object) stackIn_296_1).append(PasswordValidator.getKeyCharacterCode(stackIn_296_2, stackIn_297_3)).toString());
                      if (65 <= IsaacRandom.field_b &&
                        IsaacRandom.field_b <= 90) {
                        var3 = 0;
                        while (var3 < 4) {
                          IntHashTable.field_c.field_Q.field_h[var3] = IsaacRandom.field_b;
                          var3++;
                        }
                        IntHashTable.field_c.field_h = true;
                        continue;
                      }
                      if (IsaacRandom.field_b >= 49 &&
                        55 >= IsaacRandom.field_b) {
                        IntHashTable.field_c.field_Q = new FallingLetterPiece(IntHashTable.field_c, -49 + IsaacRandom.field_b, IntHashTable.field_c.field_Q.field_h);
                        IntHashTable.field_c.field_h = true;
                        continue;
                      }
                    }
                    if (null != IntHashTable.field_c &&
                      IsaacRandom.field_b == 102) {
                      IntHashTable.field_c.field_T = true;
                    }
                    if (IntHashTable.field_c != null &&
                      IsaacRandom.field_b == 117) {
                      IntHashTable.field_c.field_T = false;
                    }
                    if (IntHashTable.field_c == null) {
                      continue;
                    }
                    if (IsaacRandom.field_b != 105) {
                      continue;
                    }
                    stackIn_333_0 = IntHashTable.field_c;
                    stackIn_334_1 = !(IntHashTable.field_c.field_D);
                    stackIn_333_0.field_D = stackIn_334_1;
                    continue;
                  }
                  break;
                }
                if (decompiledNaturalLoopExit0) {
                  stackIn_336_0 = ImageProducerRasterBuffer.field_j;
                  stackIn_336_1 = -1;
                }
                if (((stackIn_336_0 ^ stackIn_336_1) == 0)) {
                  IntHashTable.field_c.advanceBoardTick(1);
                }
                break regionExit1;
              }
              SpriteGeometry.field_v = SpriteGeometry.field_v + PendingControlRequest.field_j;
              if (ImageProducerRasterBuffer.field_j >= 0 &&
                BrowserNavigationSupport.field_d[ImageProducerRasterBuffer.field_j].field_m != null) {
                BrowserNavigationSupport.field_d[ImageProducerRasterBuffer.field_j].field_m.advanceScoreDisplayAndBoardEffects(2);
              }
              if (ImageProducerRasterBuffer.field_j >= 0 &&
                IntHashTable.field_c != null) {
                IntHashTable.field_c.advanceScoreDisplayAndBoardEffects(2);
              }
              if ((SpriteGeometry.field_v - 20) * PendingControlRequest.field_j >= 20) {
                if (BitPacketBuffer.field_r == -2) {
                  if (SpriteGeometry.field_v != 40) {
                    break regionExit1;
                  }
                  BufferedSocket.openQuitPage(0, RichTextLayout.getHostApplet(-14047));
                  if (var4 == 0) {
                    break regionExit1;
                  }
                }
                if (ImageProducerRasterBuffer.field_j >= 0 &&
                  BrowserNavigationSupport.field_d[ImageProducerRasterBuffer.field_j].field_m != null) {
                  BitPacketBuffer.field_o[2].setLoopCount(0);
                  BrowserNavigationSupport.field_d[ImageProducerRasterBuffer.field_j].field_m = null;
                }
                if (6 == ImageProducerRasterBuffer.field_j &&
                  BitPacketBuffer.field_r == 0) {
                  FieldValidationState.field_g = 0;
                  MouseWheelInput.field_a = 0;
                  DialogTransitionPhase.field_b.clear(-105);
                }
                ImageProducerRasterBuffer.field_j = BitPacketBuffer.field_r;
                if (ImageProducerRasterBuffer.field_j == -1) {
                }
              }
            }
          }
          this.processGameConnection(param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var2), "Lexicominos.M(" + param0 + ')');
        }
    }

    private final void drawProjectedBoardSurface(int param0, int[] param1, RgbSprite param2, int[] param3, int[] param4) {
        int stackIn_21_0 = 0;
        int stackIn_21_1 = 0;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int var30 = 0;
        int stackIn_21_0Lifetime1;
        int stackIn_21_1Lifetime1;
        var30 = field_L ? 1 : 0;
        try {
          var6_int = param3[0];
          var7 = param1[0];
          var8 = 126 / ((param0 + 6) / 58);
          var9 = param4[0];
          var10 = 0;
          var11 = 1;
          while (10 > var11) {
            var12 = param3[var11];
            var13 = param1[var11];
            var14 = param4[var11];
            var15 = LocalizedGameTextLoader.field_c[-1 + var11];
            var16 = -var6_int + var12 + 1;
            if (var30 != 0) {
              return;
            }
            if (var16 >= 0 ||
              var30 != 0) {
              var17 = var12 + 1;
              var18 = var10 << 20;
              var19 = (var15 << 20) / var16;
              var20 = var7 << 20;
              var21 = (var13 - var7 << 20) / var16;
              var22 = 1 - var7 + var9 << 20;
              var23 = (-var9 - (-var7 - (-var13 + var14)) << 20) / var16;
              var7 = var13;
              var6_int = var12;
              while (true) {
                if (0 < var16) {
                  var24 = var20 >> 20;
                  var25 = var22 >> 20;
                  var26 = 0;
                  var27 = 471859200 / var25;
                  stackIn_21_0 = ~SoftwareRasterizer.field_h;
                  stackIn_21_1 = ~(var24 + var25);
                  if (stackIn_21_0 > stackIn_21_1) {
                    var25 = var25 - (-SoftwareRasterizer.field_h + (var24 + var25));
                  }
                  var28 = var17 - var16 + var24 * SoftwareRasterizer.field_f;
                  if (var24 < SoftwareRasterizer.field_c) {
                    var29 = SoftwareRasterizer.field_c - var24;
                    var26 = var26 + var29 * var27;
                    var28 = var28 + SoftwareRasterizer.field_f * var29;
                    var25 = var25 - var29;
                  }
                  StartupProgressRenderer.drawScaledTextureColumn(param2.field_y, var28, var26, var25, 0, SoftwareRasterizer.field_f, SoftwareRasterizer.field_b, var18 >> 20, 311, var27);
                  var18 = var18 + var19;
                  var20 = var20 + var21;
                  var22 = var22 + var23;
                  var16--;
                  continue;
                }
                break;
              }
              stackIn_21_0Lifetime1 = var10;
              stackIn_21_1Lifetime1 = var15;
              var10 = stackIn_21_0Lifetime1 + stackIn_21_1Lifetime1;
              var9 = var14;
            }
            var11++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_27_0 = var6;
          stackIn_27_1 = new StringBuilder().append("Lexicominos.UA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_31_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',');
          if (param2 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          stackIn_35_1 = ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',');
          if (param3 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          stackIn_39_1 = ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',');
          if (param4 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(')').toString());
        }
    }

    private final RgbSprite buildPaddedSpriteOutline(int param0, RgbSprite param1) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int stackIn_3_0 = 0;
        int stackIn_3_1 = 0;
        int stackIn_14_0 = 0;
        int stackIn_16_0 = 0;
        int stackIn_16_1 = 0;
        int stackIn_35_0 = 0;
        int stackIn_35_1 = 0;
        RgbSprite stackIn_36_0 = null;
        RuntimeException stackIn_40_0 = null;
        StringBuilder stackIn_40_1 = null;
        String stackIn_41_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        RgbSprite var5 = null;
        int var6 = 0;
        int var7_int = 0;
        int[] var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var8Lifetime1;
        int var8Lifetime2;
        int var8Lifetime3;
        var9 = field_L ? 1 : 0;
        try {
          var3_int = param1.field_s;
          var4 = param1.field_w;
          var5 = new RgbSprite(param1.field_p + 16, 16 + param1.field_u);
          var5.field_s = -8 + var3_int;
          var5.field_w = -8 + var4;
          var5.bindAsRenderTarget();
          var6 = 0;
          var7_int = 0;
          while (true) {
            stackIn_3_0 = param1.field_u;
            stackIn_3_1 = var7_int;
            if (stackIn_3_0 > stackIn_3_1) {
              stackIn_14_0 = 0;
              if (var9 == 0) {
                var8 = stackIn_14_0;
                while (param1.field_p > var8) {
                  incrementValue$0 = var6;
                  var6++;
                  stackIn_3_0 = -1;
                  stackIn_3_1 = ~param1.field_y[incrementValue$0];
                  if (stackIn_3_0 != stackIn_3_1) {
                    SoftwareRasterizer.fillCircle(8 + var8, var7_int + 8, 8, 16777215);
                  }
                  var8++;
                }
                var7_int++;
                continue;
              }
            } else {
              var6 = 0;
              stackIn_14_0 = 0;
            }
            var7_int = stackIn_14_0;
            scanLoop1: while (true) {
              stackIn_16_0 = param1.field_u;
              stackIn_16_1 = var7_int;
              scanLoop2: while (stackIn_16_0 > stackIn_16_1) {
                var8Lifetime1 = 0;
                while (var8Lifetime1 < param1.field_p) {
                  incrementValue$1 = var6;
                  var6++;
                  stackIn_16_0 = ~param1.field_y[incrementValue$1];
                  stackIn_16_1 = -1;
                  if (var9 != 0) {
                    continue scanLoop2;
                  }
                  if (stackIn_16_0 != stackIn_16_1) {
                    SoftwareRasterizer.fillCircle(var8Lifetime1 + 8, var7_int + 8, 4, 8421504);
                  }
                  var8Lifetime1++;
                }
                var7_int++;
                if (var9 == 0) {
                  continue scanLoop1;
                }
                break;
              }
              break;
            }
            var7 = var5.field_y;
            var8Lifetime2 = -1 + var7.length;
            boolean decompiledNaturalLoopExit0 = false;
            while (!(decompiledNaturalLoopExit0 = (var8Lifetime2 < 0))) {
              stackIn_35_0 = ~var7[var8Lifetime2];
              stackIn_35_1 = -8421505;
              if (var9 == 0) {
                if (stackIn_35_0 == stackIn_35_1) {
                  var7[var8Lifetime2] = 0;
                }
                var8Lifetime2--;
                continue;
              }
              break;
            }
            if (decompiledNaturalLoopExit0) {
              stackIn_35_0 = 34;
              stackIn_35_1 = (-42 - param0) / 44;
            }
            var8Lifetime3 = stackIn_35_0 % stackIn_35_1;
            stackIn_36_0 = var5;
            return stackIn_36_0;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_40_0 = var3;
          stackIn_40_1 = new StringBuilder().append("Lexicominos.SA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_41_2 = "null";
          } else {
            stackIn_41_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_40_0), ((StringBuilder) (Object) stackIn_40_1).append(stackIn_41_2).append(')').toString());
        }
    }

    public static void clearAppletSupportReferences(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0 != 2) {
            field_F = (String) null;
          }
          field_I = null;
          field_H = null;
          field_F = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var1), "Lexicominos.LA(" + param0 + ')');
        }
    }

    final void startMenuTransition(byte param0, boolean param1, int param2, int param3) {
        boolean stackIn_17_0 = false;
        int stackIn_42_0 = 0;
        BinaryBitmapFont stackIn_42_1 = null;
        boolean stackIn_43_2 = false;
        boolean stackIn_46_3;
        int stackIn_46_4;
        boolean stackIn_47_5 = false;
        int[] stackIn_50_0;
        int stackIn_50_1;
        int stackIn_50_2;
        int stackIn_50_3;
        BinaryBitmapFont stackIn_50_4;
        boolean stackIn_50_5;
        int stackIn_50_6;
        boolean stackIn_51_7 = false;
        boolean stackIn_55_8;
        int stackIn_57_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_16_0;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var6Lifetime1;
        int var6Lifetime1Lifetime1;
        var8 = field_L ? 1 : 0;
        try {
          var5_int = 22 / ((16 - param0) / 59);
          BitPacketBuffer.field_r = param2;
          if (param2 >= 0) {
            BrowserNavigationSupport.field_d[param2].field_g = param3;
          }
          if (SoundCache.field_b[BitPacketBuffer.field_r + 2] > SoundCache.field_b[2 + ImageProducerRasterBuffer.field_j]) {
            PendingControlRequest.field_j = 1;
            SpriteGeometry.field_v = 0;
            if (var8 != 0) {
              PendingControlRequest.field_j = -1;
              SpriteGeometry.field_v = 40;
            }
          } else {
            PendingControlRequest.field_j = -1;
            SpriteGeometry.field_v = 40;
          }
          boolean decompiledFrameCompleted0 = true;
          boolean decompiledFrameRemainder0 = true;
          if (8 <= BitPacketBuffer.field_r &&
            BitPacketBuffer.field_r <= 11) {
            var6 = 0;
            while (true) {
              if (var6 < GradientPanelPainter.field_w.length) {
                stackOut_16_0 = CachedArchiveSource.field_s.equals(GradientPanelPainter.field_w[var6].field_k);
                stackIn_57_0 = stackOut_16_0 ? 1 : 0;
                stackIn_17_0 = stackOut_16_0;
                if (var8 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                if (!stackIn_17_0 ||
                  var8 != 0) {
                  var6++;
                  continue;
                }
              }
              break;
            }
            if (decompiledFrameCompleted0) {
              BrowserNavigationSupport.field_d[BitPacketBuffer.field_r].field_m = new WordBoard(this, GradientPanelPainter.field_w[var6], new Random());
              BrowserNavigationSupport.field_d[BitPacketBuffer.field_r].field_m.loadChallengeBoard(-71, BitPacketBuffer.field_r - 8);
              BrowserNavigationSupport.field_d[BitPacketBuffer.field_r].field_m.field_M = -92;
              BrowserNavigationSupport.field_d[BitPacketBuffer.field_r].field_b = 0;
              decompiledFrameRemainder0 = (var8 != 0);
            }
          }
          if ((decompiledFrameRemainder0) &&
            (decompiledFrameCompleted0)) {
            if (BitPacketBuffer.field_r == 1 &&
              !AccountRequestState.isOfflineMode((byte) -127)) {
              DraggableWidgetContainer.field_N = HighScoreTableRequests.getOrRequestHighScoreTable(1, -85, 10, 3, 9);
              decompiledFrameRemainder0 = (var8 != 0);
            }
            if ((decompiledFrameRemainder0) &&
              (BitPacketBuffer.field_r == 6)) {
              var6Lifetime1 = 50;
              var7 = 4 + KeyboardInputHandler.field_a.field_t + KeyboardInputHandler.field_a.field_G;
              var6Lifetime1 = var6Lifetime1 + KeyboardInputHandler.field_a.lineCount(QuickChatPhrase.field_u, 254) * var7;
              stackIn_42_0 = var6Lifetime1;
              stackIn_42_1 = KeyboardInputHandler.field_a;
              stackIn_43_2 = (0 != MouseWheelInput.field_a);
              stackIn_46_3 = false;
              stackIn_46_4 = 52;
              stackIn_47_5 = (IntHashTable.field_c.field_J != 0);
              var6Lifetime1Lifetime1 = stackIn_42_0 + ((BinaryBitmapFont) (Object) stackIn_42_1).lineCount(FullscreenStatusDialog.getSavePromptLeadIn(stackIn_43_2, stackIn_46_3, stackIn_46_4, stackIn_47_5), 254) * var7;
              MenuLayoutTables.field_c[6] = var6Lifetime1Lifetime1;
              stackIn_50_0 = ProgressDialog.field_U;
              stackIn_50_1 = 6;
              stackIn_50_2 = 2 * ConnectedGameState.field_a[0].field_x;
              stackIn_50_3 = var7;
              stackIn_50_4 = KeyboardInputHandler.field_a;
              stackIn_50_5 = false;
              stackIn_50_6 = -95;
              stackIn_51_7 = (MouseWheelInput.field_a != 0);
              stackIn_55_8 = (0 != IntHashTable.field_c.field_J);
              stackIn_50_0[stackIn_50_1] = stackIn_50_2 + (stackIn_50_3 + ((BinaryBitmapFont) (Object) stackIn_50_4).lineCount(HorizontalFrameRenderer.getAlternateClickHint(stackIn_50_5, stackIn_50_6, stackIn_51_7, stackIn_55_8), 254) * var7);
            }
          }
          if (decompiledFrameCompleted0) {
            stackIn_57_0 = ~BitPacketBuffer.field_r;
          }
          if (stackIn_57_0 <= -1) {
            BrowserNavigationSupport.field_d[BitPacketBuffer.field_r].initializeMenuSelection(param1, true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var5), "Lexicominos.OA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void writePendingControlRequest(int param0, PendingControlRequest param1, int param2) {
        RuntimeException runtimeException = null;
        BitPacketBuffer var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = SpriteGeometry.field_q;
          if (param0 != -17800) {
            field_F = (String) null;
          }
          var3.writeCipheredByte(param2, 0);
          var3.writeByte(param1.field_h, -1);
          var3.writeShort(96, param1.field_k);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_8_0 = runtimeException;
          stackIn_8_1 = new StringBuilder().append("Lexicominos.VA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void drawProjectedMenuTransition(int param0, RgbSprite param1, byte param2, RgbSprite param3) {
        int stackIn_6_0 = 0;
        int stackIn_6_1 = 0;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        RgbSprite var15 = null;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        var29 = field_L ? 1 : 0;
        try {
          if (param2 != 34) {
            field_G = -57;
          }
          var5_int = SliderWidgetPainter.field_f[param0][0];
          var6 = DisplayMode.field_b[param0][0];
          var7 = SecondaryNodeDeque.field_f[param0][0];
          var8 = 0;
          var9 = 1;
          scanLoop1: while (true) {
            stackIn_6_0 = -11;
            stackIn_6_1 = ~var9;
            if (stackIn_6_0 < stackIn_6_1) {
              var10 = SliderWidgetPainter.field_f[param0][var9];
              var11 = DisplayMode.field_b[param0][var9];
              var12 = SecondaryNodeDeque.field_f[param0][var9];
              var13 = LocalizedGameTextLoader.field_c[var9 - 1];
              var14 = 1 + (var10 - var5_int);
              if (var29 != 0) {
                return;
              }
              if (0 < var14) {
                var15 = param3;
                var18 = var6 << 20;
                var16 = var10 + 1;
                var20 = var7 << 20;
                var19 = (-var6 + var11 << 20) / var14;
                var21 = (var12 - var7 << 20) / var14;
                var17 = var8 << 20;
              } else {
                var18 = var11 << 20;
                var17 = -var8 + (311 - var13) << 20;
                var14 = 1 + (var5_int - var10);
                var16 = var5_int + 1;
                var15 = param1;
                var21 = (var7 - var12 << 20) / var14;
                var20 = var12 << 20;
                var19 = (-var11 + var6 << 20) / var14;
              }
              var22 = (var13 << 20) / var14;
              var7 = var12;
              var8 = var8 + var13;
              var6 = var11;
              while (var14 > 0) {
                var23 = var18 >> 20;
                var24 = -var23 + ((var20 >> 20) + 1);
                var25 = 0;
                var26 = 471859200 / var24;
                stackIn_6_0 = ~SoftwareRasterizer.field_h;
                stackIn_6_1 = ~(var24 + var23);
                if (stackIn_6_0 > stackIn_6_1) {
                  var24 = var24 - (var23 + var24 - SoftwareRasterizer.field_h);
                }
                var27 = SoftwareRasterizer.field_f * var23 + (-var14 + var16);
                if (SoftwareRasterizer.field_c > var23) {
                  var28 = SoftwareRasterizer.field_c - var23;
                  var27 = var27 + SoftwareRasterizer.field_f * var28;
                  var24 = var24 - var28;
                  var25 = var25 + var26 * var28;
                }
                StartupProgressRenderer.drawScaledTextureColumn(var15.field_y, var27, var25, var24, 0, SoftwareRasterizer.field_f, SoftwareRasterizer.field_b, var17 >> 20, 311, var26);
                var18 = var18 + var19;
                var17 = var17 + var22;
                var20 = var20 + var21;
                var14--;
              }
              var5_int = var10;
              var9++;
              continue scanLoop1;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_28_0 = var5;
          stackIn_28_1 = new StringBuilder().append("Lexicominos.QA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(')').toString());
        }
    }

    public Lexicominos() {
        this.field_J = 2;
    }

    static {
        field_G = 0;
        field_F = "Connection lost. <%0>";
    }
}
