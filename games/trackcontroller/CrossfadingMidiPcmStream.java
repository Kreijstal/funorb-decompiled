/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CrossfadingMidiPcmStream extends PcmStream {
    private int field_t;
    private int[] field_s;
    private boolean field_q;
    private MidiFile field_y;
    static GameServiceMode field_C;
    private MidiPlayer field_A;
    private MidiPlayer field_w;
    private int field_m;
    private MidiPlayer field_r;
    private int field_v;
    private int field_u;
    static int[] field_z;
    private MidiFile field_o;
    private boolean field_D;
    private int[] field_B;
    static QuickChatParameterType field_n;
    private MidiFile field_x;
    static int field_p;

    private final void configurePlaybackGainAndTiming(int param0, int param1, MidiPlayer param2, int param3) {
        try {
          param2.setChannelGain(param0, (byte) -116, param1);
          param2.setMidiTimeScale(0, param3);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "qe.G(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final PcmStream firstChildStream() {
        return null;
    }

    final synchronized int getSchedulingCost() {
        return 2;
    }

    final synchronized void setMasterVolume(int param0, int param1) {
        this.field_u = param0;
        if (param1 > -45) {
          int[] var4 = (int[]) null;
          this.mix((int[]) null, -45, 18);
        }
    }

    final void mix(int[] param0, int param1, int param2) {
        int localTemp$0 = 0;
        int localTemp$1 = 0;
        int var10 = 0;
        int stackIn_33_0 = 0;
        int stackIn_46_0 = 0;
        int stackIn_60_0 = 0;
        RuntimeException stackIn_66_0 = null;
        StringBuilder stackIn_66_1 = null;
        String stackIn_67_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        int var7Lifetime1;
        int var8Lifetime1;
        var11 = TrackController.field_F ? 1 : 0;
        try {
          if (this.field_u <= 0) {
            this.skip(param2);
            return;
          }
          if (this.field_q) {
            if (this.field_v > 0 &&
              !this.field_w.isMidiReady((byte) -96)) {
              this.field_q = false;
              this.field_v = -this.field_v;
              this.field_x = null;
            } else {
              if (this.field_v < 0 &&
                !this.field_r.isMidiReady((byte) -58)) {
                this.field_v = -this.field_v;
                this.field_q = false;
                this.field_y = null;
              }
            }
          }
          var4_int = this.field_u * (this.field_m >> 12) / 256;
          var5 = -var4_int + this.field_u;
          if (0 != this.field_v) {
            this.field_m = this.field_m + this.field_v * param2;
            if (this.field_m >= 1048576) {
              this.field_m = 1048576;
              if (!this.field_q) {
                this.field_v = 0;
                if (!this.field_D) {
                  if (this.field_y != null) {
                    this.field_r.stopPlayback(11795);
                  }
                  this.field_y = null;
                }
              }
            } else {
              if (this.field_m <= 0) {
                this.field_m = 0;
                if (!this.field_q) {
                  this.field_v = 0;
                  if (!this.field_D) {
                    if (null != this.field_x) {
                      this.field_w.stopPlayback(11795);
                    }
                    this.field_x = null;
                  }
                }
              }
            }
          }
          if (!AudioOutput.field_k) {
            stackIn_33_0 = param2;
          } else {
            stackIn_33_0 = param2 << 1;
          }
          var6 = stackIn_33_0;
          if (this.field_t < 256 && (null != this.field_x ||
            this.field_y != null)) {
            if (var4_int == 256) {
              this.field_w.mix(param0, param1, param2);
            } else {
              if (var5 != 256) {
                if (this.field_B != null &&
                  this.field_B.length >= var6) {
                  ArrayBlockSupport.clearInts(this.field_B, 0, var6);
                  ArrayBlockSupport.clearInts(this.field_s, 0, var6);
                } else {
                  this.field_s = new int[var6];
                  this.field_B = new int[var6];
                }
                this.field_w.mix(this.field_B, 0, param2);
                this.field_r.mix(this.field_s, 0, param2);
                if (!AudioOutput.field_k) {
                  stackIn_46_0 = param1;
                } else {
                  localTemp$0 = param1 << 1;
                  param1 = localTemp$0;
                  stackIn_46_0 = localTemp$0;
                }
                var7 = stackIn_46_0;
                for (var8 = 0; var6 > var8; var8++) {
                  param0[var7 + var8] = param0[var7 + var8] + (this.field_B[var8] * var4_int + this.field_s[var8] * var5 >> 8);
                }
              } else {
                this.field_r.mix(param0, param1, param2);
              }
            }
          }
          if (null != this.field_o &&
            0 != this.field_t) {
            if (this.field_B != null &&
              var6 <= this.field_B.length) {
              ArrayBlockSupport.clearInts(this.field_B, 0, var6);
            } else {
              this.field_s = new int[var6];
              this.field_B = new int[var6];
            }
            this.field_A.mix(this.field_B, 0, param2);
            if (!AudioOutput.field_k) {
              stackIn_60_0 = param1;
            } else {
              localTemp$1 = param1 << 1;
              param1 = localTemp$1;
              stackIn_60_0 = localTemp$1;
            }
            var7Lifetime1 = stackIn_60_0;
            var8Lifetime1 = this.field_t * this.field_u / 256;
            var9 = this.field_u - var8Lifetime1;
            for (var10 = 0; var6 > var10; var10++) {
              param0[var10 + var7Lifetime1] = var9 * param0[var10 + var7Lifetime1] + this.field_B[var10] * var8Lifetime1 >> 8;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_66_0 = var4;
          stackIn_66_1 = new StringBuilder().append("qe.HA(");
          if (param0 == null) {
            stackIn_67_2 = "null";
          } else {
            stackIn_67_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_66_0), ((StringBuilder) (Object) stackIn_66_1).append(stackIn_67_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final synchronized void skip(int param0) {
        int var3;
        var3 = TrackController.field_F ? 1 : 0;
        if (this.field_m > 0 &&
          this.field_x != null) {
          this.field_w.skip(param0);
        }
        if (this.field_m < 1048576 &&
          this.field_y != null) {
          this.field_r.skip(param0);
        }
        if (0 < this.field_t &&
          this.field_o != null) {
          this.field_A.skip(param0);
        }
        if (this.field_q) {
          if (0 < this.field_v &&
            !this.field_w.isMidiReady((byte) -116)) {
            this.field_q = false;
            this.field_x = null;
            this.field_v = -this.field_v;
          } else {
            if (this.field_v < 0 &&
              !this.field_r.isMidiReady((byte) -80)) {
              this.field_v = -this.field_v;
              this.field_y = null;
              this.field_q = false;
            }
          }
        }
        if (0 != this.field_v) {
          this.field_m = this.field_m + param0 * this.field_v;
          if (1048576 <= this.field_m) {
            this.field_m = 1048576;
            if (!this.field_q) {
              this.field_v = 0;
              if (!this.field_D) {
                if (null != this.field_y) {
                  this.field_r.stopPlayback(11795);
                }
                this.field_y = null;
              }
            }
          } else {
            if (this.field_m <= 0) {
              this.field_m = 0;
              if (!this.field_q) {
                this.field_v = 0;
                if (!this.field_D) {
                  if (null != this.field_x) {
                    this.field_w.stopPlayback(11795);
                  }
                  this.field_x = null;
                }
              }
            }
          }
        }
    }

    final static Sprite[] buildColoredWidgetSprites(int param0, int param1, int param2, int param3) {
        if (param3 != 1) {
          CrossfadingMidiPcmStream.clearStaticReferences(52);
        }
        return AlphaWidgetContainer.buildSolidColorNineSliceSprites(param2, 1, param1, 104, param0);
    }

    public static void clearStaticReferences(int param0) {
        field_C = null;
        field_z = null;
        if (param0 != 1048576) {
          return;
        }
        field_n = null;
    }

    final synchronized void switchTrack(boolean param0, int param1, boolean param2, int param3, MidiFile param4, int param5) {
        boolean stackIn_21_1 = false;
        int stackIn_35_0 = 0;
        MidiPlayer stackIn_45_0 = null;
        MidiFile stackIn_45_1 = null;
        int stackIn_45_2 = 0;
        boolean stackIn_46_3;
        MidiPlayer stackIn_54_0 = null;
        MidiFile stackIn_54_1 = null;
        int stackIn_54_2 = 0;
        boolean stackIn_55_3;
        RuntimeException stackIn_60_0 = null;
        StringBuilder stackIn_60_1 = null;
        String stackIn_61_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        var8 = TrackController.field_F ? 1 : 0;
        try {
          if (this.field_q &&
            param0) {
            if (0 < this.field_v) {
              if (this.field_x != null) {
                this.field_w.stopPlayback(11795);
              }
              this.field_x = param4;
              if (param4 != null) {
                this.field_w.startMidiPlayback(param4, 14526, false);
                this.configurePlaybackGainAndTiming(param5, -1, this.field_w, param3);
              }
            } else {
              if (this.field_y != null) {
                this.field_r.stopPlayback(11795);
              }
              this.field_y = param4;
              if (param4 != null) {
                this.field_r.startMidiPlayback(param4, 14526, false);
                this.configurePlaybackGainAndTiming(param5, -1, this.field_r, param3);
              }
            }
            return;
          }
          stackIn_21_1 = (param0);
          this.field_q = stackIn_21_1;
          if (param4 == this.field_x) {
            this.field_v = param1;
            this.configurePlaybackGainAndTiming(param5, -1, this.field_w, param3);
            return;
          }
          if (param4 == this.field_y) {
            this.field_v = -param1;
            this.configurePlaybackGainAndTiming(param5, -1, this.field_r, param3);
            return;
          }
          if (this.field_x != null) {
            if (null != this.field_y) {
              stackIn_35_0 = (this.field_m >= 524288) ? 0 : 1;
              var7_int = stackIn_35_0;
            } else {
              var7_int = 0;
            }
          } else {
            var7_int = 1;
          }
          if (!param2) {
            this.field_m = -96;
          }
          if (var7_int == 0) {
            if (this.field_y != null) {
              this.field_r.stopPlayback(11795);
            }
            this.field_y = param4;
            if (param4 != null) {
              stackIn_54_0 = this.field_r;
              stackIn_54_1 = (MidiFile) (param4);
              stackIn_54_2 = 14526;
              stackIn_55_3 = !(param0);
              ((MidiPlayer) (Object) stackIn_54_0).startMidiPlayback(stackIn_54_1, stackIn_54_2, stackIn_55_3);
              this.configurePlaybackGainAndTiming(param5, -1, this.field_r, param3);
            }
            this.field_v = -param1;
          } else {
            if (null != this.field_x) {
              this.field_w.stopPlayback(11795);
            }
            this.field_x = param4;
            if (param4 != null) {
              stackIn_45_0 = this.field_w;
              stackIn_45_1 = (MidiFile) (param4);
              stackIn_45_2 = 14526;
              stackIn_46_3 = !(param0);
              ((MidiPlayer) (Object) stackIn_45_0).startMidiPlayback(stackIn_45_1, stackIn_45_2, stackIn_46_3);
              this.configurePlaybackGainAndTiming(param5, -1, this.field_w, param3);
            }
            this.field_v = param1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_60_0 = var7;
          stackIn_60_1 = new StringBuilder().append("qe.F(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_61_2 = "null";
          } else {
            stackIn_61_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_60_0), ((StringBuilder) (Object) stackIn_60_1).append(stackIn_61_2).append(',').append(param5).append(')').toString());
        }
    }

    final PcmStream nextChildStream() {
        return null;
    }

    private CrossfadingMidiPcmStream() throws Throwable {
        throw new Error();
    }

    static {
        field_C = new GameServiceMode();
        field_n = new QuickChatParameterType(7, 0, 1, 1);
    }
}
