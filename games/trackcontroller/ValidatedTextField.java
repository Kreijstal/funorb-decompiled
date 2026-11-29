/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidatedTextField extends EditableTextField implements FieldValidatorProvider {
    static String field_U;
    static int[] field_Y;
    static String field_T;
    private FieldValidator field_V;
    static int[] field_X;
    private int field_S;
    static String field_W;

    ValidatedTextField(String param0, WidgetEventListener param1, int param2) {
        super(param0, param1, param2);
    }

    final void updatePointer(int param0, int param1, byte param2, UiWidget param3) {
        try {
          super.updatePointer(param0, param1, param2, param3);
          this.field_S = -param1 - this.field_p + MouseXAndInputSupport.mouseX;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "lf.EA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final void setFieldValidator(int param0, FieldValidator param1) {
        if (param0 != 1) {
          return;
        }
        try {
          this.field_V = param1;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "lf.AA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final FieldValidator getFieldValidator(byte param0) {
        if (param0 >= -56) {
          this.getFieldValidator((byte) 21);
          return this.field_V;
        }
        return this.field_V;
    }

    final static int pollAccountDialogAction(int param0, int param1, byte param2, boolean param3) {
        if (param2 != 95) {
          return 57;
        }
        return ClientRasterAndDialogState.pollAccountDialogResult(false);
    }

    final void notifyTextChanged(boolean param0) {
        super.notifyTextChanged(param0);
        if (this.field_V != null) {
          this.field_V.recordInputChange(-97);
        }
    }

    public static void clearValidatedTextFieldReferences(byte param0) {
        field_X = null;
        field_W = null;
        field_U = null;
        field_T = null;
        if (param0 <= -33) {
          field_Y = null;
          return;
        }
        ValidatedTextField.pollAccountDialogAction(68, 38, (byte) -50, true);
        field_Y = null;
    }

    final static boolean readBooleanBit(byte param0, BitPacketBuffer param1) {
        RuntimeException var2 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == -68) {
            stackIn_6_0 = (param1.readBits(0, 1) == 1);
            return stackIn_6_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("lf.W(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final String getTooltipText(int param0) {
        if (!this.field_q) {
          return null;
        }
        if (null == this.field_n) {
          return null;
        }
        if (param0 == 0) {
          RichTextLayout.setHoverAnchorPosition(true, this.field_x - this.field_S + MouseXAndInputSupport.mouseX, MouseYAndWeekdayNames.mouseY);
          return this.field_n;
        }
        ValidatedTextField.pollAccountDialogAction(34, 125, (byte) -88, true);
        RichTextLayout.setHoverAnchorPosition(true, this.field_x - this.field_S + MouseXAndInputSupport.mouseX, MouseYAndWeekdayNames.mouseY);
        return this.field_n;
    }

    static {
        field_U = "Accept";
        field_X = new int[8192];
        field_W = "Waiting for levels";
    }
}
