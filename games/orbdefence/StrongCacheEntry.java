/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StrongCacheEntry extends WeightedCacheEntry {
    static int field_t;
    static int field_q;
    static int field_o;
    static NineSliceFrame field_v;
    static int field_x;
    static int field_r;
    static String field_u;
    static RgbSprite field_w;
    static String field_s;
    private Object field_p;

    StrongCacheEntry(Object param0, int param1) {
        super(param1);
        try {
          this.field_p = param0;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "lc.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final boolean isSoftReference(int param0) {
        if (param0 != 9) {
          return false;
        }
        return false;
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_s = null;
        field_w = null;
        field_u = null;
        field_v = null;
        int var1 = -51 % ((7 - param0) / 56);
    }

    final Object getValue(int param0) {
        if (param0 != 0) {
          return (Object) null;
        }
        return this.field_p;
    }

    static {
        field_x = 0;
        field_u = "LEVEL SELECT";
        field_r = 0;
        field_s = "Accept";
    }
}
