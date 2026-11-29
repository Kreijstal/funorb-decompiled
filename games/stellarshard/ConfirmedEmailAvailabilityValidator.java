/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConfirmedEmailAvailabilityValidator extends TextFieldValidator {
    private MatchingFieldValidator field_m;
    private String field_l;
    static QuickChatParameterType field_n;
    static String field_o;
    private boolean field_k;

    final static void sleepIgnoringInterrupts(int param0, long param1) {
        try {
          Throwable decompiledCaughtException = null;
          InterruptedException var3 = null;
          try {
            if (param0 != 11) {
              ConfirmedEmailAvailabilityValidator.clearStaticReferences(true);
            }
            Thread.sleep(param1);
          } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (InterruptedException) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final OverlayUiTheme getValidationStatus(byte param0, String param1) {
        AccountNameValidationResult var3 = null;
        RuntimeException var3_ref = null;
        OverlayUiTheme stackIn_2_0 = null;
        OverlayUiTheme stackIn_7_0 = null;
        OverlayUiTheme stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_m.getValidationStatus((byte) 86, param1) == GameFontResources.field_c) {
            stackIn_2_0 = GameFontResources.field_c;
            return stackIn_2_0;
          }
          if (!param1.equals(this.field_l)) {
            var3 = DelegatingCanvas.getOrRefreshAccountNameValidation(param1, true);
            if (!var3.hasValidationResponse(true)) {
              stackIn_7_0 = TextLayout.field_d;
              return stackIn_7_0;
            }
            this.field_l = param1;
            this.field_k = var3.isNameAvailable(17);
          }
          if (param0 < 10) {
            this.field_m = (MatchingFieldValidator) null;
          }
          if (this.field_k) {
            stackIn_14_0 = AccountTextCharacterCheck.field_c;
          } else {
            stackIn_14_0 = GameFontResources.field_c;
          }
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("ef.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final static void configureMembershipSlideshowTiming(int param0, byte param1) {
        Base37DisplayNameDecoder.field_a = 400 * param0 / 150;
        Base37DisplayNameDecoder.field_c = 100 * param0 / 150;
        Base37DisplayNameDecoder.field_d = (param0 << 16) / 150;
        if (param1 != 63) {
          field_n = (QuickChatParameterType) null;
        }
    }

    ConfirmedEmailAvailabilityValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        this.field_l = "";
        this.field_k = false;
        try {
          this.field_m = new MatchingFieldValidator(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ef.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final String getValidationMessage(byte param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        String stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_m.getValidationStatus((byte) 22, param1) == GameFontResources.field_c) {
            stackIn_3_0 = this.field_m.getValidationMessage((byte) -58, param1);
            return stackIn_3_0;
          }
          var3_int = -107 % ((20 - param0) / 40);
          if (this.getValidationStatus((byte) 99, param1) != GameFontResources.field_c) {
            return FullscreenFrameFactory.field_b;
          }
          stackIn_7_0 = WeightedObjectCache.field_b;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("ef.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_n = null;
        if (param0) {
          return;
        }
        field_o = null;
    }

    static {
        field_o = " seconds";
        field_n = new QuickChatParameterType(11, 0, 1, 2);
    }
}
