/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArenaIntroductionTutorialLesson extends TutorialLesson {
    static String field_o;
    static String[] field_n;
    static UiComponent[] field_m;
    static String field_p;
    static int field_l;

    public static void resetStaticState(int param0) {
        field_o = null;
        if (param0 <= 0) {
          field_p = null;
          field_n = null;
          field_m = null;
          return;
        }
        field_l = -113;
        field_p = null;
        field_n = null;
        field_m = null;
    }

    final void handleTutorialEvent(int param0, byte param1) {
        int var4;
        var4 = BachelorFridge.field_y;
        if (param0 != 34) {
          if (param0 == 19) {
            this.recordTutorialStep(1);
            this.showTutorialTip(param1 ^ 17);
          } else {
            if (param0 == 18 &&
              this.field_e >= 1) {
              ShieldSpecial.advanceFridgeTutorialLesson(param1 + 23548);
            }
          }
        } else {
          if (0 == this.field_e) {
            this.recordTutorialStep(1);
            this.showTutorialTip(101);
          }
          if (this.field_e == 1) {
            MartyrAnimation.field_x = true;
          }
          if (PasswordEmailWarningState.isTutorialAdvanceUnblocked(true) &&
            this.isLessonComplete((byte) 95)) {
            ShieldSpecial.advanceFridgeTutorialLesson(23621);
          }
        }
        if (param1 == 73) {
          return;
        }
        this.handleTutorialEvent(-88, (byte) -14);
    }

    final void resetLessonProgress(int param0) {
        int var2 = -102 % ((59 - param0) / 33);
        this.showTutorialTip(98);
    }

    final void drawTutorialHighlights(byte param0) {
        if (param0 < 103) {
          return;
        }
        int var2 = (int)((1.0 - Math.cos((double)(ResourceArchive.field_b * 4) * 3.141592653589793 / 100.0)) * 256.0);
        if (this.field_e != 1) {
          return;
        }
        MatchResultBattleUpdate.drawTransformedSpriteToRaster(OrbitingCreatureHighlight.field_j, 8640, 22997, 33000, var2 + 4096, 6480, 4096 + var2, OrbitingCreatureHighlight.field_j.field_o << 3, OrbitingCreatureHighlight.field_j.field_n << 3);
    }

    ArenaIntroductionTutorialLesson() {
        super(true, new String[]{DamagePopupAnimation.field_k, EmailFormatValidator.field_g}, LeaderboardAndTutorialState.field_a);
        this.field_c = new int[][]{new int[]{180, 160}, new int[]{180, 390}};
    }

    static {
        field_o = "Encouraging rule breaking";
        field_n = new String[]{"All other member expansions", "Loads more Achievements", "Full community features"};
        field_p = "Please remove <%0> from your ignore list first.";
    }
}
