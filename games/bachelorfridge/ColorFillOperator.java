/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ColorFillOperator extends TextureOperator {
    private int field_l;
    static boolean field_k;
    private int field_n;
    private int field_m;

    final void decodeParameter(byte param0, PacketBuffer param1, int param2) {
        int var4_int = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          var4_int = param2;
          if (0 == var4_int) {
            this.unpackFixedPointRgb(param1.readUnsignedMedium(3), true);
          }
          if (param0 != -71) {
            this.field_n = 29;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("pma.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void unpackFixedPointRgb(int param0, boolean param1) {
        if (!param1) {
          ColorFillOperator.initializeFridgeTutorialStages(-29, -88);
        }
        this.field_n = 4080 & param0 >> 4;
        this.field_l = 4080 & param0 >> 12;
        this.field_m = 4080 & param0 << 4;
    }

    private ColorFillOperator(int param0) {
        super(0, false);
        this.unpackFixedPointRgb(param0, true);
    }

    final int[][] getColorRow(boolean param0, int param1) {
        int[] var4 = null;
        int[] var5 = null;
        int[] var6 = null;
        int var7 = 0;
        int var8 = BachelorFridge.field_y;
        int[][] var9 = this.field_h.getColorRow(param1, -858);
        int[][] var3 = var9;
        if (this.field_h.field_b) {
          var4 = var9[0];
          var5 = var9[1];
          var6 = var9[2];
          for (var7 = 0; var7 < AccountRequestField.field_d; var7++) {
            var4[var7] = this.field_l;
            var5[var7] = this.field_n;
            var6[var7] = this.field_m;
          }
        }
        if (param0) {
          this.field_m = 48;
        }
        return var3;
    }

    final static void updateLobbyUiPanels(byte param0, boolean param1) {
        int var2;
        int stackIn_8_0 = 0;
        boolean stackIn_13_0 = false;
        int stackIn_15_1;
        int stackIn_15_2;
        int stackIn_15_3;
        int stackIn_15_4;
        int stackIn_15_5;
        boolean stackIn_16_6 = false;
        TextLineMetrics.tickLobbyListEntries((byte) 5);
        if (param0 != 122) {
          ColorFillOperator.updateLobbyUiPanels((byte) 49, false);
        }
        if (SnowAnimation.field_w != null) {
          stackIn_8_0 = (WidgetWrapper.hasMultipleMenuOptions(SnowAnimation.field_w.field_Rb, param0 - 120)) ? 1 : 0;
        } else {
          stackIn_8_0 = 0;
        }
        var2 = stackIn_8_0;
        stackIn_13_0 = (PasswordSubstringAndLoginState.field_d) || (DirectionalCreatureSpriteReveal.field_n);
        stackIn_15_1 = 14;
        stackIn_15_2 = 13;
        stackIn_15_3 = 15;
        stackIn_15_4 = var2;
        stackIn_15_5 = GameStartedAndIgnoreListState.field_a;
        stackIn_16_6 = (FridgeFoodInstructionText.field_l <= 50) ? false : true;
        CreaturePartTransform.updateLobbyFrameWithDefaultColors(stackIn_13_0, stackIn_15_1, stackIn_15_2, stackIn_15_3, stackIn_15_4 != 0, stackIn_15_5, stackIn_16_6, param1, 0, true, 109, 11);
        if (TextFieldValidator.field_f) {
          StandardContentDialog.field_fb.writeCipheredByte(57, (byte) 100);
          TextFieldValidator.field_f = false;
        }
        if (StickySpecial.field_p) {
          StandardContentDialog.field_fb.writeCipheredByte(10, (byte) 97);
          StickySpecial.field_p = false;
        }
    }

    final static void initializeFridgeTutorialStages(int param0, int param1) {
        MatchResultCreatureEntry.field_h = new TutorialLesson[11];
        MatchResultCreatureEntry.field_h[0] = (TutorialLesson) ((Object) new WelcomeTutorialLesson());
        MatchResultCreatureEntry.field_h[1] = (TutorialLesson) ((Object) new FridgeControlsTutorialLesson());
        MatchResultCreatureEntry.field_h[2] = (TutorialLesson) ((Object) new FridgeFoodTutorialLesson());
        MatchResultCreatureEntry.field_h[3] = (TutorialLesson) ((Object) new ShoppingBagTutorialLesson());
        MatchResultCreatureEntry.field_h[4] = (TutorialLesson) ((Object) new CreatureFeedingTutorialLesson());
        MatchResultCreatureEntry.field_h[5] = (TutorialLesson) ((Object) new CreatureViewerTutorialLesson());
        MatchResultCreatureEntry.field_h[6] = (TutorialLesson) ((Object) new ArenaIntroductionTutorialLesson());
        MatchResultCreatureEntry.field_h[7] = (TutorialLesson) ((Object) new ArenaBasicsTutorialLesson());
        MatchResultCreatureEntry.field_h[8] = (TutorialLesson) ((Object) new ArenaCombatTutorialLesson());
        MatchResultCreatureEntry.field_h[9] = (TutorialLesson) ((Object) new FirstBattleTutorialLesson());
        MatchResultCreatureEntry.field_h[10] = (TutorialLesson) ((Object) new BattleResultsTutorialLesson());
        if (param1 != 20208) {
          ColorFillOperator.initializeFridgeTutorialStages(121, -115);
        }
        CreatureType.field_n = param0;
        if (8 >= CreatureType.field_n) {
          MeshObject.field_a = false;
        }
        if (CreatureType.field_n <= 3) {
          DateInputWidget.field_I = false;
        }
        if (8 > CreatureType.field_n) {
          LinkWidgetRenderer.field_f = false;
        }
        if (CreatureType.field_n <= 3) {
          FloodEvent.field_q = false;
        }
        if (CreatureType.field_n <= 5) {
          ClientException.field_a = false;
        }
        if (CreatureType.field_n <= 8) {
          PasswordMaskedTextRenderer.field_v = false;
        }
        if (CreatureType.field_n <= 2) {
          FridgeViewProgressState.field_a = false;
        }
        if (CreatureType.field_n <= 7) {
          MartyrAnimation.field_x = false;
        }
        if (CreatureType.field_n <= 5) {
          DirectByteStorage.field_k = false;
        }
        if (CreatureType.field_n < 8) {
          FridgeRouteNode.field_j = false;
        }
        if (CreatureType.field_n <= 5) {
          FontColorPalette.field_a = false;
        }
        if (ChangeAllCreaturesHealthEffect.isFridgeTutorialComplete((byte) 54)) {
          AccountRequestState.field_a = false;
        } else {
          MatchResultCreatureEntry.field_h[CreatureType.field_n].resetLessonProgress(108);
          EmailLoginLabelState.field_b = true;
          AccountRequestState.field_a = true;
          BattleCreature.initializeTutorialPanels(false);
        }
    }

    public ColorFillOperator() {
        this(0);
    }

    static {
    }
}
