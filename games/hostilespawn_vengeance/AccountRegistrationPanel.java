/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRegistrationPanel extends DequeWidgetContainer implements TextHotspotListener, WidgetActivationListener, NameSuggestionListener {
    static String field_Q;
    private CheckboxWidget field_G;
    private TextInputField field_P;
    static int field_H;
    static boolean[] field_O;
    static volatile int field_I;
    private InteractiveWidget field_S;
    private TextInputField field_M;
    private RichTextWidget field_T;
    static CoverageBitmapFont field_L;
    private TextInputField field_N;
    private TextInputField field_F;
    static BufferedRandomAccessFile field_K;
    private TextInputField field_E;
    private InteractiveWidget field_R;
    private TextInputField field_U;
    NameSuggestionsPanel field_J;

    private final boolean submitRegistration(int param0) {
        boolean discarded$0 = false;
        if (!this.canSubmitRegistration(true)) {
          return false;
        }
        int var2 = -1;
        try {
          if (param0 != -12037) {
            discarded$0 = this.submitRegistration(105);
          }
          var2 = Integer.parseInt(this.field_F.field_n);
        } catch (NumberFormatException numberFormatException) {
        }
        return ReflectionCheckRequest.beginAccountRegistration(this, var2, this.field_G.field_A, this.field_E.field_n, this.field_P.field_n, param0 ^ 3764, this.field_M.field_n);
    }

    public final void onWidgetActivated(int param0, int param1, int param2, InteractiveWidget param3, byte param4) {
        boolean discarded$1 = false;
        int var6_int = 0;
        RuntimeException var6 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6_int = -37 / ((-63 - param4) / 52);
          if (param3 == this.field_R) {
            AudioChannelLevels.showGuestPlayConfirmation((byte) -126);
            return;
          }
          if (this.field_S != param3) {
            return;
          }
          discarded$1 = this.submitRegistration(-12037);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_8_0 = var6;
          stackIn_8_1 = new StringBuilder().append("mk.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param4).append(')').toString());
        }
    }

    private final int addLabeledFieldWithDefaultValidationMessage(String param0, int param1, int param2, UiWidget param3, int param4, String param5) {
        RuntimeException var7 = null;
        InteractiveWidget var8 = null;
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
          if (param4 != 20) {
            var8 = (InteractiveWidget) null;
            this.onWidgetActivated(-36, 119, 30, (InteractiveWidget) null, (byte) 55);
          }
          stackIn_3_0 = this.addLabeledFieldWithValidationMessage(param1, param2, 3, param0, param5, 35, param3);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("mk.U(");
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
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    private final String getLinkOpenMarkup(int param0) {
        boolean discarded$0 = false;
        if (param0 != 0) {
          discarded$0 = this.submitRegistration(59);
          return "<u=2164A2><col=2164A2>";
        }
        return "<u=2164A2><col=2164A2>";
    }

    private final String getLinkCloseMarkup(boolean param0) {
        if (!param0) {
          UiWidget var3 = (UiWidget) null;
          this.handleKey(76, (UiWidget) null, 126, 'ﾅ');
          return "</col></u>";
        }
        return "</col></u>";
    }

    public final void onNameSuggestionSelected(boolean param0, String param1) {
        TextInputField var3 = null;
        RuntimeException var3_ref = null;
        String var4 = null;
        InteractiveWidget var5 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = this.field_P;
          var4 = param1;
          ((EditableTextField) ((Object) var3)).setText((byte) 88, false, var4);
          if (param0) {
            return;
          }
          var5 = (InteractiveWidget) null;
          this.onWidgetActivated(-85, -107, 29, (InteractiveWidget) null, (byte) 13);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_5_0 = var3_ref;
          stackIn_5_1 = new StringBuilder().append("mk.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    private final boolean isFieldReadyForRegistration(byte param0, FieldValidatorProvider param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        FieldValidationStatus var4 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = param1.getInputHandler((byte) -121);
          if (var3 == null) {
            return true;
          }
          if (param0 >= -53) {
            return true;
          }
          var4 = var3.getValidationStatus(-67);
          if (var4 == InvalidFieldStatusAndEffectRendering.field_d) {
            return false;
          }
          if (var4 == MissionStatisticsAndMenuDefaults.field_c) {
            return false;
          }
          if (var4 != FieldValidationStatus.field_g) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_19_0 = var3_ref;
          stackIn_19_1 = new StringBuilder().append("mk.R(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final static LoginCredentials createCredentialsFromIdentifier(boolean param0, String param1, int param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        long var5 = 0L;
        Object var7 = null;
        CharSequence var8 = null;
        LoginCredentials stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = 56 / ((-1 - param2) / 53);
          var5 = 0L;
          var7 = null;
          if (param3.indexOf('@') == -1) {
            var8 = (CharSequence) ((Object) param3);
            var5 = Base37AccountNames.encodeBase37AccountName(var8, (byte) 123);
          } else {
            var7 = param3;
          }
          stackIn_4_0 = ModalDialog.createLoginCredentials(param0, (String) (var7), var5, param1, -115);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("mk.S(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    private final boolean canSubmitRegistration(boolean param0) {
        if (!param0) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((byte) -118, (FieldValidatorProvider) (this.field_P))) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((byte) -114, (FieldValidatorProvider) (this.field_M))) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((byte) -96, (FieldValidatorProvider) (this.field_N))) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((byte) -108, (FieldValidatorProvider) (this.field_E))) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((byte) -118, (FieldValidatorProvider) (this.field_U))) {
          return false;
        }
        if (this.isFieldReadyForRegistration((byte) -63, (FieldValidatorProvider) (this.field_F))) {
          return true;
        }
        return false;
    }

    public AccountRegistrationPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_P = new TextInputField("", (WidgetEventListener) null, 12);
        this.field_M = new TextInputField("", (WidgetEventListener) null, 100);
        this.field_N = new TextInputField("", (WidgetEventListener) null, 100);
        this.field_E = new TextInputField("", (WidgetEventListener) null, 20);
        this.field_U = new TextInputField("", (WidgetEventListener) null, 20);
        this.field_F = new TextInputField("", (WidgetEventListener) null, 3);
        int var1 = 1;
        this.field_G = new CheckboxWidget("", (WidgetEventListener) null, var1 != 0);
        this.field_S = new InteractiveWidget(PendingIntegerArrayRequest.field_i, (WidgetEventListener) null);
        this.field_R = new InteractiveWidget(DualLinkNode.field_l, (WidgetEventListener) null);
        this.field_P.field_i = LogoMeshMaterial.field_g;
        this.field_M.field_i = ModalDialog.field_M;
        this.field_N.field_i = PasswordValidator.field_u;
        this.field_E.field_i = EntityMovementAndScoreRequests.field_m;
        this.field_U.field_i = ThemedButtonRenderer.field_x;
        this.field_F.field_i = AccountRequestIdentifier.field_h;
        this.field_G.field_i = MissionScript.field_b;
        this.field_P.setInputHandler(new AccountNameAvailabilityValidator(this.field_P), (byte) -77);
        this.field_M.setInputHandler(new EmailFormatValidator(this.field_M), (byte) -52);
        this.field_N.setInputHandler(new ConfirmedEmailAvailabilityValidator(this.field_N, this.field_M), (byte) -84);
        this.field_E.setInputHandler(new PasswordValidator(this.field_E, this.field_P, this.field_M), (byte) -87);
        this.field_U.setInputHandler(new MatchingFieldValidator(this.field_U, this.field_E), (byte) -75);
        this.field_F.setInputHandler(new AgeValidator(this.field_F), (byte) -91);
        this.field_S.field_D = false;
        this.field_S.field_h = (WidgetRenderer) ((Object) new ThemedButtonRenderer());
        this.field_R.field_h = (WidgetRenderer) ((Object) new LinkTextWidgetRenderer());
        this.field_P.field_h = (WidgetRenderer) ((Object) new PanelTextWidgetRenderer(10000536));
        PanelTextWidgetRenderer dupTemp$0 = new PanelTextWidgetRenderer(10000536);
        this.field_N.field_h = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_M.field_h = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_F.field_h = (WidgetRenderer) ((Object) new PanelTextWidgetRenderer(10000536));
        this.field_G.field_h = (WidgetRenderer) ((Object) new CheckboxWidgetRenderer());
        PasswordTextWidgetRenderer dupTemp$1 = new PasswordTextWidgetRenderer(10000536);
        this.field_U.field_h = (WidgetRenderer) ((Object) dupTemp$1);
        this.field_E.field_h = (WidgetRenderer) ((Object) dupTemp$1);
        String var2 = AccountTextAndPasswordRules.substituteIndexedPlaceholders(new String[]{this.getLinkOpenMarkup(0), this.getLinkCloseMarkup(true)}, 26, DebouncedFieldValidator.field_e);
        int var3 = 20;
        var3 = var3 + this.addLabeledField(PendingHighscoreLookup.field_o, this.field_M, -99, var3, 170);
        var3 = var3 + (5 + this.addLabeledFieldWithValidationMessage(170, var3, 3, "", ValidationStatusIcon.field_K, 20, this.field_N));
        var3 = var3 + this.addLabeledField(MissionMapEditor.field_x, this.field_E, -124, var3, 170);
        var3 = var3 + (5 + this.addLabeledFieldWithDefaultValidationMessage(MissionMusicFader.field_w, 170, var3, this.field_U, 20, SectorCacheStore.field_h));
        var3 = var3 + (this.addLabeledFieldWithDefaultValidationMessage(AccountTextAndPasswordRules.field_f, 170, var3, this.field_P, 20, PcmOutputWorker.field_a) + 5);
        var3 = var3 + this.addLabeledFieldWithValidationIcon(this.field_F, 120, ModalDialogHost.field_E, var3, 170);
        LabeledWidgetContainer var4 = new LabeledWidgetContainer(46, var3, this.field_s - 90, 25, this.field_G, true, this.field_s - 120, 5, AlphaWidgetContainer.field_G, 11579568, PendingAchievementScoreLookup.field_o);
        this.addChild(51448, var4);
        var3 = var3 + var4.field_x;
        DefaultTextWidgetRenderer var5 = new DefaultTextWidgetRenderer(PendingScoreSubmission.field_s, 0, 0, 0, 0, 16777215, -1, 0, 0, PendingScoreSubmission.field_s.field_y, -1, 2147483647, true);
        this.field_T = new RichTextWidget(var2, var5);
        this.field_T.field_i = "";
        this.field_T.setHotspotTooltip(-1, KeyboardInput.field_e, 0);
        this.field_T.setHotspotTooltip(-1, KeyboardInput.field_e, 1);
        this.field_T.field_p = (WidgetEventListener) (this);
        this.field_T.setTextBounds(true, -90 + this.field_s, 46, var3);
        var3 = var3 + (15 + this.field_T.field_x);
        this.addChild(51448, this.field_T);
        int var6 = 4;
        int var7 = 200;
        this.field_S.setBounds(var7, var3, 0, 496 - var7 >> 1, 40);
        this.field_R.setBounds(60, var3 + 15, 0, 3 + var6, 40);
        this.field_R.field_p = (WidgetEventListener) (this);
        this.field_S.field_p = (WidgetEventListener) (this);
        this.addChild(51448, this.field_S);
        this.addChild(51448, this.field_R);
        this.field_J = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_J.setBounds(-this.field_P.field_v + this.field_s + (-this.field_P.field_s - 60), 20 + this.field_P.field_m, 0, this.field_P.field_v + this.field_P.field_s + 60, 150);
        this.addChild(51448, this.field_J);
        this.setBounds(496, 0, 0, 0, var3 + 55 + var6);
    }

    public static void clearRegistrationPanelStatics(int param0) {
        field_L = null;
        field_O = null;
        field_Q = null;
        field_K = null;
        if (param0 != 0) {
          String var2 = (String) null;
          AccountRegistrationPanel.getRootArchiveFileByName((String) null, (byte) 119);
        }
    }

    final boolean handleKey(int param0, UiWidget param1, int param2, char param3) {
        RuntimeException var5 = null;
        boolean stackIn_7_0 = false;
        boolean stackIn_11_0 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (98 == param2) {
            stackIn_7_0 = this.focusPreviousChild(param1, (byte) -79);
            return stackIn_7_0;
          }
          if (param2 != 99) {
            return false;
          }
          stackIn_11_0 = this.focusNextChild((byte) -82, param1);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("mk.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public final void onNameSuggestionsRefreshRequested(boolean param0) {
        int discarded$0 = 0;
        ((AccountNameAvailabilityValidator) (this.field_P.getInputHandler((byte) 100))).invalidateCheckedName(-2);
        if (param0) {
          String var3 = (String) null;
          discarded$0 = this.addLabeledFieldWithDefaultValidationMessage((String) null, -114, 4, (UiWidget) null, -112, (String) null);
        }
    }

    final void updatePointer(UiWidget param0, int param1, int param2, int param3) {
        try {
          super.updatePointer(param0, param1, param2, param3);
          this.field_S.field_D = this.canSubmitRegistration(true);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "mk.W(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public final void onTextHotspotActivated(int param0, int param1, RichTextWidget param2, int param3) {
        RuntimeException var5 = null;
        int var6 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param0 != -2) {
            field_H = -115;
          }
          if (0 == param1) {
            Base37AccountNames.requestAccountPage("terms.ws", (byte) -104);
            return;
          }
          if (param1 == 1) {
            Base37AccountNames.requestAccountPage("privacy.ws", (byte) 97);
            return;
          }
          if (2 != param1) {
            return;
          }
          Base37AccountNames.requestAccountPage("conduct.ws", (byte) -83);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("mk.T(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    final static byte[] getRootArchiveFileByName(String param0, byte param1) {
        RuntimeException var2 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 > -118) {
            field_L = (CoverageBitmapFont) null;
          }
          stackIn_3_0 = AccountValidationError.field_e.getFileByName(param0, "", 0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("mk.O(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    private final int addLabeledFieldWithValidationIcon(UiWidget param0, int param1, String param2, int param3, int param4) {
        RuntimeException var6 = null;
        ValidationStatusIcon var7 = null;
        LabeledWidgetContainer var8 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var8 = new LabeledWidgetContainer(20, param3, param1 + param4, 25, param0, false, 120, 3, PendingScoreSubmission.field_s, 16777215, param2);
          this.addChild(param1 ^ 51328, var8);
          var7 = new ValidationStatusIcon(((FieldValidatorProvider) ((Object) param0)).getInputHandler((byte) 114));
          this.addChild(param1 + 51328, var7);
          var7.setBounds(15, (var8.field_x - 15 >> 1) + var8.field_m, 0, var8.field_v + (var8.field_s + 3), 15);
          stackIn_1_0 = var8.field_x;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_4_0 = var6;
          stackIn_4_1 = new StringBuilder().append("mk.P(");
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
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final int addLabeledFieldWithValidationMessage(int param0, int param1, int param2, String param3, String param4, int param5, UiWidget param6) {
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
          var10 = new LabeledWidgetContainer(20, param1, 120 + param0, 25, param6, false, 120, param2, PendingScoreSubmission.field_s, 16777215, param4);
          this.addChild(51448, var10);
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param6)).getInputHandler((byte) 90), param3, 126, param1 + var10.field_x, 50 + param0, param5);
          var9.field_p = (WidgetEventListener) (this);
          this.addChild(51448, var9);
          stackIn_1_0 = var9.field_x + var10.field_x;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_4_0 = var8;
          stackIn_4_1 = new StringBuilder().append("mk.AA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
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
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    private final int addLabeledField(String param0, UiWidget param1, int param2, int param3, int param4) {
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
          var6 = new LabeledWidgetContainer(20, param3, param4 + 120, 25, param1, false, 120, 3, PendingScoreSubmission.field_s, 16777215, param0);
          if (param2 >= -97) {
            stackIn_2_0 = -86;
            return stackIn_2_0;
          }
          this.addChild(51448, var6);
          stackIn_4_0 = var6.field_x;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_7_0 = var6_ref;
          stackIn_7_1 = new StringBuilder().append("mk.CA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_O = new boolean[64];
        field_Q = "You have <%0> unread messages!";
        field_H = 0;
        field_I = 0;
    }
}
