/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenFocusCanvas extends java.awt.Canvas implements java.awt.event.FocusListener {
    volatile boolean field_b;
    java.awt.Frame field_a;

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    final void exitFullscreen(PlatformTaskDispatcher param0, int param1) {
        try {
          ArchiveLoadingStage.exitFullscreenAndDisposeFrame(this.field_a, (byte) -105, param0);
          if (param1 != 5474) {
            PlatformTaskDispatcher var4 = (PlatformTaskDispatcher) null;
            this.exitFullscreen((PlatformTaskDispatcher) null, -112);
          }
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ih.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final void paint(java.awt.Graphics param0) {
    }

    FullscreenFocusCanvas() {
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        try {
          this.field_b = true;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ih.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void update(java.awt.Graphics param0) {
    }

    static {
    }
}
