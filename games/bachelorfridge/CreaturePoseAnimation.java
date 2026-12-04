/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreaturePoseAnimation extends AnimationNode {
    static String[] field_k;
    static String field_j;
    static String field_l;
    private int field_m;
    static String field_p;
    static BitmapFont field_o;
    private CreaturePoseEffect field_n;
    private CreatureActor field_q;

    final static void setBoardTooltipBounds(int param0, int param1, int param2, byte param3, int param4) {
        MusicPatchEnvelope.field_i = param0;
        QueuedHighscoreQuery.field_g = param2;
        BoardView.field_t = param1;
        if (param3 != -64) {
          field_j = (String) null;
          DirectionalCreatureParticleTrail.field_l = param4;
          return;
        }
        DirectionalCreatureParticleTrail.field_l = param4;
    }

    final static int pollMenuSelection(int param0) {
        int var1_int = 0;
        int var3 = 0;
        int stackIn_17_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        var3 = BachelorFridge.field_y;
        try {
          var1_int = 0;
          while (ClientModeAndKeyboardState.pollKeyboardSnapshotEvent(127)) {
            FoodDefinitionTableState.field_i.handleVerticalMenuKeys(true);
            if (!FoodDefinitionTableState.field_i.isSelectionActivated(0)) {
              continue;
            }
            var1_int = 1;
          }
          FoodDefinitionTableState.field_i.updatePointerSelection(CreatureReadyMessageState.findMenuItemAtPoint(PointerXState.field_a, (byte) -128, QuickChatCategoryDefinition.field_r), -119, CreatureReadyMessageState.findMenuItemAtPoint(CreatureProfileDialog.field_p, (byte) -123, PointerYAndBoardTileState.field_m));
          if (FoodDefinitionTableState.field_i.isSelectionActivated(0)) {
            var1_int = 1;
          }
          var2 = 0;
          if (var1_int != 0 &&
            FoodDefinitionTableState.field_i.field_g >= 0) {
            var2 = MembershipBenefitsPriceSpriteState.field_a[FoodDefinitionTableState.field_i.field_g];
            if (2 == var2) {
              SuperSpeedAllSpecial.clearGuestLoginPromptFlag(param0 - 16);
            }
          }
          if (param0 != 2) {
            CreaturePoseAnimation.setBoardTooltipBounds(-119, 95, 106, (byte) -117, -51);
          }
          stackIn_17_0 = var2;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "jk.C(" + param0 + ')');
        }
    }

    public static void releaseStatics(byte param0) {
        field_p = null;
        field_k = null;
        field_j = null;
        field_l = null;
        field_o = null;
        if (param0 >= -77) {
          CreaturePoseAnimation.pollMenuSelection(-67);
        }
    }

    final boolean isFinished(byte param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        int var2 = 0;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        if (this.field_m == 25) {
          if (this.field_q.field_s.isDown(-90)) {
            fieldTemp$0 = this.field_m - 1;
            this.field_m = this.field_m - 1;
            if (fieldTemp$0 <= 0) {
              return false;
            }
            var2 = 56 / ((71 - param0) / 47);
            return true;
          }
          if (this.field_n.field_i) {
            this.field_q.playAnimation(-1, 7);
            fieldTemp$1 = this.field_m - 1;
            this.field_m = this.field_m - 1;
            if (fieldTemp$1 <= 0) {
              return false;
            }
            var2Lifetime2 = 56 / ((71 - param0) / 47);
            return true;
          }
          this.field_q.playAnimation(-1, 5);
          fieldTemp$2 = this.field_m - 1;
          this.field_m = this.field_m - 1;
          if (fieldTemp$2 <= 0) {
            return false;
          }
          var2Lifetime3 = 56 / ((71 - param0) / 47);
          return true;
        }
        int fieldTemp$3 = this.field_m - 1;
        this.field_m = this.field_m - 1;
        if (fieldTemp$3 <= 0) {
          return false;
        }
        var2Lifetime1 = 56 / ((71 - param0) / 47);
        return true;
    }

    CreaturePoseAnimation(BattleScreen param0, CreatureActor param1, CreaturePoseEffect param2) {
        try {
          this.field_m = 25;
          this.field_q = param1;
          this.field_n = param2;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "jk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_k = new String[]{"attack", "special attack", "jump", "charge", "buff"};
        field_l = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!#$%&'*+-/=?^_{}~";
        field_p = "Game options changed (<%0>)";
        field_j = "Who can join";
    }
}
