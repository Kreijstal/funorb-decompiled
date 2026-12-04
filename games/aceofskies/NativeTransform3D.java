/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NativeTransform3D extends RendererTransform implements NativeResource {
    long field_nativeid;

    private final native void initializeNativeTransform();

    public final void dispose(boolean param0) {
        this.releaseNativeHandle(this.field_nativeid, param0);
    }

    private final native void releaseNativeHandle(long param0, boolean param1);

    NativeTransform3D() {
        this.initializeNativeTransform();
    }

    protected final void finalize() {
        if (this.field_nativeid != 0L) {
          NativeResourceDisposer.disposeOrEnqueue((NativeResource) (this), -115);
        }
    }
}
