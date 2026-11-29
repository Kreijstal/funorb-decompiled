/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialogMessagePane extends DequeWidgetContainer implements WidgetActivationListener {
    private int[] field_P;
    static int[] field_N;
    private int field_R;
    private InteractiveWidget[] field_M;
    private BitmapFont field_Q;
    static String field_K;
    static String field_O;
    static CsvAndClientPacketSupport[] field_S;
    private String field_L;
    private ProgressMessageDialog field_J;
    static String field_I;

    public final void onWidgetActivated(int param0, byte param1, InteractiveWidget param2, int param3, int param4) {
        int var6_int = 0;
        int var7 = 0;
        int var8 = MinerDisturbance.field_ab;
        try {
          for (var6_int = 0; var6_int < this.field_R; var6_int++) {
            if (this.field_M[var6_int] == param2) {
              var7 = this.field_P[var6_int];
              if (var7 == -1) {
                this.field_J.closeDialog(2121792);
                break;
              }
              AlphaWidgetContainer.setAccountDialogAction(this.field_P[var6_int], 3);
              break;
            }
          }
          if (param1 != 6) {
            this.field_J = (ProgressMessageDialog) null;
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "fm.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    final InteractiveWidget addListenerButton(String param0, int param1, WidgetEventListener param2) {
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
          var4 = new InteractiveWidget(param0, param2);
          if (param1 <= 28) {
            this.field_P = (int[]) null;
          }
          var4.field_A = (WidgetRenderer) ((Object) new TintedButtonRenderer());
          var5 = -2 + this.field_q;
          this.setBounds(this.field_q + 34, -88, 0, this.field_v, 0);
          var4.setBounds(30, -89, 7, -14 + this.field_v, var5);
          this.addChild(-1, var4);
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("fm.E(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static boolean haveAllMineHintsBeenSeen(byte param0) {
        int var1 = 99 / ((-61 - param0) / 56);
        return LabeledWidgetContainer.countSeenMineHints((byte) 111) == 35 ? true : false;
    }

    final void drawWidget(byte param0, int param1, int param2, int param3) {
        super.drawWidget(param0, param1, param2, param3);
        this.field_Q.drawParagraph(this.field_L, this.field_u + param1 + 14, param2 + this.field_t + 10, this.field_v - 28, this.field_q, 16777215, -1, 0, 0, this.field_Q.field_I);
    }

    final static void returnToMineMenu(byte param0) {
        EditableTextField.field_L = -640;
        if (param0 != 81) {
          return;
        }
        MarkerSliderRenderer.field_d = false;
        MineMusicSelection.field_c = false;
        PlaceEffluviumOreEditorTool.field_a = false;
    }

    DialogMessagePane(ProgressMessageDialog param0, BitmapFont param1, String param2) {
        super(0, 0, 288, 0, (WidgetRenderer) null);
        int var4_int = 0;
        this.field_R = 0;
        try {
          this.field_L = param2;
          this.field_Q = param1;
          this.field_J = param0;
          var4_int = this.field_L == null ? 0 : this.field_Q.textHeight(this.field_L, 260, this.field_Q.field_I);
          this.setBounds(var4_int + 22, -93, 0, 288, 0);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "fm.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        if (param0 != -123) {
          field_N = (int[]) null;
        }
        field_K = null;
        field_I = null;
        field_S = null;
        field_N = null;
        field_O = null;
    }

    final static void handleCountryListResponse(String param0, boolean param1) {
        try {
          if (param1) {
            DialogMessagePane.clearDeclaredStaticReferences((byte) -36);
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "fm.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void addActionButton(int param0, String param1, int param2) {
        int var4_int = 0;
        try {
          var4_int = this.field_R;
          this.growActions(-32164, var4_int + 1);
          this.field_M[var4_int] = this.addListenerButton(param1, 35, (WidgetEventListener) (this));
          if (param2 > -55) {
            field_I = (String) null;
          }
          this.field_P[var4_int] = param0;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "fm.G(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    private final void growActions(int param0, int param1) {
        int var5 = 0;
        int var6 = MinerDisturbance.field_ab;
        if (param0 != -32164) {
          return;
        }
        if (this.field_R >= param1) {
          return;
        }
        InteractiveWidget[] var7 = new InteractiveWidget[param1];
        InteractiveWidget[] var3 = var7;
        int[] var4 = new int[param1];
        for (var5 = 0; var5 < this.field_R; var5++) {
          var7[var5] = this.field_M[var5];
          var4[var5] = this.field_P[var5];
        }
        this.field_P = var4;
        this.field_R = param1;
        this.field_M = var3;
    }

    static {
        int var0 = 0;
        field_S = new CsvAndClientPacketSupport[255];
        field_O = "Ranking: Insipid Explorer";
        field_N = new int[4];
        field_K = "Need more lift? Grab this handy jetpack! Hold <img=25> and <img=17> to rocket into the skies! Comes with 2 year warantee to offset the volatile nature of the device.";
        for (var0 = 0; field_S.length > var0; var0++) {
          field_S[var0] = new CsvAndClientPacketSupport();
        }
        field_I = "Your email address is used to identify this account";
    }
}
