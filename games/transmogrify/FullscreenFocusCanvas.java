/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenFocusCanvas extends java.awt.Canvas implements java.awt.event.FocusListener {
    java.awt.Frame field_f;
    static String field_e;
    static PcmSample[] field_d;
    volatile boolean field_c;
    static int field_b;
    static int field_a;

    public final void focusLost(java.awt.event.FocusEvent param0) {
        try {
          this.field_c = true;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "dg.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void resetOverlayState(int param0) {
        SocketArchiveNetworkClient.field_v = null;
        ModalDialogHost.field_y = 0;
        MouseInputHandler.field_d = -1;
        DialogAndOverlayRendering.field_e = param0;
        ClientClockAndArchiveSupport.field_c = false;
    }

    public static void clearFullscreenCanvasStaticReferences(int param0) {
        field_d = null;
        field_e = null;
        if (param0 != -1) {
          FullscreenFocusCanvas.resetOverlayState(3);
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final void update(java.awt.Graphics param0) {
    }

    FullscreenFocusCanvas() {
    }

    final static void showPostLoginMessageDialog(int param0) {
        ResourceArchive.field_f.closeAllDialogs(31410);
        if (null == QueuedPayloadRequest.field_m) {
          QueuedPayloadRequest.field_m = new ProgressDialog(ResourceArchive.field_f, DisplayNameAndMenuLayout.field_c);
          if (param0 >= -9) {
            FullscreenFocusCanvas.clearFullscreenCanvasStaticReferences(54);
            ResourceArchive.field_f.showDialog((UiWidget) (QueuedPayloadRequest.field_m), (byte) -71);
            return;
          }
          ResourceArchive.field_f.showDialog((UiWidget) (QueuedPayloadRequest.field_m), (byte) -71);
          return;
        }
        if (param0 < -9) {
          ResourceArchive.field_f.showDialog((UiWidget) (QueuedPayloadRequest.field_m), (byte) -71);
          return;
        }
        FullscreenFocusCanvas.clearFullscreenCanvasStaticReferences(54);
        ResourceArchive.field_f.showDialog((UiWidget) (QueuedPayloadRequest.field_m), (byte) -71);
    }

    public final void paint(java.awt.Graphics param0) {
    }

    final void exitFullscreen(int param0, PlatformTaskDispatcher param1) {
        if (param0 > -96) {
          return;
        }
        try {
          FullscreenAndLogoSupport.exitFullscreenAndDisposeFrame(param1, this.field_f, 100);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "dg.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = new PcmSample[13];
        field_e = "Fullscreen mode was cancelled after a delay of 10 seconds. If you were unable to accept fullscreen mode during this time, there may be a problem with your configuration. You could try restarting your browser and trying again.";
        field_a = -1;
    }
}
