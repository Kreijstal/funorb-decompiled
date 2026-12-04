/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenFocusCanvas extends java.awt.Canvas implements java.awt.event.FocusListener {
    static int field_a;
    static String field_b;
    static String field_f;
    java.awt.Frame field_c;
    volatile boolean field_e;
    static LevelSelectionList field_d;

    final static void drawTiledHeaderStrip(boolean param0, int param1, int param2, int param3) {
        int var4_int = 0;
        int var5 = Vertigo2.field_L ? 1 : 0;
        ValidationStatusWidget.field_W.drawWithOpacity(-ValidationStatusWidget.field_W.field_x + param1, param3, 64);
        SoftwareRasterizer.setClip(param1, 0, param2 + param1, 480);
        if (param0) {
          return;
        }
        try {
          for (var4_int = param1; var4_int < param1 + param2; var4_int = var4_int + AccountPacketAndNumericSupport.field_h.field_x) {
            AccountPacketAndNumericSupport.field_h.drawWithOpacity(var4_int, param3, 64);
          }
          SoftwareRasterizer.resetClip();
          LobbyAndRasterUtilities.field_f.drawWithOpacity(param2 + param1, param3, 64);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "qi.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_b = null;
        if (param0 != 8462) {
          field_f = (String) null;
          field_d = null;
          return;
        }
        field_d = null;
    }

    public final void update(java.awt.Graphics param0) {
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        try {
          this.field_e = true;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "qi.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void paint(java.awt.Graphics param0) {
    }

    FullscreenFocusCanvas() {
    }

    final void leaveFullscreen(PlatformTaskDispatcher param0, int param1) {
        if (param1 != 30210) {
          return;
        }
        try {
          ValidatedTextField.exitFullscreenAndDisposeFrame(this.field_c, param0, 8);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "qi.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    static {
        field_f = "Music: ";
    }
}
