/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class WeightedCacheEntry extends DualLinkNode {
    int field_k;
    static int field_l;
    private static String field_z;

    abstract boolean isSoftReference(int param0);

    abstract Object getValue(int param0);

    WeightedCacheEntry(int param0) {
        this.field_k = param0;
    }

    static {
        field_z = "pd.<init>(";
        field_l = -1;
    }
}
