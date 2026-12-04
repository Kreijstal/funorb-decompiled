/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AccountServiceResult {
    String message;
    static char field_e;
    String[] suggestions;
    boolean success;
    boolean field_d;
    int statusCode;

    final static void accumulateFractalNoiseVolume(float param0, float param1, int param2, float param3, float param4, int param5, byte[] param6, int param7, int param8, float param9, int param10, int param11, NoisePlaneSampler param12) {
        String stackIn_7_2 = null;
        String stackIn_10_2 = null;
        try {
          for (int var13_int = param2; param5 > var13_int; var13_int++) {
            NoiseOctavesAndDiscardPrompts.accumulateNoiseOctaves(param2 + 2, param12, param10, param0, param9, param4, param1, param11, param5, param6, param3, var13_int, param8, param7);
            param11 = param11 + param7 * param8;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var13 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var13;
          StringBuilder stackIn_6_1 = new StringBuilder().append("fr.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          StringBuilder stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',');
          if (param12 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static void retainRasterPalettes(boolean param0, int param1, boolean param2) {
        if (param1 != 0) {
          field_e = 'L';
        }
        if (param0) {
          WeightedObjectCache.field_e = WeightedObjectCache.field_e + 1;
          TickScalePainter.initializeSoftwareHslPalette(param1 + 2069944240);
        }
        if (param2) {
          ViewportSizingController.field_m = ViewportSizingController.field_m + 1;
          SecondaryNodeDeque.initializeSoftwareShadingPalette((byte) -128);
        }
    }

    final static void flushOutgoingGamePackets(int param0, int param1) {
        try {
          if (null != MidiNote.field_l && (param1 < 0 ||
            ArchiveLoadingProgress.field_f == ArchiveSourceManager.field_e)) {
            if (param0 >= -12) {
              AccountServiceResult.flushOutgoingGamePackets(36, 96);
            }
            if (LegacyOpenGlCubeTexture.outgoingPacket.position == 0 &&
              10000L + TextLineMetrics.field_e < MonotonicClientClock.correctedCurrentTimeMillis(-64)) {
              LegacyOpenGlCubeTexture.outgoingPacket.writeCipheredOpcode(44, param1);
            }
            if (0 < LegacyOpenGlCubeTexture.outgoingPacket.position) {
              try {
                MidiNote.field_l.enqueueWrite(LegacyOpenGlCubeTexture.outgoingPacket.position, 0, 76, LegacyOpenGlCubeTexture.outgoingPacket.payload);
                TextLineMetrics.field_e = MonotonicClientClock.correctedCurrentTimeMillis(-84);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                Throwable decompiledCaughtException = decompiledCaughtParameter0;
                IOException iOException = (IOException) (Object) decompiledCaughtException;
                ClientTimingAndSocketCleanupState.closeGameSocket(true);
              }
              LegacyOpenGlCubeTexture.outgoingPacket.position = 0;
            }
            return;
          }
          LegacyOpenGlCubeTexture.outgoingPacket.position = 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    AccountServiceResult(boolean param0) {
        this.success = param0 ? true : false;
    }

    static {
    }
}
