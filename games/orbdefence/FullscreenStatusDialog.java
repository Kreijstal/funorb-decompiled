/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenStatusDialog extends ResizableModalDialog implements WidgetActivationListener {
    static int field_Q;
    private InteractiveWidget field_P;
    static int[] field_O;
    static int field_N;

    final static void configureClientNoticeTheme(int param0, int param1, int param2, int param3, int param4, int param5, int param6, BitmapFont param7, BitmapFont param8, int param9, int param10, int param11, NineSliceFrame param12, int param13, int param14, NineSliceFrame param15, int param16, NineSliceFrame param17, int param18, int param19, int param20) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var21 = null;
        try {
          DequeWidgetContainer.configureNoticeTextMetrics(0, param8, param7, param13);
          GameMenuState.setNoticeTextMetrics(-101, param3, param10, param9, param1);
          ViewportSizingController.setDrawingCenter(param11, param18, 249);
          if (param16 >= -78) {
            return;
          }
          GameReadinessSupport.configureNoticeFrameStyle(param2, param5, param12, param15, param20, -81);
          EmailValidationError.configureNoticeFrameLayout(false, param4, param6, param17);
          StagedArchiveLoader.setNoticeTextColors(0, param14, param19, param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var21 = decompiledCaughtException;
          stackIn_6_0 = var21;
          stackIn_6_1 = new StringBuilder().append("gg.O(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param8 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',');
          if (param12 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param13).append(',').append(param14).append(',');
          if (param15 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param16).append(',');
          if (param17 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param18).append(',').append(param19).append(',').append(param20).append(')').toString());
        }
    }

    final static void attachMouseListeners(byte param0, java.awt.Component param1) {
        try {
          param1.addMouseListener(DefenceGameView.field_q);
          param1.addMouseMotionListener(DefenceGameView.field_q);
          param1.addFocusListener(DefenceGameView.field_q);
          if (param0 != -56) {
            field_Q = 118;
          }
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "gg.H(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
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
          if (ClientNoticeArtwork.field_a == param1) {
            var3 = StripedProgressWidget.field_C;
          } else {
            if (EmailLoginCredentials.field_d == param1) {
              this.field_r = this.field_r + 10;
              var3 = FocusedCheckboxPainter.field_a;
              if (MusicPatchEnvelope.canUseAdaptiveCanvasSize(-38)) {
                var3 = AccountRequestState.field_a;
                this.field_r = this.field_r + 20;
              }
            } else {
              if (param1 == GuestLoginAndTutorialState.field_c) {
                var3 = AppletSessionCookieSupport.field_a;
                this.field_r = this.field_r + 30;
              }
            }
          }
          var4 = new UiWidget((String) (var3), (WidgetEventListener) null);
          var4.field_n = 50;
          var4.field_m = this.field_m;
          var4.field_r = 80;
          var4.field_s = 0;
          var4.field_j = (WidgetRenderer) ((Object) new DefaultTextWidgetRenderer(StandardContentDialog.field_bb, 10, 10, 0, 10, 16777215, -1, 1, 0, 16, 0, 0, true));
          this.addChild(var4, (byte) 74);
          this.field_P = this.createCloseButton(GameSocketAndNoticeTextSupport.field_d, 6, (WidgetEventListener) (this));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("gg.<init>(");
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
          throw DraggableWidgetContainer.wrapClientException((Throwable) (stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    public static void resetStaticState(boolean param0) {
        if (!param0) {
          field_N = 83;
          field_O = null;
          return;
        }
        field_O = null;
    }

    public final void onWidgetActivated(byte param0, int param1, int param2, InteractiveWidget param3, int param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6_int = -74 % ((param0 + 3) / 62);
          if (param3 != this.field_P) {
            return;
          }
          this.closeStatusNotice(126);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_6_0 = var6;
          stackIn_6_1 = new StringBuilder().append("gg.M(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param4).append(')').toString());
        }
    }

    private final void closeStatusNotice(int param0) {
        if (!this.field_A) {
          return;
        }
        int var2 = -69 / ((param0 - 52) / 48);
        this.field_A = false;
    }

    private final InteractiveWidget createCloseButton(String param0, int param1, WidgetEventListener param2) {
        InteractiveWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        InteractiveWidget stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new InteractiveWidget(param0, param2);
          var4.field_j = (WidgetRenderer) ((Object) new ThreeSliceButtonPainter());
          var5 = this.field_r - param1;
          this.field_r = this.field_r + 38;
          var4.setBounds(15, var5, 30, (byte) -90, -14 + this.field_m - 16);
          this.addChild(var4, (byte) 74);
          this.refreshLayout(-26385);
          stackIn_1_0 = var4;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_4_0 = var4_ref;
          stackIn_4_1 = new StringBuilder().append("gg.N(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    static {
        field_Q = 0;
    }
}
