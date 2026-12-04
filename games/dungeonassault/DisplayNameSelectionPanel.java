/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayNameSelectionPanel extends DequeWidgetContainer implements NameSuggestionListener, WidgetActivationListener {
    static String field_O;
    private InteractiveWidget field_M;
    NameSuggestionsPanel field_P;
    private InteractiveWidget field_N;
    static String field_K;
    private ValidatedTextField field_R;
    static boolean[] field_Q;
    static TutorialMessagePage field_L;

    private final boolean isFieldValid(FieldValidatorProvider param0, int param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        FieldValidationState var4 = null;
        int var5 = 0;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = param0.getFieldValidator(-84);
          if (var3 == null) {
            return true;
          }
          var4 = var3.getValidationStatus((byte) -95);
          var5 = -22 / ((param1 - 35) / 41);
          stackIn_7_0 = (AwtRasterBuffer.field_d == var4);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("gk.R(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void onNameSuggestionsRefreshRequested(int param0) {
        ((AccountNameAvailabilityValidator) (this.field_R.getFieldValidator(-98))).invalidateCheckedName(true);
        if (param0 < 121) {
          this.field_M = (InteractiveWidget) null;
        }
    }

    final static int roundUpPowerOfTwo(int param0, int param1) {
        param1--;
        param1 = param1 | param1 >>> 1;
        param1 = param1 | param1 >>> 2;
        if (param0 == -912121912) {
          param1 = param1 | param1 >>> 4;
          param1 = param1 | param1 >>> 8;
          param1 = param1 | param1 >>> 16;
          return param1 + 1;
        }
        DisplayNameSelectionPanel.clearStaticReferences(false);
        param1 = param1 | param1 >>> 4;
        param1 = param1 | param1 >>> 8;
        param1 = param1 | param1 >>> 16;
        return param1 + 1;
    }

    final void updatePointer(int param0, int param1, UiWidget param2, boolean param3) {
        try {
          super.updatePointer(param0, param1, param2, param3);
          this.field_M.field_B = this.canSubmitDisplayName(124);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "gk.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final boolean handleKey(UiWidget param0, char param1, int param2, byte param3) {
        RuntimeException var5 = null;
        boolean stackIn_8_0 = false;
        boolean stackIn_11_0 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 < 55) {
            DisplayNameSelectionPanel.notifyBrowserOfResize(62, (byte) 25);
          }
          if (super.handleKey(param0, param1, param2, (byte) 98)) {
            return true;
          }
          if (98 == param2) {
            stackIn_8_0 = this.focusPreviousChild(param0, (byte) 71);
            return stackIn_8_0;
          }
          if (param2 != 99) {
            return false;
          }
          stackIn_11_0 = this.focusNextChild((byte) -5, param0);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("gk.W(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static DisplayNameAvailabilityCheck getOrRefreshNameAvailabilityCheck(int param0, String param1) {
        RuntimeException var2 = null;
        DisplayNameAvailabilityCheck stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (LinearSliderRenderer.field_b.hasCompleted(36) &&
            !param1.equals(LinearSliderRenderer.field_b.getCheckedName(-2085))) {
            LinearSliderRenderer.field_b = InsetIconLabelRenderer.createDisplayNameAvailabilityCheck(param1, -8);
          }
          if (param0 >= -88) {
            field_L = (TutorialMessagePage) null;
          }
          stackIn_7_0 = LinearSliderRenderer.field_b;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("gk.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    private final int addLabeledFieldWithDefaultValidationMessage(String param0, int param1, UiWidget param2, String param3, int param4, int param5) {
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
          if (param4 != 21287) {
            DisplayNameSelectionPanel.notifyBrowserOfResize(-63, (byte) 34);
          }
          stackIn_3_0 = this.addLabeledFieldWithValidationMessage(param0, 35, 50, param3, param2, param1, param5);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("gk.G(");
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
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static DungeonTileState readDungeonRoomDefinition(PacketBuffer param0, byte param1) {
        int dupTemp$4 = 0;
        int dupTemp$5 = 0;
        int dupTemp$6 = 0;
        int dupTemp$7 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        DungeonTileState var3 = null;
        int var4 = 0;
        DungeonTileState stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = param0.readUnsignedByte(true);
          var3 = new DungeonTileState(var2_int);
          dupTemp$4 = param0.readUnsignedByte(true);
          var3.field_j = dupTemp$4;
          var3.field_p = dupTemp$4;
          dupTemp$5 = param0.readUnsignedByte(true);
          var3.field_l = dupTemp$5;
          var3.field_g = dupTemp$5;
          dupTemp$6 = param0.readUnsignedByte(true);
          var3.field_s = dupTemp$6;
          var3.field_r = dupTemp$6;
          var4 = 58 / ((66 - param1) / 38);
          dupTemp$7 = param0.readUnsignedByte(true);
          var3.field_o = dupTemp$7;
          var3.field_q = dupTemp$7;
          stackIn_1_0 = var3;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("gk.M(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void onNameSuggestionSelected(byte param0, String param1) {
        ValidatedTextField var3 = null;
        String var4 = null;
        try {
          if (param0 >= -26) {
            this.field_R = (ValidatedTextField) null;
          }
          var3 = this.field_R;
          var4 = param1;
          ((EditableTextField) ((Object) var3)).setText(var4, false, (byte) 74);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "gk.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_L = null;
        if (!param0) {
          field_Q = null;
          field_K = null;
          field_O = null;
          return;
        }
        field_K = (String) null;
        field_Q = null;
        field_K = null;
        field_O = null;
    }

    private final int addLabeledFieldWithValidationMessage(String param0, int param1, int param2, String param3, UiWidget param4, int param5, int param6) {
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
          if (param2 != 50) {
            stackIn_2_0 = -27;
            return stackIn_2_0;
          }
          var10 = new LabeledWidgetContainer(20, param6, param5 + 120, 25, param4, false, 120, 3, MusicPatchNode.field_C, 16777215, param3);
          this.addChild((byte) -61, var10);
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param4)).getFieldValidator(-120), param0, 126, param6 + var10.field_s, 25 + param5, param1);
          var9.field_n = (WidgetEventListener) (this);
          this.addChild((byte) -43, var9);
          stackIn_4_0 = var9.field_s + var10.field_s;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_7_0 = var8;
          stackIn_7_1 = new StringBuilder().append("gk.L(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param4 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    public DisplayNameSelectionPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_R = new ValidatedTextField("", (WidgetEventListener) null, 12);
        DefaultTextWidgetRenderer var1 = new DefaultTextWidgetRenderer(GameRequestBuffers.field_e, 0, 0, 0, 0, 16777215, -1, 3, 0, MusicPatchNode.field_C.field_H, -1, 2147483647, true);
        UiWidget var2 = new UiWidget(PasswordValidator.field_q, var1, (WidgetEventListener) null);
        this.field_M = new InteractiveWidget(DebouncedFieldValidator.field_g, (WidgetEventListener) null);
        this.field_N = new InteractiveWidget(Bzip2State.field_v, (WidgetEventListener) null);
        this.field_R.field_i = ByteStorage.field_d;
        this.field_R.setFieldValidator(new AccountNameAvailabilityValidator(this.field_R), 10508);
        this.field_M.field_B = false;
        this.field_M.field_o = (WidgetRenderer) ((Object) new SkinnedButtonRenderer());
        this.field_N.field_o = (WidgetRenderer) ((Object) new TextLinkRenderer());
        this.field_R.field_o = (WidgetRenderer) ((Object) new TextFieldRenderer(10000536));
        int var3 = 20;
        int var4 = 4;
        int var5 = 200;
        var2.setBounds(0, 270, var3, 20, 50);
        this.addChild((byte) -49, var2);
        var3 += 50;
        var3 = var3 + (5 + this.addLabeledFieldWithDefaultValidationMessage(StateStyledWidget.field_z, 170, this.field_R, WeightedCacheEntry.field_B, 21287, var3));
        this.field_M.setBounds(0, var5, var3, 496 - var5 >> 1, 40);
        this.field_N.setBounds(0, 60, var3 + 15, 3 + var4, 40);
        this.field_N.field_n = (WidgetEventListener) (this);
        this.field_M.field_n = (WidgetEventListener) (this);
        this.addChild((byte) -90, this.field_M);
        this.addChild((byte) -115, this.field_N);
        this.field_P = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_P.setBounds(0, this.field_x - this.field_R.field_q + (-this.field_R.field_x - 60), 20, 60 + this.field_R.field_x + this.field_R.field_q, 150);
        this.addChild((byte) -77, this.field_P);
        this.setBounds(0, 496, 0, 0, 55 + (var3 + var4));
    }

    private final void submitDisplayName(byte param0) {
        if (param0 != -43) {
          return;
        }
        if (!this.canSubmitDisplayName(126)) {
          return;
        }
        DungeonConfirmationDialog.beginLoginWithSelectedDisplayName(-96, this.field_R.field_w);
    }

    final static void drawRaiderBaseStatLabels(int param0, RaiderDefinition param1, int param2, int param3, int param4) {
        try {
          AlphaWidgetContainer.drawStatIconAndValue(param0, DungeonImageButton.field_E, 76, param3, param1.field_m, param4);
          if (param2 < 94) {
            field_L = (TutorialMessagePage) null;
          }
          AlphaWidgetContainer.drawStatIconAndValue(40 + param0, DungeonConstructionBudget.field_b, 66, param3, param1.field_r, param4);
          AlphaWidgetContainer.drawStatIconAndValue(param0, ProxyAuthenticationRequiredException.field_d, 87, param3, param1.field_b, param4 + 18);
          AlphaWidgetContainer.drawStatIconAndValue(param0 + 40, DungeonConfirmationDialog.field_o, 89, param3, param1.field_o, param4 + 18);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "gk.J(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void notifyBrowserOfResize(int param0, byte param1) {
        try {
          try {
            JavaScriptBridge.callWithArguments("resizing", DebouncedFieldValidator.getActiveApplet(true), param1 + 15643, new Object[]{new Integer(param0)});
          } catch (Throwable throwable) {
          }
          if (param1 == 4) {
            return;
          }
          String var3 = (String) null;
          DisplayNameSelectionPanel.getOrRefreshNameAvailabilityCheck(-128, (String) null);
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void onWidgetActivated(InteractiveWidget param0, byte param1, int param2, int param3, int param4) {
        RuntimeException var6 = null;
        UiWidget var7 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 98) {
            var7 = (UiWidget) null;
            this.updatePointer(-18, 59, (UiWidget) null, false);
          }
          if (param0 == this.field_N) {
            HostedAppletResources.showEmptyLoginForm(param1 ^ 4);
            return;
          }
          if (param0 != this.field_M) {
            return;
          }
          this.submitDisplayName((byte) -43);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_10_0 = var6;
          stackIn_10_1 = new StringBuilder().append("gk.FA(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static boolean containsNameOrReverse(String param0, String param1, int param2) {
        String var3 = null;
        boolean stackIn_14_0 = false;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          if (param2 != 16777215) {
            field_O = (String) null;
          }
          var3 = DungeonTraversalAndSoundSupport.reverseText((byte) -122, param0);
          if (-1 != param1.indexOf(param0)) {
            return true;
          }
          if (param1.indexOf(var3) != -1) {
            return true;
          }
          stackIn_14_0 = (param1.startsWith(param0)) || (param1.startsWith(var3)) || (param1.endsWith(param0)) || (param1.endsWith(var3));
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("gk.F(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param2).append(')').toString());
        }
    }

    private final boolean canSubmitDisplayName(int param0) {
        if (!this.isFieldValid(this.field_R, -70)) {
          return false;
        }
        if (param0 <= 123) {
          return false;
        }
        return true;
    }

    static {
        field_O = "Back";
        field_K = "PROFILE";
    }
}
