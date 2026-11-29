/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AccountFeedbackAndFrameHistory {
    static String field_f;
    static BufferedSocket field_a;
    static String field_g;
    static long field_b;
    static long[] field_c;
    static int[] field_d;
    static int[] field_e;

    public static void clearDeclaredStaticReferences(int param0) {
        field_g = null;
        field_e = null;
        field_c = null;
        field_d = null;
        field_a = null;
        if (param0 == 10351) {
          field_f = null;
          return;
        }
        AccountFeedbackAndFrameHistory.flushOutgoingPackets(27, 20);
        field_f = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void flushOutgoingPackets(int param0, int param1) {
        try {
          IOException iOException = null;
          Throwable decompiledCaughtException = null;
          if (null != MouseWheelInput.field_d && (0 > param1 ||
            AccountRequestState.field_e == InheritableWidgetStyle.field_Y)) {
            if (param0 == OutgoingPacketAndAccountPromptState.field_c.position &&
              ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1) > ContentTransitionDialog.field_Y + 10000L) {
              OutgoingPacketAndAccountPromptState.field_c.writeCipheredByte(param1, -2147483648);
            }
            if (OutgoingPacketAndAccountPromptState.field_c.position > 0) {
              try {
                MouseWheelInput.field_d.enqueueWrite(-28748, 0, OutgoingPacketAndAccountPromptState.field_c.position, OutgoingPacketAndAccountPromptState.field_c.payload);
                ContentTransitionDialog.field_Y = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
                ClientClockAndMusicLoadingText.closeActiveGameConnection(false);
              }
              OutgoingPacketAndAccountPromptState.field_c.position = 0;
            }
            return;
          }
          OutgoingPacketAndAccountPromptState.field_c.position = 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_f = "Names cannot start or end with space or underscore";
        field_g = "Please wait...";
        field_c = new long[32];
    }
}
