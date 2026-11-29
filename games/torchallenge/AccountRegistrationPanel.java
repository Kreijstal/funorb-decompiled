/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRegistrationPanel extends DequeWidgetContainer implements TextHotspotListener, WidgetActivationListener, NameSuggestionListener {
    private InteractiveWidget field_Z;
    private ValidatedTextField field_K;
    static int[] field_T;
    static QuickChatFieldType field_O;
    NameSuggestionsPanel field_L;
    private ValidatedTextField field_X;
    static String[][] field_bb;
    static int[][][] field_M;
    private ValidatedTextField field_Q;
    private RichTextWidget field_U;
    static int field_ab;
    private InteractiveWidget field_V;
    private ValidatedTextField field_S;
    static Sprite[] field_J;
    private ValidatedTextField field_P;
    private CheckboxWidget field_W;
    private ValidatedTextField field_cb;
    static String field_Y;
    static Sprite field_R;

    private final String getLinkOpenMarkup(int param0) {
        if (param0 != -19224) {
          String var3 = (String) null;
          this.onNameSuggestionSelected((String) null, 117);
        }
        return "<u=2164A2><col=2164A2>";
    }

    public final void onTextHotspotActivated(RichTextWidget param0, int param1, int param2, boolean param3) {
        String discarded$1 = null;
        int var6 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param1 != 0) {
            if (param1 == 1) {
              AlternateNumericLoginCredentials.queueAccountPageAction("privacy.ws", (byte) -89);
            } else {
              if (param1 == 2) {
                AlternateNumericLoginCredentials.queueAccountPageAction("conduct.ws", (byte) -63);
              }
            }
          } else {
            AlternateNumericLoginCredentials.queueAccountPageAction("terms.ws", (byte) -124);
          }
          if (!param3) {
            discarded$1 = this.getLinkOpenMarkup(-16);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("dg.D(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final boolean submitRegistration(int param0) {
        if (!this.canSubmitRegistration((byte) -84)) {
          return false;
        }
        int var2 = param0;
        try {
          var2 = Integer.parseInt(this.field_S.field_v);
        } catch (NumberFormatException numberFormatException) {
        }
        return SavedGameLoadRequest.beginAccountRegistration(this.field_Q.field_v, this.field_W.field_D, this.field_X.field_v, 193, this, var2, this.field_cb.field_v);
    }

    final static CoverageBitmapFont loadDecodedGlyphFontById(int param0, ResourceArchive param1, int param2, ResourceArchive param3, byte param4) {
        RuntimeException var5 = null;
        CoverageBitmapFont stackIn_2_0 = null;
        Object stackIn_5_0 = null;
        CoverageBitmapFont stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param4 != 69) {
            stackIn_2_0 = (CoverageBitmapFont) null;
            return stackIn_2_0;
          }
          if (SpriteLoader.decodeSpriteSheetFromArchive(param4 ^ 229, param1, param0, param2)) {
            stackIn_7_0 = ArchiveAndInterfaceSupport.createBitmapFontFromDecodedGlyphs(param4 ^ -28934, param3.getFile(param0, param2, param4 - 69));
            return stackIn_7_0;
          }
          stackIn_5_0 = null;
          return (CoverageBitmapFont) (stackIn_5_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("dg.T(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 >= -55) {
          return;
        }
        field_bb = (String[][]) null;
        field_J = null;
        field_Y = null;
        field_T = null;
        field_M = (int[][][]) null;
        field_R = null;
        field_O = null;
    }

    final static void repositionActiveSoundLoop(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, byte param8, int param9) {
        if (!(BenefitsAndTileCollisionState.field_n < 0)) {
          return;
        }
        BenefitsAndTileCollisionState.field_n = param4;
        if (param8 != -72) {
          AccountRegistrationPanel.repositionActiveSoundLoop(-29, 81, -13, -54, 74, -112, 103, -2, (byte) -114, 60);
        }
        int var10 = ContactEntry.getDistanceAttenuatedVolume(param3, param0, param6, param2, -65, param7, param1, param9);
        int var11 = ProxyAuthenticationRequiredException.computeTowerStereoPan(param9, false, param7, param6, param0);
        if (var11 < 0) {
          var11 = 128;
        }
        NoticeTextAndSoundState.field_d.rampScaledVolumeAndPan(param4, var10, var11);
        IntrusiveDequeCursor.field_g = var10;
        QuickChatPhrase.field_s = param5;
    }

    private final int addLabeledFieldWithDefaultValidationMessage(boolean param0, UiComponent param1, int param2, String param3, int param4, String param5) {
        RuntimeException var7 = null;
        ResourceArchive var8 = null;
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
          if (param0) {
            var8 = (ResourceArchive) null;
            AccountRegistrationPanel.loadDecodedGlyphFontById(88, (ResourceArchive) null, -8, (ResourceArchive) null, (byte) -28);
          }
          stackIn_3_0 = this.addLabeledFieldWithValidationMessage(35, 125, param5, param2, param1, param4, param3);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("dg.F(").append(param0).append(',');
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
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final boolean handleKey(int param0, char param1, byte param2, UiComponent param3) {
        RuntimeException var5 = null;
        boolean stackIn_7_0 = false;
        boolean stackIn_11_0 = false;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, (byte) 109, param3)) {
            return true;
          }
          if (param0 == 98) {
            stackIn_7_0 = this.focusPreviousChild(param3, (byte) -16);
            return stackIn_7_0;
          }
          if (99 == param0) {
            stackIn_11_0 = this.focusNextChild(124, param3);
            return stackIn_11_0;
          }
          if (param2 > 9) {
            return false;
          }
          field_J = (Sprite[]) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("dg.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, boolean param4) {
        boolean discarded$1 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          if (param0 == this.field_V) {
            IterableNodeHashTable.showGuestPlayConfirmation(-2068);
          } else {
            if (param0 == this.field_Z) {
              discarded$1 = this.submitRegistration(-1);
            }
          }
          if (param4) {
            field_Y = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_10_0 = var6;
          stackIn_10_1 = new StringBuilder().append("dg.A(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final int addLabeledFieldWithValidationIcon(int param0, UiComponent param1, String param2, int param3, int param4) {
        int discarded$1 = 0;
        RuntimeException var6 = null;
        ValidationStatusIcon var7 = null;
        String var8 = null;
        LabeledWidgetContainer var9 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var9 = new LabeledWidgetContainer(20, param0, param3 + 120, 25, param1, false, 120, 3, RasterBuffer.field_g, 16777215, param2);
          this.addChild(0, var9);
          var7 = new ValidationStatusIcon(((FieldValidatorProvider) ((Object) param1)).getFieldValidator(-127));
          if (param4 < 122) {
            var8 = (String) null;
            discarded$1 = this.addLabeledFieldWithDefaultValidationMessage(false, (UiComponent) null, -75, (String) null, 70, (String) null);
          }
          this.addChild(0, var7);
          var7.setBounds((byte) 108, var9.field_p + var9.field_m + 3, 15, 15, (-15 + var9.field_l >> 1) + var9.field_i);
          stackIn_3_0 = var9.field_l;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_6_0 = var6;
          stackIn_6_1 = new StringBuilder().append("dg.C(").append(param0).append(',');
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
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static LoginMethodPreference[] getLoginMethodPreferences(int param0) {
        if (param0 != 1) {
          return (LoginMethodPreference[]) null;
        }
        return new LoginMethodPreference[]{LoopingSoundAndInputSupport.field_e, UiComponent.field_x, NoticeTextAndSoundState.field_b};
    }

    private final String getLinkCloseMarkup(byte param0) {
        String discarded$0 = null;
        if (param0 != 125) {
          discarded$0 = this.getLinkCloseMarkup((byte) 63);
        }
        return "</col></u>";
    }

    private final boolean canSubmitRegistration(byte param0) {
        int var2;
        var2 = -32 / ((param0 - 52) / 57);
        if (this.isFieldReadyForRegistration(-105, (FieldValidatorProvider) (this.field_Q)) &&
          this.isFieldReadyForRegistration(-98, (FieldValidatorProvider) (this.field_cb)) &&
          this.isFieldReadyForRegistration(-121, (FieldValidatorProvider) (this.field_P)) &&
          this.isFieldReadyForRegistration(-115, (FieldValidatorProvider) (this.field_X)) &&
          this.isFieldReadyForRegistration(-98, (FieldValidatorProvider) (this.field_K))) {
          if (this.isFieldReadyForRegistration(-106, (FieldValidatorProvider) (this.field_S))) {
            return true;
          }
          return false;
        }
        return false;
    }

    public final void onNameSuggestionSelected(String param0, int param1) {
        String var4 = null;
        ValidatedTextField var3 = this.field_Q;
        if (param1 > -84) {
          return;
        }
        try {
          var4 = param0;
          ((EditableTextField) ((Object) var3)).setText(var4, false, (byte) -21);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "dg.AA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final int addLabeledField(byte param0, int param1, String param2, int param3, UiComponent param4) {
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
          var6 = new LabeledWidgetContainer(20, param1, 120 + param3, 25, param4, false, 120, 3, RasterBuffer.field_g, 16777215, param2);
          this.addChild(0, var6);
          var7 = 97 / ((param0 - 91) / 35);
          stackIn_1_0 = var6.field_l;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_4_0 = var6_ref;
          stackIn_4_1 = new StringBuilder().append("dg.N(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    private final boolean isFieldReadyForRegistration(int param0, FieldValidatorProvider param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        FieldValidationStatus var4 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = param1.getFieldValidator(-105);
          if (var3 == null) {
            return true;
          }
          if (param0 > -81) {
            return true;
          }
          var4 = var3.getValidationStatus(-98);
          if (SpriteLoader.field_c == var4) {
            return false;
          }
          if (MarkerSliderWidget.field_S == var4) {
            return false;
          }
          if (var4 != AssetAndAccountSupport.field_b) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_21_0 = var3_ref;
          stackIn_21_1 = new StringBuilder().append("dg.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    public final void onNameSuggestionsRefreshRequested(int param0) {
        if (param0 != -23128) {
          return;
        }
        ((AccountNameAvailabilityValidator) (this.field_Q.getFieldValidator(-116))).invalidateCheckedName(0);
    }

    final void updatePointer(UiComponent param0, int param1, byte param2, int param3) {
        try {
          super.updatePointer(param0, param1, (byte) -104, param3);
          this.field_Z.field_F = this.canSubmitRegistration((byte) -122);
          if (param2 >= -97) {
            this.field_Z = (InteractiveWidget) null;
          }
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "dg.U(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public AccountRegistrationPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_Q = new ValidatedTextField("", (WidgetEventListener) null, 12);
        this.field_cb = new ValidatedTextField("", (WidgetEventListener) null, 100);
        this.field_P = new ValidatedTextField("", (WidgetEventListener) null, 100);
        this.field_X = new ValidatedTextField("", (WidgetEventListener) null, 20);
        this.field_K = new ValidatedTextField("", (WidgetEventListener) null, 20);
        this.field_S = new ValidatedTextField("", (WidgetEventListener) null, 3);
        int var1 = 1;
        this.field_W = new CheckboxWidget("", (WidgetEventListener) null, var1 != 0);
        this.field_Z = new InteractiveWidget(ClientTimingAndPacketState.field_c, (WidgetEventListener) null);
        this.field_V = new InteractiveWidget(DraggableWidgetContainer.field_Q, (WidgetEventListener) null);
        this.field_Q.field_r = AgeValidator.field_o;
        this.field_cb.field_r = SecondaryNodeDeque.field_c;
        this.field_P.field_r = GameScreen.field_d;
        this.field_X.field_r = OfflineSessionAndSaveSupport.field_c;
        this.field_K.field_r = TowerEntityRenderState.field_c;
        this.field_S.field_r = SecondaryNodeDeque.field_d;
        this.field_W.field_r = AccountInputValue.field_c;
        this.field_Q.setFieldValidator(-27997, new AccountNameAvailabilityValidator(this.field_Q));
        this.field_cb.setFieldValidator(-27997, new EmailFormatValidator(this.field_cb));
        this.field_P.setFieldValidator(-27997, new ConfirmedEmailAvailabilityValidator(this.field_P, this.field_cb));
        this.field_X.setFieldValidator(-27997, new PasswordValidator(this.field_X, this.field_Q, this.field_cb));
        this.field_K.setFieldValidator(-27997, new MatchingFieldValidator(this.field_K, this.field_X));
        this.field_S.setFieldValidator(-27997, new AgeValidator(this.field_S));
        this.field_Z.field_F = false;
        this.field_Z.field_q = (WidgetRenderer) ((Object) new ButtonSpriteRenderer());
        this.field_V.field_q = (WidgetRenderer) ((Object) new LinkTextRenderer());
        this.field_Q.field_q = (WidgetRenderer) ((Object) new TextFieldFrameRenderer(10000536));
        TextFieldFrameRenderer dupTemp$0 = new TextFieldFrameRenderer(10000536);
        this.field_P.field_q = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_cb.field_q = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_S.field_q = (WidgetRenderer) ((Object) new TextFieldFrameRenderer(10000536));
        this.field_W.field_q = (WidgetRenderer) ((Object) new AchievementAndSavedProgressSupport());
        PasswordFieldRenderer dupTemp$1 = new PasswordFieldRenderer(10000536);
        this.field_K.field_q = (WidgetRenderer) ((Object) dupTemp$1);
        this.field_X.field_q = (WidgetRenderer) ((Object) dupTemp$1);
        String var2 = ArchiveLoadRequirement.substituteIndexedPlaceholders(new String[]{this.getLinkOpenMarkup(-19224), this.getLinkCloseMarkup((byte) 125)}, 0, EmailAvailabilityResult.field_g);
        int var3 = 20;
        var3 = var3 + this.addLabeledField((byte) -110, var3, SocketConnector.field_j, 170, this.field_cb);
        var3 = var3 + (5 + this.addLabeledFieldWithValidationMessage(20, 60, "", var3, this.field_P, 170, FullscreenFocusCanvas.field_f));
        var3 = var3 + this.addLabeledField((byte) 127, var3, NanoFrameTimer.field_n, 170, this.field_X);
        var3 = var3 + (5 + this.addLabeledFieldWithDefaultValidationMessage(false, this.field_K, var3, AlternateNumericLoginCredentials.field_k, 170, TextLayoutAndKeySprites.field_b));
        var3 = var3 + (this.addLabeledFieldWithDefaultValidationMessage(false, this.field_Q, var3, IsaacPacketBuffer.field_t, 170, KeyboardAndLoginSupport.field_a) + 5);
        var3 = var3 + this.addLabeledFieldWithValidationIcon(var3, this.field_S, MusicPatchEnvelope.field_m, 170, 124);
        LabeledWidgetContainer var4 = new LabeledWidgetContainer(46, var3, this.field_p - 90, 25, this.field_W, true, this.field_p - 120, 5, GameApplet.field_f, 11579568, LogoMeshMaterial.field_a);
        this.addChild(0, var4);
        var3 = var3 + var4.field_l;
        DefaultTextWidgetRenderer var5 = new DefaultTextWidgetRenderer(RasterBuffer.field_g, 0, 0, 0, 0, 16777215, -1, 0, 0, RasterBuffer.field_g.field_x, -1, 2147483647, true);
        this.field_U = new RichTextWidget(var2, var5);
        this.field_U.field_r = "";
        this.field_U.setHotspotTooltip(0, false, ReflectionCheckRequest.field_z);
        this.field_U.setHotspotTooltip(1, false, ReflectionCheckRequest.field_z);
        this.field_U.field_k = (WidgetEventListener) (this);
        this.field_U.setTextBounds(var3, 2, this.field_p - 90, 46);
        var3 = var3 + (15 + this.field_U.field_l);
        this.addChild(0, this.field_U);
        int var6 = 4;
        int var7 = 200;
        this.field_Z.setBounds((byte) 115, -var7 + 496 >> 1, 40, var7, var3);
        this.field_V.setBounds((byte) 112, 3 + var6, 40, 60, 15 + var3);
        this.field_V.field_k = (WidgetEventListener) (this);
        this.field_Z.field_k = (WidgetEventListener) (this);
        this.addChild(0, this.field_Z);
        this.addChild(0, this.field_V);
        this.field_L = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_L.setBounds((byte) 119, this.field_Q.field_m + (this.field_Q.field_p + 60), 150, -this.field_Q.field_p + (this.field_p + (-this.field_Q.field_m - 60)), this.field_Q.field_i + 20);
        this.addChild(0, this.field_L);
        this.setBounds((byte) 122, 0, var3 - (-55 - var6), 496, 0);
    }

    final static void initializeLogoShadingTable(int param0) {
        int var1_int = 0;
        double var2 = 0.0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var1_intLifetime1;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          TriangleRasterViewport.syncViewportToRasterClip();
          IterableNodeHashTable.field_g = 11;
          TowerAndPanelRenderSupport.field_b = new int[260];
          if (param0 != -50) {
            return;
          }
          for (var1_int = 0; var1_int < 256; var1_int++) {
            var2 = 15.0;
            TowerAndPanelRenderSupport.field_b[var1_int] = (int)(Math.pow((double)((float)var1_int / 256.0f), var2) * 255.0);
          }
          var5 = 256;
          var1_intLifetime1 = var5;
          while (var5 < TowerAndPanelRenderSupport.field_b.length) {
            TowerAndPanelRenderSupport.field_b[var5] = 255;
            var5++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "dg.BA(" + param0 + ')');
        }
    }

    private final int addLabeledFieldWithValidationMessage(int param0, int param1, String param2, int param3, UiComponent param4, int param5, String param6) {
        RuntimeException var8 = null;
        ValidationStatusWidget var9 = null;
        LabeledWidgetContainer var10 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 < 19) {
            stackIn_2_0 = 73;
            return stackIn_2_0;
          }
          var10 = new LabeledWidgetContainer(20, param3, 120 + param5, 25, param4, false, 120, 3, RasterBuffer.field_g, 16777215, param6);
          this.addChild(0, var10);
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param4)).getFieldValidator(-114), param2, 126, var10.field_l + param3, param5 + 50, param0);
          var9.field_k = (WidgetEventListener) (this);
          this.addChild(0, var9);
          stackIn_4_0 = var10.field_l + var9.field_l;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_7_0 = var8;
          stackIn_7_1 = new StringBuilder().append("dg.S(").append(param0).append(',').append(param1).append(',');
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
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static void scaleRasterBrightness(int param0, boolean param1) {
        if (null == RichTextLayout.field_q) {
          RichTextLayout.field_q = new Sprite(1, 1);
        }
        RichTextLayout.field_q.fullHeight = SoftwareRasterizer.height;
        RichTextLayout.field_q.storedHeight = SoftwareRasterizer.height;
        if (!param1) {
          field_M = (int[][][]) null;
        }
        Sprite fieldTemp$0 = RichTextLayout.field_q;
        RichTextLayout.field_q.fullWidth = SoftwareRasterizer.width;
        fieldTemp$0.storedWidth = SoftwareRasterizer.width;
        RichTextLayout.field_q.pixels = SoftwareRasterizer.pixels;
        SoftwareRasterizer.saveClip(BenefitsAndVictoryAssets.field_g);
        SoftwareRasterizer.setClip(0, 0, SoftwareRasterizer.width, SoftwareRasterizer.height);
        RichTextLayout.field_q.drawTransparentWithIntensity(0, 0, param0);
        SoftwareRasterizer.restoreClip(BenefitsAndVictoryAssets.field_g);
    }

    static {
        field_T = new int[]{-1, 0, 1, 2, 3, 4, 5, 6, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 7, 8, 9};
        field_M = new int[][][]{new int[][]{new int[]{-175, 100, 1}, new int[]{395, 100, -1}}, new int[][]{new int[]{-75, 55, -1}, new int[]{465, 55, 1}}, new int[][]{new int[]{-75, 90, -1}, new int[]{430, 90, 1}}};
        field_bb = new String[][]{new String[]{"In a monastery..."}, new String[]{"Three young trainee monks listen to their master.", "To complete their training,"}, new String[]{"each must ascend six towers.", "The towers are guarded"}, new String[]{"by mythical creatures,", "and three master monks", "who must be fought in turn."}, new String[]{"And so, our three young heroes set out on their journey..."}};
        field_Y = "Suggested names: ";
        field_O = new QuickChatFieldType(1, 2, 2, 0);
    }
}
