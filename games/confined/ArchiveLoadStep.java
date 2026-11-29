/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveLoadStep {
    ResourceArchive field_e;
    String field_b;
    String field_a;
    static int[] field_d;
    String field_c;
    int field_f;

    public static void clearLoadStepStatisticsScratch(byte param0) {
        field_d = null;
        if (param0 >= -59) {
          ArchiveLoadStep.sortMatchStatisticRows(38, (byte) 118);
        }
    }

    final static void sortMatchStatisticRows(int param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = Confined.field_J ? 1 : 0;
        try {
          PcmOutputWorker.sortRankingRowRange(0, KeyboardIdleAndMenuResources.field_f, AgeValidator.field_j, RankingAndClientResources.field_c, (byte) 92, param0, true);
          if (param1 != 117) {
            ArchiveLoadStep.queueQuitToWebsiteAction(-119);
          }
          for (var2_int = 0; RankingAndClientResources.field_c > var2_int; var2_int++) {
            ContentTransitionDialog.field_rb[param0 + var2_int] = var2_int;
          }
          PcmOutputWorker.sortRankingRowRange(param0, ResourceArchive.field_f, ExplosionEffect.field_P, RankingAndClientResources.field_c + param0, (byte) 92, param0 + param0, false);
          if (RankingAndClientResources.field_c <= param0) {
            return;
          }
          RankingAndClientResources.field_c = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var2), "wa.C(" + param0 + ',' + param1 + ')');
        }
    }

    final static void queueQuitToWebsiteAction(int param0) {
        DefaultTextWidgetRenderer.setPendingAccountAction((byte) -126, 17);
        if (param0 != -20683) {
          field_d = (int[]) null;
        }
    }

    static {
        field_d = new int[8192];
    }
}
