/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CachedArchiveSource extends ArchiveProvider {
    private DiskCacheWorker field_y;
    private int field_s;
    static Sprite[] field_t;
    private ArchiveNetworkClient field_G;
    private SectorCacheStore field_v;
    private ArchiveRequest field_u;
    private int field_z;
    private int field_l;
    private byte[] field_k;
    private byte[] field_i;
    private ArchiveIndex field_C;
    static EmailValidationError field_g;
    static int field_A;
    static byte[][] field_E;
    private IntrusiveNodeHashTable field_j;
    private SectorCacheStore field_o;
    static char field_m;
    private boolean field_q;
    private IntrusiveDeque field_D;
    private boolean field_h;
    private int field_r;
    static QuickChatFieldType field_F;
    static String field_B;
    static String field_n;
    private IntrusiveDeque field_w;
    private boolean field_x;
    private long field_p;

    final ArchiveIndex loadIndex(int param0) {
        RuntimeException decompiledCaughtException = null;
        byte[] var2 = null;
        RuntimeException var3 = null;
        int var4 = 0;
        byte[] var5 = null;
        byte[] var6 = null;
        byte[] var7 = null;
        var4 = TorChallenge.field_F ? 1 : 0;
        if (param0 != 0) {
          field_g = (EmailValidationError) null;
        }
        if (null != this.field_C) {
          return this.field_C;
        }
        if (this.field_u == null) {
          if (this.field_G.isPriorityQueueFull((byte) 100)) {
            return null;
          }
          this.field_u = (ArchiveRequest) ((Object) this.field_G.enqueueRequest(true, 255, this.field_z, (byte) 0, param0 + 63));
        }
        if (this.field_u.field_v) {
          return null;
        }
        var7 = this.field_u.getData(2);
        var6 = var7;
        var5 = var6;
        var2 = var5;
        if (this.field_u instanceof DiskArchiveRequest) {
          try {
            if (var5 == null) {
              throw new RuntimeException();
            }
            this.field_C = new ArchiveIndex(var7, this.field_l, this.field_i);
            if (this.field_s != this.field_C.field_b) {
              throw new RuntimeException();
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = decompiledCaughtException;
            this.field_C = null;
            if (!this.field_G.isPriorityQueueFull((byte) 100)) {
              this.field_u = (ArchiveRequest) ((Object) this.field_G.enqueueRequest(true, 255, this.field_z, (byte) 0, 75));
            } else {
              this.field_u = null;
            }
            return null;
          }
        } else {
          try {
            if (var5 == null) {
              throw new RuntimeException();
            }
            this.field_C = new ArchiveIndex(var7, this.field_l, this.field_i);
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var3 = decompiledCaughtException;
            this.field_G.resetAfterValidationFailure(-30317);
            this.field_C = null;
            if (!this.field_G.isPriorityQueueFull((byte) 100)) {
              this.field_u = (ArchiveRequest) ((Object) this.field_G.enqueueRequest(true, 255, this.field_z, (byte) 0, 90));
            } else {
              this.field_u = null;
            }
            return null;
          }
          if (null != this.field_o) {
            this.field_y.requestWrite(this.field_z, this.field_o, (byte) 111, var7);
          }
        }
        this.field_u = null;
        if (this.field_v != null) {
          this.field_k = new byte[this.field_C.field_r];
        }
        return this.field_C;
    }

    private final ArchiveRequest loadGroupRequest(int param0, int param1, boolean param2) {
        Object stackIn_60_0 = null;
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
        var10 = TorChallenge.field_F ? 1 : 0;
        var12 = (ArchiveRequest) (this.field_j.findByKey((byte) 112, (long)param0));
        var4 = var12;
        if (var12 != null &&
          param1 == 0 &&
          !var12.field_s &&
          var12.field_v) {
          var12.unlink(true);
          var4 = null;
        }
        if (var4 == null) {
          if (param1 != 0) {
            if (1 == param1) {
              if (null == this.field_v) {
                throw new RuntimeException();
              }
              var4 = this.field_y.requestRead(param0, 3, this.field_v);
            } else {
              if (2 != param1) {
                throw new RuntimeException();
              }
              if (this.field_v == null) {
                throw new RuntimeException();
              }
              if (-1 != this.field_k[param0]) {
                throw new RuntimeException();
              }
              if (this.field_G.isPrefetchQueueFull(true)) {
                return null;
              }
              var4 = this.field_G.enqueueRequest(false, this.field_z, param0, (byte) 2, 60);
            }
          } else {
            if (this.field_v != null &&
              this.field_k[param0] != -1) {
              var4 = this.field_y.readNow(this.field_v, true, param0);
            } else {
              if (this.field_G.isPriorityQueueFull((byte) 100)) {
                return null;
              }
              var4 = this.field_G.enqueueRequest(true, this.field_z, param0, (byte) 2, 92);
            }
          }
          this.field_j.put(-111, (IntrusiveNode) (var4), (long)param0);
        }
        if (param2) {
          this.field_q = true;
        }
        if (((ArchiveRequest) (var4)).field_v) {
          return null;
        }
        var18 = ((ArchiveRequest) (var4)).getData(2);
        var13 = var18;
        var5 = var13;
        if (var4 instanceof DiskArchiveRequest) {
          try {
            if (var5 != null &&
              2 < var18.length) {
              ChecksumAndOverlayState.field_c.reset();
              ChecksumAndOverlayState.field_c.update(var5, 0, var18.length - 2);
              var6_int = (int)ChecksumAndOverlayState.field_c.getValue();
              if (this.field_C.field_t[param0] != var6_int) {
                throw new RuntimeException();
              }
              if (this.field_C.field_n != null &&
                null != this.field_C.field_n[param0]) {
                var27 = this.field_C.field_n[param0];
                var28 = InterfaceAndGamePacketState.whirlpoolDigest(var5, var18.length - 2, (byte) -117, 0);
                for (var9 = 0; var9 < 64; var9++) {
                  if (var27[var9] != var28[var9]) {
                    throw new RuntimeException();
                  }
                }
              }
              var7 = (65280 & var5[-2 + var18.length] << 8) + (var5[var18.length - 1] & 255);
              if (var7 != (this.field_C.field_d[param0] & 65535)) {
                throw new RuntimeException();
              }
              if (this.field_k[param0] != 1) {
                if (this.field_k[param0] != 0) {
                }
                this.field_k[param0] = (byte) 1;
              }
              if (!((ArchiveRequest) (var4)).field_s) {
                ((ArchiveRequest) (var4)).unlink(true);
              }
              stackIn_60_0 = var4;
              return (ArchiveRequest) (stackIn_60_0);
            }
            throw new RuntimeException();
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            this.field_k[param0] = (byte)-1;
            ((ArchiveRequest) (var4)).unlink(true);
            if (!((ArchiveRequest) (var4)).field_s) {
              return null;
            }
            if (!this.field_G.isPriorityQueueFull((byte) 100)) {
              var4 = this.field_G.enqueueRequest(true, this.field_z, param0, (byte) 2, 79);
              this.field_j.put(-100, (IntrusiveNode) (var4), (long)param0);
            }
            return null;
          }
        }
        try {
          if (var5 != null &&
            var18.length > 2) {
            ChecksumAndOverlayState.field_c.reset();
            ChecksumAndOverlayState.field_c.update(var5, 0, -2 + var18.length);
            var6_int = (int)ChecksumAndOverlayState.field_c.getValue();
            if (this.field_C.field_t[param0] != var6_int) {
              throw new RuntimeException();
            }
            if (null != this.field_C.field_n &&
              null != this.field_C.field_n[param0]) {
              var29 = this.field_C.field_n[param0];
              var30 = InterfaceAndGamePacketState.whirlpoolDigest(var5, -2 + var18.length, (byte) -82, 0);
              var11 = 0;
              var9 = var11;
              while (var11 < 64) {
                if (~var29[var11] != ~var30[var11]) {
                  throw new RuntimeException();
                }
                var11++;
              }
            }
            this.field_G.field_h = 0;
            this.field_G.field_b = 0;
          } else {
            throw new RuntimeException();
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = (RuntimeException) (Object) decompiledCaughtException;
          this.field_G.resetAfterValidationFailure(-30317);
          ((ArchiveRequest) (var4)).unlink(true);
          if (((ArchiveRequest) (var4)).field_s) {
            if (this.field_G.isPriorityQueueFull((byte) 100)) {
              return null;
            }
            var4 = this.field_G.enqueueRequest(true, this.field_z, param0, (byte) 2, 108);
            this.field_j.put(47, (IntrusiveNode) (var4), (long)param0);
          }
          return null;
        }
        var5[-2 + var18.length] = (byte)(this.field_C.field_d[param0] >>> 8);
        var5[-1 + var18.length] = (byte)this.field_C.field_d[param0];
        if (null != this.field_v) {
          this.field_y.requestWrite(param0, this.field_v, (byte) 111, var18);
          if (this.field_k[param0] != 1) {
            this.field_k[param0] = (byte) 1;
          }
        }
        if (!((ArchiveRequest) (var4)).field_s) {
          ((ArchiveRequest) (var4)).unlink(true);
        }
        return (ArchiveRequest) (var4);
    }

    final void prefetchAllGroups(int param0) {
        if (param0 != 14) {
          this.getGroupRequestProgressPercent(-90, -21);
        }
        if (null == this.field_v) {
          return;
        }
        this.field_h = true;
        if (this.field_D == null) {
          this.field_D = new IntrusiveDeque();
        }
    }

    final byte[] takeGroupData(int param0, byte param1) {
        ArchiveRequest var3 = this.loadGroupRequest(param0, 0, false);
        if (var3 == null) {
          return null;
        }
        if (param1 != -72) {
          CachedArchiveSource.clearStaticReferences(true);
        }
        byte[] var4 = var3.getData(param1 + 74);
        var3.unlink(true);
        return var4;
    }

    final void pollBackgroundRequests(int param0) {
        ArchiveRequest discarded$3 = null;
        ArchiveRequest discarded$2 = null;
        ArchiveRequest discarded$1 = null;
        ArchiveRequest discarded$0 = null;
        int var2_int;
        ArchiveRequest var2;
        IntrusiveNode var3;
        int var4;
        int var5;
        IntrusiveNode var6;
        IntrusiveNode var7;
        int var2_intLifetime1;
        int var4Lifetime1;
        IntrusiveNode var3Lifetime1;
        var5 = TorChallenge.field_F ? 1 : 0;
        if (param0 > -43) {
          this.takeGroupData(92, (byte) -25);
        }
        boolean decompiledFrameRemainder0 = true;
        if (this.field_D != null) {
          if (null == this.loadIndex(0)) {
            return;
          }
          if (this.field_q) {
            var2_int = 1;
            var3 = this.field_D.first((byte) 114);
            while (var3 != null) {
              var4 = (int)var3.key;
              if (0 == this.field_k[var4]) {
                discarded$3 = this.loadGroupRequest(var4, 1, false);
              }
              if (this.field_k[var4] != 0) {
                var3.unlink(true);
              } else {
                var2_int = 0;
              }
              var3 = this.field_D.next(-270);
            }
            while (this.field_C.field_e.length > this.field_r) {
              if (this.field_C.field_e[this.field_r] == 0) {
                this.field_r = this.field_r + 1;
                continue;
              }
              if (250 > this.field_y.field_e) {
                if (0 == this.field_k[this.field_r]) {
                  discarded$2 = this.loadGroupRequest(this.field_r, 1, false);
                }
                if (0 == this.field_k[this.field_r]) {
                  var6 = new IntrusiveNode();
                  var6.key = (long)this.field_r;
                  var2_int = 0;
                  this.field_D.addLast(var6, -36);
                }
                this.field_r = this.field_r + 1;
                continue;
              }
              var2_int = 0;
              break;
            }
            if ((var2_int != 0)) {
              this.field_q = false;
              this.field_r = 0;
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            if (this.field_h) {
              var2_intLifetime1 = 1;
              var3Lifetime1 = this.field_D.first((byte) 123);
              while (var3Lifetime1 != null) {
                var4Lifetime1 = (int)var3Lifetime1.key;
                if (this.field_k[var4Lifetime1] != 1) {
                  discarded$1 = this.loadGroupRequest(var4Lifetime1, 2, false);
                }
                if (this.field_k[var4Lifetime1] != 1) {
                  var2_intLifetime1 = 0;
                } else {
                  var3Lifetime1.unlink(true);
                }
                var3Lifetime1 = this.field_D.next(-270);
              }
              scanLoop1: while (true) {
                if (this.field_C.field_e.length > this.field_r) {
                  if (this.field_C.field_e[this.field_r] != 0) {
                    if (this.field_G.isPrefetchQueueFull(true)) {
                      var2_intLifetime1 = 0;
                      break scanLoop1;
                    }
                    if (this.field_k[this.field_r] != 1) {
                      discarded$0 = this.loadGroupRequest(this.field_r, 2, false);
                    }
                    if (this.field_k[this.field_r] != 1) {
                      var7 = new IntrusiveNode();
                      var7.key = (long)this.field_r;
                      this.field_D.addLast(var7, -62);
                      var2_intLifetime1 = 0;
                    }
                  }
                  this.field_r = this.field_r + 1;
                  continue;
                }
                break;
              }
              if ((var2_intLifetime1 != 0)) {
                this.field_r = 0;
                this.field_h = false;
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              this.field_D = null;
            }
          }
        }
        if (this.field_x &&
          this.field_p <= ClientTimingAndPlayback.correctedCurrentTimeMillis(256)) {
          var2 = (ArchiveRequest) (this.field_j.first((byte) -73));
          while (var2 != null) {
            if (!var2.field_v) {
              if (!var2.field_p) {
                var2.field_p = true;
              } else {
                if (!var2.field_s) {
                  throw new RuntimeException();
                }
                var2.unlink(true);
              }
            }
            var2 = (ArchiveRequest) (this.field_j.next(-27377));
          }
          this.field_p = ClientTimingAndPlayback.correctedCurrentTimeMillis(256) + 1000L;
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_g = null;
        if (param0) {
          return;
        }
        field_B = null;
        field_t = null;
        field_n = null;
        field_F = null;
        field_E = (byte[][]) null;
    }

    final void pollGroupPrefetches(byte param0) {
        ArchiveRequest discarded$0 = null;
        ArchiveRequest discarded$1 = null;
        IntrusiveNode var2;
        int var3;
        int var4;
        var4 = TorChallenge.field_F ? 1 : 0;
        if (null == this.field_D) {
          return;
        }
        if (this.loadIndex(0) == null) {
          return;
        }
        if (param0 >= -107) {
          this.field_p = 74L;
        }
        var2 = this.field_w.first((byte) -61);
        while (var2 != null) {
          var3 = (int)var2.key;
          if (var3 >= 0) {
            if (this.field_C.field_r > var3) {
              if (this.field_C.field_e[var3] == 0) {
                var2.unlink(true);
              } else {
                if (this.field_k[var3] == 0) {
                  discarded$0 = this.loadGroupRequest(var3, 1, false);
                }
                if (this.field_k[var3] == -1) {
                  discarded$1 = this.loadGroupRequest(var3, 2, false);
                }
                if (this.field_k[var3] == 1) {
                  var2.unlink(true);
                }
              }
            } else {
              var2.unlink(true);
            }
          } else {
            var2.unlink(true);
          }
          var2 = this.field_w.next(-270);
        }
    }

    final int getGroupRequestProgressPercent(int param0, int param1) {
        ArchiveRequest var3 = (ArchiveRequest) (this.field_j.findByKey((byte) 91, (long)param1));
        if (param0 != 0) {
          this.loadIndex(124);
        }
        if (var3 != null) {
          return var3.getProgressPercent(100);
        }
        return 0;
    }

    CachedArchiveSource(int param0, SectorCacheStore param1, SectorCacheStore param2, ArchiveNetworkClient param3, DiskCacheWorker param4, int param5, byte[] param6, int param7, boolean param8) {
        boolean stackIn_7_1 = false;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10 = null;
        this.field_j = new IntrusiveNodeHashTable(16);
        this.field_r = 0;
        this.field_w = new IntrusiveDeque();
        this.field_p = 0L;
        try {
          this.field_v = param1;
          this.field_z = param0;
          if (null != this.field_v) {
            this.field_q = true;
            this.field_D = new IntrusiveDeque();
          } else {
            this.field_q = false;
          }
          this.field_s = param7;
          stackIn_7_1 = (param8);
          this.field_x = stackIn_7_1;
          this.field_o = param2;
          this.field_i = param6;
          this.field_G = param3;
          this.field_y = param4;
          this.field_l = param5;
          if (null != this.field_o) {
            this.field_u = (ArchiveRequest) ((Object) this.field_y.readNow(this.field_o, true, this.field_z));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_12_0 = var10;
          stackIn_12_1 = new StringBuilder().append("di.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param3 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',');
          if (param4 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    static {
        field_E = new byte[1000][];
        field_g = new EmailValidationError();
        field_F = new QuickChatFieldType(14, 0, 4, 1);
        field_B = " - Not available to this monk.";
        field_n = "achievements to collect";
    }
}
