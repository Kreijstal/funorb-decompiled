/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchPcmStream extends PcmStream {
    IntrusiveDeque field_n;
    static long[] field_q;
    private MidiPcmStream field_l;
    static String field_p;
    static boolean field_o;
    PcmStreamMixer field_m;

    final PcmStream nextChildStream() {
        MusicPatchNode var1;
        int var2;
        var2 = Lexicominos.field_L ? 1 : 0;
        while (true) {
          var1 = (MusicPatchNode) (this.field_n.nextForward(2));
          if (var1 == null) {
            return null;
          }
          if (null != var1.field_C) {
            return (PcmStream) ((Object) var1.field_C);
          }
        }
    }

    private final void skipVoiceFrames(int param0, MusicPatchNode param1, int param2) {
        MidiPcmStream stackIn_8_0 = null;
        int stackIn_8_1 = 0;
        MusicPatchNode stackIn_8_2 = null;
        boolean stackIn_9_3;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        try {
          if (param2 != 0) {
            this.field_m = (PcmStreamMixer) null;
          }
          if ((this.field_l.field_q[param1.field_z] & 4) != 0 &&
            0 > param1.field_h) {
            var4_int = this.field_l.field_O[param1.field_z] / AudioOutput.field_r;
            var5 = (-param1.field_E + (1048575 + var4_int)) / var4_int;
            param1.field_E = param0 * var4_int + param1.field_E & 1048575;
            if (var5 <= param0) {
              if (0 == this.field_l.field_u[param1.field_z]) {
                param1.field_C = PcmSampleStream.createForSampleStep(param1.field_w, param1.field_C.getSampleStepMagnitude(), param1.field_C.getTargetVolume(), param1.field_C.getPan());
              } else {
                param1.field_C = PcmSampleStream.createForSampleStep(param1.field_w, param1.field_C.getSampleStepMagnitude(), 0, param1.field_C.getPan());
                stackIn_8_0 = this.field_l;
                stackIn_8_1 = 92;
                stackIn_8_2 = (MusicPatchNode) (param1);
                stackIn_9_3 = !(param1.field_p.field_k[param1.field_q] >= 0);
                ((MidiPcmStream) (Object) stackIn_8_0).applySampleStartOffset((byte) stackIn_8_1, stackIn_8_2, stackIn_9_3);
              }
              if (0 > param1.field_p.field_k[param1.field_q]) {
                param1.field_C.setLoopCount(-1);
              }
              param0 = param1.field_E / var4_int;
            }
          }
          param1.field_C.skipFrames(param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_18_0 = var4;
          stackIn_18_1 = new StringBuilder().append("kj.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void renderVoiceFrames(int param0, int param1, int param2, MusicPatchNode param3, int[] param4, int param5) {
        MidiPcmStream stackIn_11_0 = null;
        int stackIn_11_1 = 0;
        MusicPatchNode stackIn_11_2 = null;
        boolean stackIn_12_3;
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
        var12 = Lexicominos.field_L ? 1 : 0;
        try {
          if ((4 & this.field_l.field_q[param3.field_z]) != 0 &&
            param3.field_h < 0) {
            var7_int = this.field_l.field_O[param3.field_z] / AudioOutput.field_r;
            while (true) {
              var8 = (var7_int + 1048575 - param3.field_E) / var7_int;
              if (var8 > param5) {
                param3.field_E = param3.field_E + var7_int * param5;
                break;
              }
              param3.field_C.mixInto(param4, param0, var8);
              param3.field_E = param3.field_E + (var8 * var7_int - 1048576);
              param0 = param0 + var8;
              param5 = param5 - var8;
              var9 = AudioOutput.field_r / 100;
              var10 = 262144 / var7_int;
              if (var10 < var9) {
                var9 = var10;
              }
              var11 = param3.field_C;
              if (this.field_l.field_u[param3.field_z] == 0) {
                param3.field_C = PcmSampleStream.createForSampleStep(param3.field_w, var11.getSampleStepMagnitude(), var11.getTargetVolume(), var11.getPan());
              } else {
                param3.field_C = PcmSampleStream.createForSampleStep(param3.field_w, var11.getSampleStepMagnitude(), 0, var11.getPan());
                stackIn_11_0 = this.field_l;
                stackIn_11_1 = 92;
                stackIn_11_2 = (MusicPatchNode) (param3);
                stackIn_12_3 = !(param3.field_p.field_k[param3.field_q] >= 0);
                ((MidiPcmStream) (Object) stackIn_11_0).applySampleStartOffset((byte) stackIn_11_1, stackIn_11_2, stackIn_12_3);
                param3.field_C.rampVolume(var9, var11.getTargetVolume());
              }
              if (param3.field_p.field_k[param3.field_q] < 0) {
                param3.field_C.setLoopCount(-1);
              }
              var11.fadeOutAndUnlink(var9);
              var11.mixInto(param4, param0, param1 - param0);
              if (!var11.hasRemainingRampFrames()) {
                continue;
              }
              this.field_m.addChildStream(var11);
            }
          }
          param3.field_C.mixInto(param4, param0, param5);
          if (param2 == 100) {
            return;
          }
          field_o = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_25_0 = var7;
          stackIn_25_1 = new StringBuilder().append("kj.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          stackIn_28_1 = ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',');
          if (param4 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param5).append(')').toString());
        }
    }

    final void skipFrames(int param0) {
        int var2;
        MusicPatchNode var3;
        int var4;
        var4 = Lexicominos.field_L ? 1 : 0;
        this.field_m.skipFrames(param0);
        var3 = (MusicPatchNode) (this.field_n.beginForward(true));
        while (var3 != null) {
          if (!this.field_l.isVoiceInactive(var3, 0)) {
            var2 = param0;
            do {
              if (var2 <= var3.field_m) {
                this.skipVoiceFrames(var2, var3, 0);
                var3.field_m = var3.field_m - var2;
                break;
              }
              this.skipVoiceFrames(var3.field_m, var3, 0);
              var2 = var2 - var3.field_m;
            } while (!this.field_l.updateVoice((int[]) null, 0, var3, var2, 120));
          }
          var3 = (MusicPatchNode) (this.field_n.nextForward(2));
        }
    }

    final int getSchedulingCost() {
        return 0;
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
        var7 = Lexicominos.field_L ? 1 : 0;
        try {
          this.field_m.mixInto(param0, param1, param2);
          var6 = (MusicPatchNode) (this.field_n.beginForward(true));
          while (var6 != null) {
            if (!this.field_l.isVoiceInactive(var6, 0)) {
              var5 = param2;
              var4_int = param1;
              do {
                if (var5 <= var6.field_m) {
                  this.renderVoiceFrames(var4_int, var4_int + var5, 100, var6, param0, var5);
                  var6.field_m = var6.field_m - var5;
                  break;
                }
                this.renderVoiceFrames(var4_int, var4_int + var5, 100, var6, param0, var6.field_m);
                var5 = var5 - var6.field_m;
                var4_int = var4_int + var6.field_m;
              } while (!this.field_l.updateVoice(param0, var4_int, var6, var5, 82));
            }
            var6 = (MusicPatchNode) (this.field_n.nextForward(2));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_15_0 = var4;
          stackIn_15_1 = new StringBuilder().append("kj.I(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != 37) {
          return;
        }
        field_p = null;
        field_q = null;
    }

    final static void finishClientDialogTransitions(boolean param0) {
        if (!param0) {
          return;
        }
        SocketArchiveNetworkClient.finishDialogTransitions(-28390);
    }

    final static void pollGameModalInput(byte param0) {
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = Lexicominos.field_L ? 1 : 0;
        try {
          if (!PendingControlRequest.hasActiveGameModal(75)) {
            if (null != LitMeshRenderer.field_b &&
              LitMeshRenderer.field_b.focusLost) {
              FullscreenExitController.exitFullscreen(-98);
              LoginPanel.field_L.showDialog(-14579, new FullscreenStatusDialog(LoginPanel.field_L, MeshDepthBuckets.field_a));
            }
            return;
          }
          if (param0 != 22) {
            return;
          }
          LoginPanel.field_L.processPointerInput(FallingLetterPiece.field_d, true, EncryptedBufferWriter.field_a, (byte) 124);
          LoginPanel.field_L.advanceDialogs(true);
          while (IterableNodeHashTable.pollKeyboardEvent((byte) -72)) {
            LoginPanel.field_L.processKeyInput((byte) 86, IsaacRandom.field_b, MouseInputHandler.field_b);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var1), "kj.H(" + param0 + ')');
        }
    }

    final PcmStream firstChildStream() {
        MusicPatchNode var1 = (MusicPatchNode) (this.field_n.beginForward(true));
        if (var1 == null) {
          return null;
        }
        if (var1.field_C == null) {
          return this.nextChildStream();
        }
        return (PcmStream) ((Object) var1.field_C);
    }

    MusicPatchPcmStream(MidiPcmStream param0) {
        this.field_n = new IntrusiveDeque();
        this.field_m = new PcmStreamMixer();
        try {
          this.field_l = param0;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "kj.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_p = "Loading sound effects";
        field_q = new long[32];
    }
}
