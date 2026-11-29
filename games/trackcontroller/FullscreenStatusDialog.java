/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenStatusDialog extends ResizableModalDialog implements ButtonListener {
    private ButtonWidget field_S;
    static int field_T;
    static double field_U;
    static PlatformTask field_V;

    public static void resetStaticState(boolean param0) {
        if (!param0) {
          field_U = 0.7922077777637492;
          field_V = null;
          return;
        }
        field_V = null;
    }

    private final ButtonWidget createCloseButton(int param0, String param1, WidgetEventListener param2) {
        ButtonWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        ButtonWidget stackIn_2_0 = null;
        ButtonWidget stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 23879) {
            stackIn_2_0 = (ButtonWidget) null;
            return stackIn_2_0;
          }
          var4 = new ButtonWidget(param1, param2);
          var4.field_y = (WidgetRenderer) ((Object) new SpriteBackedButtonRenderer());
          var5 = this.field_u - 6;
          this.field_u = this.field_u + 38;
          var4.setBounds(30, -3050, var5, -30 + this.field_x, 15);
          this.addChild(false, var4);
          this.refreshLayout(110);
          stackIn_4_0 = var4;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_7_0 = var4_ref;
          stackIn_7_1 = new StringBuilder().append("w.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public final void onWidgetActivated(ButtonWidget param0, int param1, int param2, int param3, int param4) {
        RuntimeException var6 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param4 != -27322) {
            return;
          }
          if (param0 != this.field_S) {
            return;
          }
          this.closeStatusNotice(0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_8_0 = var6;
          stackIn_8_1 = new StringBuilder().append("w.A(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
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
          if (param1 == PendingBytePairRequest.field_l) {
            var3 = WhirlpoolDigest.field_c;
          } else {
            if (param1 != DelegatingCanvas.field_b) {
              if (param1 == AsyncUrlDownload.field_e) {
                this.field_u = this.field_u + 30;
                var3 = MeshMaterial.field_e;
              }
            } else {
              var3 = DraggableWidgetContainer.field_O;
              this.field_u = this.field_u + 10;
              if (DisplayModeAndClientState.isAdaptiveResizeAvailable(120)) {
                this.field_u = this.field_u + 20;
                var3 = MidiPlayer.field_A;
              }
            }
          }
          var4 = new UiWidget((String) (var3), (WidgetEventListener) null);
          var4.field_m = 50;
          var4.field_x = this.field_x;
          var4.field_u = 80;
          var4.field_p = 0;
          var4.field_y = (WidgetRenderer) ((Object) new DefaultTextWidgetRenderer(InterfaceFontAndSpriteResources.field_a, 10, 10, 0, 10, 16777215, -1, 1, 0, 16, 0, 0, true));
          this.addChild(false, var4);
          this.field_S = this.createCloseButton(23879, MovingBlock.field_k, (WidgetEventListener) (this));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("w.<init>(");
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
          throw LevelGrid.toClientException((Throwable) (stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    private final void closeStatusNotice(int param0) {
        if (!this.field_E) {
          return;
        }
        this.field_E = false;
        if (param0 != 0) {
          ButtonWidget var3 = (ButtonWidget) null;
          this.onWidgetActivated((ButtonWidget) null, -7, -55, -15, 33);
        }
    }

    static {
        field_U = 0.0;
    }
}
