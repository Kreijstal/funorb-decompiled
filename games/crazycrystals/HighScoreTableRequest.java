/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class HighScoreTableRequest extends IntrusiveNode {
    int field_g;
    boolean field_n;
    int[][] field_l;
    long[][] field_k;
    String[][] field_i;
    static ResourceArchive field_f;
    int field_j;
    int field_h;
    static int field_m;

    public static void clearDeclaredStaticReferences(int param0) {
        field_f = null;
        if (param0 != 77) {
          field_f = (ResourceArchive) null;
        }
    }

    final static void flushGameConnectionOutput(int param0, byte param1) {
        try {
          IOException iOException = null;
          Throwable decompiledCaughtException = null;
          if (null != FieldValidationState.field_c && (param0 < 0 ||
            LevelCompleteEntrancePhase.field_h == ScoreTallyRevealPhase.field_k)) {
            if (HighScoreNameEntry.field_f.position == 0 &&
              (10000L + QuickChatPhrase.field_p) < ClientClockSupport.correctedCurrentTimeMillis((byte) -118)) {
              HighScoreNameEntry.field_f.writeCipheredByte(8, param0);
            }
            if (HighScoreNameEntry.field_f.position > 0) {
              try {
                FieldValidationState.field_c.queueWrite(0, param1 ^ -116, HighScoreNameEntry.field_f.payload, HighScoreNameEntry.field_f.position);
                QuickChatPhrase.field_p = ClientClockSupport.correctedCurrentTimeMillis((byte) 90);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
                GameLoginHandshake.closeGameSocket(4);
              }
              HighScoreNameEntry.field_f.position = 0;
            }
            if (param1 == -48) {
              return;
            }
            HighScoreTableRequest.drawVolumeTrack((byte) -60, 78, 70, 24, -99);
            return;
          }
          HighScoreNameEntry.field_f.position = 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    HighScoreTableRequest() {
    }

    final static void drawVolumeTrack(byte param0, int param1, int param2, int param3, int param4) {
        SoftwareRasterizer.fillRectangle(param1, param2 + 10, 79, 4, 0);
        SoftwareRasterizer.fillRectangle(param1 + 1, param2 + 9, 77, 6, 0);
        SoftwareRasterizer.fillRectangle(param1 + 1, 10 + param2, 77, 4, param4);
        NineSliceRenderer.drawNineSlice(DirectByteStorage.field_c, 26, param2, param3 + param1, 15, -123);
        if (param0 != 61) {
          HighScoreTableRequest.clearDeclaredStaticReferences(-86);
        }
    }

    static {
    }
}
