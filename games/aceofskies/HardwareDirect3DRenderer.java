/*
 * Decompiled by CFR-JS 0.4.0.
 */
public final class HardwareDirect3DRenderer extends HardwareRenderer {
    private boolean[] field_sc;
    boolean field_rc;
    private jagdx.IDirect3DVertexShader field_zc;
    private boolean[] field_Qc;
    boolean field_Dc;
    private jagdx.D3DPRESENT_PARAMETERS field_Pc;
    private int field_Kc;
    private static int[] field_uc;
    private jagdx.IDirect3D field_wc;
    jagdx.D3DCAPS field_Bc;
    jagdx.IDirect3DDevice field_Rc;
    boolean field_Gc;
    private boolean[] field_Lc;
    private Direct3DSwapChainTarget field_xc;
    private TextureFilter[] field_Oc;
    private static float[] field_Sc;
    private boolean[] field_Ac;
    private int[] field_Cc;
    private boolean field_Mc;
    private jagdx.D3DLIGHT field_yc;
    private static int[] field_Jc;
    jagdx.GeometryBuffer field_vc;
    private jagdx.D3DLIGHT field_Nc;
    private jagdx.D3DLIGHT field_Fc;
    jagdx.PixelBuffer field_Ec;
    private int field_Hc;
    jaclib.peer.PeerReferenceTracker field_Ic;
    private int field_tc;

    final void bindVertexStream(int param0, HardwareVertexBuffer param1, int param2) {
        Direct3DVertexBuffer var4 = (Direct3DVertexBuffer) (param1);
        this.field_Rc.SetStreamSource(param2, var4.buffer, 0, var4.getVertexStride(param0));
    }

    final HardwareVolumeTexture createVolumeTextureFromBytes(int param0, int param1, int param2, TextureComponentLayout param3, int param4, byte[] param5) {
        if (param1 > -93) {
          this.field_Qc = (boolean[]) null;
        }
        return (HardwareVolumeTexture) ((Object) new Direct3DVolumeTexture(this, param3, param2, param0, param4, param5));
    }

    private final static boolean chooseDirect3dPresentationFormats(int param0, jagdx.D3DPRESENT_PARAMETERS param1, byte param2, int param3, int param4, jagdx.IDirect3D param5) {
        int var6 = 0;
        int var7 = 0;
        int var9 = -92 % ((67 - param2) / 45);
        int var8 = 0;
        try {
          jagdx.D3DDISPLAYMODE var13 = new jagdx.D3DDISPLAYMODE();
          jagdx.D3DDISPLAYMODE var14 = var13;
          if (jagdx.HResult.failed(-1, param5.getAdapterDisplayMode(param4, var14))) {
            return false;
          }
          scanLoop1: while (true) {
            if (0 <= param0) {
              if (1 != param0) {
                var8 = param0 + 0;
                for (int var11 = 0; var11 < field_Jc.length; var11++) {
                  if (0 == param5.CheckDeviceType(param4, param3, var13.Format, field_Jc[var11], true) &&
                    param5.CheckDeviceFormat(param4, param3, var13.Format, 1, 1, field_Jc[var11]) == 0 && (param0 == 0 ||
                    0 == param5.CheckDeviceMultiSampleType(param4, param3, field_Jc[var11], true, var8))) {
                    for (int var12 = 0; field_uc.length > var12; var12++) {
                      if (param5.CheckDeviceFormat(param4, param3, var13.Format, 2, 1, field_uc[var12]) == 0 &&
                        param5.CheckDepthStencilMatch(param4, param3, var13.Format, field_Jc[var11], field_uc[var12]) == 0 && (param0 == 0 ||
                        param5.CheckDeviceMultiSampleType(param4, param3, field_uc[var11], true, var8) == 0)) {
                        var7 = field_Jc[var11];
                        var6 = field_uc[var12];
                        break scanLoop1;
                      }
                    }
                  }
                }
              }
              param0--;
              continue;
            }
            break;
          }
          if (param0 >= 0 &&
            var7 != 0 &&
            var6 != 0) {
            param1.MultiSampleType = var8;
            param1.AutoDepthStencilFormat = var6;
            param1.BackBufferFormat = var7;
            param1.MultiSampleQuality = 0;
            return true;
          }
          return false;
        } catch (java.lang.Throwable decompiledCaughtParameter0) {
          Throwable decompiledCaughtException = decompiledCaughtParameter0;
          Throwable var10 = decompiledCaughtException;
          return false;
        }
    }

    final void bindPixelShader(int param0, jagdx.IDirect3DPixelShader param1) {
        int var3 = -25 / ((param0 + 55) / 42);
        this.field_Rc.SetPixelShader(param1);
    }

    final void applyScissorRectangle(int param0) {
        int var2 = -74 / ((27 - param0) / 38);
        this.field_Rc.SetScissorRect(this.field_Rb + this.field_R, this.field_Nb + this.field_Ib, this.field_gc, this.field_V);
    }

    final void copyPixels(int x, int y, int width, int height, int[] pixels, int offset, int stride) {
        jagdx.IDirect3DSurface var12 = this.field_Rc.getRenderTargetSurface(0);
        jagdx.IDirect3DSurface var9 = this.field_Rc.createRenderTargetSurface(width, height, 21, 0, 0, true);
        if (jagdx.HResult.succeeded((byte) 93, var9.LockRect(0, 0, width, height, 0, this.field_Ec))) {
          if (stride == 0) {
            stride = width;
          }
          int var10 = this.field_Ec.getRowPitch();
          if (stride == width &&
            var10 == 4 * width) {
            this.field_Ec.putInts(pixels, offset, 0, width * height);
          } else {
            for (int var11 = 0; var11 < height; var11++) {
              this.field_Ec.putInts(pixels, stride * var11 + offset, var10 * var11, width);
            }
          }
          var9.UnlockRect();
        }
        this.field_Rc.StretchRect(var9, 0, 0, width, height, var12, x, y, width, height, 0);
        var9.getComObjectAddress(1618);
        var12.getComObjectAddress(1618);
    }

    final void applyDirectionalLightPositions(int param0) {
        this.field_Nc.SetDirection(-this.field_Jb[0], -this.field_Jb[1], -this.field_Jb[2]);
        this.field_yc.SetDirection(-this.field_Gb[param0], -this.field_Gb[1], -this.field_Gb[2]);
        this.field_Mc = false;
    }

    final Object prepareCanvasSurface(int param0, java.awt.Canvas param1) {
        if (param0 == -15083) {
          return null;
        }
        this.createMaterialEffect(26, (byte) 42);
        return null;
    }

    final void bindVertexShader(jagdx.IDirect3DVertexShader param0, int param1) {
        this.field_zc = param0;
        if (param1 != 5243) {
          this.field_vc = (jagdx.GeometryBuffer) null;
        }
        this.field_Rc.SetVertexShader(param0);
        this.applyTextureTransform(-119);
    }

    final void applyFogEnabled(boolean param0) {
        jagdx.IDirect3DDevice stackIn_4_0 = this.field_Rc;
        int stackIn_4_1 = 28;
        boolean stackIn_5_2 = (this.field_I) && (this.field_o) && (this.field_p >= 0);
        ((jagdx.IDirect3DDevice) (Object) stackIn_4_0).setBooleanRenderState(stackIn_4_1, stackIn_5_2);
        if (param0) {
          this.field_Fc = (jagdx.D3DLIGHT) null;
        }
    }

    final void presentFrameAt(int param0, int param1) throws FramePresentationException {
        this.field_Rc.EndScene();
        if (!this.field_xc.hasSwapChain(false)) {
          int fieldTemp$1 = this.field_Hc + 1;
          this.field_Hc = this.field_Hc + 1;
          if (fieldTemp$1 > 50) {
            throw new FramePresentationException();
          }
          boolean discarded$2 = this.tryResetDirect3dDevice(true);
        } else {
          this.field_Hc = 0;
          if (jagdx.HResult.failed(-1, this.field_xc.presentSwapChain(0, -96))) {
            boolean discarded$3 = this.tryResetDirect3dDevice(true);
          }
        }
        this.field_Rc.BeginScene();
    }

    final void initializeRenderPipelineState(int param0) {
        for (int var2 = 0; var2 < this.field_h; var2++) {
          this.field_Rc.SetSamplerState(var2, 7, 0);
          this.field_Rc.SetSamplerState(var2, 6, 2);
          this.field_Rc.SetSamplerState(var2, 5, 2);
          this.field_Rc.SetSamplerState(var2, 1, 1);
          this.field_Rc.SetSamplerState(var2, 2, 1);
          this.field_Oc[var2] = CachedArchiveProvider.field_A;
          boolean[] var3 = this.field_Qc;
          int var4 = var2;
          this.field_sc[var2] = true;
          var3[var4] = true;
          this.field_Ac[var2] = false;
          this.field_Cc[var2] = 0;
        }
        this.field_Rc.SetTextureStageState(0, 6, 1);
        this.field_Rc.SetRenderState(9, 2);
        this.field_Rc.SetRenderState(23, 4);
        this.field_Rc.SetRenderState(25, 5);
        int var2Lifetime1 = 39 / ((param0 + 65) / 51);
        this.field_Rc.SetRenderState(24, 0);
        this.field_Rc.SetRenderState(22, 2);
        this.field_Rc.SetRenderState(147, 1);
        this.field_Rc.SetRenderState(145, 1);
        this.field_Rc.setFloatRenderState(38, 0.949999988079071f);
        this.field_Rc.SetRenderState(140, 3);
        this.field_Nc.SetType(3);
        this.field_yc.SetType(3);
        this.field_Fc.SetType(1);
        this.field_Mc = false;
        super.initializeRenderPipelineState(1);
    }

    final void bindTextureAndFilter(Direct3DTexture param0, byte param1) {
        int stackIn_9_3;
        int stackIn_20_3;
        this.field_Rc.SetTexture(this.field_F, param0.getDirect3DTextureHandle(110));
        int var3 = -65 % ((param1 - 26) / 32);
        if (this.field_Oc[this.field_F] != param0.field_a) {
          int var4 = HardwareDirect3DRenderer.getDirect3dTextureFilter(param0.field_a, 2);
          this.field_Rc.SetSamplerState(this.field_F, 6, var4);
          this.field_Rc.SetSamplerState(this.field_F, 5, var4);
          this.field_Oc[this.field_F] = param0.field_a;
          boolean stackIn_13_0 = !(param0.field_b);
          boolean stackIn_16_1 = !(this.field_Ac[this.field_F]);
          if (stackIn_13_0 != stackIn_16_1) {
            jagdx.IDirect3DDevice stackIn_19_0 = this.field_Rc;
            int stackIn_19_1 = this.field_F;
            int stackIn_19_2 = 7;
            if (!param0.field_b) {
              stackIn_20_3 = 0;
            } else {
              stackIn_20_3 = HardwareDirect3DRenderer.getDirect3dTextureFilter(param0.field_a, 2);
            }
            ((jagdx.IDirect3DDevice) (Object) stackIn_19_0).SetSamplerState(stackIn_19_1, stackIn_19_2, stackIn_20_3);
            this.field_Ac[this.field_F] = param0.field_b;
          }
        } else {
          int stackIn_4_0 = (this.field_Ac[this.field_F]) ? 0 : 1;
          if (stackIn_4_0 == (param0.field_b ? 1 : 0)) {
            jagdx.IDirect3DDevice stackIn_8_0 = this.field_Rc;
            int stackIn_8_1 = this.field_F;
            int stackIn_8_2 = 7;
            if (!param0.field_b) {
              stackIn_9_3 = 0;
            } else {
              stackIn_9_3 = HardwareDirect3DRenderer.getDirect3dTextureFilter(param0.field_a, 2);
            }
            ((jagdx.IDirect3DDevice) (Object) stackIn_8_0).SetSamplerState(stackIn_8_1, stackIn_8_2, stackIn_9_3);
            this.field_Ac[this.field_F] = param0.field_b;
          }
        }
        if (!this.field_Lc[this.field_F]) {
          this.field_Lc[this.field_F] = true;
          this.applyTextureAlphaCombineMode((byte) -126);
          this.applyTextureColorCombineMode(0);
        }
    }

    final HardwareTexture2D createEmptyTexture2D(BufferElementType param0, int param1, int param2, int param3, TextureComponentLayout param4) {
        if (param1 != 8) {
          return (HardwareTexture2D) null;
        }
        return (HardwareTexture2D) ((Object) new Direct3DTexture2D(this, param4, param0, param3, param2));
    }

    private final static int getDirect3dTextureFilter(TextureFilter param0, int param1) {
        if (param1 != 2) {
          field_Sc = (float[]) null;
        }
        if (CachedArchiveProvider.field_A == param0) {
          return 2;
        }
        if (param0 == NearestTextureFilterState.field_a) {
          return 1;
        }
        throw new IllegalArgumentException();
    }

    final void applyDepthWriteEnabled(int param0) {
        jagdx.IDirect3DDevice stackIn_3_0 = this.field_Rc;
        int stackIn_3_1 = 14;
        boolean stackIn_4_2 = (this.field_mb) && (this.field_Y);
        ((jagdx.IDirect3DDevice) (Object) stackIn_3_0).setBooleanRenderState(stackIn_3_1, stackIn_4_2);
        if (param0 != 0) {
          this.field_yc = (jagdx.D3DLIGHT) null;
        }
    }

    final void unbindActiveTexture(int param0) {
        if (this.field_Lc[this.field_F]) {
          this.field_Lc[this.field_F] = false;
          this.field_Rc.SetTexture(this.field_F, (jagdx.IDirect3DBaseTexture) null);
          this.applyTextureAlphaCombineMode((byte) -128);
          this.applyTextureColorCombineMode(0);
        }
        if (param0 != 1) {
          this.supportsFloatingPointTextures();
        }
    }

    final void applyTextureFactorColor(int param0) {
        if (param0 != 0) {
          this.applyScissorEnabled(6);
        }
        this.field_Rc.SetRenderState(60, this.field_cc);
    }

    final void applyTextureTransform(int param0) {
        if (this.field_zc == null &&
          RendererAuxiliaryCacheEntry.field_g != this.field_f[this.field_F]) {
          if (this.field_f[this.field_F] == SavedGameListAndBlendState.field_a) {
            this.field_Rc.SetTransform(this.field_F + 16, this.field_L[this.field_F].writeTextureTransformMatrix(field_Sc, 3911));
          } else {
            this.field_Rc.SetTransform(this.field_F + 16, this.field_L[this.field_F].writeColumnMajorMatrix(field_Sc, true));
          }
          int var2 = HardwareDirect3DRenderer.getDirect3dBlendFactor(true, this.field_f[this.field_F]);
          if (var2 != this.field_Cc[this.field_F]) {
            this.field_Rc.SetTextureStageState(this.field_F, 24, var2);
            this.field_Cc[this.field_F] = var2;
          }
        } else {
          this.field_Rc.SetTextureStageState(this.field_F, 24, 0);
          this.field_Cc[this.field_F] = 0;
        }
        if (param0 >= -111) {
          this.field_tc = 4;
        }
    }

    final void setTextureColorArgument(boolean param0, int param1, boolean param2, TextureCombineSource param3, boolean param4) {
        int var6;
        int var7 = 0;
        int var8 = param1;
        if (var8 == 1) {
          var6 = 3;
        } else {
          var6 = (var8 == 2) ? 26 : 2;
        }
        if (!param2) {
          this.applyAlphaBlendEnabled((byte) 127);
        }
        if (param0) {
          var7 = var7 | 32;
        }
        if (param4) {
          var7 = var7 | 16;
        }
        this.field_Rc.SetTextureStageState(this.field_F, var6, var7 | HardwareDirect3DRenderer.getDirect3DTextureCombineSource(param3, (byte) -68));
    }

    final void bindSpriteTarget(RenderSprite param0, boolean param1) {
    }

    final void applyAlphaTestEnabled(byte param0) {
        this.field_Rc.setBooleanRenderState(15, this.field_Vb);
        if (param0 > -29) {
          this.createCubeTextureFromFaces(-112, -74, false, (int[][]) null);
        }
    }

    final void applyActiveTextureUnit(byte param0) {
        if (param0 > -40) {
          field_uc = (int[]) null;
        }
    }

    final void applyDirectionalLightColors(byte param0) {
        float var2 = this.field_Ab ? this.field_fb : 0.0f;
        int var3 = 92 % ((param0 - 17) / 37);
        float var4 = this.field_Ab ? -this.field_ub : 0.0f;
        this.field_Nc.SetDiffuse(var2 * this.field_g, this.field_rb * var2, this.field_Hb * var2, 0.0f);
        this.field_yc.SetDiffuse(var4 * this.field_g, var4 * this.field_rb, this.field_Hb * var4, 0.0f);
        this.field_Mc = false;
    }

    final DepthBuffer createDepthBuffer(int param0, int param1) {
        return null;
    }

    final void applyTextureAlphaCombineMode(byte param0) {
        if (param0 >= -124) {
          this.field_Rc = (jagdx.IDirect3DDevice) null;
        }
        int var2 = this.field_Lc[this.field_F] ? HardwareDirect3DRenderer.getDirect3dTextureOperation(this.field_w[this.field_F], true) : 1;
        this.field_Rc.SetTextureStageState(this.field_F, 4, var2);
    }

    final static GraphicsRenderer createToolkit(java.awt.Canvas param0, TextureProvider param1, ResourceArchive param2, Integer param3) {
        Throwable decompiledCaughtException = null;
        jagdx.IDirect3DDevice var12_ref = null;
        Object var4 = null;
        try {
          int var5_int = 0;
          int var6 = 1;
          jaclib.peer.PeerReferenceTracker var7 = new jaclib.peer.PeerReferenceTracker();
          jagdx.IDirect3D var8 = jagdx.IDirect3D.createDirect3dInterface(-2147483616, var7);
          jagdx.D3DCAPS var9 = var8.getDeviceCaps(var5_int, var6);
          if ((16777216 & var9.RasterCaps) == 0) {
            throw new RuntimeException("");
          }
          if (2 > var9.MaxSimultaneousTextures) {
            throw new RuntimeException("");
          }
          if ((2 & var9.TextureOpCaps) == 0) {
            throw new RuntimeException("");
          }
          if ((var9.TextureOpCaps & 8) == 0) {
            throw new RuntimeException("");
          }
          if ((64 & var9.TextureOpCaps) == 0) {
            throw new RuntimeException("");
          }
          if ((var9.TextureOpCaps & 512) == 0) {
            throw new RuntimeException("");
          }
          if (0 == (33554432 & var9.TextureOpCaps)) {
            throw new RuntimeException("");
          }
          if ((16 & (var9.SrcBlendCaps & var9.DestBlendCaps)) == 0) {
            throw new RuntimeException("");
          }
          if ((var9.SrcBlendCaps & var9.DestBlendCaps & 32) == 0) {
            throw new RuntimeException("");
          }
          if ((var9.SrcBlendCaps & var9.DestBlendCaps & 2) == 0) {
            throw new RuntimeException("");
          }
          if (var9.MaxActiveLights > 0 &&
            2 > var9.MaxActiveLights) {
            throw new RuntimeException("");
          }
          if (var9.MaxStreams < 5) {
            throw new RuntimeException("");
          }
          jagdx.D3DPRESENT_PARAMETERS var10 = new jagdx.D3DPRESENT_PARAMETERS(param0);
          if (!HardwareDirect3DRenderer.chooseDirect3dPresentationFormats(param3.intValue(), var10, (byte) 124, var6, var5_int, var8)) {
            throw new RuntimeException("");
          }
          var10.PresentationInterval = -2147483648;
          var10.EnableAutoDepthStencil = true;
          var10.Windowed = true;
          int var11 = 2;
          if ((var9.DevCaps & 1048576) != 0) {
            var11 = var11 | 16;
          }
          Object var12 = null;
          try {
            var12_ref = var8.createDevice(var5_int, var6, param0, var11 | 64, var10);
          } catch (jagdx.Direct3DException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            jagdx.Direct3DException var14 = (jagdx.Direct3DException) (Object) decompiledCaughtException;
            var12_ref = var8.createDevice(var5_int, var6, param0, var11 | 32, var10);
          }
          Direct3DSwapChainTarget var13 = new Direct3DSwapChainTarget(var12_ref.getSwapChain(0), var12_ref.getDepthStencilSurface());
          HardwareDirect3DRenderer var15 = new HardwareDirect3DRenderer(var5_int, var6, param0, var7, var8, var12_ref, var13, var10, var9, param1, param2, param3.intValue());
          var4 = var15;
          var15.initializeTextureStageState((byte) 101);
          HardwareDirect3DRenderer stackIn_43_0 = var15;
          return (GraphicsRenderer) ((Object) stackIn_43_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          RuntimeException var5 = (RuntimeException) (Object) decompiledCaughtException;
          if (var4 != null) {
            ((HardwareDirect3DRenderer) (var4)).releaseRendererResources();
          }
          throw var5;
        }
    }

    final void applyTextureColorCombineMode(int param0) {
        int var2 = this.field_Lc[this.field_F] ? HardwareDirect3DRenderer.getDirect3dTextureOperation(this.field_H[this.field_F], true) : 1;
        this.field_Rc.SetTextureStageState(this.field_F, 1, var2);
        if (param0 != 0) {
          this.field_Mc = true;
        }
    }

    final void applyModelViewMatrix(byte param0) {
        if (this.field_Lb) {
          field_Sc[7] = 0.0f;
          field_Sc[13] = 0.0f;
          field_Sc[14] = 0.0f;
          field_Sc[15] = 1.0f;
          field_Sc[3] = 0.0f;
          field_Sc[9] = 0.0f;
          field_Sc[11] = 0.0f;
          field_Sc[0] = 1.0f;
          field_Sc[4] = 0.0f;
          field_Sc[1] = 0.0f;
          field_Sc[12] = 0.0f;
          field_Sc[6] = 0.0f;
          field_Sc[8] = 0.0f;
          field_Sc[5] = 1.0f;
          field_Sc[2] = 0.0f;
          field_Sc[10] = 1.0f;
        } else {
          this.field_ec.writeColumnMajorMatrix(field_Sc, true);
        }
        this.field_Rc.SetTransform(256, field_Sc);
        int var2 = 15 / ((9 - param0) / 48);
    }

    final HardwareTexture2D createTextureFromBytes(int param0, boolean param1, TextureComponentLayout param2, int param3, byte param4, int param5, int param6, byte[] param7) {
        if (param4 < 73) {
          TextureCoordinateGenerationMode var10 = (TextureCoordinateGenerationMode) null;
          this.setTextureCoordinateGeneration((TextureCoordinateGenerationMode) null, true);
        }
        return (HardwareTexture2D) ((Object) new Direct3DTexture2D(this, param2, param0, param3, param1, param7, param6, param5));
    }

    final void bindVertexLayout(HardwareVertexLayout param0, byte param1) {
        dxVertexLayout var3 = (dxVertexLayout) (param0);
        if (param1 != 75) {
          return;
        }
        this.field_Rc.SetVertexDeclaration(var3.field_d);
    }

    final void copyFrontBufferToBack() {
    }

    final void applyDepthTestEnabled(boolean param0) {
        if (param0) {
          TextureComponentLayout var3 = (TextureComponentLayout) null;
          this.supportsVolumeTextureFormat((BufferElementType) null, -42, (TextureComponentLayout) null);
        }
        this.field_Rc.setBooleanRenderState(7, this.field_ib);
    }

    final void applyAlphaBlendEnabled(byte param0) {
        if (param0 >= -127) {
          jagdx.IDirect3D var3 = (jagdx.IDirect3D) null;
          HardwareDirect3DRenderer.chooseDirect3dPresentationFormats(-104, (jagdx.D3DPRESENT_PARAMETERS) null, (byte) -33, 21, -35, (jagdx.IDirect3D) null);
        }
        this.field_Rc.setBooleanRenderState(27, this.field_Db);
    }

    final Framebuffer createFramebuffer(ColorBuffer param0, DepthBuffer param1) {
        return null;
    }

    final void setMultisamplingEnabled(byte param0, boolean param1) {
        this.field_Rc.setBooleanRenderState(161, param1);
        if (param0 >= -113) {
          this.field_Hc = -52;
        }
    }

    final boolean supportsVolumeTextureFormat(BufferElementType param0, int param1, TextureComponentLayout param2) {
        jagdx.D3DDISPLAYMODE var4 = new jagdx.D3DDISPLAYMODE();
        if (param1 != 0) {
          this.field_Pc = (jagdx.D3DPRESENT_PARAMETERS) null;
        }
        boolean stackIn_6_0 = (jagdx.HResult.succeeded((byte) 96, this.field_wc.getAdapterDisplayMode(this.field_Kc, var4))) && (jagdx.HResult.succeeded((byte) 78, this.field_wc.CheckDeviceFormat(this.field_Kc, this.field_tc, var4.Format, 0, 3, HardwareDirect3DRenderer.getDirect3dPixelFormat(param2, param0, false))));
        return stackIn_6_0;
    }

    final HardwareTexture2D createTextureFromFloats(float[] param0, int param1, TextureComponentLayout param2, boolean param3, int param4, int param5, int param6, boolean param7) {
        if (!param3) {
          return null;
        }
        this.applyDepthTestEnabled(false);
        return null;
    }

    final void setTextureCoordinateGeneration(TextureCoordinateGenerationMode param0, boolean param1) {
        if (param1) {
          return;
        }
        int var3 = 0;
        if (param0 == ResizableModalDialog.field_A) {
          var3 = 65536;
        } else if (param0 == OpenGlAnimatedDepthTextureEffect.field_g) {
          var3 = 131072;
        } else if (param0 == ResourceArchive.field_g) {
          var3 = 196608;
        }
        this.field_Rc.SetTextureStageState(this.field_F, 11, this.field_F | var3);
    }

    final boolean supportsFloatingPointTextures() {
        return false;
    }

    final void invalidateViewTransform(int param0) {
        if (this.field_bb.usesProjectionTransform((byte) -92)) {
          this.field_t.writeColumnMajorMatrix(field_Sc, true);
        } else {
          field_Sc[5] = 1.0f;
          field_Sc[6] = 0.0f;
          field_Sc[8] = 0.0f;
          field_Sc[15] = 1.0f;
          field_Sc[13] = 0.0f;
          field_Sc[2] = 0.0f;
          field_Sc[10] = 1.0f;
          field_Sc[9] = 0.0f;
          field_Sc[12] = 0.0f;
          field_Sc[0] = 1.0f;
          field_Sc[1] = 0.0f;
          field_Sc[14] = 0.0f;
          field_Sc[3] = 0.0f;
          field_Sc[4] = 0.0f;
          field_Sc[11] = 0.0f;
          field_Sc[7] = 0.0f;
        }
        if (param0 != 5) {
          Object var3 = (Object) null;
          this.releaseCanvasSurface(-26, (java.awt.Canvas) null, (Object) null);
        }
        this.field_Rc.SetTransform(2, field_Sc);
    }

    final void bindFramebuffer(Framebuffer param0) {
    }

    final void applyFixedFunctionLighting(int param0) {
        if (param0 != 0) {
          return;
        }
        jagdx.IDirect3DDevice stackIn_5_0 = this.field_Rc;
        int stackIn_5_1 = 137;
        boolean stackIn_6_2 = (this.field_ob) && (!this.field_pc);
        ((jagdx.IDirect3DDevice) (Object) stackIn_5_0).setBooleanRenderState(stackIn_5_1, stackIn_6_2);
    }

    final boolean supportsTexturePixelFormat(byte param0, BufferElementType param1, TextureComponentLayout param2) {
        if (param0 != -13) {
          return false;
        }
        jagdx.D3DDISPLAYMODE var4 = new jagdx.D3DDISPLAYMODE();
        boolean stackIn_6_0 = (jagdx.HResult.succeeded((byte) 122, this.field_wc.getAdapterDisplayMode(this.field_Kc, var4))) && (jagdx.HResult.succeeded((byte) 112, this.field_wc.CheckDeviceFormat(this.field_Kc, this.field_tc, var4.Format, 0, 4, HardwareDirect3DRenderer.getDirect3dPixelFormat(param2, param1, false))));
        return stackIn_6_0;
    }

    final void drawPrimitives(boolean param0, PrimitiveTopology param1, int param2, int param3) {
        this.field_Rc.DrawPrimitive(HardwareDirect3DRenderer.getDirect3dPrimitiveType(41, param1), param3, param2);
        if (!param0) {
          this.field_Gc = false;
        }
    }

    final void applyProjectionMatrix(int param0) {
        this.field_Rc.SetTransform(3, this.field_N);
        if (param0 > -51) {
          RenderSprite var3 = (RenderSprite) null;
          this.bindSpriteTarget((RenderSprite) null, true);
        }
    }

    final void applyPointLights(byte param0) {
        int var2 = 0;
        if (param0 < 123) {
          RenderSprite var7 = (RenderSprite) null;
          this.bindSpriteTarget((RenderSprite) null, true);
        }
        while (var2 < this.field_B) {
          RendererPointLight var3 = this.field_D[var2];
          int var4 = 2 + var2;
          int var5 = var3.getLightColor(87);
          float var6 = var3.getLightIntensity(false) / 255.0f;
          this.field_Fc.SetPosition((float)var3.getLightX((byte) -98), (float)var3.getLightY((byte) -102), (float)var3.getLightZ(0));
          this.field_Fc.SetDiffuse(var6 * (float)((16721490 & var5) >> 16), (float)((65478 & var5) >> 8) * var6, (float)(255 & var5) * var6, 0.0f);
          this.field_Fc.SetAttenuation(0.0f, 0.0f, 1.0f / (float)(var3.getLightRadius(0) * var3.getLightRadius(0)));
          this.field_Fc.SetRange((float)var3.getLightRadius(0));
          this.field_Rc.SetLight(var4, this.field_Fc);
          this.field_Rc.LightEnable(var4, true);
          var2++;
        }
        while (this.field_ic > var2) {
          this.field_Rc.LightEnable(2 + var2, false);
          var2++;
        }
        super.applyPointLights((byte) 127);
    }

    final HardwareTexture2D createTextureFromArgb(int param0, boolean param1, boolean param2, int param3, int param4, int[] param5, int param6) {
        if (!param1) {
          return (HardwareTexture2D) null;
        }
        return (HardwareTexture2D) ((Object) new Direct3DTexture2D(this, param6, param3, param2, param5, param0, param4));
    }

    private final static int getDirect3dTextureOperation(OpenGlTextureCombineMode param0, boolean param1) {
        if (param0 == Bzip2State.field_C) {
          return 2;
        }
        if (param0 == ModulateTextureOperationState.field_a) {
          return 4;
        }
        if (VertexDataBuffer.field_l == param0) {
          return 26;
        }
        if (param0 == OpenGlEnvironmentWaterEffect.field_j) {
          return 7;
        }
        if (param0 == BoundedRandomAccessFile.field_d) {
          return 10;
        }
        if (param1) {
          throw new IllegalArgumentException();
        }
        return 29;
    }

    final HardwareIndexBuffer createIndexBuffer(boolean param0, int param1) {
        if (param1 != 8762) {
          this.applyDepthWriteEnabled(-85);
        }
        return (HardwareIndexBuffer) ((Object) new Direct3DIndexBuffer(this, BufferElementType.field_b, param0));
    }

    final HardwareVertexLayout createVertexLayout(PackedVertexAttributeLayout[] param0, int param1) {
        if (param1 > -126) {
          this.applyActiveTextureUnit((byte) -105);
        }
        return (HardwareVertexLayout) ((Object) new dxVertexLayout(this, param0));
    }

    private final static int getDirect3DTextureCombineSource(TextureCombineSource param0, byte param1) {
        if (param0 == CipherPacketBuffer.field_p) {
          return 2;
        }
        if (param0 == SoftwareDepthBuffer.field_b) {
          return 0;
        }
        if (ArchiveNetworkClient.field_i == param0) {
          return 1;
        }
        if (param0 == GameKeyHandler.field_a) {
          return 3;
        }
        if (param1 != -68) {
          OpenGlTextureCombineMode var3 = (OpenGlTextureCombineMode) null;
          HardwareDirect3DRenderer.getDirect3dTextureOperation((OpenGlTextureCombineMode) null, true);
        }
        throw new IllegalArgumentException();
    }

    final void restoreDefaultFramebuffer() {
    }

    final void setStageTextureCoordinateIndex(int param0, byte param1) {
        if (param1 >= -76) {
          BlendFactorAndModelDecodeSupport var4 = (BlendFactorAndModelDecodeSupport) null;
          HardwareDirect3DRenderer.getDirect3dBlendFactor(true, (BlendFactorAndModelDecodeSupport) null);
        }
        this.field_Rc.SetTextureStageState(this.field_F, 11, param0);
    }

    private final boolean tryResetDirect3dDevice(boolean param0) {
        if (!param0) {
          return false;
        }
        int var2 = this.field_Rc.TestCooperativeLevel();
        if (0 != var2 &&
          var2 != -2005530519) {
          return false;
        }
        Direct3DSwapChainTarget var3 = (Direct3DSwapChainTarget) (this.field_Fb);
        this.releaseDeviceDrawResources(0);
        var3.releaseSwapChainAndSurfaces((byte) -83);
        this.field_Pc.BackBufferWidth = 0;
        this.field_Pc.BackBufferHeight = 0;
        if (HardwareDirect3DRenderer.chooseDirect3dPresentationFormats(this.field_lc, this.field_Pc, (byte) 114, this.field_tc, this.field_Kc, this.field_wc)) {
          int var4 = this.field_Rc.Reset(this.field_Pc);
          if (jagdx.HResult.succeeded((byte) 78, var4)) {
            var3.attachSwapChainAndSurface(this.field_Rc.getDepthStencilSurface(), this.field_Rc.getSwapChain(0), 0);
            this.rebuildCanvasSurfaceHandles((byte) 61);
            this.initializeRenderPipelineState(117);
            return true;
          }
        }
        return false;
    }

    final void applyViewport(int param0) {
        if (param0 <= 52) {
          return;
        }
        this.field_Rc.SetViewport(this.field_Rb, this.field_Ib, this.field_Z, this.field_jb, 0.0f, 1.0f);
    }

    final synchronized void advanceRendererTime(int param0) {
        this.field_Ic.drainReleasedPeers((byte) 23);
        super.advanceRendererTime(param0);
    }

    final RenderEffect createMaterialEffect(int param0, byte param1) {
        if (param1 < 31) {
          HardwareVertexBuffer var4 = (HardwareVertexBuffer) null;
          this.bindVertexStream(55, (HardwareVertexBuffer) null, -60);
        }
        int var3 = param0;
        if (3 == var3) {
          return (RenderEffect) ((Object) new Direct3DUnderwaterEffect(this, this.field_d));
        }
        if (4 == var3) {
          return (RenderEffect) ((Object) new Direct3DTransparentWaterEffect(this, this.field_d, this.field_Tb));
        }
        if (var3 != 8) {
          return super.createMaterialEffect(param0, (byte) 54);
        }
        return (RenderEffect) ((Object) new Direct3DEnvironmentWaterEffect(this, this.field_d, this.field_Tb));
    }

    final float getPixelCenterOffset(byte param0) {
        if (param0 != 42) {
          return -0.4905053675174713f;
        }
        return -0.5f;
    }

    final void bindVolumeTexture(int param0, Direct3DVolumeTexture param1) {
        this.bindTextureAndFilter((Direct3DTexture) (param1), (byte) 95);
        if (!this.field_Qc[this.field_F]) {
          this.field_Rc.SetSamplerState(this.field_F, 1, 1);
          this.field_Qc[this.field_F] = true;
        }
        if (param0 != 16) {
          this.applyFogRange((byte) 54);
        }
        if (!this.field_sc[this.field_F]) {
          this.field_Rc.SetSamplerState(this.field_F, 2, 1);
          this.field_sc[this.field_F] = true;
        }
    }

    final void applyScissorEnabled(int param0) {
        if (param0 != 0) {
          return;
        }
        this.field_Rc.setBooleanRenderState(174, this.field_Cb);
    }

    final void releaseRendererResources() {
        this.field_Ic.disposeAllPeers((byte) 57);
        super.releaseRendererResources();
    }

    final void releaseCanvasSurface(int param0, java.awt.Canvas param1, Object param2) {
        if (param0 != 0) {
          boolean discarded$0 = this.tryResetDirect3dDevice(true);
        }
    }

    private final static int getDirect3dBlendFactor(boolean param0, BlendFactorAndModelDecodeSupport param1) {
        if (!param0) {
          field_Sc = (float[]) null;
        }
        if (param1 == GameCanvas.field_b) {
          return 1;
        }
        if (SavedGameListAndBlendState.field_a == param1) {
          return 2;
        }
        if (GameAudioAndLoadingImageState.field_a == param1) {
          return 3;
        }
        if (param1 == VertexAttributeFormat.field_o) {
          return 4;
        }
        if (param1 != GuestPlayPromptState.field_a) {
          return 0;
        }
        return 256;
    }

    final void applyFogRange(byte param0) {
        this.field_y = (float)(this.field_x - this.field_q);
        this.field_Xb = (float)(-this.field_p) + this.field_y;
        if (this.field_Xb < (float)this.field_Mb) {
          this.field_Xb = (float)this.field_Mb;
        }
        this.field_Rc.setFloatRenderState(36, this.field_Xb);
        this.field_Rc.setFloatRenderState(37, this.field_y);
        this.field_Rc.SetRenderState(34, this.field_X);
        if (param0 > -98) {
          byte[] var3 = (byte[]) null;
          this.createTextureFromBytes(-42, true, (TextureComponentLayout) null, 19, (byte) 125, 4, -18, (byte[]) null);
        }
    }

    final void applyAmbientLightColor(int param0) {
        this.field_Nc.SetAmbient(this.field_g * this.field_Wb, this.field_Wb * this.field_rb, this.field_Wb * this.field_Hb, 0.0f);
        this.field_Mc = false;
        if (param0 > -108) {
          this.getPixelCenterOffset((byte) 24);
        }
    }

    final static int getDirect3dPixelFormat(TextureComponentLayout param0, BufferElementType param1, boolean param2) {
        if (param2) {
          PrimitiveTopology var4 = (PrimitiveTopology) null;
          HardwareDirect3DRenderer.getDirect3dPrimitiveType(-125, (PrimitiveTopology) null);
        }
        if (BufferElementType.field_h == param1) {
          if (RasterStateSnapshot.field_n == param0) {
            return 22;
          }
          if (IterableNodeHashTable.field_g == param0) {
            return 21;
          }
          if (OpenGlIndexBuffer.field_o == param0) {
            return 28;
          }
          if (param0 == IntrusiveNode.field_d) {
            return 50;
          }
          if (param0 == OpenGlMaterialEffect.field_c) {
            return 51;
          }
          if (param0 == OpenGlTurbulenceVolume.field_r) {
            return 77;
          }
        }
        throw new IllegalArgumentException("");
    }

    private final static int getDirect3dPrimitiveType(int param0, PrimitiveTopology param1) {
        if (param0 < 25) {
          field_Jc = (int[]) null;
        }
        if (param1 == DualLinkNode.field_m) {
          return 2;
        }
        if (EditableTextField.field_x == param1) {
          return 3;
        }
        if (param1 == OpenGlShaderObject.field_g) {
          return 1;
        }
        if (OpenGlRenderSprite.field_h == param1) {
          return 4;
        }
        if (OpenGlCubeTexture.field_j == param1) {
          return 6;
        }
        if (param1 != BufferedRandomAccessFile.field_i) {
          throw new IllegalArgumentException("");
        }
        return 5;
    }

    final void bindTexture2DAndAddressModes(Direct3DTexture2D param0, int param1) {
        if (param1 <= 84) {
          this.unbindActiveTexture(91);
        }
        this.bindTextureAndFilter((Direct3DTexture) (param0), (byte) -31);
        if ((!param0.field_j ? 1 : 0) == (this.field_Qc[this.field_F] ? 1 : 0)) {
          this.field_Rc.SetSamplerState(this.field_F, 1, param0.field_j ? 1 : 3);
          this.field_Qc[this.field_F] = param0.field_j;
        }
        if ((!this.field_sc[this.field_F] ? 1 : 0) != (!param0.field_g ? 1 : 0)) {
          this.field_Rc.SetSamplerState(this.field_F, 2, param0.field_g ? 1 : 3);
          this.field_sc[this.field_F] = param0.field_g;
        }
    }

    final HardwareVertexBuffer createVertexBuffer(boolean param0, byte param1) {
        if (param1 <= 72) {
          this.applyAmbientLightColor(-115);
        }
        return (HardwareVertexBuffer) ((Object) new Direct3DVertexBuffer(this, param0));
    }

    final void applyBlendFactors(byte param0) {
        if (param0 <= 39) {
          TextureComponentLayout var3 = (TextureComponentLayout) null;
          this.createEmptyTexture2D((BufferElementType) null, 12, 69, 77, (TextureComponentLayout) null);
        }
        if (this.field_zb == ValidationStatusIcon.field_x) {
          this.field_Rc.SetRenderState(19, 5);
          this.field_Rc.SetRenderState(20, 6);
        } else if (this.field_zb == OpenGlReflectionCubeMapEffect.field_i) {
          this.field_Rc.SetRenderState(19, 2);
          this.field_Rc.SetRenderState(20, 2);
        } else if (this.field_zb == HighscoreQuery.field_l) {
          this.field_Rc.SetRenderState(19, 9);
          this.field_Rc.SetRenderState(20, 2);
        }
    }

    private HardwareDirect3DRenderer(int param0, int param1, java.awt.Canvas param2, jaclib.peer.PeerReferenceTracker param3, jagdx.IDirect3D param4, jagdx.IDirect3DDevice param5, Direct3DSwapChainTarget param6, jagdx.D3DPRESENT_PARAMETERS param7, jagdx.D3DCAPS param8, TextureProvider param9, ResourceArchive param10, int param11) {
        super(param2, param6, param9, param10, param11, 0);
        int stackIn_16_1 = 0;
        this.field_Mc = false;
        this.field_Hc = 0;
        try {
          this.field_Bc = param8;
          this.field_wc = param4;
          this.field_Kc = param0;
          this.field_Ic = param3;
          this.field_tc = param1;
          this.field_xc = param6;
          this.field_Rc = param5;
          this.field_Pc = param7;
          this.field_Nc = new jagdx.D3DLIGHT(this.field_Ic);
          this.field_yc = new jagdx.D3DLIGHT(this.field_Ic);
          this.field_Fc = new jagdx.D3DLIGHT(this.field_Ic);
          this.field_Ec = new jagdx.PixelBuffer(this.field_Ic);
          this.field_vc = new jagdx.GeometryBuffer(this.field_Ic);
          jagdx.GeometryBuffer discarded$0 = new jagdx.GeometryBuffer(this.field_Ic);
          boolean stackIn_4_1 = ((this.field_Bc.TextureCaps & 2) == 0);
          this.field_Dc = stackIn_4_1;
          boolean stackIn_7_1 = (0 != (this.field_Bc.TextureCaps & 65536));
          this.field_rc = stackIn_7_1;
          boolean stackIn_10_1 = (0 != (16384 & this.field_Bc.TextureCaps));
          this.field_Gc = stackIn_10_1;
          this.field_h = this.field_Bc.MaxSimultaneousTextures;
          boolean stackIn_13_1 = ((this.field_Bc.TextureCaps & 8192) != 0);
          this.field_J = stackIn_13_1;
          if (this.field_Bc.MaxActiveLights > 0) {
            stackIn_16_1 = this.field_Bc.MaxActiveLights;
          } else {
            stackIn_16_1 = 8;
          }
          this.field_fc = stackIn_16_1;
          boolean stackIn_19_1 = ((2048 & this.field_Bc.TextureCaps) != 0);
          this.field_Pb = stackIn_19_1;
          if (this.field_lc <= 0) {
            this.field_wc.CheckDeviceMultiSampleType(this.field_Kc, this.field_tc, this.field_Pc.BackBufferFormat, true, 2);
          }
          this.field_Oc = new TextureFilter[this.field_h];
          this.field_sc = new boolean[this.field_h];
          this.field_Qc = new boolean[this.field_h];
          this.field_Ac = new boolean[this.field_h];
          this.field_Cc = new int[this.field_h];
          this.field_Lc = new boolean[this.field_h];
          this.field_Rc.BeginScene();
          return;
        } catch (java.lang.Throwable decompiledCaughtParameter0) {
          Throwable decompiledCaughtException = decompiledCaughtParameter0;
          Throwable var13 = decompiledCaughtException;
          var13.printStackTrace();
          this.clearRendererSlotInUse(-9);
          throw new RuntimeException("");
        }
    }

    final void applyDirectionalLightsEnabled(int param0) {
        this.applyDirectionalLightColors((byte) 119);
        if (param0 != -30535) {
          return;
        }
        this.applyDirectionalLights((byte) -94);
    }

    final void setTextureAlphaArgument(TextureCombineSource param0, int param1, boolean param2, byte param3) {
        int var5;
        if (param3 < 90) {
          this.applyActiveTextureUnit((byte) -7);
        }
        int var6 = 0;
        int var7 = param1;
        if (1 == var7) {
          var5 = 6;
        } else {
          var5 = (2 == var7) ? 27 : 5;
        }
        if (param2) {
          var6 = var6 | 16;
        }
        this.field_Rc.SetTextureStageState(this.field_F, var5, var6 | HardwareDirect3DRenderer.getDirect3DTextureCombineSource(param0, (byte) -68));
    }

    final HardwareCubeTexture createCubeTextureFromFaces(int param0, int param1, boolean param2, int[][] param3) {
        int var5 = -45 / ((param1 - 18) / 51);
        return (HardwareCubeTexture) ((Object) new Direct3DCubeTexture(this, param0, param2, param3));
    }

    final void applyDirectionalLights(byte param0) {
        if (param0 != -94) {
          TextureCombineSource var3 = (TextureCombineSource) null;
          this.setTextureColorArgument(true, 113, false, (TextureCombineSource) null, false);
        }
        if (!this.field_Mc) {
          this.field_Rc.LightEnable(0, false);
          this.field_Rc.LightEnable(1, false);
          this.field_Rc.SetLight(0, this.field_Nc);
          this.field_Rc.SetLight(1, this.field_yc);
          this.field_Rc.LightEnable(0, true);
          this.field_Rc.LightEnable(1, true);
          this.field_Mc = true;
        }
    }

    static {
        field_uc = new int[]{77, 80};
        field_Sc = new float[16];
        field_Jc = new int[]{22, 23};
    }
}
