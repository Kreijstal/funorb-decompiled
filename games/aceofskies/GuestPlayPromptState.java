/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GuestPlayPromptState {
    static BlendFactorAndModelDecodeSupport field_a;
    static int field_b;
    static EmailValidationError field_d;
    static String field_c;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        if (param0 != -12546) {
          return;
        }
        field_c = null;
        field_a = null;
    }

    final static int parseDecimalInteger(CharSequence param0, byte param1) {
        String stackIn_7_2 = null;
        try {
          if (param1 != 38) {
            field_d = (EmailValidationError) null;
          }
          int stackIn_3_0 = OpenGlIndexBuffer.parseIntInRadix(10, true, -98, param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var2;
          StringBuilder stackIn_6_1 = new StringBuilder().append("td.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_a = new BlendFactorAndModelDecodeSupport();
        field_d = new EmailValidationError();
        field_c = "Play the game without logging in just yet";
    }
}
