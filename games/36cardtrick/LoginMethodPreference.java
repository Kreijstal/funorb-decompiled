/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginMethodPreference {
    static BinaryBitmapFont field_b;
    static int field_c;
    private String field_a;

    final static int advanceAccountRegistrationRequest(boolean param0, String param1, String param2, int param3, String param4, boolean param5, int param6) {
        AccountRequestText var7 = null;
        RuntimeException var7_ref = null;
        AccountRequestText var8 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var7 = new AccountRequestText(param1);
          if (!param5) {
            field_b = (BinaryBitmapFont) null;
          }
          var8 = new AccountRequestText(param2);
          stackIn_3_0 = ValidationStatusWidget.advanceAccountServiceRequest(param4, var7, var8, param6, param3, 18, param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_6_0 = var7_ref;
          stackIn_6_1 = new StringBuilder().append("qa.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final static FullscreenFocusCanvas createFullscreenCanvas(int param0, int param1, int param2, int param3, PlatformTaskDispatcher param4, int param5) {
        java.awt.Frame var6 = null;
        RuntimeException var6_ref = null;
        FullscreenFocusCanvas var7 = null;
        java.awt.Frame var8 = null;
        FullscreenFocusCanvas stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != 17651) {
            LoginMethodPreference.alignLengthToEightBytes(-42, -119);
          }
          var8 = StandardContentDialog.tryEnterFullscreenMode(param2, -3428, param4, param5, param0, param1);
          var6 = var8;
          if (var8 == null) {
            return null;
          }
          var7 = new FullscreenFocusCanvas();
          var7.fullscreenFrame = var8;
          var7.fullscreenFrame.add((java.awt.Component) ((Object) var7));
          var7.setBounds(0, 0, param5, param1);
          var7.addFocusListener(var7);
          var7.requestFocus();
          stackIn_6_0 = var7;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_9_0 = var6_ref;
          stackIn_9_1 = new StringBuilder().append("qa.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param5).append(')').toString());
        }
    }

    LoginMethodPreference(String param0) {
        try {
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "qa.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static int[] widenUnsignedShortArray(int param0, short[] param1) {
        int var3 = 0;
        int[] var2 = null;
        RuntimeException var2_ref = null;
        int var4 = 0;
        String var5 = null;
        int[] var6 = null;
        int[] stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Main.field_T;
        try {
          var6 = new int[param1.length];
          var2 = var6;
          if (param0 > -32) {
            var5 = (String) null;
            LoginMethodPreference.advanceAccountRegistrationRequest(false, (String) null, (String) null, -53, (String) null, true, -83);
          }
          for (var3 = 0; var3 < param1.length; var3++) {
            var6[var3] = ScoreRowDecoder.bitwiseAnd(65535, (int) param1[var3]);
          }
          stackIn_7_0 = var2;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_10_0 = var2_ref;
          stackIn_10_1 = new StringBuilder().append("qa.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final void rememberLoginMethod(java.applet.Applet param0, int param1) {
        try {
          HighscoreRequest.writeExpiringAppletCookie(31536000L, 126, "jagex-last-login-method", this.field_a, param0);
          if (param1 != 0) {
            this.field_a = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "qa.H(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -31) {
          field_b = (BinaryBitmapFont) null;
        }
        field_b = null;
    }

    final boolean matchesLoginMethod(boolean param0, String param1) {
        RuntimeException var3 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            LoginMethodPreference.alignLengthToEightBytes(8, 57);
          }
          stackIn_3_0 = this.field_a.equals(param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("qa.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static int alignLengthToEightBytes(int param0, int param1) {
        int var2 = 0;
        if ((7 & param0) != 0) {
          var2 = -(7 & param0) + 8;
        }
        int var3 = var2 + param0;
        if (param1 != 8) {
          field_b = (BinaryBitmapFont) null;
        }
        return var3;
    }

    final static void attachMouseListeners(java.awt.Component param0, byte param1) {
        try {
          int var2_int = -45 % ((46 - param1) / 47);
          param0.addMouseListener(DropTargetWidgetContainer.field_B);
          param0.addMouseMotionListener(DropTargetWidgetContainer.field_B);
          param0.addFocusListener(DropTargetWidgetContainer.field_B);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "qa.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_c = 0;
    }
}
