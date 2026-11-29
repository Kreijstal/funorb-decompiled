/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountAndGraphicsLoadingResources {
    static LoginMethod field_d;
    static int field_a;
    static ClientConnectionState field_e;
    static String field_f;
    static ClientConnectionState field_b;
    static String field_c;
    static String field_h;
    static boolean field_g;

    final static int parseDecimalInt(int param0, CharSequence param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -6 % ((-31 - param0) / 63);
          stackIn_1_0 = PasswordValidator.parseIntInRadix(10, true, param1, (byte) 126);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("aa.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 == 0) {
          field_e = null;
          field_d = null;
          field_f = null;
          field_h = null;
          field_b = null;
          return;
        }
        CharSequence var2 = (CharSequence) null;
        AccountAndGraphicsLoadingResources.parseDecimalInt(65, (CharSequence) null);
        field_e = null;
        field_d = null;
        field_f = null;
        field_h = null;
        field_b = null;
    }

    static {
        field_a = 0;
        field_d = new LoginMethod("email");
        field_f = "Loading graphics";
        field_e = new ClientConnectionState();
        field_b = new ClientConnectionState();
        field_c = "Your email address is used to identify this account";
        field_h = "Achievements";
        field_g = false;
    }
}
