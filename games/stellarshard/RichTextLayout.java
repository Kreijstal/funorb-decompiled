/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RichTextLayout extends TextLayout {
    private BitmapFont field_t;
    static Sprite field_s;
    private int field_o;
    static String[] field_g;
    static DisplayNameSelectionPanel field_e;
    static int[] field_u;
    private int field_n;
    private String field_m;
    private int field_k;
    static RasterBuffer field_h;
    private boolean field_r;
    static int field_q;
    static long[] field_j;
    static long[][] field_l;
    private int field_v;
    static FullscreenFocusCanvas field_f;
    private int field_i;
    static String field_p;

    final void layoutSingleLineCentered(boolean param0, String param1, int param2, int param3, BitmapFont param4) {
        TextLineMetrics var8 = null;
        int var7 = 0;
        if (param1 == null) {
          this.field_a = null;
          return;
        }
        if (param4 == this.field_t && this.field_r && this.field_o == 1 && null != this.field_m &&
          this.field_m.equals(param1)) {
          return;
        }
        try {
          this.field_t = param4;
          this.field_r = param0 ? true : false;
          this.field_o = 1;
          var8 = this.initializeSingleLineMetrics(param2, !param0 ? true : false, param1, param4);
          var7 = param4.stringWidth(param1);
          var8.field_a[0] = -(var7 >> 1) + param3;
          var8.field_a[param1.length()] = (var7 >> 1) + param3;
          ImageProducerRasterBuffer.computeCaretPositions(1, 0, param1, var8, param4);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "pd.P(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final void layoutWrappedText(int param0, int param1, int param2, int param3, BitmapFont param4, int param5, String param6, byte param7) {
        TextLineMetrics stackIn_36_0;
        TextLineMetrics stackIn_36_1;
        int stackIn_36_2;
        int stackIn_36_3;
        TextLineMetrics stackIn_37_0 = null;
        TextLineMetrics stackIn_37_1 = null;
        int stackIn_37_4 = 0;
        int stackIn_40_0 = 0;
        int stackIn_41_1 = 0;
        RuntimeException stackIn_46_0 = null;
        StringBuilder stackIn_46_1 = null;
        String stackIn_47_2 = null;
        StringBuilder stackIn_49_1 = null;
        String stackIn_50_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        String var13 = null;
        TextLineMetrics var14 = null;
        int var15 = 0;
        String var16 = null;
        String[] var17 = null;
        String[] var18 = null;
        int var12Lifetime1;
        var15 = stellarshard.field_B;
        try {
          if (0 == param1) {
            param1 = param4.field_v;
          }
          if (param6 == null) {
            this.field_a = null;
            return;
          }
          if (param7 >= -32) {
            var16 = (String) null;
            this.layoutWrappedText(-57, -104, 68, -43, (BitmapFont) null, -58, (String) null, (byte) -4);
          }
          if (this.field_t == param4 &&
            !this.field_r &&
            this.field_o == param3 &&
            param0 == this.field_i &&
            this.field_k == param1 &&
            param5 == this.field_n &&
            param2 == this.field_v &&
            null != this.field_m &&
            this.field_m.equals(param6)) {
            return;
          }
          this.field_t = param4;
          this.field_n = param5;
          this.field_m = param6;
          this.field_k = param1;
          this.field_v = param2;
          this.field_r = false;
          this.field_i = param0;
          this.field_o = param3;
          var17 = new String[param4.lineCount(param6, param2) + 1];
          var18 = var17;
          var10 = Math.max(1, param4.wrapText(param6, new int[]{param2}, var18));
          if (this.field_i == 3 &&
            var10 == 1) {
            this.field_i = 1;
          }
          this.field_a = new TextLineMetrics[var10];
          if (this.field_i == 0) {
            var11 = param4.field_N;
          } else {
            if (this.field_i == 1) {
              var11 = (-(var10 * this.field_k) + this.field_n >> 1) + param4.field_N;
            } else {
              if (this.field_i == 2) {
                var11 = -(this.field_k * var10) - param4.field_r + this.field_n;
              } else {
                var12 = (-(this.field_k * var10) + this.field_n) / (1 + var10);
                if (0 > var12) {
                  var12 = 0;
                }
                this.field_k = this.field_k + var12;
                var11 = param4.field_N + var12;
              }
            }
          }
          for (var12Lifetime1 = 0; var10 > var12Lifetime1; var12Lifetime1++) {
            var13 = var17[var12Lifetime1];
            stackIn_36_0 = null;
            stackIn_36_1 = null;
            stackIn_36_2 = -param4.field_N + var11;
            stackIn_36_3 = var11 + param4.field_r;
            if (var13 != null) {
              stackIn_37_0 = null;
              stackIn_37_1 = null;
              stackIn_37_4 = var13.length();
            } else {
              stackIn_37_0 = null;
              stackIn_37_1 = null;
              stackIn_37_4 = 0;
            }
            var14 = new TextLineMetrics(stackIn_36_2, stackIn_36_3, stackIn_37_4);
            var14.field_a[0] = 0;
            if (var13 != null) {
              var14.field_a[var13.length()] = param4.stringWidth(var13);
              stackIn_40_0 = 1;
              if (param3 != 3) {
                stackIn_41_1 = 0;
              } else {
                stackIn_41_1 = this.computeJustificationStep(var13, false, param2, param4.stringWidth(var13));
              }
              ImageProducerRasterBuffer.computeCaretPositions(stackIn_40_0, stackIn_41_1, var13, var14, param4);
            }
            var11 = var11 + param1;
            this.field_a[var12Lifetime1] = var14;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_46_0 = var9;
          stackIn_46_1 = new StringBuilder().append("pd.Q(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_47_2 = "null";
          } else {
            stackIn_47_2 = "{...}";
          }
          stackIn_49_1 = ((StringBuilder) (Object) stackIn_46_1).append(stackIn_47_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_50_2 = "null";
          } else {
            stackIn_50_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_46_0), ((StringBuilder) (Object) stackIn_49_1).append(stackIn_50_2).append(',').append(param7).append(')').toString());
        }
    }

    final static void drawRasterToCanvas(java.awt.Canvas param0, int param1, int param2, byte param3) {
        java.awt.Graphics var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var4_ref = null;
        RuntimeException var4_ref2 = null;
        try {
          try {
            if (param3 >= -14) {
              return;
            }
            var4 = param0.getGraphics();
            field_h.drawImage(param1, var4, -22984, param2);
            var4.dispose();
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var4_ref = (Exception) (Object) decompiledCaughtException;
            param0.repaint();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_8_0 = var4_ref2;
          stackIn_8_1 = new StringBuilder().append("pd.K(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void layoutSingleLineLeftAligned(int param0, BitmapFont param1, String param2, int param3, int param4) {
        TextLineMetrics var7 = null;
        TextLineMetrics var8 = null;
        if (param2 == null) {
          this.field_a = null;
          return;
        }
        if (this.field_t == param1 && this.field_r && this.field_o == 0 && this.field_m != null &&
          this.field_m.equals(param2)) {
          return;
        }
        try {
          this.field_m = param2;
          this.field_r = true;
          this.field_t = param1;
          this.field_o = 0;
          var7 = this.initializeSingleLineMetrics(param4, false, param2, param1);
          var8 = var7;
          var7.field_a[param3] = param0;
          var8.field_a[param2.length()] = param1.stringWidth(param2) + param0;
          ImageProducerRasterBuffer.computeCaretPositions(param3 + 1, 0, param2, var8, param1);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "pd.O(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void layoutSingleLineRightAligned(int param0, BitmapFont param1, int param2, String param3, byte param4) {
        TextLineMetrics var8 = null;
        TextLineMetrics var9 = null;
        if (param3 == null) {
          this.field_a = null;
          return;
        }
        if (param1 == this.field_t &&
          this.field_r &&
          this.field_o == 2 &&
          this.field_m != null &&
          this.field_m.equals(param3)) {
          return;
        }
        try {
          this.field_t = param1;
          this.field_m = param3;
          this.field_o = 2;
          this.field_r = true;
          if (param4 != 22) {
            field_h = (RasterBuffer) null;
          }
          var8 = this.initializeSingleLineMetrics(param2, false, param3, param1);
          var9 = var8;
          var9.field_a[0] = param0 - param1.stringWidth(param3);
          var9.field_a[param3.length()] = param0;
          ImageProducerRasterBuffer.computeCaretPositions(1, 0, param3, var9, param1);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "pd.N(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    private final TextLineMetrics initializeSingleLineMetrics(int param0, boolean param1, String param2, BitmapFont param3) {
        TextLineMetrics var5 = null;
        RuntimeException var5_ref = null;
        TextLineMetrics var6 = null;
        TextLineMetrics stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = new TextLineMetrics(param0 - param3.field_N, param0 + param3.field_r, param2.length());
          var5 = var6;
          this.field_a = new TextLineMetrics[]{var6};
          if (param1) {
            this.field_t = (BitmapFont) null;
          }
          stackIn_3_0 = var5;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_6_0 = var5_ref;
          stackIn_6_1 = new StringBuilder().append("pd.M(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static void writeRankingTableRequestPacket(int param0, PendingRankingTableRequest param1, int param2) {
        CipheredBitPacketBuffer var3 = null;
        try {
          var3 = StandardContentDialog.field_fb;
          var3.writeCipheredByte(param0, 950);
          var3.writeByte(false, 5);
          if (param2 < 1) {
            field_u = (int[]) null;
          }
          var3.writeByte(false, 0);
          var3.writeShort(param1.field_t, -128);
          var3.writeByte(false, param1.field_q);
          var3.writeByte(false, param1.field_r);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "pd.R(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_j = null;
        if (param0 < 110) {
          return;
        }
        field_p = null;
        field_f = null;
        field_s = null;
        field_e = null;
        field_l = (long[][]) null;
        field_g = null;
        field_h = null;
        field_u = null;
    }

    public RichTextLayout() {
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
        field_s = new Sprite(270, 70);
        field_l = new long[8][256];
        field_j = new long[11];
        int var0 = 0;
        while (var0 < 256) {
            var1 = "ᠣ웨螸ŏ㚦틵祯酒悼鮎ꌌ笵ᷠퟂ⹋﹗ᕷ㟥鿰䫚壉⤊놠殅뵝ჴ쬾է䆋Ᵹ闘ﯮ籦\udd17䞞쨭뼇굚茳挂ꩱ젙䧙守騦㊰햀뻍㑈ｺ遟⁨᪮둔錢擱猒䀈쏬\udba1贽需켫皂혛떯橐䗳ワ㽕ꋪ斺⿀\ude1c﵍鉵ڊ닦ฟ拔ꢖ暈╙葲㥌幸㢌톥댡鰞䏇ﰄ写洍﫟縤㮫츑轎럫㲁铷뤓ⳓ쐃噄義⪻셓\udc0b鵬ㅴ겉ᓡᘺ椉炶탭챂颤⡜".charAt(var0 / 2);
            var2 = 0 != (var0 & 1) ? (long)(var1 & 255) : (long)(var1 >>> 8);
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
            if (var10 >= 256L) {
                var10 = var10 ^ 285L;
            }
            var12 = var10 ^ var2;
            field_l[0][var0] = MenuRowController.bitwiseOr(MenuRowController.bitwiseOr(MenuRowController.bitwiseOr(var8 << 16, MenuRowController.bitwiseOr(MenuRowController.bitwiseOr(var2 << 32, MenuRowController.bitwiseOr(MenuRowController.bitwiseOr(var2 << 56, var2 << 48), var6 << 40)), var10 << 24)), var4 << 8), var12);
            for (var14 = 1; var14 < 8; var14++) {
                field_l[var14][var0] = MenuRowController.bitwiseOr(field_l[var14 - 1][var0] >>> 8, field_l[-1 + var14][var0] << 56);
            }
            var0++;
        }
        field_j[0] = 0L;
        int var15 = 1;
        var0 = var15;
        while (var15 <= 10) {
            var1 = 8 * (-1 + var15);
            field_j[var15] = GamePacketState.bitwiseXor(GamePacketState.bitwiseXor(GamePacketState.bitwiseXor(GamePacketState.bitwiseXor(GamePacketState.bitwiseXor(GamePacketState.bitwiseXor(stellarshard.bitwiseAnd(field_l[2][var1 + 2], 280375465082880L), GamePacketState.bitwiseXor(stellarshard.bitwiseAnd(-72057594037927936L, field_l[0][var1]), stellarshard.bitwiseAnd(71776119061217280L, field_l[1][1 + var1]))), stellarshard.bitwiseAnd(field_l[3][var1 + 3], 1095216660480L)), stellarshard.bitwiseAnd(4278190080L, field_l[4][var1 + 4])), stellarshard.bitwiseAnd(16711680L, field_l[5][5 + var1])), stellarshard.bitwiseAnd(field_l[6][6 + var1], 65280L)), stellarshard.bitwiseAnd(field_l[7][7 + var1], 255L));
            var15++;
        }
        field_p = "No highscores";
    }
}
