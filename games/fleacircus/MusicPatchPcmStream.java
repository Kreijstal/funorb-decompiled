/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchPcmStream extends PcmStream {
    IntrusiveDeque field_n;
    private MidiPcmStream field_p;
    static IndexedSprite field_m;
    PcmStreamMixer field_o;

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
        var7 = fleas.field_A ? 1 : 0;
        try {
          this.field_o.mixInto(param0, param1, param2);
          var6 = (MusicPatchNode) (this.field_n.beginForward((byte) 47));
          while (var6 != null) {
            if (!this.field_p.isVoiceInactive(var6, -1)) {
              var4_int = param1;
              var5 = param2;
              do {
                if (var6.field_u >= var5) {
                  this.renderVoiceFrames(var6, var5, param0, -21345, var4_int, var4_int + var5);
                  var6.field_u = var6.field_u - var5;
                  break;
                }
                this.renderVoiceFrames(var6, var6.field_u, param0, -21345, var4_int, var4_int + var5);
                var4_int = var4_int + var6.field_u;
                var5 = var5 - var6.field_u;
              } while (!this.field_p.updateVoice(var5, var4_int, -30686, var6, param0));
            }
            var6 = (MusicPatchNode) (this.field_n.nextForward((byte) -105));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_15_0 = var4;
          stackIn_15_1 = new StringBuilder().append("gl.G(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        if (param0 != 112) {
          String var2 = (String) null;
          MusicPatchPcmStream.containsNameOrReverseWithoutUnderscores((String) null, -95, (String) null);
          field_m = null;
          return;
        }
        field_m = null;
    }

    final void skipFrames(int param0) {
        int var2;
        MusicPatchNode var3;
        int var4;
        boolean stackIn_4_0 = false;
        var4 = fleas.field_A ? 1 : 0;
        this.field_o.skipFrames(param0);
        var3 = (MusicPatchNode) (this.field_n.beginForward((byte) 47));
        while (var3 != null) {
          stackIn_4_0 = this.field_p.isVoiceInactive(var3, -1);
          boolean decompiledFrameCompleted0 = true;
          if (!stackIn_4_0) {
            var2 = param0;
            while (var3.field_u < var2) {
              this.skipVoiceFrames(var3.field_u, var3, 126);
              var2 = var2 - var3.field_u;
              if (this.field_p.updateVoice(var2, 0, -30686, var3, (int[]) null)) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
            if (decompiledFrameCompleted0) {
              this.skipVoiceFrames(var2, var3, 126);
              var3.field_u = var3.field_u - var2;
            }
          }
          var3 = (MusicPatchNode) (this.field_n.nextForward((byte) -105));
        }
    }

    final PcmStream nextChildStream() {
        MusicPatchNode var1_ref = null;
        do {
          var1_ref = (MusicPatchNode) (this.field_n.nextForward((byte) -105));
          if (var1_ref == null) {
            return null;
          }
        } while (null == var1_ref.field_k);
        return (PcmStream) ((Object) var1_ref.field_k);
    }

    private final void skipVoiceFrames(int param0, MusicPatchNode param1, int param2) {
        MidiPcmStream stackIn_8_0 = null;
        int stackIn_8_1 = 0;
        MusicPatchNode stackIn_8_2 = null;
        boolean stackIn_9_3;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        try {
          if ((this.field_p.field_q[param1.field_o] & 4) != 0 &&
            0 > param1.field_q) {
            var4_int = this.field_p.field_p[param1.field_o] / AudioOutput.field_a;
            var5 = (1048575 + var4_int - param1.field_x) / var4_int;
            param1.field_x = param1.field_x + param0 * var4_int & 1048575;
            if (var5 <= param0) {
              if (this.field_p.field_n[param1.field_o] == 0) {
                param1.field_k = RawPcmStream.createForSampleStep(param1.field_z, param1.field_k.getSampleStepMagnitude(), param1.field_k.getTargetVolume(), param1.field_k.getPan());
              } else {
                param1.field_k = RawPcmStream.createForSampleStep(param1.field_z, param1.field_k.getSampleStepMagnitude(), 0, param1.field_k.getPan());
                stackIn_8_0 = this.field_p;
                stackIn_8_1 = -32730;
                stackIn_8_2 = (MusicPatchNode) (param1);
                stackIn_9_3 = !(0 <= param1.field_D.field_l[param1.field_F]);
                ((MidiPcmStream) (Object) stackIn_8_0).applySampleOffset(stackIn_8_1, stackIn_8_2, stackIn_9_3);
              }
              if (0 > param1.field_D.field_l[param1.field_F]) {
                param1.field_k.setLoopCount(-1);
              }
              param0 = param1.field_x / var4_int;
            }
          }
          param1.field_k.skipFrames(param0);
          if (param2 >= 124) {
            return;
          }
          this.nextChildStream();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_20_0 = var4;
          stackIn_20_1 = new StringBuilder().append("gl.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void renderVoiceFrames(MusicPatchNode param0, int param1, int[] param2, int param3, int param4, int param5) {
        MidiPcmStream stackIn_14_0 = null;
        int stackIn_14_1 = 0;
        MusicPatchNode stackIn_14_2 = null;
        boolean stackIn_15_3;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        RawPcmStream var11 = null;
        int var12 = 0;
        var12 = fleas.field_A ? 1 : 0;
        try {
          if (param3 != -21345) {
            this.firstChildStream();
          }
          if ((this.field_p.field_q[param0.field_o] & 4) != 0 &&
            param0.field_q < 0) {
            var7_int = this.field_p.field_p[param0.field_o] / AudioOutput.field_a;
            while (true) {
              var8 = (-param0.field_x + 1048575 + var7_int) / var7_int;
              if (var8 > param1) {
                param0.field_x = param0.field_x + var7_int * param1;
                break;
              }
              param0.field_k.mixInto(param2, param4, var8);
              param4 = param4 + var8;
              param1 = param1 - var8;
              param0.field_x = param0.field_x + (-1048576 + var8 * var7_int);
              var9 = AudioOutput.field_a / 100;
              var10 = 262144 / var7_int;
              if (var9 > var10) {
                var9 = var10;
              }
              var11 = param0.field_k;
              if (this.field_p.field_n[param0.field_o] != 0) {
                param0.field_k = RawPcmStream.createForSampleStep(param0.field_z, var11.getSampleStepMagnitude(), 0, var11.getPan());
                stackIn_14_0 = this.field_p;
                stackIn_14_1 = -32730;
                stackIn_14_2 = (MusicPatchNode) (param0);
                stackIn_15_3 = !(param0.field_D.field_l[param0.field_F] >= 0);
                ((MidiPcmStream) (Object) stackIn_14_0).applySampleOffset(stackIn_14_1, stackIn_14_2, stackIn_15_3);
                param0.field_k.rampVolume(var9, var11.getTargetVolume());
              } else {
                param0.field_k = RawPcmStream.createForSampleStep(param0.field_z, var11.getSampleStepMagnitude(), var11.getTargetVolume(), var11.getPan());
              }
              if (param0.field_D.field_l[param0.field_F] < 0) {
                param0.field_k.setLoopCount(-1);
              }
              var11.fadeOutAndUnlink(var9);
              var11.mixInto(param2, param4, -param4 + param5);
              if (!var11.hasRemainingRampFrames()) {
                continue;
              }
              this.field_o.addChildStream(var11);
            }
          }
          param0.field_k.mixInto(param2, param4, param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_26_0 = var7;
          stackIn_26_1 = new StringBuilder().append("gl.E(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static boolean containsNameOrReverseWithoutUnderscores(String param0, int param1, String param2) {
        String var3 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          param0 = LoginCredentialType.replaceCharacter('_', param0, param1 + 2, "");
          if (param1 != -1) {
            MusicPatchPcmStream.clearDeclaredStaticReferences((byte) -13);
          }
          var3 = SpriteToggleButton.reverseString(param0, 5);
          stackIn_7_0 = (param2.indexOf(param0) != -1) || (param2.indexOf(var3) != -1);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("gl.F(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    MusicPatchPcmStream(MidiPcmStream param0) {
        this.field_n = new IntrusiveDeque();
        this.field_o = new PcmStreamMixer();
        try {
          this.field_p = param0;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "gl.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final int getSchedulingCost() {
        return 0;
    }

    final PcmStream firstChildStream() {
        MusicPatchNode var1 = (MusicPatchNode) (this.field_n.beginForward((byte) 47));
        if (var1 == null) {
          return null;
        }
        if (null != var1.field_k) {
          return (PcmStream) ((Object) var1.field_k);
        }
        return this.nextChildStream();
    }

    static {
    }
}
