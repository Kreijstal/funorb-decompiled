/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CachedArchiveSource extends ArchiveSource {
    private ArchiveRequest field_x;
    private int field_n;
    private ArchiveNetworkClient field_h;
    private SectorCacheStore field_v;
    private byte[] field_u;
    private int field_o;
    private byte[] field_t;
    private ArchiveIndex field_j;
    private IntrusiveNodeHashTable field_w;
    private int field_k;
    private SectorCacheStore field_f;
    private DiskCacheWorker field_p;
    static PlatformTaskDispatcher field_l;
    private boolean field_s;
    static String field_r;
    private IntrusiveDeque field_e;
    private boolean field_y;
    private IntrusiveDeque field_m;
    private int field_q;
    private long field_g;
    private boolean field_i;

    private final ArchiveRequest loadGroupRequest(int param0, byte param1, int param2) {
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
        var10 = SolKnight.field_L ? 1 : 0;
        var12 = (ArchiveRequest) (this.field_w.findByKey(true, (long)param0));
        var4 = var12;
        if (var12 != null &&
          param2 == 0 &&
          !var12.field_r &&
          var12.field_m) {
          var12.unlink(param1 ^ 10);
          var4 = null;
        }
        if (var4 == null) {
          if (0 != param2) {
            if (param2 == 1) {
              if (this.field_v == null) {
                throw new RuntimeException();
              }
              var4 = this.field_p.requestRead(-72, this.field_v, param0);
            } else {
              if (param2 != 2) {
                throw new RuntimeException();
              }
              if (this.field_v == null) {
                throw new RuntimeException();
              }
              if (this.field_u[param0] != -1) {
                throw new RuntimeException();
              }
              if (this.field_h.isPrefetchQueueFull(param1 ^ -5868)) {
                return null;
              }
              var4 = this.field_h.enqueueRequest(this.field_o, false, param0, param1 ^ 437409504, (byte) 2);
            }
          } else {
            if (this.field_v != null &&
              this.field_u[param0] != -1) {
              var4 = this.field_p.readNow(this.field_v, param0, -112);
            } else {
              if (this.field_h.isPriorityQueueFull(-21)) {
                return null;
              }
              var4 = this.field_h.enqueueRequest(this.field_o, true, param0, 437409504, (byte) 2);
            }
          }
          this.field_w.put((byte) 126, (IntrusiveNode) (var4), (long)param0);
        }
        if (param1 != 0) {
          this.loadIndex(-104);
        }
        if (((ArchiveRequest) (var4)).field_m) {
          return null;
        }
        var18 = ((ArchiveRequest) (var4)).getData(0);
        var13 = var18;
        var5 = var13;
        if (var4 instanceof DiskArchiveRequest) {
          try {
            if (var5 != null &&
              var18.length > 2) {
              ViewportSizingController.field_g.reset();
              ViewportSizingController.field_g.update(var5, 0, -2 + var18.length);
              var6_int = (int)ViewportSizingController.field_g.getValue();
              if (var6_int != this.field_j.field_b[param0]) {
                throw new RuntimeException();
              }
              if (this.field_j.field_q != null &&
                this.field_j.field_q[param0] != null) {
                var27 = this.field_j.field_q[param0];
                var28 = WhirlpoolAndAccountRequestState.whirlpoolDigest(var18.length - 2, 0, -110, var18);
                for (var9 = 0; var9 < 64; var9++) {
                  if (~var27[var9] != ~var28[var9]) {
                    throw new RuntimeException();
                  }
                }
              }
              var7 = ((var5[var18.length - 2] & 255) << 8) + (255 & var5[-1 + var18.length]);
              if (var7 != (this.field_j.field_s[param0] & 65535)) {
                throw new RuntimeException();
              }
              if (this.field_u[param0] != 1) {
                if (this.field_u[param0] != 0) {
                }
                this.field_u[param0] = (byte) 1;
              }
              if (!((ArchiveRequest) (var4)).field_r) {
                ((ArchiveRequest) (var4)).unlink(param1 ^ 10);
              }
              stackIn_60_0 = var4;
              return (ArchiveRequest) (stackIn_60_0);
            }
            throw new RuntimeException();
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            this.field_u[param0] = (byte)-1;
            ((ArchiveRequest) (var4)).unlink(param1 + 10);
            if (!((ArchiveRequest) (var4)).field_r) {
              return null;
            }
            if (!this.field_h.isPriorityQueueFull(-21)) {
              var4 = this.field_h.enqueueRequest(this.field_o, true, param0, 437409504, (byte) 2);
              this.field_w.put((byte) 73, (IntrusiveNode) (var4), (long)param0);
            }
            return null;
          }
        }
        try {
          if (var5 != null &&
            2 < var18.length) {
            ViewportSizingController.field_g.reset();
            ViewportSizingController.field_g.update(var5, 0, var18.length - 2);
            var6_int = (int)ViewportSizingController.field_g.getValue();
            if (var6_int != this.field_j.field_b[param0]) {
              throw new RuntimeException();
            }
            if (null != this.field_j.field_q &&
              null != this.field_j.field_q[param0]) {
              var29 = this.field_j.field_q[param0];
              var30 = WhirlpoolAndAccountRequestState.whirlpoolDigest(var18.length - 2, 0, 100, var18);
              var11 = 0;
              var9 = var11;
              while (64 > var11) {
                if (~var29[var11] != ~var30[var11]) {
                  throw new RuntimeException();
                }
                var11++;
              }
            }
            this.field_h.field_l = 0;
            this.field_h.field_c = 0;
          } else {
            throw new RuntimeException();
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = (RuntimeException) (Object) decompiledCaughtException;
          this.field_h.resetAfterValidationFailure((byte) 59);
          ((ArchiveRequest) (var4)).unlink(10);
          if (((ArchiveRequest) (var4)).field_r) {
            if (this.field_h.isPriorityQueueFull(-21)) {
              return null;
            }
            var4 = this.field_h.enqueueRequest(this.field_o, true, param0, 437409504, (byte) 2);
            this.field_w.put((byte) 79, (IntrusiveNode) (var4), (long)param0);
          }
          return null;
        }
        var5[-2 + var18.length] = (byte)(this.field_j.field_s[param0] >>> 8);
        var5[var18.length - 1] = (byte)this.field_j.field_s[param0];
        if (null != this.field_v) {
          this.field_p.requestWrite(95, param0, this.field_v, var18);
          if (this.field_u[param0] != 1) {
            this.field_u[param0] = (byte) 1;
          }
        }
        if (!((ArchiveRequest) (var4)).field_r) {
          ((ArchiveRequest) (var4)).unlink(param1 + 10);
        }
        return (ArchiveRequest) (var4);
    }

    final void pollBackgroundRequests(int param0) {
        ArchiveRequest discarded$1 = null;
        ArchiveRequest discarded$0 = null;
        ArchiveRequest discarded$3 = null;
        ArchiveRequest discarded$2 = null;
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
        var5 = SolKnight.field_L ? 1 : 0;
        if (param0 != 18055) {
          this.loadIndex(79);
        }
        boolean decompiledFrameRemainder0 = true;
        if (null != this.field_m) {
          if (null == this.loadIndex(-110)) {
            return;
          }
          if (this.field_s) {
            var2_int = 1;
            var3 = this.field_m.beginBackward((byte) 51);
            while (var3 != null) {
              var4 = (int)var3.key;
              if (0 == this.field_u[var4]) {
                discarded$1 = this.loadGroupRequest(var4, (byte) 0, 1);
              }
              if (this.field_u[var4] != 0) {
                var3.unlink(10);
              } else {
                var2_int = 0;
              }
              var3 = this.field_m.nextBackward(-84);
            }
            while (this.field_j.field_r.length > this.field_q) {
              if (this.field_j.field_r[this.field_q] == 0) {
                this.field_q = this.field_q + 1;
                continue;
              }
              if (this.field_p.field_a < 250) {
                if (0 == this.field_u[this.field_q]) {
                  discarded$0 = this.loadGroupRequest(this.field_q, (byte) 0, 1);
                }
                if (0 == this.field_u[this.field_q]) {
                  var7 = new IntrusiveNode();
                  var7.key = (long)this.field_q;
                  this.field_m.addFirst(var7, -7044);
                  var2_int = 0;
                }
                this.field_q = this.field_q + 1;
                continue;
              }
              var2_int = 0;
              break;
            }
            if ((var2_int != 0)) {
              this.field_q = 0;
              this.field_s = false;
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            if (this.field_y) {
              var2_intLifetime1 = 1;
              var3Lifetime1 = this.field_m.beginBackward((byte) 51);
              while (var3Lifetime1 != null) {
                var4Lifetime1 = (int)var3Lifetime1.key;
                if (1 != this.field_u[var4Lifetime1]) {
                  discarded$3 = this.loadGroupRequest(var4Lifetime1, (byte) 0, 2);
                }
                if (this.field_u[var4Lifetime1] != 1) {
                  var2_intLifetime1 = 0;
                } else {
                  var3Lifetime1.unlink(param0 - 18045);
                }
                var3Lifetime1 = this.field_m.nextBackward(-47);
              }
              while (this.field_j.field_r.length > this.field_q) {
                if (this.field_j.field_r[this.field_q] == 0) {
                  this.field_q = this.field_q + 1;
                  continue;
                }
                if (!this.field_h.isPrefetchQueueFull(-5868)) {
                  if (this.field_u[this.field_q] != 1) {
                    discarded$2 = this.loadGroupRequest(this.field_q, (byte) 0, 2);
                  }
                  if (this.field_u[this.field_q] != 1) {
                    var6 = new IntrusiveNode();
                    var6.key = (long)this.field_q;
                    var2_intLifetime1 = 0;
                    this.field_m.addFirst(var6, -7044);
                  }
                  this.field_q = this.field_q + 1;
                  continue;
                }
                var2_intLifetime1 = 0;
                break;
              }
              if ((var2_intLifetime1 != 0)) {
                this.field_q = 0;
                this.field_y = false;
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              this.field_m = null;
            }
          }
        }
        if (this.field_i &&
          ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1) >= this.field_g) {
          var2 = (ArchiveRequest) (this.field_w.first(0));
          while (var2 != null) {
            if (!var2.field_m) {
              if (var2.field_q) {
                if (!var2.field_r) {
                  throw new RuntimeException();
                }
                var2.unlink(10);
              } else {
                var2.field_q = true;
              }
            }
            var2 = (ArchiveRequest) (this.field_w.next((byte) 122));
          }
          this.field_g = 1000L + ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(param0 - 18054);
        }
    }

    final ArchiveIndex loadIndex(int param0) {
        RuntimeException decompiledCaughtException = null;
        int var2 = 0;
        byte[] var3 = null;
        RuntimeException var4 = null;
        int var5 = 0;
        byte[] var6 = null;
        byte[] var7 = null;
        var5 = SolKnight.field_L ? 1 : 0;
        var2 = -106 / ((param0 - 9) / 62);
        if (this.field_j != null) {
          return this.field_j;
        }
        if (null == this.field_x) {
          if (this.field_h.isPriorityQueueFull(-21)) {
            return null;
          }
          this.field_x = (ArchiveRequest) ((Object) this.field_h.enqueueRequest(255, true, this.field_o, 437409504, (byte) 0));
        }
        if (this.field_x.field_m) {
          return null;
        }
        var7 = this.field_x.getData(0);
        var6 = var7;
        var3 = var6;
        if (this.field_x instanceof DiskArchiveRequest) {
          try {
            if (var3 == null) {
              throw new RuntimeException();
            }
            this.field_j = new ArchiveIndex(var7, this.field_k, this.field_t);
            if (this.field_n != this.field_j.field_m) {
              throw new RuntimeException();
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var4 = decompiledCaughtException;
            this.field_j = null;
            if (!this.field_h.isPriorityQueueFull(-21)) {
              this.field_x = (ArchiveRequest) ((Object) this.field_h.enqueueRequest(255, true, this.field_o, 437409504, (byte) 0));
            } else {
              this.field_x = null;
            }
            return null;
          }
        } else {
          try {
            if (var3 == null) {
              throw new RuntimeException();
            }
            this.field_j = new ArchiveIndex(var7, this.field_k, this.field_t);
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4 = decompiledCaughtException;
            this.field_h.resetAfterValidationFailure((byte) 59);
            this.field_j = null;
            if (this.field_h.isPriorityQueueFull(-21)) {
              this.field_x = null;
            } else {
              this.field_x = (ArchiveRequest) ((Object) this.field_h.enqueueRequest(255, true, this.field_o, 437409504, (byte) 0));
            }
            return null;
          }
          if (null != this.field_f) {
            this.field_p.requestWrite(83, this.field_o, this.field_f, var7);
          }
        }
        this.field_x = null;
        if (null != this.field_v) {
          this.field_u = new byte[this.field_j.field_l];
        }
        return this.field_j;
    }

    final void pollGroupPrefetches(int param0) {
        ArchiveRequest discarded$0 = null;
        ArchiveRequest discarded$1 = null;
        IntrusiveNode var2;
        int var3;
        int var4;
        var4 = SolKnight.field_L ? 1 : 0;
        if (param0 != -1) {
          return;
        }
        if (null == this.field_m) {
          return;
        }
        if (this.loadIndex(123) == null) {
          return;
        }
        var2 = this.field_e.beginBackward((byte) 51);
        while (var2 != null) {
          var3 = (int)var2.key;
          if (var3 >= 0 &&
            var3 < this.field_j.field_l &&
            this.field_j.field_r[var3] != 0) {
            if (0 == this.field_u[var3]) {
              discarded$0 = this.loadGroupRequest(var3, (byte) 0, 1);
            }
            if (this.field_u[var3] == -1) {
              discarded$1 = this.loadGroupRequest(var3, (byte) 0, 2);
            }
            if (1 == this.field_u[var3]) {
              var2.unlink(10);
            }
          } else {
            var2.unlink(param0 + 11);
          }
          var2 = this.field_e.nextBackward(-41);
        }
    }

    final int getGroupRequestProgressPercent(int param0, byte param1) {
        ArchiveRequest var3 = (ArchiveRequest) (this.field_w.findByKey(true, (long)param0));
        if (var3 != null) {
          return var3.getProgressPercent((byte) -126);
        }
        int var4 = -38 / ((param1 + 68) / 58);
        return 0;
    }

    final byte[] takeGroupData(int param0, int param1) {
        ArchiveRequest var3 = this.loadGroupRequest(param0, (byte) 0, 0);
        if (var3 == null) {
          return null;
        }
        byte[] var4 = var3.getData(param1);
        var3.unlink(10);
        return var4;
    }

    final void prefetchAllGroups(byte param0) {
        if (null == this.field_v) {
          return;
        }
        this.field_y = true;
        if (this.field_m == null) {
          this.field_m = new IntrusiveDeque();
        }
        if (param0 != 0) {
          this.pollBackgroundRequests(-121);
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_l = null;
        field_r = null;
        if (param0 != 0) {
          field_l = (PlatformTaskDispatcher) null;
        }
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
        this.field_w = new IntrusiveNodeHashTable(16);
        this.field_q = 0;
        this.field_e = new IntrusiveDeque();
        this.field_g = 0L;
        try {
          this.field_o = param0;
          this.field_v = param1;
          if (null == this.field_v) {
            this.field_s = false;
          } else {
            this.field_s = true;
            this.field_m = new IntrusiveDeque();
          }
          this.field_f = param2;
          this.field_t = param6;
          stackIn_7_1 = (param8);
          this.field_i = stackIn_7_1;
          this.field_p = param4;
          this.field_n = param7;
          this.field_h = param3;
          this.field_k = param5;
          if (null != this.field_f) {
            this.field_x = (ArchiveRequest) ((Object) this.field_p.readNow(this.field_f, this.field_o, -122));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_12_0 = var10;
          stackIn_12_1 = new StringBuilder().append("lg.<init>(").append(param0).append(',');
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
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    static {
        field_r = "to return to the normal view.";
    }
}
