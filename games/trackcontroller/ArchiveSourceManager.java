/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveSourceManager {
    static int clickY;
    private PacketBuffer field_i;
    private DiskCacheWorker field_f;
    private CachedArchiveSource[] field_g;
    private ArchiveRequestConnection field_a;
    static String field_h;
    private java.math.BigInteger field_b;
    private NetworkArchiveRequest field_c;
    private java.math.BigInteger field_d;

    final static void stopMidiTrack(int param0) {
        if (param0 <= 113) {
          field_h = (String) null;
        }
        MidiFile var2 = (MidiFile) null;
        ClientPlatformState.playMidiScoreAtFullVolume((MidiFile) null, 14915);
    }

    final void pollArchiveSources(byte param0) {
        int var2;
        int var3;
        CachedArchiveSource stackIn_15_0 = null;
        int var2Lifetime1;
        var3 = TrackController.field_F ? 1 : 0;
        if (null == this.field_g) {
          return;
        }
        for (var2 = 0; this.field_g.length > var2; var2++) {
          if (this.field_g[var2] != null) {
            this.field_g[var2].pollGroupPrefetches((byte) -41);
          }
        }
        if (param0 != 95) {
          this.pollArchiveSources((byte) -54);
        }
        for (var2Lifetime1 = 0; var2Lifetime1 < this.field_g.length; var2Lifetime1++) {
          stackIn_15_0 = this.field_g[var2Lifetime1];
          if (stackIn_15_0 != null) {
            this.field_g[var2Lifetime1].pollBackgroundRequests(false);
          }
        }
    }

    ArchiveSourceManager(ArchiveRequestConnection param0, DiskCacheWorker param1) {
        this(param0, param1, (java.math.BigInteger) null, (java.math.BigInteger) null);
    }

    final static void openAccountLoginPanel(int param0, boolean param1) {
        PendingProgressQuery.openAccountLoginPanel(false, 40, param1);
        if (param0 >= -99) {
          ArchiveSourceManager.openAccountLoginPanel(-69, false);
        }
    }

    final boolean loadMasterIndex(int param0) {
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
        var8 = TrackController.field_F ? 1 : 0;
        if (null != this.field_i) {
          return true;
        }
        if (null == this.field_c) {
          if (this.field_a.isPriorityQueueFull(-18316)) {
            return false;
          }
          this.field_c = this.field_a.enqueueRequest(255, true, false, 255, (byte) 0);
        }
        if (this.field_c.field_w) {
          return false;
        }
        var10 = new PacketBuffer(this.field_c.getData(512));
        var10.position = 5;
        var3 = var10.readUnsignedByte(16383);
        var10.position = var10.position + 72 * var3;
        var13 = new byte[-var10.position + var10.payload.length];
        var11 = var13;
        var4 = var11;
        var10.readBytes(122, var4, 0, var13.length);
        if (this.field_d != null &&
          this.field_b != null) {
          var12 = new java.math.BigInteger(var13);
          var7_ref_java_math_BigInteger = var12.modPow(this.field_d, this.field_b);
          var5 = var7_ref_java_math_BigInteger.toByteArray();
        } else {
          var5 = var4;
        }
        if (65 != var5.length) {
          throw new RuntimeException();
        }
        var15 = PendingAchievementSubmission.whirlpoolDigest(5, var10.payload, -5 + var10.position - var13.length, -6196);
        if (param0 > -62) {
          this.pollArchiveSources((byte) -115);
        }
        for (var7 = 0; var7 < 64; var7++) {
          if (var15[var7] != var5[var7 + 1]) {
            throw new RuntimeException();
          }
        }
        this.field_i = var10;
        this.field_g = new CachedArchiveSource[var3];
        return true;
    }

    public static void clearArchiveSourceManagerReferences(int param0) {
        if (param0 != 6883) {
          ArchiveSourceManager.stopMidiTrack(-95);
        }
        field_h = null;
    }

    final static AccountServiceResult createAccountErrorResult(byte param0, int param1, String param2) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        AccountServiceResult stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new AccountServiceResult(false);
          var3.statusCode = param1;
          var4 = 109 / ((param0 + 54) / 61);
          var3.message = param2;
          stackIn_1_0 = var3;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_4_0 = var3_ref;
          stackIn_4_1 = new StringBuilder().append("wg.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    private ArchiveSourceManager(ArchiveRequestConnection param0, DiskCacheWorker param1, java.math.BigInteger param2, java.math.BigInteger param3) {
        try {
          this.field_f = param1;
          this.field_b = param3;
          this.field_a = param0;
          this.field_d = param2;
          if (!this.field_a.isPriorityQueueFull(-18316)) {
            this.field_c = this.field_a.enqueueRequest(255, true, false, 255, (byte) 0);
          }
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "wg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final CachedArchiveSource getOrCreateArchiveSource(int param0, int param1, DiskArchiveStore param2, boolean param3, DiskArchiveStore param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        CachedArchiveSource var9 = null;
        byte[] var13 = null;
        CachedArchiveSource stackIn_8_0 = null;
        CachedArchiveSource stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null == this.field_i) {
            throw new RuntimeException();
          }
          if (param1 >= 0 &&
            param1 < this.field_g.length) {
            if (this.field_g[param1] != null) {
              stackIn_8_0 = this.field_g[param1];
              return stackIn_8_0;
            }
            this.field_i.position = param1 * 72 + 6;
            var6_int = this.field_i.readInt((byte) 113);
            if (param0 < 67) {
              field_h = (String) null;
            }
            var7 = this.field_i.readInt((byte) 113);
            var13 = new byte[64];
            this.field_i.readBytes(102, var13, 0, 64);
            var9 = new CachedArchiveSource(param1, param4, param2, this.field_a, this.field_f, var6_int, var13, var7, param3);
            this.field_g[param1] = var9;
            stackIn_12_0 = var9;
            return stackIn_12_0;
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_15_0 = var6;
          stackIn_15_1 = new StringBuilder().append("wg.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    static {
        clickY = 0;
        field_h = "Play free version";
    }
}
