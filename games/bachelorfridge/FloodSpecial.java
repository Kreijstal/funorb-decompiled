/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class FloodSpecial extends SpecialOrder {
    static boolean field_p;

    final static ArenaBoardLayout chooseRandomMatchingArenaLayout(int param0, int param1, int param2, int param3, boolean param4) {
        int var6;
        int var10;
        IntrusiveDeque var11;
        IntrusiveDeque var12;
        int var7;
        int var8;
        ArenaBoardLayout var9;
        int var6Lifetime1;
        var10 = BachelorFridge.field_y;
        var11 = new IntrusiveDeque();
        var12 = var11;
        for (var6 = 0; var6 < BananarangEvent.field_u; var6++) {
          if (StatusEffectInfo.field_g[var6].matchesArenaLayoutSelection(param4, param1, param2, param3, param0 ^ -2581) &&
            StatusEffectInfo.field_g[var6].matchesRequiredArenaLayoutConditions(param0 + 0, param2)) {
            var11.addLast(StatusEffectInfo.field_g[var6], true);
          }
        }
        var6Lifetime1 = var12.countWithOffset(0);
        var7 = DiveBomberAnimation.nextIntBelowBound(var6Lifetime1, ReportRulesAndMenuArtworkState.field_o, -2147483648);
        var8 = param0;
        var9 = (ArenaBoardLayout) (var12.beginForward((byte) 90));
        while (var9 != null) {
          if (var8 < var7) {
            var8++;
            var9 = (ArenaBoardLayout) (var12.nextForward(param0 ^ 0));
            continue;
          }
          break;
        }
        return var9;
    }

    final CreatureEvent createEvent(BattleState param0, int param1) {
        BattleCreature var3 = null;
        RuntimeException var3_ref = null;
        FloodEvent var4 = null;
        FloodEvent stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = this.creature.resolveCreature(46, param0);
          var4 = new FloodEvent(this.moveId, new CreatureRef(var3));
          if (param1 != 3) {
            field_p = false;
          }
          var4.effects.addLast(new StartFloodEffect(), true);
          stackIn_3_0 = var4;
          return (CreatureEvent) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("ww.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    FloodSpecial(int param0, BattleCreature param1) {
        super(param0, param1);
    }

    static {
        field_p = false;
    }
}
