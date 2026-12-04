/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialogMessagePane extends DequeWidgetContainer implements WidgetActivationListener {
    static String field_u;
    private InteractiveWidget[] field_y;
    static boolean field_t;
    private ProgressMessageDialog field_x;
    private String field_z;
    private int field_v;
    private BitmapFont field_w;
    private int[] field_A;

    DialogMessagePane(ProgressMessageDialog param0, BitmapFont param1, String param2) {
        super(0, 0, 288, 0, (WidgetRenderer) null);
        this.field_v = 0;
        try {
          this.field_x = param0;
          this.field_z = param2;
          this.field_w = param1;
          int var4_int = null != this.field_z ? this.field_w.measureWrappedHeight(this.field_z, 260, this.field_w.maxAscent) : 0;
          this.setBounds(22 + var4_int, 0, 0, 288, (byte) 127);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "jn.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearDialogMessagePaneReference(int param0) {
        if (param0 > -55) {
          java.applet.Applet var2 = (java.applet.Applet) null;
          DialogMessagePane.reloadAppletPage((byte) -63, (java.applet.Applet) null);
        }
        field_u = null;
    }

    final InteractiveWidget addListenerButton(WidgetEventListener param0, int param1, String param2) {
        String stackIn_7_2 = null;
        String stackIn_10_2 = null;
        try {
          InteractiveWidget var4 = new InteractiveWidget(param2, param0);
          var4.field_e = (WidgetRenderer) ((Object) new FramedButtonPainter());
          if (param1 != 17547) {
            String var6 = (String) null;
            this.addListenerButton((WidgetEventListener) null, 91, (String) null);
          }
          int var5 = -2 + this.field_n;
          this.setBounds(34 + this.field_n, 0, 0, this.field_q, (byte) 123);
          var4.setBounds(30, 7, var5, -14 + this.field_q, (byte) 123);
          this.addChild(var4, param1 - 17546);
          InteractiveWidget stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4_ref = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var4_ref;
          StringBuilder stackIn_6_1 = new StringBuilder().append("jn.CA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          StringBuilder stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public final void onWidgetActivated(int param0, InteractiveWidget param1, int param2, int param3, byte param4) {
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          for (int var6_int = 0; var6_int < this.field_v; var6_int++) {
            if (this.field_y[var6_int] == param1) {
              int var7 = this.field_A[var6_int];
              if (var7 == -1) {
                this.field_x.closeDialog((byte) -67);
                break;
              }
              CommonUiArchiveAndFontState.setAccountActionCode(this.field_A[var6_int], 20665);
              break;
            }
          }
          int var6_intLifetime1 = 101 % ((param4 + 27) / 61);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "jn.DA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void queueStartupAchievementStateRequest(int param0) {
        if (param0 != 4) {
          field_t = true;
        }
        if (!RadialSelectorWidget.isOfflineEntrySelected(true) &&
          !InstrumentPatch.field_p) {
          if (HardwareVertexLayout.field_b == null) {
            HardwareVertexLayout.field_b = WidgetAppearanceLayer.queueAchievementStateRequest(false, 4);
          }
          if (HardwareVertexLayout.field_b.field_g) {
            NativeResourceNodeBase.field_n = NativeResourceNodeBase.field_n & ~HardwareVertexLayout.field_b.field_e;
            DraggableWidgetContainer.field_D = DraggableWidgetContainer.field_D | HardwareVertexLayout.field_b.field_e;
            InstrumentPatch.field_p = true;
            HardwareVertexLayout.field_b = null;
          }
        }
    }

    private final void growActions(int param0, int param1) {
        int var6 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (this.field_v >= param1) {
          return;
        }
        InteractiveWidget[] var7 = new InteractiveWidget[param1];
        InteractiveWidget[] var3 = var7;
        int[] var4 = new int[param1];
        for (int var5 = 0; var5 < this.field_v; var5++) {
          var7[var5] = this.field_y[var5];
          var4[var5] = this.field_A[var5];
        }
        this.field_y = var3;
        if (param0 != 1) {
          return;
        }
        this.field_A = var4;
        this.field_v = param1;
    }

    final static void reloadAppletPage(byte param0, java.applet.Applet param1) {
        try {
          String stackIn_12_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              if (param0 < 118) {
                field_t = true;
              }
              String var2 = param1.getDocumentBase().getFile();
              int var3 = var2.indexOf('?');
              String var4 = "reload.ws";
              if (var3 >= 0) {
                var4 = var4 + var2.substring(var3);
              }
              java.net.URL var5 = new java.net.URL(param1.getCodeBase(), var4);
              param1.getAppletContext().showDocument(CheckboxPainter.applyAppletSessionSettingsToUrl(param1, var5, 56), "_self");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              Exception var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            RuntimeException var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            RuntimeException stackIn_11_0 = var2_ref2;
            StringBuilder stackIn_11_1 = new StringBuilder().append("jn.EA(").append(param0).append(',');
            if (param1 == null) {
              stackIn_12_2 = "null";
            } else {
              stackIn_12_2 = "{...}";
            }
            throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void drawWidget(byte param0, int param1, int param2, int param3) {
        if (param0 <= 64) {
          this.field_y = (InteractiveWidget[]) null;
        }
        super.drawWidget((byte) 119, param1, param2, param3);
        this.field_w.drawParagraph(this.field_z, this.field_p + param3 + 14, 10 + this.field_h + param2, this.field_q - 28, this.field_n, 16777215, -1, 0, 0, this.field_w.maxAscent);
    }

    final void addActionButton(int param0, byte param1, String param2) {
        try {
          int var4_int = this.field_v;
          this.growActions(1, 1 + var4_int);
          this.field_y[var4_int] = this.addListenerButton((WidgetEventListener) (this), 17547, param2);
          this.field_A[var4_int] = param0;
          int var5 = -116 % ((param1 - 17) / 58);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "jn.AA(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_u = "Names cannot contain consecutive spaces";
    }
}
