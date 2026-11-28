/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayNameSelectionPanel extends DequeWidgetContainer implements NameSuggestionListener, WidgetActivationListener {
    static RgbSprite field_F;
    static ProgressDialog field_A;
    private InteractiveWidget field_D;
    NameSuggestionsPanel field_C;
    private InteractiveWidget field_z;
    static double field_L;
    static float field_I;
    static String field_J;
    static ModalDialogHost field_N;
    static int field_M;
    static LogoMesh[] field_G;
    private ValidatedTextField field_E;
    static volatile int field_H;

    final static void releaseKeyboardInput(int param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (GzipDecompressor.field_c == null) {
          if (param0 == 8927) {
            return;
          }
          field_F = (RgbSprite) null;
          return;
        }
        var1 = GzipDecompressor.field_c;
        synchronized (var1) {
          GzipDecompressor.field_c = null;
        }
        if (param0 != 8927) {
          field_F = (RgbSprite) null;
        }
    }

    public final void onNameSuggestionsRefreshRequested(int param0) {
        if (param0 == -3814) {
          ((AccountNameAvailabilityValidator) (this.field_E.getFieldValidator(true))).invalidateCheckedName((byte) -115);
          return;
        }
        field_F = (RgbSprite) null;
        ((AccountNameAvailabilityValidator) (this.field_E.getFieldValidator(true))).invalidateCheckedName((byte) -115);
    }

    private final int addLabeledFieldWithDefaultValidationMessage(int param0, String param1, int param2, String param3, int param4, UiWidget param5) {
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
          var7_int = -116 % ((14 - param0) / 43);
          stackIn_1_0 = this.addLabeledFieldWithValidationMessage(param5, param3, 3019, param2, param4, 35, param1);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_4_0 = var7;
          stackIn_4_1 = new StringBuilder().append("q.N(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_J = null;
        field_N = null;
        if (param0 >= -102) {
          return;
        }
        field_G = null;
        field_A = null;
        field_F = null;
    }

    final static BinaryBitmapFont loadBitmapFontByName(int param0, ResourceArchive param1, String param2, ResourceArchive param3, String param4) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        BinaryBitmapFont stackIn_2_0 = null;
        BinaryBitmapFont stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = param3.getGroupIdByName(param4, false);
          var6 = param3.getFileIdByName(var5_int, param2, 1);
          if (param0 == -1) {
            stackIn_4_0 = EmailLoginCredentials.loadBinaryBitmapFont(39, param3, var5_int, var6, param1);
            return stackIn_4_0;
          }
          stackIn_2_0 = (BinaryBitmapFont) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("q.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param4 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    public final void onNameSuggestionSelected(String param0, byte param1) {
        ValidatedTextField var3 = null;
        String var4 = null;
        if (param1 != 43) {
          return;
        }
        try {
          var3 = this.field_E;
          var4 = param0;
          ((EditableTextField) ((Object) var3)).setText(false, var4, true);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "q.M(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final void submitDisplayName(byte param0) {
        if (this.canSubmitDisplayName(7714)) {
          int var2 = 75 / ((param0 + 14) / 47);
          NanoFrameTimer.submitSelectedDisplayName((byte) -95, this.field_E.field_h);
          return;
        }
    }

    public DisplayNameSelectionPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_E = new ValidatedTextField("", (WidgetEventListener) null, 12);
        DefaultTextWidgetRenderer var1 = new DefaultTextWidgetRenderer(GzipDecompressor.field_d, 0, 0, 0, 0, 16777215, -1, 3, 0, FrameTimer.field_a.field_s, -1, 2147483647, true);
        UiWidget var2 = new UiWidget(SectorCacheStore.field_d, var1, (WidgetEventListener) null);
        this.field_z = new InteractiveWidget(ClientException.field_b, (WidgetEventListener) null);
        this.field_D = new InteractiveWidget(AccountNameFormatter.field_g, (WidgetEventListener) null);
        this.field_E.field_q = AccountServiceResponseHandler.field_e;
        this.field_E.setFieldValidator(new AccountNameAvailabilityValidator(this.field_E), true);
        this.field_z.field_y = false;
        this.field_z.field_j = (WidgetRenderer) ((Object) new SpriteButtonStyle());
        this.field_D.field_j = (WidgetRenderer) ((Object) new LinkTextStyle());
        this.field_E.field_j = (WidgetRenderer) ((Object) new TextFieldStyle(10000536));
        int var3 = 20;
        int var4 = 4;
        int var5 = 200;
        var2.setBounds(50, 80, 270, 20, var3);
        var3 += 50;
        this.addChild(var2, true);
        var3 = var3 + (5 + this.addLabeledFieldWithDefaultValidationMessage(74, Platform.field_i, 170, LeaderboardQueries.field_b, var3, this.field_E));
        this.field_z.setBounds(40, 80, var5, 496 - var5 >> 1, var3);
        this.field_D.setBounds(40, 80, 60, 3 + var4, 15 + var3);
        this.field_D.field_n = (WidgetEventListener) (this);
        this.field_z.field_n = (WidgetEventListener) (this);
        this.addChild(this.field_z, true);
        this.addChild(this.field_D, true);
        this.field_C = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_C.setBounds(150, 80, -60 - this.field_E.field_k + (this.field_k - this.field_E.field_r), this.field_E.field_k + this.field_E.field_r + 60, 20);
        this.addChild(this.field_C, true);
        this.setBounds(var4 + var3 + 55, 80, 496, 0, 0);
    }

    private final boolean isFieldValid(FieldValidatorProvider param0, boolean param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        LoginPacketWriter var4 = null;
        boolean stackIn_8_0 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            field_A = (ProgressDialog) null;
          }
          var3 = param0.getFieldValidator(true);
          if (var3 == null) {
            return true;
          }
          var4 = var3.getValidationStatus((byte) 127);
          stackIn_8_0 = (var4 == LoginScreenData.field_a);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("q.L(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    private final int addLabeledFieldWithValidationMessage(UiWidget param0, String param1, int param2, int param3, int param4, int param5, String param6) {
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
          var10 = new LabeledWidgetContainer(20, param4, 120 + param3, 25, param0, false, 120, 3, FrameTimer.field_a, 16777215, param1);
          this.addChild(var10, true);
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param0)).getFieldValidator(true), param6, 126, param4 + var10.field_m, param3 + 25, param5);
          var9.field_n = (WidgetEventListener) (this);
          if (param2 != 3019) {
            stackIn_2_0 = -93;
            return stackIn_2_0;
          }
          this.addChild(var9, true);
          stackIn_4_0 = var9.field_m + var10.field_m;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_7_0 = var8;
          stackIn_7_1 = new StringBuilder().append("q.K(");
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
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static boolean pollKeyEvent(byte param0) {
        Object var1 = null;
        Throwable var2 = null;
        boolean stackIn_8_0 = false;
        Throwable decompiledCaughtException = null;
        var1 = GzipDecompressor.field_c;
        synchronized (var1) {
          if (StandardContentDialog.field_bb == NineSliceSprite.field_a) {
            return false;
          }
          ArchiveLoadStep.field_f = ModalDialogHost.field_A[NineSliceSprite.field_a];
          ResourceArchive.field_d = CacheSectorScratch.field_b[NineSliceSprite.field_a];
          if (param0 != -15) {
            field_N = (ModalDialogHost) null;
          }
          NineSliceSprite.field_a = 1 + NineSliceSprite.field_a & 127;
          stackIn_8_0 = true;
        }
        return stackIn_8_0;
    }

    public final void onWidgetActivated(byte param0, int param1, int param2, int param3, InteractiveWidget param4) {
        RuntimeException var6 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_D != param4) {
            if (param4 == this.field_z) {
              this.submitDisplayName((byte) -118);
            }
          } else {
            DualLinkNodeHashTable.showBlankLoginPanel(0);
          }
          if (param0 > 6) {
            return;
          }
          field_J = (String) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_10_0 = var6;
          stackIn_10_1 = new StringBuilder().append("q.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    private final boolean canSubmitDisplayName(int param0) {
        if (!this.isFieldValid((FieldValidatorProvider) (this.field_E), false)) {
          return false;
        }
        if (param0 != 7714) {
          field_M = -111;
          return true;
        }
        return true;
    }

    final void updatePointer(int param0, int param1, int param2, UiWidget param3) {
        try {
          super.updatePointer(param0 ^ 0, param1, param2, param3);
          this.field_z.field_y = this.canSubmitDisplayName(7714);
          if (param0 != -1) {
            field_J = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "q.P(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean handleKey(UiWidget param0, char param1, int param2, int param3) {
        RuntimeException var5 = null;
        boolean stackIn_7_0 = false;
        boolean stackIn_11_0 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3 ^ 0)) {
            return true;
          }
          if (param3 != -14565) {
            DisplayNameSelectionPanel.releaseKeyboardInput(8);
          }
          if (98 == param2) {
            stackIn_7_0 = this.focusPreviousChild((byte) -81, param0);
            return stackIn_7_0;
          }
          if (param2 != 99) {
            return false;
          }
          stackIn_11_0 = this.focusNextChild(param0, 19755);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("q.E(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_J = "Invalid password.";
        field_L = Math.atan2(1.0, 0.0);
        field_H = -1;
    }
}
