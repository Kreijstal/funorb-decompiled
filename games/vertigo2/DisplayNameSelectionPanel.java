/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayNameSelectionPanel extends WidgetContainer implements NameSuggestionListener, WidgetActivationListener {
    private ValidatedTextField field_H;
    static int field_P;
    static UiPanel field_G;
    static SavedLoginMethod field_N;
    static int[] field_O;
    private InteractiveWidget field_L;
    private InteractiveWidget field_M;
    NameSuggestionsPanel field_K;
    static Sprite[] field_I;
    static java.awt.Canvas field_F;

    public final void onNameSuggestionsRefreshRequested(int param0) {
        if (param0 == -4384) {
          ((AccountNameAvailabilityValidator) (this.field_H.getFieldValidator((byte) -5))).invalidateCheckedName(-1);
          return;
        }
        field_F = (java.awt.Canvas) null;
        ((AccountNameAvailabilityValidator) (this.field_H.getFieldValidator((byte) -5))).invalidateCheckedName(-1);
    }

    private final void submitDisplayName(int param0) {
        if (param0 >= -92) {
          DisplayNameSelectionPanel.initializeGameViewPanels(false);
          if (!this.canSubmitDisplayName(-76)) {
            return;
          }
          ArchiveSourceManager.beginLoginWithServerToken(this.field_H.text, (byte) -70);
          return;
        }
        if (!this.canSubmitDisplayName(-76)) {
          return;
        }
        ArchiveSourceManager.beginLoginWithServerToken(this.field_H.text, (byte) -70);
    }

    final static void initializeGameViewPanels(boolean param0) {
        MouseWheelInput.field_k = new UiPanel(0L, (UiPanel) null);
        if (MidiPcmStream.field_S) {
          MouseWheelInput.field_k.addChildWidget(LoginFlowResources.field_c, 121);
        }
        MouseWheelInput.field_k.addChildWidget(BufferedRandomAccessFile.field_j, 118);
        if (!param0) {
          ShapeDrawingTextureFilter.field_D = new LobbyTabLayout(SpriteState.field_A, MouseWheelInput.field_k);
          LobbyLayoutAndPacketState.field_h = new UiPanel(0L, (UiPanel) null);
          LobbyLayoutAndPacketState.field_h.addChildWidget(ShapeDrawingTextureFilter.field_D.field_b, 123);
          LobbyLayoutAndPacketState.field_h.addChildWidget(DirectByteStorage.field_j, 123);
          PcmOutputWorker.layoutLobbyAndGamePanels(98);
          return;
        }
    }

    public static void clearDisplayNamePanelResources(byte param0) {
        field_G = null;
        if (param0 < -106) {
          field_O = null;
          field_N = null;
          field_I = null;
          field_F = null;
          return;
        }
        DisplayNameSelectionPanel.passesStartupReadinessCheck(36);
        field_O = null;
        field_N = null;
        field_I = null;
        field_F = null;
    }

    private final boolean canSubmitDisplayName(int param0) {
        if (!this.isFieldValid(this.field_H, true)) {
          return false;
        }
        int var2 = -24 / ((param0 + 7) / 56);
        return true;
    }

    final void updatePointer(byte param0, int param1, int param2, UiWidget param3) {
        try {
          if (param0 < 6) {
            InteractiveWidget var6 = (InteractiveWidget) null;
            this.onWidgetActivated(-59, (InteractiveWidget) null, (byte) -25, -54, -33);
          }
          super.updatePointer((byte) 122, param1, param2, param3);
          this.field_L.field_F = this.canSubmitDisplayName(-94);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ne.E(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    private final int addLabeledFieldWithValidationMessage(int param0, int param1, String param2, int param3, int param4, String param5, UiWidget param6) {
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
          var10 = new LabeledWidgetContainer(20, param0, 120 + param1, 25, param6, false, 120, 3, WeightedCacheEntry.field_x, 16777215, param2);
          this.addChild((byte) -78, var10);
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param6)).getFieldValidator((byte) -5), param5, 126, param0 + var10.height, param1 - param3, param4);
          var9.field_v = (WidgetEventListener) (this);
          this.addChild((byte) 104, var9);
          stackIn_1_0 = var10.height + var9.height;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_4_0 = var8;
          stackIn_4_1 = new StringBuilder().append("ne.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param6 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public final void onWidgetActivated(int param0, InteractiveWidget param1, byte param2, int param3, int param4) {
        RuntimeException runtimeException = null;
        int var6_int = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == this.field_M) {
            ModalDialogHost.openBlankLoginForm((byte) -1);
          } else {
            if (param1 == this.field_L) {
              this.submitDisplayName(-95);
            }
          }
          var6_int = -68 / ((param2 + 63) / 51);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_8_0 = runtimeException;
          stackIn_8_1 = new StringBuilder().append("ne.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final int addLabeledFieldWithDefaultValidationMessage(String param0, String param1, UiWidget param2, int param3, int param4, boolean param5) {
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
          if (param5) {
            field_O = (int[]) null;
          }
          stackIn_3_0 = this.addLabeledFieldWithValidationMessage(param4, param3, param0, -25, 35, param1, param2);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("ne.H(");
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
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    public final void onNameSuggestionSelected(String param0, int param1) {
        ValidatedTextField var3 = null;
        boolean discarded$0 = false;
        String var4 = null;
        try {
          var3 = this.field_H;
          if (param1 != 4944) {
            discarded$0 = this.canSubmitDisplayName(-123);
          }
          var4 = param0;
          ((EditableTextField) ((Object) var3)).setText(var4, -86, false);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ne.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public DisplayNameSelectionPanel() {
        super(0, 0, 496, 0, (WidgetListener) null);
        this.field_H = new ValidatedTextField("", (WidgetEventListener) null, 12);
        DefaultTextWidgetRenderer var1 = new DefaultTextWidgetRenderer(LevelSelectionList.field_N, 0, 0, 0, 0, 16777215, -1, 3, 0, WeightedCacheEntry.field_x.field_z, -1, 2147483647, true);
        UiWidget var2 = new UiWidget(CachedNoisePermutation.field_v, var1, (WidgetEventListener) null);
        this.field_L = new InteractiveWidget(LinearRemapTextureFilter.field_y, (WidgetEventListener) null);
        this.field_M = new InteractiveWidget(NineSliceFrame.field_c, (WidgetEventListener) null);
        this.field_H.field_q = BlastDebrisBatch.field_d;
        this.field_H.setFieldValidator(true, new AccountNameAvailabilityValidator(this.field_H));
        this.field_L.field_F = false;
        this.field_L.listener = (WidgetListener) ((Object) new ThreeSliceButtonStyle());
        this.field_M.listener = (WidgetListener) ((Object) new UnderlinedLinkStyle());
        this.field_H.listener = (WidgetListener) ((Object) new TextFieldStyle(10000536));
        int var3 = 20;
        int var4 = 4;
        int var5 = 200;
        var2.setBounds(false, 20, var3, 50, 270);
        var3 += 50;
        this.addChild((byte) -117, var2);
        var3 = var3 + (this.addLabeledFieldWithDefaultValidationMessage(GameShell.field_q, LevelTile.field_m, this.field_H, 170, var3, false) + 5);
        this.field_L.setBounds(false, -var5 + 496 >> 1, var3, 40, var5);
        this.field_M.setBounds(false, 3 + var4, var3 + 15, 40, 60);
        this.field_M.field_v = (WidgetEventListener) (this);
        this.field_L.field_v = (WidgetEventListener) (this);
        this.addChild((byte) -31, this.field_L);
        this.addChild((byte) -71, this.field_M);
        this.field_K = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_K.setBounds(false, this.field_H.x + (this.field_H.width + 60), 20, 150, -60 + this.width - this.field_H.x - this.field_H.width);
        this.addChild((byte) 125, this.field_K);
        this.setBounds(false, 0, 0, var3 + 55 + var4, 496);
    }

    final boolean handleKey(char param0, int param1, int param2, UiWidget param3) {
        int discarded$1 = 0;
        RuntimeException var5 = null;
        UiWidget var6 = null;
        boolean stackIn_8_0 = false;
        boolean stackIn_11_0 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 13) {
            var6 = (UiWidget) null;
            discarded$1 = this.addLabeledFieldWithDefaultValidationMessage((String) null, (String) null, (UiWidget) null, -104, -105, false);
          }
          if (super.handleKey(param0, param1 + 0, param2, param3)) {
            return true;
          }
          if (param2 == 98) {
            stackIn_8_0 = this.focusPreviousChild(32345, param3);
            return stackIn_8_0;
          }
          if (param2 != 99) {
            return false;
          }
          stackIn_11_0 = this.focusNextChild((byte) -98, param3);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("ne.M(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    private final boolean isFieldValid(FieldValidatorProvider param0, boolean param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        BirthDateValidationStatus var4 = null;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = param0.getFieldValidator((byte) -5);
          if (var3 == null) {
            return true;
          }
          var4 = var3.getValidationStatus(-23996);
          if (param1) {
            stackIn_9_0 = (GuestPlayConfirmationForm.field_G == var4);
            return stackIn_9_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("ne.J(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean passesStartupReadinessCheck(int param0) {
        if (param0 != 0) {
          return true;
        }
        return true;
    }

    static {
        field_O = new int[8192];
        field_N = new SavedLoginMethod("");
    }
}
