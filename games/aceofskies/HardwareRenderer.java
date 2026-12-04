/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

abstract class HardwareRenderer extends GraphicsRenderer {
    Object field_Fb;
    HardwareWaterTextureResources field_Tb;
    jaclib.memory.heap.NativeHeapBuffer field_Q;
    private jagex3.graphics2.hw.NativeInterface field_i;
    int field_Z;
    private jaclib.memory.heap.NativeHeap field_Qb;
    ResourceArchive field_d;
    private Hashtable field_gb;
    private IntrusiveDeque field_nc;
    long field_peer;
    int field_jb;
    int field_jc;
    AffineTransform3D field_ec;
    int field_j;
    boolean field_Lb;
    int field_qb;
    AffineTransform3D field_t;
    private AffineTransform3D field_A;
    private AffineTransform3D field_tb;
    boolean field_Pb;
    private int field_v;
    float[] field_Jb;
    float[] field_N;
    boolean field_J;
    int field_Ib;
    float field_Wb;
    private boolean field_hb;
    boolean field_ib;
    int field_V;
    int field_q;
    private int field_Yb;
    BlendFactorAndModelDecodeSupport[] field_f;
    boolean field_pc;
    DialogFontAndRenderState field_bb;
    RendererPointLight[] field_D;
    boolean field_mb;
    private int field_lb;
    private RenderEffect field_nb;
    private float[] field_yb;
    private boolean field_Zb;
    private int field_O;
    OpenGlTextureCombineMode[] field_w;
    private int field_ab;
    private float[] field_W;
    SimpleDisplayAndRendererFeatureState field_zb;
    int field_x;
    float field_fb;
    boolean field_Vb;
    private float[] field_U;
    float field_Hb;
    private float field_T;
    float field_g;
    int field_r;
    private int field_hc;
    private HardwareTextureCache field_z;
    OpenGlTextureCombineMode[] field_H;
    boolean field_Db;
    private int field_M;
    private HardwareCubeTextureProvider field_kb;
    private boolean field_S;
    boolean field_Ab;
    int field_Nb;
    private boolean field_e;
    int field_p;
    private HardwareQuadBuffers field_wb;
    int field_fc;
    boolean field_Y;
    private int field_Ub;
    boolean field_I;
    private float field_db;
    float field_Xb;
    private int field_eb;
    float field_ub;
    int field_cc;
    private boolean field_Bb;
    int field_Mb;
    int field_kc;
    int field_ic;
    float[] field_Gb;
    int field_gc;
    AffineTransform3D[] field_L;
    private int field_bc;
    private float field_mc;
    HardwareTexture field_Kb;
    private int field_m;
    private int field_oc;
    int field_B;
    private boolean field_dc;
    boolean field_o;
    int field_X;
    int field_F;
    private jaclib.memory.Stream field_l;
    int field_Rb;
    private RenderEffect[] field_Ob;
    private int field_Sb;
    int field_R;
    float field_rb;
    float field_y;
    private int field_E;
    private HardwareTexture[] field_u;
    private boolean field_qc;
    private float[] field_n;
    int field_lc;
    boolean field_ob;
    private int field_G;
    int field_h;
    private HardwareVertexLayout field_xb;
    private HardwareVertexBuffer field_ac;
    private HardwareMeshRenderer field_sb;
    private HardwareVertexLayout field_P;
    private HardwareMeshRenderer field_vb;
    private HardwareMeshRenderer field_pb;
    private HardwareMeshRenderer field_cb;
    private HardwareIndexBuffer field_C;
    private HardwareVertexBuffer field_s;
    HardwareVertexLayout field_Eb;
    private HardwareVertexBuffer field_K;
    private HardwareMeshRenderer field_k;
    boolean field_Cb;

    final void intersectClip(int left, int top, int right, int bottom) {
        boolean var5 = false;
        if (left > this.field_R) {
          this.field_R = left;
          var5 = true;
        }
        if (this.field_gc > right) {
          var5 = true;
          this.field_gc = right;
        }
        if (top > this.field_Nb) {
          this.field_Nb = top;
          var5 = true;
        }
        if (this.field_V > bottom) {
          this.field_V = bottom;
          var5 = true;
        }
        if (var5) {
          if (!this.field_Cb) {
            this.field_Cb = true;
            this.applyScissorEnabled(0);
          }
          this.applyScissorRectangle(80);
          this.clearHardwareRenderTargetReference(-7);
        }
    }

    private final void applyPipelineState(int param0) {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        this.applyAmbientLightColor(-109);
        this.applyDirectionalLightColors((byte) -69);
        this.applyFixedFunctionLighting(0);
        this.applyPointLights((byte) 127);
        this.applyDirectionalLightPositions(0);
        this.applyDirectionalLights((byte) -94);
        this.applyDirectionalLightsEnabled(-30535);
        this.applyDepthTestEnabled(false);
        this.applyDepthWriteEnabled(param0);
        this.applyFogEnabled(false);
        this.applyFogRange((byte) -117);
        this.applyAlphaBlendEnabled((byte) -128);
        this.applyBlendFactors((byte) 127);
        this.applyAlphaTestEnabled((byte) -66);
        for (int var2 = -1 + this.field_h; var2 >= 0; var2--) {
          this.setActiveTextureStage(var2, (byte) 98);
          this.applyTextureColorCombineMode(0);
          this.applyTextureAlphaCombineMode((byte) -127);
          this.resetActiveTextureTransform(-21041);
        }
        this.applyTextureFactorColor(param0 + 0);
        this.applyViewport(112);
        this.applyProjectionMatrix(param0 - 122);
        this.applyModelViewMatrix((byte) 82);
        this.invalidateViewTransform(5);
    }

    final int getNearClipDistance() {
        return this.field_Mb;
    }

    abstract void applyFogEnabled(boolean param0);

    abstract HardwareIndexBuffer createIndexBuffer(boolean param0, int param1);

    final void drawHorizontalLine(int x, int y, int length, int argb, int blendMode) {
        this.drawLine(x, y, length + x, y, argb, blendMode);
    }

    abstract void applyTextureColorCombineMode(int param0);

    final void bindMaterialTexture(boolean param0, boolean param1, int param2, int param3) {
        boolean stackIn_7_1 = false;
        boolean decompiledFrameRemainder0 = true;
        int var14 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (param2 == this.field_ab) {
          boolean stackIn_4_0 = !(this.field_dc);
          stackIn_7_1 = !(this.field_Bb);
          decompiledFrameRemainder0 = ((stackIn_4_0 != stackIn_7_1));
        }
        if (decompiledFrameRemainder0) {
          Object var5 = null;
          int var6 = 0;
          int var7 = 0;
          int var8 = 0;
          int stackIn_12_0 = (!this.field_Bb) ? 0 : 3;
          int var9 = stackIn_12_0;
          if (0 <= param2) {
            var5 = this.field_z.getOrLoadHardwareTexture((byte) -69, param2);
            TextureMaterialDefinition var10 = this.field_a.getTextureMetadata(false, param2);
            if (var10.field_n == 0 &&
              var10.field_j == 0) {
              this.resetActiveTextureTransform(param3 - 21044);
            } else {
              int stackIn_20_0 = (!var10.field_o) ? 128 : 64;
              int var11 = stackIn_20_0;
              int var12 = 50 * var11;
              AffineTransform3D var13 = this.getTextureTransformForActiveStage(12343);
              var13.setTranslation((float)(this.field_r % var12 * var10.field_n) / (float)var12, (byte) 107, (float)(this.field_r % var12 * var10.field_j) / (float)var12, 0.0f);
              this.setActiveTextureTransformMode(SavedGameListAndBlendState.field_a, (byte) -87);
            }
            var6 = var10.field_e;
            if (!this.field_Bb) {
              var9 = var10.field_c;
              var7 = var10.field_s;
              var8 = var10.field_h;
            }
          } else {
            this.resetActiveTextureTransform(-21041);
          }
          this.selectMaterialEffect((byte) 122, param1, var8, param0, var9, var7);
          if (null == this.field_nb) {
            this.setActiveTextureBinding((HardwareTexture) (var5), -9135);
            this.setTextureCombineMode(var6, false);
          } else {
            this.field_nb.bindEffectTexture(var6, 86, (HardwareTexture) (var5));
          }
          this.field_ab = param2;
          this.field_dc = this.field_Bb;
        }
        if (param3 != 3) {
          this.getTrackedGraphicsMemoryBytes((byte) -128);
        }
        this.field_Yb = this.field_Yb & -8;
    }

    final void setDepthTestEnabled(byte param0, boolean param1) {
        if (this.field_ib != param1) {
          this.field_ib = param1 ? true : false;
          this.applyDepthTestEnabled(false);
          this.field_Yb = this.field_Yb & -32;
        }
        if (param0 != -1) {
          HardwareVertexBuffer var4 = (HardwareVertexBuffer) null;
          this.bindVertexStream(-26, (HardwareVertexBuffer) null, 50);
        }
    }

    abstract void setTextureCoordinateGeneration(TextureCoordinateGenerationMode param0, boolean param1);

    final AffineTransform3D getActiveTextureTransform(int param0) {
        int var2 = -63 % ((param0 + 67) / 41);
        return this.field_L[this.field_F];
    }

    abstract HardwareVolumeTexture createVolumeTextureFromBytes(int param0, int param1, int param2, TextureComponentLayout param3, int param4, byte[] param5);

    final AffineTransform3D getViewTransform(int param0) {
        if (param0 != -11198) {
          return (AffineTransform3D) null;
        }
        return this.field_t;
    }

    final void setAlphaBlendMode(boolean param0, int param1) {
        int var5 = 0;
        int var4 = 0;
        SimpleDisplayAndRendererFeatureState var3 = null;
        int var6 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (!param0) {
          return;
        }
        if (param1 == this.field_G) {
        } else {
          if (param1 == 1) {
            var5 = 1;
            var4 = 1;
            var3 = ValidationStatusIcon.field_x;
          } else if (param1 == 2) {
            var3 = OpenGlReflectionCubeMapEffect.field_i;
            var5 = 0;
            var4 = 1;
          } else if (param1 == 128) {
            var3 = HighscoreQuery.field_l;
            var5 = 1;
            var4 = 1;
          } else {
            var4 = 0;
            var3 = OpenGlVertexBuffer.field_p;
            var5 = 0;
          }
          if (var5 == (!this.field_Vb ? 1 : 0)) {
            this.field_Vb = var5 != 0 ? true : false;
            this.applyAlphaTestEnabled((byte) -122);
          }
          if ((!this.field_Db ? 1 : 0) == var4) {
            this.field_Db = var4 != 0 ? true : false;
            this.applyAlphaBlendEnabled((byte) -128);
          }
          if (var3 != this.field_zb) {
            this.field_zb = var3;
            this.applyBlendFactors((byte) 88);
          }
          this.field_Yb = this.field_Yb & -29;
          this.field_G = param1;
        }
    }

    final void drawRectOutline(int x, int y, int width, int height, int argb, int blendMode) {
        float var7 = this.getPixelCenterOffset((byte) 42);
        this.useTwoDimensionalRenderState(103);
        this.setTextureFactorColor((byte) -74, argb);
        this.setTextureColorSource((byte) 122, 0, GameKeyHandler.field_a);
        this.setTextureAlphaSource(GameKeyHandler.field_a, 0, 0);
        this.setAlphaBlendMode(true, blendMode);
        this.field_ec.setScale((float)(height - 1), (float)(width - 1), 1.0f, -125);
        this.field_ec.translate(-var7 + (float)y, (byte) -125, 0.0f, -var7 + (float)x);
        this.useDrawModelViewTransform((byte) 127);
        this.setMultisamplingEnabled((byte) -120, false);
        this.drawWithDefaultVertexLayout(EditableTextField.field_x, (byte) 127, 4);
        this.setMultisamplingEnabled((byte) -114, true);
        this.setTextureAlphaSource(CipherPacketBuffer.field_p, 0, 0);
        this.setTextureColorSource((byte) 125, 0, CipherPacketBuffer.field_p);
    }

    private final void initializePositionVertexBuffer(int param0) {
        this.field_ac = this.createVertexBuffer(true, (byte) 91);
        this.field_ac.allocateVertexBuffer(12, -120, param0);
        this.field_xb = this.createVertexLayout(new PackedVertexAttributeLayout[]{new PackedVertexAttributeLayout(VertexAttributeFormat.field_b)}, param0 - 152);
    }

    final AffineTransform3D getDrawTransform(int param0) {
        if (param0 >= -66) {
          this.field_i = (jagex3.graphics2.hw.NativeInterface) null;
        }
        return this.field_ec;
    }

    final void setFogAllowed(boolean param0, boolean param1) {
        if ((!this.field_o ? 1 : 0) != (!param0 ? 1 : 0)) {
          this.field_o = param0 ? true : false;
          this.applyFogEnabled(false);
          this.field_Yb = this.field_Yb & -32;
        }
        if (param1) {
          this.drawHorizontalLine(78, 60, 115, 111, 3);
        }
    }

    final void setEffectLightingSuppressed(boolean param0, int param1) {
        if ((!this.field_pc ? 1 : 0) != (!param0 ? 1 : 0)) {
          this.field_pc = param0 ? true : false;
          this.applyFixedFunctionLighting(0);
        }
        if (param1 != -26973) {
          this.drawLine(127, -1, -89, 21, -67, 63);
        }
    }

    abstract void applyBlendFactors(byte param0);

    final void setTextureFactorColor(byte param0, int param1) {
        if (param0 != -74) {
          jaclib.memory.Buffer var4 = (jaclib.memory.Buffer) null;
          this.getBufferWriteStream(39, (jaclib.memory.Buffer) null);
        }
        if (param1 != this.field_cc) {
          this.field_cc = param1;
          this.applyTextureFactorColor(param0 ^ -74);
        }
    }

    final void setDepthWriteEnabled(int param0, boolean param1) {
        if (param0 != -32) {
          this.field_peer = 66L;
        }
        if ((this.field_Y ? 1 : 0) == (!param1 ? 1 : 0)) {
          this.field_Y = param1 ? true : false;
          this.applyDepthWriteEnabled(param0 ^ -32);
          this.field_Yb = this.field_Yb & -32;
        }
    }

    final void setTextureCombineMode(int param0, boolean param1) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (param0 == 1) {
          this.setActiveTextureCombineOperations(Bzip2State.field_C, true, Bzip2State.field_C);
        } else if (param0 == 0) {
          this.setActiveTextureCombineOperations(ModulateTextureOperationState.field_a, true, ModulateTextureOperationState.field_a);
        } else if (param0 == 2) {
          this.setActiveTextureCombineOperations(VertexDataBuffer.field_l, true, Bzip2State.field_C);
        } else if (param0 == 3) {
          this.setActiveTextureCombineOperations(OpenGlEnvironmentWaterEffect.field_j, true, ModulateTextureOperationState.field_a);
        } else if (4 == param0) {
          this.setActiveTextureCombineOperations(BoundedRandomAccessFile.field_d, true, BoundedRandomAccessFile.field_d);
        }
        if (param1) {
          this.applyDirectionalLightPositions(-59);
        }
    }

    abstract void drawPrimitives(boolean param0, PrimitiveTopology param1, int param2, int param3);

    final void useDrawModelViewTransform(byte param0) {
        this.field_Lb = false;
        this.refreshMaterialModelView(50);
        if (param0 <= 50) {
          this.resetDrawTransform((byte) 51);
        }
    }

    abstract HardwareTexture2D createTextureFromBytes(int param0, boolean param1, TextureComponentLayout param2, int param3, byte param4, int param5, int param6, byte[] param7);

    final HardwareTexture2D createPackedByteTexture(byte[] param0, int param1, boolean param2, int param3, TextureComponentLayout param4, boolean param5) {
        String stackIn_8_2 = null;
        String stackIn_11_2 = null;
        try {
          if (param2) {
            HardwareTexture2D stackIn_4_0 = this.createTextureFromBytes(param3, param5, param4, param1, (byte) 108, 0, 0, param0);
            return stackIn_4_0;
          }
          HardwareTexture2D stackIn_2_0 = (HardwareTexture2D) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var7 = decompiledCaughtException;
          RuntimeException stackIn_7_0 = var7;
          StringBuilder stackIn_7_1 = new StringBuilder().append("bf.VE(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          StringBuilder stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param5).append(')').toString());
        }
    }

    final void drawSpriteQuad(int param0) {
        this.drawWithDefaultVertexLayout(OpenGlCubeTexture.field_j, (byte) 123, param0);
    }

    private final void clearHardwareRenderTargetReference(int param0) {
        if (param0 != -7) {
          this.field_z = (HardwareTextureCache) null;
        }
    }

    private final void selectMaterialEffect(byte param0, boolean param1, int param2, boolean param3, int param4, int param5) {
        int stackIn_8_0 = 0;
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        param3 = param3 & this.isHardwareEffectSlotThreeSupported(-7865);
        int var7 = -100 / ((69 - param0) / 43);
        if (!param3 && (param4 == 4 ||
          8 == param4 ||
          param4 == 9)) {
          param4 = 2;
          if (4 == param4) {
            stackIn_8_0 = 1 & param5;
          } else {
            stackIn_8_0 = 1;
          }
          param2 = stackIn_8_0;
          param5 = 0;
        }
        if (0 != param4 &&
          param1) {
          param4 = param4 | -2147483648;
        }
        if (param4 != this.field_eb) {
          if (0 != this.field_eb) {
            this.field_Ob[2147483647 & this.field_eb].disableEffect(true);
          }
          if (0 == param4) {
            this.field_nb = null;
          } else {
            this.field_nb = this.field_Ob[param4 & 2147483647];
            this.field_nb.enableEffect(param1, (byte) 8);
            this.field_nb.refreshEffectState(false, param1);
            this.field_nb.updateEffectParameters(1786747298, param5, param2);
          }
          this.field_eb = param4;
          this.field_hc = param2;
          this.field_Sb = param5;
        } else if (this.field_eb != 0) {
          this.field_Ob[2147483647 & this.field_eb].refreshEffectState(false, param1);
          if (param5 != this.field_Sb ||
            param2 != this.field_hc) {
            this.field_Ob[this.field_eb & 2147483647].updateEffectParameters(1786747298, param5, param2);
            this.field_hc = param2;
            this.field_Sb = param5;
          }
        }
    }

    private final void invalidatePerspectiveProjection(int param0) {
        this.field_e = false;
        if (param0 != -23858) {
          this.field_peer = -76L;
        }
        this.rebuildPerspectiveProjection(12221);
        if (this.field_bb == OpenGlTurbulenceVolume.field_v) {
          this.refreshMaterialProjection(false);
        }
    }

    abstract void applyDirectionalLightPositions(int param0);

    private final void rebuildPixelProjection(byte param0) {
        if (param0 >= -99) {
          this.field_C = (HardwareIndexBuffer) null;
        }
        if (!this.field_Zb) {
          float[] var3 = this.field_yb;
          float[] var2 = var3;
          if (this.field_Z != 0 &&
            0 != this.field_jb) {
            var3[12] = -1.0f;
            var3[7] = 0.0f;
            var3[10] = 0.5f;
            var3[3] = 0.0f;
            var3[2] = 0.0f;
            var3[0] = 2.0f / (float)this.field_Z;
            var3[8] = 0.0f;
            var3[6] = 0.0f;
            var3[4] = 0.0f;
            var3[11] = 0.0f;
            var3[14] = 0.5f;
            var3[9] = 0.0f;
            var3[13] = 1.0f;
            var3[15] = 1.0f;
            var3[1] = 0.0f;
            var3[5] = -2.0f / (float)this.field_jb;
          } else {
            var2[5] = 1.0f;
            var2[13] = 0.0f;
            var2[11] = 0.0f;
            var2[10] = 1.0f;
            var2[9] = 0.0f;
            var2[0] = 1.0f;
            var2[3] = 0.0f;
            var2[15] = 1.0f;
            var2[7] = 0.0f;
            var2[8] = 0.0f;
            var2[12] = 0.0f;
            var2[4] = 0.0f;
            var2[6] = 0.0f;
            var2[14] = 0.0f;
            var2[2] = 0.0f;
            var2[1] = 0.0f;
          }
          this.field_Zb = true;
        }
    }

    final int getWaterShaderIntensity(int param0) {
        if (param0 <= 20) {
          return 17;
        }
        return this.field_v;
    }

    abstract Object prepareCanvasSurface(int param0, java.awt.Canvas param1);

    abstract void applyAmbientLightColor(int param0);

    abstract void applyTextureAlphaCombineMode(byte param0);

    abstract boolean supportsTexturePixelFormat(byte param0, BufferElementType param1, TextureComponentLayout param2);

    RenderEffect createMaterialEffect(int param0, byte param1) {
        if (param1 <= 31) {
          this.invalidateOrthographicProjection(-25);
        }
        int var3 = param0;
        if (var3 == 6) {
          return (RenderEffect) ((Object) new HardwareUnlitEffect(this));
        }
        if (var3 == 1) {
          return (RenderEffect) ((Object) new HardwareNormalCubeMapEffect(this));
        }
        if (2 == var3) {
          return (RenderEffect) ((Object) new HardwareAnimatedVolumeEffect(this, this.field_Tb));
        }
        if (var3 == 7) {
          return (RenderEffect) ((Object) new HardwareReflectionCubeMapEffect(this));
        }
        return (RenderEffect) ((Object) new HardwareTextureFallbackEffect(this));
    }

    private final void invalidateHardwareModelView(boolean param0) {
        if (!param0) {
          this.applyActiveTextureUnit((byte) 95);
        }
        this.field_S = false;
        if (null != this.field_nb) {
          this.field_nb.updateEffectRenderMode(-126);
        }
        this.invalidateViewTransform(5);
    }

    private final void rebuildPerspectiveProjection(int param0) {
        if (!this.field_e) {
          float[] var8 = this.field_n;
          float[] var2 = var8;
          float var3 = (float)(this.field_Mb * -this.field_Ub) / (float)this.field_oc;
          float var4 = (float)((this.field_Z - this.field_Ub) * this.field_Mb) / (float)this.field_oc;
          float var5 = (float)(this.field_Mb * this.field_lb) / (float)this.field_M;
          float var6 = (float)(this.field_Mb * (this.field_lb - this.field_jb)) / (float)this.field_M;
          if (var4 != var3 &&
            var5 != var6) {
            float var7 = 2.0f * (float)this.field_Mb;
            var8[1] = 0.0f;
            var8[8] = (var3 + var4) / (-var3 + var4);
            var8[4] = 0.0f;
            this.field_T = (float)this.field_x / (float)(-this.field_x + this.field_Mb);
            var8[10] = (float)this.field_x / (float)(-this.field_x + this.field_Mb);
            var8[7] = 0.0f;
            this.field_mc = (float)(this.field_Mb * this.field_x) / (float)(this.field_Mb - this.field_x);
            var8[14] = (float)(this.field_Mb * this.field_x) / (float)(this.field_Mb - this.field_x);
            var8[12] = 0.0f;
            var8[13] = 0.0f;
            var8[3] = 0.0f;
            var8[11] = -1.0f;
            var8[9] = (var6 + var5) / (var5 - var6);
            var8[0] = var7 / (-var3 + var4);
            var8[15] = 0.0f;
            var8[6] = 0.0f;
            var8[5] = var7 / (var5 - var6);
            var8[2] = 0.0f;
          } else {
            var8[13] = 0.0f;
            var8[8] = 0.0f;
            var8[14] = 0.0f;
            var8[3] = 0.0f;
            var8[9] = 0.0f;
            var8[1] = 0.0f;
            var8[0] = 1.0f;
            var8[4] = 0.0f;
            var8[2] = 0.0f;
            var8[6] = 0.0f;
            var8[15] = 1.0f;
            var8[12] = 0.0f;
            var8[5] = 1.0f;
            var8[10] = 1.0f;
            var8[11] = 0.0f;
            var8[7] = 0.0f;
          }
          this.applyProjectionDepthCoefficients((byte) 93);
          this.field_e = true;
        }
        if (param0 != 12221) {
          this.field_s = (HardwareVertexBuffer) null;
        }
    }

    abstract void unbindActiveTexture(int param0);

    private final void createUnitCircleVertexBuffer(int param0) {
        int var10 = AceOfSkies.obfuscationControl ? 1 : 0;
        this.field_K = this.createVertexBuffer(false, (byte) 118);
        if (param0 != -32) {
          this.field_fb = 0.25540614128112793f;
        }
        this.field_K.allocateVertexBuffer(12, -125, 3096);
        int var2 = 0;
        scanLoop1: while (true) {
          if (4 > var2) {
            jaclib.memory.Buffer var3 = this.field_K.lockVertexBuffer(true, (byte) -59);
            if (var3 != null) {
              jaclib.memory.Stream var4 = this.getBufferWriteStream(-105, var3);
              var4.writeFloatBigEndian(0.0f);
              var4.writeFloatBigEndian(0.0f);
              var4.writeFloatBigEndian(0.0f);
              for (int var5 = 0; 256 >= var5; var5++) {
                double var6 = 3.141592653589793 * (double)(2 * var5) / 256.0;
                float var8 = (float)Math.cos(var6);
                float var9 = (float)Math.sin(var6);
                if (jaclib.memory.Stream.isNativeBigEndian()) {
                  var4.writeFloatBigEndian(var9);
                  var4.writeFloatBigEndian(var8);
                  var4.writeFloatBigEndian(0.0f);
                } else {
                  var4.writeFloatLittleEndian(var9);
                  var4.writeFloatLittleEndian(var8);
                  var4.writeFloatLittleEndian(0.0f);
                }
              }
              var4.flush();
              if (this.field_K.unlockVertexBuffer((byte) -60)) {
                break scanLoop1;
              }
            }
            var2++;
            continue;
          }
          break;
        }
        this.createVertexLayout(new PackedVertexAttributeLayout[]{new PackedVertexAttributeLayout(VertexAttributeFormat.field_b)}, -127);
        return;
    }

    final void resetDrawTransform(byte param0) {
        if (param0 <= 35) {
          this.field_Ub = -59;
        }
        this.field_ec.setIdentity((byte) -59);
        this.field_Lb = true;
        this.refreshMaterialModelView(109);
    }

    HardwareRenderer(java.awt.Canvas param0, Object param1, TextureProvider param2, ResourceArchive param3, int param4, int param5) {
        super(param2);
        String stackIn_13_2 = null;
        String stackIn_16_2 = null;
        String stackIn_19_2 = null;
        String stackIn_22_2 = null;
        Throwable decompiledCaughtException = null;
        this.field_nc = new IntrusiveDeque();
        this.field_Lb = true;
        this.field_ec = new AffineTransform3D();
        AffineTransform3D discarded$3 = new AffineTransform3D();
        AffineTransform3D discarded$4 = new AffineTransform3D();
        this.field_t = new AffineTransform3D();
        this.field_A = new AffineTransform3D();
        this.field_tb = new AffineTransform3D();
        this.field_v = 0;
        this.field_Wb = 1.0f;
        this.field_Jb = new float[]{0.0f, 0.0f, 1.0f, 0.0f};
        this.field_Zb = false;
        this.field_mb = true;
        this.field_V = 0;
        this.field_Hb = 1.0f;
        this.field_W = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.field_q = 0;
        this.field_S = false;
        this.field_fb = -1.0f;
        this.field_M = 512;
        this.field_Ub = 0;
        this.field_Db = true;
        this.field_g = 1.0f;
        this.field_db = 1.0f;
        this.field_N = this.field_W;
        this.field_yb = new float[16];
        this.field_ib = false;
        this.field_p = -1;
        this.field_I = true;
        this.field_Nb = 0;
        this.field_x = 3584;
        this.field_lb = 0;
        this.field_e = false;
        this.field_ab = -1;
        this.field_Gb = new float[]{0.0f, 0.0f, -1.0f, 0.0f};
        this.field_Rb = 0;
        this.field_F = 0;
        this.field_X = -1;
        this.field_Ob = new RenderEffect[10];
        this.field_Ab = true;
        this.field_bc = -1;
        this.field_hb = false;
        this.field_ub = -1.0f;
        this.field_kc = 128;
        this.field_bb = ArchiveIndex.field_d;
        this.field_Mb = 50;
        this.field_eb = 0;
        this.field_Y = false;
        this.field_Ib = 0;
        this.field_U = new float[16];
        this.field_oc = 512;
        this.field_zb = ValidationStatusIcon.field_x;
        this.field_E = -1;
        this.field_rb = 1.0f;
        this.field_dc = false;
        this.field_R = 0;
        this.field_pc = false;
        this.field_qc = false;
        this.field_ob = false;
        this.field_hc = 0;
        this.field_n = new float[16];
        this.field_Sb = 0;
        this.field_G = 1;
        this.field_gc = 0;
        this.field_Vb = true;
        this.field_l = new jaclib.memory.Stream();
        AffineTransform3D discarded$5 = new AffineTransform3D();
        try {
          try {
            this.field_lc = param4;
            this.field_d = param3;
            this.field_Fb = param1;
            java.awt.Dimension var11 = param0.getSize();
            this.field_Z = var11.width;
            this.field_jb = var11.height;
            this.field_m = param5;
            AccountServiceResult.retainRasterPalettes(false, 0, true);
            if (null != this.field_a) {
              this.field_z = new HardwareTextureCache(this, this.field_a);
              this.field_i = new jagex3.graphics2.hw.NativeInterface(this.field_a.getTextureCount(28060), this.field_m);
              for (int var8 = 0; var8 < this.field_a.getTextureCount(28060); var8++) {
                TextureMaterialDefinition var9 = this.field_a.getTextureMetadata(false, var8);
                if (var9 != null) {
                  this.field_i.initTextureMetrics(var8, var9.field_r, var9.field_b);
                }
              }
              return;
            }
            this.field_i = new jagex3.graphics2.hw.NativeInterface(0, this.field_m);
            this.field_z = null;
            return;
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            Throwable var7 = decompiledCaughtException;
            var7.printStackTrace();
            this.clearRendererSlotInUse(-9);
            throw new RuntimeException("");
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          RuntimeException var7_ref = (RuntimeException) (Object) decompiledCaughtException;
          RuntimeException stackIn_12_0 = var7_ref;
          StringBuilder stackIn_12_1 = new StringBuilder().append("bf.<init>(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          StringBuilder stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          StringBuilder stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          StringBuilder stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',');
          if (param3 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    abstract void setStageTextureCoordinateIndex(int param0, byte param1);

    final boolean supportsGraphicsHeaps() {
        return true;
    }

    final HardwareTexture2D createArgbTextureFromPixels(int[] param0, int param1, int param2, boolean param3, int param4) {
        String stackIn_7_2 = null;
        try {
          if (param2 != 0) {
            this.field_Zb = false;
          }
          HardwareTexture2D stackIn_3_0 = this.createTextureFromArgb(0, true, param3, param4, 0, param0, param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var6 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var6;
          StringBuilder stackIn_6_1 = new StringBuilder().append("bf.ID(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void rebuildCanvasSurfaceHandles(byte param0) {
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        Hashtable var2 = new Hashtable();
        if (this.field_gb != null &&
          !this.field_gb.isEmpty()) {
          Enumeration var3 = this.field_gb.keys();
          while (var3.hasMoreElements()) {
            java.awt.Canvas var4 = (java.awt.Canvas) (var3.nextElement());
            var2.put(var4, this.prepareCanvasSurface(-15083, var4));
          }
        }
        if (param0 != 61) {
          this.field_pc = true;
        }
        this.field_gb = var2;
        this.allocateDynamicQuadVertexBuffer(26339);
        this.initializePositionVertexBuffer(24);
        this.createUnitCircleVertexBuffer(-32);
        this.field_wb.allocateDynamicQuadVertices(this, 0);
    }

    final void setActiveTextureStage(int param0, byte param1) {
        if (param0 != this.field_F) {
          this.field_F = param0;
          this.applyActiveTextureUnit((byte) -73);
        }
        if (param1 < 24) {
          this.field_P = (HardwareVertexLayout) null;
        }
    }

    final int getWaterShaderDepthScale(byte param0) {
        if (param0 != 5) {
          this.drawPositionOnlyGeometry(-28);
        }
        return this.field_bc;
    }

    abstract void setTextureAlphaArgument(TextureCombineSource param0, int param1, boolean param2, byte param3);

    final GraphicsMemoryHeap createGraphicsHeap(int param0) {
        HardwareRendererNativeHeap var2 = new HardwareRendererNativeHeap(param0);
        this.field_nc.addLast(107, var2);
        return (GraphicsMemoryHeap) ((Object) var2);
    }

    final void initializeTextureStageState(byte param0) {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        this.field_u = new HardwareTexture[this.field_h];
        this.field_f = new BlendFactorAndModelDecodeSupport[this.field_h];
        this.field_H = new OpenGlTextureCombineMode[this.field_h];
        this.field_w = new OpenGlTextureCombineMode[this.field_h];
        this.field_L = new AffineTransform3D[this.field_h];
        for (int var2 = 0; this.field_h > var2; var2++) {
          this.field_w[var2] = ModulateTextureOperationState.field_a;
          this.field_H[var2] = ModulateTextureOperationState.field_a;
          this.field_f[var2] = RendererAuxiliaryCacheEntry.field_g;
          this.field_L[var2] = new AffineTransform3D();
        }
        this.field_D = new RendererPointLight[-2 + this.field_fc];
        this.field_Kb = (HardwareTexture) ((Object) this.createEmptyTexture2D(BufferElementType.field_h, 8, 1, 1, IterableNodeHashTable.field_g));
        this.selectGraphicsHeap(new HardwareRendererNativeHeap(262144));
        this.field_Eb = this.createVertexLayout(new PackedVertexAttributeLayout[]{new PackedVertexAttributeLayout(new VertexAttributeFormat[]{VertexAttributeFormat.field_b, VertexAttributeFormat.field_j})}, -127);
        this.createVertexLayout(new PackedVertexAttributeLayout[]{new PackedVertexAttributeLayout(new VertexAttributeFormat[]{VertexAttributeFormat.field_b, VertexAttributeFormat.field_c})}, param0 - 229);
        this.createVertexLayout(new PackedVertexAttributeLayout[]{new PackedVertexAttributeLayout(VertexAttributeFormat.field_b), new PackedVertexAttributeLayout(VertexAttributeFormat.field_c), new PackedVertexAttributeLayout(VertexAttributeFormat.field_j), new PackedVertexAttributeLayout(VertexAttributeFormat.field_m)}, -127);
        this.createVertexLayout(new PackedVertexAttributeLayout[]{new PackedVertexAttributeLayout(VertexAttributeFormat.field_b), new PackedVertexAttributeLayout(VertexAttributeFormat.field_c), new PackedVertexAttributeLayout(VertexAttributeFormat.field_j)}, param0 ^ -28);
        HardwareMeshRenderer discarded$0 = new HardwareMeshRenderer(this, 0, 0, false, false);
        this.field_cb = new HardwareMeshRenderer(this, 0, 0, true, true);
        if (param0 != 101) {
          this.refreshMaterialFog(-44);
        }
        HardwareMeshRenderer discarded$1 = new HardwareMeshRenderer(this, 0, 0, false, false);
        this.field_vb = new HardwareMeshRenderer(this, 0, 0, true, true);
        HardwareMeshRenderer discarded$2 = new HardwareMeshRenderer(this, 0, 0, false, false);
        this.field_k = new HardwareMeshRenderer(this, 0, 0, true, true);
        HardwareMeshRenderer discarded$3 = new HardwareMeshRenderer(this, 0, 0, false, false);
        this.field_sb = new HardwareMeshRenderer(this, 0, 0, true, true);
        HardwareMeshRenderer discarded$4 = new HardwareMeshRenderer(this, 0, 0, false, false);
        this.field_pb = new HardwareMeshRenderer(this, 0, 0, true, true);
        this.field_wb = new HardwareQuadBuffers(this);
        this.field_C = this.createIndexBuffer(true, param0 ^ 8799);
        this.rebuildCanvasSurfaceHandles((byte) 61);
        this.field_Tb = new HardwareWaterTextureResources(this);
        this.field_Ob[1] = this.createMaterialEffect(1, (byte) 34);
        this.field_Ob[2] = this.createMaterialEffect(2, (byte) 88);
        this.field_Ob[4] = this.createMaterialEffect(4, (byte) 109);
        this.field_Ob[5] = this.createMaterialEffect(5, (byte) 87);
        this.field_Ob[6] = this.createMaterialEffect(6, (byte) 82);
        this.field_Ob[7] = this.createMaterialEffect(7, (byte) 80);
        this.field_Ob[3] = this.createMaterialEffect(3, (byte) 41);
        this.field_Ob[8] = this.createMaterialEffect(8, (byte) 45);
        this.field_Ob[9] = this.createMaterialEffect(9, (byte) 115);
        if (!this.field_Ob[2].isEffectSupported(3)) {
          this.field_Ob[2] = this.createMaterialEffect(0, (byte) 44);
        }
        if (!this.field_Ob[4].isEffectSupported(3)) {
          this.field_Ob[4] = this.field_Ob[2];
        }
        if (!this.field_Ob[8].isEffectSupported(3)) {
          this.field_Ob[8] = this.field_Ob[4];
        }
        if (!this.field_Ob[9].isEffectSupported(3)) {
          this.field_Ob[9] = this.field_Ob[8];
        }
        this.initializeRenderPipelineState(-122);
        this.resetScissorBounds(param0 ^ 101);
        this.copyFrontBufferToBack();
    }

    void applyPointLights(byte param0) {
        this.field_ic = this.field_B;
        if (param0 < 123) {
          return;
        }
        this.field_B = 0;
    }

    final void prepareUntexturedGeometry(int param0) {
        if (this.field_Yb != 4) {
          this.usePixelProjection(true);
          this.setFogAllowed(false, false);
          this.setLightingEnabled(false, 256);
          this.setDepthTestEnabled((byte) -1, false);
          this.setDepthWriteEnabled(-32, false);
          this.bindMaterialTexture(false, false, -2, 3);
          this.setAlphaBlendMode(true, 1);
          this.setTextureCombineMode(0, false);
          this.field_Yb = 4;
        }
        if (param0 != -23608) {
          this.field_I = false;
        }
    }

    final AffineTransform3D getModelViewTransform(byte param0) {
        if (!this.field_S) {
          this.field_tb.setTransformProduct(this.field_t, (byte) -93, this.field_ec);
          this.field_S = true;
        }
        int var2 = 28 % ((-8 - param0) / 33);
        return this.field_tb;
    }

    final void fillRect(int x, int y, int width, int height, int argb, int blendMode) {
        this.useTwoDimensionalRenderState(86);
        this.setTextureFactorColor((byte) -74, argb);
        this.setTextureColorSource((byte) 121, 0, GameKeyHandler.field_a);
        this.setTextureAlphaSource(GameKeyHandler.field_a, 0, 0);
        this.setAlphaBlendMode(true, blendMode);
        this.field_ec.setScale((float)height, (float)width, 1.0f, -84);
        this.field_ec.translateByIntegers(y, x, 0, 125);
        this.useDrawModelViewTransform((byte) 110);
        this.setMultisamplingEnabled((byte) -126, false);
        this.drawSpriteQuad(2);
        this.setMultisamplingEnabled((byte) -116, true);
        this.setTextureAlphaSource(CipherPacketBuffer.field_p, 0, 0);
        this.setTextureColorSource((byte) 127, 0, CipherPacketBuffer.field_p);
    }

    final int getActiveTextureStageIndex(int param0) {
        if (param0 != 7693) {
          this.applyFixedFunctionLighting(-76);
        }
        return this.field_F;
    }

    final float[] copyProjectionMatrixTransposed(int param0, float[] param1) {
        String stackIn_5_2 = null;
        try {
          param1[param0] = this.field_N[3];
          param1[4] = this.field_N[1];
          param1[8] = this.field_N[2];
          param1[0] = this.field_N[0];
          param1[2] = this.field_N[8];
          param1[13] = this.field_N[7];
          param1[5] = this.field_N[5];
          param1[1] = this.field_N[4];
          param1[9] = this.field_N[6];
          param1[3] = this.field_N[12];
          param1[14] = this.field_N[11];
          param1[10] = this.field_N[10];
          param1[6] = this.field_N[9];
          param1[7] = this.field_N[13];
          param1[11] = this.field_N[14];
          param1[15] = this.field_N[15];
          float[] stackIn_1_0 = (float[]) (param1);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_4_0 = var3;
          StringBuilder stackIn_4_1 = new StringBuilder().append("bf.QE(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    final void setTextureAlphaSource(TextureCombineSource param0, int param1, int param2) {
        try {
          if (param2 != 0) {
            TextureCombineSource var5 = (TextureCombineSource) null;
            this.setTextureAlphaArgument((TextureCombineSource) null, 23, true, (byte) 38);
          }
          this.setTextureAlphaArgument(param0, param1, false, (byte) 111);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "bf.NF(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void setActiveTextureBinding(HardwareTexture param0, int param1) {
        String stackIn_11_2 = null;
        try {
          if (param0 != this.field_u[this.field_F]) {
            this.field_u[this.field_F] = param0;
            if (param0 == null) {
              this.unbindActiveTexture(1);
            } else {
              param0.bindTexture((byte) -50);
            }
            this.field_Yb = this.field_Yb & -2;
          }
          if (param1 != -9135) {
            this.field_mb = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var3;
          StringBuilder stackIn_10_1 = new StringBuilder().append("bf.DG(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    private final boolean uploadLineEndpointVertices(float param0, float param1, float param2, float param3, byte param4, float param5, float param6) {
        jaclib.memory.Buffer var10 = this.field_ac.lockVertexBuffer(true, (byte) -77);
        if (var10 == null) {
          return false;
        }
        jaclib.memory.Stream var9 = this.getBufferWriteStream(-125, var10);
        if (!jaclib.memory.Stream.isNativeBigEndian()) {
          var9.writeFloatLittleEndian(param1);
          var9.writeFloatLittleEndian(param2);
          var9.writeFloatLittleEndian(param3);
          var9.writeFloatLittleEndian(param6);
          var9.writeFloatLittleEndian(param0);
          var9.writeFloatLittleEndian(param5);
        } else {
          var9.writeFloatBigEndian(param1);
          var9.writeFloatBigEndian(param2);
          var9.writeFloatBigEndian(param3);
          var9.writeFloatBigEndian(param6);
          var9.writeFloatBigEndian(param0);
          var9.writeFloatBigEndian(param5);
        }
        var9.flush();
        if (param4 != 47) {
          this.field_gc = 66;
        }
        return this.field_ac.unlockVertexBuffer((byte) -60);
    }

    final int[] getProjectionParameters() {
        return new int[]{this.field_Ub, this.field_lb, this.field_oc, this.field_M};
    }

    final HardwareCubeTexture getEnvironmentCubeTexture(int param0) {
        if (param0 != 29190) {
          return (HardwareCubeTexture) null;
        }
        if (this.field_kb == null) {
          return null;
        }
        return this.field_kb.getHardwareCubeTexture(0);
    }

    final int getWaterTextureConstantColor(int param0) {
        if (param0 != 0) {
          return -88;
        }
        return this.field_E;
    }

    abstract HardwareVertexBuffer createVertexBuffer(boolean param0, byte param1);

    final RenderSprite createSprite(SpriteData data, boolean preferIndexed) {
        int stackIn_17_2 = 0;
        String stackIn_26_2 = null;
        RenderSprite var3 = null;
        int var7 = 0;
        int var8 = 0;
        int var10 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (data.width != 0 &&
            data.height != 0) {
            int[] var12 = new int[data.height * data.width];
            int[] var11 = var12;
            int[] var4 = var11;
            int var5 = 0;
            int var6 = 0;
            if (null != data.alpha) {
              for (var7 = 0; var7 < data.height; var7++) {
                for (var8 = 0; data.width > var8; var8++) {
                  int incrementValue$2 = var6;
                  var6++;
                  var4[incrementValue$2] = TextFieldValidator.bitwiseOr(data.alpha[var5] << 24, data.palette[CanvasListenerRegistration.bitwiseAnd((int) data.indices[var5], 255)]);
                  var5++;
                }
              }
            } else {
              for (var7 = 0; var7 < data.height; var7++) {
                for (var8 = 0; var8 < data.width; var8++) {
                  int incrementValue$0 = var5;
                  var5++;
                  int var9 = data.palette[255 & data.indices[incrementValue$0]];
                  int incrementValue$1 = var6;
                  var6++;
                  int[] stackIn_16_0 = var4;
                  int stackIn_16_1 = incrementValue$1;
                  if (var9 == 0) {
                    stackIn_17_2 = 0;
                  } else {
                    stackIn_17_2 = TextFieldValidator.bitwiseOr(-16777216, var9);
                  }
                  stackIn_16_0[stackIn_16_1] = stackIn_17_2;
                }
              }
            }
            var3 = this.createSpriteFromArgbPixels(110, data.height, var12, 0, data.width, data.width);
          } else {
            var3 = this.createSpriteFromArgbPixels(105, 1, new int[]{0}, 0, 1, 1);
          }
          var3.setSpriteInsets(data.padLeft, data.padTop, data.padRight, data.padBottom);
          RenderSprite stackIn_22_0 = var3;
          return stackIn_22_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3_ref = decompiledCaughtException;
          RuntimeException stackIn_25_0 = var3_ref;
          StringBuilder stackIn_25_1 = new StringBuilder().append("bf.HA(");
          if (data == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(preferIndexed).append(')').toString());
        }
    }

    final int getWaterShaderPlaneDistance(byte param0) {
        if (param0 >= -81) {
          return 6;
        }
        return this.field_O;
    }

    final AffineTransform3D getHardwareTextureTransform(boolean param0) {
        if (param0) {
          this.supportsGraphicsHeaps();
        }
        return this.field_A;
    }

    abstract void applyScissorEnabled(int param0);

    abstract void releaseCanvasSurface(int param0, java.awt.Canvas param1, Object param2);

    final RenderSprite createArgbSprite(int[] pixels, int offset, int stride, int width, int height, boolean param5) {
        String stackIn_5_2 = null;
        try {
          HardwareRenderSprite stackIn_1_0 = new HardwareRenderSprite(this, width, height, pixels, offset, stride);
          return (RenderSprite) ((Object) stackIn_1_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var7 = decompiledCaughtException;
          RuntimeException stackIn_4_0 = var7;
          StringBuilder stackIn_4_1 = new StringBuilder().append("bf.O(");
          if (pixels == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(offset).append(',').append(stride).append(',').append(width).append(',').append(height).append(',').append(param5).append(')').toString());
        }
    }

    abstract HardwareTexture2D createTextureFromArgb(int param0, boolean param1, boolean param2, int param3, int param4, int[] param5, int param6);

    abstract void applyDirectionalLightsEnabled(int param0);

    abstract void applyViewport(int param0);

    final void setDepthRange(int param0, int param1) {
        if (this.field_Mb != param0 ||
          param1 != this.field_x) {
          this.field_Mb = param0;
          this.field_x = param1;
          this.invalidatePerspectiveProjection(-23858);
          this.invalidateOrthographicProjection(-68);
          this.refreshMaterialFog(-26661);
        }
    }

    abstract HardwareVertexLayout createVertexLayout(PackedVertexAttributeLayout[] param0, int param1);

    final void setActiveTextureCombineOperations(OpenGlTextureCombineMode param0, boolean param1, OpenGlTextureCombineMode param2) {
        String stackIn_12_2 = null;
        String stackIn_15_2 = null;
        try {
          boolean var4_int = false;
          if (this.field_H[this.field_F] != param0) {
            this.field_H[this.field_F] = param0;
            this.applyTextureColorCombineMode(0);
            var4_int = true;
          }
          if (!param1) {
            this.field_m = -92;
          }
          if (this.field_w[this.field_F] != param2) {
            this.field_w[this.field_F] = param2;
            this.applyTextureAlphaCombineMode((byte) -125);
            var4_int = true;
          }
          if (var4_int) {
            this.field_Yb = this.field_Yb & -30;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_11_0 = var4;
          StringBuilder stackIn_11_1 = new StringBuilder().append("bf.GF(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          StringBuilder stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    private final void applyProjectionDepthCoefficients(byte param0) {
        this.field_n[14] = this.field_mc;
        this.field_n[10] = this.field_T;
        if (param0 <= 7) {
          this.field_f = (BlendFactorAndModelDecodeSupport[]) null;
        }
    }

    private final boolean isHardwareEffectSlotThreeSupported(int param0) {
        if (param0 != -7865) {
          this.createMaterialEffect(61, (byte) -27);
        }
        return this.field_Ob[3].isEffectSupported(3);
    }

    private final void allocateDynamicQuadVertexBuffer(int param0) {
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        this.field_s = this.createVertexBuffer(false, (byte) 111);
        if (param0 != 26339) {
          this.field_Wb = 0.4179408848285675f;
        }
        this.field_s.allocateVertexBuffer(28, param0 ^ -26259, 140);
        int var2 = 0;
        scanLoop1: while (true) {
          if (var2 < 4) {
            jaclib.memory.Buffer var3 = this.field_s.lockVertexBuffer(true, (byte) -64);
            if (var3 != null) {
              jaclib.memory.Stream var4 = this.getBufferWriteStream(84, var3);
              if (jaclib.memory.Stream.isNativeBigEndian()) {
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(1.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(1.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(1.0f);
                var4.writeFloatBigEndian(1.0f);
                var4.writeFloatBigEndian(1.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(1.0f);
                var4.writeFloatBigEndian(1.0f);
                var4.writeFloatBigEndian(1.0f);
                var4.writeFloatBigEndian(1.0f);
                var4.writeFloatBigEndian(1.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(1.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(1.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(0.0f);
                var4.writeFloatBigEndian(0.0f);
              } else {
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(1.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(1.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(1.0f);
                var4.writeFloatLittleEndian(1.0f);
                var4.writeFloatLittleEndian(1.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(1.0f);
                var4.writeFloatLittleEndian(1.0f);
                var4.writeFloatLittleEndian(1.0f);
                var4.writeFloatLittleEndian(1.0f);
                var4.writeFloatLittleEndian(1.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(1.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(1.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(0.0f);
                var4.writeFloatLittleEndian(0.0f);
              }
              var4.flush();
              if (this.field_s.unlockVertexBuffer((byte) -60)) {
                break scanLoop1;
              }
            }
            var2++;
            continue;
          }
          break;
        }
        this.field_P = this.createVertexLayout(new PackedVertexAttributeLayout[]{new PackedVertexAttributeLayout(new VertexAttributeFormat[]{VertexAttributeFormat.field_b, VertexAttributeFormat.field_j, VertexAttributeFormat.field_j})}, -128);
        return;
    }

    final int getFarClipDistance() {
        return this.field_x;
    }

    final void useIdentityProjection(int param0) {
        if (param0 != -32) {
          return;
        }
        if (this.field_bb != ArchiveIndex.field_d) {
          DialogFontAndRenderState var2 = this.field_bb;
          this.field_bb = ArchiveIndex.field_d;
          if (var2.usesProjectionTransform((byte) -92)) {
            this.invalidateHardwareModelView(true);
          }
          this.field_Yb = this.field_Yb & -32;
          this.field_N = this.field_W;
        }
    }

    final void setFogEnabled(boolean param0, int param1) {
        if (this.field_I != param0) {
          this.field_I = param0 ? true : false;
          this.applyFogEnabled(false);
        }
        if (param1 >= -82) {
          this.setActiveTextureStage(-60, (byte) -4);
        }
    }

    private final void refreshMaterialModelView(int param0) {
        if (this.field_bb == SoundPlayback.field_e) {
          float var2_float = this.getPixelCenterOffset((byte) 42);
          this.field_ec.translate(var2_float, (byte) -127, 0.0f, var2_float);
        }
        this.field_S = false;
        int var2 = 59 % ((-19 - param0) / 51);
        this.applyModelViewMatrix((byte) 103);
        if (null != this.field_nb) {
          this.field_nb.updateEffectModelView((byte) -25);
        }
    }

    final jaclib.memory.heap.NativeHeapBuffer allocateGraphicsHeapBuffer(byte param0, int param1, boolean param2) {
        if (param0 != -77) {
          this.allocateDynamicQuadVertexBuffer(86);
        }
        return this.field_Qb.allocate(param1, param2);
    }

    abstract void applyModelViewMatrix(byte param0);

    abstract HardwareCubeTexture createCubeTextureFromFaces(int param0, int param1, boolean param2, int[][] param3);

    final void setLightingEnabled(boolean param0, int param1) {
        if (param1 != 256) {
          this.field_M = -28;
        }
        if (this.field_ob != param0) {
          this.field_ob = param0 ? true : false;
          this.applyFixedFunctionLighting(param1 - 256);
          this.field_Yb = this.field_Yb & -8;
        }
    }

    final RendererBitmapFont createFont(BitmapFontMetrics metrics, SpriteData[] glyphSprites, boolean param2) {
        String stackIn_5_2 = null;
        String stackIn_8_2 = null;
        try {
          HardwareAtlasBitmapFont stackIn_1_0 = new HardwareAtlasBitmapFont(this, metrics, glyphSprites, param2);
          return (RendererBitmapFont) ((Object) stackIn_1_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_4_0 = var4;
          StringBuilder stackIn_4_1 = new StringBuilder().append("bf.E(");
          if (metrics == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          StringBuilder stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (glyphSprites == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(')').toString());
        }
    }

    abstract boolean supportsVolumeTextureFormat(BufferElementType param0, int param1, TextureComponentLayout param2);

    abstract void applyProjectionMatrix(int param0);

    abstract void bindVertexStream(int param0, HardwareVertexBuffer param1, int param2);

    final void getClip(int[] bounds) {
        try {
          bounds[1] = this.field_Nb;
          bounds[3] = this.field_V;
          bounds[0] = this.field_R;
          bounds[2] = this.field_gc;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "bf.K(" + (bounds != null ? "{...}" : "null") + ')');
        }
    }

    final AffineTransform3D getTextureTransformForActiveStage(int param0) {
        if (param0 != 12343) {
          this.createIndexBuffer(true, 123);
        }
        return this.field_L[this.field_F];
    }

    abstract void setMultisamplingEnabled(byte param0, boolean param1);

    abstract void applyFixedFunctionLighting(int param0);

    abstract void applyDepthTestEnabled(boolean param0);

    final void prepareHardwareSpriteDrawing(byte param0) {
        if (param0 <= 102) {
          this.field_Ab = false;
        }
        if (this.field_Yb != 2) {
          this.usePixelProjection(true);
          this.setFogAllowed(false, false);
          this.setLightingEnabled(false, 256);
          this.setDepthTestEnabled((byte) -1, false);
          this.setDepthWriteEnabled(-32, false);
          this.bindMaterialTexture(false, false, -2, 3);
          this.field_Yb = 2;
        }
    }

    abstract void applyTextureTransform(int param0);

    abstract void invalidateViewTransform(int param0);

    final HardwareTexture2D createPackedFloatTexture(boolean param0, int param1, float[] param2, TextureComponentLayout param3, byte param4, int param5) {
        String stackIn_5_2 = null;
        String stackIn_8_2 = null;
        try {
          int var7_int = -99 / ((-30 - param4) / 62);
          HardwareTexture2D stackIn_1_0 = this.createTextureFromFloats(param2, param5, param3, false, 0, param1, 0, param0);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var7 = decompiledCaughtException;
          RuntimeException stackIn_4_0 = var7;
          StringBuilder stackIn_4_1 = new StringBuilder().append("bf.ND(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          StringBuilder stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    abstract void applyDepthWriteEnabled(int param0);

    abstract void applyDirectionalLights(byte param0);

    private final void drawWithDefaultVertexLayout(PrimitiveTopology param0, byte param1, int param2) {
        try {
          this.bindVertexStream(1, this.field_s, 0);
          this.bindVertexLayout(this.field_P, (byte) 75);
          this.drawPrimitives(true, param0, param2, 0);
          if (param1 <= 122) {
            this.applyTextureFactorColor(26);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "bf.KF(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final int getTrackedGraphicsMemoryBytes(byte param0) {
        if (param0 >= -1) {
          return -116;
        }
        return this.field_qb + this.field_jc + this.field_j;
    }

    abstract void bindVertexLayout(HardwareVertexLayout param0, byte param1);

    void releaseRendererResources() {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (!this.field_qc) {
          IntrusiveNode var1 = this.field_nc.first(268435455);
          while (var1 != null) {
            ((HardwareRendererNativeHeap) (var1)).closeHardwareRendererHeap(127);
            var1 = this.field_nc.next((byte) 103);
          }
          Enumeration var1_ref = this.field_gb.keys();
          while (var1_ref.hasMoreElements()) {
            java.awt.Canvas var2 = (java.awt.Canvas) (var1_ref.nextElement());
            this.releaseCanvasSurface(0, var2, this.field_gb.get(var2));
          }
          RendererBitmapFont.releaseRasterPaletteReferences(63, true, false);
          this.field_i.release();
          this.field_qc = true;
        }
    }

    final void setTextureColorSource(byte param0, int param1, TextureCombineSource param2) {
        try {
          this.setTextureColorArgument(false, param1, true, param2, false);
          if (param0 <= 117) {
            this.field_Vb = true;
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "bf.EE(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    abstract void applyTextureFactorColor(int param0);

    final void releaseDeviceDrawResources(int param0) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        Enumeration var2 = this.field_gb.keys();
        while (var2.hasMoreElements()) {
          java.awt.Canvas var3 = (java.awt.Canvas) (var2.nextElement());
          this.releaseCanvasSurface(0, var3, this.field_gb.get(var3));
        }
        this.field_s.releaseBuffer(4665);
        this.field_ac.releaseBuffer(4665);
        this.field_K.releaseBuffer(4665);
        this.field_cb.releaseMeshBufferBindings(0);
        this.field_vb.releaseMeshBufferBindings(0);
        this.field_k.releaseMeshBufferBindings(param0 + 0);
        this.field_sb.releaseMeshBufferBindings(0);
        this.field_pb.releaseMeshBufferBindings(param0);
        this.field_wb.releaseDynamicQuadVertices(126);
        this.field_C.releaseBuffer(4665);
    }

    final void setProjectionParameters(int param0, int param1, int param2, int param3) {
        this.field_lb = param1;
        this.field_oc = param2;
        this.field_Ub = param0;
        this.field_M = param3;
        this.invalidateOrthographicProjection(-68);
        this.invalidatePerspectiveProjection(-23858);
        this.useIdentityProjection(-32);
        this.clearHardwareRenderTargetReference(-7);
    }

    private final void refreshMaterialFog(int param0) {
        if (param0 != -26661) {
          this.field_k = (HardwareMeshRenderer) null;
        }
        if (this.field_nb != null) {
          this.field_nb.updateEffectFogParameters(10);
        }
        this.applyFogRange((byte) -121);
    }

    private final void checkDirectionalLightUpdateGuard(int param0) {
        if (param0 != 27304) {
          this.field_fb = 1.323685884475708f;
        }
    }

    final void usePixelProjection(boolean param0) {
        if (!param0) {
          this.releaseRendererResources();
        }
        if (SoundPlayback.field_e != this.field_bb) {
          DialogFontAndRenderState var2 = this.field_bb;
          this.field_bb = SoundPlayback.field_e;
          if (var2.usesProjectionTransform((byte) -92)) {
            this.invalidateHardwareModelView(true);
          }
          this.rebuildPixelProjection((byte) -122);
          this.field_N = this.field_yb;
          this.refreshMaterialProjection(false);
          this.field_Yb = this.field_Yb & -25;
        }
    }

    abstract void applyFogRange(byte param0);

    private final void refreshMaterialProjection(boolean param0) {
        this.applyProjectionMatrix(-79);
        if (null != this.field_nb) {
          this.field_nb.updateEffectProjection(404277666);
        }
        if (param0) {
          this.field_ec = (AffineTransform3D) null;
        }
    }

    final void resetScissorBounds(int param0) {
        this.field_gc = this.field_Z;
        this.field_V = this.field_jb;
        this.field_R = param0;
        this.field_Nb = 0;
        if (this.field_Cb) {
          this.field_Cb = false;
          this.applyScissorEnabled(0);
        }
        this.clearHardwareRenderTargetReference(-7);
    }

    final jaclib.memory.Stream getBufferWriteStream(int param0, jaclib.memory.Buffer param1) {
        String stackIn_5_2 = null;
        try {
          this.field_l.setBuffer(param1);
          int var3_int = 107 / ((param0 + 48) / 50);
          jaclib.memory.Stream stackIn_1_0 = this.field_l;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_4_0 = var3;
          StringBuilder stackIn_4_1 = new StringBuilder().append("bf.RF(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    final void drawLine(int x1, int y1, int x2, int y2, int argb, int blendMode) {
        float var7 = (float)(-x1) + (float)x2;
        float var8 = (float)y2 - (float)y1;
        if (var7 == 0.0f &&
          0.0f == var8) {
          var7 = 1.0f;
        } else {
          float var9 = (float)(1.0 / Math.sqrt((double)(var8 * var8 + var7 * var7)));
          var7 = var7 * var9;
          var8 = var8 * var9;
        }
        if (!this.uploadLineEndpointVertices(var8 + (float)y2, (float)x1, (float)y1, 0.0f, (byte) 47, 0.0f, var7 + (float)x2)) {
          return;
        }
        this.useTwoDimensionalRenderState(84);
        this.setTextureFactorColor((byte) -74, argb);
        this.setTextureColorSource((byte) 124, 0, GameKeyHandler.field_a);
        this.setTextureAlphaSource(GameKeyHandler.field_a, 0, 0);
        this.setAlphaBlendMode(true, blendMode);
        this.resetDrawTransform((byte) 120);
        this.setMultisamplingEnabled((byte) -117, false);
        this.drawPositionOnlyGeometry(0);
        this.setMultisamplingEnabled((byte) -119, true);
        this.setTextureAlphaSource(CipherPacketBuffer.field_p, 0, 0);
        this.setTextureColorSource((byte) 123, 0, CipherPacketBuffer.field_p);
    }

    abstract void applyAlphaTestEnabled(byte param0);

    final void selectGraphicsHeap(GraphicsMemoryHeap param0) {
        try {
          this.field_Qb = ((HardwareRendererNativeHeap) (param0)).field_h;
          this.field_Q = this.field_Qb.allocate(32768, false);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "bf.NA(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    private final void drawPositionOnlyGeometry(int param0) {
        this.bindVertexStream(1, this.field_ac, 0);
        this.bindVertexLayout(this.field_xb, (byte) 75);
        this.drawPrimitives(true, DualLinkNode.field_m, 1, param0);
    }

    final void resetActiveTextureTransform(int param0) {
        if (param0 != -21041) {
          this.resetDrawTransform((byte) 82);
        }
        if (RendererAuxiliaryCacheEntry.field_g != this.field_f[this.field_F]) {
          this.field_f[this.field_F] = RendererAuxiliaryCacheEntry.field_g;
          this.field_L[this.field_F].setIdentity((byte) -59);
          this.refreshMaterialTextureTransform(15);
        }
    }

    private final void rebuildOrthographicProjection(byte param0) {
        if (param0 < 25) {
          this.setClip(-57, 60, -65, 127);
        }
        if (!this.field_hb) {
          float[] var9 = this.field_U;
          float[] var2 = var9;
          float var3 = (float)this.field_Mb;
          float var4 = (float)this.field_x;
          float var5 = (float)(-this.field_lb) * this.field_db / (float)this.field_M;
          float var6 = (float)(-this.field_Ub) * this.field_db / (float)this.field_oc;
          float var7 = (float)(this.field_Z - this.field_Ub) * this.field_db / (float)this.field_oc;
          float var8 = (float)(-this.field_lb + this.field_jb) * this.field_db / (float)this.field_M;
          if (var7 != var6 &&
            var8 != var5) {
            var9[2] = 0.0f;
            var9[15] = 1.0f;
            var9[9] = 0.0f;
            var9[13] = (var8 + var5) / (-var5 + var8);
            var9[0] = 2.0f / (-var6 + var7);
            var9[1] = 0.0f;
            var9[11] = 0.0f;
            var9[7] = 0.0f;
            var9[3] = 0.0f;
            var9[5] = 2.0f / (-var5 + var8);
            var9[6] = 0.0f;
            var9[10] = 1.0f / (-var4 + var3);
            var9[8] = 0.0f;
            var9[14] = var3 / (-var4 + var3);
            var9[4] = 0.0f;
            var9[12] = (var6 + var7) / (var6 - var7);
          } else {
            var2[4] = 0.0f;
            var2[9] = 0.0f;
            var2[1] = 0.0f;
            var2[14] = 0.0f;
            var2[13] = 0.0f;
            var2[3] = 0.0f;
            var2[2] = 0.0f;
            var2[8] = 0.0f;
            var2[15] = 1.0f;
            var2[0] = 1.0f;
            var2[10] = 1.0f;
            var2[11] = 0.0f;
            var2[5] = 1.0f;
            var2[7] = 0.0f;
            var2[12] = 0.0f;
            var2[6] = 0.0f;
          }
          this.checkDirectionalLightUpdateGuard(27304);
          this.field_hb = true;
        }
    }

    void advanceRendererTime(int param0) {
        if (this.field_z != null) {
          this.field_z.ageCachedHardwareTextures((byte) 126);
        }
        this.field_r = param0 & 2147483647;
    }

    private final void useTwoDimensionalRenderState(int param0) {
        if (this.field_Yb != 1) {
          this.usePixelProjection(true);
          this.setFogAllowed(false, false);
          this.setLightingEnabled(false, 256);
          this.setDepthTestEnabled((byte) -1, false);
          this.setDepthWriteEnabled(-32, false);
          this.bindMaterialTexture(false, false, -2, 3);
          this.setTextureCombineMode(1, false);
          this.setActiveTextureBinding(this.field_Kb, -9135);
          this.field_Yb = 1;
        }
        if (param0 <= 40) {
          this.resetActiveTextureTransform(23);
        }
    }

    abstract void applyAlphaBlendEnabled(byte param0);

    abstract void applyScissorRectangle(int param0);

    final void setClip(int left, int top, int right, int bottom) {
        if (left <= 0 &&
          right >= -1 + this.field_Z &&
          0 >= top &&
          this.field_jb - 1 <= bottom) {
          this.resetScissorBounds(0);
          return;
        }
        this.field_Nb = top < 0 ? 0 : top;
        this.field_R = left >= 0 ? left : 0;
        this.field_V = this.field_Z >= bottom ? bottom : 0;
        this.field_gc = right <= this.field_Z ? right : 0;
        if (!this.field_Cb) {
          this.field_Cb = true;
          this.applyScissorEnabled(0);
        }
        this.applyScissorRectangle(97);
        this.clearHardwareRenderTargetReference(-7);
    }

    void initializeRenderPipelineState(int param0) {
        this.applyPipelineState(0);
        int var2 = 23 % ((param0 + 65) / 51);
    }

    abstract HardwareTexture2D createEmptyTexture2D(BufferElementType param0, int param1, int param2, int param3, TextureComponentLayout param4);

    final void setActiveTextureTransformMode(BlendFactorAndModelDecodeSupport param0, byte param1) {
        try {
          this.field_f[this.field_F] = param0;
          this.refreshMaterialTextureTransform(15);
          int var3_int = 19 / ((-7 - param1) / 55);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "bf.LD(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    abstract void setTextureColorArgument(boolean param0, int param1, boolean param2, TextureCombineSource param3, boolean param4);

    abstract void applyDirectionalLightColors(byte param0);

    abstract float getPixelCenterOffset(byte param0);

    private final void invalidateOrthographicProjection(int param0) {
        if (param0 != -68) {
          this.field_hb = false;
        }
        this.field_hb = false;
        this.rebuildOrthographicProjection((byte) 82);
        if (this.field_bb == SoftwareScanlineMask.field_f) {
          this.refreshMaterialProjection(false);
        }
    }

    abstract HardwareTexture2D createTextureFromFloats(float[] param0, int param1, TextureComponentLayout param2, boolean param3, int param4, int param5, int param6, boolean param7);

    abstract void applyActiveTextureUnit(byte param0);

    private final void refreshMaterialTextureTransform(int param0) {
        this.applyTextureTransform(-118);
        if (null != this.field_nb) {
          this.field_nb.updateEffectTextureTransform(18580);
        }
        if (param0 != 15) {
          this.checkDirectionalLightUpdateGuard(1);
        }
    }

    static {
    }
}
