/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SlowAllAnimation extends EventAnimation {
    static UiComponent field_v;
    static int field_w;
    private SlowAllEvent field_x;

    public static void clearSlowAllSharedReference(byte param0) {
        if (param0 < 53) {
          SlowAllAnimation.applyValidationResponse((byte) 89, false);
          field_v = null;
          return;
        }
        field_v = null;
    }

    final static void applyValidationResponse(byte param0, boolean param1) {
        DirectionalCreatureParticleSweep.field_m.setValidationResponse(param1, param0 + 1537025669);
        if (param0 != -64) {
          SlowAllAnimation.clearSlowAllSharedReference((byte) -127);
        }
    }

    final static boolean isValidDisplayName(byte param0, CharSequence param1) {
        RuntimeException var2 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == -60) {
            stackIn_4_0 = ActiveBattleScreenState.hasAllowedDisplayNameCharacters(false, -15437, param1);
            return stackIn_4_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("vq.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final boolean isFinished(byte param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int var2;
        int var2Lifetime1;
        if (this.field_m.isLinked((byte) -106)) {
          return false;
        }
        if (100 != this.field_l) {
          fieldTemp$0 = this.field_l - 1;
          this.field_l = this.field_l - 1;
          if (fieldTemp$0 < 0) {
            this.checkSlowAllAnimationGuard(false);
            var2 = -79 / ((71 - param0) / 47);
            return true;
          }
          if (75 == this.field_l) {
            this.applySlowAllBattleEvents(false);
          }
          return false;
        }
        MartyrAnimation.playIndexedSoundEffect(53, (byte) 126);
        fieldTemp$1 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (fieldTemp$1 < 0) {
          this.checkSlowAllAnimationGuard(false);
          var2Lifetime1 = -79 / ((71 - param0) / 47);
          return true;
        }
        if (75 != this.field_l) {
          return false;
        }
        this.applySlowAllBattleEvents(false);
        return false;
    }

    private final void applySlowAllBattleEvents(boolean param0) {
        Object var3;
        DamageEffect var3_ref;
        int var5;
        BattleCreature var7;
        CreatureActor var8;
        BattleCreature var9;
        CreatureActor var10;
        DamageEffect var3_refLifetime1;
        var3 = null;
        var5 = BachelorFridge.field_y;
        if (!param0) {
          var9 = this.field_x.creature.resolveCreature(25, this.screen.field_h);
          if (var9.isDown(-97)) {
            return;
          }
          var3_ref = (DamageEffect) (this.field_x.effects.beginForward((byte) 90));
          CreaturePartAnimationReference.findMoveDefinitionById(118, this.field_x.moveId);
          while (var3_ref != null) {
            var3_ref.apply(var9, this.screen.field_h, 12);
            var10 = var3_ref.target.resolveCreatureView(-27449, this.screen);
            this.addChild(27799, new ActorAnimation(this.screen, var10));
            this.addChild(27799, new TimedCreaturePoseAnimation(var10, 6));
            this.addChild(27799, new CreatureStatusCallout(var10, CreatureStatusEffectEntry.field_g[5], 24831));
            var3_ref = (DamageEffect) (this.field_x.effects.nextForward(0));
          }
          return;
        }
        this.field_x = (SlowAllEvent) null;
        var7 = this.field_x.creature.resolveCreature(25, this.screen.field_h);
        if (var7.isDown(-97)) {
          return;
        }
        var3_refLifetime1 = (DamageEffect) (this.field_x.effects.beginForward((byte) 90));
        CreaturePartAnimationReference.findMoveDefinitionById(118, this.field_x.moveId);
        while (var3_refLifetime1 != null) {
          var3_refLifetime1.apply(var7, this.screen.field_h, 12);
          var8 = var3_refLifetime1.target.resolveCreatureView(-27449, this.screen);
          this.addChild(27799, new ActorAnimation(this.screen, var8));
          this.addChild(27799, new TimedCreaturePoseAnimation(var8, 6));
          this.addChild(27799, new CreatureStatusCallout(var8, CreatureStatusEffectEntry.field_g[5], 24831));
          var3_refLifetime1 = (DamageEffect) (this.field_x.effects.nextForward(0));
        }
        return;
    }

    SlowAllAnimation(BattleScreen param0, SlowAllEvent param1) {
        super(param0, param1);
        try {
          this.field_x = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "vq.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void checkSlowAllAnimationGuard(boolean param0) {
        if (param0) {
          field_w = 77;
        }
    }

    static {
    }
}
