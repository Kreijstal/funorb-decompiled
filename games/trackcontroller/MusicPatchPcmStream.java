/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchPcmStream extends PcmStream {
    static Sprite field_n;
    private MidiPlayer field_p;
    static String field_m;
    IntrusiveDeque field_q;
    PcmStreamMixer field_o;

    final void mix(int[] param0, int param1, int param2) {
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        MidiVoice var6 = null;
        int var7 = 0;
        var7 = TrackController.field_F ? 1 : 0;
        try {
          this.field_o.mix(param0, param1, param2);
          var6 = (MidiVoice) (this.field_q.first(2));
          while (var6 != null) {
            if (!this.field_p.isVoiceInactive(-39, var6)) {
              var4_int = param1;
              var5 = param2;
              do {
                if (var6.field_w >= var5) {
                  this.renderVoiceFrames(param0, var4_int, (byte) 126, var5, var6, var5 + var4_int);
                  var6.field_w = var6.field_w - var5;
                  break;
                }
                this.renderVoiceFrames(param0, var4_int, (byte) 126, var6.field_w, var6, var4_int + var5);
                var4_int = var4_int + var6.field_w;
                var5 = var5 - var6.field_w;
              } while (!this.field_p.updateVoice(var5, param0, var4_int, 1, var6));
            }
            var6 = (MidiVoice) (this.field_q.next(10));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_14_0 = var4;
          stackIn_14_1 = new StringBuilder().append("ol.HA(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final void skipVoiceFrames(MidiVoice param0, int param1, int param2) {
        MidiPlayer stackIn_7_0 = null;
        boolean stackIn_7_1 = false;
        boolean stackIn_8_2 = false;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        try {
          if ((4 & this.field_p.field_I[param0.field_D]) != 0 &&
            param0.field_v < 0) {
            var4_int = this.field_p.field_M[param0.field_D] / AudioOutput.field_h;
            var5 = (var4_int + (1048575 - param0.field_C)) / var4_int;
            param0.field_C = 1048575 & param0.field_C + param1 * var4_int;
            if (var5 <= param1) {
              if (0 != this.field_p.field_R[param0.field_D]) {
                param0.field_l = PcmSampleStream.createForSampleStep(param0.field_n, param0.field_l.getSampleStepMagnitude(), 0, param0.field_l.getPan());
                stackIn_7_0 = this.field_p;
                stackIn_7_1 = false;
                stackIn_8_2 = !(param0.field_B.field_q[param0.field_i] >= 0);
                ((MidiPlayer) (Object) stackIn_7_0).applyNoteSampleOffset(stackIn_7_1, stackIn_8_2, param0);
              } else {
                param0.field_l = PcmSampleStream.createForSampleStep(param0.field_n, param0.field_l.getSampleStepMagnitude(), param0.field_l.getTargetVolume(), param0.field_l.getPan());
              }
              if (0 > param0.field_B.field_q[param0.field_i]) {
                param0.field_l.setLoopCount(-1);
              }
              param1 = param0.field_C / var4_int;
            }
          }
          if (param2 > -100) {
            this.field_q = (IntrusiveDeque) null;
          }
          param0.field_l.skip(param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_19_0 = var4;
          stackIn_19_1 = new StringBuilder().append("ol.F(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final int getSchedulingCost() {
        return 0;
    }

    final void skip(int param0) {
        int var2;
        MidiVoice var3;
        int var4;
        var4 = TrackController.field_F ? 1 : 0;
        this.field_o.skip(param0);
        var3 = (MidiVoice) (this.field_q.first(2));
        while (var3 != null) {
          if (!this.field_p.isVoiceInactive(-93, var3)) {
            var2 = param0;
            do {
              if (var3.field_w >= var2) {
                this.skipVoiceFrames(var3, var2, -118);
                var3.field_w = var3.field_w - var2;
                break;
              }
              this.skipVoiceFrames(var3, var3.field_w, -107);
              var2 = var2 - var3.field_w;
            } while (!this.field_p.updateVoice(var2, (int[]) null, 0, 1, var3));
          }
          var3 = (MidiVoice) (this.field_q.next(10));
        }
    }

    final PcmStream firstChildStream() {
        MidiVoice var1 = (MidiVoice) (this.field_q.first(2));
        if (var1 == null) {
          return null;
        }
        if (null == var1.field_l) {
          return this.nextChildStream();
        }
        return (PcmStream) ((Object) var1.field_l);
    }

    private final void renderVoiceFrames(int[] param0, int param1, byte param2, int param3, MidiVoice param4, int param5) {
        MidiPlayer stackIn_13_0 = null;
        boolean stackIn_13_1 = false;
        boolean stackIn_14_2 = false;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        PcmSampleStream var11 = null;
        int var12 = 0;
        var12 = TrackController.field_F ? 1 : 0;
        try {
          if ((this.field_p.field_I[param4.field_D] & 4) != 0 &&
            0 > param4.field_v) {
            var7_int = this.field_p.field_M[param4.field_D] / AudioOutput.field_h;
            while (true) {
              var8 = (-param4.field_C + 1048575 + var7_int) / var7_int;
              if (param3 < var8) {
                param4.field_C = param4.field_C + var7_int * param3;
                break;
              }
              param4.field_l.mix(param0, param1, var8);
              param3 = param3 - var8;
              param1 = param1 + var8;
              param4.field_C = param4.field_C + (-1048576 + var7_int * var8);
              var9 = AudioOutput.field_h / 100;
              var10 = 262144 / var7_int;
              if (var10 < var9) {
                var9 = var10;
              }
              var11 = param4.field_l;
              if (this.field_p.field_R[param4.field_D] != 0) {
                param4.field_l = PcmSampleStream.createForSampleStep(param4.field_n, var11.getSampleStepMagnitude(), 0, var11.getPan());
                stackIn_13_0 = this.field_p;
                stackIn_13_1 = false;
                stackIn_14_2 = !(0 <= param4.field_B.field_q[param4.field_i]);
                ((MidiPlayer) (Object) stackIn_13_0).applyNoteSampleOffset(stackIn_13_1, stackIn_14_2, param4);
                param4.field_l.rampVolume(var9, var11.getTargetVolume());
              } else {
                param4.field_l = PcmSampleStream.createForSampleStep(param4.field_n, var11.getSampleStepMagnitude(), var11.getTargetVolume(), var11.getPan());
              }
              if (param4.field_B.field_q[param4.field_i] < 0) {
                param4.field_l.setLoopCount(-1);
              }
              var11.fadeOutAndUnlink(var9);
              var11.mix(param0, param1, param5 - param1);
              if (!var11.hasRemainingRampFrames()) {
                continue;
              }
              this.field_o.addChildStream(var11);
            }
          }
          param4.field_l.mix(param0, param1, param3);
          if (param2 == 126) {
            return;
          }
          this.getSchedulingCost();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_25_0 = var7;
          stackIn_25_1 = new StringBuilder().append("ol.C(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          stackIn_28_1 = ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param5).append(')').toString());
        }
    }

    final PcmStream nextChildStream() {
        MidiVoice var1_ref = null;
        do {
          var1_ref = (MidiVoice) (this.field_q.next(10));
          if (var1_ref == null) {
            return null;
          }
        } while (var1_ref.field_l == null);
        return (PcmStream) ((Object) var1_ref.field_l);
    }

    public static void clearStaticReferences(int param0) {
        field_m = null;
        if (param0 > -2) {
          return;
        }
        field_n = null;
    }

    final static void raiseSoundEffectsVolume(int param0) {
        int var1 = 0;
        int var1Lifetime1;
        if (param0 == 256) {
          if (CanvasAndMusicOutput.field_d >= 224) {
            SocketArchiveRequestConnection.setSoundEffectsVolume(256, (byte) -74);
          } else {
            var1 = CanvasAndMusicOutput.field_d % 32;
            SocketArchiveRequestConnection.setSoundEffectsVolume(-var1 + (32 + CanvasAndMusicOutput.field_d), (byte) -74);
          }
          return;
        }
        MusicPatchPcmStream.clearStaticReferences(-80);
        if (CanvasAndMusicOutput.field_d >= 224) {
          SocketArchiveRequestConnection.setSoundEffectsVolume(256, (byte) -74);
        } else {
          var1Lifetime1 = CanvasAndMusicOutput.field_d % 32;
          SocketArchiveRequestConnection.setSoundEffectsVolume(-var1Lifetime1 + (32 + CanvasAndMusicOutput.field_d), (byte) -74);
        }
    }

    MusicPatchPcmStream(MidiPlayer param0) {
        this.field_q = new IntrusiveDeque();
        this.field_o = new PcmStreamMixer();
        try {
          this.field_p = param0;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ol.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_m = "Please enter your age in years";
    }
}
