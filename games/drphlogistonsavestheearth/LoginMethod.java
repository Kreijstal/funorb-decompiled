/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginMethod {
    static String[] field_b;
    static IndexedSprite[] field_d;
    static LevelSession field_a;
    static IndexedSprite[] field_c;
    static int field_e;
    private String field_f;

    final void rememberLoginMethod(java.applet.Applet param0, byte param1) {
        try {
          DropTargetWidgetContainer.writeBrowserCookie(0, this.field_f, 31536000L, param0, "jagex-last-login-method");
          if (param1 != -50) {
            LoginMethod.resetStaticState(88);
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "sd.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void resetStaticState(int param0) {
        field_c = null;
        if (param0 == 2) {
          field_a = null;
          field_b = null;
          field_d = null;
          return;
        }
        field_e = 123;
        field_a = null;
        field_b = null;
        field_d = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final boolean matchesLoginMethod(String param0, int param1) {
        RuntimeException var3 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= 100) {
            stackIn_4_0 = this.field_f.equals(param0);
            return stackIn_4_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("sd.B(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void showConnectionProgressDialog(byte param0) {
        PcmResampler.field_c.closeAllDialogs(300);
        if (null == ClientDisplaySupport.field_g) {
          ClientDisplaySupport.field_g = new ProgressDialog(PcmResampler.field_c, SpriteGeometry.field_u);
          PcmResampler.field_c.showDialog((byte) -95, (UiWidget) (ClientDisplaySupport.field_g));
          if (param0 != -124) {
            field_e = 33;
            return;
          }
          return;
        }
        PcmResampler.field_c.showDialog((byte) -95, (UiWidget) (ClientDisplaySupport.field_g));
        if (param0 == -124) {
          return;
        }
        field_e = 33;
    }

    LoginMethod(String param0) {
        try {
          this.field_f = param0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "sd.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = 2;
    }
}
