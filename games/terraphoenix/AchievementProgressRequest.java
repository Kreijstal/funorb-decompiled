/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementProgressRequest extends IntrusiveNode {
    int field_m;
    boolean field_k;
    int[] field_l;
    static boolean field_h;
    static int field_j;
    static boolean field_i;
    private static String field_z;

    final static jh a(boolean param0, int param1) {
        jh var2 = null;
        jh var2Lifetime1;
        if (!param0) {
          var2 = new jh();
          qc.field_a.addFirst(var2, -16611);
          SoundCache.a(0, param1);
          return var2;
        }
        AchievementProgressRequest.a(false, -126);
        var2Lifetime1 = new jh();
        qc.field_a.addFirst(var2Lifetime1, -16611);
        SoundCache.a(0, param1);
        return var2Lifetime1;
    }

    AchievementProgressRequest() {
        this.field_k = false;
    }

    static {
        field_z = "ok.A(";
        field_h = false;
    }
}
