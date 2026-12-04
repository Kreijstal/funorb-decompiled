/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class OpenGlMaterialEffect {
    OpenGlRenderer field_a;
    static TextureComponentLayout field_c;
    static FixedCapacityNodeCache field_b;

    abstract void refreshEffectState(int param0, boolean param1);

    abstract void updateEffectParameters(byte param0, int param1, int param2);

    abstract void disableEffect(byte param0);

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 < 7) {
          field_c = (TextureComponentLayout) null;
          field_b = null;
          return;
        }
        field_b = null;
    }

    OpenGlMaterialEffect(OpenGlRenderer param0) {
        try {
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "hh.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    abstract void bindEffectTexture(int param0, int param1, FixedFunctionOpenGlTexture param2);

    final static void drawMenuViewportComposite(int param0, GraphicsRenderer param1) {
        try {
          RenderStateStack var2 = HardwareVertexLayout.getRendererStateSnapshot(param1, true);
          if (param0 != 255) {
            field_b = (FixedCapacityNodeCache) null;
          }
          int var3 = DropTargetWidgetContainer.field_u;
          int var4 = NetworkArchiveRequest.field_w;
          int var5 = 0;
          int var6 = 0;
          param1.fillRectAlpha(var4, var3, var6, -5782, -65281, var5);
          var2.pushClip(var3 + var5, var5, var4 + var6, var6, 70);
          param1.copyPixels(0, var6, SoftwareRasterizer.stride, var4, SoftwareRasterizer.framebuffer, var6 * SoftwareRasterizer.stride, SoftwareRasterizer.stride);
          var2.popRenderState(true);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "hh.R(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void configureOverlayRowMetrics(int param0, int param1, int param2, int param3, int param4) {
        LoginPanel.field_u = param1;
        if (param2 < -52) {
          TextureFilter.field_b = param3;
          FrameTimer.field_b = param4;
          FramePresentationException.field_h = param0;
          return;
        }
        GraphicsRenderer var6 = (GraphicsRenderer) null;
        OpenGlMaterialEffect.drawMenuViewportComposite(-76, (GraphicsRenderer) null);
        TextureFilter.field_b = param3;
        FrameTimer.field_b = param4;
        FramePresentationException.field_h = param0;
    }

    abstract void enableEffect(boolean param0, boolean param1);

    final static int countSetBits(int param0, int param1) {
        param1 = (param1 & 1431655765) + ((param1 & -1431655765) >>> 1);
        if (param0 == 0) {
          param1 = (param1 >>> 2 & -214748365) + (param1 & 858993459);
          param1 = param1 + (param1 >>> 4) & 252645135;
          param1 = param1 + (param1 >>> 8);
          param1 = param1 + (param1 >>> 16);
          return 255 & param1;
        }
        return -114;
    }

    final static void initializeArchiveNetwork(int param0, String param1, int param2, int param3, byte param4, SystemTaskService param5, int param6, int param7, int param8) {
        RendererManager.field_f = param2;
        IntKeyLookup.field_b = param3;
        SoundCache.field_e = param8;
        OpenGlDisplayListBlock.field_c = param7;
        if (param4 != -36) {
          return;
        }
        try {
          OpenGlNormalMapGenerator.field_d = param5;
          LogoIntroAndResourceState.field_g = param6;
          AlphaWidgetContainer.field_x = param1;
          HardwareTurbulenceVolume.field_s = param0;
          MaskedPasswordFieldPainter.field_r = (ArchiveNetworkClient) ((Object) new SocketArchiveNetworkClient());
          ConfirmedEmailAvailabilityValidator.field_m = new DiskCacheWorker(param5);
          OpenGlClientVertexSource.field_c = new ArchiveSourceManager(MaskedPasswordFieldPainter.field_r, ConfirmedEmailAvailabilityValidator.field_m);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "hh.P(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    final static boolean hasVertexFlag256(int param0, int param1, int param2) {
        if (param0 == 0) {
          return (param1 & 256) != 0 ? true : false;
        }
        field_b = (FixedCapacityNodeCache) null;
        return (param1 & 256) != 0 ? true : false;
    }

    final static int[][] generatePerlinGrid(byte param0, int param1, int param2, boolean param3, int param4, float param5, int param6, int param7, int param8) {
        int var13 = AceOfSkies.obfuscationControl ? 1 : 0;
        int[][] var16 = new int[param4][param2];
        int[][] var15 = var16;
        int[][] var14 = var15;
        int[][] var9 = var14;
        PerlinNoiseGenerator var10 = new PerlinNoiseGenerator();
        var10.field_j = (int)(param5 * 4096.0f);
        var10.field_h = param6;
        var10.field_q = param8;
        int var11 = 119 % ((2 - param0) / 58);
        var10.field_s = param1;
        var10.field_n = param3 ? true : false;
        var10.initializeNoiseGenerator(1);
        SpriteWidthAndTextureCoordinateState.initializeNormalizedTextureCoordinates(param4, param2, (byte) 37);
        for (int var12 = 0; param4 > var12; var12++) {
          var10.fillNoiseRow(true, var16[var12], var12);
        }
        return var9;
    }

    abstract boolean isEffectSupported(byte param0);

    static {
        field_c = new TextureComponentLayout(2);
        field_b = new FixedCapacityNodeCache(16);
    }
}
