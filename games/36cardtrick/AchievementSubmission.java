/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementSubmission extends IntrusiveNode {
    int field_i;
    static int field_k;
    int field_h;
    static String field_o;
    static String field_g;
    int field_j;
    static long field_m;
    int field_n;
    int field_p;
    int field_l;

    public static void resetStaticState(byte param0) {
        field_o = null;
        field_g = null;
        if (param0 != -36) {
          field_m = -63L;
        }
    }

    final static String getSaveResultsLoginPrompt(boolean param0, byte param1, boolean param2, boolean param3) {
        int var4;
        var4 = 0;
        if (param0) {
          var4 += 4;
        }
        if (param3) {
          var4 += 2;
        }
        if (param1 > -86) {
          return (String) null;
        }
        if (param2) {
          var4++;
        }
        return DefaultTextWidgetRenderer.field_a[var4];
    }

    AchievementSubmission(int param0, int param1, int param2, int param3, int param4, int param5) {
        this.field_j = param2;
        this.field_n = param0;
        this.field_l = param1;
        this.field_i = param3;
        this.field_p = param4;
        this.field_h = param5;
    }

    static {
        field_g = "You have 1 unread message!";
        field_m = 0L;
        field_o = "Loading music";
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static String getSaveResultsLoginPromptWithIntGuard(boolean param0, int param1, boolean param2, boolean param3) {
        int var4;
        var4 = 0;
        if (param0) {
          var4 += 4;
        }
        if (param3) {
          var4 += 2;
        }
        if (param1 > -86) {
          return (String) null;
        }
        if (param2) {
          var4++;
        }
        return DefaultTextWidgetRenderer.field_a[var4];
    }
}
