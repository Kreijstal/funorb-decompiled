/*
 * Decompiled by CFR-JS 0.4.0.
 */
class RetryMessageAndSearchFilterState {
    static String field_a;
    static String field_b;

    final static void sendQueuedByteAndShortPackets(int param0, int param1) {
        RuntimeException var2 = null;
        int var3 = 0;
        QueuedByteAndShortPacket var4 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = BachelorFridge.field_y;
        try {
          var4 = (QueuedByteAndShortPacket) (ResetSpecial.field_s.beginForward((byte) 90));
          while (var4 != null) {
            RaiseSpecial.writeQueuedLookupQuery(var4, true, param1);
            var4 = (QueuedByteAndShortPacket) (ResetSpecial.field_s.nextForward(0));
          }
          if (param0 < -16) {
            return;
          }
          RetryMessageAndSearchFilterState.getCurrentTutorialInstruction(5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "kda.G(" + param0 + ',' + param1 + ')');
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 != -1) {
          field_b = (String) null;
          field_a = null;
          field_b = null;
          return;
        }
        field_a = null;
        field_b = null;
    }

    final static String getCurrentTutorialInstruction(int param0) {
        if (ChangeAllCreaturesHealthEffect.isFridgeTutorialComplete((byte) 116)) {
          return null;
        }
        if (param0 <= 92) {
          RetryMessageAndSearchFilterState.sendQueuedByteAndShortPackets(-99, -54);
        }
        if (MatchResultCreatureEntry.field_h[CreatureType.field_n].isLessonComplete((byte) 95)) {
          if (!MatchResultCreatureEntry.field_h[CreatureType.field_n].field_i) {
            return MatchResultCreatureEntry.field_h[CreatureType.field_n].field_h[-1 + MatchResultCreatureEntry.field_h[CreatureType.field_n].field_a];
          }
          return null;
        }
        if (MatchResultCreatureEntry.field_h[CreatureType.field_n].field_i) {
          return MatchResultCreatureEntry.field_h[CreatureType.field_n].field_h[MatchResultCreatureEntry.field_h[CreatureType.field_n].field_e];
        }
        if (!MatchResultCreatureEntry.field_h[CreatureType.field_n].field_i) {
          return MatchResultCreatureEntry.field_h[CreatureType.field_n].field_h[-1 + MatchResultCreatureEntry.field_h[CreatureType.field_n].field_a];
        }
        return null;
    }

    static {
        field_a = "Please try again in a few minutes.";
    }
}
