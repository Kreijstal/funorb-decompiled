/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ArchiveLoadStep {
    String field_f;
    String field_g;
    int field_m;
    static int[] field_n;
    static boolean field_k;
    static RgbSprite field_j;
    static Random field_i;
    ResourceArchive field_q;
    String field_h;
    static String field_b;
    static RgbSprite[] field_d;
    static RgbSprite field_s;
    static int field_p;
    static RgbSprite field_o;
    static DungeonWidget field_l;
    static RgbSprite field_e;
    static int field_c;
    static ArchiveSourceManager field_r;
    static String field_a;
    static ResourceArchive field_t;

    public static void clearStaticReferences(byte param0) {
        field_o = null;
        field_b = null;
        field_s = null;
        field_n = null;
        field_i = null;
        field_e = null;
        field_r = null;
        field_a = null;
        field_t = null;
        field_j = null;
        if (param0 >= -127) {
          field_a = (String) null;
        }
        field_d = null;
        field_l = null;
    }

    final static void loadMainMenuGraphicsAndFonts(byte param0) {
        RgbSprite var19 = null;
        RgbSprite var2 = null;
        RgbSprite var3 = null;
        RgbSprite var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7_int = 0;
        RgbSprite var7 = null;
        int var8_int = 0;
        RgbSprite var8 = null;
        int var9_int = 0;
        RgbSprite var9 = null;
        RgbSprite var10 = null;
        int var11_int = 0;
        RgbSprite[] var11 = null;
        RgbSprite[] var20 = null;
        RgbSprite var14_ref_cn = null;
        RgbSprite var21 = null;
        RgbSprite var15_ref_cn = null;
        byte[] var14_ref_byte__ = null;
        int var16 = 0;
        int var17 = 0;
        int incrementValue$0 = 0;
        int[] var13 = null;
        RgbSprite discarded$1 = null;
        int var1_int = 0;
        int var10_int = 0;
        int var13_int = 0;
        RgbSprite var22 = null;
        int var15 = 0;
        int var14 = 0;
        int var18 = DungeonAssault.field_K;
        RgbSprite var22Lifetime1;
        RgbSprite var22Lifetime2;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var1_intLifetime1;
        int var1_intLifetime2;
        int var10_intLifetime1;
        int var13_intLifetime1;
        int var13_intLifetime2;
        int var13_intLifetime3;
        int var15Lifetime1;
        int var14Lifetime1;
        int var14Lifetime2;
        int var14Lifetime3;
        try {
          MusicPatch.field_l = StartupRenderingSupport.loadAlphaMaskFontByName(DungeonWidgetContainer.field_A, 200, "smallfont", "", RaiderSelectionWidget.field_Z);
          DungeonOverviewScreen.field_v = StartupRenderingSupport.loadAlphaMaskFontByName(DungeonWidgetContainer.field_A, 200, "roman12bold", "", RaiderSelectionWidget.field_Z);
          LogoMeshDecoder.field_c = HostedAppletResources.loadArchiveImageAsRgbSprite("", SpriteDecodeBufferCleanup.field_a, "main_center", (byte) 71);
          ClientSceneResources.field_d = new RgbSprite[3];
          IterableNodeHashTable.field_f = new RgbSprite[3];
          for (var1_int = 0; var1_int < 3; var1_int++) {
            ClientSceneResources.field_d[var1_int] = HostedAppletResources.loadArchiveImageAsRgbSprite("", SpriteDecodeBufferCleanup.field_a, "main_left_0" + (var1_int + 1), (byte) 71);
          }
          for (var1_intLifetime1 = 0; var1_intLifetime1 < 3; var1_intLifetime1++) {
            IterableNodeHashTable.field_f[var1_intLifetime1] = HostedAppletResources.loadArchiveImageAsRgbSprite("", SpriteDecodeBufferCleanup.field_a, "main_right_0" + (var1_intLifetime1 + 1), (byte) 71);
          }
          ArchiveIndex.field_p = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "menu_block");
          MusicPatchEnvelope.field_j = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "menu_button");
          DungeonTutorialPages.field_f = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "menu_moss_top_left");
          PlainTextTooltip.field_j = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "menu_moss_top_right");
          CipherPacketBuffer.field_w = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "menu_moss_1");
          MenuTextAndBackdropSupport.field_a = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "menu_moss_2");
          InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "menu_moss_bottom");
          MenuFrameState.field_a = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "menu_chain_frame");
          SaveChangesDialog.field_x = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "menu_chain_ext");
          SaveChangesDialog.field_n = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "menu_chain_line");
          ContentTransitionDialog.field_Ab = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "menu_chain");
          AccountNameAvailabilityValidator.field_m = ByteArrayPoolSupport.loadOpaqueSpriteFramesByName(RaiderSelectionWidget.field_Z, "", "cursor", -49);
          FixedPointCosineLookup.field_c = new RgbSprite[AccountNameAvailabilityValidator.field_m.length];
          for (var1_intLifetime2 = 0; AccountNameAvailabilityValidator.field_m.length > var1_intLifetime2; var1_intLifetime2++) {
            FixedPointCosineLookup.field_c[var1_intLifetime2] = CheckboxWidget.createColoredSpriteOutline(8, AccountNameAvailabilityValidator.field_m[var1_intLifetime2], 16711680, (byte) 124);
          }
          GlowingOrbAnimation.field_d = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "smoke");
          SocialContactNode.field_Kb = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "scrollbar_top");
          IntroSequenceScreen.field_y = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "scrollbar_bottom");
          TriangleMesh.field_q = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "scrollbar_slider");
          ValidationStatusWidget.field_W = SocialContactNode.field_Kb.copy();
          ValidationStatusWidget.field_W.rotateCounterclockwise();
          Bzip2State.field_x = IntroSequenceScreen.field_y.copy();
          Bzip2State.field_x.rotateCounterclockwise();
          RotatedInterfaceArtwork.field_a = TriangleMesh.field_q.copy();
          RotatedInterfaceArtwork.field_a.rotateCounterclockwise();
          AchievementIconEntry.field_q = HorizontalScrollbar.createSpriteOutlineMask((byte) -112, 4, SocialContactNode.field_Kb);
          TextTooltip.field_f = HorizontalScrollbar.createSpriteOutlineMask((byte) -112, 4, IntroSequenceScreen.field_y);
          ModalDialogHost.field_G = HorizontalScrollbar.createSpriteOutlineMask((byte) -112, 4, TriangleMesh.field_q);
          field_o = HorizontalScrollbar.createSpriteOutlineMask((byte) -112, 4, ValidationStatusWidget.field_W);
          DungeonRaidScreen.field_S = HorizontalScrollbar.createSpriteOutlineMask((byte) -112, 4, Bzip2State.field_x);
          LinearSliderRenderer.field_m = HorizontalScrollbar.createSpriteOutlineMask((byte) -112, 4, RotatedInterfaceArtwork.field_a);
          var19 = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "cracked_bar");
          var2 = var19.copy();
          var2.rotateClockwise();
          var3 = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "cracked_bar_endcap");
          var4 = var3.copy();
          var4.rotateClockwise();
          QuickChatParameterType.field_e = NormalMappedSprite.loadNormalMappedSprite(RaiderSelectionWidget.field_Z, "", "interface_crescent");
          ReflectionCheckRequest.field_m = NormalMappedSprite.loadNormalMappedSprite(RaiderSelectionWidget.field_Z, "", "interface_dragon");
          WidgetStyle.field_b = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "interface_lattice");
          ClientSocialListSupport.field_i = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "button_152");
          InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "button_252");
          DungeonRoomDefinitions.field_g = ByteArrayPoolSupport.loadOpaqueSpriteFramesByName(RaiderSelectionWidget.field_Z, "", "strategy_buttons", -98);
          NormalMappedRenderTargetStack.saveRenderTarget();
          var5 = var19.field_y;
          var6 = var19.field_v;
          for (var7_int = 0; var5 * var6 > var7_int; var7_int++) {
            var19.field_B[var7_int] = ClientSoundAndTextSupport.bitwiseOr(var19.field_B[var7_int], -2147483648);
          }
          var7 = new RgbSprite(var5, var6);
          var7.bindAsRenderTarget();
          SoftwareRasterizer.fillRectangle(0, 0, var5, 2, 16416);
          SoftwareRasterizer.fillRectangle(0, 2, var5, var6 - 4, 96);
          SoftwareRasterizer.fillRectangle(0, var6 - 2, var5, 2, 49184);
          PcmOutputWorker.field_e = new NormalMappedSprite(var19, var7);
          var5Lifetime1 = var2.field_y;
          var6Lifetime1 = var2.field_v;
          for (var8_int = 0; var8_int < var5Lifetime1 * var6Lifetime1; var8_int++) {
            var2.field_B[var8_int] = ClientSoundAndTextSupport.bitwiseOr(var2.field_B[var8_int], -2147483648);
          }
          var8 = new RgbSprite(var5Lifetime1, var6Lifetime1);
          var8.bindAsRenderTarget();
          SoftwareRasterizer.fillRectangle(0, 0, 2, var6Lifetime1, 4194336);
          SoftwareRasterizer.fillRectangle(2, 0, var5Lifetime1 - 4, var6Lifetime1, 96);
          SoftwareRasterizer.fillRectangle(-2 + var5Lifetime1, 0, 2, var6Lifetime1, 12582944);
          MatchingFieldValidator.field_o = new NormalMappedSprite(var2, var8);
          var6Lifetime2 = var3.field_v;
          var5Lifetime2 = var3.field_y;
          for (var9_int = 0; var6Lifetime2 * var5Lifetime2 > var9_int; var9_int++) {
            var3.field_B[var9_int] = ClientSoundAndTextSupport.bitwiseOr(var3.field_B[var9_int], -2147483648);
          }
          var9 = new RgbSprite(var5Lifetime2, var6Lifetime2);
          var9.bindAsRenderTarget();
          SoftwareRasterizer.fillRectangle(0, 0, var5Lifetime2, 2, 16416);
          SoftwareRasterizer.fillRectangle(0, 2, var5Lifetime2, -4 + var6Lifetime2, 96);
          SoftwareRasterizer.fillRectangle(0, var6Lifetime2 - 2, var5Lifetime2, 2, 49184);
          for (var10_int = 0; var10_int < var5Lifetime2 * var6Lifetime2; var10_int++) {
            if (var3.field_B[var10_int] == -2147483648) {
              var3.field_B[var10_int] = 0;
              var9.field_B[var10_int] = 0;
            }
          }
          VolumeAdjustedMusicTrack.field_g = new NormalMappedSprite(var3, var9);
          var6Lifetime3 = var4.field_v;
          var5Lifetime3 = var4.field_y;
          for (var10_intLifetime1 = 0; var10_intLifetime1 < var6Lifetime3 * var5Lifetime3; var10_intLifetime1++) {
            var4.field_B[var10_intLifetime1] = ClientSoundAndTextSupport.bitwiseOr(var4.field_B[var10_intLifetime1], -2147483648);
          }
          var10 = new RgbSprite(var5Lifetime3, var6Lifetime3);
          var10.bindAsRenderTarget();
          SoftwareRasterizer.fillRectangle(0, 0, 2, var6Lifetime3, 4194336);
          SoftwareRasterizer.fillRectangle(2, 0, var5Lifetime3 - 4, var6Lifetime3, 96);
          SoftwareRasterizer.fillRectangle(var5Lifetime3 - 2, 0, 2, var6Lifetime3, 12582944);
          for (var11_int = 0; var11_int < var6Lifetime3 * var5Lifetime3; var11_int++) {
            if (-2147483648 == var4.field_B[var11_int]) {
              var4.field_B[var11_int] = 0;
              var10.field_B[var11_int] = 0;
            }
          }
          DungeonRoomType.field_w = new NormalMappedSprite(var4, var10);
          PacketBuffer.field_j = ArchiveProvider.loadIndexedSpriteFramesByName(15322, "achievements_large", "", RaiderSelectionWidget.field_Z);
          IntrusiveDeque.padSpriteToFourPixelAlignment(97, DungeonBuilderInterfaceSupport.field_a);
          IntrusiveDeque.padSpriteToFourPixelAlignment(98, PlayerDungeonProfile.field_o);
          SoundEffect.field_f = new RgbSprite(32, 32);
          SoundEffect.field_f.bindAsRenderTarget();
          PlayerDungeonProfile.field_o.drawDownscaledAreaAveraged(0, 0, 32, 32);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          PlayerDungeonProfile.field_o = null;
          ChatMessageBuffer.field_d = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "base");
          var11 = ByteArrayPoolSupport.loadOpaqueSpriteFramesByName(RaiderSelectionWidget.field_Z, "", "room_icons", -66);
          HuffmanDecoder.field_b = ByteArrayPoolSupport.loadOpaqueSpriteFramesByName(RaiderSelectionWidget.field_Z, "", "room_icons_2d", -105);
          field_d = ByteArrayPoolSupport.loadOpaqueSpriteFramesByName(RaiderSelectionWidget.field_Z, "", "wall_icons_2d", -84);
          AccountNameResponses.field_d = ByteArrayPoolSupport.loadOpaqueSpriteFramesByName(RaiderSelectionWidget.field_Z, "", "walls", -127);
          TextFieldRenderer.field_w = ByteArrayPoolSupport.loadOpaqueSpriteFramesByName(RaiderSelectionWidget.field_Z, "", "room_floors", -78);
          var20 = TextFieldRenderer.field_w;
          for (var13_int = 0; var13_int < var20.length; var13_int++) {
            var14_ref_cn = var20[var13_int];
            var22 = var14_ref_cn;
            var22Lifetime2 = var14_ref_cn;
            var14_ref_cn.field_A = 18;
          }
          SavedRasterState.field_r = ArchiveLoadQueue.projectIsometricSpriteFrames(var11, 0);
          var21 = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "room_monster");
          for (var13_intLifetime1 = 0; var13_intLifetime1 < 38; var13_intLifetime1++) {
            if (null != DungeonRoomDefinitions.field_i[var13_intLifetime1] &&
              DungeonRoomDefinitions.field_i[var13_intLifetime1].field_g == 2) {
              SavedRasterState.field_r[var13_intLifetime1] = var21;
            }
          }
          SavedRasterState.field_r[0] = TextFieldRenderer.field_w[0];
          SavedRasterState.field_r[2] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "room_gold");
          SavedRasterState.field_r[4] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "room_pit");
          SavedRasterState.field_r[5] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "room_snakes");
          SavedRasterState.field_r[6] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "room_nails");
          SavedRasterState.field_r[7] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "room_hiddenpit");
          SavedRasterState.field_r[8] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "room_teleport");
          SavedRasterState.field_r[9] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "room_hiddennails");
          SavedRasterState.field_r[10] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "room_pit");
          SavedRasterState.field_r[11] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "room_crusher");
          SavedRasterState.field_r[12] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "room_crossbow");
          SavedRasterState.field_r[14] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "room_gas");
          SavedRasterState.field_r[36] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "room_hallofglass");
          DungeonFrameDrawing.field_c = ByteArrayPoolSupport.loadOpaqueSpriteFramesByName(RaiderSelectionWidget.field_Z, "", "torches", -86);
          AccountRegistrationPanel.extractRoomSpriteAnchorMarkers(112);
          DungeonMaskArtwork.field_b = ByteArrayPoolSupport.loadOpaqueSpriteFramesByName(RaiderSelectionWidget.field_Z, "", "doormasks", -49);
          NormalMappedRenderTargetStack.saveRenderTarget();
          DisplayNameValidationSupport.field_b = new NormalMappedSprite[6];
          for (var13_intLifetime2 = 0; var13_intLifetime2 < 6; var13_intLifetime2++) {
            var22Lifetime1 = AccountNameResponses.field_d[var13_intLifetime2];
            for (var15 = 0; var22Lifetime1.field_B.length > var15; var15++) {
              if (var22Lifetime1.field_B[var15] != 0) {
                var22Lifetime1.field_B[var15] = ClientSoundAndTextSupport.bitwiseOr(var22Lifetime1.field_B[var15], -2147483648);
              }
            }
            var15_ref_cn = new RgbSprite(var22Lifetime1.field_y, var22Lifetime1.field_v);
            var15_ref_cn.bindAsRenderTarget();
            var22Lifetime1.drawSilhouette(0, 0, (1 & var13_intLifetime2) == 0 ? 3199008 : 13684768);
            DisplayNameValidationSupport.field_b[var13_intLifetime2] = new NormalMappedSprite(var22Lifetime1, var15_ref_cn);
          }
          NormalMappedRenderTargetStack.restoreRenderTarget();
          DecodedSpriteMetrics.field_c = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_baeserker");
          if (param0 > -21) {
            ArchiveLoadStep.createSolidSquareSprite(false, -71, -26);
          }
          DungeonBuilderInterfaceSupport.field_f = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_banshee");
          EmailFormatValidator.field_m = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_bat");
          GuestPlayConfirmationForm.field_R = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_beastman");
          DungeonPreviewSelection.field_d = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_blackknight");
          InteractiveWidget.field_G = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_blade_construct");
          DualLinkNode.field_q = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_darkelf");
          PlayerDungeonProfile.field_v = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_demon");
          MainMenuTitleArtwork.field_b = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_dryhad");
          DropTargetWidgetContainer.field_F = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_dwarf");
          ButtonGroupLink.field_i = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_enchantress");
          LoginCredentials.field_h = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_goblin_cleaver");
          ValidationStatusWidget.field_I = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_goblin_club");
          ArchiveChecksumSupport.field_c = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_goblin_scout");
          ViewportSizingController.field_h = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_hellbeast");
          ScaledAnimationFrameCache.field_j = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_imp");
          DecodedSpritePixelBuffers.field_j = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_merc");
          HighscoreSubmission.field_o = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_minotaur");
          RaidPresentationResources.field_Ib = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_necromancer");
          LogoMeshDecoder.field_e = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_northman");
          ConnectionStage.field_e = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_ogre");
          ImageProducerRasterBuffer.field_k = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_ork_blademaster");
          IsometricDungeonViewport.field_o = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_ork_mace");
          DungeonTutorialPages.field_d = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_ork_shaman");
          SoundEffectVolumeSettings.field_c = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_pitdemon");
          AchievementTitleArtwork.field_b = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_priest");
          UiWidget.field_z = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_rat");
          DequeWidgetContainer.field_H = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_rotworm");
          GameSocketState.field_a = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_saurus_imp");
          RaidPartySelectionState.field_d = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_saurus_spawn");
          SkinnedButtonRenderer.field_A = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_saurus_warrior");
          CheckboxRenderer.field_b = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_skeleton");
          OverlayActionState.field_b = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_snake");
          DefaultTextWidgetRenderer.field_o = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_spectre");
          IconLabelTooltip.field_f = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_spider");
          DungeonAssault.field_I = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_spy");
          DebouncedFieldValidator.field_c = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_thief");
          GameSocketState.field_d = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_troglodyte");
          DungeonImageButton.field_A = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_troll");
          RaiderDefinition.field_E = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_vampire");
          NetworkGameClient.field_D = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_witch");
          DualLinkDeque.field_b = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "pieces", 11091, "piece_zealot");
          DungeonImageButton.field_E = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "stat_attack");
          DungeonConstructionBudget.field_b = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "stat_defence");
          ProxyAuthenticationRequiredException.field_d = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "stat_dodge");
          DungeonConfirmationDialog.field_o = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "stat_sneak");
          DualLinkHashTable.field_c = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "stat_snare");
          DungeonAssetInitialization.field_f = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "stat_detect");
          BoundedRandomSupport.field_c = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "stat_renown");
          QueuedBinaryServiceSubmission.field_i = ByteArrayPoolSupport.loadOpaqueSpriteFramesByName(RaiderSelectionWidget.field_Z, "", "modifier_icons", -80);
          InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "dead_icon");
          DungeonWidget.field_k = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "youarehere");
          AchievementScreenEffects.field_d = ByteArrayPoolSupport.loadOpaqueSpriteFramesByName(RaiderSelectionWidget.field_Z, "", "spy_icon", -70);
          GlowingOrbAnimation.field_e = ByteArrayPoolSupport.loadOpaqueSpriteFramesByName(RaiderSelectionWidget.field_Z, "", "sac_icon", -44);
          AccountNameAvailabilityValidator.field_r = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "revive_icon");
          RaiderSelectionWidget.field_T = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "menu_locked");
          OverlayActionState.field_e = AppletSessionContext.loadFirstIndexedSpriteByName((byte) -103, RaiderSelectionWidget.field_Z, "", "ingot");
          DualLinkHashTable.field_a = OverlayActionState.field_e.copyFlippedHorizontal();
          WidgetTransitionPhase.field_f = OverlayActionState.field_e.copy();
          for (var13_intLifetime3 = 0; var13_intLifetime3 < 2; var13_intLifetime3++) {
            if ((1 & WidgetTransitionPhase.field_f.field_g) != 0) {
              WidgetTransitionPhase.field_f.field_g = WidgetTransitionPhase.field_f.field_g + 1;
            }
            if ((WidgetTransitionPhase.field_f.field_d & 1) != 0) {
              WidgetTransitionPhase.field_f.field_d = WidgetTransitionPhase.field_f.field_d + 1;
            }
            WidgetTransitionPhase.field_f.field_g = WidgetTransitionPhase.field_f.field_g / 2;
            WidgetTransitionPhase.field_f.field_d = WidgetTransitionPhase.field_f.field_d / 2;
            var14_ref_byte__ = new byte[WidgetTransitionPhase.field_f.field_d * WidgetTransitionPhase.field_f.field_g];
            var15Lifetime1 = 0;
            for (var16 = 0; var16 < WidgetTransitionPhase.field_f.field_e; var16++) {
              for (var17 = 0; WidgetTransitionPhase.field_f.field_h > var17; var17++) {
                incrementValue$0 = var15Lifetime1;
                var15Lifetime1++;
                var14_ref_byte__[(WidgetTransitionPhase.field_f.field_b + var17 >> 1) + (var16 + WidgetTransitionPhase.field_f.field_a >> 1) * WidgetTransitionPhase.field_f.field_d] = WidgetTransitionPhase.field_f.field_j[incrementValue$0];
              }
            }
            WidgetTransitionPhase.field_f.field_j = var14_ref_byte__;
            WidgetTransitionPhase.field_f.field_e = WidgetTransitionPhase.field_f.field_g;
            WidgetTransitionPhase.field_f.field_h = WidgetTransitionPhase.field_f.field_d;
            WidgetTransitionPhase.field_f.field_a = 0;
            WidgetTransitionPhase.field_f.field_b = 0;
          }
          ChatMessage.field_b.setInlineSprites(new IndexedSprite[]{WidgetTransitionPhase.field_f, ModalDialog.createRightArrowCursorSprite(10)}, new int[]{9, 10});
          ScaledAnimationFrameCache.field_i = HighscoreSubmission.createLeftArrowSprite(2);
          PackedBitSet.field_h = ScaledAnimationFrameCache.field_i.copyMirroredHorizontally();
          SecondaryNodeDeque.field_a = DungeonWidget.createDownArrowSprite((byte) 127);
          LogoMeshMaterial.field_g = BoundedRandomAccessFile.createProhibitedActionIcon(true);
          DungeonGridAndButtonResources.field_a = LoginDialogState.createUpArrowSprite(5, 1, 6, 5, 16744448);
          BoundedRandomAccessFile.field_a = DungeonGridAndButtonResources.field_a.copy();
          BoundedRandomAccessFile.field_a.rotateClockwise();
          SavedRasterState.field_v = BoundedRandomAccessFile.field_a.copy();
          SavedRasterState.field_v.rotateClockwise();
          IterableNodeHashTable.field_i = SavedRasterState.field_v.copy();
          IterableNodeHashTable.field_i.rotateClockwise();
          DungeonAssaultScreen.setStatBarIcons(DungeonImageButton.field_E, DungeonConstructionBudget.field_b, ProxyAuthenticationRequiredException.field_d, DungeonConfirmationDialog.field_o, DualLinkHashTable.field_c, DungeonAssetInitialization.field_f);
          DeferredGamePacket.field_n = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "scroll_top");
          TutorialScrollResources.field_c = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "scroll_bottom");
          field_s = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "scroll_tile");
          RaidRankingsQueue.field_l = new RgbSprite[9];
          RaidRankingsQueue.field_l[0] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "scroll_top_left");
          RaidRankingsQueue.field_l[1] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "scroll_top_centre");
          RaidRankingsQueue.field_l[2] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "scroll_top_right");
          RaidRankingsQueue.field_l[3] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "scroll_centre_left");
          RaidRankingsQueue.field_l[4] = new RgbSprite(RaidRankingsQueue.field_l[0].field_y, RaidRankingsQueue.field_l[0].field_v);
          RaidRankingsQueue.field_l[4].bindAsRenderTarget();
          SoftwareRasterizer.fillRectangle(0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_c, 13619075);
          TextTemplateBinding.field_h.setAsRasterTarget(true);
          RaidRankingsQueue.field_l[5] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "scroll_centre_right");
          RaidRankingsQueue.field_l[6] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "scroll_bottom_left");
          RaidRankingsQueue.field_l[7] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "scroll_bottom_centre");
          RaidRankingsQueue.field_l[8] = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "scroll_bottom_right");
          GameAppletShell.field_a = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "", 11091, "small_button");
          DialControlRenderer.field_n = new IndexedParticleEmitter(327680, 1310720, 327680, 327680, 65536, 32768, 49152, 24576, 0, -4096, 100, 50);
          var13 = new int[256];
          for (var14 = 0; var14 < 64; var14++) {
            var13[var14] = 262144 * var14;
          }
          for (var14Lifetime1 = 64; var14Lifetime1 < 192; var14Lifetime1++) {
            var13[var14Lifetime1] = -32768 + 512 * var14Lifetime1 + 16711680;
          }
          for (var14Lifetime2 = 192; var14Lifetime2 < 256; var14Lifetime2++) {
            var13[var14Lifetime2] = 16776960 + (-192 + var14Lifetime2) * 4;
          }
          DialControlRenderer.field_n.field_v.field_i = var13;
          MainMenuTitleArtwork.field_d = new TexturedTitleSprite(IntrusiveNode.field_c, SocketArchiveNetworkClient.field_u, RegistrationAgreementPane.field_M);
          SkinnedButtonRenderer.field_w = new TexturedTitleSprite(IntrusiveNode.field_c, ViewportSizingController.field_q, RegistrationAgreementPane.field_M);
          AchievementTitleArtwork.field_a = new TexturedTitleSprite(IntrusiveNode.field_c, RaidTargetSelectionState.field_c, RegistrationAgreementPane.field_M);
          RaiderRecruitmentScreen.field_x = new TexturedTitleSprite(IntrusiveNode.field_c, AwtRasterBuffer.field_e.toUpperCase(), RegistrationAgreementPane.field_M);
          GlowingOrbAnimation.field_m = new TexturedTitleSprite(IntrusiveNode.field_c, DisplayNameSelectionPanel.field_K, RegistrationAgreementPane.field_M);
          DungeonAssetInitialization.field_e = new TexturedTitleSprite[ButtonGroupLink.field_j.length];
          for (var14Lifetime3 = 0; var14Lifetime3 < ButtonGroupLink.field_j.length; var14Lifetime3++) {
            DungeonAssetInitialization.field_e[var14Lifetime3] = new TexturedTitleSprite(DungeonOverviewScreen.field_v, ButtonGroupLink.field_j[var14Lifetime3], RegistrationAgreementPane.field_M);
          }
          discarded$1 = new RgbSprite(SoftwareRasterizer.field_i, SoftwareRasterizer.field_c);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "bl.D(" + param0 + ')');
        }
    }

    final static void finishLoginProgressDialog(byte param0) {
        int var1;
        int var2;
        var2 = DungeonAssault.field_K;
        LoginIdentifier.field_b = false;
        DecodedSpritePixelBuffers.field_o = null;
        if (param0 != -97) {
          field_p = -78;
        }
        if (!MenuScreen.field_t) {
          var1 = ContentTransitionDialog.field_sb;
          if (0 < var1) {
            if (var1 != 1) {
              DecodedSpritePixelBuffers.field_o = StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(var1)}, AchievementIconEntry.field_j, 30496);
            } else {
              DecodedSpritePixelBuffers.field_o = WidgetTransitionPhase.field_g;
            }
            DecodedSpritePixelBuffers.field_o = QuickChatPhraseDefinition.joinCharSequences(new CharSequence[]{(CharSequence) ((Object) DecodedSpritePixelBuffers.field_o), (CharSequence) ((Object) "<br>"), (CharSequence) ((Object) ArchiveProvider.field_b)}, (byte) 34);
          }
          IntegerListNode.field_n.closeDialog((byte) 79);
          LoginCredentials.showLoginProgressNotice(true);
        } else {
          IntegerListNode.field_n.showConnectionFailure(4210752);
        }
    }

    final static void updateTutorialPanelPositionAndButtons(int param0) {
        int fieldTemp$0 = 0;
        int stackIn_8_0 = 0;
        int stackIn_11_0 = 0;
        int stackIn_16_0 = 0;
        int stackIn_19_0 = 0;
        MultiStateSpriteButton stackIn_22_0 = null;
        boolean stackIn_23_1 = false;
        MultiStateSpriteButton stackIn_25_0 = null;
        boolean stackIn_26_1 = false;
        MultiStateSpriteButton stackIn_28_0 = null;
        boolean stackIn_29_1 = false;
        int var1;
        int var2;
        if (DefaultTextWidgetRenderer.field_s == SecondaryNodeDequeIterator.field_l) {
          SecondaryNodeDequeIterator.field_l = null;
        }
        if (0 <= FindDragonDialog.field_p) {
          fieldTemp$0 = FindDragonDialog.field_p + 1;
          FindDragonDialog.field_p = FindDragonDialog.field_p + 1;
          if (fieldTemp$0 >= 50) {
            DialControlRenderer.field_l = DisplayNameSelectionPanel.field_L;
            FindDragonDialog.field_p = -1;
            HighscoreServiceReplies.field_a = IncomingGamePacketState.field_b;
          }
        }
        ProgressDialog.field_kb = SoundEffectHandle.interpolateTutorialPanelPosition((byte) -127, HighscoreServiceReplies.field_a, IncomingGamePacketState.field_b);
        if (DisplayNameSelectionPanel.field_L == null) {
          stackIn_8_0 = 620;
        } else {
          stackIn_8_0 = DefaultTextWidgetRenderer.field_p - 100;
        }
        ArchiveRequest.field_w = stackIn_8_0;
        if (null != DisplayNameSelectionPanel.field_L) {
          stackIn_11_0 = ScrollableWidgetContainer.field_P - (ProgressDialog.field_kb >> 1);
        } else {
          stackIn_11_0 = 480 - ProgressDialog.field_kb >> 1;
        }
        MenuScreen.field_w = stackIn_11_0;
        if (-1 != FindDragonDialog.field_p) {
          if (DialControlRenderer.field_l == null) {
            stackIn_16_0 = 620;
          } else {
            stackIn_16_0 = -100 + DefaultTextWidgetRenderer.field_p;
          }
          var1 = stackIn_16_0;
          if (DialControlRenderer.field_l != null) {
            stackIn_19_0 = -(ProgressDialog.field_kb >> 1) + ScrollableWidgetContainer.field_P;
          } else {
            stackIn_19_0 = 480 - ProgressDialog.field_kb >> 1;
          }
          var2 = stackIn_19_0;
          ArchiveRequest.field_w = SoundEffectHandle.interpolateTutorialPanelPosition((byte) -127, var1, ArchiveRequest.field_w);
          MenuScreen.field_w = SoundEffectHandle.interpolateTutorialPanelPosition((byte) -128, var2, MenuScreen.field_w);
        }
        CachedArchiveSource.field_A.moveWidgetTo(204 + ArchiveRequest.field_w, MenuScreen.field_w - 28, (byte) 4);
        IntroSlideshow.field_k.moveWidgetTo(ArchiveRequest.field_w - 7, 20 + MenuScreen.field_w + ProgressDialog.field_kb, (byte) 4);
        PacketBuffer.field_n.moveWidgetTo(7 + (ArchiveRequest.field_w + 200), MenuScreen.field_w + (ProgressDialog.field_kb + 22), (byte) 4);
        stackIn_22_0 = CachedArchiveSource.field_A;
        stackIn_23_1 = (null == DisplayNameSelectionPanel.field_L) ? false : true;
        stackIn_22_0.field_w = stackIn_23_1;
        stackIn_25_0 = IntroSlideshow.field_k;
        stackIn_26_1 = (param0 >= RaiderDetailsTooltip.field_d) ? false : true;
        stackIn_25_0.field_w = stackIn_26_1;
        stackIn_28_0 = PacketBuffer.field_n;
        stackIn_29_1 = (RaiderDetailsTooltip.field_d >= CachedResourceArchiveFactory.field_f.length - 1) ? false : true;
        stackIn_28_0.field_w = stackIn_29_1;
    }

    final static void clearDungeonAnimationFrameCaches(byte param0) {
        DungeonRoomType[] stackIn_23_0 = null;
        RuntimeException decompiledCaughtException = null;
        DungeonRoomType[] var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var4 = 0;
        DungeonRoomType[] var5 = null;
        int var6 = 0;
        RaiderDefinition[] var7 = null;
        RaiderDefinition var8 = null;
        DungeonRoomType var9 = null;
        int var2Lifetime1;
        var4 = DungeonAssault.field_K;
        try {
          var7 = RaiderTypeDefinitions.field_b;
          for (var2 = 0; var7.length > var2; var2++) {
            var8 = var7[var2];
            if (var8 != null) {
              if (var8.field_e != null) {
                var8.field_e.clearAnimationFrameCaches((byte) -19);
              }
              if (var8.field_u != null) {
                var8.field_u.clearAnimationFrameCaches((byte) -19);
              }
              if (null != var8.field_t) {
                var8.field_t.clearAnimationFrameCaches((byte) -19);
              }
              if (null != var8.field_v) {
                var8.field_v.clearAnimationFrameCaches((byte) -19);
              }
              if (null != var8.field_l) {
                var8.field_l.clearAnimationFrameCaches((byte) -19);
              }
            }
          }
          var5 = DungeonRoomDefinitions.field_i;
          var1 = var5;
          var6 = 0;
          var2Lifetime1 = var6;
          if (param0 <= 1) {
            return;
          }
          stackIn_23_0 = var1;
          while (stackIn_23_0.length > var6) {
            var9 = var5[var6];
            if (var9 != null) {
              if (var9.field_d != null) {
                var9.field_d.clearAnimationFrameCaches((byte) -19);
              }
              if (var9.field_u != null) {
                var9.field_u.clearAnimationFrameCaches((byte) -19);
              }
              if (var9.field_m != null) {
                var9.field_m.clearAnimationFrameCaches((byte) -19);
              }
            }
            var6++;
            stackIn_23_0 = var5;
          }
          System.gc();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1_ref), "bl.E(" + param0 + ')');
        }
    }

    final static RgbSprite createSolidSquareSprite(boolean param0, int param1, int param2) {
        int var4 = 0;
        int var5 = DungeonAssault.field_K;
        RgbSprite var6 = new RgbSprite(param2, param2);
        RgbSprite var3 = var6;
        for (var4 = 0; var3.field_B.length > var4; var4++) {
          var6.field_B[var4] = param1;
        }
        if (param0) {
          return (RgbSprite) null;
        }
        return var3;
    }

    final static DungeonTileState decodeDungeonRoomState(boolean param0, PacketBuffer param1, boolean param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        DungeonTileState var4 = null;
        PacketBuffer var5 = null;
        DungeonTileState stackIn_5_0 = null;
        PacketBuffer stackIn_5_1 = null;
        boolean stackIn_6_2 = false;
        DungeonTileState stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2) {
            var5 = (PacketBuffer) null;
            ArchiveLoadStep.decodeDungeonRoomState(false, (PacketBuffer) null, true);
          }
          var3_int = param1.readUnsignedByte(true);
          var4 = new DungeonTileState(var3_int);
          var4.field_p = param1.readUnsignedByte(true);
          var4.field_g = param1.readUnsignedByte(true);
          var4.field_r = param1.readUnsignedByte(true);
          var4.field_q = param1.readUnsignedByte(true);
          if (!param0) {
            var4.field_j = param1.readUnsignedByte(true);
            var4.field_l = param1.readUnsignedByte(true);
            stackIn_5_0 = var4;
            stackIn_5_1 = (PacketBuffer) (param1);
            stackIn_6_2 = !(param2);
            stackIn_5_0.field_s = ((PacketBuffer) (Object) stackIn_5_1).readUnsignedByte(stackIn_6_2);
            var4.field_o = param1.readUnsignedByte(true);
          }
          stackIn_8_0 = var4;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("bl.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(')').toString());
        }
    }

    static {
        field_n = new int[]{6, 11, 12, 13, 7};
        field_i = new Random();
        field_b = "<col=FF0000>Free players are limited to a maximum of 5 Orbs of this type.<%0></col>";
        field_c = 0;
        field_a = "Next";
    }
}
