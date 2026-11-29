/*
 * Decompiled by CFR-JS 0.4.0.
 */
public final class TorChallenge extends GameClientBase {
    static IntrusiveDeque field_I;
    static ModalDialogHost field_H;
    static int field_G;
    static int field_E;
    public static boolean field_F;

    public final void init() {
        try {
          this.startWithDefaultSize((byte) 58, 12, "torchallenge");
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "TorChallenge.init()");
        }
    }

    private final void loadGameArtworkAndFonts(int param0) {
        Sprite[] array$0 = null;
        Sprite[] array$1 = null;
        Sprite[] array$2 = null;
        Sprite[] array$3 = null;
        int stackIn_51_0 = 0;
        int stackIn_60_0 = 0;
        int stackIn_89_0 = 0;
        int stackIn_93_0 = 0;
        int stackIn_113_0 = 0;
        int stackIn_115_0 = 0;
        int stackIn_119_0 = 0;
        int stackIn_119_1 = 0;
        int stackIn_134_0 = 0;
        int stackIn_136_0 = 0;
        int stackIn_140_0 = 0;
        int stackIn_140_1 = 0;
        int stackIn_182_0 = 0;
        int stackIn_194_0 = 0;
        int stackIn_206_0 = 0;
        int stackIn_208_0 = 0;
        int stackIn_223_0 = 0;
        int stackIn_235_0 = 0;
        RuntimeException decompiledCaughtException = null;
        Sprite[] var2 = null;
        int var2_int = 0;
        RuntimeException var2_ref = null;
        int var3_int = 0;
        Sprite[] var3 = null;
        Sprite var4_ref_ka = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        int[] var6 = null;
        int var7_int = 0;
        Sprite var7 = null;
        Object var7_ref = null;
        int var8 = 0;
        int var9 = 0;
        int var10_int = 0;
        Sprite var10 = null;
        Sprite var11 = null;
        int var12 = 0;
        var12 = field_F ? 1 : 0;
        try {
          ValidationStatusIcon.loadGameInterfaceFonts(param0 + 101);
          SecondaryNodeDequeIterator.field_e = FullscreenFocusCanvas.loadBitmapFontByArchiveName(SingleChildWidgetContainer.field_C, PasswordValidator.field_q, "", "small_font", false);
          MarkedSliderRenderer.field_o = new Sprite[7];
          MarkedSliderRenderer.field_o[0] = ContactEntry.loadRgbSpriteByName("", "overlay_title", SingleChildWidgetContainer.field_C, TorChallenge.bitwiseXor(param0, 1));
          MarkedSliderRenderer.field_o[1] = ContactEntry.loadRgbSpriteByName("", "overlay_pause", SingleChildWidgetContainer.field_C, 0);
          MarkedSliderRenderer.field_o[2] = ContactEntry.loadRgbSpriteByName("", "overlay_highscores", SingleChildWidgetContainer.field_C, 0);
          MarkedSliderRenderer.field_o[3] = ContactEntry.loadRgbSpriteByName("", "overlay_instructions", SingleChildWidgetContainer.field_C, param0 - 1);
          MarkedSliderRenderer.field_o[4] = ContactEntry.loadRgbSpriteByName("", "overlay_achievements", SingleChildWidgetContainer.field_C, 0);
          MarkedSliderRenderer.field_o[5] = ContactEntry.loadRgbSpriteByName("", "overlay_characters", SingleChildWidgetContainer.field_C, 0);
          MarkedSliderRenderer.field_o[6] = ContactEntry.loadRgbSpriteByName("", "overlay_levels", SingleChildWidgetContainer.field_C, 0);
          AlternateNumericLoginCredentials.field_j = ContactEntry.loadRgbSpriteByName("", "overlay_title_tile", SingleChildWidgetContainer.field_C, param0 ^ 1);
          DebouncedFieldValidator.field_i = ResizableModalDialog.loadTrimmedNineSliceFramesByName("frame", 26, "", SingleChildWidgetContainer.field_C);
          ValidationStatusWidget.field_cb = new Sprite[2][];
          GzipDecoder.field_a = ResizableModalDialog.loadTrimmedNineSliceFramesByName("main_menu_frame", param0 + 123, "", SingleChildWidgetContainer.field_C);
          ValidationStatusWidget.field_cb[0] = GzipDecoder.field_a;
          ValidationStatusWidget.field_cb[1] = SpriteLoader.loadSpriteFramesByName(-127, "char_select_frame_selected", "", SingleChildWidgetContainer.field_C);
          SpriteAndPanelRenderSupport.field_b = ResizableModalDialog.loadTrimmedNineSliceFramesByName("button_frame", 53, "", SingleChildWidgetContainer.field_C);
          DualLinkNodeHashTable.field_k = SpriteLoader.loadSpriteFramesByName(-127, "nav_frame", "", SingleChildWidgetContainer.field_C);
          MarkedSliderRenderer.field_m = SpriteLoader.loadSpriteFramesByName(param0 - 129, "text_frame", "", SingleChildWidgetContainer.field_C);
          MenuFontResources.field_c = SpriteLoader.loadSpriteFramesByName(-127, "seal_list", "", SingleChildWidgetContainer.field_C);
          DisplayNameSelectionPanel.field_M = SpriteLoader.loadSpriteFramesByName(-127, "go_button", "", SingleChildWidgetContainer.field_C);
          AccountRegistrationPanel.field_J = ResizableModalDialog.loadTrimmedNineSliceFramesByName("instructions_frame", 35, "", SingleChildWidgetContainer.field_C);
          SpriteLoader.loadSpriteFramesByName(-127, "char_select_arrows", "", SingleChildWidgetContainer.field_C);
          TextLayoutAndKeySprites.field_d = AssetAndAccountSupport.loadNamedIndexedSpriteFrames(param0 + 52, SingleChildWidgetContainer.field_C, "keys", "");
          EditableTextField.field_V = AssetAndAccountSupport.loadNamedIndexedSpriteFrames(113, SingleChildWidgetContainer.field_C, "keys2", "");
          ArchiveIndex.field_j = SpriteLoader.loadSpriteFramesByName(-128, "achievements_large", "", SingleChildWidgetContainer.field_C);
          var2 = ArchiveIndex.field_j;
          var3_int = 0;
          do {
            if (var3_int >= var2.length) {
              IterableNodeHashTable.padSpriteToFourPixelAlignment((byte) -44, WeightedLruCache.field_b);
              ResourceArchive.field_o = SpriteLoader.loadSpriteFramesByName(-127, "interface_clouds", "", SingleChildWidgetContainer.field_C);
              AchievementSubmission.field_i = SpriteLoader.loadSpriteFramesByName(param0 ^ -127, "interface_border", "", SingleChildWidgetContainer.field_C);
              InteractiveWidget.field_L = SpriteLoader.loadSpriteFramesByName(param0 - 128, "interface_score_health", "", SingleChildWidgetContainer.field_C);
              MarkedSliderRenderer.field_h = SpriteLoader.loadSpriteFramesByName(-127, "interface_lives_remaining", "", SingleChildWidgetContainer.field_C);
              CachedArchiveSource.field_t = SpriteLoader.loadSpriteFramesByName(-128, "interface_lives_heads", "", SingleChildWidgetContainer.field_C);
              ContactAndAchievementSupport.field_p = SpriteLoader.loadSpriteFramesByName(-127, "interface_bo_energy", "", SingleChildWidgetContainer.field_C);
              ArchiveLoadRequirement.field_h = SpriteLoader.loadSpriteFramesByName(param0 - 128, "interface_sais_energy", "", SingleChildWidgetContainer.field_C);
              SpriteAndPanelRenderSupport.field_d = SpriteLoader.loadSpriteFramesByName(-128, "interface_glovepunch_energy", "", SingleChildWidgetContainer.field_C);
              NoticeAndArchiveSupport.field_b = ContactEntry.loadRgbSpriteByName("", "interface_seals", SingleChildWidgetContainer.field_C, 0);
              MusicPatchNode.field_j = ContactEntry.loadRgbSpriteByName("", "interface_sealscollected", SingleChildWidgetContainer.field_C, param0 ^ 1);
              HealthIconAndSpriteBuffers.field_d = SpriteLoader.loadSpriteFramesByName(-128, "interface_health_icon", "", SingleChildWidgetContainer.field_C);
              MenuSelectionInput.field_h = SpriteLoader.loadSpriteFramesByName(param0 - 129, "boss_heads", "", SingleChildWidgetContainer.field_C);
              SectorCacheStore.field_f.bindAsTarget(-63);
              RasterStateAndInterfaceResources.field_f = new Sprite[3][2];
              RasterStateAndInterfaceResources.field_f[0][0] = ContactAndAchievementSupport.field_p[0];
              RasterStateAndInterfaceResources.field_f[0][1] = ContactAndAchievementSupport.field_p[1];
              RasterStateAndInterfaceResources.field_f[1][0] = ArchiveLoadRequirement.field_h[0];
              RasterStateAndInterfaceResources.field_f[1][1] = ArchiveLoadRequirement.field_h[1];
              RasterStateAndInterfaceResources.field_f[2][0] = SpriteAndPanelRenderSupport.field_d[0];
              RasterStateAndInterfaceResources.field_f[2][1] = SpriteAndPanelRenderSupport.field_d[1];
              ValidationStatusWidget.field_Y = ContactEntry.loadRgbSpriteByName("", "menu_slider", SingleChildWidgetContainer.field_C, 0);
              ProgressMessageDialog.field_xb = DiskCacheWorker.loadNamedIndexedSprite(SingleChildWidgetContainer.field_C, "", (byte) -127, "intro4_bg");
              ClientClockAndInterfaceSupport.tintGrayscalePaletteEntries(ProgressMessageDialog.field_xb, false, MatchingFieldValidator.field_m[3][0]);
              break;
            }
            var4_ref_ka = var2[var3_int];
            IterableNodeHashTable.padSpriteToFourPixelAlignment((byte) -44, var4_ref_ka);
            var3_int++;
          } while (var12 == 0);
          var2_int = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var2_int >= 5))) {
            array$0 = new Sprite[MidiNoteMask.field_l[var2_int]];
            AccountServiceResult.field_h[var2_int] = array$0;
            var3_int = var2_int;
            stackIn_51_0 = var3_int;
            if (var12 == 0) {
              regionExit1: {
                regionExit2: {
                  regionExit3: {
                    regionExit4: {
                      if (stackIn_51_0 == 0) {
                        AccountServiceResult.field_h[var2_int][0] = ContactEntry.loadRgbSpriteByName("", "intro1", SingleChildWidgetContainer.field_C, 0);
                        break regionExit1;
                      } else if (var3_int != 1) {
                        switch (var3_int) {
                          case 2:
                            break regionExit4;
                          case 3:
                            break regionExit3;
                          case 4:
                            break regionExit2;
                          default:
                            break regionExit1;
                        }
                      }
                      AccountServiceResult.field_h[var2_int][0] = ContactEntry.loadRgbSpriteByName("", "intro2", SingleChildWidgetContainer.field_C, param0 - 1);
                      break regionExit1;
                    }
                    AccountServiceResult.field_h[var2_int][0] = ContactEntry.loadRgbSpriteByName("", "intro3", SingleChildWidgetContainer.field_C, param0 - 1);
                    break regionExit1;
                  }
                  AccountServiceResult.field_h[var2_int][0] = null;
                  AccountServiceResult.field_h[var2_int][1] = ContactEntry.loadRgbSpriteByName("", "intro4_enemies", SingleChildWidgetContainer.field_C, 0);
                  break regionExit1;
                }
                AccountServiceResult.field_h[var2_int][0] = ContactEntry.loadRgbSpriteByName("", "intro5", SingleChildWidgetContainer.field_C, 0);
              }
              var2_int++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            AccountServiceResult.field_h[3][0] = ProgressMessageDialog.field_xb.toRgbSprite();
            ProgressMessageDialog.field_xb = null;
            AsyncUrlDownload.field_m = new Sprite[4];
            AsyncUrlDownload.field_m[0] = null;
            InterfaceAndGamePacketState.field_c = DiskCacheWorker.loadNamedIndexedSprite(SingleChildWidgetContainer.field_C, "", (byte) -116, "game_start_bg");
            AsyncUrlDownload.field_m[1] = ContactEntry.loadRgbSpriteByName("", "game_start_henhui", SingleChildWidgetContainer.field_C, 0);
            AsyncUrlDownload.field_m[2] = ContactEntry.loadRgbSpriteByName("", "game_start_ziren", SingleChildWidgetContainer.field_C, 0);
            AsyncUrlDownload.field_m[3] = ContactEntry.loadRgbSpriteByName("", "game_start_damen", SingleChildWidgetContainer.field_C, 0);
            SavedGameLoadRequest.field_p = new Sprite[2];
            SavedGameLoadRequest.field_p[0] = ContactEntry.loadRgbSpriteByName("", "level_start_heads", SingleChildWidgetContainer.field_C, param0 - 1);
            SavedGameLoadRequest.field_p[1] = ContactEntry.loadRgbSpriteByName("", "level_start_tower_1", SingleChildWidgetContainer.field_C, 0);
            EmailAndAppletSupport.field_f = new Sprite[4];
            EmailAndAppletSupport.field_f[0] = null;
            FullscreenFocusCanvas.field_e = DiskCacheWorker.loadNamedIndexedSprite(SingleChildWidgetContainer.field_C, "", (byte) -115, "level_start_boss_bg");
            ClientClockAndInterfaceSupport.tintGrayscalePaletteEntries(FullscreenFocusCanvas.field_e, false, 15245826);
            EmailAndAppletSupport.field_f[1] = ContactEntry.loadRgbSpriteByName("", "level_start_boss_1", SingleChildWidgetContainer.field_C, param0 - 1);
            EmailAndAppletSupport.field_f[2] = ContactEntry.loadRgbSpriteByName("", "level_start_boss_2", SingleChildWidgetContainer.field_C, 0);
            EmailAndAppletSupport.field_f[3] = ContactEntry.loadRgbSpriteByName("", "level_start_boss_3", SingleChildWidgetContainer.field_C, 0);
            Bzip2State.field_w = new Sprite[4];
            Bzip2State.field_w[0] = null;
            WeightedCacheEntry.field_t = DiskCacheWorker.loadNamedIndexedSprite(SingleChildWidgetContainer.field_C, "", (byte) -128, "game_over_scene_bg");
            ClientClockAndInterfaceSupport.tintGrayscalePaletteEntries(WeightedCacheEntry.field_t, false, 6831816);
            Bzip2State.field_w[1] = ContactEntry.loadRgbSpriteByName("", "game_over_scene_henhui", SingleChildWidgetContainer.field_C, 0);
            Bzip2State.field_w[2] = ContactEntry.loadRgbSpriteByName("", "game_over_scene_ziren", SingleChildWidgetContainer.field_C, param0 - 1);
            Bzip2State.field_w[3] = ContactEntry.loadRgbSpriteByName("", "game_over_scene_damen", SingleChildWidgetContainer.field_C, 0);
            BenefitsAndVictoryAssets.field_a = new Sprite[5];
            BenefitsAndVictoryAssets.field_a[0] = null;
            HealthIconAndSpriteBuffers.field_b = InterfaceAndGamePacketState.field_c.copy();
            ClientClockAndInterfaceSupport.tintGrayscalePaletteEntries(InterfaceAndGamePacketState.field_c, false, 15245826);
            ClientClockAndInterfaceSupport.tintGrayscalePaletteEntries(HealthIconAndSpriteBuffers.field_b, false, 6831816);
            BenefitsAndVictoryAssets.field_a[1] = ContactEntry.loadRgbSpriteByName("", "game_win_1_henhui", SingleChildWidgetContainer.field_C, 0);
            BenefitsAndVictoryAssets.field_a[2] = ContactEntry.loadRgbSpriteByName("", "game_win_1_ziren", SingleChildWidgetContainer.field_C, 0);
            BenefitsAndVictoryAssets.field_a[3] = ContactEntry.loadRgbSpriteByName("", "game_win_1_damen", SingleChildWidgetContainer.field_C, 0);
            BenefitsAndVictoryAssets.field_a[4] = ContactEntry.loadRgbSpriteByName("", "game_win_1_stars", SingleChildWidgetContainer.field_C, 0);
            ProgressDialog.field_eb = SpriteLoader.loadSpriteFramesByName(-127, "status_messages", "", SingleChildWidgetContainer.field_C);
            var2_int = ProgressDialog.field_eb.length;
            stackIn_51_0 = 0;
          }
          var3_int = stackIn_51_0;
          do {
            if (var2_int <= var3_int) {
              ImageProducerRasterBuffer.field_m = SpriteLoader.loadSpriteFramesByName(param0 - 129, "rocket_trail", "", SingleChildWidgetContainer.field_C);
              PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 49, ImageProducerRasterBuffer.field_m);
              TowerSoundAndEffectState.field_f = SpriteLoader.loadSpriteFramesByName(-127, "dust_cloud", "", SingleChildWidgetContainer.field_C);
              PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 45, TowerSoundAndEffectState.field_f);
              AudioVolumeControls.field_b = SpriteLoader.loadSpriteFramesByName(param0 - 128, "monk1", "", SingleChildWidgetContainer.field_C);
              PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 87, AudioVolumeControls.field_b);
              ArchiveIndex.field_a = SpriteLoader.loadSpriteFramesByName(param0 - 128, "monk2", "", SingleChildWidgetContainer.field_C);
              PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 81, ArchiveIndex.field_a);
              RasterBuffer.field_d = SpriteLoader.loadSpriteFramesByName(param0 - 128, "monk3", "", SingleChildWidgetContainer.field_C);
              PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 23, RasterBuffer.field_d);
              CheckboxWidget.field_T = SpriteLoader.loadSpriteFramesByName(param0 ^ -127, "monk1_swooshes", "", SingleChildWidgetContainer.field_C);
              PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 57, CheckboxWidget.field_T);
              TowerAndMenuAssets.field_d = SpriteLoader.loadSpriteFramesByName(-127, "monk2_swooshes", "", SingleChildWidgetContainer.field_C);
              PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 16, TowerAndMenuAssets.field_d);
              TowerWallArtwork.field_b = SpriteLoader.loadSpriteFramesByName(-127, "boss1", "", SingleChildWidgetContainer.field_C);
              PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 64, TowerWallArtwork.field_b);
              AccountAndRankingSupport.field_i = SpriteLoader.loadSpriteFramesByName(-127, "boss1_attacks", "", SingleChildWidgetContainer.field_C);
              PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 33, AccountAndRankingSupport.field_i);
              EmailAndAppletSupport.field_c = SpriteLoader.loadSpriteFramesByName(-127, "boss2", "", SingleChildWidgetContainer.field_C);
              PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 72, EmailAndAppletSupport.field_c);
              MidiNoteMask.field_n = SpriteLoader.loadSpriteFramesByName(-127, "boss2_attacks", "", SingleChildWidgetContainer.field_C);
              PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 109, MidiNoteMask.field_n);
              AlphaWidgetContainer.field_F = SpriteLoader.loadSpriteFramesByName(-127, "boss3", "", SingleChildWidgetContainer.field_C);
              PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 126, AlphaWidgetContainer.field_F);
              FrameTimingAndBossAssets.field_a = SpriteLoader.loadSpriteFramesByName(-128, "boss3_attacks", "", SingleChildWidgetContainer.field_C);
              PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 14, FrameTimingAndBossAssets.field_a);
              ModalDialogHost.field_I = new Sprite[3][][];
              break;
            }
            ProgressDialog.field_eb[var3_int].normalizeCanvas();
            var3_int++;
          } while (var12 == 0);
          var6_int = 0;
          while (true) {
            stackIn_60_0 = -4;
            if (stackIn_60_0 < ~var6_int) {
              var5 = LocalizedClientText.field_g[var6_int][1];
              var4 = LocalizedClientText.field_g[var6_int][0];
              ModalDialogHost.field_I[var6_int] = new Sprite[var4][var5];
              if (var12 == 0) {
                boolean decompiledFrameRemainder4 = true;
                if (var6_int != 0) {
                  if (1 != var6_int) {
                    decompiledFrameRemainder4 = (2 == var6_int);
                    if (decompiledFrameRemainder4) {
                      var3 = SpriteLoader.loadSpriteFramesByName(-127, "boss3_swooshes", "", SingleChildWidgetContainer.field_C);
                    }
                  } else {
                    var3 = SpriteLoader.loadSpriteFramesByName(-128, "boss2_swooshes", "", SingleChildWidgetContainer.field_C);
                  }
                } else {
                  var3 = SpriteLoader.loadSpriteFramesByName(-128, "boss1_swooshes", "", SingleChildWidgetContainer.field_C);
                }
                if (decompiledFrameRemainder4) {
                  PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 4, var3);
                  var7_int = 0;
                  while (var7_int < var4) {
                    stackIn_60_0 = 0;
                    var8 = stackIn_60_0;
                    while (var5 > var8) {
                      ModalDialogHost.field_I[var6_int][var7_int][var8] = var3[var5 * var7_int + var8];
                      var8++;
                    }
                    var7_int++;
                  }
                }
                var6_int++;
                continue;
              }
            } else {
              EditableTextField.field_O = ContactEntry.loadRgbSpriteByName("", "spear", SingleChildWidgetContainer.field_C, 0);
            }
            var3 = null;
            this.loadEnemyAnimationFrames(true);
            var6_int = 0;
            while (true) {
              stackIn_89_0 = 3;
              boolean decompiledFrameRemainder3 = true;
              if (stackIn_89_0 > var6_int) {
                stackIn_113_0 = 0;
                decompiledFrameRemainder3 = (var12 == 0);
                if (decompiledFrameRemainder3) {
                  var7_int = stackIn_113_0;
                  while (true) {
                    stackIn_93_0 = 20;
                    if (stackIn_93_0 > var7_int) {
                      array$1 = new Sprite[NetworkArchiveRequest.field_x[var7_int][var6_int]];
                      LoadingDialogAndSpriteEffects.field_c[var7_int][var6_int] = array$1;
                      stackIn_89_0 = 0;
                      var8 = stackIn_89_0;
                      while (NetworkArchiveRequest.field_x[var7_int][var6_int] > var8) {
                        stackIn_93_0 = var6_int;
                        if (stackIn_93_0 == 0) {
                          LoadingDialogAndSpriteEffects.field_c[var7_int][var6_int][var8] = AudioVolumeControls.field_b[var8 + var7_int * 6];
                        }
                        if (var6_int == 1) {
                          LoadingDialogAndSpriteEffects.field_c[var7_int][var6_int][var8] = ArchiveIndex.field_a[var8 + 6 * var7_int];
                        }
                        if (2 == var6_int) {
                          LoadingDialogAndSpriteEffects.field_c[var7_int][var6_int][var8] = RasterBuffer.field_d[var8 + 6 * var7_int];
                        }
                        var8++;
                      }
                      var7_int++;
                      continue;
                    }
                    break;
                  }
                  var6_int++;
                  continue;
                }
              }
              if (decompiledFrameRemainder3) {
                AudioVolumeControls.field_b = null;
                RasterBuffer.field_d = null;
                ArchiveIndex.field_a = null;
                stackIn_113_0 = 0;
              }
              var6_int = stackIn_113_0;
              while (true) {
                stackIn_115_0 = var6_int;
                boolean decompiledFrameRemainder2 = true;
                if (stackIn_115_0 < 2) {
                  stackIn_134_0 = 0;
                  decompiledFrameRemainder2 = (var12 == 0);
                  if (decompiledFrameRemainder2) {
                    var7_int = stackIn_134_0;
                    while (true) {
                      stackIn_119_0 = ~var7_int;
                      stackIn_119_1 = -21;
                      if (stackIn_119_0 > stackIn_119_1) {
                        array$2 = new Sprite[NetworkArchiveRequest.field_x[var7_int][var6_int]];
                        PacketBuffer.field_o[var7_int][var6_int] = array$2;
                        stackIn_115_0 = 0;
                        var8 = stackIn_115_0;
                        while (var8 < NetworkArchiveRequest.field_x[var7_int][var6_int]) {
                          stackIn_119_0 = 0;
                          stackIn_119_1 = var6_int;
                          if (stackIn_119_0 == stackIn_119_1) {
                            PacketBuffer.field_o[var7_int][var6_int][var8] = CheckboxWidget.field_T[var8 + 6 * var7_int];
                          }
                          if (1 == var6_int) {
                            PacketBuffer.field_o[var7_int][var6_int][var8] = TowerAndMenuAssets.field_d[var8 + 6 * var7_int];
                          }
                          var8++;
                        }
                        var7_int++;
                        continue;
                      }
                      break;
                    }
                    var6_int++;
                    continue;
                  }
                }
                if (decompiledFrameRemainder2) {
                  TowerAndMenuAssets.field_d = null;
                  CheckboxWidget.field_T = null;
                  SecondaryNodeDeque.field_a[0] = SpriteLoader.loadSpriteFramesByName(-127, "henhui_puff", "", SingleChildWidgetContainer.field_C);
                  SecondaryNodeDeque.field_a[1] = SpriteLoader.loadSpriteFramesByName(param0 - 129, "ziren_puff", "", SingleChildWidgetContainer.field_C);
                  SecondaryNodeDeque.field_a[2] = SpriteLoader.loadSpriteFramesByName(-128, "damen_puff", "", SingleChildWidgetContainer.field_C);
                  TowerSceneRenderer.field_b[0][0] = ContactEntry.loadRgbSpriteByName("", "damen_vert_swipe", SingleChildWidgetContainer.field_C, param0 - 1);
                  TowerSceneRenderer.field_b[0][1] = TowerSceneRenderer.field_b[0][0].copyMirroredHorizontally();
                  TowerSceneRenderer.field_b[1][0] = ContactEntry.loadRgbSpriteByName("", "damen_angled_swipe", SingleChildWidgetContainer.field_C, 0);
                  TowerSceneRenderer.field_b[1][1] = TowerSceneRenderer.field_b[1][0].copyMirroredHorizontally();
                  stackIn_134_0 = 0;
                }
                var6_int = stackIn_134_0;
                while (true) {
                  stackIn_136_0 = var6_int;
                  boolean decompiledFrameRemainder1 = true;
                  if (stackIn_136_0 < 3) {
                    stackIn_182_0 = 0;
                    decompiledFrameRemainder1 = (var12 == 0);
                    if (decompiledFrameRemainder1) {
                      var7_int = stackIn_182_0;
                      while (true) {
                        stackIn_140_0 = var7_int;
                        stackIn_140_1 = 16;
                        if (stackIn_140_0 < stackIn_140_1) {
                          array$3 = new Sprite[EmailLoginCredentials.field_h[var7_int][var6_int]];
                          RadialSelectorRenderer.field_i[var7_int][var6_int] = array$3;
                          stackIn_136_0 = 0;
                          var8 = stackIn_136_0;
                          while (var8 < EmailLoginCredentials.field_h[var7_int][var6_int]) {
                            stackIn_140_0 = 0;
                            stackIn_140_1 = var6_int;
                            if (stackIn_140_0 == stackIn_140_1) {
                              if (8 > var7_int) {
                                RadialSelectorRenderer.field_i[var7_int][var6_int][var8] = TowerWallArtwork.field_b[var7_int * 8 + var8];
                              } else {
                                RadialSelectorRenderer.field_i[var7_int][var6_int][var8] = AccountAndRankingSupport.field_i[var7_int * 8 - 64 + var8];
                              }
                            } else if (1 != var6_int) {
                              if (var6_int == 2) {
                                if (var7_int < 8) {
                                  RadialSelectorRenderer.field_i[var7_int][var6_int][var8] = AlphaWidgetContainer.field_F[var8 + var7_int * 8];
                                } else {
                                  RadialSelectorRenderer.field_i[var7_int][var6_int][var8] = FrameTimingAndBossAssets.field_a[var8 + var7_int * 8 - 64];
                                }
                              }
                            } else if (var7_int < 8) {
                              RadialSelectorRenderer.field_i[var7_int][var6_int][var8] = EmailAndAppletSupport.field_c[var8 + 8 * var7_int];
                            } else {
                              RadialSelectorRenderer.field_i[var7_int][var6_int][var8] = MidiNoteMask.field_n[8 * (-8 + var7_int) + var8];
                            }
                            var8++;
                          }
                          var7_int++;
                          continue;
                        }
                        break;
                      }
                      var6_int++;
                      continue;
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    TourAndOverlayState.field_a = SpriteLoader.loadSpriteFramesByName(param0 - 129, "tour_icon", "", SingleChildWidgetContainer.field_C);
                    PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 21, TourAndOverlayState.field_a);
                    IntHashTable.field_d = SpriteLoader.loadSpriteFramesByName(-127, "coins", "", SingleChildWidgetContainer.field_C);
                    PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 103, IntHashTable.field_d);
                    MenuAndAccountSupport.field_f = SpriteLoader.loadSpriteFramesByName(-127, "tour_wall", "", SingleChildWidgetContainer.field_C);
                    SingleChildWidgetContainer.field_D = SpriteLoader.loadSpriteFramesByName(param0 ^ -127, "tour_wall2", "", SingleChildWidgetContainer.field_C);
                    TowerWallArtwork.field_a = SpriteLoader.loadSpriteFramesByName(-128, "tour_wall3", "", SingleChildWidgetContainer.field_C);
                    stackIn_182_0 = 0;
                  }
                  var6_int = stackIn_182_0;
                  scanLoop5: while (true) {
                    if (6 > var6_int) {
                      stackIn_194_0 = 0;
                      if (var12 != 0) {
                        break scanLoop5;
                      }
                      var7_int = stackIn_194_0;
                      while (var7_int < 2) {
                        AsyncUrlDownload.field_e[var6_int][var7_int] = new Sprite(SingleChildWidgetContainer.field_D[0].storedWidth, SingleChildWidgetContainer.field_D[0].storedHeight);
                        var7_int++;
                      }
                      var6_int++;
                      continue;
                    }
                    stackIn_194_0 = 0;
                    break;
                  }
                  var6_int = stackIn_194_0;
                  scanLoop6: while (true) {
                    if (var6_int < 2) {
                      stackIn_206_0 = 0;
                      if (var12 != 0) {
                        break scanLoop6;
                      }
                      var7_int = stackIn_206_0;
                      while (var7_int < 2) {
                        StrongCacheEntry.field_v[var6_int][var7_int] = new Sprite(TowerWallArtwork.field_a[0].storedWidth, TowerWallArtwork.field_a[0].storedHeight);
                        var7_int++;
                      }
                      var6_int++;
                      continue;
                    }
                    stackIn_206_0 = 0;
                    break;
                  }
                  var6_int = stackIn_206_0;
                  while (true) {
                    stackIn_208_0 = ~var6_int;
                    boolean decompiledFrameRemainder0 = true;
                    if (stackIn_208_0 > -5) {
                      stackIn_223_0 = 0;
                      decompiledFrameRemainder0 = (var12 == 0);
                      if (decompiledFrameRemainder0) {
                        var7_int = stackIn_223_0;
                        while (2 > var7_int) {
                          stackIn_208_0 = 0;
                          var8 = stackIn_208_0;
                          while (var8 < 2) {
                            QuickChatPhraseArchive.field_d[var6_int][var7_int][var8] = new Sprite(MenuAndAccountSupport.field_f[TowerEntityAndLevelState.field_e * 6 + var8].storedWidth, MenuAndAccountSupport.field_f[var8 + 6 * TowerEntityAndLevelState.field_e].storedHeight);
                            var8++;
                          }
                          var7_int++;
                        }
                        var6_int++;
                        continue;
                      }
                    }
                    if (decompiledFrameRemainder0) {
                      DequeWidgetContainer.field_C = SpriteLoader.loadSpriteFramesByName(param0 - 129, "doors", "", SingleChildWidgetContainer.field_C);
                      PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 82, DequeWidgetContainer.field_C);
                      stackIn_223_0 = 8;
                    }
                    var6 = new int[stackIn_223_0];
                    var8 = 90;
                    var7 = new Sprite(var8, var8);
                    WeightedLruCache.field_g = new Sprite(DequeWidgetContainer.field_C[0].fullWidth, DequeWidgetContainer.field_C[0].fullHeight);
                    LevelSelectionAndSoundState.field_c = new Sprite(DequeWidgetContainer.field_C[0].fullWidth, DequeWidgetContainer.field_C[0].fullHeight);
                    SpriteRasterEffects.buildDoorwayShadingSprite(33, 30, 68, 90, 34, 45, WeightedLruCache.field_g, var7, var6);
                    var6 = null;
                    var7_ref = null;
                    WeightedLruCache.field_g.trimTransparentBorders();
                    LoadingDialogAndSpriteEffects.field_b = ContactEntry.loadRgbSpriteByName("", "door_sign", SingleChildWidgetContainer.field_C, 0);
                    LoadingDialogAndSpriteEffects.field_b.trimTransparentBorders();
                    ModalDialogHost.field_F = new Sprite(DequeWidgetContainer.field_C[0].fullWidth, DequeWidgetContainer.field_C[0].fullHeight);
                    ModalDialogHost.field_F.bindAsRenderTarget();
                    SoftwareRasterizer.fillRectangle(33, 30, 68, 90, param0);
                    DequeWidgetContainer.field_C[1].drawTransparent(0, 0);
                    SectorCacheStore.field_f.bindAsTarget(101);
                    TooltipAndWidgetTheme.field_c = new Sprite[4][9];
                    var9 = 0;
                    scanLoop7: while (true) {
                      if (var9 < 4) {
                        stackIn_235_0 = 0;
                        if (var12 != 0) {
                          break scanLoop7;
                        }
                        var10_int = stackIn_235_0;
                        while (9 > var10_int) {
                          TooltipAndWidgetTheme.field_c[var9][var10_int] = IntHashTable.field_d[var10_int + var9 * 9];
                          var10_int++;
                        }
                        var9++;
                        continue;
                      }
                      IntHashTable.field_d = null;
                      ResourceArchive.field_h = SpriteLoader.loadSpriteFramesByName(param0 - 128, "clouds", "", SingleChildWidgetContainer.field_C);
                      PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 86, ResourceArchive.field_h);
                      var9 = ArchiveIndex.field_x.field_x + ArchiveIndex.field_x.field_K;
                      RankingBufferAndRotationSupport.field_b = new Sprite(var9, var9);
                      RankingBufferAndRotationSupport.field_b.bindAsRenderTarget();
                      DefaultTextWidgetRenderer.field_f.drawDownscaledAreaAveraged(0, 0, var9, var9);
                      DefaultTextWidgetRenderer.field_f = null;
                      SectorCacheStore.field_f.bindAsTarget(105);
                      stackIn_235_0 = 12476;
                      break;
                    }
                    LocalizedClientText.loadMembershipAppletSettings(AppletAndFullscreenState.getActiveApplet(stackIn_235_0), 0, 80, false, EmailFormatValidator.field_p, 255);
                    var10 = ContactEntry.loadRgbSpriteByName("", "mb_frames", SingleChildWidgetContainer.field_C, param0 ^ 1);
                    EmailAndAppletSupport.setMembershipFrameAndCaption(13267, MusicPatchNode.field_E, var10);
                    IntrusiveDequeCursor.setMembershipLogoSprite(ContactEntry.loadRgbSpriteByName("", "mb_logo", SingleChildWidgetContainer.field_C, 0), 2);
                    IsaacPacketBuffer.setMembershipSlideshowSprites(-99, SpriteLoader.loadSpriteFramesByName(-127, "mb_sshots", "", SingleChildWidgetContainer.field_C));
                    var11 = ContactEntry.loadRgbSpriteByName("", "mb_pricing_bg", SingleChildWidgetContainer.field_C, 0);
                    CheckboxWidget.configureMembershipPricingLayout(10, param0 ^ 100, 10, 30, 80, 1500, 80, 10, var11);
                    return;
                  }
                }
              }
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2_ref), "TorChallenge.B(" + param0 + ')');
        }
    }

    static int bitwiseXor(int param0, int param1) {
        int stackIn_1_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          stackIn_1_0 = param0 ^ param1;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "TorChallenge.E(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearClientDialogAndQueueStatics(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0 != 1) {
            TorChallenge.pollAccountCreationWithTextInputs((String) null, false, -43, -1, (String) null, (String) null, 18);
          }
          field_I = null;
          field_H = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "TorChallenge.L(" + param0 + ')');
        }
    }

    final void drawFrame(int param0) {
        boolean stackIn_82_0 = false;
        RuntimeException decompiledCaughtException = null;
        java.awt.Canvas var2 = null;
        RuntimeException var2_ref = null;
        Sprite var3_ref_ka = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Sprite var3_ref_kaLifetime1;
        int var4Lifetime1;
        var5 = field_F ? 1 : 0;
        try {
          var2 = MusicPatchEnvelope.getActiveCanvas(102);
          if (CheckboxWidget.shouldDrawStartupScreen((byte) 57)) {
            DisplayNameSelectionPanel.drawStartupScreen(var2, param0 - 7783, MarkedSliderRenderer.isGameCanvasFocusedOrFullscreen((byte) -40));
            return;
          }
          if (!SavedGameLoadRequest.field_o) {
            EmailFormatValidator.drawLoadingOverlayToCanvas(-20895, var2);
            return;
          }
          if (!SavedProgressAndConnectionStatus.isSavedProgressReady((byte) 103)) {
            AssetAndAccountSupport.setLoadingProgress(ProgressMessageDialog.field_qb, (byte) -125, 100.0f);
            EmailFormatValidator.drawLoadingOverlayToCanvas(-20895, var2);
            return;
          }
          boolean decompiledFrameRemainder0 = true;
          if (~DefaultTextWidgetRenderer.field_o != ~PcmOutputWorker.activeScreenId) {
            if (16 <= AmbientSoundController.field_e) {
              if (-1 != PcmOutputWorker.activeScreenId) {
                GameApplet.screens[PcmOutputWorker.activeScreenId].drawGameScreen(param0 ^ 1014663489);
                if (var5 != 0) {
                  HighscoreSubmission.field_m.drawLevelFrame(param0 ^ 7856);
                }
              } else {
                HighscoreSubmission.field_m.drawLevelFrame(param0 ^ 7856);
              }
              var3_ref_ka = new Sprite(1, 1);
              var3_ref_ka.pixels = SoftwareRasterizer.pixels;
              var3_ref_ka.fullWidth = SoftwareRasterizer.width;
              var3_ref_ka.storedWidth = SoftwareRasterizer.width;
              var3_ref_ka.fullHeight = SoftwareRasterizer.height;
              var3_ref_ka.storedHeight = SoftwareRasterizer.height;
              var4 = 256 * (AmbientSoundController.field_e + 1 - 16) / 16;
              var3_ref_ka.drawTransparentWithIntensity(0, 0, var4);
              decompiledFrameRemainder0 = (var5 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (DefaultTextWidgetRenderer.field_o != -1) {
                GameApplet.screens[DefaultTextWidgetRenderer.field_o].drawGameScreen(param0 ^ 1014663489);
                if (var5 != 0) {
                  HighscoreSubmission.field_m.drawLevelFrame(48);
                }
              } else {
                HighscoreSubmission.field_m.drawLevelFrame(48);
              }
              var3_ref_kaLifetime1 = new Sprite(1, 1);
              var3_ref_kaLifetime1.fullWidth = SoftwareRasterizer.width;
              var3_ref_kaLifetime1.storedWidth = SoftwareRasterizer.width;
              var3_ref_kaLifetime1.pixels = SoftwareRasterizer.pixels;
              var3_ref_kaLifetime1.fullHeight = SoftwareRasterizer.height;
              var3_ref_kaLifetime1.storedHeight = SoftwareRasterizer.height;
              var4Lifetime1 = (-(255 * AmbientSoundController.field_e) + 3825) / 15;
              var3_ref_kaLifetime1.drawTransparentWithIntensity(0, 0, var4Lifetime1);
              decompiledFrameRemainder0 = (var5 != 0);
            }
          }
          if (decompiledFrameRemainder0) {
            if (-1 == DefaultTextWidgetRenderer.field_o) {
              HighscoreSubmission.field_m.drawLevelFrame(48);
              decompiledFrameRemainder0 = (var5 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (DefaultTextWidgetRenderer.field_o == 8 ||
                9 == DefaultTextWidgetRenderer.field_o) {
                GameApplet.screens[8].drawGameScreen(1014667201);
                GameApplet.screens[9].drawGameScreen(1014667201);
                if (var5 != 0) {
                  if (DefaultTextWidgetRenderer.field_o != 10 &&
                    11 != DefaultTextWidgetRenderer.field_o) {
                    GameApplet.screens[DefaultTextWidgetRenderer.field_o].drawGameScreen(1014667201);
                    GameApplet.screens[10].drawGameScreen(1014667201);
                    GameApplet.screens[11].drawGameScreen(param0 + 1014659393);
                  } else {
                    GameApplet.screens[10].drawGameScreen(1014667201);
                    GameApplet.screens[11].drawGameScreen(param0 + 1014659393);
                  }
                }
              } else {
                boolean decompiledSharedTail0 = (DefaultTextWidgetRenderer.field_o == 10 ||
                  11 == DefaultTextWidgetRenderer.field_o);
                if (!decompiledSharedTail0) {
                  GameApplet.screens[DefaultTextWidgetRenderer.field_o].drawGameScreen(1014667201);
                  decompiledSharedTail0 = (var5 != 0);
                }
                if (decompiledSharedTail0) {
                  GameApplet.screens[10].drawGameScreen(1014667201);
                  GameApplet.screens[11].drawGameScreen(param0 + 1014659393);
                }
              }
            }
          }
          if (param0 != 7808) {
            field_G = -107;
          }
          if (ChecksumAndOverlayState.isGameOverlayActive(0)) {
            SoftwareRasterizer.darkenRectangleHalf(0, 0, SoftwareRasterizer.width, SoftwareRasterizer.height);
            ModalDialogHost.drawNoticeWithFrameSprites(true, DebouncedFieldValidator.field_i, DebouncedFieldValidator.field_i[0].storedHeight + 16, 16 + DebouncedFieldValidator.field_i[0].storedWidth);
          }
          if (DiskCacheWorker.field_b != 0) {
            var3 = 256 * AmbientSoundController.field_e / 32;
            if (0 < var3) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.width, SoftwareRasterizer.height, 0, var3);
            }
          }
          if (DelayedGamePacket.scheduleReconnectAndCheckState(1)) {
            if (null == AppletAndFullscreenState.field_d) {
              stackIn_82_0 = GrowableIntArray.field_d;
            } else {
              stackIn_82_0 = true;
            }
            ContactEntry.drawReconnectOverlay(stackIn_82_0, 0);
          }
          IntrusiveDequeCursor.drawRasterToCanvas(0, 0, var2, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2_ref), "TorChallenge.C(" + param0 + ')');
        }
    }

    final void initializeGame(int param0) {
        RuntimeException runtimeException = null;
        MidiPcmStream var2 = null;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = field_F ? 1 : 0;
        try {
          this.initializeFramework(false, 11, 2, 3, false, 0, 1, 39);
          var2 = new MidiPcmStream();
          var2.setChannelProgram(128, -122, 9);
          MidiPcmStream.initializeMidiAudioOutput(22050, 16239, ArchiveRequest.field_u, true, (java.awt.Component) ((Object) LabeledWidgetContainer.field_P), var2);
          TextLayout.field_f = 1;
          AccountInputValue.field_f = 0;
          HuffmanAndNoticeSupport.field_d = 0;
          this.configureGamePacketHandlers(true, true, true, true, false);
          if (param0 > -62) {
            return;
          }
          var3 = 0;
          while (var3 < 3) {
            DualLinkNodeDeque.field_f[var3] = new int[1];
            var3++;
            if (var4 != 0) {
              return;
            }
          }
          DisplayMode.resetGameFeatureFlags((byte) 124);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "TorChallenge.H(" + param0 + ')');
        }
    }

    final static void drawTowerWallJunction(int param0, int param1, int param2, boolean param3, int param4, int param5, int param6, int param7) {
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        var16 = field_F ? 1 : 0;
        try {
          var8_int = SocketConnector.field_l[param5][param6][1][0];
          var9 = SocketConnector.field_l[param5][param6][1][1];
          var10 = SocketConnector.field_l[param5][param6][2][0];
          var11 = SocketConnector.field_l[param5][param6][2][1];
          var12 = ArchiveNetworkClient.field_a[param5][param6];
          if (param3) {
            TorChallenge.clearClientDialogAndQueueStatics(123);
          }
          SoftwareRasterizer.saveClip(HighscoreQuery.field_y);
          var13 = 64;
          SoftwareRasterizer.intersectClip(var8_int, param1, var9, param4);
          var14 = var12 - 1;
          if (var14 < 0) {
            var14 += 64;
          }
          var15 = var12 + 1;
          if (64 <= var15) {
            var15 -= 64;
          }
          if (0 == param7 &&
            (64 & SingleChildWidgetContainer.field_E[var14][param2]) > 0) {
            SoftwareRasterizer.setClip(var10, param1, var9, param4);
            StrongCacheEntry.field_v[1][param6].drawOpaque(var10, param1);
            SoftwareRasterizer.restoreClip(HighscoreQuery.field_y);
            if (var16 == 0) {
              return;
            }
          }
          if (param7 != 0) {
            if (param7 == 1 &&
              0 < (64 & SingleChildWidgetContainer.field_E[var15][param2])) {
              SoftwareRasterizer.setClip(var8_int, param1, var11, param4);
              StrongCacheEntry.field_v[1][param6].drawOpaque(var8_int, param1);
              SoftwareRasterizer.restoreClip(HighscoreQuery.field_y);
              if (var16 == 0) {
                return;
              }
            }
            SoftwareRasterizer.fillRectangle(var11, param1, -var11 + var9, var13, 0);
            SoftwareRasterizer.intersectClip(var8_int, param1, var11, param4);
            StrongCacheEntry.field_v[0][param6].drawOpaque(var8_int, param1);
            SoftwareRasterizer.restoreClip(HighscoreQuery.field_y);
            if (var16 == 0) {
              return;
            }
          }
          SoftwareRasterizer.fillRectangle(var8_int, param1, var10 - var8_int, var13, 0);
          SoftwareRasterizer.intersectClip(var10, param1, var9, param4);
          StrongCacheEntry.field_v[0][param6].drawOpaque(var10, param1);
          SoftwareRasterizer.restoreClip(HighscoreQuery.field_y);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var8), "TorChallenge.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    private final void loadRunnerAnimationFrames(int param0, boolean param1) {
        int stackIn_4_0 = 0;
        int stackIn_22_0 = 0;
        RuntimeException decompiledCaughtException = null;
        Sprite[] var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        Sprite[] var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        var15 = field_F ? 1 : 0;
        try {
          boolean decompiledFrameCompleted0 = true;
          if (param1) {
            var3 = SpriteLoader.loadSpriteFramesByName(-128, "skeleton_runner", "", SingleChildWidgetContainer.field_C);
            var4 = 3;
            var5 = 8;
            var6 = var3.length;
            var7 = var6 / var5;
            var8 = var4 * var6;
            var9 = new Sprite[var8];
            var10 = 0;
            while (true) {
              stackIn_4_0 = ~var5;
              if (stackIn_4_0 < ~var10) {
                stackIn_22_0 = 0;
                if (var15 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                var11 = stackIn_22_0;
                while (var11 < var4) {
                  stackIn_4_0 = 0;
                  var12 = stackIn_4_0;
                  while (var7 > var12) {
                    var13 = var7 * var10 + var12;
                    var14 = var11 * var7 + var4 * var7 * var10 + var12;
                    var9[var14] = var3[var13];
                    var12++;
                  }
                  var11++;
                }
                var10++;
                continue;
              }
              break;
            }
            if (decompiledFrameCompleted0) {
              StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[1]] = var9;
            }
          }
          if (decompiledFrameCompleted0) {
            if (!param1 ||
              var15 != 0) {
              StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[1]] = SpriteLoader.loadSpriteFramesByName(-128, "runner", "", SingleChildWidgetContainer.field_C);
            }
            PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 94, StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[1]]);
            stackIn_22_0 = param0;
          }
          if (stackIn_22_0 < 80) {
            field_H = (ModalDialogHost) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3_ref), "TorChallenge.K(" + param0 + ',' + param1 + ')');
        }
    }

    private final void openGameResourceArchives(int param0) {
        if (ClientException.field_e != null) {
          ConfirmedEmailAvailabilityValidator.loadLocalizedGameText(ClientException.field_e, 0);
          ClientException.field_e = null;
          ClientTimingAndPacketState.resetFrameTiming(87);
        }
        if (param0 <= 111) {
          return;
        }
        try {
          SingleChildWidgetContainer.field_C = ProgressDialog.openCachedGameArchive(4, -1);
          PasswordValidator.field_q = ProgressDialog.openCachedGameArchive(5, -1);
          DelegatingCanvas.field_d = ProgressDialog.openCachedGameArchive(6, -1);
          SpriteLoader.field_f = ProgressDialog.openCachedGameArchive(7, -1);
          ButtonSpriteRenderer.field_y = ProgressDialog.openCachedGameArchive(8, -1);
          TowerAndBossState.field_f = ProgressDialog.openCachedGameArchive(9, -1);
          RegistrationAgreementPane.field_M = ProgressDialog.openCachedGameArchive(10, -1);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "TorChallenge.D(" + param0 + ')');
        }
    }

    final void tickGame(byte param0) {
        boolean discarded$0 = false;
        int stackIn_11_1 = 0;
        boolean stackIn_12_2 = false;
        boolean stackIn_51_1 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        AchievementSubmission var3_ref_rd = null;
        LevelResultSubmission var3_ref_bk = null;
        SavedGameUpdate var3_ref_eh = null;
        int var4 = 0;
        var4 = field_F ? 1 : 0;
        try {
          ButtonSpriteRenderer.serviceAudioOutputs((byte) -117);
          if (AppletAndFullscreenState.field_d != null &&
            AppletAndFullscreenState.field_d.field_i) {
            PasswordFieldRenderer.leaveFullscreenAndRestoreCanvas((byte) -126);
            NoticeTextAndSoundState.openOverlayMenuIfActive((byte) 116);
          }
          var2_int = 54 / ((param0 + 39) / 43);
          stackIn_11_1 = -115;
          stackIn_12_2 = (null != AppletAndFullscreenState.field_d);
          this.serviceFramework(stackIn_11_1, stackIn_12_2);
          if (LevelProgressRequest.field_k) {
            this.openGameResourceArchives(119);
            LevelProgressRequest.field_k = false;
          }
          if (CheckboxWidget.shouldDrawStartupScreen((byte) 63)) {
            this.updateLoginFlow(109);
            if (CheckboxWidget.shouldDrawStartupScreen((byte) -108)) {
              if (GuestPlayConfirmationForm.isMainUiReady((byte) -128)) {
                discarded$0 = this.advanceGameResourceLoading(false, (byte) 82);
              }
              return;
            }
          }
          boolean decompiledFrameRemainder0 = true;
          if (!SavedGameLoadRequest.field_o) {
            CheckboxRenderer.processAccountDialogInput(MarkerSliderWidget.field_X, 83);
            decompiledFrameRemainder0 = !(!this.advanceGameResourceLoading(true, (byte) 63));
            if (decompiledFrameRemainder0) {
              SavedGameLoadRequest.field_o = true;
              decompiledFrameRemainder0 = (var4 != 0);
            }
          }
          if (decompiledFrameRemainder0) {
            if (SavedProgressAndConnectionStatus.isSavedProgressReady((byte) 77)) {
              if (!ChecksumAndOverlayState.isGameOverlayActive(0)) {
                if (!DelayedGamePacket.scheduleReconnectAndCheckState(1)) {
                  this.advanceScreenTransition(0);
                  decompiledFrameRemainder0 = (var4 != 0);
                }
                if (decompiledFrameRemainder0) {
                  stackIn_51_1 = (null != AppletAndFullscreenState.field_d);
                  var3 = this.pollAccountUiActions(stackIn_51_1, 127);
                  if (var3 == 1 ||
                    var3 == 2) {
                    if (AppletAndFullscreenState.field_d != null) {
                      PasswordFieldRenderer.leaveFullscreenAndRestoreCanvas((byte) -120);
                    }
                    if (2 == var3) {
                      AccountServiceResult.openQuitPage((byte) -93, AppletAndFullscreenState.getActiveApplet(12476));
                    }
                  }
                  decompiledFrameRemainder0 = (var4 != 0);
                }
              }
              if (decompiledFrameRemainder0) {
                if (DiskCacheWorker.field_b != 0) {
                  this.advanceScreenTransition(0);
                  decompiledFrameRemainder0 = (var4 != 0);
                }
                if (decompiledFrameRemainder0) {
                  var3 = MouseWheelInput.pollNoticeOverlayActions(false);
                  switch (var3) {
                    default:
                      break;
                    case 4:
                      TowerAndBossState.startMenuTransition(0, 7284, -2);
                      if (var4 == 0) {
                        break;
                      }
                    case 3:
                      EmailFormatValidator.openConfiguredGameNoticeOverlay(true, 0);
                      if (var4 == 0) {
                        break;
                      }
                    case 2:
                      PasswordFieldRenderer.leaveFullscreenAndRestoreCanvas((byte) -104);
                      break;
                  }
                  if (!ChecksumAndOverlayState.isGameOverlayActive(0)) {
                    GameApplet.screens[DefaultTextWidgetRenderer.field_o].updateMenuSelectionFromInput(3, true);
                  }
                  decompiledFrameRemainder0 = (var4 != 0);
                }
              }
            }
            if (decompiledFrameRemainder0) {
              AccountAndRankingSupport.pollSavedGameAndAchievementReplies(3);
              if (SavedProgressAndConnectionStatus.isSavedProgressReady((byte) 57)) {
                TowerEntityRenderState.settleGameDialogs(125);
                LevelDecoder.initializeGameMenuPages(2);
                if (UiComponent.field_o <= 0) {
                  ViewportSizingController.field_o = true;
                  if (var4 != 0) {
                    ViewportSizingController.field_o = false;
                  }
                } else {
                  ViewportSizingController.field_o = false;
                }
                if (5 == DefaultTextWidgetRenderer.field_o &&
                  SavedGameUpdate.field_l == 0) {
                  DefaultTextWidgetRenderer.field_o = 2;
                  MenuAndAccountSupport.selectGameMenu(2, (byte) -125, false);
                }
              }
            }
          }
          boolean decompiledFrameCompleted1 = true;
          boolean decompiledFrameCompleted0 = true;
          regionExit1: {
            if (!GameClientBase.isOfflineMode(-77)) {
              while (true) {
                var3_ref_rd = (AchievementSubmission) (RankingAndTowerRenderState.field_g.pollFirst((byte) -100));
                if (null != var3_ref_rd) {
                  ProxySocketConnector.submitAchievement(var3_ref_rd, 4, false);
                  if (var4 == 0) {
                    continue;
                  }
                } else {
                  while (true) {
                    var3_ref_bk = (LevelResultSubmission) (DequeWidgetContainer.field_B.pollFirst((byte) 102));
                    if (null == var3_ref_bk) {
                      break;
                    }
                    UiComponent.submitLevelResult(var3_ref_bk, 5, (byte) -43);
                    if (var4 != 0) {
                      break regionExit1;
                    }
                  }
                }
                break;
              }
              while (true) {
                var3_ref_eh = (SavedGameUpdate) (LevelProgressAndHelpState.field_b.pollFirst((byte) -113));
                if (var3_ref_eh == null) {
                  break;
                }
                NoticeTextAndSoundState.submitSavedGameUpdate(var3_ref_eh, 6, 160);
                if (var4 != 0) {
                  decompiledFrameCompleted1 = false;
                  break;
                }
              }
            }
          }
          if (decompiledFrameCompleted1) {
            while (TowerProjectionAndSpriteState.pollIncomingGamePacket(16, InterfaceAndGamePacketState.field_h)) {
              this.dispatchCommonPacket(5000);
              if (var4 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
            if (decompiledFrameCompleted0) {
              ConnectionAndVolumeSupport.flushOutgoingGamePackets(0, -1);
            }
          }
          if (ConnectionAndVolumeSupport.shouldReconnectGameSocket(-26375)) {
            var3 = this.reconnectAndResendRequests((byte) 110);
            if (var3 == 2) {
              ConfirmedEmailAvailabilityValidator.enterReconnectState(10);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "TorChallenge.N(" + param0 + ')');
        }
    }

    final static int pollAccountCreationWithTextInputs(String param0, boolean param1, int param2, int param3, String param4, String param5, int param6) {
        AccountInputValue var7 = null;
        RuntimeException var7_ref = null;
        AccountInputValue var8 = null;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var7 = new AccountInputValue(param4);
          if (param2 != -20031) {
            TorChallenge.pollAccountCreationWithTextInputs((String) null, false, -109, -34, (String) null, (String) null, -9);
          }
          var8 = new AccountInputValue(param0);
          stackIn_4_0 = GameScreen.pollAccountCreationRequest(var8, param6, param5, param1, param3, -1, var7);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_8_0 = var7_ref;
          stackIn_8_1 = new StringBuilder().append("TorChallenge.G(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param5 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param6).append(')').toString());
        }
    }

    public TorChallenge() {
    }

    private final boolean advanceGameResourceLoading(boolean param0, byte param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        Object stackIn_99_0 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = field_F ? 1 : 0;
        try {
          LoginCredentials.initializeGameMenuLabels(-67);
          if (null != DelegatingCanvas.field_d) {
            if (AccountAndRankingSupport.field_f.ensureIndexLoaded(-7957) &&
              AccountAndRankingSupport.field_f.tryLoadGroupByName(5, "basic")) {
              if (DelegatingCanvas.field_d.ensureIndexLoaded(-7957) &&
                DelegatingCanvas.field_d.tryLoadAllGroups((byte) 79)) {
                if (SpriteLoader.field_f.ensureIndexLoaded(-7957) &&
                  SpriteLoader.field_f.tryLoadAllGroups((byte) 79)) {
                  if (ButtonSpriteRenderer.field_y.ensureIndexLoaded(-7957) &&
                    ButtonSpriteRenderer.field_y.tryLoadAllGroups((byte) 79)) {
                    if (TowerAndBossState.field_f.ensureIndexLoaded(-7957) &&
                      TowerAndBossState.field_f.tryLoadAllGroups((byte) 79)) {
                      if (SingleChildWidgetContainer.field_C.ensureIndexLoaded(-7957) &&
                        SingleChildWidgetContainer.field_C.tryLoadAllGroups((byte) 79)) {
                        if (PasswordValidator.field_q.ensureIndexLoaded(-7957) &&
                          PasswordValidator.field_q.tryLoadAllGroups((byte) 79)) {
                          if (RegistrationAgreementPane.field_M.ensureIndexLoaded(-7957) &&
                            RegistrationAgreementPane.field_M.tryLoadAllGroups((byte) 79)) {
                            AssetAndAccountSupport.setLoadingProgress(DelegatingCanvas.field_a, (byte) -125, 65.0f);
                            if (!param0) {
                              return false;
                            }
                            TowerEntityRenderState.settleGameDialogs(124);
                            this.drawFrame(7808);
                            BenefitsAndTileCollisionState.field_d = new SoundCache(DelegatingCanvas.field_d, SpriteLoader.field_f);
                            TowerAndMenuAssets.field_a[0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Btn_Chime").toPcmSample();
                            TowerAndMenuAssets.field_a[1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "menu_change_character").toPcmSample();
                            TowerAndMenuAssets.field_a[2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Slider").toPcmSample();
                            TowerLevelSession.field_c[0][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "H_Jump").toPcmSample();
                            TowerLevelSession.field_c[0][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Z_Jump").toPcmSample();
                            TowerLevelSession.field_c[0][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "D_Jump").toPcmSample();
                            TowerLevelSession.field_c[1][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "H_Land").toPcmSample();
                            TowerLevelSession.field_c[1][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Z_Land").toPcmSample();
                            TowerLevelSession.field_c[1][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "D_Land").toPcmSample();
                            TowerLevelSession.field_c[2][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "H_Slide").toPcmSample();
                            TowerLevelSession.field_c[2][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Z_Slide").toPcmSample();
                            TowerLevelSession.field_c[2][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "D_Slide").toPcmSample();
                            TowerLevelSession.field_c[3][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "H_Step1").toPcmSample();
                            TowerLevelSession.field_c[3][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Z_Step1").toPcmSample();
                            TowerLevelSession.field_c[3][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "D_Step1").toPcmSample();
                            TowerLevelSession.field_c[4][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "H_Step2").toPcmSample();
                            TowerLevelSession.field_c[4][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Z_Step2").toPcmSample();
                            TowerLevelSession.field_c[4][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "D_Step2").toPcmSample();
                            TowerLevelSession.field_c[5][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "H_Weapon_Death_Impact").toPcmSample();
                            TowerLevelSession.field_c[5][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Z_Weapon_Death_Impact").toPcmSample();
                            TowerLevelSession.field_c[5][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "D_Weapon_Death_Impact").toPcmSample();
                            TextHotspotBounds.field_i[0][AccountRegistrationPanel.field_T[1]][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Run_1_Death").toPcmSample();
                            TextHotspotBounds.field_i[0][AccountRegistrationPanel.field_T[1]][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Run_2_Death").toPcmSample();
                            TextHotspotBounds.field_i[0][AccountRegistrationPanel.field_T[1]][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Run_3_Death").toPcmSample();
                            TextHotspotBounds.field_i[2][AccountRegistrationPanel.field_T[1]][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Run_1_Step").toPcmSample();
                            TextHotspotBounds.field_i[2][AccountRegistrationPanel.field_T[1]][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Run_2_Step").toPcmSample();
                            TextHotspotBounds.field_i[2][AccountRegistrationPanel.field_T[1]][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Run_3_Step").toPcmSample();
                            TextHotspotBounds.field_i[3][AccountRegistrationPanel.field_T[1]][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Run_Jump").toPcmSample();
                            TextHotspotBounds.field_i[3][AccountRegistrationPanel.field_T[1]][2] = TextHotspotBounds.field_i[3][AccountRegistrationPanel.field_T[1]][1];
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[1]][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Run_land").toPcmSample();
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[1]][2] = TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[1]][2];
                            TextHotspotBounds.field_i[0][AccountRegistrationPanel.field_T[2]][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Spitter_1_Death").toPcmSample();
                            TextHotspotBounds.field_i[0][AccountRegistrationPanel.field_T[2]][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Spitter_2_Death").toPcmSample();
                            TextHotspotBounds.field_i[0][AccountRegistrationPanel.field_T[2]][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Spitter_3_Death").toPcmSample();
                            TextHotspotBounds.field_i[2][AccountRegistrationPanel.field_T[2]][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Spitter_1_Step").toPcmSample();
                            TextHotspotBounds.field_i[2][AccountRegistrationPanel.field_T[2]][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Spitter_2_Step").toPcmSample();
                            TextHotspotBounds.field_i[2][AccountRegistrationPanel.field_T[2]][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Spitter_3_Step").toPcmSample();
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[2]][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Spitter_Land").toPcmSample();
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[2]][1] = TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[2]][0];
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[2]][2] = TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[2]][0];
                            TextHotspotBounds.field_i[6][AccountRegistrationPanel.field_T[2]][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Spitter_1_Spit").toPcmSample();
                            TextHotspotBounds.field_i[6][AccountRegistrationPanel.field_T[2]][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Spitter_2_Spit").toPcmSample();
                            TextHotspotBounds.field_i[6][AccountRegistrationPanel.field_T[2]][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Spitter_3_Spit").toPcmSample();
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[7]][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Spitter_1_Spit_Impact").toPcmSample();
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[7]][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Spitter_2_Spit_Impact").toPcmSample();
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[7]][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Spitter_3_Spit_Impact").toPcmSample();
                            TextHotspotBounds.field_i[0][AccountRegistrationPanel.field_T[3]][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Thud_1_Death").toPcmSample();
                            TextHotspotBounds.field_i[0][AccountRegistrationPanel.field_T[3]][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Thud_2_Death").toPcmSample();
                            TextHotspotBounds.field_i[0][AccountRegistrationPanel.field_T[3]][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Thud_3_Death").toPcmSample();
                            TextHotspotBounds.field_i[7][AccountRegistrationPanel.field_T[3]][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Thud_3_Charge_Step").toPcmSample();
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[3]][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Thud_Land").toPcmSample();
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[3]][1] = TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[3]][0];
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[3]][2] = TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[3]][0];
                            TextHotspotBounds.field_i[6][AccountRegistrationPanel.field_T[3]][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Thud_Rock_Throw").toPcmSample();
                            TextHotspotBounds.field_i[6][AccountRegistrationPanel.field_T[3]][2] = TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[3]][1];
                            TextHotspotBounds.field_i[2][AccountRegistrationPanel.field_T[3]][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Thud_Step").toPcmSample();
                            TextHotspotBounds.field_i[2][AccountRegistrationPanel.field_T[3]][1] = TextHotspotBounds.field_i[2][AccountRegistrationPanel.field_T[3]][0];
                            TextHotspotBounds.field_i[2][AccountRegistrationPanel.field_T[3]][2] = TextHotspotBounds.field_i[2][AccountRegistrationPanel.field_T[3]][0];
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[22]][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Thud_Rock_Impact").toPcmSample();
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[22]][2] = TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[22]][1];
                            TextHotspotBounds.field_i[0][AccountRegistrationPanel.field_T[4]][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Rocket_1_Death").toPcmSample();
                            TextHotspotBounds.field_i[0][AccountRegistrationPanel.field_T[4]][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Rocket_2_Death").toPcmSample();
                            TextHotspotBounds.field_i[0][AccountRegistrationPanel.field_T[4]][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Rocket_3_Death").toPcmSample();
                            TextHotspotBounds.field_i[1][AccountRegistrationPanel.field_T[4]][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Rocket_Roar_Loop").toPcmSample();
                            TextHotspotBounds.field_i[1][AccountRegistrationPanel.field_T[4]][1] = TextHotspotBounds.field_i[1][AccountRegistrationPanel.field_T[4]][0];
                            TextHotspotBounds.field_i[1][AccountRegistrationPanel.field_T[4]][2] = TextHotspotBounds.field_i[1][AccountRegistrationPanel.field_T[4]][1];
                            TextHotspotBounds.field_i[0][AccountRegistrationPanel.field_T[5]][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Slime_1_Death").toPcmSample();
                            TextHotspotBounds.field_i[0][AccountRegistrationPanel.field_T[5]][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Slime_2_Death").toPcmSample();
                            TextHotspotBounds.field_i[0][AccountRegistrationPanel.field_T[5]][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Slime_3_Death").toPcmSample();
                            TextHotspotBounds.field_i[2][AccountRegistrationPanel.field_T[5]][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Slime_2_Move").toPcmSample();
                            TextHotspotBounds.field_i[2][AccountRegistrationPanel.field_T[5]][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Slime_3_Move").toPcmSample();
                            TextHotspotBounds.field_i[5][AccountRegistrationPanel.field_T[5]][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Slime_Fall").toPcmSample();
                            TextHotspotBounds.field_i[5][AccountRegistrationPanel.field_T[5]][1] = TextHotspotBounds.field_i[5][AccountRegistrationPanel.field_T[5]][0];
                            TextHotspotBounds.field_i[5][AccountRegistrationPanel.field_T[5]][2] = TextHotspotBounds.field_i[5][AccountRegistrationPanel.field_T[5]][0];
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[5]][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Slime_Impact").toPcmSample();
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[5]][1] = TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[5]][0];
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[5]][2] = TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[5]][0];
                            TextHotspotBounds.field_i[0][AccountRegistrationPanel.field_T[6]][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Grinder_2_Death").toPcmSample();
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[6]][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Grinder_2_Wall_Impact").toPcmSample();
                            TextHotspotBounds.field_i[4][AccountRegistrationPanel.field_T[6]][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Grinder_3_Wall_Impact").toPcmSample();
                            ReceivedChatMessage.field_c[0][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_1_Jump").toPcmSample();
                            ReceivedChatMessage.field_c[0][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_1_Land").toPcmSample();
                            ReceivedChatMessage.field_c[0][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_1_Miss_Combo").toPcmSample();
                            ReceivedChatMessage.field_c[0][3] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_1_Step").toPcmSample();
                            ReceivedChatMessage.field_c[0][4] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_1_Step2").toPcmSample();
                            ReceivedChatMessage.field_c[0][5] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_1_Weapon_Impact").toPcmSample();
                            ReceivedChatMessage.field_c[1][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_2_Jump").toPcmSample();
                            ReceivedChatMessage.field_c[1][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_2_Land").toPcmSample();
                            ReceivedChatMessage.field_c[1][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_2_Miss_Combo").toPcmSample();
                            ReceivedChatMessage.field_c[1][3] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_2_Step").toPcmSample();
                            ReceivedChatMessage.field_c[1][5] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_2_Weapon_Impact").toPcmSample();
                            ReceivedChatMessage.field_c[2][0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_3_Jump").toPcmSample();
                            ReceivedChatMessage.field_c[2][1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_3_Land").toPcmSample();
                            ReceivedChatMessage.field_c[2][2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_3_Miss_Combo").toPcmSample();
                            ReceivedChatMessage.field_c[2][3] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_3_Step").toPcmSample();
                            ReceivedChatMessage.field_c[2][4] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_3_Step2").toPcmSample();
                            ReceivedChatMessage.field_c[2][5] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Boss_3_Weapon_Impact").toPcmSample();
                            LevelSelectionAndSoundState.field_h[0] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "collect1").toPcmSample();
                            LevelSelectionAndSoundState.field_h[1] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "collect2").toPcmSample();
                            LevelSelectionAndSoundState.field_h[2] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Exit_Door").toPcmSample();
                            LevelSelectionAndSoundState.field_h[3] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Extra_HP").toPcmSample();
                            LevelSelectionAndSoundState.field_h[4] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Extra_Life").toPcmSample();
                            LevelSelectionAndSoundState.field_h[5] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Health_Drink").toPcmSample();
                            LevelSelectionAndSoundState.field_h[6] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Help_Bubble").toPcmSample();
                            LevelSelectionAndSoundState.field_h[7] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "seal_active").toPcmSample();
                            LevelSelectionAndSoundState.field_h[8] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "seal_achieved").toPcmSample();
                            LevelSelectionAndSoundState.field_h[9] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Timer").toPcmSample();
                            LevelSelectionAndSoundState.field_h[10] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Timer_Ending").toPcmSample();
                            LevelSelectionAndSoundState.field_h[11] = LevelSelectionAndSoundState.field_h[7];
                            LevelSelectionAndSoundState.field_h[12] = SynthesizedSoundEffect.loadByName(DelegatingCanvas.field_d, "", "Exit_Door_active").toPcmSample();
                            DelegatingCanvas.field_d = null;
                            ClientTimingAndPacketState.resetFrameTiming(62);
                            return false;
                          }
                          AssetAndAccountSupport.setLoadingProgress(DelegatingCanvas.formatNamedArchiveGroupLoadingStatus(256, "Loading Levels", "", RegistrationAgreementPane.field_M, "Waiting for Levels"), (byte) -125, 60.0f);
                          return false;
                        }
                        AssetAndAccountSupport.setLoadingProgress(DelegatingCanvas.formatNamedArchiveGroupLoadingStatus(256, PasswordFieldRenderer.field_x, "", PasswordValidator.field_q, NoticeAndArchiveSupport.field_a), (byte) -125, 60.0f);
                        return false;
                      }
                      AssetAndAccountSupport.setLoadingProgress(DelegatingCanvas.formatNamedArchiveGroupLoadingStatus(256, TowerSceneRenderer.field_m, "", SingleChildWidgetContainer.field_C, DraggableWidgetContainer.field_K), (byte) -125, 50.0f);
                      return false;
                    }
                    AssetAndAccountSupport.setLoadingProgress(DelegatingCanvas.formatNamedArchiveGroupLoadingStatus(256, DebouncedFieldValidator.field_e, "", TowerAndBossState.field_f, RegistrationAgreementPane.field_L), (byte) -125, 40.0f);
                    return false;
                  }
                  AssetAndAccountSupport.setLoadingProgress(ProxySocketConnector.formatArchiveGroupLoadingStatus(RegistrationAgreementPane.field_L, ButtonSpriteRenderer.field_y, 0, 89, DebouncedFieldValidator.field_e), (byte) -125, 30.0f);
                  return false;
                }
                AssetAndAccountSupport.setLoadingProgress(DelegatingCanvas.formatNamedArchiveGroupLoadingStatus(256, RasterStateAndInterfaceResources.field_c, "", SpriteLoader.field_f, TowerPassageAndCombatState.field_a), (byte) -125, 20.0f);
                return false;
              }
              AssetAndAccountSupport.setLoadingProgress(DelegatingCanvas.formatNamedArchiveGroupLoadingStatus(256, RasterStateAndInterfaceResources.field_c, "", DelegatingCanvas.field_d, TowerPassageAndCombatState.field_a), (byte) -125, 10.0f);
              return false;
            }
            AssetAndAccountSupport.setLoadingProgress(DelegatingCanvas.formatNamedArchiveGroupLoadingStatus(256, TowerSceneRenderer.field_m, "basic", AccountAndRankingSupport.field_f, DraggableWidgetContainer.field_K), (byte) -125, 3.0f);
            return false;
          }
          if (RegistrationAgreementPane.field_M != null) {
            WeightedLruCache.field_c = new byte[TowerAndMenuAssets.levelNames.length][];
            var3_int = 0;
            do {
              if (!(var3_int < WeightedLruCache.field_c.length)) {
                RegistrationAgreementPane.field_M = null;
                ClientTimingAndPacketState.resetFrameTiming(108);
                break;
              }
              WeightedLruCache.field_c[var3_int] = RegistrationAgreementPane.field_M.getFileByName(-2, TowerAndMenuAssets.levelNames[var3_int], "");
              var3_int++;
            } while (var4 == 0);
            return false;
          }
          if (null != SpriteLoader.field_f) {
            AssetAndAccountSupport.setLoadingProgress(DelegatingCanvas.field_a, (byte) -125, 70.0f);
            this.drawFrame(7808);
            TowerAndMenuAssets.field_a[3] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Henhui_character_select").decodeAllToPcm();
            TowerAndMenuAssets.field_a[4] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Ziren_character_select").decodeAllToPcm();
            TowerAndMenuAssets.field_a[5] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Damen_character_select").decodeAllToPcm();
            TowerAndMenuAssets.field_a[6] = VorbisSample.loadByName(SpriteLoader.field_f, "", "TOR_Challenge_Menu").decodeAllToPcm();
            TowerAndMenuAssets.field_a[7] = VorbisSample.loadByName(SpriteLoader.field_f, "", "menu_character_selected_gong").decodeAllToPcm();
            TowerAndMenuAssets.field_a[8] = VorbisSample.loadByName(SpriteLoader.field_f, "", "menu_TOWER").decodeAllToPcm();
            TowerAndMenuAssets.field_a[9] = VorbisSample.loadByName(SpriteLoader.field_f, "", "menu_ONE").decodeAllToPcm();
            TowerAndMenuAssets.field_a[10] = VorbisSample.loadByName(SpriteLoader.field_f, "", "menu_TWO").decodeAllToPcm();
            TowerAndMenuAssets.field_a[11] = VorbisSample.loadByName(SpriteLoader.field_f, "", "menu_THREE").decodeAllToPcm();
            TowerAndMenuAssets.field_a[12] = VorbisSample.loadByName(SpriteLoader.field_f, "", "menu_FOUR").decodeAllToPcm();
            TowerAndMenuAssets.field_a[13] = VorbisSample.loadByName(SpriteLoader.field_f, "", "menu_FIVE").decodeAllToPcm();
            TowerAndMenuAssets.field_a[14] = VorbisSample.loadByName(SpriteLoader.field_f, "", "menu_SIX").decodeAllToPcm();
            TowerAndMenuAssets.field_a[15] = VorbisSample.loadByName(SpriteLoader.field_f, "", "menu_READY").decodeAllToPcm();
            TowerAndMenuAssets.field_a[16] = VorbisSample.loadByName(SpriteLoader.field_f, "", "menu_YOU_LOSE").decodeAllToPcm();
            TowerLevelSession.field_c[6][0] = VorbisSample.loadByName(SpriteLoader.field_f, "", "H_Attack_1").decodeAllToPcm();
            TowerLevelSession.field_c[6][1] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Z_Attack_1").decodeAllToPcm();
            TowerLevelSession.field_c[6][2] = VorbisSample.loadByName(SpriteLoader.field_f, "", "D_Attack_1").decodeAllToPcm();
            TowerLevelSession.field_c[7][0] = VorbisSample.loadByName(SpriteLoader.field_f, "", "H_Attack_2").decodeAllToPcm();
            TowerLevelSession.field_c[7][1] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Z_Attack_2").decodeAllToPcm();
            TowerLevelSession.field_c[7][2] = VorbisSample.loadByName(SpriteLoader.field_f, "", "D_Attack_2").decodeAllToPcm();
            TowerLevelSession.field_c[8][0] = VorbisSample.loadByName(SpriteLoader.field_f, "", "H_Attack_3_combo").decodeAllToPcm();
            TowerLevelSession.field_c[8][1] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Z_Attack_3_combo").decodeAllToPcm();
            TowerLevelSession.field_c[8][2] = VorbisSample.loadByName(SpriteLoader.field_f, "", "D_Attack_3_combo").decodeAllToPcm();
            TowerLevelSession.field_c[9][0] = VorbisSample.loadByName(SpriteLoader.field_f, "", "H_Attack_2_spec").decodeAllToPcm();
            TowerLevelSession.field_c[9][1] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Z_Attack_2_spec").decodeAllToPcm();
            TowerLevelSession.field_c[9][2] = VorbisSample.loadByName(SpriteLoader.field_f, "", "D_Attack_2_spec").decodeAllToPcm();
            TowerLevelSession.field_c[10][0] = VorbisSample.loadByName(SpriteLoader.field_f, "", "H_Death").decodeAllToPcm();
            TowerLevelSession.field_c[10][1] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Z_Death").decodeAllToPcm();
            TowerLevelSession.field_c[10][2] = VorbisSample.loadByName(SpriteLoader.field_f, "", "D_Death").decodeAllToPcm();
            TowerLevelSession.field_c[11][0] = VorbisSample.loadByName(SpriteLoader.field_f, "", "H_Hit_1").decodeAllToPcm();
            TowerLevelSession.field_c[11][1] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Z_Hit_1").decodeAllToPcm();
            TowerLevelSession.field_c[11][2] = VorbisSample.loadByName(SpriteLoader.field_f, "", "D_Hit_1").decodeAllToPcm();
            TowerLevelSession.field_c[12][0] = VorbisSample.loadByName(SpriteLoader.field_f, "", "H_Hit_2").decodeAllToPcm();
            TowerLevelSession.field_c[12][1] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Z_Hit_2").decodeAllToPcm();
            TowerLevelSession.field_c[12][2] = VorbisSample.loadByName(SpriteLoader.field_f, "", "D_Hit_2").decodeAllToPcm();
            TowerLevelSession.field_c[13][0] = VorbisSample.loadByName(SpriteLoader.field_f, "", "H_Hit_3").decodeAllToPcm();
            TowerLevelSession.field_c[13][1] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Z_Hit_3").decodeAllToPcm();
            TowerLevelSession.field_c[13][2] = VorbisSample.loadByName(SpriteLoader.field_f, "", "D_Hit_3").decodeAllToPcm();
            ReceivedChatMessage.field_c[0][6] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Boss_1_Attack_combo").decodeAllToPcm();
            ReceivedChatMessage.field_c[0][7] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Boss_1_Death").decodeAllToPcm();
            ReceivedChatMessage.field_c[0][8] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Boss_1_Hit").decodeAllToPcm();
            ReceivedChatMessage.field_c[1][6] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Boss_2_Attack_combo").decodeAllToPcm();
            ReceivedChatMessage.field_c[1][7] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Boss_2_Death").decodeAllToPcm();
            ReceivedChatMessage.field_c[1][8] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Boss_2_Hit").decodeAllToPcm();
            ReceivedChatMessage.field_c[2][6] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Boss_3_Attack_combo").decodeAllToPcm();
            ReceivedChatMessage.field_c[2][7] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Boss_3_Death").decodeAllToPcm();
            ReceivedChatMessage.field_c[2][8] = VorbisSample.loadByName(SpriteLoader.field_f, "", "Boss_3_Hit").decodeAllToPcm();
            SpriteLoader.field_f = null;
            ClientTimingAndPacketState.resetFrameTiming(102);
            return false;
          }
          if (null != TowerAndBossState.field_f) {
            AssetAndAccountSupport.setLoadingProgress(RankingAndTowerRenderState.field_a, (byte) -125, 75.0f);
            this.drawFrame(7808);
            DiskArchiveRequest.field_x[0] = MusicTrack.load(TowerAndBossState.field_f, "", "TOR_Lvl_1");
            DiskArchiveRequest.field_x[1] = MusicTrack.load(TowerAndBossState.field_f, "", "TOR_Lvl_2");
            DiskArchiveRequest.field_x[2] = MusicTrack.load(TowerAndBossState.field_f, "", "TOR_Lvl_3");
            DiskArchiveRequest.field_x[3] = MusicTrack.load(TowerAndBossState.field_f, "", "TOR_Lvl_4");
            DiskArchiveRequest.field_x[4] = MusicTrack.load(TowerAndBossState.field_f, "", "TOR_Lvl_5");
            DiskArchiveRequest.field_x[5] = MusicTrack.load(TowerAndBossState.field_f, "", "TOR_Lvl_6");
            DiskArchiveRequest.field_x[6] = MusicTrack.load(TowerAndBossState.field_f, "", "TOR_Boss_Fight");
            DiskArchiveRequest.field_x[7] = MusicTrack.load(TowerAndBossState.field_f, "", "TOR_Title");
            DiskArchiveRequest.field_x[8] = MusicTrack.load(TowerAndBossState.field_f, "", "TOR_Menu");
            DiskArchiveRequest.field_x[9] = MusicTrack.load(TowerAndBossState.field_f, "", "TOR_lvl_start_jingle");
            DiskArchiveRequest.field_x[10] = MusicTrack.load(TowerAndBossState.field_f, "", "TOR_lvl_complete_jingle");
            DiskArchiveRequest.field_x[11] = MusicTrack.load(TowerAndBossState.field_f, "", "TOR_boss_complete_jingle");
            DiskArchiveRequest.field_x[12] = MusicTrack.load(TowerAndBossState.field_f, "", "TOR_game_over_jingle");
            DiskArchiveRequest.field_x[13] = MusicTrack.load(TowerAndBossState.field_f, "", "TOR_Complete");
            TowerAndBossState.field_f = null;
            ClientTimingAndPacketState.resetFrameTiming(126);
            return false;
          }
          if (ButtonSpriteRenderer.field_y != null) {
            var3_int = 0;
            boolean decompiledNaturalLoopExit0 = false;
            while (!(decompiledNaturalLoopExit0 = (14 <= var3_int))) {
              stackIn_99_0 = null;
              if (var4 == 0) {
                if (stackIn_99_0 != DiskArchiveRequest.field_x[var3_int] &&
                  !SectorCacheStore.field_a.prepareTrackSamples(false, BenefitsAndTileCollisionState.field_d, DiskArchiveRequest.field_x[var3_int], ButtonSpriteRenderer.field_y, 176400)) {
                  return false;
                }
                var3_int++;
                continue;
              }
              break;
            }
            if (decompiledNaturalLoopExit0) {
              SectorCacheStore.field_a.releasePatchSampleIds(true);
              ButtonSpriteRenderer.field_y = null;
              stackIn_99_0 = null;
            }
            BenefitsAndTileCollisionState.field_d = (SoundCache) (stackIn_99_0);
            ClientTimingAndPacketState.resetFrameTiming(47);
            return false;
          }
          if (AccountAndRankingSupport.field_f != null) {
            WeightedLruCache.field_b = ContactEntry.loadRgbSpriteByName("basic", "unachieved", AccountAndRankingSupport.field_f, 0);
            DefaultTextWidgetRenderer.field_f = ContactEntry.loadRgbSpriteByName("basic", "orbcoin", AccountAndRankingSupport.field_f, 0);
            LoginMethodPreference.field_c = ContactEntry.loadRgbSpriteByName("basic", "locked", AccountAndRankingSupport.field_f, 0);
            IterableNodeHashTable.padSpriteToFourPixelAlignment((byte) -44, WeightedLruCache.field_b);
            IterableNodeHashTable.padSpriteToFourPixelAlignment((byte) -44, DefaultTextWidgetRenderer.field_f);
            IterableNodeHashTable.padSpriteToFourPixelAlignment((byte) -44, LoginMethodPreference.field_c);
            AchievementPopupEntry.setMembershipAnimationArchives(AccountAndRankingSupport.field_f, -1656370552, FullscreenFocusCanvas.field_g);
            AccountAndRankingSupport.field_f = null;
            ClientTimingAndPacketState.resetFrameTiming(51);
            return false;
          }
          if (SingleChildWidgetContainer.field_C != null) {
            AssetAndAccountSupport.setLoadingProgress(ArchiveNetworkClient.field_e, (byte) -125, 90.0f);
            this.drawFrame(7808);
            this.loadGameArtworkAndFonts(1);
            SingleChildWidgetContainer.field_C = null;
            PasswordValidator.field_q = null;
            ClientTimingAndPacketState.resetFrameTiming(67);
            return false;
          }
          if (param0) {
            GrowableIntArray.configureMenuForClientMode((byte) -98);
            var3_int = 0;
            while (true) {
              if (16 > var3_int) {
                GameApplet.screens[var3_int] = new GameScreen(var3_int, this);
                var3_int++;
                if (var4 == 0) {
                  continue;
                }
              } else {
                PcmOutputWorker.activeScreenId = 12;
                DefaultTextWidgetRenderer.field_o = 12;
                GameApplet.screens[12].updateMenuSelectionFromInput(3, true);
                DiskArchiveRequest.setTargetFrameRate(50, true);
                SoundCache.requireDefaultTimingValue((byte) 102, 50);
                ShortValueRequest.setScaledUiTiming(-126, 50);
              }
              if (GameClientBase.isOfflineMode(-83)) {
                break;
              }
              AccountInputValue.field_g = MenuAndAccountSupport.requestAchievementState(4, 31315);
              EmailAvailabilityResult.field_d = new LevelProgressRequest[3];
              EmailAvailabilityResult.field_d[0] = ResizableModalDialog.requestLevelProgress(1, 256, 5, 0);
              EmailAvailabilityResult.field_d[1] = ResizableModalDialog.requestLevelProgress(1, 256, 5, 1);
              EmailAvailabilityResult.field_d[2] = ResizableModalDialog.requestLevelProgress(1, 256, 5, 2);
              SavedGameLoadRequest.field_l = EmailLoginCredentials.requestSavedGameLoad(6, -6262);
              break;
            }
          }
          if (param1 <= 34) {
            TorChallenge.clearClientDialogAndQueueStatics(-52);
          }
          ClientTimingAndPacketState.resetFrameTiming(60);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "TorChallenge.F(" + param0 + ',' + param1 + ')');
        }
    }

    private final void advanceScreenTransition(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = field_F ? 1 : 0;
        try {
          if (param0 != 0) {
            field_H = (ModalDialogHost) null;
          }
          if (DiskCacheWorker.field_b != 0) {
            if (DiskCacheWorker.field_b != 1) {
              if (DiskCacheWorker.field_b != 2) {
                if (AmbientSoundController.field_e > 0) {
                  AmbientSoundController.field_e = AmbientSoundController.field_e - 1;
                }
                if (0 > AmbientSoundController.field_e) {
                  AmbientSoundController.field_e = 0;
                }
                if (AmbientSoundController.field_e != 0) {
                  return;
                }
                DiskCacheWorker.field_b = 0;
                if (var3 == 0) {
                  return;
                }
              }
              boolean decompiledFrameRemainder0 = true;
              if (GameClientBase.isOfflineMode(-115)) {
                DefaultTextWidgetRenderer.field_o = GrowableIntArray.field_h;
                decompiledFrameRemainder0 = (var3 != 0);
              }
              if (decompiledFrameRemainder0) {
                AccountInputValue.field_g = MenuAndAccountSupport.requestAchievementState(4, param0 ^ 31315);
                EmailAvailabilityResult.field_d = new LevelProgressRequest[4];
                EmailAvailabilityResult.field_d[0] = ResizableModalDialog.requestLevelProgress(1, TorChallenge.bitwiseXor(param0, 256), 5, 0);
                EmailAvailabilityResult.field_d[1] = ResizableModalDialog.requestLevelProgress(1, 256, 5, 1);
                EmailAvailabilityResult.field_d[2] = ResizableModalDialog.requestLevelProgress(1, 256, 5, 2);
                SavedGameLoadRequest.field_l = EmailLoginCredentials.requestSavedGameLoad(6, param0 - 6262);
                if (null != HighscoreSubmission.field_m) {
                  SocketConnector.field_a = true;
                  DirectByteStorage.saveCurrentTowerProgress(true, true, false);
                }
                if (HighscoreSubmission.field_m != null) {
                  HighscoreSubmission.field_m.queueRunScoreSubmission((byte) -66);
                }
                DefaultTextWidgetRenderer.field_o = ResourceArchive.field_e;
                if (DefaultTextWidgetRenderer.field_o == -2) {
                  DefaultTextWidgetRenderer.field_o = 0;
                  EmailFormatValidator.openConfiguredGameNoticeOverlay(false, 0);
                }
              }
              DiskCacheWorker.field_b = 3;
              AmbientSoundController.field_e = 31;
              PcmOutputWorker.activeScreenId = DefaultTextWidgetRenderer.field_o;
              if (var3 == 0) {
                return;
              }
            }
            AmbientSoundController.field_e = AmbientSoundController.field_e + 1;
            if (32 != AmbientSoundController.field_e) {
              return;
            }
            if (ChecksumAndOverlayState.isGameOverlayActive(0)) {
              OfflineSessionAndSaveSupport.returnFromOfflinePlayToLogin((byte) -88);
              if (var3 != 0) {
                EditableTextField.returnFromOfflinePlayToAccountPrompt((byte) -83);
              }
            } else {
              EditableTextField.returnFromOfflinePlayToAccountPrompt((byte) -83);
            }
            DiskCacheWorker.field_b = 2;
            if (var3 == 0) {
              return;
            }
          }
          if (DefaultTextWidgetRenderer.field_o != PcmOutputWorker.activeScreenId) {
            AmbientSoundController.field_e = AmbientSoundController.field_e + 1;
            if (16 <= AmbientSoundController.field_e &&
              DefaultTextWidgetRenderer.field_o == 3 &&
              PcmOutputWorker.activeScreenId == 1 &&
              DirectByteStorage.field_g) {
              if (EditableTextField.field_Q >= 0 &&
                ~ContentTransitionDialog.field_jb != ~EditableTextField.field_Q) {
                ContentTransitionDialog.field_jb = EditableTextField.field_Q;
                if (var3 != 0) {
                  ContentTransitionDialog.field_jb = 0;
                }
              } else {
                ContentTransitionDialog.field_jb = 0;
              }
              DirectByteStorage.field_g = false;
              if (!(DequeWidgetContainer.field_A >= 0) ||
                AccountNameAvailabilityValidator.field_r == DequeWidgetContainer.field_A) {
                AccountNameAvailabilityValidator.field_r = 0;
                if (var3 != 0) {
                  AccountNameAvailabilityValidator.field_r = DequeWidgetContainer.field_A;
                }
              } else {
                AccountNameAvailabilityValidator.field_r = DequeWidgetContainer.field_A;
              }
            }
            if (32 != AmbientSoundController.field_e) {
              return;
            }
            if (DefaultTextWidgetRenderer.field_o == 2) {
              ContactAndAchievementSupport.field_r = null;
            }
            if (DefaultTextWidgetRenderer.field_o == 1) {
              PreviewAndSpriteDecodeState.clearCharacterPreviewSprites(0);
            }
            DefaultTextWidgetRenderer.field_o = PcmOutputWorker.activeScreenId;
            GameConnectionState.field_b = DefaultTextWidgetRenderer.field_o;
            AmbientSoundController.field_e = 0;
            if (DefaultTextWidgetRenderer.field_o != 0) {
              return;
            }
            if (!LevelSelectionAndSoundState.field_e) {
              return;
            }
            NineSliceFrame.playUiSoundEffect(6, 4);
            LevelSelectionAndSoundState.field_e = false;
            if (var3 == 0) {
              return;
            }
          }
          if (DefaultTextWidgetRenderer.field_o != -1) {
            if (8 == DefaultTextWidgetRenderer.field_o ||
              DefaultTextWidgetRenderer.field_o == 9) {
              GameApplet.screens[8].tickMenuScreen(9504);
              GameApplet.screens[9].tickMenuScreen(9504);
              if (var3 == 0) {
                return;
              }
            }
            if (DefaultTextWidgetRenderer.field_o == 10 ||
              11 == DefaultTextWidgetRenderer.field_o) {
              GameApplet.screens[10].tickMenuScreen(9504);
              GameApplet.screens[11].tickMenuScreen(9504);
              if (var3 == 0) {
                return;
              }
            }
            if (3 != DefaultTextWidgetRenderer.field_o) {
              GameApplet.screens[DefaultTextWidgetRenderer.field_o].tickMenuScreen(9504);
              if (var3 == 0) {
                return;
              }
            }
            GameApplet.screens[3].tickMenuScreen(9504);
            GameApplet.screens[14].tickMenuScreen(9504);
            if (var3 == 0) {
              return;
            }
          }
          HighscoreSubmission.field_m.tickLevelSession(param0 + 21);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "TorChallenge.O(" + param0 + ')');
        }
    }

    final void disposeClient(int param0) {
        int var2_int = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          HighscoreQuery.disposeAudioOutputs(4);
          if (AppletAndFullscreenState.field_d != null) {
            PasswordFieldRenderer.leaveFullscreenAndRestoreCanvas((byte) -94);
          }
          var2_int = -126 / ((11 - param0) / 36);
          MenuSelectionInput.releaseGameResources(-94);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "TorChallenge.J(" + param0 + ')');
        }
    }

    private final void loadEnemyAnimationFrames(boolean param0) {
        Sprite[] array$0 = null;
        Sprite[] array$1 = null;
        int stackIn_12_0 = 0;
        int stackIn_16_0 = 0;
        int stackIn_32_0 = 0;
        int stackIn_34_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int[] var3 = null;
        int[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var6Lifetime1;
        int var7Lifetime1;
        var9 = field_F ? 1 : 0;
        try {
          var2_int = RadialSelectorRenderer.isGameFeatureEnabled(124, 0) ? 1 : 0;
          this.loadRunnerAnimationFrames(83, var2_int != 0);
          StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[2]] = SpriteLoader.loadSpriteFramesByName(-128, "spitter", "", SingleChildWidgetContainer.field_C);
          PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 69, StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[2]]);
          StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[7]] = SpriteLoader.loadSpriteFramesByName(-127, "spittle", "", SingleChildWidgetContainer.field_C);
          PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 85, StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[7]]);
          if (!param0) {
            this.tickGame((byte) 102);
          }
          StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[3]] = SpriteLoader.loadSpriteFramesByName(-127, "thudder", "", SingleChildWidgetContainer.field_C);
          PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 46, StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[3]]);
          StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[4]] = SpriteLoader.loadSpriteFramesByName(-127, "rocketeer", "", SingleChildWidgetContainer.field_C);
          PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 114, StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[4]]);
          StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[5]] = SpriteLoader.loadSpriteFramesByName(-127, "slimer", "", SingleChildWidgetContainer.field_C);
          PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 65, StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[5]]);
          StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[6]] = SpriteLoader.loadSpriteFramesByName(-127, "grinder", "", SingleChildWidgetContainer.field_C);
          PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 21, StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[6]]);
          StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[22]] = SpriteLoader.loadSpriteFramesByName(-128, "rock", "", SingleChildWidgetContainer.field_C);
          PointerAndTowerProjectionSupport.trimSpriteTransparentBorders((byte) 56, StrongCacheEntry.field_x[AccountRegistrationPanel.field_T[22]]);
          var3 = new int[8];
          var4 = new int[8];
          var5 = 0;
          do {
            if (var5 >= 8) {
              var5 = 0;
              break;
            }
            var3[var5] = StrongCacheEntry.field_x[var5].length / 8;
            var4[var5] = var3[var5] / 3;
            var5++;
          } while (var9 == 0);
          while (true) {
            stackIn_12_0 = 8;
            boolean decompiledFrameRemainder0 = true;
            if (stackIn_12_0 > var5) {
              stackIn_32_0 = 1;
              decompiledFrameRemainder0 = (var9 == 0);
              if (decompiledFrameRemainder0) {
                var6 = stackIn_32_0;
                scanLoop1: while (true) {
                  stackIn_16_0 = ~var6;
                  if (stackIn_16_0 > -9) {
                    stackIn_12_0 = 0;
                    var7 = stackIn_12_0;
                    while (var7 < 3) {
                      array$0 = new Sprite[NineSliceFrame.field_b[var6][var5][var7]];
                      TowerProjectionSetup.field_d[var5][var6][var7] = array$0;
                      stackIn_16_0 = 0;
                      var8 = stackIn_16_0;
                      while (NineSliceFrame.field_b[var6][var5][var7] > var8) {
                        TowerProjectionSetup.field_d[var5][var6][var7][var8] = StrongCacheEntry.field_x[var5][var8 + var7 * var4[var5] + var6 * var3[var5]];
                        var8++;
                      }
                      var7++;
                    }
                    var6++;
                    continue scanLoop1;
                  }
                  break;
                }
                var5++;
                continue;
              }
            }
            if (decompiledFrameRemainder0) {
              stackIn_32_0 = 0;
            }
            var5 = stackIn_32_0;
            scanLoop2: while (true) {
              stackIn_34_0 = var5;
              if (stackIn_34_0 < 8) {
                if (var9 != 0) {
                  return;
                }
                var6Lifetime1 = 0;
                while (var6Lifetime1 < 3) {
                  array$1 = new Sprite[NineSliceFrame.field_b[0][var5][var6Lifetime1]];
                  TowerProjectionSetup.field_d[var5][0][var6Lifetime1] = array$1;
                  stackIn_34_0 = 0;
                  var7Lifetime1 = stackIn_34_0;
                  while (var7Lifetime1 < NineSliceFrame.field_b[0][var5][var6Lifetime1]) {
                    TowerProjectionSetup.field_d[var5][0][var6Lifetime1][var7Lifetime1] = TowerProjectionSetup.field_d[var5][1][var6Lifetime1][var7Lifetime1];
                    var7Lifetime1++;
                  }
                  var6Lifetime1++;
                }
                var5++;
                continue scanLoop2;
              }
              break;
            }
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "TorChallenge.M(" + param0 + ')');
        }
    }

    final static boolean isGuestMode(int param0) {
        RuntimeException var1 = null;
        boolean stackIn_4_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -1592) {
            field_H = (ModalDialogHost) null;
          }
          stackIn_4_0 = SavedGameLoadRequest.field_m;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "TorChallenge.I(" + param0 + ')');
        }
    }

    final void clearClientResources(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          TorChallenge.clearClientDialogAndQueueStatics(1);
          IntrusiveDeque.resetStaticState(25840);
          ResourceArchive.clearStaticReferences(11446);
          NoticeTextAndSoundState.clearStaticReferences(64);
          TowerEntityAndLevelState.clearStaticReferences((byte) -106);
          LoopingSoundAndInputSupport.clearStaticReferences((byte) -55);
          LoginAndClientSupport.clearStaticReferences(-93);
          ClientTimingAndPacketState.clearStaticReferences(false);
          ArchiveAndInterfaceSupport.clearStaticReferences(123);
          EnemyIndexAndChatSupport.resetStaticState((byte) -100);
          GameClientBase.clearArchiveAndStatusResources(127);
          ClientException.clearStaticReferences(640);
          GameApplet.clearAppletShellReferences((byte) -57);
          AsyncUrlDownload.clearChatPreviewAndMenuReferences(25910);
          GameKeyHandler.clearStaticReferences((byte) -36);
          MouseInputHandler.clearStaticReferences((byte) -79);
          MouseWheelInput.clearNoticeTextReference(-117);
          if (param0 < 103) {
            TorChallenge.pollAccountCreationWithTextInputs((String) null, true, -106, 32, (String) null, (String) null, -51);
          }
          SoftwareRasterizer.clearStaticReferences();
          BitmapFont.clearStaticReferences();
          InterfaceAndGamePacketState.clearStaticReferences((byte) 26);
          FrameTimingAndBossAssets.clearStaticReferences(250);
          PacketBuffer.clearStaticReferences(128);
          ClientTimingAndPlayback.clearStaticReferences((byte) -99);
          HealthIconAndSpriteBuffers.clearStaticReferences((byte) -116);
          GameOverlayController.clearStaticReferences(true);
          LoadingDialogAndSpriteEffects.clearStaticReferences(0);
          BenefitsAndTileCollisionState.clearStaticReferences((byte) -52);
          AmbientSoundController.clearStaticReferences(0);
          LevelProgressAndHelpState.clearStaticReferences(23801);
          EmailAndAppletSupport.resetStaticState((byte) -74);
          ReceivedChatMessage.clearChatAndSoundReferences(-14471);
          TowerSoundAndEffectState.resetStaticState(false);
          AudioVolumeControls.clearStaticReferences(-126);
          AppletAndFullscreenState.clearStaticReferences(10);
          FrameTimer.clearStaticReferences(118);
          RasterBuffer.clearStaticReferences(-15721);
          ArchiveLoadProgress.clearStaticReferences((byte) 96);
          FullscreenFocusCanvas.clearStaticReferences(0);
          ViewportSizingController.clearStaticReferences((byte) 79);
          SoundCache.clearStaticReferences(-26193);
          GameScreen.clearGameScreenStatics(1);
          TowerLevelSession.clearLevelSessionStatics(10);
          SpriteLoader.clearStaticReferences(-89);
          PointerAndTowerProjectionSupport.clearStaticReferences(2316);
          PreviewAndSpriteDecodeState.clearStaticReferences(-38);
          ArchiveNetworkClient.resetStaticState(0);
          DiskCacheWorker.clearStaticReferences(-98);
          ArchiveSourceManager.clearStaticReferences(122);
          BufferedCacheFile.clearStaticReferences(true);
          BufferedSocket.resetStaticState(true);
          IntrusiveNode.clearStaticReferences((byte) -92);
          MidiPcmStream.clearMidiSharedResources(128);
          MusicPatchNode.clearStaticReferences(false);
          MidiFileReader.clearStaticReferences();
          MusicPatchPcmStream.clearSpriteAndAudioReferences(16);
          AudioOutput.clearStaticReferences();
          CrossfadingMidiPcmStream.clearMusicAndLookupReferences(false);
          LoginAndHighscoreState.clearStaticReferences((byte) 106);
          MenuSelectionInput.clearStaticReferences((byte) -82);
          ContactAndAchievementSupport.clearContactAndAchievementReferences(true);
          NineSliceFrame.clearStaticReferences(38);
          TourAndOverlayState.clearStaticReferences(-1);
          PacketDiagnostics.clearStaticReferences(255);
          LevelEntity.clearLevelEntityStatics(true);
          TowerSceneRenderer.clearStaticReferences((byte) 125);
          ArchiveIndex.clearStaticReferences((byte) 106);
          GzipDecoder.clearStaticReferences((byte) 102);
          ArchiveProvider.clearStaticReferences(-102);
          BenefitsAndLoginState.clearStaticReferences(true);
          AchievementAndSoundSupport.clearSharedMenuAndAudioReferences((byte) 113);
          CommonInterfaceAssets.clearStaticReferences((byte) 95);
          ModalDialogHost.clearDeclaredStaticReferences((byte) 69);
          AccountCreationResultPanel.resetDeclaredStaticReferences(255);
          ProgressDialog.releaseDeclaredStaticReferences(4210752);
          StandardContentDialog.discardDeclaredStaticReferences(-118);
          ProgressMessageDialog.discardDeclaredStaticReferences(104);
          AccountRegistrationPanel.clearDeclaredStaticReferences(-110);
          GuestPlayConfirmationForm.resetDeclaredStaticState(99);
          LoginPanel.clearDeclaredStaticReferences((byte) -86);
          DisplayNameSelectionPanel.clearStaticReferences(false);
          AccountInputValue.clearAccountInputStatics(-1);
          TooltipAndWidgetTheme.clearStaticReferences(23592);
          BenefitsButtonHighlight.clearStaticReferences(120);
          SynthesizerVoice.clearStaticReferences();
          VorbisSample.clearStaticReferences();
          VorbisFloor.clearStaticReferences();
          LoadingStatusAndSavePackets.clearStaticReferences((byte) 104);
          OverlayLayoutState.clearStaticReferences(32097);
          CollectedSealAndAchievementState.clearStaticReferences((byte) 124);
          SpriteDecodeAndPreviewSupport.clearStaticReferences((byte) 103);
          RankingBufferAndRotationSupport.clearStaticReferences((byte) 126);
          IsaacPacketBuffer.clearDeclaredStaticReferences(6);
          TowerEntityRenderState.clearStaticReferences(0);
          IndexedSpriteState.clearStaticReferences(-108);
          SpriteState.clearStaticReferences(false);
          DualLinkNode.clearSharedMenuSupportArrays((byte) 68);
          PolygonScanlineState.clearStaticReferences();
          OfflineSessionAndSaveSupport.clearStaticReferences(0);
          SavedProgressAndConnectionStatus.clearSavedProgressAndStatusReferences(-14282);
          TowerProjectionSetup.clearStaticReferences(44);
          LoginCredentialKind.clearStaticReferences(98);
          LoginCredentials.clearDeclaredStaticReferences(68);
          TowerAndMenuAssets.clearStaticReferences((byte) -13);
          AccountAndRankingSupport.clearStaticReferences(0);
          TowerAndBossState.resetStaticState((byte) -88);
          IntHashTable.clearStaticReferences(1);
          ByteStorage.clearHudAndSelectionReferences(8727);
          RankingAndTowerRenderState.clearStaticReferences((byte) -48);
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.clearStaticReferences(-113);
          IsaacRandom.resetStaticState(91);
          PcmOutputWorker.clearStaticReferences(6);
          SocketArchiveNetworkClient.clearStaticReferences(-25984);
          DualLinkNodeDeque.clearStaticReferences(16711680);
          NetworkArchiveRequest.clearStaticReferences(117);
          SectorCacheStore.clearStaticReferences((byte) -64);
          DiskArchiveRequest.clearDeclaredStaticReferences((byte) 99);
          CachedArchiveSource.clearStaticReferences(false);
          RandomAccessCacheFile.clearStaticReferences(0);
          HuffmanAndNoticeSupport.resetStaticState(2048);
          ArchiveRequest.clearClientInputReferences(true);
          TowerPassageAndCombatState.clearStaticReferences(-9386);
          FullscreenStatusDialog.releaseDeclaredStaticReferences(-25725);
          KeyboardAndLoginSupport.clearKeyboardAndLoginResources((byte) -50);
          DefaultTextWidgetRenderer.clearTextFieldSharedReferences((byte) 46);
          TriangleRasterViewport.clearStaticReferences();
          ConnectionAndVolumeSupport.clearStaticReferences(-128);
          LogoMeshMaterial.clearRegistrationLabelReferences(true);
          TriangleMesh.clearStaticReferences(606002657);
          GameProgressAndPlayerNameSupport.clearStaticReferences((byte) -119);
          AssetAndAccountSupport.clearStaticReferences((byte) -55);
          LocalizedClientText.clearStaticReferences(106);
          TowerAndPanelRenderSupport.clearStaticReferences(false);
          TowerWallArtwork.clearTowerWallArtworkStatics(-7604);
          WidgetStyleProperties.clearStaticReferences(-8796);
          DualLinkNodeHashTable.clearStaticReferences(2432);
          DelegatingCanvas.clearStaticReferences(false);
          ChecksumAndOverlayState.clearStaticReferences(false);
          ReflectionCheckRequest.clearStaticReferences(-16742);
          LevelDecoder.clearStaticReferences(3);
          GameSocketAndScoreSupport.clearStaticReferences(887316838);
          CheckboxRenderer.clearConnectionFailureResources(false);
          StatefulWidgetStyle.resetStaticState((byte) -79);
          RadialSelectorRenderer.clearStaticReferences(28215);
          MarkedSliderRenderer.clearStaticReferences(2);
          TextLayout.clearMenuAndNameReferences(-27840);
          UiComponent.clearStaticReferences(107);
          InteractiveWidget.clearStaticReferences(true);
          SingleChildWidgetContainer.clearDeclaredStaticReferences(1);
          ResizableModalDialog.clearStaticReferences(false);
          ModalDialog.clearDeclaredStaticReferences(0);
          DequeWidgetContainer.resetStaticState(-10365);
          IntrusiveDequeCursor.clearDequeCursorStatics((byte) -40);
          BenefitsAndVictoryAssets.resetStaticState(0);
          WhirlpoolAndBrowserSupport.clearStaticReferences(-4);
          QuickChatPhrase.clearStaticReferences(116);
          LevelSelectionAndSoundState.resetStaticState(0);
          QuickChatPhraseArchive.clearSceneAndMusicReferences(false);
          WeightedLruCache.clearStaticReferences(-98);
          ClientClockAndInterfaceSupport.clearStaticReferences(-106);
          HuffmanDecoder.clearStaticReferences(32);
          SpriteAndPanelRenderSupport.clearStaticReferences((byte) -5);
          RasterStateAndInterfaceResources.clearInterfaceResources((byte) 33);
          SocketConnector.clearStaticReferences(-26425);
          ProxyAuthenticationRequiredException.clearStaticReferences(-38);
          NanoFrameTimer.clearStaticReferences((byte) 126);
          ImageProducerRasterBuffer.clearCanvasAndLevelResources(15752);
          DisplayMode.clearStaticReferences(75);
          MidiNoteMask.clearStaticReferences(2);
          TextLayoutAndKeySprites.clearStaticReferences(102);
          AchievementPopupEntry.resetStaticState(-31397);
          WhirlpoolHasher.clearLogoAndClientReferences(0);
          MusicPatch.clearStaticReferences(1012);
          MusicPatchEnvelope.clearBenefitsAndRegistrationReferences(true);
          LabeledWidgetContainer.releaseDeclaredStaticReferences(0);
          ValidatedTextField.resetStaticState((byte) 96);
          EditableTextField.clearDeclaredStaticReferences(65);
          ContentTransitionDialog.releaseDeclaredStaticReferences(5);
          StripedProgressWidget.clearDeclaredStaticReferences((byte) 123);
          NameSuggestionsPanel.clearSharedTextReferences(true);
          RichTextWidget.clearDeclaredStaticReferences(-1);
          ValidationStatusIcon.clearDeclaredStaticReferences((byte) 87);
          ValidationStatusWidget.clearSharedSpriteAndLoginReferences(112);
          CheckboxWidget.clearDeclaredStaticReferences(-110);
          NoticeAndArchiveSupport.clearStaticReferences((byte) -116);
          RegistrationAgreementPane.clearDeclaredStaticReferences((byte) -36);
          RadialSelectorWidget.clearDeclaredStaticReferences(-15087);
          MarkerSliderWidget.clearSliderSharedResources(false);
          SoundFilter.clearStaticReferences();
          MenuAndAccountSupport.clearStaticReferences(3366);
          DirectByteStorage.resetStaticState(10166);
          RichTextLayout.clearStaticReferences(-3);
          GrowableIntArray.clearMenuLayoutReferences(128);
          DraggableWidgetContainer.clearDeclaredStaticReferences((byte) 50);
          QuickChatFieldType.clearStaticReferences(true);
          IterableNodeHashTable.clearStaticReferences(0);
          SecondaryNodeDeque.resetStaticState((byte) -103);
          WeightedCacheEntry.clearCacheEntryStatics(18972);
          StrongCacheEntry.clearTowerSpriteReferences((byte) -114);
          ProxySocketConnector.clearDeclaredStaticReferences(67);
          MenuFontResources.clearStaticReferences((byte) 75);
          NodeHashTableIterator.clearSharedClientAssets(-1);
          SecondaryNodeDequeIterator.clearStaticReferences(640);
          HighscoreQuery.resetStaticState(true);
          HighscoreSubmission.clearStaticReferences(65535);
          RosterEntryAndVolumeSupport.clearStaticReferences(68);
          SoundEffectPlayback.clearSpriteAndSoundReferences((byte) -83);
          ShortValueRequest.resetStaticState(true);
          ButtonSpriteRenderer.clearStaticReferences((byte) 110);
          LinkTextRenderer.clearStaticReferences(-13978);
          TextFieldFrameRenderer.resetStaticState((byte) -88);
          PasswordFieldRenderer.clearStaticReferences(42);
          AchievementAndSavedProgressSupport.clearStaticReferences(19199);
          AlphaWidgetContainer.clearEntityAndRankingReferences(-1);
          ContactEntry.clearStaticReferences(false);
          RankingQuery.clearDeclaredStaticReferences((byte) 126);
          ArchiveLoadRequirement.clearStaticReferences(true);
          AchievementStateRequest.clearStaticReferences(4707);
          AchievementSubmission.clearDeclaredStaticReferences((byte) -60);
          LevelProgressRequest.clearStaticReferences(127);
          LevelResultSubmission.clearDeclaredStaticReferences((byte) -128);
          SavedGameLoadRequest.clearStaticReferences(237);
          SavedGameUpdate.clearSharedLevelReference((byte) 121);
          AccountRequestState.clearStaticReferences((byte) -116);
          AccountServiceResult.clearStoryAndLevelResources(-124);
          EmailAvailabilityResult.clearStaticReferences(-44);
          GameConnectionState.clearStaticReferences(-113);
          DelayedGamePacket.clearDeclaredStaticReferences((byte) -75);
          DialogMessagePane.clearDeclaredStaticReferences(15638);
          LoginMethodPreference.clearStaticReferences(false);
          NumericLoginCredentials.releaseDeclaredStaticReferences(-7345);
          AlternateNumericLoginCredentials.clearStaticReferences(12);
          EmailLoginCredentials.clearStaticReferences(61);
          FullscreenNoticeType.clearStaticReferences(256);
          SavedRasterState.resetStaticState(8192);
          WidgetStyleLayer.clearStaticReferences(-909082559);
          TextLineMetrics.clearStaticReferences((byte) -81);
          AccountNameAvailabilityValidator.clearStaticReferences(-14298);
          PasswordValidator.resetStaticState(1);
          EmailFormatValidator.clearStaticReferences(8);
          ConfirmedEmailAvailabilityValidator.clearClientResourceReferences((byte) 102);
          AgeValidator.clearStaticReferences(68);
          MatchingFieldValidator.clearDeclaredStaticReferences((byte) -113);
          TowerProjectionAndSpriteState.clearPacketReaderSharedReferences(true);
          TextHotspotBounds.clearDeclaredStaticReferences((byte) 79);
          FieldValidationStatus.clearValidationAndUiResources(10);
          DebouncedFieldValidator.clearStaticReferences((byte) -125);
          EmailValidationError.clearDataServerStatusText(-57);
          this.field_w = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "TorChallenge.P(" + param0 + ')');
        }
    }

    static {
        field_I = null;
        field_E = 0;
        field_G = 640;
    }
}
