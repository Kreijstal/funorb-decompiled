/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StrongWeightedCacheEntry extends WeightedCacheEntry {
    static DiskCacheWorker field_q;
    static MidiPcmStream field_p;
    static Sprite[] field_s;
    private Object field_r;

    final boolean isSoftReference(int param0) {
        if (param0 <= 123) {
          StrongWeightedCacheEntry.releaseStatics(-45);
          return false;
        }
        return false;
    }

    StrongWeightedCacheEntry(Object param0, int param1) {
        super(param1);
        try {
          this.field_r = param0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "oea.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final Object getCachedValue(int param0) {
        if (param0 != -19795) {
          return (Object) null;
        }
        return this.field_r;
    }

    public static void releaseStatics(int param0) {
        field_p = null;
        if (param0 != -8333) {
          field_s = (Sprite[]) null;
          field_s = null;
          field_q = null;
          return;
        }
        field_s = null;
        field_q = null;
    }

    static {
    }
}
