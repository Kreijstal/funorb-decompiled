/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginMethod {
    static int field_d;
    static StartupResourceLoader field_c;
    static int field_b;
    static String field_e;
    private String field_a;

    final static PcmStreamMixer getSoundEffectMixer(byte param0) {
        int var1 = 126 % ((24 - param0) / 47);
        return DisplayNameAndTextResources.field_a;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final void rememberLoginMethod(java.applet.Applet param0, int param1) {
        try {
          ClientConnectionState.writeBrowserCookie(param1, 31536000L, "jagex-last-login-method", this.field_a, param0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "kh.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void drawRootWidgetTree(int param0, boolean param1) {
        ResourceArchive.field_f.drawAllLayers(0, -46, 0);
        if (param0 > -28) {
          LoginMethod.getSoundEffectMixer((byte) 88);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_e = null;
        if (param0 != 0) {
          field_e = (String) null;
        }
    }

    final boolean matchesToken(String param0, int param1) {
        RuntimeException var3 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 0) {
            field_d = -51;
          }
          stackIn_3_0 = this.field_a.equals(param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("kh.D(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    LoginMethod(String param0) {
        try {
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "kh.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = "Loading music";
    }
}
