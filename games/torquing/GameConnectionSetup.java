/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class GameConnectionSetup {
    static int[] field_b;
    static String[] field_a;

    final static void initializeGameConnectionState(int param0, boolean param1, String param2, int param3, int param4, int param5, int param6, PlatformTaskDispatcher param7, boolean param8, int param9, int param10, long param11, int param12, int param13) {
        try {
          RuntimeException stackIn_15_0 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          StringBuilder stackIn_18_1 = null;
          String stackIn_19_2 = null;
          Throwable decompiledCaughtException = null;
          IOException var15 = null;
          RuntimeException var15_ref = null;
          try {
            ScaledVectorShape.field_d = new IsaacPacketBuffer(param5);
            OutgoingPacketState.field_d = new IsaacPacketBuffer(param12);
            MonochromeRowCache.field_i = param3;
            DisplayMode.field_a = param13;
            if (param10 != 0) {
              GameConnectionSetup.initializeGameConnectionState(116, false, (String) null, -116, -96, -98, 5, (PlatformTaskDispatcher) null, false, -9, 28, 96L, 103, -78);
            }
            SocketConnector.field_d = param0;
            PlayerBall.field_j = param4;
            InvertTextureOperation.field_t = param9;
            PerlinNoiseTextureOperation.field_w = param6;
            MaskBlendTextureOperation.field_t = param8;
            SocketConnector.field_b = param1;
            ConstantMonochromeTextureOperation.field_t = param7;
            TrackerModuleArchiveAccess.field_b = param2;
            MouseInputHandler.field_f = param11;
            if (null == ConstantMonochromeTextureOperation.field_t.field_c) {
              return;
            }
            try {
              FootballSkinMesh.field_W = new BufferedRandomAccessFile(ConstantMonochromeTextureOperation.field_t.field_c, 64, 0);
              return;
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var15 = (IOException) (Object) decompiledCaughtException;
              throw new RuntimeException(var15.toString());
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var15_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_15_0 = var15_ref;
            stackIn_15_1 = new StringBuilder().append("in.B(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',');
            if (param7 == null) {
              stackIn_19_2 = "null";
            } else {
              stackIn_19_2 = "{...}";
            }
            throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',').append(param12).append(',').append(param13).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_a = null;
        if (param0 != -28) {
          field_a = (String[]) null;
        }
    }

    static {
        field_b = new int[8192];
        field_a = new String[]{"Waiting for text", "Warte auf Text", "En attente du texte", "Aguardando textos", "Op tekst wachten", "Esperando a texto"};
    }
}
