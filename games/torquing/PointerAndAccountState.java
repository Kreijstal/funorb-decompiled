/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PointerAndAccountState {
    static AccountConnectionPhase field_a;
    static String[] field_e;
    static boolean field_c;
    static volatile int field_b;
    static AccountServiceResult field_d;

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_d = null;
        field_a = null;
        if (param0 < 35) {
          field_d = (AccountServiceResult) null;
        }
    }

    final static short[] copyShortPrefix(int param0, short[] param1, byte param2) {
        short[] var3 = null;
        RuntimeException var3_ref = null;
        short[] var4 = null;
        short[] stackIn_2_0 = null;
        short[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 60) {
            stackIn_2_0 = (short[]) null;
            return stackIn_2_0;
          }
          var4 = new short[param0];
          var3 = var4;
          ArrayBlockSupport.copy(param1, 0, var4, 0, param0);
          stackIn_4_0 = var4;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_7_0 = var3_ref;
          stackIn_7_1 = new StringBuilder().append("qi.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(')').toString());
        }
    }

    static {
        field_c = true;
        field_b = -1;
        field_a = new AccountConnectionPhase();
    }
}
