/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LabeledWidgetContainer extends SingleChildWidgetContainer {
    private int field_G;
    private BitmapFont field_H;
    static AccountCreationStage field_I;
    private String field_M;
    private int field_L;
    static int field_O;
    private int field_J;
    static LoginPacketSupport field_K;
    static long field_P;
    private boolean field_E;
    static String[] field_N;
    static LoginMethodCookie field_F;

    LabeledWidgetContainer(int param0, int param1, int param2, int param3, UiComponent param4, boolean param5, int param6, int param7, BitmapFont param8, int param9, String param10) {
        super(param0, param1, param2, param3, (ComponentLayout) null, (WidgetEventListener) null);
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
          stackIn_4_1 = (param5);
          this.field_E = stackIn_4_1;
          this.field_J = param7;
          this.field_M = param10;
          this.field_A = param4;
          this.field_L = param6;
          this.field_H = param8;
          this.field_G = param9;
          var12_int = -this.field_J + this.field_L;
          var13 = this.field_H.textHeight(param10, var12_int, this.field_H.field_H) + this.field_J * 2;
          if (param3 < var13) {
            this.setBounds(param0, param2, param1, var13, 80);
          } else {
            var13 = param3;
          }
          if (this.field_E) {
            stackIn_10_0 = 0;
          } else {
            stackIn_10_0 = this.field_J * 2 + this.field_L;
          }
          var14 = stackIn_10_0;
          this.field_A.setBounds(var14, -this.field_L + (param2 - this.field_J * 3), this.field_J + (var13 - param3 >> 1), -(this.field_J * 2) + param3, 80);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var12 = decompiledCaughtException;
          stackIn_14_0 = var12;
          stackIn_14_1 = new StringBuilder().append("ml.<init>(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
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
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final String getTooltipText(int param0) {
        int var2 = this.field_A.field_x ? 1 : 0;
        this.field_A.field_x = this.field_x;
        String var3 = this.field_A.getTooltipText(param0);
        this.field_A.field_x = var2 != 0 ? true : false;
        return var3;
    }

    final static void showLoginAfterOfflinePlay(byte param0) {
        if (!PcmResampler.field_f) {
          throw new IllegalStateException();
        }
        IncomingPacketSupport.field_c = true;
        if (param0 > 38) {
          AccountRequestState.openLoginDialogWithMode(false, (byte) 96);
          HighscoreSubmission.field_t = 0;
          return;
        }
    }

    final static void resendPendingRankingRequests(int param0, int param1) {
        RuntimeException var2 = null;
        int var3 = 0;
        RankingRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = fleas.field_A ? 1 : 0;
        try {
          var4 = (RankingRequest) (AccountCreationStage.field_d.beginForward((byte) 47));
          while (var4 != null) {
            PcmOutputWorker.writeRankingRequest(var4, (byte) 30, param0);
            var4 = (RankingRequest) (AccountCreationStage.field_d.nextForward((byte) -105));
          }
          if (param1 == 960240129) {
            return;
          }
          field_F = (LoginMethodCookie) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var2), "ml.AA(" + param0 + ',' + param1 + ')');
        }
    }

    public static void resetStaticState(int param0) {
        field_K = null;
        if (param0 == 1) {
          field_N = null;
          field_I = null;
          field_F = null;
          return;
        }
        field_P = -1L;
        field_N = null;
        field_I = null;
        field_F = null;
    }

    final static void submitDeferredLevelProgress(int param0) {
        int var2 = 0;
        LevelProgressUpdate var3 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = fleas.field_A ? 1 : 0;
        try {
          var3 = (LevelProgressUpdate) (TextHotspotBounds.field_r.beginForward((byte) 47));
          if (param0 >= -36) {
            field_N = (String[]) null;
          }
          while (var3 != null) {
            MouseInputHandler.queueLevelProgressUpdate(var3, 115, 5);
            var3 = (LevelProgressUpdate) (TextHotspotBounds.field_r.nextForward((byte) -105));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1), "ml.EA(" + param0 + ')');
        }
    }

    final void drawWidget(int param0, int param1, boolean param2, int param3) {
        int var5 = param1 + this.field_y;
        int var6 = this.field_z + param0;
        super.drawWidget(param0, param1, param2, param3);
        if (param3 != 0) {
          return;
        }
        int var7 = !this.field_E ? 0 : -(2 * this.field_J) + (this.field_u - this.field_L);
        this.field_H.drawParagraph(this.field_M, this.field_J + var5 + var7, var6 + this.field_J, -this.field_J + this.field_L, -(2 * this.field_J) + this.field_j, this.field_G, -1, !this.field_E ? 2 : 0, 1, this.field_H.field_H);
    }

    final static void drawTintedThreePieceFrame(int param0, int param1, RgbSprite[] param2, int param3, int param4, int param5) {
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = fleas.field_A ? 1 : 0;
        try {
          if (param2 != null &&
            0 < param4) {
            var6_int = param2[0].field_x;
            var7 = param2[2].field_x;
            var8 = param2[1].field_x;
            param2[0].drawTintedGray(param0, param3, param5);
            param2[2].drawTintedGray(-var7 + param0 + param4, param3, param5);
            SoftwareRasterizer.saveClip(SoundCache.field_a);
            SoftwareRasterizer.intersectClip(param0 + var6_int, param3, param0 - (-param4 + var7), param3 + param2[param1].field_r);
            var9 = var6_int + param0;
            var10 = param0 + param4 - var7;
            for (param0 = var9; var10 > param0; param0 = param0 + var8) {
              param2[1].drawTintedGray(param0, param3, param5);
            }
            SoftwareRasterizer.restoreClip(SoundCache.field_a);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_12_0 = var6;
          stackIn_12_1 = new StringBuilder().append("ml.CA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    static {
        field_I = new AccountCreationStage();
        field_O = 40;
        field_N = new String[]{null, "To store your progress, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and score, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue."};
        field_K = new LoginPacketSupport();
        field_F = new LoginMethodCookie("email");
    }
}
