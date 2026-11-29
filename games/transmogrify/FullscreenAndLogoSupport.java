/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenAndLogoSupport {
    static int field_a;

    final static void exitFullscreenAndDisposeFrame(PlatformTaskDispatcher param0, java.awt.Frame param1, int param2) {
        PlatformTask var3 = null;
        int var4 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        java.awt.Frame var5 = null;
        var4 = Transmogrify.field_A ? 1 : 0;
        try {
          while (true) {
            var3 = param0.requestFullscreenExit(param1, 100);
            while (var3.status == 0) {
              NineSliceSpriteRenderer.sleepMillis(10L, param2 - 225);
            }
            if (1 != var3.status) {
              NineSliceSpriteRenderer.sleepMillis(100L, -116);
              continue;
            }
            break;
          }
          param1.setVisible(false);
          if (param2 != 100) {
            var5 = (java.awt.Frame) null;
            FullscreenAndLogoSupport.exitFullscreenAndDisposeFrame((PlatformTaskDispatcher) null, (java.awt.Frame) null, 29);
          }
          param1.dispose();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("ra.C(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(')').toString());
        }
    }

    final static String getVisibleTooltipText(byte param0) {
        if (!ClientClockAndArchiveSupport.field_c &&
          ModalDialogHost.field_y >= SecondaryLinkDeque.field_d &&
          ModalDialogHost.field_y < TextLinkRenderer.field_g + SecondaryLinkDeque.field_d) {
          return SocketArchiveNetworkClient.field_v;
        }
        if (param0 >= 26) {
          return null;
        }
        field_a = -66;
        return null;
    }

    final static void buildStartupLogoSprite(int param0) {
        Sprite var1 = null;
        Sprite var2 = null;
        int var3 = 0;
        int var4 = Transmogrify.field_A ? 1 : 0;
        try {
          var1 = new Sprite(540, 140);
          CrossfadingMidiPcmStream.pushSpriteRasterTarget(var1, 256);
          RasterViewport.syncViewportToRasterClip();
          SoftwareRasterizer.clearRaster();
          MusicPatch.field_l = 0;
          StartupLogoRenderer.drawStartupLogoMeshes((byte) 16);
          var2 = var1.copy();
          for (var3 = 0; var3 < 15; var3++) {
            var2.drawSilhouette(-2, -2, 16777215);
            SoftwareRasterizer.blurRectangle(4, 4, 0, 0, 540, 140);
          }
          EmailLoginCredentials.field_m.bindAsRenderTarget();
          var1.drawHalfSize(param0, 0);
          SingleChildWidgetContainer.restoreGraphicsState(true);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "ra.B(" + param0 + ')');
        }
    }

    static {
        field_a = 0;
    }
}
