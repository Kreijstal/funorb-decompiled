/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlTransparentWaterEffect extends RenderEffect {
    private HardwareOpenGlRenderer field_f;
    private HardwareWaterTextureResources field_g;
    private OpenGlAssemblyProgram field_h;

    final void bindEffectTexture(int param0, int param1, HardwareTexture param2) {
        try {
          if (param1 <= 66) {
            this.field_f = (HardwareOpenGlRenderer) null;
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "fm.I(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void refreshEffectState(boolean param0, boolean param1) {
        this.field_b.setActiveTextureCombineOperations(Bzip2State.field_C, true, OpenGlEnvironmentWaterEffect.field_j);
        if (param0) {
          this.isEffectSupported(-33);
        }
    }

    final void enableEffect(boolean param0, byte param1) {
        jaggl.OpenGL.glBindProgramARB(34336, this.field_h.field_d);
        jaggl.OpenGL.glEnable(34336);
        this.field_b.setTextureColorSource((byte) 125, 0, ArchiveNetworkClient.field_i);
        if (param1 <= 2) {
          this.isEffectSupported(51);
        }
    }

    final void disableEffect(boolean param0) {
        if (param0) {
          this.field_b.setTextureColorSource((byte) 125, 0, CipherPacketBuffer.field_p);
          jaggl.OpenGL.glBindProgramARB(34336, 0);
          jaggl.OpenGL.glDisable(34820);
          jaggl.OpenGL.glDisable(34336);
          return;
        }
        this.field_g = (HardwareWaterTextureResources) null;
        this.field_b.setTextureColorSource((byte) 125, 0, CipherPacketBuffer.field_p);
        jaggl.OpenGL.glBindProgramARB(34336, 0);
        jaggl.OpenGL.glDisable(34820);
        jaggl.OpenGL.glDisable(34336);
    }

    final void updateEffectParameters(int param0, int param1, int param2) {
        if (param0 == 1786747298) {
          if (!this.field_g.field_e) {
            int var4_int = 16 * (this.field_b.field_r % 4000) / 4000;
            this.field_b.setActiveTextureBinding(this.field_g.field_i[var4_int], -9135);
            jaggl.OpenGL.glProgramLocalParameter4fARB(34336, 0, 0.0f, 0.0f, 0.0f, 1.0f);
          } else {
            float var4 = (float)(this.field_b.field_r % 4000) / 4000.0f;
            this.field_b.setActiveTextureBinding(this.field_g.field_f, -9135);
            jaggl.OpenGL.glProgramLocalParameter4fARB(34336, 0, var4, 0.0f, 0.0f, 1.0f);
          }
          return;
        }
        this.field_f = (HardwareOpenGlRenderer) null;
        if (!this.field_g.field_e) {
          int var4_intLifetime1 = 16 * (this.field_b.field_r % 4000) / 4000;
          this.field_b.setActiveTextureBinding(this.field_g.field_i[var4_intLifetime1], -9135);
          jaggl.OpenGL.glProgramLocalParameter4fARB(34336, 0, 0.0f, 0.0f, 0.0f, 1.0f);
        } else {
          float var4Lifetime1 = (float)(this.field_b.field_r % 4000) / 4000.0f;
          this.field_b.setActiveTextureBinding(this.field_g.field_f, -9135);
          jaggl.OpenGL.glProgramLocalParameter4fARB(34336, 0, var4Lifetime1, 0.0f, 0.0f, 1.0f);
        }
    }

    final static void recordAchievementUnlock(int param0, byte param1, int param2) {
        int var3 = 1 << param2;
        if (param1 != 111) {
          return;
        }
        if ((var3 & DraggableWidgetContainer.field_D) != 0) {
          return;
        }
        DraggableWidgetContainer.field_D = DraggableWidgetContainer.field_D | var3;
        NativeResourceNodeBase.field_n = NativeResourceNodeBase.field_n | var3;
        MenuScreen.field_g.addLast(92, new IntegerPayloadNode(param2));
        if (!FullscreenFocusNoticeAndAudioState.field_a) {
          HardwareTextureCache.field_c.addLast(param1 + 6, new AchievementSubmission(param2, param0, NetworkGameClient.field_x, RenderStateStack.field_h, ContactUpdatesAndLoginState.field_b, GzipInflater.field_a - TextureProviderBase.score));
          if (param2 == 6) {
            MenuScreen.field_g.addLast(116, new IntegerPayloadNode(-1));
            OpenGlDisplayListBlock.registerInitialMenuScreen(true);
            return;
          }
          return;
        }
        if (param2 != 6) {
          return;
        }
        MenuScreen.field_g.addLast(116, new IntegerPayloadNode(-1));
        OpenGlDisplayListBlock.registerInitialMenuScreen(true);
    }

    OpenGlTransparentWaterEffect(HardwareOpenGlRenderer param0, ResourceArchive param1, HardwareWaterTextureResources param2) {
        super(param0);
        String stackIn_10_2 = null;
        String stackIn_13_2 = null;
        String stackIn_16_2 = null;
        try {
          this.field_g = param2;
          this.field_f = param0;
          if (param1 != null &&
            this.field_g.hasWaterNoiseTextures(false) &&
            this.field_f.field_Vc) {
            this.field_h = SoftwareDepthBuffer.createAssemblyProgram(true, 34336, param1.getFileByName("gl", (byte) -71, "transparent_water"), this.field_f);
            return;
          }
          this.field_h = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_9_0 = var4;
          StringBuilder stackIn_9_1 = new StringBuilder().append("fm.<init>(");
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
          StringBuilder stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final boolean isEffectSupported(int param0) {
        if (param0 == 3) {
          return null != this.field_h ? true : false;
        }
        this.field_h = (OpenGlAssemblyProgram) null;
        return null != this.field_h ? true : false;
    }

    static {
    }
}
