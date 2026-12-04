/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationPanel extends WidgetContainer implements TextHotspotListener, WidgetActionListener, NameSuggestionListener {
    private ValidatedTextField field_D;
    private ValidatedTextField field_K;
    private InteractiveWidget field_M;
    NameSuggestionsPanel field_J;
    private ValidatedTextField field_C;
    private ValidatedTextField field_I;
    static volatile int field_N;
    private ValidatedTextField field_G;
    private InteractiveWidget field_L;
    private LinkTextWidget field_E;
    private ReportTextField field_H;
    private ValidatedTextField field_F;

    private final String getLinkCloseMarkup(byte param0) {
        String discarded$0 = null;
        if (param0 != 125) {
          discarded$0 = this.getLinkCloseMarkup((byte) 95);
          return "</col></u>";
        }
        return "</col></u>";
    }

    private final int addLabeledFieldWithValidationIcon(String param0, int param1, int param2, byte param3, UiWidget param4) {
        RuntimeException var6 = null;
        int var7 = 0;
        ValidationStatusIcon var8 = null;
        LabeledWidgetContainer var9 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var9 = new LabeledWidgetContainer(20, param1, param2 + 120, 25, param4, false, 120, 3, InterfaceFontState.field_a, 16777215, param0);
          var7 = -49 % ((55 - param3) / 43);
          this.addChild(var9, 107);
          var8 = new ValidationStatusIcon(((FieldValidatorProvider) ((Object) param4)).getFieldValidator(16728128));
          this.addChild(var8, 117);
          var8.setBounds(var9.x + (var9.width + 3), 15, (byte) 59, 15, (var9.height - 15 >> 1) + var9.y);
          stackIn_1_0 = var9.height;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_4_0 = var6;
          stackIn_4_1 = new StringBuilder().append("ue.N(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    private final int addLabeledFieldWithValidationMessage(UiWidget param0, String param1, int param2, int param3, int param4, byte param5, String param6) {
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
          if (param5 != -14) {
            this.field_F = (ValidatedTextField) null;
          }
          var10 = new LabeledWidgetContainer(20, param2, param4 + 120, 25, param0, false, 120, 3, InterfaceFontState.field_a, 16777215, param6);
          this.addChild(var10, 120);
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param0)).getFieldValidator(16728128), param1, 126, var10.height + param2, param4 + 50, param3);
          var9.listener = (WidgetListener) (this);
          this.addChild(var9, -124);
          stackIn_3_0 = var9.height + var10.height;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("ue.Q(");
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
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public final void onNameSuggestionsRefreshRequested(int param0) {
        boolean discarded$0 = false;
        ((AccountNameAvailabilityValidator) (this.field_C.getFieldValidator(16728128))).invalidateCheckedName(-121);
        if (param0 != 14322) {
          FieldValidatorProvider var3 = (FieldValidatorProvider) null;
          discarded$0 = this.isFieldReadyForRegistration(50, (FieldValidatorProvider) null);
        }
    }

    public final void onTextHotspotActivated(int param0, LinkTextWidget param1, int param2, byte param3) {
        RuntimeException var5 = null;
        int var6 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = BachelorFridge.field_y;
        try {
          if (param3 < 12) {
            return;
          }
          if (param0 == 0) {
            RatedMatchSetupPanel.queueAccountPageAction("terms.ws", 12);
            return;
          }
          if (param0 == 1) {
            RatedMatchSetupPanel.queueAccountPageAction("privacy.ws", 12);
            return;
          }
          if (param0 != 2) {
            return;
          }
          RatedMatchSetupPanel.queueAccountPageAction("conduct.ws", 12);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("ue.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public AccountCreationPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_C = new ValidatedTextField("", (WidgetListener) null, 12);
        this.field_I = new ValidatedTextField("", (WidgetListener) null, 100);
        this.field_K = new ValidatedTextField("", (WidgetListener) null, 100);
        this.field_G = new ValidatedTextField("", (WidgetListener) null, 20);
        this.field_F = new ValidatedTextField("", (WidgetListener) null, 20);
        this.field_D = new ValidatedTextField("", (WidgetListener) null, 3);
        int var1 = 1;
        this.field_H = new ReportTextField("", (WidgetListener) null, var1 != 0);
        this.field_L = new InteractiveWidget(ShoppingBagTutorialLesson.field_p, (WidgetListener) null);
        this.field_M = new InteractiveWidget(SuperSpeedAllAnimation.field_x, (WidgetListener) null);
        this.field_C.tooltip = FloodAnimation.field_z;
        this.field_I.tooltip = MoveEventAnimation.field_w;
        this.field_K.tooltip = Bzip2State.field_d;
        this.field_G.tooltip = UiWidget.field_r;
        this.field_F.tooltip = PasswordConfirmationAndNameIndex.field_a;
        this.field_D.tooltip = ColorizeOperator.field_m;
        this.field_H.tooltip = EmailUpdateMessages.field_c;
        this.field_C.setFieldValidator(7, new AccountNameAvailabilityValidator(this.field_C));
        this.field_I.setFieldValidator(7, new EmailFormatValidator(this.field_I));
        this.field_K.setFieldValidator(7, new ConfirmedEmailAvailabilityValidator(this.field_K, this.field_I));
        this.field_G.setFieldValidator(7, new PasswordValidator(this.field_G, this.field_C, this.field_I));
        this.field_F.setFieldValidator(7, new MatchingFieldValidator(this.field_F, this.field_G));
        this.field_D.setFieldValidator(7, new AgeValidator(this.field_D));
        this.field_L.field_z = false;
        this.field_L.renderer = (WidgetRenderer) ((Object) new ThreePieceButtonRenderer());
        this.field_M.renderer = (WidgetRenderer) ((Object) new LinkWidgetRenderer());
        this.field_C.renderer = (WidgetRenderer) ((Object) new StandardTextFieldPainter(10000536));
        StandardTextFieldPainter dupTemp$0 = new StandardTextFieldPainter(10000536);
        this.field_K.renderer = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_I.renderer = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_D.renderer = (WidgetRenderer) ((Object) new StandardTextFieldPainter(10000536));
        this.field_H.renderer = (WidgetRenderer) ((Object) new FrameAndConfirmButtonPainter());
        PasswordMaskedTextRenderer dupTemp$1 = new PasswordMaskedTextRenderer(10000536);
        this.field_F.renderer = (WidgetRenderer) ((Object) dupTemp$1);
        this.field_G.renderer = (WidgetRenderer) ((Object) dupTemp$1);
        String var2 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{this.getLinkOpenMarkup(-81), this.getLinkCloseMarkup((byte) 125)}, ZombiesAnimation.field_x);
        int var3 = 20;
        var3 = var3 + this.addLabeledField(var3, 170, EmailLoginLabelState.field_a, this.field_I, 120);
        var3 = var3 + (5 + this.addLabeledFieldWithValidationMessage(this.field_K, "", var3, 20, 170, (byte) -14, ConfirmEmailLabelState.field_b));
        var3 = var3 + this.addLabeledField(var3, 170, MassPoisonSpecial.field_r, this.field_G, 120);
        var3 = var3 + (this.addLabeledFieldWithDefaultValidationMessage(-20199, var3, this.field_F, BacteriumHorizontalSlideAnimation.field_m, AccountConfirmationAndInputState.field_a, 170) + 5);
        var3 = var3 + (this.addLabeledFieldWithDefaultValidationMessage(-20199, var3, this.field_C, FridgeInterface.field_u, DreamsAnimation.field_v, 170) + 5);
        var3 = var3 + this.addLabeledFieldWithValidationIcon(ResourceArchive.field_h, var3, 170, (byte) -32, this.field_D);
        LabeledWidgetContainer var4 = new LabeledWidgetContainer(46, var3, -90 + this.width, 25, this.field_H, true, this.width - 120, 5, LoginBrowserState.field_l, 11579568, FridgeFoodIconWidget.field_vb);
        this.addChild(var4, 38);
        var3 = var3 + var4.height;
        DefaultWidgetRenderer var5 = new DefaultWidgetRenderer(InterfaceFontState.field_a, 0, 0, 0, 0, 16777215, -1, 0, 0, InterfaceFontState.field_a.field_u, -1, 2147483647, true);
        this.field_E = new LinkTextWidget(var2, var5);
        this.field_E.tooltip = "";
        this.field_E.setHotspotTooltip(1, 0, DuplicateFriendMessageState.field_b);
        this.field_E.setHotspotTooltip(1, 1, DuplicateFriendMessageState.field_b);
        this.field_E.listener = (WidgetListener) (this);
        this.field_E.setTextBounds(var3, -90 + this.width, 46, (byte) -50);
        var3 = var3 + (15 + this.field_E.height);
        this.addChild(this.field_E, 102);
        int var6 = 4;
        int var7 = 200;
        this.field_L.setBounds(496 - var7 >> 1, 40, (byte) 59, var7, var3);
        this.field_M.setBounds(3 + var6, 40, (byte) 59, 60, 15 + var3);
        this.field_M.listener = (WidgetListener) (this);
        this.field_L.listener = (WidgetListener) (this);
        this.addChild(this.field_L, -126);
        this.addChild(this.field_M, -120);
        this.field_J = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_J.setBounds(60 + (this.field_C.x + this.field_C.width), 150, (byte) 59, -60 + (-this.field_C.width - this.field_C.x) + this.width, 20 + this.field_C.y);
        this.addChild(this.field_J, 39);
        this.setBounds(0, var6 + var3 + 55, (byte) 59, 496, 0);
    }

    private final String getLinkOpenMarkup(int param0) {
        int var2 = 6 % ((-21 - param0) / 53);
        return "<u=2164A2><col=2164A2>";
    }

    private final int addLabeledFieldWithDefaultValidationMessage(int param0, int param1, UiWidget param2, String param3, String param4, int param5) {
        int discarded$1 = 0;
        RuntimeException var7 = null;
        String var8 = null;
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
          if (param0 != -20199) {
            var8 = (String) null;
            discarded$1 = this.addLabeledFieldWithDefaultValidationMessage(15, -119, (UiWidget) null, (String) null, (String) null, -67);
          }
          stackIn_3_0 = this.addLabeledFieldWithValidationMessage(param2, param3, param1, 35, param5, (byte) -14, param4);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("ue.G(").append(param0).append(',').append(param1).append(',');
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
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param5).append(')').toString());
        }
    }

    public final void onNameSuggestionSelected(String param0, byte param1) {
        ValidatedTextField var3 = null;
        String var4 = null;
        try {
          var3 = this.field_C;
          var4 = param0;
          ((TextInputWidget) ((Object) var3)).setText((byte) 121, var4, false);
          int var3_int = 112 / ((param1 + 41) / 37);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ue.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final void onWidgetActivated(int param0, InteractiveWidget param1, int param2, byte param3, int param4) {
        boolean discarded$1 = false;
        RuntimeException var6 = null;
        UiWidget var7 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 < 50) {
            var7 = (UiWidget) null;
            this.handleKey(65, 76, 'ￜ', (UiWidget) null);
          }
          if (this.field_M == param1) {
            MusicPatchPcmStream.openReportAbusePanel((byte) 70);
            return;
          }
          if (param1 != this.field_L) {
            return;
          }
          discarded$1 = this.submitRegistration(-11199);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_9_0 = var6;
          stackIn_9_1 = new StringBuilder().append("ue.AA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void updateMouseOver(int param0, int param1, UiWidget param2, int param3) {
        if (param3 != 20) {
          return;
        }
        try {
          super.updateMouseOver(param0, param1, param2, param3 ^ 0);
          this.field_L.field_z = this.canSubmitRegistration(0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ue.O(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final boolean handleKey(int param0, int param1, char param2, UiWidget param3) {
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param1 == 98) {
            stackIn_6_0 = this.focusPreviousChild(-126, param3);
            return stackIn_6_0;
          }
          if (param1 != 99) {
            return false;
          }
          stackIn_10_0 = this.focusNextChild(param3, 1);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("ue.I(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    private final int addLabeledField(int param0, int param1, String param2, UiWidget param3, int param4) {
        LabeledWidgetContainer var6 = null;
        RuntimeException var6_ref = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = new LabeledWidgetContainer(20, param0, 120 + param1, 25, param3, false, param4, 3, InterfaceFontState.field_a, 16777215, param2);
          this.addChild(var6, 63);
          stackIn_1_0 = var6.height;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_4_0 = var6_ref;
          stackIn_4_1 = new StringBuilder().append("ue.R(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param4).append(')').toString());
        }
    }

    private final boolean submitRegistration(int param0) {
        int discarded$0 = 0;
        if (!this.canSubmitRegistration(0)) {
          return false;
        }
        if (param0 != -11199) {
          String var4 = (String) null;
          discarded$0 = this.addLabeledFieldWithValidationMessage((UiWidget) null, (String) null, 10, -70, 12, (byte) 90, (String) null);
        }
        int var2 = -1;
        try {
          var2 = Integer.parseInt(this.field_D.text);
        } catch (NumberFormatException numberFormatException) {
        }
        return SpiltMilkSpecial.beginAccountCreation(var2, this.field_H.field_B, this, 114, this.field_G.text, this.field_I.text, this.field_C.text);
    }

    private final boolean isFieldReadyForRegistration(int param0, FieldValidatorProvider param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        InputValidationResult var4 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = param1.getFieldValidator(16728128);
          if (var3 == null) {
            return true;
          }
          var4 = var3.getValidationStatus(-19704);
          if (var4 == FoodShopPanel.field_f) {
            return false;
          }
          if (param0 != 25323) {
            return false;
          }
          if (var4 == ActiveSoundEffect.field_g) {
            return false;
          }
          if (FridgeFoodInstructionText.field_o != var4) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_19_0 = var3_ref;
          stackIn_19_1 = new StringBuilder().append("ue.T(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    private final boolean canSubmitRegistration(int param0) {
        if (!this.isFieldReadyForRegistration(25323, (FieldValidatorProvider) (this.field_C))) {
          return false;
        }
        if (!this.isFieldReadyForRegistration(25323, (FieldValidatorProvider) (this.field_I))) {
          return false;
        }
        if (!this.isFieldReadyForRegistration(param0 + 25323, (FieldValidatorProvider) (this.field_K))) {
          return false;
        }
        if (!this.isFieldReadyForRegistration(25323, (FieldValidatorProvider) (this.field_G))) {
          return false;
        }
        if (!this.isFieldReadyForRegistration(25323, (FieldValidatorProvider) (this.field_F))) {
          return false;
        }
        if (!this.isFieldReadyForRegistration(param0 + 25323, (FieldValidatorProvider) (this.field_D))) {
          return false;
        }
        if (param0 == 0) {
          return true;
        }
        this.field_M = (InteractiveWidget) null;
        return true;
    }

    static {
        field_N = -1;
    }
}
