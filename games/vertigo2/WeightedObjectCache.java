/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedObjectCache {
    static String field_a;
    static BufferedSocket field_k;
    static java.awt.Frame field_j;
    private int field_c;
    static String field_b;
    private IterableNodeHashTable field_f;
    static int field_d;
    static String field_g;
    private SecondaryNodeDeque field_e;
    static boolean field_i;
    private int field_h;

    final Object getAndRefreshRecency(long param0, byte param1) {
        StrongCacheEntry var6 = null;
        WeightedCacheEntry var7 = (WeightedCacheEntry) (this.field_f.get(param0, (byte) 27));
        if (var7 == null) {
          return null;
        }
        if (param1 < 36) {
          return (Object) null;
        }
        Object var5 = var7.getCachedValue((byte) 121);
        if (var5 == null) {
          var7.unlink(2);
          var7.unlinkSecondary(-121);
          this.field_c = this.field_c + var7.field_C;
          return null;
        }
        if (!var7.isSoftReference(0)) {
          this.field_e.addFirst((byte) 118, var7);
          var7.secondaryKey = 0L;
        } else {
          var6 = new StrongCacheEntry(var5, var7.field_C);
          this.field_f.put(var7.key, var6, 120);
          this.field_e.addFirst((byte) 102, var6);
          ((WeightedCacheEntry) ((Object) var6)).secondaryKey = 0L;
          var7.unlink(2);
          var7.unlinkSecondary(-122);
        }
        return var5;
    }

    private final void removeCacheEntry(WeightedCacheEntry param0, int param1) {
        try {
          if (param0 != null) {
            param0.unlink(2);
            param0.unlinkSecondary(-115);
            this.field_c = this.field_c + param0.field_C;
          }
          int var3_int = 4 % ((param1 + 12) / 48);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "lo.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final void removeEntryByKey(long param0, byte param1) {
        WeightedCacheEntry var4 = (WeightedCacheEntry) (this.field_f.get(param0, (byte) 32));
        int var5 = 56 % ((2 - param1) / 33);
        this.removeCacheEntry(var4, 118);
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = -47 / ((param0 + 63) / 36);
        field_j = null;
        field_a = null;
        field_g = null;
        field_k = null;
        field_b = null;
    }

    private final void putWeightedValue(byte param0, int param1, Object param2, long param3) {
        WeightedCacheEntry var9 = null;
        StrongCacheEntry var6 = null;
        int var7 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param1 > this.field_h) {
            throw new IllegalStateException();
          }
          this.removeEntryByKey(param3, (byte) 126);
          this.field_c = this.field_c - param1;
          while (this.field_c < 0) {
            var9 = (WeightedCacheEntry) (this.field_e.removeLast(param0 ^ -66));
            this.removeCacheEntry(var9, 56);
          }
          if (param0 != 89) {
            Object var8 = (Object) null;
            this.putValue(101L, (Object) null, (byte) -113);
          }
          var6 = new StrongCacheEntry(param2, param1);
          this.field_f.put(param3, var6, param0 ^ 32);
          this.field_e.addFirst((byte) 35, var6);
          ((WeightedCacheEntry) ((Object) var6)).secondaryKey = 0L;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "lo.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final void putValue(long param0, Object param1, byte param2) {
        try {
          this.putWeightedValue((byte) 89, 1, param1, param0);
          if (param2 >= -25) {
            this.putWeightedValue((byte) 79, 30, (Object) null, 93L);
          }
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "lo.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void clearAccountFeatureFlags(int param0) {
        ServerReplyDispatcher.field_c = 0;
        if (param0 != 8537) {
          field_b = (String) null;
        }
    }

    WeightedObjectCache(int param0) {
        this(param0, param0);
    }

    private WeightedObjectCache(int param0, int param1) {
        int var3;
        this.field_e = new SecondaryNodeDeque();
        this.field_c = param0;
        this.field_h = param0;
        var3 = 1;
        while (true) {
          if (var3 + var3 >= param0) {
            this.field_f = new IterableNodeHashTable(var3);
            return;
          }
          if (var3 < param1) {
            var3 = var3 + var3;
            continue;
          }
          break;
        }
        this.field_f = new IterableNodeHashTable(var3);
        return;
    }

    static {
        field_a = "You do not have a suitable number of players for the current options.";
        field_g = "On";
        field_b = "Loading music";
    }
}
