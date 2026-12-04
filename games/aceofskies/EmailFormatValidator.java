/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailFormatValidator extends TextFieldValidator {
    EmailFormatValidator(EditableTextField param0) {
        super(param0);
    }

    final AccountValidationOutcome getValidationStatus(String param0, int param1) {
        String stackIn_13_2 = null;
        try {
          boolean stackIn_3_0 = !(null != NoisePlaneSampler.validateEmailAddress(param0, (byte) 12));
          boolean var3_int = stackIn_3_0;
          if (!var3_int) {
            AccountValidationOutcome stackIn_5_0 = InstructionsAndAccountPromptText.field_a;
            return stackIn_5_0;
          }
          if (param1 != 8192) {
            String var4 = (String) null;
            this.getValidationMessage((String) null, (byte) 9);
          }
          AccountValidationOutcome stackIn_9_0 = OpenGlVolumeTextureData.field_a;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_12_0 = var3;
          StringBuilder stackIn_12_1 = new StringBuilder().append("pq.DA(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(')').toString());
        }
    }

    final String getValidationMessage(String param0, byte param1) {
        String stackIn_11_2 = null;
        try {
          if (this.getValidationStatus(param0, param1 ^ 8264) == InstructionsAndAccountPromptText.field_a) {
            String stackIn_2_0 = OpenGlVolumeTextureData.field_e;
            return stackIn_2_0;
          }
          if (param1 == 72) {
            String stackIn_7_0 = BufferedRandomAccessFile.field_o;
            return stackIn_7_0;
          }
          String stackIn_5_0 = (String) null;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var3;
          StringBuilder stackIn_10_1 = new StringBuilder().append("pq.EA(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
    }
}
