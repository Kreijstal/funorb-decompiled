/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ClientErrorAndReconnectState {
    static IntrusiveDeque field_b;
    static boolean field_a;

    final static void reportClientException(String param0, byte param1, Throwable param2) {
        try {
          String stackIn_17_6;
          int var6 = AceOfSkies.obfuscationControl ? 1 : 0;
          try {
            String var3 = "";
            if (param2 != null) {
              var3 = ImageProducerCanvasImageBuffer.formatCompactExceptionTrace(param2, (byte) -29);
            }
            if (param0 != null) {
              if (param2 != null) {
                var3 = var3 + " | ";
              }
              var3 = var3 + param0;
            }
            TextureCombineSource.printClientError(var3, 20164);
            String var7 = AchievementStateRequest.replaceSubstring(":", param1 + 165, "%3a", var3);
            String var8 = AchievementStateRequest.replaceSubstring("@", -77, "%40", var7);
            String var9 = AchievementStateRequest.replaceSubstring("&", param1 ^ -67, "%26", var8);
            if (param1 != -52) {
              return;
            }
            String var10 = AchievementStateRequest.replaceSubstring("#", 118, "%23", var9);
            if (null == ClientInputSnapshot.field_c) {
              return;
            }
            SystemTaskService stackIn_16_0 = RendererStateSnapshot.field_a;
            int stackIn_16_1 = 70;
            java.net.URL stackIn_16_2 = null;
            java.net.URL stackIn_16_3 = null;
            java.net.URL stackIn_16_4 = ClientInputSnapshot.field_c.getCodeBase();
            StringBuilder stackIn_16_5 = new StringBuilder().append("clienterror.ws?c=").append(GameKeyHandler.field_c).append("&u=");
            if (TextLineMetrics.field_g == null) {
              stackIn_17_6 = "" + CipherPacketBuffer.field_o;
            } else {
              java.net.URL stackIn_17_2 = null;
              java.net.URL stackIn_17_3 = null;
              stackIn_17_6 = TextLineMetrics.field_g;
            }
            SystemTask var4 = ((SystemTaskService) (Object) stackIn_16_0).requestUrlStream((byte) stackIn_16_1, new java.net.URL(stackIn_16_4, ((StringBuilder) (Object) stackIn_16_5).append(stackIn_17_6).append("&v1=").append(SystemTaskService.field_o).append("&v2=").append(SystemTaskService.field_l).append("&e=").append(var10).toString()));
            while (var4.status == 0) {
              IntrusiveNode.sleepMillis(1L, false);
            }
            if (var4.status == 1) {
              DataInputStream var5 = (DataInputStream) (var4.result);
              var5.read();
              var5.close();
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            Throwable decompiledCaughtException = decompiledCaughtParameter0;
            Exception var3_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 32342) {
          return;
        }
        field_b = null;
    }

    final static void updateBrowserNavigationLinks(boolean param0, java.applet.Applet param1) {
        try {
          String stackIn_8_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              java.net.URL var4 = param1.getCodeBase();
              String var3 = CheckboxPainter.applyAppletSessionSettingsToUrl(param1, var4, 70).getFile();
              JavaScriptBridge.callWithArguments("updatelinks", -15201, new Object[]{"home", var3 + "home.ws"}, param1);
              JavaScriptBridge.callWithArguments("updatelinks", -15201, new Object[]{"gamelist", var3 + "togamelist.ws"}, param1);
              JavaScriptBridge.callWithArguments("updatelinks", -15201, new Object[]{"serverlist", var3 + "toserverlist.ws"}, param1);
              JavaScriptBridge.callWithArguments("updatelinks", -15201, new Object[]{"options", var3 + "options.ws"}, param1);
              JavaScriptBridge.callWithArguments("updatelinks", -15201, new Object[]{"terms", var3 + "terms.ws"}, param1);
              JavaScriptBridge.callWithArguments("updatelinks", -15201, new Object[]{"privacy", var3 + "privacy.ws"}, param1);
              if (param0) {
                return;
              }
              field_a = true;
              return;
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              Throwable var2 = decompiledCaughtException;
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            RuntimeException var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            RuntimeException stackIn_7_0 = var2_ref;
            StringBuilder stackIn_7_1 = new StringBuilder().append("v.C(").append(param0).append(',');
            if (param1 == null) {
              stackIn_8_2 = "null";
            } else {
              stackIn_8_2 = "{...}";
            }
            throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_b = new IntrusiveDeque();
    }
}
