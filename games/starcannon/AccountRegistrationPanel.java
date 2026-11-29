/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRegistrationPanel extends DequeWidgetContainer implements TextHotspotListener, WidgetActivationListener, NameSuggestionListener {
    private RichTextWidget field_B;
    private ValidatedTextField field_K;
    private ValidatedTextField field_z;
    private ValidatedTextField field_G;
    private ValidatedTextField field_E;
    private InteractiveWidget field_I;
    private CheckBoxWidget field_D;
    private InteractiveWidget field_M;
    NameSuggestionsPanel field_H;
    static IntrusiveDeque field_y;
    private ValidatedTextField field_J;
    private ValidatedTextField field_L;

    public final void onNameSuggestionSelected(String param0, byte param1) {
        ValidatedTextField var3 = null;
        String var4 = null;
        String var5 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          var3 = this.field_J;
          var4 = param0;
          ((EditableTextField) ((Object) var3)).setText((byte) -91, false, var4);
          if (param1 > -120) {
            var5 = (String) null;
            this.onNameSuggestionSelected((String) null, (byte) -101);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_5_0 = var3_ref;
          stackIn_5_1 = new StringBuilder().append("kh.O(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(')').toString());
        }
    }

    private final String getLinkOpenMarkup(byte param0) {
        if (param0 != -73) {
          return (String) null;
        }
        return "<u=2164A2><col=2164A2>";
    }

    public AccountRegistrationPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_J = new ValidatedTextField("", (WidgetEventListener) null, 12);
        this.field_z = new ValidatedTextField("", (WidgetEventListener) null, 100);
        this.field_E = new ValidatedTextField("", (WidgetEventListener) null, 100);
        this.field_L = new ValidatedTextField("", (WidgetEventListener) null, 20);
        this.field_G = new ValidatedTextField("", (WidgetEventListener) null, 20);
        this.field_K = new ValidatedTextField("", (WidgetEventListener) null, 3);
        int var1 = 1;
        this.field_D = new CheckBoxWidget("", (WidgetEventListener) null, var1 != 0);
        this.field_M = new InteractiveWidget(MouseInput.field_a, (WidgetEventListener) null);
        this.field_I = new InteractiveWidget(Bzip2State.field_v, (WidgetEventListener) null);
        this.field_J.field_p = ContactListEntry.field_jb;
        this.field_z.field_p = DelayedIncomingPacket.field_h;
        this.field_E.field_p = InheritableWidgetStyle.field_M;
        this.field_L.field_p = CanvasAndAudioSetup.field_e;
        this.field_G.field_p = MusicTrackData.field_n;
        this.field_K.field_p = SecondaryNodeDequeIterator.field_a;
        this.field_D.field_p = StrongCacheEntry.field_q;
        this.field_J.setFieldValidator(new AccountNameAvailabilityValidator(this.field_J), 0);
        this.field_z.setFieldValidator(new EmailFormatValidator(this.field_z), 0);
        this.field_E.setFieldValidator(new ConfirmedEmailAvailabilityValidator(this.field_E, this.field_z), 0);
        this.field_L.setFieldValidator(new PasswordValidator(this.field_L, this.field_J, this.field_z), 0);
        this.field_G.setFieldValidator(new MatchingFieldValidator(this.field_G, this.field_L), 0);
        this.field_K.setFieldValidator(new AgeValidator(this.field_K), 0);
        this.field_M.field_u = false;
        this.field_M.field_o = (WidgetRenderer) ((Object) new SpriteButtonRenderer());
        this.field_I.field_o = (WidgetRenderer) ((Object) new HyperlinkRendererAndOfferParameters());
        this.field_J.field_o = (WidgetRenderer) ((Object) new LoginFieldRenderer(10000536));
        LoginFieldRenderer dupTemp$0 = new LoginFieldRenderer(10000536);
        this.field_E.field_o = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_z.field_o = (WidgetRenderer) ((Object) dupTemp$0);
        this.field_K.field_o = (WidgetRenderer) ((Object) new LoginFieldRenderer(10000536));
        this.field_D.field_o = (WidgetRenderer) ((Object) new CheckMarkBoxRenderer());
        FullscreenNoticeResources dupTemp$1 = new FullscreenNoticeResources(10000536);
        this.field_G.field_o = (WidgetRenderer) ((Object) dupTemp$1);
        this.field_L.field_o = (WidgetRenderer) ((Object) dupTemp$1);
        String var2 = ChatRecordAndNameSuggestionText.substituteIndexedPlaceholders(AccountNameAvailabilityValidator.field_l, -111, new String[]{this.getLinkOpenMarkup((byte) -73), this.getLinkCloseMarkup(0)});
        int var3 = 20;
        var3 = var3 + this.addLabeledField(170, QuickChatPhraseDefinition.field_q, false, var3, this.field_z);
        var3 = var3 + (this.addLabeledFieldWithValidationMessage((byte) 33, var3, ProgressMessageDialog.field_mb, "", 20, 170, this.field_E) + 5);
        var3 = var3 + this.addLabeledField(170, DraggableWidgetContainer.field_y, false, var3, this.field_L);
        var3 = var3 + (5 + this.addLabeledFieldWithDefaultValidationMessage(this.field_G, 170, PasswordRuleResultAndLinePainter.field_a, 37, ByteArrayPoolSupport.field_d, var3));
        var3 = var3 + (this.addLabeledFieldWithDefaultValidationMessage(this.field_J, 170, DiskArchiveRequest.field_w, 119, PlayfieldEffect.field_c, var3) + 5);
        var3 = var3 + this.addLabeledFieldWithValidationIcon(var3, this.field_K, RegistrationAndArchiveErrorText.field_f, -113, 170);
        LabeledWidgetContainer var4 = new LabeledWidgetContainer(46, var3, this.field_i - 90, 25, this.field_D, true, -120 + this.field_i, 5, LogoMeshAndSoftwareDrawing.field_b, 11579568, ClientErrorReportingAndSignupText.field_d);
        this.addChild(true, var4);
        var3 = var3 + var4.field_f;
        DefaultTextWidgetRenderer var5 = new DefaultTextWidgetRenderer(LogoMeshAndSoftwareDrawing.field_c, 0, 0, 0, 0, 16777215, -1, 0, 0, LogoMeshAndSoftwareDrawing.field_c.field_p, -1, 2147483647, true);
        this.field_B = new RichTextWidget(var2, var5);
        this.field_B.field_p = "";
        this.field_B.setHotspotTooltip(PasswordHintAndPopupResources.field_b, 113, 0);
        this.field_B.setHotspotTooltip(PasswordHintAndPopupResources.field_b, 35, 1);
        this.field_B.field_g = (WidgetEventListener) (this);
        this.field_B.setTextBounds(46, 100, var3, this.field_i - 90);
        var3 = var3 + (this.field_B.field_f + 15);
        this.addChild(true, this.field_B);
        int var6 = 4;
        int var7 = 200;
        this.field_M.setBounds(496 - var7 >> 1, var7, (byte) 127, 40, var3);
        this.field_I.setBounds(3 + var6, 60, (byte) 123, 40, var3 + 15);
        this.field_I.field_g = (WidgetEventListener) (this);
        this.field_M.field_g = (WidgetEventListener) (this);
        this.addChild(true, this.field_M);
        this.addChild(true, this.field_I);
        this.field_H = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_H.setBounds(60 + (this.field_J.field_s + this.field_J.field_i), -this.field_J.field_s + this.field_i - (this.field_J.field_i + 60), (byte) 116, 150, 20 + this.field_J.field_j);
        this.addChild(true, this.field_H);
        this.setBounds(0, 496, (byte) 121, var3 + (55 + var6), 0);
    }

    private final int addLabeledField(int param0, String param1, boolean param2, int param3, UiWidget param4) {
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
          var6 = new LabeledWidgetContainer(20, param3, param0 + 120, 25, param4, param2, 120, 3, LogoMeshAndSoftwareDrawing.field_c, 16777215, param1);
          this.addChild(true, var6);
          stackIn_1_0 = var6.field_f;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_4_0 = var6_ref;
          stackIn_4_1 = new StringBuilder().append("kh.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    private final boolean isFieldReadyForRegistration(int param0, FieldValidatorProvider param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        WeaponInstructionsAndLoginMethod var4 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = param1.getFieldValidator(false);
          if (param0 != 1) {
            return false;
          }
          if (var3 == null) {
            return true;
          }
          var4 = var3.getValidationStatus((byte) -128);
          if (var4 == BufferedSocket.field_n) {
            return false;
          }
          if (StartupAssetLoadingSequence.field_g == var4) {
            return false;
          }
          if (DualLinkNode.field_g != var4) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_20_0 = var3_ref;
          stackIn_20_1 = new StringBuilder().append("kh.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final static void resendPendingRankingRequests(int param0, int param1) {
        int var3 = 0;
        SolidSpriteFactoryAndAppletState var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = StarCannon.field_A;
        try {
          if (param0 != -1143) {
            AccountRegistrationPanel.resendPendingRankingRequests(-96, 60);
          }
          var4 = (SolidSpriteFactoryAndAppletState) (DebouncedFieldValidator.field_b.beginForward(param0 - 2762));
          while (var4 != null) {
            ImageProducerRasterBuffer.writeRankingRequestPacket(true, var4, param1);
            var4 = (SolidSpriteFactoryAndAppletState) (DebouncedFieldValidator.field_b.nextForward(param0 - 15770));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "kh.V(" + param0 + ',' + param1 + ')');
        }
    }

    public final void onWidgetActivated(InteractiveWidget param0, int param1, boolean param2, int param3, int param4) {
        boolean discarded$1 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          if (param2) {
            field_y = (IntrusiveDeque) null;
          }
          if (this.field_I == param0) {
            SecondaryNodeDequeIterator.showAccountActionsPanel(11);
          } else {
            if (param0 == this.field_M) {
              discarded$1 = this.submitRegistration(-1);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_9_0 = var6;
          stackIn_9_1 = new StringBuilder().append("kh.E(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public final void onNameSuggestionsRefreshRequested(int param0) {
        boolean discarded$0 = false;
        ((AccountNameAvailabilityValidator) (this.field_J.getFieldValidator(false))).invalidateCheckedName(param0 ^ 31293);
        if (param0 != -12920) {
          discarded$0 = this.canSubmitRegistration(26);
        }
    }

    private final int addLabeledFieldWithValidationIcon(int param0, UiWidget param1, String param2, int param3, int param4) {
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
          var9 = new LabeledWidgetContainer(20, param0, param4 + 120, 25, param1, false, 120, 3, LogoMeshAndSoftwareDrawing.field_c, 16777215, param2);
          this.addChild(true, var9);
          var8 = 107 % ((31 - param3) / 59);
          var7 = new ValidationStatusIcon(((FieldValidatorProvider) ((Object) param1)).getFieldValidator(false));
          this.addChild(true, var7);
          var7.setBounds(var9.field_i + (var9.field_s + 3), 15, (byte) 117, 15, (-15 + var9.field_f >> 1) + var9.field_j);
          stackIn_1_0 = var9.field_f;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_4_0 = var6;
          stackIn_4_1 = new StringBuilder().append("kh.R(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final int addLabeledFieldWithValidationMessage(byte param0, int param1, String param2, String param3, int param4, int param5, UiWidget param6) {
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
          var10 = new LabeledWidgetContainer(20, param1, param5 + 120, 25, param6, false, 120, 3, LogoMeshAndSoftwareDrawing.field_c, 16777215, param2);
          this.addChild(true, var10);
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param6)).getFieldValidator(false), param3, 126, var10.field_f + param1, 50 + param5, param4);
          var9.field_g = (WidgetEventListener) (this);
          this.addChild(true, var9);
          if (param0 == 33) {
            stackIn_4_0 = var10.field_f + var9.field_f;
            return stackIn_4_0;
          }
          stackIn_2_0 = 83;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_7_0 = var8;
          stackIn_7_1 = new StringBuilder().append("kh.J(").append(param0).append(',').append(param1).append(',');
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
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final void updatePointer(int param0, int param1, UiWidget param2, int param3) {
        try {
          super.updatePointer(31, param1, param2, param3);
          this.field_M.field_u = this.canSubmitRegistration(-1);
          if (param0 <= 27) {
            this.field_G = (ValidatedTextField) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "kh.U(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    private final boolean canSubmitRegistration(int param0) {
        String discarded$0 = null;
        if (param0 != -1) {
          discarded$0 = this.getLinkOpenMarkup((byte) 86);
        }
        if (this.isFieldReadyForRegistration(param0 ^ -2, (FieldValidatorProvider) (this.field_J)) &&
          this.isFieldReadyForRegistration(param0 + 2, (FieldValidatorProvider) (this.field_z)) &&
          this.isFieldReadyForRegistration(1, (FieldValidatorProvider) (this.field_E)) &&
          this.isFieldReadyForRegistration(1, (FieldValidatorProvider) (this.field_L)) &&
          this.isFieldReadyForRegistration(1, (FieldValidatorProvider) (this.field_G)) &&
          this.isFieldReadyForRegistration(1, (FieldValidatorProvider) (this.field_K))) {
          return true;
        }
        return false;
    }

    private final String getLinkCloseMarkup(int param0) {
        if (param0 != 0) {
          return (String) null;
        }
        return "</col></u>";
    }

    private final int addLabeledFieldWithDefaultValidationMessage(UiWidget param0, int param1, String param2, int param3, String param4, int param5) {
        int var7_int = 0;
        RuntimeException var7 = null;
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
          var7_int = 54 % ((-34 - param3) / 57);
          stackIn_1_0 = this.addLabeledFieldWithValidationMessage((byte) 33, param5, param4, param2, 35, param1, param0);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_4_0 = var7;
          stackIn_4_1 = new StringBuilder().append("kh.W(");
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
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param5).append(')').toString());
        }
    }

    private final boolean submitRegistration(int param0) {
        if (!this.canSubmitRegistration(-1)) {
          return false;
        }
        int var2 = param0;
        try {
          var2 = Integer.parseInt(this.field_K.field_k);
        } catch (NumberFormatException numberFormatException) {
        }
        return WhirlpoolHasher.beginAccountCreation(this.field_D.field_z, this.field_L.field_k, this.field_J.field_k, var2, this.field_z.field_k, 0, this);
    }

    final static void blurRasterHorizontally(int[] param0, int param1, int param2, int[] param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11) {
        int var19 = 0;
        int incrementValue$0 = 0;
        int incrementValue$5 = 0;
        int incrementValue$4 = 0;
        int incrementValue$2 = 0;
        RuntimeException stackIn_65_0 = null;
        StringBuilder stackIn_65_1 = null;
        String stackIn_66_2 = null;
        StringBuilder stackIn_68_1 = null;
        String stackIn_69_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var12_int = 0;
        RuntimeException var12 = null;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int var30 = 0;
        int var25Lifetime1;
        int var27Lifetime1;
        int var27Lifetime2;
        int var28Lifetime1;
        int var28Lifetime2;
        int var29Lifetime1;
        int var29Lifetime2;
        var30 = StarCannon.field_A;
        try {
          var13 = 16384 / (param7 * 2 + 1);
          var14 = -param5 + (param7 + (1 - param8));
          if (0 < var14) {
            var14 = 0;
          }
          var15 = -param7 + (-param8 - param5) + SoftwareRasterizer.field_j;
          if (var15 > 0) {
            var15 = 0;
          }
          var16 = 0;
          var17 = 73 / ((param10 - 73) / 45);
          var18 = 1 + param5 + param7;
          if (SoftwareRasterizer.field_j < var18) {
            var16 = var18 - SoftwareRasterizer.field_j;
            var18 = SoftwareRasterizer.field_j;
          }
          for (var19 = -param1; var19 < 0; var19++) {
            var20 = 0;
            var21 = 0;
            var22 = 0;
            var23 = -param7 + param2;
            var24 = -(param7 << 1) + (var23 - 1);
            var25 = -param7 + param5;
            if (var25 < 0) {
              var24 = var24 - var25;
              var23 = var23 - var25;
              var25 = 0;
            }
            var26 = -var25 + var18;
            while (var25 < var18) {
              if (param0[param6] != 0) {
                param11 = param0[param6];
              } else {
                param11 = 8355711 & param3[var23] >> 1;
              }
              var22 = var22 + (255 & param11);
              var23++;
              var21 = var21 + ((65415 & param11) >> 8);
              var24++;
              param6 += 4;
              var20 = var20 + (param11 >> 16 & 255);
              var25++;
            }
            var24 = var24 + var16;
            var25Lifetime1 = -param8 + 1;
            incrementValue$0 = param2;
            param2++;
            param3[incrementValue$0] = var22 / var26 + (var21 / var26 << 8) + (var20 / var26 << 16);
            while (var25Lifetime1 < var14) {
              var24++;
              if ((param7 + (var25Lifetime1 + param8) + param5) < SoftwareRasterizer.field_g) {
                if (param0[param6] != 0) {
                  param11 = param0[param6];
                } else {
                  param11 = param3[var23] >> 1 & 8355711;
                }
                param6 += 4;
                var22 = var22 + (255 & param11);
                var26++;
                var21 = var21 + (255 & param11 >> 8);
                var20 = var20 + ((param11 & 16722015) >> 16);
                var23++;
              }
              var27 = var20 / var26;
              var28 = var21 / var26;
              var29 = var22 / var26;
              incrementValue$5 = param2;
              param2++;
              param3[incrementValue$5] = (var27 << 16) + ((var28 << 8) + var29);
              var25Lifetime1++;
            }
            while (var15 > var25Lifetime1) {
              param11 = param3[var24++];
              var20 = var20 - (param11 >> 16 & 255);
              if (var20 < 0) {
                var20 = 0;
              }
              var21 = var21 - (param11 >> 8 & 255);
              if (var21 < 0) {
                var21 = 0;
              }
              var22 = var22 - (param11 & 255);
              if (var22 < 0) {
                var22 = 0;
              }
              if (0 == param0[param6]) {
                param11 = (param3[var23] & 16711422) >> 1;
                var12_int = param11;
                param11 = param11 | (param11 | 16843023) >> 4;
                param11 = param11 - 65793;
                param11 = -((param11 & 1052696) >> 4) + var12_int;
              } else {
                param11 = param0[param6];
              }
              var23++;
              var20 = var20 + ((16774990 & param11) >> 16);
              var22 = var22 + (255 & param11);
              param6 += 4;
              var21 = var21 + (255 & param11 >> 8);
              var27Lifetime1 = var13 * var20 >> 14;
              var28Lifetime1 = var13 * var21 >> 14;
              if (var27Lifetime1 > 255) {
                var27Lifetime1 = 255;
              }
              if (var28Lifetime1 > 255) {
                var28Lifetime1 = 255;
              }
              var29Lifetime1 = var22 * var13 >> 14;
              if (255 < var29Lifetime1) {
                var29Lifetime1 = 255;
              }
              incrementValue$4 = param2;
              param2++;
              param3[incrementValue$4] = (var27Lifetime1 << 16) - (-(var28Lifetime1 << 8) - var29Lifetime1);
              var25Lifetime1++;
            }
            while (var25Lifetime1 < 0) {
              param11 = param3[var24++];
              var22 = var22 - (param11 & 255);
              var20 = var20 - (param11 >> 16 & 255);
              var21 = var21 - ((65308 & param11) >> 8);
              var26--;
              var27Lifetime2 = var20 / var26;
              var28Lifetime2 = var21 / var26;
              if (var28Lifetime2 < 0) {
                var28Lifetime2 = 0;
              } else {
                if (var28Lifetime2 > 255) {
                  var28Lifetime2 = 255;
                }
              }
              var29Lifetime2 = var22 / var26;
              if (var27Lifetime2 < 0) {
                var27Lifetime2 = 0;
              } else {
                if (var27Lifetime2 > 255) {
                  var27Lifetime2 = 255;
                }
              }
              if (var29Lifetime2 >= 0) {
                if (var29Lifetime2 > 255) {
                  var29Lifetime2 = 255;
                }
              } else {
                var29Lifetime2 = 0;
              }
              incrementValue$2 = param2;
              param2++;
              param3[incrementValue$2] = var29Lifetime2 + (var28Lifetime2 << 8) + (var27Lifetime2 << 16);
              var25Lifetime1++;
            }
            param6 = param6 + param9;
            param2 = param2 + param4;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var12 = decompiledCaughtException;
          stackIn_65_0 = var12;
          stackIn_65_1 = new StringBuilder().append("kh.F(");
          if (param0 == null) {
            stackIn_66_2 = "null";
          } else {
            stackIn_66_2 = "{...}";
          }
          stackIn_68_1 = ((StringBuilder) (Object) stackIn_65_1).append(stackIn_66_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_69_2 = "null";
          } else {
            stackIn_69_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_65_0), ((StringBuilder) (Object) stackIn_68_1).append(stackIn_69_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(')').toString());
        }
    }

    public final void onTextHotspotActivated(int param0, byte param1, int param2, RichTextWidget param3) {
        int var6 = 0;
        InteractiveWidget var7 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = StarCannon.field_A;
        try {
          if (param0 != 0) {
            if (1 != param0) {
              if (param0 == 2) {
                LoadingTextAndDialogState.showClientNotice((byte) -117, "conduct.ws");
              }
            } else {
              LoadingTextAndDialogState.showClientNotice((byte) -113, "privacy.ws");
            }
          } else {
            LoadingTextAndDialogState.showClientNotice((byte) -107, "terms.ws");
          }
          if (param1 != -123) {
            var7 = (InteractiveWidget) null;
            this.onWidgetActivated((InteractiveWidget) null, 78, true, -77, 22);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("kh.P(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final boolean handleKey(UiWidget param0, char param1, byte param2, int param3) {
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param3 == 98) {
            stackIn_6_0 = this.focusPreviousChild(97, param0);
            return stackIn_6_0;
          }
          if (param3 != 99) {
            return false;
          }
          stackIn_9_0 = this.focusNextChild((byte) -103, param0);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("kh.EA(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != 126) {
          field_y = (IntrusiveDeque) null;
        }
        field_y = null;
    }

    static {
        field_y = new IntrusiveDeque();
    }
}
