/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LabeledWidgetContainer extends SingleChildWidgetContainer {
    private String field_Q;
    static int field_R;
    static int[] field_T;
    private boolean field_L;
    private int field_U;
    static QuickChatParameterType field_N;
    private int field_K;
    static int field_O;
    private BitmapFont field_P;
    static long[] field_S;
    private int field_J;
    static AccountConnectionPhase field_M;

    final String getTooltipText(byte param0) {
        int var2 = this.field_H.field_w ? 1 : 0;
        this.field_H.field_w = this.field_w;
        if (param0 > -82) {
          LabeledWidgetContainer.clearDeclaredStaticReferences(13);
        }
        String var3 = this.field_H.getTooltipText((byte) -84);
        this.field_H.field_w = var2 != 0 ? true : false;
        return var3;
    }

    final void drawWidget(int param0, int param1, byte param2, int param3) {
        if (param2 < 36) {
          this.getTooltipText((byte) 63);
        }
        int var5 = param3 + this.field_q;
        int var6 = param0 + this.field_m;
        super.drawWidget(param0, param1, (byte) 75, param3);
        if (param1 != 0) {
          return;
        }
        int var7 = !this.field_L ? 0 : -(this.field_U * 2) + this.field_F - this.field_J;
        this.field_P.drawParagraph(this.field_Q, var5 - (-var7 - this.field_U), var6 + this.field_U, -this.field_U + this.field_J, -(this.field_U * 2) + this.field_z, this.field_K, -1, this.field_L ? 0 : 2, 1, this.field_P.field_C);
    }

    final static void beginLoginWithStoredAccount(int param0) {
        HighscoreSubmissionRequest.beginLoginWithCredentials(true, UiTheme.field_n, 14451, EnemyFighter.field_Jb);
        DiskCacheWorker.field_f = true;
        if (param0 < 23) {
          LabeledWidgetContainer.beginLoginWithStoredAccount(106);
        }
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
          this.field_K = param9;
          this.field_U = param7;
          this.field_Q = param10;
          this.field_P = param8;
          this.field_H = param4;
          stackIn_4_1 = (param5);
          this.field_L = stackIn_4_1;
          this.field_J = param6;
          var12_int = this.field_J - this.field_U;
          var13 = this.field_P.textHeight(param10, var12_int, this.field_P.field_C) + this.field_U * 2;
          if (var13 <= param3) {
            var13 = param3;
          } else {
            this.setBounds(-111, param2, param1, var13, param0);
          }
          if (!this.field_L) {
            stackIn_10_0 = 2 * this.field_U + this.field_J;
          } else {
            stackIn_10_0 = 0;
          }
          var14 = stackIn_10_0;
          this.field_H.setBounds(-114, -this.field_J + param2 - this.field_U * 3, (var13 - param3 >> 1) + this.field_U, param3 - this.field_U * 2, var14);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var12 = decompiledCaughtException;
          stackIn_14_0 = var12;
          stackIn_14_1 = new StringBuilder().append("la.<init>(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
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
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_T = null;
        field_N = null;
        field_M = null;
        field_S = null;
        int var1 = -101 % ((param0 + 31) / 34);
    }

    final static long getAccountRequestElapsedMillis(int param0) {
        if (param0 <= 110) {
          LabeledWidgetContainer.beginLoginWithStoredAccount(13);
        }
        return -SoundCache.field_b + ClientTimeAndListSupport.correctedCurrentTimeMillis(-3);
    }

    static {
        field_S = new long[1000];
        field_N = new QuickChatParameterType(8, 0, 4, 1);
        field_M = new AccountConnectionPhase();
    }
}
