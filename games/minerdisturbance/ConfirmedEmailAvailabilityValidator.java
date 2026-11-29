/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConfirmedEmailAvailabilityValidator extends TextFieldValidator {
    static FullscreenNoticeType field_k;
    static int field_n;
    static int field_o;
    private String field_l;
    private MatchingFieldValidator field_j;
    static String field_i;
    private boolean field_m;

    final static boolean shouldShowAccountDialog(boolean param0) {
        if (param0) {
          ConfirmedEmailAvailabilityValidator.selectLocalizedLoadingMessages(16, -41);
          if (IncomingGamePacketState.isGuestSession(param0)) {
            return false;
          }
          if (!InteractiveWidget.field_D) {
            return true;
          }
          return false;
        }
        if (IncomingGamePacketState.isGuestSession(param0)) {
          return false;
        }
        if (!InteractiveWidget.field_D) {
          return true;
        }
        return false;
    }

    public static void clearAccountValidatorText(int param0) {
        field_i = null;
        field_k = null;
        if (param0 != 4) {
          ConfirmedEmailAvailabilityValidator.selectLocalizedLoadingMessages(-85, -61);
        }
    }

    final String getValidationMessage(byte param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        String stackIn_2_0 = null;
        String stackIn_5_0 = null;
        String stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_j.getValidationStatus(param1, 5) == CsvAndClientPacketSupport.field_d) {
            stackIn_2_0 = this.field_j.getValidationMessage((byte) 122, param1);
            return stackIn_2_0;
          }
          var3_int = 71 / ((param0 - 49) / 56);
          if (this.getValidationStatus(param1, 5) != CsvAndClientPacketSupport.field_d) {
            stackIn_7_0 = MineResultsProcessor.field_b;
            return stackIn_7_0;
          }
          stackIn_5_0 = ClientNoticeAndMouseSupport.field_a;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("od.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    ConfirmedEmailAvailabilityValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        this.field_m = false;
        this.field_l = "";
        try {
          this.field_j = new MatchingFieldValidator(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "od.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final MineHintAndSpriteState getValidationStatus(String param0, int param1) {
        EmailAvailabilityQuery var3 = null;
        RuntimeException var3_ref = null;
        MineHintAndSpriteState stackIn_3_0 = null;
        MineHintAndSpriteState stackIn_6_0 = null;
        MineHintAndSpriteState stackIn_11_0 = null;
        MineHintAndSpriteState stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_j.getValidationStatus(param0, param1 + 0) == CsvAndClientPacketSupport.field_d) {
            stackIn_3_0 = CsvAndClientPacketSupport.field_d;
            return stackIn_3_0;
          }
          if (param1 != 5) {
            stackIn_6_0 = (MineHintAndSpriteState) null;
            return stackIn_6_0;
          }
          if (!param0.equals(this.field_l)) {
            var3 = FullscreenFocusCanvas.getOrCreateEmailAvailabilityQuery(param0, (byte) -128);
            if (!var3.isComplete(0)) {
              stackIn_11_0 = RichTextLayout.field_o;
              return stackIn_11_0;
            }
            this.field_l = param0;
            this.field_m = var3.isEmailAvailable(-118);
          }
          if (this.field_m) {
            stackIn_16_0 = BeveledFrameFactory.field_a;
          } else {
            stackIn_16_0 = CsvAndClientPacketSupport.field_d;
          }
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_19_0 = var3_ref;
          stackIn_19_1 = new StringBuilder().append("od.D(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void playMineSoundWithPan(int param0, int param1, int param2, int param3) {
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var4_intLifetime1;
        var5 = MinerDisturbance.field_ab;
        try {
          boolean decompiledFrameRemainder0 = true;
          boolean decompiledFrameCompleted1 = true;
          boolean decompiledFrameCompleted0 = true;
          if (param1 != 35) {
            if (36 == param1) {
              if (TintedButtonRenderer.field_v != null &&
                !TintedButtonRenderer.field_v.isSamplePositionOutOfRange()) {
                return;
              }
              TintedButtonRenderer.field_v = RawPcmStream.createForPlaybackRateWithScaledVolumeAndPan(PlaceIronOreEditorTool.field_a[param1], 100, param2, param0);
              TextLineMetrics.registerSoundEffectStream(1963987425, TintedButtonRenderer.field_v);
            } else {
              if (param1 != 42) {
                if (46 == param1) {
                  var4_int = 4;
                  boolean decompiledNaturalLoopExit1 = false;
                  while (!(decompiledNaturalLoopExit1 = (var4_int < 0))) {
                    if (PlaceSilverOreEditorTool.field_b[var4_int] != null &&
                      !PlaceSilverOreEditorTool.field_b[var4_int].isSamplePositionOutOfRange()) {
                      var4_int--;
                      continue;
                    }
                    break;
                  }
                  if (decompiledNaturalLoopExit1) {
                    decompiledFrameCompleted1 = false;
                  }
                  if (decompiledFrameCompleted1) {
                    PlaceSilverOreEditorTool.field_b[var4_int] = RawPcmStream.createForPlaybackRateWithScaledVolumeAndPan(PlaceIronOreEditorTool.field_a[param1], 100, param2, param0);
                    TextLineMetrics.registerSoundEffectStream(param3 + 1963987421, PlaceSilverOreEditorTool.field_b[var4_int]);
                    decompiledFrameRemainder0 = false;
                  }
                }
                if ((decompiledFrameRemainder0) &&
                  (decompiledFrameCompleted1)) {
                  if (param1 == 47) {
                    var6 = 4;
                    var4_intLifetime1 = var6;
                    boolean decompiledNaturalLoopExit0 = false;
                    while (!(decompiledNaturalLoopExit0 = (var6 < 0))) {
                      if (null != ClientConnectionSupport.field_b[var6] &&
                        !ClientConnectionSupport.field_b[var6].isSamplePositionOutOfRange()) {
                        var6--;
                        continue;
                      }
                      break;
                    }
                    if (decompiledNaturalLoopExit0) {
                      decompiledFrameCompleted0 = false;
                    }
                    if (decompiledFrameCompleted0) {
                      ClientConnectionSupport.field_b[var6] = RawPcmStream.createForPlaybackRateWithScaledVolumeAndPan(PlaceIronOreEditorTool.field_a[param1], 100, param2, param0);
                      TextLineMetrics.registerSoundEffectStream(1963987425, ClientConnectionSupport.field_b[var6]);
                      decompiledFrameRemainder0 = false;
                    }
                  }
                  if ((decompiledFrameRemainder0) &&
                    (decompiledFrameCompleted0)) {
                    ClientSoundAndShortcutSupport.playSoundEffect(PlaceIronOreEditorTool.field_a[param1], false);
                  }
                }
              } else {
                if (MineMenuPageSwitch.field_a != null &&
                  !MineMenuPageSwitch.field_a.isSamplePositionOutOfRange()) {
                  return;
                }
                MineMenuPageSwitch.field_a = RawPcmStream.createForPlaybackRateWithScaledVolumeAndPan(PlaceIronOreEditorTool.field_a[param1], 100, param2, param0);
                TextLineMetrics.registerSoundEffectStream(1963987425, MineMenuPageSwitch.field_a);
              }
            }
          } else {
            if (null != DialWidgetRenderer.field_b &&
              !DialWidgetRenderer.field_b.isSamplePositionOutOfRange()) {
              return;
            }
            DialWidgetRenderer.field_b = RawPcmStream.createForPlaybackRateWithScaledVolumeAndPan(PlaceIronOreEditorTool.field_a[param1], 100, param2, param0);
            TextLineMetrics.registerSoundEffectStream(param3 + 1963987421, DialWidgetRenderer.field_b);
          }
          if (param3 == 4) {
            return;
          }
          ConfirmedEmailAvailabilityValidator.playMineSoundWithPan(-80, -28, -12, -111);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var4), "od.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void selectLocalizedLoadingMessages(int param0, int param1) {
        GrowableIntArray.field_f = StripedProgressWidget.field_J[param1];
        MineAudioAndAssetSupport.field_d = MembershipExpansionPanel.field_k[param1];
        ProxySocketConnector.field_g = AccountNameRules.field_e[param1];
        if (param0 < 77) {
          field_i = (String) null;
        }
    }

    static {
        field_n = 640;
        field_i = "       ";
        field_o = 250;
        field_k = new FullscreenNoticeType();
    }
}
