/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RisingTileIconEffect extends TileEffect {
    private int field_h;
    static String field_i;
    static InterfaceFrameSprites field_j;
    static int field_f;
    private int field_g;

    final boolean advanceTileEffect(int param0) {
        int fieldTemp$0 = this.field_g + 1;
        this.field_g = this.field_g + 1;
        if (fieldTemp$0 >= 64) {
          return true;
        }
        if (param0 >= 21) {
          return false;
        }
        RisingTileIconEffect.releaseStatics(88);
        return false;
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        AppletPopupFrameState.field_m[-4 + this.field_h][(this.field_g >> 1) % 25].drawWithOpacity(-18 + param2 + 64, -this.field_g + param0 - 56, 256 - (this.field_g << 2));
        if (param1 != 0) {
          this.drawTileEffectUnderlay(-102, 107, -32);
        }
    }

    RisingTileIconEffect(BattleScreen param0, int param1, int param2, int param3) {
        super(param0, param1, param2);
        try {
          this.field_h = param3;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "nj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void releaseStatics(int param0) {
        field_i = null;
        field_j = null;
        if (param0 != 256) {
          field_i = (String) null;
        }
    }

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        if (!param1) {
          field_i = (String) null;
        }
    }

    static {
    }
}
