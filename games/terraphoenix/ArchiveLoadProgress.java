/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveLoadProgress {
    String field_e;
    private ArchiveLoadRequirement[] field_d;
    private int field_a;
    private int field_j;
    static QuickChatParameterType field_b;
    static String field_k;
    float field_c;
    private int field_i;
    static Sprite field_f;
    static Sprite[] field_l;
    static String field_g;
    static String[] field_h;

    private final void updateArchiveLoadingProgress(int param0, ArchiveLoadRequirement param1, int param2) {
        float var4_float = 0.0f;
        try {
          if (param2 < 105) {
            field_k = (String) null;
          }
          var4_float = (float)param0 / 100.0f + (float)(this.field_a + 1);
          if (param0 != 0) {
            this.field_e = param1.field_b + " - " + param0 + "%";
          } else {
            this.field_e = param1.field_c;
          }
          this.field_c = (float)this.field_j * var4_float / (float)(1 + this.field_i);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "wg.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final boolean pollArchiveRequirements(int param0) {
        int var3;
        ArchiveLoadRequirement var4;
        var3 = Terraphoenix.field_V;
        while (this.field_a < this.field_i) {
          var4 = this.field_d[this.field_a];
          if (!var4.field_a.ensureIndexLoaded(0)) {
            this.updateArchiveLoadingProgress(0, var4, param0 ^ 111);
            return false;
          }
          if (var4.field_e >= 0 &&
            !var4.field_a.tryLoadGroup(var4.field_e, 4)) {
            this.updateArchiveLoadingProgress(var4.field_a.getGroupLoadPercent((byte) 107, var4.field_e), var4, param0 ^ 127);
            return false;
          }
          if (var4.field_g != null &&
            !var4.field_a.tryLoadGroupByName(-3, var4.field_g)) {
            this.updateArchiveLoadingProgress(var4.field_a.getGroupLoadPercentByName(99, var4.field_g), var4, param0 + 107);
            return false;
          }
          if (0 > var4.field_e &&
            null == var4.field_g &&
            null != var4.field_b &&
            !var4.field_a.tryLoadAllGroups((byte) -128)) {
            this.updateArchiveLoadingProgress(var4.field_a.getArchiveLoadPercent((byte) 127), var4, param0 ^ 124);
            return false;
          }
          this.field_a = this.field_a + 1;
        }
        if (param0 != 0) {
          return false;
        }
        return true;
    }

    public static void clearStaticReferences(byte param0) {
        field_k = null;
        field_g = null;
        field_l = null;
        if (param0 != 113) {
          return;
        }
        field_b = null;
        field_f = null;
        field_h = null;
    }

    private ArchiveLoadProgress() throws Throwable {
        throw new Error();
    }

    static {
        field_k = "Left click to move to destination";
        field_b = new QuickChatParameterType(15, 0, 1, 0);
        field_g = "Select grenades";
    }
}
