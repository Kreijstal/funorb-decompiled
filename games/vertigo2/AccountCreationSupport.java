/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationSupport {
    static String field_c;
    static int field_b;
    static String[] field_f;
    static short field_a;
    static String field_d;
    static int field_e;
    static boolean field_g;

    final static int pollAccountCreationWithTextInputs(String param0, int param1, int param2, int param3, String param4, String param5, boolean param6) {
        AccountFormValue var7 = null;
        RuntimeException var7_ref = null;
        AccountFormValue var8 = null;
        String var9 = null;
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
          var7 = new AccountFormValue(param4);
          if (param1 != -1) {
            var9 = (String) null;
            AccountCreationSupport.pollAccountCreationWithTextInputs((String) null, -93, -32, -91, (String) null, (String) null, true);
          }
          var8 = new AccountFormValue(param5);
          stackIn_3_0 = RasterTextOverlay.pollAccountCreationProtocol(false, param2, var7, param3, param0, param6, var8);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_6_0 = var7_ref;
          stackIn_6_1 = new StringBuilder().append("sk.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param5 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param6).append(')').toString());
        }
    }

    public static void resetStaticState(byte param0) {
        field_c = null;
        field_f = null;
        field_d = null;
        if (param0 != 0) {
          field_a = (short) -123;
        }
    }

    static {
        field_a = (short) 0;
        field_d = "This game is full.";
        field_e = -1;
        field_c = "Honour";
        field_f = new String[]{null, "To store your progress, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and score, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue."};
    }
}
