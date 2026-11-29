/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RegistrationAgreementPane extends DequeWidgetContainer implements TextHotspotListener, WidgetActivationListener {
    private AccountCreationResultPanel field_F;
    private RichTextWidget field_B;
    static PcmStreamMixer field_G;
    private InteractiveWidget field_E;
    static int field_C;

    public final void onWidgetActivated(int param0, int param1, int param2, int param3, InteractiveWidget param4) {
        String discarded$1 = null;
        RuntimeException var6 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 215535458) {
            discarded$1 = this.getAgreementLinkClosingTag(-91);
          }
          if (this.field_E != param4) {
            return;
          }
          DelegatingCanvas.loginAfterAccountCreation((byte) 95);
          this.field_F.closeDialog(true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_8_0 = var6;
          stackIn_8_1 = new StringBuilder().append("kg.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    RegistrationAgreementPane(AccountCreationResultPanel param0) {
        super(0, 0, 288, 0, (WidgetRenderer) null);
        String var7 = null;
        int var3 = 0;
        DefaultTextWidgetRenderer var4 = null;
        int var5 = 0;
        int var6 = 0;
        try {
          this.field_F = param0;
          this.field_E = new InteractiveWidget(WidgetStateStyle.field_h, (WidgetEventListener) null);
          this.field_E.field_i = (WidgetRenderer) ((Object) new TintedButtonPainter());
          var7 = MouseInputHandler.substituteIndexedPlaceholders(new String[]{this.getAgreementLinkOpeningTag(true), this.getAgreementLinkClosingTag(-6724)}, AccountNameAvailabilityValidator.field_p, false);
          var3 = 20;
          var4 = new DefaultTextWidgetRenderer(ResizableModalDialog.field_Q, 0, 0, 0, 0, 16777215, -1, 3, 0, ResizableModalDialog.field_Q.field_E, -1, 2147483647, true);
          this.field_B = new RichTextWidget(var7, var4);
          this.field_B.field_q = "";
          this.field_B.setHotspotTooltip(EncryptedBufferWriter.field_b, 0, -27371);
          this.field_B.setHotspotTooltip(EncryptedBufferWriter.field_b, 1, -27371);
          this.field_B.field_j = -40 + this.field_j;
          this.field_B.field_r = (WidgetEventListener) (this);
          this.field_B.setTextBounds(26, var3, -2, this.field_j - 40);
          var3 = var3 + (this.field_B.field_v + 15);
          this.addChild((byte) 87, this.field_B);
          var5 = 4;
          var6 = 200;
          this.field_E.setBounds(40, var6, true, var3, 300 - var6 >> 1);
          this.field_E.field_r = (WidgetEventListener) (this);
          this.addChild((byte) -127, this.field_E);
          this.setBounds(var5 + (55 + var3), 300, true, 0, 0);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "kg.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    private final String getAgreementLinkClosingTag(int param0) {
        if (param0 != -6724) {
          return (String) null;
        }
        return "</col></u>";
    }

    final static String readServerMessageText(int param0) {
        if (param0 != 0) {
          return (String) null;
        }
        return IntroAnimationDecoder.field_a.readString(false);
    }

    public final void onTextHotspotActivated(int param0, RichTextWidget param1, int param2, int param3) {
        RuntimeException var5 = null;
        int var6 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Lexicominos.field_L ? 1 : 0;
        try {
          if (param0 <= 50) {
            field_C = 110;
          }
          if (param2 == 0) {
            AchievementSubmissionQueue.requestAccountPage("terms.ws", (byte) -95);
            return;
          }
          if (param2 == 1) {
            AchievementSubmissionQueue.requestAccountPage("privacy.ws", (byte) 102);
            return;
          }
          if (param2 != 2) {
            return;
          }
          AchievementSubmissionQueue.requestAccountPage("conduct.ws", (byte) 127);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("kg.IA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 300) {
          return;
        }
        field_G = null;
    }

    private final String getAgreementLinkOpeningTag(boolean param0) {
        if (!param0) {
          return (String) null;
        }
        return "<u=2164A2><col=2164A2>";
    }

    final boolean handleKey(char param0, int param1, UiWidget param2, byte param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_7_0 = false;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, (byte) -87)) {
            return true;
          }
          var5_int = -81 % ((-13 - param3) / 55);
          if (param1 == 98) {
            stackIn_7_0 = this.focusPreviousChild(0, param2);
            return stackIn_7_0;
          }
          if (99 != param1) {
            return false;
          }
          stackIn_10_0 = this.focusNextChild((byte) 119, param2);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_15_0 = var5;
          stackIn_15_1 = new StringBuilder().append("kg.P(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_C = 480;
    }
}
