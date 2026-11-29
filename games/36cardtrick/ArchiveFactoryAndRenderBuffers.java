/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ArchiveFactoryAndRenderBuffers {
    static String field_d;
    static byte[][] field_c;
    static int[] field_a;
    static boolean field_b;

    final static int[] createTwoAngleRotationTransform(int param0, int param1, boolean param2) {
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var3 = SecondaryNodeHashTable.sampleFixedPointSine(-86, param0);
        int var4 = AwtRasterBuffer.sampleFixedPointCosine(-101, param0);
        int var5 = SecondaryNodeHashTable.sampleFixedPointSine(-107, param1);
        int var6 = AwtRasterBuffer.sampleFixedPointCosine(-110, param1);
        if (param2) {
          var7 = (int)((long)var3 * (long)var5 >> 16);
          var8 = (int)((long)var3 * (long)var6 >> 16);
          var9 = (int)((long)var4 * (long)var5 >> 16);
          var10 = (int)((long)var4 * (long)var6 >> 16);
          return new int[]{0, 0, 0, var6, 0, var5, var7, var4, -var8, -var9, var3, var10};
        }
        ArchiveFactoryAndRenderBuffers.createTwoAngleRotationTransform(35, -76, false);
        var7 = (int)((long)var3 * (long)var5 >> 16);
        var8 = (int)((long)var3 * (long)var6 >> 16);
        var9 = (int)((long)var4 * (long)var5 >> 16);
        var10 = (int)((long)var4 * (long)var6 >> 16);
        return new int[]{0, 0, 0, var6, 0, var5, var7, var4, -var8, -var9, var3, var10};
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -10584) {
          return;
        }
        field_a = null;
        field_c = (byte[][]) null;
        field_d = null;
    }

    final static ResourceArchive createResourceArchive(boolean param0, boolean param1, int param2, int param3, byte param4, boolean param5) {
        try {
          Object var6 = null;
          Object var7 = null;
          CachedArchiveSource var8 = null;
          PacketBuffer var9 = null;
          ResourceArchive stackIn_15_0 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (param4 != -70) {
              var9 = (PacketBuffer) null;
              ArchiveFactoryAndRenderBuffers.writeEncryptedCredentialPayload((java.math.BigInteger) null, (PacketBuffer) null, (java.math.BigInteger) null, (byte) -124, (PacketBuffer) null);
            }
            var6 = null;
            if (null != AppletSettings.field_b.field_t) {
              LoginStatusAndMusicResources.field_c = new BufferedRandomAccessFile(AppletSettings.field_b.field_t, 5200, 0);
              AppletSettings.field_b.field_t = null;
              var6 = new SectorCacheStore(255, LoginStatusAndMusicResources.field_c, new BufferedRandomAccessFile(AppletSettings.field_b.field_d, 12000, 0), 2097152);
            }
            var7 = null;
            if (LoginStatusAndMusicResources.field_c != null) {
              if (ProgressDialog.field_Z == null) {
                ProgressDialog.field_Z = new BufferedRandomAccessFile[AppletSettings.field_b.field_o.length];
              }
              if (ProgressDialog.field_Z[param3] == null) {
                ProgressDialog.field_Z[param3] = new BufferedRandomAccessFile(AppletSettings.field_b.field_o[param3], 12000, 0);
                AppletSettings.field_b.field_o[param3] = null;
              }
              var7 = new SectorCacheStore(param3, LoginStatusAndMusicResources.field_c, ProgressDialog.field_Z[param3], 2097152);
            }
            var8 = QuickChatPhraseLoader.field_b.getOrCreateArchiveSource(param3, 72, param5, (SectorCacheStore) (var6), (SectorCacheStore) (var7));
            if (param1) {
              var8.prefetchAllGroups(param4 ^ 25408);
            }
            stackIn_15_0 = new ResourceArchive(var8, param0, param2);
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

    final static void writeEncryptedCredentialPayload(java.math.BigInteger param0, PacketBuffer param1, java.math.BigInteger param2, byte param3, PacketBuffer param4) {
        if (param3 != -75) {
          return;
        }
        try {
          CachedArchiveSource.writeHybridEncryptedPayload(param1, param2, param4.position, (byte) 0, 0, param0, param4.payload);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "lf.A(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = "Music: ";
        field_c = new byte[50][];
        field_a = new int[16384];
    }
}
