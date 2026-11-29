/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NameSuggestionsPanel extends DequeWidgetContainer implements WidgetActivationListener {
    private String[] field_H;
    private InteractiveWidget[] field_M;
    private NameSuggestionListener field_K;
    static MenuSelectionInput field_F;
    static String field_J;
    static int field_I;
    static String field_L;
    static int[] field_E;

    final void drawWidget(int param0, int param1, byte param2, int param3) {
        super.drawWidget(param0, param1, (byte) 126, param3);
        if (param3 != 0) {
          return;
        }
        if (param2 <= 42) {
          String[] var6 = (String[]) null;
          this.setNameSuggestions((String[]) null, (byte) -47);
        }
        BitmapFont var5 = PendingScoreSubmission.field_s;
        if (null != this.field_H) {
          var5.drawParagraph(AccountRequestState.field_b, param1 + this.field_v, this.field_m + param0, this.field_s, 20, 16777215, -1, 0, 0, var5.field_F + var5.field_y);
        }
    }

    final boolean handleKey(int param0, UiWidget param1, int param2, char param3) {
        RuntimeException var5 = null;
        boolean stackIn_7_0 = false;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param2 == 98) {
            stackIn_7_0 = this.focusPreviousChild(param1, (byte) -120);
            return stackIn_7_0;
          }
          if (param2 != 99) {
            return false;
          }
          stackIn_10_0 = this.focusNextChild((byte) -26, param1);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_15_0 = var5;
          stackIn_15_1 = new StringBuilder().append("mc.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void setNameSuggestions(String[] param0, byte param1) {
        int var4_int = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        LinkTextWidgetRenderer var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var5Lifetime1;
        var6 = HostileSpawn.field_I ? 1 : 0;
        try {
          this.field_z.clear(5719);
          if (param0 != null &&
            param0.length != 0) {
            var3_int = param0.length;
            this.field_H = new String[var3_int];
            var5 = -72 % ((61 - param1) / 62);
            for (var4_int = 0; var4_int < var3_int; var4_int++) {
              this.field_H[var4_int] = PendingByteArrayRead.canonicalizeDisplayName((CharSequence) ((Object) param0[var4_int]), 18719).replace(' ', ' ');
            }
            var4 = new LinkTextWidgetRenderer(PendingScoreSubmission.field_s, 0, 1);
            this.field_M = new InteractiveWidget[1 + var3_int];
            var7 = 0;
            var5Lifetime1 = var7;
            while (var7 < var3_int) {
              this.field_M[var7] = new InteractiveWidget(this.field_H[var7], (WidgetEventListener) (this));
              this.field_M[var7].field_h = (WidgetRenderer) ((Object) var4);
              this.field_M[var7].field_i = ArchiveProvider.field_b;
              this.field_M[var7].setBounds(80, 20 + 16 * var7, 0, 0, 15);
              this.addChild(51448, this.field_M[var7]);
              var7++;
            }
            this.field_M[var3_int] = new InteractiveWidget(HighscoreSubmissionAndContactSupport.field_h, (WidgetEventListener) (this));
            this.field_M[var3_int].field_h = (WidgetRenderer) ((Object) var4);
            this.field_M[var3_int].setBounds(100, 20 + 16 * var3_int + 16, 0, 0, 15);
            this.addChild(51448, this.field_M[var3_int]);
            return;
          }
          this.field_H = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("mc.A(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_E = null;
        if (param0 > -123) {
          return;
        }
        field_J = null;
        field_F = null;
        field_L = null;
    }

    NameSuggestionsPanel(NameSuggestionListener param0) {
        super(0, 0, 0, 0, (WidgetRenderer) null);
        try {
          this.field_K = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "mc.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void onWidgetActivated(int param0, int param1, int param2, InteractiveWidget param3, byte param4) {
        int var6_int = 0;
        int var7 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var6_intLifetime1;
        var7 = HostileSpawn.field_I ? 1 : 0;
        try {
          for (var6_int = 0; this.field_H.length > var6_int; var6_int++) {
            if (this.field_M[var6_int] == param3) {
              this.field_K.onNameSuggestionSelected(true, this.field_H[var6_int]);
            }
          }
          if (this.field_M[this.field_H.length] == param3) {
            this.field_K.onNameSuggestionsRefreshRequested(false);
          }
          var6_intLifetime1 = 83 / ((param4 + 63) / 52);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_14_0 = var6;
          stackIn_14_1 = new StringBuilder().append("mc.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_F = new MenuSelectionInput(1);
        field_J = "MISSION ";
        field_L = "Get to the lift before the explosives detonate.";
        field_I = 0;
    }
}
