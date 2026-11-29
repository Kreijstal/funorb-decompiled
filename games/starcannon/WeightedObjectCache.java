/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedObjectCache {
    private SecondaryNodeDeque field_e;
    static boolean field_g;
    private int field_f;
    private int field_c;
    static TrackerMusicPlayer field_a;
    private IterableNodeHashTable field_b;
    static int field_d;

    final static int getValidationReplyLength(boolean param0) {
        if (!param0) {
          return 73;
        }
        return 1;
    }

    final void put(Object param0, int param1, long param2) {
        try {
          this.putWeightedValue((byte) 121, param0, param2, param1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "gd.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final Object get(long param0, int param1) {
        StrongCacheEntry var7 = null;
        int var5 = -27 % ((param1 + 2) / 51);
        WeightedCacheEntry var8 = (WeightedCacheEntry) (this.field_b.get(param0, 1));
        if (var8 == null) {
          return null;
        }
        Object var6 = var8.getValue((byte) 100);
        if (var6 != null) {
          if (!var8.isSoftReference(1)) {
            this.field_e.addLast(var8, 25184);
            var8.field_j = 0L;
          } else {
            var7 = new StrongCacheEntry(var6, var8.field_p);
            this.field_b.put(var8.key, -1, var7);
            this.field_e.addLast(var7, 25184);
            ((WeightedCacheEntry) ((Object) var7)).field_j = 0L;
            var8.unlink(4);
            var8.unlinkSecondary(-6242);
          }
          return var6;
        }
        var8.unlink(4);
        var8.unlinkSecondary(-6242);
        this.field_f = this.field_f + var8.field_p;
        return null;
    }

    final static void persistSessionSeedBytes(int param0) {
        try {
          Exception var1 = null;
          Throwable decompiledCaughtException = null;
          if (null != CanvasAndAudioSetup.field_c) {
            try {
              CanvasAndAudioSetup.field_c.seek(0L, 0);
              CanvasAndAudioSetup.field_c.write(RichTextLayout.field_p.position, 24, false, RichTextLayout.field_p.payload);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var1 = (Exception) (Object) decompiledCaughtException;
              RichTextLayout.field_p.position = RichTextLayout.field_p.position + param0;
              return;
            }
          }
          RichTextLayout.field_p.position = RichTextLayout.field_p.position + param0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void putWeightedValue(byte param0, Object param1, long param2, int param3) {
        WeightedCacheEntry var6 = null;
        StrongCacheEntry var6_ref = null;
        int var7 = StarCannon.field_A;
        try {
          if (this.field_c < param3) {
            throw new IllegalStateException();
          }
          this.removeByKey(param2, -31649);
          if (param0 < 113) {
            this.field_c = 73;
          }
          this.field_f = this.field_f - param3;
          while (this.field_f < 0) {
            var6 = (WeightedCacheEntry) (this.field_e.removeFirst(-57));
            this.removeEntry((byte) 23, var6);
          }
          var6_ref = new StrongCacheEntry(param1, param3);
          this.field_b.put(param2, -1, var6_ref);
          this.field_e.addLast(var6_ref, 25184);
          ((WeightedCacheEntry) ((Object) var6_ref)).field_j = 0L;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "gd.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    private WeightedObjectCache() throws Throwable {
        throw new Error();
    }

    private final void removeByKey(long param0, int param1) {
        WeightedCacheEntry var4 = (WeightedCacheEntry) (this.field_b.get(param0, 1));
        if (param1 == -31649) {
          this.removeEntry((byte) 23, var4);
          return;
        }
        WeightedObjectCache.getValidationReplyLength(false);
        this.removeEntry((byte) 23, var4);
    }

    private final void removeEntry(byte param0, WeightedCacheEntry param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 23) {
            this.putWeightedValue((byte) 101, (Object) null, -29L, -99);
          }
          if (param1 == null) {
            return;
          }
          param1.unlink(param0 - 19);
          param1.unlinkSecondary(-6242);
          this.field_f = this.field_f + param1.field_p;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("gd.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 <= 82) {
          WeightedObjectCache.persistSessionSeedBytes(87);
        }
    }

    static {
        field_g = true;
    }
}
