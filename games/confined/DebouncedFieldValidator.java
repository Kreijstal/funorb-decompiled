/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class DebouncedFieldValidator implements FieldValidator {
    private long field_a;
    static PrimaryNodeDeque field_c;
    static PrimaryNodeDeque field_d;
    static String field_b;

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_c = (PrimaryNodeDeque) null;
        }
        field_d = null;
        field_b = null;
        field_c = null;
    }

    public final FieldValidationStatus getValidationStatus(int param0) {
        if (this.hasMissingInput(true)) {
          return NuclearMissile.field_bb;
        }
        if (!((this.field_a + 350L) <= ClientTimeAndListSupport.correctedCurrentTimeMillis(-3))) {
          return MenuHitAndAudioSupport.field_b;
        }
        if (param0 != -3621) {
          this.evaluateValidationMessage((byte) 22);
        }
        return this.evaluateValidationStatus(true);
    }

    public final String getValidationMessage(byte param0) {
        if (param0 < 65) {
          this.field_a = -60L;
        }
        if (this.hasMissingInput(true)) {
          return null;
        }
        if (ClientTimeAndListSupport.correctedCurrentTimeMillis(-3) < (350L + this.field_a)) {
          return null;
        }
        return this.evaluateValidationMessage((byte) 126);
    }

    final static long encodeBase37AccountName(CharSequence param0, int param1) {
        long var2_long = 0L;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        CharSequence var8 = null;
        long stackIn_22_0 = 0L;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var7 = Confined.field_J ? 1 : 0;
        try {
          var2_long = 0L;
          var4 = param0.length();
          var5 = 0;
          if (param1 < 115) {
            var8 = (CharSequence) null;
            DebouncedFieldValidator.encodeBase37AccountName((CharSequence) null, 84);
          }
          while (var5 < var4) {
            var2_long = var2_long * 37L;
            var6 = param0.charAt(var5);
            if (65 <= var6 &&
              var6 <= 90) {
              var2_long = var2_long + (long)(var6 - 64);
            } else if (var6 >= 97 &&
              var6 <= 122) {
              var2_long = var2_long + (long)(-97 + var6 + 1);
            } else {
              if (var6 >= 48 &&
                var6 <= 57) {
                var2_long = var2_long + (long)(-21 + var6);
              }
            }
            if (var2_long < 177917621779460413L) {
              var5++;
              continue;
            }
            break;
          }
          while (0L == var2_long % 37L) {
            if (0L != var2_long) {
              var2_long = var2_long / 37L;
              continue;
            }
            break;
          }
          stackIn_22_0 = var2_long;
          return stackIn_22_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_25_0 = var2;
          stackIn_25_1 = new StringBuilder().append("ra.K(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void recordInputChange(int param0) {
        if (param0 > -46) {
          this.field_a = -58L;
        }
        this.field_a = ClientTimeAndListSupport.correctedCurrentTimeMillis(-3);
    }

    abstract FieldValidationStatus evaluateValidationStatus(boolean param0);

    abstract String evaluateValidationMessage(byte param0);

    static {
        field_c = new PrimaryNodeDeque();
        field_d = new PrimaryNodeDeque();
        field_b = "Enter the name you'd prefer. This is the name displayed to other players.";
    }
}
