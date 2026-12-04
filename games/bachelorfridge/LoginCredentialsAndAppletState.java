/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginCredentialsAndAppletState extends LoginSupportBase {
    static UiComponent field_d;
    static String field_g;
    static int field_c;
    static int[] field_e;
    static java.applet.Applet field_f;

    final static int getSpriteScalingPreset(int param0, int param1) {
        if (param1 != 60) {
          return 32;
        }
        if (param0 <= 0) {
          return 0;
        }
        if (param0 <= 4) {
          return param0 < 3 ? param0 + 2 : -2 + param0;
        }
        return 0;
    }

    public static void releaseStatics(int param0) {
        field_e = null;
        field_f = null;
        field_g = null;
        if (param0 != -5) {
          return;
        }
        field_d = null;
    }

    final static LoginCredentials createLoginCredentials(long param0, boolean param1, String param2, String param3, byte param4) {
        RuntimeException var6 = null;
        AlternateUsernameCredentials stackIn_5_0 = null;
        EmailLoginCredentials stackIn_7_0 = null;
        LoginCredentials stackIn_10_0 = null;
        EncodedUsernameCredentials stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 0L &&
            param2 != null) {
            stackIn_7_0 = new EmailLoginCredentials(param2, param3);
            return (LoginCredentials) ((Object) stackIn_7_0);
          }
          if (param1) {
            stackIn_5_0 = new AlternateUsernameCredentials(param0, param3);
            return (LoginCredentials) ((Object) stackIn_5_0);
          }
          if (param4 >= 41) {
            stackIn_12_0 = new EncodedUsernameCredentials(param0, param3);
            return (LoginCredentials) ((Object) stackIn_12_0);
          }
          stackIn_10_0 = (LoginCredentials) null;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_15_0 = var6;
          stackIn_15_1 = new StringBuilder().append("ov.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param3 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_g = null;
        field_e = new int[]{100, 60, 30, 10};
    }
}
