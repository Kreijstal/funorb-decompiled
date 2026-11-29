/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveLoadingProgress {
    private int field_i;
    String field_e;
    static boolean field_d;
    static char field_h;
    private ArchiveLoadStep[] field_f;
    private int field_a;
    float field_g;
    private int field_c;
    static RgbSprite field_b;

    final void addNamedArchiveGroup(boolean param0, String param1, String param2, ResourceArchive param3, String param4) {
        try {
          if (param0) {
            this.field_a = 77;
          }
          this.addArchiveLoadStep(param4, param2, -1, -7057, param3, param1);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ad.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    private final void updateDisplayedLoadProgress(ArchiveLoadStep param0, boolean param1, int param2) {
        float var4_float = 0.0f;
        RuntimeException var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_float = (float)param2 / 100.0f + (float)(1 + this.field_c);
          this.field_g = var4_float * (float)this.field_a / (float)(1 + this.field_i);
          if (!param1) {
            return;
          }
          if (param2 == 0) {
            this.field_e = param0.field_a;
            return;
          }
          this.field_e = param0.field_c + " - " + param2 + "%";
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("ad.B(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 >= -2) {
          ArchiveLoadingProgress.clearStaticReferences((byte) -25);
        }
    }

    final void addWholeArchive(byte param0, ResourceArchive param1, String param2, String param3) {
        try {
          this.addArchiveLoadStep((String) null, param3, -1, param0 ^ 7061, param1, param2);
          if (param0 != -6) {
            String var6 = (String) null;
            this.addArchiveLoadStep((String) null, (String) null, -81, 87, (ResourceArchive) null, (String) null);
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ad.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    private final void addArchiveLoadStep(String param0, String param1, int param2, int param3, ResourceArchive param4, String param5) {
        ArchiveLoadStep[] var9 = null;
        ArchiveLoadStep var8 = null;
        ArchiveLoadStep var10 = null;
        int fieldTemp$0 = 0;
        try {
          if (this.field_f.length <= this.field_i) {
            var9 = new ArchiveLoadStep[2 * this.field_i];
            ArchiveLoadStep[] var7 = var9;
            ArrayBlockSupport.copyObjectRange(this.field_f, 0, var9, 0, this.field_i);
            this.field_f = var9;
          }
          var8 = new ArchiveLoadStep();
          var10 = var8;
          ArchiveLoadStep var7_ref = var10;
          var10.field_a = param5;
          var10.field_b = param0;
          var10.field_f = param2;
          if (param3 != -7057) {
            this.field_g = -0.6586758494377136f;
          }
          var10.field_e = param4;
          var10.field_c = param1;
          fieldTemp$0 = this.field_i;
          this.field_i = this.field_i + 1;
          this.field_f[fieldTemp$0] = var8;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ad.E(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean pollRequiredArchives(int param0) {
        ArchiveLoadStep var2;
        int var3;
        ArchiveLoadStep var4;
        var3 = Confined.field_J ? 1 : 0;
        while (this.field_c < this.field_i) {
          var4 = this.field_f[this.field_c];
          var2 = var4;
          if (!var4.field_e.ensureIndexLoaded(param0 + 1)) {
            this.updateDisplayedLoadProgress(var4, true, 0);
            return false;
          }
          if (var4.field_f >= 0 &&
            !var4.field_e.tryLoadGroup(var4.field_f, 0)) {
            this.updateDisplayedLoadProgress(var2, true, var4.field_e.getGroupLoadPercent(var4.field_f, -72));
            return false;
          }
          if (var4.field_b != null &&
            !var4.field_e.tryLoadGroupByName(var4.field_b, ~param0)) {
            this.updateDisplayedLoadProgress(var2, true, var4.field_e.getGroupLoadPercentByName(-8087, var4.field_b));
            return false;
          }
          if (var4.field_f < 0 &&
            var4.field_b == null &&
            var4.field_c != null &&
            !var4.field_e.tryLoadAllGroups(25057)) {
            this.updateDisplayedLoadProgress(var2, true, var4.field_e.getArchiveLoadPercent(param0 - 123));
            return false;
          }
          this.field_c = this.field_c + 1;
        }
        if (param0 != -1) {
          return false;
        }
        return true;
    }

    ArchiveLoadingProgress(int param0) {
        this.field_f = new ArchiveLoadStep[16];
        this.field_a = param0;
    }

    static {
        field_d = false;
    }
}
