/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AchievementSubmissionQueueSupport extends IntrusiveNode {
    int field_i;
    int field_j;
    static IntrusiveDeque field_h;

    final static int countCharacterOccurrences(int param0, char param1, CharSequence param2) {
        int var5 = 0;
        int var3_int = 0;
        int var4 = 0;
        int var6 = 0;
        int stackIn_9_0 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var6 = SolKnight.field_L ? 1 : 0;
        try {
          var3_int = 0;
          var4 = param2.length();
          for (var5 = param0; var4 > var5; var5++) {
            if (param2.charAt(var5) == param1) {
              var3_int++;
            }
          }
          stackIn_9_0 = var3_int;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("m.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 != 0) {
          return;
        }
        field_h = null;
    }

    private AchievementSubmissionQueueSupport() throws Throwable {
        throw new Error();
    }

    final static Asteroid createTrackedPlayfieldObject(int param0, int param1, int param2, byte param3, int param4, int param5) {
        Asteroid var6 = null;
        Asteroid var6Lifetime1;
        if (param3 == -6) {
          var6 = new Asteroid(param0, param2, param1, param5, param4);
          ValidationStatusWidget.registerPlayfieldObject((byte) 32, var6);
          return var6;
        }
        field_h = (IntrusiveDeque) null;
        var6Lifetime1 = new Asteroid(param0, param2, param1, param5, param4);
        ValidationStatusWidget.registerPlayfieldObject((byte) 32, var6Lifetime1);
        return var6Lifetime1;
    }

    final static void closeArchiveAndCacheServices(boolean param0) {
        try {
          int var1_int = 0;
          Throwable decompiledCaughtException = null;
          IOException var1 = null;
          RuntimeException var1_ref = null;
          IOException var2 = null;
          int var3 = 0;
          var3 = SolKnight.field_L ? 1 : 0;
          try {
            if (UsernameLoginCredentials.field_c != null) {
              UsernameLoginCredentials.field_c.close((byte) 92);
            }
            if (param0) {
              return;
            }
            if (ArchiveDiskAndBenefitsResources.field_d != null) {
              ArchiveDiskAndBenefitsResources.field_d.shutdown(5);
            }
            if (null != MenuAndCacheResources.field_c) {
              try {
                MenuAndCacheResources.field_c.close(false);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var1 = (IOException) (Object) decompiledCaughtException;
              }
            }
            if (StrongCacheEntry.field_p == null) {
              return;
            }
            for (var1_int = 0; StrongCacheEntry.field_p.length > var1_int; var1_int++) {
              if (null != StrongCacheEntry.field_p[var1_int]) {
                try {
                  StrongCacheEntry.field_p[var1_int].close(false);
                } catch (java.io.IOException decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var2 = (IOException) (Object) decompiledCaughtException;
                }
              }
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1_ref = (RuntimeException) (Object) decompiledCaughtException;
            throw MusicPatch.wrapClientException((Throwable) ((Object) var1_ref), "m.C(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_h = new IntrusiveDeque();
    }
}
