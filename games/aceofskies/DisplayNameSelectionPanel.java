/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayNameSelectionPanel extends DequeWidgetContainer implements NameSuggestionListener, WidgetActivationListener {
    private InteractiveWidget field_v;
    static IntrusiveDeque field_z;
    NameSuggestionsPanel field_t;
    private ValidatedTextField field_w;
    static int[] field_u;
    private InteractiveWidget field_y;
    static String field_x;

    private final int addLabeledFieldWithDefaultValidationMessage(UiWidget param0, int param1, int param2, byte param3, String param4, String param5) {
        String stackIn_8_2 = null;
        String stackIn_11_2 = null;
        String stackIn_14_2 = null;
        try {
          if (param3 > 63) {
            int stackIn_4_0 = this.addLabeledFieldWithValidationMessage(param4, 126, param2, param0, 35, param5, param1);
            return stackIn_4_0;
          }
          int stackIn_2_0 = -73;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var7 = decompiledCaughtException;
          RuntimeException stackIn_7_0 = var7;
          StringBuilder stackIn_7_1 = new StringBuilder().append("ep.CA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          StringBuilder stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          StringBuilder stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param5 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    public DisplayNameSelectionPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_w = new ValidatedTextField("", (WidgetEventListener) null, 12);
        DefaultTextWidgetRenderer var1 = new DefaultTextWidgetRenderer(CommonUiArchiveAndFontState.field_c, 0, 0, 0, 0, 16777215, -1, 3, 0, DialogFontAndRenderState.field_b.maxAscent, -1, 2147483647, true);
        UiWidget var2 = new UiWidget(HardwareReflectionCubeMapEffect.field_f, var1, (WidgetEventListener) null);
        this.field_v = new InteractiveWidget(SmokeParticle.field_k, (WidgetEventListener) null);
        this.field_y = new InteractiveWidget(AgeAndCancelLabels.field_d, (WidgetEventListener) null);
        this.field_w.field_k = FullscreenUnavailableAndAccountState.field_e;
        this.field_w.setFieldValidator(new AccountNameAvailabilityValidator(this.field_w), 1472);
        this.field_v.field_u = false;
        this.field_v.field_e = (WidgetRenderer) ((Object) new FramedButtonPainter());
        this.field_y.field_e = (WidgetRenderer) ((Object) new UnderlinedActionTextPainter());
        this.field_w.field_e = (WidgetRenderer) ((Object) new FramedTextFieldPainter(10000536));
        int var3 = 20;
        int var4 = 4;
        int var5 = 200;
        var2.setBounds(50, 20, var3, 270, (byte) 124);
        var3 += 50;
        this.addChild(var2, 1);
        var3 = var3 + (5 + this.addLabeledFieldWithDefaultValidationMessage(this.field_w, 170, var3, (byte) 107, SecondaryKeyHashTable.field_g, WidgetAppearanceLayer.field_b));
        this.field_v.setBounds(40, -var5 + 496 >> 1, var3, var5, (byte) 126);
        this.field_y.setBounds(40, 3 + var4, var3 + 15, 60, (byte) 125);
        this.field_y.field_o = (WidgetEventListener) (this);
        this.field_v.field_o = (WidgetEventListener) (this);
        this.addChild(this.field_v, 1);
        this.addChild(this.field_y, 1);
        this.field_t = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_t.setBounds(150, this.field_w.field_q + this.field_w.field_p + 60, 20, -60 - this.field_w.field_q + (-this.field_w.field_p + this.field_q), (byte) 124);
        this.addChild(this.field_t, 1);
        this.setBounds(var4 + 55 + var3, 0, 0, 496, (byte) 126);
    }

    public final void onNameSuggestionsRefreshRequested(byte param0) {
        if (param0 == -77) {
          ((AccountNameAvailabilityValidator) (this.field_w.getFieldValidator(0))).invalidateCheckedName(-104);
          return;
        }
        boolean discarded$0 = this.canSubmitDisplayName(-43);
        ((AccountNameAvailabilityValidator) (this.field_w.getFieldValidator(0))).invalidateCheckedName(-104);
    }

    private final void submitDisplayName(byte param0) {
        if (!this.canSubmitDisplayName(25)) {
          return;
        }
        int var2 = 9 % ((param0 + 69) / 49);
        GameCanvas.submitLoginDisplayName(true, this.field_w.field_f);
    }

    private final int addLabeledFieldWithValidationMessage(String param0, int param1, int param2, UiWidget param3, int param4, String param5, int param6) {
        String stackIn_5_2 = null;
        String stackIn_8_2 = null;
        String stackIn_11_2 = null;
        try {
          LabeledWidgetContainer var10 = new LabeledWidgetContainer(20, param2, 120 + param6, 25, param3, false, 120, 3, DialogFontAndRenderState.field_b, 16777215, param0);
          this.addChild(var10, param1 - 125);
          ValidationStatusWidget var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param3)).getFieldValidator(0), param5, param1, param2 + var10.field_n, 25 + param6, param4);
          var9.field_o = (WidgetEventListener) (this);
          this.addChild(var9, 1);
          int stackIn_1_0 = var9.field_n + var10.field_n;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var8 = decompiledCaughtException;
          RuntimeException stackIn_4_0 = var8;
          StringBuilder stackIn_4_1 = new StringBuilder().append("ep.AA(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          StringBuilder stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          StringBuilder stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param6).append(')').toString());
        }
    }

    private final boolean isFieldValid(int param0, FieldValidatorProvider param1) {
        String stackIn_11_2 = null;
        try {
          FieldValidator var3 = param1.getFieldValidator(param0);
          if (var3 == null) {
            return true;
          }
          AccountValidationOutcome var4 = var3.getValidationStatus(true);
          boolean stackIn_7_0 = (var4 == OpenGlVolumeTextureData.field_a);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3_ref = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var3_ref;
          StringBuilder stackIn_10_1 = new StringBuilder().append("ep.HA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void showLoginForDisplayNameSelection(boolean param0, int param1) {
        if (param1 != 0) {
          return;
        }
        DraggableWidgetContainer.showLoginDialogWithoutPreset(param0, true, false);
    }

    final boolean handleKey(int param0, int param1, char param2, UiWidget param3) {
        String stackIn_16_2 = null;
        try {
          if (super.handleKey(108, param1, param2, param3)) {
            return true;
          }
          if (param1 == 98) {
            boolean stackIn_7_0 = this.focusPreviousChild(param3, -72);
            return stackIn_7_0;
          }
          int var5_int = 42 / ((param0 + 53) / 33);
          if (param1 != 99) {
            return false;
          }
          boolean stackIn_10_0 = this.focusNextChild(80, param3);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_15_0 = var5;
          StringBuilder stackIn_15_1 = new StringBuilder().append("ep.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_x = null;
        field_u = null;
        int var1 = -64 / ((param0 - 42) / 44);
        field_z = null;
    }

    final void updatePointer(byte param0, UiWidget param1, int param2, int param3) {
        try {
          if (param0 <= 13) {
            this.field_y = (InteractiveWidget) null;
          }
          super.updatePointer((byte) 103, param1, param2, param3);
          this.field_v.field_u = this.canSubmitDisplayName(25);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ep.S(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    public final void onNameSuggestionSelected(String param0, int param1) {
        String stackIn_6_2 = null;
        try {
          ValidatedTextField var3 = this.field_w;
          String var4 = param0;
          ((EditableTextField) ((Object) var3)).setText(-20975, var4, false);
          if (param1 == 10000536) {
            return;
          }
          boolean discarded$1 = this.canSubmitDisplayName(50);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3_ref = decompiledCaughtException;
          RuntimeException stackIn_5_0 = var3_ref;
          StringBuilder stackIn_5_1 = new StringBuilder().append("ep.W(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(')').toString());
        }
    }

    private final boolean canSubmitDisplayName(int param0) {
        if (param0 != 25) {
          field_z = (IntrusiveDeque) null;
          if (this.isFieldValid(0, (FieldValidatorProvider) (this.field_w))) {
            return true;
          }
          return false;
        }
        if (this.isFieldValid(0, (FieldValidatorProvider) (this.field_w))) {
          return true;
        }
        return false;
    }

    public final void onWidgetActivated(int param0, InteractiveWidget param1, int param2, int param3, byte param4) {
        try {
          if (param1 == this.field_y) {
            OpenGlBuffer.showEmptyLoginPanel(4754);
          } else if (this.field_v == param1) {
            this.submitDisplayName((byte) -128);
          }
          int var6_int = 96 % ((param4 + 27) / 61);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ep.DA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    static {
        field_u = new int[8192];
        field_z = new IntrusiveDeque();
    }
}
