/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementSubmission extends IntrusiveNode {
    int field_m;
    static int[] field_k;
    static IntrusiveDeque field_i;
    int field_p;
    int field_l;
    int field_h;
    static int field_j;
    int field_n;
    int field_o;

    public static void clearAchievementSubmissionReferences(byte param0) {
        field_k = null;
        if (param0 <= 9) {
          AchievementSubmission.isAccountNameSeparator('3', 12);
          field_i = null;
          return;
        }
        field_i = null;
    }

    final static boolean isAccountNameSeparator(char param0, int param1) {
        if (param1 <= 79) {
          return false;
        }
        if (param0 == 160) {
          return true;
        }
        if (param0 == 32) {
          return true;
        }
        if (param0 == 95) {
          return true;
        }
        if (param0 != 45) {
          return false;
        }
        return true;
    }

    AchievementSubmission(int param0, int param1, int param2, int param3, int param4, int param5) {
        this.field_p = param3;
        this.field_m = param0;
        this.field_o = param2;
        this.field_l = param1;
        this.field_n = param4;
        this.field_h = param5;
    }

    static {
        field_k = new int[8192];
        field_i = new IntrusiveDeque();
        field_j = 250;
    }
}
