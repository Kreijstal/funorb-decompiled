/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CipherPacketBuffer extends PacketBuffer {
    static RgbSprite field_w;
    private IsaacRandom field_v;
    static int field_s;
    private int field_t;
    static String field_x;
    static VolumeAdjustedMusicTrack field_u;

    final void writeCipheredByte(byte param0, int param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(param1 + this.field_v.nextInt(26979));
        if (param0 > -76) {
          this.field_t = 30;
        }
    }

    final void setCipherSeed(int[] param0, byte param1) {
        try {
          int var3_int = -58 % ((-42 - param1) / 36);
          this.field_v = new IsaacRandom(param0);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "wj.H(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final int readCipheredByte(int param0) {
        if (param0 != 255) {
          return -17;
        }
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        return 255 & this.payload[fieldTemp$0] - this.field_v.nextInt(26979);
    }

    final int readBits(int param0, int param1) {
        int incrementValue$0 = 0;
        int var7 = DungeonAssault.field_K;
        int var3 = this.field_t >> 3;
        int var4 = -(7 & this.field_t) + 8;
        int var5 = 0;
        this.field_t = this.field_t + param1;
        int var6 = -50 % ((param0 - 15) / 58);
        while (param1 > var4) {
          incrementValue$0 = var3;
          var3++;
          var5 = var5 + ((this.payload[incrementValue$0] & RememberedLoginMethod.field_b[var4]) << -var4 + param1);
          param1 = param1 - var4;
          var4 = 8;
        }
        if (var4 == param1) {
          var5 = var5 + (this.payload[var3] & RememberedLoginMethod.field_b[var4]);
        } else {
          var5 = var5 + (this.payload[var3] >> -param1 + var4 & RememberedLoginMethod.field_b[param1]);
        }
        return var5;
    }

    final void endBitAccess(byte param0) {
        this.position = (this.field_t + 7) / 8;
        if (param0 <= 19) {
          this.endBitAccess((byte) -32);
        }
    }

    CipherPacketBuffer(int param0) {
        super(param0);
    }

    CipherPacketBuffer(byte[] param0) {
        super(param0);
    }

    final void readCipheredBytes(int param0, byte param1, int param2, byte[] param3) {
        int var5_int = 0;
        int fieldTemp$0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = DungeonAssault.field_K;
        try {
          for (var5_int = 0; var5_int < param2; var5_int++) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            param3[var5_int + param0] = (byte)(this.payload[fieldTemp$0] - this.field_v.nextInt(26979));
          }
          if (param1 != 95) {
            this.beginBitAccess(true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("wj.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        field_u = null;
        field_w = null;
        field_x = null;
        if (param0 != 7) {
          field_s = -114;
        }
    }

    final void beginBitAccess(boolean param0) {
        if (param0) {
          return;
        }
        this.field_t = 8 * this.position;
    }

    static {
        field_x = "The changes you have made to your dungeon have not yet been saved. Would you like them to be saved now?";
    }
}
