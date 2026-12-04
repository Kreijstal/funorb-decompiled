/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScoringTileFlash extends TileEffect {
    private int field_h;
    private Sprite field_f;
    static String field_g;
    static UiComponent field_j;
    private int field_i;

    ScoringTileFlash(BattleScreen param0, int param1, int param2, int param3) {
        super(param0, param1, param2);
        Sprite var5 = null;
        try {
          this.field_h = param3;
          this.field_i = 64;
          var5 = param0.field_s.field_p;
          this.field_f = new Sprite(var5.field_q, var5.field_p);
          ScoringTileFlash.pushSpriteRasterTarget(0, this.field_f);
          var5.drawGrayRampTinted(0, 0, 16777215);
          StartupArchiveState.restoreRasterState(62);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bu.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void releaseStatics(int param0) {
        field_j = null;
        field_g = null;
        int var1 = 81 / ((14 - param0) / 62);
    }

    final static void pushSpriteRasterTarget(int param0, Sprite param1) {
        BacteriumTimedPoseAnimation.pushRasterState(125);
        if (param0 != 0) {
          return;
        }
        try {
          SoftwareRasterizer.setTarget(param1.field_v, param1.field_n, param1.field_o);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bu.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean advanceTileEffect(int param0) {
        int fieldTemp$0 = this.field_i - 1;
        this.field_i = this.field_i - 1;
        if (0 < fieldTemp$0) {
          if (this.field_i != 32) {
            return false;
          }
          this.field_e.field_T[this.field_h] = this.field_e.field_T[this.field_h] + 1;
          return false;
        }
        if (param0 > 21) {
          return true;
        }
        this.field_f = (Sprite) null;
        return true;
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        int var4 = (int)(128.0 * (-Math.cos(3.141592653589793 * (double)this.field_i / 32.0) + 1.0));
        super.drawTileEffectUnderlay(param0, param1, param2);
        this.field_f.drawWithOpacity(param2, param0, var4);
    }

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        if (!param1) {
          this.drawTileEffectOverlay(-35, false, -42);
        }
    }

    static {
        field_g = "Please check if address is correct";
    }
}
