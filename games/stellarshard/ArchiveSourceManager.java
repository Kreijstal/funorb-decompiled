/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveSourceManager {
    private DiskCacheWorker field_j;
    private NetworkArchiveRequest field_f;
    private PacketBuffer field_d;
    private java.math.BigInteger field_b;
    private CachedArchiveSource[] field_a;
    static int field_i;
    static int[] field_h;
    static int field_e;
    private java.math.BigInteger field_c;
    private ArchiveNetworkClient field_g;

    final void pollArchiveSources(byte param0) {
        int var2;
        int var3;
        int var4;
        int var2Lifetime1;
        var3 = stellarshard.field_B;
        if (null == this.field_a) {
          return;
        }
        for (var2 = 0; var2 < this.field_a.length; var2++) {
          if (null != this.field_a[var2]) {
            this.field_a[var2].pollGroupPrefetches(13596);
          }
        }
        if (param0 != -123) {
          this.field_f = (NetworkArchiveRequest) null;
        }
        var4 = 0;
        var2Lifetime1 = var4;
        while (var4 < this.field_a.length) {
          if (this.field_a[var4] != null) {
            this.field_a[var4].pollBackgroundRequests(false);
          }
          var4++;
        }
        return;
    }

    final static boolean isAppletStartupMarkerSet(boolean param0, java.applet.Applet param1) {
        try {
          int var5 = 0;
          RuntimeException var2 = null;
          String var3 = null;
          String[] var4 = null;
          int var6 = 0;
          int var7 = 0;
          CipheredBitPacketBuffer var8 = null;
          String var9 = null;
          boolean stackIn_20_0 = false;
          RuntimeException stackIn_23_0 = null;
          StringBuilder stackIn_23_1 = null;
          String stackIn_24_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2_ref = null;
          var7 = stellarshard.field_B;
          try {
            if (GzipDecompressor.field_c) {
              return true;
            }
            try {
              var9 = "tuhstatbut";
              var3 = (String) (JavaScriptBridge.callWithoutArguments("getcookies", param1, (byte) 78));
              var4 = GameFontResources.splitOnCharacter(';', var3, 10287);
              for (var5 = 0; var5 < var4.length; var5++) {
                var6 = var4[var5].indexOf('=');
                if (var6 >= 0 &&
                  var4[var5].substring(0, var6).trim().equals(var9)) {
                  return true;
                }
              }
              if (!param0) {
                var8 = (CipheredBitPacketBuffer) null;
                ArchiveSourceManager.readPackedShortArray((byte) 94, (short[]) null, -37, (CipheredBitPacketBuffer) null);
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = decompiledCaughtException;
            }
            stackIn_20_0 = (null != param1.getParameter("tuhstatbut"));
            return stackIn_20_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_23_0 = var2;
            stackIn_23_1 = new StringBuilder().append("vh.D(").append(param0).append(',');
            if (param1 == null) {
              stackIn_24_2 = "null";
            } else {
              stackIn_24_2 = "{...}";
            }
            throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final CachedArchiveSource getOrCreateArchiveSource(int param0, SectorCacheStore param1, SectorCacheStore param2, boolean param3, int param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        CachedArchiveSource var9 = null;
        byte[] var13 = null;
        CachedArchiveSource stackIn_8_0 = null;
        CachedArchiveSource stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_d == null) {
            throw new RuntimeException();
          }
          if (0 <= param4 &&
            this.field_a.length > param4) {
            if (this.field_a[param4] != null) {
              stackIn_8_0 = this.field_a[param4];
              return stackIn_8_0;
            }
            this.field_d.position = 6 + 72 * param4;
            var6_int = this.field_d.readInt(false);
            var7 = this.field_d.readInt(false);
            var13 = new byte[param0];
            this.field_d.readBytes(0, (byte) -101, 64, var13);
            var9 = new CachedArchiveSource(param4, param1, param2, this.field_g, this.field_j, var6_int, var13, var7, param3);
            this.field_a[param4] = var9;
            stackIn_10_0 = var9;
            return stackIn_10_0;
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_13_0 = var6;
          stackIn_13_1 = new StringBuilder().append("vh.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static short[] readPackedShortArray(byte param0, short[] param1, int param2, CipheredBitPacketBuffer param3) {
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        short[] stackIn_18_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var8 = stellarshard.field_B;
        try {
          if (param0 < 21) {
            field_e = -63;
          }
          var4_int = param3.readBits(param2, 8);
          if (var4_int == 0) {
            return null;
          }
          if (param1 == null ||
            param1.length != var4_int) {
            param1 = new short[var4_int];
          }
          var5 = param3.readBits(4, 8);
          var6 = (short)param3.readBits(16, 8);
          if (0 < var5) {
            for (var7 = 0; var4_int > var7; var7++) {
              param1[var7] = (short)(var6 + param3.readBits(var5, 8));
            }
          } else {
            for (var7 = 0; var7 < var4_int; var7++) {
              param1[var7] = (short)var6;
            }
          }
          stackIn_18_0 = (short[]) (param1);
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_21_0 = var4;
          stackIn_21_1 = new StringBuilder().append("vh.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    ArchiveSourceManager(ArchiveNetworkClient param0, DiskCacheWorker param1) {
        this(param0, param1, (java.math.BigInteger) null, (java.math.BigInteger) null);
    }

    public static void resetStaticState(byte param0) {
        if (param0 != 48) {
          field_i = 87;
        }
        field_h = null;
    }

    final boolean loadMasterIndex(int param0) {
        int var8 = 0;
        int var3;
        byte[] var4;
        byte[] var5;
        java.math.BigInteger var6_ref_java_math_BigInteger;
        int var6;
        int var9;
        PacketBuffer var11;
        byte[] var12;
        java.math.BigInteger var13;
        byte[] var14;
        byte[] var16;
        var9 = stellarshard.field_B;
        if (null != this.field_d) {
          return true;
        }
        if (this.field_f == null) {
          if (this.field_g.isPriorityQueueFull(2)) {
            return false;
          }
          this.field_f = this.field_g.enqueueRequest((byte) 0, 255, true, 255, true);
        }
        if (this.field_f.field_w) {
          return false;
        }
        var11 = new PacketBuffer(this.field_f.getData(-27203));
        var11.position = 5;
        var3 = var11.readUnsignedByte(4);
        var11.position = var11.position + 72 * var3;
        var14 = new byte[-var11.position + var11.payload.length];
        var12 = var14;
        var4 = var12;
        var11.readBytes(0, (byte) -124, var14.length, var14);
        if (null != this.field_c &&
          null != this.field_b) {
          var6_ref_java_math_BigInteger = new java.math.BigInteger(var14);
          var13 = var6_ref_java_math_BigInteger.modPow(this.field_c, this.field_b);
          var5 = var13.toByteArray();
        } else {
          var5 = var4;
        }
        if (var5.length != 65) {
          throw new RuntimeException();
        }
        var6 = -19 % ((param0 - 54) / 60);
        var16 = ProxySocketConnector.whirlpoolDigest(0, 5, -5 + (-var14.length + var11.position), var11.payload);
        for (var8 = 0; var8 < 64; var8++) {
          if (var16[var8] != var5[1 + var8]) {
            throw new RuntimeException();
          }
        }
        this.field_d = var11;
        this.field_a = new CachedArchiveSource[var3];
        return true;
    }

    private ArchiveSourceManager(ArchiveNetworkClient param0, DiskCacheWorker param1, java.math.BigInteger param2, java.math.BigInteger param3) {
        try {
          this.field_g = param0;
          this.field_j = param1;
          this.field_b = param3;
          this.field_c = param2;
          if (!this.field_g.isPriorityQueueFull(2)) {
            this.field_f = this.field_g.enqueueRequest((byte) 0, 255, true, 255, true);
          }
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "vh.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
