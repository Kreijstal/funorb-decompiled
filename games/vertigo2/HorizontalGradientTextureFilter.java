/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class HorizontalGradientTextureFilter extends TextureOperator {
    static byte[][] field_A;
    static int[] field_y;
    static String field_E;
    static byte[] field_D;
    static long field_B;
    static int[] field_z;
    static boolean field_C;

    final static int getAccountCreationDateValue(int param0) {
        if (param0 != 0) {
          field_B = -62L;
        }
        return GameOverlayResources.field_e;
    }

    final int[] getMonochromeRow(int param0, int param1) {
        if (param1 < 91) {
          HorizontalGradientTextureFilter.clearStaticReferences((byte) 85);
        }
        return DialogMessagePane.field_O;
    }

    public HorizontalGradientTextureFilter() {
        super(0, true);
    }

    final static void flushGamePacketsAndSendKeepalive(int param0, int param1) {
        try {
          IOException iOException = null;
          Throwable decompiledCaughtException = null;
          if (WeightedObjectCache.field_k != null && (0 > param1 ||
            LinearRemapTextureFilter.field_I == ProxyAuthenticationRequiredException.field_d)) {
            if (0 == LobbyRoom.field_Wb.position &&
              (10000L + LinearRemapTextureFilter.field_H) < SpriteArchiveAndClientClock.correctedCurrentTimeMillis(55)) {
              LobbyRoom.field_Wb.writeCipheredByte(param1, 121);
            }
            if (param0 <= 37) {
              HorizontalGradientTextureFilter.getAccountCreationDateValue(-114);
            }
            if (LobbyRoom.field_Wb.position > 0) {
              try {
                WeightedObjectCache.field_k.enqueueWrite(0, LobbyRoom.field_Wb.position, -93, LobbyRoom.field_Wb.payload);
                LinearRemapTextureFilter.field_H = SpriteArchiveAndClientClock.correctedCurrentTimeMillis(48);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
                TileTextureFilter.closeGameServiceSocket((byte) 115);
              }
              LobbyRoom.field_Wb.position = 0;
            }
            return;
          }
          LobbyRoom.field_Wb.position = 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_E = null;
        int var1 = -86 / ((64 - param0) / 42);
        field_z = null;
        field_y = null;
        field_A = (byte[][]) null;
        field_D = null;
    }

    static {
        int var0 = 0;
        int var1 = 0;
        field_A = new byte[12][4096];
        for (var0 = 0; var0 < 12; var0++) {
          for (var1 = 0; var1 < 4096; var1++) {
            field_A[var0][var1] = (byte)(19 * var0 + 19);
          }
        }
        field_E = "to keep fullscreen or";
        field_D = new byte[520];
        field_B = 0L;
    }
}
