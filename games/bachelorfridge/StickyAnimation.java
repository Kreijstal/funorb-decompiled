/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StickyAnimation extends EventAnimation {
    private StickyEvent field_w;
    private ActorAnimation field_y;
    static Sprite field_x;
    static int field_v;

    private final void applyStickyImpact(int param0) {
        int var11 = 0;
        int var12 = 0;
        ColoredTilePulseEffect discarded$0 = null;
        SpecialMoveDefinition var2;
        BattleState var3;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var13;
        int var14;
        int var15;
        Object var16;
        SpecialMoveDefinition var16_ref;
        int[][] var20;
        var16 = null;
        var15 = BachelorFridge.field_y;
        var16_ref = (SpecialMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(103, this.field_w.moveId));
        var2 = var16_ref;
        var3 = this.screen.field_h;
        this.field_w.creature.resolveCreature(param0 + 46, this.screen.field_h);
        var20 = this.field_w.createStickyAreaPattern((byte) -18);
        var5 = this.field_w.field_r;
        var6 = this.field_w.field_q;
        var7 = param0;
        var8 = 17;
        var9 = -1 + var7 >> 1;
        var10 = -1 + var8 >> 1;
        for (var11 = 0; var7 > var11; var11++) {
          for (var12 = 0; var12 < var8; var12++) {
            if (var20[var11][var12] == 1) {
              var13 = var5 + (-var9 + var11);
              var14 = var12 - (var10 - var6);
              if (var13 >= 0 &&
                var3.width > var13 &&
                var14 >= 0 &&
                var3.height > var14) {
                discarded$0 = new ColoredTilePulseEffect(this.screen, var13, var14, ProceduralTextureMetadata.field_e[var16_ref.field_q].field_a);
              }
            }
          }
        }
        this.field_w.apply(this.screen.field_h, false);
    }

    StickyAnimation(BattleScreen param0, StickyEvent param1) {
        super(param0, param1);
        try {
          this.field_w = param1;
          this.field_y = new ActorAnimation(this.screen, this.field_w.field_r, this.field_w.field_q);
          this.addChild(27799, this.field_y);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "tp.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void checkStickyAnimationGuard(int param0) {
        if (param0 != -1) {
          field_x = (Sprite) null;
        }
    }

    final boolean isFinished(byte param0) {
        int fieldTemp$1 = 0;
        int var2;
        var2 = -68 / ((71 - param0) / 47);
        if (this.field_m.isLinked((byte) -106)) {
          return false;
        }
        if (this.field_y.isLinked((byte) -106)) {
          return false;
        }
        fieldTemp$1 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (fieldTemp$1 < 0) {
          this.checkStickyAnimationGuard(-1);
          return true;
        }
        if (this.field_l == 75) {
          MusicPatchPcmStream.playBattleSampleWithGain(256, -1, 57);
          this.applyStickyImpact(17);
        }
        return false;
    }

    public static void clearStaticReferences(byte param0) {
        field_x = null;
        if (param0 != -75) {
          StickyAnimation.clearStaticReferences((byte) 8);
        }
    }

    static {
        field_v = -1;
    }
}
