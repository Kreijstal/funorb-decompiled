/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ArchiveConnectionSupport {
    static int field_c;
    static String field_b;
    static volatile int field_a;

    final static boolean containsPointInRectangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        if (param0 != -19864) {
          return false;
        }
        if (param5 > param1) {
          return false;
        }
        if (param5 + param4 <= param1) {
          return false;
        }
        if (param6 > param2) {
          return false;
        }
        if (param6 + param3 > param2) {
          return true;
        }
        return false;
    }

    final static int pollArchiveServerConnection(int param0) {
        try {
          int stackIn_14_0 = 0;
          int stackIn_26_0 = 0;
          int stackIn_31_0 = 0;
          int stackIn_35_0 = 0;
          Throwable decompiledCaughtException = null;
          int var1_int = 0;
          IOException var1 = null;
          PacketBuffer var2 = null;
          if (4 <= TrackerMusicModule.field_n.field_b) {
            if (-1 == TrackerMusicModule.field_n.field_a) {
              return 3;
            }
            if (TrackerMusicModule.field_n.field_a == -2) {
              return 4;
            }
            return 1;
          }
          try {
            if (WidgetStyleProperties.field_T == 0) {
              ArchiveSocketRequestState.field_a = ArchiveLoadStage.field_g.requestDirectSocket(RiverAssetsAndShutdownSupport.field_d, 0, RasterCanvasAndPointerSupport.field_c);
              WidgetStyleProperties.field_T = WidgetStyleProperties.field_T + 1;
            }
            if (WidgetStyleProperties.field_T == 1) {
              if (2 == ArchiveSocketRequestState.field_a.status) {
                stackIn_14_0 = ArchiveRetryAndInputState.recordArchiveHandshakeFailure(true, -1);
                return stackIn_14_0;
              }
              if (ArchiveSocketRequestState.field_a.status == 1) {
                WidgetStyleProperties.field_T = WidgetStyleProperties.field_T + 1;
              }
            }
            if (WidgetStyleProperties.field_T == 2) {
              ProxyAuthenticationRequiredException.field_a = new BufferedSocket((java.net.Socket) (ArchiveSocketRequestState.field_a.result), ArchiveLoadStage.field_g);
              var2 = new PacketBuffer(13);
              LoginPanel.writeUpdateHandshakeHeader(VineAndMusicSupport.field_d, var2, SocketArchiveNetworkClient.field_q, false, SocialContactEntry.field_eb);
              var2.writeByte(15, -49152);
              var2.writeInt(param0 - 803539347, BytePayloadRequest.field_f);
              ProxyAuthenticationRequiredException.field_a.enqueueWrite(var2.payload, 0, (byte) 93, 13);
              WidgetStyleProperties.field_T = WidgetStyleProperties.field_T + 1;
              CheckboxPainter.field_f = 30000L + ClientClockAndRandomSupport.correctedCurrentTimeMillis(0);
            }
            if (WidgetStyleProperties.field_T == param0) {
              if (ProxyAuthenticationRequiredException.field_a.availableBytes(72) <= 0) {
                if (CheckboxPainter.field_f < ClientClockAndRandomSupport.correctedCurrentTimeMillis(param0 ^ 3)) {
                  stackIn_31_0 = ArchiveRetryAndInputState.recordArchiveHandshakeFailure(true, -2);
                  return stackIn_31_0;
                }
              } else {
                var1_int = ProxyAuthenticationRequiredException.field_a.readByteOrEof(-16840);
                if (0 != var1_int) {
                  stackIn_26_0 = ArchiveRetryAndInputState.recordArchiveHandshakeFailure(true, var1_int);
                  return stackIn_26_0;
                }
                WidgetStyleProperties.field_T = WidgetStyleProperties.field_T + 1;
              }
            }
            if (WidgetStyleProperties.field_T != 4) {
              return -1;
            }
            TrackerMusicModule.field_n.attachSocket(-105, RasterStateSnapshot.field_i, ProxyAuthenticationRequiredException.field_a);
            ArchiveSocketRequestState.field_a = null;
            ProxyAuthenticationRequiredException.field_a = null;
            WidgetStyleProperties.field_T = 0;
            stackIn_35_0 = 0;
            return stackIn_35_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (IOException) (Object) decompiledCaughtException;
            return ArchiveRetryAndInputState.recordArchiveHandshakeFailure(true, -3);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void writeEmptyBytePayloadRequest(int param0, int param1) {
        GamePacketBuffer var2 = SectorCacheStore.field_c;
        var2.writeCipheredByte(true, param1);
        var2.writeByte(1, -49152);
        var2.writeByte(0, param0 - 74349);
        if (param0 == 25197) {
          return;
        }
        field_a = -114;
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          field_b = (String) null;
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_b = "More suggestions";
        field_a = 0;
    }
}
