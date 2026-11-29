/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementUpdateRequest extends IntrusiveNode {
    static String field_n;
    static int field_p;
    int field_m;
    int field_l;
    int field_j;
    static String field_k;
    int field_q;
    int field_i;
    static int field_h;
    int field_o;

    public static void resetStaticState(byte param0) {
        field_n = null;
        field_k = null;
        if (param0 != 29) {
          field_p = 89;
        }
    }

    AchievementUpdateRequest(int param0, int param1, int param2, int param3, int param4, int param5) {
        this.field_m = param3;
        this.field_j = param5;
        this.field_o = param0;
        this.field_i = param4;
        this.field_l = param1;
        this.field_q = param2;
    }

    static {
        field_n = "Save the game and exit debriefing";
        field_k = "Checking";
        field_h = 0;
    }
}
