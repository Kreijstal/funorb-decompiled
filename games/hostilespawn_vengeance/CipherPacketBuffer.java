/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CipherPacketBuffer extends PacketBuffer {
    static RgbSprite field_q;
    private IsaacGenerator field_r;
    static String field_v;
    private int field_x;
    static RgbSprite field_y;
    static RgbSprite field_t;
    static MusicTrack field_u;
    static int field_s;
    static String field_z;
    static RgbSprite field_w;

    final static RgbSprite[] createCenterOnlyFrameSprites(int param0, int param1) {
        RgbSprite[] var3 = new RgbSprite[9];
        RgbSprite[] var2 = var3;
        var3[4] = ProxySocketFactory.createSolidSquareSprite(-106, 64, param1);
        if (param0 < -7) {
          return var2;
        }
        CipherPacketBuffer.clearStaticReferences(117);
        return var2;
    }

    CipherPacketBuffer(byte[] param0) {
        super(param0);
    }

    CipherPacketBuffer(int param0) {
        super(param0);
    }

    final void setCipherSeed(int[] param0, int param1) {
        try {
          if (param1 != 8) {
            this.beginBitAccess(true);
          }
          this.field_r = new IsaacGenerator(param0);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "en.FB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final int readBits(int param0, boolean param1) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = HostileSpawn.field_I ? 1 : 0;
        int var3 = this.field_x >> 3;
        int var4Lifetime1;
        int var5Lifetime1;
        if (!param1) {
          field_z = (String) null;
        } else {
          var4 = -(7 & this.field_x) + 8;
          this.field_x = this.field_x + param0;
          var5 = 0;
          while (var4 < param0) {
            incrementValue$0 = var3;
            var3++;
            var5 = var5 + ((this.field_n[incrementValue$0] & LogoMesh.field_j[var4]) << -var4 + param0);
            param0 = param0 - var4;
            var4 = 8;
          }
          if (param0 == var4) {
            var5 = var5 + (LogoMesh.field_j[var4] & this.field_n[var3]);
          } else {
            var5 = var5 + (this.field_n[var3] >> -param0 + var4 & LogoMesh.field_j[param0]);
          }
          return var5;
        }
        var4Lifetime1 = -(7 & this.field_x) + 8;
        this.field_x = this.field_x + param0;
        var5Lifetime1 = 0;
        while (var4Lifetime1 < param0) {
          incrementValue$1 = var3;
          var3++;
          var5Lifetime1 = var5Lifetime1 + ((this.field_n[incrementValue$1] & LogoMesh.field_j[var4Lifetime1]) << -var4Lifetime1 + param0);
          param0 = param0 - var4Lifetime1;
          var4Lifetime1 = 8;
        }
        if (param0 == var4Lifetime1) {
          var5Lifetime1 = var5Lifetime1 + (LogoMesh.field_j[var4Lifetime1] & this.field_n[var3]);
        } else {
          var5Lifetime1 = var5Lifetime1 + (this.field_n[var3] >> -param0 + var4Lifetime1 & LogoMesh.field_j[param0]);
        }
        return var5Lifetime1;
    }

    final void beginBitAccess(boolean param0) {
        if (!param0) {
          this.field_x = 8 * this.field_i;
          return;
        }
        byte[] var3 = (byte[]) null;
        this.readCipheredBytes(0, 102, (byte[]) null, (byte) 55);
        this.field_x = 8 * this.field_i;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 == -10723) {
          field_z = null;
          field_w = null;
          field_u = null;
          field_v = null;
          field_y = null;
          field_q = null;
          field_t = null;
          return;
        }
    }

    final void endBitAccess(int param0) {
        int var2 = -24 % ((55 - param0) / 40);
        this.field_i = (this.field_x + 7) / 8;
    }

    final int readCipheredByte(int param0) {
        int fieldTemp$0 = 0;
        if (param0 == 64) {
          fieldTemp$0 = this.field_i;
          this.field_i = this.field_i + 1;
          return this.field_n[fieldTemp$0] - this.field_r.nextInt(true) & 255;
        }
        return 42;
    }

    final void readCipheredBytes(int param0, int param1, byte[] param2, byte param3) {
        int fieldTemp$0 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = HostileSpawn.field_I ? 1 : 0;
        try {
          var5_int = 0;
          if (param3 <= 66) {
            this.field_r = (IsaacGenerator) null;
          }
          while (param1 > var5_int) {
            fieldTemp$0 = this.field_i;
            this.field_i = this.field_i + 1;
            param2[var5_int + param0] = (byte)(this.field_n[fieldTemp$0] - this.field_r.nextInt(true));
            var5_int++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("en.EB(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    final void writeCipheredByte(int param0, int param1) {
        int fieldTemp$0 = this.field_i;
        this.field_i = this.field_i + 1;
        this.field_n[fieldTemp$0] = (byte)(this.field_r.nextInt(true) + param1);
        if (param0 != 19319) {
          this.field_x = -13;
          return;
        }
    }

    static {
        field_v = "Destroy the spawn queen.";
        field_y = new RgbSprite(8, 13);
        ArrayBlockSupport.fillInts(field_y.field_D, 0, 64, 8421376);
        field_q = new RgbSprite(8, 13);
        ArrayBlockSupport.fillInts(field_q.field_D, 0, 64, 16776960);
        field_t = new RgbSprite(8, 13);
        ArrayBlockSupport.fillInts(field_t.field_D, 0, 64, 65793);
        field_z = "Please check if address is correct";
    }
}
