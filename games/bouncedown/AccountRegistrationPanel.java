/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRegistrationPanel extends DequeWidgetContainer implements TextHotspotListener, WidgetActivationListener, NameSuggestionListener {
    private RichTextWidget field_L;
    private ValidatedTextField field_A;
    private InteractiveWidget field_D;
    private ValidatedTextField field_C;
    private ValidatedTextField field_F;
    static int[] field_I;
    private ToggleButton field_G;
    private ValidatedTextField field_E;
    private InteractiveWidget field_K;
    private ValidatedTextField field_J;
    private ValidatedTextField field_B;
    static int field_H;
    NameSuggestionsPanel field_z;

    private final int addLabeledField(UiWidget param0, String param1, int param2, int param3, int param4) {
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
          var6 = new LabeledWidgetContainer(20, param2, param3 + param4, 25, param0, false, 120, 3, FrameTimer.field_a, 16777215, param1);
          this.addChild(var6, true);
          stackIn_1_0 = var6.field_m;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_4_0 = var6_ref;
          stackIn_4_1 = new StringBuilder().append("gh.K(");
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
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public final void onTextHotspotActivated(RichTextWidget param0, byte param1, int param2, int param3) {
        RuntimeException var5 = null;
        int var6 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Bounce.field_N;
        try {
          if (param3 != 0) {
            if (param3 == 1) {
              QuickChatCommandType.queueBrowserPage("privacy.ws", (byte) 21);
            } else {
              if (2 == param3) {
                QuickChatCommandType.queueBrowserPage("conduct.ws", (byte) 21);
              }
            }
          } else {
            QuickChatCommandType.queueBrowserPage("terms.ws", (byte) 21);
          }
          if (param1 == 125) {
            return;
          }
          this.field_A = (ValidatedTextField) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("gh.C(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final boolean isFieldReadyForRegistration(FieldValidatorProvider param0, int param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        LoginPacketWriter var4 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -5389) {
            AccountRegistrationPanel.clearStaticReferences(true);
          }
          var3 = param0.getFieldValidator(true);
          if (var3 == null) {
            return true;
          }
          var4 = var3.getValidationStatus((byte) 123);
          if (var4 == MeshMaterial.field_e) {
            return false;
          }
          if (var4 == TextHotspotBounds.field_o) {
            return false;
          }
          if (var4 != AsyncAssetDownload.field_l) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_19_0 = var3_ref;
          stackIn_19_1 = new StringBuilder().append("gh.L(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(')').toString());
        }
    }

    private final String getLinkOpenMarkup(byte param0) {
        if (param0 <= 3) {
          return (String) null;
        }
        return "<u=2164A2><col=2164A2>";
    }

    public final void onWidgetActivated(byte param0, int param1, int param2, int param3, InteractiveWidget param4) {
        boolean discarded$1 = false;
        RuntimeException var6 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 6) {
            return;
          }
          if (param4 == this.field_K) {
            NineSliceSprite.showGuestPlayConfirmation(true);
            return;
          }
          if (param4 != this.field_D) {
            return;
          }
          discarded$1 = this.submitRegistration(80);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_10_0 = var6;
          stackIn_10_1 = new StringBuilder().append("gh.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    private final int addLabeledFieldWithValidationMessage(String param0, String param1, int param2, UiWidget param3, byte param4, int param5, int param6) {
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
          var10 = new LabeledWidgetContainer(20, param6, 120 + param2, 25, param3, false, 120, 3, FrameTimer.field_a, 16777215, param1);
          this.addChild(var10, true);
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param3)).getFieldValidator(true), param0, 126, param6 + var10.field_m, param2 + 50, param5);
          if (param4 != -123) {
            this.field_B = (ValidatedTextField) null;
          }
          var9.field_n = (WidgetEventListener) (this);
          this.addChild(var9, true);
          stackIn_3_0 = var10.field_m + var9.field_m;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("gh.N(");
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
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    public AccountRegistrationPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_F = new ValidatedTextField("", (WidgetEventListener) null, 12);
        this.field_B = new ValidatedTextField("", (WidgetEventListener) null, 100);
        this.field_C = new ValidatedTextField("", (WidgetEventListener) null, 100);
        this.field_A = new ValidatedTextField("", (WidgetEventListener) null, 20);
        this.field_E = new ValidatedTextField("", (WidgetEventListener) null, 20);
        this.field_J = new ValidatedTextField("", (WidgetEventListener) null, 3);
        int var1 = 1;
        this.field_G = new ToggleButton("", (WidgetEventListener) null, var1 != 0);
        this.field_D = new InteractiveWidget(MarkerSliderRenderer.field_l, (WidgetEventListener) null);
        this.field_K = new InteractiveWidget(AccountServiceResult.field_e, (WidgetEventListener) null);
        this.field_F.field_q = AccountServiceResponseHandler.field_e;
        this.field_B.field_q = StartupLogoRenderer.field_d;
        this.field_C.field_q = BufferedSocket.field_c;
        this.field_A.field_q = AccountServiceResult.field_b;
        this.field_E.field_q = StartupAndLoginResources.field_o;
        this.field_J.field_q = FullscreenFocusCanvas.field_b;
        this.field_G.field_q = ViewportSizingController.field_g;
        this.field_F.setFieldValidator(new AccountNameAvailabilityValidator(this.field_F), true);
        this.field_B.setFieldValidator(new EmailFormatValidator(this.field_B), true);
        this.field_C.setFieldValidator(new ConfirmedEmailAvailabilityValidator(this.field_C, this.field_B), true);
        this.field_A.setFieldValidator(new PasswordValidator(this.field_A, this.field_F, this.field_B), true);
        this.field_E.setFieldValidator(new MatchingFieldValidator(this.field_E, this.field_A), true);
        this.field_J.setFieldValidator(new AgeValidator(this.field_J), true);
        this.field_D.field_y = false;
        this.field_D.field_j = (WidgetRenderer) ((Object) new SpriteButtonStyle());
        this.field_K.field_j = (WidgetRenderer) ((Object) new LinkTextStyle());
        this.field_F.field_j = (WidgetRenderer) ((Object) new TextFieldStyle(10000536));
        TextFieldStyle dupTemp$0 = new TextFieldStyle(10000536);
        this.field_C.field_j = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_B.field_j = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_J.field_j = (WidgetRenderer) ((Object) new TextFieldStyle(10000536));
        this.field_G.field_j = (WidgetRenderer) ((Object) new CheckboxStyle());
        PasswordFieldStyle dupTemp$1 = new PasswordFieldStyle(10000536);
        this.field_E.field_j = (WidgetRenderer) ((Object) dupTemp$1);
        this.field_A.field_j = (WidgetRenderer) ((Object) dupTemp$1);
        String var2 = BufferedRandomAccessFile.replaceIndexedTextPlaceholders(BouncedownMenu.field_j, new String[]{this.getLinkOpenMarkup((byte) 103), this.getLinkCloseMarkup(false)}, (byte) -126);
        int var3 = 20;
        var3 = var3 + this.addLabeledField(this.field_B, ClientResourceDecoders.field_d, var3, 120, 170);
        var3 = var3 + (this.addLabeledFieldWithValidationMessage("", ClientMenuSupport.field_a, 170, this.field_C, (byte) -123, 20, var3) + 5);
        var3 = var3 + this.addLabeledField(this.field_A, HuffmanDecoder.field_d, var3, 120, 170);
        var3 = var3 + (this.addLabeledFieldWithDefaultValidationMessage(NameCheckRequest.field_d, DualLinkNodeDeque.field_c, var3, (byte) -121, this.field_E, 170) + 5);
        var3 = var3 + (5 + this.addLabeledFieldWithDefaultValidationMessage(Platform.field_i, LeaderboardQueries.field_b, var3, (byte) -121, this.field_F, 170));
        var3 = var3 + this.addLabeledFieldWithValidationIcon(this.field_J, var3, 170, true, MusicPatch.field_h);
        LabeledWidgetContainer var4 = new LabeledWidgetContainer(46, var3, -90 + this.field_k, 25, this.field_G, true, -120 + this.field_k, 5, GzipDecompressor.field_d, 11579568, StripedProgressWidget.field_D);
        this.addChild(var4, true);
        var3 = var3 + var4.field_m;
        DefaultTextWidgetRenderer var5 = new DefaultTextWidgetRenderer(FrameTimer.field_a, 0, 0, 0, 0, 16777215, -1, 0, 0, FrameTimer.field_a.field_s, -1, 2147483647, true);
        this.field_L = new RichTextWidget(var2, var5);
        this.field_L.field_q = "";
        this.field_L.setHotspotTooltip(Slime.field_b, 0, (byte) -77);
        this.field_L.setHotspotTooltip(Slime.field_b, 1, (byte) 36);
        this.field_L.field_n = (WidgetEventListener) (this);
        this.field_L.setTextBounds(var3, (byte) -65, 46, -90 + this.field_k);
        var3 = var3 + (15 + this.field_L.field_m);
        this.addChild(this.field_L, true);
        int var6 = 4;
        int var7 = 200;
        this.field_D.setBounds(40, 80, var7, -var7 + 496 >> 1, var3);
        this.field_K.setBounds(40, 80, 60, 3 + var6, 15 + var3);
        this.field_K.field_n = (WidgetEventListener) (this);
        this.field_D.field_n = (WidgetEventListener) (this);
        this.addChild(this.field_D, true);
        this.addChild(this.field_K, true);
        this.field_z = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_z.setBounds(150, 80, -60 - this.field_F.field_r + this.field_k - this.field_F.field_k, 60 + (this.field_F.field_r + this.field_F.field_k), 20 + this.field_F.field_i);
        this.addChild(this.field_z, true);
        this.setBounds(var6 + (var3 + 55), 80, 496, 0, 0);
    }

    final void updatePointer(int param0, int param1, int param2, UiWidget param3) {
        try {
          super.updatePointer(param0, param1, param2, param3);
          this.field_D.field_y = this.canSubmitRegistration(2);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "gh.P(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    private final boolean submitRegistration(int param0) {
        if (!this.canSubmitRegistration(2)) {
          return false;
        }
        int var2 = -1;
        if (param0 <= 55) {
          return true;
        }
        try {
          var2 = Integer.parseInt(this.field_J.field_h);
        } catch (NumberFormatException numberFormatException) {
        }
        return AccountCreationController.beginAccountCreation(2, this, this.field_F.field_h, var2, this.field_B.field_h, this.field_A.field_h, this.field_G.field_z);
    }

    final boolean handleKey(UiWidget param0, char param1, int param2, int param3) {
        RuntimeException var5 = null;
        boolean stackIn_5_0 = false;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (98 == param2) {
            stackIn_5_0 = this.focusPreviousChild((byte) -42, param0);
            return stackIn_5_0;
          }
          if (param2 != 99) {
            return false;
          }
          stackIn_9_0 = this.focusNextChild(param0, param3 + 34320);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("gh.E(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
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
          var3 = this.field_F;
          var4 = param0;
          ((EditableTextField) ((Object) var3)).setText(false, var4, true);
          if (param1 == 43) {
            return;
          }
          this.onNameSuggestionsRefreshRequested(-97);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_5_0 = var3_ref;
          stackIn_5_1 = new StringBuilder().append("gh.M(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(')').toString());
        }
    }

    private final int addLabeledFieldWithDefaultValidationMessage(String param0, String param1, int param2, byte param3, UiWidget param4, int param5) {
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
          if (param3 != -121) {
            this.field_F = (ValidatedTextField) null;
          }
          stackIn_3_0 = this.addLabeledFieldWithValidationMessage(param0, param1, param5, param4, (byte) -123, 35, param2);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("gh.D(");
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
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param5).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_I = (int[]) null;
          field_I = null;
          return;
        }
        field_I = null;
    }

    private final int addLabeledFieldWithValidationIcon(UiWidget param0, int param1, int param2, boolean param3, String param4) {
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
          var8 = new LabeledWidgetContainer(20, param1, 120 + param2, 25, param0, false, 120, 3, FrameTimer.field_a, 16777215, param4);
          this.addChild(var8, true);
          var7 = new ValidationStatusIcon(((FieldValidatorProvider) ((Object) param0)).getFieldValidator(param3));
          this.addChild(var7, true);
          var7.setBounds(15, 80, 15, 3 + (var8.field_r + var8.field_k), (var8.field_m - 15 >> 1) + var8.field_i);
          stackIn_1_0 = var8.field_m;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_4_0 = var6;
          stackIn_4_1 = new StringBuilder().append("gh.G(");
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
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    private final String getLinkCloseMarkup(boolean param0) {
        if (param0) {
          return (String) null;
        }
        return "</col></u>";
    }

    public final void onNameSuggestionsRefreshRequested(int param0) {
        int discarded$0 = 0;
        ((AccountNameAvailabilityValidator) (this.field_F.getFieldValidator(true))).invalidateCheckedName((byte) -122);
        if (param0 != -3814) {
          String var3 = (String) null;
          discarded$0 = this.addLabeledFieldWithValidationIcon((UiWidget) null, -19, -5, false, (String) null);
        }
    }

    private final boolean canSubmitRegistration(int param0) {
        if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_F), -5389)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_B), -5389)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_C), -5389)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_A), -5389)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_E), param0 - 5391)) {
          return false;
        }
        if (!this.isFieldReadyForRegistration((FieldValidatorProvider) (this.field_J), param0 - 5391)) {
          return false;
        }
        if (param0 == 2) {
          return true;
        }
        return true;
    }

    static {
        field_I = new int[8192];
    }
}
