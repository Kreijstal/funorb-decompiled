/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WhirlpoolAndBrowserSupport extends InteractiveWidget {
    int field_S;
    static long[] field_N;
    static long[][] field_O;
    int field_P;
    int field_T;
    int field_Q;
    int field_M;
    static LobbyWidget field_V;
    static String field_X;
    static volatile boolean field_W;
    int field_R;
    static String field_U;

    final static void updateBrowserNavigationLinks(boolean param0, java.applet.Applet param1) {
        try {
          java.applet.Applet stackIn_2_0 = null;
          boolean stackIn_3_1 = false;
          RuntimeException stackIn_11_0 = null;
          StringBuilder stackIn_11_1 = null;
          String stackIn_12_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          RuntimeException var2_ref = null;
          String var3 = null;
          java.net.URL var4 = null;
          try {
            try {
              var4 = param1.getCodeBase();
              var3 = ArchiveLoadingProgress.applyAppletContextToNavigationUrl(var4, param1, (byte) -87).getFile();
              JavaScriptBridge.callWithArguments(param1, true, new Object[]{"home", var3 + "home.ws"}, "updatelinks");
              JavaScriptBridge.callWithArguments(param1, true, new Object[]{"gamelist", var3 + "togamelist.ws"}, "updatelinks");
              stackIn_2_0 = (java.applet.Applet) (param1);
              stackIn_3_1 = !(param0);
              JavaScriptBridge.callWithArguments(stackIn_2_0, stackIn_3_1, new Object[]{"serverlist", var3 + "toserverlist.ws"}, "updatelinks");
              if (param0) {
                WhirlpoolAndBrowserSupport.clearStaticReferences(false);
              }
              JavaScriptBridge.callWithArguments(param1, true, new Object[]{"options", var3 + "options.ws"}, "updatelinks");
              JavaScriptBridge.callWithArguments(param1, true, new Object[]{"terms", var3 + "terms.ws"}, "updatelinks");
              JavaScriptBridge.callWithArguments(param1, true, new Object[]{"privacy", var3 + "privacy.ws"}, "updatelinks");
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = decompiledCaughtException;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_11_0 = var2_ref;
            stackIn_11_1 = new StringBuilder().append("od.A(").append(param0).append(',');
            if (param1 == null) {
              stackIn_12_2 = "null";
            } else {
              stackIn_12_2 = "{...}";
            }
            throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final boolean pointerPressed(int param0, int param1, int param2, byte param3, UiWidget param4, int param5, int param6) {
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        double var10 = 0.0;
        int var12 = 0;
        var12 = Chess.field_G;
        try {
          if (!super.pointerPressed(param0, param1, param2, param3, param4, param5, param6)) {
            return false;
          }
          var8_int = -this.field_Q + (-param6 + (-this.field_u + param1));
          var9 = -param5 - (this.field_r + this.field_M) + param2;
          if (this.field_T * this.field_T <= var8_int * var8_int + var9 * var9) {
            return true;
          }
          var10 = Math.atan2((double)var9, (double)var8_int) - DialogMessagePane.field_L;
          if (var10 < 0.0) {
            var10 = var10 - 3.141592653589793 / (double)this.field_P;
          } else {
            if (0.0 < var10) {
              var10 = var10 + 3.141592653589793 / (double)this.field_P;
            }
          }
          this.field_R = (int)(var10 * (double)this.field_P / 6.283185307179586);
          while (this.field_P <= this.field_R) {
            this.field_R = this.field_R - this.field_P;
          }
          while (0 > this.field_R) {
            this.field_R = this.field_R + this.field_P;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_19_0 = var8;
          stackIn_19_1 = new StringBuilder().append("od.OA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final static boolean shouldSendAccountEmailUpdates(int param0) {
        if (param0 != -5) {
          return false;
        }
        return TextFieldFrameRenderer.field_E;
    }

    public static void clearStaticReferences(boolean param0) {
        field_O = (long[][]) null;
        field_X = null;
        field_N = null;
        field_V = null;
        if (param0) {
          return;
        }
        field_U = null;
    }

    private WhirlpoolAndBrowserSupport() throws Throwable {
        throw new Error();
    }

    static {
        int var1 = 0;
        long var2 = 0L;
        long var4 = 0L;
        long var6 = 0L;
        long var8 = 0L;
        long var10 = 0L;
        long var12 = 0L;
        int var14 = 0;
        field_N = new long[11];
        field_O = new long[8][256];
        int var0 = 0;
        while (var0 < 256) {
            var1 = "ᠣ웨螸ŏ㚦틵祯酒悼鮎ꌌ笵ᷠퟂ⹋﹗ᕷ㟥鿰䫚壉⤊놠殅뵝ჴ쬾է䆋Ᵹ闘ﯮ籦\udd17䞞쨭뼇굚茳挂ꩱ젙䧙守騦㊰햀뻍㑈ｺ遟⁨᪮둔錢擱猒䀈쏬\udba1贽需켫皂혛떯橐䗳ワ㽕ꋪ斺⿀\ude1c﵍鉵ڊ닦ฟ拔ꢖ暈╙葲㥌幸㢌톥댡鰞䏇ﰄ写洍﫟縤㮫츑轎럫㲁铷뤓ⳓ쐃噄義⪻셓\udc0b鵬ㅴ겉ᓡᘺ椉炶탭챂颤⡜".charAt(var0 / 2);
            var2 = 0 == (1 & var0) ? (long)(var1 >>> 8) : (long)(var1 & 255);
            var4 = var2 << 1;
            if (var4 >= 256L) {
                var4 = var4 ^ 285L;
            }
            var6 = var4 << 1;
            if (var6 >= 256L) {
                var6 = var6 ^ 285L;
            }
            var8 = var6 ^ var2;
            var10 = var6 << 1;
            if (!(var10 < 256L)) {
                var10 = var10 ^ 285L;
            }
            var12 = var2 ^ var10;
            field_O[0][var0] = ChessMatchStatsSubmission.bitwiseOr(ChessMatchStatsSubmission.bitwiseOr(ChessMatchStatsSubmission.bitwiseOr(var8 << 16, ChessMatchStatsSubmission.bitwiseOr(var10 << 24, ChessMatchStatsSubmission.bitwiseOr(ChessMatchStatsSubmission.bitwiseOr(ChessMatchStatsSubmission.bitwiseOr(var2 << 48, var2 << 56), var6 << 40), var2 << 32))), var4 << 8), var12);
            for (var14 = 1; 8 > var14; var14++) {
                field_O[var14][var0] = ChessMatchStatsSubmission.bitwiseOr(field_O[var14 - 1][var0] >>> 8, field_O[-1 + var14][var0] << 56);
            }
            var0++;
        }
        field_N[0] = 0L;
        int var15 = 1;
        var0 = var15;
        while (var15 <= 10) {
            var1 = 8 * (-1 + var15);
            field_N[var15] = AccountAndClientServiceSupport.bitwiseXor(ChessReplayButton.bitwiseAnd(field_O[7][var1 + 7], 255L), AccountAndClientServiceSupport.bitwiseXor(ChessReplayButton.bitwiseAnd(65280L, field_O[6][6 + var1]), AccountAndClientServiceSupport.bitwiseXor(AccountAndClientServiceSupport.bitwiseXor(ChessReplayButton.bitwiseAnd(field_O[4][4 + var1], 4278190080L), AccountAndClientServiceSupport.bitwiseXor(ChessReplayButton.bitwiseAnd(1095216660480L, field_O[3][3 + var1]), AccountAndClientServiceSupport.bitwiseXor(AccountAndClientServiceSupport.bitwiseXor(ChessReplayButton.bitwiseAnd(-72057594037927936L, field_O[0][var1]), ChessReplayButton.bitwiseAnd(71776119061217280L, field_O[1][1 + var1])), ChessReplayButton.bitwiseAnd(280375465082880L, field_O[2][var1 + 2])))), ChessReplayButton.bitwiseAnd(16711680L, field_O[5][var1 + 5]))));
            var15++;
        }
        field_X = "Please enter a year between <%0> and <%1>";
        field_W = true;
        field_U = "Offer rematch";
    }
}
