/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class CachedResourceArchiveFactory {
    static String field_d;
    static String[] field_g;
    static int[] field_b;
    static int[] field_c;
    static TutorialMessagePage[] field_f;
    static String field_e;
    static RgbSprite field_a;

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_c = null;
        field_d = null;
        field_a = null;
        field_e = null;
        field_g = null;
        if (param0 >= -73) {
          field_e = (String) null;
        }
        field_b = null;
    }

    final static boolean containsNameOrReverseWithoutUnderscores(byte param0, String param1, String param2) {
        String var3 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          if (param0 >= -41) {
            CachedResourceArchiveFactory.createCachedResourceArchive(false, 29, true, -7, 35, false);
          }
          param1 = TextLineMetrics.replaceCharacter('_', param1, 3, "");
          var3 = DungeonTraversalAndSoundSupport.reverseText((byte) -121, param1);
          stackIn_7_0 = (param2.indexOf(param1) != -1) || (param2.indexOf(var3) != -1);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("uo.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static void quicksortPairedIntAndObjectRange(int param0, int param1, int[] param2, Object[] param3, int param4) {
        int var10 = 0;
        int incrementValue$0 = 0;
        int stackIn_8_0 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        Object var8 = null;
        int var9 = 0;
        int var11 = 0;
        Object var12 = null;
        int var13 = 0;
        var13 = DungeonAssault.field_K;
        try {
          if (param0 != 256) {
            CachedResourceArchiveFactory.createCachedResourceArchive(false, 117, false, -61, 4, ((boolean[]) (param3[1]))[6]);
          }
          if (param4 < param1) {
            var5_int = (param1 + param4) / 2;
            var6 = param4;
            var7 = param2[var5_int];
            param2[var5_int] = param2[param1];
            param2[param1] = var7;
            var8 = param3[var5_int];
            param3[var5_int] = param3[param1];
            param3[param1] = var8;
            stackIn_8_0 = (var7 != 2147483647) ? 1 : 0;
            var9 = stackIn_8_0;
            for (var10 = param4; var10 < param1; var10++) {
              if (((var9 & var10) + var7) > param2[var10]) {
                var11 = param2[var10];
                param2[var10] = param2[var6];
                param2[var6] = var11;
                var12 = param3[var10];
                param3[var10] = param3[var6];
                incrementValue$0 = var6;
                var6++;
                param3[incrementValue$0] = var12;
              }
            }
            param2[param1] = param2[var6];
            param2[var6] = var7;
            param3[param1] = param3[var6];
            param3[var6] = var8;
            CachedResourceArchiveFactory.quicksortPairedIntAndObjectRange(param0 ^ 0, var6 - 1, param2, param3, param4);
            CachedResourceArchiveFactory.quicksortPairedIntAndObjectRange(256, param1, param2, param3, 1 + var6);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("uo.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',');
          if (param3 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param4).append(')').toString());
        }
    }

    private CachedResourceArchiveFactory() throws Throwable {
        throw new Error();
    }

    final static ResourceArchive createCachedResourceArchive(boolean param0, int param1, boolean param2, int param3, int param4, boolean param5) {
        try {
          Object var6 = null;
          Object var7 = null;
          CachedArchiveSource var8 = null;
          ResourceArchive stackIn_12_0 = null;
          ResourceArchive stackIn_17_0 = null;
          Throwable decompiledCaughtException = null;
          try {
            var6 = null;
            var7 = null;
            if (null != ByteArrayPoolSupport.field_f.field_x) {
              AnimatedTooltipDisplay.field_x = new BufferedRandomAccessFile(ByteArrayPoolSupport.field_f.field_x, 5200, 0);
              ByteArrayPoolSupport.field_f.field_x = null;
              var6 = new SectorCacheStore(255, AnimatedTooltipDisplay.field_x, new BufferedRandomAccessFile(ByteArrayPoolSupport.field_f.field_q, 12000, 0), 2097152);
            }
            if (AnimatedTooltipDisplay.field_x != null) {
              if (null == SoundEffect.field_c) {
                SoundEffect.field_c = new BufferedRandomAccessFile[ByteArrayPoolSupport.field_f.field_v.length];
              }
              if (null == SoundEffect.field_c[param3]) {
                SoundEffect.field_c[param3] = new BufferedRandomAccessFile(ByteArrayPoolSupport.field_f.field_v[param3], 12000, 0);
                ByteArrayPoolSupport.field_f.field_v[param3] = null;
              }
              var7 = new SectorCacheStore(param3, AnimatedTooltipDisplay.field_x, SoundEffect.field_c[param3], 2097152);
            }
            var8 = ArchiveLoadStep.field_r.getOrCreateArchiveSource(param5, 4210752, param3, (SectorCacheStore) (var6), (SectorCacheStore) (var7));
            if (param4 != 27847) {
              stackIn_12_0 = (ResourceArchive) null;
              return stackIn_12_0;
            }
            if (param0) {
              var8.prefetchAllGroups(param4 ^ 30326);
            }
            stackIn_17_0 = new ResourceArchive(var8, param2, param1);
            return stackIn_17_0;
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

    static {
        field_e = "Log in";
        field_g = new String[]{null, "Spend some of your initial Treasure building your dungeon, but save some for recruiting <%raiders> (about 50-100 Treasure should be sufficient). When you're finished, <col=FF0000>save your dungeon and exit this page by clicking on the 'Confirm' button at the top-left of the screen.</col>"};
        field_c = new int[256];
        field_d = "Your raider was detected by the monster.";
    }
}
