/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class CacheReference extends DualLinkNode {
    int field_p;
    static ConnectionStage field_o;
    static volatile int field_n;

    public static void resetStaticState(int param0) {
        if (param0 != 0) {
          field_n = 38;
          field_o = null;
          return;
        }
        field_o = null;
    }

    abstract Object getCachedValue(byte param0);

    CacheReference(int param0) {
        this.field_p = param0;
    }

    abstract boolean isSoftReference(int param0);

    static {
        field_n = 0;
        field_o = new ConnectionStage();
    }
}
