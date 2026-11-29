/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveLoadProgress {
    static int field_j;
    float field_c;
    private int field_e;
    static int field_b;
    private ArchiveLoadRequirement[] field_h;
    static SavedDataReadRequest field_f;
    static int[] field_d;
    private int field_i;
    String field_g;
    private int field_a;

    private final void updateDisplayedLoadProgress(ArchiveLoadRequirement param0, int param1, int param2) {
        float var4_float = 0.0f;
        RuntimeException var4 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_float = (float)param2 / (float)param1 + (float)(1 + this.field_e);
          this.field_c = (float)this.field_a * var4_float / (float)(1 + this.field_i);
          if (param2 != 0) {
            this.field_g = param0.field_l + " - " + param2 + "%";
            return;
          }
          this.field_g = param0.field_m;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("dm.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 20583) {
          ArchiveLoadProgress.clearStaticReferences(-62);
          field_f = null;
          field_d = null;
          return;
        }
        field_f = null;
        field_d = null;
    }

    final boolean pollArchiveRequirements(boolean param0) {
        ArchiveLoadRequirement var2;
        int var3;
        ArchiveLoadRequirement var4;
        var3 = MinerDisturbance.field_ab;
        if (!param0) {
          return true;
        }
        while (this.field_e < this.field_i) {
          var4 = this.field_h[this.field_e];
          var2 = var4;
          if (!var4.field_j.ensureIndexLoaded((byte) 102)) {
            this.updateDisplayedLoadProgress(var4, 100, 0);
            return false;
          }
          if (0 <= var4.field_d &&
            !var4.field_j.tryLoadGroup(var4.field_d, 0)) {
            this.updateDisplayedLoadProgress(var2, 100, var4.field_j.getGroupLoadPercent(var4.field_d, true));
            return false;
          }
          if (null != var4.field_g &&
            !var4.field_j.tryLoadGroupByName(false, var4.field_g)) {
            this.updateDisplayedLoadProgress(var2, 100, var4.field_j.getGroupLoadPercentByName(var4.field_g, -128));
            return false;
          }
          if (var4.field_d < 0 &&
            var4.field_g == null &&
            var4.field_l != null &&
            !var4.field_j.tryLoadAllGroups(-1)) {
            this.updateDisplayedLoadProgress(var2, 100, var4.field_j.getArchiveLoadPercent(-14858));
            return false;
          }
          this.field_e = this.field_e + 1;
        }
        return true;
    }

    private ArchiveLoadProgress() throws Throwable {
        throw new Error();
    }

    static {
        field_j = -1;
        field_b = 0;
        field_d = new int[8192];
        field_f = null;
    }
}
