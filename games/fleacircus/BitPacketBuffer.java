/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BitPacketBuffer extends PacketBuffer {
    private int field_o;
    private IsaacRandom field_n;
    static PcmSample field_l;
    static String field_m;

    final void beginBitAccess(int param0) {
        this.field_o = param0 * this.position;
    }

    final void endBitAccess(int param0) {
        this.position = (this.field_o + 7) / param0;
    }

    BitPacketBuffer(byte[] param0) {
        super(param0);
    }

    final int readCipheredUnsignedByte(byte param0) {
        int fieldTemp$0 = 0;
        if (param0 == 47) {
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          return this.payload[fieldTemp$0] - this.field_n.nextInt(995108848) & 255;
        }
        this.endBitAccess(-38);
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        return this.payload[fieldTemp$1] - this.field_n.nextInt(995108848) & 255;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_m = null;
        if (param0 != 8) {
          return;
        }
        field_l = null;
    }

    final void writeCipheredByte(int param0, int param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(this.field_n.nextInt(995108848) + param1);
        if (param0 != 8) {
          this.field_n = (IsaacRandom) null;
        }
    }

    final int readBits(int param0, byte param1) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = fleas.field_A ? 1 : 0;
        int var3 = this.field_o >> 3;
        int var4Lifetime1;
        int var5Lifetime1;
        if (param1 != -87) {
          BitPacketBuffer.clearDeclaredStaticReferences(33);
        } else {
          var4 = 8 - (this.field_o & 7);
          var5 = 0;
          this.field_o = this.field_o + param0;
          while (var4 < param0) {
            incrementValue$0 = var3;
            var3++;
            var5 = var5 + ((ReconnectDialogSupport.field_d[var4] & this.payload[incrementValue$0]) << param0 - var4);
            param0 = param0 - var4;
            var4 = 8;
          }
          if (var4 != param0) {
            var5 = var5 + (this.payload[var3] >> var4 - param0 & ReconnectDialogSupport.field_d[param0]);
          } else {
            var5 = var5 + (ReconnectDialogSupport.field_d[var4] & this.payload[var3]);
          }
          return var5;
        }
        var4Lifetime1 = 8 - (this.field_o & 7);
        var5Lifetime1 = 0;
        this.field_o = this.field_o + param0;
        while (var4Lifetime1 < param0) {
          incrementValue$1 = var3;
          var3++;
          var5Lifetime1 = var5Lifetime1 + ((ReconnectDialogSupport.field_d[var4Lifetime1] & this.payload[incrementValue$1]) << param0 - var4Lifetime1);
          param0 = param0 - var4Lifetime1;
          var4Lifetime1 = 8;
        }
        if (var4Lifetime1 != param0) {
          var5Lifetime1 = var5Lifetime1 + (this.payload[var3] >> var4Lifetime1 - param0 & ReconnectDialogSupport.field_d[param0]);
        } else {
          var5Lifetime1 = var5Lifetime1 + (ReconnectDialogSupport.field_d[var4Lifetime1] & this.payload[var3]);
        }
        return var5Lifetime1;
    }

    final static void submitRetainedLoginCredentials(int param0) {
        if (param0 == 255) {
          DiskCacheWorker.beginLoginWithCredentials(UsernameLoginCredentials.field_j, true, PendingBinarySubmission.field_o, (byte) 54);
          OutgoingPacketState.field_c = true;
          return;
        }
        field_l = (PcmSample) null;
        DiskCacheWorker.beginLoginWithCredentials(UsernameLoginCredentials.field_j, true, PendingBinarySubmission.field_o, (byte) 54);
        OutgoingPacketState.field_c = true;
    }

    BitPacketBuffer(int param0) {
        super(param0);
    }

    final void readCipheredBytes(int param0, int param1, int param2, byte[] param3) {
        int var5_int = 0;
        int fieldTemp$0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = fleas.field_A ? 1 : 0;
        try {
          if (param0 < 66) {
            BitPacketBuffer.clearDeclaredStaticReferences(-43);
          }
          for (var5_int = 0; param1 > var5_int; var5_int++) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            param3[param2 + var5_int] = (byte)(this.payload[fieldTemp$0] - this.field_n.nextInt(995108848));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("ih.I(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void initializeIsaacCipher(int[] param0, byte param1) {
        try {
          this.field_n = new IsaacRandom(param0);
          if (param1 != 12) {
            this.writeCipheredByte(-95, -126);
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ih.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_m = "Flea Circus";
    }
}
