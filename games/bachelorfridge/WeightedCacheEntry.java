/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class WeightedCacheEntry extends DualLinkNode {
    static String field_o;
    int field_n;

    public static void releaseStatics(boolean param0) {
        if (param0) {
          field_o = (String) null;
          field_o = null;
          return;
        }
        field_o = null;
    }

    abstract Object getCachedValue(int param0);

    final static int roundUpPowerOfTwo(int param0, int param1) {
        param1--;
        param1 = param1 | param1 >>> 1;
        param1 = param1 | param1 >>> 2;
        if (param0 <= -48) {
          param1 = param1 | param1 >>> 4;
          param1 = param1 | param1 >>> 8;
          param1 = param1 | param1 >>> 16;
          return param1 + 1;
        }
        field_o = (String) null;
        param1 = param1 | param1 >>> 4;
        param1 = param1 | param1 >>> 8;
        param1 = param1 | param1 >>> 16;
        return param1 + 1;
    }

    abstract boolean isSoftReference(int param0);

    WeightedCacheEntry(int param0) {
        this.field_n = param0;
    }

    static {
        field_o = "End Game";
    }
}
