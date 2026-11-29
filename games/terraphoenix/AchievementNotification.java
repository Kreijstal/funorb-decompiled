/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementNotification extends IntrusiveNode {
    static String field_j;
    static ScoreSubmission field_q;
    static Sprite field_l;
    int field_n;
    static String field_k;
    static int field_h;
    static String field_m;
    static int field_i;
    static IntrusiveDeque field_p;
    static Sprite field_o;

    public static void clearStaticReferences(byte param0) {
        field_p = null;
        field_j = null;
        field_l = null;
        field_k = null;
        field_q = null;
        if (param0 > 79) {
          field_o = null;
          field_m = null;
          return;
        }
    }

    AchievementNotification(int param0) {
        this.field_n = param0;
    }

    static {
        field_j = "Updates will sent to the email address you've given";
        field_m = "Back to Mission Selection";
        field_k = "Player";
        field_p = new IntrusiveDeque();
    }
}
