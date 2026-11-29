/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CachedTextureProvider extends ProceduralTextureArchive implements TextureProvider {
    private ResourceArchive field_m;
    private ResourceArchive field_p;
    private boolean field_o;
    static int field_k;
    private LruNodeCache field_l;
    private int field_n;
    static int field_q;
    static int field_j;
    static int field_i;

    public final int[] getTexturePixels(int param0, float param1) {
        CachedProceduralTexture var3;
        CachedProceduralTexture stackIn_4_0;
        Object stackIn_4_1;
        ResourceArchive stackIn_4_2;
        float stackIn_4_3;
        Object stackIn_5_1;
        boolean stackIn_6_4 = false;
        Object stackIn_4_1Lifetime1;
        var3 = this.getOrLoadTexture(param0, (byte) -61);
        if (var3 == null) {
          return null;
        }
        boolean decompiledFrameRemainder0 = true;
        stackIn_4_0 = var3;
        stackIn_4_1 = this;
        stackIn_4_2 = this.field_p;
        stackIn_4_3 = param1;
        if (!this.field_o) {
          stackIn_5_1 = this;
          if (!this.getTextureMetadata(param0, (byte) 98).field_h) {
            stackIn_6_4 = false;
            decompiledFrameRemainder0 = false;
          }
          else {
            stackIn_4_1Lifetime1 = this;
          }
        }
        if (decompiledFrameRemainder0) {
          stackIn_6_4 = true;
        }
        return ((CachedProceduralTexture) (Object) stackIn_4_0).getOrRenderPixels((ProceduralTextureSource) (this), stackIn_4_2, stackIn_4_3, stackIn_6_4);
    }

    final static void writeHybridEncryptedPayload(byte param0, PacketBuffer param1, java.math.BigInteger param2, java.math.BigInteger param3, int param4, byte[] param5, int param6) {
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int[] var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int[] var12 = null;
        int[] var13 = null;
        int var9Lifetime1;
        var10 = Torquing.field_u;
        try {
          var7_int = RotationQuaternion.alignLengthToEightBytes((byte) 72, param4);
          if (HslAdjustTextureOperation.field_y == null) {
            HslAdjustTextureOperation.field_y = new java.security.SecureRandom();
          }
          var13 = new int[4];
          var12 = var13;
          var8 = var12;
          for (var9 = 0; 4 > var9; var9++) {
            var8[var9] = HslAdjustTextureOperation.field_y.nextInt();
          }
          if (param0 != 20) {
            CachedTextureProvider.sleepIgnoringInterrupts(-68L, 80);
          }
          if (Level.field_c == null ||
            !(var7_int <= Level.field_c.payload.length)) {
            Level.field_c = new PacketBuffer(var7_int);
          }
          Level.field_c.position = 0;
          Level.field_c.writeBytes(param4, param6, param5, (byte) -53);
          Level.field_c.padZerosTo(var7_int, 114);
          Level.field_c.encryptXtea(5479, var13);
          if (null == PlayerBall.field_k ||
            !(PlayerBall.field_k.payload.length >= 100)) {
            PlayerBall.field_k = new PacketBuffer(100);
          }
          PlayerBall.field_k.position = 0;
          PlayerBall.field_k.writeByte(90, 10);
          var11 = 0;
          var9Lifetime1 = var11;
          while (4 > var11) {
            PlayerBall.field_k.writeInt((byte) 60, var13[var11]);
            var11++;
          }
          PlayerBall.field_k.writeShort(param4, param0 + 52);
          PlayerBall.field_k.applyRsa(param2, param3, -64);
          param1.writeBytes(PlayerBall.field_k.position, 0, PlayerBall.field_k.payload, (byte) -62);
          param1.writeBytes(Level.field_c.position, 0, Level.field_c.payload, (byte) -104);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_24_0 = var7;
          stackIn_24_1 = new StringBuilder().append("op.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',');
          if (param2 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',');
          if (param3 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param6).append(')').toString());
        }
    }

    private final CachedProceduralTexture getOrLoadTexture(int param0, byte param1) {
        byte[] var4 = null;
        CachedProceduralTexture var3 = (CachedProceduralTexture) (this.field_l.get((long)param0, 4604));
        byte[] var4Lifetime1;
        if (var3 != null) {
          return var3;
        }
        if (param1 != -61) {
          field_k = -28;
          var4 = this.field_m.getFile(param0, param1 + 161, 0);
          if (var4 != null) {
            var3 = new CachedProceduralTexture(new PacketBuffer(var4));
            this.field_l.put((long)param0, var3, 0);
            return var3;
          }
          return null;
        }
        var4Lifetime1 = this.field_m.getFile(param0, param1 + 161, 0);
        if (var4Lifetime1 != null) {
          var3 = new CachedProceduralTexture(new PacketBuffer(var4Lifetime1));
          this.field_l.put((long)param0, var3, 0);
          return var3;
        }
        return null;
    }

    final static void sleepIgnoringInterrupts(long param0, int param1) {
        try {
          Throwable decompiledCaughtException = null;
          InterruptedException var3 = null;
          byte[] var4 = null;
          try {
            Thread.sleep(param0);
            if (param1 < 75) {
              var4 = (byte[]) null;
              CachedTextureProvider.writeHybridEncryptedPayload((byte) -95, (PacketBuffer) null, (java.math.BigInteger) null, (java.math.BigInteger) null, 124, (byte[]) null, -48);
              return;
            }
          } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (InterruptedException) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final boolean hasTexture(int param0) {
        return !this.getTextureMetadata(param0, (byte) 98).field_g;
    }

    public final int getTextureAlphaMode(int param0) {
        return this.getTextureMetadata(param0, (byte) 98).field_j;
    }

    final ProceduralTextureGraph getTextureGraph(byte param0, int param1) {
        CachedProceduralTexture var3 = null;
        CachedProceduralTexture var3Lifetime1;
        if (param0 <= 19) {
          field_j = 49;
          var3 = this.getOrLoadTexture(param1, (byte) -61);
          if (var3 != null) {
            return var3.field_u;
          }
          return null;
        }
        var3Lifetime1 = this.getOrLoadTexture(param1, (byte) -61);
        if (var3Lifetime1 != null) {
          return var3Lifetime1.field_u;
        }
        return null;
    }

    CachedTextureProvider(ResourceArchive param0, ResourceArchive param1, ResourceArchive param2, int param3, boolean param4) {
        super(param1, param0, param2);
        this.field_o = false;
        this.field_n = 50;
        try {
          this.field_m = param0;
          this.field_n = param3;
          this.field_p = param2;
          this.field_o = param4 ? true : false;
          this.field_l = new LruNodeCache(this.field_n);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "op.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    public final int getAverageTextureColor(int param0) {
        return this.getTextureMetadata(param0, (byte) 98).field_d & 65535;
    }

    public final boolean isTextureSize64(int param0) {
        if (this.field_o) {
          return true;
        }
        if (!this.getTextureMetadata(param0, (byte) 98).field_h) {
          return false;
        }
        return true;
    }

    static {
        TextHotspotBounds.setBenefitsAnimationTiming(50, -128);
    }
}
