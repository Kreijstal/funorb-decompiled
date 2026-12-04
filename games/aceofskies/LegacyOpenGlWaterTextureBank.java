/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LegacyOpenGlWaterTextureBank {
    LegacyOpenGlTexture2D[] field_c;
    LegacyOpenGlTexture2D[] field_h;
    static QuickChatParameterType field_e;
    LegacyOpenGlTexture3D field_b;
    boolean field_d;
    LegacyOpenGlTexture3D field_j;
    static int[] field_f;
    LegacyOpenGlTexture3D field_g;
    static float[] field_i;
    static float[] field_a;
    static int field_k;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_i = null;
        field_f = null;
        if (param0 != 5575) {
          field_f = (int[]) null;
        }
        field_e = null;
    }

    LegacyOpenGlWaterTextureBank(OpenGlRenderer param0) {
        String stackIn_18_2 = null;
        this.field_c = null;
        this.field_b = null;
        this.field_j = null;
        this.field_h = null;
        this.field_g = null;
        try {
          this.field_d = param0.field_G;
          OpenGlEffectTextureData.prepareOpenGlEffectTextures(8, param0);
          if (!this.field_d) {
            this.field_h = new LegacyOpenGlTexture2D[16];
            for (int var2_int = 0; 16 > var2_int; var2_int++) {
              byte[] var23 = OpenGlNormalMapGenerator.copyTextureDataSlice(false, var2_int * 32768, 32768, OpenGlRenderer.field_Kb);
              this.field_h[var2_int] = new LegacyOpenGlTexture2D(param0, 3553, 6410, 128, 128, true, var23, 6410, false);
            }
            this.field_c = new LegacyOpenGlTexture2D[16];
            for (int var2_intLifetime1 = 0; var2_intLifetime1 < 16; var2_intLifetime1++) {
              byte[] var24 = OpenGlNormalMapGenerator.copyTextureDataSlice(false, var2_intLifetime1 * 32768, 32768, RendererAuxiliaryCacheEntry.field_e);
              this.field_c[var2_intLifetime1] = new LegacyOpenGlTexture2D(param0, 3553, 6410, 128, 128, true, var24, 6410, false);
            }
            return;
          }
          byte[] var20 = PacketBuffer.extractByteArray(false, OpenGlRenderer.field_Kb, 50);
          this.field_j = new LegacyOpenGlTexture3D(param0, 6410, 128, 128, 16, var20, 6410);
          byte[] var21 = PacketBuffer.extractByteArray(false, RendererAuxiliaryCacheEntry.field_e, -77);
          this.field_g = new LegacyOpenGlTexture3D(param0, 6410, 128, 128, 16, var21, 6410);
          OpenGlNormalMapGenerator var10 = param0.field_cc;
          if (var10.prepareNormalMapShader(true)) {
            byte[] var22 = PacketBuffer.extractByteArray(false, PointerListenerState.field_a, -88);
            this.field_b = new LegacyOpenGlTexture3D(param0, 6408, 128, 128, 16);
            LegacyOpenGlTexture3D var4 = new LegacyOpenGlTexture3D(param0, 6409, 128, 128, 16, var22, 6409);
            if (var10.generateNormalMapSlices((byte) 97, this.field_b, var4, 2.0f)) {
              this.field_b.generateMipmaps(false);
            } else {
              this.field_b.queueTextureDeletion((byte) -50);
              this.field_b = null;
            }
            var4.queueTextureDeletion((byte) -67);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_17_0 = var2;
          StringBuilder stackIn_17_1 = new StringBuilder().append("qe.<init>(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    static {
        field_f = new int[]{1, 2, 5, 2, 2, 10, 3, 10, 10};
        field_e = new QuickChatParameterType(6, 0, 4, 2);
        field_a = new float[16384];
        field_i = new float[16384];
        double var0 = 0.0003834951969714103;
        for (int var2 = 0; var2 < 16384; var2++) {
          field_i[var2] = (float)Math.sin(var0 * (double)var2);
          field_a[var2] = (float)Math.cos(var0 * (double)var2);
        }
    }
}
