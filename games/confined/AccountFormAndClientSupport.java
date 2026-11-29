/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountFormAndClientSupport {
    static FieldValidationStatus field_e;
    static java.awt.Canvas field_b;
    static String[] field_d;
    static EmailAvailabilityQuery field_a;
    static String field_c;

    public static void clearStaticReferences(boolean param0) {
        field_c = null;
        field_b = null;
        field_d = null;
        field_a = null;
        field_e = null;
        if (param0) {
          field_d = (String[]) null;
        }
    }

    final static String getProgressStoragePrompt(boolean param0, boolean param1, int param2, boolean param3) {
        int var4 = param2;
        if (param0) {
          var4 += 4;
          if (param1) {
            var4 += 2;
          }
          if (param3) {
            var4++;
            return ConfirmedEmailAvailabilityValidator.field_k[var4];
          }
          return ConfirmedEmailAvailabilityValidator.field_k[var4];
        }
        if (param1) {
          var4 += 2;
        }
        if (!param3) {
          return ConfirmedEmailAvailabilityValidator.field_k[var4];
        }
        var4++;
        return ConfirmedEmailAvailabilityValidator.field_k[var4];
    }

    final static void setTooltipAnchor(int param0, int param1, int param2) {
        RichTextLayout.field_t = param2;
        if (param1 > -5) {
          field_c = (String) null;
          AcceleratingProjectile.field_Q = param0;
          return;
        }
        AcceleratingProjectile.field_Q = param0;
    }

    final static SocketConnector createProxySocketConnector(int param0, int param1, String param2) {
        ProxySocketConnector var3 = null;
        RuntimeException var3_ref = null;
        ProxySocketConnector stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new ProxySocketConnector();
          if (param0 != 12) {
            field_d = (String[]) null;
          }
          ((SocketConnector) ((Object) var3)).field_b = param2;
          ((SocketConnector) ((Object) var3)).field_c = param1;
          stackIn_3_0 = var3;
          return (SocketConnector) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("fb.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_e = new FieldValidationStatus();
        field_d = new String[10];
    }
}
