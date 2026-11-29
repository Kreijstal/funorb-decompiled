/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextFieldValidator extends DebouncedFieldValidator implements TextFieldListener {
    static MenuSelectionState field_e;
    static int field_h;
    static RgbSprite field_i;
    private EditableTextField field_g;
    static boolean field_f;

    final static boolean isSupportedCp1252KeyCharacter(int param0, char param1) {
        char[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        char[] var6 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Main.field_T;
        try {
          if (param1 > 0 &&
            param1 < 128) {
            return true;
          }
          if (param1 >= 160 &&
            param1 <= 255) {
            return true;
          }
          if (0 != param1) {
            var6 = RadialSelectorWidget.field_K;
            var2 = var6;
            var3 = 0;
            while (var6.length > var3) {
              var4 = var6[var3];
              if (~param1 != ~var4) {
                var3++;
                continue;
              }
              return true;
            }
          }
          if (param0 < 94) {
            field_f = true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var2_ref), "cg.P(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        if (param0 != 1) {
          return;
        }
        field_i = null;
    }

    public final boolean hasMissingInput(byte param0) {
        if (param0 > -1) {
          this.field_g = (EditableTextField) null;
          if (null != this.field_g.field_r) {
            return this.field_g.field_r.length() == 0 ? true : false;
          }
          return true;
        }
        if (null == this.field_g.field_r) {
          return true;
        }
        if (this.field_g.field_r.length() != 0) {
          return false;
        }
        return true;
    }

    final ValidationResultCode evaluateValidationStatus(int param0) {
        if (param0 == 14) {
          return this.getValidationStatus(this.field_g.field_r, -103);
        }
        field_i = (RgbSprite) null;
        return this.getValidationStatus(this.field_g.field_r, -103);
    }

    abstract ValidationResultCode getValidationStatus(String param0, int param1);

    final static TooltipStyle getSharedUiTheme(boolean param0) {
        if (TooltipStyle.field_a == null) {
          TooltipStyle.field_a = new TooltipStyle();
          TooltipStyle.field_a.initializeTooltipStyle(-1, ModalDialogHost.field_C);
          TooltipStyle.field_a.field_d = 2763306;
          TooltipStyle.field_a.field_e = 0;
          TooltipStyle.field_a.field_l = 6;
          TooltipStyle.field_a.field_o = MenuThemeAndChatHistory.field_c;
          TooltipStyle.field_a.field_g = 7697781;
          TooltipStyle.field_a.field_f = 4;
          TooltipStyle.field_a.field_j = 5;
          TooltipStyle.field_a.field_c = 14;
        }
        if (param0) {
          return TooltipStyle.field_a;
        }
        return (TooltipStyle) null;
    }

    public final void onTextChanged(EditableTextField param0, int param1) {
        try {
          this.recordInputChange(-98);
          if (param1 != 12891) {
            field_f = true;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "cg.MA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final void onTextSubmitted(int param0, EditableTextField param1) {
        try {
          if (param0 != -1) {
            this.hasMissingInput((byte) -37);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "cg.GA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final String evaluateValidationMessage(int param0) {
        if (param0 != -5777) {
          return (String) null;
        }
        return this.getValidationMessage(this.field_g.field_r, false);
    }

    abstract String getValidationMessage(String param0, boolean param1);

    TextFieldValidator(EditableTextField param0) {
        try {
          this.field_g = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "cg.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = new MenuSelectionState(1);
    }
}
