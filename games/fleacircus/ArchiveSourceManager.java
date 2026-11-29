/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveSourceManager {
    private CachedArchiveSource[] field_g;
    private DiskCacheWorker field_a;
    private java.math.BigInteger field_i;
    static RgbSprite field_f;
    static int[] field_b;
    static int[] field_e;
    private java.math.BigInteger field_d;
    private ArchiveNetworkClient field_m;
    static String field_l;
    private PacketBuffer field_c;
    static int field_k;
    static int field_h;
    private NetworkArchiveRequest field_j;

    final void pollArchiveSources(int param0) {
        int var2;
        int var3;
        CachedArchiveSource stackIn_13_0 = null;
        int var2Lifetime1;
        var3 = fleas.field_A ? 1 : 0;
        if (this.field_g == null) {
          return;
        }
        for (var2 = 0; var2 < this.field_g.length; var2++) {
          if (this.field_g[var2] != null) {
            this.field_g[var2].pollGroupPrefetches(false);
          }
        }
        for (var2Lifetime1 = 0; this.field_g.length > var2Lifetime1; var2Lifetime1++) {
          stackIn_13_0 = this.field_g[var2Lifetime1];
          if (stackIn_13_0 != null) {
            this.field_g[var2Lifetime1].pollBackgroundRequests((byte) 123);
          }
        }
        if (param0 != -23608) {
          this.field_c = (PacketBuffer) null;
        }
    }

    final static StringBuilder resizeBuilderWithPadding(int param0, StringBuilder param1, char param2, int param3) {
        int var5 = 0;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var6 = 0;
        StringBuilder stackIn_3_0 = null;
        StringBuilder stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = fleas.field_A ? 1 : 0;
        try {
          var4_int = param1.length();
          param1.setLength(param0);
          if (param3 >= -117) {
            stackIn_3_0 = (StringBuilder) null;
            return stackIn_3_0;
          }
          for (var5 = var4_int; var5 < param0; var5++) {
            param1.setCharAt(var5, param2);
          }
          stackIn_8_0 = (StringBuilder) (param1);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_11_0 = var4;
          stackIn_11_1 = new StringBuilder().append("uf.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean loadMasterIndex(byte param0) {
        int var7 = 0;
        int var3;
        byte[] var4;
        byte[] var5;
        java.math.BigInteger var7_ref_java_math_BigInteger;
        int var8;
        PacketBuffer var10;
        byte[] var11;
        java.math.BigInteger var12;
        byte[] var13;
        byte[] var15;
        var8 = fleas.field_A ? 1 : 0;
        if (this.field_c != null) {
          return true;
        }
        if (null == this.field_j) {
          if (this.field_m.isPriorityQueueFull(-110)) {
            return false;
          }
          this.field_j = this.field_m.enqueueRequest(127, true, 255, 255, (byte) 0);
        }
        if (this.field_j.field_q) {
          return false;
        }
        var10 = new PacketBuffer(this.field_j.getData(100));
        var10.position = 5;
        if (param0 >= -127) {
          field_k = 85;
        }
        var3 = var10.readUnsignedByte(false);
        var10.position = var10.position + 72 * var3;
        var13 = new byte[var10.payload.length - var10.position];
        var11 = var13;
        var4 = var11;
        var10.readBytes(var4, 0, -65, var13.length);
        if (null != this.field_d &&
          null != this.field_i) {
          var12 = new java.math.BigInteger(var13);
          var7_ref_java_math_BigInteger = var12.modPow(this.field_d, this.field_i);
          var5 = var7_ref_java_math_BigInteger.toByteArray();
        } else {
          var5 = var4;
        }
        if (var5.length != 65) {
          throw new RuntimeException();
        }
        var15 = RecentAwardUnlock.whirlpoolDigest(var10.payload, -5 + var10.position - var13.length, (byte) 122, 5);
        for (var7 = 0; var7 < 64; var7++) {
          if (var5[var7 + 1] != var15[var7]) {
            throw new RuntimeException();
          }
        }
        this.field_c = var10;
        this.field_g = new CachedArchiveSource[var3];
        return true;
    }

    final CachedArchiveSource getOrCreateArchiveSource(int param0, boolean param1, SectorCacheStore param2, SectorCacheStore param3, int param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        CachedArchiveSource var9 = null;
        byte[] var13 = null;
        CachedArchiveSource stackIn_9_0 = null;
        CachedArchiveSource stackIn_12_0 = null;
        CachedArchiveSource stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_c == null) {
            throw new RuntimeException();
          }
          if (param4 >= 0 &&
            this.field_g.length > param4) {
            if (null != this.field_g[param4]) {
              stackIn_9_0 = this.field_g[param4];
              return stackIn_9_0;
            }
            this.field_c.position = 72 * param4 + 6;
            var6_int = this.field_c.readInt((byte) 127);
            var7 = this.field_c.readInt((byte) -28);
            var13 = new byte[64];
            if (param0 != 28742) {
              stackIn_12_0 = (CachedArchiveSource) null;
              return stackIn_12_0;
            }
            this.field_c.readBytes(var13, 0, -64, 64);
            var9 = new CachedArchiveSource(param4, param2, param3, this.field_m, this.field_a, var6_int, var13, var7, param1);
            this.field_g[param4] = var9;
            stackIn_14_0 = var9;
            return stackIn_14_0;
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_17_0 = var6;
          stackIn_17_1 = new StringBuilder().append("uf.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param3 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param4).append(')').toString());
        }
    }

    ArchiveSourceManager(ArchiveNetworkClient param0, DiskCacheWorker param1) {
        this(param0, param1, (java.math.BigInteger) null, (java.math.BigInteger) null);
    }

    public static void resetStaticState(boolean param0) {
        field_l = null;
        if (!param0) {
          field_k = -71;
        }
        field_e = null;
        field_b = null;
        field_f = null;
    }

    private ArchiveSourceManager(ArchiveNetworkClient param0, DiskCacheWorker param1, java.math.BigInteger param2, java.math.BigInteger param3) {
        try {
          this.field_i = param3;
          this.field_a = param1;
          this.field_d = param2;
          this.field_m = param0;
          if (!this.field_m.isPriorityQueueFull(86)) {
            this.field_j = this.field_m.enqueueRequest(127, true, 255, 255, (byte) 0);
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "uf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = new int[150];
        field_b = new int[10];
        field_l = "The account name you use to access RuneScape and other Jagex.com games";
    }
}
