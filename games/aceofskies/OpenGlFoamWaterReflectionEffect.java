/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class OpenGlFoamWaterReflectionEffect extends OpenGlMaterialEffect {
    private boolean field_e;
    private OpenGlRendererShaderProgram field_k;
    private boolean field_l;
    static Random gameRandom;
    private LegacyOpenGlWaterTextureBank field_h;
    static int nextMenuId;
    static int field_g;
    static IntrusiveDeque field_j;
    static java.awt.Canvas field_f;
    static int[] field_m;

    final void refreshEffectState(int param0, boolean param1) {
        if (param0 != 4096) {
          this.updateEffectParameters((byte) -79, -25, -92);
        }
    }

    final void enableEffect(boolean param0, boolean param1) {
        if (param0) {
          return;
        }
        LegacyOpenGlCubeTexture var3 = this.field_a.getCurrentLegacyCubeTexture(true);
        if (!this.field_e) {
          return;
        }
        if (var3 != null) {
          float var4 = 2.0f * (1.0f - Math.abs(this.field_a.field_n[1])) + 1.0f;
          this.field_a.selectOpenGlTextureUnit(false, 1);
          this.field_a.bindTextureOnActiveStage(var3, 1);
          this.field_a.selectOpenGlTextureUnit(false, 0);
          this.field_a.bindTextureOnActiveStage(this.field_h.field_b, 1);
          long var5 = this.field_k.field_d;
          jaggl.OpenGL.glUseProgramObjectARB(var5);
          jaggl.OpenGL.glUniform1iARB(jaggl.OpenGL.glGetUniformLocationARB(var5, "normalSampler"), 0);
          jaggl.OpenGL.glUniform1iARB(jaggl.OpenGL.glGetUniformLocationARB(var5, "envMapSampler"), 1);
          jaggl.OpenGL.glUniform3fARB(jaggl.OpenGL.glGetUniformLocationARB(var5, "sunDir"), -this.field_a.field_n[0], -this.field_a.field_n[1], -this.field_a.field_n[2]);
          jaggl.OpenGL.glUniform4fARB(jaggl.OpenGL.glGetUniformLocationARB(var5, "sunColour"), this.field_a.field_ic * var4, var4 * this.field_a.field_wb, var4 * this.field_a.field_w, 1.0f);
          jaggl.OpenGL.glUniform1fARB(jaggl.OpenGL.glGetUniformLocationARB(var5, "sunExponent"), 64.0f + Math.abs(this.field_a.field_n[1]) * 928.0f);
          this.field_l = true;
          return;
        }
    }

    final static LoginIdentifierKind[] getSupportedLoginIdentifierKinds(byte param0) {
        int var1 = -108 / ((param0 + 76) / 50);
        return new LoginIdentifierKind[]{ViewportSizingController.field_k, FramePresentationException.field_f, NetworkGameClient.field_t};
    }

    final void disableEffect(byte param0) {
        if (param0 >= 5) {
          if (this.field_l) {
            this.field_a.selectOpenGlTextureUnit(false, 1);
            this.field_a.bindTextureOnActiveStage((FixedFunctionOpenGlTexture) null, 1);
            this.field_a.selectOpenGlTextureUnit(false, 0);
            this.field_a.bindTextureOnActiveStage((FixedFunctionOpenGlTexture) null, 1);
            jaggl.OpenGL.glUseProgramObjectARB(0L);
            this.field_l = false;
          }
          return;
        }
        OpenGlFoamWaterReflectionEffect.resetStaticState((byte) -62);
        if (this.field_l) {
          this.field_a.selectOpenGlTextureUnit(false, 1);
          this.field_a.bindTextureOnActiveStage((FixedFunctionOpenGlTexture) null, 1);
          this.field_a.selectOpenGlTextureUnit(false, 0);
          this.field_a.bindTextureOnActiveStage((FixedFunctionOpenGlTexture) null, 1);
          jaggl.OpenGL.glUseProgramObjectARB(0L);
          this.field_l = false;
        }
    }

    final static int getStartupAudioBufferMillis(int param0) {
        if (param0 != 15) {
          return 114;
        }
        return Vector2.field_c;
    }

    final void bindEffectTexture(int param0, int param1, FixedFunctionOpenGlTexture param2) {
        String stackIn_8_2 = null;
        try {
          if (!this.field_l) {
            this.field_a.bindTextureOnActiveStage(param2, param1 + 1486691001);
            this.field_a.setOpenGlTextureCombineMode(param0, (byte) -39);
          }
          if (param1 == -1486691000) {
            return;
          }
          this.isEffectSupported((byte) -2);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_7_0 = var4;
          StringBuilder stackIn_7_1 = new StringBuilder().append("ci.J(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static String getAlternativeButtonPromptPrefix(boolean param0, byte param1, boolean param2, boolean param3) {
        if (param1 < 118) {
          return (String) null;
        }
        int var4 = 0;
        if (param0) {
          var4 += 4;
        }
        if (param2) {
          var4 += 2;
        }
        if (!param3) {
          return PacketBuffer.field_i[var4];
        }
        var4++;
        return PacketBuffer.field_i[var4];
    }

    public static void resetStaticState(byte param0) {
        gameRandom = null;
        field_f = null;
        if (param0 == -47) {
          field_j = null;
          field_m = null;
          return;
        }
        field_g = -50;
        field_j = null;
        field_m = null;
    }

    final boolean isEffectSupported(byte param0) {
        int var2 = 68 / ((param0 + 11) / 63);
        return this.field_e;
    }

    final void updateEffectParameters(byte param0, int param1, int param2) {
        if (this.field_l) {
          int var4 = 1 << (3 & param1);
          float var5 = (float)(1 << (param1 >> 3 & 7)) / 32.0f;
          int var6 = param2 & 65535;
          float var7 = (float)(3 & param2 >> 16) / 8.0f;
          float var8 = (float)((8062032 & param2) >> 19) / 16.0f;
          float var9 = (float)((param2 & 127296979) >> 23) / 16.0f;
          int var10 = param2 >> 27 & 15;
          long var11 = this.field_k.field_d;
          jaggl.OpenGL.glUniform1fARB(jaggl.OpenGL.glGetUniformLocationARB(var11, "time"), (float)(var4 * this.field_a.field_hb % 40000) / 40000.0f);
          jaggl.OpenGL.glUniform1fARB(jaggl.OpenGL.glGetUniformLocationARB(var11, "scale"), var5);
          jaggl.OpenGL.glUniform1fARB(jaggl.OpenGL.glGetUniformLocationARB(var11, "breakWaterDepth"), (float)var6);
          jaggl.OpenGL.glUniform1fARB(jaggl.OpenGL.glGetUniformLocationARB(var11, "breakWaterOffset"), var7);
          jaggl.OpenGL.glUniform2fARB(jaggl.OpenGL.glGetUniformLocationARB(var11, "waveIntensity"), var9, var8);
          jaggl.OpenGL.glUniform1fARB(jaggl.OpenGL.glGetUniformLocationARB(var11, "waveExponent"), (float)var10);
        }
        if (param0 == -65) {
          return;
        }
        this.field_k = (OpenGlRendererShaderProgram) null;
    }

    final static void sleepIgnoringInterrupts(long param0, byte param1) {
        try {
          if (param1 < 73) {
            field_g = 121;
          }
          try {
            Thread.sleep(param0);
          } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
            Throwable decompiledCaughtException = decompiledCaughtParameter0;
            InterruptedException var3 = (InterruptedException) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    OpenGlFoamWaterReflectionEffect(OpenGlRenderer param0, LegacyOpenGlWaterTextureBank param1) {
        super(param0);
        this.field_l = false;
        this.field_e = false;
        try {
          this.field_h = param1;
          if (null != this.field_h.field_b &&
            this.field_a.field_v &&
            this.field_a.field_lc) {
            OpenGlRendererShader var5 = CommonUiAssetLoader.compileOpenGlShader("uniform float time;\nuniform float scale;\nvarying vec3 wvVertex;\nvarying float waterDepth;\nvoid main() {\nwaterDepth = gl_MultiTexCoord0.z;\nvec4 ecVertex = gl_ModelViewMatrix*gl_Vertex;\nwvVertex.x = dot(gl_NormalMatrix[0], ecVertex.xyz);\nwvVertex.y = dot(gl_NormalMatrix[1], ecVertex.xyz);\nwvVertex.z = dot(gl_NormalMatrix[2], ecVertex.xyz);\ngl_TexCoord[0].x = dot(gl_TextureMatrix[0][0], gl_MultiTexCoord0)*scale;\ngl_TexCoord[0].y = dot(gl_TextureMatrix[0][1], gl_MultiTexCoord0)*scale;\ngl_TexCoord[0].z = time;\ngl_TexCoord[0].w = 1.0;\ngl_FogFragCoord = 1.0-clamp((gl_Fog.end+ecVertex.z)*gl_Fog.scale, 0.0, 1.0);\ngl_Position = ftransform();\n}\n", 35633, true, this.field_a);
            OpenGlRendererShader var3 = var5;
            OpenGlRendererShader var4 = CommonUiAssetLoader.compileOpenGlShader("varying vec3 wvVertex;\nvarying float waterDepth;\nuniform vec3 sunDir;\nuniform vec4 sunColour;\nuniform float sunExponent;\nuniform vec2 waveIntensity;\nuniform float waveExponent;\nuniform float breakWaterDepth;\nuniform float breakWaterOffset;\nuniform sampler3D normalSampler;\nuniform samplerCube envMapSampler;\nvoid main() {\nvec4 wnNormal = texture3D(normalSampler, gl_TexCoord[0].xyz).rbga;\nwnNormal.xyz = 2.0*wnNormal.xyz-1.0;\nvec3 wnVector = normalize(wvVertex);\nvec3 wnReflection = reflect(wnVector, wnNormal.xyz);\nvec3 envColour = textureCube(envMapSampler, wnReflection).rgb;\nvec4 specularColour = sunColour*pow(clamp(-dot(sunDir, wnReflection), 0.0, 1.0), sunExponent);\nfloat shoreFactor = clamp(waterDepth/breakWaterDepth-breakWaterOffset*wnNormal.w, 0.0, 1.0);\nfloat waveFactor = pow(1.0-shoreFactor, waveExponent)-0.5;\nwaveFactor = -4.0*waveFactor*waveFactor+1.0;\nfloat ndote = dot(wnVector, wnNormal.xyz);\nfloat fresnel = pow(1.0-abs(ndote), 1.0);\nvec4 surfaceColour = mix(vec4(envColour, fresnel*shoreFactor), (waveIntensity.x*wnNormal.wwww)+waveIntensity.y, waveFactor)+specularColour*shoreFactor;\ngl_FragColor = vec4(mix(surfaceColour.rgb, gl_Fog.color.rgb, gl_FogFragCoord), surfaceColour.a);\n}\n", 35632, true, this.field_a);
            this.field_k = ImageProducerCanvasImageBuffer.linkOpenGlShaderProgram(this.field_a, new OpenGlRendererShader[]{var5, var4}, (byte) 9);
            this.field_e = null != this.field_k ? true : false;
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ci.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        gameRandom = new Random(2L);
        field_g = 0;
        field_m = new int[1];
        field_j = new IntrusiveDeque();
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static String getAlternativeButtonPromptPrefixWithIntGuard(boolean param0, int param1, boolean param2, boolean param3) {
        if (param1 < 118) {
          return (String) null;
        }
        int var4 = 0;
        if (param0) {
          var4 += 4;
        }
        if (param2) {
          var4 += 2;
        }
        if (!param3) {
          return PacketBuffer.field_i[var4];
        }
        var4++;
        return PacketBuffer.field_i[var4];
    }
}
