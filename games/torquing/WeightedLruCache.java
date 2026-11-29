/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedLruCache {
    static int[] field_d;
    static String field_f;
    static int[] field_e;
    private SecondaryNodeDeque field_h;
    static String field_c;
    private IterableNodeHashTable field_a;
    private int field_b;
    private int field_g;

    final static int roundToInt(double param0, byte param1) {
        int var3 = 109 % ((-50 - param1) / 50);
        return (int)(0.5 + param0);
    }

    private final void removeEntry(CacheEntry param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != null) {
            param0.unlink(0);
            param0.unlinkSecondary(0);
            this.field_g = this.field_g + param0.field_t;
          }
          if (param1 > 51) {
            return;
          }
          this.field_h = (SecondaryNodeDeque) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("al.C(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_d = null;
        field_e = null;
        field_f = null;
        if (param0 != 20) {
          WeightedLruCache.clearStaticReferences((byte) -68);
        }
    }

    final void put(long param0, Object param1, byte param2) {
        try {
          if (param2 != 116) {
            WeightedLruCache.roundToInt(0.6495872916691957, (byte) 34);
          }
          this.putWeightedEntry(1, param0, param1, true);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "al.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    private final void putWeightedEntry(int param0, long param1, Object param2, boolean param3) {
        CacheEntry var6 = null;
        StrongCacheEntry var6_ref = null;
        int var7 = Torquing.field_u;
        try {
          if (this.field_b < param0) {
            throw new IllegalStateException();
          }
          this.removeByKey(param1, 18998);
          if (!param3) {
            WeightedLruCache.clearStaticReferences((byte) 76);
          }
          this.field_g = this.field_g - param0;
          while (0 > this.field_g) {
            var6 = (CacheEntry) (this.field_h.removeFirst(4));
            this.removeEntry(var6, 111);
          }
          var6_ref = new StrongCacheEntry(param2, param0);
          this.field_a.put(param1, (byte) 92, var6_ref);
          this.field_h.addLast(var6_ref, (byte) -60);
          ((CacheEntry) ((Object) var6_ref)).field_l = 0L;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "al.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    private final void removeByKey(long param0, int param1) {
        CacheEntry var4 = (CacheEntry) (this.field_a.get(param0, param1 - 19110));
        this.removeEntry(var4, 111);
        if (param1 == 18998) {
          return;
        }
        this.get(30, 43L);
    }

    final Object get(int param0, long param1) {
        CacheEntry var7 = (CacheEntry) (this.field_a.get(param1, 115));
        if (param0 > -122) {
          return (Object) null;
        }
        if (var7 == null) {
          return null;
        }
        Object var5 = var7.getValue(12);
        if (var5 == null) {
          var7.unlink(0);
          var7.unlinkSecondary(0);
          this.field_g = this.field_g + var7.field_t;
          return null;
        }
        if (!var7.isSoftReference((byte) 37)) {
          this.field_h.addLast(var7, (byte) -48);
          var7.field_l = 0L;
          return var5;
        }
        StrongCacheEntry var6 = new StrongCacheEntry(var5, var7.field_t);
        this.field_a.put(var7.key, (byte) 75, var6);
        this.field_h.addLast(var6, (byte) -66);
        ((CacheEntry) ((Object) var6)).field_l = 0L;
        var7.unlink(0);
        var7.unlinkSecondary(0);
        return var5;
    }

    private WeightedLruCache() throws Throwable {
        throw new Error();
    }

    static {
        field_f = "Secret achievement";
        field_d = new int[4];
        field_e = new int[32];
        int[] var0 = field_e;
        field_e[7] = 31;
        var0[0] = 31;
        field_c = "Exit fullscreen mode and quit";
    }
}
