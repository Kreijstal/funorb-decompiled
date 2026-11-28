/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StrongCacheEntry extends WeightedCacheEntry {
    static String[] field_r;
    private Object field_s;
    static String field_t;

    final boolean requiresStrongPromotion(byte param0) {
        if (param0 > -123) {
          this.requiresStrongPromotion((byte) -60);
          return false;
        }
        return false;
    }

    StrongCacheEntry(Object param0, int param1) {
        super(param1);
        try {
          this.field_s = param0;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "t.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_t = null;
        if (param0 != -32504) {
          field_r = (String[]) null;
          field_r = null;
          return;
        }
        field_r = null;
    }

    final Object getValue(int param0) {
        int var2 = 12 % ((-47 - param0) / 47);
        return this.field_s;
    }

    static {
    }
}
