/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoadingCanvasPresenter extends IntrusiveNode {
    static String field_g;
    int field_k;
    int field_m;
    static ClientConnectionState field_j;
    static String[] field_i;
    static String[] field_l;
    static String field_h;

    public static void clearStaticReferences(byte param0) {
        field_i = null;
        field_g = null;
        field_j = null;
        field_l = null;
        field_h = null;
        int var1 = 36 / ((param0 - 32) / 49);
    }

    private LoadingCanvasPresenter() throws Throwable {
        throw new Error();
    }

    final static void paintLoadingScreen(boolean param0, java.awt.Canvas param1) {
        try {
          if (AlphaWidgetContainer.field_y == 11) {
            ProgressDialog.releaseDeclaredStaticReferences(274);
          }
          if (param0) {
            LoadingCanvasPresenter.clearStaticReferences((byte) 43);
          }
          ClientExceptionFactory.drawLoadingDialog(58, ViewportSizingController.field_n, DropTargetWidgetContainer.field_A, DelegatingCanvas.field_a);
          DelegatingCanvas.drawRasterToCanvas(0, 0, (byte) 90, param1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "ng.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_g = "Names cannot contain consecutive spaces";
        field_j = new ClientConnectionState();
        field_l = new String[]{"All other member expansions", "Loads more Achievements", "Full community features"};
        field_h = "Connection timed out. Please try using a different server.";
    }
}
