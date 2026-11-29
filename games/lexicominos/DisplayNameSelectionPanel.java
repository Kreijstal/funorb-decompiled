/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayNameSelectionPanel extends DequeWidgetContainer implements NameSuggestionListener, WidgetActivationListener {
    static int field_D;
    NameSuggestionsPanel field_F;
    private ValidatedTextField field_E;
    private InteractiveWidget field_B;
    private InteractiveWidget field_G;
    static String field_C;

    public final void onNameSuggestionSelected(String param0, byte param1) {
        ValidatedTextField var3 = null;
        String var4 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          var3 = this.field_E;
          var4 = param0;
          ((EditableTextField) ((Object) var3)).setText(var4, -1, false);
          if (param1 < 103) {
            DisplayNameSelectionPanel.clearStaticReferences(89);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_5_0 = var3_ref;
          stackIn_5_1 = new StringBuilder().append("r.HA(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(')').toString());
        }
    }

    private final int addLabeledFieldWithDefaultValidationMessage(String param0, String param1, UiWidget param2, int param3, int param4, int param5) {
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
          if (param3 != 11271) {
            this.field_F = (NameSuggestionsPanel) null;
          }
          stackIn_3_0 = this.addLabeledFieldWithValidationMessage(param1, 35, 93, param5, param0, param4, param2);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("r.E(");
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
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    public final void onWidgetActivated(int param0, int param1, int param2, int param3, InteractiveWidget param4) {
        String var7 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          if (param2 != 215535458) {
            var7 = (String) null;
            this.onNameSuggestionSelected((String) null, (byte) 106);
          }
          if (this.field_B == param4) {
            NetworkArchiveRequest.showEmptyLoginPanel(255);
          } else {
            if (this.field_G == param4) {
              this.submitDisplayName(126);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_9_0 = var6;
          stackIn_9_1 = new StringBuilder().append("r.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public final void onNameSuggestionsRefreshRequested(byte param0) {
        if (param0 != -12) {
          return;
        }
        ((AccountNameAvailabilityValidator) (this.field_E.getFieldValidator((byte) 94))).invalidateCheckedName(param0 + 95);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -100) {
          return;
        }
        field_C = null;
    }

    final void updatePointer(byte param0, UiWidget param1, int param2, int param3) {
        try {
          super.updatePointer(param0, param1, param2, param3);
          this.field_G.field_D = this.canSubmitDisplayName((byte) -89);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "r.FA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final int addLabeledFieldWithValidationMessage(String param0, int param1, int param2, int param3, String param4, int param5, UiWidget param6) {
        RuntimeException var8 = null;
        ValidationStatusWidget var9 = null;
        int var10 = 0;
        LabeledWidgetContainer var11 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var11 = new LabeledWidgetContainer(20, param3, param5 + 120, 25, param6, false, 120, 3, ResizableModalDialog.field_Q, 16777215, param0);
          this.addChild((byte) 73, var11);
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param6)).getFieldValidator((byte) 6), param4, 126, param3 + var11.field_v, 25 + param5, param1);
          var10 = -12 / ((21 - param2) / 47);
          var9.field_r = (WidgetEventListener) (this);
          this.addChild((byte) -93, var9);
          stackIn_1_0 = var9.field_v + var11.field_v;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_4_0 = var8;
          stackIn_4_1 = new StringBuilder().append("r.I(");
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
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void detachKeyboardListeners(java.awt.Component param0, int param1) {
        try {
          param0.removeKeyListener(AccountNameAvailabilityValidator.field_l);
          param0.removeFocusListener(AccountNameAvailabilityValidator.field_l);
          BrowserNavigationSupport.field_b = -1;
          if (param1 != 20) {
            ChatMessage var3 = (ChatMessage) null;
            DisplayNameSelectionPanel.appendBoundedChatHistory((ChatMessage) null, -73);
          }
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "r.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final boolean isFieldValid(int param0, FieldValidatorProvider param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        FieldValidationState var4 = null;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = param1.getFieldValidator((byte) 118);
          if (var3 == null) {
            return true;
          }
          var4 = var3.getValidationStatus((byte) 126);
          if (param0 == 4293) {
            stackIn_10_0 = (var4 == WeightedCacheEntry.field_p);
            return stackIn_10_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("r.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static void appendBoundedChatHistory(ChatMessage param0, int param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int var3 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var5 = Lexicominos.field_L ? 1 : 0;
        try {
          for (var2_int = param1; var2_int < 3; var2_int++) {
            Bzip2State.field_G[var2_int] = 0;
          }
          for (var2_intLifetime1 = 0; var2_intLifetime1 < AccountRegistrationPanel.field_H; var2_intLifetime1++) {
            if (EmailValidationError.field_d[var2_intLifetime1].field_g == param0.field_g) {
              dupTemp$3 = EmailValidationError.field_d[var2_intLifetime1].getChatHistoryCategory(-1);
              Bzip2State.field_G[dupTemp$3] = Bzip2State.field_G[dupTemp$3] + 1;
            }
          }
          dupTemp$0 = param0.getChatHistoryCategory(-1);
          Bzip2State.field_G[dupTemp$0] = Bzip2State.field_G[dupTemp$0] + 1;
          var2_intLifetime2 = 0;
          for (var3 = 0; AccountRegistrationPanel.field_H > var3; var3++) {
            boolean decompiledFrameRemainder0 = true;
            if (param0.field_g == EmailValidationError.field_d[var3].field_g) {
              var4 = EmailValidationError.field_d[var3].getChatHistoryCategory(-1);
              if (Bzip2State.field_G[var4] > ArchiveRequest.field_s) {
                Bzip2State.field_G[var4] = Bzip2State.field_G[var4] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              EmailValidationError.field_d[incrementValue$2] = EmailValidationError.field_d[var3];
            }
          }
          AccountRegistrationPanel.field_H = var2_intLifetime2;
          fieldTemp$1 = AccountRegistrationPanel.field_H;
          AccountRegistrationPanel.field_H = AccountRegistrationPanel.field_H + 1;
          EmailValidationError.field_d[fieldTemp$1] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_20_0 = var2;
          stackIn_20_1 = new StringBuilder().append("r.H(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    public DisplayNameSelectionPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_E = new ValidatedTextField("", (WidgetEventListener) null, 12);
        DefaultTextWidgetRenderer var1 = new DefaultTextWidgetRenderer(ValidatedTextField.field_T, 0, 0, 0, 0, 16777215, -1, 3, 0, ResizableModalDialog.field_Q.field_E, -1, 2147483647, true);
        UiWidget var2 = new UiWidget(FullscreenFrameSupport.field_c, var1, (WidgetEventListener) null);
        this.field_G = new InteractiveWidget(PasswordValidator.field_l, (WidgetEventListener) null);
        this.field_B = new InteractiveWidget(DualLinkHashTable.field_a, (WidgetEventListener) null);
        this.field_E.field_q = ValidatedTextField.field_Q;
        this.field_E.setFieldValidator(new AccountNameAvailabilityValidator(this.field_E), (byte) 23);
        this.field_G.field_D = false;
        this.field_G.field_i = (WidgetRenderer) ((Object) new TintedButtonPainter());
        this.field_B.field_i = (WidgetRenderer) ((Object) new HyperlinkWidgetPainter());
        this.field_E.field_i = (WidgetRenderer) ((Object) new GradientPanelPainter(10000536));
        int var3 = 20;
        int var4 = 4;
        int var5 = 200;
        var2.setBounds(50, 270, true, var3, 20);
        var3 += 50;
        this.addChild((byte) 106, var2);
        var3 = var3 + (5 + this.addLabeledFieldWithDefaultValidationMessage(NetworkGameClient.field_C, SocialContactEntry.field_kb, this.field_E, 11271, 170, var3));
        this.field_G.setBounds(40, var5, true, var3, 496 - var5 >> 1);
        this.field_B.setBounds(40, 60, true, 15 + var3, var4 + 3);
        this.field_B.field_r = (WidgetEventListener) (this);
        this.field_G.field_r = (WidgetEventListener) (this);
        this.addChild((byte) -97, this.field_G);
        this.addChild((byte) -67, this.field_B);
        this.field_F = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_F.setBounds(150, this.field_j - this.field_E.field_t + (-this.field_E.field_j - 60), true, 20, this.field_E.field_j + this.field_E.field_t + 60);
        this.addChild((byte) 53, this.field_F);
        this.setBounds(55 + (var3 + var4), 496, true, 0, 0);
    }

    private final boolean canSubmitDisplayName(byte param0) {
        int var2 = -82 % ((param0 - 48) / 58);
        if (!this.isFieldValid(4293, (FieldValidatorProvider) (this.field_E))) {
          return false;
        }
        return true;
    }

    final boolean handleKey(char param0, int param1, UiWidget param2, byte param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, (byte) -105)) {
            return true;
          }
          if (param1 == 98) {
            stackIn_6_0 = this.focusPreviousChild(0, param2);
            return stackIn_6_0;
          }
          var5_int = 3 % ((-13 - param3) / 55);
          if (param1 != 99) {
            return false;
          }
          stackIn_10_0 = this.focusNextChild((byte) 119, param2);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("r.P(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
        }
    }

    private final void submitDisplayName(int param0) {
        if (!this.canSubmitDisplayName((byte) 114)) {
          return;
        }
        if (param0 < 108) {
          this.field_F = (NameSuggestionsPanel) null;
        }
        DialogTransitionPhase.submitIdentifierAndStartLogin((byte) 112, this.field_E.field_u);
    }

    static {
        field_C = "Type your password again to make sure it's correct";
    }
}
