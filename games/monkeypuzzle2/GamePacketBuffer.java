/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GamePacketBuffer extends PacketBuffer {
    private IsaacRandom field_j;
    private int field_i;
    static Sprite[][] field_m;
    static int field_n;
    static int[] field_k;
    static int[] field_l;

    final void writeCipheredByte(boolean param0, int param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(param1 + this.field_j.nextInt(0));
        if (!param0) {
          this.field_i = -91;
        }
    }

    final void initializeCipher(int[] param0, int param1) {
        try {
          if (param1 != 0) {
            GamePacketBuffer.sortAndLimitRankingRows((byte) 106, 53);
          }
          this.field_j = new IsaacRandom(param0);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "hb.DB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void beginBitAccess(int param0) {
        this.field_i = param0 * this.position;
    }

    final static void appendRankingRow(int param0, int param1, int param2, int param3, int param4, int param5) {
        StartupLogoAndLoginSupport.field_b[ConfirmedEmailAvailabilityValidator.field_n] = param1;
        ChatMessage.field_f[ConfirmedEmailAvailabilityValidator.field_n] = ConfirmedEmailAvailabilityValidator.field_n;
        WhirlpoolHasher.field_e[ConfirmedEmailAvailabilityValidator.field_n] = param3;
        if (param3 > ModalDialogHost.field_G) {
          ClientNoticeTextResources.field_g = param3;
        }
        if (HighscoreAndArchiveState.field_j > param3) {
          ModalDialog.field_C = param3;
        }
        EmailQueryAndPieceConnectionSupport.field_a[ConfirmedEmailAvailabilityValidator.field_n] = param2;
        DebouncedFieldValidator.field_c[ConfirmedEmailAvailabilityValidator.field_n] = param0;
        SocialContactEntry.field_fb[ConfirmedEmailAvailabilityValidator.field_n] = param5;
        int var6 = param0 + (param2 + param5);
        int var7 = var6 == 0 ? 0 : param2 * 1000 / var6;
        AccountServiceResult.field_c[ConfirmedEmailAvailabilityValidator.field_n] = var7;
        if (param4 != 1000) {
          field_k = (int[]) null;
        }
        if (!(var7 >= ModalDialog.field_C)) {
          ModalDialog.field_C = var7;
        }
        if (ClientNoticeTextResources.field_g < var7) {
          ClientNoticeTextResources.field_g = var7;
        }
        ConfirmedEmailAvailabilityValidator.field_n = ConfirmedEmailAvailabilityValidator.field_n + 1;
    }

    final int readCipheredByte(int param0) {
        int var2 = -21 % ((-81 - param0) / 36);
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        return this.payload[fieldTemp$0] - this.field_j.nextInt(0) & 255;
    }

    final static int countMarkedTutorialHints(boolean param0) {
        int var2 = 0;
        int var1_int = 0;
        int var3 = 0;
        int stackIn_11_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var3 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var1_int = 0;
          if (param0) {
            GamePacketBuffer.clearPacketSupportReferences((byte) 17);
          }
          for (var2 = 0; var2 < 5; var2++) {
            if (ConfirmedEmailAvailabilityValidator.field_o[var2]) {
              var1_int++;
            }
          }
          stackIn_11_0 = var1_int;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "hb.FB(" + param0 + ')');
        }
    }

    public static void clearPacketSupportReferences(byte param0) {
        field_l = null;
        field_k = null;
        field_m = (Sprite[][]) null;
        if (param0 < 108) {
          GamePacketBuffer.drawDimmedAccountDialogBackdrop(91, true);
        }
    }

    final void readCipheredBytes(byte param0, int param1, int param2, byte[] param3) {
        int var5_int = 0;
        int fieldTemp$0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param0 != 118) {
            return;
          }
          for (var5_int = 0; param2 > var5_int; var5_int++) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            param3[var5_int + param1] = (byte)(this.payload[fieldTemp$0] - this.field_j.nextInt(0));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("hb.OA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void endBitAccess(int param0) {
        int var2 = -106 % ((param0 + 25) / 59);
        this.position = (this.field_i + 7) / 8;
    }

    GamePacketBuffer(byte[] param0) {
        super(param0);
    }

    final static void sortAndLimitRankingRows(byte param0, int param1) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          RankingAndMusicSupport.sortRankingRowRange((byte) -92, ModalDialogHost.field_G, ConfirmedEmailAvailabilityValidator.field_n, 0, true, HighscoreAndArchiveState.field_j, param1);
          for (var2_int = 0; var2_int < ConfirmedEmailAvailabilityValidator.field_n; var2_int++) {
            ChatMessage.field_f[var2_int + param1] = var2_int;
          }
          if (param0 <= 90) {
            GamePacketBuffer.appendRankingRow(-29, -107, -3, 17, 7, 5);
          }
          RankingAndMusicSupport.sortRankingRowRange((byte) -78, ClientNoticeTextResources.field_g, param1 + ConfirmedEmailAvailabilityValidator.field_n, param1, false, ModalDialog.field_C, param1 + param1);
          if (ConfirmedEmailAvailabilityValidator.field_n > param1) {
            ConfirmedEmailAvailabilityValidator.field_n = param1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var2), "hb.QA(" + param0 + ',' + param1 + ')');
        }
    }

    GamePacketBuffer(int param0) {
        super(param0);
    }

    final static int pollAccountDetailsValidation(int param0, AccountFormTextValue param1, AccountFormTextValue param2) {
        RuntimeException var3 = null;
        String var4 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -7468) {
            field_l = (int[]) null;
          }
          var4 = (String) null;
          stackIn_3_0 = MouseInputHandler.pollAccountDetailsOrRegistration(0, param1, -1, false, param2, 0, (String) null);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("hb.SA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final int readBits(int param0, int param1) {
        int incrementValue$0 = 0;
        int var6 = MonkeyPuzzle2.field_F ? 1 : 0;
        int var3 = this.field_i >> 3;
        int var4 = -(this.field_i & 7) + param0;
        int var5 = 0;
        this.field_i = this.field_i + param1;
        while (var4 < param1) {
          incrementValue$0 = var3;
          var3++;
          var5 = var5 + ((SecondaryNodeDequeIterator.field_d[var4] & this.payload[incrementValue$0]) << param1 - var4);
          param1 = param1 - var4;
          var4 = 8;
        }
        if (param1 != var4) {
          var5 = var5 + (this.payload[var3] >> var4 - param1 & SecondaryNodeDequeIterator.field_d[param1]);
        } else {
          var5 = var5 + (this.payload[var3] & SecondaryNodeDequeIterator.field_d[var4]);
        }
        return var5;
    }

    final static void drawDimmedAccountDialogBackdrop(int param0, boolean param1) {
        int var2 = -57 % ((param0 - 52) / 40);
        MouseWheelInput.drawAccountDialogBackdrop(192, true, param1);
    }

    static {
        int var1 = 0;
        int var2 = 0;
        int var0;
        field_k = new int[256];
        field_l = new int[1024];
        field_m = new Sprite[5][];
        for (var1 = 0; var1 < 256; var1++) {
          var0 = var1;
          for (var2 = 0; 8 > var2; var2++) {
            if ((1 & var0) != 1) {
              var0 = var0 >>> 1;
            } else {
              var0 = -306674912 ^ var0 >>> 1;
            }
          }
          field_k[var1] = var0;
        }
    }
}
