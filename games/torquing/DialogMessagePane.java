/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialogMessagePane extends WidgetContainer implements WidgetActivationListener {
    private int field_J;
    static String field_E;
    private int[] field_H;
    private ProgressMessageDialog field_C;
    private BitmapFont field_G;
    private InteractiveWidget[] field_I;
    private String field_B;

    DialogMessagePane(ProgressMessageDialog param0, BitmapFont param1, String param2) {
        super(0, 0, 288, 0, (WidgetRenderer) null);
        int var4_int = 0;
        this.field_J = 0;
        try {
          this.field_B = param2;
          this.field_G = param1;
          this.field_C = param0;
          var4_int = null != this.field_B ? this.field_G.textHeight(this.field_B, 260, this.field_G.field_x) : 0;
          this.setBounds((byte) -10, 0, 0, 22 + var4_int, 288);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "fo.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void addActionButton(String param0, int param1, int param2) {
        int var4_int = 0;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          var4_int = this.field_J;
          this.growActions(1 + var4_int, (byte) -119);
          this.field_I[var4_int] = this.addListenerButton(param1 - 5177, param0, (WidgetEventListener) (this));
          this.field_H[var4_int] = param2;
          if (param1 != 5177) {
            this.field_I = (InteractiveWidget[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_5_0 = var4;
          stackIn_5_1 = new StringBuilder().append("fo.G(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearDialogMessagePaneStatics(int param0) {
        field_E = null;
        if (param0 != -2) {
          DialogMessagePane.getAccountPassword(-42);
        }
    }

    private final void growActions(int param0, byte param1) {
        int var6 = 0;
        int var7 = Torquing.field_u;
        if (param0 <= this.field_J) {
          return;
        }
        InteractiveWidget[] var8 = new InteractiveWidget[param0];
        InteractiveWidget[] var3 = var8;
        int[] var4 = new int[param0];
        int var5 = 19 / ((-78 - param1) / 36);
        for (var6 = 0; this.field_J > var6; var6++) {
          var8[var6] = this.field_I[var6];
          var4[var6] = this.field_H[var6];
        }
        this.field_I = var3;
        this.field_H = var4;
        this.field_J = param0;
    }

    final static String getAccountPassword(int param0) {
        if (RankingRequestQueue.field_a == ByteArrayPoolSupport.field_b) {
          return MenuBackdropState.field_d;
        }
        if (param0 != 17543) {
          field_E = (String) null;
        }
        return MenuScreenState.field_g;
    }

    final static int greatestCommonDivisor(int param0, byte param1, int param2) {
        if (param0 < 0) {
          return DialogMessagePane.greatestCommonDivisor(-param0, (byte) -74, param2);
        }
        if (0 > param2) {
          return DialogMessagePane.greatestCommonDivisor(param0, (byte) -93, -param2);
        }
        if (param0 < param2) {
          return DialogMessagePane.greatestCommonDivisor(param2, (byte) -46, param0);
        }
        if (param2 == 0) {
          return param0;
        }
        if (param1 > -15) {
          DialogMessagePane.greatestCommonDivisor(104, (byte) -106, -117);
        }
        return DialogMessagePane.greatestCommonDivisor(param2, (byte) -71, param0 % param2);
    }

    final void drawWidget(int param0, byte param1, int param2, int param3) {
        super.drawWidget(param0, (byte) -29, param2, param3);
        this.field_G.drawParagraph(this.field_B, this.x + (param3 + 14), this.y + (param2 + 10), this.width - 28, this.height, 16777215, -1, 0, 0, this.field_G.field_x);
        if (param1 >= -7) {
          WidgetEventListener var6 = (WidgetEventListener) null;
          this.addListenerButton(92, (String) null, (WidgetEventListener) null);
        }
    }

    public final void onWidgetActivated(byte param0, InteractiveWidget param1, int param2, int param3, int param4) {
        int var6_int = 0;
        int var7 = 0;
        int var8 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var8 = Torquing.field_u;
        try {
          for (var6_int = 0; var6_int < this.field_J; var6_int++) {
            if (param1 != this.field_I[var6_int]) {
              continue;
            }
            var7 = this.field_H[var6_int];
            if (-1 == var7) {
              this.field_C.closeDialog(true);
            } else {
              TextureSampleOperation.setPendingAccountAction(128, this.field_H[var6_int]);
            }
            break;
          }
          if (param0 > -85) {
            this.growActions(-79, (byte) -81);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_14_0 = var6;
          stackIn_14_1 = new StringBuilder().append("fo.NA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final InteractiveWidget addListenerButton(int param0, String param1, WidgetEventListener param2) {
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
          var4 = new InteractiveWidget(param1, param2);
          var4.renderer = (WidgetRenderer) ((Object) new ThemedButtonRenderer());
          var5 = -2 + this.height;
          this.setBounds((byte) 127, param0, 0, 34 + this.height, this.width);
          var4.setBounds((byte) -42, 7, var5, 30, -14 + this.width);
          this.addChild(var4, -6938);
          stackIn_1_0 = var4;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_4_0 = var4_ref;
          stackIn_4_1 = new StringBuilder().append("fo.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    static {
        field_E = "Cancel";
    }
}
