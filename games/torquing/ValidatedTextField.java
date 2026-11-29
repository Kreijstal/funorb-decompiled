/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidatedTextField extends EditableTextField implements FieldValidatorProvider {
    static QuickChatParameterKind field_L;
    private FieldValidator field_N;
    static String field_Q;
    static String field_M;
    static String field_P;
    static int field_K;
    private int field_O;

    public final FieldValidator getFieldValidator(int param0) {
        if (param0 != -10116) {
          field_K = -4;
          return this.field_N;
        }
        return this.field_N;
    }

    ValidatedTextField(String param0, WidgetEventListener param1, int param2) {
        super(param0, param1, param2);
    }

    final void updatePointer(int param0, UiWidget param1, int param2, int param3) {
        try {
          super.updatePointer(-73, param1, param2, param3);
          this.field_O = -this.x + NoisePermutationEntry.field_t - param3;
          int var5_int = -91 % ((param0 + 28) / 43);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "gp.P(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final String getTooltipText(int param0) {
        if (!this.field_s) {
          return null;
        }
        if (this.field_n == null) {
          return null;
        }
        HighscoreTableRequest.setPointerCoordinates(QuickChatParameterKind.field_e, (byte) 113, -this.field_O + (this.width + NoisePermutationEntry.field_t));
        if (param0 == 0) {
          return this.field_n;
        }
        return (String) null;
    }

    final void notifyTextChanged(int param0) {
        super.notifyTextChanged(100);
        int var2 = -94 / ((-17 - param0) / 63);
        if (null == this.field_N) {
          return;
        }
        this.field_N.recordInputChange(true);
    }

    final void setFieldValidator(FieldValidator param0, int param1) {
        try {
          this.field_N = param0;
          if (param1 <= 74) {
            ValidatedTextField.showLoadingProgressDialog((byte) 91);
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "gp.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void resetStaticState(byte param0) {
        field_L = null;
        field_M = null;
        field_P = null;
        if (param0 <= 113) {
          field_K = -13;
          field_Q = null;
          return;
        }
        field_Q = null;
    }

    final static void showLoadingProgressDialog(byte param0) {
        DialogHostState.field_a.closeAllDialogs(6);
        if (param0 == -34) {
          if (CacheEntry.field_r == null) {
            CacheEntry.field_r = new ProgressDialog(DialogHostState.field_a, LevelRun.field_u);
          }
          DialogHostState.field_a.showDialog(CacheEntry.field_r, (byte) 112);
          return;
        }
        field_P = (String) null;
        if (CacheEntry.field_r == null) {
          CacheEntry.field_r = new ProgressDialog(DialogHostState.field_a, LevelRun.field_u);
        }
        DialogHostState.field_a.showDialog(CacheEntry.field_r, (byte) 112);
    }

    static {
        field_L = new QuickChatParameterKind(8, 0, 4, 1);
        field_Q = "to return to the normal view.";
        field_M = "Next";
        field_P = "Exit fullscreen mode";
    }
}
