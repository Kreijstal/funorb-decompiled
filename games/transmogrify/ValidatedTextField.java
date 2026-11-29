/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidatedTextField extends EditableTextField implements FieldValidatorProvider {
    private FieldValidator field_Q;
    static LoginCredentialType field_G;
    static int field_O;
    private int field_P;
    static EmailValidationError field_N;

    public static void clearStaticReferences(int param0) {
        if (param0 < 78) {
          ValidatedTextField.clearStaticReferences(67);
          field_G = null;
          field_N = null;
          return;
        }
        field_G = null;
        field_N = null;
    }

    final void setFieldValidator(int param0, FieldValidator param1) {
        try {
          int var3_int = 32 / ((-1 - param0) / 56);
          this.field_Q = param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "vc.G(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final FieldValidator getFieldValidator(byte param0) {
        int var2 = -111 / ((46 - param0) / 34);
        return this.field_Q;
    }

    final void notifyTextChanged(byte param0) {
        super.notifyTextChanged((byte) 117);
        if (this.field_Q != null) {
          this.field_Q.recordInputChange(true);
        }
        if (param0 > 43) {
          return;
        }
        this.field_Q = (FieldValidator) null;
    }

    ValidatedTextField(String param0, WidgetEventListener param1, int param2) {
        super(param0, param1, param2);
    }

    final static boolean canAttemptAutomaticReconnect(boolean param0) {
        if (param0) {
          return false;
        }
        if (AlphaWidgetContainer.field_y < 10) {
          return false;
        }
        if (!RegistrationAgreementPane.field_x) {
          return !ClientAppletAndStartupResources.isFullscreenStatusSessionConnected(true) ? true : false;
        }
        return false;
    }

    final String getTooltipText(int param0) {
        if (!this.field_g) {
          return null;
        }
        if (this.field_j == null) {
          return null;
        }
        if (param0 == 4) {
          FullscreenNoticeType.setTextFieldPointerCoordinates((byte) 123, this.field_l + (-this.field_P + PacketBuffer.field_j), SecondaryLinkDeque.field_a);
          return this.field_j;
        }
        this.field_Q = (FieldValidator) null;
        FullscreenNoticeType.setTextFieldPointerCoordinates((byte) 123, this.field_l + (-this.field_P + PacketBuffer.field_j), SecondaryLinkDeque.field_a);
        return this.field_j;
    }

    final void updatePointer(int param0, byte param1, UiWidget param2, int param3) {
        try {
          super.updatePointer(param0, param1, param2, param3);
          this.field_P = -param3 + (PacketBuffer.field_j - this.field_p);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "vc.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    static {
        field_G = new LoginCredentialType(2);
        field_N = new EmailValidationError();
    }
}
