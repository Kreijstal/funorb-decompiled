/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoftwareViewportPanel {
    static volatile long field_b;
    static String field_a;
    static MidiPcmStream field_d;
    private Sprite[] field_c;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 0) {
          SoftwareViewportPanel.clearStaticReferences(36);
          field_d = null;
          return;
        }
        field_d = null;
    }

    final void drawTiledPanelFrame(int param0, int param1, int param2, int param3, int param4) {
        if (param0 != -652) {
          return;
        }
        AccountTermsNoticeState.drawNineSliceFrame(param2, param1, param4, false, param3, this.field_c);
    }

    final static boolean isPowerOfTwoOrZero(int param0, byte param1) {
        int var2 = -59 % ((param1 - 70) / 32);
        return param0 == (-param0 & param0) ? true : false;
    }

    final static void presentCenteredSoftwareViewport(GraphicsRenderer param0, int param1) {
        RenderStateStack var2 = HardwareVertexLayout.getRendererStateSnapshot(param0, true);
        int var3 = 40 + (BitmapFontMetrics.getSessionOverlayWidth(-112) + 40);
        if (param1 != 1150039905) {
          return;
        }
        try {
          int var4 = 40 + ArchiveNetworkClient.getMenuContentHeight(-107);
          int var5 = DropTargetWidgetContainer.field_u - var3 >> 1;
          int var6 = NetworkArchiveRequest.field_w - var4 >> 1;
          param0.fillRectAlpha(var4, var3, var6, param1 ^ -1150034421, -65281, var5);
          var2.pushClip(var3 + var5, var5, var4 + var6, var6, param1 ^ 1150039868);
          param0.copyPixels(0, var6, SoftwareRasterizer.stride, var4, SoftwareRasterizer.framebuffer, SoftwareRasterizer.stride * var6, SoftwareRasterizer.stride);
          var2.popRenderState(true);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "mg.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    SoftwareViewportPanel(Sprite[] param0) {
        try {
          this.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "mg.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = 0L;
        field_a = "Create";
    }
}
