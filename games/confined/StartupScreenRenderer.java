/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupScreenRenderer {
    final static void drawStartupScreen(int param0, java.awt.Canvas param1, boolean param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Confined.field_J ? 1 : 0;
        try {
          var3_int = 117 % ((param0 + 35) / 33);
          if (10 > ArchiveIndex.field_c) {
            var4 = 0;
            if (AccountRequestState.field_f) {
              var4 = 1;
              AccountRequestState.field_f = false;
            }
            TunnelCamera.drawLoadingProgressBar(EditableTextField.getStartupLoadingMessage(0), var4 != 0, StripedProgressWidget.getInterfaceLoadingPercent((byte) 109), SoundCache.field_k, false);
            return;
          }
          if (!CachedTextureProvider.hasStartupLogoFinished((byte) 27)) {
            SoftwareRasterizer.clearRaster();
            ArchiveNetworkClient.drawStartupLogoFrame(256, 320, 240);
            CanvasAndOverlaySupport.drawRasterToCanvas(0, 0, param1, -96);
            return;
          }
          if (IntrusiveNode.field_e != 0) {
            InterfaceTextAndLoadingSupport.drawLoadingProgressToCanvas(param1, 0);
            return;
          }
          ByteArrayPoolSupport.drawAccountDialogBackdrop(param2, true, false);
          CanvasAndOverlaySupport.drawRasterToCanvas(0, 0, param1, -115);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("wf.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(')').toString());
        }
    }

    final static int reverseLowBits(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_3_0 = 0;
        int stackIn_8_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = Confined.field_J ? 1 : 0;
        try {
          if (param0 != 1) {
            stackIn_3_0 = 36;
            return stackIn_3_0;
          }
          var3_int = 0;
          while (param1 > 0) {
            var3_int = var3_int << 1 | 1 & param2;
            param2 = param2 >>> 1;
            param1--;
          }
          stackIn_8_0 = var3_int;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var3), "wf.A(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
    }
}
