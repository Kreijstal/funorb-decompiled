/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingGameProgressWrite extends IntrusiveNode {
    static ProgressDialog field_f;
    static int field_g;
    int field_e;
    int field_m;
    static boolean field_j;
    int field_l;
    int field_i;
    static TrackerModulePlayer field_h;
    int field_n;
    int field_k;

    public static void clearStaticReferences(boolean param0) {
        field_f = null;
        if (param0) {
          PendingGameProgressWrite.clearStaticReferences(true);
          field_h = null;
          return;
        }
        field_h = null;
    }

    final static Sprite[] createBeveledSinglePixelFrame(int param0, int param1, int param2, boolean param3) {
        if (param3) {
          return AchievementNotificationEntry.createBeveledNineSlice((byte) 67, 1, param1, param0, param2);
        }
        PendingGameProgressWrite.clearStaticReferences(false);
        return AchievementNotificationEntry.createBeveledNineSlice((byte) 67, 1, param1, param0, param2);
    }

    PendingGameProgressWrite(int param0, int param1, int param2, int param3, int param4, int param5) {
        this.field_k = param5;
        this.field_l = param2;
        this.field_m = param0;
        this.field_n = param1;
        this.field_i = param3;
        this.field_e = param4;
    }

    static {
        field_g = 0;
    }
}
