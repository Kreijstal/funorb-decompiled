/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FoodBasketInterface extends LobbySpectateAndArchiveState {
    static UiComponent field_l;

    public static void clearStaticReferences(byte param0) {
        if (param0 != 0) {
          FoodBasketInterface.clearStaticReferences((byte) 46);
          field_l = null;
          return;
        }
        field_l = null;
    }

    final static void initializeFoodBasketInterface(boolean param0, byte param1, int param2) {
        int var4 = BachelorFridge.field_y;
        FoodBasketItemList.field_d = new IntrusiveDeque();
        TimedCreaturePoseAnimation.field_m = FridgeRouteNode.createStyledWidget(8698113, 8698113, 8698113, (byte) -125, TileCaptureFlash.field_g, 8698113, 10724259, 8698113);
        TimedCreaturePoseAnimation.field_m.field_N = 1;
        ScoringTileFlash.field_j = FridgeRouteNode.createStyledWidget(16700762, 16700762, 16700762, (byte) -119, TileCaptureFlash.field_g, 16700762, 16777215, 16700762);
        if (param2 == 0) {
          BacteriumBubbleAnimation.field_p = FridgeRouteNode.createStyledWidget(8698113, 8698113, 8698113, (byte) -119, TileCaptureFlash.field_g, 8698113, 8698113, 8698113);
          BacteriumBubbleAnimation.field_p.field_N = 1;
          BacteriumBubbleAnimation.field_p.field_A = AccountServiceResult.field_b;
          BacteriumBubbleAnimation.field_p.field_eb = AccountServiceResult.field_b;
          BacteriumBubbleAnimation.field_p.field_db = AccountServiceResult.field_b;
          CreaturePartAnimationPose.field_b = FridgeRouteNode.createStyledWidget(16700762, 16700762, 16700762, (byte) -119, TileCaptureFlash.field_g, 16700762, 16700762, 16700762);
          CreaturePartAnimationPose.field_b.field_A = RichTextLayout.field_g;
          CreaturePartAnimationPose.field_b.field_eb = RichTextLayout.field_g;
          if (param1 != 99) {
            return;
          }
          CreaturePartAnimationPose.field_b.field_db = RichTextLayout.field_g;
          CreaturePartAnimationPose.field_b.field_N = 1;
          MenuAndFriendRemovalState.field_e = new AxisScrollbar("scrollbar", BacteriumBubbleAnimation.field_p, new Sprite(8, 8), new Sprite(8, 8), TimedCreaturePoseAnimation.field_m, BacteriumBubbleAnimation.field_p, true);
          FridgeLevelManifest.field_a = new AxisScrollbar("scrollbar", CreaturePartAnimationPose.field_b, new Sprite(8, 8), new Sprite(8, 8), ScoringTileFlash.field_j, CreaturePartAnimationPose.field_b, true);
          FridgeFoodListState.field_b = new UiComponent();
          FoodBasketWidgetState.field_b = new UiComponent();
          TileClipScratch.field_a = param2;
          if (TileClipScratch.field_a == 0) {
            MoveDefinition.buildFridgeFoodList((byte) -34);
          }
          MeshObject.resetPendingFoodItemCounts(-123);
          if (TileClipScratch.field_a == 0) {
            FridgeFoodListState.field_b.setBounds(FridgeCreature.field_q[BananarangAnimation.field_Q].field_d * 100, param1 ^ 31436, 400, 105, 350);
            RasterBuffer.field_d = new TwoAxisScrollPane("foodlist", FridgeFoodListState.field_b, ScoringTileFlash.field_j, MenuAndFriendRemovalState.field_e);
            TileDamageParticleCloud.initializeFridgeCheckoutPanel(false);
            FoodListSelectionState.initializeFridgeFoodList(114);
            FoodBasketWidgetState.field_b.setBounds(507, 31407, 170, 442, 161);
            BacteriumHorizontalSlideAnimation.field_q = new TwoAxisScrollPane("basket", FoodBasketWidgetState.field_b, ScoringTileFlash.field_j, FridgeLevelManifest.field_a);
            BacteriumHorizontalSlideAnimation.field_q.layoutTwoAxisScrollPane(0, 161, false, 19, 122, 442, 170);
            return;
          }
          if (TileClipScratch.field_a == 1) {
            FridgeFoodListState.field_b.setBounds(400, 31407, 400, 105, 350);
            RasterBuffer.field_d = new TwoAxisScrollPane("foodlist", FridgeFoodListState.field_b, ScoringTileFlash.field_j, MenuAndFriendRemovalState.field_e);
            TileDamageParticleCloud.initializeFridgeCheckoutPanel(false);
            FoodListSelectionState.initializeFridgeFoodList(114);
            FoodBasketWidgetState.field_b.setBounds(507, 31407, 170, 442, 161);
            BacteriumHorizontalSlideAnimation.field_q = new TwoAxisScrollPane("basket", FoodBasketWidgetState.field_b, ScoringTileFlash.field_j, FridgeLevelManifest.field_a);
            BacteriumHorizontalSlideAnimation.field_q.layoutTwoAxisScrollPane(0, 161, false, 19, 122, 442, 170);
            return;
          }
          RasterBuffer.field_d = new TwoAxisScrollPane("foodlist", FridgeFoodListState.field_b, ScoringTileFlash.field_j, MenuAndFriendRemovalState.field_e);
          TileDamageParticleCloud.initializeFridgeCheckoutPanel(false);
          FoodListSelectionState.initializeFridgeFoodList(114);
          FoodBasketWidgetState.field_b.setBounds(507, 31407, 170, 442, 161);
          BacteriumHorizontalSlideAnimation.field_q = new TwoAxisScrollPane("basket", FoodBasketWidgetState.field_b, ScoringTileFlash.field_j, FridgeLevelManifest.field_a);
          BacteriumHorizontalSlideAnimation.field_q.layoutTwoAxisScrollPane(0, 161, false, 19, 122, 442, 170);
          return;
        }
        if (param2 == 1) {
          BacteriumBubbleAnimation.field_p = FridgeRouteNode.createStyledWidget(13553358, 13558251, 13558251, (byte) -123, TileCaptureFlash.field_g, 216853739, 2302755, 13553358);
          BacteriumBubbleAnimation.field_p.field_N = 1;
          BacteriumBubbleAnimation.field_p.field_A = AccountServiceResult.field_b;
          BacteriumBubbleAnimation.field_p.field_eb = AccountServiceResult.field_b;
          BacteriumBubbleAnimation.field_p.field_db = AccountServiceResult.field_b;
          CreaturePartAnimationPose.field_b = FridgeRouteNode.createStyledWidget(16700762, 16700762, 16700762, (byte) -119, TileCaptureFlash.field_g, 16700762, 16700762, 16700762);
          CreaturePartAnimationPose.field_b.field_A = RichTextLayout.field_g;
          CreaturePartAnimationPose.field_b.field_eb = RichTextLayout.field_g;
          if (param1 != 99) {
            return;
          }
          CreaturePartAnimationPose.field_b.field_db = RichTextLayout.field_g;
          CreaturePartAnimationPose.field_b.field_N = 1;
          MenuAndFriendRemovalState.field_e = new AxisScrollbar("scrollbar", BacteriumBubbleAnimation.field_p, new Sprite(8, 8), new Sprite(8, 8), TimedCreaturePoseAnimation.field_m, BacteriumBubbleAnimation.field_p, true);
          FridgeLevelManifest.field_a = new AxisScrollbar("scrollbar", CreaturePartAnimationPose.field_b, new Sprite(8, 8), new Sprite(8, 8), ScoringTileFlash.field_j, CreaturePartAnimationPose.field_b, true);
          FridgeFoodListState.field_b = new UiComponent();
          FoodBasketWidgetState.field_b = new UiComponent();
          TileClipScratch.field_a = param2;
          if (TileClipScratch.field_a == 0) {
            MoveDefinition.buildFridgeFoodList((byte) -34);
          }
          MeshObject.resetPendingFoodItemCounts(-123);
          if (TileClipScratch.field_a == 0) {
            FridgeFoodListState.field_b.setBounds(FridgeCreature.field_q[BananarangAnimation.field_Q].field_d * 100, param1 ^ 31436, 400, 105, 350);
            RasterBuffer.field_d = new TwoAxisScrollPane("foodlist", FridgeFoodListState.field_b, ScoringTileFlash.field_j, MenuAndFriendRemovalState.field_e);
            TileDamageParticleCloud.initializeFridgeCheckoutPanel(false);
            FoodListSelectionState.initializeFridgeFoodList(114);
            FoodBasketWidgetState.field_b.setBounds(507, 31407, 170, 442, 161);
            BacteriumHorizontalSlideAnimation.field_q = new TwoAxisScrollPane("basket", FoodBasketWidgetState.field_b, ScoringTileFlash.field_j, FridgeLevelManifest.field_a);
            BacteriumHorizontalSlideAnimation.field_q.layoutTwoAxisScrollPane(0, 161, false, 19, 122, 442, 170);
            return;
          }
          if (TileClipScratch.field_a == 1) {
            FridgeFoodListState.field_b.setBounds(400, 31407, 400, 105, 350);
            RasterBuffer.field_d = new TwoAxisScrollPane("foodlist", FridgeFoodListState.field_b, ScoringTileFlash.field_j, MenuAndFriendRemovalState.field_e);
            TileDamageParticleCloud.initializeFridgeCheckoutPanel(false);
            FoodListSelectionState.initializeFridgeFoodList(114);
            FoodBasketWidgetState.field_b.setBounds(507, 31407, 170, 442, 161);
            BacteriumHorizontalSlideAnimation.field_q = new TwoAxisScrollPane("basket", FoodBasketWidgetState.field_b, ScoringTileFlash.field_j, FridgeLevelManifest.field_a);
            BacteriumHorizontalSlideAnimation.field_q.layoutTwoAxisScrollPane(0, 161, false, 19, 122, 442, 170);
            return;
          }
          RasterBuffer.field_d = new TwoAxisScrollPane("foodlist", FridgeFoodListState.field_b, ScoringTileFlash.field_j, MenuAndFriendRemovalState.field_e);
          TileDamageParticleCloud.initializeFridgeCheckoutPanel(false);
          FoodListSelectionState.initializeFridgeFoodList(114);
          FoodBasketWidgetState.field_b.setBounds(507, 31407, 170, 442, 161);
          BacteriumHorizontalSlideAnimation.field_q = new TwoAxisScrollPane("basket", FoodBasketWidgetState.field_b, ScoringTileFlash.field_j, FridgeLevelManifest.field_a);
          BacteriumHorizontalSlideAnimation.field_q.layoutTwoAxisScrollPane(0, 161, false, 19, 122, 442, 170);
          return;
        }
        BacteriumBubbleAnimation.field_p.field_N = 1;
        BacteriumBubbleAnimation.field_p.field_A = AccountServiceResult.field_b;
        BacteriumBubbleAnimation.field_p.field_eb = AccountServiceResult.field_b;
        BacteriumBubbleAnimation.field_p.field_db = AccountServiceResult.field_b;
        CreaturePartAnimationPose.field_b = FridgeRouteNode.createStyledWidget(16700762, 16700762, 16700762, (byte) -119, TileCaptureFlash.field_g, 16700762, 16700762, 16700762);
        CreaturePartAnimationPose.field_b.field_A = RichTextLayout.field_g;
        CreaturePartAnimationPose.field_b.field_eb = RichTextLayout.field_g;
        if (param1 != 99) {
          return;
        }
        CreaturePartAnimationPose.field_b.field_db = RichTextLayout.field_g;
        CreaturePartAnimationPose.field_b.field_N = 1;
        MenuAndFriendRemovalState.field_e = new AxisScrollbar("scrollbar", BacteriumBubbleAnimation.field_p, new Sprite(8, 8), new Sprite(8, 8), TimedCreaturePoseAnimation.field_m, BacteriumBubbleAnimation.field_p, true);
        FridgeLevelManifest.field_a = new AxisScrollbar("scrollbar", CreaturePartAnimationPose.field_b, new Sprite(8, 8), new Sprite(8, 8), ScoringTileFlash.field_j, CreaturePartAnimationPose.field_b, true);
        FridgeFoodListState.field_b = new UiComponent();
        FoodBasketWidgetState.field_b = new UiComponent();
        TileClipScratch.field_a = param2;
        if (TileClipScratch.field_a == 0) {
          MoveDefinition.buildFridgeFoodList((byte) -34);
        }
        MeshObject.resetPendingFoodItemCounts(-123);
        if (TileClipScratch.field_a == 0) {
          FridgeFoodListState.field_b.setBounds(FridgeCreature.field_q[BananarangAnimation.field_Q].field_d * 100, param1 ^ 31436, 400, 105, 350);
          RasterBuffer.field_d = new TwoAxisScrollPane("foodlist", FridgeFoodListState.field_b, ScoringTileFlash.field_j, MenuAndFriendRemovalState.field_e);
          TileDamageParticleCloud.initializeFridgeCheckoutPanel(false);
          FoodListSelectionState.initializeFridgeFoodList(114);
          FoodBasketWidgetState.field_b.setBounds(507, 31407, 170, 442, 161);
          BacteriumHorizontalSlideAnimation.field_q = new TwoAxisScrollPane("basket", FoodBasketWidgetState.field_b, ScoringTileFlash.field_j, FridgeLevelManifest.field_a);
          BacteriumHorizontalSlideAnimation.field_q.layoutTwoAxisScrollPane(0, 161, false, 19, 122, 442, 170);
          return;
        }
        if (TileClipScratch.field_a != 1) {
          RasterBuffer.field_d = new TwoAxisScrollPane("foodlist", FridgeFoodListState.field_b, ScoringTileFlash.field_j, MenuAndFriendRemovalState.field_e);
          TileDamageParticleCloud.initializeFridgeCheckoutPanel(false);
          FoodListSelectionState.initializeFridgeFoodList(114);
          FoodBasketWidgetState.field_b.setBounds(507, 31407, 170, 442, 161);
          BacteriumHorizontalSlideAnimation.field_q = new TwoAxisScrollPane("basket", FoodBasketWidgetState.field_b, ScoringTileFlash.field_j, FridgeLevelManifest.field_a);
          BacteriumHorizontalSlideAnimation.field_q.layoutTwoAxisScrollPane(0, 161, false, 19, 122, 442, 170);
          return;
        }
        FridgeFoodListState.field_b.setBounds(400, 31407, 400, 105, 350);
        RasterBuffer.field_d = new TwoAxisScrollPane("foodlist", FridgeFoodListState.field_b, ScoringTileFlash.field_j, MenuAndFriendRemovalState.field_e);
        TileDamageParticleCloud.initializeFridgeCheckoutPanel(false);
        FoodListSelectionState.initializeFridgeFoodList(114);
        FoodBasketWidgetState.field_b.setBounds(507, 31407, 170, 442, 161);
        BacteriumHorizontalSlideAnimation.field_q = new TwoAxisScrollPane("basket", FoodBasketWidgetState.field_b, ScoringTileFlash.field_j, FridgeLevelManifest.field_a);
        BacteriumHorizontalSlideAnimation.field_q.layoutTwoAxisScrollPane(0, 161, false, 19, 122, 442, 170);
    }

    static {
    }
}
