/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenStatusDialog extends ResizableModalDialog implements WidgetActivationListener {
    private InteractiveWidget field_V;
    static IntrusiveDeque field_Q;
    static java.math.BigInteger field_S;
    static String field_U;

    public final void onWidgetActivated(byte param0, int param1, int param2, int param3, InteractiveWidget param4) {
        try {
          if (param4 == this.field_V) {
            this.closeStatusNotice(15);
          }
          int var6_int = 52 / ((param0 - 83) / 36);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "gn.BA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static void resetSessionMenu(boolean param0) {
        ClientSessionPacketSupport.field_a = null;
        OffsetEntityTile.field_r = null;
        SpiderTallyStep.field_h = param0 ? true : false;
        NameCheckAndPixelEffects.field_a = null;
        ClientClockSupport.field_c = null;
    }

    public static void clearStaticReferences(boolean param0) {
        field_U = null;
        if (param0) {
          field_U = (String) null;
          field_Q = null;
          field_S = null;
          return;
        }
        field_Q = null;
        field_S = null;
    }

    private final InteractiveWidget createCloseButton(WidgetEventListener param0, String param1, byte param2) {
        InteractiveWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        InteractiveWidget stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new InteractiveWidget(param1, param0);
          var4.field_i = (WidgetRenderer) ((Object) new TintedFrameButtonRenderer());
          var5 = this.field_f - 6;
          if (param2 <= 115) {
            field_Q = (IntrusiveDeque) null;
          }
          this.field_f = this.field_f + 38;
          var4.setBounds(30, 15, var5, -16 + (-14 + this.field_g), (byte) -52);
          this.addChild(var4, -20);
          this.refreshLayout(-30);
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("gn.U(");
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
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void closeStatusNotice(int param0) {
        if (!this.field_C) {
          return;
        }
        if (param0 == 15) {
          this.field_C = false;
          return;
        }
        this.field_V = (InteractiveWidget) null;
        this.field_C = false;
    }

    FullscreenStatusDialog(ModalDialogHost param0, FullscreenNoticeType param1) {
        super(param0, 200, 150);
        Object var3 = null;
        Object stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        UiWidget var4 = null;
        try {
          var3 = null;
          if (NetworkGameClient.field_w == param1) {
            var3 = field_U;
          } else {
            if (ModalDialog.field_A == param1) {
              this.field_f = this.field_f + 10;
              var3 = NameSuggestionsPanel.field_C;
              if (ClientSessionPacketSupport.isGameServiceReady(100)) {
                var3 = CipherPacketBuffer.field_n;
                this.field_f = this.field_f + 20;
              }
            } else {
              if (param1 == SpiderRevealStep.field_r) {
                var3 = BallClearingBonus.field_i;
                this.field_f = this.field_f + 30;
              }
            }
          }
          var4 = new UiWidget((String) (var3), (WidgetEventListener) null);
          var4.field_g = this.field_g;
          var4.field_r = 0;
          var4.field_f = 80;
          var4.field_j = 50;
          var4.field_i = (WidgetRenderer) ((Object) new DefaultTextWidgetRenderer(BombClearingBonus.field_i, 10, 10, 0, 10, 16777215, -1, 1, 0, 16, 0, 0, true));
          this.addChild(var4, 125);
          this.field_V = this.createCloseButton((WidgetEventListener) (this), SpiderAttackPlayerAnimation.field_o, (byte) 118);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("gn.<init>(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) (stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static boolean pollLoginRetryReadiness(boolean param0) {
        if (param0) {
          field_S = (java.math.BigInteger) null;
          return BufferedSocket.scheduleLoginRetry((byte) -23);
        }
        return BufferedSocket.scheduleLoginRetry((byte) -23);
    }

    static {
        field_Q = new IntrusiveDeque();
        field_S = new java.math.BigInteger("65537");
        field_U = "Unfortunately your configuration doesn't support fullscreen mode. You could try restarting your browser and using the signed applet.";
    }
}
