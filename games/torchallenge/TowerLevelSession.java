/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TowerLevelSession {
    int field_h;
    private boolean field_f;
    static IntrusiveDeque field_b;
    private int field_k;
    private int field_e;
    private boolean field_g;
    static int[] field_l;
    private int field_i;
    static String field_d;
    private int field_a;
    private int field_j;
    static PcmSample[][] field_c;

    final void drawLevelFrame(int param0) {
        int stackIn_34_0;
        int stackIn_34_1;
        int stackIn_34_2;
        int stackIn_34_3;
        String stackIn_34_4;
        String stackIn_34_5;
        int stackIn_34_6;
        boolean stackIn_36_7 = false;
        int var2;
        long var3;
        long var5;
        int var7;
        String var8;
        String var9;
        var7 = TorChallenge.field_F ? 1 : 0;
        if (DefaultTextWidgetRenderer.field_o != 13 &&
          !LevelSelectionAndSoundState.field_b) {
          if (!MenuAndAccountSupport.field_b) {
            var2 = TowerEntityAndLevelState.field_e;
            if (ReflectionCheckRequest.field_x) {
              var2 = (var2 - 6) * 2 + 1;
            }
            SpriteAndPanelRenderSupport.field_i.rebuildTowerColumnProjection((byte) 119);
            SpriteAndPanelRenderSupport.field_i.buildCroppedTowerSpriteCache(param0 - 46, var2);
            MenuAndAccountSupport.field_b = true;
          }
          if (BenefitsAndTileCollisionState.field_i) {
            SoftwareRasterizer.saveClip(ArchiveRequest.field_w);
          }
          SpriteAndPanelRenderSupport.field_i.drawTowerScene(true, 18, true, (Sprite) null, 3, RichTextWidget.field_R, DualLinkNodeHashTable.field_g, ConfirmedEmailAvailabilityValidator.field_u, MarkedSliderRenderer.field_d);
          NodeHashTableIterator.field_j = null;
          SpriteAndPanelRenderSupport.field_i.drawTowerScene(true, 18, true, (Sprite) null, 6, RichTextWidget.field_R, DualLinkNodeHashTable.field_g, ConfirmedEmailAvailabilityValidator.field_u, MarkedSliderRenderer.field_d);
          SpriteAndPanelRenderSupport.field_i.drawTowerScene(true, 18, true, (Sprite) null, 2, RichTextWidget.field_R, DualLinkNodeHashTable.field_g, ConfirmedEmailAvailabilityValidator.field_u, MarkedSliderRenderer.field_d);
          if (BenefitsAndTileCollisionState.field_i) {
            SoftwareRasterizer.restoreClip(ArchiveRequest.field_w);
          }
          if (param0 != 48) {
            this.queueRunScoreSubmission((byte) -13);
          }
          if (!ClientTimingAndPlayback.field_a) {
            BufferedSocket.field_p.projectEntityBoundsToScreen(this.field_e, RichTextWidget.field_R, BufferedSocket.field_p.field_B, BufferedSocket.field_p.y, BufferedSocket.field_p.x, 0, 2657, BufferedSocket.field_p.field_u);
            BufferedSocket.field_p.drawLevelEntity((byte) -126, RichTextWidget.field_R, this.field_e);
            WeightedCacheEntry.drawAttackHitPuffs(RichTextWidget.field_R, this.field_e, param0 ^ 119);
            if (RichTextWidget.field_O) {
              RegistrationAgreementPane.prepareMenuBackground(GameApplet.field_o, true);
              RichTextWidget.field_O = false;
            }
            if (!ReflectionCheckRequest.field_x) {
              if (ShortValueRequest.field_l <= 0) {
                ByteStorage.drawTowerHud(0, 0, (byte) 90, true, 0);
              } else {
                ByteStorage.drawTowerHud(0, 0, (byte) 104, true, 2);
              }
            } else {
              ByteStorage.drawTowerHud(0, 0, (byte) 55, true, 1);
            }
            if (RichTextLayout.field_g >= 2) {
              var8 = "FPS:" + WhirlpoolAndBrowserSupport.field_e;
              ArchiveIndex.field_x.drawRightAligned(var8, 636, 80, 0, -1);
              var3 = Runtime.getRuntime().totalMemory();
              var5 = Runtime.getRuntime().freeMemory();
              var9 = (-var5 + var3) / 1024L + " kB / " + var3 / 1024L + " kB";
              ArchiveIndex.field_x.drawRightAligned(var9, 636, 100, 0, -1);
              if (RadialSelectorRenderer.isGameFeatureEnabled(84, 0)) {
                ArchiveIndex.field_x.drawRightAligned("" + RegistrationAgreementPane.field_J, 636, 120, 0, -1);
              }
            }
            stackIn_34_0 = 140;
            stackIn_34_1 = InteractiveWidget.field_I;
            stackIn_34_2 = 320;
            stackIn_34_3 = 384;
            stackIn_34_4 = FieldValidationStatus.field_d;
            stackIn_34_5 = GameProgressAndPlayerNameSupport.field_c;
            stackIn_34_6 = 127;
            stackIn_36_7 = (DebouncedFieldValidator.field_b) || (PasswordFieldRenderer.field_z);
            SingleChildWidgetContainer.drawTooltipTransitionWithIntGuard(stackIn_34_0, stackIn_34_1, stackIn_34_2, stackIn_34_3, stackIn_34_4, stackIn_34_5, stackIn_34_6, stackIn_36_7);
          }
          if (ClientTimingAndPlayback.field_a &&
            BufferedSocket.field_p != null) {
            BufferedSocket.field_p.projectEntityBoundsToScreen(DualLinkNodeHashTable.field_g, RichTextWidget.field_R, BufferedSocket.field_p.field_B, BufferedSocket.field_p.y, BufferedSocket.field_p.x, BufferedSocket.field_p.type, 2657, BufferedSocket.field_p.field_u);
            BufferedSocket.field_p.updatePlayerAnimationFrame(false, false);
            BufferedSocket.field_p.drawLevelEntity((byte) -86, RichTextWidget.field_R, DualLinkNodeHashTable.field_g);
          }
          this.drawAchievementNotification((byte) 6);
          return;
        }
        SoftwareRasterizer.clearRaster();
    }

    final void queueRunScoreSubmission(byte param0) {
        if (ArchiveIndex.field_o > 0 &&
          !PasswordValidator.field_p &&
          null == EnemyIndexAndChatSupport.field_a) {
          EnemyIndexAndChatSupport.field_a = IntHashTable.submitHighscore(GameScreen.field_c, IsaacPacketBuffer.field_x, new int[]{ArchiveIndex.field_o}, (byte) 77, 31, LoginAndClientSupport.field_d, HighscoreQuery.field_z, 65504, 3);
        }
        int var2 = 123 % ((param0 - 34) / 54);
    }

    final static void loadStartupLogoMeshesAndMaterials(int param0, ResourceArchive param1) {
        int var3 = 0;
        int var4 = 0;
        TriangleMesh var5 = null;
        int[] var6 = null;
        int var7 = 0;
        IsaacPacketBuffer var8 = null;
        int var9 = 0;
        IsaacPacketBuffer var10 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var4Lifetime1;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          var8 = new IsaacPacketBuffer(param1.getFileByName(-2, "", "logo.fo3d"));
          var10 = var8;
          if (param0 != -2681) {
            return;
          }
          var3 = var10.readUnsignedByte(-119);
          var10.beginBitAccess(8);
          FullscreenNoticeType.field_h = RankingQuery.decodeStartupLogoMaterials(-8191, var10);
          InterfaceAndGamePacketState.field_a = new TriangleMesh[var3];
          OverlayLayoutState.field_d = new int[var3][];
          for (var4 = 0; var3 > var4; var4++) {
            InterfaceAndGamePacketState.field_a[var4] = RandomAccessCacheFile.decodeLogoMesh(var8, (byte) -25);
          }
          var10.endBitAccess(8);
          var9 = 0;
          var4Lifetime1 = var9;
          while (var9 < var3) {
            var5 = InterfaceAndGamePacketState.field_a[var9];
            var5.scaleVertices(6, 6, param0 + 2682, 6, 1);
            var5.computeBoundsIfNeeded(-101);
            var6 = new int[]{var5.field_e + var5.field_p >> 1, var5.field_K + var5.field_N >> 1, var5.field_h + var5.field_B >> 1};
            OverlayLayoutState.field_d[var9] = var6;
            var5.translateVertices((byte) 109, -var6[0], -var6[2], -var6[1]);
            var9++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_12_0 = var2;
          stackIn_12_1 = new StringBuilder().append("wl.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final void tickLevelSession(int param0) {
        int stackIn_6_0 = 0;
        int stackIn_180_0 = 0;
        boolean stackIn_182_1 = false;
        int var2;
        int var3;
        int var4;
        int var5;
        var5 = TorChallenge.field_F ? 1 : 0;
        if (!GameClientBase.isOfflineMode(-112)) {
          stackIn_6_0 = (UiComponent.field_o <= 0) ? 1 : 0;
        } else {
          stackIn_6_0 = 1;
        }
        var2 = stackIn_6_0;
        QuickChatPhraseArchive.updateSceneMusicTrack(16);
        TowerAndPanelRenderSupport.clearTowerSceneCaches(false);
        AccountServiceResult.field_k = AccountServiceResult.field_k + 1;
        AccountInputValue.field_h = AccountInputValue.field_h + 1;
        if (!(TooltipAndWidgetTheme.field_a <= 4) ||
          AccountInputValue.field_h % 200 == 0 &&
          !(TooltipAndWidgetTheme.field_a <= 0) &&
          !GameKeyHandler.field_b) {
          TowerAndBossState.field_d = 200;
          TooltipAndWidgetTheme.field_a = TooltipAndWidgetTheme.field_a - 1;
        }
        if (ResourceArchive.field_b > 0) {
          ResourceArchive.field_b = ResourceArchive.field_b - 1;
        }
        FullscreenFocusCanvas.field_c = FullscreenFocusCanvas.field_c + 1;
        SpriteDecodeAndPreviewSupport.field_d = SpriteDecodeAndPreviewSupport.field_d + 1;
        if (0 < TowerAndBossState.field_d) {
          TowerAndBossState.field_d = TowerAndBossState.field_d - 1;
        }
        if (CheckboxWidget.field_S % 32 == 0) {
          CheckboxWidget.field_S = 0;
        }
        if (SpriteDecodeAndPreviewSupport.field_d >= 8) {
          SpriteDecodeAndPreviewSupport.field_d = 0;
        }
        CheckboxWidget.field_S = CheckboxWidget.field_S + 1;
        if (SocketConnector.field_k <= 0) {
          this.field_j = this.field_j + 1;
          if (this.field_j > 100) {
            BufferedSocket.field_p.x = BufferedSocket.field_p.field_r;
            BufferedSocket.field_p.y = BufferedSocket.field_p.field_f;
            if (!GameClientBase.isOfflineMode(-114)) {
              this.queueRunScoreSubmission((byte) -39);
            }
            DirectByteStorage.saveCurrentTowerProgress(true, true, true);
            ContactAndAchievementSupport.evaluateRunAchievements((byte) -82);
            RegistrationAgreementPane.stopAmbientSoundLoops(true);
            LoopingSoundAndInputSupport.stopPositionalSoundLoop(126);
            LoopingSoundAndInputSupport.stopTimedSoundLoop(-121);
            if (UiComponent.field_o <= 0) {
              ViewportSizingController.field_o = true;
            } else {
              ViewportSizingController.field_o = false;
            }
            ShortValueRequest.startSceneTransition(6, true);
            return;
          }
        }
        BufferedSocket.field_p.resetEntityFrameFlags(96);
        while (DequeWidgetContainer.pollKeyboardEvent((byte) 120)) {
          LoginAndClientSupport.field_d = LoginAndClientSupport.field_d ^ 1 << ArchiveIndex.field_o;
          GameProgressAndPlayerNameSupport.field_a = GameProgressAndPlayerNameSupport.field_a - BenefitsAndTileCollisionState.field_j;
          HighscoreQuery.field_z = HighscoreQuery.field_z ^ 1 << ArchiveIndex.field_o;
          DiskArchiveRequest.field_z = DiskArchiveRequest.field_z - 1;
          if (this.field_f &&
            IntrusiveDequeCursor.field_c[82] &&
            ModalDialog.field_J == 11) {
            SocketConnector.field_k = 3;
            ClientTimingAndPlayback.field_a = true;
            LoginAndClientSupport.field_d = LoginAndClientSupport.field_d + 64;
            GameProgressAndPlayerNameSupport.field_a = GameProgressAndPlayerNameSupport.field_a + 128;
            PasswordValidator.field_p = true;
          }
          if (ModalDialog.field_J == 13) {
            MenuAndAccountSupport.selectGameMenu(1, (byte) -110, false);
            FullscreenFocusCanvas.field_j = true;
            return;
          }
          if (this.field_f &&
            1 == ModalDialog.field_J) {
            DiskArchiveRequest.field_z = DiskArchiveRequest.field_z + 256;
            if (AccountAndRankingSupport.field_h) {
              AccountAndRankingSupport.field_h = false;
            } else {
              AccountAndRankingSupport.field_h = true;
            }
            PasswordValidator.field_p = true;
            HighscoreQuery.field_z = HighscoreQuery.field_z - 64;
          }
          if (this.field_f &&
            ModalDialog.field_J == 2) {
            BenefitsAndTileCollisionState.field_j = BenefitsAndTileCollisionState.field_j - 32;
            IsaacPacketBuffer.field_x = IsaacPacketBuffer.field_x + 128;
            if (!ContactAndAchievementSupport.field_u) {
              ContactAndAchievementSupport.field_u = true;
            }
            PasswordValidator.field_p = true;
          }
          if (!this.field_f) {
            continue;
          }
          if (3 != ModalDialog.field_J) {
            continue;
          }
          GameScreen.field_c = GameScreen.field_c - 32;
          GameProgressAndPlayerNameSupport.field_f = GameProgressAndPlayerNameSupport.field_f + 64;
          if (!IntrusiveDequeCursor.field_a) {
            IntrusiveDequeCursor.field_a = true;
          }
          PasswordValidator.field_p = true;
          ContactAndAchievementSupport.field_u = false;
        }
        if (this.field_f &&
          IntrusiveDequeCursor.field_c[19] &&
          BufferedSocket.field_p != null) {
          GameProgressAndPlayerNameSupport.field_a = GameProgressAndPlayerNameSupport.field_a - 32;
          if (DualLinkNode.field_o) {
            BufferedSocket.field_p.field_db = BufferedSocket.field_p.field_db + 1;
            DualLinkNode.field_o = false;
          }
          LoginAndClientSupport.field_d = LoginAndClientSupport.field_d + 64;
          PasswordValidator.field_p = true;
        }
        if (this.field_f &&
          IntrusiveDequeCursor.field_c[20]) {
          PasswordValidator.field_p = true;
          DualLinkNode.field_o = true;
          GameProgressAndPlayerNameSupport.field_f = GameProgressAndPlayerNameSupport.field_f - 128;
          HighscoreQuery.field_z = HighscoreQuery.field_z + 256;
        }
        if (this.field_f &&
          IntrusiveDequeCursor.field_c[21] &&
          null != BufferedSocket.field_p) {
          PasswordValidator.field_p = true;
          DiskArchiveRequest.field_z = DiskArchiveRequest.field_z - 256;
          if (MusicPatchPcmStream.field_s) {
            BufferedSocket.field_p.field_d = BufferedSocket.field_p.field_d + 1;
            MusicPatchPcmStream.field_s = false;
          }
          GameScreen.field_c = GameScreen.field_c + 128;
        }
        if (IntrusiveDequeCursor.field_c[96] &&
          null != BufferedSocket.field_p) {
          BufferedSocket.field_p.field_c = true;
        }
        if (this.field_f &&
          IntrusiveDequeCursor.field_c[22]) {
          MusicPatchPcmStream.field_s = true;
          GameScreen.field_c = GameScreen.field_c + 512;
          GameProgressAndPlayerNameSupport.field_f = GameProgressAndPlayerNameSupport.field_f - 32;
          PasswordValidator.field_p = true;
        }
        if (!IntrusiveDequeCursor.field_c[97] &&
          !IntrusiveDequeCursor.field_c[96] &&
          null != BufferedSocket.field_p) {
          BufferedSocket.field_p.field_j = true;
        }
        if (IntrusiveDequeCursor.field_c[97] &&
          null != BufferedSocket.field_p) {
          BufferedSocket.field_p.field_N = true;
        }
        if (IntrusiveDequeCursor.field_c[83] ||
          IntrusiveDequeCursor.field_c[98] ||
          IntrusiveDequeCursor.field_c[FullscreenNoticeType.field_a] &&
          BufferedSocket.field_p != null) {
          BufferedSocket.field_p.field_ab = true;
          if (IntrusiveDequeCursor.field_c[98]) {
            BufferedSocket.field_p.field_s = true;
          }
        }
        if (this.field_f &&
          ContactAndAchievementSupport.field_u &&
          IntrusiveDequeCursor.field_a) {
          IntrusiveDequeCursor.field_a = false;
          DiskArchiveRequest.field_z = DiskArchiveRequest.field_z - 256;
          LoginAndClientSupport.field_d = LoginAndClientSupport.field_d + 128;
          AmbientSoundController.field_b = true;
          PasswordValidator.field_p = true;
          SavedGameLoadRequest.field_n = true;
          ContactAndAchievementSupport.field_u = false;
        }
        if (IntrusiveDequeCursor.field_c[99]) {
          BufferedSocket.field_p.field_n = true;
        }
        if (IntrusiveDequeCursor.field_c[82] ||
          IntrusiveDequeCursor.field_c[ByteStorage.field_d]) {
          BufferedSocket.field_p.field_ib = true;
        }
        if (this.field_f &&
          IntrusiveDequeCursor.field_c[48]) {
          GameProgressAndPlayerNameSupport.field_a = GameProgressAndPlayerNameSupport.field_a + 1024;
          PasswordValidator.field_p = true;
          GameScreen.field_c = GameScreen.field_c - 128;
          AchievementAndSavedProgressSupport.unlockAchievement(255, 13, PointerAndTowerProjectionSupport.field_d);
          PointerAndTowerProjectionSupport.field_d = PointerAndTowerProjectionSupport.field_d + 1;
          if (PointerAndTowerProjectionSupport.field_d >= 16) {
            PointerAndTowerProjectionSupport.field_d = 0;
          }
        }
        if (SavedGameLoadRequest.field_n &&
          AmbientSoundController.field_b) {
          if (ReflectionCheckRequest.field_x) {
            TowerEntityRenderState.field_f = true;
          } else {
            AmbientSoundController.field_b = false;
            SavedGameLoadRequest.field_n = false;
          }
          DirectByteStorage.saveCurrentTowerProgress(false, true, true);
          ContactAndAchievementSupport.evaluateRunAchievements((byte) -82);
          RegistrationAgreementPane.stopAmbientSoundLoops(true);
          LoopingSoundAndInputSupport.stopPositionalSoundLoop(126);
          LoopingSoundAndInputSupport.stopTimedSoundLoop(121);
          ShortValueRequest.startSceneTransition(5, true);
          return;
        }
        if (param0 < 9) {
          field_d = (String) null;
        }
        SpriteAndPanelRenderSupport.field_i.runBeforeWorldFrameHook(-1);
        PasswordFieldRenderer.field_z = false;
        FieldValidationStatus.field_d = null;
        SavedGameLoadRequest.field_n = false;
        BufferedSocket.field_p.tickLevelEntity((byte) 29, DualLinkNodeHashTable.field_g);
        if (0 < BufferedSocket.field_p.field_db) {
          BenefitsAndTileCollisionState.field_i = false;
          RichTextWidget.field_R = 32 * BufferedSocket.field_p.x - (-(32 * BufferedSocket.field_p.field_B / 256) - 32);
          DualLinkNodeHashTable.field_g = -32 + (-240 + (64 * BufferedSocket.field_p.field_u / 256 + BufferedSocket.field_p.y * 64));
          if (DualLinkNodeHashTable.field_g < 0) {
            DualLinkNodeHashTable.field_g = 0;
          }
          if (DualLinkNodeHashTable.field_g > -480 + 64 * SpriteAndPanelRenderSupport.field_i.field_a) {
            DualLinkNodeHashTable.field_g = -480 + 64 * SpriteAndPanelRenderSupport.field_i.field_a;
          }
          boolean decompiledFrameRemainder0 = true;
          this.field_e = DualLinkNodeHashTable.field_g;
          if ((BufferedSocket.field_p.field_eb &&
            !this.field_g ||
            this.field_g &&
            this.field_a <= 10) && (CommonInterfaceAssets.field_c == 2 &&
            BufferedSocket.field_p.field_h == 0)) {
            if (this.field_g &&
              this.field_a <= 10) {
              this.field_a = this.field_a + 1;
            } else {
              this.field_a = 0;
              this.field_g = true;
              this.field_k = CrossfadingMidiPcmStream.multiplyFixed16(1870096848, 1024, 6553);
              this.field_k = CrossfadingMidiPcmStream.multiplyFixed16(1870096848, this.field_k, this.field_h << 16);
              this.field_e = DualLinkNodeHashTable.field_g;
            }
            DualLinkNodeHashTable.field_g = this.field_e - (CrossfadingMidiPcmStream.multiplyFixed16(1870096848, this.field_k, (-this.field_a + 10) * (this.field_a + 10) << 16) >> 16);
            decompiledFrameRemainder0 = false;
          }
          else {
            this.field_g = false;
          }
          if (!ReflectionCheckRequest.field_x) {
            WhirlpoolHasher.field_n = PacketBuffer.field_r[TowerEntityAndLevelState.field_e];
            var3 = SpriteAndPanelRenderSupport.field_i.field_a * 64;
            var4 = var3 - BufferedSocket.field_p.field_z;
            if (WhirlpoolHasher.field_n > var4 &&
              WhirlpoolHasher.field_n > 0) {
              WhirlpoolHasher.field_n = WhirlpoolHasher.field_n - var4;
              DualLinkNodeHashTable.field_g = DualLinkNodeHashTable.field_g + WhirlpoolHasher.field_n;
              this.field_e = this.field_e + WhirlpoolHasher.field_n;
              BenefitsAndTileCollisionState.field_i = true;
            }
          }
        }
        IsaacRandom.tickLevelEntitiesAndAudio((byte) 89, DualLinkNodeHashTable.field_g);
        BufferedSocket.field_p.updatePlayerAnimationFrame(true, false);
        stackIn_180_0 = -73;
        stackIn_182_1 = (DebouncedFieldValidator.field_b) || (PasswordFieldRenderer.field_z);
        AchievementAndSavedProgressSupport.updateTooltipTransitionWithIntGuard(stackIn_180_0, stackIn_182_1, InteractiveWidget.field_I, GameProgressAndPlayerNameSupport.field_c, FieldValidationStatus.field_d, true);
        this.tickAchievementNotifications((byte) -71);
        ContactAndAchievementSupport.evaluateRunAchievements((byte) -82);
        if (ReflectionCheckRequest.field_x &&
          TowerEntityRenderState.field_f) {
          TowerEntityRenderState.field_f = false;
          DirectByteStorage.saveCurrentTowerProgress(false, true, true);
          ContactAndAchievementSupport.evaluateRunAchievements((byte) -82);
          if (var2 != 0 &&
            !GameClientBase.isOfflineMode(-95)) {
            this.queueRunScoreSubmission((byte) 110);
          } else {
            if (!GameClientBase.isOfflineMode(-89) &&
              TowerEntityAndLevelState.field_e == 8) {
              this.queueRunScoreSubmission((byte) -62);
            }
          }
          RegistrationAgreementPane.stopAmbientSoundLoops(true);
          LoopingSoundAndInputSupport.stopPositionalSoundLoop(124);
          LoopingSoundAndInputSupport.stopTimedSoundLoop(120);
          ShortValueRequest.startSceneTransition(5, true);
        }
        if (LevelSelectionAndSoundState.field_b) {
          PcmOutputWorker.activeScreenId = 13;
          DefaultTextWidgetRenderer.field_o = 13;
          LevelSelectionAndSoundState.field_b = false;
        }
    }

    final static void setPendingDisplayName(String param0, int param1) {
        if (param1 != 10) {
          return;
        }
        try {
          BenefitsAndLoginState.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "wl.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void drawAchievementNotification(byte param0) {
        int var18 = 0;
        int var7 = 0;
        int var5 = 0;
        int var9 = 0;
        int var11 = 0;
        int var12 = 0;
        int var10 = 0;
        int var8 = 0;
        int var6 = 0;
        String var3 = null;
        int var17 = 0;
        Object var20 = null;
        int var19 = TorChallenge.field_F ? 1 : 0;
        int var4 = 112 % ((param0 + 31) / 32);
        AchievementPopupEntry var20_ref = (AchievementPopupEntry) (NetworkArchiveRequest.field_D.first((byte) 106));
        AchievementPopupEntry var2 = var20_ref;
        int var13 = ArchiveIndex.field_j[0].storedHeight >> 2;
        Sprite[] var14 = InteractiveWidget.field_L;
        int var15 = var14[0].storedWidth;
        int var16 = var14[0].storedHeight;
        int var10Lifetime1;
        int var8Lifetime1;
        if (var2 != null) {
          var18 = TextFieldFrameRenderer.field_t;
          var7 = 220;
          var5 = ArchiveIndex.field_x.stringWidth(BufferedSocket.field_n[var20_ref.field_i]);
          if (80 > var18) {
            var17 = -32 + var18 / 2;
          } else {
            if (var18 < 230) {
              var17 = 8;
            } else {
              var17 = 123 - var18 / 2;
            }
          }
          var9 = var17;
          var11 = 40 + (2 * (var15 + 1) + var5);
          var12 = var13 + (var16 << 1) + 2;
          if (var11 < 200) {
            var11 = 200;
          }
          var10 = var16 + 1;
          var8 = var15;
          GzipDecoder.drawNineSlice(var14, var12, var11, (byte) -78, var9, var7);
          ArchiveIndex.field_j[var20_ref.field_i].drawQuarterSize(var8 + var7, var10 + var9);
          var6 = 24;
          var8Lifetime1 = var15 + 40;
          var3 = BufferedSocket.field_n[var20_ref.field_i];
          var10Lifetime1 = -(var6 >> 1) + (1 + (var16 + (var13 >> 1) + 18));
          ArchiveIndex.field_x.drawString(var3, var8Lifetime1 + var7, var10Lifetime1 + var9, 0, -1);
          return;
        }
    }

    final void tickAchievementNotifications(byte param0) {
        int fieldTemp$0 = 0;
        int var2 = -62 % ((-15 - param0) / 35);
        if (null != NetworkArchiveRequest.field_D.first((byte) 124)) {
          fieldTemp$0 = TextFieldFrameRenderer.field_t + 1;
          TextFieldFrameRenderer.field_t = TextFieldFrameRenderer.field_t + 1;
          if (fieldTemp$0 == 335) {
            TextFieldFrameRenderer.field_t = 0;
            NetworkArchiveRequest.field_D.pollFirst((byte) 93);
          }
          return;
        }
    }

    final static void advanceLevelSelectionTransition(int param0) {
        if (!ChecksumAndOverlayState.field_e) {
          LevelSelectionAndSoundState.field_g = 20;
          ViewportSizingController.field_b = 0;
          DualLinkNodeHashTable.field_f = 80;
          ChecksumAndOverlayState.field_e = true;
          TowerAndBossState.field_b = 1;
        }
        ViewportSizingController.field_b = ViewportSizingController.field_b + 1;
        EmailLoginCredentials.field_d = ViewportSizingController.field_b;
        if (!(ViewportSizingController.field_b <= DualLinkNodeHashTable.field_f >> 1)) {
          PcmOutputWorker.activeScreenId = 10;
          DefaultTextWidgetRenderer.field_o = 10;
          EmailLoginCredentials.field_d = EmailLoginCredentials.field_d - (DualLinkNodeHashTable.field_f >> 1);
          TowerAndBossState.field_b = -1;
        }
        if (param0 != 335) {
          return;
        }
        if (!(ViewportSizingController.field_b <= DualLinkNodeHashTable.field_f)) {
          ViewportSizingController.field_b = 0;
          LevelSelectionAndSoundState.field_g = 0;
          EmailLoginCredentials.field_d = 0;
          ChecksumAndOverlayState.field_e = false;
          DualLinkNodeHashTable.field_f = 0;
          TowerAndBossState.field_b = 0;
          return;
        }
    }

    public static void clearLevelSessionStatics(int param0) {
        field_d = null;
        field_b = null;
        field_c = (PcmSample[][]) null;
        field_l = null;
        if (param0 != 10) {
          ResourceArchive var2 = (ResourceArchive) null;
          TowerLevelSession.loadStartupLogoMeshesAndMaterials(88, (ResourceArchive) null);
        }
    }

    TowerLevelSession(int param0, int param1, boolean param2) {
        int var8 = 0;
        boolean stackIn_3_1 = false;
        int var4;
        int var5;
        int var6;
        int var7;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var7Lifetime2;
        int var7Lifetime2Lifetime1;
        this.field_g = false;
        this.field_e = 0;
        this.field_a = 0;
        stackIn_3_1 = !(RichTextLayout.field_g < 2);
        this.field_f = stackIn_3_1;
        HighscoreQuery.field_z = 16;
        DebouncedFieldValidator.field_b = param2;
        ArchiveIndex.field_o = 0;
        LoginAndClientSupport.field_d = 8;
        AccountServiceResult.field_k = 0;
        GameScreen.field_c = -1089027477;
        CommonInterfaceAssets.field_c = param1;
        MusicPatchEnvelope.field_d = 1;
        this.field_i = param0;
        IsaacPacketBuffer.field_x = 32;
        ReflectionCheckRequest.field_x = false;
        GzipDecoder.field_d = 0;
        TowerEntityAndLevelState.field_e = this.field_i;
        SocketConnector.field_k = 3;
        var4 = 5;
        for (var5 = 0; var5 < 6; var5++) {
          for (var6 = 0; var4 > var6; var6++) {
            if ((GameProgressAndPlayerNameSupport.field_d[CommonInterfaceAssets.field_c][var5] & 1 << var6) > 0) {
              GzipDecoder.field_d = GzipDecoder.field_d + 1;
            }
          }
        }
        var5Lifetime1 = TowerEntityAndLevelState.field_e;
        var6Lifetime1 = TowerEntityAndLevelState.field_e * 4 + 32;
        if (ReflectionCheckRequest.field_x) {
          var6Lifetime1 = 32;
          var5Lifetime1 = -1 + (TowerEntityAndLevelState.field_e - 5 << 1);
        }
        SpriteAndPanelRenderSupport.field_i = new TowerSceneRenderer(var6Lifetime1, var5Lifetime1);
        if (IntHashTable.field_a == null) {
          WeightedCacheEntry.initializeAbsoluteSineTable((byte) -79);
        }
        if (null == CrossfadingMidiPcmStream.field_m) {
          PacketBuffer.initializeFixedPointCosineTable(-7668);
        }
        if (null == IsaacPacketBuffer.field_z) {
          StandardContentDialog.initializeFixedPointTangentTable(104);
        }
        if (ResourceArchive.field_j == null) {
          ClientClockAndInterfaceSupport.initializeFixedPointReciprocals((byte) 50);
        }
        AudioVolumeControls.field_a = this;
        RosterEntryAndVolumeSupport.field_i = null;
        ClientTimingAndPlayback.field_g = SpriteAndPanelRenderSupport.field_i;
        if (WeightedLruCache.field_c[TowerEntityAndLevelState.field_e] != null &&
          !ClientTimingAndPlayback.field_a) {
          LevelDecoder.decodeLevelEntities(false, WeightedLruCache.field_c[TowerEntityAndLevelState.field_e], 24233, true);
        }
        if (BufferedSocket.field_p != null) {
          DualLinkNodeHashTable.field_g = -32 + 64 * BufferedSocket.field_p.y + BufferedSocket.field_p.field_u * 64 / 256 - 240;
          RichTextWidget.field_R = 32 * BufferedSocket.field_p.field_B / 256 + 32 * BufferedSocket.field_p.x + 32;
          if (DualLinkNodeHashTable.field_g < 0) {
            DualLinkNodeHashTable.field_g = 0;
          }
          if (DualLinkNodeHashTable.field_g > -480 + SpriteAndPanelRenderSupport.field_i.field_a * 64) {
            DualLinkNodeHashTable.field_g = -480 + 64 * SpriteAndPanelRenderSupport.field_i.field_a;
          }
        }
        MenuAndAccountSupport.field_b = false;
        for (var7 = 0; 3 > var7; var7++) {
          PreviewAndSpriteDecodeState.field_d[var7] = new Sprite(QuickChatPhrase.field_C[var7], QuickChatPhrase.field_q[var7]);
          FrameTimer.field_a[var7] = new Sprite(QuickChatPhrase.field_C[var7], QuickChatPhrase.field_q[var7]);
        }
        for (var7Lifetime1 = 0; var7Lifetime1 < 256; var7Lifetime1++) {
          LevelEntity.field_A[var7Lifetime1] = 65793 * var7Lifetime1;
        }
        RegistrationAgreementPane.prepareMenuBackground(0, true);
        SavedGameUpdate.field_l = 0;
        RichTextWidget.field_O = false;
        GameApplet.field_o = 0;
        if (GameClientBase.isOfflineMode(-67)) {
          CollectedSealAndAchievementState.field_c = 0;
          EmailValidationError.field_a = 0;
          for (var7Lifetime2 = 0; var7Lifetime2 < 3; var7Lifetime2++) {
            for (var8 = 0; var8 < 6; var8++) {
              GameProgressAndPlayerNameSupport.field_d[var7Lifetime2][var8] = 0;
            }
            QuickChatFieldType.field_b[var7Lifetime2] = 0;
            AmbientSoundController.field_c[var7Lifetime2] = 0;
          }
          if (AchievementAndSavedProgressSupport.field_d != null) {
            for (var7Lifetime2Lifetime1 = 0; AchievementAndSavedProgressSupport.field_d.length > var7Lifetime2Lifetime1; var7Lifetime2Lifetime1++) {
              AchievementAndSavedProgressSupport.field_d[var7Lifetime2Lifetime1] = (byte) 0;
            }
          }
        }
        ProxyAuthenticationRequiredException.resetTowerRunState((byte) 71);
        while (null != NetworkArchiveRequest.field_D.first((byte) -69)) {
          NetworkArchiveRequest.field_D.pollFirst((byte) 101);
        }
        RegistrationAgreementPane.field_J = 0;
        TextFieldFrameRenderer.field_t = 0;
    }

    static {
        field_d = "Email: ";
        field_c = new PcmSample[14][3];
        field_l = new int[]{1, 1, 1, 1, 1, 2};
        field_b = new IntrusiveDeque();
    }
}
