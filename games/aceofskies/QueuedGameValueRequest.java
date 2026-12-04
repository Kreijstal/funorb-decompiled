/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class QueuedGameValueRequest extends IntrusiveNode {
    int field_e;
    static int field_g;
    int field_f;

    final static boolean pollLoginSocketConnection(byte param0, boolean param1) {
        try {
          if (null == MenuInputState.field_b) {
            MenuInputState.field_b = ConfirmedEmailAvailabilityValidator.field_j.requestDirectSocket(2, ArchiveLoadingProgress.field_g, FlightGameAndAccountPacketState.field_b);
          }
          if (MenuInputState.field_b.status == 0) {
            return false;
          }
          int var2 = 72 / ((-10 - param0) / 56);
          long dupTemp$1 = MonotonicClientClock.correctedCurrentTimeMillis(-114);
          TextLineMetrics.field_e = dupTemp$1;
          BalancedNoticeTextWrapper.field_b = dupTemp$1;
          if (MenuInputState.field_b.status != 1) {
            ArchiveLoadingProgress.field_f = RasterBuffer.field_f;
          } else {
            try {
              MidiNote.field_l = new BufferedSocket((java.net.Socket) (MenuInputState.field_b.result), ConfirmedEmailAvailabilityValidator.field_j);
              CipherPacketBuffer var4 = IntKeyLookup.incomingPacket;
              LegacyOpenGlCubeTexture.outgoingPacket.position = 0;
              var4.position = 0;
              int stackIn_11_0 = (!param1) ? -1 : -2;
              ScoreSubmission.field_l = stackIn_11_0;
              CommonUiAssetLoader.field_b = stackIn_11_0;
              AlphaWidgetContainer.field_w = stackIn_11_0;
              ArchiveLoadingProgress.field_f = KeyboardIconAndPasswordTextState.field_b;
              SavedGameListAndBlendState.writeClientHandshakePreamble(LegacyOpenGlCubeTexture.outgoingPacket, ClientUpdateNoticeState.field_a, EmailAvailabilityRequest.field_d, AlternateNumericLoginCredentials.field_f, 0);
              AccountServiceResult.flushOutgoingGamePackets(-34, -1);
            } catch (java.io.IOException decompiledCaughtParameter0) {
              Throwable decompiledCaughtException = decompiledCaughtParameter0;
              IOException var3 = (IOException) (Object) decompiledCaughtException;
              ArchiveLoadingProgress.field_f = RasterBuffer.field_f;
              MenuInputState.field_b = null;
              return true;
            }
          }
          MenuInputState.field_b = null;
          return true;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void pushAndIntersectRasterClip(byte param0, int param1, int param2, int param3, int param4) {
        if (param0 >= 21) {
          FixedCapacityNodeCache.pushSoftwareRasterState((byte) -92);
          SoftwareRasterizer.intersectClip(param4, param1, param3, param2);
          return;
        }
        field_g = -99;
        FixedCapacityNodeCache.pushSoftwareRasterState((byte) -92);
        SoftwareRasterizer.intersectClip(param4, param1, param3, param2);
    }

    private QueuedGameValueRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_g = 0;
    }
}
