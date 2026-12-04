/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClearCreatureStatusEffect extends EventEffect {
    static int field_i;

    final void write(PacketBuffer param0, byte param1) {
        try {
          FlirtAnimation.writePackedCreatureReference(this.target, 121, param0);
          int var3_int = 30 / ((34 - param1) / 58);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ks.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void apply(BattleCreature param0, BattleState param1, int param2) {
        BattleCreature var4 = null;
        if (param2 != 12) {
          return;
        }
        try {
          var4 = this.target.resolveCreature(123, param1);
          var4.applyStatusAndRefreshTile((byte) 117, 0);
          var4.recalculateCreatureStats(param2 - 123);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ks.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    ClearCreatureStatusEffect(CreatureRef param0) {
        try {
          this.target = param0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ks.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
