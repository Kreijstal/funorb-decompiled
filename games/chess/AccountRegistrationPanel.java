/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRegistrationPanel extends DequeWidgetContainer implements TextHotspotListener, WidgetActivationListener, NameSuggestionListener {
    private ValidatedTextField field_Z;
    private ToggleCheckboxWidget field_P;
    private ValidatedTextField field_T;
    static MenuSelectionInput field_R;
    private InteractiveWidget field_M;
    static int[] field_S;
    private InteractiveWidget field_V;
    private ValidatedTextField field_Q;
    private ValidatedTextField field_L;
    NameSuggestionsPanel field_Y;
    private RichTextWidget field_K;
    static PlatformTaskDispatcher field_N;
    private ValidatedTextField field_W;
    private ValidatedTextField field_U;
    static BirthDateChatEnableForm field_O;
    static String field_X;

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, int param4) {
        boolean discarded$1 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          if (this.field_M == param0) {
            LobbyChatMenuState.showAccountCreationIntroduction(104);
          } else {
            if (this.field_V == param0) {
              discarded$1 = this.submitRegistration(-100);
            }
          }
          if (param4 == -24221) {
            return;
          }
          this.field_Q = (ValidatedTextField) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_10_0 = var6;
          stackIn_10_1 = new StringBuilder().append("ol.DA(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_S = null;
        field_O = null;
        field_R = null;
        int var1 = -25 / ((-1 - param0) / 57);
        field_X = null;
        field_N = null;
    }

    public final void onTextHotspotActivated(int param0, byte param1, RichTextWidget param2, int param3) {
        RuntimeException var5 = null;
        int var6 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Chess.field_G;
        try {
          if (param0 != 0) {
            if (1 == param0) {
              LoginMethodsAndMeshSupport.selectLegalDocument("privacy.ws", (byte) -118);
            } else {
              if (param0 == 2) {
                LoginMethodsAndMeshSupport.selectLegalDocument("conduct.ws", (byte) -118);
              }
            }
          } else {
            LoginMethodsAndMeshSupport.selectLegalDocument("terms.ws", (byte) -118);
          }
          if (param1 == -108) {
            return;
          }
          field_X = (String) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("ol.CA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    private final int addLabeledFieldWithValidationIcon(UiWidget param0, int param1, int param2, String param3, int param4) {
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
          var9 = new LabeledWidgetContainer(20, param4, 120 + param1, 25, param0, false, 120, 3, AccountUiAndPackedDataSupport.field_b, 16777215, param3);
          this.addChild(var9, 95);
          var8 = 114 % ((param2 + 74) / 46);
          var7 = new ValidationStatusIcon(((FieldValidatorProvider) ((Object) param0)).getFieldValidator(-109));
          this.addChild(var7, 95);
          var7.setBounds(var9.field_r + (-15 + var9.field_C >> 1), 34, 15, 15, var9.field_y + var9.field_u + 3);
          stackIn_1_0 = var9.field_C;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_4_0 = var6;
          stackIn_4_1 = new StringBuilder().append("ol.R(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param4).append(')').toString());
        }
    }

    private final boolean canSubmitRegistration(byte param0) {
        if (param0 > -110) {
          java.awt.Component var3 = (java.awt.Component) null;
          AccountRegistrationPanel.detachKeyboardListeners((java.awt.Component) null, 116);
          if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_T), -127)) {
            return false;
          }
          if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_Q), -5)) {
            return false;
          }
          if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_L), -126)) {
            return false;
          }
          if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_U), -104)) {
            return false;
          }
          if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_Z), -103)) {
            return false;
          }
          if (this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_W), -107)) {
            return true;
          }
          return false;
        }
        if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_T), -127)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_Q), -5)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_L), -126)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_U), -104)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_Z), -103)) {
          return false;
        }
        if (this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_W), -107)) {
          return true;
        }
        return false;
    }

    public final void onNameSuggestionSelected(String param0, byte param1) {
        ValidatedTextField var3 = null;
        RuntimeException var3_ref = null;
        String var4 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = this.field_T;
          var4 = param0;
          ((EditableTextField) ((Object) var3)).setText(0, false, var4);
          if (param1 < -119) {
            return;
          }
          this.field_U = (ValidatedTextField) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_5_0 = var3_ref;
          stackIn_5_1 = new StringBuilder().append("ol.A(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(')').toString());
        }
    }

    final static RgbSprite[] loadSpriteFramesByName(ResourceArchive param0, String param1, String param2, byte param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        RgbSprite[] stackIn_2_0 = null;
        RgbSprite[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != -117) {
            stackIn_2_0 = (RgbSprite[]) null;
            return stackIn_2_0;
          }
          var4_int = param0.getGroupIdByName(param2, 0);
          var5 = param0.getFileIdByName(param1, 7, var4_int);
          stackIn_4_0 = BirthDateChatEnableForm.loadRgbOrArgbSpritesById((byte) -96, var5, param0, var4_int);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("ol.T(");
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
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
        }
    }

    public final void onNameSuggestionsRefreshRequested(int param0) {
        ((AccountNameAvailabilityValidator) (this.field_T.getFieldValidator(-108))).invalidateCheckedName(-121);
        if (param0 != 120) {
          AccountRegistrationPanel.drawLobbyBaseLayers((byte) 99, true);
        }
    }

    private final String getLinkCloseMarkup(byte param0) {
        if (param0 != 79) {
          this.field_W = (ValidatedTextField) null;
          return "</col></u>";
        }
        return "</col></u>";
    }

    final static void drawLobbyBaseLayers(byte param0, boolean param1) {
        if (param0 != -23) {
          return;
        }
        QuickChatMenu.drawLobbyPanelsAndChat(param0 ^ 13, param1);
        LogoMaterialRecord.drawLobbyTransitionOverlays((byte) -119, param1);
    }

    private final boolean submitRegistration(int param0) {
        if (!this.canSubmitRegistration((byte) -128)) {
          return false;
        }
        if (param0 >= -45) {
          this.field_V = (InteractiveWidget) null;
        }
        int var2 = -1;
        try {
          var2 = Integer.parseInt(this.field_W.field_v);
        } catch (NumberFormatException numberFormatException) {
        }
        return PendingAccountFlagQuery.beginAccountCreation((byte) 89, this.field_P.field_I, this.field_T.field_v, this, this.field_Q.field_v, var2, this.field_U.field_v);
    }

    final boolean handleKey(char param0, int param1, int param2, UiWidget param3) {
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
            stackIn_6_0 = this.focusPreviousChild(param3, param2 + 27965);
            return stackIn_6_0;
          }
          if (99 != param1) {
            return false;
          }
          stackIn_10_0 = this.focusNextChild(param3, (byte) -73);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("ol.KA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    private final boolean isFieldReadyForRegistration(FieldValidatorProvider param0, int param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        FieldValidationResult var5 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = param0.getFieldValidator(-123);
          var4 = 82 % ((param1 + 61) / 39);
          if (var3 == null) {
            return true;
          }
          var5 = var3.getValidationStatus(21314);
          if (AsyncUrlDownload.field_b == var5) {
            return false;
          }
          if (FullscreenAndMenuSupport.field_g == var5) {
            return false;
          }
          if (LobbyChatMenuState.field_d != var5) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("ol.AA(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(')').toString());
        }
    }

    final void updatePointer(int param0, int param1, UiWidget param2, int param3) {
        boolean discarded$0 = false;
        try {
          super.updatePointer(param0, -120, param2, param3);
          this.field_V.field_H = this.canSubmitRegistration((byte) -123);
          if (param1 >= -6) {
            discarded$0 = this.submitRegistration(-8);
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ol.G(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    private final int addLabeledFieldWithValidationMessage(int param0, String param1, byte param2, int param3, UiWidget param4, String param5, int param6) {
        int discarded$1 = 0;
        RuntimeException var8 = null;
        ValidationStatusWidget var9 = null;
        String var10 = null;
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
          var11 = new LabeledWidgetContainer(20, param6, param0 + 120, 25, param4, false, 120, 3, AccountUiAndPackedDataSupport.field_b, 16777215, param1);
          if (param2 != -71) {
            var10 = (String) null;
            discarded$1 = this.addLabeledFieldWithValidationIcon((UiWidget) null, 100, 24, (String) null, -11);
          }
          this.addChild(var11, 95);
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param4)).getFieldValidator(-125), param5, 126, var11.field_C + param6, 50 + param0, param3);
          var9.field_p = (WidgetEventListener) (this);
          this.addChild(var9, 95);
          stackIn_3_0 = var9.field_C + var11.field_C;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("ol.HA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param5 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param6).append(')').toString());
        }
    }

    public AccountRegistrationPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_T = new ValidatedTextField("", (WidgetEventListener) null, 12);
        this.field_Q = new ValidatedTextField("", (WidgetEventListener) null, 100);
        this.field_L = new ValidatedTextField("", (WidgetEventListener) null, 100);
        this.field_U = new ValidatedTextField("", (WidgetEventListener) null, 20);
        this.field_Z = new ValidatedTextField("", (WidgetEventListener) null, 20);
        this.field_W = new ValidatedTextField("", (WidgetEventListener) null, 3);
        int var1 = 1;
        this.field_P = new ToggleCheckboxWidget("", (WidgetEventListener) null, var1 != 0);
        this.field_V = new InteractiveWidget(LobbyWidgetNode.field_r, (WidgetEventListener) null);
        this.field_M = new InteractiveWidget(AccountCheckboxRenderer.field_c, (WidgetEventListener) null);
        this.field_T.field_j = KeyboardInputHandler.field_a;
        this.field_Q.field_j = MusicPatchPcmStream.field_o;
        this.field_L.field_j = DefaultTextWidgetRenderer.field_q;
        this.field_U.field_j = DiskArchiveRequest.field_A;
        this.field_Z.field_j = NamedSpriteAndAccountUiSupport.field_a;
        this.field_W.field_j = ModalDialogHost.field_P;
        this.field_P.field_j = PendingProgressQuery.field_k;
        this.field_T.setFieldValidator(-96, new AccountNameAvailabilityValidator(this.field_T));
        this.field_Q.setFieldValidator(-123, new EmailFormatValidator(this.field_Q));
        this.field_L.setFieldValidator(-66, new ConfirmedEmailAvailabilityValidator(this.field_L, this.field_Q));
        this.field_U.setFieldValidator(-115, new PasswordValidator(this.field_U, this.field_T, this.field_Q));
        this.field_Z.setFieldValidator(-110, new MatchingFieldValidator(this.field_Z, this.field_U));
        this.field_W.setFieldValidator(-86, new AgeValidator(this.field_W));
        this.field_V.field_H = false;
        this.field_V.field_n = (WidgetRenderer) ((Object) new AccountActionButtonRenderer());
        this.field_M.field_n = (WidgetRenderer) ((Object) new WidgetTextLinkRenderer());
        this.field_T.field_n = (WidgetRenderer) ((Object) new TextFieldFrameRenderer(10000536));
        TextFieldFrameRenderer dupTemp$0 = new TextFieldFrameRenderer(10000536);
        this.field_L.field_n = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_Q.field_n = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_W.field_n = (WidgetRenderer) ((Object) new TextFieldFrameRenderer(10000536));
        this.field_P.field_n = (WidgetRenderer) ((Object) new AccountCheckboxRenderer());
        PasswordFieldRenderer dupTemp$1 = new PasswordFieldRenderer(10000536);
        this.field_Z.field_n = (WidgetRenderer) ((Object) dupTemp$1);
        this.field_U.field_n = (WidgetRenderer) ((Object) dupTemp$1);
        String var2 = MatchingFieldValidator.substituteIndexedPlaceholders(AccountAndClientServiceSupport.field_a, new String[]{this.getLinkOpenMarkup(25), this.getLinkCloseMarkup((byte) 79)}, (byte) -120);
        int var3 = 20;
        var3 = var3 + this.addLabeledField(true, ChatColorAndFrameSupport.field_e, var3, 170, this.field_Q);
        var3 = var3 + (this.addLabeledFieldWithValidationMessage(170, IntrusiveDequeIterator.field_g, (byte) -71, 20, this.field_L, "", var3) + 5);
        var3 = var3 + this.addLabeledField(true, QuickChatMenu.field_Qb, var3, 170, this.field_U);
        var3 = var3 + (this.addLabeledFieldWithDefaultValidationMessage(LogoMaterialRecord.field_e, 170, AccountNameAvailabilityValidator.field_q, this.field_Z, 170, var3) + 5);
        var3 = var3 + (5 + this.addLabeledFieldWithDefaultValidationMessage(GameConnectionStage.field_c, 170, PlayerReportPacketSupport.field_d, this.field_T, 170, var3));
        var3 = var3 + this.addLabeledFieldWithValidationIcon(this.field_W, 170, 115, ChessSceneryCatalog.field_a, var3);
        LabeledWidgetContainer var4 = new LabeledWidgetContainer(46, var3, this.field_y - 90, 25, this.field_P, true, this.field_y - 120, 5, ChatAndFontSupport.field_a, 11579568, QuickChatParameterAndSpriteSupport.field_a);
        this.addChild(var4, 95);
        var3 = var3 + var4.field_C;
        DefaultTextWidgetRenderer var5 = new DefaultTextWidgetRenderer(AccountUiAndPackedDataSupport.field_b, 0, 0, 0, 0, 16777215, -1, 0, 0, AccountUiAndPackedDataSupport.field_b.field_C, -1, 2147483647, true);
        this.field_K = new RichTextWidget(var2, var5);
        this.field_K.field_j = "";
        this.field_K.setHotspotTooltip(-23750, 0, ScrollableLobbyPane.field_Gb);
        this.field_K.setHotspotTooltip(-23750, 1, ScrollableLobbyPane.field_Gb);
        this.field_K.field_p = (WidgetEventListener) (this);
        this.field_K.setTextBounds(46, var3, 1, -90 + this.field_y);
        var3 = var3 + (15 + this.field_K.field_C);
        this.addChild(this.field_K, 95);
        int var6 = 4;
        int var7 = 200;
        this.field_V.setBounds(var3, 34, 40, var7, 496 - var7 >> 1);
        this.field_M.setBounds(15 + var3, 34, 40, 60, var6 + 3);
        this.field_M.field_p = (WidgetEventListener) (this);
        this.field_V.field_p = (WidgetEventListener) (this);
        this.addChild(this.field_V, 95);
        this.addChild(this.field_M, 95);
        this.field_Y = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_Y.setBounds(20 + this.field_T.field_r, 34, 150, -60 + (-this.field_T.field_y + this.field_y) - this.field_T.field_u, 60 + this.field_T.field_y + this.field_T.field_u);
        this.addChild(this.field_Y, 95);
        this.setBounds(0, 34, var6 + var3 + 55, 496, 0);
    }

    private final int addLabeledField(boolean param0, String param1, int param2, int param3, UiWidget param4) {
        LabeledWidgetContainer var6 = null;
        RuntimeException var6_ref = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            field_S = (int[]) null;
          }
          var6 = new LabeledWidgetContainer(20, param2, 120 + param3, 25, param4, false, 120, 3, AccountUiAndPackedDataSupport.field_b, 16777215, param1);
          this.addChild(var6, 95);
          stackIn_3_0 = var6.field_C;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_6_0 = var6_ref;
          stackIn_6_1 = new StringBuilder().append("ol.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    private final int addLabeledFieldWithDefaultValidationMessage(String param0, int param1, String param2, UiWidget param3, int param4, int param5) {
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
          if (param4 != 170) {
            this.field_U = (ValidatedTextField) null;
          }
          stackIn_3_0 = this.addLabeledFieldWithValidationMessage(param1, param0, (byte) -71, 35, param3, param2, param5);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("ol.U(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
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
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    private final String getLinkOpenMarkup(int param0) {
        if (param0 != 25) {
          this.field_Y = (NameSuggestionsPanel) null;
          return "<u=2164A2><col=2164A2>";
        }
        return "<u=2164A2><col=2164A2>";
    }

    final static void printClientError(String param0, int param1) {
        System.out.println("Error: " + DraggableWidgetContainer.replaceAllOccurrences(param0, 0, "\n", "%0a"));
        if (param1 != 26613) {
          field_R = (MenuSelectionInput) null;
        }
    }

    final static void detachKeyboardListeners(java.awt.Component param0, int param1) {
        try {
          param0.removeKeyListener(ChatVisibilityAndAccountResultState.field_d);
          param0.removeFocusListener(ChatVisibilityAndAccountResultState.field_d);
          AccountAndLobbyOverlaySupport.field_e = -1;
          if (param1 != 20) {
            field_R = (MenuSelectionInput) null;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ol.IA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_S = new int[4];
        field_R = new MenuSelectionInput(1);
        field_X = "Loading sound effects";
    }
}
