/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArenaCombatTutorialLesson extends TutorialLesson {
    static MusicTrack field_m;
    static Sprite field_l;

    ArenaCombatTutorialLesson() {
        super(true, new String[]{CreaturePoseInterpolator.field_e, AccountNameValidation.field_d, WhirlpoolDigest.field_f, CreatureActionPanelState.field_m, FridgeFoodListTile.field_zb, MartyrAnimation.field_v}, FoodBasketIconWidget.field_xb);
        try {
          this.field_c = new int[][]{new int[]{160, 390}, new int[]{160, 390}, new int[]{160, 350}, new int[]{160, 390}, new int[]{160, 380}, new int[]{160, 400}};
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "iq.<init>()");
        }
    }

    public static void clearArenaTutorialSharedAssets(byte param0) {
        field_m = null;
        if (param0 > -92) {
          return;
        }
        try {
          field_l = null;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "iq.A(" + param0 + ')');
        }
    }

    final void drawTutorialHighlights(byte param0) {
        RuntimeException var2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (2 == this.field_e) {
            MatchResultBattleUpdate.drawTransformedSpriteToRaster(OrbitingCreatureHighlight.field_j, 8640, 22997, 48000, 4096, 1120, 4096, OrbitingCreatureHighlight.field_j.field_o << 3, OrbitingCreatureHighlight.field_j.field_n << 3);
          }
          if (param0 > 103) {
            return;
          }
          ArenaCombatTutorialLesson.clearArenaTutorialSharedAssets((byte) 72);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "iq.D(" + param0 + ')');
        }
    }

    final void handleTutorialEvent(int param0, byte param1) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var4 = 0;
        var4 = BachelorFridge.field_y;
        try {
          if (param1 != 73) {
            ArenaCombatTutorialLesson.clearArenaTutorialSharedAssets((byte) -86);
          }
          if (param0 == 38 &&
            this.field_e != 5 &&
            0 == this.field_e) {
            this.recordTutorialStep(param1 - 72);
            this.showTutorialTip(param1 - 2);
            return;
          }
          if (param0 == 21 &&
            this.field_e != 5 &&
            this.field_e == 1) {
            this.recordTutorialStep(1);
            this.showTutorialTip(param1 ^ 42);
            PasswordMaskedTextRenderer.field_v = true;
            return;
          }
          if (param0 == 22 &&
            5 == this.field_e) {
            this.recordTutorialStep(1);
            this.hideTutorialTip((byte) 112);
            if (!this.isLessonComplete((byte) 95)) {
              return;
            }
            ShieldSpecial.advanceFridgeTutorialLesson(23621);
            return;
          }
          if (param0 == 22 &&
            5 != this.field_e &&
            this.field_e == 2) {
            this.recordTutorialStep(1);
            this.hideTutorialTip((byte) 112);
            PasswordMaskedTextRenderer.field_v = false;
            return;
          }
          if (param0 == 23 &&
            this.field_e != 5) {
            this.showTutorialTip(param1 + 49);
            return;
          }
          if (20 == param0 &&
            this.field_e != 2 &&
            5 != this.field_e &&
            this.field_e == 3) {
            this.recordTutorialStep(1);
            return;
          }
          if (param0 == 24 &&
            this.field_e != 2 &&
            5 != this.field_e) {
            this.recordTutorialStep(1);
            this.showTutorialTip(114);
            return;
          }
          if (param0 == 25 &&
            this.field_e == 4 &&
            5 != this.field_e) {
            this.recordTutorialStep(1);
            this.showTutorialTip(param1 + 27);
            PasswordMaskedTextRenderer.field_v = true;
            return;
          }
          if (param0 == 34) {
            if (this.field_e != 5) {
              return;
            }
            this.hideTutorialTip((byte) 112);
            if (this.isLessonComplete((byte) 95)) {
              ShieldSpecial.advanceFridgeTutorialLesson(23621);
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var3), "iq.E(" + param0 + ',' + param1 + ')');
        }
    }

    static {
    }
}
