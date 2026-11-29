/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountTextInput {
    static String[][] field_d;
    static String[] field_f;
    static String[][] field_g;
    static Sprite[] field_a;
    static MouseWheelInput field_e;
    private boolean field_h;
    static int field_c;
    private String field_b;
    static int field_i;

    public static void clearStaticReferences(int param0) {
        field_g = (String[][]) null;
        field_e = null;
        field_f = null;
        if (param0 != -1) {
          return;
        }
        field_d = (String[][]) null;
        field_a = null;
    }

    final boolean shouldSubmitText(byte param0) {
        if (param0 <= 26) {
          return true;
        }
        return this.field_h;
    }

    final String getText(byte param0) {
        int var2 = 16 / ((-65 - param0) / 32);
        return this.field_b;
    }

    AccountTextInput(String param0) {
        this(param0, false);
    }

    final static void computeJustifiedCaretPositions(BitmapFont param0, String param1, int param2, int param3, TextLineMetrics param4) {
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        var9 = MinerDisturbance.field_ab;
        try {
          var5_int = 0;
          var6 = -1;
          var7 = 1;
          if (param3 != -19453) {
            return;
          }
          while (var7 < param1.length()) {
            var8 = param1.charAt(var7);
            if (var8 == 60) {
              var6 = param4.field_d[0] + (var5_int >> 8) + param0.stringWidth(param1.substring(0, var7));
            }
            if (var6 != -1) {
              param4.field_d[var7] = var6;
            } else {
              if (32 == var8) {
                var5_int = var5_int + param2;
              }
              param4.field_d[var7] = (var5_int >> 8) + param4.field_d[0] - (-param0.stringWidth(param1.substring(0, 1 + var7)) + param0.charWidth((char) var8));
            }
            if (var8 == 62) {
              var6 = -1;
            }
            var7++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_20_0 = var5;
          stackIn_20_1 = new StringBuilder().append("pf.A(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
        }
    }

    final static void drawDialogLayers(int param0, boolean param1) {
        AccountDialogHostState.field_b.drawAllLayers(0, param0, -114);
    }

    AccountTextInput(String param0, boolean param1) {
        RuntimeException runtimeException = null;
        boolean stackIn_4_1 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_b = param0;
          stackIn_4_1 = (param1);
          this.field_h = stackIn_4_1;
          if (this.field_b == null) {
            this.field_b = "";
          }
          if (this.field_b.length() == 0) {
            this.field_h = false;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_11_0 = runtimeException;
          stackIn_11_1 = new StringBuilder().append("pf.<init>(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_d = new String[][]{new String[]{"Watch your head. Cracks in the rock above you are the first indications of a cave-in. Unless you have a hard hat, a cave-in will crush you as flat as a pancake!"}};
        field_g = new String[][]{null, new String[]{"Unstable snow: This snow isn't rock hard. If you fall on it from a height or charge into it, you'll cause it to crack."}};
        field_f = new String[]{"Story", "Controls", "Using Equipment", "Environment", "Advanced Environment", "Super Volcano Environment", "Tips"};
    }
}
