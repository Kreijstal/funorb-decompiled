/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CipheredBitPacketBuffer extends PacketBuffer {
    static int field_w;
    static String field_v;
    static int field_t;
    static String field_x;
    private int field_s;
    private IsaacRandom field_u;

    public static void clearStaticReferences(int param0) {
        field_x = null;
        int var1 = 85 % ((param0 - 44) / 60);
        field_v = null;
    }

    final int readCipheredByte(byte param0) {
        int fieldTemp$0 = 0;
        if (param0 == -9) {
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          return 255 & this.payload[fieldTemp$0] - this.field_u.nextInt(-609392408);
        }
        field_x = (String) null;
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        return 255 & this.payload[fieldTemp$1] - this.field_u.nextInt(-609392408);
    }

    final void readCipheredBytes(byte[] param0, boolean param1, int param2, int param3) {
        int var5_int = 0;
        int fieldTemp$0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = stellarshard.field_B;
        try {
          if (!param1) {
            this.field_u = (IsaacRandom) null;
          }
          for (var5_int = 0; param3 > var5_int; var5_int++) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            param0[param2 + var5_int] = (byte)(this.payload[fieldTemp$0] - this.field_u.nextInt(-609392408));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("ha.G(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void writeCipheredByte(int param0, int param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(this.field_u.nextInt(param1 - 609393358) + param0);
        if (param1 != 950) {
          this.writeCipheredByte(-75, 25);
        }
    }

    final void initializeCipher(int[] param0, int param1) {
        try {
          if (param1 != -1001) {
            field_w = -27;
          }
          this.field_u = new IsaacRandom(param0);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ha.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void writeEncryptedLoginPayload(java.math.BigInteger param0, PacketBuffer param1, PacketBuffer param2, int param3, java.math.BigInteger param4) {
        try {
          if (param3 >= -94) {
            CipheredBitPacketBuffer.findFreeScorePopupSlot(109);
          }
          ClientProtocolSupport.writeHybridEncryptedPayload(-13791, param1, param0, param4, param2.payload, param2.position, 0);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ha.J(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static int findFreeScorePopupSlot(int param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int stackIn_8_0 = 0;
        int stackIn_11_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var2 = stellarshard.field_B;
        try {
          if (param0 != -1001) {
            CipheredBitPacketBuffer.findFreeScorePopupSlot(28);
          }
          for (var1_int = 0; var1_int < 1000; var1_int++) {
            if (null == EmailLoginCredentials.field_e[var1_int]) {
              stackIn_8_0 = var1_int;
              return stackIn_8_0;
            }
          }
          stackIn_11_0 = -1;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1), "ha.F(" + param0 + ')');
        }
    }

    final int readBits(int param0, int param1) {
        int incrementValue$0 = 0;
        int var6 = stellarshard.field_B;
        int var3 = this.field_s >> 3;
        int var4 = -(this.field_s & 7) + param1;
        this.field_s = this.field_s + param0;
        int var5 = 0;
        while (param0 > var4) {
          incrementValue$0 = var3;
          var3++;
          var5 = var5 + ((KeyCodeMap.field_d[var4] & this.payload[incrementValue$0]) << -var4 + param0);
          param0 = param0 - var4;
          var4 = 8;
        }
        if (param0 == var4) {
          var5 = var5 + (KeyCodeMap.field_d[var4] & this.payload[var3]);
        } else {
          var5 = var5 + (this.payload[var3] >> var4 - param0 & KeyCodeMap.field_d[param0]);
        }
        return var5;
    }

    CipheredBitPacketBuffer(byte[] param0) {
        super(param0);
    }

    final void endBitAccess(byte param0) {
        int var2 = 47 % ((-50 - param0) / 57);
        this.position = (this.field_s + 7) / 8;
    }

    CipheredBitPacketBuffer(int param0) {
        super(param0);
    }

    final void beginBitAccess(int param0) {
        this.field_s = param0 * this.position;
    }

    static {
        field_x = "Phase shield";
        field_v = "Try again";
    }
}
