/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class af {
    static boolean field_b;
    static java.awt.Font field_a;

    public static void clearStaticReferences(int param0) {
        if (param0 <= 26) {
          return;
        }
        field_a = null;
    }

    final static void a(int param0) {
        if (null == LitMeshRenderer.field_b) {
          return;
        }
        if (param0 >= -50) {
          field_b = false;
          jd.a(LitMeshRenderer.field_b, 160);
          LitMeshRenderer.field_b.exitFullscreen(false, jh.field_a);
          LitMeshRenderer.field_b = null;
          if (null != MouseInputHandler.field_a) {
            MouseInputHandler.field_a.restoreWindowedSize((byte) -110);
            CachedArchiveSource.field_y.requestFocus();
            return;
          }
          CachedArchiveSource.field_y.requestFocus();
          return;
        }
        jd.a(LitMeshRenderer.field_b, 160);
        LitMeshRenderer.field_b.exitFullscreen(false, jh.field_a);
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
