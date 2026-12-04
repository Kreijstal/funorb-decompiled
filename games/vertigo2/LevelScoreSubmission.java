/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelScoreSubmission extends IntrusiveNode {
    int field_s;
    int field_q;
    int field_o;
    int field_r;
    static UiPanel field_t;
    int field_u;
    int field_n;
    static int[] field_p;

    public static void clearStaticReferences(boolean param0) {
        field_t = null;
        if (param0) {
          return;
        }
        field_p = null;
    }

    LevelScoreSubmission(int param0, int param1, int param2, int param3, int param4, int param5) {
        this.field_q = param1;
        this.field_r = param4;
        this.field_o = param3;
        this.field_u = param0;
        this.field_n = param5;
        this.field_s = param2;
    }

    static {
    }
}
