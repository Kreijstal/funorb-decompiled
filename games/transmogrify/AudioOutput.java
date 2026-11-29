/*
 * Decompiled by CFR-JS 0.4.0.
 */
class AudioOutput {
    static boolean field_g;
    int[] field_i;
    private PcmStream field_j;
    private static PcmOutputWorker field_b;
    private int field_d;
    private long field_n;
    private static int field_a;
    private boolean field_m;
    static int field_p;
    private int field_s;
    private PcmStream[] field_t;
    private int field_q;
    private long field_f;
    private int field_u;
    private boolean field_l;
    private PcmStream[] field_h;
    private int field_r;
    private int field_c;
    private int field_e;
    private long field_k;
    private int field_o;

    final synchronized void flushAndMarkDrainCheck() {
        try {
          this.field_l = true;
          try {
            this.flushDevice();
          } catch (Exception exception) {
            this.closeDevice();
            this.field_k = ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0) + 2000L;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    void openDevice(int param0) throws Exception {
    }

    private final void enqueueByPriority(PcmStream param0, int param1) {
        int var3 = param1 >> 5;
        PcmStream var4 = this.field_t[var3];
        if (var4 == null) {
          this.field_h[var3] = param0;
        } else {
          var4.field_i = param0;
        }
        this.field_t[var3] = param0;
        param0.field_j = param1;
    }

    void initializeDevice(java.awt.Component param0) throws Exception {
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
          if (field_p == 0) {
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
              if (!field_g) {
                stackIn_11_2 = 1;
              } else {
                stackIn_11_2 = 2;
              }
              ((AudioOutput) ((Object) stackIn_10_0)).field_i = new int[stackIn_10_1 * stackIn_11_2];
              ((AudioOutput) ((Object) var4)).field_c = param3;
              ((AudioOutput) ((Object) var4)).initializeDevice(param1);
              ((AudioOutput) ((Object) var4)).field_r = (param3 & -1024) + 1024;
              if (((AudioOutput) ((Object) var4)).field_r > 16384) {
                ((AudioOutput) ((Object) var4)).field_r = 16384;
              }
              ((AudioOutput) ((Object) var4)).openDevice(((AudioOutput) ((Object) var4)).field_r);
              if (field_a > 0 &&
                field_b == null) {
                field_b = new PcmOutputWorker();
                field_b.field_b = param0;
                param0.requestThreadStart((Runnable) ((Object) field_b), field_a, 65535);
              }
              if (field_b != null) {
                if (field_b.field_f[param2] != null) {
                  throw new IllegalArgumentException();
                }
                field_b.field_f[param2] = (AudioOutput) ((Object) var5);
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

    void closeDevice() {
    }

    private final void skipFrames(int param0) {
        this.field_e = this.field_e - param0;
        if (this.field_e < 0) {
          this.field_e = 0;
        }
        if (this.field_j != null) {
          this.field_j.skipFrames(param0);
          return;
        }
    }

    int getQueuedFrames() throws Exception {
        return this.field_r;
    }

    final synchronized void serviceOutput() {
        try {
          Throwable decompiledCaughtException = null;
          long var1 = 0L;
          Exception var3 = null;
          int var3_int = 0;
          int var4 = 0;
          if (this.field_m) {
            return;
          }
          var1 = ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0);
          try {
            if (var1 > this.field_n + 6000L) {
              this.field_n = var1 - 6000L;
            }
            while (var1 > this.field_n + 5000L) {
              this.skipFrames(256);
              this.field_n = this.field_n + (long)(256000 / field_p);
              var1 = ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0);
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
            this.field_n = var1;
          }
          if (this.field_i == null) {
            return;
          }
          try {
            if (this.field_k != 0L) {
              if (var1 < this.field_k) {
                return;
              }
              this.openDevice(this.field_r);
              this.field_k = 0L;
              this.field_l = true;
            }
            var3_int = this.getQueuedFrames();
            if (this.field_o - var3_int > this.field_q) {
              this.field_q = this.field_o - var3_int;
            }
            var4 = this.field_c + this.field_s;
            if (var4 + 256 > 16384) {
              var4 = 16128;
            }
            if (var4 + 256 > this.field_r) {
              this.field_r = this.field_r + 1024;
              if (this.field_r > 16384) {
                this.field_r = 16384;
              }
              this.closeDevice();
              this.openDevice(this.field_r);
              var3_int = 0;
              this.field_l = true;
              if (var4 + 256 > this.field_r) {
                var4 = this.field_r - 256;
                this.field_s = var4 - this.field_c;
              }
            }
            while (var3_int < var4) {
              this.mixBlock(this.field_i, 256);
              this.writeMixBlock();
              var3_int += 256;
            }
            if (var1 > this.field_f) {
              if (this.field_l) {
                this.field_l = false;
              } else {
                if (this.field_q == 0 &&
                  this.field_u == 0) {
                  this.closeDevice();
                  this.field_k = var1 + 2000L;
                  return;
                }
                this.field_s = Math.min(this.field_u, this.field_q);
                this.field_u = this.field_q;
              }
              this.field_q = 0;
              this.field_f = var1 + 2000L;
            }
            this.field_o = var3_int;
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

    final synchronized void setRootStream(PcmStream param0) {
        this.field_j = param0;
    }

    void flushDevice() throws Exception {
    }

    final static void configureAudio(int param0, boolean param1, int param2) {
        if (param0 < 8000 ||
          param0 > 48000) {
          throw new IllegalArgumentException();
        }
        field_p = param0;
        field_g = param1 ? true : false;
        field_a = param2;
    }

    void writeMixBlock() throws Exception {
    }

    private final static void resetStreamScheduling(PcmStream param0) {
        param0.field_h = false;
        if (param0.field_g != null) {
          param0.field_g.field_g = 0;
        }
        PcmStream var1 = param0.firstChildStream();
        while (var1 != null) {
          AudioOutput.resetStreamScheduling(var1);
          var1 = param0.nextChildStream();
        }
    }

    public static void clearStaticReferences() {
        field_b = null;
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
        if (field_g) {
          var3 = var3 << 1;
        }
        ArrayBlockSupport.clearInts(param0, 0, var3);
        this.field_e = this.field_e - param1;
        if (this.field_j != null &&
          this.field_e <= 0) {
          this.field_e = this.field_e + (field_p >> 4);
          AudioOutput.resetStreamScheduling(this.field_j);
          this.enqueueByPriority(this.field_j, this.field_j.getSchedulingPriority());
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
                  var11 = this.field_h[var7_int];
                  var14 = var11;
                  var14Lifetime1 = var11;
                  while (var11 != null) {
                    var12 = var11.field_g;
                    if (var12 != null &&
                      var12.field_g > var8_int) {
                      var5 = var5 | 1 << var7_int;
                      var10 = var11;
                      var11 = var11.field_i;
                      continue;
                    }
                    var11.field_h = true;
                    var13 = var11.getSchedulingCost();
                    var4 = var4 + var13;
                    if (var12 != null) {
                      var12.field_g = var12.field_g + var13;
                    }
                    if (var4 >= this.field_d) {
                      break scanLoop1;
                    }
                    var14Lifetime2 = var11.firstChildStream();
                    if (var14Lifetime2 != null) {
                      var15_int = var11.field_j;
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
                      this.field_h[var7_int] = var15;
                    }
                    if (var15 == null) {
                      this.field_t[var7_int] = (PcmStream) (var10);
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
            var7 = this.field_h[var6Lifetime1];
            var8 = this.field_h;
            var9Lifetime1 = var6Lifetime1;
            this.field_t[var6Lifetime1] = null;
            var8[var9Lifetime1] = null;
            while (var7 != null) {
              var10Lifetime1 = ((PcmStream) (var7)).field_i;
              ((PcmStream) (var7)).field_i = null;
              var7 = var10Lifetime1;
            }
          }
        }
        if (this.field_e < 0) {
          this.field_e = 0;
        }
        if (this.field_j != null) {
          this.field_j.mixInto(param0, 0, param1);
        }
        this.field_n = ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0);
    }

    final synchronized void dispose() {
        int var2 = 0;
        int var1;
        if (field_b != null) {
          var1 = 1;
          for (var2 = 0; var2 < 2; var2++) {
            if (field_b.field_f[var2] == this) {
              field_b.field_f[var2] = null;
            }
            if (field_b.field_f[var2] != null) {
              var1 = 0;
            }
          }
          if (var1 != 0) {
            field_b.field_a = true;
            while (field_b.field_d) {
              NineSliceSpriteRenderer.sleepMillis(50L, -122);
            }
            field_b = null;
          }
        }
        this.closeDevice();
        this.field_i = null;
        this.field_m = true;
    }

    AudioOutput() {
        this.field_d = 32;
        this.field_m = false;
        this.field_n = ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0);
        this.field_t = new PcmStream[8];
        this.field_u = 0;
        this.field_h = new PcmStream[8];
        this.field_l = true;
        this.field_q = 0;
        this.field_e = 0;
        this.field_f = 0L;
        this.field_k = 0L;
        this.field_o = 0;
    }
}
