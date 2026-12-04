/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRegistrationPanel extends DequeWidgetContainer implements TextHotspotListener, WidgetActivationListener, NameSuggestionListener {
    private ValidatedTextField field_E;
    private ValidatedTextField field_u;
    private RichTextWidget field_C;
    NameSuggestionsPanel field_B;
    private ValidatedTextField field_x;
    private ValidatedTextField field_F;
    static IntrusiveDeque hudMessages;
    private ValidatedTextField field_D;
    static String[] field_G;
    private CheckboxWidget field_z;
    private ValidatedTextField field_y;
    private InteractiveWidget field_A;
    private InteractiveWidget field_w;
    static Sprite field_v;

    public final void onWidgetActivated(int param0, InteractiveWidget param1, int param2, int param3, byte param4) {
        try {
          if (param1 == this.field_w) {
            RasterBuffer.showGuestPlayConfirmation((byte) -26);
          } else if (this.field_A == param1) {
            boolean discarded$0 = this.submitRegistration(90);
          }
          int var6_int = 97 / ((param4 + 27) / 61);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "wd.DA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final boolean handleKey(int param0, int param1, char param2, UiWidget param3) {
        String stackIn_13_2 = null;
        try {
          int var5_int = 120 / ((-53 - param0) / 33);
          if (super.handleKey(-127, param1, param2, param3)) {
            return true;
          }
          if (param1 == 98) {
            boolean stackIn_5_0 = this.focusPreviousChild(param3, -99);
            return stackIn_5_0;
          }
          if (param1 != 99) {
            return false;
          }
          boolean stackIn_9_0 = this.focusNextChild(80, param3);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_12_0 = var5;
          StringBuilder stackIn_12_1 = new StringBuilder().append("wd.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public final void onNameSuggestionSelected(String param0, int param1) {
        try {
          if (param1 != 10000536) {
            InteractiveWidget var5 = (InteractiveWidget) null;
            this.onWidgetActivated(-60, (InteractiveWidget) null, -13, 100, (byte) -81);
          }
          ValidatedTextField var3 = this.field_D;
          String var4 = param0;
          ((EditableTextField) ((Object) var3)).setText(param1 ^ -10013047, var4, false);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "wd.W(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final boolean submitRegistration(int param0) {
        if (!this.canSubmitRegistration(-105)) {
          return false;
        }
        int var2 = -1;
        try {
          var2 = Integer.parseInt(this.field_x.field_f);
          int var3_int = -1 / ((param0 - 21) / 45);
        } catch (NumberFormatException numberFormatException) {
        }
        return OpenGlNormalCubeMapEffect.beginAccountRegistration(this.field_D.field_f, var2, this.field_y.field_f, this.field_E.field_f, this, 0, this.field_z.field_s);
    }

    final void updatePointer(byte param0, UiWidget param1, int param2, int param3) {
        try {
          super.updatePointer((byte) 79, param1, param2, param3);
          this.field_A.field_u = this.canSubmitRegistration(56);
          if (param0 < 13) {
            AccountRegistrationPanel.clearRegistrationPanelSharedReferences(-67);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "wd.S(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final int addLabeledFieldWithValidationMessage(String param0, int param1, UiWidget param2, byte param3, int param4, int param5, String param6) {
        String stackIn_7_2 = null;
        String stackIn_10_2 = null;
        String stackIn_13_2 = null;
        try {
          LabeledWidgetContainer var10 = new LabeledWidgetContainer(20, param1, 120 + param4, 25, param2, false, 120, 3, DialogFontAndRenderState.field_b, 16777215, param6);
          this.addChild(var10, 1);
          if (param3 != -100) {
            field_G = (String[]) null;
          }
          ValidationStatusWidget var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param2)).getFieldValidator(0), param0, 126, var10.field_n + param1, 50 + param4, param5);
          var9.field_o = (WidgetEventListener) (this);
          this.addChild(var9, 1);
          int stackIn_3_0 = var9.field_n + var10.field_n;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var8 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var8;
          StringBuilder stackIn_6_1 = new StringBuilder().append("wd.AA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          StringBuilder stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          StringBuilder stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    private final int addLabeledFieldWithDefaultValidationMessage(String param0, int param1, UiWidget param2, String param3, int param4, int param5) {
        String stackIn_7_2 = null;
        String stackIn_10_2 = null;
        String stackIn_13_2 = null;
        try {
          if (param4 != -2791) {
            this.field_D = (ValidatedTextField) null;
          }
          int stackIn_3_0 = this.addLabeledFieldWithValidationMessage(param3, param1, param2, (byte) -100, param5, 35, param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var7 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var7;
          StringBuilder stackIn_6_1 = new StringBuilder().append("wd.IA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          StringBuilder stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          StringBuilder stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    private final String getLinkOpenMarkup(int param0) {
        if (param0 >= -4) {
          InteractiveWidget var3 = (InteractiveWidget) null;
          this.onWidgetActivated(-75, (InteractiveWidget) null, -83, 121, (byte) -70);
          return "<u=2164A2><col=2164A2>";
        }
        return "<u=2164A2><col=2164A2>";
    }

    private final int addLabeledField(int param0, String param1, UiWidget param2, int param3, int param4) {
        String stackIn_7_2 = null;
        String stackIn_10_2 = null;
        try {
          LabeledWidgetContainer var6 = new LabeledWidgetContainer(20, param0, 120 + param4, 25, param2, false, 120, 3, DialogFontAndRenderState.field_b, 16777215, param1);
          if (param3 != -1) {
            hudMessages = (IntrusiveDeque) null;
          }
          this.addChild(var6, 1);
          int stackIn_3_0 = var6.field_n;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var6_ref = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var6_ref;
          StringBuilder stackIn_6_1 = new StringBuilder().append("wd.FA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          StringBuilder stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public final void onNameSuggestionsRefreshRequested(byte param0) {
        ((AccountNameAvailabilityValidator) (this.field_D.getFieldValidator(0))).invalidateCheckedName(param0 ^ 48);
        if (param0 != -77) {
          String var3 = (String) null;
          this.onNameSuggestionSelected((String) null, 30);
        }
    }

    private final String getLinkCloseMarkup(int param0) {
        int var2 = -36 % ((param0 + 23) / 44);
        return "</col></u>";
    }

    private final boolean canSubmitRegistration(int param0) {
        int var2 = -112 % ((-53 - param0) / 52);
        if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_D), -120)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_E), -121)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_u), -120)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_y), -121)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_F), -102)) {
          return false;
        }
        if (this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_x), -117)) {
          return true;
        }
        return false;
    }

    public AccountRegistrationPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_D = new ValidatedTextField("", (WidgetEventListener) null, 12);
        this.field_E = new ValidatedTextField("", (WidgetEventListener) null, 100);
        this.field_u = new ValidatedTextField("", (WidgetEventListener) null, 100);
        this.field_y = new ValidatedTextField("", (WidgetEventListener) null, 20);
        this.field_F = new ValidatedTextField("", (WidgetEventListener) null, 20);
        this.field_x = new ValidatedTextField("", (WidgetEventListener) null, 3);
        boolean var1 = true;
        this.field_z = new CheckboxWidget("", (WidgetEventListener) null, (var1));
        this.field_A = new InteractiveWidget(SoftwareViewportPanel.field_a, (WidgetEventListener) null);
        this.field_w = new InteractiveWidget(Aircraft.field_s, (WidgetEventListener) null);
        this.field_D.field_k = FullscreenUnavailableAndAccountState.field_e;
        this.field_E.field_k = AgeValidator.field_e;
        this.field_u.field_k = SeededGradientNoiseSampler.field_f;
        this.field_y.field_k = PasswordInstructionsAndReloadLabels.field_b;
        this.field_F.field_k = TitleFontSpriteDataState.field_b;
        this.field_x.field_k = MatchingFieldValidator.field_h;
        this.field_z.field_k = NoisePlaneSampler.field_b;
        this.field_D.setFieldValidator(new AccountNameAvailabilityValidator(this.field_D), 1472);
        this.field_E.setFieldValidator(new EmailFormatValidator(this.field_E), 1472);
        this.field_u.setFieldValidator(new ConfirmedEmailAvailabilityValidator(this.field_u, this.field_E), 1472);
        this.field_y.setFieldValidator(new PasswordValidator(this.field_y, this.field_D, this.field_E), 1472);
        this.field_F.setFieldValidator(new MatchingFieldValidator(this.field_F, this.field_y), 1472);
        this.field_x.setFieldValidator(new AgeValidator(this.field_x), 1472);
        this.field_A.field_u = false;
        this.field_A.field_e = (WidgetRenderer) ((Object) new FramedButtonPainter());
        this.field_w.field_e = (WidgetRenderer) ((Object) new UnderlinedActionTextPainter());
        this.field_D.field_e = (WidgetRenderer) ((Object) new FramedTextFieldPainter(10000536));
        FramedTextFieldPainter dupTemp$0 = new FramedTextFieldPainter(10000536);
        this.field_u.field_e = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_E.field_e = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_x.field_e = (WidgetRenderer) ((Object) new FramedTextFieldPainter(10000536));
        this.field_z.field_e = (WidgetRenderer) ((Object) new CheckboxPainter());
        MaskedPasswordFieldPainter dupTemp$1 = new MaskedPasswordFieldPainter(10000536);
        this.field_F.field_e = (WidgetRenderer) ((Object) dupTemp$1);
        this.field_y.field_e = (WidgetRenderer) ((Object) dupTemp$1);
        String var2 = TextSubstitutionAndClockState.substituteIndexedPlaceholders(AccountTermsNoticeState.field_b, 107, new String[]{this.getLinkOpenMarkup(-99), this.getLinkCloseMarkup(-111)});
        int var3 = 20;
        var3 = var3 + this.addLabeledField(var3, HardwareTurbulenceVolume.field_r, this.field_E, -1, 170);
        var3 = var3 + (this.addLabeledFieldWithValidationMessage("", var3, this.field_u, (byte) -100, 170, 20, ToggleBoxPainter.field_e) + 5);
        var3 = var3 + this.addLabeledField(var3, OpenGlShaderObject.field_b, this.field_y, -1, 170);
        var3 = var3 + (5 + this.addLabeledFieldWithDefaultValidationMessage(ConfirmPasswordLabelState.field_b, var3, this.field_F, OpenGlAffineTransform.field_n, -2791, 170));
        var3 = var3 + (this.addLabeledFieldWithDefaultValidationMessage(SecondaryKeyHashTable.field_g, var3, this.field_D, WidgetAppearanceLayer.field_b, -2791, 170) + 5);
        var3 = var3 + this.addLabeledFieldWithValidationIcon(false, AgeAndCancelLabels.field_b, this.field_x, var3, 170);
        LabeledWidgetContainer var4 = new LabeledWidgetContainer(46, var3, -90 + this.field_q, 25, this.field_z, true, this.field_q - 120, 5, CommonUiArchiveAndFontState.field_c, 11579568, OpenGlTextureCombineMode.field_a);
        this.addChild(var4, 1);
        var3 = var3 + var4.field_n;
        DefaultTextWidgetRenderer var5 = new DefaultTextWidgetRenderer(DialogFontAndRenderState.field_b, 0, 0, 0, 0, 16777215, -1, 0, 0, DialogFontAndRenderState.field_b.maxAscent, -1, 2147483647, true);
        this.field_C = new RichTextWidget(var2, var5);
        this.field_C.field_k = "";
        this.field_C.setHotspotTooltip(-126, QueuedArchivePayload.field_g, 0);
        this.field_C.setHotspotTooltip(-88, QueuedArchivePayload.field_g, 1);
        this.field_C.field_o = (WidgetEventListener) (this);
        this.field_C.setTextBounds(46, var3, -90 + this.field_q, (byte) 110);
        var3 = var3 + (this.field_C.field_n + 15);
        this.addChild(this.field_C, 1);
        int var6 = 4;
        int var7 = 200;
        this.field_A.setBounds(40, -var7 + 496 >> 1, var3, var7, (byte) 126);
        this.field_w.setBounds(40, var6 + 3, 15 + var3, 60, (byte) 124);
        this.field_w.field_o = (WidgetEventListener) (this);
        this.field_A.field_o = (WidgetEventListener) (this);
        this.addChild(this.field_A, 1);
        this.addChild(this.field_w, 1);
        this.field_B = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_B.setBounds(150, this.field_D.field_p + (this.field_D.field_q + 60), this.field_D.field_h + 20, -60 - this.field_D.field_q - this.field_D.field_p + this.field_q, (byte) 126);
        this.addChild(this.field_B, 1);
        this.setBounds(var3 - (-55 - var6), 0, 0, 496, (byte) 127);
    }

    final static int reverseLowBits(int param0, int param1, int param2) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var3_int = 0;
          while (param1 > 0) {
            var3_int = param2 & 1 | var3_int << 1;
            param2 = param2 >>> 1;
            param1--;
          }
          if (param0 != 12871) {
            field_G = (String[]) null;
          }
          int stackIn_7_0 = var3_int;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var3), "wd.JA(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final boolean isFieldReadyForRegistration(FieldValidatorProvider param0, int param1) {
        String stackIn_20_2 = null;
        try {
          if (param1 >= -98) {
            this.field_B = (NameSuggestionsPanel) null;
          }
          FieldValidator var3 = param0.getFieldValidator(0);
          if (var3 == null) {
            return true;
          }
          AccountValidationOutcome var4 = var3.getValidationStatus(true);
          if (InstructionsAndAccountPromptText.field_a == var4) {
            return false;
          }
          if (HardwareOpenGlRenderer.field_Pc == var4) {
            return false;
          }
          if (GameAppletShell.field_o != var4) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3_ref = decompiledCaughtException;
          RuntimeException stackIn_19_0 = var3_ref;
          StringBuilder stackIn_19_1 = new StringBuilder().append("wd.GA(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void onTextHotspotActivated(byte param0, int param1, RichTextWidget param2, int param3) {
        String stackIn_14_2 = null;
        int var6 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param0 >= -59) {
            return;
          }
          if (param3 == 0) {
            FixedCapacityNodeCache.queuePolicyPageNavigation("terms.ws", false);
            return;
          }
          if (param3 == 1) {
            FixedCapacityNodeCache.queuePolicyPageNavigation("privacy.ws", false);
            return;
          }
          if (2 != param3) {
            return;
          }
          FixedCapacityNodeCache.queuePolicyPageNavigation("conduct.ws", false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_13_0 = var5;
          StringBuilder stackIn_13_1 = new StringBuilder().append("wd.KA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearRegistrationPanelSharedReferences(int param0) {
        if (param0 == 11663) {
          field_G = null;
          hudMessages = null;
          field_v = null;
          return;
        }
        AccountRegistrationPanel.reverseLowBits(53, -86, -124);
        field_G = null;
        hudMessages = null;
        field_v = null;
    }

    private final int addLabeledFieldWithValidationIcon(boolean param0, String param1, UiWidget param2, int param3, int param4) {
        String stackIn_5_2 = null;
        String stackIn_8_2 = null;
        try {
          LabeledWidgetContainer var8 = new LabeledWidgetContainer(20, param3, 120 + param4, 25, param2, param0, 120, 3, DialogFontAndRenderState.field_b, 16777215, param1);
          this.addChild(var8, 1);
          ValidationStatusIcon var7 = new ValidationStatusIcon(((FieldValidatorProvider) ((Object) param2)).getFieldValidator(0));
          this.addChild(var7, 1);
          var7.setBounds(15, 3 + (var8.field_q + var8.field_p), (-15 + var8.field_n >> 1) + var8.field_h, 15, (byte) 123);
          int stackIn_1_0 = var8.field_n;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var6 = decompiledCaughtException;
          RuntimeException stackIn_4_0 = var6;
          StringBuilder stackIn_4_1 = new StringBuilder().append("wd.BA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          StringBuilder stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_G = new String[]{null, "To store your progress, you<nbsp>must", "To store your score, you<nbsp>must", "To store your score and progress, you<nbsp>must", "To store your achievements, you<nbsp>must", "To store your achievements and progress, you<nbsp>must", "To store your achievements and score, you<nbsp>must", "To store your achievements, score and progress, you<nbsp>must"};
        hudMessages = new IntrusiveDeque();
        field_v = new Sprite(540, 140);
    }
}
