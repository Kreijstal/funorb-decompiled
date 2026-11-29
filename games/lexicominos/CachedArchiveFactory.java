/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class CachedArchiveFactory {
    static int field_c;
    static String field_a;
    static IntrusiveDeque field_b;

    final static int pollAccountCreation(int param0, String param1, String param2, String param3, boolean param4, int param5, int param6) {
        AccountRequestValue var7 = null;
        RuntimeException var7_ref = null;
        AccountRequestValue var8 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var7 = new AccountRequestValue(param1);
          var8 = new AccountRequestValue(param3);
          if (param5 < 88) {
            CachedArchiveFactory.clearStaticReferences(40);
          }
          stackIn_3_0 = SocialContactEntry.pollAccountRequest(param6, param0, var8, -30762, var7, param2, param4);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_6_0 = var7_ref;
          stackIn_6_1 = new StringBuilder().append("il.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final static ResourceArchive createCachedResourceArchive(boolean param0, int param1, boolean param2, int param3, boolean param4, int param5) {
        try {
          Object var6 = null;
          Object var7 = null;
          CachedArchiveSource var8 = null;
          ResourceArchive stackIn_15_0 = null;
          Throwable decompiledCaughtException = null;
          try {
            var6 = null;
            var7 = null;
            if (ArchiveLoadStep.field_g.field_t != null) {
              MusicPatch.field_s = new BufferedRandomAccessFile(ArchiveLoadStep.field_g.field_t, 5200, 0);
              ArchiveLoadStep.field_g.field_t = null;
              var6 = new SectorCacheStore(255, MusicPatch.field_s, new BufferedRandomAccessFile(ArchiveLoadStep.field_g.field_o, 12000, 0), 2097152);
            }
            if (null != MusicPatch.field_s) {
              if (IntegerDequeNode.field_i == null) {
                IntegerDequeNode.field_i = new BufferedRandomAccessFile[ArchiveLoadStep.field_g.field_c.length];
              }
              if (null == IntegerDequeNode.field_i[param3]) {
                IntegerDequeNode.field_i[param3] = new BufferedRandomAccessFile(ArchiveLoadStep.field_g.field_c[param3], 12000, 0);
                ArchiveLoadStep.field_g.field_c[param3] = null;
              }
              var7 = new SectorCacheStore(param3, MusicPatch.field_s, IntegerDequeNode.field_i[param3], 2097152);
            }
            var8 = GameMusicSelector.field_a.getOrCreateArchiveSource(param3, 3510, (SectorCacheStore) (var7), (SectorCacheStore) (var6), param2);
            if (param1 != 12317) {
              CachedArchiveFactory.createCachedResourceArchive(false, -117, false, -23, true, 38);
            }
            if (param4) {
              var8.prefetchAllGroups(11002);
            }
            stackIn_15_0 = new ResourceArchive(var8, param0, param5);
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

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          return;
        }
        field_a = null;
        field_b = null;
    }

    static {
        field_c = -1;
        field_a = "Play the game without logging in just yet";
        field_b = new IntrusiveDeque();
    }
}
