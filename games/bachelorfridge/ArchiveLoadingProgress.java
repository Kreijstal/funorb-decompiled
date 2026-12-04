/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveLoadingProgress {
    private ArchiveLoadingStep[] field_f;
    private int field_g;
    static int[] field_c;
    String field_d;
    float field_b;
    private int field_e;
    private int field_a;
    static String field_h;

    public static void releaseStatics(int param0) {
        if (param0 < 123) {
          return;
        }
        field_c = null;
        field_h = null;
    }

    private final void updateDisplayedLoadProgress(ArchiveLoadingStep param0, int param1, int param2) {
        float var4_float = 0.0f;
        RuntimeException var4 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_float = (float)(this.field_a - param1) + (float)param2 / 100.0f;
          this.field_b = (float)this.field_e * var4_float / (float)(this.field_g + 1);
          if (param2 == 0) {
            this.field_d = param0.field_a;
            return;
          }
          this.field_d = param0.field_b + " - " + param2 + "%";
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("qha.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void loadMinimalStartupSprites(int param0, ResourceArchive param1) {
        try {
          IterableNodeHashTable.field_a = param1;
          ReportRulesAndMenuArtworkState.field_p = FullHealEvent.loadFirstColorSpriteByName("logo", param1, "minimal", (byte) -86);
          if (param0 < 114) {
            ResourceArchive var3 = (ResourceArchive) null;
            ArchiveLoadingProgress.loadMinimalStartupSprites(-41, (ResourceArchive) null);
          }
          FullscreenStatusDialog.field_S = FullHealEvent.loadFirstColorSpriteByName("loading", param1, "minimal", (byte) -74);
          FridgeDoorArtworkAndPackedState.field_a = BagpipeSpecial.loadFirstIndexedSpriteByName(param1, -1, "minimal", "fridgedoor2d");
          ColorGradientOperator.field_p = BagpipeSpecial.loadFirstIndexedSpriteByName(param1, -1, "minimal", "fridge_left");
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "qha.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private ArchiveLoadingProgress() throws Throwable {
        throw new Error();
    }

    final boolean pollArchiveLoadingSteps(byte param0) {
        ArchiveLoadingStep var2;
        int var3;
        ArchiveLoadingStep var4;
        var3 = BachelorFridge.field_y;
        while (this.field_g > this.field_a) {
          var4 = this.field_f[this.field_a];
          var2 = var4;
          if (!var4.field_e.ensureIndexLoaded(0)) {
            this.updateDisplayedLoadProgress(var4, -1, 0);
            return false;
          }
          if (var4.field_d >= 0 &&
            !var4.field_e.tryLoadGroup(var4.field_d, -734)) {
            this.updateDisplayedLoadProgress(var2, -1, var4.field_e.getGroupLoadPercent(var4.field_d, (byte) -87));
            return false;
          }
          if (null != var4.field_f &&
            !var4.field_e.tryLoadGroupByName(var4.field_f, 20637)) {
            this.updateDisplayedLoadProgress(var2, -1, var4.field_e.getGroupLoadPercentByName(0, var4.field_f));
            return false;
          }
          if (var4.field_d < 0 &&
            var4.field_f == null &&
            var4.field_b != null &&
            !var4.field_e.tryLoadAllGroups((byte) 111)) {
            this.updateDisplayedLoadProgress(var2, -1, var4.field_e.getLoadPercent(true));
            return false;
          }
          this.field_a = this.field_a + 1;
        }
        if (param0 == 49) {
          return true;
        }
        field_h = (String) null;
        return true;
    }

    static {
        field_h = "Create your own free Jagex account";
    }
}
