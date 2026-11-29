/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BitPacketBuffer extends PacketBuffer {
    static String field_l;
    static int field_k;
    private IsaacRandom field_m;
    private int field_j;

    final static void beginCredentialLogin(String param0, String param1, int param2) {
        try {
          IndexedSpriteState.setCredentialsAndStartLogin(false, param1, param0, param2 ^ 150);
          if (param2 != 0) {
            field_k = 30;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ia.J(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final int readCipheredByte(int param0) {
        int fieldTemp$0 = 0;
        if (param0 != 255) {
          IntrusiveNode var3 = (IntrusiveNode) null;
          BitPacketBuffer.insertNodeBefore((IntrusiveNode) null, (IntrusiveNode) null, (byte) -73);
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          return this.payload[fieldTemp$0] - this.field_m.nextInt(param0 ^ 252) & 255;
        }
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        return this.payload[fieldTemp$1] - this.field_m.nextInt(param0 ^ 252) & 255;
    }

    final void writeCipheredByte(byte param0, int param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(param1 + this.field_m.nextInt(3));
        if (param0 >= 14) {
          return;
        }
        field_l = (String) null;
    }

    final static void insertNodeBefore(IntrusiveNode param0, IntrusiveNode param1, byte param2) {
        try {
          if (param2 != 57) {
            field_l = (String) null;
          }
          if (param0.previous != null) {
            param0.unlink(4);
          }
          param0.next = param1.next;
          param0.previous = param1;
          param0.previous.next = param0;
          param0.next.previous = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ia.G(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void endBitAccess(int param0) {
        int var2 = -5 / ((58 - param0) / 56);
        this.position = (this.field_j + 7) / 8;
    }

    public static void clearStaticReferences(int param0) {
        field_l = null;
        if (param0 > 29) {
          return;
        }
        IntrusiveNode var2 = (IntrusiveNode) null;
        BitPacketBuffer.insertNodeBefore((IntrusiveNode) null, (IntrusiveNode) null, (byte) -41);
    }

    final static boolean containsNameOrReverse(String param0, byte param1, String param2) {
        String var3 = null;
        int var4 = 0;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          var4 = 112 / ((param1 + 62) / 42);
          param2 = LoginCredentialType.replaceCharacter(param2, '_', "", (byte) -10);
          var3 = SocketArchiveNetworkClient.reverseString(param0, 0);
          stackIn_5_0 = (param2.indexOf(param0) != -1) || (param2.indexOf(var3) != -1);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_8_0 = var3_ref;
          stackIn_8_1 = new StringBuilder().append("ia.F(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final void setCipherSeed(int[] param0, byte param1) {
        try {
          this.field_m = new IsaacRandom(param0);
          int var3_int = -76 / ((param1 + 5) / 46);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ia.H(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void readCipheredBytes(int param0, byte param1, byte[] param2, int param3) {
        int fieldTemp$0 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = StarCannon.field_A;
        try {
          var5_int = 0;
          if (param1 != -54) {
            return;
          }
          while (var5_int < param0) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            param2[param3 + var5_int] = (byte)(this.payload[fieldTemp$0] - this.field_m.nextInt(FullscreenCountdownAndTooltipState.bitwiseXor((int) param1, -55)));
            var5_int++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("ia.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    final void beginBitAccess(boolean param0) {
        if (!param0) {
          return;
        }
        this.field_j = this.position * 8;
    }

    final int readBits(int param0, int param1) {
        int incrementValue$0 = 0;
        int var6 = StarCannon.field_A;
        int var3 = this.field_j >> 3;
        int var4 = -(this.field_j & 7) + param0;
        int var5 = 0;
        this.field_j = this.field_j + param1;
        while (param1 > var4) {
          incrementValue$0 = var3;
          var3++;
          var5 = var5 + ((NodeHashTableIterator.field_e[var4] & this.payload[incrementValue$0]) << -var4 + param1);
          param1 = param1 - var4;
          var4 = 8;
        }
        if (var4 == param1) {
          var5 = var5 + (NodeHashTableIterator.field_e[var4] & this.payload[var3]);
        } else {
          var5 = var5 + (this.payload[var3] >> -param1 + var4 & NodeHashTableIterator.field_e[param1]);
        }
        return var5;
    }

    BitPacketBuffer(int param0) {
        super(param0);
    }

    BitPacketBuffer(byte[] param0) {
        super(param0);
    }

    static {
        field_l = "Loading music";
    }
}
