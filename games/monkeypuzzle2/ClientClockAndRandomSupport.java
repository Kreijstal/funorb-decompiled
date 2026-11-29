/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ClientClockAndRandomSupport {
    private static long field_a;
    static BitmapFont field_c;
    static String field_b;

    final synchronized static long correctedCurrentTimeMillis(int param0) {
        if (param0 != 0) {
          return -11L;
        }
        long var1 = System.currentTimeMillis();
        if (field_a <= var1) {
          field_a = var1;
          return var1 + EmailQueryState.field_b;
        }
        EmailQueryState.field_b = EmailQueryState.field_b + (-var1 + field_a);
        field_a = var1;
        return var1 + EmailQueryState.field_b;
    }

    final static int getNoticeContentWidth(int param0) {
        if (param0 != 1) {
          return -78;
        }
        return -ArchiveShutdownAndResponseSupport.field_g + EmailAvailabilityQuery.field_b;
    }

    final static int nextBoundedRandomInt(byte param0, int param1) {
        int var2 = -52 % ((-34 - param0) / 53);
        return AccountCreationResultPanel.nextIntBelowBound((byte) 80, param1, LabeledCheckboxPainter.field_n);
    }

    final static void writeIntegerRecordUpdate(byte param0, PendingGameProgressWrite param1, int param2) {
        GamePacketBuffer var6 = null;
        int var5 = 0;
        try {
          var6 = SectorCacheStore.field_c;
          int var4 = 95 / ((param0 + 41) / 42);
          var6.writeCipheredByte(true, param2);
          var6.position = var6.position + 1;
          var5 = var6.position;
          var6.writeByte(1, -49152);
          var6.writeByte(param1.field_m, -49152);
          var6.writeByte(param1.field_n, -49152);
          var6.writeInt(-803539344, param1.field_l);
          var6.writeInt(-803539344, param1.field_i);
          var6.writeInt(-803539344, param1.field_e);
          var6.writeInt(-803539344, param1.field_k);
          var6.appendCrc32((byte) -47, var5);
          var6.backpatchByteLength(-var5 + var6.position, (byte) -116);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "pf.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 119 / ((61 - param0) / 54);
        field_b = null;
        field_c = null;
    }

    final static void recordMaximumHeapMegabytes(boolean param0) {
        try {
          Throwable decompiledCaughtException = null;
          java.lang.reflect.Method var1 = null;
          Exception var1_ref = null;
          Runtime var2 = null;
          Throwable var2_ref = null;
          Long var3 = null;
          Object[] var4 = null;
          if (!param0) {
            field_c = (BitmapFont) null;
          }
          try {
            var1 = Runtime.class.getMethod("maxMemory", new Class[]{});
            if (var1 != null) {
              try {
                var2 = Runtime.getRuntime();
                var4 = (Object[]) null;
                var3 = (Long) (var1.invoke((Object) (var2), (Object[]) null));
                VineDistanceConstraint.field_i = (int)(var3.longValue() / 1048576L) + 1;
                return;
              } catch (java.lang.Throwable decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var2_ref = decompiledCaughtException;
              }
            }
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var1_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_b = null;
    }
}
