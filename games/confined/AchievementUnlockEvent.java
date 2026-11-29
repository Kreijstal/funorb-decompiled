/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementUnlockEvent extends IntrusiveNode {
    static String field_m;
    static String field_o;
    static int[] field_n;
    static java.math.BigInteger field_r;
    int field_s;
    static int[] field_p;
    static PcmSample field_q;

    final static int highestOneBit(int param0, int param1) {
        int var2 = param1 >>> 1;
        var2 = var2 | var2 >>> 1;
        var2 = var2 | var2 >>> 2;
        if (param0 == -484803804) {
          var2 = var2 | var2 >>> 4;
          var2 = var2 | var2 >>> 8;
          var2 = var2 | var2 >>> 16;
          return param1 & ~var2;
        }
        AchievementUnlockEvent.clearStaticReferences(91);
        var2 = var2 | var2 >>> 4;
        var2 = var2 | var2 >>> 8;
        var2 = var2 | var2 >>> 16;
        return param1 & ~var2;
    }

    public static void clearStaticReferences(int param0) {
        field_o = null;
        field_m = null;
        if (param0 != -22861) {
          return;
        }
        field_p = null;
        field_n = null;
        field_q = null;
        field_r = null;
    }

    AchievementUnlockEvent(int param0) {
        this.field_s = param0;
    }

    static {
        field_m = "Not yet achieved";
        field_o = "Player";
        field_r = new java.math.BigInteger("65537");
    }
}
