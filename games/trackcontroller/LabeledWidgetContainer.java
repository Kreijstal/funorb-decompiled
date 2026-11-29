/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LabeledWidgetContainer extends SingleChildWidgetContainer {
    static String[] field_I;
    static String field_K;
    static int[] field_R;
    static AccountNameValidationResult field_Q;
    static int field_T;
    static String field_J;
    static String field_P;
    private int field_E;
    private int field_N;
    private BitmapFont field_H;
    private String field_O;
    private int field_S;
    private boolean field_L;
    static volatile int pressX;

    final void drawWidget(int param0, int param1, int param2, int param3) {
        int var5 = this.field_p + param1;
        int var6 = param2 + this.field_m;
        super.drawWidget(param0, param1, param2, param3);
        if (param0 != 0) {
          return;
        }
        int var7 = this.field_L ? -(2 * this.field_S) - this.field_E + this.field_x : 0;
        this.field_H.drawParagraph(this.field_O, this.field_S + var7 + var5, this.field_S + var6, this.field_E - this.field_S, -(this.field_S * 2) + this.field_u, this.field_N, -1, !this.field_L ? 2 : 0, 1, this.field_H.field_G);
    }

    final String getTooltipText(int param0) {
        int var2 = this.field_B.field_q ? 1 : 0;
        this.field_B.field_q = this.field_q;
        String var3 = this.field_B.getTooltipText(param0);
        this.field_B.field_q = var2 != 0 ? true : false;
        return var3;
    }

    final static void compactMeshFaceDepthBuckets(int param0) {
        int var2 = 0;
        int var1_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var4 = TrackController.field_F ? 1 : 0;
        try {
          var1_int = DisplayModeAndClientState.field_a[0];
          if (param0 < 3) {
            LabeledWidgetContainer.clearStaticReferences(false);
          }
          for (var2 = 1; var2 < DisplayModeAndClientState.field_a.length; var2++) {
            var3 = DisplayModeAndClientState.field_a[var2];
            ArrayBlockSupport.copyIntRange(RankingResponseHandler.field_b, var2 << 4, RankingResponseHandler.field_b, var1_int, var3);
            var1_int = var1_int + var3;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1), "sa.B(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_I = null;
        if (!param0) {
          LabeledWidgetContainer.clearStaticReferences(true);
          field_R = null;
          field_J = null;
          field_P = null;
          field_Q = null;
          field_K = null;
          return;
        }
        field_R = null;
        field_J = null;
        field_P = null;
        field_Q = null;
        field_K = null;
    }

    LabeledWidgetContainer(int param0, int param1, int param2, int param3, UiWidget param4, boolean param5, int param6, int param7, BitmapFont param8, int param9, String param10) {
        super(param0, param1, param2, param3, (WidgetRenderer) null, (WidgetEventListener) null);
        boolean stackIn_4_1 = false;
        int stackIn_10_0 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var12_int = 0;
        RuntimeException var12 = null;
        int var13 = 0;
        int var14 = 0;
        try {
          this.field_O = param10;
          this.field_B = param4;
          stackIn_4_1 = (param5);
          this.field_L = stackIn_4_1;
          this.field_N = param9;
          this.field_S = param7;
          this.field_E = param6;
          this.field_H = param8;
          var12_int = -this.field_S + this.field_E;
          var13 = this.field_H.textHeight(param10, var12_int, this.field_H.field_G) + 2 * this.field_S;
          if (param3 >= var13) {
            var13 = param3;
          } else {
            this.setBounds(var13, -3050, param1, param2, param0);
          }
          if (this.field_L) {
            stackIn_10_0 = 0;
          } else {
            stackIn_10_0 = this.field_E + 2 * this.field_S;
          }
          var14 = stackIn_10_0;
          this.field_B.setBounds(param3 - 2 * this.field_S, -3050, (-param3 + var13 >> 1) + this.field_S, -this.field_E + (param2 - 3 * this.field_S), var14);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var12 = decompiledCaughtException;
          stackIn_14_0 = var12;
          stackIn_14_1 = new StringBuilder().append("sa.<init>(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param9).append(',');
          if (param10 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    static {
        field_K = "Waiting for graphics";
        field_J = "Creating your account";
        pressX = 0;
    }
}
