/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenStatusDialog extends ResizableModalDialog implements WidgetActivationListener {
    private InteractiveWidget field_P;
    static int field_U;
    static IntrusiveDeque field_T;
    static LoginCredentials field_V;
    static ClientConnectionState field_Q;
    static boolean field_S;
    static String field_W;
    static int field_R;

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, int param4) {
        InteractiveWidget discarded$1 = null;
        RuntimeException var6 = null;
        WidgetEventListener var7 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 17) {
            var7 = (WidgetEventListener) null;
            discarded$1 = this.createCloseButton((String) null, (WidgetEventListener) null, 33);
          }
          if (param0 != this.field_P) {
            return;
          }
          this.closeStatusNotice(param1 - 28606);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_7_0 = var6;
          stackIn_7_1 = new StringBuilder().append("ll.MA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_V = null;
        field_Q = null;
        field_W = null;
        if (param0 != 5) {
          return;
        }
        field_T = null;
    }

    final static int pollFullscreenStatusOverlayAction(int param0) {
        int stackIn_29_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        long var4 = 0L;
        int var6 = 0;
        int var7 = 0;
        var7 = Transmogrify.field_A ? 1 : 0;
        try {
          var1_int = 0;
          var2 = 0;
          while (NamedSpriteLoader.pollKeyEvent(-10)) {
            SecondaryLinkDeque.field_c.handleVerticalNavigation((byte) -6);
            if (SecondaryLinkDeque.field_c.isAlternateActivationRequested(31552)) {
              var1_int = 1;
            }
            if (ClientExceptionFactory.field_d != 13) {
              continue;
            }
            var2 = 1;
          }
          SecondaryLinkDeque.field_c.updatePointerSelection(-112, IntrusiveDequeIterator.findOverlayItemAtPoint(196077633, TextLineMetrics.field_b, LoginCredentialType.field_c), IntrusiveDequeIterator.findOverlayItemAtPoint(196077633, PacketBuffer.field_j, SecondaryLinkDeque.field_a));
          if (SecondaryLinkDeque.field_c.isAlternateActivationRequested(31552)) {
            var1_int = 1;
          }
          var3 = 0;
          if (var1_int != 0 &&
            SecondaryLinkDeque.field_c.field_d >= 0) {
            var3 = AccountServiceResult.field_d[SecondaryLinkDeque.field_c.field_d];
            if (var3 == 2) {
              ClientAppletAndStartupResources.resetOverlayModeResources(false);
            } else if (var3 == 5) {
              ClientAppletAndStartupResources.resetOverlayModeResources(false);
            }
          } else {
            if (var2 != 0 &&
              EmailValidationError.field_a != 2) {
              ClientAppletAndStartupResources.resetOverlayModeResources(false);
            }
          }
          if (param0 < 107) {
            field_W = (String) null;
          }
          if (0 == var3 &&
            EmailValidationError.field_a == 2) {
            var4 = -RasterClipAndTutorialResources.field_c + ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0);
            var6 = (int)((-var4 + 10999L) / 1000L);
            if (var6 <= 0) {
              DynamicTextParameterType.showGameOverlay((byte) 79, true, 5);
              var3 = 2;
            }
          }
          stackIn_29_0 = var3;
          return stackIn_29_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1), "ll.AA(" + param0 + ')');
        }
    }

    private final void closeStatusNotice(int param0) {
        if (!this.field_A) {
          return;
        }
        if (param0 == -28589) {
          this.field_A = false;
          return;
        }
        FullscreenStatusDialog.pollFullscreenStatusOverlayAction(109);
        this.field_A = false;
    }

    FullscreenStatusDialog(ModalDialogHost param0, FullscreenNoticeType param1) {
        super(param0, 200, 150);
        Object var3 = null;
        UiWidget var4 = null;
        Object stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = null;
          if (param1 != BorderedTextFieldPainter.field_o) {
            if (SingleChildWidgetContainer.field_w == param1) {
              this.field_h = this.field_h + 10;
              var3 = WhirlpoolAndFullscreenPrompt.field_b;
              if (ClientConnectionState.canUseAdaptiveWindowSize(-106)) {
                this.field_h = this.field_h + 20;
                var3 = ClientClockAndArchiveSupport.field_a;
              }
            } else {
              if (RegistrationAgreementPane.field_A == param1) {
                var3 = FullscreenFocusCanvas.field_e;
                this.field_h = this.field_h + 30;
              }
            }
          } else {
            var3 = MusicPatchEnvelope.field_m;
          }
          var4 = new UiWidget((String) (var3), (WidgetEventListener) null);
          var4.field_l = this.field_l;
          var4.field_p = 0;
          var4.field_h = 80;
          var4.field_n = 50;
          var4.field_q = (WidgetRenderer) ((Object) new DefaultTextWidgetRenderer(MenuSelectionInput.field_i, 10, 10, 0, 10, 16777215, -1, 1, 0, 16, 0, 0, true));
          this.addChild(var4, (byte) -82);
          this.field_P = this.createCloseButton(MeshMaterial.field_a, (WidgetEventListener) (this), -3);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("ll.<init>(");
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
          throw ClientExceptionFactory.wrapClientException((Throwable) (stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    private final InteractiveWidget createCloseButton(String param0, WidgetEventListener param1, int param2) {
        InteractiveWidget discarded$1 = null;
        InteractiveWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        WidgetEventListener var6 = null;
        InteractiveWidget stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new InteractiveWidget(param0, param1);
          var4.field_q = (WidgetRenderer) ((Object) new ActionButtonRenderer());
          var5 = -6 + this.field_h;
          this.field_h = this.field_h + 38;
          var4.setBounds(-91, var5, 15, -14 + (this.field_l - 16), 30);
          this.addChild((UiWidget) (var4), (byte) -114);
          if (param2 != -3) {
            var6 = (WidgetEventListener) null;
            discarded$1 = this.createCloseButton((String) null, (WidgetEventListener) null, 24);
          }
          this.refreshLayout((byte) 69);
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("ll.W(");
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
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(')').toString());
        }
    }

    final static boolean isFullscreenStatusOverlayActive(boolean param0) {
        if (!param0) {
          FullscreenStatusDialog.isFullscreenStatusOverlayActive(true);
          return MusicPatchPcmStream.field_n;
        }
        return MusicPatchPcmStream.field_n;
    }

    static {
        field_V = null;
        field_T = new IntrusiveDeque();
        field_W = "<u>Tutorial: lesson 2<br>A full game has 10 rounds. Reusing tiles causes their value to rise. If you use the bonus tile, it doubles your word score.<br><br>Make a second word, trying to use the bonus tile:<br><img=0>";
        field_R = 0;
        field_Q = new ClientConnectionState();
    }
}
