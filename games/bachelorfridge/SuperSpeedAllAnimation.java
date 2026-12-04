/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SuperSpeedAllAnimation extends EventAnimation {
    static String field_x;
    static IndexedSprite[] field_z;
    static String[] field_y;
    static String field_w;
    private SuperSpeedAllEvent field_v;

    public static void releaseStatics(int param0) {
        field_x = null;
        field_y = null;
        field_z = null;
        if (param0 != 4) {
          return;
        }
        field_w = null;
    }

    private final void applySuperSpeedAllEffects(int param0) {
        CreatureActor var4 = null;
        int var5 = BachelorFridge.field_y;
        BattleCreature var6 = this.field_v.creature.resolveCreature(99, this.screen.field_h);
        if (var6.isDown(-118)) {
          return;
        }
        DamageEffect var3 = (DamageEffect) (this.field_v.effects.beginForward((byte) 90));
        CreaturePartAnimationReference.findMoveDefinitionById(-46, this.field_v.moveId);
        while (var3 != null) {
          var3.apply(var6, this.screen.field_h, 12);
          var4 = var3.target.resolveCreatureView(-27449, this.screen);
          this.addChild(27799, new ActorAnimation(this.screen, var4));
          this.addChild(27799, new TimedCreaturePoseAnimation(var4, 7));
          this.addChild(27799, new CreatureStatusCallout(var4, CreatureStatusEffectEntry.field_g[17], 24831));
          var3 = (DamageEffect) (this.field_v.effects.nextForward(0));
        }
        if (param0 == 24831) {
          return;
        }
        this.checkSuperSpeedAllAnimationGuard(3);
    }

    final boolean isFinished(byte param0) {
        int fieldTemp$0 = 0;
        if (this.field_m.isLinked((byte) -106)) {
          return false;
        }
        int var2 = 12 % ((param0 - 71) / 47);
        if (this.field_l > 75) {
          if (this.field_l % 10 != 0) {
            fieldTemp$0 = this.field_l - 1;
            this.field_l = this.field_l - 1;
            if (0 <= fieldTemp$0) {
              if (this.field_l == 75) {
                this.applySuperSpeedAllEffects(24831);
                return false;
              }
              return false;
            }
            this.checkSuperSpeedAllAnimationGuard(-6020);
            return true;
          }
          MartyrAnimation.playIndexedSoundEffect(3, (byte) 126);
        }
        int fieldTemp$1 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (0 <= fieldTemp$1) {
          if (this.field_l != 75) {
            return false;
          }
          this.applySuperSpeedAllEffects(24831);
          return false;
        }
        this.checkSuperSpeedAllAnimationGuard(-6020);
        return true;
    }

    SuperSpeedAllAnimation(BattleScreen param0, SuperSpeedAllEvent param1) {
        super(param0, param1);
        try {
          this.field_v = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "nt.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void checkSuperSpeedAllAnimationGuard(int param0) {
        if (param0 != -6020) {
          this.checkSuperSpeedAllAnimationGuard(92);
        }
    }

    final static void showClientMessagePanel(byte param0) {
        if (param0 <= 77) {
          return;
        }
        IconButtonMenuScreen.showClientMessagePanel(2);
        FridgeDirtLevelState.queueAccountUiAction(4, 8192);
    }

    static {
        field_x = "Go Back";
        field_w = "Offer draw";
    }
}
