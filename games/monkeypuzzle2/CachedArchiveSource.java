/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CachedArchiveSource extends ArchiveProvider {
    private byte[] field_i;
    private int field_w;
    private int field_u;
    private SectorCacheStore field_g;
    private ArchiveIndex field_c;
    static Sprite field_f;
    private SectorCacheStore field_p;
    private IntrusiveNodeHashTable field_q;
    private int field_t;
    private ArchiveNetworkClient field_r;
    private ArchiveRequest field_o;
    private DiskCacheWorker field_v;
    static String field_n;
    private byte[] field_s;
    private IntrusiveDeque field_j;
    private IntrusiveDeque field_h;
    private boolean field_m;
    private boolean field_d;
    private int field_l;
    private boolean field_k;
    private long field_e;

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
        boolean decompiledFrameRemainder0 = true;
        var5 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (null != this.field_h) {
          if (null == this.loadIndex((byte) 119)) {
            return;
          }
          if (this.field_d) {
            var2_int = 1;
            var3 = this.field_h.beginBackward((byte) -117);
            while (var3 != null) {
              var4 = (int)var3.key;
              if (this.field_s[var4] == 0) {
                discarded$3 = this.loadGroupRequest(2, 1, var4);
              }
              if (this.field_s[var4] == 0) {
                var2_int = 0;
              } else {
                var3.unlink(-19822);
              }
              var3 = this.field_h.nextBackward((byte) 63);
            }
            scanLoop1: while (true) {
              if (this.field_c.field_m.length > this.field_l) {
                if (this.field_c.field_m[this.field_l] != 0) {
                  if (250 <= this.field_v.field_j) {
                    var2_int = 0;
                    break scanLoop1;
                  }
                  if (0 == this.field_s[this.field_l]) {
                    discarded$2 = this.loadGroupRequest(param0 ^ 16309, 1, this.field_l);
                  }
                  if (this.field_s[this.field_l] == 0) {
                    var6 = new IntrusiveNode();
                    var6.key = (long)this.field_l;
                    var2_int = 0;
                    this.field_h.addFirst(-8212, var6);
                  }
                }
                this.field_l = this.field_l + 1;
                continue;
              }
              break;
            }
            if ((var2_int != 0)) {
              this.field_l = 0;
              this.field_d = false;
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            if (this.field_m) {
              var2_intLifetime1 = 1;
              var3Lifetime1 = this.field_h.beginBackward((byte) -117);
              while (var3Lifetime1 != null) {
                var4Lifetime1 = (int)var3Lifetime1.key;
                if (1 != this.field_s[var4Lifetime1]) {
                  discarded$1 = this.loadGroupRequest(2, 2, var4Lifetime1);
                }
                if (this.field_s[var4Lifetime1] == 1) {
                  var3Lifetime1.unlink(param0 - 36133);
                } else {
                  var2_intLifetime1 = 0;
                }
                var3Lifetime1 = this.field_h.nextBackward((byte) 63);
              }
              while (this.field_l < this.field_c.field_m.length) {
                if (this.field_c.field_m[this.field_l] == 0) {
                  this.field_l = this.field_l + 1;
                  continue;
                }
                if (!this.field_r.isPrefetchQueueFull(20)) {
                  if (this.field_s[this.field_l] != 1) {
                    discarded$0 = this.loadGroupRequest(param0 - 16309, 2, this.field_l);
                  }
                  if (this.field_s[this.field_l] != 1) {
                    var7 = new IntrusiveNode();
                    var7.key = (long)this.field_l;
                    var2_intLifetime1 = 0;
                    this.field_h.addFirst(-8212, var7);
                  }
                  this.field_l = this.field_l + 1;
                  continue;
                }
                var2_intLifetime1 = 0;
                break;
              }
              if ((var2_intLifetime1 != 0)) {
                this.field_l = 0;
                this.field_m = false;
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              this.field_h = null;
            }
          }
        }
        if (param0 != 16311) {
          this.field_q = (IntrusiveNodeHashTable) null;
        }
        if (this.field_k &&
          ClientClockAndRandomSupport.correctedCurrentTimeMillis(0) >= this.field_e) {
          var2 = (ArchiveRequest) (this.field_q.first(0));
          while (var2 != null) {
            if (!var2.field_j) {
              if (!var2.field_l) {
                var2.field_l = true;
              } else {
                if (!var2.field_m) {
                  throw new RuntimeException();
                }
                var2.unlink(param0 - 36133);
              }
            }
            var2 = (ArchiveRequest) (this.field_q.next((byte) -55));
          }
          this.field_e = ClientClockAndRandomSupport.correctedCurrentTimeMillis(param0 - 16311) + 1000L;
        }
    }

    final static void rasterizeHalfBlendedTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int[] param6, int param7, int param8) {
        RuntimeException stackIn_79_0 = null;
        StringBuilder stackIn_79_1 = null;
        String stackIn_80_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var9_int = 0;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var15Lifetime1;
        int var16Lifetime1;
        int var17Lifetime1;
        int var16Lifetime2;
        int var16Lifetime3;
        int var17Lifetime2;
        var19 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param8 >= 0 &&
            param2 < MeshViewport.field_a) {
            if (0 > param3 &&
              0 > param1 &&
              param4 < 0) {
              return;
            }
            if (param3 >= MeshViewport.field_c &&
              MeshViewport.field_c <= param1 &&
              param4 >= MeshViewport.field_c) {
              return;
            }
            var14 = param8 - param2;
            if (param2 == param5) {
              if (param2 != param8) {
                var15 = -param5 + param8;
                if (param3 < param1) {
                  var9_int = param3 << 16;
                  var11 = (param4 - param3 << 16) / var14;
                  var10 = param1 << 16;
                  var12 = (-param1 + param4 << 16) / var15;
                } else {
                  var11 = (param4 - param1 << 16) / var15;
                  var12 = (-param3 + param4 << 16) / var14;
                  var10 = param3 << 16;
                  var9_int = param1 << 16;
                }
              } else {
                var11 = 0;
                var12 = 0;
                var10 = param1 << 16;
                var9_int = param3 << 16;
              }
              if (param2 < 0) {
                param2 = Math.min(-param2, param5 - param2);
                var10 = var10 + var12 * param2;
                var9_int = var9_int + param2 * var11;
                param2 = 0;
              }
              var13 = 0;
            } else {
              var10 = param3 << 16;
              var9_int = param3 << 16;
              var15 = -param2 + param5;
              var11 = (param1 - param3 << 16) / var15;
              var12 = (-param3 + param4 << 16) / var14;
              if (var11 >= var12) {
                var16 = var11;
                var11 = var12;
                var12 = var16;
                var13 = 1;
              } else {
                var13 = 0;
              }
              boolean decompiledFrameRemainder0 = true;
              if (param2 < 0) {
                if (param5 < 0) {
                  param2 = param5 - param2;
                  var9_int = var9_int + var11 * param2;
                  var10 = var10 + param2 * var12;
                  param2 = param5;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  param2 = -param2;
                  var9_int = var9_int + var11 * param2;
                  var10 = var10 + param2 * var12;
                  param2 = 0;
                }
              }
              if (decompiledFrameRemainder0) {
                var16Lifetime2 = MeshViewport.field_i[param2];
                while (param5 > param2) {
                  var17 = var9_int >> 16;
                  if (MeshViewport.field_c > var17) {
                    var18 = (var10 >> 16) - (var9_int >> 16);
                    if (var18 != 0) {
                      if (var18 + var17 >= MeshViewport.field_c) {
                        var18 = MeshViewport.field_c + (-var17 - 1);
                      }
                      if (var17 >= 0) {
                        TutorialAndRasterBlendSupport.blendHalfRgbSpan(var18, param0, (byte) -76, var16Lifetime2 + var17, param6);
                      } else {
                        TutorialAndRasterBlendSupport.blendHalfRgbSpan(var17 + var18, param0, (byte) -115, var16Lifetime2, param6);
                      }
                    } else {
                      if (var17 >= 0 &&
                        MeshViewport.field_c > var17) {
                        TutorialAndRasterBlendSupport.blendHalfRgbSpan(var18, param0, (byte) -97, var17 + var16Lifetime2, param6);
                      }
                    }
                  }
                  param2++;
                  if (MeshViewport.field_a <= param2) {
                    return;
                  }
                  var16Lifetime2 = var16Lifetime2 + SoftwareRasterizer.field_h;
                  var9_int = var9_int + var11;
                  var10 = var10 + var12;
                }
              }
              var16Lifetime3 = -param5 + param8;
              if (0 == var16Lifetime3) {
                var12 = 0;
                var11 = 0;
              } else {
                var17Lifetime2 = param4 << 16;
                if (var13 != 0) {
                  var10 = param1 << 16;
                } else {
                  var9_int = param1 << 16;
                }
                var12 = (var17Lifetime2 - var10) / var16Lifetime3;
                var11 = (var17Lifetime2 - var9_int) / var16Lifetime3;
              }
            }
            if (0 > param2) {
              param2 = -param2;
              var9_int = var9_int + var11 * param2;
              var10 = var10 + param2 * var12;
              param2 = 0;
            }
            if (param7 != -18427) {
              field_n = (String) null;
            }
            var15Lifetime1 = MeshViewport.field_i[param2];
            while (param2 < param8) {
              var16Lifetime1 = var9_int >> 16;
              if (MeshViewport.field_c > var16Lifetime1) {
                var17Lifetime1 = (var10 >> 16) - (var9_int >> 16);
                if (var17Lifetime1 == 0) {
                  if (var16Lifetime1 >= 0 &&
                    MeshViewport.field_c > var16Lifetime1) {
                    TutorialAndRasterBlendSupport.blendHalfRgbSpan(var17Lifetime1, param0, (byte) -106, var15Lifetime1 + var16Lifetime1, param6);
                  }
                } else {
                  if (var16Lifetime1 + var17Lifetime1 >= MeshViewport.field_c) {
                    var17Lifetime1 = -var16Lifetime1 + (MeshViewport.field_c - 1);
                  }
                  if (0 > var16Lifetime1) {
                    TutorialAndRasterBlendSupport.blendHalfRgbSpan(var17Lifetime1 + var16Lifetime1, param0, (byte) -91, var15Lifetime1, param6);
                  } else {
                    TutorialAndRasterBlendSupport.blendHalfRgbSpan(var17Lifetime1, param0, (byte) -106, var16Lifetime1 + var15Lifetime1, param6);
                  }
                }
              }
              param2++;
              if (MeshViewport.field_a <= param2) {
                return;
              }
              var10 = var10 + var12;
              var9_int = var9_int + var11;
              var15Lifetime1 = var15Lifetime1 + SoftwareRasterizer.field_h;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_79_0 = var9;
          stackIn_79_1 = new StringBuilder().append("ca.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_80_2 = "null";
          } else {
            stackIn_80_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_79_0), ((StringBuilder) (Object) stackIn_79_1).append(stackIn_80_2).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    final ArchiveIndex loadIndex(byte param0) {
        RuntimeException decompiledCaughtException = null;
        byte[] var2 = null;
        RuntimeException var3 = null;
        int var4 = 0;
        byte[] var5 = null;
        byte[] var6 = null;
        byte[] var7 = null;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (null != this.field_c) {
          return this.field_c;
        }
        if (param0 < 39) {
          this.field_e = -112L;
        }
        if (this.field_o == null) {
          if (this.field_r.isPriorityQueueFull(20)) {
            return null;
          }
          this.field_o = (ArchiveRequest) ((Object) this.field_r.enqueueRequest(255, this.field_u, 102, true, (byte) 0));
        }
        if (this.field_o.field_j) {
          return null;
        }
        var7 = this.field_o.getData(125);
        var6 = var7;
        var5 = var6;
        var2 = var5;
        if (this.field_o instanceof DiskArchiveRequest) {
          try {
            if (var5 == null) {
              throw new RuntimeException();
            }
            this.field_c = new ArchiveIndex(var7, this.field_w, this.field_i);
            if (this.field_c.field_l != this.field_t) {
              throw new RuntimeException();
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = decompiledCaughtException;
            this.field_c = null;
            if (this.field_r.isPriorityQueueFull(20)) {
              this.field_o = null;
            } else {
              this.field_o = (ArchiveRequest) ((Object) this.field_r.enqueueRequest(255, this.field_u, 91, true, (byte) 0));
            }
            return null;
          }
        } else {
          try {
            if (var5 == null) {
              throw new RuntimeException();
            }
            this.field_c = new ArchiveIndex(var7, this.field_w, this.field_i);
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var3 = decompiledCaughtException;
            this.field_r.resetAfterValidationFailure(20);
            this.field_c = null;
            if (!this.field_r.isPriorityQueueFull(20)) {
              this.field_o = (ArchiveRequest) ((Object) this.field_r.enqueueRequest(255, this.field_u, 75, true, (byte) 0));
            } else {
              this.field_o = null;
            }
            return null;
          }
          if (null != this.field_p) {
            this.field_v.requestWrite(false, this.field_u, var7, this.field_p);
          }
        }
        this.field_o = null;
        if (this.field_g != null) {
          this.field_s = new byte[this.field_c.field_e];
        }
        return this.field_c;
    }

    final byte[] takeGroupData(int param0, int param1) {
        ArchiveRequest var3 = this.loadGroupRequest(2, 0, param1);
        if (var3 == null) {
          return null;
        }
        byte[] var4 = var3.getData(-81);
        var3.unlink(-19822);
        if (param0 >= -110) {
          return (byte[]) null;
        }
        return var4;
    }

    private final ArchiveRequest loadGroupRequest(int param0, int param1, int param2) {
        int stackIn_61_0 = 0;
        int stackIn_61_1 = 0;
        Object stackIn_91_0 = null;
        Throwable decompiledCaughtException = null;
        Object var4 = null;
        byte[] var5 = null;
        int var6_int = 0;
        Exception var6 = null;
        RuntimeException var6_ref = null;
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
        var10 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (param0 != 2) {
          this.field_w = 1;
        }
        var12 = (ArchiveRequest) (this.field_q.findByKey((byte) 119, (long)param2));
        var4 = var12;
        if (var12 != null &&
          param1 == 0 &&
          !var12.field_m &&
          var12.field_j) {
          var12.unlink(param0 - 19824);
          var4 = null;
        }
        if (var4 == null) {
          if (0 == param1) {
            if (this.field_g != null &&
              this.field_s[param2] != -1) {
              var4 = this.field_v.readNow(this.field_g, 1, param2);
            } else {
              if (this.field_r.isPriorityQueueFull(20)) {
                return null;
              }
              var4 = this.field_r.enqueueRequest(this.field_u, param2, 103, true, (byte) 2);
            }
          } else {
            if (param1 == 1) {
              if (this.field_g == null) {
                throw new RuntimeException();
              }
              var4 = this.field_v.requestRead(param2, this.field_g, (byte) -127);
            } else {
              if (2 != param1) {
                throw new RuntimeException();
              }
              if (null == this.field_g) {
                throw new RuntimeException();
              }
              if (this.field_s[param2] != -1) {
                throw new RuntimeException();
              }
              if (this.field_r.isPrefetchQueueFull(param0 + 18)) {
                return null;
              }
              var4 = this.field_r.enqueueRequest(this.field_u, param2, 82, false, (byte) 2);
            }
          }
          this.field_q.put((IntrusiveNode) (var4), (long)param2, (byte) -36);
        }
        if (((ArchiveRequest) (var4)).field_j) {
          return null;
        }
        var18 = ((ArchiveRequest) (var4)).getData(119);
        var13 = var18;
        var5 = var13;
        if (var4 instanceof DiskArchiveRequest) {
          try {
            if (var5 != null &&
              var18.length > 2) {
              HighscoreAndMeshSupport.field_f.reset();
              HighscoreAndMeshSupport.field_f.update(var5, 0, var18.length - 2);
              var6_int = (int)HighscoreAndMeshSupport.field_f.getValue();
              if (var6_int != this.field_c.field_j[param2]) {
                throw new RuntimeException();
              }
              if (null != this.field_c.field_n &&
                null != this.field_c.field_n[param2]) {
                var29 = this.field_c.field_n[param2];
                var30 = IntHashTable.whirlpoolDigest(-68, var5, -2 + var18.length, 0);
                var11 = 0;
                var9 = var11;
                while (var11 < 64) {
                  if (var29[var11] != var30[var11]) {
                    throw new RuntimeException();
                  }
                  var11++;
                }
              }
              var7 = (255 & var5[var18.length - 1]) + (65280 & var5[var18.length - 2] << 8);
              if (var7 != (65535 & this.field_c.field_p[param2])) {
                throw new RuntimeException();
              }
              if (this.field_s[param2] != 1) {
                if (0 == this.field_s[param2]) {
                }
                this.field_s[param2] = (byte) 1;
              }
              if (!((ArchiveRequest) (var4)).field_m) {
                ((ArchiveRequest) (var4)).unlink(-19822);
              }
              stackIn_91_0 = var4;
              return (ArchiveRequest) (stackIn_91_0);
            }
            throw new RuntimeException();
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (Exception) (Object) decompiledCaughtException;
            this.field_s[param2] = (byte)-1;
            ((ArchiveRequest) (var4)).unlink(-19822);
            if (((ArchiveRequest) (var4)).field_m) {
              if (this.field_r.isPriorityQueueFull(param0 + 18)) {
                return null;
              }
              var4 = this.field_r.enqueueRequest(this.field_u, param2, 83, true, (byte) 2);
              this.field_q.put((IntrusiveNode) (var4), (long)param2, (byte) -36);
            }
            return null;
          }
        }
        try {
          if (var5 != null &&
            var18.length > 2) {
            HighscoreAndMeshSupport.field_f.reset();
            HighscoreAndMeshSupport.field_f.update(var5, 0, -2 + var18.length);
            var6_int = (int)HighscoreAndMeshSupport.field_f.getValue();
            if (var6_int != this.field_c.field_j[param2]) {
              throw new RuntimeException();
            }
            if (null != this.field_c.field_n &&
              this.field_c.field_n[param2] != null) {
              var28 = this.field_c.field_n[param2];
              var27 = IntHashTable.whirlpoolDigest(param0 - 109, var5, -2 + var18.length, 0);
              for (var9 = 0; var9 < 64; var9++) {
                if (~var27[var9] != ~var28[var9]) {
                  throw new RuntimeException();
                }
              }
            }
            this.field_r.field_b = 0;
            this.field_r.field_a = 0;
          } else {
            throw new RuntimeException();
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref = (RuntimeException) (Object) decompiledCaughtException;
          this.field_r.resetAfterValidationFailure(20);
          ((ArchiveRequest) (var4)).unlink(-19822);
          if (((ArchiveRequest) (var4)).field_m &&
            !this.field_r.isPriorityQueueFull(param0 + 18)) {
            var4 = this.field_r.enqueueRequest(this.field_u, param2, param0 + 112, true, (byte) 2);
            this.field_q.put((IntrusiveNode) (var4), (long)param2, (byte) -36);
          }
          return null;
        }
        var5[var18.length - 2] = (byte)(this.field_c.field_p[param2] >>> 8);
        var5[-1 + var18.length] = (byte)this.field_c.field_p[param2];
        if (this.field_g != null) {
          this.field_v.requestWrite(false, param2, var18, this.field_g);
          stackIn_61_0 = ~this.field_s[param2];
          stackIn_61_1 = -2;
          if (stackIn_61_0 != stackIn_61_1) {
            this.field_s[param2] = (byte) 1;
          }
        }
        if (!((ArchiveRequest) (var4)).field_m) {
          ((ArchiveRequest) (var4)).unlink(-19822);
        }
        return (ArchiveRequest) (var4);
    }

    final void pollGroupPrefetches(int param0) {
        ArchiveRequest discarded$0 = null;
        ArchiveRequest discarded$1 = null;
        IntrusiveNode var2;
        int var3;
        int var4;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (null == this.field_h) {
          return;
        }
        if (param0 != -1) {
          return;
        }
        if (null == this.loadIndex((byte) 53)) {
          return;
        }
        var2 = this.field_j.beginBackward((byte) -117);
        while (var2 != null) {
          var3 = (int)var2.key;
          if (var3 >= 0) {
            if (this.field_c.field_e > var3) {
              if (this.field_c.field_m[var3] == 0) {
                var2.unlink(-19822);
              } else {
                if (this.field_s[var3] == 0) {
                  discarded$0 = this.loadGroupRequest(2, 1, var3);
                }
                if (-1 == this.field_s[var3]) {
                  discarded$1 = this.loadGroupRequest(2, 2, var3);
                }
                if (this.field_s[var3] == 1) {
                  var2.unlink(-19822);
                }
              }
            } else {
              var2.unlink(-19822);
            }
          } else {
            var2.unlink(-19822);
          }
          var2 = this.field_j.nextBackward((byte) 63);
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -1) {
          field_f = (Sprite) null;
        }
        field_n = null;
        field_f = null;
    }

    final int getGroupRequestProgressPercent(int param0, int param1) {
        ArchiveRequest discarded$0 = null;
        ArchiveRequest var3 = (ArchiveRequest) (this.field_q.findByKey((byte) 112, (long)param1));
        if (param0 >= -42) {
          discarded$0 = this.loadGroupRequest(85, 123, 107);
        }
        if (var3 == null) {
          return 0;
        }
        return var3.getProgressPercent(true);
    }

    final void prefetchAllGroups(int param0) {
        if (this.field_g == null) {
          return;
        }
        if (param0 != -1) {
          this.getGroupRequestProgressPercent(-68, -82);
        }
        this.field_m = true;
        if (null == this.field_h) {
          this.field_h = new IntrusiveDeque();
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
        this.field_q = new IntrusiveNodeHashTable(16);
        this.field_l = 0;
        this.field_j = new IntrusiveDeque();
        this.field_e = 0L;
        try {
          this.field_g = param1;
          this.field_u = param0;
          if (this.field_g == null) {
            this.field_d = false;
          } else {
            this.field_d = true;
            this.field_h = new IntrusiveDeque();
          }
          stackIn_7_1 = (param8);
          this.field_k = stackIn_7_1;
          this.field_t = param7;
          this.field_r = param3;
          this.field_v = param4;
          this.field_w = param5;
          this.field_i = param6;
          this.field_p = param2;
          if (null != this.field_p) {
            this.field_o = (ArchiveRequest) ((Object) this.field_v.readNow(this.field_p, 1, this.field_u));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_12_0 = var10;
          stackIn_12_1 = new StringBuilder().append("ca.<init>(").append(param0).append(',');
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
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    static {
        field_n = "Play the game without logging in just yet";
        field_f = new Sprite(270, 70);
    }
}
