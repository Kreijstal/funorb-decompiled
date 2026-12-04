/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BattleResultsTutorialLesson extends TutorialLesson {
    static String field_n;
    static String field_l;
    static int[] field_o;
    static QuickChatMenu field_m;

    final void drawTutorialHighlights(byte param0) {
        int var2 = (int)((1.0 - Math.cos((double)(ResourceArchive.field_b * 4) * 3.141592653589793 / 100.0)) * 256.0);
        if (param0 > 103) {
          MatchResultBattleUpdate.drawTransformedSpriteToRaster(OrbitingCreatureHighlight.field_j, 8640, 22997, 32000, var2 + 4096, 6400, var2 + 4096, OrbitingCreatureHighlight.field_j.field_o << 3, OrbitingCreatureHighlight.field_j.field_n << 3);
          return;
        }
        this.handleTutorialEvent(48, (byte) -20);
        MatchResultBattleUpdate.drawTransformedSpriteToRaster(OrbitingCreatureHighlight.field_j, 8640, 22997, 32000, var2 + 4096, 6400, var2 + 4096, OrbitingCreatureHighlight.field_j.field_o << 3, OrbitingCreatureHighlight.field_j.field_n << 3);
    }

    final void resetLessonProgress(int param0) {
        int var2 = 26 % ((59 - param0) / 33);
        this.showTutorialTip(126);
    }

    final void handleTutorialEvent(int param0, byte param1) {
        if (param0 == 39) {
          this.recordTutorialStep(1);
          ShieldSpecial.advanceFridgeTutorialLesson(23621);
          FridgeRouteNode.field_j = true;
          LinkWidgetRenderer.field_f = true;
          MeshObject.field_a = true;
        }
        if (param1 == 73) {
          return;
        }
        BattleResultsTutorialLesson.releaseStatics(-97);
    }

    BattleResultsTutorialLesson() {
        super(true, new String[]{BananarangEvent.field_t}, FoodCategoryAndSoundBarAssets.field_d);
        this.field_c = new int[][]{new int[]{170, 160}};
    }

    public static void releaseStatics(int param0) {
        field_o = null;
        field_l = null;
        field_n = null;
        field_m = null;
        if (param0 != -31258) {
          field_l = (String) null;
        }
    }

    static {
        field_l = "If you do nothing the game will revert to normal view in <%0> seconds.";
    }
}
