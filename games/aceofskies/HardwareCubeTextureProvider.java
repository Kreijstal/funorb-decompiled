/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class HardwareCubeTextureProvider extends TextureProviderBase {
    static ModalDialogHost field_e;
    static RenderSprite[][] aircraftSprites;

    private HardwareCubeTextureProvider() throws Throwable {
        throw new Error();
    }

    public static void clearStaticReferences(boolean param0) {
        aircraftSprites = (RenderSprite[][]) null;
        if (!param0) {
          return;
        }
        field_e = null;
    }

    abstract HardwareCubeTexture getHardwareCubeTexture(int param0);

    final static void showLoginDialog(boolean param0, String param1, boolean param2, byte param3) {
        try {
          FixedPointNoiseVolumeGenerator.resetLoginFlowState((byte) -98);
          AgeValidator.field_f.closeAllDialogs((byte) 74);
          OpenGlMaterialEffectManager.field_b = new LoginPanel(ContactUpdatesAndLoginState.field_a, (String) null, TextureCoordinateGenerationMode.field_a, param2, param0);
          ClientException.field_d = new StandardContentDialog(AgeValidator.field_f, OpenGlMaterialEffectManager.field_b);
          if (param3 != -61) {
            String var5 = (String) null;
            HardwareCubeTextureProvider.showClientLoadingProgress(0.47493258118629456f, 21, false, (String) null);
          }
          AgeValidator.field_f.showDialog(ClientException.field_d, 0);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "hr.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static GraphicsRenderer createRendererForCanvas(ResourceArchive param0, TextureProvider param1, int param2, int param3, java.awt.Canvas param4, int param5) {
        String stackIn_7_2 = null;
        String stackIn_10_2 = null;
        String stackIn_13_2 = null;
        try {
          int var6_int = 123 % ((param2 - 23) / 53);
          int var7 = 0;
          int var8 = 0;
          if (param4 != null) {
            java.awt.Dimension var9 = param4.getSize();
            var8 = var9.height;
            var7 = var9.width;
          }
          GraphicsRenderer stackIn_3_0 = GraphicsRenderer.createRendererForBackend(var7, param0, param5, param4, param3, 5, var8, param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var6 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var6;
          StringBuilder stackIn_6_1 = new StringBuilder().append("hr.E(");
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
          StringBuilder stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param5).append(')').toString());
        }
    }

    final static void showClientLoadingProgress(float param0, int param1, boolean param2, String param3) {
        try {
          if (param1 != 0) {
            java.awt.Canvas var5 = (java.awt.Canvas) null;
            HardwareCubeTextureProvider.createRendererForCanvas((ResourceArchive) null, (TextureProvider) null, -124, -29, (java.awt.Canvas) null, -9);
          }
          if (null == OpenGlVertexBufferObject.field_d) {
            OpenGlVertexBufferObject.field_d = new ProgressDialog(AgeValidator.field_f, WidgetMenuEntryAndDisplayState.field_e);
            AgeValidator.field_f.showDialog(OpenGlVertexBufferObject.field_d, 0);
          }
          OpenGlVertexBufferObject.field_d.setProgress(param2, -111, param3, param0);
          SoftwareRasterizer.clearFramebuffer();
          OpenGlDisplayListBlock.drawAccountOverlayLayers(true, -32106);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "hr.B(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
