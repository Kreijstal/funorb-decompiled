/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CrossMarkCheckboxRenderer implements WidgetRenderer {
    private int field_f;
    private int field_n;
    private BitmapFont field_i;
    private int field_a;
    private int field_k;
    private int field_b;
    private int field_c;
    private int field_h;
    static GameServiceMode field_j;
    private int field_l;
    private int field_e;
    private int field_m;
    private int field_g;
    static ArchiveSourceManager field_d;

    final static void sortRankingRowIndices(byte param0, int param1, int param2, int param3, int param4, boolean param5, int param6) {
        int var11 = 0;
        int incrementValue$0 = 0;
        int stackIn_26_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var7_intLifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        var14 = TrackController.field_F ? 1 : 0;
        try {
          if (param6 >= param2) {
            return;
          }
          if (1 + param6 >= param4) {
            return;
          }
          if (param6 + 5 < param4 &&
            param1 != param3) {
            var7_int = (param1 >> 1) + (param3 >> 1) + (param1 & param3 & 1);
            if (param0 <= 98) {
              return;
            }
            var8 = param6;
            var9 = param3;
            var10 = param1;
            for (var11 = param6; param4 > var11; var11++) {
              var12 = ValidatedTextField.field_Y[var11];
              if (param5) {
                stackIn_26_0 = SpriteState.field_u[var12];
              } else {
                stackIn_26_0 = TextLineMetrics.field_e[var12];
              }
              var13 = stackIn_26_0;
              if (var13 <= var7_int) {
                if (var10 < var13) {
                  var10 = var13;
                }
              } else {
                ValidatedTextField.field_Y[var11] = ValidatedTextField.field_Y[var8];
                incrementValue$0 = var8;
                var8++;
                ValidatedTextField.field_Y[incrementValue$0] = var12;
                if (var13 < var9) {
                  var9 = var13;
                }
              }
            }
            CrossMarkCheckboxRenderer.sortRankingRowIndices((byte) 125, var9, param2, param3, var8, param5, param6);
            CrossMarkCheckboxRenderer.sortRankingRowIndices((byte) 116, param1, param2, var10, param4, param5, var8);
            return;
          }
          for (var7_intLifetime1 = param4 - 1; param6 < var7_intLifetime1; var7_intLifetime1--) {
            for (var8Lifetime1 = param6; var8Lifetime1 < var7_intLifetime1; var8Lifetime1++) {
              var9Lifetime1 = ValidatedTextField.field_Y[var8Lifetime1];
              var10Lifetime1 = ValidatedTextField.field_Y[1 + var8Lifetime1];
              if (ProgressDialog.rankingRowPrecedes(var9Lifetime1, (byte) 86, var10Lifetime1, param5)) {
                ValidatedTextField.field_Y[var8Lifetime1] = var10Lifetime1;
                ValidatedTextField.field_Y[1 + var8Lifetime1] = var9Lifetime1;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var7), "ij.E(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    final static void releaseMouseInputHandler(int param0) {
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        if (param0 != 13809) {
          field_j = (GameServiceMode) null;
        }
        if (ConfirmedEmailAvailabilityValidator.mouseHandler != null) {
          var1 = ConfirmedEmailAvailabilityValidator.mouseHandler;
          synchronized (var1) {
            ConfirmedEmailAvailabilityValidator.mouseHandler = null;
          }
        }
    }

    final static void enqueueAndWriteProgressSubmission(PendingProgressSubmission param0, int param1, int param2) {
        try {
          ProgressRequestQueue.field_c.addLast((byte) -115, param0);
          if (param2 > -120) {
            CrossMarkCheckboxRenderer.alwaysTrue(63);
          }
          MovingBlock.writeProgressSubmissionPacket(param0, 0, param1);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ij.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static boolean alwaysTrue(int param0) {
        if (param0 != 1) {
          field_j = (GameServiceMode) null;
          return true;
        }
        return true;
    }

    public static void clearStaticReferences(int param0) {
        field_j = null;
        field_d = null;
        if (param0 != -18515) {
          field_d = (ArchiveSourceManager) null;
        }
    }

    public final void paintWidget(int param0, UiWidget param1, int param2, boolean param3, int param4) {
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        CheckboxButton var11 = null;
        try {
          if (param1 instanceof CheckboxButton) {
            stackIn_3_0 = (UiWidget) (param1);
          } else {
            stackIn_3_0 = null;
          }
          var11 = (CheckboxButton) (stackIn_3_0);
          if (var11 != null) {
            param3 = param3 & var11.field_B;
          }
          if (param0 != -24969) {
            return;
          }
          var7 = 5592405;
          SoftwareRasterizer.fillRectangle(param1.field_p + param4, param2 + param1.field_m, param1.field_x, param1.field_u, this.field_a);
          if (param3) {
            var7 = 16777215;
          }
          var8 = param1.field_p + param4 + this.field_c;
          var9 = this.field_e + (param2 + param1.field_m);
          SoftwareRasterizer.drawRectangleShadow(var8, var9, this.field_l, this.field_m, 5592405);
          SoftwareRasterizer.fillRectangle(var8, var9, this.field_l, this.field_m, var7);
          if (var11.field_G) {
            SoftwareRasterizer.drawLine(var8, var9, var8 + this.field_l, var9 + this.field_m, 1);
            SoftwareRasterizer.drawLine(var8 + this.field_l, var9, var8, var9 + this.field_m, 1);
          }
          if (this.field_i != null) {
            var10 = this.field_b + (this.field_l + this.field_c);
            this.field_i.drawParagraph(param1.field_s, var10 + (param1.field_p + param4), this.field_f + (param2 + param1.field_m), param1.field_x + (-this.field_b - var10), param1.field_u - (this.field_b << 1), this.field_n, this.field_k, this.field_h, this.field_g, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_18_0 = var6;
          stackIn_18_1 = new StringBuilder().append("ij.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void raiseVolumeToNextStep(byte param0) {
        int var1 = 0;
        if (param0 > -83) {
          field_j = (GameServiceMode) null;
        }
        if (224 > AchievementResponsesAndAudioSettings.field_b) {
          var1 = AchievementResponsesAndAudioSettings.field_b % 32;
          CanvasAndMusicOutput.setMusicVolume(false, 32 + AchievementResponsesAndAudioSettings.field_b - var1);
        } else {
          CanvasAndMusicOutput.setMusicVolume(false, 256);
        }
    }

    final static void showSessionMenu(byte param0, int param1, boolean param2) {
        int stackIn_22_0 = 0;
        int stackIn_25_0 = 0;
        String[] stackIn_32_0 = null;
        int stackIn_32_1 = 0;
        String stackIn_33_2 = null;
        String[] stackIn_38_0 = null;
        int stackIn_38_1 = 0;
        String stackIn_39_2 = null;
        boolean stackIn_88_0 = false;
        int stackIn_110_0 = 0;
        int stackIn_111_1 = 0;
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
        String[] var10 = null;
        String var11 = null;
        String var12 = null;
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
        var9 = TrackController.field_F ? 1 : 0;
        try {
          TextFieldValidator.field_h = param1;
          MidiInstrumentPatch.field_i = true;
          if (TextFieldValidator.field_h == 0) {
            var3_int = MouseWheelInput.wrapBalancedText((byte) -8, CanvasInputAndProgressSupport.field_k, EmailLoginCredentials.field_f, FullscreenSubscriptionMessage.field_a, SingleChildWidgetContainer.field_C);
            var4 = var3_int + 3;
            LabeledWidgetContainer.field_I = new String[var4];
            RotatedTrackSpriteFrames.field_b = new int[var4];
            for (var5 = 0; var5 < var4; var5++) {
              RotatedTrackSpriteFrames.field_b[var5] = -1;
            }
            PasswordLengthRules.field_c = new int[2];
            for (var5 = 0; var3_int > var5; var5++) {
              LabeledWidgetContainer.field_I[var5] = SingleChildWidgetContainer.field_C[var5];
            }
            LabeledWidgetContainer.field_I[var4 - 3] = "";
            LabeledWidgetContainer.field_I[-2 + var4] = CheckmarkCheckboxRenderer.field_a;
            RotatedTrackSpriteFrames.field_b[-2 + var4] = 0;
            PasswordLengthRules.field_c[0] = 4;
            LabeledWidgetContainer.field_I[-1 + var4] = MovingBlock.field_k;
            RotatedTrackSpriteFrames.field_b[-1 + var4] = 1;
            PasswordLengthRules.field_c[1] = 5;
          } else if (TextFieldValidator.field_h == 1) {
            var3_int = MouseWheelInput.wrapBalancedText((byte) -8, CanvasInputAndProgressSupport.field_k, EmailLoginCredentials.field_f, FullscreenSubscriptionMessage.field_a, SingleChildWidgetContainer.field_C);
            var4 = var3_int + 2;
            LabeledWidgetContainer.field_I = new String[var4];
            RotatedTrackSpriteFrames.field_b = new int[var4];
            for (var5 = 0; var5 < var4; var5++) {
              RotatedTrackSpriteFrames.field_b[var5] = -1;
            }
            PasswordLengthRules.field_c = new int[1];
            for (var5 = 0; var3_int > var5; var5++) {
              LabeledWidgetContainer.field_I[var5] = SingleChildWidgetContainer.field_C[var5];
            }
            LabeledWidgetContainer.field_I[-2 + var4] = "";
            LabeledWidgetContainer.field_I[var4 - 1] = MovingBlock.field_k;
            RotatedTrackSpriteFrames.field_b[-1 + var4] = 0;
            PasswordLengthRules.field_c[0] = 5;
          } else if (TextFieldValidator.field_h != 2) {
            if (TextFieldValidator.field_h == 3) {
              if (!ClientPlatformState.field_c.privilegedTasksEnabled) {
                var3_int = MouseWheelInput.wrapBalancedText((byte) -8, CanvasInputAndProgressSupport.field_k, EmailLoginCredentials.field_f, WhirlpoolDigest.field_c, SingleChildWidgetContainer.field_C);
              } else {
                var3_int = MouseWheelInput.wrapBalancedText((byte) -8, CanvasInputAndProgressSupport.field_k, EmailLoginCredentials.field_f, GameKeyHandler.field_b, SingleChildWidgetContainer.field_C);
              }
              var4 = var3_int + 2;
              RotatedTrackSpriteFrames.field_b = new int[var4];
              LabeledWidgetContainer.field_I = new String[var4];
              for (var5 = 0; var5 < var4; var5++) {
                RotatedTrackSpriteFrames.field_b[var5] = -1;
              }
              PasswordLengthRules.field_c = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                LabeledWidgetContainer.field_I[var5] = SingleChildWidgetContainer.field_C[var5];
              }
              LabeledWidgetContainer.field_I[-2 + var4] = "";
              LabeledWidgetContainer.field_I[-1 + var4] = MovingBlock.field_k;
              RotatedTrackSpriteFrames.field_b[var4 - 1] = 0;
              PasswordLengthRules.field_c[0] = 5;
            } else if (TextFieldValidator.field_h == 4) {
              var3_int = MouseWheelInput.wrapBalancedText((byte) -8, CanvasInputAndProgressSupport.field_k, EmailLoginCredentials.field_f, DraggableWidgetContainer.field_O, SingleChildWidgetContainer.field_C);
              var4 = 2 + var3_int;
              LabeledWidgetContainer.field_I = new String[var4];
              RotatedTrackSpriteFrames.field_b = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                RotatedTrackSpriteFrames.field_b[var5] = -1;
              }
              PasswordLengthRules.field_c = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                LabeledWidgetContainer.field_I[var5] = SingleChildWidgetContainer.field_C[var5];
              }
              LabeledWidgetContainer.field_I[-2 + var4] = "";
              LabeledWidgetContainer.field_I[-1 + var4] = MovingBlock.field_k;
              RotatedTrackSpriteFrames.field_b[-1 + var4] = 0;
              PasswordLengthRules.field_c[0] = 5;
            } else {
              if (TextFieldValidator.field_h != 5) {
                throw new IllegalArgumentException();
              }
              var3_int = MouseWheelInput.wrapBalancedText((byte) -8, CanvasInputAndProgressSupport.field_k, EmailLoginCredentials.field_f, MeshMaterial.field_e, SingleChildWidgetContainer.field_C);
              var4 = var3_int + 3;
              LabeledWidgetContainer.field_I = new String[var4];
              RotatedTrackSpriteFrames.field_b = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                RotatedTrackSpriteFrames.field_b[var5] = -1;
              }
              PasswordLengthRules.field_c = new int[2];
              for (var5 = 0; var3_int > var5; var5++) {
                LabeledWidgetContainer.field_I[var5] = SingleChildWidgetContainer.field_C[var5];
              }
              LabeledWidgetContainer.field_I[-3 + var4] = "";
              LabeledWidgetContainer.field_I[-2 + var4] = GameStringTable.field_i;
              RotatedTrackSpriteFrames.field_b[-2 + var4] = 0;
              PasswordLengthRules.field_c[0] = 3;
              LabeledWidgetContainer.field_I[-1 + var4] = MovingBlock.field_k;
              RotatedTrackSpriteFrames.field_b[var4 - 1] = 1;
              PasswordLengthRules.field_c[1] = 5;
            }
          } else {
            var3_int = MouseWheelInput.wrapBalancedText((byte) -8, CanvasInputAndProgressSupport.field_k, EmailLoginCredentials.field_f, PendingProgressSubmission.substituteIndexedPlaceholders((byte) -64, new String[]{"<br><%0><br>"}, DropTargetWidgetContainer.field_J), SingleChildWidgetContainer.field_C);
            var4 = -1;
            for (var5 = 0; var3_int > var5; var5++) {
              if (!"<%0>".equals(SingleChildWidgetContainer.field_C[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            RichTextWidget.field_O = new String[var4];
            ArrayBlockSupport.copyObjectRange(SingleChildWidgetContainer.field_C, 0, RichTextWidget.field_O, 0, var4);
            DisplayNameSelectionPanel.field_J = new String[-1 + var3_int - var4];
            ArrayBlockSupport.copyObjectRange(SingleChildWidgetContainer.field_C, var4 + 1, DisplayNameSelectionPanel.field_J, 0, var3_int - var4 - 1);
            var3_int = MouseWheelInput.wrapBalancedText((byte) -8, CanvasInputAndProgressSupport.field_k, EmailLoginCredentials.field_f, PendingProgressSubmission.substituteIndexedPlaceholders((byte) -61, new String[]{"<br><%0><br>"}, AccountRequestState.field_a), SingleChildWidgetContainer.field_C);
            var4 = -1;
            for (var5 = 0; var3_int > var5; var5++) {
              if (!"<%0>".equals(SingleChildWidgetContainer.field_C[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            PendingBytePairRequest.field_i = new String[var4];
            ArrayBlockSupport.copyObjectRange(SingleChildWidgetContainer.field_C, 0, PendingBytePairRequest.field_i, 0, var4);
            IntrusiveDequeCursor.field_c = new String[-var4 + var3_int - 1];
            ArrayBlockSupport.copyObjectRange(SingleChildWidgetContainer.field_C, 1 + var4, IntrusiveDequeCursor.field_c, 0, -1 + (var3_int - var4));
            if (PendingBytePairRequest.field_i.length > RichTextWidget.field_O.length) {
              stackIn_22_0 = PendingBytePairRequest.field_i.length;
            } else {
              stackIn_22_0 = RichTextWidget.field_O.length;
            }
            var5 = stackIn_22_0;
            if (IntrusiveDequeCursor.field_c.length <= DisplayNameSelectionPanel.field_J.length) {
              stackIn_25_0 = DisplayNameSelectionPanel.field_J.length;
            } else {
              stackIn_25_0 = IntrusiveDequeCursor.field_c.length;
            }
            var6 = stackIn_25_0;
            var7 = var6 + var5 + 7;
            RotatedTrackSpriteFrames.field_b = new int[var7];
            LabeledWidgetContainer.field_I = new String[var7];
            for (var8 = 0; var8 < var7; var8++) {
              RotatedTrackSpriteFrames.field_b[var8] = -1;
            }
            LabeledWidgetContainer.field_I[1] = ValidatedTextField.field_U;
            PasswordLengthRules.field_c = new int[2];
            LabeledWidgetContainer.field_I[0] = LogoMaterialsAndBase37Alphabet.field_c;
            RotatedTrackSpriteFrames.field_b[1] = 0;
            PasswordLengthRules.field_c[1] = 2;
            RotatedTrackSpriteFrames.field_b[3] = 1;
            LabeledWidgetContainer.field_I[2] = DisplayMode.field_d;
            LabeledWidgetContainer.field_I[4] = MidiInstrumentEnvelope.field_d;
            LabeledWidgetContainer.field_I[3] = InboundPacketAndTextSupport.field_e;
            LabeledWidgetContainer.field_I[5] = "";
            PasswordLengthRules.field_c[0] = 5;
            for (var8Lifetime2 = 0; var8Lifetime2 < var5; var8Lifetime2++) {
              stackIn_32_0 = LabeledWidgetContainer.field_I;
              stackIn_32_1 = var8Lifetime2 + 6;
              if (PendingBytePairRequest.field_i.length + (var8Lifetime2 - var5) >= 0) {
                stackIn_33_2 = PendingBytePairRequest.field_i[var8Lifetime2 + PendingBytePairRequest.field_i.length - var5];
              } else {
                stackIn_33_2 = "";
              }
              stackIn_32_0[stackIn_32_1] = stackIn_33_2;
            }
            LabeledWidgetContainer.field_I[var5 + 6] = null;
            RotatedTrackSpriteFrames.field_b[var5 + 6] = -2;
            for (var8Lifetime3 = 0; var6 > var8Lifetime3; var8Lifetime3++) {
              stackIn_38_0 = LabeledWidgetContainer.field_I;
              stackIn_38_1 = var8Lifetime3 + (var5 + 7);
              if (IntrusiveDequeCursor.field_c.length <= var8Lifetime3) {
                stackIn_39_2 = "";
              } else {
                stackIn_39_2 = IntrusiveDequeCursor.field_c[var8Lifetime3];
              }
              stackIn_38_0[stackIn_38_1] = stackIn_39_2;
            }
            RotarySelectionButton.field_N = ChatHistoryUpdates.correctedCurrentTimeMillis(false);
          }
          GzipDecompressor.field_f.field_i = PasswordLengthRules.field_c.length;
          var3_intLifetime1 = 0;
          for (var4Lifetime1 = 0; var4Lifetime1 < LabeledWidgetContainer.field_I.length; var4Lifetime1++) {
            stackIn_88_0 = !(RotatedTrackSpriteFrames.field_b[var4Lifetime1] < 0);
            var5Lifetime1 = GameScreenState.measureSelectedFontTextWidth(stackIn_88_0, 10, LabeledWidgetContainer.field_I[var4Lifetime1]);
            if (var3_intLifetime1 < var5Lifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (2 == TextFieldValidator.field_h) {
            var10 = RichTextWidget.field_O;
            var4_ref_String__ = var10;
            for (var5Lifetime2 = 0; var5Lifetime2 < var10.length; var5Lifetime2++) {
              var11 = var10[var5Lifetime2];
              var7Lifetime1 = GameScreenState.measureSelectedFontTextWidth(false, 10, var11);
              if (var7Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var4_ref_String__Lifetime1 = DisplayNameSelectionPanel.field_J;
            for (var5Lifetime2Lifetime1 = 0; var4_ref_String__Lifetime1.length > var5Lifetime2Lifetime1; var5Lifetime2Lifetime1++) {
              var12 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = GameScreenState.measureSelectedFontTextWidth(false, 10, var12);
              if (var3_intLifetime1 < var7Lifetime1Lifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          MenuSelectionState.field_b = var3_intLifetime1 + (GuestPlayConfirmationForm.field_F - (var3_intLifetime1 >> 1));
          DisplayNameSelectionPanel.field_D = -(var3_intLifetime1 >> 1) + GuestPlayConfirmationForm.field_F;
          EmailValidationResult.field_b = GzipDecompressor.field_f.field_i * (NineSliceFrame.field_e + AlternateBase37LoginCredentials.field_f << 1);
          for (var4Lifetime2 = 0; var4Lifetime2 < LabeledWidgetContainer.field_I.length; var4Lifetime2++) {
            stackIn_110_0 = EmailValidationResult.field_b;
            if (RotatedTrackSpriteFrames.field_b[var4Lifetime2] < 0) {
              stackIn_111_1 = PendingProgressSubmission.field_l;
            } else {
              stackIn_111_1 = ArchiveIndex.field_m;
            }
            EmailValidationResult.field_b = stackIn_110_0 + stackIn_111_1;
          }
          if (param0 < 48) {
            field_j = (GameServiceMode) null;
          }
          MovingBlock.field_q = ViewportSizingController.field_q - (EmailValidationResult.field_b >> 1);
          OverlayAndLoadingStatus.field_a = new int[LabeledWidgetContainer.field_I.length][];
          var4Lifetime3 = 0;
          var5Lifetime3 = MovingBlock.field_q;
          while (LabeledWidgetContainer.field_I.length > var4Lifetime3) {
            var6Lifetime1 = RotatedTrackSpriteFrames.field_b[var4Lifetime3];
            if (var6Lifetime1 < 0) {
              var5Lifetime3 = var5Lifetime3 + PendingProgressSubmission.field_l;
            } else {
              var7Lifetime2 = GameScreenState.measureSelectedFontTextWidth(true, 10, LabeledWidgetContainer.field_I[var4Lifetime3]);
              var8Lifetime1 = -(var7Lifetime2 >> 1) + GuestPlayConfirmationForm.field_F;
              var5Lifetime3 = var5Lifetime3 + NineSliceFrame.field_e;
              OverlayAndLoadingStatus.field_a[var4Lifetime3] = new int[4];
              OverlayAndLoadingStatus.field_a[var4Lifetime3][0] = -SecondaryNodeQueueWithCursor.field_c + var8Lifetime1;
              OverlayAndLoadingStatus.field_a[var4Lifetime3][1] = var5Lifetime3;
              OverlayAndLoadingStatus.field_a[var4Lifetime3][2] = (SecondaryNodeQueueWithCursor.field_c << 1) + var7Lifetime2;
              OverlayAndLoadingStatus.field_a[var4Lifetime3][3] = ArchiveIndex.field_m + (AlternateBase37LoginCredentials.field_f << 1);
              var5Lifetime3 = var5Lifetime3 + (NineSliceFrame.field_e + ((AlternateBase37LoginCredentials.field_f << 1) + ArchiveIndex.field_m));
            }
            var4Lifetime3++;
          }
          if (TextFieldValidator.field_h == 2) {
            GzipDecompressor.field_f.resetSelectionMode(-1, -1, param2, 113);
          } else {
            GzipDecompressor.field_f.resetSelectionMode(0, GameScreen.findDialogOptionAt(MouseYAndWeekdayNames.mouseY, 0, MouseXAndInputSupport.mouseX), param2, 106);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var3), "ij.A(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    CrossMarkCheckboxRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        this.field_h = 1;
        this.field_g = 1;
        try {
          this.field_a = param9;
          this.field_n = param3;
          this.field_e = param6;
          this.field_i = param0;
          this.field_b = param1;
          this.field_l = param8;
          this.field_m = param7;
          this.field_k = param4;
          this.field_f = param2;
          this.field_c = param5;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ij.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    static {
        field_j = new GameServiceMode();
    }
}
