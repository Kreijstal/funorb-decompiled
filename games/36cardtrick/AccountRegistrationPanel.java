/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRegistrationPanel extends DequeWidgetContainer implements TextHotspotListener, WidgetActivationListener, NameSuggestionListener {
    private ValidatedTextField field_D;
    private ValidatedTextField field_M;
    private ValidatedTextField field_I;
    private InteractiveWidget field_F;
    private ValidatedTextField field_K;
    private InteractiveWidget field_O;
    private ValidatedTextField field_J;
    private CheckboxWidget field_N;
    static String field_P;
    NameSuggestionsPanel field_L;
    static int field_E;
    private RichTextWidget field_H;
    private ValidatedTextField field_G;

    private final String getLinkOpenMarkup(int param0) {
        if (param0 != 2716) {
          return (String) null;
        }
        return "<u=2164A2><col=2164A2>";
    }

    private final int addLabeledFieldWithValidationIcon(int param0, int param1, String param2, byte param3, UiWidget param4) {
        RuntimeException var6 = null;
        ValidationStatusIcon var7 = null;
        LabeledWidgetContainer var8 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var8 = new LabeledWidgetContainer(20, param1, param0 + 120, 25, param4, false, 120, 3, ModalDialogHost.field_C, 16777215, param2);
          this.addChild(var8, (byte) 118);
          var7 = new ValidationStatusIcon(((FieldValidatorProvider) ((Object) param4)).getFieldValidator(-108));
          this.addChild(var7, (byte) 118);
          if (param3 != -21) {
            stackIn_2_0 = -4;
            return stackIn_2_0;
          }
          var7.setBounds(15, (-15 + var8.field_q >> 1) + var8.field_i, 15, 3 + (var8.field_h + var8.field_o), true);
          stackIn_4_0 = var8.field_q;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_7_0 = var6;
          stackIn_7_1 = new StringBuilder().append("kl.GA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final void updatePointer(int param0, int param1, UiWidget param2, int param3) {
        try {
          super.updatePointer(param0, param1, param2, param3);
          this.field_O.field_B = this.canSubmitRegistration((byte) 60);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "kl.E(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    public final void onNameSuggestionsRefreshRequested(boolean param0) {
        ((AccountNameAvailabilityValidator) (this.field_D.getFieldValidator(109))).invalidateCheckedName(102);
        if (!param0) {
          AccountRegistrationPanel.drawGradientFieldBorder(-18, 20, -112, 46, -45);
        }
    }

    final boolean handleKey(char param0, byte param1, int param2, UiWidget param3) {
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, (byte) -109, param2, param3)) {
            return true;
          }
          if (param2 == 98) {
            stackIn_6_0 = this.focusPreviousChild(106, param3);
            return stackIn_6_0;
          }
          if (param2 == 99) {
            stackIn_10_0 = this.focusNextChild(param3, (byte) -28);
            return stackIn_10_0;
          }
          if (param1 <= -99) {
            return false;
          }
          this.field_J = (ValidatedTextField) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_17_0 = var5;
          stackIn_17_1 = new StringBuilder().append("kl.S(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    public final void onTextHotspotActivated(int param0, int param1, byte param2, RichTextWidget param3) {
        int var6 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = Main.field_T;
        try {
          if (param1 != 0) {
            if (param1 == 1) {
              DualLinkNode.queuePolicyPageNavigation(0, "privacy.ws");
            } else {
              if (param1 == 2) {
                DualLinkNode.queuePolicyPageNavigation(0, "conduct.ws");
              }
            }
          } else {
            DualLinkNode.queuePolicyPageNavigation(0, "terms.ws");
          }
          if (param2 == 26) {
            return;
          }
          this.field_J = (ValidatedTextField) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("kl.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    private final boolean submitRegistration(int param0) {
        if (!this.canSubmitRegistration((byte) 38)) {
          return false;
        }
        if (param0 != 20) {
          AccountRegistrationPanel.drawGradientFieldBorder(113, 1, -15, 15, -70);
        }
        int var2 = -1;
        try {
          var2 = Integer.parseInt(this.field_I.field_r);
        } catch (NumberFormatException numberFormatException) {
        }
        return WidgetStyleDefinition.beginAccountCreation(this.field_M.field_r, this, this.field_D.field_r, this.field_G.field_r, this.field_N.field_D, param0 ^ 20, var2);
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 != -23573) {
          return;
        }
        field_P = null;
    }

    private final boolean canSubmitRegistration(byte param0) {
        if (!this.isFieldReadyForRegistration(false, this.field_D)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration(false, this.field_M)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration(false, this.field_J)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration(false, this.field_G)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration(false, this.field_K)) {
          return false;
        }
        if (this.isFieldReadyForRegistration(false, this.field_I)) {
          int var2 = 50 / ((param0 + 26) / 55);
          return true;
        }
        return false;
    }

    private final int addLabeledField(String param0, int param1, UiWidget param2, int param3, int param4) {
        LabeledWidgetContainer var6 = null;
        RuntimeException var6_ref = null;
        int var7 = 0;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var7 = 95 % ((-3 - param3) / 53);
          var6 = new LabeledWidgetContainer(20, param4, param1 + 120, 25, param2, false, 120, 3, ModalDialogHost.field_C, 16777215, param0);
          this.addChild(var6, (byte) 118);
          stackIn_1_0 = var6.field_q;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_4_0 = var6_ref;
          stackIn_4_1 = new StringBuilder().append("kl.KA(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public final void onNameSuggestionSelected(String param0, boolean param1) {
        ValidatedTextField var3 = null;
        RuntimeException var3_ref = null;
        String var4 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = this.field_D;
          var4 = param0;
          ((EditableTextField) ((Object) var3)).setText(var4, -18845, false);
          if (param1) {
            return;
          }
          AccountRegistrationPanel.clearDeclaredStaticReferences(86);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_5_0 = var3_ref;
          stackIn_5_1 = new StringBuilder().append("kl.H(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(')').toString());
        }
    }

    private final int addLabeledFieldWithDefaultValidationMessage(UiWidget param0, boolean param1, int param2, String param3, String param4, int param5) {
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
          if (!param1) {
            var8 = (String) null;
            this.onNameSuggestionSelected((String) null, true);
          }
          stackIn_3_0 = this.addLabeledFieldWithValidationMessage(param0, param5, param4, param3, param2, 25, 35);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("kl.JA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',');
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
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param5).append(')').toString());
        }
    }

    public final void onWidgetActivated(int param0, int param1, int param2, InteractiveWidget param3, int param4) {
        boolean discarded$1 = false;
        int var6_int = 0;
        RuntimeException var6 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6_int = 37 / ((param1 + 62) / 32);
          if (param3 == this.field_F) {
            SocketArchiveNetworkClient.showBrowserLinkPanel((byte) 63);
            return;
          }
          if (this.field_O != param3) {
            return;
          }
          discarded$1 = this.submitRegistration(20);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_7_0 = var6;
          stackIn_7_1 = new StringBuilder().append("kl.I(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param4).append(')').toString());
        }
    }

    private final boolean isFieldReadyForRegistration(boolean param0, FieldValidatorProvider param1) {
        String discarded$1 = null;
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        ValidationResultCode var4 = null;
        FieldValidator stackIn_6_0 = null;
        boolean stackIn_7_1 = false;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = param1.getFieldValidator(94);
          if (var3 == null) {
            return true;
          }
          stackIn_6_0 = var3;
          stackIn_7_1 = !(param0);
          var4 = ((FieldValidator) (Object) stackIn_6_0).getValidationStatus(stackIn_7_1);
          if (ArchiveProvider.field_b == var4) {
            return false;
          }
          if (MarkerSliderRenderer.field_b == var4) {
            return false;
          }
          if (NodeHashTableIterator.field_e == var4) {
            return false;
          }
          if (!param0) {
            return true;
          }
          discarded$1 = this.getLinkCloseMarkup((byte) -121);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_24_0 = var3_ref;
          stackIn_24_1 = new StringBuilder().append("kl.HA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    private final String getLinkCloseMarkup(byte param0) {
        if (param0 != 62) {
          return (String) null;
        }
        return "</col></u>";
    }

    final static void drawGradientFieldBorder(int param0, int param1, int param2, int param3, int param4) {
        int var7 = 0;
        int var5_int = 0;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var10 = Main.field_T;
        try {
          SoftwareRasterizer.drawHorizontalLine(param2, param1, param4 + 1, 10000536);
          SoftwareRasterizer.drawHorizontalLine(param2, param0 + param1, 1 + param4, 12105912);
          var5_int = 1;
          if (param1 + var5_int < SoftwareRasterizer.field_h) {
            var5_int = SoftwareRasterizer.field_h - param1;
          }
          var6 = param0;
          if (SoftwareRasterizer.field_b < param1 + var6) {
            var6 = SoftwareRasterizer.field_b - param1;
          }
          if (param3 != 48) {
            return;
          }
          for (var7 = var5_int; var6 > var7; var7++) {
            var8 = 152 + var7 * 48 / param0;
            var9 = var8 << 16 | var8 << 8 | var8;
            SoftwareRasterizer.field_j[(var7 + param1) * SoftwareRasterizer.field_l + param2] = var9;
            SoftwareRasterizer.field_j[param2 + (var7 + param1) * SoftwareRasterizer.field_l + param4] = var9;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var5), "kl.OA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    private final int addLabeledFieldWithValidationMessage(UiWidget param0, int param1, String param2, String param3, int param4, int param5, int param6) {
        RuntimeException var8 = null;
        ValidationStatusWidget var9 = null;
        LabeledWidgetContainer var10 = null;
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
          var10 = new LabeledWidgetContainer(20, param4, param1 + 120, param5, param0, false, 120, 3, ModalDialogHost.field_C, 16777215, param3);
          this.addChild(var10, (byte) 118);
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param0)).getFieldValidator(-125), param2, 126, var10.field_q + param4, 50 + param1, param6);
          var9.field_k = (WidgetEventListener) (this);
          this.addChild(var9, (byte) 118);
          stackIn_1_0 = var9.field_q + var10.field_q;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_4_0 = var8;
          stackIn_4_1 = new StringBuilder().append("kl.MA(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',');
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
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    public AccountRegistrationPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_D = new ValidatedTextField("", (WidgetEventListener) null, 12);
        this.field_M = new ValidatedTextField("", (WidgetEventListener) null, 100);
        this.field_J = new ValidatedTextField("", (WidgetEventListener) null, 100);
        this.field_G = new ValidatedTextField("", (WidgetEventListener) null, 20);
        this.field_K = new ValidatedTextField("", (WidgetEventListener) null, 20);
        this.field_I = new ValidatedTextField("", (WidgetEventListener) null, 3);
        int var1 = 1;
        this.field_N = new CheckboxWidget("", (WidgetEventListener) null, var1 != 0);
        this.field_O = new InteractiveWidget(ResourceArchive.field_h, (WidgetEventListener) null);
        this.field_F = new InteractiveWidget(LeaderboardDataRequest.field_j, (WidgetEventListener) null);
        this.field_D.field_n = GameMenuScreen.field_h;
        this.field_M.field_n = PendingAchievementDataRequest.field_g;
        this.field_J.field_n = MouseWheelInput.field_b;
        this.field_G.field_n = CheckboxRenderer.field_f;
        this.field_K.field_n = QuickChatPhraseLoader.field_c;
        this.field_I.field_n = ClientProtocolPhase.field_b;
        this.field_N.field_n = EmailValidationError.field_c;
        this.field_D.setFieldValidator((byte) 68, new AccountNameAvailabilityValidator(this.field_D));
        this.field_M.setFieldValidator((byte) 68, new EmailFormatValidator(this.field_M));
        this.field_J.setFieldValidator((byte) 68, new ConfirmedEmailAvailabilityValidator(this.field_J, this.field_M));
        this.field_G.setFieldValidator((byte) 68, new PasswordValidator(this.field_G, this.field_D, this.field_M));
        this.field_K.setFieldValidator((byte) 68, new MatchingFieldValidator(this.field_K, this.field_G));
        this.field_I.setFieldValidator((byte) 68, new AgeValidator(this.field_I));
        this.field_O.field_B = false;
        this.field_O.field_v = (WidgetRenderer) ((Object) new ButtonRenderer());
        this.field_F.field_v = (WidgetRenderer) ((Object) new LinkButtonRenderer());
        this.field_D.field_v = (WidgetRenderer) ((Object) new OutlinedTextWidgetRenderer(10000536));
        OutlinedTextWidgetRenderer dupTemp$0 = new OutlinedTextWidgetRenderer(10000536);
        this.field_J.field_v = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_M.field_v = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_I.field_v = (WidgetRenderer) ((Object) new OutlinedTextWidgetRenderer(10000536));
        this.field_N.field_v = (WidgetRenderer) ((Object) new FlatCheckboxRenderer());
        UiFontTextWidgetRenderer dupTemp$1 = new UiFontTextWidgetRenderer(10000536);
        this.field_K.field_v = (WidgetRenderer) ((Object) dupTemp$1);
        this.field_G.field_v = (WidgetRenderer) ((Object) dupTemp$1);
        String var2 = GameMenuScreen.substituteIndexedPlaceholders(UiWidget.field_t, new String[]{this.getLinkOpenMarkup(2716), this.getLinkCloseMarkup((byte) 62)}, (byte) -50);
        int var3 = 20;
        var3 = var3 + this.addLabeledField(SpriteTextureProvider.field_a, 170, this.field_M, -74, var3);
        var3 = var3 + (5 + this.addLabeledFieldWithValidationMessage(this.field_J, 170, "", LoginAndMenuTextResources.field_b, var3, 25, 20));
        var3 = var3 + this.addLabeledField(GrowableIntArray.field_b, 170, this.field_G, -96, var3);
        var3 = var3 + (this.addLabeledFieldWithDefaultValidationMessage(this.field_K, true, var3, MeshMaterialAndFontResources.field_c, GameConnectionCleanup.field_a, 170) + 5);
        var3 = var3 + (this.addLabeledFieldWithDefaultValidationMessage(this.field_D, true, var3, TextLayout.field_a, LeaderboardSubmissionAndLabels.field_c, 170) + 5);
        var3 = var3 + this.addLabeledFieldWithValidationIcon(170, var3, CardFaceAndAchievementSupport.field_b, (byte) -21, this.field_I);
        LabeledWidgetContainer var4 = new LabeledWidgetContainer(46, var3, -90 + this.field_h, 25, this.field_N, true, -120 + this.field_h, 5, MenuThemeAndChatHistory.field_c, 11579568, Main.field_M);
        this.addChild(var4, (byte) 118);
        var3 = var3 + var4.field_q;
        DefaultTextWidgetRenderer var5 = new DefaultTextWidgetRenderer(ModalDialogHost.field_C, 0, 0, 0, 0, 16777215, -1, 0, 0, ModalDialogHost.field_C.field_s, -1, 2147483647, true);
        this.field_H = new RichTextWidget(var2, var5);
        this.field_H.field_n = "";
        this.field_H.setHotspotTooltip(LoginStatusAndMusicResources.field_b, (byte) -117, 0);
        this.field_H.setHotspotTooltip(LoginStatusAndMusicResources.field_b, (byte) 52, 1);
        this.field_H.field_k = (WidgetEventListener) (this);
        this.field_H.setTextBounds(-63, this.field_h - 90, 46, var3);
        var3 = var3 + (15 + this.field_H.field_q);
        this.addChild(this.field_H, (byte) 118);
        int var6 = 4;
        int var7 = 200;
        this.field_O.setBounds(40, var3, var7, -var7 + 496 >> 1, true);
        this.field_F.setBounds(40, var3 + 15, 60, 3 + var6, true);
        this.field_F.field_k = (WidgetEventListener) (this);
        this.field_O.field_k = (WidgetEventListener) (this);
        this.addChild(this.field_O, (byte) 118);
        this.addChild(this.field_F, (byte) 118);
        this.field_L = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_L.setBounds(150, 20 + this.field_D.field_i, -60 + (-this.field_D.field_h + this.field_h - this.field_D.field_o), this.field_D.field_h + this.field_D.field_o + 60, true);
        this.addChild(this.field_L, (byte) 118);
        this.setBounds(var6 + (var3 + 55), 0, 496, 0, true);
    }

    static {
        field_P = "Names cannot start or end with space or underscore";
    }
}
