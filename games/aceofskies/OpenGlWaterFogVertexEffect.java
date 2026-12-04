/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlWaterFogVertexEffect extends OpenGlMaterialEffect {
    static java.awt.Color field_h;
    private boolean field_i;
    private WidgetMenuEntryAndDisplayState field_n;
    private boolean field_j;
    private WidgetMenuEntryAndDisplayState field_g;
    private WidgetMenuEntryAndDisplayState field_m;
    private boolean field_e;
    static boolean field_k;
    private LegacyOpenGlTexture2D field_l;
    private WidgetMenuEntryAndDisplayState field_d;
    private boolean field_f;

    final void enableEffect(boolean param0, boolean param1) {
        this.field_i = param1 ? true : false;
        this.field_a.selectOpenGlTextureUnit(param0, 1);
        this.field_a.bindTextureOnActiveStage(this.field_l, 1);
        this.field_a.setTextureCombineOperations(34165, -26625, 7681);
        this.field_a.setOpenGlColorCombineArgument(34166, 768, 34176, 0);
        this.field_a.setOpenGlColorCombineArgument(5890, 770, 34176, 2);
        this.field_a.setOpenGlAlphaCombineArgument(770, 34168, 0, (byte) 95);
        this.field_a.selectOpenGlTextureUnit(false, 0);
        this.enableWaterFogVertexProgram(-120);
    }

    final void disableEffect(byte param0) {
        if (this.field_e) {
          jaggl.OpenGL.glBindProgramARB(34336, 0);
          jaggl.OpenGL.glDisable(34820);
          jaggl.OpenGL.glDisable(34336);
          this.field_e = false;
        }
        this.field_a.selectOpenGlTextureUnit(false, 1);
        this.field_a.bindTextureOnActiveStage((FixedFunctionOpenGlTexture) null, 1);
        if (param0 < 5) {
          OpenGlWaterFogVertexEffect.clearDeclaredStaticReferences(-66);
          this.field_a.setTextureCombineOperations(8448, -26625, 8448);
          this.field_a.setOpenGlColorCombineArgument(5890, 768, 34176, 0);
          this.field_a.setOpenGlColorCombineArgument(34166, 770, 34176, 2);
          this.field_a.setOpenGlAlphaCombineArgument(770, 5890, 0, (byte) 93);
          this.field_a.selectOpenGlTextureUnit(false, 0);
          if (this.field_j) {
            this.field_a.setOpenGlColorCombineArgument(5890, 768, 34176, 0);
            this.field_a.setOpenGlAlphaCombineArgument(770, 5890, 0, (byte) 109);
            this.field_j = false;
            return;
          }
          return;
        }
        this.field_a.setTextureCombineOperations(8448, -26625, 8448);
        this.field_a.setOpenGlColorCombineArgument(5890, 768, 34176, 0);
        this.field_a.setOpenGlColorCombineArgument(34166, 770, 34176, 2);
        this.field_a.setOpenGlAlphaCombineArgument(770, 5890, 0, (byte) 93);
        this.field_a.selectOpenGlTextureUnit(false, 0);
        if (!this.field_j) {
          return;
        }
        this.field_a.setOpenGlColorCombineArgument(5890, 768, 34176, 0);
        this.field_a.setOpenGlAlphaCombineArgument(770, 5890, 0, (byte) 109);
        this.field_j = false;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        int var1 = -12 % ((0 - param0) / 54);
        field_h = null;
    }

    private final void updateWaterFogShaderParameters(byte param0) {
        int var2 = 42 / ((-30 - param0) / 51);
        if (this.field_e) {
          int var3 = this.field_a.getFarClipDistance();
          int var4 = this.field_a.getNearClipDistance();
          float var5 = (float)var3 - (float)(-var4 + var3) * 0.125f;
          float var6 = (float)var3 - 0.25f * (float)(-var4 + var3);
          jaggl.OpenGL.glProgramLocalParameter4fARB(34336, 0, var6, var5, 1.0f / (float)this.field_a.field_U, (float)this.field_a.field_Lb / 255.0f);
          this.field_a.selectOpenGlTextureUnit(false, 1);
          this.field_a.setTextureEnvironmentArgb(2, this.field_a.field_Dc);
          this.field_a.selectOpenGlTextureUnit(false, 0);
        }
    }

    final void refreshEffectState(int param0, boolean param1) {
        if (param0 != 4096) {
          FixedFunctionOpenGlTexture var4 = (FixedFunctionOpenGlTexture) null;
          this.bindEffectTexture(-78, -62, (FixedFunctionOpenGlTexture) null);
        }
    }

    OpenGlWaterFogVertexEffect(OpenGlRenderer param0) {
        super(param0);
        boolean stackIn_8_1 = false;
        boolean stackIn_11_2 = false;
        boolean stackIn_14_2 = false;
        String stackIn_22_2 = null;
        this.field_j = false;
        try {
          if (!this.field_a.field_x) {
            this.field_f = false;
            return;
          }
          this.field_m = MenuScreen.compileOpenGlAssemblyProgram((byte) 32, 34336, this.field_a, "!!ARBvp1.0\nATTRIB  iPos         = vertex.position;\nATTRIB  iColour      = vertex.color;\nATTRIB  iTexCoord    = vertex.texcoord[0];\nOUTPUT  oPos         = result.position;\nOUTPUT  oColour      = result.color;\nOUTPUT  oTexCoord0   = result.texcoord[0];\nOUTPUT  oTexCoord1   = result.texcoord[1];\nOUTPUT  oFogCoord    = result.fogcoord;\nPARAM   fogParams    = program.local[0];\nPARAM   waterPlane   = program.local[1];\nPARAM   tMatrix[4]   = { state.matrix.texture[0] };\nPARAM   pMatrix[4]   = { state.matrix.projection };\nPARAM   mvMatrix[4]  = { state.matrix.modelview };\nTEMP    viewPos, fogFactor;\nDP4   viewPos.x, mvMatrix[0], iPos;\nDP4   viewPos.y, mvMatrix[1], iPos;\nDP4   viewPos.z, mvMatrix[2], iPos;\nDP4   viewPos.w, mvMatrix[3], iPos;\nSUB   fogFactor.x, -viewPos.z, fogParams.x;\nMUL   fogFactor.x, fogFactor.x, 0.001953125;\nMAD   fogFactor.y, iTexCoord.z, fogParams.z, fogParams.w;\nSUB   fogFactor.z, -viewPos.z, fogParams.y;\nMUL   fogFactor.z, fogFactor.z, 0.00390625;\nMUL   fogFactor.x, fogFactor.x, fogFactor.y;\nMIN   fogFactor, fogFactor, 1;\nMAX   fogFactor, fogFactor, 0;\nMUL   fogFactor.z, fogFactor.z, iTexCoord.z;\nMAD   viewPos.xyz, waterPlane.xyzw, fogFactor.zzzz, viewPos.xyzw;\nMAX   oTexCoord1.xyz, fogFactor.xxxx, fogFactor.yyyy;\nMOV   oTexCoord1.w, 1;\nMOV   oColour, iColour;\nDP4   oPos.x, pMatrix[0], viewPos;\nDP4   oPos.y, pMatrix[1], viewPos;\nDP4   oPos.z, pMatrix[2], viewPos;\nDP4   oPos.w, pMatrix[3], viewPos;\nMOV   oFogCoord.x, viewPos.z;\nDP3   oTexCoord0.x, tMatrix[0], iTexCoord;\nDP3   oTexCoord0.y, tMatrix[1], iTexCoord;\nMOV   oTexCoord0.zw, iTexCoord;\nEND\n");
          this.field_g = MenuScreen.compileOpenGlAssemblyProgram((byte) 34, 34336, this.field_a, "!!ARBvp1.0\nATTRIB  iPos         = vertex.position;\nATTRIB  iNormal      = vertex.normal;\nATTRIB  iColour      = vertex.color;\nATTRIB  iTexCoord    = vertex.texcoord[0];\nOUTPUT  oPos         = result.position;\nOUTPUT  oColour      = result.color;\nOUTPUT  oTexCoord0   = result.texcoord[0];\nOUTPUT  oTexCoord1   = result.texcoord[1];\nOUTPUT  oFogCoord    = result.fogcoord;\nPARAM   fogParams    = program.local[0];\nPARAM   waterPlane   = program.local[1];\nPARAM   tMatrix[4]   = { state.matrix.texture[0] };\nPARAM   pMatrix[4]   = { state.matrix.projection };\nPARAM   mvMatrix[4]  = { state.matrix.modelview };\nTEMP    viewPos, viewNormal, fogFactor, colour, ndotl;\nDP4   viewPos.x, mvMatrix[0], iPos;\nDP4   viewPos.y, mvMatrix[1], iPos;\nDP4   viewPos.z, mvMatrix[2], iPos;\nDP4   viewPos.w, mvMatrix[3], iPos;\nSUB   fogFactor.x, -viewPos.z, fogParams.x;\nMUL   fogFactor.x, fogFactor.x, 0.001953125;\nMAD   fogFactor.y, iTexCoord.z, fogParams.z, fogParams.w;\nSUB   fogFactor.z, -viewPos.z, fogParams.y;\nMUL   fogFactor.z, fogFactor.z, 0.00390625;\nMUL   fogFactor.x, fogFactor.x, fogFactor.y;\nMIN   fogFactor, fogFactor, 1;\nMAX   fogFactor, fogFactor, 0;\nMUL   fogFactor.z, fogFactor.z, iTexCoord.z;\nMAD   viewPos.xyz, waterPlane.xyzw, fogFactor.zzzz, viewPos.xyzw;\nMAX   oTexCoord1.xyz, fogFactor.xxxx, fogFactor.yyyy;\nMOV   oTexCoord1.w, 1;\nDP3   viewNormal.x, mvMatrix[0], iNormal;\nDP3   viewNormal.y, mvMatrix[1], iNormal;\nDP3   viewNormal.z, mvMatrix[2], iNormal;\nDP3   ndotl.x, viewNormal, state.light[0].position;\nDP3   ndotl.y, viewNormal, state.light[1].position;\nMAX   ndotl, ndotl, 0;\nMOV   colour, state.lightmodel.ambient;\nMAD   colour, state.light[0].diffuse, ndotl.xxxx, colour;\nMAD   colour, state.light[1].diffuse, ndotl.yyyy, colour;\nMUL   oColour, iColour, colour;\nDP4   oPos.x, pMatrix[0], viewPos;\nDP4   oPos.y, pMatrix[1], viewPos;\nDP4   oPos.z, pMatrix[2], viewPos;\nDP4   oPos.w, pMatrix[3], viewPos;\nMOV   oFogCoord.x, viewPos.z;\nDP3   oTexCoord0.x, tMatrix[0], iTexCoord;\nDP3   oTexCoord0.y, tMatrix[1], iTexCoord;\nMOV   oTexCoord0.zw, iTexCoord;\nEND\n");
          this.field_n = MenuScreen.compileOpenGlAssemblyProgram((byte) 113, 34336, this.field_a, "!!ARBvp1.0\nATTRIB  iPos         = vertex.position;\nATTRIB  iColour      = vertex.color;\nATTRIB  iTexCoord    = vertex.texcoord[0];\nOUTPUT  oPos         = result.position;\nOUTPUT  oColour      = result.color;\nOUTPUT  oTexCoord0   = result.texcoord[0];\nOUTPUT  oTexCoord1   = result.texcoord[1];\nOUTPUT  oFogCoord    = result.fogcoord;\nPARAM   fogParams    = program.local[0];\nPARAM   waterPlane   = program.local[1];\nPARAM   pMatrix[4]   = { state.matrix.projection };\nPARAM   mvMatrix[4]  = { state.matrix.modelview };\nPARAM   texMatrix[4] = { state.matrix.texture[0] };\nTEMP    viewPos, fogFactor, depth;\nDP4   viewPos.x, mvMatrix[0], iPos;\nDP4   viewPos.y, mvMatrix[1], iPos;\nDP4   viewPos.z, mvMatrix[2], iPos;\nDP4   viewPos.w, mvMatrix[3], iPos;\nSUB   fogFactor.x, -viewPos.z, fogParams.x;\nMUL   fogFactor.x, fogFactor.x, 0.001953125;\nDP4   depth, waterPlane, viewPos;\nMAD   fogFactor.y, -depth, fogParams.z, fogParams.w;\nSUB   fogFactor.z, -viewPos.z, fogParams.y;\nMUL   fogFactor.z, fogFactor.z, 0.00390625;\nMIN   fogFactor, fogFactor, 1;\nMAX   fogFactor, fogFactor, 0;\nMUL   fogFactor.z, fogFactor.z, -depth;\nMAD   viewPos.xyz, waterPlane.xyzw, fogFactor.zzzz, viewPos.xyzw;\nMAX   oTexCoord1.xyz, fogFactor.xxxx, fogFactor.yyyy;\nMOV   oTexCoord1.w, 1;\nMOV   oColour, iColour;\nDP4   oPos.x, pMatrix[0], viewPos;\nDP4   oPos.y, pMatrix[1], viewPos;\nDP4   oPos.z, pMatrix[2], viewPos;\nDP4   oPos.w, pMatrix[3], viewPos;\nMOV   oFogCoord.x, viewPos.z;\nDP4   oTexCoord0.x, texMatrix[0], iTexCoord;\nDP4   oTexCoord0.y, texMatrix[1], iTexCoord;\nDP4   oTexCoord0.z, texMatrix[2], iTexCoord;\nMOV   oTexCoord0.w, 1;\nEND\n");
          this.field_d = MenuScreen.compileOpenGlAssemblyProgram((byte) 107, 34336, this.field_a, "!!ARBvp1.0\nATTRIB  iPos         = vertex.position;\nATTRIB  iNormal      = vertex.normal;\nATTRIB  iColour      = vertex.color;\nATTRIB  iTexCoord    = vertex.texcoord[0];\nOUTPUT  oPos         = result.position;\nOUTPUT  oColour      = result.color;\nOUTPUT  oTexCoord0   = result.texcoord[0];\nOUTPUT  oTexCoord1   = result.texcoord[1];\nOUTPUT  oFogCoord    = result.fogcoord;\nPARAM   fogParams    = program.local[0];\nPARAM   waterPlane   = program.local[1];\nPARAM   pMatrix[4]   = { state.matrix.projection };\nPARAM   mvMatrix[4]  = { state.matrix.modelview };\nPARAM   texMatrix[4] = { state.matrix.texture[0] };\nTEMP    viewPos, viewNormal, fogFactor, depth, colour, ndotl;\nDP4   viewPos.x, mvMatrix[0], iPos;\nDP4   viewPos.y, mvMatrix[1], iPos;\nDP4   viewPos.z, mvMatrix[2], iPos;\nDP4   viewPos.w, mvMatrix[3], iPos;\nSUB   fogFactor.x, -viewPos.z, fogParams.x;\nMUL   fogFactor.x, fogFactor.x, 0.001953125;\nDP4   depth, waterPlane, viewPos;\nMAD   fogFactor.y, -depth, fogParams.z, fogParams.w;\nSUB   fogFactor.z, -viewPos.z, fogParams.y;\nMUL   fogFactor.z, fogFactor.z, 0.00390625;\nMIN   fogFactor, fogFactor, 1;\nMAX   fogFactor, fogFactor, 0;\nMUL   fogFactor.z, fogFactor.z, -depth;\nMAD   viewPos.xyz, waterPlane.xyzw, fogFactor.zzzz, viewPos.xyzw;\nMAX   oTexCoord1.xyz, fogFactor.xxxx, fogFactor.yyyy;\nMOV   oTexCoord1.w, 1;\nDP3   viewNormal.x, mvMatrix[0], iNormal;\nDP3   viewNormal.y, mvMatrix[1], iNormal;\nDP3   viewNormal.z, mvMatrix[2], iNormal;\nDP3   ndotl.x, viewNormal, state.light[0].position;\nDP3   ndotl.y, viewNormal, state.light[1].position;\nMAX   ndotl, ndotl, 0;\nMOV   colour, state.lightmodel.ambient;\nMAD   colour, state.light[0].diffuse, ndotl.xxxx, colour;\nMAD   colour, state.light[1].diffuse, ndotl.yyyy, colour;\nMUL   oColour, iColour, colour;\nDP4   oPos.x, pMatrix[0], viewPos;\nDP4   oPos.y, pMatrix[1], viewPos;\nDP4   oPos.z, pMatrix[2], viewPos;\nDP4   oPos.w, pMatrix[3], viewPos;\nMOV   oFogCoord.x, viewPos.z;\nDP4   oTexCoord0.x, texMatrix[0], iTexCoord;\nDP4   oTexCoord0.y, texMatrix[1], iTexCoord;\nDP4   oTexCoord0.z, texMatrix[2], iTexCoord;\nMOV   oTexCoord0.w, 1;\nEND\n");
          boolean stackIn_5_0 = !(this.field_d == null);
          stackIn_8_1 = !(null == this.field_m);
          stackIn_11_2 = !(this.field_g == null);
          boolean stackIn_13_1 = stackIn_8_1 & stackIn_11_2;
          stackIn_14_2 = !(this.field_n == null);
          if (!(stackIn_5_0 & (stackIn_13_1 & stackIn_14_2))) {
            this.field_f = false;
            return;
          }
          this.field_l = new LegacyOpenGlTexture2D(param0, 3553, 6406, 2, 1, false, new byte[]{(byte) 0, (byte)-1}, 6406, false);
          this.field_l.setTextureWrapModes(false, 11779, false);
          this.field_f = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_21_0 = var2;
          StringBuilder stackIn_21_1 = new StringBuilder().append("g.<init>(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final void bindEffectTexture(int param0, int param1, FixedFunctionOpenGlTexture param2) {
        String stackIn_14_2 = null;
        try {
          if (param2 != null) {
            if (this.field_j) {
              this.field_a.setOpenGlColorCombineArgument(5890, 768, 34176, 0);
              this.field_a.setOpenGlAlphaCombineArgument(770, 5890, 0, (byte) 79);
              this.field_j = false;
            }
            this.field_a.bindTextureOnActiveStage(param2, param1 + 1486691001);
            this.field_a.setOpenGlTextureCombineMode(param0, (byte) -39);
          } else if (!this.field_j) {
            this.field_a.bindTextureOnActiveStage(this.field_a.field_Vb, 1);
            this.field_a.setOpenGlTextureCombineMode(1, (byte) -39);
            this.field_a.setOpenGlColorCombineArgument(34168, 768, 34176, 0);
            this.field_a.setOpenGlAlphaCombineArgument(770, 34168, 0, (byte) 80);
            this.field_j = true;
          }
          if (param1 == -1486691000) {
            return;
          }
          this.refreshEffectState(48, true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_13_0 = var4;
          StringBuilder stackIn_13_1 = new StringBuilder().append("g.J(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static void detachMouseListeners(java.awt.Component param0, int param1) {
        try {
          param0.removeMouseListener(PointerListenerState.field_b);
          param0.removeMouseMotionListener(PointerListenerState.field_b);
          param0.removeFocusListener(PointerListenerState.field_b);
          AccountNameAvailabilityValidator.field_g = param1;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "g.I(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void updateEffectParameters(byte param0, int param1, int param2) {
        if (param0 != -65) {
          field_k = false;
        }
    }

    final boolean isEffectSupported(byte param0) {
        int var2 = -79 / ((-11 - param0) / 63);
        return this.field_f;
    }

    private final void enableWaterFogVertexProgram(int param0) {
        OpenGlAffineTransform var2 = this.field_a.field_h;
        if (this.field_i) {
          jaggl.OpenGL.glBindProgramARB(34336, 2147483647 == this.field_a.field_E ? this.field_g.field_a : this.field_d.field_a);
        } else {
          jaggl.OpenGL.glBindProgramARB(34336, this.field_a.field_E == 2147483647 ? this.field_m.field_a : this.field_n.field_a);
        }
        var2.transformPlane((float)this.field_a.field_E, 0.0f, OpenGlBuffer.field_c, -1.0f, -99, 0.0f);
        jaggl.OpenGL.glProgramLocalParameter4fARB(34336, 1, OpenGlBuffer.field_c[0], OpenGlBuffer.field_c[1], OpenGlBuffer.field_c[2], OpenGlBuffer.field_c[3]);
        int var3 = 50 % ((-33 - param0) / 55);
        jaggl.OpenGL.glEnable(34336);
        this.field_e = true;
        this.updateWaterFogShaderParameters((byte) 24);
    }

    static {
        field_h = new java.awt.Color(10040319);
    }
}
