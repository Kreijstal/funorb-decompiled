/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlFramebuffer implements FramebufferBinding {
    private int field_f;
    private int field_a;
    private int field_d;
    private int field_b;
    private FramebufferAttachment[] field_g;
    private OpenGlRenderer field_e;
    private int field_c;
    private int field_h;

    public final void unbindFramebuffer(int param0) {
        jaggl.OpenGL.glBindFramebufferEXT(36160, 0);
        if (param0 != 10383) {
          this.field_e = (OpenGlRenderer) null;
        }
        this.field_a = this.field_a & -5;
        this.field_c = this.getActiveFramebufferTarget(-15395);
    }

    private final void attachTextureImageWithDimensions(int param0, int param1, int param2, LegacyOpenGlTexture2D param3) {
        String stackIn_13_2 = null;
        try {
          if (-1 == this.field_c) {
            throw new RuntimeException();
          }
          int var5_int = 1 << param2;
          if (param0 == (~var5_int & this.field_b)) {
            this.field_f = param3.field_k;
            this.field_h = param3.field_m;
          } else if (this.field_h != param3.field_m ||
            param3.field_k != this.field_f) {
            throw new RuntimeException();
          }
          param3.attachTextureToFramebuffer(RenderStateSnapshot.field_f[param2], param0 + 0, param1, this.field_c);
          this.field_g[param2] = (FramebufferAttachment) ((Object) param3);
          this.field_b = this.field_b | var5_int;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException runtimeException = decompiledCaughtException;
          RuntimeException stackIn_12_0 = runtimeException;
          StringBuilder stackIn_12_1 = new StringBuilder().append("wj.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void drawStartupLogoMeshes(byte param0) {
        int var19 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          MouseWheelInput.field_e = new int[]{0, 0, -8144, 65536, 0, 0, 0, -65536, 0, 0, 0, 65536};
          int var1_int = NetworkArchiveRequest.field_y.length;
          int[] var22 = new int[var1_int];
          int[] var21 = var22;
          int[] var2 = var21;
          for (int var3 = 0; var3 < var1_int; var3++) {
            ModelMeshGeometry var4_ref_wu = NetworkArchiveRequest.field_y[var3];
            var4_ref_wu.recomputeModelBounds(32767);
            CommonUiAssetLoader.updateStartupLogoPieceTransform(0, var3);
            int var5 = var4_ref_wu.field_b + var4_ref_wu.field_N >> 1;
            int var6 = var4_ref_wu.field_h + var4_ref_wu.field_J >> 1;
            int var7 = var4_ref_wu.field_A + var4_ref_wu.field_s >> 1;
            int var8 = MouseWheelInput.field_e[9] >> 2;
            int var9 = MouseWheelInput.field_e[10] >> 2;
            int var10_int = MouseWheelInput.field_e[11] >> 2;
            int var11 = var10_int * PacketBuffer.field_k[5] + var8 * PacketBuffer.field_k[3] + PacketBuffer.field_k[4] * var9 >> 14;
            int var12 = var9 * PacketBuffer.field_k[7] + var8 * PacketBuffer.field_k[6] + var10_int * PacketBuffer.field_k[8] >> 14;
            int var13 = var8 * PacketBuffer.field_k[9] + PacketBuffer.field_k[10] * var9 + var10_int * PacketBuffer.field_k[11] >> 14;
            var2[var3] = var11 * var5 - (-(var12 * var6) - var7 * var13) >> 16;
          }
          int var3Lifetime1 = MouseWheelInput.field_e[9] >> 8;
          int var4 = MouseWheelInput.field_e[10] >> 8;
          int var5Lifetime1 = MouseWheelInput.field_e[11] >> 8;
          int var6Lifetime1 = SoftwareRendererThreadContext.field_c << 4;
          int var7Lifetime1 = 0;
          int var8Lifetime1 = FlightMusicTrackBank.sampleFixedPointSine(var6Lifetime1, -4097) >> 8;
          int var9Lifetime1 = HardwareAnimatedVolumeEffect.sampleFixedPointCosine(-108, var6Lifetime1) >> 8;
          if (EndGameCaptionState.field_b != -1 &&
            -1 != HardwareUnlitEffect.field_g) {
            var7Lifetime1 = -320 + EndGameCaptionState.field_b;
            var9Lifetime1 = -128;
            var8Lifetime1 = 240 - HardwareUnlitEffect.field_g;
          }
          double var10 = 256.0 / Math.sqrt((double)(var7Lifetime1 * var7Lifetime1 + var8Lifetime1 * var8Lifetime1 + var9Lifetime1 * var9Lifetime1));
          var8Lifetime1 = (int)((double)var8Lifetime1 * var10);
          var7Lifetime1 = (int)((double)var7Lifetime1 * var10);
          var9Lifetime1 = (int)((double)var9Lifetime1 * var10);
          if (param0 > -106) {
            CrossfadingMidiPcmStream var20 = (CrossfadingMidiPcmStream) null;
            OpenGlFramebuffer.initializeClientAudioOutputs(-122, (SystemTaskService) null, (java.awt.Component) null, 3, true, (CrossfadingMidiPcmStream) null, -104, 35);
          }
          int var12Lifetime1 = var7Lifetime1 - var3Lifetime1;
          int var13Lifetime1 = -var4 + var8Lifetime1;
          int var14 = var9Lifetime1 - var5Lifetime1;
          double var10Lifetime1 = 256.0 / Math.sqrt((double)(var14 * var14 + (var12Lifetime1 * var12Lifetime1 + var13Lifetime1 * var13Lifetime1)));
          var13Lifetime1 = (int)((double)var13Lifetime1 * var10Lifetime1);
          var12Lifetime1 = (int)((double)var12Lifetime1 * var10Lifetime1);
          var14 = (int)((double)var14 * var10Lifetime1);
          for (int var15 = 0; NetworkArchiveRequest.field_y.length > var15; var15++) {
            int var16 = 0;
            for (int var17_int = 1; NetworkArchiveRequest.field_y.length > var17_int; var17_int++) {
              if (var22[var16] < var22[var17_int]) {
                var16 = var17_int;
              }
            }
            var22[var16] = -2147483648;
            ModelMeshGeometry var17 = NetworkArchiveRequest.field_y[var16];
            CommonUiAssetLoader.updateStartupLogoPieceTransform(0, var16);
            for (int var18 = 0; 3 > var18; var18++) {
              PacketBuffer.field_k[var18] = PacketBuffer.field_k[var18] + PrimitiveTopology.field_a[var15][var18];
            }
            ConnectionStage.projectStartupMeshVertices(var17, MouseWheelInput.field_e, 45, true, false, PacketBuffer.field_k, false);
            DraggableWidgetContainer.drawLitStartupMeshFaces(var14, var8Lifetime1, var13Lifetime1, var12Lifetime1, var9Lifetime1, 255, var7Lifetime1, var17);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var1 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1), "wj.N(" + param0 + ')');
        }
    }

    final void detachAttachment(int param0, byte param1) {
        if (null != this.field_g[param0]) {
          this.field_g[param0].detachFramebufferAttachment((byte) 11);
        }
        if (param1 > -17) {
          this.field_f = -115;
        }
        this.field_b = this.field_b & ~(1 << param0);
        this.field_g[param0] = null;
    }

    private final int getActiveFramebufferTarget(int param0) {
        if (0 != (this.field_a & 4)) {
          return 36160;
        }
        if ((this.field_a & 2) != 0) {
          return 36009;
        }
        if (0 != (this.field_a & 1)) {
          return 36008;
        }
        if (param0 != -15395) {
          this.bindReadFramebuffer((byte) -77);
        }
        return -1;
    }

    public final void bindFramebuffer(int param0) {
        jaggl.OpenGL.glBindFramebufferEXT(36160, this.field_d);
        this.field_a = this.field_a | 4;
        if (param0 != -19065) {
          return;
        }
        this.field_c = this.getActiveFramebufferTarget(-15395);
    }

    public final void bindReadFramebuffer(byte param0) {
        jaggl.OpenGL.glBindFramebufferEXT(36008, this.field_d);
        this.field_a = this.field_a | 1;
        if (param0 <= 79) {
          return;
        }
        this.field_c = this.getActiveFramebufferTarget(-15395);
    }

    final void attachTextureImage(int param0, LegacyOpenGlTexture2D param1, int param2) {
        if (param2 != -5531) {
          return;
        }
        try {
          this.attachTextureImageWithDimensions(0, 0, param0, param1);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "wj.J(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void attachRenderbuffer(OpenGlRenderbuffer param0, int param1, byte param2) {
        String stackIn_14_2 = null;
        try {
          if (this.field_c == -1) {
            throw new RuntimeException();
          }
          int var4_int = 1 << param1;
          if ((this.field_b & ~var4_int) == 0) {
            this.field_h = param0.field_u;
            this.field_f = param0.field_v;
          } else if (this.field_h != param0.field_u ||
            this.field_f != param0.field_v) {
            throw new RuntimeException();
          }
          param0.attachRenderbufferToFramebuffer(this.field_c, -12658, RenderStateSnapshot.field_f[param1]);
          this.field_g[param1] = (FramebufferAttachment) ((Object) param0);
          this.field_b = this.field_b | var4_int;
          if (param2 != 119) {
            this.field_h = -18;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_13_0 = var4;
          StringBuilder stackIn_13_1 = new StringBuilder().append("wj.K(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public final void bindDrawFramebuffer(int param0) {
        jaggl.OpenGL.glBindFramebufferEXT(36009, this.field_d);
        if (param0 != -1122) {
          this.field_a = 59;
        }
        this.field_a = this.field_a | 2;
        this.field_c = this.getActiveFramebufferTarget(-15395);
    }

    protected final void finalize() throws Throwable {
        this.field_e.queueFramebufferDeletion((byte) -85, this.field_d);
        super.finalize();
    }

    final static void initializeClientAudioOutputs(int param0, SystemTaskService param1, java.awt.Component param2, int param3, boolean param4, CrossfadingMidiPcmStream param5, int param6, int param7) {
        try {
          AudioOutput.configureAudio(param3, param4, 10);
          MusicPatchPcmStream.field_m = AudioOutput.createOutput(param1, param2, 0, param6);
          RendererBitmapFont.field_a = AudioOutput.createOutput(param1, param2, 1, param7);
          GameAudioAndLoadingImageState.pcmMixer = new PcmStreamMixer();
          int var8_int = -86 % ((param0 + 12) / 37);
          Vector2.field_c = param7;
          RendererBitmapFont.field_a.setRootStream(GameAudioAndLoadingImageState.pcmMixer);
          DualLinkNode.field_e = param5;
          DualLinkNode.field_e.setVolume((byte) 125, RendererManager.field_c);
          MusicPatchPcmStream.field_m.setRootStream(DualLinkNode.field_e);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "wj.H(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ',' + param6 + ',' + param7 + ')');
        }
    }

    final boolean isFramebufferComplete(byte param0) {
        int var2 = jaggl.OpenGL.glCheckFramebufferStatusEXT(this.field_c);
        if (param0 != -64) {
          return true;
        }
        if (var2 != 36053) {
          return false;
        }
        return true;
    }

    public final void unbindDrawFramebuffer(byte param0) {
        jaggl.OpenGL.glBindFramebufferEXT(36009, 0);
        this.field_a = this.field_a & -3;
        int var2 = -33 / ((-88 - param0) / 38);
        this.field_c = this.getActiveFramebufferTarget(-15395);
    }

    final static void resetArchiveConnectionErrors(int param0) {
        MaskedPasswordFieldPainter.field_r.field_j = 0;
        MaskedPasswordFieldPainter.field_r.field_e = 0;
        if (param0 <= 74) {
          return;
        }
    }

    public final void unbindReadFramebuffer(byte param0) {
        if (param0 <= 65) {
          this.field_h = 108;
        }
        jaggl.OpenGL.glBindFramebufferEXT(36008, 0);
        this.field_a = this.field_a & -2;
        this.field_c = this.getActiveFramebufferTarget(-15395);
    }

    OpenGlFramebuffer(OpenGlRenderer param0) {
        this.field_a = 0;
        this.field_c = -1;
        this.field_g = new FramebufferAttachment[9];
        try {
          if (!param0.field_A) {
            throw new IllegalStateException("");
          }
          this.field_e = param0;
          jaggl.OpenGL.glGenFramebuffersEXT(1, PointerListenerState.field_c, 0);
          this.field_d = PointerListenerState.field_c[0];
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "wj.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
