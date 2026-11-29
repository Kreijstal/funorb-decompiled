/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class AppletNavigationAndCookies {
    static Calendar field_a;

    final static void writeAppletSettingsCookie(int param0, String param1, java.applet.Applet param2) {
        try {
          RuntimeException stackIn_13_0 = null;
          StringBuilder stackIn_13_1 = null;
          String stackIn_14_2 = null;
          StringBuilder stackIn_16_1 = null;
          String stackIn_17_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var3 = null;
          RuntimeException var3_ref = null;
          String var4 = null;
          String var5 = null;
          String var6 = null;
          String var7 = null;
          String var5Lifetime1;
          String var5Lifetime2;
          String var5Lifetime3;
          String var5Lifetime4;
          String var5Lifetime5;
          String var5Lifetime6;
          try {
            AgeValidator.field_j = param1;
            try {
              var6 = param2.getParameter("cookieprefix");
              var5 = var6;
              var5Lifetime1 = var6;
              var4 = param2.getParameter("cookiehost");
              var5Lifetime2 = var4;
              var5Lifetime3 = var4;
              var7 = var6 + "settings=" + param1 + "; version=1; path=/; domain=" + var4;
              var5Lifetime4 = var7;
              var5Lifetime5 = var7;
              if (param0 != 0) {
                AppletNavigationAndCookies.clearCookieDateCalendar(28);
              }
              if (param1.length() != 0) {
                var5Lifetime6 = var7 + "; Expires=" + SoftwareMesh.formatCookieExpiryDate(ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0) + 94608000000L, (byte) -122) + "; Max-Age=" + 94608000L;
              } else {
                var5Lifetime6 = var7 + "; Expires=Thu, 01-Jan-1970 00:00:00 GMT; Max-Age=0";
              }
              JavaScriptBridge.evaluate(-124, "document.cookie=\"" + var5Lifetime6 + "\"", param2);
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3 = decompiledCaughtException;
            }
            AppletLinksAndLoginPanel.updateAppletWebsiteLinks(param0 ^ 9507, param2);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var3_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_13_0 = var3_ref;
            stackIn_13_1 = new StringBuilder().append("v.D(").append(param0).append(',');
            if (param1 == null) {
              stackIn_14_2 = "null";
            } else {
              stackIn_14_2 = "{...}";
            }
            stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
            if (param2 == null) {
              stackIn_17_2 = "null";
            } else {
              stackIn_17_2 = "{...}";
            }
            throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static int computeCrc32Prefix(byte[] param0, int param1, byte param2) {
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 40) {
            field_a = (Calendar) null;
          }
          stackIn_3_0 = GameSessionSummary.computeCrc32(0, (byte) 93, param1, param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("v.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void loadStartupLogoFinalFrame(byte param0, ResourceArchive param1) {
        Sprite var2 = null;
        int var3 = 0;
        int var4 = 0;
        try {
          var2 = new Sprite(param1.getFileByName("", (byte) 91, "final_frame.jpg"), (java.awt.Component) ((Object) AchievementNotice.field_k));
          var3 = var2.field_n;
          var4 = var2.field_m;
          DialogAndOverlayRendering.pushRasterState((byte) 45);
          ClientExceptionFactory.field_c = new Sprite(var3, var4 * 3 / 4);
          ClientExceptionFactory.field_c.bindAsRenderTarget();
          var2.drawOpaque(0, 0);
          if (param0 < 86) {
            field_a = (Calendar) null;
          }
          LoginPacketAndOverlayResources.field_e = new Sprite(var3, -ClientExceptionFactory.field_c.field_m + var4);
          LoginPacketAndOverlayResources.field_e.bindAsRenderTarget();
          var2.drawOpaque(0, -ClientExceptionFactory.field_c.field_m);
          LoginPacketAndOverlayResources.field_e.field_l = ClientExceptionFactory.field_c.field_m;
          SingleChildWidgetContainer.restoreGraphicsState(true);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "v.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearCookieDateCalendar(int param0) {
        field_a = null;
        if (param0 != 17320) {
          java.applet.Applet var2 = (java.applet.Applet) null;
          AppletNavigationAndCookies.writeAppletSettingsCookie(-107, (String) null, (java.applet.Applet) null);
        }
    }

    final static void openSupportPage(byte param0, java.applet.Applet param1) {
        try {
          java.net.URL var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          java.applet.Applet var3 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              var2 = new java.net.URL(param1.getCodeBase(), "tosupport.ws");
              if (param0 != -67) {
                var3 = (java.applet.Applet) null;
                AppletNavigationAndCookies.openSupportPage((byte) -68, (java.applet.Applet) null);
              }
              param1.getAppletContext().showDocument(NameSuggestionsPanel.applyAppletSessionSettingsToUrl(param1, (byte) -95, var2), "_top");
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
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("v.C(").append(param0).append(',');
            if (param1 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_a = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
    }
}
