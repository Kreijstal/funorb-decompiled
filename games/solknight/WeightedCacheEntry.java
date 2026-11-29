/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class WeightedCacheEntry extends DualLinkNode {
    static String field_m;
    int field_o;
    static volatile boolean field_n;

    final static boolean supportsAdaptiveCanvasSize(byte param0) {
        if (param0 > -65) {
          return false;
        }
        if (null == MusicPatch.field_l) {
          return false;
        }
        if (!MusicPatch.field_l.canUseAdaptiveSize((byte) -91)) {
          return false;
        }
        return true;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_m = null;
        if (param0 < 66) {
          WeightedCacheEntry.clearDeclaredStaticReferences(-38);
        }
    }

    abstract Object getValue(int param0);

    WeightedCacheEntry(int param0) {
        this.field_o = param0;
    }

    abstract boolean isSoftReference(int param0);

    static {
        field_n = false;
    }
}
