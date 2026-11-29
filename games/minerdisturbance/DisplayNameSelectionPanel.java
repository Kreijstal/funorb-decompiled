/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayNameSelectionPanel extends DequeWidgetContainer implements NameSuggestionListener, WidgetActivationListener {
    private InteractiveWidget field_J;
    private InteractiveWidget field_P;
    NameSuggestionsPanel field_K;
    private ValidatedTextField field_N;
    static ClientConnectionState field_M;
    static DialogTransitionStage field_O;
    static String field_L;
    static String field_I;

    final static boolean containsNameOrReverseWithoutUnderscores(String param0, String param1, int param2) {
        String var3 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          if (param2 != 14965) {
            field_L = (String) null;
          }
          param0 = ValidatedTextField.replaceCharacter('_', (byte) 75, param0, "");
          var3 = PlaceIronOreEditorTool.reverseString(param0, 0);
          stackIn_7_0 = (param1.indexOf(param0) != -1) || (param1.indexOf(var3) != -1);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("lm.J(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(')').toString());
        }
    }

    final static String getCurrentLoginIdentifier(int param0) {
        if (ProxySocketConnector.field_l == AwtRasterBuffer.field_e) {
          return MineMusicAndScoreState.field_b;
        }
        if (!PcmResampler.field_f.isComplete(0)) {
          return PcmResampler.field_f.getRequestedEmail(false);
        }
        int var1 = 104 % ((param0 - 25) / 54);
        if (AwtRasterBuffer.field_e == AccountRequestState.field_h) {
          return PcmResampler.field_f.getRequestedEmail(false);
        }
        return ViewportSizingController.field_a;
    }

    public final void onNameSuggestionsRefreshRequested(byte param0) {
        ((AccountNameAvailabilityValidator) (this.field_N.getFieldValidator(35))).invalidateCheckedName((byte) -82);
        if (param0 != 47) {
          String var3 = (String) null;
          DisplayNameSelectionPanel.containsNameOrReverseWithoutUnderscores((String) null, (String) null, -67);
        }
    }

    public final void onNameSuggestionSelected(String param0, int param1) {
        ValidatedTextField var3 = null;
        String var4 = null;
        try {
          var3 = this.field_N;
          var4 = param0;
          ((EditableTextField) ((Object) var3)).setText(false, false, var4);
          int var5 = 105 % ((param1 - 22) / 62);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "lm.M(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final boolean handleKey(char param0, UiWidget param1, byte param2, int param3) {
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
            stackIn_6_0 = this.focusPreviousChild(param1, param2 ^ -79);
            return stackIn_6_0;
          }
          if (param3 != 99) {
            return false;
          }
          stackIn_9_0 = this.focusNextChild(param1, (byte) 12);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("lm.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        if (param0 > -85) {
          return;
        }
        field_L = null;
        field_O = null;
        field_M = null;
        field_I = null;
    }

    final static String[] readCsvRow(PacketBuffer param0, byte param1) {
        int var4 = 0;
        IntrusiveDeque var2 = null;
        RuntimeException var2_ref = null;
        int var3_int = 0;
        String[] var3 = null;
        int var5 = 0;
        String[] stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = MinerDisturbance.field_ab;
        try {
          var2 = new IntrusiveDeque();
          while (param0.payload.length > param0.position) {
            var3_int = SavedDataReadRequest.readDelimitedField(param0, var2, -113);
            if (!MarkerSlider.matchesDelimiterAtBufferedPosition(var3_int, SocketArchiveNetworkClient.field_q, param0, (byte) -87)) {
              continue;
            }
            param0.position = param0.position + (SocketArchiveNetworkClient.field_q.length - 1);
            break;
          }
          var3 = new String[var2.size((byte) -121)];
          for (var4 = 0; var3.length > var4; var4++) {
            var3[var4] = ((DelimitedTextField) (var2.removeFirst(63854))).field_n;
          }
          if (param1 != -101) {
            DisplayNameSelectionPanel.clearDeclaredStaticReferences((byte) -38);
          }
          stackIn_11_0 = var3;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_14_0 = var2_ref;
          stackIn_14_1 = new StringBuilder().append("lm.U(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void onWidgetActivated(int param0, byte param1, InteractiveWidget param2, int param3, int param4) {
        int discarded$1 = 0;
        UiWidget var7 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          if (param1 != 6) {
            var7 = (UiWidget) null;
            discarded$1 = this.addLabeledFieldWithDefaultValidationMessage(false, (String) null, -122, (String) null, -18, (UiWidget) null);
          }
          if (this.field_J != param2) {
            if (this.field_P == param2) {
              this.submitDisplayName((byte) -93);
            }
          } else {
            MarkerSliderRenderer.resetLoginPanelText((byte) 107);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_9_0 = var6;
          stackIn_9_1 = new StringBuilder().append("lm.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public DisplayNameSelectionPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_N = new ValidatedTextField("", (WidgetEventListener) null, 12);
        DefaultTextWidgetRenderer var1 = new DefaultTextWidgetRenderer(AchievementSubmission.field_q, 0, 0, 0, 0, 16777215, -1, 3, 0, FinishEditingAction.field_d.field_I, -1, 2147483647, true);
        UiWidget var2 = new UiWidget(BufferedRandomAccessFile.field_l, var1, (WidgetEventListener) null);
        this.field_P = new InteractiveWidget(AccountStatusText.field_c, (WidgetEventListener) null);
        this.field_J = new InteractiveWidget(LoadingTextAndAccountLabels.field_b, (WidgetEventListener) null);
        this.field_N.field_n = ImageProducerRasterBuffer.field_l;
        this.field_N.setFieldValidator(new AccountNameAvailabilityValidator(this.field_N), 1048576);
        this.field_P.field_E = false;
        this.field_P.field_A = (WidgetRenderer) ((Object) new TintedButtonRenderer());
        this.field_J.field_A = (WidgetRenderer) ((Object) new UnderlinedLinkRenderer());
        this.field_N.field_A = (WidgetRenderer) ((Object) new GradientBorderTextRenderer(10000536));
        int var3 = 20;
        int var4 = 4;
        int var5 = 200;
        var2.setBounds(50, -73, 20, 270, var3);
        var3 += 50;
        this.addChild(-1, var2);
        var3 = var3 + (5 + this.addLabeledFieldWithDefaultValidationMessage(false, PcmResampler.field_c, var3, SpriteState.field_w, 170, this.field_N));
        this.field_P.setBounds(40, -39, 496 - var5 >> 1, var5, var3);
        this.field_J.setBounds(40, -54, var4 + 3, 60, var3 + 15);
        this.field_J.field_y = (WidgetEventListener) (this);
        this.field_P.field_y = (WidgetEventListener) (this);
        this.addChild(-1, this.field_P);
        this.addChild(-1, this.field_J);
        this.field_K = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_K.setBounds(150, -44, this.field_N.field_v + this.field_N.field_u + 60, -this.field_N.field_v + (this.field_v - this.field_N.field_u - 60), 20);
        this.addChild(-1, this.field_K);
        this.setBounds(55 + (var3 + var4), -101, 0, 496, 0);
    }

    private final void submitDisplayName(byte param0) {
        if (this.canSubmitDisplayName((byte) -68)) {
          int var2 = 51 / ((-18 - param0) / 62);
          NodeHashTableIterator.beginLoginWithRetainedText(-126, this.field_N.field_s);
          return;
        }
    }

    private final int addLabeledFieldWithValidationMessage(int param0, UiWidget param1, String param2, boolean param3, int param4, String param5, int param6) {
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
          var10 = new LabeledWidgetContainer(20, param0, 120 + param6, 25, param1, param3, 120, 3, FinishEditingAction.field_d, 16777215, param5);
          this.addChild(-1, var10);
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param1)).getFieldValidator(35), param2, 126, var10.field_q + param0, param6 + 25, param4);
          var9.field_y = (WidgetEventListener) (this);
          this.addChild(-1, var9);
          stackIn_1_0 = var9.field_q + var10.field_q;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_4_0 = var8;
          stackIn_4_1 = new StringBuilder().append("lm.T(").append(param0).append(',');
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
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param6).append(')').toString());
        }
    }

    private final int addLabeledFieldWithDefaultValidationMessage(boolean param0, String param1, int param2, String param3, int param4, UiWidget param5) {
        RuntimeException var7 = null;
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
          if (!param0) {
            stackIn_4_0 = this.addLabeledFieldWithValidationMessage(param2, param5, param3, false, 35, param1, param4);
            return stackIn_4_0;
          }
          stackIn_2_0 = 85;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_7_0 = var7;
          stackIn_7_1 = new StringBuilder().append("lm.R(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    private final boolean canSubmitDisplayName(byte param0) {
        if (param0 >= -13) {
          PacketBuffer var3 = (PacketBuffer) null;
          DisplayNameSelectionPanel.readCsvRow((PacketBuffer) null, (byte) 25);
          if (this.isFieldValid(124, (FieldValidatorProvider) (this.field_N))) {
            return true;
          }
          return false;
        }
        if (this.isFieldValid(124, (FieldValidatorProvider) (this.field_N))) {
          return true;
        }
        return false;
    }

    private final boolean isFieldValid(int param0, FieldValidatorProvider param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        MineHintAndSpriteState var4 = null;
        boolean stackIn_8_0 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = param1.getFieldValidator(35);
          if (var3 == null) {
            return true;
          }
          var4 = var3.getValidationStatus(24595);
          if (param0 < 25) {
            field_M = (ClientConnectionState) null;
          }
          stackIn_8_0 = (var4 == BeveledFrameFactory.field_a);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("lm.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final void updatePointer(int param0, int param1, byte param2, UiWidget param3) {
        try {
          super.updatePointer(param0, param1, (byte) 103, param3);
          this.field_P.field_E = this.canSubmitDisplayName((byte) -14);
          if (param2 < 49) {
            field_M = (ClientConnectionState) null;
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "lm.V(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static void updateMineHotspotTooltip(int param0, int param1) {
        int stackIn_110_0 = 0;
        int var2;
        int var3;
        int var2Lifetime1;
        int var2Lifetime2;
        var3 = MinerDisturbance.field_ab;
        if (param1 != 98) {
          return;
        }
        WeightedLruCache.field_e = WeightedLruCache.field_e + 1;
        if (DropTargetWidgetContainer.field_K == param0) {
          DropTargetWidgetContainer.field_K = param0;
          if (!ClientStartupState.field_d &&
            CipherPacketBuffer.field_w > WeightedLruCache.field_e &&
            EmailFormatValidator.field_i) {
            WeightedLruCache.field_e = 0;
            GamePacketInput.field_c = RasterTargetSnapshot.field_w;
            GuestPlayConfirmationForm.field_P = NodeHashTableIterator.field_e;
          }
          if (ClientStartupState.field_d) {
            if (WeightedLruCache.field_e != DropTargetWidgetContainer.field_M) {
              return;
            }
            WeightedLruCache.field_e = 0;
            ClientStartupState.field_d = false;
          }
          return;
        }
        if (ClientStartupState.field_d) {
          var2 = 0;
          if (-1 == param0) {
            WeightedLruCache.field_e = 0;
          } else {
            if (!ClientStartupState.field_d &&
              var2 == 0) {
              WeightedLruCache.field_e = 0;
            } else {
              WeightedLruCache.field_e = CipherPacketBuffer.field_w;
            }
          }
          GamePacketInput.field_c = RasterTargetSnapshot.field_w;
          GuestPlayConfirmationForm.field_P = NodeHashTableIterator.field_e;
          if (param0 != -1) {
            ClientStartupState.field_d = false;
          } else {
            if (var2 != 0) {
              ClientStartupState.field_d = true;
            }
          }
          DropTargetWidgetContainer.field_K = param0;
          if (!ClientStartupState.field_d &&
            CipherPacketBuffer.field_w > WeightedLruCache.field_e &&
            EmailFormatValidator.field_i) {
            WeightedLruCache.field_e = 0;
            GamePacketInput.field_c = RasterTargetSnapshot.field_w;
            GuestPlayConfirmationForm.field_P = NodeHashTableIterator.field_e;
          }
          if (ClientStartupState.field_d &&
            WeightedLruCache.field_e == DropTargetWidgetContainer.field_M) {
            WeightedLruCache.field_e = 0;
            ClientStartupState.field_d = false;
          }
          return;
        }
        if (WeightedLruCache.field_e < CipherPacketBuffer.field_w) {
          var2Lifetime1 = 0;
          if (-1 == param0) {
            WeightedLruCache.field_e = 0;
          } else {
            if (!ClientStartupState.field_d &&
              var2Lifetime1 == 0) {
              WeightedLruCache.field_e = 0;
            } else {
              WeightedLruCache.field_e = CipherPacketBuffer.field_w;
            }
          }
          GamePacketInput.field_c = RasterTargetSnapshot.field_w;
          GuestPlayConfirmationForm.field_P = NodeHashTableIterator.field_e;
          if (param0 != -1) {
            ClientStartupState.field_d = false;
          } else {
            if (var2Lifetime1 != 0) {
              ClientStartupState.field_d = true;
            }
          }
          DropTargetWidgetContainer.field_K = param0;
          if (!ClientStartupState.field_d &&
            CipherPacketBuffer.field_w > WeightedLruCache.field_e &&
            EmailFormatValidator.field_i) {
            WeightedLruCache.field_e = 0;
            GamePacketInput.field_c = RasterTargetSnapshot.field_w;
            GuestPlayConfirmationForm.field_P = NodeHashTableIterator.field_e;
          }
          if (ClientStartupState.field_d &&
            WeightedLruCache.field_e == DropTargetWidgetContainer.field_M) {
            WeightedLruCache.field_e = 0;
            ClientStartupState.field_d = false;
          }
          return;
        }
        stackIn_110_0 = (CipherPacketBuffer.field_w + ValidationStatusIcon.field_K <= WeightedLruCache.field_e) ? 0 : 1;
        var2Lifetime2 = stackIn_110_0;
        if (-1 == param0) {
          WeightedLruCache.field_e = 0;
        } else {
          if (!ClientStartupState.field_d &&
            var2Lifetime2 == 0) {
            WeightedLruCache.field_e = 0;
            GamePacketInput.field_c = RasterTargetSnapshot.field_w;
            GuestPlayConfirmationForm.field_P = NodeHashTableIterator.field_e;
            if (param0 != -1) {
              ClientStartupState.field_d = false;
            } else {
            }
            DropTargetWidgetContainer.field_K = param0;
            if (!ClientStartupState.field_d &&
              CipherPacketBuffer.field_w > WeightedLruCache.field_e &&
              EmailFormatValidator.field_i) {
              WeightedLruCache.field_e = 0;
              GamePacketInput.field_c = RasterTargetSnapshot.field_w;
              GuestPlayConfirmationForm.field_P = NodeHashTableIterator.field_e;
            }
            if (ClientStartupState.field_d &&
              WeightedLruCache.field_e == DropTargetWidgetContainer.field_M) {
              WeightedLruCache.field_e = 0;
              ClientStartupState.field_d = false;
            }
            return;
          }
          WeightedLruCache.field_e = CipherPacketBuffer.field_w;
        }
        GamePacketInput.field_c = RasterTargetSnapshot.field_w;
        GuestPlayConfirmationForm.field_P = NodeHashTableIterator.field_e;
        if (param0 != -1) {
          ClientStartupState.field_d = false;
        } else {
          if (var2Lifetime2 != 0) {
            ClientStartupState.field_d = true;
          }
        }
        DropTargetWidgetContainer.field_K = param0;
        if (!ClientStartupState.field_d &&
          CipherPacketBuffer.field_w > WeightedLruCache.field_e &&
          EmailFormatValidator.field_i) {
          WeightedLruCache.field_e = 0;
          GamePacketInput.field_c = RasterTargetSnapshot.field_w;
          GuestPlayConfirmationForm.field_P = NodeHashTableIterator.field_e;
        }
        if (!ClientStartupState.field_d) {
          return;
        }
        if (WeightedLruCache.field_e != DropTargetWidgetContainer.field_M) {
          return;
        }
        WeightedLruCache.field_e = 0;
        ClientStartupState.field_d = false;
        return;
    }

    static {
        field_M = new ClientConnectionState();
        field_O = new DialogTransitionStage();
        field_I = "Fed up of slip-sliding around? Grab these designer crampons and put the latest footwear craze to a practical use! You'll grip the ice as if it were rock.";
    }
}
