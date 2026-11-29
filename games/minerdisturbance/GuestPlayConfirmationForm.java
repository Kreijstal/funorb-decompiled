/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GuestPlayConfirmationForm extends DequeWidgetContainer implements WidgetActivationListener {
    static int field_M;
    static ClientConnectionState field_Q;
    private InteractiveWidget field_I;
    static boolean[] field_O;
    static boolean field_S;
    static volatile int field_J;
    private InteractiveWidget field_N;
    static int field_P;
    static int field_R;
    private InteractiveWidget field_L;
    static int field_K;

    public final void onWidgetActivated(int param0, byte param1, InteractiveWidget param2, int param3, int param4) {
        int var7 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = MinerDisturbance.field_ab;
        try {
          if (param2 != this.field_L) {
            if (param2 == this.field_I) {
              UiWidget.openAccountCreationForm(param1 + 26307);
            } else {
              if (param2 == this.field_N) {
                MineMusicAndScoreState.showProgressDialogAndPostAction((byte) -63);
              }
            }
          } else {
            MarkerSliderRenderer.resetLoginPanelText((byte) -122);
          }
          if (param1 != 6) {
            field_O = (boolean[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_13_0 = var6;
          stackIn_13_1 = new StringBuilder().append("qd.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void drawWidget(byte param0, int param1, int param2, int param3) {
        int var5 = param1 + this.field_u;
        int var6 = param2 + this.field_t;
        FinishEditingAction.field_d.drawParagraph(MineMenuInitialization.field_b, var5 + 20, var6 + 20, -40 + this.field_v, -50 + this.field_q, 16777215, -1, 1, 0, FinishEditingAction.field_d.field_I);
        super.drawWidget(param0, param1, param2, param3);
    }

    public GuestPlayConfirmationForm() {
        super(0, 0, 476, 225, (WidgetRenderer) null);
        this.field_I = new InteractiveWidget(LoadingTextAndAccountLabels.field_a, (WidgetEventListener) null);
        this.field_L = new InteractiveWidget(WeightedLruCache.field_c, (WidgetEventListener) null);
        this.field_N = new InteractiveWidget(ArchiveLoadRequirement.field_a, (WidgetEventListener) null);
        TintedButtonRenderer var1 = new TintedButtonRenderer();
        this.field_I.field_A = (WidgetRenderer) ((Object) var1);
        this.field_L.field_A = (WidgetRenderer) ((Object) var1);
        this.field_N.field_A = (WidgetRenderer) ((Object) var1);
        int var2 = 4;
        int var3 = 326;
        int var4 = var3 - var2 >> 1;
        this.field_L.setBounds(30, -115, -var3 + this.field_v >> 1, var4, -var2 + (-48 + this.field_q));
        this.field_N.setBounds(30, -51, var4 + (this.field_v - var3 >> 1) + var2, var4, -var2 - 48 + this.field_q);
        this.field_I.setBounds(30, -108, this.field_v - var3 >> 1, var3, -(var2 * 2) - 78 + this.field_q);
        this.field_L.field_y = (WidgetEventListener) (this);
        this.field_I.field_y = (WidgetEventListener) (this);
        this.field_I.field_n = AccountTextSupport.field_f;
        this.field_N.field_y = (WidgetEventListener) (this);
        this.field_N.field_n = ClientConnectionSupport.field_c;
        this.addChild(-1, this.field_L);
        this.addChild(-1, this.field_I);
        this.addChild(-1, this.field_N);
    }

    final static void queueAppletPageNavigation(int param0, String param1) {
        try {
          ProxyAuthenticationRequiredException.field_b = param1;
          if (param0 != 5) {
            field_J = -98;
          }
          AlphaWidgetContainer.setAccountDialogAction(12, 3);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "qd.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean handleKey(char param0, UiWidget param1, byte param2, int param3) {
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param3 == 98) {
            stackIn_6_0 = this.focusPreviousChild(param1, 0);
            return stackIn_6_0;
          }
          if (param3 != 99) {
            return false;
          }
          stackIn_10_0 = this.focusNextChild(param1, (byte) 12);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("qd.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void showClientNotice(int param0, boolean param1, int param2) {
        int stackIn_23_0 = 0;
        int stackIn_26_0 = 0;
        String[] stackIn_33_0 = null;
        int stackIn_33_1 = 0;
        String stackIn_34_2 = null;
        String[] stackIn_38_0 = null;
        int stackIn_38_1 = 0;
        int stackIn_38_2 = 0;
        int stackIn_38_3 = 0;
        String stackIn_41_2 = null;
        String stackIn_89_0 = null;
        boolean stackIn_90_1 = false;
        int stackIn_115_0 = 0;
        int stackIn_116_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        String[] var4_ref_String__ = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        String[] var11 = null;
        String var12 = null;
        String var13 = null;
        String[] var4_ref_String__Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var6Lifetime1;
        int var8Lifetime1;
        int var3_intLifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime2;
        int var8Lifetime3;
        int var5Lifetime2Lifetime1;
        int var7Lifetime1Lifetime1;
        var10 = MinerDisturbance.field_ab;
        try {
          CheckboxWidget.field_M = param2;
          MusicPatchNode.field_C = true;
          if (0 == CheckboxWidget.field_M) {
            var3_int = SingleChildWidgetContainer.wrapBalancedText((byte) 106, DialogTransitionStage.field_b, WidgetStyleProperties.field_J, ValidationStatusWidget.field_S, IntrusiveDeque.field_a);
            var4 = 3 + var3_int;
            IsaacRandom.field_m = new int[var4];
            MarkerSlider.field_K = new String[var4];
            for (var5 = 0; var4 > var5; var5++) {
              IsaacRandom.field_m[var5] = -1;
            }
            ResizableModalDialog.field_P = new int[2];
            for (var5 = 0; var5 < var3_int; var5++) {
              MarkerSlider.field_K[var5] = WidgetStyleProperties.field_J[var5];
            }
            MarkerSlider.field_K[-3 + var4] = "";
            MarkerSlider.field_K[var4 - 2] = MeshMaterial.field_b;
            IsaacRandom.field_m[-2 + var4] = 0;
            ResizableModalDialog.field_P[0] = 4;
            MarkerSlider.field_K[-1 + var4] = AccountServiceResult.field_f;
            IsaacRandom.field_m[-1 + var4] = 1;
            ResizableModalDialog.field_P[1] = 5;
          } else if (CheckboxWidget.field_M == 1) {
            var3_int = SingleChildWidgetContainer.wrapBalancedText((byte) 106, DialogTransitionStage.field_b, WidgetStyleProperties.field_J, ValidationStatusWidget.field_S, IntrusiveDeque.field_a);
            var4 = var3_int + 2;
            MarkerSlider.field_K = new String[var4];
            IsaacRandom.field_m = new int[var4];
            for (var5 = 0; var5 < var4; var5++) {
              IsaacRandom.field_m[var5] = -1;
            }
            ResizableModalDialog.field_P = new int[1];
            for (var5 = 0; var5 < var3_int; var5++) {
              MarkerSlider.field_K[var5] = WidgetStyleProperties.field_J[var5];
            }
            MarkerSlider.field_K[var4 - 2] = "";
            MarkerSlider.field_K[var4 - 1] = AccountServiceResult.field_f;
            IsaacRandom.field_m[var4 - 1] = 0;
            ResizableModalDialog.field_P[0] = 5;
          } else if (CheckboxWidget.field_M != 2) {
            if (CheckboxWidget.field_M == 3) {
              if (ClientPlatformState.field_a.privilegedTasksEnabled) {
                var3_int = SingleChildWidgetContainer.wrapBalancedText((byte) 106, DialogTransitionStage.field_b, WidgetStyleProperties.field_J, ValidationStatusWidget.field_S, ShowMinerAndLightAction.field_b);
              } else {
                var3_int = SingleChildWidgetContainer.wrapBalancedText((byte) 106, DialogTransitionStage.field_b, WidgetStyleProperties.field_J, ValidationStatusWidget.field_S, PlaceIceEditorTool.field_d);
              }
              var4 = 2 + var3_int;
              IsaacRandom.field_m = new int[var4];
              MarkerSlider.field_K = new String[var4];
              for (var5 = 0; var4 > var5; var5++) {
                IsaacRandom.field_m[var5] = -1;
              }
              ResizableModalDialog.field_P = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                MarkerSlider.field_K[var5] = WidgetStyleProperties.field_J[var5];
              }
              MarkerSlider.field_K[-2 + var4] = "";
              MarkerSlider.field_K[var4 - 1] = AccountServiceResult.field_f;
              IsaacRandom.field_m[-1 + var4] = 0;
              ResizableModalDialog.field_P[0] = 5;
            } else if (CheckboxWidget.field_M == 4) {
              var3_int = SingleChildWidgetContainer.wrapBalancedText((byte) 106, DialogTransitionStage.field_b, WidgetStyleProperties.field_J, ValidationStatusWidget.field_S, SoundCache.field_f);
              var4 = var3_int + 2;
              IsaacRandom.field_m = new int[var4];
              MarkerSlider.field_K = new String[var4];
              for (var5 = 0; var5 < var4; var5++) {
                IsaacRandom.field_m[var5] = -1;
              }
              ResizableModalDialog.field_P = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                MarkerSlider.field_K[var5] = WidgetStyleProperties.field_J[var5];
              }
              MarkerSlider.field_K[-2 + var4] = "";
              MarkerSlider.field_K[var4 - 1] = AccountServiceResult.field_f;
              IsaacRandom.field_m[var4 - 1] = 0;
              ResizableModalDialog.field_P[0] = 5;
            } else {
              if (CheckboxWidget.field_M != 5) {
                throw new IllegalArgumentException();
              }
              var3_int = SingleChildWidgetContainer.wrapBalancedText((byte) 106, DialogTransitionStage.field_b, WidgetStyleProperties.field_J, ValidationStatusWidget.field_S, Bzip2State.field_F);
              var4 = 3 + var3_int;
              MarkerSlider.field_K = new String[var4];
              IsaacRandom.field_m = new int[var4];
              for (var5 = 0; var4 > var5; var5++) {
                IsaacRandom.field_m[var5] = -1;
              }
              ResizableModalDialog.field_P = new int[2];
              for (var5 = 0; var3_int > var5; var5++) {
                MarkerSlider.field_K[var5] = WidgetStyleProperties.field_J[var5];
              }
              MarkerSlider.field_K[-3 + var4] = "";
              MarkerSlider.field_K[-2 + var4] = ToggleEndGameScreenAction.field_b;
              IsaacRandom.field_m[-2 + var4] = 0;
              ResizableModalDialog.field_P[0] = 3;
              MarkerSlider.field_K[-1 + var4] = AccountServiceResult.field_f;
              IsaacRandom.field_m[var4 - 1] = 1;
              ResizableModalDialog.field_P[1] = 5;
            }
          } else {
            var3_int = SingleChildWidgetContainer.wrapBalancedText((byte) 106, DialogTransitionStage.field_b, WidgetStyleProperties.field_J, ValidationStatusWidget.field_S, DefaultTextStyle.substituteIndexedPlaceholders((byte) -74, MineAchievementDescriptions.field_h, new String[]{"<br><%0><br>"}));
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(WidgetStyleProperties.field_J[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (-1 == var4) {
              throw new IllegalStateException();
            }
            MouseWheelInput.field_g = new String[var4];
            ArrayBlockSupport.copyObjectRange(WidgetStyleProperties.field_J, 0, MouseWheelInput.field_g, 0, var4);
            SecondaryNodeHashTable.field_f = new String[-1 + (-var4 + var3_int)];
            ArrayBlockSupport.copyObjectRange(WidgetStyleProperties.field_J, 1 + var4, SecondaryNodeHashTable.field_f, 0, var3_int - var4 - 1);
            var4 = -1;
            var3_int = SingleChildWidgetContainer.wrapBalancedText((byte) 106, DialogTransitionStage.field_b, WidgetStyleProperties.field_J, ValidationStatusWidget.field_S, DefaultTextStyle.substituteIndexedPlaceholders((byte) -127, MineMenuRenderSupport.field_e, new String[]{"<br><%0><br>"}));
            for (var5 = 0; var3_int > var5; var5++) {
              if (!"<%0>".equals(WidgetStyleProperties.field_J[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            MineAchievementMenu.field_c = new String[var4];
            ArrayBlockSupport.copyObjectRange(WidgetStyleProperties.field_J, 0, MineAchievementMenu.field_c, 0, var4);
            AccountRegistrationPanel.field_N = new String[-1 + (var3_int - var4)];
            ArrayBlockSupport.copyObjectRange(WidgetStyleProperties.field_J, 1 + var4, AccountRegistrationPanel.field_N, 0, -1 - var4 + var3_int);
            if (MineAchievementMenu.field_c.length <= MouseWheelInput.field_g.length) {
              stackIn_23_0 = MouseWheelInput.field_g.length;
            } else {
              stackIn_23_0 = MineAchievementMenu.field_c.length;
            }
            var5 = stackIn_23_0;
            if (SecondaryNodeHashTable.field_f.length >= AccountRegistrationPanel.field_N.length) {
              stackIn_26_0 = SecondaryNodeHashTable.field_f.length;
            } else {
              stackIn_26_0 = AccountRegistrationPanel.field_N.length;
            }
            var6 = stackIn_26_0;
            var7 = var6 + (var5 + 7);
            MarkerSlider.field_K = new String[var7];
            IsaacRandom.field_m = new int[var7];
            for (var8 = 0; var7 > var8; var8++) {
              IsaacRandom.field_m[var8] = -1;
            }
            IsaacRandom.field_m[1] = 0;
            MarkerSlider.field_K[0] = NanoFrameTimer.field_f;
            MarkerSlider.field_K[1] = PlaceGoldOreEditorTool.field_b;
            ResizableModalDialog.field_P = new int[2];
            IsaacRandom.field_m[3] = 1;
            ResizableModalDialog.field_P[1] = 2;
            MarkerSlider.field_K[5] = "";
            MarkerSlider.field_K[4] = LoginDialogSupport.field_b;
            ResizableModalDialog.field_P[0] = 5;
            MarkerSlider.field_K[2] = CanvasSupport.field_a;
            MarkerSlider.field_K[3] = PlaceEffluviumOreEditorTool.field_f;
            for (var8Lifetime2 = 0; var5 > var8Lifetime2; var8Lifetime2++) {
              stackIn_33_0 = MarkerSlider.field_K;
              stackIn_33_1 = 6 + var8Lifetime2;
              if (var8Lifetime2 + MineAchievementMenu.field_c.length - var5 >= 0) {
                stackIn_34_2 = MineAchievementMenu.field_c[-var5 + MineAchievementMenu.field_c.length + var8Lifetime2];
              } else {
                stackIn_34_2 = "";
              }
              stackIn_33_0[stackIn_33_1] = stackIn_34_2;
            }
            MarkerSlider.field_K[6 + var5] = null;
            IsaacRandom.field_m[var5 + 6] = -2;
            for (var8Lifetime3 = 0; var8Lifetime3 < var6; var8Lifetime3++) {
              stackIn_38_0 = MarkerSlider.field_K;
              stackIn_38_1 = 7 + (var5 + var8Lifetime3);
              stackIn_38_2 = var8Lifetime3;
              stackIn_38_3 = AccountRegistrationPanel.field_N.length;
              if (stackIn_38_2 >= stackIn_38_3) {
                stackIn_41_2 = "";
              } else {
                stackIn_41_2 = AccountRegistrationPanel.field_N[var8Lifetime3];
              }
              stackIn_38_0[stackIn_38_1] = stackIn_41_2;
            }
            AlternateEncodedNameLoginCredentials.field_o = MonotonicClientClock.correctedCurrentTimeMillis((byte) -24);
          }
          PlaceIceEditorTool.field_a.field_i = ResizableModalDialog.field_P.length;
          var3_intLifetime1 = 0;
          for (var4Lifetime1 = 0; MarkerSlider.field_K.length > var4Lifetime1; var4Lifetime1++) {
            stackIn_89_0 = MarkerSlider.field_K[var4Lifetime1];
            stackIn_90_1 = !(IsaacRandom.field_m[var4Lifetime1] < 0);
            var5Lifetime1 = PlaceBouldersEditorTool.measureMenuRowText(stackIn_89_0, stackIn_90_1, -15388);
            if (var5Lifetime1 > var3_intLifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (CheckboxWidget.field_M == 2) {
            var11 = MouseWheelInput.field_g;
            var4_ref_String__ = var11;
            for (var5Lifetime2 = 0; var5Lifetime2 < var11.length; var5Lifetime2++) {
              var12 = var11[var5Lifetime2];
              var7Lifetime1 = PlaceBouldersEditorTool.measureMenuRowText(var12, false, -15388);
              if (var7Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var4_ref_String__Lifetime1 = SecondaryNodeHashTable.field_f;
            for (var5Lifetime2Lifetime1 = 0; var4_ref_String__Lifetime1.length > var5Lifetime2Lifetime1; var5Lifetime2Lifetime1++) {
              var13 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = PlaceBouldersEditorTool.measureMenuRowText(var13, false, -15388);
              if (var7Lifetime1Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          ClientConnectionSupport.field_d = -(var3_intLifetime1 >> 1) + (PlaceRockEditorTool.field_e + var3_intLifetime1);
          LoginCredentials.field_b = PlaceIceEditorTool.field_a.field_i * (OutgoingGamePacketState.field_d + SpriteState.field_z << 1);
          MusicPatchNode.field_o = -(var3_intLifetime1 >> 1) + PlaceRockEditorTool.field_e;
          for (var4Lifetime2 = 0; var4Lifetime2 < MarkerSlider.field_K.length; var4Lifetime2++) {
            stackIn_115_0 = LoginCredentials.field_b;
            if (0 <= IsaacRandom.field_m[var4Lifetime2]) {
              stackIn_116_1 = RasterTargetSnapshot.field_u;
            } else {
              stackIn_116_1 = CrossfadingMidiPcmStream.field_z;
            }
            LoginCredentials.field_b = stackIn_115_0 + stackIn_116_1;
          }
          var4Lifetime3 = 86 % ((72 - param0) / 52);
          DelimitedTextField.field_p = GrowableIntArray.field_d - (LoginCredentials.field_b >> 1);
          AccountServiceResult.field_a = new int[MarkerSlider.field_K.length][];
          var5Lifetime3 = 0;
          var6Lifetime1 = DelimitedTextField.field_p;
          while (MarkerSlider.field_K.length > var5Lifetime3) {
            var7Lifetime2 = IsaacRandom.field_m[var5Lifetime3];
            if (0 > var7Lifetime2) {
              var6Lifetime1 = var6Lifetime1 + CrossfadingMidiPcmStream.field_z;
            } else {
              var8Lifetime1 = PlaceBouldersEditorTool.measureMenuRowText(MarkerSlider.field_K[var5Lifetime3], true, -15388);
              var9 = -(var8Lifetime1 >> 1) + PlaceRockEditorTool.field_e;
              var6Lifetime1 = var6Lifetime1 + SpriteState.field_z;
              AccountServiceResult.field_a[var5Lifetime3] = new int[4];
              AccountServiceResult.field_a[var5Lifetime3][0] = -FillWaterEditorTool.field_a + var9;
              AccountServiceResult.field_a[var5Lifetime3][1] = var6Lifetime1;
              AccountServiceResult.field_a[var5Lifetime3][2] = (FillWaterEditorTool.field_a << 1) + var8Lifetime1;
              var6Lifetime1 = var6Lifetime1 + (RasterTargetSnapshot.field_u + SpriteState.field_z + (OutgoingGamePacketState.field_d << 1));
              AccountServiceResult.field_a[var5Lifetime3][3] = (OutgoingGamePacketState.field_d << 1) + RasterTargetSnapshot.field_u;
            }
            var5Lifetime3++;
          }
          if (CheckboxWidget.field_M == 2) {
            PlaceIceEditorTool.field_a.initializeSelection(0, -1, -1, param1);
          } else {
            PlaceIceEditorTool.field_a.initializeSelection(0, 0, LoginMethodPreference.findNoticeOptionAtPoint(RasterTargetSnapshot.field_w, (byte) 126, NodeHashTableIterator.field_e), param1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var3), "qd.D(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void queueAchievementSubmission(int param0, byte param1, AchievementSubmission param2) {
        try {
          MineEditorShortcut.field_v.addLast((byte) -87, param2);
          if (param1 >= -18) {
            field_J = -12;
          }
          CsvAndClientPacketSupport.writeAchievementSubmissionPacket((byte) 5, param2, param0);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "qd.F(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void resendPendingAchievementRequests(int param0, byte param1) {
        IntrusiveNode var2 = null;
        int var3 = 0;
        AchievementSubmission var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = MinerDisturbance.field_ab;
        try {
          var4 = (AchievementSubmission) (MineEditorShortcut.field_v.beginForward(112));
          while (var4 != null) {
            CsvAndClientPacketSupport.writeAchievementSubmissionPacket((byte) 5, var4, param0);
            var4 = (AchievementSubmission) (MineEditorShortcut.field_v.nextForward((byte) 56));
          }
          if (param1 >= -81) {
            GuestPlayConfirmationForm.clearStaticReferences(false);
          }
          var2 = StatefulWidgetRenderer.field_v.beginForward(99);
          while (var2 != null) {
            MineEditorShortcut.writeSavedDataAvailabilityQuery(1, param0);
            var2 = StatefulWidgetRenderer.field_v.nextForward((byte) 56);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2_ref), "qd.G(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          return;
        }
        field_Q = null;
        field_O = null;
    }

    final static void initializeLocalizedMenuTextAndHintTables(int param0) {
        MineMenuRenderSupport.field_e = DefaultTextStyle.substituteIndexedPlaceholders((byte) -81, MineMenuRenderSupport.field_e, new String[]{"<br><shad=000001><%0></shad><br>"});
        MineAchievementDescriptions.field_h = DefaultTextStyle.substituteIndexedPlaceholders((byte) -72, MineAchievementDescriptions.field_h, new String[]{"<br><shad=000001><%0></shad><br>"});
        GameAppletShell.field_g[0] = LoadingProgressSupport.field_v;
        GameAppletShell.field_g[3] = ArchiveRequest.field_u;
        GameAppletShell.field_g[1] = MusicPatch.field_w;
        GameAppletShell.field_g[6] = ModalDialog.field_M;
        GameAppletShell.field_g[2] = FillWaterEditorTool.field_c;
        GameAppletShell.field_g[4] = MineEquipmentState.field_e;
        GameAppletShell.field_g[5] = MusicPatchEnvelope.field_i;
        GameAppletShell.field_g[21] = NamedSpriteLoader.field_a;
        GameAppletShell.field_g[19] = MusicPatchPcmStream.field_t;
        GameAppletShell.field_g[18] = NetworkArchiveRequest.field_H;
        GameAppletShell.field_g[20] = SoundCache.field_b;
        GameAppletShell.field_g[16] = MineDebrisParticle.field_n;
        GameAppletShell.field_g[13] = PlaceWalrusEditorTool.field_a;
        GameAppletShell.field_g[17] = ActiveDialogState.field_c;
        GameAppletShell.field_g[10] = SocketConnector.field_b;
        GameAppletShell.field_g[8] = SpriteFrameLoader.field_c[1];
        GameAppletShell.field_g[23] = ProxyAuthenticationRequiredException.field_d;
        GameAppletShell.field_g[14] = IterableNodeHashTable.field_e;
        GameAppletShell.field_g[15] = NetworkArchiveRequest.field_E;
        GameAppletShell.field_g[22] = SingleChildWidgetContainer.field_D;
        GameAppletShell.field_g[24] = IterableNodeHashTable.field_e;
        PasswordValidator.field_i = new String[35][][];
        GameAppletShell.field_g[7] = SpriteFrameLoader.field_c[0];
        GameAppletShell.field_g[9] = SpriteFrameLoader.field_c[2];
        GameAppletShell.field_g[11] = EmailAvailabilityQuery.field_e;
        GameAppletShell.field_g[12] = AlternateEncodedNameLoginCredentials.field_p + ":";
        PasswordValidator.field_i[11] = AwtRasterBuffer.field_h;
        PasswordValidator.field_i[10] = SoftwareMesh.field_R;
        PasswordValidator.field_i[0] = RasterTargetSnapshot.field_v;
        PasswordValidator.field_i[14] = LoginCredentialKind.field_g;
        PasswordValidator.field_i[15] = MineRankDescriptions.field_b;
        PasswordValidator.field_i[28] = AccountTextInput.field_g;
        PasswordValidator.field_i[27] = ResizableModalDialog.field_Y;
        PasswordValidator.field_i[23] = HighscoreAndContactSupport.field_c;
        PasswordValidator.field_i[6] = MembershipExpansionPanel.field_b;
        PasswordValidator.field_i[22] = ResizableModalDialog.field_Q;
        PasswordValidator.field_i[16] = FrameTimer.field_a;
        PasswordValidator.field_i[9] = TintedButtonRenderer.field_x;
        PasswordValidator.field_i[13] = AlphaWidgetContainer.field_M;
        PasswordValidator.field_i[12] = WhirlpoolHasher.field_g;
        PasswordValidator.field_i[20] = SocketConnector.field_c;
        PasswordValidator.field_i[25] = EncodedNameLoginCredentials.field_e;
        PasswordValidator.field_i[29] = DebouncedFieldValidator.field_d;
        PasswordValidator.field_i[4] = AccountTextInput.field_d;
        PasswordValidator.field_i[2] = TintedButtonRenderer.field_u;
        PasswordValidator.field_i[8] = DequeWidgetContainer.field_D;
        PasswordValidator.field_i[17] = AlternateEncodedNameLoginCredentials.field_n;
        PasswordValidator.field_i[5] = AsyncUrlDownload.field_i;
        PasswordValidator.field_i[1] = AccountServiceResult.field_b;
        PasswordValidator.field_i[3] = WidgetTheme.field_c;
        PasswordValidator.field_i[param0] = MusicPatchNode.field_K;
        PasswordValidator.field_i[19] = SavedDataReadRequest.field_n;
        PasswordValidator.field_i[18] = DelimitedTextField.field_u;
        PasswordValidator.field_i[7] = ProgressRecordSubmission.field_t;
        PasswordValidator.field_i[26] = SocketConnector.field_d;
        PasswordValidator.field_i[24] = DelayedGamePacket.field_t;
        PasswordValidator.field_i[34] = MineMenuBackdrop.field_b;
        PasswordValidator.field_i[28] = AccountTextInput.field_g;
        PasswordValidator.field_i[33] = PlaceDiamondOreEditorTool.field_b;
        PasswordValidator.field_i[32] = NetworkGameClient.field_n;
        PasswordValidator.field_i[30] = FillOilEditorTool.field_b;
        PasswordValidator.field_i[31] = PacketBuffer.field_s;
    }

    static {
        field_O = new boolean[112];
        field_P = -1;
        field_J = 0;
        field_R = 0;
    }
}
