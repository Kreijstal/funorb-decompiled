/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NativeCanvasSurface extends IntrusiveNode implements NativeResource {
    int field_g;
    private static boolean field_e;
    long field_nativeid;
    private static long field_f;
    int field_h;
    java.awt.Canvas field_i;

    public final native void dispose(boolean param0);

    private final native void initializeNativeCanvasSurface(NativeSoftwareRenderer param0, java.awt.Canvas param1, int param2, int param3);

    final void attachCanvas(java.awt.Canvas param0, int param1, int param2) {
        this.field_h = param1;
        this.field_g = param2;
        this.attachNativeCanvas(param0, param1, param2);
    }

    private final void handleCanvasPresentationFailure(Exception param0) {
        if (!field_e) {
          field_f = MonotonicClientClock.correctedCurrentTimeMillis(-115);
          field_e = true;
          return;
        }
        if (MonotonicClientClock.correctedCurrentTimeMillis(-65) - field_f >= 30000L) {
          throw new RuntimeException(param0.getMessage());
        }
        this.field_i.repaint();
    }

    final void present(int param0, int param1) {
        synchronized (this.field_i.getTreeLock()) {
          java.awt.Dimension var4 = this.field_i.getSize();
          this.presentNativeCanvas(param0, param1, var4.width, var4.height);
          field_e = false;
        }
    }

    protected final void finalize() {
        if (this.field_nativeid != 0L) {
          NativeResourceDisposer.disposeOrEnqueue((NativeResource) (this), -112);
          return;
        }
    }

    private final native void presentNativeCanvas(int param0, int param1, int param2, int param3);

    private final native void attachNativeCanvas(java.awt.Canvas param0, int param1, int param2);

    NativeCanvasSurface(NativeSoftwareRenderer param0, java.awt.Canvas param1, int param2, int param3) {
        this.field_i = param1;
        this.field_h = param2;
        this.field_g = param3;
        this.initializeNativeCanvasSurface(param0, this.field_i, param2, param3);
    }

    static {
        field_e = false;
    }
}
