/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ClientSocketRequestState {
    static ClientConnectionState field_c;
    static PlatformTask field_b;
    static byte[][][] field_d;
    static Random field_a;
    static int field_e;

    final static void openSupportPage(java.applet.Applet param0, byte param1) {
        try {
          java.net.URL var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          int var3 = 0;
          RuntimeException stackIn_6_0 = null;
          StringBuilder stackIn_6_1 = null;
          String stackIn_7_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              var3 = 18 % ((37 - param1) / 58);
              var2 = new java.net.URL(param0.getCodeBase(), "tosupport.ws");
              param0.getAppletContext().showDocument(MenuSelectionInput.buildAppletNavigationUrl(110, param0, var2), "_top");
              return;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_6_0 = var2_ref2;
            stackIn_6_1 = new StringBuilder().append("dk.A(");
            if (param0 == null) {
              stackIn_7_2 = "null";
            } else {
              stackIn_7_2 = "{...}";
            }
            throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void handleClientMetricsReply(int param0) {
        ClientMetricsRequest var1 = (ClientMetricsRequest) (LoginDialogSupport.field_a.beginForward(param0 - 22211));
        if (var1 == null) {
          ClientConnectionSupport.closeGameConnection(param0 ^ -22307);
          return;
        }
        CipherPacketBuffer var2 = IncomingGamePacketState.field_a;
        var2.readInt((byte) 46);
        var2.readInt((byte) 19);
        var2.readInt((byte) 117);
        var2.readInt((byte) 49);
        if (param0 == 22288) {
          var1.unlink(param0 ^ 22322);
          return;
        }
        ClientSocketRequestState.clearStaticReferences(-78);
        var1.unlink(param0 ^ 22322);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 > 69) {
          field_d = (byte[][][]) null;
          field_c = null;
          field_b = null;
          field_a = null;
          return;
        }
        field_b = (PlatformTask) null;
        field_d = (byte[][][]) null;
        field_c = null;
        field_b = null;
        field_a = null;
    }

    static {
        field_c = new ClientConnectionState();
        field_e = 0;
        field_a = new Random();
    }
}
