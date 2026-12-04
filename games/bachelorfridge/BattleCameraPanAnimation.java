/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class BattleCameraPanAnimation extends AnimationNode {
    private BattleScreen field_m;
    private int field_k;
    private int field_o;
    static String field_s;
    private int field_q;
    private int field_p;
    static String[] field_l;
    private int field_r;
    private CubicBezierCurve field_t;
    private int field_n;
    private int field_j;

    public static void releaseStatics(byte param0) {
        field_s = null;
        field_l = null;
        if (param0 < 60) {
          field_s = (String) null;
        }
    }

    final static void clearChatHistory(int param0) {
        int var1_int = 0;
        int var2 = BachelorFridge.field_y;
        try {
          for (var1_int = 0; var1_int < CreatureArtworkAndCatalogState.field_n; var1_int++) {
            LobbyChatHistoryState.field_k[var1_int] = null;
          }
          if (param0 != 13042) {
            ResourceArchive var3 = (ResourceArchive) null;
            BattleCameraPanAnimation.loadCreaturePartAndUiSprites((ResourceArchive) null, false);
          }
          CreatureArtworkAndCatalogState.field_n = 0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fu.B(" + param0 + ')');
        }
    }

    private final void checkCameraPanCompletionGuard(byte param0) {
        if (param0 != -77) {
          BattleCameraPanAnimation.clearChatHistory(83);
        }
    }

    final boolean isFinished(byte param0) {
        CurvePoint var2 = this.field_t.sampleCurvePoint((double)this.field_o / 25.0, 82);
        int var4 = 75 / ((71 - param0) / 47);
        int var3 = var2.field_c;
        int var5 = var2.field_a;
        this.field_m.field_s.setBoardOrigin(var3, var5, true, (byte) -71);
        int fieldTemp$0 = this.field_o + 1;
        this.field_o = this.field_o + 1;
        if (25.0 < (double)fieldTemp$0) {
          this.checkCameraPanCompletionGuard((byte) -77);
          return true;
        }
        return false;
    }

    final static void loadCreaturePartAndUiSprites(ResourceArchive param0, boolean param1) {
        Sprite[] dupTemp$0 = null;
        Sprite[] dupTemp$1 = null;
        Sprite[] dupTemp$2 = null;
        Sprite[] dupTemp$3 = null;
        Sprite[] dupTemp$4 = null;
        Sprite[] dupTemp$5 = null;
        Sprite[] dupTemp$6 = null;
        Sprite[] dupTemp$7 = null;
        Sprite[] dupTemp$8 = null;
        Sprite[] dupTemp$9 = null;
        Sprite[] dupTemp$10 = null;
        Sprite[] dupTemp$11 = null;
        Sprite[] dupTemp$12 = null;
        Sprite[] dupTemp$13 = null;
        Sprite[] var6 = null;
        int var3 = 0;
        Sprite var4 = null;
        int var5 = BachelorFridge.field_y;
        try {
          CreatureArtworkAndCatalogState.field_l = new Sprite[14][50];
          TransformedCreatureSpriteBank.field_k = new Sprite[14][50];
          dupTemp$0 = FridgeCreature.loadCreaturePartSprites(param0, 4, "left_eye");
          WeightedObjectCache.field_f = dupTemp$0;
          CreatureArtworkAndCatalogState.field_l[1] = dupTemp$0;
          TransformedCreatureSpriteBank.field_k[1] = SocketArchiveNetworkClient.buildHalfSizeEffectFrames(WeightedObjectCache.field_f, false);
          dupTemp$1 = FridgeCreature.loadCreaturePartSprites(param0, 4, "hat");
          EdgeCreatureDefeatChange.field_m = dupTemp$1;
          CreatureArtworkAndCatalogState.field_l[0] = dupTemp$1;
          TeleportSpecial.padAndOutlineSpriteFrames(0, CreatureArtworkAndCatalogState.field_l[0]);
          TransformedCreatureSpriteBank.field_k[0] = SocketArchiveNetworkClient.buildHalfSizeEffectFrames(EdgeCreatureDefeatChange.field_m, false);
          dupTemp$2 = FridgeCreature.loadCreaturePartSprites(param0, 4, "right_eye");
          BattleVictoryWarningAndAssets.field_d = dupTemp$2;
          CreatureArtworkAndCatalogState.field_l[2] = dupTemp$2;
          TransformedCreatureSpriteBank.field_k[2] = SocketArchiveNetworkClient.buildHalfSizeEffectFrames(BattleVictoryWarningAndAssets.field_d, false);
          dupTemp$3 = FridgeCreature.loadCreaturePartSprites(param0, 4, "head");
          DualLinkNode.field_k = dupTemp$3;
          CreatureArtworkAndCatalogState.field_l[8] = dupTemp$3;
          TransformedCreatureSpriteBank.field_k[8] = SocketArchiveNetworkClient.buildHalfSizeEffectFrames(DualLinkNode.field_k, param1);
          dupTemp$4 = FridgeCreature.loadCreaturePartSprites(param0, 4, "mouth");
          CranberryAnimation.field_v = dupTemp$4;
          CreatureArtworkAndCatalogState.field_l[3] = dupTemp$4;
          TransformedCreatureSpriteBank.field_k[3] = SocketArchiveNetworkClient.buildHalfSizeEffectFrames(CranberryAnimation.field_v, param1);
          dupTemp$5 = FridgeCreature.loadCreaturePartSprites(param0, 4, "left_hand");
          MembershipBenefitsCaptionState.field_d = dupTemp$5;
          CreatureArtworkAndCatalogState.field_l[5] = dupTemp$5;
          TeleportSpecial.padAndOutlineSpriteFrames(0, CreatureArtworkAndCatalogState.field_l[5]);
          TransformedCreatureSpriteBank.field_k[5] = SocketArchiveNetworkClient.buildHalfSizeEffectFrames(MembershipBenefitsCaptionState.field_d, false);
          dupTemp$6 = FridgeCreature.loadCreaturePartSprites(param0, 4, "torso");
          BoardChange.field_f = dupTemp$6;
          CreatureArtworkAndCatalogState.field_l[9] = dupTemp$6;
          TransformedCreatureSpriteBank.field_k[9] = SocketArchiveNetworkClient.buildHalfSizeEffectFrames(BoardChange.field_f, param1);
          dupTemp$7 = FridgeCreature.loadCreaturePartSprites(param0, 4, "right_hand");
          ValidationStatusWidget.field_P = dupTemp$7;
          CreatureArtworkAndCatalogState.field_l[4] = dupTemp$7;
          TeleportSpecial.padAndOutlineSpriteFrames(0, CreatureArtworkAndCatalogState.field_l[4]);
          TransformedCreatureSpriteBank.field_k[4] = SocketArchiveNetworkClient.buildHalfSizeEffectFrames(ValidationStatusWidget.field_P, false);
          dupTemp$8 = FridgeCreature.loadCreaturePartSprites(param0, 4, "left_foot");
          MembershipAccentColorState.field_m = dupTemp$8;
          CreatureArtworkAndCatalogState.field_l[7] = dupTemp$8;
          TeleportSpecial.padAndOutlineSpriteFrames(0, CreatureArtworkAndCatalogState.field_l[7]);
          TransformedCreatureSpriteBank.field_k[7] = SocketArchiveNetworkClient.buildHalfSizeEffectFrames(MembershipAccentColorState.field_m, param1);
          dupTemp$9 = FridgeCreature.loadCreaturePartSprites(param0, 4, "body");
          RatedGameAndSuddenDeathLabels.field_c = dupTemp$9;
          CreatureArtworkAndCatalogState.field_l[10] = dupTemp$9;
          TransformedCreatureSpriteBank.field_k[10] = SocketArchiveNetworkClient.buildHalfSizeEffectFrames(RatedGameAndSuddenDeathLabels.field_c, false);
          dupTemp$10 = FridgeCreature.loadCreaturePartSprites(param0, 4, "right_foot");
          LobbyListAndActionState.field_h = dupTemp$10;
          CreatureArtworkAndCatalogState.field_l[6] = dupTemp$10;
          TeleportSpecial.padAndOutlineSpriteFrames(0, CreatureArtworkAndCatalogState.field_l[6]);
          TransformedCreatureSpriteBank.field_k[6] = SocketArchiveNetworkClient.buildHalfSizeEffectFrames(LobbyListAndActionState.field_h, param1);
          dupTemp$11 = FoodDefinitionTableState.buildFoodIconPaletteVariant(8, (byte) -74);
          RisingStatusIconEffect.field_g = dupTemp$11;
          CreatureArtworkAndCatalogState.field_l[11] = dupTemp$11;
          TransformedCreatureSpriteBank.field_k[11] = SocketArchiveNetworkClient.buildHalfSizeEffectFrames(RisingStatusIconEffect.field_g, false);
          dupTemp$12 = FoodDefinitionTableState.buildFoodIconPaletteVariant(9, (byte) -74);
          SauceOfFlameAnimation.field_w = dupTemp$12;
          CreatureArtworkAndCatalogState.field_l[12] = dupTemp$12;
          TransformedCreatureSpriteBank.field_k[12] = SocketArchiveNetworkClient.buildHalfSizeEffectFrames(SauceOfFlameAnimation.field_w, false);
          dupTemp$13 = FoodDefinitionTableState.buildFoodIconPaletteVariant(10, (byte) -74);
          ShapeRasterizerOperator.field_o = dupTemp$13;
          CreatureArtworkAndCatalogState.field_l[13] = dupTemp$13;
          TransformedCreatureSpriteBank.field_k[13] = SocketArchiveNetworkClient.buildHalfSizeEffectFrames(ShapeRasterizerOperator.field_o, false);
          ClamsAnimation.field_y = BagpipeSpecial.loadFirstIndexedSpriteByName(param0, -1, "basic", "uparrow");
          DefaultWidgetRenderer.field_b = ClamsAnimation.field_y.copy();
          DefaultWidgetRenderer.field_b.flipVertically();
          ColorGradientOperator.field_l = BagpipeSpecial.loadFirstIndexedSpriteByName(param0, -1, "basic", "scrollarrow_hover");
          TileFlameAndSharedArtwork.field_a = ColorGradientOperator.field_l.copy();
          TileFlameAndSharedArtwork.field_a.flipVertically();
          RemoveDefeatedCreatureEffect.field_m = FullHealEvent.loadFirstColorSpriteByName("stain", param0, "basic", (byte) -64);
          MonochromeRowCache.field_h = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param0, -8845, "basic", "stains");
          TextLayout.field_c = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param0, -8845, "basic", "cursors");
          var6 = TextLayout.field_c;
          Sprite[] var2 = var6;
          for (var3 = 0; var6.length > var3; var3++) {
            var4 = var6[var3];
            GasCloudEvent.trimTransparentSpriteBorders((byte) -62, var4);
          }
          StartupUiAndReportTextState.field_c = BagpipeSpecial.loadFirstIndexedSpriteByName(param0, -1, "basic", "rank_star");
          ByteStorage.field_e = FullHealEvent.loadFirstColorSpriteByName("generic_slime_bg", param0, "basic", (byte) -26);
          NoEffectSpecialEvent.field_r = FullHealEvent.loadFirstColorSpriteByName("small_bg", param0, "basic", (byte) 70);
          FoodShopPanel.field_g = FullHealEvent.loadFirstColorSpriteByName("lrg_button", param0, "basic", (byte) 126);
          BattleScreen.field_F = FullHealEvent.loadFirstColorSpriteByName("med_button", param0, "basic", (byte) -68);
          EventAnimation.field_r = FullHealEvent.loadFirstColorSpriteByName("small_button", param0, "basic", (byte) -17);
          StripedProgressWidget.field_A = MidiNote.loadNineSliceSpritesByName("frame_tape", param0, "basic", 7);
          VoronoiNoiseOperator.field_r = FullHealEvent.loadFirstColorSpriteByName("mag", param0, "basic", (byte) 62);
          BagAndTileDropSprites.field_a = FullHealEvent.loadFirstColorSpriteByName("bag", param0, "basic", (byte) -105);
          CreatureStatusVisual.field_g = FullHealEvent.loadFirstColorSpriteByName("bag_full", param0, "basic", (byte) 106);
          FoodCategoryAndSoundBarAssets.field_c = BoardMessagePanel.loadFirstRgbSpriteByName("basic", param0, 94, "sound_bar_empty");
          BacteriumLandingAnimation.field_j = BoardMessagePanel.loadFirstRgbSpriteByName("basic", param0, -42, "sound_bar_full");
          ClientCanvasLayoutState.field_c = FullHealEvent.loadFirstColorSpriteByName("sound_button", param0, "basic", (byte) 123);
          HslAdjustOperator.field_q = FullHealEvent.loadFirstColorSpriteByName("options_slime_a", param0, "basic", (byte) 57);
          ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param0, -8845, "basic", "frank");
          OrbitingCreatureHighlight.field_j = FullHealEvent.loadFirstColorSpriteByName("tutorial_arrow_black", param0, "basic", (byte) -96);
          WaveformOperator.field_p = FullHealEvent.loadFirstColorSpriteByName("tutorial_arrow_green", param0, "basic", (byte) 59);
          CloseButtonSpriteState.field_m = BoardMessagePanel.loadFirstRgbSpriteByName("basic", param0, -80, "close_cross");
          FlyCaptureFollowupAnimation.field_f = BoardMessagePanel.loadFirstRgbSpriteByName("basic", param0, 109, "instructions_back_tile");
          BasicMoveDefinition.initializeAudioProviderBank(0, param0);
          param0 = null;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fu.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    BattleCameraPanAnimation(BattleScreen param0, int param1, int param2, int param3, int param4) {
        int var6_int = 0;
        CurvePoint var7 = null;
        CurvePoint var8 = null;
        CurvePoint var9 = null;
        CurvePoint var10 = null;
        try {
          this.field_r = param3;
          this.field_j = param4;
          this.field_p = param1;
          this.field_m = param0;
          this.field_k = param2;
          this.field_q = -this.field_k + this.field_j;
          this.field_n = -this.field_p + this.field_r;
          var6_int = DiveBomberAnimation.nextIntBelowBound(2, this.field_m.field_h.field_w, -2147483648) == 1 ? -1 : 1;
          var7 = new CurvePoint(this.field_p, this.field_k);
          var8 = new CurvePoint(this.field_r, this.field_j);
          var9 = new CurvePoint((int)((double)this.field_p + (double)var6_int * ((double)this.field_q * 0.2)), (int)((double)this.field_k - 0.2 * (double)this.field_n * (double)var6_int));
          var10 = new CurvePoint((int)((double)var6_int * (0.2 * (double)this.field_q) + (double)this.field_r), (int)(-(0.2 * (double)this.field_n * (double)var6_int) + (double)this.field_j));
          this.field_t = new CubicBezierCurve(var7, var9, var10, var8, 0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fu.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    static {
        field_s = "Elapsed time";
        field_l = new String[]{"Move Phase", "Action Phase"};
    }
}
