/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CranberryAnimation extends EventAnimation {
    private CranberryEvent field_w;
    static Sprite[] field_v;
    private ActorAnimation field_x;

    final boolean isFinished(byte param0) {
        CreatureActor var3 = null;
        RatedMatchSetupPanel var4 = null;
        int var2 = 56 / ((71 - param0) / 47);
        if (this.field_m.isLinked((byte) -106)) {
          return false;
        }
        if (this.field_x.isLinked((byte) -106)) {
          return false;
        }
        if (this.field_l == 100) {
          var3 = this.field_w.field_q.resolveCreatureView(-27449, this.screen);
          var4 = new RatedMatchSetupPanel(this.screen, this.field_w, var3.field_s.tileX, var3.field_s.tileY);
          ((TileEffect) ((Object) var4)).attachTileEffect(0);
        }
        int fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (0 <= fieldTemp$0) {
          return false;
        }
        this.checkCranberryAnimationGuard(-66);
        return true;
    }

    private final void checkCranberryAnimationGuard(int param0) {
        if (param0 > -43) {
          field_v = (Sprite[]) null;
        }
    }

    CranberryAnimation(BattleScreen param0, CranberryEvent param1) {
        super(param0, param1);
        try {
          this.field_w = param1;
          this.field_x = new ActorAnimation(this.screen, this.field_w.field_q.resolveCreatureView(-27449, this.screen));
          this.addChild(27799, this.field_x);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "mea.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void playFridgeSaveSound(byte param0) {
        EmailDomainAndSampleSupport.playSoundEffect(IconButtonMenuScreen.field_i[1], true);
        if (param0 < 86) {
          field_v = (Sprite[]) null;
        }
    }

    final static void initializeBattleDefinitions(int param0) {
        AttackUpAllEvent.initializeCreatureTables((byte) 113);
        if (param0 != 0) {
          field_v = (Sprite[]) null;
          DefaultWidgetRenderer.registerBoardTileDefinitions(16);
          AchievementArtworkAndStatusEffects.registerStatusEffectDefinitions(12);
          return;
        }
        DefaultWidgetRenderer.registerBoardTileDefinitions(16);
        AchievementArtworkAndStatusEffects.registerStatusEffectDefinitions(12);
    }

    public static void clearCranberryAnimationSprites(int param0) {
        if (param0 <= 78) {
          CranberryAnimation.playFridgeSaveSound((byte) -99);
          field_v = null;
          return;
        }
        field_v = null;
    }

    static {
    }
}
