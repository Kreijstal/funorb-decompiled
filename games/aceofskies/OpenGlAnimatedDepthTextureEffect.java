/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlAnimatedDepthTextureEffect extends OpenGlMaterialEffect {
    static DefaultTextWidgetRenderer field_j;
    private LegacyOpenGlWaterTextureBank field_f;
    static ResourceArchive field_h;
    private LegacyOpenGlTexture1D field_d;
    static TextureCoordinateGenerationMode field_g;
    private OpenGlDisplayListBlock field_e;
    static String field_i;

    final void refreshEffectState(int param0, boolean param1) {
        if (param0 == 4096) {
          this.field_a.setTextureCombineOperations(260, -26625, 8448);
          return;
        }
        field_i = (String) null;
        this.field_a.setTextureCombineOperations(260, -26625, 8448);
    }

    final void bindEffectTexture(int param0, int param1, FixedFunctionOpenGlTexture param2) {
        try {
          if (param1 != -1486691000) {
            OpenGlAnimatedDepthTextureEffect.clearDeclaredStaticReferences(-8);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ij.J(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static Sprite loadFirstSpriteByName(ResourceArchive param0, String param1, String param2, int param3) {
        String stackIn_7_2 = null;
        String stackIn_10_2 = null;
        String stackIn_13_2 = null;
        try {
          if (param3 != 1) {
            field_g = (TextureCoordinateGenerationMode) null;
          }
          int var4_int = param0.getGroupIdByName(param2, 0);
          int var5 = param0.getFileIdByName(-122, var4_int, param1);
          Sprite stackIn_3_0 = FullscreenFocusCanvas.loadFirstSpriteById(false, var5, var4_int, param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var4;
          StringBuilder stackIn_6_1 = new StringBuilder().append("ij.H(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          StringBuilder stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          StringBuilder stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    final static FrameTimer createNanoFrameTimer(int param0) {
        if (param0 == 8194) {
          return (FrameTimer) ((Object) new NanoFrameTimer());
        }
        String var2 = (String) null;
        OpenGlAnimatedDepthTextureEffect.loadFirstSpriteByName((ResourceArchive) null, (String) null, (String) null, 105);
        return (FrameTimer) ((Object) new NanoFrameTimer());
    }

    final void updateEffectParameters(byte param0, int param1, int param2) {
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        if ((1 & param1) == 1) {
          if (!this.field_f.field_d) {
            int var4 = this.field_a.field_hb % 4000 * 16 / 4000;
            this.field_a.bindTextureOnActiveStage(this.field_f.field_h[var4], 1);
            if (param0 != -65) {
              this.disableEffect((byte) -110);
              return;
            }
            return;
          }
          this.field_a.bindTextureOnActiveStage(this.field_f.field_j, param0 + 66);
          OpenGlRenderer.field_Ub[2] = 0.0f;
          OpenGlRenderer.field_Ub[0] = 0.0f;
          OpenGlRenderer.field_Ub[3] = (float)(this.field_a.field_hb % 4000) / 4000.0f;
          OpenGlRenderer.field_Ub[1] = 0.0f;
          jaggl.OpenGL.glTexGenfv(8194, 9473, OpenGlRenderer.field_Ub, 0);
          if (param0 != -65) {
            this.disableEffect((byte) -110);
            return;
          }
          return;
        }
        if (!this.field_f.field_d) {
          this.field_a.bindTextureOnActiveStage(this.field_f.field_h[0], param0 ^ -66);
          if (param0 == -65) {
            return;
          }
          this.disableEffect((byte) -110);
          return;
        }
        this.field_a.bindTextureOnActiveStage(this.field_f.field_j, 1);
        OpenGlRenderer.field_Ub[3] = 0.0f;
        OpenGlRenderer.field_Ub[1] = 0.0f;
        OpenGlRenderer.field_Ub[2] = 0.0f;
        OpenGlRenderer.field_Ub[0] = 0.0f;
        jaggl.OpenGL.glTexGenfv(8194, 9473, OpenGlRenderer.field_Ub, 0);
        if (param0 == -65) {
          return;
        }
        this.disableEffect((byte) -110);
    }

    final void enableEffect(boolean param0, boolean param1) {
        if (!(this.field_a.field_C <= 0)) {
          float var3 = -0.5f / (float)this.field_a.field_C;
          this.field_a.selectOpenGlTextureUnit(false, 1);
          OpenGlRenderer.field_Ub[0] = 0.0f;
          OpenGlRenderer.field_Ub[3] = this.field_a.field_Tb * var3 + 0.25f;
          OpenGlRenderer.field_Ub[2] = var3;
          OpenGlRenderer.field_Ub[1] = 0.0f;
          jaggl.OpenGL.glPushMatrix();
          jaggl.OpenGL.glLoadIdentity();
          jaggl.OpenGL.glTexGenfv(8192, 9474, OpenGlRenderer.field_Ub, 0);
          jaggl.OpenGL.glPopMatrix();
          this.field_a.setOpenGlFogDistanceInputs(0.5f, (float)this.field_a.field_C, 61);
          this.field_a.bindTextureOnActiveStage(this.field_d, 1);
          this.field_a.selectOpenGlTextureUnit(false, 0);
        }
        this.field_e.callDisplayList(-23085, '\0');
        jaggl.OpenGL.glMatrixMode(5890);
        jaggl.OpenGL.glPushMatrix();
        jaggl.OpenGL.glScalef(0.25f, 0.25f, 1.0f);
        jaggl.OpenGL.glMatrixMode(5888);
        if (!param0) {
          return;
        }
        OpenGlAnimatedDepthTextureEffect.clearDeclaredStaticReferences(-83);
    }

    final boolean isEffectSupported(byte param0) {
        int var2 = 45 % ((param0 + 11) / 63);
        return true;
    }

    OpenGlAnimatedDepthTextureEffect(OpenGlRenderer param0, LegacyOpenGlWaterTextureBank param1) {
        super(param0);
        try {
          this.field_f = param1;
          this.buildDepthTextureDisplayLists((byte) 118);
          this.field_d = new LegacyOpenGlTexture1D(this.field_a, 6406, 2, new byte[]{(byte) 0, (byte)-1}, 6406);
          this.field_d.setHorizontalWrap(false, false);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ij.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void disableEffect(byte param0) {
        if (param0 > 5) {
          this.field_e.callDisplayList(-23085, '\001');
          if (!(this.field_a.field_C <= 0)) {
            this.field_a.selectOpenGlTextureUnit(false, 1);
            this.field_a.bindTextureOnActiveStage((FixedFunctionOpenGlTexture) null, 1);
            this.field_a.setOpenGlFogDistanceInputs(1.0f, 0.0f, 62);
            this.field_a.selectOpenGlTextureUnit(false, 0);
          }
          this.field_a.setTextureCombineOperations(8448, -26625, 8448);
          jaggl.OpenGL.glMatrixMode(5890);
          jaggl.OpenGL.glPopMatrix();
          jaggl.OpenGL.glMatrixMode(5888);
          return;
        }
        this.refreshEffectState(89, true);
        this.field_e.callDisplayList(-23085, '\001');
        if (!(this.field_a.field_C <= 0)) {
          this.field_a.selectOpenGlTextureUnit(false, 1);
          this.field_a.bindTextureOnActiveStage((FixedFunctionOpenGlTexture) null, 1);
          this.field_a.setOpenGlFogDistanceInputs(1.0f, 0.0f, 62);
          this.field_a.selectOpenGlTextureUnit(false, 0);
        }
        this.field_a.setTextureCombineOperations(8448, -26625, 8448);
        jaggl.OpenGL.glMatrixMode(5890);
        jaggl.OpenGL.glPopMatrix();
        jaggl.OpenGL.glMatrixMode(5888);
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_i = null;
        field_g = null;
        field_h = null;
        if (param0 != 1822) {
          field_h = (ResourceArchive) null;
          field_j = null;
          return;
        }
        field_j = null;
    }

    private final void buildDepthTextureDisplayLists(byte param0) {
        this.field_e = new OpenGlDisplayListBlock(this.field_a, 2);
        this.field_e.beginDisplayList((byte) -125, 0);
        this.field_a.selectOpenGlTextureUnit(false, 1);
        this.field_a.setTextureCombineOperations(7681, -26625, 260);
        this.field_a.setOpenGlColorCombineArgument(34168, 768, 34176, 0);
        jaggl.OpenGL.glTexGeni(8192, 9472, 9216);
        jaggl.OpenGL.glEnable(3168);
        this.field_a.selectOpenGlTextureUnit(false, 0);
        jaggl.OpenGL.glTexEnvf(8960, 34163, 2.0f);
        if (this.field_f.field_d) {
          jaggl.OpenGL.glTexGeni(8194, 9472, 9217);
          jaggl.OpenGL.glTexGeni(8195, 9472, 9217);
          jaggl.OpenGL.glTexGenfv(8195, 9473, new float[]{0.0f, 0.0f, 0.0f, 1.0f}, 0);
          jaggl.OpenGL.glEnable(3170);
          jaggl.OpenGL.glEnable(3171);
          this.field_e.endDisplayList(false);
          this.field_e.beginDisplayList((byte) 66, 1);
          if (param0 >= 100) {
            this.field_a.selectOpenGlTextureUnit(false, 1);
            this.field_a.setTextureCombineOperations(8448, -26625, 8448);
            this.field_a.setOpenGlColorCombineArgument(5890, 768, 34176, 0);
            jaggl.OpenGL.glDisable(3168);
            this.field_a.selectOpenGlTextureUnit(false, 0);
            jaggl.OpenGL.glTexEnvf(8960, 34163, 1.0f);
            if (this.field_f.field_d) {
              jaggl.OpenGL.glDisable(3170);
              jaggl.OpenGL.glDisable(3171);
            } else {
              this.field_e.endDisplayList(false);
              return;
            }
            this.field_e.endDisplayList(false);
            return;
          }
          field_j = (DefaultTextWidgetRenderer) null;
          this.field_a.selectOpenGlTextureUnit(false, 1);
          this.field_a.setTextureCombineOperations(8448, -26625, 8448);
          this.field_a.setOpenGlColorCombineArgument(5890, 768, 34176, 0);
          jaggl.OpenGL.glDisable(3168);
          this.field_a.selectOpenGlTextureUnit(false, 0);
          jaggl.OpenGL.glTexEnvf(8960, 34163, 1.0f);
          if (this.field_f.field_d) {
            jaggl.OpenGL.glDisable(3170);
            jaggl.OpenGL.glDisable(3171);
          } else {
            this.field_e.endDisplayList(false);
            return;
          }
          this.field_e.endDisplayList(false);
          return;
        }
        this.field_e.endDisplayList(false);
        this.field_e.beginDisplayList((byte) 66, 1);
        if (param0 < 100) {
          field_j = (DefaultTextWidgetRenderer) null;
          this.field_a.selectOpenGlTextureUnit(false, 1);
          this.field_a.setTextureCombineOperations(8448, -26625, 8448);
          this.field_a.setOpenGlColorCombineArgument(5890, 768, 34176, 0);
          jaggl.OpenGL.glDisable(3168);
          this.field_a.selectOpenGlTextureUnit(false, 0);
          jaggl.OpenGL.glTexEnvf(8960, 34163, 1.0f);
          if (this.field_f.field_d) {
            jaggl.OpenGL.glDisable(3170);
            jaggl.OpenGL.glDisable(3171);
          } else {
            this.field_e.endDisplayList(false);
            return;
          }
          this.field_e.endDisplayList(false);
          return;
        }
        this.field_a.selectOpenGlTextureUnit(false, 1);
        this.field_a.setTextureCombineOperations(8448, -26625, 8448);
        this.field_a.setOpenGlColorCombineArgument(5890, 768, 34176, 0);
        jaggl.OpenGL.glDisable(3168);
        this.field_a.selectOpenGlTextureUnit(false, 0);
        jaggl.OpenGL.glTexEnvf(8960, 34163, 1.0f);
        if (this.field_f.field_d) {
          jaggl.OpenGL.glDisable(3170);
          jaggl.OpenGL.glDisable(3171);
        } else {
          this.field_e.endDisplayList(false);
          return;
        }
        this.field_e.endDisplayList(false);
    }

    static {
        field_g = new TextureCoordinateGenerationMode();
        field_i = "If you do nothing the game will revert to normal view in <%0> second.";
    }
}
