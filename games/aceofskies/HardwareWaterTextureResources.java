/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HardwareWaterTextureResources {
    static String[] field_c;
    private HardwareTexture2D[] field_h;
    static int[] field_b;
    static int rendererDefaultShadowColor;
    boolean field_e;
    HardwareVolumeTexture field_f;
    HardwareVolumeTexture field_a;
    private HardwareRenderer field_g;
    HardwareTexture2D[] field_i;

    final boolean ensureWaterNormalVolume(int param0) {
        int var16 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (null == this.field_a) {
          if (EditableTextField.field_C == null) {
            byte[] var22 = FixedPointNoiseVolumeGenerator.buildFractalNoiseVolume(8, -117, 16.0f, new SeededGradientNoiseSampler(419684), 128, 128, 4.0f, 4.0f, 0.5f, 16, 0.6000000238418579f);
            byte[] var19 = var22;
            byte[] var18 = var19;
            byte[] var2 = var18;
            EditableTextField.field_C = RendererPointLight.storeByteArray(false, -137, var22);
          }
          byte[] var23 = PacketBuffer.extractByteArray(false, EditableTextField.field_C, -76);
          byte[] var20 = var23;
          byte[] var17 = var20;
          byte[] var2Lifetime1 = var17;
          byte[] var24 = new byte[4 * var23.length];
          byte[] var21 = var24;
          byte[] var3 = var21;
          int var4 = 0;
          for (int var5 = 0; var5 < 16; var5++) {
            int var6 = var5 * 16384;
            int var7 = var6;
            for (int var8 = 0; var8 < 128; var8++) {
              int var9 = 128 * var8 + var7;
              int var10 = (var8 - 1 & 127) * 128 + var7;
              int var11 = (127 & 1 + var8) * 128 + var7;
              for (int var12 = 0; 128 > var12; var12++) {
                float var13 = (float)(-(var2Lifetime1[var11 + var12] & 255) + (var2Lifetime1[var10 + var12] & 255));
                float var14 = (float)((255 & var2Lifetime1[var9 + (127 & -1 + var12)]) - (255 & var2Lifetime1[(var12 + 1 & 127) + var9]));
                float var15 = (float)(128.0 / Math.sqrt((double)(var14 * var14 + 16384.0f + var13 * var13)));
                int incrementValue$0 = var4;
                var4++;
                var3[incrementValue$0] = (byte)(int)(127.0f + var14 * var15);
                int incrementValue$1 = var4;
                var4++;
                var3[incrementValue$1] = (byte)(int)(127.0f + 128.0f * var15);
                int incrementValue$2 = var4;
                var4++;
                var3[incrementValue$2] = (byte)(int)(var15 * var13 + 127.0f);
                var3[var4++] = var2Lifetime1[var6++];
              }
            }
          }
          this.field_a = this.field_g.createVolumeTextureFromBytes(128, param0 ^ -96, 128, IterableNodeHashTable.field_g, 16, var24);
        }
        if (param0 != 0) {
          this.field_f = (HardwareVolumeTexture) null;
        }
        boolean stackIn_20_0 = (null != this.field_a);
        return stackIn_20_0;
    }

    final boolean hasWaterNoiseTextures(boolean param0) {
        if (param0) {
          this.field_h = (HardwareTexture2D[]) null;
        }
        return this.field_e ? this.field_f != null ? true : false : null != this.field_i ? true : false;
    }

    public static void clearStaticReferences(boolean param0) {
        field_c = null;
        field_b = null;
        if (!param0) {
          field_b = (int[]) null;
        }
    }

    HardwareWaterTextureResources(HardwareRenderer param0) {
        String stackIn_20_2 = null;
        this.field_h = null;
        this.field_f = null;
        this.field_i = null;
        this.field_a = null;
        try {
          this.field_g = param0;
          this.field_e = this.field_g.field_J;
          if (this.field_e &&
            !this.field_g.supportsTexturePixelFormat((byte) -13, BufferElementType.field_h, OpenGlMaterialEffect.field_c)) {
            this.field_e = false;
          }
          if (!this.field_e &&
            !this.field_g.supportsVolumeTextureFormat(BufferElementType.field_h, 0, OpenGlMaterialEffect.field_c)) {
            return;
          }
          OpenGlVolumeTextureData.initializeOpenGlVolumeTextureData(-70);
          if (!this.field_e) {
            this.field_i = new HardwareTexture2D[16];
            for (int var2_int = 0; var2_int < 16; var2_int++) {
              byte[] var15 = OpenGlNormalMapGenerator.copyTextureDataSlice(false, var2_int * 32768, 32768, OpenGlRenderer.field_r);
              this.field_i[var2_int] = this.field_g.createPackedByteTexture(var15, 128, true, 128, OpenGlMaterialEffect.field_c, true);
            }
            this.field_h = new HardwareTexture2D[16];
            for (int var2_intLifetime1 = 0; 16 > var2_intLifetime1; var2_intLifetime1++) {
              byte[] var16 = OpenGlNormalMapGenerator.copyTextureDataSlice(false, 32768 * var2_intLifetime1, 32768, RidgedNoiseVolume.field_l);
              this.field_h[var2_intLifetime1] = this.field_g.createPackedByteTexture(var16, 128, true, 128, OpenGlMaterialEffect.field_c, true);
            }
            return;
          }
          byte[] var17 = PacketBuffer.extractByteArray(false, OpenGlRenderer.field_r, 66);
          this.field_f = this.field_g.createVolumeTextureFromBytes(128, -123, 128, OpenGlMaterialEffect.field_c, 16, var17);
          byte[] var18 = PacketBuffer.extractByteArray(false, RidgedNoiseVolume.field_l, 101);
          this.field_g.createVolumeTextureFromBytes(128, -95, 128, OpenGlMaterialEffect.field_c, 16, var18);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_19_0 = var2;
          StringBuilder stackIn_19_1 = new StringBuilder().append("em.<init>(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    static {
        rendererDefaultShadowColor = 0;
        field_c = new String[]{"Move back to the previous menu level.", "Return to the top level of the menu.", "Auto-respond to the last thing in your chat window.", "Open the Quick Chat menu.", "Repeat the last thing you said.", "Close the Quick Chat menu."};
    }
}
