/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MatchResultAnimation extends AnimationNode {
    private int field_k;
    private BattleScreen field_j;
    private MatchResultBattleUpdate field_l;

    final static int getAccountAssetsLoadingPercent(boolean param0) {
        if (param0) {
          return 48;
        }
        if (2 > SuperSpeedAllEvent.field_r) {
          return 0;
        }
        if (SetMoveSlotCooldownEffect.field_k == 0) {
          if (!Bzip2State.field_B.ensureIndexLoaded(0)) {
            return 20;
          }
          if (!Bzip2State.field_B.tryLoadGroupByName("commonui", 20637)) {
            return 40;
          }
          if (!AdvanceTimedTileStage.field_n.ensureIndexLoaded(0)) {
            return 50;
          }
          if (!AdvanceTimedTileStage.field_n.tryLoadGroupByName("commonui", 20637)) {
            return 60;
          }
          if (!FullscreenStatusDialog.field_T.ensureIndexLoaded(0)) {
            return 70;
          }
          if (FullscreenStatusDialog.field_T.tryLoadAllGroups((byte) 114)) {
            return 100;
          }
          return 80;
        }
        if (null != DirectionalBattleParticle.field_s) {
          if (!DirectionalBattleParticle.field_s.ensureIndexLoaded(0)) {
            return 14;
          }
          if (!DirectionalBattleParticle.field_s.hasGroupName("", false)) {
            return 29;
          }
          if (!DirectionalBattleParticle.field_s.tryLoadGroupByName("", 20637)) {
            return 29;
          }
        }
        if (!Bzip2State.field_B.ensureIndexLoaded(0)) {
          return 43;
        }
        if (!Bzip2State.field_B.tryLoadGroupByName("commonui", 20637)) {
          return 57;
        }
        if (!AdvanceTimedTileStage.field_n.ensureIndexLoaded(0)) {
          return 71;
        }
        if (!AdvanceTimedTileStage.field_n.tryLoadGroupByName("commonui", 20637)) {
          return 80;
        }
        if (!FullscreenStatusDialog.field_T.ensureIndexLoaded(0)) {
          return 82;
        }
        if (!FullscreenStatusDialog.field_T.tryLoadAllGroups((byte) 120)) {
          return 86;
        }
        return 100;
    }

    final boolean isFinished(byte param0) {
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        MatchResultCreatureEntry var2_ref_bf;
        int var2;
        int var4;
        CreatureActor var5;
        CreatureActor var6;
        int var2Lifetime1;
        var4 = BachelorFridge.field_y;
        if (this.field_k != 25) {
          var2 = -45 % ((param0 - 71) / 47);
          fieldTemp$1 = this.field_k - 1;
          this.field_k = this.field_k - 1;
          if (fieldTemp$1 == 0) {
            return true;
          }
          return false;
        }
        var2_ref_bf = (MatchResultCreatureEntry) (this.field_l.field_m.beginForward((byte) 90));
        while (var2_ref_bf != null) {
          if (!(var2_ref_bf instanceof WinningCreatureEntry)) {
            if (!(var2_ref_bf instanceof DefeatedCreatureEntry)) {
              var2_ref_bf = (MatchResultCreatureEntry) (this.field_l.field_m.nextForward(0));
              continue;
            }
            var6 = ((DefeatedCreatureEntry) (var2_ref_bf)).field_n.resolveCreatureView(-27449, this.field_j);
            if (!var6.field_s.isDown(81) &&
              var6.field_f.field_s != 6) {
              var6.playAnimation(-1, 5);
            }
          } else {
            var5 = ((WinningCreatureEntry) (var2_ref_bf)).field_i.resolveCreatureView(-27449, this.field_j);
            if (!var5.field_s.isDown(98) &&
              var5.field_f.field_s != 3) {
              var5.playAnimation(-1, 7);
            }
          }
          var2_ref_bf = (MatchResultCreatureEntry) (this.field_l.field_m.nextForward(0));
        }
        var2Lifetime1 = -45 % ((param0 - 71) / 47);
        fieldTemp$0 = this.field_k - 1;
        this.field_k = this.field_k - 1;
        if (fieldTemp$0 == 0) {
          return true;
        }
        return false;
    }

    MatchResultAnimation(BattleScreen param0, MatchResultBattleUpdate param1) {
        try {
          this.field_j = param0;
          this.field_l = param1;
          this.field_k = 25;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "wea.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
