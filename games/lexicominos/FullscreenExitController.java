/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenExitController {
    static boolean field_b;
    static java.awt.Font field_a;

    public static void clearStaticReferences(int param0) {
        if (param0 <= 26) {
          return;
        }
        field_a = null;
    }

    final static void exitFullscreen(int param0) {
        if (null == LitMeshRenderer.field_b) {
          return;
        }
        if (param0 >= -50) {
          field_b = false;
          AppletCanvasSupport.detachCanvasInputListeners(LitMeshRenderer.field_b, 160);
          LitMeshRenderer.field_b.exitFullscreen(false, AppletRuntimeResources.field_a);
          LitMeshRenderer.field_b = null;
          if (null != MouseInputHandler.field_a) {
            MouseInputHandler.field_a.restoreWindowedSize((byte) -110);
            CachedArchiveSource.field_y.requestFocus();
            return;
          }
          CachedArchiveSource.field_y.requestFocus();
          return;
        }
        AppletCanvasSupport.detachCanvasInputListeners(LitMeshRenderer.field_b, 160);
        LitMeshRenderer.field_b.exitFullscreen(false, AppletRuntimeResources.field_a);
        LitMeshRenderer.field_b = null;
        if (null == MouseInputHandler.field_a) {
          CachedArchiveSource.field_y.requestFocus();
          return;
        }
        MouseInputHandler.field_a.restoreWindowedSize((byte) -110);
        CachedArchiveSource.field_y.requestFocus();
    }

    static {
        field_b = false;
    }
}
