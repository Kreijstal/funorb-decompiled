/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ResetTileSweepTimer extends BoardChange {
    static String field_m;

    public ResetTileSweepTimer() {
        this.field_j = 5;
    }

    final void applyToBattle(boolean param0, BattleState param1) {
        try {
          param1.field_K = 0;
          param1.field_x = param0 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bg.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    ResetTileSweepTimer(PacketBuffer param0) {
        try {
          this.field_j = 5;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bg.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(int param0) {
        field_m = null;
        if (param0 != 5) {
          ResetTileSweepTimer.releaseStatics(92);
        }
    }

    final static void closeChatComposerAndRestoreHeader(int param0) {
        BacteriumHorizontalStepAnimation.field_p = null;
        FridgeFoodGroup.field_b = null;
        CreatureSpriteRenderer.field_q = true;
        ChangeCreatureStatOrHealthEffect.field_k = null;
        IconButtonMenuScreen.field_h = null;
        int var1 = -34 / ((-5 - param0) / 54);
        if (CreatureSpriteRenderer.field_C == null) {
          BoardChangeAnimation.field_k = null;
          return;
        }
        DisableSpecial.field_r = EdgeDetectOperator.field_q;
        HailAnimation.field_A = CreatureSpriteRenderer.field_C;
        HailAnimation.field_A.field_ab = -1;
        HailAnimation.field_A.field_G = -1;
        EdgeDetectOperator.field_q = null;
        CreatureSpriteRenderer.field_C = null;
        BoardChangeAnimation.field_k = null;
    }

    static {
        field_m = "Find opponents";
    }
}
