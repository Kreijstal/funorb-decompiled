/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CurrentRaidView {
    static String field_c;
    static ConnectionStage field_b;
    static String field_a;
    static String field_d;
    static DungeonRaidScreen field_e;

    final static void setLoadingPhase(String param0, int param1, int param2) {
        AnimatedTooltipDisplay.field_f = param2;
        if (param1 < 10) {
          return;
        }
        try {
          TextTemplateVariables.field_a = LabeledWidgetContainer.field_H;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ik.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 == 0) {
          field_a = null;
          field_b = null;
          field_c = null;
          field_d = null;
          field_e = null;
          return;
        }
        CurrentRaidView.clearStaticReferences(75);
        field_a = null;
        field_b = null;
        field_c = null;
        field_d = null;
        field_e = null;
    }

    final static void sortObjectsByParallelKeys(Object[] param0, int param1, int[] param2) {
        if (param1 > -85) {
          return;
        }
        try {
          CachedResourceArchiveFactory.quicksortPairedIntAndObjectRange(256, -1 + param2.length, param2, param0, 0);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ik.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_c = "The dark fetishes hanging from the shaman's robes indicate he has been taking power from his enemies for some time. His connection to the spirits of his home far in the north grants him speed and strength in combat.";
        field_b = new ConnectionStage();
        field_d = "Orc Shaman";
        field_a = "Unpacking music";
    }
}
