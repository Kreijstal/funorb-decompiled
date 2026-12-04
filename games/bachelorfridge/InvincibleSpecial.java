/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InvincibleSpecial extends SpecialOrder {
    static IndexedSprite field_p;

    public static void releaseStatics(boolean param0) {
        if (!param0) {
          return;
        }
        field_p = null;
    }

    InvincibleSpecial(int param0, BattleCreature param1) {
        super(param0, param1);
    }

    final static IndexedSprite buildFirstIndexedSprite(int param0) {
        IndexedSprite var1 = new IndexedSprite(LobbyRosterPanel.field_Bb, MassPoisonEvent.field_r, MartyrDefeatAnimation.field_j[0], AirstrikeAnimation.field_D[0], ArrayWidgetContainer.field_A[0], InsanoSauceSpecial.field_s[0], BananarangAnimation.field_P[0], LoginIdentifierType.field_f);
        if (param0 == -32124) {
          CreaturePartAnimationReference.releaseStatics(-18073);
          return var1;
        }
        field_p = (IndexedSprite) null;
        CreaturePartAnimationReference.releaseStatics(-18073);
        return var1;
    }

    final static int[] getCurrentTutorialHighlightCells(int param0) {
        if (ChangeAllCreaturesHealthEffect.isFridgeTutorialComplete((byte) 80)) {
          return null;
        }
        if (!MatchResultCreatureEntry.field_h[CreatureType.field_n].isLessonComplete((byte) 95)) {
          if (MatchResultCreatureEntry.field_h[CreatureType.field_n].field_i) {
            return MatchResultCreatureEntry.field_h[CreatureType.field_n].field_c[MatchResultCreatureEntry.field_h[CreatureType.field_n].field_e];
          }
          if (!MatchResultCreatureEntry.field_h[CreatureType.field_n].field_i) {
            return MatchResultCreatureEntry.field_h[CreatureType.field_n].field_c[MatchResultCreatureEntry.field_h[CreatureType.field_n].field_a - 1];
          }
          if (param0 < 90) {
            return (int[]) null;
          }
          return null;
        }
        if (!MatchResultCreatureEntry.field_h[CreatureType.field_n].field_i) {
          return MatchResultCreatureEntry.field_h[CreatureType.field_n].field_c[MatchResultCreatureEntry.field_h[CreatureType.field_n].field_a - 1];
        }
        if (param0 < 90) {
          return (int[]) null;
        }
        return null;
    }

    final CreatureEvent createEvent(BattleState param0, int param1) {
        BattleCreature var3 = null;
        RuntimeException var3_ref = null;
        InvincibleEvent var4 = null;
        CreatureEvent stackIn_2_0 = null;
        InvincibleEvent stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = this.creature.resolveCreature(param1 ^ 20, param0);
          var4 = new InvincibleEvent(this.moveId, new CreatureRef(var3));
          var4.effects.addLast(new DamageEffect(new CreatureRef(var3), false, 1, 0, 33), true);
          if (param1 == 3) {
            stackIn_4_0 = var4;
            return (CreatureEvent) ((Object) stackIn_4_0);
          }
          stackIn_2_0 = (CreatureEvent) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_7_0 = var3_ref;
          stackIn_7_1 = new StringBuilder().append("dr.A(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
    }
}
