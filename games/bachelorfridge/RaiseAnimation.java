/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RaiseAnimation extends EventAnimation {
    static int[] field_x;
    private RaiseEvent field_w;
    private ActorAnimation field_v;

    private final void applyRaiseEventAnimations(boolean param0) {
        CreatureActor var6 = null;
        CreatureActor var7 = null;
        EventEffect var3_ref = null;
        Object var3 = null;
        int var5 = BachelorFridge.field_y;
        BattleCreature var2 = this.field_w.creature.resolveCreature(23, this.screen.field_h);
        EventEffect var3_refLifetime1;
        if (!param0) {
          field_x = (int[]) null;
          if (var2.isDown(100)) {
            return;
          }
          var3_ref = (EventEffect) (this.field_w.effects.beginForward((byte) 90));
          CreaturePartAnimationReference.findMoveDefinitionById(87, this.field_w.moveId);
          while (var3_ref != null) {
            var6 = var3_ref.target.resolveCreatureView(-27449, this.screen);
            var6.playAnimation(-1, 19);
            var6.queueFloatingCreatureText(24831, 105, QueuedByteAndShortPacket.field_i);
            var3_ref.apply(var2, this.screen.field_h, 12);
            var3_ref = (EventEffect) (this.field_w.effects.nextForward(0));
          }
          return;
        }
        if (var2.isDown(100)) {
          return;
        }
        var3_refLifetime1 = (EventEffect) (this.field_w.effects.beginForward((byte) 90));
        CreaturePartAnimationReference.findMoveDefinitionById(87, this.field_w.moveId);
        while (var3_refLifetime1 != null) {
          var7 = var3_refLifetime1.target.resolveCreatureView(-27449, this.screen);
          var7.playAnimation(-1, 19);
          var7.queueFloatingCreatureText(24831, 105, QueuedByteAndShortPacket.field_i);
          var3_refLifetime1.apply(var2, this.screen.field_h, 12);
          var3_refLifetime1 = (EventEffect) (this.field_w.effects.nextForward(0));
        }
    }

    final static int pollAccountDialogAction(int param0, int param1, int param2, boolean param3) {
        if (param0 == 8192) {
          return RemoveDefeatedCreatureEffect.pollAccountUiActions(param0 ^ 8193);
        }
        RaiseAnimation.pollAccountDialogAction(-21, 118, 114, true);
        return RemoveDefeatedCreatureEffect.pollAccountUiActions(param0 ^ 8193);
    }

    final boolean isFinished(byte param0) {
        int var2 = -28 / ((param0 - 71) / 47);
        if (this.field_m.isLinked((byte) -106)) {
          return false;
        }
        if (this.field_v.isLinked((byte) -106)) {
          return false;
        }
        if (this.field_l == 100) {
          MusicPatchPcmStream.playBattleSampleWithGain(256, -1, 46);
          this.applyRaiseEventAnimations(true);
        }
        int fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (fieldTemp$0 >= 0) {
          return false;
        }
        this.checkRaiseAnimationGuard((byte) -91);
        return true;
    }

    public static void releaseStatics(byte param0) {
        if (param0 <= 14) {
          field_x = (int[]) null;
          field_x = null;
          return;
        }
        field_x = null;
    }

    private final void checkRaiseAnimationGuard(byte param0) {
        if (param0 >= -90) {
          this.field_v = (ActorAnimation) null;
        }
    }

    RaiseAnimation(BattleScreen param0, RaiseEvent param1) {
        super(param0, param1);
        CreatureActor var3 = null;
        try {
          this.field_w = param1;
          var3 = this.field_w.field_q.resolveCreatureView(-27449, this.screen);
          this.field_v = new ActorAnimation(this.screen, var3);
          this.addChild(27799, this.field_v);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "vea.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_x = new int[8192];
    }
}
