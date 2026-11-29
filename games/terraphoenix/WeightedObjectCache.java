/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedObjectCache {
    static BitmapFont field_e;
    static BitmapFont field_a;
    static int field_b;
    private SecondaryNodeDeque field_d;
    static String field_g;
    static int field_i;
    static MeshMaterial[] field_l;
    private IterableNodeHashTable field_c;
    static String field_k;
    static String field_f;
    private int field_h;
    private int field_j;

    public static void clearStaticReferences(int param0) {
        field_k = null;
        field_l = null;
        field_e = null;
        if (param0 == 1) {
          field_g = null;
          field_a = null;
          field_f = null;
          return;
        }
        WeightedObjectCache.clearStaticReferences(60);
        field_g = null;
        field_a = null;
        field_f = null;
    }

    final Object getCachedValue(long param0, int param1) {
        StrongCacheEntry var6 = null;
        WeightedCacheEntry var7 = (WeightedCacheEntry) (this.field_c.get(param0, (byte) -21));
        StrongCacheEntry var6Lifetime1;
        if (var7 == null) {
          return null;
        }
        Object var5 = var7.getCachedValue((byte) -125);
        if (var5 == null) {
          var7.unlink((byte) 12);
          var7.unlinkSecondary((byte) 13);
          this.field_h = this.field_h + var7.field_q;
          return null;
        }
        if (param1 == -24469) {
          if (!var7.isSoftReference(123)) {
            this.field_d.addLast(var7, (byte) -3);
            var7.secondaryKey = 0L;
          } else {
            var6 = new StrongCacheEntry(var5, var7.field_q);
            this.field_c.put(var6, (byte) -118, var7.key);
            this.field_d.addLast(var6, (byte) 17);
            ((WeightedCacheEntry) ((Object) var6)).secondaryKey = 0L;
            var7.unlink((byte) 12);
            var7.unlinkSecondary((byte) 13);
          }
          return var5;
        }
        this.field_h = -10;
        if (!var7.isSoftReference(123)) {
          this.field_d.addLast(var7, (byte) -3);
          var7.secondaryKey = 0L;
        } else {
          var6Lifetime1 = new StrongCacheEntry(var5, var7.field_q);
          this.field_c.put(var6Lifetime1, (byte) -118, var7.key);
          this.field_d.addLast(var6Lifetime1, (byte) 17);
          ((WeightedCacheEntry) ((Object) var6Lifetime1)).secondaryKey = 0L;
          var7.unlink((byte) 12);
          var7.unlinkSecondary((byte) 13);
        }
        return var5;
    }

    final void putUnitWeightValue(byte param0, Object param1, long param2) {
        try {
          this.putWeightedValue(param1, param2, 1, (byte) -107);
          if (param0 != -3) {
            this.getCachedValue(19L, 96);
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "qk.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    private final void removeCacheKey(byte param0, long param1) {
        WeightedCacheEntry var4 = (WeightedCacheEntry) (this.field_c.get(param1, (byte) -21));
        this.unlinkCacheEntryAndRestoreWeight(var4, 1);
        if (param0 >= -54) {
          WeightedObjectCache.clearStaticReferences(-85);
          return;
        }
    }

    private final void unlinkCacheEntryAndRestoreWeight(WeightedCacheEntry param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 1) {
            field_g = (String) null;
          }
          if (param0 == null) {
            return;
          }
          param0.unlink((byte) 12);
          param0.unlinkSecondary((byte) 13);
          this.field_h = this.field_h + param0.field_q;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("qk.E(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final static ClientException wrapException(Throwable cause, String context) {
        ClientException var2 = null;
        if (cause instanceof ClientException) {
          var2 = (ClientException) ((Object) cause);
          var2.context = var2.context + ' ' + context;
        } else {
          var2 = new ClientException(cause, context);
        }
        return var2;
    }

    private final void putWeightedValue(Object param0, long param1, int param2, byte param3) {
        WeightedCacheEntry var6 = null;
        StrongCacheEntry var6_ref = null;
        int var7 = Terraphoenix.field_V;
        try {
          if (param3 >= -97) {
            this.field_c = (IterableNodeHashTable) null;
          }
          if (this.field_j < param2) {
            throw new IllegalStateException();
          }
          this.removeCacheKey((byte) -102, param1);
          this.field_h = this.field_h - param2;
          while (this.field_h < 0) {
            var6 = (WeightedCacheEntry) (this.field_d.removeFirst(0));
            this.unlinkCacheEntryAndRestoreWeight(var6, 1);
          }
          var6_ref = new StrongCacheEntry(param0, param2);
          this.field_c.put(var6_ref, (byte) -50, param1);
          this.field_d.addLast(var6_ref, (byte) 78);
          ((WeightedCacheEntry) ((Object) var6_ref)).secondaryKey = 0L;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "qk.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    private WeightedObjectCache() throws Throwable {
        throw new Error();
    }

    static {
        field_b = -1;
        field_g = "Turret";
        field_f = "Connection timed out. Please try using a different server.";
        field_k = "Aim TQ: ";
    }
}
