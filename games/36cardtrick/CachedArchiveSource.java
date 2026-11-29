/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CachedArchiveSource extends ArchiveProvider {
    static String field_r;
    private int field_q;
    private int field_k;
    private DiskCacheWorker field_m;
    private int field_d;
    private ArchiveNetworkClient field_v;
    private SectorCacheStore field_p;
    private byte[] field_t;
    private ArchiveRequest field_u;
    private byte[] field_f;
    private ArchiveIndex field_l;
    static String field_o;
    private SectorCacheStore field_h;
    private IntrusiveNodeHashTable field_n;
    private int field_c;
    private boolean field_s;
    private IntrusiveDeque field_e;
    private boolean field_w;
    private IntrusiveDeque field_j;
    private long field_i;
    private boolean field_g;

    private final ArchiveRequest loadGroupRequest(byte param0, int param1, int param2) {
        Object stackIn_15_0 = null;
        Object stackIn_35_0 = null;
        Object stackIn_40_0 = null;
        Object stackIn_77_0 = null;
        Object stackIn_86_0 = null;
        Object stackIn_117_0 = null;
        Object stackIn_127_0 = null;
        Throwable decompiledCaughtException = null;
        Object var4 = null;
        byte[] var5 = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        Exception var6_ref = null;
        int var7 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        ArchiveRequest var12 = null;
        byte[] var13 = null;
        byte[] var18 = null;
        byte[] var27 = null;
        byte[] var28 = null;
        byte[] var29 = null;
        byte[] var30 = null;
        var10 = Main.field_T;
        try {
          var12 = (ArchiveRequest) (this.field_n.findByKey(false, (long)param1));
          var4 = var12;
          if (var12 != null &&
            0 == param2 &&
            !var12.field_o &&
            var12.field_n) {
            var12.unlink(98);
            var4 = null;
          }
          if (var4 == null) {
            if (param2 != 0) {
              if (1 != param2) {
                if (param2 != 2) {
                  throw new RuntimeException();
                }
                if (null == this.field_p) {
                  throw new RuntimeException();
                }
                if (this.field_t[param1] != -1) {
                  throw new RuntimeException();
                }
                if (this.field_v.isPrefetchQueueFull(param0 - 170)) {
                  stackIn_35_0 = null;
                  return (ArchiveRequest) (stackIn_35_0);
                }
                var4 = this.field_v.enqueueRequest(false, -1640279264, param1, (byte) 2, this.field_d);
              } else {
                if (null == this.field_p) {
                  throw new RuntimeException();
                }
                var4 = this.field_m.requestRead(param1, -3, this.field_p);
              }
            } else {
              if (this.field_p != null &&
                this.field_t[param1] != -1) {
                var4 = this.field_m.readNow(param0 ^ 125, this.field_p, param1);
              } else {
                if (this.field_v.isPriorityQueueFull(false)) {
                  stackIn_15_0 = null;
                  return (ArchiveRequest) (stackIn_15_0);
                }
                var4 = this.field_v.enqueueRequest(true, -1640279264, param1, (byte) 2, this.field_d);
              }
            }
            this.field_n.put((long)param1, (byte) 69, (IntrusiveNode) (var4));
          }
          if (((ArchiveRequest) (var4)).field_n) {
            stackIn_40_0 = null;
            return (ArchiveRequest) (stackIn_40_0);
          }
          var18 = ((ArchiveRequest) (var4)).getData(true);
          var13 = var18;
          var5 = var13;
          if (param0 != 124) {
            this.field_f = (byte[]) null;
          }
          if (var4 instanceof DiskArchiveRequest) {
            try {
              if (var5 != null &&
                var18.length > 2) {
                GrowableIntArray.field_c.reset();
                GrowableIntArray.field_c.update(var5, 0, -2 + var18.length);
                var6_int = (int)GrowableIntArray.field_c.getValue();
                if (this.field_l.field_i[param1] != var6_int) {
                  throw new RuntimeException();
                }
                if (null != this.field_l.field_l &&
                  this.field_l.field_l[param1] != null) {
                  var28 = this.field_l.field_l[param1];
                  var27 = ScoreAndDisplayNameResources.whirlpoolDigest(0, var5, var18.length - 2, param0 - 124);
                  for (var9 = 0; var9 < 64; var9++) {
                    if (~var27[var9] != ~var28[var9]) {
                      throw new RuntimeException();
                    }
                  }
                }
                var7 = (var5[-1 + var18.length] & 255) + (65280 & var5[-2 + var18.length] << 8);
                if ((65535 & this.field_l.field_n[param1]) != var7) {
                  throw new RuntimeException();
                }
                if (this.field_t[param1] != 1) {
                  if (this.field_t[param1] == 0) {
                  }
                  this.field_t[param1] = (byte) 1;
                }
                if (!((ArchiveRequest) (var4)).field_o) {
                  ((ArchiveRequest) (var4)).unlink(param0 ^ 34);
                }
                stackIn_77_0 = var4;
                return (ArchiveRequest) (stackIn_77_0);
              }
              throw new RuntimeException();
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var6_ref = (Exception) (Object) decompiledCaughtException;
              this.field_t[param1] = (byte)-1;
              ((ArchiveRequest) (var4)).unlink(param0 ^ 7);
              if (((ArchiveRequest) (var4)).field_o &&
                !this.field_v.isPriorityQueueFull(false)) {
                var4 = this.field_v.enqueueRequest(true, -1640279264, param1, (byte) 2, this.field_d);
                this.field_n.put((long)param1, (byte) 79, (IntrusiveNode) (var4));
              }
              stackIn_86_0 = null;
              return (ArchiveRequest) (stackIn_86_0);
            }
          }
          try {
            if (var5 != null &&
              var18.length > 2) {
              GrowableIntArray.field_c.reset();
              GrowableIntArray.field_c.update(var5, 0, -2 + var18.length);
              var6_int = (int)GrowableIntArray.field_c.getValue();
              if (this.field_l.field_i[param1] != var6_int) {
                throw new RuntimeException();
              }
              if (this.field_l.field_l != null &&
                this.field_l.field_l[param1] != null) {
                var30 = this.field_l.field_l[param1];
                var29 = ScoreAndDisplayNameResources.whirlpoolDigest(0, var5, -2 + var18.length, 0);
                var11 = 0;
                var9 = var11;
                while (64 > var11) {
                  if (~var29[var11] != ~var30[var11]) {
                    throw new RuntimeException();
                  }
                  var11++;
                }
              }
              this.field_v.field_b = 0;
              this.field_v.field_l = 0;
            } else {
              throw new RuntimeException();
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (RuntimeException) (Object) decompiledCaughtException;
            this.field_v.resetAfterValidationFailure((byte) 0);
            ((ArchiveRequest) (var4)).unlink(82);
            if (((ArchiveRequest) (var4)).field_o &&
              !this.field_v.isPriorityQueueFull(false)) {
              var4 = this.field_v.enqueueRequest(true, -1640279264, param1, (byte) 2, this.field_d);
              this.field_n.put((long)param1, (byte) 110, (IntrusiveNode) (var4));
            }
            stackIn_117_0 = null;
            return (ArchiveRequest) (stackIn_117_0);
          }
          var5[-2 + var18.length] = (byte)(this.field_l.field_n[param1] >>> 8);
          var5[-1 + var18.length] = (byte)this.field_l.field_n[param1];
          if (null != this.field_p) {
            this.field_m.requestWrite(this.field_p, var18, param1, param0 ^ -23043);
            if (this.field_t[param1] != 1) {
              this.field_t[param1] = (byte) 1;
            }
          }
          if (!((ArchiveRequest) (var4)).field_o) {
            ((ArchiveRequest) (var4)).unlink(83);
          }
          stackIn_127_0 = var4;
          return (ArchiveRequest) (stackIn_127_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
          decompiledCaughtException = decompiledCaughtParameter2;
          var4 = (RuntimeException) (Object) decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) (var4), "uc.E(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final ArchiveIndex loadIndex(byte param0) {
        ArchiveIndex stackIn_3_0 = null;
        Object stackIn_7_0 = null;
        Object stackIn_11_0 = null;
        Object stackIn_25_0 = null;
        Object stackIn_36_0 = null;
        ArchiveIndex stackIn_41_0 = null;
        ArchiveIndex stackIn_47_0 = null;
        RuntimeException decompiledCaughtException = null;
        byte[] var2 = null;
        RuntimeException var2_ref = null;
        RuntimeException var3 = null;
        int var4 = 0;
        byte[] var5 = null;
        byte[] var6 = null;
        byte[] var7 = null;
        var4 = Main.field_T;
        try {
          if (this.field_l != null) {
            stackIn_3_0 = this.field_l;
            return stackIn_3_0;
          }
          if (this.field_u == null) {
            if (this.field_v.isPriorityQueueFull(false)) {
              stackIn_7_0 = null;
              return (ArchiveIndex) (stackIn_7_0);
            }
            this.field_u = (ArchiveRequest) ((Object) this.field_v.enqueueRequest(true, -1640279264, this.field_d, (byte) 0, 255));
          }
          if (this.field_u.field_n) {
            stackIn_11_0 = null;
            return (ArchiveIndex) (stackIn_11_0);
          }
          var7 = this.field_u.getData(true);
          var6 = var7;
          var5 = var6;
          var2 = var5;
          if (!(this.field_u instanceof DiskArchiveRequest)) {
            try {
              if (var5 == null) {
                throw new RuntimeException();
              }
              this.field_l = new ArchiveIndex(var7, this.field_k, this.field_f);
            } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3 = decompiledCaughtException;
              this.field_v.resetAfterValidationFailure((byte) 0);
              this.field_l = null;
              if (this.field_v.isPriorityQueueFull(false)) {
                this.field_u = null;
              } else {
                this.field_u = (ArchiveRequest) ((Object) this.field_v.enqueueRequest(true, -1640279264, this.field_d, (byte) 0, 255));
              }
              stackIn_36_0 = null;
              return (ArchiveIndex) (stackIn_36_0);
            }
            if (null != this.field_h) {
              this.field_m.requestWrite(this.field_h, var7, this.field_d, -23167);
            }
          } else {
            try {
              if (var5 == null) {
                throw new RuntimeException();
              }
              this.field_l = new ArchiveIndex(var7, this.field_k, this.field_f);
              if (this.field_l.field_k != this.field_q) {
                throw new RuntimeException();
              }
            } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var3 = decompiledCaughtException;
              this.field_l = null;
              if (this.field_v.isPriorityQueueFull(false)) {
                this.field_u = null;
              } else {
                this.field_u = (ArchiveRequest) ((Object) this.field_v.enqueueRequest(true, -1640279264, this.field_d, (byte) 0, 255));
              }
              stackIn_25_0 = null;
              return (ArchiveIndex) (stackIn_25_0);
            }
          }
          if (param0 > -35) {
            stackIn_41_0 = (ArchiveIndex) null;
            return stackIn_41_0;
          }
          this.field_u = null;
          if (this.field_p != null) {
            this.field_t = new byte[this.field_l.field_b];
          }
          stackIn_47_0 = this.field_l;
          return stackIn_47_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
          decompiledCaughtException = decompiledCaughtParameter2;
          var2_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var2_ref), "uc.D(" + param0 + ')');
        }
    }

    final void pollGroupPrefetches(byte param0) {
        ArchiveRequest discarded$0 = null;
        ArchiveRequest discarded$1 = null;
        RuntimeException decompiledCaughtException = null;
        IntrusiveNode var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        var4 = Main.field_T;
        try {
          if (param0 < 89) {
            this.pollGroupPrefetches((byte) -55);
          }
          if (null == this.field_j) {
            return;
          }
          if (this.loadIndex((byte) -71) == null) {
            return;
          }
          var2 = this.field_e.beginForward((byte) 74);
          while (var2 != null) {
            var3 = (int)var2.key;
            if (var3 >= 0) {
              if (var3 < this.field_l.field_b) {
                if (this.field_l.field_q[var3] == 0) {
                  var2.unlink(109);
                } else {
                  if (0 == this.field_t[var3]) {
                    discarded$0 = this.loadGroupRequest((byte) 124, var3, 1);
                  }
                  if (this.field_t[var3] == -1) {
                    discarded$1 = this.loadGroupRequest((byte) 124, var3, 2);
                  }
                  if (this.field_t[var3] == 1) {
                    var2.unlink(85);
                  }
                }
              } else {
                var2.unlink(109);
              }
            } else {
              var2.unlink(109);
            }
            var2 = this.field_e.nextForward((byte) -99);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var2_ref), "uc.G(" + param0 + ')');
        }
    }

    final void pollBackgroundRequests(int param0) {
        ArchiveRequest discarded$1 = null;
        ArchiveRequest discarded$0 = null;
        ArchiveRequest discarded$3 = null;
        ArchiveRequest discarded$2 = null;
        RuntimeException decompiledCaughtException = null;
        Object var2 = null;
        int var2_int = 0;
        ArchiveRequest var2_ref = null;
        RuntimeException var2_ref2 = null;
        IntrusiveNode var3 = null;
        int var4 = 0;
        int var5 = 0;
        IntrusiveNode var6 = null;
        IntrusiveNode var7 = null;
        IntrusiveNode var3Lifetime1;
        int var2_intLifetime1;
        int var4Lifetime1;
        var2 = null;
        var5 = Main.field_T;
        try {
          boolean decompiledFrameRemainder0 = true;
          if (null != this.field_j) {
            if (this.loadIndex((byte) -56) == null) {
              return;
            }
            if (this.field_s) {
              var2_int = 1;
              var3 = this.field_j.beginForward((byte) 74);
              while (var3 != null) {
                var4 = (int)var3.key;
                if (this.field_t[var4] == 0) {
                  discarded$1 = this.loadGroupRequest((byte) 124, var4, 1);
                }
                if (this.field_t[var4] == 0) {
                  var2_int = 0;
                } else {
                  var3.unlink(98);
                }
                var3 = this.field_j.nextForward((byte) -101);
              }
              while (this.field_l.field_q.length > this.field_c) {
                if (this.field_l.field_q[this.field_c] == 0) {
                  this.field_c = this.field_c + 1;
                  continue;
                }
                if (this.field_m.field_b < 250) {
                  if (0 == this.field_t[this.field_c]) {
                    discarded$0 = this.loadGroupRequest((byte) 124, this.field_c, 1);
                  }
                  if (this.field_t[this.field_c] == 0) {
                    var7 = new IntrusiveNode();
                    var7.key = (long)this.field_c;
                    var2_int = 0;
                    this.field_j.addLast(var7, param0 + 30390);
                  }
                  this.field_c = this.field_c + 1;
                  continue;
                }
                var2_int = 0;
                break;
              }
              if ((var2_int != 0)) {
                this.field_s = false;
                this.field_c = 0;
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              if (this.field_w) {
                var2_intLifetime1 = 1;
                var3Lifetime1 = this.field_j.beginForward((byte) 74);
                while (var3Lifetime1 != null) {
                  var4Lifetime1 = (int)var3Lifetime1.key;
                  if (1 != this.field_t[var4Lifetime1]) {
                    discarded$3 = this.loadGroupRequest((byte) 124, var4Lifetime1, 2);
                  }
                  if (this.field_t[var4Lifetime1] != 1) {
                    var2_intLifetime1 = 0;
                  } else {
                    var3Lifetime1.unlink(124);
                  }
                  var3Lifetime1 = this.field_j.nextForward((byte) -104);
                }
                while (this.field_l.field_q.length > this.field_c) {
                  if (this.field_l.field_q[this.field_c] == 0) {
                    this.field_c = this.field_c + 1;
                    continue;
                  }
                  if (!this.field_v.isPrefetchQueueFull(param0 + 3129)) {
                    if (this.field_t[this.field_c] != 1) {
                      discarded$2 = this.loadGroupRequest((byte) 124, this.field_c, 2);
                    }
                    if (this.field_t[this.field_c] != 1) {
                      var6 = new IntrusiveNode();
                      var6.key = (long)this.field_c;
                      this.field_j.addLast(var6, 27362);
                      var2_intLifetime1 = 0;
                    }
                    this.field_c = this.field_c + 1;
                    continue;
                  }
                  var2_intLifetime1 = 0;
                  break;
                }
                if ((var2_intLifetime1 != 0)) {
                  this.field_c = 0;
                  this.field_w = false;
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                this.field_j = null;
              }
            }
          }
          if (this.field_g &&
            ClientClockAndStartupResources.correctedCurrentTimeMillis(36) >= this.field_i) {
            var2_ref = (ArchiveRequest) (this.field_n.first(-119));
            while (var2_ref != null) {
              if (!var2_ref.field_n) {
                if (var2_ref.field_l) {
                  if (!var2_ref.field_o) {
                    throw new RuntimeException();
                  }
                  var2_ref.unlink(86);
                } else {
                  var2_ref.field_l = true;
                }
              }
              var2_ref = (ArchiveRequest) (this.field_n.next(true));
            }
            this.field_i = 1000L + ClientClockAndStartupResources.correctedCurrentTimeMillis(109);
          }
          if (param0 != -3028) {
            this.field_v = (ArchiveNetworkClient) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var2_ref2), "uc.F(" + param0 + ')');
        }
    }

    final static void writeHybridEncryptedPayload(PacketBuffer param0, java.math.BigInteger param1, int param2, byte param3, int param4, java.math.BigInteger param5, byte[] param6) {
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        RuntimeException stackIn_33_0 = null;
        String stackIn_33_2 = null;
        RuntimeException stackIn_36_0 = null;
        StringBuilder stackIn_36_1 = null;
        RuntimeException stackIn_37_0 = null;
        String stackIn_37_2 = null;
        RuntimeException stackIn_40_0 = null;
        StringBuilder stackIn_40_1 = null;
        RuntimeException stackIn_41_0 = null;
        String stackIn_41_2 = null;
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
        var10 = Main.field_T;
        try {
          var7_int = LoginMethodPreference.alignLengthToEightBytes(param2, 8);
          if (null == HighscorePlayerEntry.field_a) {
            HighscorePlayerEntry.field_a = new java.security.SecureRandom();
          }
          var13 = new int[4];
          var12 = var13;
          var8 = var12;
          for (var9 = 0; var9 < 4; var9++) {
            var8[var9] = HighscorePlayerEntry.field_a.nextInt();
          }
          if (ProxyAuthenticationRequiredException.field_b == null ||
            !(ProxyAuthenticationRequiredException.field_b.payload.length >= var7_int)) {
            ProxyAuthenticationRequiredException.field_b = new PacketBuffer(var7_int);
          }
          ProxyAuthenticationRequiredException.field_b.position = 0;
          ProxyAuthenticationRequiredException.field_b.writeBytes(param2, param4, param6, (byte) -121);
          ProxyAuthenticationRequiredException.field_b.padZerosTo(1442653008, var7_int);
          ProxyAuthenticationRequiredException.field_b.encryptXtea(var13, 8);
          if (null == UsernameLoginAndArchiveState.field_a ||
            !(UsernameLoginAndArchiveState.field_a.payload.length >= 100)) {
            UsernameLoginAndArchiveState.field_a = new PacketBuffer(100);
          }
          if (param3 != 0) {
            CachedArchiveSource.clearDeclaredStaticReferences(57);
          }
          UsernameLoginAndArchiveState.field_a.position = 0;
          UsernameLoginAndArchiveState.field_a.writeByte(-9469, 10);
          var11 = 0;
          var9Lifetime1 = var11;
          while (var11 < 4) {
            UsernameLoginAndArchiveState.field_a.writeInt(-246, var13[var11]);
            var11++;
          }
          UsernameLoginAndArchiveState.field_a.writeShort(param2, 26040);
          UsernameLoginAndArchiveState.field_a.applyRsa(param1, param5, -15792);
          param0.writeBytes(UsernameLoginAndArchiveState.field_a.position, 0, UsernameLoginAndArchiveState.field_a.payload, (byte) -84);
          param0.writeBytes(ProxyAuthenticationRequiredException.field_b.position, 0, ProxyAuthenticationRequiredException.field_b.payload, (byte) -113);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_28_0 = var7;
          stackIn_28_1 = new StringBuilder().append("uc.H(");
          if (param0 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          stackIn_32_0 = stackIn_28_0;
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',');
          if (param1 == null) {
            stackIn_33_0 = stackIn_32_0;
            stackIn_33_2 = "null";
          } else {
            stackIn_33_0 = stackIn_28_0;
            stackIn_33_2 = "{...}";
          }
          stackIn_36_0 = stackIn_33_0;
          stackIn_36_1 = ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_37_0 = stackIn_36_0;
            stackIn_37_2 = "null";
          } else {
            stackIn_37_0 = stackIn_33_0;
            stackIn_37_2 = "{...}";
          }
          stackIn_40_0 = stackIn_37_0;
          stackIn_40_1 = ((StringBuilder) (Object) stackIn_36_1).append(stackIn_37_2).append(',');
          if (param6 == null) {
            stackIn_41_0 = stackIn_40_0;
            stackIn_41_2 = "null";
          } else {
            stackIn_41_0 = stackIn_37_0;
            stackIn_41_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_41_0), ((StringBuilder) (Object) stackIn_40_1).append(stackIn_41_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        try {
          field_r = null;
          field_o = null;
          if (param0 != 0) {
            CachedArchiveSource.writeHybridEncryptedPayload((PacketBuffer) null, (java.math.BigInteger) null, 16, (byte) 108, 83, (java.math.BigInteger) null, (byte[]) null);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "uc.I(" + param0 + ')');
        }
    }

    final int getGroupRequestProgressPercent(int param0, int param1) {
        ArchiveRequest var3 = null;
        int stackIn_4_0 = 0;
        int stackIn_6_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        try {
          var3 = (ArchiveRequest) (this.field_n.findByKey(false, (long)param0));
          if (var3 != null) {
            stackIn_4_0 = var3.getProgressPercent(false);
            return stackIn_4_0;
          }
          var4 = 10 / ((-27 - param1) / 58);
          stackIn_6_0 = 0;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var3_ref), "uc.B(" + param0 + ',' + param1 + ')');
        }
    }

    final void prefetchAllGroups(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (this.field_p == null) {
            return;
          }
          this.field_w = true;
          if (null == this.field_j) {
            this.field_j = new IntrusiveDeque();
          }
          if (param0 != -25350) {
            this.field_m = (DiskCacheWorker) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var2), "uc.J(" + param0 + ')');
        }
    }

    final byte[] takeGroupData(int param0, boolean param1) {
        ArchiveRequest var3 = null;
        RuntimeException var3_ref = null;
        byte[] var4 = null;
        Object stackIn_2_0 = null;
        byte[] stackIn_4_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = this.loadGroupRequest((byte) 124, param0, 0);
          if (var3 == null) {
            stackIn_2_0 = null;
            return (byte[]) (stackIn_2_0);
          }
          var4 = var3.getData(param1);
          var3.unlink(109);
          stackIn_4_0 = var4;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var3_ref), "uc.C(" + param0 + ',' + param1 + ')');
        }
    }

    CachedArchiveSource(int param0, SectorCacheStore param1, SectorCacheStore param2, ArchiveNetworkClient param3, DiskCacheWorker param4, int param5, byte[] param6, int param7, boolean param8) {
        boolean stackIn_7_1 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        RuntimeException stackIn_18_0 = null;
        String stackIn_18_2 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        RuntimeException stackIn_22_0 = null;
        String stackIn_22_2 = null;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        RuntimeException stackIn_26_0 = null;
        String stackIn_26_2 = null;
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        RuntimeException stackIn_30_0 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10 = null;
        this.field_n = new IntrusiveNodeHashTable(16);
        this.field_c = 0;
        this.field_e = new IntrusiveDeque();
        this.field_i = 0L;
        try {
          this.field_d = param0;
          this.field_p = param1;
          if (this.field_p == null) {
            this.field_s = false;
          } else {
            this.field_s = true;
            this.field_j = new IntrusiveDeque();
          }
          this.field_m = param4;
          this.field_k = param5;
          this.field_f = param6;
          this.field_h = param2;
          stackIn_7_1 = (param8);
          this.field_g = stackIn_7_1;
          this.field_q = param7;
          this.field_v = param3;
          if (this.field_h != null) {
            this.field_u = (ArchiveRequest) ((Object) this.field_m.readNow(1, this.field_h, this.field_d));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_13_0 = var10;
          stackIn_13_1 = new StringBuilder().append("uc.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_17_0 = stackIn_13_0;
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param2 == null) {
            stackIn_18_0 = stackIn_17_0;
            stackIn_18_2 = "null";
          } else {
            stackIn_18_0 = stackIn_13_0;
            stackIn_18_2 = "{...}";
          }
          stackIn_21_0 = stackIn_18_0;
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param3 == null) {
            stackIn_22_0 = stackIn_21_0;
            stackIn_22_2 = "null";
          } else {
            stackIn_22_0 = stackIn_18_0;
            stackIn_22_2 = "{...}";
          }
          stackIn_25_0 = stackIn_22_0;
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param4 == null) {
            stackIn_26_0 = stackIn_25_0;
            stackIn_26_2 = "null";
          } else {
            stackIn_26_0 = stackIn_22_0;
            stackIn_26_2 = "{...}";
          }
          stackIn_29_0 = stackIn_26_0;
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_30_0 = stackIn_29_0;
            stackIn_30_2 = "null";
          } else {
            stackIn_30_0 = stackIn_26_0;
            stackIn_30_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    static {
        field_r = "Back";
        field_o = "TIME";
    }
}
