/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class LogoMeshMaterial {
    static String field_f;
    static String field_e;
    static RgbSprite field_g;
    int field_d;
    static String field_b;
    static String field_a;
    static int field_c;

    final static void reportClientError(Throwable param0, int param1, String param2) {
        try {
          PlatformTaskDispatcher stackIn_14_0;
          int stackIn_14_1;
          java.net.URL stackIn_14_2;
          java.net.URL stackIn_14_3;
          java.net.URL stackIn_14_4;
          StringBuilder stackIn_14_5;
          java.net.URL stackIn_15_2;
          java.net.URL stackIn_15_3;
          String stackIn_15_6;
          Throwable decompiledCaughtException = null;
          String var3 = null;
          Exception var3_ref = null;
          PlatformTask var4 = null;
          DataInputStream var5 = null;
          int var6 = 0;
          String var7 = null;
          String var8 = null;
          String var9 = null;
          String var10 = null;
          var6 = DungeonAssault.field_K;
          try {
            var3 = "";
            if (param0 != null) {
              var3 = IncomingGamePacketState.formatCompactExceptionTrace(9, param0);
            }
            if (param2 != null) {
              if (param0 != null) {
                var3 = var3 + " | ";
              }
              var3 = var3 + param2;
            }
            DungeonFrameDrawing.printClientError(11580, var3);
            var7 = WeightedLruCache.replaceLiteralText(var3, ":", "%3a", true);
            var8 = WeightedLruCache.replaceLiteralText(var7, "@", "%40", true);
            var9 = WeightedLruCache.replaceLiteralText(var8, "&", "%26", true);
            var10 = WeightedLruCache.replaceLiteralText(var9, "#", "%23", true);
            if (null == TextHotspotBounds.field_q) {
              return;
            }
            stackIn_14_0 = ImageProducerRasterBuffer.field_o;
            stackIn_14_1 = param1 ^ -17;
            stackIn_14_2 = null;
            stackIn_14_3 = null;
            stackIn_14_4 = TextHotspotBounds.field_q.getCodeBase();
            stackIn_14_5 = new StringBuilder().append("clienterror.ws?c=").append(CipherPacketBuffer.field_s).append("&u=");
            if (QueuedAchievementQuery.field_o != null) {
              stackIn_15_2 = null;
              stackIn_15_3 = null;
              stackIn_15_6 = QueuedAchievementQuery.field_o;
            } else {
              stackIn_15_2 = null;
              stackIn_15_3 = null;
              stackIn_15_6 = "" + IntrusiveNode.field_g;
            }
            var4 = ((PlatformTaskDispatcher) (Object) stackIn_14_0).requestUrlStream(stackIn_14_1, new java.net.URL(stackIn_14_4, ((StringBuilder) (Object) stackIn_14_5).append(stackIn_15_6).append("&v1=").append(PlatformTaskDispatcher.field_c).append("&v2=").append(PlatformTaskDispatcher.field_p).append("&e=").append(var10).toString()));
            while (var4.status == 0) {
              CombatState.sleepMillis(0, 1L);
            }
            if (param1 == var4.status) {
              var5 = (DataInputStream) (var4.result);
              var5.read();
              var5.close();
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static boolean hasInvalidPasswordLength(int param0, String param1) {
        RuntimeException var2 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 1) {
            return false;
          }
          if (param1 != null &&
            param1.length() >= IntrusiveNodeHashTable.field_k) {
            if (param1.length() > IntrusiveDeque.field_b) {
              return true;
            }
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_13_0 = var2;
          stackIn_13_1 = new StringBuilder().append("sm.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_e = null;
        if (param0 == -118) {
          field_b = null;
          field_g = null;
          field_f = null;
          return;
        }
        LogoMeshMaterial.clearStaticReferences((byte) 34);
        field_b = null;
        field_g = null;
        field_f = null;
    }

    final static void writeAppletSessionCookie(java.applet.Applet param0, int param1, String param2) {
        try {
          String var7 = null;
          String var5 = null;
          String var4 = null;
          String var8 = null;
          String var5Lifetime1;
          String var5Lifetime2;
          String var5Lifetime3;
          String var5Lifetime4;
          String var5Lifetime5;
          String var5Lifetime6;
          try {
            AppletSessionContext.field_b = param2;
            try {
              var7 = param0.getParameter("cookieprefix");
              var5 = var7;
              var5Lifetime1 = var7;
              var4 = param0.getParameter("cookiehost");
              var5Lifetime2 = var4;
              var5Lifetime3 = var4;
              if (param1 != 31500) {
                String var6 = (String) null;
                LogoMeshMaterial.reportClientError((Throwable) null, 45, (String) null);
              }
              var8 = var7 + "session=" + param2 + "; version=1; path=/; domain=" + var4;
              var5Lifetime4 = var8;
              var5Lifetime5 = var8;
              var5Lifetime6 = var8;
              if (param2.length() == 0) {
                var5Lifetime6 = var8 + "; Expires=Thu, 01-Jan-1970 00:00:00 GMT; Max-Age=0";
              }
              JavaScriptBridge.evaluate("document.cookie=\"" + var5Lifetime6 + "\"", (byte) -46, param0);
            } catch (Throwable throwable) {
            }
            UiWidget.updateBrowserNavigationLinks((byte) -106, param0);
          } catch (RuntimeException runtimeException) {
            throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "sm.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_f = "Please enter your age in years";
        field_a = "Hidden Darts";
        field_b = "A very large, wolf-like creature with burning red eyes.";
        field_e = "You woke the sleeping dragon!";
    }
}
