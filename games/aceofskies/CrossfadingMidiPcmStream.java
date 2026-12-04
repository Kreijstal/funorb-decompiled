/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CrossfadingMidiPcmStream extends PcmStream {
    private MusicTrack field_k;
    private int field_l;
    private int field_q;
    MidiPcmStream field_s;
    private MidiPcmStream field_y;
    MidiPcmStream field_p;
    private int[] field_o;
    private int field_u;
    private int[] field_i;
    private MusicTrack field_r;
    static int field_x;
    private int field_j;
    private MusicTrack field_v;
    static int field_t;
    private boolean field_m;
    private boolean field_w;
    MidiPcmStream field_n;

    final PcmStream nextChildStream() {
        return null;
    }

    final synchronized void skipFrames(int param0) {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (this.field_l > 0 &&
          null != this.field_v) {
          this.field_n.skipFrames(param0);
        }
        if (this.field_l < 1048576 &&
          null != this.field_r) {
          this.field_p.skipFrames(param0);
        }
        if (this.field_j > 0 &&
          this.field_k != null) {
          this.field_y.skipFrames(param0);
        }
        if (this.field_m) {
          if (0 < this.field_u &&
            !this.field_n.isMidiReady(32119)) {
            this.field_u = -this.field_u;
            this.field_m = false;
            this.field_v = null;
          } else if (this.field_u < 0 &&
            !this.field_p.isMidiReady(32119)) {
            this.field_u = -this.field_u;
            this.field_r = null;
            this.field_m = false;
          }
        }
        if (this.field_u != 0) {
          this.field_l = this.field_l + param0 * this.field_u;
          if (!(this.field_l < 1048576)) {
            this.field_l = 1048576;
            if (!this.field_m) {
              this.field_u = 0;
              if (!this.field_w) {
                if (null != this.field_r) {
                  this.field_p.stopPlayback(-127);
                }
                this.field_r = null;
              }
            }
          } else if (this.field_l <= 0) {
            this.field_l = 0;
            if (!this.field_m) {
              this.field_u = 0;
              if (!this.field_w) {
                if (null != this.field_v) {
                  this.field_n.stopPlayback(-127);
                }
                this.field_v = null;
              }
            }
          }
        }
    }

    private final void configureSynthesizer(int param0, MidiPcmStream param1, int param2, int param3) {
        try {
          this.field_s = param1;
          param1.setChannelGain((byte) -124, param2, -1);
          param1.setMidiTempoScale(param0, -107);
          if (param3 != 30121) {
            MidiPcmStream var6 = (MidiPcmStream) null;
            this.attachSynthesizers((MidiPcmStream) null, 88, (MidiPcmStream) null);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "jt.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final void attachSynthesizers(MidiPcmStream param0, int param1, MidiPcmStream param2) {
        try {
          if (param1 != 9649) {
            this.firstChildStream();
          }
          this.field_p = param0;
          this.field_n = param2;
          this.field_s = this.field_n;
          this.field_l = 1048576;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "jt.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void mixInto(int[] param0, int param1, int param2) {
        int stackIn_34_0 = 0;
        int stackIn_49_0 = 0;
        int stackIn_64_0 = 0;
        String stackIn_71_2 = null;
        int var11 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (this.field_q <= 0) {
            this.skipFrames(param2);
            return;
          }
          if (this.field_m) {
            if (this.field_u > 0 &&
              !this.field_n.isMidiReady(32119)) {
              this.field_m = false;
              this.field_u = -this.field_u;
              this.field_v = null;
            } else if (0 > this.field_u &&
              !this.field_p.isMidiReady(32119)) {
              this.field_r = null;
              this.field_m = false;
              this.field_u = -this.field_u;
            }
          }
          int var4_int = this.field_q * (this.field_l >> 12) / 256;
          int var5 = this.field_q - var4_int;
          if (this.field_u != 0) {
            this.field_l = this.field_l + this.field_u * param2;
            if (!(this.field_l < 1048576)) {
              this.field_l = 1048576;
              if (!this.field_m) {
                this.field_u = 0;
                if (!this.field_w) {
                  if (null != this.field_r) {
                    this.field_p.stopPlayback(-127);
                  }
                  this.field_r = null;
                }
              }
            } else if (this.field_l <= 0) {
              this.field_l = 0;
              if (!this.field_m) {
                this.field_u = 0;
                if (!this.field_w) {
                  if (null != this.field_v) {
                    this.field_n.stopPlayback(-128);
                  }
                  this.field_v = null;
                }
              }
            }
          }
          if (AudioOutput.field_r) {
            stackIn_34_0 = param2 << 1;
          } else {
            stackIn_34_0 = param2;
          }
          int var6 = stackIn_34_0;
          if (this.field_j < 256 && (this.field_v != null ||
            null != this.field_r)) {
            if (var4_int == 256) {
              this.field_n.mixInto(param0, param1, param2);
            } else if (var5 != 256) {
              if (null != this.field_i &&
                this.field_i.length >= var6) {
                ArrayBlockSupport.clearInts(this.field_i, 0, var6);
                ArrayBlockSupport.clearInts(this.field_o, 0, var6);
              } else {
                this.field_i = new int[var6];
                this.field_o = new int[var6];
              }
              this.field_n.mixInto(this.field_i, 0, param2);
              this.field_p.mixInto(this.field_o, 0, param2);
              if (AudioOutput.field_r) {
                int localTemp$0 = param1 << 1;
                param1 = localTemp$0;
                stackIn_49_0 = localTemp$0;
              } else {
                stackIn_49_0 = param1;
              }
              int var7 = stackIn_49_0;
              for (int var8 = 0; var8 < var6; var8++) {
                param0[var8 + var7] = param0[var8 + var7] + (var4_int * this.field_i[var8] + var5 * this.field_o[var8] >> 8);
              }
            } else {
              this.field_p.mixInto(param0, param1, param2);
            }
          }
          if (this.field_k != null) {
            if (0 == this.field_j) {
              return;
            }
            if (this.field_i != null &&
              var6 <= this.field_i.length) {
              ArrayBlockSupport.clearInts(this.field_i, 0, var6);
            } else {
              this.field_o = new int[var6];
              this.field_i = new int[var6];
            }
            this.field_y.mixInto(this.field_i, 0, param2);
            if (AudioOutput.field_r) {
              int localTemp$1 = param1 << 1;
              param1 = localTemp$1;
              stackIn_64_0 = localTemp$1;
            } else {
              stackIn_64_0 = param1;
            }
            int var7Lifetime1 = stackIn_64_0;
            int var8Lifetime1 = this.field_j * this.field_q / 256;
            int var9 = this.field_q - var8Lifetime1;
            for (int var10 = 0; var10 < var6; var10++) {
              param0[var7Lifetime1 + var10] = this.field_i[var10] * var8Lifetime1 + param0[var7Lifetime1 + var10] * var9 >> 8;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_70_0 = var4;
          StringBuilder stackIn_70_1 = new StringBuilder().append("jt.M(");
          if (param0 == null) {
            stackIn_71_2 = "null";
          } else {
            stackIn_71_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_70_0), ((StringBuilder) (Object) stackIn_70_1).append(stackIn_71_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void writeBrowserCookie(String param0, String param1, long param2, java.applet.Applet param3, int param4) {
        try {
          String stackIn_10_2 = null;
          String stackIn_13_2 = null;
          String stackIn_16_2 = null;
          Throwable decompiledCaughtException = null;
          String var7Lifetime4;
          try {
            try {
              String var8 = param3.getParameter("cookiehost");
              String var7 = var8;
              String var7Lifetime1 = var8;
              String var9 = param0 + "=" + param1 + "; version=1; path=/; domain=" + var8;
              String var7Lifetime2 = var9;
              String var7Lifetime3 = var9;
              if (param2 < (long)param4) {
                var7Lifetime4 = var9 + "; Discard;";
              } else {
                var7Lifetime4 = var9 + "; Expires=" + InstructionsAndAccountPromptText.formatCookieExpiryDate(false, 1000L * param2 + MonotonicClientClock.correctedCurrentTimeMillis(-83)) + "; Max-Age=" + param2;
              }
              JavaScriptBridge.evaluate(param3, -7012, "document.cookie=\"" + var7Lifetime4 + "\"");
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              Throwable var6 = decompiledCaughtException;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            RuntimeException var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            RuntimeException stackIn_9_0 = var6_ref;
            StringBuilder stackIn_9_1 = new StringBuilder().append("jt.D(");
            if (param0 == null) {
              stackIn_10_2 = "null";
            } else {
              stackIn_10_2 = "{...}";
            }
            StringBuilder stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
            if (param1 == null) {
              stackIn_13_2 = "null";
            } else {
              stackIn_13_2 = "{...}";
            }
            StringBuilder stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final synchronized int getSchedulingCost() {
        return 2;
    }

    final synchronized void switchTrack(byte param0, int param1, boolean param2, int param3, MusicTrack param4, int param5) {
        String stackIn_58_2 = null;
        boolean var7_int = false;
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (this.field_m &&
            param2) {
            if (this.field_u > 0) {
              if (null != this.field_v) {
                this.field_n.stopPlayback(-127);
              }
              this.field_v = param4;
              if (param4 != null) {
                this.field_n.playTrack(false, -2029711608, param4);
                this.configureSynthesizer(param5, this.field_n, param3, 30121);
              }
            } else {
              if (null != this.field_r) {
                this.field_p.stopPlayback(-126);
              }
              this.field_r = param4;
              if (param4 != null) {
                this.field_p.playTrack(false, -2029711608, param4);
                this.configureSynthesizer(param5, this.field_p, param3, 30121);
              }
            }
            return;
          }
          if (param0 >= -22) {
            return;
          }
          boolean stackIn_20_1 = (param2);
          this.field_m = stackIn_20_1;
          if (param4 == this.field_v) {
            this.field_u = param1;
            this.configureSynthesizer(param5, this.field_n, param3, 30121);
            return;
          }
          if (this.field_r == param4) {
            this.field_u = -param1;
            this.configureSynthesizer(param5, this.field_p, param3, 30121);
            return;
          }
          if (this.field_v == null) {
            var7_int = true;
          } else if (this.field_r == null) {
            var7_int = false;
          } else {
            boolean stackIn_33_0 = !(this.field_l >= 524288);
            var7_int = stackIn_33_0;
          }
          if (var7_int) {
            if (this.field_v != null) {
              this.field_n.stopPlayback(-128);
            }
            this.field_v = param4;
            if (param4 != null) {
              MidiPcmStream stackIn_51_0 = this.field_n;
              boolean stackIn_52_1 = !(param2);
              ((MidiPcmStream) (Object) stackIn_51_0).playTrack(stackIn_52_1, -2029711608, param4);
              this.configureSynthesizer(param5, this.field_n, param3, 30121);
            }
            this.field_u = param1;
          } else {
            if (null != this.field_r) {
              this.field_p.stopPlayback(-128);
            }
            this.field_r = param4;
            if (param4 != null) {
              MidiPcmStream stackIn_42_0 = this.field_p;
              boolean stackIn_43_1 = !(param2);
              ((MidiPcmStream) (Object) stackIn_42_0).playTrack(stackIn_43_1, -2029711608, param4);
              this.configureSynthesizer(param5, this.field_p, param3, 30121);
            }
            this.field_u = -param1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var7 = decompiledCaughtException;
          RuntimeException stackIn_57_0 = var7;
          StringBuilder stackIn_57_1 = new StringBuilder().append("jt.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_58_2 = "null";
          } else {
            stackIn_58_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_57_0), ((StringBuilder) (Object) stackIn_57_1).append(stackIn_58_2).append(',').append(param5).append(')').toString());
        }
    }

    final synchronized void setVolume(byte param0, int param1) {
        if (param0 != 125) {
          this.field_i = (int[]) null;
        }
        this.field_q = param1;
    }

    final PcmStream firstChildStream() {
        return null;
    }

    CrossfadingMidiPcmStream(MidiPcmStream param0, MidiPcmStream param1) {
        this.field_q = 256;
        this.field_j = 0;
        this.field_w = false;
        try {
          this.attachSynthesizers(param1, 9649, param0);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "jt.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_x = 0;
    }
}
