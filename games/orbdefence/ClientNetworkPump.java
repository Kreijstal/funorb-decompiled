/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ClientNetworkPump {
    static boolean field_b;
    static String field_a;
    static String field_f;
    static String field_e;
    static ResourceArchive field_d;
    static int field_c;

    final static void flushOutgoingGamePackets(int param0, int param1) {
        try {
          IOException iOException = null;
          Throwable decompiledCaughtException = null;
          if (GameSocketState.field_d != null && (0 > param0 ||
            Bzip2State.field_r == ProgressMessageDialog.field_bb)) {
            if (GameOutputPacketState.field_b.position == 0 &&
              (10000L + GameSocketState.field_a) < ClientClockAndIntroState.correctedCurrentTimeMillis(param1 ^ -123)) {
              GameOutputPacketState.field_b.writeCipheredByte(param0, 120);
            }
            if (param1 > ~GameOutputPacketState.field_b.position) {
              try {
                GameSocketState.field_d.queueWrite((byte) 30, GameOutputPacketState.field_b.payload, 0, GameOutputPacketState.field_b.position);
                GameSocketState.field_a = ClientClockAndIntroState.correctedCurrentTimeMillis(-61);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
                GameSocketAndNoticeTextSupport.closeGameSocket(114);
              }
              GameOutputPacketState.field_b.position = 0;
            }
            return;
          }
          GameOutputPacketState.field_b.position = 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static int pollArchiveNetwork(byte param0) {
        TextLineMetrics.field_b.pollArchiveSources(0);
        int var1 = -118 / ((param0 - 30) / 59);
        if (!AchievementNotification.field_h.pollNetwork(255)) {
          return PendingRankingRequest.pollArchiveConnectionHandshake((byte) -123);
        }
        return 0;
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        if (param0 != -21000) {
          return;
        }
        field_a = null;
        field_e = null;
        field_d = null;
    }

    static {
        field_b = true;
        field_a = "Player Name: ";
        field_f = "Creating your account";
    }
}
