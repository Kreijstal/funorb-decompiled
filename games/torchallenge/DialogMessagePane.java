/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialogMessagePane extends DequeWidgetContainer implements WidgetActivationListener {
    private BitmapFont field_P;
    static int[] field_S;
    static int field_N;
    private String field_Q;
    private ProgressMessageDialog field_J;
    private int field_M;
    private InteractiveWidget[] field_O;
    static boolean field_R;
    private int[] field_K;
    static volatile int field_L;

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 != 15638) {
          DialogMessagePane.clearDeclaredStaticReferences(-59);
        }
        field_S = null;
    }

    final void drawWidget(int param0, int param1, boolean param2, int param3) {
        super.drawWidget(param0, param1, param2, param3);
        this.field_P.drawParagraph(this.field_Q, 14 + this.field_m + param1, param0 - (-this.field_i - 10), this.field_p - 28, this.field_l, 16777215, -1, 0, 0, this.field_P.field_x);
    }

    private final void growActions(int param0, boolean param1) {
        int var5 = 0;
        int var6 = TorChallenge.field_F ? 1 : 0;
        if (this.field_M >= param0) {
          return;
        }
        InteractiveWidget[] var7 = new InteractiveWidget[param0];
        InteractiveWidget[] var3 = var7;
        if (!param1) {
          this.field_M = 16;
        }
        int[] var4 = new int[param0];
        for (var5 = 0; var5 < this.field_M; var5++) {
          var7[var5] = this.field_O[var5];
          var4[var5] = this.field_K[var5];
        }
        this.field_O = var3;
        this.field_K = var4;
        this.field_M = param0;
    }

    DialogMessagePane(ProgressMessageDialog param0, BitmapFont param1, String param2) {
        super(0, 0, 288, 0, (WidgetRenderer) null);
        int var4_int = 0;
        this.field_M = 0;
        try {
          this.field_Q = param2;
          this.field_P = param1;
          this.field_J = param0;
          var4_int = this.field_Q == null ? 0 : this.field_P.textHeight(this.field_Q, 260, this.field_P.field_x);
          this.setBounds((byte) 106, 0, 22 + var4_int, 288, 0);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "sj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void addActionButton(int param0, int param1, String param2) {
        int var4_int = 0;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          var4_int = this.field_M;
          this.growActions(var4_int + 1, true);
          this.field_O[var4_int] = this.addListenerButton((byte) 46, (WidgetEventListener) (this), param2);
          this.field_K[var4_int] = param0;
          if (param1 != 2083) {
            field_N = 89;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_5_0 = var4;
          stackIn_5_1 = new StringBuilder().append("sj.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, boolean param4) {
        int var6_int = 0;
        int var7 = 0;
        int var8 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var8 = TorChallenge.field_F ? 1 : 0;
        try {
          for (var6_int = 0; this.field_M > var6_int; var6_int++) {
            if (this.field_O[var6_int] != param0) {
              continue;
            }
            var7 = this.field_K[var6_int];
            if (var7 != -1) {
              TextFieldFrameRenderer.setPendingAccountDialogAction(!param4, this.field_K[var6_int]);
            } else {
              this.field_J.closeDialog(77);
            }
            break;
          }
          if (param4) {
            field_R = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_16_0 = var6;
          stackIn_16_1 = new StringBuilder().append("sj.A(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final InteractiveWidget addListenerButton(byte param0, WidgetEventListener param1, String param2) {
        InteractiveWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        InteractiveWidget var6 = null;
        InteractiveWidget stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 46) {
            var6 = (InteractiveWidget) null;
            this.onWidgetActivated((InteractiveWidget) null, 51, -46, 106, false);
          }
          var4 = new InteractiveWidget(param2, param1);
          var4.field_q = (WidgetRenderer) ((Object) new ButtonSpriteRenderer());
          var5 = -2 + this.field_l;
          this.setBounds((byte) 112, 0, 34 + this.field_l, this.field_p, 0);
          var4.setBounds((byte) 127, 7, 30, -14 + this.field_p, var5);
          this.addChild(0, var4);
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("sj.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    static {
        field_N = 0;
        field_S = new int[8192];
        field_R = false;
        field_L = 0;
    }
}
