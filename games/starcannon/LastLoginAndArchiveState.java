/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LastLoginAndArchiveState {
    static int[] field_c;
    static int field_d;
    static ResourceArchive field_b;
    int field_e;
    static String field_a;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 != 21367) {
          return;
        }
        field_a = null;
        field_b = null;
    }

    final static void setRequestedDisplayName(String param0, int param1) {
        try {
          RegistrationAndArchiveErrorText.field_c = param0;
          if (param1 != 8192) {
            field_d = -99;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "kl.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static LoginMethodCookie readRememberedLoginMethod(java.applet.Applet param0, byte param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        LoginMethodCookie[] var3 = null;
        int var4 = 0;
        LoginMethodCookie var5 = null;
        java.applet.Applet var6 = null;
        LoginMethodCookie stackIn_2_0 = null;
        LoginMethodCookie stackIn_9_0 = null;
        LoginMethodCookie stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = LoginFieldRenderer.getCookieValue("jagex-last-login-method", param0, (byte) 120);
          if (var2 == null) {
            stackIn_2_0 = IntrusiveNodeHashTable.field_c;
            return stackIn_2_0;
          }
          if (param1 != 84) {
            var6 = (java.applet.Applet) null;
            LastLoginAndArchiveState.readRememberedLoginMethod((java.applet.Applet) null, (byte) -97);
          }
          var3 = AccountCreationPhaseAndText.listLoginMethodPreferences((byte) 35);
          var4 = 0;
          while (true) {
            if (var4 >= var3.length) {
              stackIn_12_0 = IntrusiveNodeHashTable.field_c;
              return stackIn_12_0;
            }
            var5 = var3[var4];
            if (!var5.matchesLoginMethod(var2, -124)) {
              var4++;
              continue;
            }
            break;
          }
          stackIn_9_0 = var5;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_15_0 = var2_ref;
          stackIn_15_1 = new StringBuilder().append("kl.C(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_c = new int[8192];
    }
}
