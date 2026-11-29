/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenFocusCanvas extends java.awt.Canvas implements java.awt.event.FocusListener {
    volatile boolean focusLost;
    java.awt.Frame fullscreenFrame;
    static QuickChatParameterType field_b;
    static String field_a;

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final void update(java.awt.Graphics param0) {
    }

    final void exitFullscreen(PlatformTaskDispatcher param0, int param1) {
        try {
          IconCheckboxRenderer.exitFullscreenFrame(this.fullscreenFrame, 16711935, param0);
          if (param1 > -10) {
            java.awt.event.FocusEvent var4 = (java.awt.event.FocusEvent) null;
            this.focusGained((java.awt.event.FocusEvent) null);
          }
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "va.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        try {
          this.focusLost = true;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "va.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 16 % ((28 - param0) / 52);
        field_a = null;
        field_b = null;
    }

    final static void showLoginPanelWithDefaults(boolean param0, int param1) {
        if (param1 != -844) {
          FullscreenFocusCanvas.showLoginPanelWithDefaults(false, 19);
          LoginHandshakeStage.showLoginPanel(param0, false, 4);
          return;
        }
        LoginHandshakeStage.showLoginPanel(param0, false, 4);
    }

    public final void paint(java.awt.Graphics param0) {
    }

    FullscreenFocusCanvas() {
    }

    static {
        field_b = new QuickChatParameterType(9, 0, 4, 1);
    }
}
