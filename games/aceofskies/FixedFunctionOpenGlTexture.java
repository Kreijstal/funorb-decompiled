/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class FixedFunctionOpenGlTexture implements FramebufferAttachment {
    private int field_i;
    private boolean field_c;
    OpenGlRenderer field_j;
    private boolean field_a;
    int field_b;
    int field_d;
    static String field_e;
    static PcmStreamMixer field_h;
    int field_f;
    static String field_g;

    public static void clearStaticReferences(byte param0) {
        if (param0 <= -30) {
          field_e = null;
          field_h = null;
          field_g = null;
          return;
        }
        field_e = (String) null;
        field_e = null;
        field_h = null;
        field_g = null;
    }

    private final void updateTextureMemoryUsage(int param0, byte param1) {
        this.field_j.field_lb = this.field_j.field_lb - param0;
        this.field_j.field_lb = this.field_j.field_lb + this.estimateTextureMemoryBytes(4);
        if (param1 != 1) {
          this.field_j = (OpenGlRenderer) null;
        }
    }

    final int getTextureName(int param0) {
        if (param0 < 58) {
          return -2;
        }
        return this.field_d;
    }

    protected final void finalize() throws Throwable {
        this.queueTextureDeletion((byte) -2);
        super.finalize();
    }

    final boolean generateMipmaps(boolean param0) {
        if (this.field_j.field_A) {
          int var2 = this.estimateTextureMemoryBytes(4);
          this.field_j.bindTextureOnActiveStage(this, 1);
          jaggl.OpenGL.glGenerateMipmapEXT(this.field_f);
          this.field_c = true;
          this.applyTextureFilter(9987);
          this.updateTextureMemoryUsage(var2, (byte) 1);
          return true;
        }
        if (!param0) {
          return false;
        }
        return true;
    }

    final void queueTextureDeletion(byte param0) {
        if (0 < this.field_d) {
          this.field_j.queueTextureDeletion(this.field_d, this.estimateTextureMemoryBytes(4), 121);
          this.field_d = 0;
        }
        int var2 = 81 / ((58 - param0) / 49);
    }

    private final int estimateTextureMemoryBytes(int param0) {
        if (param0 == 4) {
          int var2 = this.field_j.getOpenGlPixelFormatComponentCount(param0 - 32338, this.field_b) * this.field_i;
          return this.field_c ? var2 * 4 / 3 : var2;
        }
        field_e = (String) null;
        int var2Lifetime1 = this.field_j.getOpenGlPixelFormatComponentCount(param0 - 32338, this.field_b) * this.field_i;
        return this.field_c ? var2Lifetime1 * 4 / 3 : var2Lifetime1;
    }

    final void markMipmapsPresent(boolean param0, boolean param1) {
        if ((!param0 ? 1 : 0) != (!this.field_c ? 1 : 0)) {
          int var3 = this.estimateTextureMemoryBytes(4);
          this.field_c = true;
          this.applyTextureFilter(9987);
          this.updateTextureMemoryUsage(var3, (byte) 1);
        }
        if (!param1) {
          return;
        }
        field_h = (PcmStreamMixer) null;
    }

    final static void setSoundEffectVolume(int param0, byte param1) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          ScorchSpriteDataState.field_a = param0;
          SoundPlayback var2 = (SoundPlayback) (ContactRecordBase.activeSoundPlaybacks.first(268435455));
          while (var2 != null) {
            if (!var2.field_i.isLinked((byte) 99)) {
              var2.unlink(-128);
            } else {
              var2.field_g.setVolume(ScorchSpriteDataState.field_a * var2.field_h + 128 >> 8);
            }
            var2 = (SoundPlayback) (ContactRecordBase.activeSoundPlaybacks.next((byte) 103));
          }
          int var3 = -52 % ((-46 - param1) / 52);
          if (null != RendererTransform.field_c) {
            SoundPlayback var2Lifetime1 = (SoundPlayback) (RendererTransform.field_c.first(268435455));
            while (var2Lifetime1 != null) {
              if (var2Lifetime1.field_i.isLinked((byte) 82)) {
                var2Lifetime1.field_g.setVolume(128 + var2Lifetime1.field_h * ScorchSpriteDataState.field_a >> 8);
              } else {
                var2Lifetime1.unlink(-125);
              }
              var2Lifetime1 = (SoundPlayback) (RendererTransform.field_c.next((byte) 103));
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2_ref = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var2_ref), "rt.N(" + param0 + ',' + param1 + ')');
        }
    }

    final void setLinearFiltering(boolean param0, int param1) {
        if ((!this.field_a ? 1 : 0) == (param0 ? 1 : 0)) {
          this.field_a = param0 ? true : false;
          this.applyTextureFilter(9987);
          if (param1 != -128) {
            this.field_b = -89;
            return;
          }
          return;
        }
        if (param1 == -128) {
          return;
        }
        this.field_b = -89;
    }

    private final void applyTextureFilter(int param0) {
        this.field_j.bindTextureOnActiveStage(this, 1);
        if (!this.field_a) {
          jaggl.OpenGL.glTexParameteri(this.field_f, 10241, this.field_c ? 9984 : 9728);
          jaggl.OpenGL.glTexParameteri(this.field_f, 10240, 9728);
        } else {
          jaggl.OpenGL.glTexParameteri(this.field_f, 10241, this.field_c ? 9987 : 9729);
          jaggl.OpenGL.glTexParameteri(this.field_f, 10240, 9729);
        }
        if (param0 == 9987) {
          return;
        }
        this.field_j = (OpenGlRenderer) null;
    }

    FixedFunctionOpenGlTexture(OpenGlRenderer param0, int param1, int param2, int param3, boolean param4) {
        this.field_a = false;
        try {
          this.field_f = param1;
          this.field_b = param2;
          this.field_i = param3;
          this.field_j = param0;
          this.field_c = param4 ? true : false;
          jaggl.OpenGL.glGenTextures(1, TextureComponentLayout.field_c, 0);
          this.field_d = TextureComponentLayout.field_c[0];
          this.updateTextureMemoryUsage(0, (byte) 1);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "rt.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    static {
        field_g = "Unable to connect to the data server. Please check any firewall you are using.";
    }
}
