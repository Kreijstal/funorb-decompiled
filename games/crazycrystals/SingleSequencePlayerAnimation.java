/*
 * Decompiled by CFR-JS 0.4.0.
 */
class SingleSequencePlayerAnimation extends PlayerTileAnimation {
    static RgbSprite field_g;
    static String field_h;
    static String field_f;

    void drawPlayerAnimation(boolean param0, int param1, int param2, byte param3, boolean param4, int param5, int param6) {
        if (param3 > -59) {
          SingleSequencePlayerAnimation.clearStaticReferences(126);
        }
        if (param1 != 24) {
          this.field_a.getPlayerAnimationSprite(-80).drawGrayModulatedScaled(param5, -param2 + param6, param1 * 2, param2 * 3, LevelCompleteEntrancePhase.field_f[this.field_a.field_u]);
          return;
        }
        if (param2 == 24) {
          this.field_a.getPlayerAnimationSprite(-121).drawGrayModulated(param5, -param2 + param6, LevelCompleteEntrancePhase.field_f[this.field_a.field_u]);
          return;
        }
        this.field_a.getPlayerAnimationSprite(-80).drawGrayModulatedScaled(param5, -param2 + param6, param1 * 2, param2 * 3, LevelCompleteEntrancePhase.field_f[this.field_a.field_u]);
    }

    SingleSequencePlayerAnimation(PlayerTileEntity param0, int param1) {
        super(param0);
        try {
          param0.startPlayerAnimation(param1, HighScoreSubmission.field_m[param1], -9634);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "el.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_h = null;
        field_f = null;
        if (param0 != 2) {
          return;
        }
        field_g = null;
    }

    PlayerTileAnimation advancePlayerAnimation(int param0) {
        int var2 = 98 % ((36 - param0) / 62);
        return this.field_a.advancePlayerAnimation(12555) ? null : (PlayerTileAnimation) (this);
    }

    static {
        field_h = "By clicking Create, you agree to the <%0><hotspot=0>Terms of Use</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
        field_f = "Create a free account to start using this feature";
    }
}
