/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchPcmStream extends PcmStream {
    static boolean field_l;
    static int field_p;
    private MidiPcmStream field_n;
    static int field_q;
    IntrusiveDeque field_m;
    static Archive field_o;
    PcmStreamMixer field_r;
    static int field_s;

    final PcmStream firstChildStream() {
        MusicPatchNode var1 = (MusicPatchNode) (this.field_m.beginBackward((byte) 51));
        if (var1 == null) {
          return null;
        }
        if (null != var1.field_w) {
          return (PcmStream) ((Object) var1.field_w);
        }
        return this.nextChildStream();
    }

    final static boolean hasUniformCharacters(String param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = SolKnight.field_L ? 1 : 0;
        try {
          var2_int = 42 % ((param1 - 47) / 54);
          var3 = param0.charAt(0);
          var4 = 1;
          while (true) {
            if (param0.length() <= var4) {
              return true;
            }
            if (var3 == param0.charAt(var4)) {
              var4++;
              continue;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_11_0 = var2;
          stackIn_11_1 = new StringBuilder().append("lh.D(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    final void mixInto(int[] param0, int param1, int param2) {
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        MusicPatchNode var6 = null;
        int var7 = 0;
        var7 = SolKnight.field_L ? 1 : 0;
        try {
          this.field_r.mixInto(param0, param1, param2);
          var6 = (MusicPatchNode) (this.field_m.beginBackward((byte) 51));
          while (var6 != null) {
            if (!this.field_n.isVoiceInactive(var6, -1642423728)) {
              var5 = param2;
              var4_int = param1;
              do {
                if (var5 <= var6.field_t) {
                  this.renderVoiceFrames(param0, var5 + var4_int, var6, var4_int, var5, (byte) -117);
                  var6.field_t = var6.field_t - var5;
                  break;
                }
                this.renderVoiceFrames(param0, var5 + var4_int, var6, var4_int, var6.field_t, (byte) -117);
                var5 = var5 - var6.field_t;
                var4_int = var4_int + var6.field_t;
              } while (!this.field_n.updateVoice(var4_int, param0, var5, 100, var6));
            }
            var6 = (MusicPatchNode) (this.field_m.nextBackward(-51));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_15_0 = var4;
          stackIn_15_1 = new StringBuilder().append("lh.AA(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final int getSchedulingCost() {
        return 0;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 > -67) {
          return;
        }
        field_o = null;
    }

    private final void skipVoiceFrames(byte param0, MusicPatchNode param1, int param2) {
        MidiPcmStream stackIn_8_0 = null;
        MusicPatchNode stackIn_8_1 = null;
        boolean stackIn_9_2 = false;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        try {
          if (0 != (this.field_n.field_U[param1.field_z] & 4) &&
            param1.field_k < 0) {
            var4_int = this.field_n.field_J[param1.field_z] / PcmPlayerService.field_s;
            var5 = (-param1.field_C + var4_int + 1048575) / var4_int;
            param1.field_C = var4_int * param2 + param1.field_C & 1048575;
            if (param2 >= var5) {
              if (this.field_n.field_z[param1.field_z] == 0) {
                param1.field_w = RawPcmStream.createForSampleStep(param1.field_u, param1.field_w.getSampleStepMagnitude(), param1.field_w.getTargetVolume(), param1.field_w.getPan());
              } else {
                param1.field_w = RawPcmStream.createForSampleStep(param1.field_u, param1.field_w.getSampleStepMagnitude(), 0, param1.field_w.getPan());
                stackIn_8_0 = this.field_n;
                stackIn_8_1 = (MusicPatchNode) (param1);
                stackIn_9_2 = !(param1.field_p.field_s[param1.field_o] >= 0);
                ((MidiPcmStream) (Object) stackIn_8_0).applySampleOffset(stackIn_8_1, stackIn_9_2, false);
              }
              if (param1.field_p.field_s[param1.field_o] < 0) {
                param1.field_w.setLoopCount(-1);
              }
              param2 = param1.field_C / var4_int;
            }
          }
          param1.field_w.skipFrames(param2);
          if (param0 < -43) {
            return;
          }
          field_q = 96;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_19_0 = var4;
          stackIn_19_1 = new StringBuilder().append("lh.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void renderVoiceFrames(int[] param0, int param1, MusicPatchNode param2, int param3, int param4, byte param5) {
        MidiPcmStream stackIn_12_0 = null;
        MusicPatchNode stackIn_12_1 = null;
        boolean stackIn_13_2 = false;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        RawPcmStream var11 = null;
        int var12 = 0;
        var12 = SolKnight.field_L ? 1 : 0;
        try {
          if ((4 & this.field_n.field_U[param2.field_z]) != 0 &&
            0 > param2.field_k) {
            var7_int = this.field_n.field_J[param2.field_z] / PcmPlayerService.field_s;
            while (true) {
              var8 = (1048575 + (var7_int - param2.field_C)) / var7_int;
              if (param4 < var8) {
                param2.field_C = param2.field_C + var7_int * param4;
                break;
              }
              param2.field_w.mixInto(param0, param3, var8);
              param3 = param3 + var8;
              param4 = param4 - var8;
              param2.field_C = param2.field_C + (var8 * var7_int - 1048576);
              var9 = PcmPlayerService.field_s / 100;
              var10 = 262144 / var7_int;
              if (var10 < var9) {
                var9 = var10;
              }
              var11 = param2.field_w;
              if (0 != this.field_n.field_z[param2.field_z]) {
                param2.field_w = RawPcmStream.createForSampleStep(param2.field_u, var11.getSampleStepMagnitude(), 0, var11.getPan());
                stackIn_12_0 = this.field_n;
                stackIn_12_1 = (MusicPatchNode) (param2);
                stackIn_13_2 = !(param2.field_p.field_s[param2.field_o] >= 0);
                ((MidiPcmStream) (Object) stackIn_12_0).applySampleOffset(stackIn_12_1, stackIn_13_2, false);
                param2.field_w.rampVolume(var9, var11.getTargetVolume());
              } else {
                param2.field_w = RawPcmStream.createForSampleStep(param2.field_u, var11.getSampleStepMagnitude(), var11.getTargetVolume(), var11.getPan());
              }
              if (param2.field_p.field_s[param2.field_o] < 0) {
                param2.field_w.setLoopCount(-1);
              }
              var11.fadeOutAndUnlink(var9);
              var11.mixInto(param0, param3, -param3 + param1);
              if (!var11.hasRemainingRampFrames()) {
                continue;
              }
              this.field_r.addChildStream(var11);
            }
          }
          param2.field_w.mixInto(param0, param3, param4);
          if (param5 == -117) {
            return;
          }
          this.field_m = (IntrusiveDeque) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_24_0 = var7;
          stackIn_24_1 = new StringBuilder().append("lh.B(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final PcmStream nextChildStream() {
        MusicPatchNode var1;
        int var2;
        var2 = SolKnight.field_L ? 1 : 0;
        while (true) {
          var1 = (MusicPatchNode) (this.field_m.nextBackward(-60));
          if (var1 == null) {
            return null;
          }
          if (var1.field_w != null) {
            return (PcmStream) ((Object) var1.field_w);
          }
        }
    }

    final void skipFrames(int param0) {
        int var2;
        MusicPatchNode var3;
        int var4;
        boolean stackIn_4_0 = false;
        var4 = SolKnight.field_L ? 1 : 0;
        this.field_r.skipFrames(param0);
        var3 = (MusicPatchNode) (this.field_m.beginBackward((byte) 51));
        while (var3 != null) {
          stackIn_4_0 = this.field_n.isVoiceInactive(var3, -1642423728);
          boolean decompiledFrameCompleted0 = true;
          if (!stackIn_4_0) {
            var2 = param0;
            while (var2 > var3.field_t) {
              this.skipVoiceFrames((byte) -126, var3, var3.field_t);
              var2 = var2 - var3.field_t;
              if (this.field_n.updateVoice(0, (int[]) null, var2, 100, var3)) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
            if (decompiledFrameCompleted0) {
              this.skipVoiceFrames((byte) -107, var3, var2);
              var3.field_t = var3.field_t - var2;
            }
          }
          var3 = (MusicPatchNode) (this.field_m.nextBackward(-126));
        }
    }

    MusicPatchPcmStream(MidiPcmStream param0) {
        this.field_m = new IntrusiveDeque();
        this.field_r = new PcmStreamMixer();
        try {
          this.field_n = param0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "lh.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_l = true;
    }
}
