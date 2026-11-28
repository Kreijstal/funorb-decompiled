/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class StrongCacheEntry extends CacheEntry {
    static Sprite field_r;
    static java.util.zip.CRC32 field_v;
    static int field_t;
    private Object field_s;
    static int field_u;

    public static void clearStaticReferences(byte param0) {
        if (param0 != 105) {
          return;
        }
        field_v = null;
        field_r = null;
    }

    final boolean isSoftReference(int param0) {
        if (param0 != 8) {
          return false;
        }
        return false;
    }

    StrongCacheEntry(Object param0, int param1) {
        super(param1);
        try {
          this.field_s = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "hc.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final Object getValue(byte param0) {
        int var2 = -64 / ((param0 - 21) / 49);
        return this.field_s;
    }

    static {
        field_t = 0;
        field_v = new java.util.zip.CRC32();
    }
}
