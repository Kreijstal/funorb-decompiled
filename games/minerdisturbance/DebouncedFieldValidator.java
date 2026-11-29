/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class DebouncedFieldValidator implements FieldValidator {
    static IntrusiveDeque field_b;
    private long field_c;
    static String[][] field_d;
    static String field_a;

    public final void recordInputChange(int param0) {
        if (param0 != -11) {
          return;
        }
        this.field_c = MonotonicClientClock.correctedCurrentTimeMillis((byte) -87);
    }

    public final MineHintAndSpriteState getValidationStatus(int param0) {
        if (param0 != 24595) {
          this.field_c = 39L;
          if (this.hasMissingInput(false)) {
            return ValidatedTextField.field_W;
          }
          if (!(MonotonicClientClock.correctedCurrentTimeMillis((byte) 105) >= 350L + this.field_c)) {
            return MenuSelectionInput.field_f;
          }
          return this.evaluateValidationStatus(false);
        }
        if (this.hasMissingInput(false)) {
          return ValidatedTextField.field_W;
        }
        if (!(MonotonicClientClock.correctedCurrentTimeMillis((byte) 105) >= 350L + this.field_c)) {
          return MenuSelectionInput.field_f;
        }
        return this.evaluateValidationStatus(false);
    }

    public final String getValidationMessage(int param0) {
        if (this.hasMissingInput(false)) {
          return null;
        }
        if (MonotonicClientClock.correctedCurrentTimeMillis((byte) 107) < (this.field_c + 350L)) {
          return null;
        }
        if (param0 == 7320) {
          return this.evaluateValidationMessage(96);
        }
        return (String) null;
    }

    abstract MineHintAndSpriteState evaluateValidationStatus(boolean param0);

    final static boolean hasValidAccountNameStructure(int param0, CharSequence param1, boolean param2) {
        int var6 = 0;
        RuntimeException stackIn_37_0 = null;
        StringBuilder stackIn_37_1 = null;
        String stackIn_38_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        String var4 = null;
        int var5 = 0;
        int var7 = 0;
        int var8 = 0;
        int var7Lifetime1;
        var8 = MinerDisturbance.field_ab;
        try {
          if (param1 == null) {
            return false;
          }
          var3_int = param1.length();
          if (var3_int < 1) {
            return false;
          }
          if (12 < var3_int) {
            return false;
          }
          var4 = LoginPanel.normalizeAccountName(-95, param1);
          if (var4 != null &&
            1 <= var4.length()) {
            if (!AccountNameRules.isAccountNameSeparator(121, var4.charAt(0)) &&
              !AccountNameRules.isAccountNameSeparator(119, var4.charAt(var4.length() - 1))) {
              var5 = 0;
              for (var6 = 0; param1.length() > var6; var6++) {
                var7 = param1.charAt(var6);
                if (!AccountNameRules.isAccountNameSeparator(117, (char) var7)) {
                  var5 = 0;
                } else {
                  var5++;
                }
                if (2 <= var5 &&
                  !param2) {
                  return false;
                }
              }
              var7Lifetime1 = -108 % ((-14 - param0) / 55);
              if (var5 <= 0) {
                return true;
              }
              return false;
            }
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_37_0 = var3;
          stackIn_37_1 = new StringBuilder().append("ok.Q(").append(param0).append(',');
          if (param1 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_37_0), ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 == 1627) {
          field_d = (String[][]) null;
          return;
        }
        field_d = (String[][]) null;
        field_d = (String[][]) null;
    }

    abstract String evaluateValidationMessage(int param0);

    static {
        field_b = new IntrusiveDeque();
        field_d = new String[][]{null, new String[]{"Cold: This is the measure of how cold you are. If you get too cold you'll freeze to death. You warm up when you're on dry land."}};
        field_a = "A Miner and a Survivor";
    }
}
