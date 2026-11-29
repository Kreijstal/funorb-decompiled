/*
 * Decompiled by CFR-JS 0.4.0.
 */
class AudioOutput {
    static boolean field_h;
    private PcmStream field_o;
    int[] field_i;
    private int field_c;
    private boolean field_u;
    private long field_t;
    private static PcmOutputWorker field_n;
    private static int field_k;
    static int field_a;
    private boolean field_b;
    private int field_q;
    private int field_g;
    private int field_j;
    private int field_m;
    private long field_r;
    private int field_s;
    private int field_f;
    private PcmStream[] field_d;
    private long field_p;
    private int field_l;
    private PcmStream[] field_e;

    final synchronized void serviceOutput() {
        try {
          Throwable decompiledCaughtException = null;
          long var1 = 0L;
          Exception var3 = null;
          int var3_int = 0;
          int var4 = 0;
          if (this.field_u) {
            return;
          }
          var1 = CorrectedClock.correctedCurrentTimeMillis((byte) -51);
          try {
            if (var1 > this.field_t + 6000L) {
              this.field_t = var1 - 6000L;
            }
            while (var1 > this.field_t + 5000L) {
              this.skipFrames(256);
              this.field_t = this.field_t + (long)(256000 / field_a);
              var1 = CorrectedClock.correctedCurrentTimeMillis((byte) -98);
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
            this.field_t = var1;
          }
          if (this.field_i == null) {
            return;
          }
          try {
            if (this.field_r != 0L) {
              if (var1 < this.field_r) {
                return;
              }
              this.openDevice(this.field_l);
              this.field_r = 0L;
              this.field_b = true;
            }
            var3_int = this.getQueuedFrames();
            if (this.field_g - var3_int > this.field_s) {
              this.field_s = this.field_g - var3_int;
            }
            var4 = this.field_f + this.field_q;
            if (var4 + 256 > 16384) {
              var4 = 16128;
            }
            if (var4 + 256 > this.field_l) {
              this.field_l = this.field_l + 1024;
              if (this.field_l > 16384) {
                this.field_l = 16384;
              }
              this.closeDevice();
              this.openDevice(this.field_l);
              var3_int = 0;
              this.field_b = true;
              if (var4 + 256 > this.field_l) {
                var4 = this.field_l - 256;
                this.field_q = var4 - this.field_f;
              }
            }
            while (var3_int < var4) {
              this.mixBlock(this.field_i, 256);
              this.writeMixBlock();
              var3_int += 256;
            }
            if (var1 > this.field_p) {
              if (this.field_b) {
                this.field_b = false;
              } else {
                if (this.field_s == 0 &&
                  this.field_j == 0) {
                  this.closeDevice();
                  this.field_r = var1 + 2000L;
                  return;
                }
                this.field_q = Math.min(this.field_j, this.field_s);
                this.field_j = this.field_s;
              }
              this.field_s = 0;
              this.field_p = var1 + 2000L;
            }
            this.field_g = var3_int;
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var3 = (Exception) (Object) decompiledCaughtException;
            this.closeDevice();
            this.field_r = var1 + 2000L;
          }
          return;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    void openDevice(int param0) throws Exception {
    }

    void closeDevice() {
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
          if (field_a == 0) {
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
              if (!field_h) {
                stackIn_11_2 = 1;
              } else {
                stackIn_11_2 = 2;
              }
              ((AudioOutput) ((Object) stackIn_10_0)).field_i = new int[stackIn_10_1 * stackIn_11_2];
              ((AudioOutput) ((Object) var4)).field_f = param3;
              ((AudioOutput) ((Object) var4)).initializeDevice(param1);
              ((AudioOutput) ((Object) var4)).field_l = (param3 & -1024) + 1024;
              if (((AudioOutput) ((Object) var4)).field_l > 16384) {
                ((AudioOutput) ((Object) var4)).field_l = 16384;
              }
              ((AudioOutput) ((Object) var4)).openDevice(((AudioOutput) ((Object) var4)).field_l);
              if (field_k > 0 &&
                field_n == null) {
                field_n = new PcmOutputWorker();
                field_n.field_f = param0;
                param0.requestThreadStart(4532, (Runnable) ((Object) field_n), field_k);
              }
              if (field_n != null) {
                if (field_n.field_c[param2] != null) {
                  throw new IllegalArgumentException();
                }
                field_n.field_c[param2] = (AudioOutput) ((Object) var5);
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

    private final void enqueueByPriority(PcmStream param0, int param1) {
        int var3 = param1 >> 5;
        PcmStream var4 = this.field_e[var3];
        if (var4 == null) {
          this.field_d[var3] = param0;
        } else {
          var4.field_l = param0;
        }
        this.field_e[var3] = param0;
        param0.field_k = param1;
    }

    int getQueuedFrames() throws Exception {
        return this.field_l;
    }

    public static void clearStaticReferences() {
        field_n = null;
    }

    final static void configureAudio(int param0, boolean param1, int param2) {
        if (param0 < 8000 ||
          param0 > 48000) {
          throw new IllegalArgumentException();
        }
        field_a = param0;
        field_h = param1 ? true : false;
        field_k = param2;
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
        if (field_h) {
          var3 = var3 << 1;
        }
        ArrayBlockSupport.clearInts(param0, 0, var3);
        this.field_m = this.field_m - param1;
        if (this.field_o != null &&
          this.field_m <= 0) {
          this.field_m = this.field_m + (field_a >> 4);
          AudioOutput.resetStreamScheduling(this.field_o);
          this.enqueueByPriority(this.field_o, this.field_o.getSchedulingPriority());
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
                  var11 = this.field_d[var7_int];
                  var14 = var11;
                  var14Lifetime1 = var11;
                  while (var11 != null) {
                    var12 = var11.field_i;
                    if (var12 != null &&
                      var12.field_i > var8_int) {
                      var5 = var5 | 1 << var7_int;
                      var10 = var11;
                      var11 = var11.field_l;
                      continue;
                    }
                    var11.field_j = true;
                    var13 = var11.getSchedulingCost();
                    var4 = var4 + var13;
                    if (var12 != null) {
                      var12.field_i = var12.field_i + var13;
                    }
                    if (var4 >= this.field_c) {
                      break scanLoop1;
                    }
                    var14Lifetime2 = var11.firstChildStream();
                    if (var14Lifetime2 != null) {
                      var15_int = var11.field_k;
                      while (var14Lifetime2 != null) {
                        this.enqueueByPriority(var14Lifetime2, var15_int * var14Lifetime2.getSchedulingPriority() >> 8);
                        var14Lifetime2 = var11.nextChildStream();
                      }
                    }
                    var15 = var11.field_l;
                    var11.field_l = null;
                    if (var10 != null) {
                      ((PcmStream) (var10)).field_l = var15;
                    } else {
                      this.field_d[var7_int] = var15;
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
            var7 = this.field_d[var6Lifetime1];
            var8 = this.field_d;
            var9Lifetime1 = var6Lifetime1;
            this.field_e[var6Lifetime1] = null;
            var8[var9Lifetime1] = null;
            while (var7 != null) {
              var10Lifetime1 = ((PcmStream) (var7)).field_l;
              ((PcmStream) (var7)).field_l = null;
              var7 = var10Lifetime1;
            }
          }
        }
        if (this.field_m < 0) {
          this.field_m = 0;
        }
        if (this.field_o != null) {
          this.field_o.mixInto(param0, 0, param1);
        }
        this.field_t = CorrectedClock.correctedCurrentTimeMillis((byte) -103);
    }

    final synchronized void dispose() {
        int var2 = 0;
        int var1;
        if (field_n != null) {
          var1 = 1;
          for (var2 = 0; var2 < 2; var2++) {
            if (field_n.field_c[var2] == this) {
              field_n.field_c[var2] = null;
            }
            if (field_n.field_c[var2] != null) {
              var1 = 0;
            }
          }
          if (var1 != 0) {
            field_n.field_g = true;
            while (field_n.field_h) {
              PendingControlRequest.sleepMillis(50L, 73);
            }
            field_n = null;
          }
        }
        this.closeDevice();
        this.field_i = null;
        this.field_u = true;
    }

    void initializeDevice(java.awt.Component param0) throws Exception {
    }

    private final static void resetStreamScheduling(PcmStream param0) {
        param0.field_j = false;
        if (param0.field_i != null) {
          param0.field_i.field_i = 0;
        }
        PcmStream var1 = param0.firstChildStream();
        while (var1 != null) {
          AudioOutput.resetStreamScheduling(var1);
          var1 = param0.nextChildStream();
        }
    }

    final synchronized void setRootStream(PcmStream param0) {
        this.field_o = param0;
    }

    void flushDevice() throws Exception {
    }

    void writeMixBlock() throws Exception {
    }

    private final void skipFrames(int param0) {
        this.field_m = this.field_m - param0;
        if (this.field_m < 0) {
          this.field_m = 0;
        }
        if (this.field_o != null) {
          this.field_o.skipFrames(param0);
          return;
        }
    }

    final synchronized void flushAndMarkDrainCheck() {
        try {
          this.field_b = true;
          try {
            this.flushDevice();
          } catch (Exception exception) {
            this.closeDevice();
            this.field_r = CorrectedClock.correctedCurrentTimeMillis((byte) -23) + 2000L;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    AudioOutput() {
        this.field_c = 32;
        this.field_u = false;
        this.field_t = CorrectedClock.correctedCurrentTimeMillis((byte) -104);
        this.field_j = 0;
        this.field_m = 0;
        this.field_g = 0;
        this.field_r = 0L;
        this.field_d = new PcmStream[8];
        this.field_b = true;
        this.field_s = 0;
        this.field_e = new PcmStream[8];
        this.field_p = 0L;
    }
}
