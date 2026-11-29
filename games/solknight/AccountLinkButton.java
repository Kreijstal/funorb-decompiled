/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountLinkButton extends InteractiveWidget {
    int field_I;
    static char[] field_N;
    private int field_K;
    static String field_J;
    private GrowableIntArray field_M;
    int field_L;

    final int getSliderTickPosition(int param0, int param1) {
        int var3 = 0 / ((-49 - param1) / 44);
        if (param0 < 0) {
          return -1;
        }
        if (param0 < this.field_M.size(100)) {
          return this.field_M.get((byte) 43, param0);
        }
        return -1;
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 < 32) {
          return;
        }
        field_N = null;
        field_J = null;
    }

    final static AccountValidationResult createAccountValidationResult(String param0, boolean param1) {
        RuntimeException var2 = null;
        AccountValidationResult stackIn_2_0 = null;
        AccountValidationResult stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1) {
            stackIn_4_0 = new AccountValidationResult(param0);
            return stackIn_4_0;
          }
          stackIn_2_0 = (AccountValidationResult) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("hh.H(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final int getSliderRange(int param0) {
        if (param0 != -3) {
          return 14;
        }
        return this.field_K;
    }

    final boolean pointerPressed(int param0, int param1, boolean param2, int param3, int param4, int param5, UiWidget param6) {
        int var12 = 0;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var13 = 0;
        int var14 = 0;
        var14 = SolKnight.field_L ? 1 : 0;
        try {
          if (!super.pointerPressed(param0, param1, param2, param3, param4, param5, param6)) {
            return false;
          }
          var8_int = param3 - param1 - this.field_I;
          var9 = -(2 * this.field_I) + this.field_t;
          if (var9 < var8_int) {
            var8_int = var9;
          }
          if (var8_int < 0) {
            var8_int = 0;
          }
          var8_int = var8_int * this.field_K / var9;
          if (1 == param0) {
            this.field_M.append(-120, var8_int);
          } else {
            if (param0 == 2) {
              var10 = 2147483647;
              var11 = -1;
              for (var12 = 0; this.field_M.size(120) > var12; var12++) {
                var13 = this.field_M.get((byte) 43, var12) - var8_int;
                var13 = var13 * var13;
                if (var10 > var13) {
                  var10 = var13;
                  var11 = var12;
                }
              }
              if (var11 < 0) {
                return true;
              }
              this.field_M.removeAt(true, var11);
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_26_0 = var8;
          stackIn_26_1 = new StringBuilder().append("hh.S(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
        }
    }

    final int getSliderTickCount(int param0) {
        int var2 = 4 / ((19 - param0) / 61);
        return this.field_M.size(110);
    }

    final static String readSavedAppletSettings(boolean param0, java.applet.Applet param1) {
        try {
          int var6 = 0;
          String var3 = null;
          String var4 = null;
          String[] var5 = null;
          int var7 = 0;
          int var8 = 0;
          String var9 = null;
          String stackIn_5_0 = null;
          int stackIn_5_1 = 0;
          boolean stackIn_6_2 = false;
          String stackIn_11_0 = null;
          String stackIn_17_0 = null;
          String stackIn_19_0 = null;
          RuntimeException stackIn_22_0 = null;
          StringBuilder stackIn_22_1 = null;
          String stackIn_23_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          RuntimeException var2_ref = null;
          var8 = SolKnight.field_L ? 1 : 0;
          try {
            try {
              var9 = param1.getParameter("cookieprefix");
              var3 = var9 + "settings";
              if (param0) {
                AccountLinkButton.clearStaticReferences((byte) -44);
              }
              var4 = (String) (JavaScriptBridge.callWithoutArguments(param1, "getcookies", (byte) 116));
              stackIn_5_0 = var4;
              stackIn_5_1 = 59;
              stackIn_6_2 = !(param0);
              var5 = LoginOptionsAndTextSupport.splitByDelimiterWithIntDelimiter(stackIn_5_0, stackIn_5_1, stackIn_6_2);
              for (var6 = 0; var5.length > var6; var6++) {
                var7 = var5[var6].indexOf('=');
                if (0 <= var7 &&
                  var5[var6].substring(0, var7).trim().equals(var3)) {
                  stackIn_11_0 = var5[var6].substring(var7 + 1).trim();
                  return stackIn_11_0;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = decompiledCaughtException;
            }
            if (MenuPainterAndWeaponResources.field_i == null) {
              stackIn_19_0 = param1.getParameter("settings");
              return stackIn_19_0;
            }
            stackIn_17_0 = MenuPainterAndWeaponResources.field_i;
            return stackIn_17_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_22_0 = var2_ref;
            stackIn_22_1 = new StringBuilder().append("hh.D(").append(param0).append(',');
            if (param1 == null) {
              stackIn_23_2 = "null";
            } else {
              stackIn_23_2 = "{...}";
            }
            throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private AccountLinkButton() throws Throwable {
        throw new Error();
    }

    static {
        field_N = new char[]{(char)32, (char)160, (char)95, (char)45, (char)224, (char)225, (char)226, (char)228, (char)227, (char)192, (char)193, (char)194, (char)196, (char)195, (char)232, (char)233, (char)234, (char)235, (char)200, (char)201, (char)202, (char)203, (char)237, (char)238, (char)239, (char)205, (char)206, (char)207, (char)242, (char)243, (char)244, (char)246, (char)245, (char)210, (char)211, (char)212, (char)214, (char)213, (char)249, (char)250, (char)251, (char)252, (char)217, (char)218, (char)219, (char)220, (char)231, (char)199, (char)255, (char)376, (char)241, (char)209, (char)223};
        field_J = "Login: ";
    }
}
