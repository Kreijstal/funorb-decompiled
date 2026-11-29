/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveSourceManager {
    static int field_j;
    static FullscreenAndScoreMenuState field_f;
    private ArchiveNetworkClient field_h;
    private DiskCacheWorker field_l;
    private java.math.BigInteger field_e;
    static boolean field_d;
    private java.math.BigInteger field_c;
    private PacketBuffer field_b;
    private NetworkArchiveRequest field_m;
    static String field_g;
    static FullscreenNoticeType field_i;
    private CachedArchiveSource[] field_k;
    static String field_a;

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_g = null;
        if (param0 != 30731) {
          ArchiveSourceManager.clearStaticReferences(-57);
        }
        field_i = null;
        field_a = null;
    }

    final boolean loadMasterIndex(byte param0) {
        int var8 = 0;
        int var3;
        byte[] var4;
        byte[] var5;
        java.math.BigInteger var7_ref_java_math_BigInteger;
        int var7;
        int var9;
        PacketBuffer var11;
        byte[] var12;
        java.math.BigInteger var13;
        byte[] var14;
        byte[] var16;
        var9 = SolKnight.field_L ? 1 : 0;
        if (this.field_b != null) {
          return true;
        }
        if (null == this.field_m) {
          if (this.field_h.isPriorityQueueFull(-21)) {
            return false;
          }
          this.field_m = this.field_h.enqueueRequest(255, true, 255, 437409504, (byte) 0);
        }
        if (this.field_m.field_m) {
          return false;
        }
        var11 = new PacketBuffer(this.field_m.getData(0));
        var11.position = 5;
        var3 = var11.readUnsignedByte(255);
        var11.position = var11.position + 72 * var3;
        var14 = new byte[var11.payload.length - var11.position];
        var12 = var14;
        var4 = var12;
        var11.readBytes(var14.length, 0, -118, var14);
        if (null != this.field_c &&
          this.field_e != null) {
          var13 = new java.math.BigInteger(var14);
          var7_ref_java_math_BigInteger = var13.modPow(this.field_c, this.field_e);
          var5 = var7_ref_java_math_BigInteger.toByteArray();
        } else {
          var5 = var4;
        }
        if (var5.length != 65) {
          throw new RuntimeException();
        }
        var7 = -39 % ((11 - param0) / 35);
        var16 = WhirlpoolAndAccountRequestState.whirlpoolDigest(-var14.length + (var11.position - 5), 5, 87, var11.payload);
        for (var8 = 0; var8 < 64; var8++) {
          if (var16[var8] != var5[var8 + 1]) {
            throw new RuntimeException();
          }
        }
        this.field_k = new CachedArchiveSource[var3];
        this.field_b = var11;
        return true;
    }

    final CachedArchiveSource getOrCreateArchiveSource(int param0, SectorCacheStore param1, boolean param2, SectorCacheStore param3, int param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        CachedArchiveSource var9 = null;
        byte[] var13 = null;
        CachedArchiveSource stackIn_8_0 = null;
        CachedArchiveSource stackIn_11_0 = null;
        CachedArchiveSource stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_b == null) {
            throw new RuntimeException();
          }
          if (param4 >= 0 &&
            param4 < this.field_k.length) {
            if (param0 != -65) {
              stackIn_8_0 = (CachedArchiveSource) null;
              return stackIn_8_0;
            }
            if (null != this.field_k[param4]) {
              stackIn_11_0 = this.field_k[param4];
              return stackIn_11_0;
            }
            this.field_b.position = param4 * 72 + 6;
            var6_int = this.field_b.readInt(true);
            var7 = this.field_b.readInt(true);
            var13 = new byte[64];
            this.field_b.readBytes(64, 0, -127, var13);
            var9 = new CachedArchiveSource(param4, param1, param3, this.field_h, this.field_l, var6_int, var13, var7, param2);
            this.field_k[param4] = var9;
            stackIn_13_0 = var9;
            return stackIn_13_0;
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_16_0 = var6;
          stackIn_16_1 = new StringBuilder().append("ne.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param4).append(')').toString());
        }
    }

    final void pollArchiveSources(int param0) {
        int var2;
        int var3;
        String var4;
        CachedArchiveSource stackIn_13_0 = null;
        int var2Lifetime1;
        var3 = SolKnight.field_L ? 1 : 0;
        if (null == this.field_k) {
          return;
        }
        var2 = 0;
        if (param0 != 24561) {
          var4 = (String) null;
          ArchiveSourceManager.containsTextOrReverse((String) null, false, (String) null);
        }
        while (var2 < this.field_k.length) {
          if (this.field_k[var2] != null) {
            this.field_k[var2].pollGroupPrefetches(-1);
          }
          var2++;
        }
        for (var2Lifetime1 = 0; var2Lifetime1 < this.field_k.length; var2Lifetime1++) {
          stackIn_13_0 = this.field_k[var2Lifetime1];
          if (stackIn_13_0 != null) {
            this.field_k[var2Lifetime1].pollBackgroundRequests(18055);
          }
        }
    }

    final static boolean containsTextOrReverse(String param0, boolean param1, String param2) {
        String var3 = null;
        boolean stackIn_15_0 = false;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          var3 = SharedWidgetThemeAndValidationText.reverseString(21762, param2);
          if (param1) {
            return true;
          }
          if (-1 == param0.indexOf(param2) &&
            param0.indexOf(var3) == -1) {
            stackIn_15_0 = (param0.startsWith(param2)) || (param0.startsWith(var3)) || (param0.endsWith(param2)) || (param0.endsWith(var3));
            return stackIn_15_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_18_0 = var3_ref;
          stackIn_18_1 = new StringBuilder().append("ne.D(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final static EmailValidationError validateEmailDomain(String param0, int param1) {
        int var6 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        String[] var4 = null;
        String[] var5 = null;
        String var7 = null;
        EmailValidationError var8 = null;
        int var9 = 0;
        EmailValidationError stackIn_3_0 = null;
        EmailValidationError stackIn_7_0 = null;
        EmailValidationError stackIn_10_0 = null;
        EmailValidationError stackIn_16_0 = null;
        EmailValidationError stackIn_19_0 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        var9 = SolKnight.field_L ? 1 : 0;
        try {
          var2_int = param0.length();
          if (var2_int == 0) {
            stackIn_3_0 = PlayfieldAndMenuResources.field_a;
            return stackIn_3_0;
          }
          if (255 < var2_int) {
            stackIn_7_0 = MatchingFieldValidator.field_o;
            return stackIn_7_0;
          }
          var3 = 63 % ((param1 - 4) / 50);
          var4 = LoginOptionsAndTextSupport.splitByDelimiterWithIntDelimiter(param0, 46, true);
          if (var4.length < 2) {
            stackIn_10_0 = PlayfieldAndMenuResources.field_a;
            return stackIn_10_0;
          }
          var5 = var4;
          for (var6 = 0; var6 < var5.length; var6++) {
            var7 = var5[var6];
            var8 = NameValidationAndGameOverResources.validateEmailDomainLabel((byte) 118, var7);
            if (var8 != null) {
              stackIn_16_0 = var8;
              return stackIn_16_0;
            }
          }
          stackIn_19_0 = GameAssetsAndFrameTimerState.rejectNumericEmailDomainLabel(var4[var4.length - 1], (byte) 97);
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_22_0 = var2;
          stackIn_22_1 = new StringBuilder().append("ne.F(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(')').toString());
        }
    }

    ArchiveSourceManager(ArchiveNetworkClient param0, DiskCacheWorker param1) {
        this(param0, param1, (java.math.BigInteger) null, (java.math.BigInteger) null);
    }

    private ArchiveSourceManager(ArchiveNetworkClient param0, DiskCacheWorker param1, java.math.BigInteger param2, java.math.BigInteger param3) {
        try {
          this.field_h = param0;
          this.field_l = param1;
          this.field_e = param3;
          this.field_c = param2;
          if (!this.field_h.isPriorityQueueFull(-21)) {
            this.field_m = this.field_h.enqueueRequest(255, true, 255, 437409504, (byte) 0);
          }
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ne.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_j = 0;
        field_d = false;
        field_f = new FullscreenAndScoreMenuState(1, 2, 2, 0);
        field_a = "Destroyed";
        field_i = new FullscreenNoticeType();
    }
}
