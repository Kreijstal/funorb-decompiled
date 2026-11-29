/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayNameSelectionPanel extends DequeWidgetContainer implements NameSuggestionListener, ButtonListener {
    static int field_D;
    static String[] field_J;
    private ButtonWidget field_H;
    private ValidatedTextField field_K;
    static String field_G;
    static BitmapFont font;
    NameSuggestionsPanel field_I;
    private ButtonWidget field_F;

    final void updatePointer(int param0, int param1, byte param2, UiWidget param3) {
        try {
          super.updatePointer(param0, param1, param2, param3);
          this.field_F.field_B = this.canSubmitDisplayName(19);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "bk.EA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    private final int addLabeledFieldWithValidationMessage(int param0, int param1, int param2, UiWidget param3, int param4, String param5, String param6) {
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
          var10 = new LabeledWidgetContainer(20, param2, param1 + 120, 25, param3, false, 120, 3, RankingResponseHandler.field_c, 16777215, param6);
          this.addChild(false, var10);
          if (param4 != 19753) {
            DisplayNameSelectionPanel.readLocalDisplayNamePacket(-14);
          }
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param3)).getFieldValidator((byte) -100), param5, 126, param2 + var10.field_u, param1 + 25, param0);
          var9.field_l = (WidgetEventListener) (this);
          this.addChild(false, var9);
          stackIn_3_0 = var9.field_u + var10.field_u;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("bk.CA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param6 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public final void onNameSuggestionSelected(boolean param0, String param1) {
        boolean discarded$0 = false;
        ValidatedTextField var3 = null;
        String var4 = null;
        try {
          if (!param0) {
            FieldValidatorProvider var5 = (FieldValidatorProvider) null;
            discarded$0 = this.isFieldValid((FieldValidatorProvider) null, (byte) -89);
          }
          var3 = this.field_K;
          var4 = param1;
          ((EditableTextField) ((Object) var3)).setText(false, var4, -124);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "bk.FA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final void onWidgetActivated(ButtonWidget param0, int param1, int param2, int param3, int param4) {
        RuntimeException var6 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_H != param0) {
            if (param0 == this.field_F) {
              this.submitDisplayName(-62);
            }
          } else {
            ModalDialogHost.restoreLoginForm(param4 ^ -27321);
          }
          if (param4 == -27322) {
            return;
          }
          this.field_K = (ValidatedTextField) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_9_0 = var6;
          stackIn_9_1 = new StringBuilder().append("bk.A(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final boolean canSubmitDisplayName(int param0) {
        int var2 = -4 / ((param0 + 34) / 51);
        if (!this.isFieldValid((FieldValidatorProvider) (this.field_K), (byte) -93)) {
          return false;
        }
        return true;
    }

    public DisplayNameSelectionPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_K = new ValidatedTextField("", (WidgetEventListener) null, 12);
        DefaultTextWidgetRenderer var1 = new DefaultTextWidgetRenderer(InterfaceFontAndSpriteResources.field_a, 0, 0, 0, 0, 16777215, -1, 3, 0, RankingResponseHandler.field_c.field_G, -1, 2147483647, true);
        UiWidget var2 = new UiWidget(CanvasAndMusicOutput.field_a, var1, (WidgetEventListener) null);
        this.field_F = new ButtonWidget(WeightedObjectCache.field_a, (WidgetEventListener) null);
        this.field_H = new ButtonWidget(Cp1252AndAccountSupport.field_a, (WidgetEventListener) null);
        this.field_K.field_n = CommonInterfaceAssets.field_c;
        this.field_K.setFieldValidator(1, new AccountNameAvailabilityValidator(this.field_K));
        this.field_F.field_B = false;
        this.field_F.field_y = (WidgetRenderer) ((Object) new SpriteBackedButtonRenderer());
        this.field_H.field_y = (WidgetRenderer) ((Object) new HyperlinkRenderer());
        this.field_K.field_y = (WidgetRenderer) ((Object) new HighlightedTextWidgetRenderer(10000536));
        int var3 = 20;
        int var4 = 4;
        var2.setBounds(50, -3050, var3, 270, 20);
        int var5 = 200;
        var3 += 50;
        this.addChild(false, var2);
        var3 = var3 + (5 + this.addLabeledFieldWithDefaultValidationMessage(this.field_K, ClientPlatformState.field_a, 170, (byte) -13, var3, KeyCodeAndFontSupport.field_b));
        this.field_F.setBounds(40, -3050, var3, var5, -var5 + 496 >> 1);
        this.field_H.setBounds(40, -3050, var3 + 15, 60, var4 + 3);
        this.field_H.field_l = (WidgetEventListener) (this);
        this.field_F.field_l = (WidgetEventListener) (this);
        this.addChild(false, this.field_F);
        this.addChild(false, this.field_H);
        this.field_I = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_I.setBounds(150, -3050, 20, -60 - this.field_K.field_p + this.field_x - this.field_K.field_x, 60 + (this.field_K.field_p + this.field_K.field_x));
        this.addChild(false, this.field_I);
        this.setBounds(55 + var3 + var4, -3050, 0, 496, 0);
    }

    private final int addLabeledFieldWithDefaultValidationMessage(UiWidget param0, String param1, int param2, byte param3, int param4, String param5) {
        int discarded$1 = 0;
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
          if (param3 != -13) {
            var8 = (String) null;
            discarded$1 = this.addLabeledFieldWithValidationMessage(-122, 46, 116, (UiWidget) null, 107, (String) null, (String) null);
          }
          stackIn_3_0 = this.addLabeledFieldWithValidationMessage(35, param2, param4, param0, 19753, param1, param5);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("bk.LA(");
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
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    private final void submitDisplayName(int param0) {
        if (!this.canSubmitDisplayName(47)) {
          return;
        }
        if (param0 < -12) {
          SpriteBackedWidgetStyle.showLoginWithOptionalExtraText(this.field_K.field_s, 0);
          return;
        }
        field_G = (String) null;
        SpriteBackedWidgetStyle.showLoginWithOptionalExtraText(this.field_K.field_s, 0);
    }

    private final boolean isFieldValid(FieldValidatorProvider param0, byte param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        OverlayAndLoadingStatus var4 = null;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = param0.getFieldValidator((byte) -121);
          if (var3 == null) {
            return true;
          }
          if (param1 > -84) {
            field_J = (String[]) null;
          }
          var4 = var3.getValidationStatus((byte) -8);
          stackIn_9_0 = (var4 == TrackController.field_G);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("bk.KA(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void onNameSuggestionsRefreshRequested(byte param0) {
        ((AccountNameAvailabilityValidator) (this.field_K.getFieldValidator((byte) -97))).invalidateCheckedName(false);
        if (param0 <= 117) {
          UiWidget var3 = (UiWidget) null;
          this.handleKey((byte) -3, 'o', (UiWidget) null, 53);
        }
    }

    final static void readLocalDisplayNamePacket(int param0) {
        IntrusiveDequeCursor.field_a = HyperlinkRenderer.field_a.readString(param0 + param0);
        CharSequence var2 = (CharSequence) ((Object) IntrusiveDequeCursor.field_a);
        HighlightedTextWidgetRenderer.field_p = CanvasInputAndProgressSupport.normalizeAccountName(var2, param0 - 11133);
    }

    final boolean handleKey(byte param0, char param1, UiWidget param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey((byte) -106, param1, param2, param3)) {
            return true;
          }
          var5_int = 101 / ((param0 - 17) / 51);
          if (param3 == 98) {
            stackIn_6_0 = this.focusPreviousChild(param2, -46);
            return stackIn_6_0;
          }
          if (param3 != 99) {
            return false;
          }
          stackIn_9_0 = this.focusNextChild(param2, true);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("bk.GA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        font = null;
        if (param0 >= -71) {
          return;
        }
        field_G = null;
        field_J = null;
    }

    static {
        field_G = "CRC mismatch - unable to get a valid download. Please check any firewall/antivirus/filtering software.";
    }
}
