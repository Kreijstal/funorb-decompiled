/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class MouseWheelInput {
    static int[] field_b;
    static String[] field_g;
    static AccountRequestState field_c;
    static String field_e;
    static boolean field_d;
    static int field_a;
    static int[] field_f;

    final static CoverageBitmapFont loadSpriteFontByName(String param0, String param1, boolean param2, ResourceArchive param3, ResourceArchive param4) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        CoverageBitmapFont stackIn_2_0 = null;
        CoverageBitmapFont stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2) {
            stackIn_2_0 = (CoverageBitmapFont) null;
            return stackIn_2_0;
          }
          var5_int = param4.getGroupIdByName(param0, (byte) -89);
          var6 = param4.getFileIdByName(param1, -27964, var5_int);
          stackIn_4_0 = ModalDialogHost.loadSpriteFontById(var6, var5_int, param4, param3, 96);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("ee.G(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param4 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    abstract int pollRotation(int param0);

    final static void runLoadingFrameHook(int param0) {
        if (param0 != 95) {
          RgbSprite var2 = (RgbSprite) null;
          MouseWheelInput.padSpriteToFourPixelAlignment((byte) -44, (RgbSprite) null);
        }
    }

    final static void writeAppletSettingsCookie(String param0, int param1, java.applet.Applet param2) {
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
          RgbSprite var6 = null;
          String var7 = null;
          String var8 = null;
          String var5Lifetime1;
          String var5Lifetime2;
          String var5Lifetime3;
          String var5Lifetime4;
          String var5Lifetime5;
          String var5Lifetime6;
          try {
            AccountServiceResult.field_a = param0;
            try {
              var7 = param2.getParameter("cookieprefix");
              var5 = var7;
              var5Lifetime1 = var7;
              var4 = param2.getParameter("cookiehost");
              var5Lifetime2 = var4;
              var5Lifetime3 = var4;
              var8 = var7 + "settings=" + param0 + "; version=1; path=/; domain=" + var4;
              var5Lifetime4 = var8;
              var5Lifetime5 = var8;
              if (param1 != -11971) {
                var6 = (RgbSprite) null;
                MouseWheelInput.padSpriteToFourPixelAlignment((byte) -4, (RgbSprite) null);
              }
              if (param0.length() == 0) {
                var5Lifetime6 = var8 + "; Expires=Thu, 01-Jan-1970 00:00:00 GMT; Max-Age=0";
              } else {
                var5Lifetime6 = var8 + "; Expires=" + IndexedSpriteState.formatCookieExpiryDate(ClientTimingSupport.correctedCurrentTimeMillis(0) + 94608000000L, (byte) 28) + "; Max-Age=" + 94608000L;
              }
              JavaScriptBridge.evaluate("document.cookie=\"" + var5Lifetime6 + "\"", param2, param1 ^ 23345);
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3 = decompiledCaughtException;
            }
            BrowserNavigationSupport.updateBrowserNavigationLinks(false, param2);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var3_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_13_0 = var3_ref;
            stackIn_13_1 = new StringBuilder().append("ee.H(");
            if (param0 == null) {
              stackIn_14_2 = "null";
            } else {
              stackIn_14_2 = "{...}";
            }
            stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_17_2 = "null";
            } else {
              stackIn_17_2 = "{...}";
            }
            throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(int param0) {
        int var1 = -86 % ((64 - param0) / 50);
        field_c = null;
        field_f = null;
        field_g = null;
        field_e = null;
        field_b = null;
    }

    final static void padSpriteToFourPixelAlignment(byte param0, RgbSprite param1) {
        int var7 = 0;
        int var8 = 0;
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var9 = 0;
        var9 = Lexicominos.field_L ? 1 : 0;
        try {
          if ((3 & (param1.field_u | param1.field_p | param1.field_s | param1.field_w)) == 0) {
            return;
          }
          if (param0 != -102) {
            MouseWheelInput.isDisplayNameCharacter(31, '\177');
          }
          var2_int = (3 & param1.field_s) + param1.field_p;
          var3 = (param1.field_w & 3) + param1.field_u;
          var2_int = var2_int + (4 - (3 & var2_int));
          var3 = 4 - (var3 & 3) + var3;
          var4 = new int[var2_int * var3];
          var5 = 0;
          var6 = (3 & param1.field_w) * var2_int + (param1.field_s & 3);
          for (var7 = 0; var7 < param1.field_u; var7++) {
            for (var8 = 0; var8 < param1.field_p; var8++) {
              incrementValue$0 = var6;
              var6++;
              incrementValue$1 = var5;
              var5++;
              var4[incrementValue$0] = param1.field_y[incrementValue$1];
            }
            var6 = var6 + (-param1.field_p + var2_int);
          }
          param1.field_p = var2_int;
          param1.field_u = var3;
          param1.field_y = var4;
          param1.field_s = param1.field_s & -4;
          param1.field_w = param1.field_w & -4;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("ee.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    abstract void attach(boolean param0, java.awt.Component param1);

    abstract void detach(int param0, java.awt.Component param1);

    final static String formatArchiveLoadingProgress(byte param0, String param1, String param2, ResourceArchive param3) {
        RuntimeException var4 = null;
        java.applet.Applet var5 = null;
        String stackIn_3_0 = null;
        String stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param3.ensureIndexLoaded(104)) {
            stackIn_3_0 = (String) (param1);
            return stackIn_3_0;
          }
          if (param0 < 123) {
            var5 = (java.applet.Applet) null;
            MouseWheelInput.writeAppletSettingsCookie((String) null, 36, (java.applet.Applet) null);
          }
          stackIn_7_0 = param2 + " - " + param3.getArchiveLoadPercent(false) + "%";
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("ee.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final static boolean isDisplayNameCharacter(int param0, char param1) {
        int var2;
        if (Character.isISOControl(param1)) {
          return false;
        }
        if (AppletCanvasSupport.isAsciiLetterOrDigit((byte) -16, param1)) {
          return true;
        }
        if (param1 != 45 &&
          160 != param1 &&
          param1 != 32) {
          if (95 == param1) {
            return true;
          }
          var2 = -12 % ((-54 - param0) / 63);
          return false;
        }
        return true;
    }

    static {
        field_f = new int[8192];
        field_d = false;
        field_b = new int[8192];
        field_e = "Waiting for animations";
    }
}
