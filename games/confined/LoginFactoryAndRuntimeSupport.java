/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginFactoryAndRuntimeSupport extends IntrusiveNode {
    static int field_n;
    static int field_m;

    final static LoginCredentials createLoginCredentials(int param0, long param1, boolean param2, String param3, String param4) {
        RuntimeException var6 = null;
        AlternateNameLoginCredentials stackIn_6_0 = null;
        EmailLoginCredentials stackIn_8_0 = null;
        EncodedNameLoginCredentials stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == 0L &&
            param3 != null) {
            stackIn_8_0 = new EmailLoginCredentials(param3, param4);
            return (LoginCredentials) ((Object) stackIn_8_0);
          }
          if (param2) {
            stackIn_6_0 = new AlternateNameLoginCredentials(param1, param4);
            return (LoginCredentials) ((Object) stackIn_6_0);
          }
          if (param0 != -26547) {
            field_n = 56;
          }
          stackIn_12_0 = new EncodedNameLoginCredentials(param1, param4);
          return (LoginCredentials) ((Object) stackIn_12_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_15_0 = var6;
          stackIn_15_1 = new StringBuilder().append("g.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param4 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final static void recordMaximumHeapMegabytes(int param0) {
        try {
          Throwable decompiledCaughtException = null;
          java.lang.reflect.Method var1 = null;
          Exception var1_ref = null;
          Runtime var2 = null;
          Throwable var2_ref = null;
          Long var3 = null;
          Object[] var4 = null;
          try {
            var1 = Runtime.class.getMethod("maxMemory", new Class[]{});
            if (var1 != null) {
              try {
                var2 = Runtime.getRuntime();
                var4 = (Object[]) null;
                var3 = (Long) (var1.invoke((Object) (var2), (Object[]) null));
                RegistrationAgreementPane.field_H = (int)(var3.longValue() / 1048576L) + 1;
              } catch (java.lang.Throwable decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var2_ref = decompiledCaughtException;
              }
            }
            if (param0 != -1) {
              field_n = -78;
              return;
            }
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var1_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private LoginFactoryAndRuntimeSupport() throws Throwable {
        throw new Error();
    }

    static {
    }
}
