/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StrongCacheValueEntry extends CacheValueEntry {
    private Object field_p;
    static boolean field_o;

    StrongCacheValueEntry(Object param0, int param1) {
        super(param1);
        try {
          this.field_p = param0;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "la.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final boolean isSoftReference(byte param0) {
        int var2 = 78 % ((param0 + 87) / 32);
        return false;
    }

    final static ClientException wrapClientException(Throwable param0, String param1) {
        ClientException var2 = null;
        if (param0 instanceof ClientException) {
          var2 = (ClientException) ((Object) param0);
          var2.field_c = var2.field_c + ' ' + param1;
        } else {
          var2 = new ClientException(param0, param1);
        }
        return var2;
    }

    final Object getValue(byte param0) {
        if (param0 != -78) {
          field_o = false;
          return this.field_p;
        }
        return this.field_p;
    }

    static {
    }
}
