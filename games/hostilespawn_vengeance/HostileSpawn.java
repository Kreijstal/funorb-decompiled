/*
 * Decompiled by CFR-JS 0.4.0.
 */
public final class HostileSpawn extends NetworkGameClient {
    private int field_D;
    static int[] field_K;
    private int field_H;
    static java.applet.Applet field_B;
    static RgbSprite[] field_J;
    private MissionMapEditor field_G;
    static boolean field_F;
    static int[] field_E;
    private static RgbSprite field_C;
    public static boolean field_I;

    private final void loadGameplaySprites(byte param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        RgbSprite[] var2 = null;
        IndexedSprite[] var2_array = null;
        int var3_int = 0;
        IndexedSprite var3 = null;
        RgbSprite var4 = null;
        int var4_int = 0;
        IndexedSprite[] var4_array = null;
        int var5_int = 0;
        IndexedSprite[] var5 = null;
        int var6 = 0;
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        IndexedSprite[] var2_arrayLifetime1;
        IndexedSprite[] var2_arrayLifetime2;
        IndexedSprite[] var2_arrayLifetime3;
        IndexedSprite[] var2_arrayLifetime4;
        var7 = field_I ? 1 : 0;
        try {
          StartupProgressAndMeshMaterials.setStartupProgress(20, EditableTextField.field_H, 77.0f);
          this.renderFrame((byte) -76);
          this.loadScenerySprites(13119);
          BinarySubmissionAndPickupResources.field_b[0] = MissionCheckpointState.field_e;
          BinarySubmissionAndPickupResources.field_b[3] = SceneryObject.field_P;
          BinarySubmissionAndPickupResources.field_b[2] = AsyncUrlDownload.field_a;
          BinarySubmissionAndPickupResources.field_b[1] = FullscreenFocusCanvas.field_f;
          BinarySubmissionAndPickupResources.field_b[4] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "key", DequeWidgetContainer.field_C, false);
          BinarySubmissionAndPickupResources.field_b[11] = KeyboardInput.field_f;
          VolumeRampingMidiPcmStream.field_bb = new int[101];
          BinarySubmissionAndPickupResources.field_b[10] = BitWidthAndAppletSessionSupport.field_b;
          BinarySubmissionAndPickupResources.field_b[5] = MembershipExpansionPanel.field_r;
          BinarySubmissionAndPickupResources.field_b[9] = BufferedRandomAccessFile.field_l;
          BinarySubmissionAndPickupResources.field_b[8] = SpriteSheetAndEffectSupport.field_b;
          BinarySubmissionAndPickupResources.field_b[6] = KeyboardInput.field_h;
          BinarySubmissionAndPickupResources.field_b[7] = MissionMapEditor.field_l;
          var2_int = 0;
          do {
            if (101 <= var2_int) {
              BoundedRandomAccessFile.field_d = PendingScoreSubmission.loadNamedRgbSpriteFrames((byte) 33, "", DequeWidgetContainer.field_C, "crosshair");
              break;
            }
            VolumeRampingMidiPcmStream.field_bb[var2_int] = var2_int * 131586;
            var2_int++;
          } while (var7 == 0);
          var2 = BoundedRandomAccessFile.field_d;
          var3_int = 0;
          while (var3_int < var2.length) {
            var4 = var2[var3_int];
            var4.normalizeCanvas();
            var3_int++;
            if (var7 == 0) {
              continue;
            }
            break;
          }
          var3 = new IndexedSprite(24, 24, 2);
          var3.field_k[1] = 65280;
          var4_int = 0;
          while (var3.field_j.length > var4_int) {
            var3.field_j[var4_int] = (byte) 1;
            var4_int++;
            if (var7 == 0) {
              continue;
            }
            break;
          }
          var4_array = new IndexedSprite[256];
          var5_int = 0;
          do {
            if (var5_int >= var4_array.length) {
              DisplayMode.field_b = new IndexedSprite[2048];
              break;
            }
            var4_array[var5_int] = var3;
            var5_int++;
          } while (var7 == 0);
          var2_array = ArchiveSourceManager.loadNamedIndexedSprites(true, "", DequeWidgetContainer.field_C, "wall_hammerhead");
          ArrayBlockSupport.copyObjectRange(var2_array, 0, DisplayMode.field_b, 0, 256);
          ArrayBlockSupport.copyObjectRange(var4_array, 0, DisplayMode.field_b, 256, 256);
          var2_arrayLifetime1 = ArchiveSourceManager.loadNamedIndexedSprites(true, "", DequeWidgetContainer.field_C, "wall_normal_kerrus");
          ArrayBlockSupport.copyObjectRange(var2_arrayLifetime1, 0, DisplayMode.field_b, 512, 256);
          var2_arrayLifetime2 = ArchiveSourceManager.loadNamedIndexedSprites(true, "", DequeWidgetContainer.field_C, "wall_station");
          ArrayBlockSupport.copyObjectRange(var2_arrayLifetime2, 0, DisplayMode.field_b, 768, 256);
          var2_arrayLifetime3 = ArchiveSourceManager.loadNamedIndexedSprites(true, "", DequeWidgetContainer.field_C, "wall_hive");
          ArrayBlockSupport.copyObjectRange(var2_arrayLifetime3, 0, DisplayMode.field_b, 1024, 256);
          ArrayBlockSupport.copyObjectRange(var4_array, 0, DisplayMode.field_b, 1280, 256);
          ArrayBlockSupport.copyObjectRange(var4_array, 0, DisplayMode.field_b, 1536, 256);
          var2_arrayLifetime4 = ArchiveSourceManager.loadNamedIndexedSprites(true, "", DequeWidgetContainer.field_C, "wall_office");
          ArrayBlockSupport.copyObjectRange(var2_arrayLifetime4, 0, DisplayMode.field_b, 1792, 256);
          var4_array = null;
          ValidationStatusWidget.field_Z = ScrollableMenuPane.loadNamedColorBitmapFont(DequeWidgetContainer.field_C, -124, "digitalserial_10", RegistrationAgreementPane.field_J, "");
          DestructibleTileSupport.field_d = ScrollableMenuPane.loadNamedColorBitmapFont(DequeWidgetContainer.field_C, param0 + 201, "digitalserial_16", RegistrationAgreementPane.field_J, "");
          AccountRegistrationPanel.field_L = ScrollableMenuPane.loadNamedColorBitmapFont(DequeWidgetContainer.field_C, 49, "digitalserial_20", RegistrationAgreementPane.field_J, "");
          MissionMap.field_A = ScrollableMenuPane.loadNamedColorBitmapFont(DequeWidgetContainer.field_C, -127, "digitalserial_12", RegistrationAgreementPane.field_J, "");
          ArchiveIndex.loadNamedCoverageFont("basicfont12", ResourceArchive.field_a, 83, IncomingGamePacketReader.field_a, "");
          ClientLookupTables.field_e = ScrollableMenuPane.loadNamedColorBitmapFont(DequeWidgetContainer.field_C, -111, "micro_numbers", RegistrationAgreementPane.field_J, "");
          NetworkArchiveRequest.field_y = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "splat_guard", DequeWidgetContainer.field_C, false);
          NetworkGameClient.field_s = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "splat_dormant", DequeWidgetContainer.field_C, false);
          BoundedRandomAccessFile.field_g = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "splat_praetorian", DequeWidgetContainer.field_C, false);
          AccountRequestState.field_c = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "splat_queen", DequeWidgetContainer.field_C, false);
          DiskArchiveRequest.field_x = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "splat_runner", DequeWidgetContainer.field_C, false);
          TickedSliderWidget.field_I = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "splat_spitter", DequeWidgetContainer.field_C, false);
          StandardContentDialog.field_jb = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "splat_egg", DequeWidgetContainer.field_C, false);
          ProgressDialog.field_fb = PendingScoreSubmission.loadNamedRgbSpriteFrames((byte) 33, "", DequeWidgetContainer.field_C, "muzzle");
          AccountSessionSnapshot.field_m = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 105, "", "newexplosion");
          ContentTransitionDialog.field_ib = AccountSessionSnapshot.field_m;
          if (!LoginPanelAndScoreState.hasActiveResultCountdown((byte) -72)) {
            var5 = ArchiveSourceManager.loadNamedIndexedSprites(true, "", DequeWidgetContainer.field_C, "member_benefits");
            DiskCacheWorker.field_a = new MembershipExpansionPanel(EntityTypeAndRenderSupport.field_g, SpriteBase.field_g, var5, MouseInput.field_i);
          }
          var5 = ArchiveSourceManager.loadNamedIndexedSprites(true, "", DequeWidgetContainer.field_C, "keys");
          var6 = 0;
          do {
            if (var5.length <= var6) {
              ValidationStatusWidget.field_Z.setInlineSprites(var5, (int[]) null);
              MissionMap.field_A.setInlineSprites(var5, (int[]) null);
              AchievementNamesAndMissionText.field_c = PendingScoreSubmission.loadNamedRgbSpriteFrames((byte) 33, "", DequeWidgetContainer.field_C, "infoscreen");
              DialogMessagePane.field_H = MouseInput.loadNamedSprite("", 27, "numkeys", DequeWidgetContainer.field_C);
              MusicPatchEnvelope.field_f = MouseInput.loadNamedSprite("", 114, "secweaponkeys", DequeWidgetContainer.field_C);
              VerticalScrollbar.field_Kb = PendingScoreSubmission.loadNamedRgbSpriteFrames((byte) 33, "", DequeWidgetContainer.field_C, "achievements_lrg");
              SpriteGeometry.field_v = SceneryObject.loadNamedIndexedSprite("", 0, "hs_unachieved", DequeWidgetContainer.field_C);
              PendingScoreLookup.field_i = MouseInput.loadNamedSprite("basic", param0 + 222, "locked", IncomingGamePacketReader.field_a);
              NightmareMissionScript.field_B = ArchiveSourceManager.loadNamedIndexedSprites(true, "", DequeWidgetContainer.field_C, "hs_coins");
              PcmResampler.field_f = MouseInput.loadNamedSprite("", -100, "sliderbutton", DequeWidgetContainer.field_C);
              HighscoreSubmissionAndContactSupport.field_m = new RgbSprite[9];
              HighscoreSubmissionAndContactSupport.field_m[0] = new RgbSprite(4, 4);
              HighscoreSubmissionAndContactSupport.field_m[1] = new RgbSprite(4, 4);
              break;
            }
            var5[var6].field_i = var5[var6].field_a;
            var5[var6].field_c = 0;
            var6++;
          } while (var7 == 0);
          var6 = 0;
          do {
            if (!(HighscoreSubmissionAndContactSupport.field_m[1].field_D.length > var6)) {
              HighscoreSubmissionAndContactSupport.field_m[6] = HighscoreSubmissionAndContactSupport.field_m[0];
              HighscoreSubmissionAndContactSupport.field_m[8] = HighscoreSubmissionAndContactSupport.field_m[0];
              HighscoreSubmissionAndContactSupport.field_m[4] = HighscoreSubmissionAndContactSupport.field_m[1];
              HighscoreSubmissionAndContactSupport.field_m[2] = HighscoreSubmissionAndContactSupport.field_m[0];
              HighscoreSubmissionAndContactSupport.field_m[3] = HighscoreSubmissionAndContactSupport.field_m[0];
              HighscoreSubmissionAndContactSupport.field_m[5] = HighscoreSubmissionAndContactSupport.field_m[0];
              HighscoreSubmissionAndContactSupport.field_m[7] = HighscoreSubmissionAndContactSupport.field_m[1];
              SpriteGeometry.field_x = PendingScoreSubmission.loadNamedRgbSpriteFrames((byte) 33, "", DequeWidgetContainer.field_C, "level_select_mouseover_frame");
              ProjectileUpdateSupport.field_a = PendingScoreSubmission.loadNamedRgbSpriteFrames((byte) 33, "", DequeWidgetContainer.field_C, "level_select_selected_frame");
              ModalDialog.field_J = PendingScoreSubmission.loadNamedRgbSpriteFrames((byte) 33, "", DequeWidgetContainer.field_C, "menu_frame");
              ModalDialog.field_J[4] = null;
              TormentMissionScript.field_n.setAsRasterTarget((byte) -36);
              MenuWidgetNode.field_q = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, param0 + 218, "", "marine_run");
              ReflectionCheckRequest.field_p = new RgbSprite[5][];
              ReflectionCheckRequest.field_p[2] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, param0 + 228, "", "marine_legs_left");
              ReflectionCheckRequest.field_p[3] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 97, "", "marine_legs_right");
              ReflectionCheckRequest.field_p[1] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, FieldValidationStatus.bitwiseXor((int) param0, -10), "", "marine_legs_forward");
              ReflectionCheckRequest.field_p[4] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 116, "", "marine_legs_back");
              ReflectionCheckRequest.field_p[4] = FullscreenStatusDialog.trimSpriteArray(ReflectionCheckRequest.field_p[4], 150, 27);
              ReflectionCheckRequest.field_p[0] = null;
              PasswordTextWidgetRenderer.field_A = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 96, "", "marine_idle");
              InvasionMissionScript.field_e = PasswordTextWidgetRenderer.field_A;
              WeightedObjectCache.field_i = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 104, "", "marine_interact");
              DropTargetWidgetContainer.field_G = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 100, "", "marine_firing");
              DropTargetWidgetContainer.field_G = FullscreenStatusDialog.trimSpriteArray(DropTargetWidgetContainer.field_G, 150, 25);
              BitWidthAndAppletSessionSupport.field_d = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, param0 ^ -7, "", "marine_death");
              StartupProgressAndMeshMaterials.setStartupProgress(param0 ^ -101, EditableTextField.field_H, 84.0f);
              this.renderFrame((byte) -106);
              GridPoint.field_c = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "hud_gun_big", DequeWidgetContainer.field_C, false);
              KeyboardInput.field_d = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "hud_bottom", DequeWidgetContainer.field_C, false);
              StartupProgressAndMeshMaterials.field_d = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "hud_progress_bar", DequeWidgetContainer.field_C, false);
              LinkTextWidgetRenderer.field_j = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "hud_gun_box", DequeWidgetContainer.field_C, false);
              field_J = new RgbSprite[3];
              field_J[0] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "hud_health_base", DequeWidgetContainer.field_C, false);
              field_J[1] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "hud_health_slice", DequeWidgetContainer.field_C, false);
              field_J[2] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "hud_health_top", DequeWidgetContainer.field_C, false);
              AccountTextAndPasswordRules.field_c = SceneryObject.loadNamedIndexedSprite("", 0, "marine_face", DequeWidgetContainer.field_C);
              ByteStorage.field_d = new IndexedSprite[2][10];
              ByteStorage.field_d[0][0] = SceneryObject.loadNamedIndexedSprite("", 0, "kerrus_1_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[0][1] = SceneryObject.loadNamedIndexedSprite("", 0, "kerrus_2_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[0][2] = SceneryObject.loadNamedIndexedSprite("", 0, "kerrus_3_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[0][3] = SceneryObject.loadNamedIndexedSprite("", 0, "kerrus_4_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[0][4] = SceneryObject.loadNamedIndexedSprite("", param0 + 113, "kerrus_5_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[0][5] = SceneryObject.loadNamedIndexedSprite("", 0, "kerrus_6_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[0][6] = SceneryObject.loadNamedIndexedSprite("", param0 + 113, "kerrus_7_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[0][7] = SceneryObject.loadNamedIndexedSprite("", FieldValidationStatus.bitwiseXor((int) param0, -113), "kerrus_8_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[0][8] = SceneryObject.loadNamedIndexedSprite("", 0, "kerrus_9_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[0][9] = SceneryObject.loadNamedIndexedSprite("", 0, "kerrus_10_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[1][0] = SceneryObject.loadNamedIndexedSprite("", FieldValidationStatus.bitwiseXor((int) param0, -113), "vengeance_1_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[1][1] = SceneryObject.loadNamedIndexedSprite("", 0, "vengeance_2_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[1][2] = SceneryObject.loadNamedIndexedSprite("", 0, "vengeance_3_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[1][3] = SceneryObject.loadNamedIndexedSprite("", 0, "vengeance_4_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[1][4] = SceneryObject.loadNamedIndexedSprite("", 0, "vengeance_5_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[1][5] = SceneryObject.loadNamedIndexedSprite("", 0, "vengeance_6_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[1][6] = SceneryObject.loadNamedIndexedSprite("", param0 + 113, "vengeance_7_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[1][7] = SceneryObject.loadNamedIndexedSprite("", 0, "vengeance_8_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[1][8] = SceneryObject.loadNamedIndexedSprite("", 0, "vengeance_9_preview", DequeWidgetContainer.field_C);
              ByteStorage.field_d[1][9] = SceneryObject.loadNamedIndexedSprite("", 0, "vengeance_10_preview", DequeWidgetContainer.field_C);
              this.loadEnemyAnimationSprites(param0 + 152);
              MissionCheckpointState.field_l[10] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "spawn20", DequeWidgetContainer.field_C, false);
              MissionCheckpointState.field_l[12] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "gunturret", DequeWidgetContainer.field_C, false);
              MouseInput.field_b = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "cragturret", DequeWidgetContainer.field_C, false);
              MissionCheckpointState.field_l[13] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "barrel", DequeWidgetContainer.field_C, false);
              PendingScoreSubmission.loadNamedRgbSpriteFrames((byte) 33, "", DequeWidgetContainer.field_C, "spawneyes0");
              MissionCheckpointState.field_l[23] = MouseInput.loadNamedSprite("", -32, "doorgfx", DequeWidgetContainer.field_C);
              AccountCreationResultPanel.field_zb = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "hatching", DequeWidgetContainer.field_C, false);
              StartupProgressAndMeshMaterials.setStartupProgress(param0 + 133, EditableTextField.field_H, 91.0f);
              this.renderFrame((byte) -51);
              TileLightingAndSpriteDecoding.field_g = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 101, "", "guns");
              ShadedMeshRenderer.field_b = PendingScoreSubmission.loadNamedRgbSpriteFrames((byte) 33, "", DequeWidgetContainer.field_C, "gun_silhouettes");
              AccountServiceResult.field_j = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 125, "", "bullet_acid");
              AccountHandshakeAndMissionMusic.field_e = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "bullet_plasma", DequeWidgetContainer.field_C, false);
              FullscreenFocusCanvas.field_c = MouseInput.loadNamedSprite("", -36, "bullet_rocket", DequeWidgetContainer.field_C);
              GrowableIntArray.field_g = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 125, "", "muzzleflash");
              MissionMap.field_p = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 89, "", "impact_gun");
              SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "impact_rail", DequeWidgetContainer.field_C, false);
              MouseInput.loadNamedSprite("", 116, "scorchmark_alpha", DequeWidgetContainer.field_C);
              NanoFrameTimer.field_k = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "spatter_spawn", DequeWidgetContainer.field_C, false);
              break;
            }
            HighscoreSubmissionAndContactSupport.field_m[1].field_D[var6] = 14342656;
            var6++;
          } while (var7 == 0);
          if (param0 != -113) {
            return;
          }
          AccountNameNormalizationSupport.field_d = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "bullet_pistol", DequeWidgetContainer.field_C, false);
          RegistrationAgreementPane.field_G = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 109, "", "grenade_roll");
          AsyncUrlDownload.field_l = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "acid_drop", DequeWidgetContainer.field_C, false);
          MissionTextPrompt.field_j = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "battle_damaged_cragturret", DequeWidgetContainer.field_C, false);
          MissionSelectionAndResourceAccess.field_d = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "battle_damaged_gunturret", DequeWidgetContainer.field_C, false);
          this.populateScenerySpriteTable((byte) 114);
          RememberedLoginMethod.field_d = PendingScoreSubmission.loadNamedRgbSpriteFrames((byte) 33, "", DequeWidgetContainer.field_C, "lights");
          StartupProgressAndMeshMaterials.setStartupProgress(20, EditableTextField.field_H, 99.0f);
          this.renderFrame((byte) -69);
          HighscoreRequestAndHudAssets.field_a[0] = MouseInput.loadNamedSprite("", 116, "shadow0", DequeWidgetContainer.field_C);
          HighscoreRequestAndHudAssets.field_a[1] = MouseInput.loadNamedSprite("", 110, "shadow1", DequeWidgetContainer.field_C);
          HighscoreRequestAndHudAssets.field_a[2] = MouseInput.loadNamedSprite("", param0 + 232, "shadow2", DequeWidgetContainer.field_C);
          OverlayMenuAndArchiveSetup.field_a = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 97, "", "ammo");
          SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "pointer", DequeWidgetContainer.field_C, false);
          MatchingFieldValidator.field_t = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "compass", DequeWidgetContainer.field_C, false);
          HighscoreRequestAndHudAssets.field_b = MouseInput.loadNamedSprite("", param0 + 225, "health", DequeWidgetContainer.field_C);
          MissionBriefingScreen.field_v = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "dragged_egg", DequeWidgetContainer.field_C, false);
          PositionalAmbientSoundLoop.field_q = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "dragged_slime", DequeWidgetContainer.field_C, false);
          MedicalMissionScript.field_g = new IndexedSprite[3];
          MedicalMissionScript.field_g[0] = SceneryObject.loadNamedIndexedSprite("", 0, "win_kerrus", DequeWidgetContainer.field_C);
          MedicalMissionScript.field_g[1] = SceneryObject.loadNamedIndexedSprite("", FieldValidationStatus.bitwiseXor((int) param0, -113), "win_vengeance", DequeWidgetContainer.field_C);
          MedicalMissionScript.field_g[2] = SceneryObject.loadNamedIndexedSprite("", 0, "win_vengeance_alt", DequeWidgetContainer.field_C);
          DequeWidgetContainer.field_C = null;
          ResourceArchive.field_a = null;
          var6 = 0;
          while (MissionCheckpointState.field_l.length > var6) {
            if (var7 != 0) {
              return;
            }
            if (null != MissionCheckpointState.field_l[var6]) {
              StartupLogoAndProgressDisplay.field_a[var6] = PendingIntegerRecordUpdate.copySpriteMirroredHorizontally(MissionCheckpointState.field_l[var6], (byte) -93);
            }
            var6++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "HostileSpawn.W(" + param0 + ')');
        }
    }

    private final void populateScenerySpriteTable(byte param0) {
        RuntimeException runtimeException = null;
        RgbSprite var2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = new RgbSprite(1, 1);
          MissionCheckpointState.field_l[99] = CheckboxWidget.field_H;
          MissionCheckpointState.field_l[118] = TickedSliderWidget.field_L;
          MissionCheckpointState.field_l[145] = AccountNameAvailabilityValidator.field_q;
          MissionCheckpointState.field_l[141] = AccountSessionSnapshot.field_g;
          MissionCheckpointState.field_l[164] = HighscoreRequestAndHudAssets.field_c;
          MissionCheckpointState.field_l[108] = DefaultTextWidgetRenderer.field_h;
          MissionCheckpointState.field_l[162] = PackedByteArrayReader.field_a;
          MissionCheckpointState.field_l[115] = BufferedSocket.field_f;
          MissionCheckpointState.field_l[212] = SpriteGeometry.field_q;
          MissionCheckpointState.field_l[140] = IsaacGenerator.field_j;
          MissionCheckpointState.field_l[207] = ArchiveIndex.field_e;
          MissionCheckpointState.field_l[74] = StartupProgressAndStatusResources.field_b;
          MissionCheckpointState.field_l[177] = ProxySocketFactory.field_d;
          MissionCheckpointState.field_l[201] = ContactListEntry.field_Lb;
          MissionCheckpointState.field_l[41] = SubtilePosition.field_d;
          MissionCheckpointState.field_l[120] = AccountConnectionPhase.field_c;
          MissionCheckpointState.field_l[210] = QuickChatPhraseDefinition.field_r;
          MissionCheckpointState.field_l[146] = AccountValidationAndPacketSupport.field_a;
          MissionCheckpointState.field_l[130] = PacketBuffer.field_k;
          MissionCheckpointState.field_l[62] = CachedArchiveSource.field_y;
          MissionCheckpointState.field_l[89] = GamePacketOpcodeAndMissionText.field_b;
          MissionCheckpointState.field_l[105] = EditableTextField.field_R;
          MissionCheckpointState.field_l[189] = HighscoreSubmissionAndContactSupport.field_i;
          MissionCheckpointState.field_l[128] = FieldValidationStatus.field_f;
          MissionCheckpointState.field_l[54] = PendingServerRequest.field_j;
          MissionCheckpointState.field_l[91] = PasswordTextWidgetRenderer.field_z;
          MissionCheckpointState.field_l[209] = WeightedObjectCache.field_h;
          MissionCheckpointState.field_l[173] = AwtRasterBuffer.field_i;
          MissionCheckpointState.field_l[55] = PendingScoreLookup.field_o;
          MissionCheckpointState.field_l[137] = DiskArchiveRequest.field_C;
          MissionCheckpointState.field_l[129] = LoginCredentials.field_b;
          MissionCheckpointState.field_l[61] = PowerLinkedEntitySupport.field_b;
          MissionCheckpointState.field_l[135] = SpriteSheetAndEffectSupport.field_f;
          MissionCheckpointState.field_l[60] = MouseInput.field_k;
          MissionCheckpointState.field_l[125] = AudioChannelLevels.field_b;
          MissionCheckpointState.field_l[127] = OverlayMenuAndArchiveSetup.field_b;
          MissionCheckpointState.field_l[186] = StartupLogoAndProgressDisplay.field_b;
          MissionCheckpointState.field_l[138] = DiskArchiveRequest.field_z;
          MissionCheckpointState.field_l[149] = ByteArrayPoolSupport.field_e;
          MissionCheckpointState.field_l[217] = IntrusiveNodeHashTable.field_a;
          MissionCheckpointState.field_l[114] = DraggableWidgetContainer.field_N;
          MissionCheckpointState.field_l[208] = DualLinkDeque.field_c;
          MissionCheckpointState.field_l[176] = TextInputField.field_T;
          MissionCheckpointState.field_l[79] = HighscoreSubmissionAndContactSupport.field_e;
          MissionCheckpointState.field_l[136] = MenuWidget.field_xb;
          MissionCheckpointState.field_l[171] = ModalDialog.field_G;
          MissionCheckpointState.field_l[163] = ArchiveChecksumErrorResources.field_a;
          MissionCheckpointState.field_l[75] = LabeledWidgetContainer.field_C;
          MissionCheckpointState.field_l[159] = MouseInput.field_j;
          MissionCheckpointState.field_l[170] = DualLinkNodeDeque.field_h;
          MissionCheckpointState.field_l[219] = AchievementNotification.field_l;
          MissionCheckpointState.field_l[40] = CheckboxWidgetRenderer.field_b;
          MissionCheckpointState.field_l[168] = MissionMap.field_w;
          MissionCheckpointState.field_l[58] = BreachMissionScript.field_l;
          MissionCheckpointState.field_l[77] = IsaacGenerator.field_c;
          MissionCheckpointState.field_l[175] = WidgetStyleLayer.field_j;
          MissionCheckpointState.field_l[123] = MouseInput.field_l;
          MissionCheckpointState.field_l[65] = ImageProducerRasterBuffer.field_o;
          MissionCheckpointState.field_l[66] = AwtRasterBuffer.field_h;
          MissionCheckpointState.field_l[97] = GrowableIntArray.field_a;
          MissionCheckpointState.field_l[203] = MissionMapEditor.field_g;
          MissionCheckpointState.field_l[102] = AchievementPagesAndMeshScratch.field_e;
          MissionCheckpointState.field_l[111] = PositionalAmbientSoundLoop.field_m;
          MissionCheckpointState.field_l[92] = ProxyAuthenticationRequiredException.field_a;
          MissionCheckpointState.field_l[184] = RadialSelectorRenderer.field_b;
          MissionCheckpointState.field_l[104] = DualLinkDeque.field_b;
          MissionCheckpointState.field_l[180] = GuestPlayConfirmationForm.field_E;
          MissionCheckpointState.field_l[32] = CrossfadingMidiPcmStream.field_y;
          MissionCheckpointState.field_l[134] = Scenery85Sprite.field_a;
          MissionCheckpointState.field_l[93] = GameCanvas.field_k;
          MissionCheckpointState.field_l[211] = InfestStationMissionScript.field_l;
          MissionCheckpointState.field_l[199] = var2;
          MissionCheckpointState.field_l[202] = EncodedNameCredentials.field_f;
          MissionCheckpointState.field_l[84] = GamePacketDiagnostics.field_a;
          MissionCheckpointState.field_l[197] = var2;
          MissionCheckpointState.field_l[103] = AccountTextAndPasswordRules.field_d;
          MissionCheckpointState.field_l[198] = var2;
          MissionCheckpointState.field_l[51] = RasterAndMixerState.field_b;
          MissionCheckpointState.field_l[121] = RememberedLoginMethod.field_e;
          MissionCheckpointState.field_l[206] = TypeZeroEncodedNameCredentials.field_p;
          MissionCheckpointState.field_l[44] = NodeHashTableIterator.field_g;
          MissionCheckpointState.field_l[150] = ResourceArchive.field_l;
          MissionCheckpointState.field_l[190] = AccountNameNormalizationSupport.field_e;
          MissionCheckpointState.field_l[96] = ActiveMissionAndAudioState.field_c;
          MissionCheckpointState.field_l[70] = MembershipExpansionPanel.field_d;
          MissionCheckpointState.field_l[182] = GamePacketDiagnostics.field_g;
          MissionCheckpointState.field_l[133] = ImageProducerRasterBuffer.field_n;
          MissionCheckpointState.field_l[221] = AccountRequestIdentifier.field_d;
          MissionCheckpointState.field_l[152] = EntityTypeAndRenderSupport.field_b;
          MissionCheckpointState.field_l[158] = AlphaWidgetContainer.field_B;
          MissionCheckpointState.field_l[63] = FullscreenFocusCanvas.field_h;
          MissionCheckpointState.field_l[113] = AgeValidator.field_p;
          MissionCheckpointState.field_l[48] = ByteArrayPoolSupport.field_b;
          MissionCheckpointState.field_l[94] = MeshFaceBucketsAndSoundEffects.field_a;
          MissionCheckpointState.field_l[187] = MissionMusicAndPacketState.field_a;
          MissionCheckpointState.field_l[205] = MousePositionAndCp1252Input.field_a;
          MissionCheckpointState.field_l[193] = MenuWidgetNode.field_t;
          MissionCheckpointState.field_l[144] = AccountHandshakeAndMissionMusic.field_b;
          MissionCheckpointState.field_l[139] = FrameTimer.field_d;
          if (param0 <= 113) {
            this.loadVengeanceCampaignLevels(-63);
          }
          MissionCheckpointState.field_l[42] = MissionTrackAndProjectileSupport.field_e;
          MissionCheckpointState.field_l[78] = ProxySocketFactory.field_f;
          MissionCheckpointState.field_l[218] = GuestPlayConfirmationForm.field_J;
          MissionCheckpointState.field_l[183] = PanelTextWidgetRenderer.field_w;
          MissionCheckpointState.field_l[81] = FullscreenFocusCanvas.field_f;
          MissionCheckpointState.field_l[53] = InvalidFieldStatusAndEffectRendering.field_b;
          MissionCheckpointState.field_l[153] = ProjectileUpdateSupport.field_b;
          MissionCheckpointState.field_l[131] = PendingIntegerArrayRequest.field_k;
          MissionCheckpointState.field_l[174] = TextIdentifierCredentials.field_e;
          MissionCheckpointState.field_l[220] = StartupLogoMeshRenderer.field_a;
          MissionCheckpointState.field_l[69] = CipherPacketBuffer.field_w;
          MissionCheckpointState.field_l[132] = MouseInput.field_g;
          MissionCheckpointState.field_l[116] = BridgeMissionScript.field_j;
          MissionCheckpointState.field_l[73] = GameCanvas.field_h;
          MissionCheckpointState.field_l[178] = GrowableIntArray.field_j;
          MissionCheckpointState.field_l[38] = GridPoint.field_d;
          MissionCheckpointState.field_l[64] = KeyboardInput.field_j;
          MissionCheckpointState.field_l[88] = CanvasInputAndScoreSubmissionSupport.field_e;
          MissionCheckpointState.field_l[147] = WorldObject.field_d;
          MissionCheckpointState.field_l[192] = PendingIntegerRecordUpdate.field_n;
          MissionCheckpointState.field_l[155] = TormentMissionScript.field_g;
          MissionCheckpointState.field_l[59] = PacketBuffer.field_j;
          MissionCheckpointState.field_l[169] = AgeValidator.field_o;
          MissionCheckpointState.field_l[117] = Bzip2State.field_C;
          MissionCheckpointState.field_l[80] = TileLightingAndSpriteDecoding.field_g[7];
          MissionCheckpointState.field_l[85] = LoginCredentialKind.field_c;
          MissionCheckpointState.field_l[90] = NodeHashTableIterator.field_d;
          MissionCheckpointState.field_l[194] = PendingByteArrayRead.field_r;
          MissionCheckpointState.field_l[36] = SocketArchiveNetworkClient.field_v;
          MissionCheckpointState.field_l[143] = ClientContextException.field_d;
          MissionCheckpointState.field_l[160] = AccountSessionSnapshot.field_j;
          MissionCheckpointState.field_l[67] = MusicPatchEnvelope.field_j;
          MissionCheckpointState.field_l[156] = HighscorePlayerNameEntry.field_e;
          MissionCheckpointState.field_l[68] = ProgressDialog.field_hb;
          MissionCheckpointState.field_l[39] = CredentialPayloadWriter.field_a;
          MissionCheckpointState.field_l[213] = field_C;
          MissionCheckpointState.field_l[72] = CheckboxWidgetRenderer.field_d;
          MissionCheckpointState.field_l[166] = BufferedRandomAccessFile.field_o;
          MissionCheckpointState.field_l[112] = SpriteGeometry.field_B;
          MissionCheckpointState.field_l[56] = BreachMissionScript.field_j;
          MissionCheckpointState.field_l[100] = QuickChatParameterType.field_a;
          MissionCheckpointState.field_l[200] = PanelTextWidgetRenderer.field_t;
          MissionCheckpointState.field_l[196] = ByteArrayPoolSupport.field_j;
          MissionCheckpointState.field_l[98] = AccountHandshakeAndMissionMusic.field_g;
          MissionCheckpointState.field_l[122] = ArchiveNetworkClient.field_d;
          MissionCheckpointState.field_l[216] = GamePacketDiagnostics.field_d;
          MissionCheckpointState.field_l[87] = InvasionMissionScript.field_p;
          MissionCheckpointState.field_l[188] = PositionalAmbientSoundLoop.field_i;
          MissionCheckpointState.field_l[109] = FullscreenStatusDialog.field_cb;
          MissionCheckpointState.field_l[107] = ClientAwtAndPacketSupport.field_b;
          MissionCheckpointState.field_l[191] = DelayedPacket.field_n;
          MissionCheckpointState.field_l[154] = MusicPatchEnvelope.field_p;
          MissionCheckpointState.field_l[148] = BinarySubmissionAndPickupResources.field_a;
          MissionCheckpointState.field_l[185] = AchievementNotification.field_j;
          MissionCheckpointState.field_l[110] = SocketFactory.field_c;
          MissionCheckpointState.field_l[82] = MissionCheckpointState.field_e;
          MissionCheckpointState.field_l[215] = TextIdentifierCredentials.field_h;
          MissionCheckpointState.field_l[167] = MusicPatchPcmStream.field_r;
          MissionCheckpointState.field_l[195] = var2;
          MissionCheckpointState.field_l[165] = AwtRasterBuffer.field_d;
          MissionCheckpointState.field_l[35] = AccountNameNormalizationSupport.field_c;
          MissionCheckpointState.field_l[161] = KeyboardInput.field_i;
          MissionCheckpointState.field_l[86] = LogoMeshMaterial.field_h;
          MissionCheckpointState.field_l[52] = PowerLinkedEntitySupport.field_a;
          MissionCheckpointState.field_l[119] = IncomingGamePacketReader.field_b;
          MissionCheckpointState.field_l[83] = SecondaryNodeDequeIterator.field_f;
          MissionCheckpointState.field_l[172] = DelayedPacket.field_p;
          MissionCheckpointState.field_l[124] = ReflectionCheckRequest.field_i;
          MissionCheckpointState.field_l[95] = PendingAchievementScoreLookup.field_l;
          MissionCheckpointState.field_l[37] = ValidationStatusIcon.field_L;
          MissionCheckpointState.field_l[50] = DebouncedFieldValidator.field_j;
          MissionCheckpointState.field_l[71] = EditableTextField.field_S;
          MissionCheckpointState.field_l[46] = ReflectionCheckRequest.field_v;
          MissionCheckpointState.field_l[45] = SoundCache.field_a;
          MissionCheckpointState.field_l[101] = ProxySocketFactory.field_l;
          MissionCheckpointState.field_l[151] = DestructibleTileSupport.field_e;
          MissionCheckpointState.field_l[179] = DualLinkNode.field_n;
          MissionCheckpointState.field_l[43] = MissionTrackAndProjectileSupport.field_b;
          MissionCheckpointState.field_l[49] = EntityMovementAndScoreRequests.field_l;
          MissionCheckpointState.field_l[126] = AccountSessionSnapshot.field_c;
          MissionCheckpointState.field_l[57] = IsaacGenerator.field_f;
          MissionCheckpointState.field_l[181] = EntityTypeAndRenderSupport.field_d;
          MissionCheckpointState.field_l[34] = PendingScoreSubmission.field_h;
          MissionCheckpointState.field_l[33] = KerrusDebriefAndSceneryResources.field_f[0];
          MissionCheckpointState.field_l[76] = ResizableModalDialog.field_W;
          MissionCheckpointState.field_l[106] = PendingHighscoreLookup.field_k;
          MissionCheckpointState.field_l[142] = MatchingFieldValidator.field_y;
          MissionCheckpointState.field_l[204] = DelayedPacket.field_m;
          MissionCheckpointState.field_l[214] = IntHashTable.field_a;
          MissionCheckpointState.field_l[157] = SpriteLoadingAndHighscoreSupport.field_d;
          MissionCheckpointState.field_l[47] = GameMenuController.field_q;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "HostileSpawn.WA(" + param0 + ')');
        }
    }

    final void drawMissionMap(int param0, int param1) {
        boolean stackIn_37_0 = false;
        int stackIn_43_0 = 0;
        int stackIn_111_0 = 0;
        int stackIn_111_1 = 0;
        int stackIn_155_0 = 0;
        int stackIn_155_1 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_36_0;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8_int = 0;
        GridPoint var8 = null;
        int var9_int = 0;
        WorldObject var9 = null;
        WorldEntity var9_ref = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        WorldObject var9Lifetime1;
        int stackIn_111_0Lifetime1;
        int stackIn_111_1Lifetime1;
        int var3_intLifetime1;
        int var3_intLifetime2;
        int var3_intLifetime3;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var5Lifetime1;
        int var5Lifetime2;
        int var9_intLifetime1;
        var12 = field_I ? 1 : 0;
        try {
          var6 = AccountSessionSnapshot.field_a.field_d;
          var7 = AccountSessionSnapshot.field_a.field_a;
          var8_int = 0;
          scanLoop1: while ((-1 + var6) > var8_int) {
            var9_int = 0;
            while (true) {
              if (var7 - 1 > var9_int) {
                var4 = var9_int * param1 + 1;
                var3_int = var8_int * param1 + 1;
                var5 = var8_int + var6 * var9_int;
                if (var12 == 0) {
                  if (null != PlanetsideMissionScript.field_d[AccountSessionSnapshot.field_a.field_y[var5]]) {
                    PlanetsideMissionScript.field_d[AccountSessionSnapshot.field_a.field_y[var5]].drawScaled(var3_int, var4, param1, param1);
                  }
                  var10 = AccountSessionSnapshot.field_a.field_o[var5];
                  if (0 <= var10) {
                    DisplayMode.field_b[var10].drawScaled(var3_int, var4, param1, param1);
                    if (MissionTrackAndProjectileSupport.field_a == 0) {
                      SoftwareRasterizer.fillRectangleAlpha(var3_int, var4, param1, param1, 0, 128);
                    }
                  }
                  var11 = AccountSessionSnapshot.field_a.field_i[var5];
                  if (AccountSessionSnapshot.field_a.field_f[var5] == 0) {
                    var11 = 0;
                  } else {
                    var11 = var11 * 5;
                  }
                  if (var11 <= 0) {
                    SoftwareRasterizer.fillRectangle(var3_int, var4, param1, param1, 0);
                  } else {
                    if (var11 < 25) {
                      SoftwareRasterizer.fillRectangleAlpha(var3_int, var4, param1, param1, 0, 255 - 10 * var11);
                    }
                  }
                  var9_int++;
                  continue;
                }
              } else {
                var8_int++;
              }
              break;
            }
            if (var12 == 0) {
              continue scanLoop1;
            }
            break;
          }
          var8 = new GridPoint(0, 0);
          var5Lifetime1 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (!(AccountValidationError.field_a > var5Lifetime1)))) {
            var9 = DestructibleTileSupport.field_b[var5Lifetime1];
            stackOut_36_0 = AccountSessionSnapshot.field_a.field_B[var9.field_j.getClampedTileIndex(-4)];
            stackIn_43_0 = stackOut_36_0 ? 1 : 0;
            stackIn_37_0 = stackOut_36_0;
            if (var12 == 0) {
              if (stackIn_37_0) {
                var3_intLifetime1 = 1 + param1 * var9.field_j.field_e;
                var4Lifetime1 = 1 + var9.field_j.field_g * param1;
                SoftwareRasterizer.fillRectangle(var3_intLifetime1 - 1, var4Lifetime1 - 1, param1, param1, 16776960);
                SoftwareRasterizer.fillRectangleAlpha(-2 + var3_intLifetime1, var4Lifetime1 - 2, param1 + 2, 2 + param1, 16776960, 32);
                SoftwareRasterizer.fillRectangleAlpha(var3_intLifetime1 - 3, var4Lifetime1 - 3, param1 + 4, param1 + 4, 16776960, 32);
              }
              var5Lifetime1++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_43_0 = 0;
          }
          var5Lifetime2 = stackIn_43_0;
          scanLoop2: while (true) {
            boolean decompiledFrameCompleted0 = true;
            if (ProxySocketFactory.field_j > var5Lifetime2) {
              var9_ref = TextHotspotBounds.field_m[var5Lifetime2];
              stackIn_155_0 = var9_ref.field_i;
              stackIn_155_1 = 1;
              if (var12 == 0) {
                if ((stackIn_155_0 == stackIn_155_1 ||
                  var9_ref.field_i == 2 ||
                  var9_ref.field_i == 18 ||
                  19 == var9_ref.field_i ||
                  var9_ref.field_i == 23 ||
                  var9_ref.field_i == 24 &&
                  var9_ref.field_s ||
                  (var9_ref.field_i == 25 ||
                  var9_ref.field_i == 27 ||
                  var9_ref.field_i == 28)) && (var9_ref.field_n &&
                  AccountSessionSnapshot.field_a.field_i[var9_ref.field_j.getClampedTileIndex(-4)] > 0)) {
                  var3_intLifetime2 = param1 * var9_ref.field_j.field_e + 1;
                  var4Lifetime2 = 1 + var9_ref.field_j.field_g * param1;
                  SoftwareRasterizer.fillCircle(param1 / 2 + var3_intLifetime2, param1 / 2 + var4Lifetime2, param1 / 2, 16711680);
                  SoftwareRasterizer.fillCircleAlpha(var3_intLifetime2 + param1 / 2, var4Lifetime2 + param1 / 2, param1 / 2 + 1, 16711680, 128);
                  SoftwareRasterizer.fillCircleAlpha(var3_intLifetime2 + param1 / 2, param1 / 2 + var4Lifetime2, param1 / 2 + 2, 16711680, 64);
                }
                var5Lifetime2++;
                continue;
              }
            } else {
              boolean decompiledFrameRemainder0 = true;
              boolean decompiledFrameCompleted1 = true;
              regionExit3: {
                var9_intLifetime1 = StatefulWidgetRenderer.field_t;
                if ((var9_intLifetime1 != 0 ||
                  var12 != 0) && var9_intLifetime1 != 6) {
                  if (2 == var9_intLifetime1) {
                    break regionExit3;
                  }
                  if (var9_intLifetime1 == 3 &&
                    var12 == 0) {
                    for (var5Lifetime2 = 0; var5Lifetime2 < ProxySocketFactory.field_j; var5Lifetime2++) {
                      var9_ref = TextHotspotBounds.field_m[var5Lifetime2];
                      stackIn_155_0 = ~var9_ref.field_i;
                      stackIn_155_1 = -9;
                      if (stackIn_155_0 == stackIn_155_1) {
                        var4Lifetime2 = var9_ref.field_j.field_g * param1 + 1;
                        var3_intLifetime2 = var9_ref.field_j.field_e * param1 + 1;
                        SoftwareRasterizer.fillRectangle(var3_intLifetime2 - 1, -1 + var4Lifetime2, 2 * param1, param1 * 2, 16711680);
                        SoftwareRasterizer.fillRectangleAlpha(var3_intLifetime2 - 2, -2 + var4Lifetime2, 2 * param1 + 2, param1 * 2 + 2, 16711680, 32);
                        SoftwareRasterizer.fillRectangleAlpha(var3_intLifetime2 - 3, var4Lifetime2 - 3, 4 + param1 * 2, 4 + param1 * 2, 16711680, 32);
                      }
                    }
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    if (12 != var9_intLifetime1) {
                      if (!(LabeledWidgetContainer.field_E.field_e < 0)) {
                        var4Lifetime2 = 1 + param1 * LabeledWidgetContainer.field_E.field_g;
                        var3_intLifetime2 = 1 + LabeledWidgetContainer.field_E.field_e * param1;
                        SoftwareRasterizer.fillCircleAlpha(var3_intLifetime2, var4Lifetime2, 2 + param1, 16711680, 32);
                        SoftwareRasterizer.drawCircleOutline(var3_intLifetime2, var4Lifetime2, param1 + 4, 16711680);
                      }
                      decompiledFrameRemainder0 = false;
                    }
                    else {
                      if (var12 == 0) {
                        for (var5Lifetime2 = 0; var5Lifetime2 < AccountValidationError.field_a; var5Lifetime2++) {
                          var9Lifetime1 = DestructibleTileSupport.field_b[var5Lifetime2];
                          stackIn_155_0 = ~var9Lifetime1.field_i;
                          stackIn_155_1 = -3;
                          if (stackIn_155_0 == stackIn_155_1 &&
                            var9Lifetime1.field_h == 11) {
                            var4Lifetime2 = 1 + param1 * var9Lifetime1.field_j.field_g;
                            var3_intLifetime2 = var9Lifetime1.field_j.field_e * param1 + 1;
                            SoftwareRasterizer.fillRectangle(-1 + var3_intLifetime2, var4Lifetime2 - 1, param1, param1, 16711680);
                            SoftwareRasterizer.fillRectangleAlpha(-2 + var3_intLifetime2, var4Lifetime2 - 2, param1 + 2, 2 + param1, 16711680, 32);
                            SoftwareRasterizer.fillRectangleAlpha(var3_intLifetime2 - 3, -3 + var4Lifetime2, 4 + param1, param1 + 4, 16711680, 32);
                          }
                        }
                        decompiledFrameRemainder0 = false;
                      }
                    }
                  }
                }
                if (decompiledFrameRemainder0) {
                  var8.field_e = 0;
                  while (true) {
                    stackIn_111_0 = var6;
                    stackIn_111_1 = var8.field_e;
                    if (stackIn_111_0 <= stackIn_111_1) {
                      decompiledFrameCompleted1 = false;
                      break;
                    }
                    if (var12 != 0) {
                      break scanLoop2;
                    }
                    var8.field_g = 0;
                    while (var7 > var8.field_g) {
                      stackIn_111_0Lifetime1 = ~AccountSessionSnapshot.field_a.field_y[var8.getClampedTileIndex(-4)];
                      stackIn_111_1Lifetime1 = -149;
                      if (stackIn_111_0Lifetime1 == stackIn_111_1Lifetime1) {
                        var4Lifetime2 = 1 + (var8.field_g - 1) * param1;
                        var3_intLifetime2 = 1 + (-1 + var8.field_e) * param1;
                        SoftwareRasterizer.fillRectangle(var3_intLifetime2, var4Lifetime2, param1 * 3, param1 * 3, 255);
                        SoftwareRasterizer.fillRectangleAlpha(var3_intLifetime2 - 1, -1 + var4Lifetime2, 3 * param1 + 2, 3 * param1 + 2, 255, 32);
                        SoftwareRasterizer.fillRectangleAlpha(var3_intLifetime2 - 2, -2 + var4Lifetime2, 3 * param1 + 4, 4 + 3 * param1, 255, 32);
                      }
                      var8.field_g = var8.field_g + 1;
                    }
                    var8.field_e = var8.field_e + 1;
                  }
                }
              }
              if ((decompiledFrameRemainder0) &&
                (decompiledFrameCompleted1)) {
                for (var5Lifetime2 = 0; var5Lifetime2 < ProxySocketFactory.field_j; var5Lifetime2++) {
                  var9_ref = TextHotspotBounds.field_m[var5Lifetime2];
                  stackIn_155_0 = -5;
                  stackIn_155_1 = ~var9_ref.field_i;
                  if (var12 != 0) {
                    decompiledFrameCompleted0 = false;
                    break;
                  }
                  if (stackIn_155_0 == stackIn_155_1) {
                    var4Lifetime2 = 1 + var9_ref.field_j.field_g * param1;
                    var3_intLifetime2 = 1 + var9_ref.field_j.field_e * param1;
                    SoftwareRasterizer.fillRectangle(var3_intLifetime2, var4Lifetime2, param1, param1, 16711680);
                    SoftwareRasterizer.fillRectangleAlpha(var3_intLifetime2 - 1, -1 + var4Lifetime2, param1 + 2, 2 + param1, 16711680, 32);
                    SoftwareRasterizer.fillRectangleAlpha(var3_intLifetime2 - 2, -2 + var4Lifetime2, 4 + param1, param1 + 4, 16711680, 32);
                  }
                }
              }
              if (decompiledFrameCompleted0) {
                stackIn_155_0 = param0;
                stackIn_155_1 = 4;
              }
            }
            if (stackIn_155_0 != stackIn_155_1) {
              this.drawFrameOverlaysAndPresent((java.awt.Canvas) null, -115);
            }
            break;
          }
          var4Lifetime3 = param1 * TextHotspotBounds.field_m[0].field_j.field_g;
          var3_intLifetime3 = TextHotspotBounds.field_m[0].field_j.field_e * param1;
          SoftwareRasterizer.fillRectangle(var3_intLifetime3, var4Lifetime3, param1, param1, 16777215);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var3), "HostileSpawn.TA(" + param0 + ',' + param1 + ')');
        }
    }

    final void prepareGameShutdown(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != ImageProducerRasterBuffer.field_q) {
            TickedSliderWidget.closeSecondaryCanvas((byte) -100);
          }
          TextIdentifierCredentials.disposeClientAudioOutputs(19659);
          if (param0 != 21085) {
            field_C = (RgbSprite) null;
          }
          TriangleRasterizer.shutdownInputAndConnection((byte) 75);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2), "HostileSpawn.CA(" + param0 + ')');
        }
    }

    private final PcmResampler loadBaseSoundEffects(int param0) {
        PcmResampler var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        PcmResampler stackIn_57_0 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = field_I ? 1 : 0;
        try {
          StartupProgressAndMeshMaterials.setStartupProgress(20, QuickChatPhraseArchive.field_e, 56.0f);
          this.renderFrame((byte) -80);
          QuickChatParameterType.field_e = new SoundCache(ModalDialog.field_P, InteractiveWidget.field_F);
          var2 = new PcmResampler(22050, AudioOutput.field_g);
          TickCounterAndSoundEffects.field_a[10] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "flamethrower_all").toPcmSample().resample(var2);
          TickCounterAndSoundEffects.field_a[11] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "footstep1").toPcmSample().resample(var2);
          TickCounterAndSoundEffects.field_a[12] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "footstep2").toPcmSample().resample(var2);
          TickCounterAndSoundEffects.field_a[19] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "slidingdoor_close").toPcmSample().resample(var2);
          TickCounterAndSoundEffects.field_a[20] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "slidingdoor_open").toPcmSample().resample(var2);
          TickCounterAndSoundEffects.field_a[22] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "spawn_kill").toPcmSample().resample(var2);
          TickCounterAndSoundEffects.field_a[23] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "spawnhurt_splat").toPcmSample().resample(var2);
          NetworkArchiveRequest.field_A[1] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "acid_spit").toPcmSample().resample(var2);
          NetworkArchiveRequest.field_A[3] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "menu_beep").toPcmSample().resample(var2);
          NetworkArchiveRequest.field_A[4] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "menu_click").toPcmSample().resample(var2);
          NetworkArchiveRequest.field_A[5] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "burning_fire_loop").toPcmSample().resample(var2);
          NetworkArchiveRequest.field_A[6] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "queen_spawn").toPcmSample().resample(var2);
          NetworkArchiveRequest.field_A[7] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "fast_spawn").toPcmSample().resample(var2);
          NetworkArchiveRequest.field_A[8] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "final_explosion").toPcmSample().resample(var2);
          NetworkArchiveRequest.field_A[9] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "baby_spawn").toPcmSample().resample(var2);
          NetworkArchiveRequest.field_A[14] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "crate_explode").toPcmSample().resample(var2);
          NetworkArchiveRequest.field_A[13] = TickCounterAndSoundEffects.field_a[14];
          NetworkArchiveRequest.field_A[17] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "explode").toPcmSample().resample(var2);
          NetworkArchiveRequest.field_A[20] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "normal_alien_attack").toPcmSample().resample(var2);
          NetworkArchiveRequest.field_A[21] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "lift_up").toPcmSample().resample(var2);
          NetworkArchiveRequest.field_A[22] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "lift_down").toPcmSample().resample(var2);
          NetworkArchiveRequest.field_A[23] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "trigger_reactor").toPcmSample().resample(var2);
          PcmOutputWorker.field_c = new PcmSample[]{NetworkArchiveRequest.field_A[24], NetworkArchiveRequest.field_A[5]};
          var3 = 0;
          do {
            if (5 <= var3) {
              var3 = 0;
              break;
            }
            TextInputField.field_V[var3 + 5] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_machine_gun_0" + (var3 + 1) + "_tail").toPcmSample().resample(var2);
            TextInputField.field_V[0 + var3] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_machine_gun_0" + (var3 + 1) + "_no_tail").toPcmSample().resample(var2);
            var3++;
          } while (var4 == 0);
          do {
            if (var3 >= 2) {
              var3 = 0;
              break;
            }
            TextInputField.field_V[var3 + 10] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_machine_gun_cartridge_drop_0" + (1 + var3)).toPcmSample().resample(var2);
            var3++;
          } while (var4 == 0);
          do {
            if (var3 >= 3) {
              TextInputField.field_V[15] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_pistol_equip_01").toPcmSample().resample(var2);
              TextInputField.field_V[16] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_machine_gun_equip_01").toPcmSample().resample(var2);
              TextInputField.field_V[17] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_shotgun_equip_01").toPcmSample().resample(var2);
              TextInputField.field_V[18] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_flamethrower_equip").toPcmSample().resample(var2);
              TextInputField.field_V[19] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_railgun_equip").toPcmSample().resample(var2);
              TextInputField.field_V[20] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_rocket_equip").toPcmSample().resample(var2);
              TextInputField.field_V[21] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_plasma_equip_01").toPcmSample().resample(var2);
              TextInputField.field_V[22] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_grenade_equip").toPcmSample().resample(var2);
              break;
            }
            TextInputField.field_V[var3 + 12] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_pistol_0" + (1 + var3)).toPcmSample().resample(var2);
            var3++;
          } while (var4 == 0);
          var3 = 0;
          do {
            if (var3 >= 5) {
              var3 = 0;
              break;
            }
            TextInputField.field_V[23 + var3] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_shotgun_0" + (1 + var3)).toPcmSample().resample(var2);
            var3++;
          } while (var4 == 0);
          do {
            if (var3 >= 3) {
              var3 = 0;
              break;
            }
            TextInputField.field_V[var3 + 28] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_plasma_0" + (1 + var3)).toPcmSample().resample(var2);
            var3++;
          } while (var4 == 0);
          do {
            if (4 <= var3) {
              TextInputField.field_V[35] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_flamethrower_all").toPcmSample().resample(var2);
              TextInputField.field_V[36] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_flamethrower_end").toPcmSample().resample(var2);
              TextInputField.field_V[37] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_rocket_fire_02").toPcmSample().resample(var2);
              TextInputField.field_V[38] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_plasma_impact_01").toPcmSample().resample(var2);
              TextInputField.field_V[39] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_grenade_fire_01").toPcmSample().resample(var2);
              SpriteLoadingAndHighscoreSupport.field_b[23] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_collect_charge_01").toPcmSample().resample(var2);
              SpriteLoadingAndHighscoreSupport.field_b[25] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_force_field_01").toPcmSample().resample(var2);
              SpriteLoadingAndHighscoreSupport.field_b[26] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_rumble_bgsound").toPcmSample().resample(var2);
              break;
            }
            TextInputField.field_V[var3 + 31] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_railgun_0" + (var3 + 1)).toPcmSample().resample(var2);
            var3++;
          } while (var4 == 0);
          var3 = 0;
          do {
            if (var3 >= 5) {
              if (param0 > -94) {
                this.updateGameTick((byte) 51);
              }
              break;
            }
            TextInputField.field_V[var3 + 41] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_crag_turret_0" + (var3 + 1)).toPcmSample().resample(var2);
            TextInputField.field_V[46 + var3] = SynthesizedSoundEffect.loadByName(ModalDialog.field_P, "", "HS_turret_0" + (1 + var3)).toPcmSample().resample(var2);
            var3++;
          } while (var4 == 0);
          stackIn_57_0 = var2;
          return stackIn_57_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2_ref), "HostileSpawn.KA(" + param0 + ')');
        }
    }

    private final void configureInterfaceThemeAndCursor(int param0) {
        try {
          LoginPanel.configureSessionSelectionUi(4, 16776960, 4, AccountRegistrationPanel.field_L, 24, 320, 65280, 16777215, 24, MissionMap.field_A.field_y + ValidationStatusWidget.field_Z.field_F, ModalDialog.field_J, (RgbSprite[]) null, (RgbSprite[]) null, 4, 24, 7662, 240, 40, 40, param0, MissionMap.field_A);
          this.initializeCustomCursorSupport((byte) -91);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "HostileSpawn.EA(" + param0 + ')');
        }
    }

    private final void loadAdditionalSoundEffects(int param0, PcmResampler param1) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          StartupProgressAndMeshMaterials.setStartupProgress(20, QuickChatPhraseArchive.field_e, 63.0f);
          this.renderFrame((byte) -43);
          TickCounterAndSoundEffects.field_a[0] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "bang1").decodeAllToPcm().resample(param1);
          TickCounterAndSoundEffects.field_a[1] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "bang4").decodeAllToPcm().resample(param1);
          TickCounterAndSoundEffects.field_a[6] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "spawnhurt").decodeAllToPcm().resample(param1);
          TickCounterAndSoundEffects.field_a[7] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "spawnhurt2").decodeAllToPcm().resample(param1);
          TickCounterAndSoundEffects.field_a[8] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "spawnkill").decodeAllToPcm().resample(param1);
          TickCounterAndSoundEffects.field_a[24] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "bigspawnkill").decodeAllToPcm().resample(param1);
          TextInputField.field_V[40] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "reload").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[0] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "acid_hit_01").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[1] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "human_pain_01").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[2] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "human_pain_02").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[3] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "human_pain_03").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[4] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "human_pain_04").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[5] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "human_pain_05").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[6] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "human_pain_06").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[7] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "human_pain_07").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[8] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "human_pain_08").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[9] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "human_pain_09").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[10] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "human_pain_10").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[11] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "human_pain_11").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[12] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "human_pain_12").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[13] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "human_pain_13").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[14] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "human_pain_14").decodeAllToPcm().resample(param1);
          if (param0 != 22) {
            field_B = (java.applet.Applet) null;
          }
          SpriteLoadingAndHighscoreSupport.field_b[15] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "human_pain_15").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[17] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "human_death_01").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[18] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "heal_killcount").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[19] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "heal_small").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[20] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "heal_large").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[21] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "pass_card").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[22] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "lift_powerup").decodeAllToPcm().resample(param1);
          SpriteLoadingAndHighscoreSupport.field_b[24] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "door_locked").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[0] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "basic_attack_01").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[1] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "bullet_hit_01").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[2] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "bullet_hit_02").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[3] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "bullet_hit_03").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[4] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "bullet_hit_04").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[5] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "bullet_hit_05").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[6] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "bullet_hit_06").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[7] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "bullet_hit_07").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[8] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "bullet_hit_08").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[9] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "basic_die_01").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[10] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "basic_die_02").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[11] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "basic_die_03").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[12] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "basic_roar_01").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[13] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "basic_roar_02").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[14] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "basic_roar_03").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[15] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "basic_roar_04").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[16] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "basic_roar_05").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[17] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "basic_roar_06").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[18] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "runner_roar_01").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[19] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "runner_roar_02").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[20] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "runner_roar_03").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[21] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "runner_die_01").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[22] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "runner_die_02").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[23] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "runner_die_03").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[24] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "spitter_die_03").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[26] = MeshFaceBucketsAndSoundEffects.field_c[24];
          MeshFaceBucketsAndSoundEffects.field_c[25] = MeshFaceBucketsAndSoundEffects.field_c[24];
          MeshFaceBucketsAndSoundEffects.field_c[27] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "guard_hurt_loop_01").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[28] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "guard_roar_01").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[29] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "guard_roar_02").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[30] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "guard_roar_03").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[32] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "queen_roar_01").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[33] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "queen_roar_02").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[34] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "queen_roar_03").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[31] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "queen_big_roar_01").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[35] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "queen_bite_01").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[36] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "queen_bite_02").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[37] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "queen_bite_03").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[38] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "queen_bite_04").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[39] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "queen_bite_05").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[40] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "queen_die_proc_01").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[41] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "dormant_hatch_01").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[42] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "dormant_hatch_02").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[43] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "dormant_hatch_03").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[44] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "dormant_hatch_04").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[45] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "dormant_hatch_05").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[46] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "dormant_hatch_06").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[47] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "egg_burst_01").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[48] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "egg_burst_02").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[49] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "egg_burst_03").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[55] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "larva_die_01").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[56] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "larva_die_02").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[57] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "larva_die_03").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[58] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "larva_die_04").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[59] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "larva_die_05").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[60] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "larva_die_06").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[61] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "larva_die_07").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[62] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "spitter_spit_01").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[63] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "spitter_spit_02").decodeAllToPcm().resample(param1);
          MeshFaceBucketsAndSoundEffects.field_c[64] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "spitter_spit_03").decodeAllToPcm().resample(param1);
          NetworkArchiveRequest.field_A[11] = VorbisSample.loadByName(InteractiveWidget.field_F, "", "barrel_hit_mg_only").decodeAllToPcm().resample(param1);
          param1 = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("HostileSpawn.LA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    public static void clearHostileSpawnGlobals(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_K = null;
          field_C = null;
          field_B = null;
          field_E = null;
          if (param0 <= 126) {
            HostileSpawn.decodeCp1252Byte(21, (byte) 54);
          }
          field_J = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "HostileSpawn.UA(" + param0 + ')');
        }
    }

    private final void loadAndPreloadMusic(int param0) {
        try {
          StartupProgressAndMeshMaterials.setStartupProgress(20, DestructibleTileSupport.field_a, 70.0f);
          this.renderFrame((byte) -124);
          AccountTextAndPasswordRules.field_h = MusicTrack.load(StartupAudioAndSamplePlayback.field_a, "", "hostilespawntitle");
          CachedArchiveSource.field_s = MusicTrack.load(StartupAudioAndSamplePlayback.field_a, "", "hostilespawninstructions");
          ProgressMessageDialog.field_tb = MusicTrack.load(StartupAudioAndSamplePlayback.field_a, "", "hostilespawnmissioncomplete");
          ProgressDialog.field_ab = MusicTrack.load(StartupAudioAndSamplePlayback.field_a, "", "hostilespawngameover");
          PendingServerRequest.field_o = MusicTrack.load(StartupAudioAndSamplePlayback.field_a, "", "Hostilespawnloop");
          MissionMusicAndPacketState.field_b = MusicTrack.load(StartupAudioAndSamplePlayback.field_a, "", "Hostilespawnloop_planet");
          ArchiveProvider.field_d = MusicTrack.load(StartupAudioAndSamplePlayback.field_a, "", "Hostilespawnloop_goo");
          MissionMusicAndPacketState.field_e = MusicTrack.load(StartupAudioAndSamplePlayback.field_a, "", "Hostilespawnthreat");
          int var2_int = -11 % ((57 - param0) / 52);
          CipherPacketBuffer.field_u = MusicTrack.load(StartupAudioAndSamplePlayback.field_a, "", "hostilespawnloop_vengeance");
          PcmOutputWorker.field_f = MusicTrack.load(StartupAudioAndSamplePlayback.field_a, "", "hostilespawnthreat_vengeance");
          InteractiveWidget.field_F = null;
          ModalDialog.field_P = null;
          StartupAudioAndSamplePlayback.field_a = null;
          StatefulWidgetRenderer.field_w.field_F.prepareTrackSamples(0, AccountTextAndPasswordRules.field_h, ArchiveNetworkClient.field_h, QuickChatParameterType.field_e, false);
          StatefulWidgetRenderer.field_w.field_F.prepareTrackSamples(0, CachedArchiveSource.field_s, ArchiveNetworkClient.field_h, QuickChatParameterType.field_e, false);
          StatefulWidgetRenderer.field_w.field_F.prepareTrackSamples(0, ProgressMessageDialog.field_tb, ArchiveNetworkClient.field_h, QuickChatParameterType.field_e, false);
          StatefulWidgetRenderer.field_w.field_F.prepareTrackSamples(0, ProgressDialog.field_ab, ArchiveNetworkClient.field_h, QuickChatParameterType.field_e, false);
          StatefulWidgetRenderer.field_w.field_F.prepareTrackSamples(0, PendingServerRequest.field_o, ArchiveNetworkClient.field_h, QuickChatParameterType.field_e, false);
          StatefulWidgetRenderer.field_w.field_F.prepareTrackSamples(0, MissionMusicAndPacketState.field_b, ArchiveNetworkClient.field_h, QuickChatParameterType.field_e, false);
          StatefulWidgetRenderer.field_w.field_F.prepareTrackSamples(0, ArchiveProvider.field_d, ArchiveNetworkClient.field_h, QuickChatParameterType.field_e, false);
          StatefulWidgetRenderer.field_w.field_F.prepareTrackSamples(0, MissionMusicAndPacketState.field_e, ArchiveNetworkClient.field_h, QuickChatParameterType.field_e, false);
          StatefulWidgetRenderer.field_w.field_F.prepareTrackSamples(0, CipherPacketBuffer.field_u, ArchiveNetworkClient.field_h, QuickChatParameterType.field_e, false);
          StatefulWidgetRenderer.field_w.field_F.prepareTrackSamples(0, PcmOutputWorker.field_f, ArchiveNetworkClient.field_h, QuickChatParameterType.field_e, false);
          QuickChatParameterType.field_e = null;
          ArchiveNetworkClient.field_h = null;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "HostileSpawn.DA(" + param0 + ')');
        }
    }

    public final void init() {
        try {
          this.initializeGameApplet("hostilespawn", 480, 14);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "HostileSpawn.init()");
        }
    }

    final void releaseGameResources(int param0) {
        try {
          HostileSpawn.clearHostileSpawnGlobals((byte) 127);
          AchievementNotification.clearStaticReferences(-15154);
          IntrusiveDeque.clearStaticReferences(param0 + 51);
          ScoreLookupAndRoutefindingState.clearSharedIntArrays((byte) -105);
          CrossfadingMidiPcmStream.clearDeclaredStaticReferences((byte) -13);
          MissionTrackAndProjectileSupport.clearStaticReferences(13496);
          TickCounterAndSoundEffects.clearStaticReferences((byte) 126);
          PackedByteArrayReader.clearStaticReferences((byte) -94);
          VolumeRampingMidiPcmStream.clearDeclaredStaticReferences((byte) -34);
          StartupProgressAndStatusResources.clearStaticReferences(true);
          AccountNameNormalizationSupport.clearStaticReferences((byte) 122);
          RasterAndMixerState.clearStaticReferences(true);
          LoginPanelAndScoreState.clearLoginAndScoreStatics(121);
          TriangleRasterizer.clearStaticReferences(param0 ^ 111);
          NetworkGameClient.clearStaticReferences((byte) -106);
          ClientContextException.clearStaticReferences(-82);
          GameAppletShell.clearAppletStatics((byte) 88);
          AsyncUrlDownload.clearStaticReferences(-87);
          KeyboardInput.clearStaticReferences(-69);
          MouseInput.clearMouseInputStatics(-31);
          MouseWheelInput.clearStaticReferences((byte) -63);
          SoftwareRasterizer.clearStaticReferences();
          ResourceArchive.clearStaticReferences(-16199);
          GamePacketDiagnostics.clearStaticReferences((byte) -105);
          AchievementNamesAndMissionText.clearStaticReferences(-91);
          PacketBuffer.clearPacketBufferStatics(255);
          CorrectedClientClock.clearClockAndMenuStatics(false);
          ViewportSizingState.clearStaticReferences((byte) 4);
          AccountTextAndPasswordRules.clearAccountTextAndSceneReferences(param0 - 26);
          HudTextAndScoreLookupSupport.clearStaticReferences(99);
          MissionSelectionAndResourceAccess.clearStaticReferences(719371458);
          GamePacketOpcodeAndMissionText.clearStaticReferences(true);
          DestructibleTileSupport.clearStaticReferences(0);
          HighscoreSubmissionAndContactSupport.clearStaticReferences(32);
          AccountSessionSnapshot.clearStaticReferences(31311);
          MissionSelectAndCp1252Support.resetStaticState(false);
          FrameTimer.clearStaticReferences(-107);
          AwtRasterBuffer.clearStaticReferences((byte) -102);
          StartupResourceLoadTracker.clearStartupLoadTrackerStatics(26);
          FullscreenFocusCanvas.clearStaticReferences((byte) -27);
          ViewportSizingController.clearStaticReferences(-40);
          MembershipExpansionPanel.clearStaticReferences(param0 ^ 103);
          MissionMusicFader.clearDeclaredStaticReferences(true);
          GameMenuController.clearStaticReferences(83);
          GameMenuInputDispatcher.clearStaticReferences(false);
          SpriteSheetAndEffectSupport.clearStaticReferences(-12586);
          GridPoint.clearMissionMapGlobals(-9575);
          MissionBriefingScreen.clearStaticReferences(-1);
          MissionMapEditor.clearMapEditorStatics((byte) -66);
          InvalidFieldStatusAndEffectRendering.clearStaticReferences(true);
          PcmResampler.resetStaticState((byte) 76);
          IntrusiveNode.clearStaticReferences((byte) -50);
          ArchiveNetworkClient.clearStaticReferences(-21742);
          DiskCacheWorker.clearStaticReferences(-3);
          ArchiveSourceManager.clearArchiveSourceManagerStatics(-106);
          BufferedRandomAccessFile.clearStaticReferences(false);
          BufferedSocket.clearStaticReferences(200);
          ModalDialogUiState.clearStaticReferences(-14986);
          AchievementPagesAndMeshScratch.clearStaticReferences(-95);
          WorldEntity.clearStaticReferences((byte) 118);
          MissionTextPrompt.clearMissionPromptStatics(2);
          MissionScript.resetStaticState(-3);
          ObjectiveWaypointIndicator.clearStaticReferences((byte) 122);
          WorldObject.clearStaticReferences(-4676);
          SceneryObject.clearDeclaredStaticReferences(-13);
          MissionMap.clearStaticReferences((byte) 21);
          MissionCheckpointState.clearStaticReferences((byte) -8);
          SoundCache.clearStaticReferences(1);
          SubtilePosition.resetStaticState((byte) -50);
          MidiPcmStream.clearMidiStatics(false);
          CursorNodeHashTable.clearStaticReferences(true);
          MusicPatchNode.clearStaticReferences(true);
          MidiFileReader.clearStaticReferences();
          MusicPatchPcmStream.clearMusicPatchStreamStatics(-1);
          AudioOutput.clearStaticReferences();
          AudioPresetFader.clearStaticReferences(false);
          TileLightingAndMenuResources.clearStaticReferences((byte) -121);
          PcmOutputWorker.clearStaticReferences((byte) 60);
          Base37AccountNames.clearStaticReferences((byte) -7);
          ReflectionCheckPacketReader.clearStaticReferences(true);
          AccountValidationAndPacketSupport.clearStaticReferences((byte) -67);
          AccountRequestIdentifier.clearAccountRequestStatics(false);
          HighscoreRequestAndHudAssets.clearStaticReferences(param0 ^ param0);
          KerrusDebriefAndSceneryResources.clearStaticReferences(true);
          LoginCredentialKind.clearStaticReferences(120);
          LoginCredentials.clearSharedSprite(param0 ^ 29);
          CipherPacketBuffer.clearStaticReferences(-10723);
          MeshFaceBucketsAndSoundEffects.clearStaticReferences((byte) 89);
          StartupLogoMeshRenderer.resetStaticState(212563556);
          ConnectionAndRoutefindingState.clearStaticReferences(126);
          ProjectileUpdateSupport.clearProjectileSupportStatics((byte) -102);
          BitmapFont.clearStaticReferences();
          MenuSelectionInput.clearStaticReferences(param0 ^ 28);
          RoutefindingAndMeshBuckets.clearSharedAccountText(1);
          MissionMusicAndPacketState.clearStaticReferences((byte) -85);
          ModalDialogHost.clearStaticReferences(false);
          AccountCreationResultPanel.resetStaticState(true);
          ProgressDialog.releaseDeclaredStaticReferences(8421504);
          StandardContentDialog.clearStandardDialogStatics((byte) 24);
          ProgressMessageDialog.releaseDeclaredStaticReferences(param0 ^ -285);
          AccountRegistrationPanel.clearRegistrationPanelStatics(param0 ^ 28);
          GuestPlayConfirmationForm.clearStaticReferences(82);
          LoginPanel.clearLoginPanelStatics(param0 + 27191);
          DisplayNameSelectionPanel.clearDeclaredStaticReferences((byte) 75);
          WidgetTheme.clearStaticReferences(param0 + 61);
          ArchiveChecksumErrorResources.clearStaticReferences(-32278);
          ArchiveIndex.clearStaticReferences(-17514);
          GzipDecompressor.clearStaticReferences(9992);
          ArchiveProvider.clearStaticReferences(param0 - 109);
          AxisScrollbar.resetDeclaredStaticState(param0 - 139);
          ScrollableMenuPane.releaseDeclaredStaticReferences((byte) 16);
          VerticalScrollbar.resetDeclaredStaticState(-24510);
          MenuWidgetNode.clearSharedGraphicsAndText(false);
          MenuWidget.resetStaticState(-3354);
          BinarySubmissionAndPickupResources.clearStaticReferences(2);
          DualLinkNode.clearDeclaredStaticReferences((byte) 71);
          SpriteBase.clearExpansionTitle(-46);
          NineSliceFrame.clearStaticReferences(false);
          EntityTypeAndRenderSupport.clearStaticReferences(param0 ^ 107);
          SpriteGeometry.clearSpriteGeometryStatics(true);
          VorbisSample.clearStaticReferences();
          VorbisFloor.clearStaticReferences();
          SynthesizerVoice.clearStaticReferences();
          BitWidthAndAppletSessionSupport.clearStaticReferences((byte) -104);
          MissionStatisticsAndMenuDefaults.clearStaticReferences(110);
          ClientAwtAndPacketSupport.clearClientStatics(param0 + 32);
          PowerLinkedEntitySupport.clearEntitySupportSprites(param0 ^ 63);
          PositionalAmbientSoundLoop.clearStaticReferences(true);
          SocketArchiveNetworkClient.clearDeclaredStaticReferences(param0 ^ 212);
          DualLinkNodeDeque.clearStaticReferences(-4);
          NetworkArchiveRequest.clearNetworkRequestStatics(true);
          SectorCacheStore.clearStaticReferences(255);
          DiskArchiveRequest.clearStaticReferences(param0 ^ 26);
          CachedArchiveSource.clearStaticReferences(false);
          BoundedRandomAccessFile.clearStaticReferences(param0 - 28);
          SpriteLoadingAndHighscoreSupport.clearStaticReferences((byte) -98);
          ArchiveRequest.resetStaticState(true);
          IsaacGenerator.clearStaticReferences(true);
          MedicalMissionScript.clearStaticReferences(24);
          LockdownMissionScript.clearLockdownSprites(param0 ^ 107);
          BreachMissionScript.resetDeclaredStaticState(2);
          InfestStationMissionScript.clearInfestStationStatics((byte) 98);
          BridgeMissionScript.clearSharedMenuResources(true);
          NightmareMissionScript.clearStaticReferences((byte) -127);
          InvasionMissionScript.clearStaticReferences(param0 + 112);
          TormentMissionScript.clearStaticReferences(43);
          PlanetsideMissionScript.clearStaticReferences(param0 - 26);
          AccountNameAndMenuSupport.clearStaticReferences(-100);
          FullscreenStatusDialog.clearFullscreenStatusStatics((byte) -115);
          DefaultTextWidgetRenderer.clearStaticReferences(param0 ^ 110);
          RasterProjectionViewport.clearStaticReferences();
          AccountHandshakeAndMissionMusic.clearStaticReferences((byte) 58);
          LogoMeshMaterial.clearStaticReferences(true);
          LogoMesh.clearStaticReferences(true);
          IncomingGamePacketReader.clearStaticReferences((byte) 69);
          StartupCanvasAndEntityShadows.clearStaticReferences(-24221);
          TileLightingAndSpriteDecoding.clearStaticReferences(true);
          StartupAudioAndSamplePlayback.clearStaticReferences(117);
          AccountServicePacketHandlers.clearStaticReferences(-16182);
          DualLinkNodeHashTable.clearStaticReferences((byte) -122);
          GameCanvas.clearStaticReferences(119);
          AccountNameAndAchievementSupport.clearSharedAchievementText(-33);
          IntHashTable.clearStaticReferences(1);
          ByteStorage.clearStaticReferences((byte) -93);
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.clearStaticReferences(-665);
          ReflectionCheckRequest.clearStaticReferences(10448);
          ByteArrayPoolSupport.clearStaticReferences(false);
          LeaderboardRankingState.clearStaticReferences(0);
          LabeledCheckboxRenderer.clearStaticReferences(5592405);
          StatefulWidgetRenderer.clearStaticReferences(true);
          RadialSelectorRenderer.clearStaticReferences(11129);
          TickedSliderRenderer.clearStaticReferences((byte) 76);
          TextLayout.clearStaticReferences(param0 + 6909);
          UiWidget.clearSharedUiReferences(5956);
          InteractiveWidget.clearStaticReferences(84);
          SingleChildWidgetContainer.resetStaticState(1);
          ResizableModalDialog.clearDeclaredStaticReferences(420);
          ModalDialog.clearStaticReferences(param0 ^ -1847325763);
          DequeWidgetContainer.clearDequeWidgetSprites((byte) 75);
          IntrusiveDequeCursor.clearStaticReferences((byte) -52);
          StartupLogoAndProgressDisplay.clearStaticReferences(256);
          OverlayMenuAndArchiveSetup.clearStaticReferences(-1);
          QuickChatPhraseDefinition.clearStaticReferences(-97);
          RegistrationAndIntegerParsing.clearStaticReferences((byte) -63);
          QuickChatPhraseArchive.resetStaticState((byte) 44);
          WeightedObjectCache.clearStaticReferences((byte) 16);
          AccountCreationProgress.clearStaticReferences((byte) -120);
          HuffmanDecoder.clearStaticReferences(param0 + 8253);
          ActiveMissionAndAudioState.clearSharedReferences(50);
          Scenery85Sprite.clearStaticReferences((byte) 122);
          SocketFactory.clearStaticReferences((byte) -112);
          ProxyAuthenticationRequiredException.clearStaticReferences(-128);
          NanoFrameTimer.resetStaticState((byte) -121);
          ImageProducerRasterBuffer.resetStaticState((byte) 107);
          CredentialPayloadWriter.clearStaticReferences(0);
          DisplayMode.clearStaticReferences(param0 - 15701);
          CanvasInputAndScoreSubmissionSupport.clearStaticReferences(0);
          WhirlpoolHasher.clearStaticReferences(2107940192);
          MidiNoteMask.clearSharedMissionReferences((byte) -52);
          MusicPatch.clearMusicPatchStatics(118);
          MusicPatchEnvelope.clearStaticReferences(true);
          MousePositionAndCp1252Input.clearStaticReferences((byte) -120);
          LabeledWidgetContainer.clearStaticReferences(0);
          TextInputField.clearTextInputFieldGlobals(10);
          EditableTextField.resetStaticState(25);
          ContentTransitionDialog.clearDeclaredStaticReferences((byte) -56);
          NameSuggestionsPanel.clearStaticReferences(-125);
          RichTextWidget.clearStaticReferences(true);
          ValidationStatusIcon.clearValidationIconStatics(11460);
          ValidationStatusWidget.clearDeclaredStaticReferences((byte) 78);
          CheckboxWidget.clearDeclaredStaticReferences((byte) -72);
          TextFieldValidator.clearValidatorStatics(param0 - 4);
          ClientLookupTables.clearStaticReferences(true);
          RegistrationAgreementPane.clearAgreementPaneStatics(0);
          RadialSelectorWidget.clearDeclaredStaticReferences(-123);
          TickedSliderWidget.clearDeclaredStaticReferences((byte) 83);
          SoundFilter.clearStaticReferences();
          LogoMeshDecoder.clearStaticReferences(16976);
          RichTextLayout.clearRichTextLayoutStatics(param0 + 99);
          DirectByteStorage.clearDirectByteStorageStatics((byte) 70);
          GrowableIntArray.clearStaticReferences(49);
          DraggableWidgetContainer.clearDeclaredStaticReferences((byte) -122);
          DropTargetWidgetContainer.clearDeclaredStaticReferences((byte) -55);
          QuickChatParameterType.clearStaticReferences(30401);
          IntrusiveNodeHashTable.clearStaticReferences(-1);
          DualLinkDeque.clearDequeAndCanvasStatics(-1667734544);
          WeightedCacheEntry.clearWeightedCacheStatics(param0 - 13);
          StrongReferenceCacheEntry.clearStaticReferences(false);
          ProxySocketFactory.clearProxySocketFactoryStatics(true);
          ShadedMeshRenderer.clearSharedSpritesAndText(89);
          NodeHashTableIterator.clearStaticReferences(65);
          SecondaryNodeDequeIterator.clearStaticReferences((byte) -13);
          TrackedSoundNode.resetStaticState(false);
          AudioChannelLevels.clearStaticReferences((byte) 111);
          PendingServerRequest.clearStaticReferences(-128);
          ThemedButtonRenderer.clearStaticReferences(true);
          LinkTextWidgetRenderer.clearLinkRendererStatics(70);
          PanelTextWidgetRenderer.clearSharedPanelAssets(param0 - 822203963);
          PasswordTextWidgetRenderer.clearDeclaredStaticReferences(param0 + 93);
          CheckboxWidgetRenderer.clearStaticReferences((byte) -90);
          AlphaWidgetContainer.clearAlphaWidgetStatics(608);
          PendingHighscoreLookup.clearHighscoreLookupStatics(128);
          PendingScoreSubmission.resetStaticState(0);
          HighscorePlayerNameEntry.clearStaticReferences(24074);
          ContactListEntry.clearStaticReferences(17469);
          EntityMovementAndScoreRequests.clearStaticReferences(-13206);
          StartupProgressAndMeshMaterials.clearStaticReferences((byte) -104);
          PendingIntegerArrayRequest.clearStaticReferences(-1);
          PendingAchievementScoreLookup.clearStaticReferences(5);
          PendingByteArrayRead.clearStaticReferences(param0 ^ 29);
          PendingBinarySubmission.clearStaticReferences(false);
          PendingScoreLookup.clearStaticReferences(false);
          PendingIntegerRecordUpdate.clearDeclaredStaticReferences((byte) 86);
          EmailAvailabilityRequest.clearStaticReferences(-111);
          AccountConnectionPhase.clearStaticReferences(90);
          DelayedPacket.clearDelayedPacketGlobals(3);
          RememberedLoginMethod.resetStaticState(false);
          EncodedNameCredentials.resetStaticState(64);
          TypeZeroEncodedNameCredentials.clearStaticReferences(126);
          TextIdentifierCredentials.clearStaticReferences((byte) -62);
          SavedRasterState.clearStaticReferences(-20150);
          AccountRequestState.releaseStatics((byte) -125);
          AccountServiceResult.clearStaticReferences(47);
          DialogMessagePane.clearStaticReferences(66);
          FullscreenNoticeType.clearStaticReferences((byte) -99);
          WidgetStyleLayer.clearStaticReferences(0);
          TextLineMetrics.clearStaticReferences((byte) -12);
          AccountNameAvailabilityValidator.clearStaticReferences((byte) -69);
          PasswordValidator.clearStaticReferences((byte) -87);
          EmailFormatValidator.clearDeclaredStaticReferences(117);
          ConfirmedEmailAvailabilityValidator.clearEmailAndEntityStatics(-1);
          AgeValidator.clearAgeValidatorStatics(83);
          MatchingFieldValidator.clearStaticReferences((byte) -109);
          DisplayModeEnumerator.clearDisplayModeEnumerationStatics(34);
          TextHotspotBounds.clearDeclaredStaticReferences((byte) 10);
          FieldValidationStatus.clearStaticReferences(-88);
          DebouncedFieldValidator.clearStaticReferences(125);
          AccountValidationError.clearStaticReferences(-125);
          this.field_G = null;
          this.field_o = null;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "HostileSpawn.PA(" + param0 + ')');
        }
    }

    private final void initializeCustomCursorSupport(byte param0) {
        try {
          Class var3 = null;
          Class var2 = java.awt.Toolkit.class;
          try {
            VolumeRampingMidiPcmStream.field_eb = var2.getMethod("createCustomCursor", new Class[]{java.awt.Image.class, java.awt.Point.class, String.class});
            var3 = Class.forName("java.awt.image.BufferedImage");
            DropTargetWidgetContainer.field_F = var3.getConstructor(new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
            MenuWidget.field_eb = var3.getField("TYPE_INT_ARGB").getInt((Object) null);
            BitWidthAndAppletSessionSupport.field_e = var3.getMethod("setRGB", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, int[].class, Integer.TYPE, Integer.TYPE});
          } catch (IllegalAccessException illegalAccessException) {
            VolumeRampingMidiPcmStream.field_eb = null;
            return;
          } catch (ClassNotFoundException classNotFoundException) {
            VolumeRampingMidiPcmStream.field_eb = null;
            return;
          } catch (NoSuchMethodException noSuchMethodException) {
            VolumeRampingMidiPcmStream.field_eb = null;
            return;
          } catch (NoSuchFieldException noSuchFieldException) {
            VolumeRampingMidiPcmStream.field_eb = null;
            return;
          }
          try {
            if (param0 >= -30) {
              field_K = (int[]) null;
            }
          } catch (RuntimeException runtimeException) {
            throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "HostileSpawn.U(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void loadEnemyAnimationSprites(int param0) {
        RgbSprite[] dupTemp$0 = null;
        RgbSprite[][] stackIn_10_0 = null;
        int stackIn_10_1 = 0;
        RuntimeException decompiledCaughtException = null;
        RgbSprite[][][] var2 = null;
        RuntimeException var2_ref = null;
        RgbSprite[][][] var3 = null;
        RgbSprite[] var3_array = null;
        int var4 = 0;
        RgbSprite[][] var5 = null;
        int var6 = 0;
        var6 = field_I ? 1 : 0;
        try {
          DequeWidgetContainer.field_y = new RgbSprite[7][];
          GameMenuController.field_D = new RgbSprite[7][];
          ClientLookupTables.field_c = new RgbSprite[7][];
          DualLinkNodeHashTable.field_g = new RgbSprite[7][];
          ArchiveIndex.field_f = new RgbSprite[7][];
          Bzip2State.field_y = new RgbSprite[7][];
          AccountServicePacketHandlers.field_a = new RgbSprite[7][];
          LockdownMissionScript.field_i = new RgbSprite[7][];
          WhirlpoolHasher.field_f = new RgbSprite[7][];
          ConnectionAndRoutefindingState.field_b = new RgbSprite[7][];
          FullscreenStatusDialog.field_eb = new RgbSprite[7][];
          LockdownMissionScript.field_i[4] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, FieldValidationStatus.bitwiseXor(param0, 76), "", "spawn_guard_attack");
          LockdownMissionScript.field_i[5] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 92, "", "spawn_guard_death");
          LockdownMissionScript.field_i[0] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 122, "", "spawn_guard_idle");
          if (param0 != 39) {
            return;
          }
          LockdownMissionScript.field_i[1] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, param0 + 86, "", "spawn_guard_walk");
          WhirlpoolHasher.field_f[5] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 115, "", "spawn_dormant_death");
          WhirlpoolHasher.field_f[1] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 124, "", "spawn_dormant_walk");
          WhirlpoolHasher.field_f[5] = WhirlpoolHasher.field_f[1];
          WhirlpoolHasher.field_f[0] = WhirlpoolHasher.field_f[1];
          WhirlpoolHasher.field_f[4] = WhirlpoolHasher.field_f[1];
          GameMenuController.field_D[4] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 102, "", "spawn_queen_attack");
          GameMenuController.field_D[5] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, FieldValidationStatus.bitwiseXor(param0, 87), "", "spawn_queen_death");
          GameMenuController.field_D[0] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 91, "", "spawn_queen_idle");
          GameMenuController.field_D[1] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, FieldValidationStatus.bitwiseXor(param0, 67), "", "spawn_queen_walk");
          ConnectionAndRoutefindingState.field_b[4] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 102, "", "spawn_runner_attack");
          ConnectionAndRoutefindingState.field_b[5] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 102, "", "spawn_runner_death");
          ConnectionAndRoutefindingState.field_b[0] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, param0 + 69, "", "spawn_runner_idle");
          ConnectionAndRoutefindingState.field_b[1] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 125, "", "spawn_runner_walk");
          AccountServicePacketHandlers.field_a[4] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, FieldValidationStatus.bitwiseXor(param0, 74), "", "spawn_spitter_attack");
          AccountServicePacketHandlers.field_a[5] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 93, "", "spawn_spitter_death");
          AccountServicePacketHandlers.field_a[0] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 117, "", "spawn_spitter_idle");
          AccountServicePacketHandlers.field_a[1] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 126, "", "spawn_spitter_walk");
          ArchiveIndex.field_f[4] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 119, "", "spawn_praetorian_attack");
          ArchiveIndex.field_f[5] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, param0 + 74, "", "spawn_praetorian_death");
          ArchiveIndex.field_f[0] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, FieldValidationStatus.bitwiseXor(param0, 70), "", "spawn_praetorian_idle");
          ArchiveIndex.field_f[1] = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 93, "", "spawn_praetorian_walk");
          var2 = new RgbSprite[][][]{ClientLookupTables.field_c, LockdownMissionScript.field_i, WhirlpoolHasher.field_f, GameMenuController.field_D, ConnectionAndRoutefindingState.field_b, AccountServicePacketHandlers.field_a, DualLinkNodeHashTable.field_g, DequeWidgetContainer.field_y, ArchiveIndex.field_f};
          var3 = var2;
          var4 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var4 >= var3.length))) {
            var5 = var3[var4];
            stackIn_10_0 = var5;
            stackIn_10_1 = 2;
            if (var6 == 0) {
              dupTemp$0 = var5[1];
              var5[3] = dupTemp$0;
              stackIn_10_0[stackIn_10_1] = dupTemp$0;
              var4++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_10_0 = AccountServicePacketHandlers.field_a;
            stackIn_10_1 = 0;
          }
          var3_array = new RgbSprite[stackIn_10_0[stackIn_10_1].length + AccountServicePacketHandlers.field_a[4].length];
          ArrayBlockSupport.copyObjectRange(AccountServicePacketHandlers.field_a[4], 0, var3_array, 0, AccountServicePacketHandlers.field_a[4].length);
          ArrayBlockSupport.copyObjectRange(AccountServicePacketHandlers.field_a[0], 0, var3_array, AccountServicePacketHandlers.field_a[4].length, AccountServicePacketHandlers.field_a[0].length);
          AccountServicePacketHandlers.field_a[4] = var3_array;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2_ref), "HostileSpawn.IA(" + param0 + ')');
        }
    }

    private final void loadOriginalCampaignLevels(int param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        int var3 = 0;
        Object stackIn_12_0 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = field_I ? 1 : 0;
        try {
          GridPoint.field_h[0][3] = InvalidFieldStatusAndEffectRendering.field_h.getFileByName("level01-new.dat", "", 0);
          GridPoint.field_h[0][4] = InvalidFieldStatusAndEffectRendering.field_h.getFileByName("level02-new.dat", "", 0);
          GridPoint.field_h[0][5] = InvalidFieldStatusAndEffectRendering.field_h.getFileByName("level03-new.dat", "", param0 + 0);
          GridPoint.field_h[0][6] = InvalidFieldStatusAndEffectRendering.field_h.getFileByName("level04-new.dat", "", 0);
          GridPoint.field_h[0][7] = InvalidFieldStatusAndEffectRendering.field_h.getFileByName("level05-new.dat", "", 0);
          GridPoint.field_h[0][8] = InvalidFieldStatusAndEffectRendering.field_h.getFileByName("level06-new.dat", "", 0);
          GridPoint.field_h[0][9] = InvalidFieldStatusAndEffectRendering.field_h.getFileByName("level07-new.dat", "", 0);
          GridPoint.field_h[0][0] = InvalidFieldStatusAndEffectRendering.field_h.getFileByName("levelf1-new.dat", "", param0);
          GridPoint.field_h[0][1] = InvalidFieldStatusAndEffectRendering.field_h.getFileByName("levelf2-new.dat", "", 0);
          GridPoint.field_h[0][2] = InvalidFieldStatusAndEffectRendering.field_h.getFileByName("levelf3-new.dat", "", FieldValidationStatus.bitwiseXor(param0, 0));
          var2_int = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var2_int >= 10))) {
            stackIn_12_0 = null;
            if (var3 == 0) {
              if (stackIn_12_0 == GridPoint.field_h[0][var2_int]) {
                System.err.println("Error loading leveldata for kerrus[" + var2_int + "]");
              }
              var2_int++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_12_0 = null;
          }
          InvalidFieldStatusAndEffectRendering.field_h = (ResourceArchive) (stackIn_12_0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "HostileSpawn.AA(" + param0 + ')');
        }
    }

    final void updateGameTick(byte param0) {
        boolean discarded$0 = false;
        boolean stackIn_18_1 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        PendingBinarySubmission var2 = null;
        RuntimeException var2_ref = null;
        int var3_int = 0;
        PendingAchievementScoreLookup var3 = null;
        int var4 = 0;
        int var2_intLifetime1;
        var4 = field_I ? 1 : 0;
        try {
          TickCounterAndSoundEffects.field_c = TickCounterAndSoundEffects.field_c + 1;
          ActiveMissionAndAudioState.serviceAudioAndPruneSoundNodes(14470);
          if (null != RichTextLayout.field_s) {
            RichTextLayout.field_s.updateFade(param0 ^ 53);
          }
          if (param0 != -35) {
            this.prepareGameShutdown(-72);
          }
          if (DestructibleTileSupport.field_f &&
            !StatefulWidgetRenderer.field_w.hasTrackReference(ProgressMessageDialog.field_tb, 105)) {
            AccountHandshakeAndMissionMusic.startMissionSoundtrack(true);
            DestructibleTileSupport.field_f = false;
          }
          stackIn_18_1 = (null != ImageProducerRasterBuffer.field_q);
          this.serviceFramework(stackIn_18_1, param0 + 9803);
          if (PendingIntegerArrayRequest.field_m) {
            MenuWidgetNode.initializeGameResourceArchives(-112);
            PendingIntegerArrayRequest.field_m = false;
          }
          if (null != ImageProducerRasterBuffer.field_q &&
            ImageProducerRasterBuffer.field_q.focusLost) {
            BufferedSocket.showOptionMenuOnFocusChange((byte) 113);
            MissionTextPrompt.attachCanvasInputListeners(-112, ImageProducerRasterBuffer.field_q);
            ImageProducerRasterBuffer.field_q.exitFullscreen(true, GamePacketDiagnostics.field_b);
            ImageProducerRasterBuffer.field_q = null;
            GameAppletShell.field_h.requestFocus();
          }
          if (!ScoreLookupAndRoutefindingState.shouldShowStartupProgress((byte) -97)) {
            boolean decompiledFrameRemainder0 = true;
            boolean decompiledFrameCompleted2 = true;
            if (!ModalDialog.field_N) {
              discarded$0 = this.advanceGameAssetLoading(4);
              decompiledFrameRemainder0 = (var4 != 0);
            }
            if (decompiledFrameRemainder0) {
              if ((null != ArchiveSourceManager.field_j) &&
                (decompiledFrameRemainder0 = !(!ArchiveSourceManager.field_j.field_l))) {
                var2_int = ArchiveSourceManager.field_j.field_j.length;
                var3_int = 0;
                scanLoop1: while (true) {
                  if (var2_int > var3_int) {
                    AxisScrollbar.field_Ob[var3_int] = ArchiveSourceManager.field_j.field_j[var3_int];
                    ArchiveProvider.field_c[var3_int] = AccountValidationError.bitwiseOr(ArchiveProvider.field_c[var3_int], AxisScrollbar.field_Ob[var3_int]);
                    var3_int++;
                    if (var4 == 0) {
                      continue;
                    }
                  } else {
                    if (!StrongReferenceCacheEntry.isPackedBitSet(18, AxisScrollbar.field_Ob, false)) {
                      break scanLoop1;
                    }
                  }
                  DualLinkNodeDeque.field_g[18] = AccountTextAndPasswordRules.substituteIndexedPlaceholders(new String[]{AchievementNamesAndMissionText.field_b[18]}, 91, TextInputField.field_Y);
                  break;
                }
                ArchiveSourceManager.field_j = null;
                MouseWheelInput.finishDialogAnimations((byte) -43);
                var3 = (PendingAchievementScoreLookup) (IntrusiveDeque.field_c.beginForward(param0 - 68));
                while (var3 != null) {
                  FullscreenStatusDialog.enqueueAchievementScoreLookup(125, 4, var3);
                  var3 = (PendingAchievementScoreLookup) (IntrusiveDeque.field_c.nextForward(12684));
                  if (var4 != 0) {
                    decompiledFrameCompleted2 = false;
                    break;
                  }
                }
                if (decompiledFrameCompleted2) {
                  decompiledFrameRemainder0 = (var4 != 0);
                }
              }
              if ((decompiledFrameRemainder0) &&
                (decompiledFrameCompleted2)) {
                if (ProxySocketFactory.field_h[0] != null) {
                  this.consumeScoreLookupResult((byte) 113, 0);
                  decompiledFrameRemainder0 = (var4 != 0);
                }
                if (decompiledFrameRemainder0) {
                  if (ProxySocketFactory.field_h[1] == null) {
                    if (LabeledWidgetContainer.field_L != null) {
                      if (LabeledWidgetContainer.field_L.field_j) {
                        LabeledWidgetContainer.field_L = null;
                        if (var4 != 0) {
                          this.updateGameOverlays((byte) 76);
                          this.consumeScoreLookupResult((byte) 113, 1);
                        }
                      }
                    } else {
                      this.updateGameOverlays((byte) 76);
                      if (var4 != 0) {
                        this.consumeScoreLookupResult((byte) 113, 1);
                      }
                    }
                  } else {
                    this.consumeScoreLookupResult((byte) 113, 1);
                  }
                }
              }
            }
            boolean decompiledFrameCompleted1 = true;
            boolean decompiledFrameCompleted0 = true;
            if (!StandardContentDialog.isGuestSession(3)) {
              while (true) {
                var2 = (PendingBinarySubmission) (MusicPatchNode.field_o.removeFirst(18120));
                if (null == var2) {
                  break;
                }
                RadialSelectorWidget.enqueueBinarySubmission(var2, 6, -7347);
                if (var4 != 0) {
                  decompiledFrameCompleted1 = false;
                  break;
                }
              }
            }
            if (decompiledFrameCompleted1) {
              while (IncomingGamePacketReader.pollIncomingGamePacket(23278, ReflectionCheckRequest.field_l)) {
                this.dispatchCommonPacket((byte) 126);
                if (var4 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
              }
              if (decompiledFrameCompleted0) {
                RichTextLayout.flushOutgoingGamePackets(0, -22370);
              }
            }
            if (!EditableTextField.canProcessAccountUi(false)) {
              return;
            }
            var2_intLifetime1 = this.attemptReconnect((byte) -75);
            if (var2_intLifetime1 == 0 ||
              var2_intLifetime1 == 1) {
              FullscreenStatusDialog.resendPendingServerRequests(2, -107);
              EntityMovementAndScoreRequests.resendPendingHighscoreRequests((byte) -21, 3);
              NineSliceFrame.resendPendingScoreAndArrayRequests((byte) 113, 4);
              SubtilePosition.resendAchievementAndScoreQueries(-22248, 5);
              PendingScoreSubmission.resendQueuedServerRequests(6, 65535);
            }
            if (var2_intLifetime1 == 2) {
              MenuWidgetNode.updateAccountProgressScreen(true);
            }
            if (var4 == 0) {
              return;
            }
          }
          this.updateLoginFlow(-12752);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2_ref), "HostileSpawn.HA(" + param0 + ')');
        }
    }

    final static char decodeCp1252Byte(int param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        char stackIn_18_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3 = 0;
        try {
          if (param0 != 3) {
            field_F = false;
          }
          var2_int = 255 & param1;
          if (0 == var2_int) {
            throw new IllegalArgumentException("" + Integer.toString(var2_int, 16));
          }
          if (128 <= var2_int &&
            var2_int < 160) {
            var3 = VolumeRampingMidiPcmStream.field_hb[-128 + var2_int];
            if (var3 == 0) {
              var3 = 63;
            }
            var2_int = var3;
          }
          stackIn_18_0 = (char)var2_int;
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2), "HostileSpawn.SA(" + param0 + ',' + param1 + ')');
        }
    }

    public HostileSpawn() {
        this.field_D = 0;
        try {
          EntityTypeAndRenderSupport.field_g = (java.applet.Applet) (this);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "HostileSpawn.<init>()");
        }
    }

    private final boolean advanceGameAssetLoading(int param0) {
        Throwable decompiledCaughtException = null;
        NullPointerException var2 = null;
        int var2_int = 0;
        PcmResampler var2_ref = null;
        RuntimeException var2_ref2 = null;
        int var3 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var3 = field_I ? 1 : 0;
        try {
          AsyncUrlDownload.initializeMenuOptionLabels((byte) 118);
          try {
            AccountValidationAndPacketSupport.updateAccountScreenInput((byte) 112, AccountValidationError.field_c);
          } catch (java.lang.NullPointerException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (NullPointerException) (Object) decompiledCaughtException;
          }
          boolean decompiledFrameCompleted0 = true;
          boolean decompiledFrameCompleted1 = true;
          boolean decompiledFrameCompleted2 = true;
          boolean decompiledFrameCompleted3 = true;
          boolean decompiledFrameCompleted4 = true;
          if (TextHotspotBounds.field_m == null) {
            TextHotspotBounds.field_m = new WorldEntity[3000];
            var2_int = 0;
            while (var2_int < 3000) {
              TextHotspotBounds.field_m[var2_int] = new WorldEntity();
              var2_int++;
              if (var3 != 0) {
                decompiledFrameCompleted4 = false;
                break;
              }
            }
          }
          if ((decompiledFrameCompleted4) &&
            (null == GameMenuController.field_n)) {
            GameMenuController.field_n = new WorldEntity[3000];
            var2_int = 0;
            while (3000 > var2_int) {
              GameMenuController.field_n[var2_int] = new WorldEntity();
              var2_int++;
              if (var3 != 0) {
                decompiledFrameCompleted3 = false;
                break;
              }
            }
          }
          if ((decompiledFrameCompleted3) &&
            (InvasionMissionScript.field_w == null)) {
            InvasionMissionScript.field_w = new SceneryObject[3000];
            var2_int = 0;
            while (3000 > var2_int) {
              InvasionMissionScript.field_w[var2_int] = new SceneryObject();
              var2_int++;
              if (var3 != 0) {
                decompiledFrameCompleted2 = false;
                break;
              }
            }
          }
          if ((decompiledFrameCompleted2) &&
            (null == AlphaWidgetContainer.field_F)) {
            AlphaWidgetContainer.field_F = new WorldObject[8000];
            var2_intLifetime2 = 0;
            while (var2_intLifetime2 < 8000) {
              AlphaWidgetContainer.field_F[var2_intLifetime2] = new WorldObject();
              var2_intLifetime2++;
              if (var3 != 0) {
                decompiledFrameCompleted1 = false;
                break;
              }
            }
          }
          if ((decompiledFrameCompleted1) &&
            (DestructibleTileSupport.field_b == null)) {
            DestructibleTileSupport.field_b = new WorldObject[1000];
            var2_intLifetime1 = 0;
            while (var2_intLifetime1 < 1000) {
              DestructibleTileSupport.field_b[var2_intLifetime1] = new WorldObject();
              var2_intLifetime1++;
              if (var3 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
          }
          if ((decompiledFrameCompleted0) &&
            (param0 != 4)) {
            return false;
          }
          if (null == ModalDialog.field_P) {
            if (DequeWidgetContainer.field_C != null) {
              this.loadGameplaySprites((byte) -113);
              return false;
            }
            if (null != MissionMusicFader.field_t) {
              this.loadFloorAndBackgroundTextures(-4);
              return false;
            }
            if (null != InvalidFieldStatusAndEffectRendering.field_h) {
              this.loadOriginalCampaignLevels(param0 - 4);
              return false;
            }
            if (ResizableModalDialog.field_S > 0 &&
              null != IsaacGenerator.field_h) {
              this.loadVengeanceCampaignLevels(28974);
              return false;
            }
            MatchingFieldValidator.setTargetFrameRate(50, param0 ^ 3);
            DisplayNameSelectionPanel.playTrackAtFullVolume((byte) -17, AccountTextAndPasswordRules.field_h);
            IntrusiveNode.field_d = this;
            this.configureInterfaceThemeAndCursor(300);
            ClientLookupTables.field_h = new GameMenuController(true);
            if (!StandardContentDialog.isGuestSession(3)) {
              ArchiveSourceManager.field_j = BinarySubmissionAndPickupResources.queueIntegerArrayRequest(4, -2178);
              ClientLookupTables.field_h.refreshCampaignMenuAndScores(-121);
            }
            ModalDialog.field_N = true;
            MissionScript.resetGameTiming(8036);
            return true;
          }
          if (ModalDialog.field_P.ensureIndexLoaded(-15879) &&
            ModalDialog.field_P.tryLoadAllGroups(param0 ^ 4)) {
            if (InteractiveWidget.field_F.ensureIndexLoaded(param0 - 15883) &&
              InteractiveWidget.field_F.tryLoadAllGroups(0)) {
              if (ArchiveNetworkClient.field_h.ensureIndexLoaded(-15879) &&
                ArchiveNetworkClient.field_h.tryLoadAllGroups(0)) {
                if (StartupAudioAndSamplePlayback.field_a.ensureIndexLoaded(param0 ^ -15875) &&
                  StartupAudioAndSamplePlayback.field_a.tryLoadAllGroups(0)) {
                  if (DequeWidgetContainer.field_C.ensureIndexLoaded(-15879) &&
                    DequeWidgetContainer.field_C.tryLoadAllGroups(param0 ^ 4)) {
                    if (InvalidFieldStatusAndEffectRendering.field_h.ensureIndexLoaded(param0 ^ -15875) &&
                      InvalidFieldStatusAndEffectRendering.field_h.tryLoadAllGroups(param0 ^ 4)) {
                      if (IsaacGenerator.field_h.ensureIndexLoaded(-15879) &&
                        IsaacGenerator.field_h.tryLoadAllGroups(0)) {
                        if (null != IncomingGamePacketReader.field_a && (!IncomingGamePacketReader.field_a.ensureIndexLoaded(param0 ^ -15875) ||
                          !IncomingGamePacketReader.field_a.tryLoadGroupByName(-8088, "basic"))) {
                          StartupProgressAndMeshMaterials.setStartupProgress(param0 ^ 16, AccountRequestIdentifier.formatNamedArchiveGroupProgress(IncomingGamePacketReader.field_a, "basic", 47, PendingServerRequest.field_h, WeightedCacheEntry.field_r), 40.0f);
                          return false;
                        }
                        if (MissionMusicFader.field_t.ensureIndexLoaded(-15879) &&
                          MissionMusicFader.field_t.tryLoadAllGroups(0)) {
                          if (RegistrationAgreementPane.field_J != null && (!RegistrationAgreementPane.field_J.ensureIndexLoaded(-15879) ||
                            !RegistrationAgreementPane.field_J.tryLoadAllGroups(param0 ^ 4))) {
                            StartupProgressAndMeshMaterials.setStartupProgress(param0 ^ 16, DirectByteStorage.formatArchiveLoadProgress(FrameTimer.field_a, RegistrationAgreementPane.field_J, MenuWidgetNode.field_r, (byte) -58), 50.0f);
                            return false;
                          }
                          if (IncomingGamePacketReader.field_a.ensureIndexLoaded(param0 - 15883) &&
                            IncomingGamePacketReader.field_a.tryLoadGroupByName(-8088, "basicfont12")) {
                            if (ResourceArchive.field_a.ensureIndexLoaded(-15879) &&
                              ResourceArchive.field_a.tryLoadGroupByName(param0 ^ -8084, "basicfont12")) {
                              if (IncomingGamePacketReader.field_a.ensureIndexLoaded(-15879) &&
                                IncomingGamePacketReader.field_a.tryLoadGroupByName(param0 - 8092, "kartika13")) {
                                if (ResourceArchive.field_a.ensureIndexLoaded(-15879) &&
                                  ResourceArchive.field_a.tryLoadGroupByName(-8088, "kartika13")) {
                                  MouseWheelInput.finishDialogAnimations((byte) -43);
                                  LogoMeshMaterial.field_e = LogoMeshMaterial.field_e - MidiPcmStream.field_r;
                                  MidiPcmStream.field_r = 0;
                                  CredentialPayloadWriter.field_e = 0;
                                  var2_ref = this.loadBaseSoundEffects(-96);
                                  this.loadAdditionalSoundEffects(22, var2_ref);
                                  this.loadAndPreloadMusic(111);
                                  return false;
                                }
                                StartupProgressAndMeshMaterials.setStartupProgress(param0 + 16, AccountRequestIdentifier.formatNamedArchiveGroupProgress(ResourceArchive.field_a, "kartika13", 84, MenuWidgetNode.field_r, FrameTimer.field_a), 17.0f);
                                return false;
                              }
                              StartupProgressAndMeshMaterials.setStartupProgress(20, AccountRequestIdentifier.formatNamedArchiveGroupProgress(IncomingGamePacketReader.field_a, "kartika13", 113, PendingServerRequest.field_h, WeightedCacheEntry.field_r), 11.0f);
                              return false;
                            }
                            StartupProgressAndMeshMaterials.setStartupProgress(20, AccountRequestIdentifier.formatNamedArchiveGroupProgress(ResourceArchive.field_a, "basicfont12", 125, MenuWidgetNode.field_r, FrameTimer.field_a), 15.0f);
                            return false;
                          }
                          StartupProgressAndMeshMaterials.setStartupProgress(20, AccountRequestIdentifier.formatNamedArchiveGroupProgress(IncomingGamePacketReader.field_a, "basicfont12", param0 ^ 57, PendingServerRequest.field_h, WeightedCacheEntry.field_r), 14.0f);
                          return false;
                        }
                        StartupProgressAndMeshMaterials.setStartupProgress(20, AccountRequestIdentifier.formatNamedArchiveGroupProgress(StartupAudioAndSamplePlayback.field_a, "", 66, PendingServerRequest.field_h, WeightedCacheEntry.field_r), 80.0f);
                        return false;
                      }
                      StartupProgressAndMeshMaterials.setStartupProgress(20, DirectByteStorage.formatArchiveLoadProgress(MouseInput.field_f, IsaacGenerator.field_h, ProgressMessageDialog.field_rb, (byte) -82), 35.0f);
                      return false;
                    }
                    StartupProgressAndMeshMaterials.setStartupProgress(param0 ^ 16, DirectByteStorage.formatArchiveLoadProgress(MouseInput.field_f, InvalidFieldStatusAndEffectRendering.field_h, ProgressMessageDialog.field_rb, (byte) 68), 30.0f);
                    return false;
                  }
                  StartupProgressAndMeshMaterials.setStartupProgress(20, DirectByteStorage.formatArchiveLoadProgress(WeightedCacheEntry.field_r, DequeWidgetContainer.field_C, PendingServerRequest.field_h, (byte) -88), 25.0f);
                  return false;
                }
                StartupProgressAndMeshMaterials.setStartupProgress(param0 ^ 16, DirectByteStorage.formatArchiveLoadProgress(GzipDecompressor.field_i, StartupAudioAndSamplePlayback.field_a, SoundCache.field_g, (byte) 79), 20.0f);
                return false;
              }
              StartupProgressAndMeshMaterials.setStartupProgress(20, DirectByteStorage.formatArchiveLoadProgress(GzipDecompressor.field_i, ArchiveNetworkClient.field_h, SoundCache.field_g, (byte) 102), 15.0f);
              return false;
            }
            StartupProgressAndMeshMaterials.setStartupProgress(param0 ^ 16, DirectByteStorage.formatArchiveLoadProgress(PanelTextWidgetRenderer.field_v, InteractiveWidget.field_F, CorrectedClientClock.field_c, (byte) 84), 10.0f);
            return false;
          }
          StartupProgressAndMeshMaterials.setStartupProgress(20, DirectByteStorage.formatArchiveLoadProgress(PanelTextWidgetRenderer.field_v, ModalDialog.field_P, CorrectedClientClock.field_c, (byte) -112), 5.0f);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2_ref2), "HostileSpawn.VA(" + param0 + ')');
        }
    }

    private final void consumeScoreLookupResult(byte param0, int param1) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (ProxySocketFactory.field_h[param1].field_j) {
            if (ProxySocketFactory.field_h[param1].field_h[0] > ViewportSizingController.field_k[param1]) {
              ViewportSizingController.field_k[param1] = ProxySocketFactory.field_h[param1].field_h[0];
            }
            ProxySocketFactory.field_h[param1] = null;
          }
          ClientLookupTables.field_h.field_E = null;
          if (param0 != 113) {
            field_C = (RgbSprite) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var3), "HostileSpawn.RA(" + param0 + ',' + param1 + ')');
        }
    }

    private final void drawAchievementNotification(int param0) {
        PcmResampler discarded$1 = null;
        AchievementNotification var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var5 = field_I ? 1 : 0;
        try {
          if (param0 >= -113) {
            discarded$1 = this.loadBaseSoundEffects(-36);
          }
          var2 = (AchievementNotification) (QuickChatPhraseArchive.field_i.beginForward(-54));
          if (null != var2) {
            var4 = this.field_D;
            if (80 <= var4) {
              if (var4 < 230) {
                var3 = 8;
                if (var5 != 0) {
                  var3 = -(var4 / 2) + 123;
                  var3 = var4 / 2 - 32;
                }
              } else {
                var3 = -(var4 / 2) + 123;
                if (var5 != 0) {
                  var3 = var4 / 2 - 32;
                }
              }
            } else {
              var3 = var4 / 2 - 32;
            }
            VerticalScrollbar.field_Kb[var2.field_h].drawQuarterSizeAveraged(8, var3);
            ValidationStatusWidget.field_Z.drawString(AchievementNamesAndMissionText.field_b[var2.field_h], 48, MissionMap.field_A.field_y + var3, 65280, -1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2_ref), "HostileSpawn.OA(" + param0 + ')');
        }
    }

    final void renderFrame(byte param0) {
        Object stackIn_5_0 = null;
        boolean stackIn_12_0 = false;
        Object stackIn_12_1 = null;
        boolean stackIn_15_2 = false;
        RuntimeException decompiledCaughtException = null;
        Object var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        var4 = field_I ? 1 : 0;
        try {
          if (ImageProducerRasterBuffer.field_q == null) {
            stackIn_5_0 = GameAppletShell.field_h;
          } else {
            stackIn_5_0 = ImageProducerRasterBuffer.field_q;
          }
          var2 = stackIn_5_0;
          if (ScoreLookupAndRoutefindingState.shouldShowStartupProgress((byte) -97)) {
            stackIn_12_0 = false;
            stackIn_12_1 = var2;
            stackIn_15_2 = (ImageProducerRasterBuffer.field_q != null) || (PcmResampler.field_a);
            ResourceArchive.drawLoadingFrame(stackIn_12_0, (java.awt.Canvas) (stackIn_12_1), stackIn_15_2);
            return;
          }
          if (!ModalDialog.field_N) {
            StartupCanvasAndEntityShadows.drawStartupProgressToCanvas((java.awt.Canvas) (var2), false);
            return;
          }
          boolean decompiledFrameRemainder0 = true;
          if (null != DelayedPacket.field_o) {
            SoftwareRasterizer.clearRaster();
            DelayedPacket.field_o.drawBriefing(104);
            decompiledFrameRemainder0 = (var4 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (null != ClientLookupTables.field_h) {
              ContentTransitionDialog.setGameCursor(108, 0);
              ClientLookupTables.field_h.renderMenuFrame(26);
              decompiledFrameRemainder0 = (var4 != 0);
            }
            if (decompiledFrameRemainder0) {
              boolean decompiledSharedTail0 = (null == this.field_G);
              if (!decompiledSharedTail0) {
                this.field_G.drawMapEditor((byte) -99);
                decompiledSharedTail0 = (var4 != 0);
              }
              if (decompiledSharedTail0) {
                var3 = 1;
                if (0 <= PendingIntegerArrayRequest.field_h) {
                  var3 = 0;
                  if (var4 != 0 &&
                    ByteArrayPoolSupport.field_i >= 0) {
                    var3 = 2;
                  }
                } else {
                  if (ByteArrayPoolSupport.field_i >= 0) {
                    var3 = 2;
                  }
                }
                ContentTransitionDialog.setGameCursor(105, var3);
                SoundCache.drawGameplayFrame(false);
              }
            }
          }
          this.drawFrameOverlaysAndPresent((java.awt.Canvas) (var2), 67);
          if (param0 > -34) {
            this.loadFloorAndBackgroundTextures(112);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2_ref), "HostileSpawn.MA(" + param0 + ')');
        }
    }

    private final void loadFloorAndBackgroundTextures(int param0) {
        RgbSprite[][] stackIn_11_0 = null;
        RuntimeException decompiledCaughtException = null;
        RgbSprite[][] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        RgbSprite[][] var2Lifetime1;
        int var3Lifetime1;
        var4 = field_I ? 1 : 0;
        try {
          MedicalMissionScript.field_i[4] = new RgbSprite(MissionMusicFader.field_t.getFileByName("starfield.jpg", "", 0), (java.awt.Component) ((Object) GameAppletShell.field_h));
          var2 = new RgbSprite[8][];
          var2[0] = SpriteSheetAndRadialShading.sliceSpriteSheet(new RgbSprite(MissionMusicFader.field_t.getFileByName("floors_1.jpg", "", 0), (java.awt.Component) ((Object) GameAppletShell.field_h)), 20, 8);
          var2[1] = SpriteSheetAndRadialShading.sliceSpriteSheet(new RgbSprite(MissionMusicFader.field_t.getFileByName("floors_2.jpg", "", param0 + 4), (java.awt.Component) ((Object) GameAppletShell.field_h)), 20, 8);
          var2[2] = SpriteSheetAndRadialShading.sliceSpriteSheet(new RgbSprite(MissionMusicFader.field_t.getFileByName("floors_3.jpg", "", 0), (java.awt.Component) ((Object) GameAppletShell.field_h)), 20, 8);
          var2[3] = SpriteSheetAndRadialShading.sliceSpriteSheet(new RgbSprite(MissionMusicFader.field_t.getFileByName("floors_4.jpg", "", FieldValidationStatus.bitwiseXor(param0, param0)), (java.awt.Component) ((Object) GameAppletShell.field_h)), 20, 8);
          var2[5] = SpriteSheetAndRadialShading.sliceSpriteSheet(new RgbSprite(MissionMusicFader.field_t.getFileByName("floors_6.jpg", "", param0 + 4), (java.awt.Component) ((Object) GameAppletShell.field_h)), 20, 8);
          var2[6] = SpriteSheetAndRadialShading.sliceSpriteSheet(new RgbSprite(MissionMusicFader.field_t.getFileByName("floors_7.jpg", "", 0), (java.awt.Component) ((Object) GameAppletShell.field_h)), 20, 8);
          PlanetsideMissionScript.field_d = new RgbSprite[1280];
          var3 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var3 >= 8))) {
            stackIn_11_0 = var2;
            if (var4 == 0) {
              if (stackIn_11_0[var3] != null) {
                ArrayBlockSupport.copyObjectRange(var2[var3], 0, PlanetsideMissionScript.field_d, var3 * 160, 160);
              }
              var3++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_11_0 = (RgbSprite[][]) null;
          }
          var2Lifetime1 = stackIn_11_0;
          PendingIntegerArrayRequest.field_p = new RgbSprite(MissionMusicFader.field_t.getFileByName("bg.jpg", "", 0), (java.awt.Component) ((Object) GameAppletShell.field_h));
          SavedRasterState.field_h = new RgbSprite(MissionMusicFader.field_t.getFileByName("hs_logo.jpg", "", 0), (java.awt.Component) ((Object) GameAppletShell.field_h));
          var3Lifetime1 = 0;
          while (SavedRasterState.field_h.field_D.length > var3Lifetime1) {
            if (var4 != 0) {
              return;
            }
            if ((255 & SavedRasterState.field_h.field_D[var3Lifetime1] >> 16) < 10) {
              SavedRasterState.field_h.field_D[var3Lifetime1] = 0;
            }
            var3Lifetime1++;
          }
          TormentMissionScript.field_n.setAsRasterTarget((byte) 125);
          MissionMusicFader.field_t = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2_ref), "HostileSpawn.V(" + param0 + ')');
        }
    }

    private final void loadVengeanceCampaignLevels(int param0) {
        try {
          GridPoint.field_h[1][0] = IsaacGenerator.field_h.getFileByName("level_01.dat", "", 0);
          GridPoint.field_h[1][1] = IsaacGenerator.field_h.getFileByName("level_02.dat", "", FieldValidationStatus.bitwiseXor(param0, 28974));
          GridPoint.field_h[1][2] = IsaacGenerator.field_h.getFileByName("level_03.dat", "", FieldValidationStatus.bitwiseXor(param0, 28974));
          GridPoint.field_h[1][3] = IsaacGenerator.field_h.getFileByName("level_04.dat", "", FieldValidationStatus.bitwiseXor(param0, param0));
          GridPoint.field_h[1][4] = IsaacGenerator.field_h.getFileByName("level_05.dat", "", param0 - 28974);
          GridPoint.field_h[1][5] = IsaacGenerator.field_h.getFileByName("level_06.dat", "", param0 - 28974);
          GridPoint.field_h[1][6] = IsaacGenerator.field_h.getFileByName("level_07.dat", "", 0);
          GridPoint.field_h[1][7] = IsaacGenerator.field_h.getFileByName("level_08.dat", "", 0);
          GridPoint.field_h[1][8] = IsaacGenerator.field_h.getFileByName("level_09.dat", "", 0);
          GridPoint.field_h[1][9] = IsaacGenerator.field_h.getFileByName("level_10.dat", "", 0);
          IsaacGenerator.field_h = null;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "HostileSpawn.JA(" + param0 + ')');
        }
    }

    private final void updateGameOverlays(byte param0) {
        int fieldTemp$0 = 0;
        boolean stackIn_27_1 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var2_intLifetime1;
        try {
          ActiveMissionAndAudioState.field_n = ActiveMissionAndAudioState.field_n + MousePositionAndCp1252Input.field_c;
          FrameTimer.field_b = FrameTimer.field_b - MousePositionAndCp1252Input.field_c;
          if (EditableTextField.field_L != 0) {
            NanoFrameTimer.field_m = NanoFrameTimer.field_m + 1;
            ActiveMissionAndAudioState.field_n = ActiveMissionAndAudioState.field_n + RememberedLoginMethod.field_a;
            FrameTimer.field_b = FrameTimer.field_b - LogoMesh.field_o * NanoFrameTimer.field_m;
            RememberedLoginMethod.field_a = RememberedLoginMethod.field_a - LogoMesh.field_o;
          }
          if (PendingBinarySubmission.field_l) {
            ClientLookupTables.field_h.refreshCampaignMenuAndScores(param0 ^ -35);
            DefaultTextWidgetRenderer.enterFullscreenForNotice(false, (byte) 99);
            PendingBinarySubmission.field_l = false;
          }
          if (AccountNameAndMenuSupport.isOptionMenuOpen(-23322)) {
            var2_int = WeightedCacheEntry.pollOptionMenuInput(-83);
            if (var2_int == 2 &&
              ImageProducerRasterBuffer.field_q != null) {
              MissionTextPrompt.attachCanvasInputListeners(15, ImageProducerRasterBuffer.field_q);
              ImageProducerRasterBuffer.field_q.exitFullscreen(true, GamePacketDiagnostics.field_b);
              ImageProducerRasterBuffer.field_q = null;
              GameAppletShell.field_h.requestFocus();
            }
            if (var2_int == 3) {
              LabeledWidgetContainer.toggleFullscreenNotice(true, (byte) -90);
            }
            if (var2_int == 4) {
              PendingBinarySubmission.field_l = true;
              DropTargetWidgetContainer.openGuestSessionLogin(0);
            }
            return;
          }
          if (LogoMesh.requestConnectionAndCheckReady(param0 - 202)) {
            stackIn_27_1 = (ImageProducerRasterBuffer.field_q != null);
            var2_intLifetime1 = this.pollAccountUiActions(stackIn_27_1, param0 - 77);
            if (var2_intLifetime1 != 1) {
              if (var2_intLifetime1 != 2) {
                return;
              }
              if (ImageProducerRasterBuffer.field_q != null) {
                MissionTextPrompt.attachCanvasInputListeners(15, ImageProducerRasterBuffer.field_q);
                ImageProducerRasterBuffer.field_q.exitFullscreen(true, GamePacketDiagnostics.field_b);
                ImageProducerRasterBuffer.field_q = null;
                GameAppletShell.field_h.requestFocus();
              }
              StartupLogoAndProgressDisplay.openQuitPage(param0 - 1, BufferedRandomAccessFile.getActiveApplet(-1));
              if (!field_I) {
                return;
              }
            }
            if (null != ImageProducerRasterBuffer.field_q) {
              MissionTextPrompt.attachCanvasInputListeners(param0 - 38, ImageProducerRasterBuffer.field_q);
              ImageProducerRasterBuffer.field_q.exitFullscreen(true, GamePacketDiagnostics.field_b);
              ImageProducerRasterBuffer.field_q = null;
              GameAppletShell.field_h.requestFocus();
            }
            return;
          }
          if (null != DelayedPacket.field_o) {
            DelayedPacket.field_o.advanceBriefingAnimation((byte) -114);
            if (0 != LogoMesh.field_o) {
              DelayedPacket.field_o.startExitFade(param0 ^ -816);
            }
            if (DelayedPacket.field_o.isExitFadeComplete((byte) -66)) {
              DelayedPacket.field_o = null;
            }
            return;
          }
          if (param0 != 76) {
            field_K = (int[]) null;
          }
          if (null != QuickChatPhraseArchive.field_i.beginForward(-103)) {
            fieldTemp$0 = this.field_D + 1;
            this.field_D = this.field_D + 1;
            if (fieldTemp$0 == 335) {
              this.field_D = 0;
              QuickChatPhraseArchive.field_i.removeFirst(18120);
            }
          }
          LoginCredentials.field_c = LoginCredentials.field_c + 10;
          if (0 < this.field_H) {
            this.field_H = this.field_H - 1;
          }
          if (LoginCredentials.field_c > 512) {
            LoginCredentials.field_c = 0;
          }
          if (ImageProducerRasterBuffer.field_q != null &&
            ImageProducerRasterBuffer.field_q.focusLost) {
            BufferedSocket.showOptionMenuOnFocusChange((byte) 110);
            MissionTextPrompt.attachCanvasInputListeners(29, ImageProducerRasterBuffer.field_q);
            ImageProducerRasterBuffer.field_q.exitFullscreen(true, GamePacketDiagnostics.field_b);
            ImageProducerRasterBuffer.field_q = null;
            GameAppletShell.field_h.requestFocus();
          }
          if (ClientLookupTables.field_h != null) {
            GameMenuInputDispatcher.dispatchGameMenuInput(-27587);
            RichTextLayout.field_s.fadeToPreset(0, (byte) 95);
            return;
          }
          if (null != this.field_G) {
            this.field_G.processMapEditorInput(32);
            return;
          }
          ValidationStatusIcon.advanceMissionTick((byte) -59);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2), "HostileSpawn.BA(" + param0 + ')');
        }
    }

    final void initializeGame(int param0) {
        RuntimeException runtimeException = null;
        MidiPcmStream var2 = null;
        VolumeRampingMidiPcmStream var3 = null;
        VolumeRampingMidiPcmStream var4 = null;
        VolumeRampingMidiPcmStream var5 = null;
        CrossfadingMidiPcmStream var6 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.initializeFramework(9, false, 11, 23, 0, false, 13, 10);
          RasterAndMixerState.field_c = new PcmStreamMixer();
          var2 = new MidiPcmStream();
          var2.setChannelProgram(param0 + 4325, 128, 9);
          var3 = new VolumeRampingMidiPcmStream();
          var4 = new VolumeRampingMidiPcmStream(var3);
          var5 = new VolumeRampingMidiPcmStream(var3);
          var6 = new CrossfadingMidiPcmStream(var3, var4, var5);
          RichTextLayout.field_s = new MissionMusicFader(var5);
          SpriteBase.initializeAudioOutput(var6, -25127, 22050, (java.awt.Component) ((Object) GameAppletShell.field_h), true, GamePacketDiagnostics.field_b);
          if (param0 != -4323) {
            this.configureInterfaceThemeAndCursor(-15);
          }
          CrossfadingMidiPcmStream.field_v = new ReverbPcmStream(RasterAndMixerState.field_c);
          CrossfadingMidiPcmStream.field_v.setInputGain(0.5f);
          CrossfadingMidiPcmStream.field_v.setFeedbackGain(0.699999988079071f);
          CrossfadingMidiPcmStream.field_v.setDampingTimeMicros(30.0f);
          CrossfadingMidiPcmStream.field_v.setWetGain(0.4000000059604645f);
          CrossfadingMidiPcmStream.field_v.setDryGain(0.6000000238418579f);
          CrossfadingMidiPcmStream.field_v.setStereoWidth(0.30000001192092896f);
          ClientAwtAndPacketSupport.field_e.setRootStream(CrossfadingMidiPcmStream.field_v);
          ValidationStatusIcon.field_O = ValidationStatusIcon.field_O / 4;
          PendingByteArrayRead.field_p = new GridPoint();
          this.configureGamePacketHandlers(true, (byte) 44, true, true, true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "HostileSpawn.GA(" + param0 + ')');
        }
    }

    final static void openSubscriptionPage(java.applet.Applet param0, int param1) {
        try {
          java.net.URL var2 = null;
          if (param1 > -18) {
            HostileSpawn.decodeCp1252Byte(-115, (byte) 85);
          }
          try {
            var2 = new java.net.URL(param0.getCodeBase(), "subscribe.ws");
            param0.getAppletContext().showDocument(ByteStorage.addUpdatedSessionParameters(param0, true, var2), "_top");
          } catch (Exception exception) {
            exception.printStackTrace();
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void drawFrameOverlaysAndPresent(java.awt.Canvas param0, int param1) {
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        try {
          this.drawAchievementNotification(param1 ^ -59);
          if (!AccountNameAndMenuSupport.isOptionMenuOpen(param1 - 23389)) {
            if (LogoMesh.requestConnectionAndCheckReady(param1 - 178)) {
              stackIn_10_0 = (ImageProducerRasterBuffer.field_q != null);
              TextFieldValidator.drawAccountOverlay(stackIn_10_0, (byte) 127);
              if (field_I) {
                SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, 128);
                var3_int = -8 + (320 - NetworkArchiveRequest.getFullscreenOverlayWidth(0) / 2 - 8);
                var4 = -8 + (240 - LinkTextWidgetRenderer.getFullscreenOverlayHeight((byte) -1) / 2) - 8;
                var5 = 16 + NetworkArchiveRequest.getFullscreenOverlayWidth(param1 ^ 67) + 16;
                var6 = 16 + (LinkTextWidgetRenderer.getFullscreenOverlayHeight((byte) -1) + 16);
                SoftwareRasterizer.fillRectangle(var3_int - 8, -8 + var4, var5 + 16, var6 + 16, 0);
                DestructibleTileSupport.drawFullscreenDialog(param1 + 44);
              }
            }
          } else {
            SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, 128);
            var3_int = -8 + (320 - NetworkArchiveRequest.getFullscreenOverlayWidth(0) / 2 - 8);
            var4 = -8 + (240 - LinkTextWidgetRenderer.getFullscreenOverlayHeight((byte) -1) / 2) - 8;
            var5 = 16 + NetworkArchiveRequest.getFullscreenOverlayWidth(param1 ^ 67) + 16;
            var6 = 16 + (LinkTextWidgetRenderer.getFullscreenOverlayHeight((byte) -1) + 16);
            SoftwareRasterizer.fillRectangle(var3_int - 8, -8 + var4, var5 + 16, var6 + 16, 0);
            DestructibleTileSupport.drawFullscreenDialog(param1 + 44);
          }
          if (param1 != 67) {
            this.field_D = 109;
          }
          DualLinkDeque.drawRasterToCanvas(0, param0, (byte) 97, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_20_0 = var3;
          stackIn_20_1 = new StringBuilder().append("HostileSpawn.QA(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void loadScenerySprites(int param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = field_I ? 1 : 0;
        try {
          CrossfadingMidiPcmStream.field_y = MouseInput.loadNamedSprite("", 127, "Scenery_1", DequeWidgetContainer.field_C);
          KerrusDebriefAndSceneryResources.field_f = DelayedPacket.loadNamedRgbSprites(DequeWidgetContainer.field_C, 97, "", "Scenery_2");
          PendingScoreSubmission.field_h = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_3", DequeWidgetContainer.field_C, false);
          AccountNameNormalizationSupport.field_c = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_4", DequeWidgetContainer.field_C, false);
          SocketArchiveNetworkClient.field_v = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_5", DequeWidgetContainer.field_C, false);
          ValidationStatusIcon.field_L = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_6", DequeWidgetContainer.field_C, false);
          GridPoint.field_d = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_7", DequeWidgetContainer.field_C, false);
          CredentialPayloadWriter.field_a = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_8", DequeWidgetContainer.field_C, false);
          CheckboxWidgetRenderer.field_b = MouseInput.loadNamedSprite("", -76, "Scenery_9", DequeWidgetContainer.field_C);
          SubtilePosition.field_d = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_10", DequeWidgetContainer.field_C, false);
          MissionTrackAndProjectileSupport.field_e = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_11", DequeWidgetContainer.field_C, false);
          MissionTrackAndProjectileSupport.field_b = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_12", DequeWidgetContainer.field_C, false);
          NodeHashTableIterator.field_g = MouseInput.loadNamedSprite("", -74, "Scenery_13", DequeWidgetContainer.field_C);
          SoundCache.field_a = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_14", DequeWidgetContainer.field_C, false);
          ReflectionCheckRequest.field_v = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_15", DequeWidgetContainer.field_C, false);
          GameMenuController.field_q = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_16", DequeWidgetContainer.field_C, false);
          ByteArrayPoolSupport.field_b = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_17", DequeWidgetContainer.field_C, false);
          EntityMovementAndScoreRequests.field_l = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_18", DequeWidgetContainer.field_C, false);
          DebouncedFieldValidator.field_j = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_19", DequeWidgetContainer.field_C, false);
          RasterAndMixerState.field_b = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_20", DequeWidgetContainer.field_C, false);
          PowerLinkedEntitySupport.field_a = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "computer_console1_e_tga", DequeWidgetContainer.field_C, false);
          InvalidFieldStatusAndEffectRendering.field_b = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "computer_console1_n_tga", DequeWidgetContainer.field_C, false);
          PendingServerRequest.field_j = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "computer_console1_s_tga", DequeWidgetContainer.field_C, false);
          PendingScoreLookup.field_o = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "computer_console1_w_tga", DequeWidgetContainer.field_C, false);
          BreachMissionScript.field_j = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "computer_console2_e_tga", DequeWidgetContainer.field_C, false);
          IsaacGenerator.field_f = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "computer_console2_n_tga", DequeWidgetContainer.field_C, false);
          BreachMissionScript.field_l = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "computer_console2_s_tga", DequeWidgetContainer.field_C, false);
          PacketBuffer.field_j = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "computer_console2_w_tga", DequeWidgetContainer.field_C, false);
          MouseInput.field_k = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_21", DequeWidgetContainer.field_C, false);
          PowerLinkedEntitySupport.field_b = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_22", DequeWidgetContainer.field_C, false);
          CachedArchiveSource.field_y = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_23", DequeWidgetContainer.field_C, false);
          FullscreenFocusCanvas.field_h = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_24", DequeWidgetContainer.field_C, false);
          KeyboardInput.field_j = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_25", DequeWidgetContainer.field_C, false);
          ImageProducerRasterBuffer.field_o = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_26", DequeWidgetContainer.field_C, false);
          AwtRasterBuffer.field_h = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_27", DequeWidgetContainer.field_C, false);
          MusicPatchEnvelope.field_j = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_28", DequeWidgetContainer.field_C, false);
          ProgressDialog.field_hb = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_29", DequeWidgetContainer.field_C, false);
          CipherPacketBuffer.field_w = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_30", DequeWidgetContainer.field_C, false);
          MembershipExpansionPanel.field_d = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_31", DequeWidgetContainer.field_C, false);
          EditableTextField.field_S = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_32", DequeWidgetContainer.field_C, false);
          CheckboxWidgetRenderer.field_d = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_33", DequeWidgetContainer.field_C, false);
          GameCanvas.field_h = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_34", DequeWidgetContainer.field_C, false);
          StartupProgressAndStatusResources.field_b = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_35", DequeWidgetContainer.field_C, false);
          LabeledWidgetContainer.field_C = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_36", DequeWidgetContainer.field_C, false);
          ResizableModalDialog.field_W = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "explosive_crate_e_tga", DequeWidgetContainer.field_C, false);
          IsaacGenerator.field_c = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "explosive_crate_n_tga", DequeWidgetContainer.field_C, false);
          ProxySocketFactory.field_f = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "explosive_crate_s_tga", DequeWidgetContainer.field_C, false);
          HighscoreSubmissionAndContactSupport.field_e = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "explosive_crate_w_tga", DequeWidgetContainer.field_C, false);
          FullscreenFocusCanvas.field_f = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "health_big_tga", DequeWidgetContainer.field_C, false);
          MissionCheckpointState.field_e = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "health_sm_tga", DequeWidgetContainer.field_C, false);
          SecondaryNodeDequeIterator.field_f = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_37", DequeWidgetContainer.field_C, false);
          GamePacketDiagnostics.field_a = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_38", DequeWidgetContainer.field_C, false);
          LoginCredentialKind.field_c = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_39", DequeWidgetContainer.field_C, false);
          LogoMeshMaterial.field_h = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_40", DequeWidgetContainer.field_C, false);
          InvasionMissionScript.field_p = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_41", DequeWidgetContainer.field_C, false);
          CanvasInputAndScoreSubmissionSupport.field_e = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_42", DequeWidgetContainer.field_C, false);
          GamePacketOpcodeAndMissionText.field_b = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_43", DequeWidgetContainer.field_C, false);
          NodeHashTableIterator.field_d = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_44", DequeWidgetContainer.field_C, false);
          PasswordTextWidgetRenderer.field_z = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_45", DequeWidgetContainer.field_C, false);
          ProxyAuthenticationRequiredException.field_a = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_46", DequeWidgetContainer.field_C, false);
          GameCanvas.field_k = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_47", DequeWidgetContainer.field_C, false);
          MeshFaceBucketsAndSoundEffects.field_a = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_48", DequeWidgetContainer.field_C, false);
          PendingAchievementScoreLookup.field_l = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_49", DequeWidgetContainer.field_C, false);
          ActiveMissionAndAudioState.field_c = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_50", DequeWidgetContainer.field_C, false);
          GrowableIntArray.field_a = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_51", DequeWidgetContainer.field_C, false);
          AccountHandshakeAndMissionMusic.field_g = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_52", DequeWidgetContainer.field_C, false);
          CheckboxWidget.field_H = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_53", DequeWidgetContainer.field_C, false);
          QuickChatParameterType.field_a = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_54", DequeWidgetContainer.field_C, false);
          ProxySocketFactory.field_l = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_55", DequeWidgetContainer.field_C, false);
          AchievementPagesAndMeshScratch.field_e = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_56", DequeWidgetContainer.field_C, false);
          AccountTextAndPasswordRules.field_d = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_57", DequeWidgetContainer.field_C, false);
          DualLinkDeque.field_b = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_58", DequeWidgetContainer.field_C, false);
          EditableTextField.field_R = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_59", DequeWidgetContainer.field_C, false);
          PendingHighscoreLookup.field_k = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_60", DequeWidgetContainer.field_C, false);
          ClientAwtAndPacketSupport.field_b = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_61", DequeWidgetContainer.field_C, false);
          DefaultTextWidgetRenderer.field_h = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_62", DequeWidgetContainer.field_C, false);
          FullscreenStatusDialog.field_cb = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_63", DequeWidgetContainer.field_C, false);
          SocketFactory.field_c = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_64", DequeWidgetContainer.field_C, false);
          PositionalAmbientSoundLoop.field_m = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_65", DequeWidgetContainer.field_C, false);
          SpriteGeometry.field_B = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_66", DequeWidgetContainer.field_C, false);
          AgeValidator.field_p = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_67", DequeWidgetContainer.field_C, false);
          DraggableWidgetContainer.field_N = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_68", DequeWidgetContainer.field_C, false);
          BufferedSocket.field_f = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_69", DequeWidgetContainer.field_C, false);
          BridgeMissionScript.field_j = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_70", DequeWidgetContainer.field_C, false);
          Bzip2State.field_C = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_71", DequeWidgetContainer.field_C, false);
          TickedSliderWidget.field_L = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_72", DequeWidgetContainer.field_C, false);
          IncomingGamePacketReader.field_b = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_73", DequeWidgetContainer.field_C, false);
          AccountConnectionPhase.field_c = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_74", DequeWidgetContainer.field_C, false);
          RememberedLoginMethod.field_e = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_75", DequeWidgetContainer.field_C, false);
          ArchiveNetworkClient.field_d = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_76", DequeWidgetContainer.field_C, false);
          MouseInput.field_l = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_77", DequeWidgetContainer.field_C, false);
          ReflectionCheckRequest.field_i = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_78", DequeWidgetContainer.field_C, false);
          AudioChannelLevels.field_b = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_79", DequeWidgetContainer.field_C, false);
          AccountSessionSnapshot.field_c = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_80", DequeWidgetContainer.field_C, false);
          OverlayMenuAndArchiveSetup.field_b = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_81", DequeWidgetContainer.field_C, false);
          FieldValidationStatus.field_f = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "reactor_tga", DequeWidgetContainer.field_C, false);
          LoginCredentials.field_b = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "reactor_damaged_tga", DequeWidgetContainer.field_C, false);
          PacketBuffer.field_k = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "shuttle_tga", DequeWidgetContainer.field_C, false);
          AsyncUrlDownload.field_a = MouseInput.loadNamedSprite("", param0 ^ 13124, "shield_module", DequeWidgetContainer.field_C);
          SceneryObject.field_P = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "explosive_charge", DequeWidgetContainer.field_C, false);
          MouseInput.loadNamedSprite("", -21, "cloak_module", DequeWidgetContainer.field_C);
          MembershipExpansionPanel.field_r = MouseInput.loadNamedSprite("", -78, "invulnerability_module", DequeWidgetContainer.field_C);
          KeyboardInput.field_h = MouseInput.loadNamedSprite("", param0 ^ 13130, "explosive_shells", DequeWidgetContainer.field_C);
          MissionMapEditor.field_l = MouseInput.loadNamedSprite("", 120, "fusion_power", DequeWidgetContainer.field_C);
          SpriteSheetAndEffectSupport.field_b = MouseInput.loadNamedSprite("", -67, "incendiary_rockets", DequeWidgetContainer.field_C);
          BufferedRandomAccessFile.field_l = MouseInput.loadNamedSprite("", 111, "plasma_fire", DequeWidgetContainer.field_C);
          if (param0 != 13119) {
            return;
          }
          BitWidthAndAppletSessionSupport.field_b = MouseInput.loadNamedSprite("", -48, "powered_boots", DequeWidgetContainer.field_C);
          KeyboardInput.field_f = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "security_pass", DequeWidgetContainer.field_C, false);
          ModalDialogUiState.field_a = PendingScoreSubmission.loadNamedRgbSpriteFrames((byte) 33, "", DequeWidgetContainer.field_C, "doors_hammerhead");
          DisplayMode.field_a = MouseInput.loadNamedSprite("", -116, "door_twiddles_hammerhead_h", DequeWidgetContainer.field_C);
          BreachMissionScript.field_d = MouseInput.loadNamedSprite("", 125, "door_twiddles_hammerhead_v", DequeWidgetContainer.field_C);
          PendingScoreSubmission.field_o = PendingScoreSubmission.loadNamedRgbSpriteFrames((byte) 33, "", DequeWidgetContainer.field_C, "doors_planet");
          TextLayout.field_a = MouseInput.loadNamedSprite("", 118, "door_twiddles_planet_h", DequeWidgetContainer.field_C);
          MissionTrackAndProjectileSupport.field_c = MouseInput.loadNamedSprite("", 125, "door_twiddles_planet_v", DequeWidgetContainer.field_C);
          ScrollableMenuPane.field_Hb = PendingScoreSubmission.loadNamedRgbSpriteFrames((byte) 33, "", DequeWidgetContainer.field_C, "doors_station");
          TileLightingAndSpriteDecoding.field_c = MouseInput.loadNamedSprite("", param0 - 13003, "door_twiddles_station_h", DequeWidgetContainer.field_C);
          IsaacGenerator.field_d = MouseInput.loadNamedSprite("", -86, "door_twiddles_station_v", DequeWidgetContainer.field_C);
          PendingIntegerArrayRequest.field_k = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_82", DequeWidgetContainer.field_C, false);
          MouseInput.field_g = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_83", DequeWidgetContainer.field_C, false);
          ImageProducerRasterBuffer.field_n = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_84", DequeWidgetContainer.field_C, false);
          Scenery85Sprite.field_a = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_85", DequeWidgetContainer.field_C, false);
          SpriteSheetAndEffectSupport.field_f = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_86", DequeWidgetContainer.field_C, false);
          MenuWidget.field_xb = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_87", DequeWidgetContainer.field_C, false);
          DiskArchiveRequest.field_C = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_88", DequeWidgetContainer.field_C, false);
          DiskArchiveRequest.field_z = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_89", DequeWidgetContainer.field_C, false);
          FrameTimer.field_d = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_90", DequeWidgetContainer.field_C, false);
          IsaacGenerator.field_j = MouseInput.loadNamedSprite("", param0 ^ -13180, "Scenery_91", DequeWidgetContainer.field_C);
          AccountSessionSnapshot.field_g = MouseInput.loadNamedSprite("", -91, "Scenery_92", DequeWidgetContainer.field_C);
          MatchingFieldValidator.field_y = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_93", DequeWidgetContainer.field_C, false);
          ClientContextException.field_d = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_94", DequeWidgetContainer.field_C, false);
          AccountHandshakeAndMissionMusic.field_b = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_95", DequeWidgetContainer.field_C, false);
          AccountNameAvailabilityValidator.field_q = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_96", DequeWidgetContainer.field_C, false);
          AccountValidationAndPacketSupport.field_a = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_97", DequeWidgetContainer.field_C, false);
          WorldObject.field_d = MouseInput.loadNamedSprite("", -33, "Scenery_98", DequeWidgetContainer.field_C);
          BinarySubmissionAndPickupResources.field_a = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_99", DequeWidgetContainer.field_C, false);
          ByteArrayPoolSupport.field_e = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_100", DequeWidgetContainer.field_C, false);
          ResourceArchive.field_l = MouseInput.loadNamedSprite("", 110, "Scenery_101", DequeWidgetContainer.field_C);
          DestructibleTileSupport.field_e = MouseInput.loadNamedSprite("", 120, "bend_a_1", DequeWidgetContainer.field_C);
          HighscorePlayerNameEntry.field_e = MouseInput.loadNamedSprite("", param0 ^ 13138, "bend_b_2", DequeWidgetContainer.field_C);
          MusicPatchPcmStream.field_r = MouseInput.loadNamedSprite("", 123, "corner_c_1", DequeWidgetContainer.field_C);
          MissionMap.field_w = MouseInput.loadNamedSprite("", param0 ^ 13121, "corner_c_2", DequeWidgetContainer.field_C);
          AgeValidator.field_o = MouseInput.loadNamedSprite("", param0 ^ -13139, "corner_c_3", DequeWidgetContainer.field_C);
          TextIdentifierCredentials.field_e = MouseInput.loadNamedSprite("", 24, "corner_d_4", DequeWidgetContainer.field_C);
          MissionMusicAndPacketState.field_a = MouseInput.loadNamedSprite("", param0 - 13007, "diagonal_d_1", DequeWidgetContainer.field_C);
          PositionalAmbientSoundLoop.field_i = MouseInput.loadNamedSprite("", param0 - 13121, "diagonal_d_2", DequeWidgetContainer.field_C);
          HighscoreSubmissionAndContactSupport.field_i = MouseInput.loadNamedSprite("", -46, "diagonal_d_3", DequeWidgetContainer.field_C);
          ByteArrayPoolSupport.field_j = MouseInput.loadNamedSprite("", -112, "Scenery_103", DequeWidgetContainer.field_C);
          PanelTextWidgetRenderer.field_t = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_107", DequeWidgetContainer.field_C, false);
          ContactListEntry.field_Lb = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_108", DequeWidgetContainer.field_C, false);
          EncodedNameCredentials.field_f = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_109", DequeWidgetContainer.field_C, false);
          MissionMapEditor.field_g = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_110", DequeWidgetContainer.field_C, false);
          DelayedPacket.field_m = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_111", DequeWidgetContainer.field_C, false);
          MousePositionAndCp1252Input.field_a = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_112", DequeWidgetContainer.field_C, false);
          TypeZeroEncodedNameCredentials.field_p = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_113", DequeWidgetContainer.field_C, false);
          ArchiveIndex.field_e = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_114", DequeWidgetContainer.field_C, false);
          DualLinkDeque.field_c = MouseInput.loadNamedSprite("", 1, "Scenery_115", DequeWidgetContainer.field_C);
          WeightedObjectCache.field_h = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_116", DequeWidgetContainer.field_C, false);
          QuickChatPhraseDefinition.field_r = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_117", DequeWidgetContainer.field_C, false);
          InfestStationMissionScript.field_l = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_118", DequeWidgetContainer.field_C, false);
          SpriteGeometry.field_q = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_119", DequeWidgetContainer.field_C, false);
          field_C = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_120", DequeWidgetContainer.field_C, false);
          IntHashTable.field_a = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_121", DequeWidgetContainer.field_C, false);
          TextIdentifierCredentials.field_h = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_122", DequeWidgetContainer.field_C, false);
          GamePacketDiagnostics.field_d = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_123", DequeWidgetContainer.field_C, false);
          IntrusiveNodeHashTable.field_a = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_124", DequeWidgetContainer.field_C, false);
          GuestPlayConfirmationForm.field_J = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_125", DequeWidgetContainer.field_C, false);
          AchievementNotification.field_l = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_126", DequeWidgetContainer.field_C, false);
          StartupLogoMeshRenderer.field_a = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_127", DequeWidgetContainer.field_C, false);
          AccountRequestIdentifier.field_d = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "Scenery_128", DequeWidgetContainer.field_C, false);
          PositionalAmbientSoundLoop.field_g = new RgbSprite[106];
          ContactListEntry.field_Kb = new RgbSprite[PositionalAmbientSoundLoop.field_g.length];
          var2_int = 0;
          do {
            if (var2_int >= 43) {
              ViewportSizingState.field_b = PendingScoreSubmission.loadNamedRgbSpriteFrames((byte) 33, "", DequeWidgetContainer.field_C, "spinning_fans");
              PositionalAmbientSoundLoop.field_g[43] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "tentacles_corner2", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[44] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "tentacles_straight2", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[45] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "tentacles_straight4", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[46] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "tentacles_straight6", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[47] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "tentacles_straight8", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[48] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "tentacles_t_junction2", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[49] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "tentacles_x_junction2", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[50] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_fadeleft", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[51] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_faderight", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[52] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_innercorner3a", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[53] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_innercorner5a", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[54] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_innerstraight3_2a", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[55] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_innerstraight3_3a", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[56] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_innerstraight5_3a", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[57] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_innerstraight5_4a", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[58] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_outercorner3a", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[59] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_outercorner5a", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[60] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_outerstraight3_2a", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[61] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_outerstraight3_3a", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[62] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_outerstraight5_3a", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[63] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_outerstraight5_4a", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[64] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_patch_straight1", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[65] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_patch_straight2", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[66] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_patch_straight3", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[67] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_patch_outercorner1", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[68] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_patch_outercorner2", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[69] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_patch_innercorner1", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[70] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_patch_innercorner2", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[71] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_patch_small1", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[72] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_patch_small2", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[73] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_patch_small3", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[74] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "floor_tentacles_patch_small4", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[75] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "extra_scenery_f5", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[76] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "extra_scenery_f6", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[77] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "scenery_e4", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[78] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "scenery_e5", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[79] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "scenery_e6", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[80] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "scenery_e7", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[81] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "scenery_e8", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[82] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "scenery_e9", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[83] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "scenery_e10", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[84] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "bookshelf1", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[85] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "bookshelf2", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[86] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "bookshelf3", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[87] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "bookshelf4", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[88] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "bookshelf5", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[89] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "bookshelf6", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[90] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "allthatwasleft", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[91] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "bigradialscorch", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[92] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "bloodsplat_green", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[93] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "bloodsplat_red", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[94] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "oilslick1", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[95] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "oilslick2", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[96] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "scorchmark1", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[97] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "skid", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[98] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "smallradialscorch", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[99] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "flightcontrolpanel1", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[100] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "flightcontrolpanel2", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[101] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "flightcontrolpanel3", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[102] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "onebigrock", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[103] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "tinyrocks", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[104] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "tinyrocks2", DequeWidgetContainer.field_C, false);
              PositionalAmbientSoundLoop.field_g[105] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "tinyrocks3", DequeWidgetContainer.field_C, false);
              break;
            }
            PositionalAmbientSoundLoop.field_g[var2_int] = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("", "extra_scenery_" + var2_int, DequeWidgetContainer.field_C, false);
            var2_int++;
          } while (var3 == 0);
          var2_int = 0;
          while (var2_int < 106) {
            ContactListEntry.field_Kb[var2_int] = PendingIntegerRecordUpdate.copySpriteMirroredHorizontally(PositionalAmbientSoundLoop.field_g[var2_int], (byte) -74);
            var2_int++;
            if (var3 != 0) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "HostileSpawn.NA(" + param0 + ')');
        }
    }

    static {
        int var0 = 0;
        int var1;
        field_K = new int[]{24, 5};
        field_F = false;
        field_E = new int[255];
        for (var0 = 0; 255 > var0; var0++) {
          var1 = (var0 - 128) * 3;
          if (var1 > 255) {
            var1 = 255;
          }
          if (var1 < 0) {
            var1 = 0;
          }
          field_E[var0] = 65792 * var0 + var1;
        }
    }
}
