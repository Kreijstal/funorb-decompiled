/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenNoticeType {
    static int field_e;
    static int[] field_a;
    static long field_c;
    static UiTheme field_b;
    static String field_d;

    final static RgbSprite loadFirstRgbSpriteById(int param0, ResourceArchive param1, int param2, boolean param3) {
        RuntimeException var4 = null;
        Object stackIn_2_0 = null;
        RgbSprite stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!RankingAndClientResources.decodeSpriteSheetFromArchive(param2, param0, param1, (byte) 119)) {
            stackIn_2_0 = null;
            return (RgbSprite) (stackIn_2_0);
          }
          if (param3) {
            field_b = (UiTheme) null;
          }
          stackIn_6_0 = QuickChatPhraseArchive.buildFirstDecodedRgbSprite(255);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("ci.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void openServerListPage(java.applet.Applet param0, boolean param1) {
        try {
          java.net.URL var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          RuntimeException stackIn_7_0 = null;
          StringBuilder stackIn_7_1 = null;
          String stackIn_8_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              var2 = new java.net.URL(param0.getCodeBase(), "toserverlist.ws");
              param0.getAppletContext().showDocument(WidgetAppearance.applyAppletContextToUrl(var2, (byte) -33, param0), "_top");
              if (param1) {
                return;
              }
              field_d = (String) null;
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
            stackIn_7_0 = var2_ref2;
            stackIn_7_1 = new StringBuilder().append("ci.C(");
            if (param0 == null) {
              stackIn_8_2 = "null";
            } else {
              stackIn_8_2 = "{...}";
            }
            throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void writeAppletSessionCookie(java.applet.Applet param0, String param1, int param2) {
        try {
          String var6 = null;
          String var4 = null;
          String var7 = null;
          String var5 = null;
          try {
            SpatialSoundSource.field_v = param1;
            try {
              var6 = param0.getParameter("cookieprefix");
              var4 = param0.getParameter("cookiehost");
              var7 = var6 + "session=" + param1 + "; version=1; path=/; domain=" + var4;
              var5 = var7;
              if (param1.length() == 0) {
                var5 = var7 + "; Expires=Thu, 01-Jan-1970 00:00:00 GMT; Max-Age=0";
              }
              JavaScriptBridge.evaluate(param0, true, "document.cookie=\"" + var5 + "\"");
            } catch (Throwable throwable) {
            }
            SingleChildWidgetContainer.updateBrowserNavigationLinks(44, param0);
            int var3_int = 66 / ((param2 + 19) / 55);
          } catch (RuntimeException runtimeException) {
            throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ci.D(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearAccountArtworkStatics(byte param0) {
        if (param0 == -102) {
          field_b = null;
          field_a = null;
          field_d = null;
          return;
        }
        java.applet.Applet var2 = (java.applet.Applet) null;
        FullscreenNoticeType.openServerListPage((java.applet.Applet) null, true);
        field_b = null;
        field_a = null;
        field_d = null;
    }

    final static String getPendingAccountPageTarget(byte param0) {
        int var1 = 59 % ((param0 - 71) / 45);
        return ArchiveRequest.field_s;
    }

    static {
        field_d = "Missiles";
    }
}
