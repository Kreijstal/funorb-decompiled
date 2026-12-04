/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FoodListSelectionState {
    static GameConnectionPhase field_a;
    static IndexedSprite[] field_b;
    static int field_c;
    static JaggrabDownloader field_d;

    public static void resetStaticState(int param0) {
        field_b = null;
        field_d = null;
        if (param0 < 118) {
          field_c = 36;
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static void initializeFridgeFoodList(int param0) {
        int var1;
        int var2;
        int var1Lifetime1;
        var2 = BachelorFridge.field_y;
        FridgeFoodListState.field_b = new UiComponent();
        if (param0 >= 57) {
          MoveDefinition.buildFridgeFoodList((byte) -34);
          FridgeFoodListState.field_b.setBounds(FridgeCreature.field_q[BananarangAnimation.field_Q].field_d * 100, 31407, 400, 105, 350);
          RasterBuffer.field_d = new TwoAxisScrollPane("foodlist", FridgeFoodListState.field_b, TimedCreaturePoseAnimation.field_m, MenuAndFriendRemovalState.field_e);
          IndexedBattleSoundAction.createFoodListViewport(118);
          SnowEvent.field_t = "";
          var1 = BananarangAnimation.field_Q;
          if (var1 == 0) {
            SnowEvent.field_t = TextureSampleOperator.field_m;
            return;
          }
          if (var1 == 1) {
            SnowEvent.field_t = MandelbrotOperator.field_o;
            return;
          }
          if (var1 == 2) {
            SnowEvent.field_t = MiniCreatureStatsPanel.field_j;
            return;
          }
          if (3 == var1) {
            SnowEvent.field_t = FridgeFoodInstructionText.field_n;
            return;
          }
          if (4 == var1) {
            SnowEvent.field_t = MusicVolumeAndLocalizedStartupState.field_d;
            return;
          }
          if (var1 == 5) {
            SnowEvent.field_t = FlyEvent.field_t;
            return;
          }
          if (var1 == 6) {
            SnowEvent.field_t = MandelbrotOperator.field_m;
            return;
          }
          if (7 == var1) {
            SnowEvent.field_t = LoadingBackdropAndFoodLabels.field_a;
            return;
          }
          if (var1 != 8) {
            return;
          }
          SnowEvent.field_t = DirectionalBattleParticle.field_t;
          return;
        }
        FoodListSelectionState.resetStaticState(-42);
        MoveDefinition.buildFridgeFoodList((byte) -34);
        FridgeFoodListState.field_b.setBounds(FridgeCreature.field_q[BananarangAnimation.field_Q].field_d * 100, 31407, 400, 105, 350);
        RasterBuffer.field_d = new TwoAxisScrollPane("foodlist", FridgeFoodListState.field_b, TimedCreaturePoseAnimation.field_m, MenuAndFriendRemovalState.field_e);
        IndexedBattleSoundAction.createFoodListViewport(118);
        SnowEvent.field_t = "";
        var1Lifetime1 = BananarangAnimation.field_Q;
        if (var1Lifetime1 == 0) {
          SnowEvent.field_t = TextureSampleOperator.field_m;
          return;
        }
        if (var1Lifetime1 == 1) {
          SnowEvent.field_t = MandelbrotOperator.field_o;
          return;
        }
        if (var1Lifetime1 == 2) {
          SnowEvent.field_t = MiniCreatureStatsPanel.field_j;
          return;
        }
        if (3 == var1Lifetime1) {
          SnowEvent.field_t = FridgeFoodInstructionText.field_n;
          return;
        }
        if (4 == var1Lifetime1) {
          SnowEvent.field_t = MusicVolumeAndLocalizedStartupState.field_d;
          return;
        }
        if (var1Lifetime1 == 5) {
          SnowEvent.field_t = FlyEvent.field_t;
          return;
        }
        if (var1Lifetime1 == 6) {
          SnowEvent.field_t = MandelbrotOperator.field_m;
          return;
        }
        if (7 == var1Lifetime1) {
          SnowEvent.field_t = LoadingBackdropAndFoodLabels.field_a;
          return;
        }
        if (var1Lifetime1 != 8) {
          return;
        }
        SnowEvent.field_t = DirectionalBattleParticle.field_t;
        return;
    }

    static {
        field_a = new GameConnectionPhase();
        field_c = 0;
    }
}
