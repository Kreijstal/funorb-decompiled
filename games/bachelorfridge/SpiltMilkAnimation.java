/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpiltMilkAnimation extends EventAnimation {
    static ResourceArchive field_v;
    private SpiltMilkEvent field_x;
    static String field_w;

    public static void releaseStatics(int param0) {
        if (param0 != 25) {
          return;
        }
        field_w = null;
        field_v = null;
    }

    SpiltMilkAnimation(BattleScreen param0, SpiltMilkEvent param1) {
        super(param0, param1);
        try {
          this.field_x = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void applySpiltMilkEffects(boolean param0) {
        CreatureActor var6 = null;
        CreatureActor var7 = null;
        DamageEffect var3_ref = null;
        Object var3 = null;
        int var5 = BachelorFridge.field_y;
        BattleCreature var2 = this.field_x.creature.resolveCreature(124, this.screen.field_h);
        DamageEffect var3_refLifetime1;
        if (var2.isDown(-74)) {
          return;
        }
        if (!param0) {
          field_w = (String) null;
        } else {
          var3_ref = (DamageEffect) (this.field_x.effects.beginForward((byte) 90));
          CreaturePartAnimationReference.findMoveDefinitionById(-36, this.field_x.moveId);
          while (var3_ref != null) {
            var3_ref.apply(var2, this.screen.field_h, 12);
            var6 = var3_ref.target.resolveCreatureView(-27449, this.screen);
            var6.playAnimation(-1, 7);
            var6.queueFloatingCreatureText(24831, 53, CreatureStatusEffectEntry.field_g[43]);
            var3_ref = (DamageEffect) (this.field_x.effects.nextForward(0));
          }
          return;
        }
        var3_refLifetime1 = (DamageEffect) (this.field_x.effects.beginForward((byte) 90));
        CreaturePartAnimationReference.findMoveDefinitionById(-36, this.field_x.moveId);
        while (var3_refLifetime1 != null) {
          var3_refLifetime1.apply(var2, this.screen.field_h, 12);
          var7 = var3_refLifetime1.target.resolveCreatureView(-27449, this.screen);
          var7.playAnimation(-1, 7);
          var7.queueFloatingCreatureText(24831, 53, CreatureStatusEffectEntry.field_g[43]);
          var3_refLifetime1 = (DamageEffect) (this.field_x.effects.nextForward(0));
        }
    }

    final boolean isFinished(byte param0) {
        int var2 = -106 % ((71 - param0) / 47);
        int fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (fieldTemp$0 < 0) {
          this.checkSpiltMilkAnimationGuard(7);
          return true;
        }
        if (25 != this.field_l) {
          return false;
        }
        MartyrAnimation.playIndexedSoundEffect(69, (byte) 127);
        this.applySpiltMilkEffects(true);
        return false;
    }

    private final void checkSpiltMilkAnimationGuard(int param0) {
        if (param0 != 7) {
          field_w = (String) null;
        }
    }

    static {
        field_w = "You must play 1 more rated game before playing with the current options.";
    }
}
