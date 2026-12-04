/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ShieldAnimation extends EventAnimation {
    static Sprite field_w;
    static Sprite field_v;
    private ShieldEvent field_x;

    ShieldAnimation(BattleScreen param0, ShieldEvent param1) {
        super(param0, param1);
        try {
          this.field_x = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "nna.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void queueShieldTargetAnimations(byte param0) {
        CreatureActor var7 = null;
        CreatureActor var8 = null;
        int var5 = BachelorFridge.field_y;
        BattleCreature var6 = this.field_x.creature.resolveCreature(54, this.screen.field_h);
        if (var6.isDown(119)) {
          return;
        }
        DamageEffect var3 = (DamageEffect) (this.field_x.effects.beginForward((byte) 90));
        if (param0 >= -11) {
          field_v = (Sprite) null;
        } else {
          CreaturePartAnimationReference.findMoveDefinitionById(110, this.field_x.moveId);
          while (var3 != null) {
            var7 = var3.target.resolveCreatureView(-27449, this.screen);
            if (var7 != null) {
              this.addChild(27799, new ActorAnimation(this.screen, var7));
              this.addChild(27799, new TileEffectAnimation(new ShieldTileAnimation(this.screen, var7.field_s.tileX, var7.field_s.tileY)));
              this.addChild(27799, new CreatureStatusCallout(var7, CreatureStatusEffectEntry.field_g[3], 24831));
            }
            var3.apply(var6, this.screen.field_h, 12);
            var3 = (DamageEffect) (this.field_x.effects.nextForward(0));
          }
          return;
        }
        CreaturePartAnimationReference.findMoveDefinitionById(110, this.field_x.moveId);
        while (var3 != null) {
          var8 = var3.target.resolveCreatureView(-27449, this.screen);
          if (var8 != null) {
            this.addChild(27799, new ActorAnimation(this.screen, var8));
            this.addChild(27799, new TileEffectAnimation(new ShieldTileAnimation(this.screen, var8.field_s.tileX, var8.field_s.tileY)));
            this.addChild(27799, new CreatureStatusCallout(var8, CreatureStatusEffectEntry.field_g[3], 24831));
          }
          var3.apply(var6, this.screen.field_h, 12);
          var3 = (DamageEffect) (this.field_x.effects.nextForward(0));
        }
    }

    final static AccountServiceResult createAccountSuccessResult(byte param0, boolean param1) {
        int var3 = 31 / ((param0 + 55) / 54);
        AccountServiceResult var2 = new AccountServiceResult(true);
        var2.field_h = param1 ? true : false;
        return var2;
    }

    final static void configureOverlayFrames(InterfaceFrameSprites param0, InterfaceFrameSprites param1, int param2, int param3, int param4, byte param5) {
        try {
          KeyboardSnapshotUpdater.field_a = param0;
          MembershipBenefitsPriceSpriteState.field_b = param1;
          BagAndTileDropSprites.field_d = param2;
          int var6_int = 68 % ((param5 - 1) / 47);
          PasswordEmailWarningState.field_d = param4;
          CreatureSpriteParticleEmitter.field_k = param3;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "nna.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    private final void checkShieldAnimationGuard(boolean param0) {
        if (param0) {
          this.field_x = (ShieldEvent) null;
        }
    }

    final boolean isFinished(byte param0) {
        int fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (fieldTemp$0 >= 0) {
          if (this.field_l == 25) {
            MusicPatchPcmStream.playBattleSampleWithGain(256, -1, 50);
            this.queueShieldTargetAnimations((byte) -68);
            return false;
          }
          return false;
        }
        int var2 = 100 / ((param0 - 71) / 47);
        this.checkShieldAnimationGuard(false);
        return true;
    }

    public static void releaseStatics(byte param0) {
        field_w = null;
        field_v = null;
        int var1 = -9 / ((param0 - 75) / 38);
    }

    static {
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static AccountServiceResult createAccountSuccessResultWithIntGuard(int param0, boolean param1) {
        int var3 = 31 / ((param0 + 55) / 54);
        AccountServiceResult var2 = new AccountServiceResult(true);
        var2.field_h = param1 ? true : false;
        return var2;
    }
}
