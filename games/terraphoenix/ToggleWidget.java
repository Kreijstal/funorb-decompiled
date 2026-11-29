/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ToggleWidget extends InteractiveWidget {
    static TooltipTheme field_K;
    static String field_M;
    static String field_L;

    final static void sortAndLimitRankingRows(int param0, int param1) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = Terraphoenix.field_V;
        try {
          EquipmentDefinition.sortRankingRowIndexes(RasterSnapshotPool.field_b, (byte) -26, AchievementProgressRequest.field_j, StripedProgressWidget.field_L, true, 0, param1);
          for (var2_int = param0; var2_int < RasterSnapshotPool.field_b; var2_int++) {
            InstructionPanelArtwork.field_b[var2_int + param1] = var2_int;
          }
          EquipmentDefinition.sortRankingRowIndexes(RasterSnapshotPool.field_b + param1, (byte) -117, ClientException.field_d, WidgetStyleLayer.field_a, false, param1, param1 + param1);
          if (RasterSnapshotPool.field_b > param1) {
            RasterSnapshotPool.field_b = param1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "df.D(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_L = null;
        field_M = null;
        field_K = null;
        if (param0 != -106) {
          field_M = (String) null;
        }
    }

    private ToggleWidget(String param0, WidgetActionListener param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        try {
          this.listener = FrameTimer.field_c.field_q;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "df.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    ToggleWidget(String param0, WidgetEventListener param1, boolean param2) {
        this(param0, param1);
        try {
          this.field_C = param2 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "df.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    private ToggleWidget(String param0, WidgetEventListener param1) {
        this(param0, FrameTimer.field_c.field_n, param1);
        try {
          this.listener = FrameTimer.field_c.field_q;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "df.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void activateFromInput(int param0, int param1, byte param2, int param3) {
        this.field_C = !this.field_C ? true : false;
        super.activateFromInput(param0, param1, param2, param3);
    }

    static {
        field_M = "TAC-3";
    }
}
