/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RefreshingAnimation extends EventAnimation {
    static Sprite field_v;
    private RefreshingEvent field_w;

    private final void checkRefreshingAnimationGuard(boolean param0) {
        if (param0) {
          this.checkRefreshingAnimationGuard(true);
        }
    }

    final static boolean scheduleDefaultReconnect(int param0) {
        if (param0 != -8774) {
          field_v = (Sprite) null;
          return MatchStatisticsAccumulator.scheduleSessionReconnect(15000);
        }
        return MatchStatisticsAccumulator.scheduleSessionReconnect(15000);
    }

    final static void initializeLobbyChatResources(ResourceArchive param0, boolean param1, boolean param2, ResourceArchive param3) {
        try {
          if (!param1) {
            RefreshingAnimation.clearRefreshingAnimationSharedReference(126);
          }
          ChangeCreatureStatOrHealthEffect.configureLobbyChatAppearance(TileDamageParticleCloud.field_i, CreaturePartTransform.field_f, MoveEventAnimation.field_y, BattleEffectParticle.field_g, AlphaWidgetContainer.field_H, AchievementsMenu.field_n, CreatureArtworkAndCatalogState.field_m, FoodItemPacketAndAudioSupport.field_c, DefeatedCreatureEntry.field_k, -30803, ByteStorage.field_c, param2);
          ClientException.field_b = CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "chatfilter", param3, -112);
          ChatPasswordWarningState.field_a[0] = UiWidget.field_x;
          ChatPasswordWarningState.field_a[2] = PlaceCreatureEffect.field_i;
          ChatPasswordWarningState.field_a[1] = StripedProgressWidget.field_K;
          CreatureRemovalConfirmationDialog.initializeQuickChatWidgets(ArchiveSocketHandshakeState.field_l, param0, -95);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "nma.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean isFinished(byte param0) {
        int fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (fieldTemp$0 < 0) {
          int var2 = -29 / ((param0 - 71) / 47);
          this.checkRefreshingAnimationGuard(false);
          return true;
        }
        if (25 != this.field_l) {
          return false;
        }
        this.applyRefreshingEffects((byte) 100);
        return false;
    }

    final static Boolean takeAccountNameCheckResult(boolean param0) {
        Boolean var1 = null;
        Boolean var1Lifetime1;
        if (!param0) {
          field_v = (Sprite) null;
          var1 = MatchResultBattleUpdate.field_l;
          MatchResultBattleUpdate.field_l = null;
          return var1;
        }
        var1Lifetime1 = MatchResultBattleUpdate.field_l;
        MatchResultBattleUpdate.field_l = null;
        return var1Lifetime1;
    }

    private final void applyRefreshingEffects(byte param0) {
        DamageEffect var4 = null;
        CreatureActor var5 = null;
        int var6 = BachelorFridge.field_y;
        BattleCreature var2 = this.field_w.creature.resolveCreature(95, this.screen.field_h);
        int var3 = 22 % ((param0 - 16) / 42);
        if (!var2.isDown(84)) {
          var4 = (DamageEffect) (this.field_w.effects.beginForward((byte) 90));
          CreaturePartAnimationReference.findMoveDefinitionById(-42, this.field_w.moveId);
          while (var4 != null) {
            var4.apply(var2, this.screen.field_h, 12);
            var5 = var4.target.resolveCreatureView(-27449, this.screen);
            var5.playAnimation(-1, 6);
            var5.queueFloatingCreatureText(24831, 44, LobbyChatHistoryState.field_g);
            var4 = (DamageEffect) (this.field_w.effects.nextForward(0));
          }
          return;
        }
    }

    public static void clearRefreshingAnimationSharedReference(int param0) {
        if (param0 != -1) {
          ResourceArchive var2 = (ResourceArchive) null;
          RefreshingAnimation.initializeLobbyChatResources((ResourceArchive) null, true, true, (ResourceArchive) null);
          field_v = null;
          return;
        }
        field_v = null;
    }

    RefreshingAnimation(BattleScreen param0, RefreshingEvent param1) {
        super(param0, param1);
        try {
          this.field_w = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "nma.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
