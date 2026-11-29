/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidatedTextField extends EditableTextField implements FieldValidatorProvider {
    static int field_R;
    private int field_E;
    static int field_Q;
    private FieldValidator field_P;

    final void updatePointer(int param0, int param1, UiWidget param2, int param3) {
        try {
          super.updatePointer(param0, param1, param2, param3 ^ 0);
          this.field_E = -param1 + ButtonSpritesAndOverlayState.field_b - this.field_o;
          if (param3 != 3) {
            this.notifyTextChanged(25);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "v.E(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final String getTooltipText(byte param0) {
        if (param0 != -79) {
          this.notifyTextChanged(107);
          if (!this.field_j) {
            return null;
          }
          if (null != this.field_n) {
            DropTargetWidgetContainer.setTooltipAnchor(AchievementQueueAndOverlayResources.field_e, -16923, ButtonSpritesAndOverlayState.field_b + (-this.field_E + this.field_h));
            return this.field_n;
          }
          return null;
        }
        if (!this.field_j) {
          return null;
        }
        if (null != this.field_n) {
          DropTargetWidgetContainer.setTooltipAnchor(AchievementQueueAndOverlayResources.field_e, -16923, ButtonSpritesAndOverlayState.field_b + (-this.field_E + this.field_h));
          return this.field_n;
        }
        return null;
    }

    final void notifyTextChanged(int param0) {
        super.notifyTextChanged(param0 ^ 0);
        if (param0 == 64) {
          if (null != this.field_P) {
            this.field_P.recordInputChange(param0 - 171);
          }
          return;
        }
    }

    static long bitwiseOr(long param0, long param1) {
        return param0 | param1;
    }

    public final FieldValidator getFieldValidator(int param0) {
        int var2 = -99 / ((28 - param0) / 48);
        return this.field_P;
    }

    final void setFieldValidator(byte param0, FieldValidator param1) {
        try {
          this.field_P = param1;
          if (param0 != 68) {
            UiWidget var4 = (UiWidget) null;
            this.updatePointer(-14, 64, (UiWidget) null, 35);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "v.I(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    ValidatedTextField(String param0, WidgetEventListener param1, int param2) {
        super(param0, param1, param2);
    }

    final static int getPopupMenuHeight(byte param0) {
        if (param0 != -111) {
          field_R = 8;
          return ClientProtocolPhase.field_e;
        }
        return ClientProtocolPhase.field_e;
    }

    static {
        field_Q = 64;
    }
}
