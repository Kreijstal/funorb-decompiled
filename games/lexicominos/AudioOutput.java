/*
 * Decompiled by CFR-JS 0.4.0.
 */
class AudioOutput {
    int[] field_s;
    static boolean field_j;
    private int field_u;
    private static int field_l;
    private long field_i;
    private boolean field_c;
    private static PcmOutputWorker field_t;
    static int field_r;
    private PcmStream field_q;
    private int field_m;
    private int field_p;
    private PcmStream[] field_g;
    private PcmStream[] field_e;
    private int field_d;
    private boolean field_n;
    private long field_o;
    private int field_a;
    private int field_h;
    private int field_f;
    private int field_b;
    private long field_k;

    final synchronized void setRootStream(PcmStream param0) {
        this.field_q = param0;
    }

    final synchronized void serviceOutput() {
        try {
          Throwable decompiledCaughtException = null;
          long var1 = 0L;
          Exception var3 = null;
          int var3_int = 0;
          int var4 = 0;
          if (this.field_c) {
            return;
          }
          var1 = ClientTimingSupport.correctedCurrentTimeMillis(0);
          try {
            if (var1 > this.field_i + 6000L) {
              this.field_i = var1 - 6000L;
            }
            while (var1 > this.field_i + 5000L) {
              this.skipFrames(256);
              this.field_i = this.field_i + (long)(256000 / field_r);
              var1 = ClientTimingSupport.correctedCurrentTimeMillis(0);
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
            this.field_i = var1;
          }
          if (this.field_s == null) {
            return;
          }
          try {
            if (this.field_k != 0L) {
              if (var1 < this.field_k) {
                return;
              }
              this.openDevice(this.field_f);
              this.field_k = 0L;
              this.field_n = true;
            }
            var3_int = this.getQueuedFrames();
            if (this.field_p - var3_int > this.field_d) {
              this.field_d = this.field_p - var3_int;
            }
            var4 = this.field_m + this.field_b;
            if (var4 + 256 > 16384) {
              var4 = 16128;
            }
            if (var4 + 256 > this.field_f) {
              this.field_f = this.field_f + 1024;
              if (this.field_f > 16384) {
                this.field_f = 16384;
              }
              this.closeDevice();
              this.openDevice(this.field_f);
              var3_int = 0;
              this.field_n = true;
              if (var4 + 256 > this.field_f) {
                var4 = this.field_f - 256;
                this.field_b = var4 - this.field_m;
              }
            }
            while (var3_int < var4) {
              this.mixBlock(this.field_s, 256);
              this.writeMixBlock();
              var3_int += 256;
            }
            if (var1 > this.field_o) {
              if (this.field_n) {
                this.field_n = false;
              } else {
                if (this.field_d == 0 &&
                  this.field_a == 0) {
                  this.closeDevice();
                  this.field_k = var1 + 2000L;
                  return;
                }
                this.field_b = Math.min(this.field_a, this.field_d);
                this.field_a = this.field_d;
              }
              this.field_d = 0;
              this.field_o = var1 + 2000L;
            }
            this.field_p = var3_int;
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var3 = (Exception) (Object) decompiledCaughtException;
            this.closeDevice();
            this.field_k = var1 + 2000L;
          }
          return;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    void closeDevice() {
    }

    void writeMixBlock() throws Exception {
    }

    final static void configureAudio(int param0, boolean param1, int param2) {
        if (param0 < 8000 ||
          param0 > 48000) {
          throw new IllegalArgumentException();
        }
        field_r = param0;
        field_j = param1 ? true : false;
        field_l = param2;
    }

    void openDevice(int param0) throws Exception {
    }

    int getQueuedFrames() throws Exception {
        return this.field_f;
    }

    final static AudioOutput createOutput(PlatformTaskDispatcher param0, java.awt.Component param1, int param2, int param3) {
        try {
          JavaSoundAudioOutput var4 = null;
          Throwable var4_ref = null;
          JavaSoundAudioOutput var5 = null;
          JavaSoundAudioOutput stackIn_10_0 = null;
          int stackIn_10_1 = 0;
          int stackIn_11_2 = 0;
          JavaSoundAudioOutput stackIn_21_0 = null;
          Throwable decompiledCaughtException = null;
          if (field_r == 0) {
            throw new IllegalStateException();
          }
          if (param2 >= 0 &&
            param2 < 2) {
            if (param3 < 256) {
              param3 = 256;
            }
            try {
              var5 = new JavaSoundAudioOutput();
              var4 = var5;
              stackIn_10_0 = var4;
              stackIn_10_1 = 256;
              if (!field_j) {
                stackIn_11_2 = 1;
              } else {
                stackIn_11_2 = 2;
              }
              ((AudioOutput) ((Object) stackIn_10_0)).field_s = new int[stackIn_10_1 * stackIn_11_2];
              ((AudioOutput) ((Object) var4)).field_m = param3;
              ((AudioOutput) ((Object) var4)).initializeDevice(param1);
              ((AudioOutput) ((Object) var4)).field_f = (param3 & -1024) + 1024;
              if (((AudioOutput) ((Object) var4)).field_f > 16384) {
                ((AudioOutput) ((Object) var4)).field_f = 16384;
              }
              ((AudioOutput) ((Object) var4)).openDevice(((AudioOutput) ((Object) var4)).field_f);
              if (field_l > 0 &&
                field_t == null) {
                field_t = new PcmOutputWorker();
                field_t.field_b = param0;
                param0.requestThreadStart((Runnable) ((Object) field_t), false, field_l);
              }
              if (field_t != null) {
                if (field_t.field_f[param2] != null) {
                  throw new IllegalArgumentException();
                }
                field_t.field_f[param2] = (AudioOutput) ((Object) var5);
              }
              stackIn_21_0 = var4;
              return (AudioOutput) ((Object) stackIn_21_0);
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4_ref = decompiledCaughtException;
              return new AudioOutput();
            }
          }
          throw new IllegalArgumentException();
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void skipFrames(int param0) {
        this.field_h = this.field_h - param0;
        if (this.field_h < 0) {
          this.field_h = 0;
        }
        if (this.field_q != null) {
          this.field_q.skipFrames(param0);
          return;
        }
    }

    void initializeDevice(java.awt.Component param0) throws Exception {
    }

    private final void mixBlock(int[] param0, int param1) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7_int;
        Object var7;
        int var8_int;
        PcmStream[] var8;
        int var9;
        Object var10;
        PcmStream var11;
        AbstractAudioSample var12;
        int var13;
        PcmStream var14;
        int var15_int;
        PcmStream var15;
        int var6Lifetime1;
        int var9Lifetime1;
        Object var10Lifetime1;
        PcmStream var14Lifetime1;
        PcmStream var14Lifetime2;
        var3 = param1;
        if (field_j) {
          var3 = var3 << 1;
        }
        ArrayBlockSupport.clearInts(param0, 0, var3);
        this.field_h = this.field_h - param1;
        if (this.field_q != null &&
          this.field_h <= 0) {
          this.field_h = this.field_h + (field_r >> 4);
          AudioOutput.resetStreamScheduling(this.field_q);
          this.enqueueByPriority(this.field_q, this.field_q.getSchedulingPriority());
          var4 = 0;
          var5 = 255;
          var6 = 7;
          scanLoop1: while (true) {
            if (var5 != 0) {
              if (var6 >= 0) {
                var7_int = var6;
                var8_int = 0;
              } else {
                var7_int = var6 & 3;
                var8_int = -(var6 >> 2);
              }
              var9 = var5 >>> var7_int & 286331153;
              while (var9 != 0) {
                if ((var9 & 1) != 0) {
                  var5 = var5 & ~(1 << var7_int);
                  var10 = null;
                  var11 = this.field_g[var7_int];
                  var14 = var11;
                  var14Lifetime1 = var11;
                  while (var11 != null) {
                    var12 = var11.field_k;
                    if (var12 != null &&
                      var12.field_h > var8_int) {
                      var5 = var5 | 1 << var7_int;
                      var10 = var11;
                      var11 = var11.field_i;
                      continue;
                    }
                    var11.field_j = true;
                    var13 = var11.getSchedulingCost();
                    var4 = var4 + var13;
                    if (var12 != null) {
                      var12.field_h = var12.field_h + var13;
                    }
                    if (var4 >= this.field_u) {
                      break scanLoop1;
                    }
                    var14Lifetime2 = var11.firstChildStream();
                    if (var14Lifetime2 != null) {
                      var15_int = var11.field_h;
                      while (var14Lifetime2 != null) {
                        this.enqueueByPriority(var14Lifetime2, var15_int * var14Lifetime2.getSchedulingPriority() >> 8);
                        var14Lifetime2 = var11.nextChildStream();
                      }
                    }
                    var15 = var11.field_i;
                    var11.field_i = null;
                    if (var10 != null) {
                      ((PcmStream) (var10)).field_i = var15;
                    } else {
                      this.field_g[var7_int] = var15;
                    }
                    if (var15 == null) {
                      this.field_e[var7_int] = (PcmStream) (var10);
                    }
                    var11 = var15;
                  }
                }
                var7_int += 4;
                var8_int++;
                var9 = var9 >>> 4;
              }
              var6--;
              continue;
            }
            break;
          }
          for (var6Lifetime1 = 0; var6Lifetime1 < 8; var6Lifetime1++) {
            var7 = this.field_g[var6Lifetime1];
            var8 = this.field_g;
            var9Lifetime1 = var6Lifetime1;
            this.field_e[var6Lifetime1] = null;
            var8[var9Lifetime1] = null;
            while (var7 != null) {
              var10Lifetime1 = ((PcmStream) (var7)).field_i;
              ((PcmStream) (var7)).field_i = null;
              var7 = var10Lifetime1;
            }
          }
        }
        if (this.field_h < 0) {
          this.field_h = 0;
        }
        if (this.field_q != null) {
          this.field_q.mixInto(param0, 0, param1);
        }
        this.field_i = ClientTimingSupport.correctedCurrentTimeMillis(0);
    }

    private final void enqueueByPriority(PcmStream param0, int param1) {
        int var3 = param1 >> 5;
        PcmStream var4 = this.field_e[var3];
        if (var4 == null) {
          this.field_g[var3] = param0;
        } else {
          var4.field_i = param0;
        }
        this.field_e[var3] = param0;
        param0.field_h = param1;
    }

    private final static void resetStreamScheduling(PcmStream param0) {
        param0.field_j = false;
        if (param0.field_k != null) {
          param0.field_k.field_h = 0;
        }
        PcmStream var1 = param0.firstChildStream();
        while (var1 != null) {
          AudioOutput.resetStreamScheduling(var1);
          var1 = param0.nextChildStream();
        }
    }

    public static void clearStaticReferences() {
        field_t = null;
    }

    final synchronized void dispose() {
        int var2 = 0;
        int var1;
        if (field_t != null) {
          var1 = 1;
          for (var2 = 0; var2 < 2; var2++) {
            if (field_t.field_f[var2] == this) {
              field_t.field_f[var2] = null;
            }
            if (field_t.field_f[var2] != null) {
              var1 = 0;
            }
          }
          if (var1 != 0) {
            field_t.field_d = true;
            while (field_t.field_c) {
              BufferedSocket.sleepMillis(0, 50L);
            }
            field_t = null;
          }
        }
        this.closeDevice();
        this.field_s = null;
        this.field_c = true;
    }

    AudioOutput() {
        this.field_u = 32;
        this.field_c = false;
        this.field_i = ClientTimingSupport.correctedCurrentTimeMillis(0);
        this.field_p = 0;
        this.field_d = 0;
        this.field_o = 0L;
        this.field_h = 0;
        this.field_e = new PcmStream[8];
        this.field_g = new PcmStream[8];
        this.field_n = true;
        this.field_k = 0L;
        this.field_a = 0;
    }
}
