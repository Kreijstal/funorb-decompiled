/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlEffectTextureData extends ClientConnectionAndThemeState {
    static int[][] field_b;
    static AccountRequestState field_c;

    final static void prepareOpenGlEffectTextures(int param0, OpenGlRenderer param1) {
        try {
          if (null == OpenGlRenderer.field_Kb) {
            OpenGlRidgedNoiseVolume var7 = new OpenGlRidgedNoiseVolume();
            byte[] var19 = var7.buildPackedRidgedVolume(-959081435, 128, 128, 16);
            OpenGlRenderer.field_Kb = RendererPointLight.storeByteArray(false, param0 - 145, var19);
          }
          if (RendererAuxiliaryCacheEntry.field_e == null) {
            OpenGlTurbulenceVolume var9 = new OpenGlTurbulenceVolume();
            byte[] var20 = var9.buildPackedTurbulenceVolume(param0 - 12, 128, 16, 128);
            RendererAuxiliaryCacheEntry.field_e = RendererPointLight.storeByteArray(false, -137, var20);
          }
          if (param0 != 8) {
            field_c = (AccountRequestState) null;
          }
          OpenGlNormalMapGenerator var11 = param1.field_cc;
          if (var11.prepareNormalMapShader(true) &&
            null == PointerListenerState.field_a) {
            byte[] var21 = FixedPointNoiseVolumeGenerator.buildFractalNoiseVolume(8, -93, 16.0f, new SeededGradientNoiseSampler(419684), 128, 128, 4.0f, 4.0f, 0.5f, 16, 0.6000000238418579f);
            PointerListenerState.field_a = RendererPointLight.storeByteArray(false, -137, var21);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "nb.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void checkRendererSetupGuard(int param0, int param1) {
        if (param0 != 10536) {
          OpenGlRenderer var3 = (OpenGlRenderer) null;
          OpenGlEffectTextureData.prepareOpenGlEffectTextures(-6, (OpenGlRenderer) null);
        }
    }

    OpenGlEffectTextureData(OpenGlRenderer param0) {
        try {
          OpenGlVertexAttributeDescription discarded$0 = new OpenGlVertexAttributeDescription((OpenGlVertexSource) null, 5126, 3, 0);
          OpenGlVertexAttributeDescription discarded$1 = new OpenGlVertexAttributeDescription((OpenGlVertexSource) null, 5126, 2, 0);
          OpenGlVertexAttributeDescription discarded$2 = new OpenGlVertexAttributeDescription((OpenGlVertexSource) null, 5126, 3, 0);
          OpenGlVertexAttributeDescription discarded$3 = new OpenGlVertexAttributeDescription((OpenGlVertexSource) null, 5121, 4, 0);
          BinaryRequestAndTextFieldSupport discarded$4 = new BinaryRequestAndTextFieldSupport();
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "nb.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = (int[][]) null;
        if (param0 < 66) {
          field_c = (AccountRequestState) null;
          field_c = null;
          return;
        }
        field_c = null;
    }

    static {
    }
}
