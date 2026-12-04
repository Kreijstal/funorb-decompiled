/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class GraphicsRenderer {
    static FixedPointOrientationSupport field_b;
    int field_c;
    TextureProvider field_a;

    final void releaseRendererSharedScratch(int param0) throws FramePresentationException {
        this.presentFrameAt(0, 0);
        if (param0 >= -3) {
          field_b = (FixedPointOrientationSupport) null;
        }
    }

    abstract void copyFrontBufferToBack();

    private final static GraphicsRenderer createNativeSoftwareRenderer(java.awt.Canvas param0, int param1, TextureProvider param2, int param3, byte param4) {
        String stackIn_5_2 = null;
        String stackIn_8_2 = null;
        try {
          int var5_int = -65 % ((4 - param4) / 50);
          NativeSoftwareRenderer stackIn_1_0 = new NativeSoftwareRenderer(param0, param2, param3, param1);
          return (GraphicsRenderer) ((Object) stackIn_1_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_4_0 = var5;
          StringBuilder stackIn_4_1 = new StringBuilder().append("ha.D(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          StringBuilder stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    abstract int getNearClipDistance();

    final void drawRectOutlineAlpha(int argb, int height, int y, int width, int x, int obfuscationGuard) {
        if (obfuscationGuard != 3105) {
          return;
        }
        this.drawRectOutline(x, y, width, height, argb, 1);
    }

    abstract void drawLine(int x1, int y1, int x2, int y2, int argb, int blendMode);

    abstract void setDepthRange(int param0, int param1);

    final synchronized static GraphicsRenderer createRendererForBackend(int param0, ResourceArchive param1, int param2, java.awt.Canvas param3, int param4, int param5, int param6, TextureProvider param7) {
        String stackIn_20_2 = null;
        String stackIn_23_2 = null;
        String stackIn_26_2 = null;
        try {
          if (param2 == 0) {
            GraphicsRenderer stackIn_2_0 = SingleChildWidgetContainer.createSoftwareRenderer(16, param7, param3, param6, param0);
            return stackIn_2_0;
          }
          if (2 == param2) {
            GraphicsRenderer stackIn_6_0 = GraphicsRenderer.createNativeSoftwareRenderer(param3, param6, param7, param0, (byte) -64);
            return stackIn_6_0;
          }
          if (param2 == 1) {
            GraphicsRenderer stackIn_9_0 = FullscreenNoticeType.createLegacyOpenGlRenderer(param3, (byte) 66, param4, param7);
            return stackIn_9_0;
          }
          if (param2 == param5) {
            GraphicsRenderer stackIn_12_0 = OpenGlPbuffer.createHardwareOpenGlRenderer(-70, param7, param3, param1, param4);
            return stackIn_12_0;
          }
          if (param2 != 3) {
            throw new IllegalArgumentException("UM");
          }
          GraphicsRenderer stackIn_15_0 = Direct3DRendererFactory.createDirect3DRenderer((byte) 1, param4, param3, param1, param7);
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var8 = decompiledCaughtException;
          RuntimeException stackIn_19_0 = var8;
          StringBuilder stackIn_19_1 = new StringBuilder().append("ha.N(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          StringBuilder stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          StringBuilder stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    abstract void setClip(int left, int top, int right, int bottom);

    abstract void bindFramebuffer(Framebuffer param0);

    abstract int[] getProjectionParameters();

    abstract boolean supportsGraphicsHeaps();

    abstract void fillRect(int x, int y, int width, int height, int argb, int blendMode);

    abstract void selectGraphicsHeap(GraphicsMemoryHeap param0);

    abstract void restoreDefaultFramebuffer();

    abstract DepthBuffer createDepthBuffer(int param0, int param1);

    final void drawLineWithReorderedCoordinates(int param0, int param1, int param2, int param3, int param4, int param5) {
        this.drawLine(param1, param0, param2, param4, param3, param5);
    }

    abstract RendererBitmapFont createFont(BitmapFontMetrics metrics, SpriteData[] glyphSprites, boolean param2);

    abstract void setProjectionParameters(int param0, int param1, int param2, int param3);

    abstract void drawRectOutline(int x, int y, int width, int height, int argb, int blendMode);

    abstract Framebuffer createFramebuffer(ColorBuffer param0, DepthBuffer param1);

    final void clearRendererSlotInUse(int param0) {
        OpenGlShaderObject.field_f[this.field_c] = false;
        if (param0 != -9) {
          this.supportsFloatingPointTextures();
        }
        this.releaseRendererResources();
    }

    final RenderSprite createSpriteFromArgbPixels(int param0, int param1, int[] param2, int param3, int param4, int param5) {
        String stackIn_5_2 = null;
        try {
          int var7_int = -44 % ((param0 - 43) / 53);
          RenderSprite stackIn_1_0 = this.createArgbSprite(param2, param3, param5, param4, param1, true);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var7 = decompiledCaughtException;
          RuntimeException stackIn_4_0 = var7;
          StringBuilder stackIn_4_1 = new StringBuilder().append("ha.M(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    abstract RenderSprite createArgbSprite(int[] pixels, int offset, int stride, int width, int height, boolean param5);

    abstract void getClip(int[] bounds);

    final void drawHorizontalLineAlpha(int y, int argb, int obfuscationGuard, int x, int length) {
        if (obfuscationGuard != 28321) {
          return;
        }
        this.drawHorizontalLine(x, y, length, argb, 1);
    }

    abstract void copyPixels(int x, int y, int width, int height, int[] pixels, int offset, int stride);

    abstract void intersectClip(int left, int top, int right, int bottom);

    final static void changeMusicTrack(MusicTrack param0, byte param1, boolean param2, int param3) {
        String stackIn_19_2 = null;
        try {
          int var4_int = -3 / ((param1 - 13) / 46);
          if (null != DualLinkNode.field_e) {
            InstrumentEnvelope.switchMidiScore(1000000, param3, param2, 1048576, param0);
          }
          if (SoftwareViewportPanel.field_d != null) {
            Object var5 = MusicPatchPcmStream.field_m;
            synchronized (var5) {
              SoftwareViewportPanel.field_d.setChannelGain((byte) -116, param3, -1);
              if (param0 == MusicAndSampleBankState.field_c) {
                return;
              }
              SoftwareViewportPanel.field_d.stopPlayback(-126);
              MusicPatchPcmStream.field_m.flushAndMarkDrainCheck();
              MusicAndSampleBankState.field_c = param0;
              if (null != MusicAndSampleBankState.field_c) {
                SoftwareViewportPanel.field_d.playTrack(param2, -2029711608, MusicAndSampleBankState.field_c);
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          Throwable decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = (RuntimeException) (Object) decompiledCaughtException;
          RuntimeException stackIn_18_0 = var4;
          StringBuilder stackIn_18_1 = new StringBuilder().append("ha.PA(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    abstract void releaseRendererResources();

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          GraphicsRenderer.clearStaticReferences(false);
        }
        field_b = null;
    }

    abstract int getFarClipDistance();

    abstract GraphicsMemoryHeap createGraphicsHeap(int param0);

    abstract void drawHorizontalLine(int x, int y, int length, int argb, int blendMode);

    protected void finalize() {
        this.clearRendererSlotInUse(-9);
    }

    abstract void advanceRendererTime(int param0);

    abstract void presentFrameAt(int param0, int param1) throws FramePresentationException;

    void bindSpriteTarget(RenderSprite param0, boolean param1) {
        try {
          this.bindFramebuffer(this.createFramebuffer(param0, param1 ? this.createDepthBuffer(param0.getWidth(), param0.getHeight()) : null));
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ha.R(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    abstract RenderSprite createSprite(SpriteData data, boolean preferIndexed);

    abstract boolean supportsFloatingPointTextures();

    final void fillRectAlpha(int height, int width, int y, int obfuscationGuard, int argb, int x) {
        this.fillRect(x, y, width, height, argb, 1);
        if (obfuscationGuard != -5782) {
          this.getFarClipDistance();
        }
    }

    GraphicsRenderer(TextureProvider param0) {
        try {
          this.field_a = param0;
          int var2_int = -1;
          for (int var3 = 0; var3 < 8; var3++) {
            if (!OpenGlShaderObject.field_f[var3]) {
              var2_int = var3;
              OpenGlShaderObject.field_f[var3] = true;
              break;
            }
          }
          if (var2_int == -1) {
            throw new IllegalStateException("NFTI");
          }
          this.field_c = var2_int;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ha.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = new FixedPointOrientationSupport();
    }
}
