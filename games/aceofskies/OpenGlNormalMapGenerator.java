/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlNormalMapGenerator {
    private OpenGlRenderer field_c;
    static SystemTaskService field_d;
    static int highscoreMode;
    private OpenGlRendererShaderProgram field_b;

    final boolean generateNormalMapSlices(byte param0, LegacyOpenGlTexture3D param1, LegacyOpenGlTexture3D param2, float param3) {
        String stackIn_15_2 = null;
        String stackIn_18_2 = null;
        int var11 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (!this.prepareNormalMapShader(true)) {
            return false;
          }
          int var6 = 114 % ((param0 - 32) / 42);
          OpenGlFramebuffer var12 = this.field_c.field_o;
          OpenGlRenderbuffer var7 = new OpenGlRenderbuffer(this.field_c, 6408, param1.field_l, param1.field_m);
          boolean var8 = false;
          this.field_c.pushOpenGlFramebuffer(var12, 32925);
          var12.attachRenderbuffer(var7, 0, (byte) 119);
          if (var12.isFramebufferComplete((byte) -64)) {
            jaggl.OpenGL.glPushMatrix();
            jaggl.OpenGL.glLoadIdentity();
            jaggl.OpenGL.glMatrixMode(5889);
            jaggl.OpenGL.glPushMatrix();
            jaggl.OpenGL.glLoadIdentity();
            jaggl.OpenGL.glOrtho(0.0, 1.0, 0.0, 1.0, -1.0, 1.0);
            jaggl.OpenGL.glPushAttrib(2048);
            jaggl.OpenGL.glViewport(0, 0, param1.field_l, param1.field_m);
            jaggl.OpenGL.glUseProgramObjectARB(this.field_b.field_d);
            jaggl.OpenGL.glUniform1iARB(jaggl.OpenGL.glGetUniformLocationARB(this.field_b.field_d, "heightMap"), 0);
            jaggl.OpenGL.glUniform1fARB(jaggl.OpenGL.glGetUniformLocationARB(this.field_b.field_d, "rcpRelief"), 1.0f / param3);
            jaggl.OpenGL.glUniform2fARB(jaggl.OpenGL.glGetUniformLocationARB(this.field_b.field_d, "sampleSize"), 1.0f / (float)param2.field_l, 1.0f / (float)param2.field_m);
            for (int var9 = 0; param1.field_n > var9; var9++) {
              float var10 = (float)var9 / (float)param1.field_n;
              this.field_c.bindTextureOnActiveStage(param2, 1);
              jaggl.OpenGL.glBegin(7);
              jaggl.OpenGL.glTexCoord3f(0.0f, 0.0f, var10);
              jaggl.OpenGL.glVertex2f(0.0f, 0.0f);
              jaggl.OpenGL.glTexCoord3f(1.0f, 0.0f, var10);
              jaggl.OpenGL.glVertex2f(1.0f, 0.0f);
              jaggl.OpenGL.glTexCoord3f(1.0f, 1.0f, var10);
              jaggl.OpenGL.glVertex2f(1.0f, 1.0f);
              jaggl.OpenGL.glTexCoord3f(0.0f, 1.0f, var10);
              jaggl.OpenGL.glVertex2f(0.0f, 1.0f);
              jaggl.OpenGL.glEnd();
              param1.copyFramebufferRegionIntoTextureSlice(0, 0, -105, param1.field_m, param1.field_l, var9, 0, 0);
            }
            jaggl.OpenGL.glUseProgramObjectARB(0L);
            jaggl.OpenGL.glPopAttrib();
            jaggl.OpenGL.glPopMatrix();
            jaggl.OpenGL.glMatrixMode(5888);
            var8 = true;
            jaggl.OpenGL.glPopMatrix();
          }
          var12.detachAttachment(0, (byte) -107);
          this.field_c.popOpenGlFramebuffer((byte) -113, var12);
          boolean stackIn_11_0 = var8;
          return (stackIn_11_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_14_0 = var5;
          StringBuilder stackIn_14_1 = new StringBuilder().append("cs.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          StringBuilder stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean prepareNormalMapShader(boolean param0) {
        if (!param0) {
          return false;
        }
        if (!this.field_c.field_A) {
          return this.field_b != null ? true : false;
        }
        if (!this.field_c.field_lc) {
          return this.field_b != null ? true : false;
        }
        if (null != this.field_b) {
          return this.field_b != null ? true : false;
        }
        OpenGlRendererShader var3 = CommonUiAssetLoader.compileOpenGlShader("uniform float rcpRelief;\nuniform vec2 sampleSize;\nuniform sampler3D heightMap;\nvoid main() {\nfloat dx = texture3D(heightMap, vec3(-sampleSize.x, 0.0, 0.0)+gl_TexCoord[0].xyz).r - texture3D(heightMap, vec3(sampleSize.x, 0.0, 0.0)+gl_TexCoord[0].xyz).r;\nfloat dy = texture3D(heightMap, vec3(0.0, -sampleSize.y, 0.0)+gl_TexCoord[0].xyz).r - texture3D(heightMap, vec3(0.0, sampleSize.y, 0.0)+gl_TexCoord[0].xyz).r;\ngl_FragColor = vec4(0.5+normalize(vec3(dx, dy, rcpRelief))*0.5, texture3D(heightMap, gl_TexCoord[0].xyz).r);\n}\n", 35632, true, this.field_c);
        OpenGlRendererShader var2 = var3;
        if (var2 != null) {
          this.field_b = ImageProducerCanvasImageBuffer.linkOpenGlShaderProgram(this.field_c, new OpenGlRendererShader[]{var3}, (byte) -122);
          return this.field_b != null ? true : false;
        }
        return this.field_b != null ? true : false;
    }

    final static byte[] copyTextureDataSlice(boolean param0, int param1, int param2, Object param3) {
        String stackIn_16_2 = null;
        try {
          if (param3 == null) {
            return null;
          }
          if (param0) {
            OpenGlNormalMapGenerator.clearStaticReferences(true);
          }
          if (param3 instanceof byte[]) {
            byte[] var4 = (byte[]) (param3);
            byte[] stackIn_8_0 = Bullet.copyByteRange(var4, param2, (byte) 20, param1);
            return stackIn_8_0;
          }
          if (!(param3 instanceof ByteStorage)) {
            throw new IllegalArgumentException();
          }
          ByteStorage var5 = (ByteStorage) (param3);
          byte[] stackIn_11_0 = var5.copyByteRange(-19920, param1, param2);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4_ref = decompiledCaughtException;
          RuntimeException stackIn_15_0 = var4_ref;
          StringBuilder stackIn_15_1 = new StringBuilder().append("cs.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static boolean contactSortsAfter(ContactListEntry param0, int param1, ContactListEntry param2) {
        String stackIn_19_2 = null;
        String stackIn_22_2 = null;
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var3_int = param2.field_cb - param0.field_cb;
          if (MaskedPasswordFieldPainter.field_s == param2.field_bb) {
            var3_int -= 200;
          } else if (null == param2.field_bb) {
            var3_int += 200;
          }
          if (param1 >= -50) {
            highscoreMode = -104;
          }
          if (MaskedPasswordFieldPainter.field_s == param0.field_bb) {
            var3_int += 200;
          } else if (param0.field_bb == null) {
            var3_int -= 200;
          }
          return !(var3_int <= 0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_18_0 = var3;
          StringBuilder stackIn_18_1 = new StringBuilder().append("cs.E(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          StringBuilder stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_d = null;
        if (!param0) {
          field_d = (SystemTaskService) null;
        }
    }

    OpenGlNormalMapGenerator(OpenGlRenderer param0) {
        try {
          this.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "cs.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        highscoreMode = 0;
    }
}
