/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class GamePacketState {
    static int field_a;
    static IntrusiveDeque field_c;
    static int field_b;
    static int field_d;
    static WidgetThemeAndTooltipStyle field_e;

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -69) {
          return;
        }
        field_e = null;
        field_c = null;
    }

    static long bitwiseXor(long param0, long param1) {
        return param0 ^ param1;
    }

    final static void handleDisplayNameUpdate(byte param0) {
        CharSequence var3 = null;
        if (param0 <= -119) {
          ArchiveProvider.field_b = EditableTextField.field_N.readString((byte) 95);
          var3 = (CharSequence) ((Object) ArchiveProvider.field_b);
          AccountValidationStatus.field_b = Base37LoginCredentials.normalizeAccountName(var3, false);
          return;
        }
        field_c = (IntrusiveDeque) null;
        ArchiveProvider.field_b = EditableTextField.field_N.readString((byte) 95);
        CharSequence var2 = (CharSequence) ((Object) ArchiveProvider.field_b);
        AccountValidationStatus.field_b = Base37LoginCredentials.normalizeAccountName(var2, false);
    }

    final static void flushGamePackets(byte param0, int param1) {
        try {
          IOException iOException = null;
          int var2 = 0;
          Throwable decompiledCaughtException = null;
          if (null != GameSocketState.field_b && (param1 < 0 ||
            GzipDecompressor.field_d == LoginPanel.field_O)) {
            if (StandardContentDialog.field_fb.position == 0 &&
              ClientClock.correctedCurrentTimeMillis((byte) -98) > 10000L + ClientShutdown.field_d) {
              StandardContentDialog.field_fb.writeCipheredByte(param1, 950);
            }
            var2 = 97 % ((-22 - param0) / 57);
            if (0 < StandardContentDialog.field_fb.position) {
              try {
                GameSocketState.field_b.enqueueWrite(StandardContentDialog.field_fb.payload, 0, 113, StandardContentDialog.field_fb.position);
                ClientShutdown.field_d = ClientClock.correctedCurrentTimeMillis((byte) -98);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
                IntrusiveDeque.closeGameSocket(-2290);
              }
              StandardContentDialog.field_fb.position = 0;
            }
            return;
          }
          StandardContentDialog.field_fb.position = 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_c = new IntrusiveDeque();
    }
}
