/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NameSuggestionsPanel extends DequeWidgetContainer implements WidgetActivationListener {
    private InteractiveWidget[] field_N;
    static int[] field_J;
    private NameSuggestionListener field_I;
    private String[] field_O;
    static String field_P;
    static boolean field_L;
    static ResourceArchive field_Q;
    static String field_K;
    static Sprite field_M;

    public static void clearDeclaredStaticReferences(int param0) {
        field_J = null;
        field_K = null;
        if (param0 != -2638) {
          NameSuggestionsPanel.getTicksSinceKeyboardInput(115);
        }
        field_M = null;
        field_P = null;
        field_Q = null;
    }

    final void setNameSuggestions(byte param0, String[] param1) {
        int var4_int = 0;
        int var6 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        UnderlinedLinkRenderer var4 = null;
        int var5 = 0;
        int var7 = 0;
        var7 = MinerDisturbance.field_ab;
        try {
          this.field_G.clear((byte) 55);
          if (param1 != null &&
            param1.length != 0) {
            var3_int = param1.length;
            this.field_O = new String[var3_int];
            for (var4_int = 0; var3_int > var4_int; var4_int++) {
              this.field_O[var4_int] = MineDebrisParticle.formatBase37DisplayName((CharSequence) ((Object) param1[var4_int]), false).replace(' ', ' ');
            }
            var4 = new UnderlinedLinkRenderer(FinishEditingAction.field_d, 0, 1);
            var5 = -58 % ((-20 - param0) / 54);
            this.field_N = new InteractiveWidget[1 + var3_int];
            for (var6 = 0; var6 < var3_int; var6++) {
              this.field_N[var6] = new InteractiveWidget(this.field_O[var6], (WidgetEventListener) (this));
              this.field_N[var6].field_A = (WidgetRenderer) ((Object) var4);
              this.field_N[var6].field_n = DiskArchiveRequest.field_I;
              this.field_N[var6].setBounds(15, -52, 0, 80, 20 + var6 * 16);
              this.addChild(-1, this.field_N[var6]);
            }
            this.field_N[var3_int] = new InteractiveWidget(ReflectionCheckRequest.field_t, (WidgetEventListener) (this));
            this.field_N[var3_int].field_A = (WidgetRenderer) ((Object) var4);
            this.field_N[var3_int].setBounds(15, -112, 0, 100, 16 * (var3_int + 1) + 20);
            this.addChild(-1, this.field_N[var3_int]);
            return;
          }
          this.field_O = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("ei.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final static int getTicksSinceKeyboardInput(int param0) {
        if (param0 != 0) {
          NameSuggestionsPanel.clearDeclaredStaticReferences(116);
        }
        return LoginCredentials.field_b;
    }

    final void drawWidget(byte param0, int param1, int param2, int param3) {
        super.drawWidget(param0, param1, param2, param3);
        if (param3 != 0) {
          return;
        }
        BitmapFont var5 = FinishEditingAction.field_d;
        if (null != this.field_O) {
          var5.drawParagraph(AgeValidator.field_i, param1 + this.field_u, this.field_t + param2, this.field_v, 20, 16777215, -1, 0, 0, var5.field_E + var5.field_I);
        }
    }

    NameSuggestionsPanel(NameSuggestionListener param0) {
        super(0, 0, 0, 0, (WidgetRenderer) null);
        try {
          this.field_I = param0;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "ei.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean handleKey(char param0, UiWidget param1, byte param2, int param3) {
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param3 == 98) {
            stackIn_6_0 = this.focusPreviousChild(param1, param2 ^ -79);
            return stackIn_6_0;
          }
          if (param3 != 99) {
            return false;
          }
          stackIn_9_0 = this.focusNextChild(param1, (byte) 12);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("ei.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public final void onWidgetActivated(int param0, byte param1, InteractiveWidget param2, int param3, int param4) {
        int var6_int = 0;
        int var7 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = MinerDisturbance.field_ab;
        try {
          var6_int = 0;
          if (param1 != 6) {
            this.field_N = (InteractiveWidget[]) null;
          }
          while (var6_int < this.field_O.length) {
            if (param2 == this.field_N[var6_int]) {
              this.field_I.onNameSuggestionSelected(this.field_O[var6_int], param1 ^ -105);
            }
            var6_int++;
          }
          if (this.field_N[this.field_O.length] == param2) {
            this.field_I.onNameSuggestionsRefreshRequested((byte) 47);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_12_0 = var6;
          stackIn_12_1 = new StringBuilder().append("ei.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
        int var1 = 0;
        int var2 = 0;
        int var0;
        field_J = new int[256];
        for (var1 = 0; var1 < 256; var1++) {
          var0 = var1;
          for (var2 = 0; 8 > var2; var2++) {
            if ((var0 & 1) != 1) {
              var0 = var0 >>> 1;
            } else {
              var0 = -306674912 ^ var0 >>> 1;
            }
          }
          field_J[var1] = var0;
        }
        field_K = "Climbing hooks: Allows sheer surfaces to be scaled.";
        field_P = "Waiting for levels";
    }
}
