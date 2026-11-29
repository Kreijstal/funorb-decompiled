/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class WeightedLruCache {
    private IterableNodeHashTable field_b;
    private int field_g;
    private SecondaryNodeDeque field_c;
    static String field_e;
    private int field_d;
    static int field_f;
    static volatile boolean field_a;

    final void put(Object param0, byte param1, long param2) {
        try {
          this.putWeighted(1, param2, param0, -127);
          if (param1 != -122) {
            field_a = true;
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ag.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final void putWeighted(int param0, long param1, Object param2, int param3) {
        WeightedCacheEntry var6 = null;
        StrongCacheEntry var7 = null;
        int var8 = fleas.field_A ? 1 : 0;
        try {
          if (param0 > this.field_g) {
            throw new IllegalStateException();
          }
          this.removeByKey(param1, (byte) 94);
          this.field_d = this.field_d - param0;
          while (this.field_d < 0) {
            var6 = (WeightedCacheEntry) (this.field_c.removeFirst(-27593));
            this.removeEntry(var6, 28);
          }
          int var6_int = -125 % ((48 - param3) / 46);
          var7 = new StrongCacheEntry(param2, param0);
          this.field_b.put(param1, var7, (byte) 43);
          this.field_c.addLast(-99, var7);
          ((WeightedCacheEntry) ((Object) var7)).field_j = 0L;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ag.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    private final void removeByKey(long param0, byte param1) {
        if (param1 != 94) {
          return;
        }
        WeightedCacheEntry var4 = (WeightedCacheEntry) (this.field_b.get(true, param0));
        this.removeEntry(var4, 13);
    }

    private WeightedLruCache() throws Throwable {
        throw new Error();
    }

    final static ResourceArchive openCachedResourceArchive(boolean param0, int param1, boolean param2, int param3, boolean param4, int param5) {
        try {
          Object var6 = null;
          Object var7 = null;
          CachedArchiveSource var8 = null;
          ResourceArchive stackIn_15_0 = null;
          Throwable decompiledCaughtException = null;
          try {
            var6 = null;
            var7 = null;
            if (null != PasswordTextPainter.field_x.field_q) {
              MouseInputHandler.field_c = new BufferedRandomAccessFile(PasswordTextPainter.field_x.field_q, 5200, 0);
              PasswordTextPainter.field_x.field_q = null;
              var6 = new SectorCacheStore(255, MouseInputHandler.field_c, new BufferedRandomAccessFile(PasswordTextPainter.field_x.field_t, 12000, 0), 2097152);
            }
            if (MouseInputHandler.field_c != null) {
              if (StartupScreenState.field_c == null) {
                StartupScreenState.field_c = new BufferedRandomAccessFile[PasswordTextPainter.field_x.field_l.length];
              }
              if (StartupScreenState.field_c[param1] == null) {
                StartupScreenState.field_c[param1] = new BufferedRandomAccessFile(PasswordTextPainter.field_x.field_l[param1], 12000, 0);
                PasswordTextPainter.field_x.field_l[param1] = null;
              }
              var7 = new SectorCacheStore(param1, MouseInputHandler.field_c, StartupScreenState.field_c[param1], 2097152);
            }
            if (param5 != 1) {
              WeightedLruCache.resetStaticState(7);
            }
            var8 = ByteArrayPoolSupport.field_e.getOrCreateArchiveSource(28742, param2, (SectorCacheStore) (var7), (SectorCacheStore) (var6), param1);
            if (param0) {
              var8.prefetchAllGroups(param5 - 78);
            }
            stackIn_15_0 = new ResourceArchive(var8, param4, param3);
            return stackIn_15_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (IOException) (Object) decompiledCaughtException;
            throw new RuntimeException(((IOException) (var6)).toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final Object get(byte param0, long param1) {
        StrongCacheEntry var7 = null;
        WeightedCacheEntry var8 = (WeightedCacheEntry) (this.field_b.get(true, param1));
        int var5 = 60 / ((-15 - param0) / 34);
        if (var8 == null) {
          return null;
        }
        Object var6 = var8.getValue(5);
        if (var6 != null) {
          if (!var8.isSoftReference((byte) -52)) {
            this.field_c.addLast(-123, var8);
            var8.field_j = 0L;
          } else {
            var7 = new StrongCacheEntry(var6, var8.field_r);
            this.field_b.put(var8.field_c, var7, (byte) 43);
            this.field_c.addLast(-36, var7);
            ((WeightedCacheEntry) ((Object) var7)).field_j = 0L;
            var8.unlink(-1);
            var8.unlinkSecondary(90);
          }
          return var6;
        }
        var8.unlink(-1);
        var8.unlinkSecondary(30);
        this.field_d = this.field_d + var8.field_r;
        return null;
    }

    public static void resetStaticState(int param0) {
        if (param0 != 0) {
          field_f = 5;
          field_e = null;
          return;
        }
        field_e = null;
    }

    private final void removeEntry(WeightedCacheEntry param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != null) {
            param0.unlink(-1);
            param0.unlinkSecondary(-118);
            this.field_d = this.field_d + param0.field_r;
          }
          if (param1 > 3) {
            return;
          }
          field_e = (String) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("ag.A(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_f = 0;
        field_a = false;
    }
}
