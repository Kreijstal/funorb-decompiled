/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedObjectCache {
    private int field_e;
    static int field_g;
    static boolean field_a;
    private IterableDualLinkDeque field_b;
    static Sprite[] field_f;
    private IterableNodeHashTable field_d;
    static int[][] field_h;
    private int field_c;

    WeightedObjectCache(int param0) {
        this(param0, param0);
    }

    private final void unlinkEntryAndRestoreCapacity(int param0, WeightedCacheEntry param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != null) {
            param1.unlink(false);
            param1.unlinkSecondary(param0 + 29063);
            this.field_e = this.field_e + param1.field_n;
          }
          if (param0 == -29063) {
            return;
          }
          field_h = (int[][]) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("pha.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static java.awt.Canvas getActiveGameCanvas(int param0) {
        int var1 = -20 % ((56 - param0) / 46);
        return GameOptionValueList.field_c != null ? (java.awt.Canvas) ((Object) GameOptionValueList.field_c) : TBomberAnimation.field_y;
    }

    private final void removeCachedValue(byte param0, long param1) {
        if (param0 != -76) {
          return;
        }
        WeightedCacheEntry var4 = (WeightedCacheEntry) (this.field_d.get(param1, (byte) -122));
        this.unlinkEntryAndRestoreCapacity(-29063, var4);
    }

    final void putCachedValue(long param0, int param1, Object param2) {
        try {
          this.insertWeightedEntry(126, param1, param0, param2);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "pha.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final Object getCachedValue(int param0, long param1) {
        StrongWeightedCacheEntry var7 = null;
        int var4 = 78 % ((30 - param0) / 60);
        WeightedCacheEntry var5 = (WeightedCacheEntry) (this.field_d.get(param1, (byte) -119));
        if (var5 == null) {
          return null;
        }
        Object var6 = var5.getCachedValue(-19795);
        if (var6 != null) {
          if (!var5.isSoftReference(125)) {
            this.field_b.addLast(var5, (byte) -118);
            var5.secondaryKey = 0L;
          } else {
            var7 = new StrongWeightedCacheEntry(var6, var5.field_n);
            this.field_d.put(0, var5.key, var7);
            this.field_b.addLast(var7, (byte) -118);
            ((WeightedCacheEntry) ((Object) var7)).secondaryKey = 0L;
            var5.unlink(false);
            var5.unlinkSecondary(0);
          }
          return var6;
        }
        var5.unlink(false);
        var5.unlinkSecondary(0);
        this.field_e = this.field_e + var5.field_n;
        return null;
    }

    private final void insertWeightedEntry(int param0, int param1, long param2, Object param3) {
        WeightedCacheEntry var7 = null;
        StrongWeightedCacheEntry var7_ref = null;
        int var8 = BachelorFridge.field_y;
        try {
          if (this.field_c < param1) {
            throw new IllegalStateException();
          }
          this.removeCachedValue((byte) -76, param2);
          this.field_e = this.field_e - param1;
          int var6_int = 10 / ((-23 - param0) / 35);
          while (0 > this.field_e) {
            var7 = (WeightedCacheEntry) (this.field_b.removeFirst(24383));
            this.unlinkEntryAndRestoreCapacity(-29063, var7);
          }
          var7_ref = new StrongWeightedCacheEntry(param3, param1);
          this.field_d.put(0, param2, var7_ref);
          this.field_b.addLast(var7_ref, (byte) -118);
          ((WeightedCacheEntry) ((Object) var7_ref)).secondaryKey = 0L;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "pha.D(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(boolean param0) {
        field_f = null;
        field_h = (int[][]) null;
        if (!param0) {
          WeightedObjectCache.getActiveGameCanvas(-21);
        }
    }

    private WeightedObjectCache(int param0, int param1) {
        int var3;
        this.field_b = new IterableDualLinkDeque();
        this.field_c = param0;
        this.field_e = param0;
        var3 = 1;
        while (true) {
          if (var3 + var3 >= param0) {
            this.field_d = new IterableNodeHashTable(var3);
            return;
          }
          if (param1 > var3) {
            var3 = var3 + var3;
            continue;
          }
          break;
        }
        this.field_d = new IterableNodeHashTable(var3);
        return;
    }

    static {
        field_g = 0;
    }
}
