/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailFormatValidator extends TextFieldValidator {
    static RgbSprite[] field_n;
    static String field_o;

    final LoginPacketSupport getValidationStatus(int param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_5_0 = 0;
        LoginPacketSupport stackIn_7_0 = null;
        LoginPacketSupport stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 160) {
            field_o = (String) null;
          }
          stackIn_5_0 = (SoundEffectPlayback.validateEmailAddress(-94, param1) != null) ? 0 : 1;
          var3_int = stackIn_5_0;
          if (var3_int != 0) {
            stackIn_9_0 = SocketConnector.field_b;
            return stackIn_9_0;
          }
          stackIn_7_0 = LabeledWidgetContainer.field_K;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("ai.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -10) {
          field_n = (RgbSprite[]) null;
          field_n = null;
          field_o = null;
          return;
        }
        field_n = null;
        field_o = null;
    }

    final static void configureNoticeFrameStyle(int param0, int param1, NineSliceFrame param2, boolean param3) {
        try {
          AccountServiceResult.field_d = param2;
          InteractiveWidget.field_C = param0;
          GameDataReplySupport.field_d = param1;
          if (param3) {
            EmailFormatValidator.clearStaticReferences((byte) 109);
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ai.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    EmailFormatValidator(EditableTextField param0) {
        super(param0);
    }

    final String getValidationMessage(byte param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        String stackIn_2_0 = null;
        String stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.getValidationStatus(160, param1) == LabeledWidgetContainer.field_K) {
            stackIn_2_0 = AccountDialogSupport.field_a;
            return stackIn_2_0;
          }
          var3_int = -7 % ((param0 - 24) / 46);
          stackIn_4_0 = DelayedInboundPacket.field_j;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("ai.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void serviceAudioAndPruneEffects(int param0) {
        SoundEffectPlayback var1 = null;
        int var2 = 0;
        boolean stackIn_21_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        SoundEffectPlayback var1Lifetime1;
        var2 = fleas.field_A ? 1 : 0;
        try {
          ModalDialog.field_J.serviceOutput();
          TrigonometricLookupTables.field_i.serviceOutput();
          DebouncedFieldValidator.field_g = DebouncedFieldValidator.field_g - 1;
          if (param0 != -20846) {
            EmailFormatValidator.clearStaticReferences((byte) -57);
          }
          if (DebouncedFieldValidator.field_g == 0) {
            DebouncedFieldValidator.field_g = 200;
            var1 = (SoundEffectPlayback) (TutorialAndNoticeDrawing.field_d.beginForward((byte) 47));
            while (var1 != null) {
              if (!var1.field_n.isLinked((byte) -54)) {
                var1.unlink(param0 + 20845);
              }
              var1 = (SoundEffectPlayback) (TutorialAndNoticeDrawing.field_d.nextForward((byte) -105));
            }
            if (FramedCheckboxPainter.field_c != null) {
              var1Lifetime1 = (SoundEffectPlayback) (FramedCheckboxPainter.field_c.beginForward((byte) 47));
              while (var1Lifetime1 != null) {
                if (!var1Lifetime1.field_n.isLinked((byte) -54)) {
                  var1Lifetime1.unlink(-1);
                }
                var1Lifetime1 = (SoundEffectPlayback) (FramedCheckboxPainter.field_c.nextForward((byte) -105));
              }
            }
          }
          if (DebouncedFieldValidator.field_h != null) {
            stackIn_21_0 = DebouncedFieldValidator.field_h.isMidiReady(31499);
            if (stackIn_21_0) {
              return;
            }
            AccountRequestState.field_b = null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1_ref), "ai.B(" + param0 + ')');
        }
    }

    static {
        field_o = "Have fun!";
    }
}
