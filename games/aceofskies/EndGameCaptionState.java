/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EndGameCaptionState {
    static int field_b;
    static String field_a;

    final static void pollAndDiscardAccountDialogResult(int param0, boolean param1) {
        if (param1) {
          field_b = 93;
        }
        RadialSelectorPainter.pollAccountDialogInputResult((byte) 92);
    }

    public static void clearEndGameCaption(byte param0) {
        if (param0 >= -43) {
          String var2 = (String) null;
          EndGameCaptionState.validateEmailDomainLabel((String) null, true);
        }
        field_a = null;
    }

    final static void clearSharedInputHandler(int param0) {
        Throwable decompiledCaughtException = null;
        if (OpenGlBuffer.field_d != null) {
          Object var1 = OpenGlBuffer.field_d;
          synchronized (var1) {
            OpenGlBuffer.field_d = null;
          }
        }
        if (param0 != 0) {
          EndGameCaptionState.clearEndGameCaption((byte) -120);
        }
    }

    final static EmailValidationError validateEmailDomainLabel(String param0, boolean param1) {
        String stackIn_27_2 = null;
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var2_int = param0.length();
          if (var2_int == 0) {
            EmailValidationError stackIn_4_0 = AccountInputAndTooltipState.field_f;
            return stackIn_4_0;
          }
          if (63 < var2_int) {
            EmailValidationError stackIn_7_0 = GzipInflater.field_d;
            return stackIn_7_0;
          }
          for (int var3 = 0; var3 < var2_int; var3++) {
            int var4 = param0.charAt(var3);
            if (var4 == 45) {
              if (0 == var3 ||
                var3 == -1 + var2_int) {
                EmailValidationError stackIn_15_0 = GuestPlayPromptState.field_d;
                return stackIn_15_0;
              }
            } else if (InstrumentPatch.field_l.indexOf(var4) == -1) {
              EmailValidationError stackIn_18_0 = GuestPlayPromptState.field_d;
              return stackIn_18_0;
            }
          }
          if (!param1) {
            return null;
          }
          field_a = (String) null;
          Object stackIn_23_0 = null;
          return (EmailValidationError) (stackIn_23_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_26_0 = var2;
          StringBuilder stackIn_26_1 = new StringBuilder().append("ic.D(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_b = 0;
        field_a = "End Game";
    }
}
