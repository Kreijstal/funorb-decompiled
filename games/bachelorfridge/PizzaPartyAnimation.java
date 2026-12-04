/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PizzaPartyAnimation extends EventAnimation {
    static PcmSample[] field_y;
    static MusicTrack field_z;
    private ActorAnimation field_x;
    static String field_v;
    private PizzaPartyEvent field_w;

    final boolean isFinished(byte param0) {
        int var2 = -89 % ((71 - param0) / 47);
        if (this.field_m.isLinked((byte) -106)) {
          return false;
        }
        if (this.field_x.isLinked((byte) -106)) {
          return false;
        }
        int fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (0 > fieldTemp$0) {
          this.checkPizzaPartyAnimationGuard(false);
          return true;
        }
        if (25 != this.field_l) {
          return false;
        }
        this.drawPizzaPartyTileHighlights(false);
        return false;
    }

    PizzaPartyAnimation(BattleScreen param0, PizzaPartyEvent param1) {
        super(param0, param1);
        try {
          this.field_w = param1;
          this.field_x = new ActorAnimation(this.screen, this.field_w.field_q, this.field_w.field_t);
          this.addChild(27799, this.field_x);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "jga.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 != 0) {
          return;
        }
        field_y = null;
        field_z = null;
        field_v = null;
    }

    private final void drawPizzaPartyTileHighlights(boolean param0) {
        int var2 = 0;
        IntPoint var3 = null;
        BoardTileDropAnimation var4 = null;
        int var5 = BachelorFridge.field_y;
        for (var2 = 0; this.field_w.field_u > var2; var2++) {
          var3 = this.field_w.field_s[var2];
          var4 = new BoardTileDropAnimation(this.screen, var3.field_c, var3.field_a, this.field_w.field_r == var2 ? true : false);
          ((TileEffect) ((Object) var4)).attachTileEffect(0);
        }
        if (!param0) {
          return;
        }
        field_v = (String) null;
    }

    private final void checkPizzaPartyAnimationGuard(boolean param0) {
        if (param0) {
          field_v = (String) null;
        }
    }

    static {
        field_y = new PcmSample[71];
        field_v = null;
    }
}
