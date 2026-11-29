/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRegistrationPanel extends DequeWidgetContainer implements TextHotspotListener, WidgetActivationListener, NameSuggestionListener {
    private ValidatedTextField field_P;
    static String field_S;
    private CheckboxWidget field_V;
    private RichTextWidget field_L;
    NameSuggestionsPanel field_U;
    static String[] field_N;
    private InteractiveWidget field_K;
    private ValidatedTextField field_Q;
    private ValidatedTextField field_O;
    private InteractiveWidget field_R;
    static int field_T;
    private ValidatedTextField field_J;
    private ValidatedTextField field_I;
    private ValidatedTextField field_M;

    public final void onNameSuggestionSelected(String param0, int param1) {
        ValidatedTextField var3 = null;
        String var5 = null;
        try {
          int var4 = -26 % ((param1 - 22) / 62);
          var3 = this.field_I;
          var5 = param0;
          ((EditableTextField) ((Object) var3)).setText(false, false, var5);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "ik.M(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final void onNameSuggestionsRefreshRequested(byte param0) {
        ((AccountNameAvailabilityValidator) (this.field_I.getFieldValidator(35))).invalidateCheckedName((byte) -78);
        if (param0 != 47) {
          this.field_U = (NameSuggestionsPanel) null;
        }
    }

    private final int addLabeledField(int param0, int param1, String param2, UiWidget param3, int param4) {
        LabeledWidgetContainer var6 = null;
        RuntimeException var6_ref = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = new LabeledWidgetContainer(20, param1, param0 + 120, 25, param3, false, 120, 3, FinishEditingAction.field_d, 16777215, param2);
          if (param4 != -2791) {
            stackIn_2_0 = -15;
            return stackIn_2_0;
          }
          this.addChild(param4 + 2790, var6);
          stackIn_4_0 = var6.field_q;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_7_0 = var6_ref;
          stackIn_7_1 = new StringBuilder().append("ik.Q(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param4).append(')').toString());
        }
    }

    public final void onTextHotspotActivated(RichTextWidget param0, int param1, int param2, int param3) {
        int var6 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = MinerDisturbance.field_ab;
        try {
          if (param2 != 12278) {
            this.field_V = (CheckboxWidget) null;
          }
          if (param3 != 0) {
            if (param3 != 1) {
              if (param3 == 2) {
                GuestPlayConfirmationForm.queueAppletPageNavigation(5, "conduct.ws");
              }
            } else {
              GuestPlayConfirmationForm.queueAppletPageNavigation(5, "privacy.ws");
            }
          } else {
            GuestPlayConfirmationForm.queueAppletPageNavigation(5, "terms.ws");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("ik.I(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final String getLinkCloseMarkup(int param0) {
        if (param0 != 4979) {
          this.field_J = (ValidatedTextField) null;
        }
        return "</col></u>";
    }

    public final void onWidgetActivated(int param0, byte param1, InteractiveWidget param2, int param3, int param4) {
        boolean discarded$1 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          if (param1 != 6) {
            field_N = (String[]) null;
          }
          if (this.field_R == param2) {
            WeightedLruCache.showGuestPlayConfirmation(-118);
          } else {
            if (this.field_K == param2) {
              discarded$1 = this.submitRegistration(-1);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_9_0 = var6;
          stackIn_9_1 = new StringBuilder().append("ik.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final int addLabeledFieldWithValidationIcon(String param0, UiWidget param1, int param2, int param3, int param4) {
        RuntimeException var6 = null;
        ValidationStatusIcon var7 = null;
        int var8 = 0;
        LabeledWidgetContainer var9 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var9 = new LabeledWidgetContainer(20, param3, param2 + 120, 25, param1, false, 120, 3, FinishEditingAction.field_d, 16777215, param0);
          var8 = -5 % ((param4 - 51) / 37);
          this.addChild(-1, var9);
          var7 = new ValidationStatusIcon(((FieldValidatorProvider) ((Object) param1)).getFieldValidator(35));
          this.addChild(-1, var7);
          var7.setBounds(15, -107, var9.field_v + (var9.field_u + 3), 15, (-15 + var9.field_q >> 1) + var9.field_t);
          stackIn_1_0 = var9.field_q;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_4_0 = var6;
          stackIn_4_1 = new StringBuilder().append("ik.N(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final String getLinkOpenMarkup(byte param0) {
        int var2 = 90 / ((param0 - 43) / 34);
        return "<u=2164A2><col=2164A2>";
    }

    private final int addLabeledFieldWithValidationMessage(int param0, String param1, String param2, UiWidget param3, int param4, byte param5, int param6) {
        int discarded$1 = 0;
        RuntimeException var8 = null;
        ValidationStatusWidget var9 = null;
        UiWidget var10 = null;
        LabeledWidgetContainer var11 = null;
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
          var11 = new LabeledWidgetContainer(20, param4, 120 + param6, 25, param3, false, 120, 3, FinishEditingAction.field_d, 16777215, param1);
          if (param5 > -53) {
            var10 = (UiWidget) null;
            discarded$1 = this.addLabeledField(-80, -80, (String) null, (UiWidget) null, 39);
          }
          this.addChild(-1, var11);
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param3)).getFieldValidator(35), param2, 126, var11.field_q + param4, 50 + param6, param0);
          var9.field_y = (WidgetEventListener) (this);
          this.addChild(-1, var9);
          stackIn_3_0 = var11.field_q + var9.field_q;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("ik.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final void updatePointer(int param0, int param1, byte param2, UiWidget param3) {
        if (param2 <= 49) {
          return;
        }
        try {
          super.updatePointer(param0, param1, (byte) 123, param3);
          this.field_K.field_E = this.canSubmitRegistration(true);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "ik.V(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    public static void resetStaticState(int param0) {
        field_S = null;
        if (param0 != 120) {
          field_T = -63;
        }
        field_N = null;
    }

    final static FrameTimer createFrameClock(byte param0) {
        if (param0 != -2) {
          return (FrameTimer) null;
        }
        return (FrameTimer) ((Object) new NanoFrameTimer());
    }

    final boolean handleKey(char param0, UiWidget param1, byte param2, int param3) {
        RuntimeException var5 = null;
        boolean stackIn_7_0 = false;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param3 == 98) {
            stackIn_7_0 = this.focusPreviousChild(param1, param2 ^ -79);
            return stackIn_7_0;
          }
          if (param3 != 99) {
            return false;
          }
          stackIn_10_0 = this.focusNextChild(param1, (byte) 12);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_15_0 = var5;
          stackIn_15_1 = new StringBuilder().append("ik.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final boolean isFieldReadyForRegistration(int param0, FieldValidatorProvider param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        MineHintAndSpriteState var4 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = param1.getFieldValidator(35);
          if (var3 == null) {
            return true;
          }
          if (param0 != 0) {
            this.field_M = (ValidatedTextField) null;
          }
          var4 = var3.getValidationStatus(param0 + 24595);
          if (var4 == CsvAndClientPacketSupport.field_d) {
            return false;
          }
          if (var4 == MenuSelectionInput.field_f) {
            return false;
          }
          if (var4 != ValidatedTextField.field_W) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_19_0 = var3_ref;
          stackIn_19_1 = new StringBuilder().append("ik.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    public AccountRegistrationPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_I = new ValidatedTextField("", (WidgetEventListener) null, 12);
        this.field_P = new ValidatedTextField("", (WidgetEventListener) null, 100);
        this.field_M = new ValidatedTextField("", (WidgetEventListener) null, 100);
        this.field_J = new ValidatedTextField("", (WidgetEventListener) null, 20);
        this.field_O = new ValidatedTextField("", (WidgetEventListener) null, 20);
        this.field_Q = new ValidatedTextField("", (WidgetEventListener) null, 3);
        int var1 = 1;
        this.field_V = new CheckboxWidget("", (WidgetEventListener) null, var1 != 0);
        this.field_K = new InteractiveWidget(MusicPatchNode.field_r, (WidgetEventListener) null);
        this.field_R = new InteractiveWidget(WeightedLruCache.field_c, (WidgetEventListener) null);
        this.field_I.field_n = ImageProducerRasterBuffer.field_l;
        this.field_P.field_n = DialogMessagePane.field_I;
        this.field_M.field_n = GameTextResources.field_b;
        this.field_J.field_n = UiWidget.field_C;
        this.field_O.field_n = AchievementSubmission.field_v;
        this.field_Q.field_n = SocketArchiveNetworkClient.field_t;
        this.field_V.field_n = MineProgressSupport.field_a;
        this.field_I.setFieldValidator(new AccountNameAvailabilityValidator(this.field_I), 1048576);
        this.field_P.setFieldValidator(new EmailFormatValidator(this.field_P), 1048576);
        this.field_M.setFieldValidator(new ConfirmedEmailAvailabilityValidator(this.field_M, this.field_P), 1048576);
        this.field_J.setFieldValidator(new PasswordValidator(this.field_J, this.field_I, this.field_P), 1048576);
        this.field_O.setFieldValidator(new MatchingFieldValidator(this.field_O, this.field_J), 1048576);
        this.field_Q.setFieldValidator(new AgeValidator(this.field_Q), 1048576);
        this.field_K.field_E = false;
        this.field_K.field_A = (WidgetRenderer) ((Object) new TintedButtonRenderer());
        this.field_R.field_A = (WidgetRenderer) ((Object) new UnderlinedLinkRenderer());
        this.field_I.field_A = (WidgetRenderer) ((Object) new GradientBorderTextRenderer(10000536));
        GradientBorderTextRenderer dupTemp$0 = new GradientBorderTextRenderer(10000536);
        this.field_M.field_A = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_P.field_A = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_Q.field_A = (WidgetRenderer) ((Object) new GradientBorderTextRenderer(10000536));
        this.field_V.field_A = (WidgetRenderer) ((Object) new CheckboxWidgetRenderer());
        LoadingProgressSupport dupTemp$1 = new LoadingProgressSupport(10000536);
        this.field_O.field_A = (WidgetRenderer) ((Object) dupTemp$1);
        this.field_J.field_A = (WidgetRenderer) ((Object) dupTemp$1);
        String var2 = DefaultTextStyle.substituteIndexedPlaceholders((byte) -120, ClientStartupSupport.field_g, new String[]{this.getLinkOpenMarkup((byte) 88), this.getLinkCloseMarkup(4979)});
        int var3 = 20;
        var3 = var3 + this.addLabeledField(170, var3, ChatHistoryEntry.field_i, this.field_P, -2791);
        var3 = var3 + (5 + this.addLabeledFieldWithValidationMessage(20, MidiPcmStream.field_cb, "", this.field_M, var3, (byte) -116, 170));
        var3 = var3 + this.addLabeledField(170, var3, PlaceEffluviumOreEditorTool.field_c, this.field_J, -2791);
        var3 = var3 + (5 + this.addLabeledFieldWithDefaultValidationMessage(170, MidiPcmStream.field_E, var3, this.field_O, -100, DirectByteStorage.field_d));
        var3 = var3 + (5 + this.addLabeledFieldWithDefaultValidationMessage(170, SpriteState.field_w, var3, this.field_I, -100, PcmResampler.field_c));
        var3 = var3 + this.addLabeledFieldWithValidationIcon(EmailLoginCredentials.field_j, this.field_Q, 170, var3, 105);
        LabeledWidgetContainer var4 = new LabeledWidgetContainer(46, var3, this.field_v - 90, 25, this.field_V, true, -120 + this.field_v, 5, AchievementSubmission.field_q, 11579568, MinerMarket.field_x);
        this.addChild(-1, var4);
        var3 = var3 + var4.field_q;
        DefaultTextWidgetRenderer var5 = new DefaultTextWidgetRenderer(FinishEditingAction.field_d, 0, 0, 0, 0, 16777215, -1, 0, 0, FinishEditingAction.field_d.field_I, -1, 2147483647, true);
        this.field_L = new RichTextWidget(var2, var5);
        this.field_L.field_n = "";
        this.field_L.setHotspotTooltip(-115, 0, ExpansionPanelState.field_d);
        this.field_L.setHotspotTooltip(-68, 1, ExpansionPanelState.field_d);
        this.field_L.field_y = (WidgetEventListener) (this);
        this.field_L.setTextBounds(46, -90 + this.field_v, 32088, var3);
        var3 = var3 + (15 + this.field_L.field_q);
        this.addChild(-1, this.field_L);
        int var6 = 4;
        int var7 = 200;
        this.field_K.setBounds(40, -39, 496 - var7 >> 1, var7, var3);
        this.field_R.setBounds(40, -49, var6 + 3, 60, 15 + var3);
        this.field_R.field_y = (WidgetEventListener) (this);
        this.field_K.field_y = (WidgetEventListener) (this);
        this.addChild(-1, this.field_K);
        this.addChild(-1, this.field_R);
        this.field_U = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_U.setBounds(150, -36, 60 + this.field_I.field_v + this.field_I.field_u, this.field_v - (this.field_I.field_u - (-this.field_I.field_v - 60)), 20 + this.field_I.field_t);
        this.addChild(-1, this.field_U);
        this.setBounds(55 + (var3 + var6), -45, 0, 496, 0);
    }

    private final boolean canSubmitRegistration(boolean param0) {
        if (this.isFieldReadyForRegistration(0, (FieldValidatorProvider) (this.field_I)) &&
          this.isFieldReadyForRegistration(0, (FieldValidatorProvider) (this.field_P)) &&
          this.isFieldReadyForRegistration(0, (FieldValidatorProvider) (this.field_M)) &&
          this.isFieldReadyForRegistration(0, (FieldValidatorProvider) (this.field_J)) &&
          this.isFieldReadyForRegistration(0, (FieldValidatorProvider) (this.field_O))) {
          if (!this.isFieldReadyForRegistration(0, (FieldValidatorProvider) (this.field_Q))) {
            return false;
          }
          if (!param0) {
            this.field_U = (NameSuggestionsPanel) null;
          }
          return true;
        }
        return false;
    }

    private final boolean submitRegistration(int param0) {
        if (!this.canSubmitRegistration(true)) {
          return false;
        }
        int var2 = param0;
        try {
          var2 = Integer.parseInt(this.field_Q.field_s);
        } catch (NumberFormatException numberFormatException) {
        }
        return AccountNameAvailabilityValidator.beginAccountCreation(this.field_I.field_s, var2, this, this.field_V.field_H, param0 ^ 82, this.field_J.field_s, this.field_P.field_s);
    }

    final static void drawClientNoticeContents(int param0) {
        int var3 = 0;
        int stackIn_19_0 = 0;
        String stackIn_25_0 = null;
        int stackIn_29_0 = 0;
        String stackIn_35_0 = null;
        String stackIn_40_0 = null;
        boolean stackIn_41_1 = false;
        NineSliceFrame stackIn_45_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        long var3_long = 0L;
        int var4 = 0;
        int var5 = 0;
        String var6 = null;
        int var7 = 0;
        int var8 = 0;
        NineSliceFrame var9 = null;
        int var10 = 0;
        int var7Lifetime1;
        int var8Lifetime1;
        var10 = MinerDisturbance.field_ab;
        try {
          var1_int = DelimitedTextField.field_p;
          var2 = 0;
          if (CheckboxWidget.field_M == 2) {
            var3_long = MonotonicClientClock.correctedCurrentTimeMillis((byte) 121) - AlternateEncodedNameLoginCredentials.field_o;
            var2 = (int)((10999L - var3_long) / 1000L);
            if (0 > var2) {
              var2 = 0;
            }
          }
          for (var3 = 0; var3 < MarkerSlider.field_K.length; var3++) {
            var4 = IsaacRandom.field_m[var3];
            if (0 <= var4) {
              if (var4 == PlaceIceEditorTool.field_a.field_e) {
                var5 = CsvAndClientPacketSupport.field_b;
              } else {
                var5 = LabeledWidgetContainer.field_J;
              }
            } else {
              var5 = SoftwareMesh.field_K;
            }
            var6 = MarkerSlider.field_K[var3];
            if (CheckboxWidget.field_M == 2 &&
              var2 == 1) {
              if (MouseWheelInput.field_g.length >= MineAchievementMenu.field_c.length) {
                stackIn_19_0 = MouseWheelInput.field_g.length;
              } else {
                stackIn_19_0 = MineAchievementMenu.field_c.length;
              }
              var7 = stackIn_19_0;
              if (var3 >= 6 &&
                var7 + 6 > var3) {
                if (-var7 + MouseWheelInput.field_g.length + (var3 - 6) < 0) {
                  stackIn_25_0 = "";
                } else {
                  stackIn_25_0 = MouseWheelInput.field_g[MouseWheelInput.field_g.length - 6 + var3 - var7];
                }
                var6 = stackIn_25_0;
              }
              if (field_N.length <= SecondaryNodeHashTable.field_f.length) {
                stackIn_29_0 = SecondaryNodeHashTable.field_f.length;
              } else {
                stackIn_29_0 = field_N.length;
              }
              var8 = stackIn_29_0;
              if (var3 >= var7 + 7 &&
                var3 < 7 - (-var7 - var8)) {
                if (var3 - (7 + var7) < SecondaryNodeHashTable.field_f.length) {
                  stackIn_35_0 = SecondaryNodeHashTable.field_f[-var7 + (-7 + var3)];
                } else {
                  stackIn_35_0 = "";
                }
                var6 = stackIn_35_0;
              }
            }
            if (var4 == -2) {
              var6 = Integer.toString(var2);
            }
            stackIn_40_0 = var6;
            stackIn_41_1 = !(0 > var4);
            var7Lifetime1 = PlaceBouldersEditorTool.measureMenuRowText(stackIn_40_0, stackIn_41_1, -15388);
            var8Lifetime1 = -(var7Lifetime1 >> 1) + PlaceRockEditorTool.field_e;
            if (0 <= var4) {
              var1_int = var1_int + SpriteState.field_z;
              if (var4 != PlaceIceEditorTool.field_a.field_e) {
                stackIn_45_0 = IsaacRandom.field_j;
              } else {
                stackIn_45_0 = RadialSelectorWidget.field_O;
              }
              var9 = stackIn_45_0;
              if (var9 != null) {
                var9.drawFrame(RasterTargetSnapshot.field_u + (OutgoingGamePacketState.field_d << 1), var1_int, var7Lifetime1 + (FillWaterEditorTool.field_a << 1), 26202, var8Lifetime1 - FillWaterEditorTool.field_a);
              }
              var1_int = var1_int + OutgoingGamePacketState.field_d;
            }
            if (var4 >= 0) {
              IntrusiveDeque.field_b.drawString(var6, var8Lifetime1, DiskCacheWorker.field_e + var1_int, var5, -1);
              var1_int = var1_int + (SpriteState.field_z + (OutgoingGamePacketState.field_d + RasterTargetSnapshot.field_u));
            } else {
              DialogTransitionStage.field_b.drawString(var6, var8Lifetime1, var1_int + AccountStatusText.field_a, var5, -1);
              var1_int = var1_int + CrossfadingMidiPcmStream.field_z;
            }
          }
          if (param0 > -86) {
            field_N = (String[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "ik.E(" + param0 + ')');
        }
    }

    private final int addLabeledFieldWithDefaultValidationMessage(int param0, String param1, int param2, UiWidget param3, int param4, String param5) {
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
          if (param4 != -100) {
            this.field_V = (CheckboxWidget) null;
          }
          stackIn_3_0 = this.addLabeledFieldWithValidationMessage(35, param5, param1, param3, param2, (byte) -108, param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("ik.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    static {
        field_S = "Unpacking music";
        field_T = 0;
    }
}
