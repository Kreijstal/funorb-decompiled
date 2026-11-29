/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConfirmedEmailAvailabilityValidator extends TextFieldValidator {
    private MatchingFieldValidator field_o;
    private boolean field_l;
    private String field_n;
    static RgbSprite field_m;

    ConfirmedEmailAvailabilityValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        this.field_n = "";
        this.field_l = false;
        try {
          this.field_o = new MatchingFieldValidator(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "jg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final String getValidationMessage(byte param0, String param1) {
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        String stackIn_6_0 = null;
        String stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_o.getValidationStatus(0, param1) == AccountTextSupport.field_b) {
            stackIn_3_0 = this.field_o.getValidationMessage((byte) -126, param1);
            return stackIn_3_0;
          }
          if (this.getValidationStatus(param0 ^ -126, param1) == AccountTextSupport.field_b) {
            stackIn_6_0 = QuickChatPhrase.field_t;
            return stackIn_6_0;
          }
          if (param0 != -126) {
            this.field_n = (String) null;
          }
          stackIn_10_0 = DiskArchiveRequest.field_x;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("jg.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static AccountServiceResult pollAccountCreationResult(boolean param0) {
        if (param0) {
          return (AccountServiceResult) null;
        }
        if (AccountCreationState.field_c == DelayedGamePacket.field_m) {
          throw new IllegalStateException();
        }
        if (DelayedGamePacket.field_o == AccountCreationState.field_c) {
          AccountCreationState.field_c = DelayedGamePacket.field_m;
          return ValidationStatusWidget.field_T;
        }
        return null;
    }

    final static RgbSprite[] createSingleTileFrame(int param0, int param1) {
        RgbSprite[] var3 = new RgbSprite[9];
        RgbSprite[] var2 = var3;
        var3[param1] = ViewportSizingController.createSolidSquareSprite((byte) -76, 64, param0);
        return var2;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 != -25048) {
          ConfirmedEmailAvailabilityValidator.clearDeclaredStaticReferences(-58);
          field_m = null;
          return;
        }
        field_m = null;
    }

    final FieldValidationState getValidationStatus(int param0, String param1) {
        LoginIdentifier var3 = null;
        RuntimeException var3_ref = null;
        FieldValidationState stackIn_3_0 = null;
        FieldValidationState stackIn_7_0 = null;
        FieldValidationState stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_o.getValidationStatus(param0, param1) == AccountTextSupport.field_b) {
            stackIn_3_0 = AccountTextSupport.field_b;
            return stackIn_3_0;
          }
          if (!param1.equals(this.field_n)) {
            var3 = Cp1252Encoder.getOrRefreshEmailValidation(param1, 99);
            if (!var3.hasValidationResult(12)) {
              stackIn_7_0 = BufferedRandomAccessFile.field_q;
              return stackIn_7_0;
            }
            this.field_n = param1;
            this.field_l = var3.isIdentifierValid(12);
          }
          if (this.field_l) {
            stackIn_12_0 = WeightedCacheEntry.field_p;
          } else {
            stackIn_12_0 = AccountTextSupport.field_b;
          }
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("jg.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    static {
    }
}
