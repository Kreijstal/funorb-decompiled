/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveSourceManager {
    private java.math.BigInteger field_a;
    private DiskCacheWorker field_j;
    private NetworkArchiveRequest field_k;
    static QuickChatDynamicCommand field_l;
    private ArchiveNetworkClient field_b;
    static int field_f;
    private PacketBuffer field_e;
    private CachedArchiveSource[] field_h;
    private java.math.BigInteger field_g;
    static int[] field_i;
    static int field_d;
    static PalettedBitmapFont field_c;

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
        var8 = Main.field_T;
        if (null != this.field_e) {
          return true;
        }
        if (this.field_k == null) {
          if (this.field_b.isPriorityQueueFull(false)) {
            return false;
          }
          this.field_k = this.field_b.enqueueRequest(true, -1640279264, 255, (byte) 0, 255);
        }
        if (this.field_k.field_n) {
          return false;
        }
        if (param0 != 2) {
          this.field_j = (DiskCacheWorker) null;
        }
        var10 = new PacketBuffer(this.field_k.getData(true));
        var10.position = 5;
        var3 = var10.readUnsignedByte(56);
        var10.position = var10.position + var3 * 72;
        var13 = new byte[-var10.position + var10.payload.length];
        var11 = var13;
        var4 = var11;
        var10.readBytes(57, var4, 0, var13.length);
        if (this.field_a != null &&
          this.field_g != null) {
          var12 = new java.math.BigInteger(var13);
          var7_ref_java_math_BigInteger = var12.modPow(this.field_a, this.field_g);
          var5 = var7_ref_java_math_BigInteger.toByteArray();
        } else {
          var5 = var4;
        }
        if (var5.length != 65) {
          throw new RuntimeException();
        }
        var15 = ScoreAndDisplayNameResources.whirlpoolDigest(5, var10.payload, var10.position - var13.length - 5, 0);
        for (var7 = 0; var7 < 64; var7++) {
          if (var5[1 + var7] != var15[var7]) {
            throw new RuntimeException();
          }
        }
        this.field_h = new CachedArchiveSource[var3];
        this.field_e = var10;
        return true;
    }

    final CachedArchiveSource getOrCreateArchiveSource(int param0, int param1, boolean param2, SectorCacheStore param3, SectorCacheStore param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        CachedArchiveSource var9 = null;
        byte[] var13 = null;
        CachedArchiveSource stackIn_9_0 = null;
        CachedArchiveSource stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null == this.field_e) {
            throw new RuntimeException();
          }
          if (param0 >= 0 &&
            param0 < this.field_h.length) {
            if (null != this.field_h[param0]) {
              stackIn_9_0 = this.field_h[param0];
              return stackIn_9_0;
            }
            this.field_e.position = param1 * param0 + 6;
            var6_int = this.field_e.readInt((byte) 127);
            var7 = this.field_e.readInt((byte) 125);
            var13 = new byte[64];
            this.field_e.readBytes(63, var13, 0, 64);
            var9 = new CachedArchiveSource(param0, param4, param3, this.field_b, this.field_j, var6_int, var13, var7, param2);
            this.field_h[param0] = var9;
            stackIn_11_0 = var9;
            return stackIn_11_0;
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_14_0 = var6;
          stackIn_14_1 = new StringBuilder().append("eb.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param4 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final static EmailValidationError validateNameSuffixContainsNonDigit(int param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Object stackIn_8_0 = null;
        EmailValidationError stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Main.field_T;
        try {
          var2_int = param1.length();
          var3 = 0;
          while (true) {
            if (var2_int <= var3) {
              if (param0 != -3124) {
                ArchiveSourceManager.clearStaticReferences(false);
              }
              stackIn_13_0 = AchievementQueueAndOverlayResources.field_i;
              return stackIn_13_0;
            }
            var4 = param1.charAt(var3);
            if (var4 < 48) {
              return null;
            }
            if (var4 <= 57) {
              var3++;
              continue;
            }
            break;
          }
          stackIn_8_0 = null;
          return (EmailValidationError) (stackIn_8_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("eb.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final void pollArchiveSources(byte param0) {
        int var2;
        int var3;
        int var2Lifetime1;
        var3 = Main.field_T;
        if (param0 > -1) {
          return;
        }
        if (null == this.field_h) {
          return;
        }
        for (var2 = 0; var2 < this.field_h.length; var2++) {
          if (null != this.field_h[var2]) {
            this.field_h[var2].pollGroupPrefetches((byte) 118);
          }
        }
        for (var2Lifetime1 = 0; var2Lifetime1 < this.field_h.length; var2Lifetime1++) {
          if (null != this.field_h[var2Lifetime1]) {
            this.field_h[var2Lifetime1].pollBackgroundRequests(-3028);
          }
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_i = null;
        field_l = null;
        if (!param0) {
          field_i = (int[]) null;
        }
        field_c = null;
    }

    final static void initializeArchiveNetwork(PlatformTaskDispatcher param0, int param1, int param2, String param3, int param4, byte param5, int param6, int param7, int param8) {
        try {
          ClientProtocolPhase.field_c = param4;
          IncomingPacketState.field_c = param3;
          RasterStateSnapshot.field_l = param2;
          AppletSettings.field_b = param0;
          UsernameLoginAndArchiveState.field_d = param1;
          LoginPanel.field_O = param8;
          PendingAchievementDataRequest.field_h = param6;
          StandardContentDialog.field_kb = param7;
          if (param5 > -52) {
            ArchiveSourceManager.clearStaticReferences(true);
          }
          RichTextWidget.field_H = (ArchiveNetworkClient) ((Object) new SocketArchiveNetworkClient());
          AccountRequestState.field_b = new DiskCacheWorker(param0);
          QuickChatPhraseLoader.field_b = new ArchiveSourceManager(RichTextWidget.field_H, AccountRequestState.field_b);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "eb.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    private ArchiveSourceManager(ArchiveNetworkClient param0, DiskCacheWorker param1) {
        this(param0, param1, (java.math.BigInteger) null, (java.math.BigInteger) null);
    }

    private ArchiveSourceManager(ArchiveNetworkClient param0, DiskCacheWorker param1, java.math.BigInteger param2, java.math.BigInteger param3) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_a = param2;
          this.field_b = param0;
          this.field_g = param3;
          this.field_j = param1;
          if (!this.field_b.isPriorityQueueFull(false)) {
            this.field_k = this.field_b.enqueueRequest(true, -1640279264, 255, (byte) 0, 255);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("eb.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    static {
        field_i = new int[]{1, 1, 2, 3, 5, 2, 3, 5, 1, 2, 3, 5, 2, 2, 3};
        field_l = new QuickChatDynamicCommand(1, 2, 2, 0);
    }
}
