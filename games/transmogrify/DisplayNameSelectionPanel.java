/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayNameSelectionPanel extends DequeWidgetContainer implements NameSuggestionListener, WidgetActivationListener {
    private InteractiveWidget field_x;
    static ClientConnectionState field_I;
    private InteractiveWidget field_w;
    static String field_H;
    NameSuggestionsPanel field_B;
    static String field_F;
    private ValidatedTextField field_D;
    static boolean field_A;
    static int field_z;
    static Sprite[] field_C;
    static int field_y;

    private final boolean isFieldValid(FieldValidatorProvider param0, byte param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        InputValidationIssue var4 = null;
        int var5 = 0;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = param0.getFieldValidator((byte) 110);
          if (var3 == null) {
            return true;
          }
          var4 = var3.getValidationStatus(27835);
          var5 = -107 / ((param1 - 56) / 50);
          stackIn_7_0 = (ClientConnectionState.field_b == var4);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("ck.I(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    private final boolean canSubmitDisplayName(int param0) {
        if (!this.isFieldValid((FieldValidatorProvider) (this.field_D), (byte) -4)) {
          return false;
        }
        if (param0 != 10494) {
          return false;
        }
        return true;
    }

    private final int addLabeledFieldWithDefaultValidationMessage(int param0, int param1, String param2, UiWidget param3, String param4, byte param5) {
        RuntimeException var7 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param5 > -9) {
            field_H = (String) null;
          }
          stackIn_3_0 = this.addLabeledFieldWithValidationMessage(param3, param4, param0, param2, param1, (byte) -126, 35);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("ck.G(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param4 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param5).append(')').toString());
        }
    }

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, int param4) {
        int discarded$1 = 0;
        RuntimeException var6 = null;
        String var7 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 17) {
            var7 = (String) null;
            discarded$1 = this.addLabeledFieldWithDefaultValidationMessage(21, 119, (String) null, (UiWidget) null, (String) null, (byte) 74);
          }
          if (param0 == this.field_w) {
            SoundCache.openBlankAccountLogin(param1 + 841);
            return;
          }
          if (this.field_x != param0) {
            return;
          }
          this.submitDisplayName(0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_10_0 = var6;
          stackIn_10_1 = new StringBuilder().append("ck.MA(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final boolean handleKey(int param0, UiWidget param1, byte param2, char param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = -109 % ((65 - param2) / 55);
          if (super.handleKey(param0, param1, (byte) 10, param3)) {
            return true;
          }
          if (98 == param0) {
            stackIn_6_0 = this.focusPreviousChild(2, param1);
            return stackIn_6_0;
          }
          if (param0 != 99) {
            return false;
          }
          stackIn_10_0 = this.focusNextChild(param1, 51);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("ck.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public DisplayNameSelectionPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_D = new ValidatedTextField("", (WidgetEventListener) null, 12);
        DefaultTextWidgetRenderer var1 = new DefaultTextWidgetRenderer(MenuSelectionInput.field_i, 0, 0, 0, 0, 16777215, -1, 3, 0, MenuTheme.field_h.field_y, -1, 2147483647, true);
        UiWidget var2 = new UiWidget(WidgetStyleDefinition.field_P, var1, (WidgetEventListener) null);
        this.field_x = new InteractiveWidget(Transmogrify.field_E, (WidgetEventListener) null);
        this.field_w = new InteractiveWidget(SliderWidget.field_D, (WidgetEventListener) null);
        this.field_D.field_j = DisplayNameAndSessionState.field_a;
        this.field_D.setFieldValidator(-65, new AccountNameAvailabilityValidator(this.field_D));
        this.field_x.field_t = false;
        this.field_x.field_q = (WidgetRenderer) ((Object) new ActionButtonRenderer());
        this.field_w.field_q = (WidgetRenderer) ((Object) new TextLinkRenderer());
        this.field_D.field_q = (WidgetRenderer) ((Object) new BorderedTextFieldPainter(10000536));
        int var3 = 20;
        int var4 = 4;
        int var5 = 200;
        var2.setBounds(53, var3, 20, 270, 50);
        var3 += 50;
        this.addChild(var2, (byte) -110);
        var3 = var3 + (5 + this.addLabeledFieldWithDefaultValidationMessage(var3, 170, ResizableModalDialog.field_O, this.field_D, StartupMenuSupport.field_b, (byte) -32));
        this.field_x.setBounds(122, var3, -var5 + 496 >> 1, var5, 40);
        this.field_w.setBounds(-116, 15 + var3, 3 + var4, 60, 40);
        this.field_w.field_m = (WidgetEventListener) (this);
        this.field_x.field_m = (WidgetEventListener) (this);
        this.addChild((UiWidget) (this.field_x), (byte) -111);
        this.addChild((UiWidget) (this.field_w), (byte) -95);
        this.field_B = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_B.setBounds(-110, 20, 60 + (this.field_D.field_p + this.field_D.field_l), -60 - this.field_D.field_p + (this.field_l - this.field_D.field_l), 150);
        this.addChild((UiWidget) (this.field_B), (byte) -104);
        this.setBounds(109, 0, 0, 496, 55 + (var3 + var4));
    }

    final void updatePointer(int param0, byte param1, UiWidget param2, int param3) {
        try {
          super.updatePointer(param0, param1, param2, param3);
          this.field_x.field_t = this.canSubmitDisplayName(10494);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "ck.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_F = null;
        field_I = null;
        field_H = null;
        field_C = null;
        if (param0 >= -3) {
          CharSequence var2 = (CharSequence) null;
          DisplayNameSelectionPanel.isValidDisplayNameCandidate((CharSequence) null, (byte) -90);
        }
    }

    private final void submitDisplayName(int param0) {
        if (!this.canSubmitDisplayName(10494)) {
          return;
        }
        if (param0 != 0) {
          return;
        }
        StartupMenuSupport.startLoginWithSelectedName(this.field_D.field_k, false);
    }

    public final void onNameSuggestionSelected(boolean param0, String param1) {
        ValidatedTextField var3 = null;
        String var4 = null;
        try {
          var3 = this.field_D;
          var4 = param1;
          ((EditableTextField) ((Object) var3)).setText(var4, param0, 1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "ck.KA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final void onNameSuggestionsRefreshRequested(byte param0) {
        ((AccountNameAvailabilityValidator) (this.field_D.getFieldValidator((byte) 120))).invalidateCheckedName(-80);
        if (param0 != -69) {
          this.handleKey(-52, (UiWidget) null, (byte) 25, 'ￚ');
        }
    }

    private final int addLabeledFieldWithValidationMessage(UiWidget param0, String param1, int param2, String param3, int param4, byte param5, int param6) {
        RuntimeException var8 = null;
        ValidationStatusWidget var9 = null;
        LabeledWidgetContainer var10 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param5 > -37) {
            field_I = (ClientConnectionState) null;
          }
          var10 = new LabeledWidgetContainer(20, param2, param4 + 120, 25, param0, false, 120, 3, MenuTheme.field_h, 16777215, param3);
          this.addChild((UiWidget) (var10), (byte) -80);
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param0)).getFieldValidator((byte) 117), param1, 126, var10.field_h + param2, 25 + param4, param6);
          var9.field_m = (WidgetEventListener) (this);
          this.addChild((UiWidget) (var9), (byte) -113);
          stackIn_3_0 = var9.field_h + var10.field_h;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("ck.D(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final static boolean isValidDisplayNameCandidate(CharSequence param0, byte param1) {
        RuntimeException var2 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= -41) {
            field_z = 13;
          }
          stackIn_3_0 = EmailValidationError.isValidDisplayName(param0, false, 85);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ck.E(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_F = "Orb coins: <%0>";
        field_H = "Language: ";
        field_I = new ClientConnectionState();
    }
}
