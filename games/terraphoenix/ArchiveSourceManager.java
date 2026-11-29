/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveSourceManager {
    private ArchiveNetworkClient field_i;
    private NetworkArchiveRequest field_d;
    private CachedArchiveSource[] field_c;
    private java.math.BigInteger field_e;
    static boolean field_b;
    private java.math.BigInteger field_g;
    static boolean field_f;
    private PacketBuffer field_h;
    private DiskCacheWorker field_a;

    ArchiveSourceManager(ArchiveNetworkClient param0, DiskCacheWorker param1) {
        this(param0, param1, (java.math.BigInteger) null, (java.math.BigInteger) null);
    }

    final void pollArchiveSources(int param0) {
        int var2;
        int var3;
        int var2Lifetime1;
        var3 = Terraphoenix.field_V;
        if (this.field_c == null) {
          return;
        }
        for (var2 = 0; var2 < this.field_c.length; var2++) {
          if (null != this.field_c[var2]) {
            this.field_c[var2].pollGroupPrefetches((byte) -21);
          }
        }
        for (var2Lifetime1 = param0; var2Lifetime1 < this.field_c.length; var2Lifetime1++) {
          if (null != this.field_c[var2Lifetime1]) {
            this.field_c[var2Lifetime1].pollBackgroundRequests((byte) -51);
          }
        }
    }

    final boolean loadMasterIndex(boolean param0) {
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
        var8 = Terraphoenix.field_V;
        if (this.field_h != null) {
          return true;
        }
        if (null == this.field_d) {
          if (this.field_i.isPriorityQueueFull(-21)) {
            return false;
          }
          this.field_d = this.field_i.enqueueRequest(255, true, 255, (byte) 102, (byte) 0);
        }
        if (this.field_d.field_A) {
          return false;
        }
        var10 = new PacketBuffer(this.field_d.getData(param0));
        var10.position = 5;
        var3 = var10.readUnsignedByte(-16384);
        var10.position = var10.position + var3 * 72;
        var13 = new byte[var10.payload.length - var10.position];
        var11 = var13;
        var4 = var11;
        var10.readBytes(var13.length, 0, 90, var13);
        if (this.field_g != null &&
          null != this.field_e) {
          var12 = new java.math.BigInteger(var13);
          var7_ref_java_math_BigInteger = var12.modPow(this.field_g, this.field_e);
          var5 = var7_ref_java_math_BigInteger.toByteArray();
        } else {
          var5 = var4;
        }
        if (var5.length != 65) {
          throw new RuntimeException();
        }
        var15 = WhirlpoolHasher.whirlpoolDigest(var10.payload, var10.position - var13.length - 5, 5, 8);
        for (var7 = 0; var7 < 64; var7++) {
          if (var5[1 + var7] != var15[var7]) {
            throw new RuntimeException();
          }
        }
        this.field_c = new CachedArchiveSource[var3];
        this.field_h = var10;
        return true;
    }

    private ArchiveSourceManager(ArchiveNetworkClient param0, DiskCacheWorker param1, java.math.BigInteger param2, java.math.BigInteger param3) {
        try {
          this.field_i = param0;
          this.field_g = param2;
          this.field_e = param3;
          this.field_a = param1;
          if (!this.field_i.isPriorityQueueFull(-21)) {
            this.field_d = this.field_i.enqueueRequest(255, true, 255, (byte) 84, (byte) 0);
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "qi.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final CachedArchiveSource getOrCreateArchiveSource(boolean param0, int param1, SectorCacheStore param2, SectorCacheStore param3, int param4) {
        CachedArchiveSource stackIn_9_0 = null;
        CachedArchiveSource stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        CachedArchiveSource var9 = null;
        byte[] var13 = null;
        try {
          if (this.field_h == null) {
            throw new RuntimeException();
          }
          if (param1 >= 0 &&
            this.field_c.length > param1) {
            if (null != this.field_c[param1]) {
              stackIn_9_0 = this.field_c[param1];
              return stackIn_9_0;
            }
            this.field_h.position = param1 * 72 + 6;
            var6_int = this.field_h.readInt((byte) -107);
            var7 = this.field_h.readInt((byte) -107);
            var13 = new byte[64];
            if (param4 < 89) {
              this.field_g = (java.math.BigInteger) null;
            }
            this.field_h.readBytes(64, 0, 91, var13);
            var9 = new CachedArchiveSource(param1, param3, param2, this.field_i, this.field_a, var6_int, var13, var7, param0);
            this.field_c[param1] = var9;
            stackIn_13_0 = var9;
            return stackIn_13_0;
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_16_0 = var6;
          stackIn_16_1 = new StringBuilder().append("qi.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param3 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_f = false;
    }
}
