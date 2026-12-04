/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QueuedBinaryRequest extends IntrusiveNode {
    byte[] field_f;
    int field_g;
    static TaggedUiOptionAndLogoState field_e;

    public static void clearStaticReferences(int param0) {
        field_e = null;
        if (param0 != -93) {
          field_e = (TaggedUiOptionAndLogoState) null;
        }
    }

    private QueuedBinaryRequest() throws Throwable {
        throw new Error();
    }

    final static EmailValidationError validateEmailLocalPart(boolean param0, String param1) {
        String stackIn_50_2 = null;
        int var6 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var2_int = param1.length();
          if (var2_int == 0) {
            EmailValidationError stackIn_4_0 = AccountInputAndTooltipState.field_f;
            return stackIn_4_0;
          }
          if (64 < var2_int) {
            EmailValidationError stackIn_8_0 = GzipInflater.field_d;
            return stackIn_8_0;
          }
          if (param1.charAt(0) == 34) {
            if (34 != param1.charAt(var2_int - 1)) {
              EmailValidationError stackIn_12_0 = GuestPlayPromptState.field_d;
              return stackIn_12_0;
            }
            boolean var3 = false;
            for (int var4 = 1; var4 < var2_int - 1; var4++) {
              int var5 = param1.charAt(var4);
              if (var5 == 92) {
                boolean stackIn_21_0 = !((var3));
                var3 = stackIn_21_0;
              } else {
                if (var5 == 34 &&
                  !var3) {
                  EmailValidationError stackIn_25_0 = GuestPlayPromptState.field_d;
                  return stackIn_25_0;
                }
                var3 = false;
              }
            }
            return null;
          }
          boolean var3Lifetime1 = (param0);
          for (int var4Lifetime1 = 0; var4Lifetime1 < var2_int; var4Lifetime1++) {
            boolean decompiledFrameRemainder0 = true;
            int var5Lifetime1 = param1.charAt(var4Lifetime1);
            if (var5Lifetime1 == 46) {
              if (var4Lifetime1 != 0 &&
                var4Lifetime1 != var2_int - 1 &&
                !var3Lifetime1) {
                var3Lifetime1 = true;
                decompiledFrameRemainder0 = false;
              }
              else {
                EmailValidationError stackIn_38_0 = GuestPlayPromptState.field_d;
                return stackIn_38_0;
              }
            }
            if (decompiledFrameRemainder0) {
              if (-1 == IntrusiveNodeHashTable.field_f.indexOf(var5Lifetime1)) {
                EmailValidationError stackIn_43_0 = GuestPlayPromptState.field_d;
                return stackIn_43_0;
              }
              var3Lifetime1 = false;
            }
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_49_0 = var2;
          StringBuilder stackIn_49_1 = new StringBuilder().append("ds.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_50_2 = "null";
          } else {
            stackIn_50_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_49_0), ((StringBuilder) (Object) stackIn_49_1).append(stackIn_50_2).append(')').toString());
        }
    }

    static {
        field_e = new TaggedUiOptionAndLogoState(2);
    }
}
