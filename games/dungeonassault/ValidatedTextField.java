/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidatedTextField extends EditableTextField implements FieldValidatorProvider {
    private FieldValidator field_W;
    private int field_U;
    static String field_V;

    public static void clearDeclaredStaticReferences(byte param0) {
        if (param0 != -41) {
          field_V = (String) null;
          field_V = null;
          return;
        }
        field_V = null;
    }

    final void updatePointer(int param0, int param1, UiWidget param2, boolean param3) {
        try {
          super.updatePointer(param0, param1, param2, param3);
          this.field_U = -this.field_q + RaiderSelectionWidget.field_S - param0;
          if (!param3) {
            FieldValidator var6 = (FieldValidator) null;
            this.setFieldValidator((FieldValidator) null, -106);
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "uh.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final void setFieldValidator(FieldValidator param0, int param1) {
        try {
          this.field_W = param0;
          if (param1 != 10508) {
            this.field_U = 28;
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "uh.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final FieldValidator getFieldValidator(int param0) {
        if (param0 >= -74) {
          field_V = (String) null;
          return this.field_W;
        }
        return this.field_W;
    }

    final void notifyTextChanged(int param0) {
        super.notifyTextChanged(param0);
        if (null != this.field_W) {
          this.field_W.recordInputChange(2899);
        }
    }

    final String getTooltipText(byte param0) {
        if (param0 < 3) {
          this.notifyTextChanged(111);
          if (!this.field_u) {
            return null;
          }
          if (this.field_i != null) {
            ScreenWipeTransition.setOverlayPointerCoordinates((byte) 121, SpriteAnimation.field_h, -this.field_U + (this.field_x + RaiderSelectionWidget.field_S));
            return this.field_i;
          }
          return null;
        }
        if (!this.field_u) {
          return null;
        }
        if (this.field_i != null) {
          ScreenWipeTransition.setOverlayPointerCoordinates((byte) 121, SpriteAnimation.field_h, -this.field_U + (this.field_x + RaiderSelectionWidget.field_S));
          return this.field_i;
        }
        return null;
    }

    ValidatedTextField(String param0, WidgetEventListener param1, int param2) {
        super(param0, param1, param2);
    }

    static {
        field_V = "You have not yet been raided.";
    }
}
