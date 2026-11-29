/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class SocketConnector {
    int field_c;
    String field_b;
    static Sprite[] field_a;
    static int field_d;

    final static int hashCp1252Text(CharSequence param0, int param1) {
        int var4 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var5 = 0;
        int stackIn_5_0 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = TrackController.field_F ? 1 : 0;
        try {
          var2_int = param0.length();
          var3 = param1;
          for (var4 = 0; var2_int > var4; var4++) {
            var3 = PcmOutputWorker.encodeCp1252Character(param0.charAt(var4), (byte) -124) + (-var3 + (var3 << 5));
          }
          stackIn_5_0 = var3;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("hk.B(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final java.net.Socket openDirectSocket(int param0) throws IOException {
        if (param0 == 0) {
          return new java.net.Socket(this.field_b, this.field_c);
        }
        this.field_c = -46;
        return new java.net.Socket(this.field_b, this.field_c);
    }

    public static void clearSocketConnectorReferences(int param0) {
        field_a = null;
        if (param0 >= -19) {
          CharSequence var2 = (CharSequence) null;
          SocketConnector.hashCp1252Text((CharSequence) null, 33);
        }
    }

    abstract java.net.Socket openSocket(int param0) throws IOException;

    static {
    }
}
