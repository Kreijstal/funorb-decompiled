/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingRankingRequest extends IntrusiveNode {
    static int field_k;
    int field_n;
    static java.math.BigInteger field_o;
    int field_q;
    static Sprite field_m;
    static int field_p;
    static String field_l;

    public static void clearStaticReferences(int param0) {
        if (param0 != 540) {
          return;
        }
        field_o = null;
        field_m = null;
        field_l = null;
    }

    final static int roundUpPowerOfTwo(int param0, int param1) {
        if (param0 == 7527) {
          param1--;
          param1 = param1 | param1 >>> 1;
          param1 = param1 | param1 >>> 2;
          param1 = param1 | param1 >>> 4;
          param1 = param1 | param1 >>> 8;
          param1 = param1 | param1 >>> 16;
          return param1 + 1;
        }
        PendingRankingRequest.roundUpPowerOfTwo(-49, 96);
        param1--;
        param1 = param1 | param1 >>> 1;
        param1 = param1 | param1 >>> 2;
        param1 = param1 | param1 >>> 4;
        param1 = param1 | param1 >>> 8;
        param1 = param1 | param1 >>> 16;
        return param1 + 1;
    }

    private PendingRankingRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_o = new java.math.BigInteger("65537");
        field_m = new Sprite(540, 140);
        field_p = 0;
        field_l = "Passwords must be between 5 and 20 letters and numbers";
    }
}
