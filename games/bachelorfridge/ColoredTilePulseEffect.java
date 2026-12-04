/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ColoredTilePulseEffect extends TileEffect {
    static Sprite field_j;
    static int field_i;
    static String field_g;
    private Sprite field_f;
    private int field_h;

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        int var4 = (int)((1.0 - Math.cos((double)(this.field_h * 4) * 3.141592653589793 / 50.0)) * 64.0);
        super.drawTileEffectUnderlay(param0, param1, param2);
        this.field_f.drawWithOpacity(param2, param0, var4);
    }

    public static void releaseStatics(byte param0) {
        field_j = null;
        field_g = null;
        int var1 = -108 % ((param0 - 15) / 62);
    }

    final boolean advanceTileEffect(int param0) {
        int fieldTemp$0 = 0;
        if (param0 > 21) {
          fieldTemp$0 = this.field_h - 1;
          this.field_h = this.field_h - 1;
          return fieldTemp$0 <= 0 ? true : false;
        }
        return true;
    }

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        if (!param1) {
          this.field_f = (Sprite) null;
        }
    }

    ColoredTilePulseEffect(BattleScreen param0, int param1, int param2, int param3) {
        super(param0, param1, param2);
        try {
          this.field_h = 50;
          this.field_f = new Sprite(128, 64);
          ScoringTileFlash.pushSpriteRasterTarget(0, this.field_f);
          param0.field_s.field_p.drawGrayRampTinted(0, 0, param3);
          StartupArchiveState.restoreRasterState(100);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "uea.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_g = "Enter name of friend to add to list";
    }
}
