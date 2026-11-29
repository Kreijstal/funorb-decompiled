/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayNameSelectionPanel extends DequeWidgetContainer implements NameSuggestionListener, WidgetActivationListener {
    static int field_J;
    static IndexedSprite[] field_L;
    private InteractiveWidget field_N;
    private ValidatedTextField field_M;
    static int field_K;
    private InteractiveWidget field_P;
    NameSuggestionsPanel field_O;

    public DisplayNameSelectionPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_M = new ValidatedTextField("", (WidgetEventListener) null, 12);
        DefaultTextWidgetRenderer var1 = new DefaultTextWidgetRenderer(LoginCredentials.field_d, 0, 0, 0, 0, 16777215, -1, 3, 0, DualLinkNode.field_i.field_x, -1, 2147483647, true);
        UiWidget var2 = new UiWidget(ValidationIndicatorPainter.field_c, var1, (WidgetEventListener) null);
        this.field_P = new InteractiveWidget(DebouncedFieldValidator.field_b, (WidgetEventListener) null);
        this.field_N = new InteractiveWidget(EmailValidationError.field_f, (WidgetEventListener) null);
        this.field_M.field_v = ProgressPacketAndFixedPointSupport.field_c;
        this.field_M.setFieldValidator(new AccountNameAvailabilityValidator(this.field_M), (byte) -57);
        this.field_P.field_E = false;
        this.field_P.field_l = (WidgetRenderer) ((Object) new TextButtonPainter());
        this.field_N.field_l = (WidgetRenderer) ((Object) new HyperlinkPainter());
        this.field_M.field_l = (WidgetRenderer) ((Object) new BeveledTextFieldPainter(10000536));
        int var3 = 20;
        int var4 = 4;
        var2.setBounds(var3, 50, 20, 16535, 270);
        int var5 = 200;
        var3 += 50;
        this.addChild(var2, (byte) 119);
        var3 = var3 + (this.addLabeledFieldWithDefaultValidationMessage(737797090, var3, SocketConnector.field_h, 170, this.field_M, TextValidationStatus.field_b) + 5);
        this.field_P.setBounds(var3, 40, 496 - var5 >> 1, 16535, var5);
        this.field_N.setBounds(15 + var3, 40, var4 + 3, 16535, 60);
        this.field_N.field_u = (WidgetEventListener) (this);
        this.field_P.field_u = (WidgetEventListener) (this);
        this.addChild(this.field_P, (byte) 92);
        this.addChild(this.field_N, (byte) 115);
        this.field_O = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_O.setBounds(20, 150, 60 + (this.field_M.field_w + this.field_M.field_o), 16535, -60 + (this.field_w - this.field_M.field_o - this.field_M.field_w));
        this.addChild(this.field_O, (byte) 77);
        this.setBounds(0, var4 + var3 + 55, 0, 16535, 496);
    }

    private final void submitDisplayName(int param0) {
        if (param0 != 10000536) {
          return;
        }
        if (!this.canSubmitDisplayName(737797090)) {
          return;
        }
        DropTargetWidgetContainer.openAccountDialogWithSelectedText(1, this.field_M.field_p);
    }

    final void updatePointer(UiWidget param0, int param1, int param2, byte param3) {
        try {
          super.updatePointer(param0, param1, param2, (byte) -128);
          if (param3 > -127) {
            field_K = 14;
          }
          this.field_P.field_E = this.canSubmitDisplayName(737797090);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ah.I(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void drawStartupLogoMeshes(byte param0) {
        int var15 = 0;
        int var17_int = 0;
        int var18 = 0;
        int var1_int = 0;
        int[] var2 = null;
        int var3 = 0;
        MutableModelMesh var4_ref_ja = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10_int = 0;
        double var10 = 0.0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var16 = 0;
        int var19 = 0;
        int[] var20 = null;
        int[] var21 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        MutableModelMesh var17 = null;
        int var3Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        double var10Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        var19 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (param0 > -89) {
            return;
          }
          ArchiveProvider.field_e = new int[]{0, 0, -8144, 65536, 0, 0, 0, -65536, 0, 0, 0, 65536};
          var1_int = GouraudRasterizer.field_c.length;
          var21 = new int[var1_int];
          var20 = var21;
          var2 = var20;
          for (var3 = 0; var1_int > var3; var3++) {
            var4_ref_ja = GouraudRasterizer.field_c[var3];
            var4_ref_ja.computeMeshBoundsIfNeeded(32767);
            ValidationIndicatorPainter.updateStartupLogoRotation(var3, (byte) 65);
            var5 = var4_ref_ja.field_s + var4_ref_ja.field_I >> 1;
            var6 = var4_ref_ja.field_d + var4_ref_ja.field_N >> 1;
            var7 = var4_ref_ja.field_j + var4_ref_ja.field_C >> 1;
            var8 = ArchiveProvider.field_e[9] >> 2;
            var9 = ArchiveProvider.field_e[10] >> 2;
            var10_int = ArchiveProvider.field_e[11] >> 2;
            var11 = PendingReflectionCheck.field_u[3] * var8 - (-(var9 * PendingReflectionCheck.field_u[4]) - PendingReflectionCheck.field_u[5] * var10_int) >> 14;
            var12 = PendingReflectionCheck.field_u[7] * var9 + (var8 * PendingReflectionCheck.field_u[6] + PendingReflectionCheck.field_u[8] * var10_int) >> 14;
            var13 = PendingReflectionCheck.field_u[11] * var10_int + var9 * PendingReflectionCheck.field_u[10] + PendingReflectionCheck.field_u[9] * var8 >> 14;
            var2[var3] = var13 * var7 + (var6 * var12 + var5 * var11) >> 16;
          }
          var3Lifetime1 = ArchiveProvider.field_e[9] >> 8;
          var4 = ArchiveProvider.field_e[10] >> 8;
          var5Lifetime1 = ArchiveProvider.field_e[11] >> 8;
          var6Lifetime1 = HighscoreTableRequest.field_n << 4;
          var7Lifetime1 = 0;
          var8Lifetime1 = SecondaryNodeDeque.sampleFixedPointSine(-20870, var6Lifetime1) >> 8;
          var9Lifetime1 = LoginCredentials.sampleFixedPointSine(var6Lifetime1, (byte) 74) >> 8;
          if (ParticleTrail.field_c != -1 &&
            ClientPreferencesSupport.field_g != -1) {
            var7Lifetime1 = ParticleTrail.field_c - 320;
            var9Lifetime1 = -128;
            var8Lifetime1 = 240 - ClientPreferencesSupport.field_g;
          }
          var10 = 256.0 / Math.sqrt((double)(var9Lifetime1 * var9Lifetime1 + (var7Lifetime1 * var7Lifetime1 + var8Lifetime1 * var8Lifetime1)));
          var8Lifetime1 = (int)((double)var8Lifetime1 * var10);
          var7Lifetime1 = (int)((double)var7Lifetime1 * var10);
          var9Lifetime1 = (int)((double)var9Lifetime1 * var10);
          var12Lifetime1 = -var3Lifetime1 + var7Lifetime1;
          var13Lifetime1 = var8Lifetime1 - var4;
          var14 = var9Lifetime1 - var5Lifetime1;
          var10Lifetime1 = 256.0 / Math.sqrt((double)(var12Lifetime1 * var12Lifetime1 - (-(var13Lifetime1 * var13Lifetime1) - var14 * var14)));
          var13Lifetime1 = (int)((double)var13Lifetime1 * var10Lifetime1);
          var14 = (int)((double)var14 * var10Lifetime1);
          var12Lifetime1 = (int)((double)var12Lifetime1 * var10Lifetime1);
          for (var15 = 0; var15 < GouraudRasterizer.field_c.length; var15++) {
            var16 = 0;
            for (var17_int = 1; GouraudRasterizer.field_c.length > var17_int; var17_int++) {
              if (var21[var17_int] > var21[var16]) {
                var16 = var17_int;
              }
            }
            var2[var16] = -2147483648;
            var17 = GouraudRasterizer.field_c[var16];
            ValidationIndicatorPainter.updateStartupLogoRotation(var16, (byte) 93);
            for (var18 = 0; var18 < 3; var18++) {
              PendingReflectionCheck.field_u[var18] = PendingReflectionCheck.field_u[var18] + FullscreenFocusCanvas.field_b[var15][var18];
            }
            StartupPresentation.projectMeshAndBucketFaces(true, PendingReflectionCheck.field_u, false, ArchiveProvider.field_e, false, var17, -45);
            EmailLoginCredentials.drawLitMeshFaces(var8Lifetime1, var13Lifetime1, var14, var7Lifetime1, var9Lifetime1, var12Lifetime1, (byte) -81, var17);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1), "ah.F(" + param0 + ')');
        }
    }

    final boolean handleKey(int param0, char param1, UiWidget param2, int param3) {
        RuntimeException var5 = null;
        boolean stackIn_8_0 = false;
        boolean stackIn_12_0 = false;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, 84)) {
            return true;
          }
          if (param3 <= 63) {
            this.field_M = (ValidatedTextField) null;
          }
          if (98 == param0) {
            stackIn_8_0 = this.focusPreviousChild(param2, 65535);
            return stackIn_8_0;
          }
          if (param0 != 99) {
            return false;
          }
          stackIn_12_0 = this.focusNextChild(param2, (byte) 59);
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_15_0 = var5;
          stackIn_15_1 = new StringBuilder().append("ah.BA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(')').toString());
        }
    }

    public final void onNameSuggestionSelected(String param0, int param1) {
        int discarded$1 = 0;
        ValidatedTextField var3 = null;
        String var4 = null;
        String var5 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          var3 = this.field_M;
          var4 = param0;
          ((EditableTextField) ((Object) var3)).setText(false, var4, -19116);
          if (param1 != 0) {
            var5 = (String) null;
            discarded$1 = this.addLabeledFieldWithDefaultValidationMessage(83, 123, (String) null, 44, (UiWidget) null, (String) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_5_0 = var3_ref;
          stackIn_5_1 = new StringBuilder().append("ah.Q(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(')').toString());
        }
    }

    private final boolean isFieldValid(FieldValidatorProvider param0, int param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        TextValidationStatus var4 = null;
        boolean stackIn_8_0 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = param0.getFieldValidator((byte) -121);
          if (var3 == null) {
            return true;
          }
          var4 = var3.getValidationStatus(-12317);
          if (param1 != 11) {
            this.field_O = (NameSuggestionsPanel) null;
          }
          stackIn_8_0 = (ArchiveContainerDecoder.field_e == var4);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("ah.K(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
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
          var10 = new LabeledWidgetContainer(20, param2, 120 + param3, 25, param0, false, 120, 3, DualLinkNode.field_i, 16777215, param6);
          this.addChild(var10, (byte) 35);
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param0)).getFieldValidator((byte) 120), param1, 126, param2 + var10.field_k, 25 + param3, param4);
          var9.field_u = (WidgetEventListener) (this);
          if (param5 != -23940) {
            stackIn_2_0 = -32;
            return stackIn_2_0;
          }
          this.addChild(var9, (byte) 119);
          stackIn_4_0 = var9.field_k + var10.field_k;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_7_0 = var8;
          stackIn_7_1 = new StringBuilder().append("ah.A(");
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
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        if (param0 != -988) {
          field_J = -72;
        }
        field_L = null;
    }

    final static void playPannedSoundEffect(PcmSample param0, int param1, int param2) {
        if (param0 == null) {
          return;
        }
        try {
          PacketBuffer.queueSoundSamplePlayback(-1630758008, PcmSampleStream.createForPlaybackRateWithScaledVolumeAndPan(param0, 100, 96, param1));
          if (param2 != -1321705304) {
            field_L = (IndexedSprite[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ah.L(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public final void onWidgetActivated(int param0, int param1, boolean param2, InteractiveWidget param3, int param4) {
        UiWidget var7 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          if (!param2) {
            var7 = (UiWidget) null;
            this.updatePointer((UiWidget) null, -34, 1, (byte) -96);
          }
          if (param3 != this.field_N) {
            if (param3 == this.field_P) {
              this.submitDisplayName(10000536);
            }
          } else {
            ProgressLoadRequest.resetLoginPanel(-127);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_9_0 = var6;
          stackIn_9_1 = new StringBuilder().append("ah.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param4).append(')').toString());
        }
    }

    public final void onNameSuggestionsRefreshRequested(byte param0) {
        ((AccountNameAvailabilityValidator) (this.field_M.getFieldValidator((byte) -122))).invalidateCheckedName((byte) -27);
        if (param0 > -23) {
          field_K = 126;
        }
    }

    private final int addLabeledFieldWithDefaultValidationMessage(int param0, int param1, String param2, int param3, UiWidget param4, String param5) {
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
          if (param0 != 737797090) {
            this.submitDisplayName(62);
          }
          stackIn_3_0 = this.addLabeledFieldWithValidationMessage(param4, param5, param1, param3, 35, -23940, param2);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("ah.H(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param3).append(',');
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
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    private final boolean canSubmitDisplayName(int param0) {
        if (param0 != 737797090) {
          this.field_M = (ValidatedTextField) null;
        }
        if (this.isFieldValid((FieldValidatorProvider) (this.field_M), 11)) {
          return true;
        }
        return false;
    }

    final static void configureMembershipSlideTiming(byte param0, int param1) {
        if (param0 <= 108) {
          DisplayNameSelectionPanel.resetStaticState(110);
        }
        StrongCacheEntry.field_D = param1 * 400 / 150;
        StrongCacheEntry.field_F = 100 * param1 / 150;
        StrongCacheEntry.field_G = (param1 << 16) / 150;
    }

    static {
    }
}
