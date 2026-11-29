/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WhirlpoolHasher {
    private long[] field_d;
    private byte[] field_g;
    private long[] field_h;
    private long[] field_b;
    static String field_j;
    static Sprite[] field_a;
    private byte[] field_e;
    private long[] field_i;
    private long[] field_k;
    private int field_f;
    private int field_c;

    final static void writeHighscoreTableRequest(LeaderboardTable param0, int param1, int param2) {
        BitPacketBuffer var3 = null;
        try {
          if (param2 != -24045) {
            WhirlpoolHasher.createDecodedRgbSpriteFrames(101);
          }
          var3 = OutgoingPacketAndAccountPromptState.field_c;
          var3.writeCipheredByte(param1, param2 - 2147459603);
          var3.writeByte(1, 5);
          var3.writeByte(-113, 0);
          var3.writeShort(true, param0.field_o);
          var3.writeByte(50, param0.field_k);
          var3.writeByte(param2 ^ -24018, param0.field_l);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "fi.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void drawInsetResultsPanelFrame(int param0, boolean param1, int param2, int param3, int param4, int param5, int param6) {
        DisplayMode.drawNineSliceFrame(param4, param5, param2, PlayfieldAndMenuResources.field_d, param6, 2);
        DisplayMode.drawNineSliceFrame(param3, param0, (param4 - param3 >> 1) + param2, GrowableIntArray.field_b, param6 - (param0 - 18 >> 1), 2);
        DropTargetWidgetContainer.field_H.draw((param4 - param3 >> 1) + param2 - 20, -10 + param6);
        PasswordValidator.field_k.draw(-18 + param3 + ((-param3 + param4 >> 1) + param2), param6 - 10);
        if (!param1) {
          WhirlpoolHasher.clearStaticReferences(-46);
        }
    }

    static int bitwiseAnd(int param0, int param1) {
        return param0 & param1;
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
        var6 = SolKnight.field_L ? 1 : 0;
        var2 = 0;
        var3 = 0;
        while (var2 < 8) {
          this.field_k[var2] = LabeledWidgetContainer.bitwiseXor(StrongCacheEntry.bitwiseAnd((long)this.field_g[var3 + 7], 255L), LabeledWidgetContainer.bitwiseXor(StrongCacheEntry.bitwiseAnd((long)this.field_g[6 + var3] << 8, 65280L), LabeledWidgetContainer.bitwiseXor(StrongCacheEntry.bitwiseAnd((long)this.field_g[5 + var3], 255L) << 16, LabeledWidgetContainer.bitwiseXor(LabeledWidgetContainer.bitwiseXor(StrongCacheEntry.bitwiseAnd(255L, (long)this.field_g[3 + var3]) << 32, LabeledWidgetContainer.bitwiseXor(LabeledWidgetContainer.bitwiseXor((long)this.field_g[var3] << 56, StrongCacheEntry.bitwiseAnd((long)this.field_g[1 + var3], 255L) << 48), StrongCacheEntry.bitwiseAnd((long)this.field_g[var3 + 2] << 40, 280375465082880L))), StrongCacheEntry.bitwiseAnd(255L, (long)this.field_g[4 + var3]) << 24))));
          var3 += 8;
          var2++;
        }
        for (var2Lifetime1 = 0; var2Lifetime1 < 8; var2Lifetime1++) {
          dupTemp$0 = this.field_d[var2Lifetime1];
          arrayValue$1 = this.field_k[var2Lifetime1];
          this.field_b[var2Lifetime1] = dupTemp$0;
          this.field_i[var2Lifetime1] = LabeledWidgetContainer.bitwiseXor(arrayValue$1, dupTemp$0);
        }
        for (var2Lifetime2 = 1; var2Lifetime2 <= 10; var2Lifetime2++) {
          for (var3Lifetime1 = 0; var3Lifetime1 < 8; var3Lifetime1++) {
            this.field_h[var3Lifetime1] = 0L;
            var4 = 0;
            var5 = 56;
            while (var4 < 8) {
              this.field_h[var3Lifetime1] = LabeledWidgetContainer.bitwiseXor(this.field_h[var3Lifetime1], MenuScreen.field_c[var4][WhirlpoolHasher.bitwiseAnd(255, (int)(this.field_b[WhirlpoolHasher.bitwiseAnd(7, var3Lifetime1 - var4)] >>> var5))]);
              var5 -= 8;
              var4++;
            }
          }
          for (var3Lifetime1Lifetime1 = 0; var3Lifetime1Lifetime1 < 8; var3Lifetime1Lifetime1++) {
            this.field_b[var3Lifetime1Lifetime1] = this.field_h[var3Lifetime1Lifetime1];
          }
          this.field_b[0] = LabeledWidgetContainer.bitwiseXor(this.field_b[0], MenuScreen.field_g[var2Lifetime2]);
          for (var3Lifetime1Lifetime2 = 0; var3Lifetime1Lifetime2 < 8; var3Lifetime1Lifetime2++) {
            this.field_h[var3Lifetime1Lifetime2] = this.field_b[var3Lifetime1Lifetime2];
            var7 = 0;
            var4Lifetime1 = var7;
            var5Lifetime1 = 56;
            while (8 > var7) {
              this.field_h[var3Lifetime1Lifetime2] = LabeledWidgetContainer.bitwiseXor(this.field_h[var3Lifetime1Lifetime2], MenuScreen.field_c[var7][WhirlpoolHasher.bitwiseAnd(255, (int)(this.field_i[WhirlpoolHasher.bitwiseAnd(7, -var7 + var3Lifetime1Lifetime2)] >>> var5Lifetime1))]);
              var5Lifetime1 -= 8;
              var7++;
            }
          }
          for (var3Lifetime1Lifetime3 = 0; var3Lifetime1Lifetime3 < 8; var3Lifetime1Lifetime3++) {
            this.field_i[var3Lifetime1Lifetime3] = this.field_h[var3Lifetime1Lifetime3];
          }
        }
        if (param0 != 24843) {
          field_j = (String) null;
        }
        for (var2Lifetime3 = 0; var2Lifetime3 < 8; var2Lifetime3++) {
          this.field_d[var2Lifetime3] = LabeledWidgetContainer.bitwiseXor(this.field_d[var2Lifetime3], LabeledWidgetContainer.bitwiseXor(this.field_i[var2Lifetime3], this.field_k[var2Lifetime3]));
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_j = null;
        if (param0 != -18120) {
          field_a = (Sprite[]) null;
        }
    }

    final static String getActiveLoginPassword(byte param0) {
        if (param0 != 84) {
          return (String) null;
        }
        if (ContentTransitionDialog.field_Z == ComboAndScoreRowState.field_o) {
          return MouseWheelInput.field_e;
        }
        return DualLinkNode.field_j;
    }

    final void reset(byte param0) {
        int var2 = 0;
        int var3 = SolKnight.field_L ? 1 : 0;
        int var2Lifetime1;
        for (var2 = 0; var2 < 32; var2++) {
          this.field_e[var2] = (byte) 0;
        }
        if (param0 < 95) {
          WhirlpoolHasher.clearStaticReferences(-125);
        }
        this.field_f = 0;
        this.field_c = 0;
        this.field_g[0] = (byte) 0;
        for (var2Lifetime1 = 0; var2Lifetime1 < 8; var2Lifetime1++) {
          this.field_d[var2Lifetime1] = 0L;
        }
    }

    final void updateBits(long param0, byte[] param1, int param2) {
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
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
        int var8Lifetime1;
        var13 = SolKnight.field_L ? 1 : 0;
        try {
          var5_int = 0;
          var6 = -((int)param0 & 7) + 8 & 7;
          var7 = this.field_f & 7;
          var9 = param0;
          var11 = 31;
          var12 = 0;
          while (var11 >= 0) {
            var12 = var12 + ((255 & (int)var9) + (this.field_e[var11] & 255));
            this.field_e[var11] = (byte)var12;
            var9 = var9 >>> 8;
            var12 = var12 >>> 8;
            var11--;
          }
          while (8L < param0) {
            var8 = 255 & param1[var5_int] << var6 | (param1[var5_int + 1] & 255) >>> 8 - var6;
            if (var8 >= 0 &&
              var8 < 256) {
              this.field_g[this.field_c] = (byte)ProxySocketConnector.bitwiseOr((int) this.field_g[this.field_c], var8 >>> var7);
              this.field_c = this.field_c + 1;
              this.field_f = this.field_f + (8 - var7);
              if (this.field_f == 512) {
                this.processBlock(24843);
                this.field_c = 0;
                this.field_f = 0;
              }
              this.field_g[this.field_c] = (byte)WhirlpoolHasher.bitwiseAnd(255, var8 << -var7 + 8);
              var5_int++;
              this.field_f = this.field_f + var7;
              param0 = param0 - 8L;
              continue;
            }
            throw new RuntimeException("LOGIC ERROR");
          }
          if ((long)param2 >= param0) {
            var8Lifetime1 = 0;
          } else {
            var8Lifetime1 = 255 & param1[var5_int] << var6;
            this.field_g[this.field_c] = (byte)ProxySocketConnector.bitwiseOr((int) this.field_g[this.field_c], var8Lifetime1 >>> var7);
          }
          if (param0 + (long)var7 >= 8L) {
            this.field_f = this.field_f + (8 - var7);
            this.field_c = this.field_c + 1;
            param0 = param0 - (long)(8 - var7);
            if (512 == this.field_f) {
              this.processBlock(24843);
              this.field_c = 0;
              this.field_f = 0;
            }
            this.field_g[this.field_c] = (byte)WhirlpoolHasher.bitwiseAnd(var8Lifetime1 << -var7 + 8, 255);
            this.field_f = this.field_f + (int)param0;
          } else {
            this.field_f = (int)((long)this.field_f + param0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_23_0 = var5;
          stackIn_23_1 = new StringBuilder().append("fi.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param2).append(')').toString());
        }
    }

    final static Sprite[] createDecodedRgbSpriteFrames(int param0) {
        int var2 = 0;
        int var3 = 0;
        byte[] var4 = null;
        int[] var5 = null;
        int var6 = 0;
        int var7 = SolKnight.field_L ? 1 : 0;
        if (param0 != 255) {
          return (Sprite[]) null;
        }
        Sprite[] var1 = new Sprite[NameSuggestionAndLockedAchievementResources.field_c];
        for (var2 = 0; NameSuggestionAndLockedAchievementResources.field_c > var2; var2++) {
          var3 = DisplayMode.field_b[var2] * NameSuggestionAndMenuLayoutState.field_l[var2];
          var4 = ConnectionLostAndAchievementResources.field_c[var2];
          var5 = new int[var3];
          for (var6 = 0; var3 > var6; var6++) {
            var5[var6] = GuestPlayConfirmationForm.field_H[WhirlpoolHasher.bitwiseAnd((int) var4[var6], 255)];
          }
          var1[var2] = new Sprite(MouseInputHandler.field_a, AccountMenuPainter.field_e, IndexedSpriteState.field_h[var2], AccountFeedbackAndFrameHistory.field_d[var2], NameSuggestionAndMenuLayoutState.field_l[var2], DisplayMode.field_b[var2], var5);
        }
        FullscreenAndAccountMenuResources.clearSpriteDecodeBuffers((byte) -97);
        return var1;
    }

    WhirlpoolHasher() {
        this.field_b = new long[8];
        this.field_e = new byte[32];
        this.field_i = new long[8];
        this.field_k = new long[8];
        this.field_g = new byte[64];
        this.field_f = 0;
        this.field_h = new long[8];
        this.field_d = new long[8];
        this.field_c = 0;
    }

    final void finishDigest(byte[] param0, int param1, byte param2) {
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
        byte[] var9 = null;
        var8 = SolKnight.field_L ? 1 : 0;
        try {
          this.field_g[this.field_c] = (byte)ProxySocketConnector.bitwiseOr((int) this.field_g[this.field_c], 128 >>> WhirlpoolHasher.bitwiseAnd(7, this.field_f));
          this.field_c = this.field_c + 1;
          if (param2 < 106) {
            var9 = (byte[]) null;
            this.finishDigest((byte[]) null, 111, (byte) -30);
          }
          if (this.field_c > 32) {
            while (64 > this.field_c) {
              fieldTemp$0 = this.field_c;
              this.field_c = this.field_c + 1;
              this.field_g[fieldTemp$0] = (byte) 0;
            }
            this.processBlock(24843);
            this.field_c = 0;
          }
          while (this.field_c < 32) {
            fieldTemp$1 = this.field_c;
            this.field_c = this.field_c + 1;
            this.field_g[fieldTemp$1] = (byte) 0;
          }
          ArrayBlockSupport.copyByteRange(this.field_e, 0, this.field_g, 32, 32);
          this.processBlock(24843);
          var4_int = 0;
          var5 = param1;
          while (var4_int < 8) {
            var6 = this.field_d[var4_int];
            param0[var5] = (byte)(int)(var6 >>> 56);
            param0[1 + var5] = (byte)(int)(var6 >>> 48);
            param0[2 + var5] = (byte)(int)(var6 >>> 40);
            param0[3 + var5] = (byte)(int)(var6 >>> 32);
            param0[var5 + 4] = (byte)(int)(var6 >>> 24);
            param0[5 + var5] = (byte)(int)(var6 >>> 16);
            param0[6 + var5] = (byte)(int)(var6 >>> 8);
            param0[var5 + 7] = (byte)(int)var6;
            var5 += 8;
            var4_int++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_16_0 = var4;
          stackIn_16_1 = new StringBuilder().append("fi.H(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    static {
        field_j = "Unfortunately we are unable to create an account for you at this time.";
    }
}
