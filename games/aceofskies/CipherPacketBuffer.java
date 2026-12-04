/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CipherPacketBuffer extends PacketBuffer {
    static TextureCombineSource field_p;
    private int field_q;
    private IsaacRandom field_l;
    static RenderSprite[] brassSliderSprites;
    static long field_o;
    static SpriteData[] fontSpriteData;

    public static void clearStaticReferences(byte param0) {
        fontSpriteData = null;
        brassSliderSprites = null;
        field_p = null;
        if (param0 <= 91) {
          CipherPacketBuffer.clearStaticReferences((byte) -94);
        }
    }

    final void writeCipheredOpcode(int obfuscationGuard, int opcode) {
        if (obfuscationGuard >= 35) {
          int fieldTemp$0 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$0] = (byte)(this.field_l.nextInt(256) + opcode);
          return;
        }
    }

    final void readCipheredBytes(byte[] param0, int param1, int param2, boolean param3) {
        String stackIn_10_2 = null;
        int var6 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param3) {
            field_o = 102L;
          }
          for (int var5_int = 0; param1 > var5_int; var5_int++) {
            int fieldTemp$0 = this.position;
            this.position = this.position + 1;
            param0[param2 + var5_int] = (byte)(this.payload[fieldTemp$0] - this.field_l.nextInt(256));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_9_0 = var5;
          StringBuilder stackIn_9_1 = new StringBuilder().append("dl.E(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void beginBitAccess(int param0) {
        this.field_q = 8 * this.position;
        int var2 = -79 / ((-15 - param0) / 44);
    }

    final void endBitAccess(byte param0) {
        this.position = (this.field_q + 7) / 8;
        if (param0 <= 33) {
          brassSliderSprites = (RenderSprite[]) null;
        }
    }

    CipherPacketBuffer(byte[] param0) {
        super(param0);
    }

    final static String describeIncomingPacket(byte param0) {
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        String var6 = "(" + ScoreSubmission.field_l + " " + CommonUiAssetLoader.field_b + " " + AlphaWidgetContainer.field_w + ") " + TooltipTimingAndCalendarState.field_b;
        String var1 = var6;
        if (ArchiveRequest.field_s <= 0) {
          if (param0 == 65) {
            return var1;
          }
          CipherPacketBuffer.describeIncomingPacket((byte) -78);
          return var1;
        }
        String var1Lifetime1 = var6 + ":";
        for (int var2 = 0; ArchiveRequest.field_s > var2; var2++) {
          String var7 = var1Lifetime1 + ' ';
          var1Lifetime1 = var7;
          int var3 = IntKeyLookup.incomingPacket.payload[var2] & 255;
          int var4 = var3 >> 4;
          if (var4 >= 10) {
            var4 += 55;
          } else {
            var4 += 48;
          }
          var3 = var3 & 15;
          if (var3 >= 10) {
            var3 += 55;
          } else {
            var3 += 48;
          }
          String var8 = var7 + (char)var4;
          var1Lifetime1 = var8 + (char)var3;
        }
        if (param0 == 65) {
          return var1Lifetime1;
        }
        CipherPacketBuffer.describeIncomingPacket((byte) -78);
        return var1Lifetime1;
    }

    final void initializeOpcodeCipher(boolean obfuscationGuard, int[] seed) {
        try {
          if (!obfuscationGuard) {
            int[] var4 = (int[]) null;
            this.initializeOpcodeCipher(true, (int[]) null);
          }
          this.field_l = new IsaacRandom(seed);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "dl.F(" + obfuscationGuard + ',' + (seed != null ? "{...}" : "null") + ')');
        }
    }

    CipherPacketBuffer(int param0) {
        super(param0);
    }

    final int readCipheredOpcode(byte param0) {
        if (param0 <= -1) {
          int fieldTemp$0 = this.position;
          this.position = this.position + 1;
          return 255 & this.payload[fieldTemp$0] - this.field_l.nextInt(256);
        }
        field_p = (TextureCombineSource) null;
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        return 255 & this.payload[fieldTemp$1] - this.field_l.nextInt(256);
    }

    final int readBits(byte param0, int param1) {
        int var7 = AceOfSkies.obfuscationControl ? 1 : 0;
        int var3 = this.field_q >> 3;
        int var4 = 8 - (this.field_q & 7);
        int var6 = 97 / ((17 - param0) / 60);
        this.field_q = this.field_q + param1;
        int var5 = 0;
        while (param1 > var4) {
          int incrementValue$0 = var3;
          var3++;
          var5 = var5 + ((IntrusiveDeque.field_f[var4] & this.payload[incrementValue$0]) << param1 - var4);
          param1 = param1 - var4;
          var4 = 8;
        }
        if (param1 == var4) {
          var5 = var5 + (IntrusiveDeque.field_f[var4] & this.payload[var3]);
        } else {
          var5 = var5 + (this.payload[var3] >> -param1 + var4 & IntrusiveDeque.field_f[param1]);
        }
        return var5;
    }

    static {
        field_p = new TextureCombineSource();
    }
}
