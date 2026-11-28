/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CipherPacketBuffer extends PacketBuffer {
    static String field_l;
    static int field_k;
    static int[] field_n;
    private IsaacRandom field_o;
    private int field_m;

    final void beginBitAccess(int param0) {
        this.field_m = this.position * param0;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          return;
        }
        field_n = null;
        field_l = null;
    }

    final static void drawCenteredTextWithShadow(int param0, String param1, int param2, int param3, int param4) {
        WeightedObjectCache.field_f.drawCentred(param1, param0 - 1, param2, 0, 0);
        if (param4 != 8) {
          return;
        }
        try {
          WeightedObjectCache.field_f.drawCentred(param1, param0, -1 + param2, 0, 0);
          WeightedObjectCache.field_f.drawCentred(param1, param0, param2, param3, -1);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "ii.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void openAccountRegistrationPanel(int param0) {
        FullscreenNoticeType.field_b = new AccountRegistrationPanel();
        if (param0 != 8) {
          String var2 = (String) null;
          CipherPacketBuffer.wrapClientException((Throwable) null, (String) null);
          TextLayout.field_c.replaceContent(10768, FullscreenNoticeType.field_b);
          return;
        }
        TextLayout.field_c.replaceContent(10768, FullscreenNoticeType.field_b);
    }

    final void writeCipheredByte(boolean param0, int param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(param1 + this.field_o.nextInt((byte) 123));
        if (param0) {
          return;
        }
        this.field_m = 20;
    }

    final void endBitAccess(int param0) {
        this.position = (this.field_m + 7) / 8;
        if (param0 <= -36) {
          return;
        }
        byte[] var3 = (byte[]) null;
        this.readCipheredBytes(-77, -85, 1, (byte[]) null);
    }

    final void setCipherSeed(int[] param0, int param1) {
        try {
          this.field_o = new IsaacRandom(param0);
          if (param1 <= 83) {
            this.readBits(60, 33);
          }
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "ii.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final int readCipheredByte(byte param0) {
        if (param0 <= 1) {
          return -119;
        }
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        return this.payload[fieldTemp$0] - this.field_o.nextInt((byte) 123) & 255;
    }

    CipherPacketBuffer(int param0) {
        super(param0);
    }

    CipherPacketBuffer(byte[] param0) {
        super(param0);
    }

    final static ClientException wrapClientException(Throwable param0, String param1) {
        ClientException var2 = null;
        if (!(param0 instanceof ClientException)) {
          var2 = new ClientException(param0, param1);
        } else {
          var2 = (ClientException) ((Object) param0);
          var2.field_a = var2.field_a + ' ' + param1;
        }
        return var2;
    }

    final void readCipheredBytes(int param0, int param1, int param2, byte[] param3) {
        int fieldTemp$0 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = Bounce.field_N;
        try {
          var5_int = 0;
          if (param1 != 8) {
            return;
          }
          while (var5_int < param0) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            param3[var5_int + param2] = (byte)(this.payload[fieldTemp$0] - this.field_o.nextInt((byte) 123));
            var5_int++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("ii.J(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final int readBits(int param0, int param1) {
        int incrementValue$0 = 0;
        int var6 = Bounce.field_N;
        int var3 = this.field_m >> 3;
        int var4 = 8 - (this.field_m & param0);
        this.field_m = this.field_m + param1;
        int var5 = 0;
        while (var4 < param1) {
          incrementValue$0 = var3;
          var3++;
          var5 = var5 + ((this.payload[incrementValue$0] & FullscreenStatusDialog.field_N[var4]) << -var4 + param1);
          param1 = param1 - var4;
          var4 = 8;
        }
        if (var4 == param1) {
          var5 = var5 + (FullscreenStatusDialog.field_N[var4] & this.payload[var3]);
        } else {
          var5 = var5 + (this.payload[var3] >> -param1 + var4 & FullscreenStatusDialog.field_N[param1]);
        }
        return var5;
    }

    static {
        field_k = 0;
    }
}
