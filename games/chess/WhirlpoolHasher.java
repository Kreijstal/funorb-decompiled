/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WhirlpoolHasher {
    private long[] field_h;
    static RgbSprite field_e;
    private int field_b;
    private long[] field_d;
    private long[] field_l;
    static int[] field_i;
    private int field_a;
    static String field_k;
    private long[] field_m;
    static String field_c;
    private long[] field_g;
    private byte[] field_j;
    private byte[] field_f;

    public static void clearStaticReferences(int param0) {
        field_k = null;
        field_i = null;
        field_e = null;
        if (param0 != -6) {
          WhirlpoolHasher.clearStaticReferences(-105);
        }
        field_c = null;
    }

    private final void processBlock(int param0) {
        long dupTemp$0 = 0L;
        long arrayValue$1 = 0L;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var3Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        int var3Lifetime1Lifetime1;
        int var3Lifetime1Lifetime2;
        int var3Lifetime1Lifetime3;
        var6 = Chess.field_G;
        var2 = param0;
        var3 = 0;
        while (8 > var2) {
          this.field_m[var2] = AccountAndClientServiceSupport.bitwiseXor(AccountAndClientServiceSupport.bitwiseXor(AccountAndClientServiceSupport.bitwiseXor(AccountAndClientServiceSupport.bitwiseXor(ChessReplayButton.bitwiseAnd(4278190080L, (long)this.field_j[4 + var3] << 24), AccountAndClientServiceSupport.bitwiseXor(ChessReplayButton.bitwiseAnd(1095216660480L, (long)this.field_j[var3 + 3] << 32), AccountAndClientServiceSupport.bitwiseXor(AccountAndClientServiceSupport.bitwiseXor(ChessReplayButton.bitwiseAnd(71776119061217280L, (long)this.field_j[1 + var3] << 48), (long)this.field_j[var3] << 56), ChessReplayButton.bitwiseAnd(280375465082880L, (long)this.field_j[2 + var3] << 40)))), ChessReplayButton.bitwiseAnd((long)this.field_j[var3 + 5], 255L) << 16), ChessReplayButton.bitwiseAnd((long)this.field_j[var3 + 6], 255L) << 8), ChessReplayButton.bitwiseAnd(255L, (long)this.field_j[var3 + 7]));
          var3 += 8;
          var2++;
        }
        for (var2Lifetime1 = 0; var2Lifetime1 < 8; var2Lifetime1++) {
          dupTemp$0 = this.field_d[var2Lifetime1];
          arrayValue$1 = this.field_m[var2Lifetime1];
          this.field_g[var2Lifetime1] = dupTemp$0;
          this.field_h[var2Lifetime1] = AccountAndClientServiceSupport.bitwiseXor(arrayValue$1, dupTemp$0);
        }
        for (var2Lifetime2 = 1; var2Lifetime2 <= 10; var2Lifetime2++) {
          for (var3Lifetime1 = 0; var3Lifetime1 < 8; var3Lifetime1++) {
            this.field_l[var3Lifetime1] = 0L;
            var4 = 0;
            var5 = 56;
            while (var4 < 8) {
              this.field_l[var3Lifetime1] = AccountAndClientServiceSupport.bitwiseXor(this.field_l[var3Lifetime1], WhirlpoolAndBrowserSupport.field_O[var4][ChatContextAndLeaderboardSupport.bitwiseAnd(255, (int)(this.field_g[ChatContextAndLeaderboardSupport.bitwiseAnd(-var4 + var3Lifetime1, 7)] >>> var5))]);
              var4++;
              var5 -= 8;
            }
          }
          for (var3Lifetime1Lifetime1 = 0; var3Lifetime1Lifetime1 < 8; var3Lifetime1Lifetime1++) {
            this.field_g[var3Lifetime1Lifetime1] = this.field_l[var3Lifetime1Lifetime1];
          }
          this.field_g[0] = AccountAndClientServiceSupport.bitwiseXor(this.field_g[0], WhirlpoolAndBrowserSupport.field_N[var2Lifetime2]);
          for (var3Lifetime1Lifetime2 = 0; var3Lifetime1Lifetime2 < 8; var3Lifetime1Lifetime2++) {
            this.field_l[var3Lifetime1Lifetime2] = this.field_g[var3Lifetime1Lifetime2];
            var7 = 0;
            var4Lifetime1 = var7;
            var5Lifetime1 = 56;
            while (var7 < 8) {
              this.field_l[var3Lifetime1Lifetime2] = AccountAndClientServiceSupport.bitwiseXor(this.field_l[var3Lifetime1Lifetime2], WhirlpoolAndBrowserSupport.field_O[var7][ChatContextAndLeaderboardSupport.bitwiseAnd((int)(this.field_h[ChatContextAndLeaderboardSupport.bitwiseAnd(-var7 + var3Lifetime1Lifetime2, 7)] >>> var5Lifetime1), 255)]);
              var7++;
              var5Lifetime1 -= 8;
            }
          }
          for (var3Lifetime1Lifetime3 = 0; var3Lifetime1Lifetime3 < 8; var3Lifetime1Lifetime3++) {
            this.field_h[var3Lifetime1Lifetime3] = this.field_l[var3Lifetime1Lifetime3];
          }
        }
        for (var2Lifetime3 = 0; 8 > var2Lifetime3; var2Lifetime3++) {
          this.field_d[var2Lifetime3] = AccountAndClientServiceSupport.bitwiseXor(this.field_d[var2Lifetime3], AccountAndClientServiceSupport.bitwiseXor(this.field_m[var2Lifetime3], this.field_h[var2Lifetime3]));
        }
    }

    final static void applyMatchButtonStyle(RoundedTextButton param0, int param1) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != param0.field_q) {
            param0.field_q = param0.field_q.toUpperCase();
          }
          param0.field_I = 1;
          param0.field_M = 1;
          param0.field_w = 2;
          param0.field_H = -2147483647;
          param0.field_c = 24;
          param0.field_J = (BitmapFont) ((Object) ClientOverlayAndReplySupport.field_b);
          param0.field_B = -1;
          param0.field_K = 2;
          param0.field_r = 1;
          if (param1 != 0) {
            WhirlpoolHasher.configureMatchScreenMenus((byte) -26);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("df.H(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final void finishDigest(int param0, int param1, byte[] param2) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        long var6 = 0L;
        int var8 = 0;
        var8 = Chess.field_G;
        try {
          this.field_j[this.field_b] = (byte)DisplayNameSelectionPanel.bitwiseOr((int) this.field_j[this.field_b], 128 >>> ChatContextAndLeaderboardSupport.bitwiseAnd(this.field_a, 7));
          this.field_b = this.field_b + 1;
          if (param0 >= -82) {
            this.field_l = (long[]) null;
          }
          if (this.field_b > 32) {
            while (this.field_b < 64) {
              fieldTemp$0 = this.field_b;
              this.field_b = this.field_b + 1;
              this.field_j[fieldTemp$0] = (byte) 0;
            }
            this.processBlock(0);
            this.field_b = 0;
          }
          while (this.field_b < 32) {
            fieldTemp$1 = this.field_b;
            this.field_b = this.field_b + 1;
            this.field_j[fieldTemp$1] = (byte) 0;
          }
          ArrayBlockSupport.copyByteRange(this.field_f, 0, this.field_j, 32, 32);
          this.processBlock(0);
          var4_int = 0;
          var5 = param1;
          while (var4_int < 8) {
            var6 = this.field_d[var4_int];
            param2[var5] = (byte)(int)(var6 >>> 56);
            param2[var5 + 1] = (byte)(int)(var6 >>> 48);
            param2[var5 + 2] = (byte)(int)(var6 >>> 40);
            param2[var5 + 3] = (byte)(int)(var6 >>> 32);
            param2[4 + var5] = (byte)(int)(var6 >>> 24);
            param2[var5 + 5] = (byte)(int)(var6 >>> 16);
            param2[6 + var5] = (byte)(int)(var6 >>> 8);
            param2[var5 + 7] = (byte)(int)var6;
            var4_int++;
            var5 += 8;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_16_0 = var4;
          stackIn_16_1 = new StringBuilder().append("df.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final static void configureMatchScreenMenus(byte param0) {
        EmailSyntaxResult.setChessScreenMenuLayout(new int[]{6}, 342, 27, 410, 6, 297, 27690);
        if (param0 != 102) {
          WhirlpoolHasher.configureMatchScreenMenus((byte) 124);
        }
        ClientContextException.field_e[6] = new ChessScreenController(6);
        EmailSyntaxResult.setChessScreenMenuLayout(new int[]{12, 6}, 440, 27, 410, 4, 200, 27690);
        ClientContextException.field_e[4] = new ChessScreenController(4);
        if (!PcmOutputWorker.isSignedOutLobbyMode(-3)) {
          EmailSyntaxResult.setChessScreenMenuLayout(new int[]{2, 14, 15, 5, 26, 4, 8}, 455, 27, 190, 1, 185, 27690);
          ClientContextException.field_e[1] = new ChessScreenController(1);
          EmailSyntaxResult.setChessScreenMenuLayout(new int[]{2, 14, 15, 5, 26, 4, 9, 10, 11}, 455, 27, 190, 2, 185, 27690);
          ClientContextException.field_e[2] = new ChessScreenController(2);
          EmailSyntaxResult.setChessScreenMenuLayout(new int[]{37, 14, 15, 5, 26, 4, 11}, 455, 27, 190, 11, 185, 27690);
          ClientContextException.field_e[11] = new ChessScreenController(11);
        }
    }

    final void updateBits(byte param0, byte[] param1, long param2) {
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        long var9 = 0L;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var8Lifetime1;
        var14 = Chess.field_G;
        try {
          var5_int = 0;
          var6 = 7 & -(7 & (int)param2) + 8;
          var7 = 7 & this.field_a;
          var9 = param2;
          var11 = 31;
          var13 = -80 / ((12 - param0) / 55);
          var12 = 0;
          while (var11 >= 0) {
            var12 = var12 + ((255 & (int)var9) + (255 & this.field_f[var11]));
            this.field_f[var11] = (byte)var12;
            var9 = var9 >>> 8;
            var12 = var12 >>> 8;
            var11--;
          }
          while (8L < param2) {
            var8 = param1[var5_int] << var6 & 255 | (param1[1 + var5_int] & 255) >>> 8 - var6;
            if (var8 >= 0 &&
              var8 < 256) {
              this.field_j[this.field_b] = (byte)DisplayNameSelectionPanel.bitwiseOr((int) this.field_j[this.field_b], var8 >>> var7);
              this.field_b = this.field_b + 1;
              this.field_a = this.field_a + (8 - var7);
              if (this.field_a == 512) {
                this.processBlock(0);
                this.field_b = 0;
                this.field_a = 0;
              }
              this.field_j[this.field_b] = (byte)ChatContextAndLeaderboardSupport.bitwiseAnd(var8 << -var7 + 8, 255);
              param2 = param2 - 8L;
              this.field_a = this.field_a + var7;
              var5_int++;
              continue;
            }
            throw new RuntimeException("LOGIC ERROR");
          }
          if (param2 > 0L) {
            var8Lifetime1 = 255 & param1[var5_int] << var6;
            this.field_j[this.field_b] = (byte)DisplayNameSelectionPanel.bitwiseOr((int) this.field_j[this.field_b], var8Lifetime1 >>> var7);
          } else {
            var8Lifetime1 = 0;
          }
          if (param2 + (long)var7 >= 8L) {
            this.field_a = this.field_a + (8 - var7);
            param2 = param2 - (long)(-var7 + 8);
            this.field_b = this.field_b + 1;
            if (this.field_a == 512) {
              this.processBlock(0);
              this.field_b = 0;
              this.field_a = 0;
            }
            this.field_j[this.field_b] = (byte)ChatContextAndLeaderboardSupport.bitwiseAnd(255, var8Lifetime1 << -var7 + 8);
            this.field_a = this.field_a + (int)param2;
          } else {
            this.field_a = (int)((long)this.field_a + param2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_24_0 = var5;
          stackIn_24_1 = new StringBuilder().append("df.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void openRootQuickChatMenu(boolean param0) {
        if (!param0) {
          WhirlpoolHasher.clearStaticReferences(43);
        }
        LeaderboardQuery.showQuickChatMenu((byte) -18, PlayerReportPacketSupport.field_c);
    }

    final void reset(int param0) {
        int var2 = 0;
        int var3 = Chess.field_G;
        int var2Lifetime1;
        if (param0 < 51) {
          this.processBlock(88);
        }
        for (var2 = 0; 32 > var2; var2++) {
          this.field_f[var2] = (byte) 0;
        }
        this.field_a = 0;
        this.field_j[0] = (byte) 0;
        this.field_b = 0;
        for (var2Lifetime1 = 0; var2Lifetime1 < 8; var2Lifetime1++) {
          this.field_d[var2Lifetime1] = 0L;
        }
    }

    WhirlpoolHasher() {
        this.field_l = new long[8];
        this.field_h = new long[8];
        this.field_d = new long[8];
        this.field_a = 0;
        this.field_m = new long[8];
        this.field_b = 0;
        this.field_j = new byte[64];
        this.field_g = new long[8];
        this.field_f = new byte[32];
    }

    static {
        field_i = new int[]{4, 2, 3, 5, 6, 3, 2, 4, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4097, 4097, 4097, 4097, 4097, 4097, 4097, 4097, 4100, 4098, 4099, 4101, 4102, 4099, 4098, 4100};
        field_c = "Your friend list is full. Max of 100 for free users, and 200 for members.";
        field_k = "Don't mind";
    }
}
