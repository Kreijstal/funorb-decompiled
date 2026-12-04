/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NativeSoftwareGraphicsHeap extends GraphicsMemoryHeap implements NativeResource {
    long field_nativeid;

    public final native void dispose(boolean param0);

    protected final void finalize() {
        if (this.field_nativeid != 0L) {
          NativeResourceDisposer.disposeOrEnqueue((NativeResource) (this), 81);
        }
    }

    private final native void initializeNativeHeap(NativeSoftwareRenderer param0, int param1);

    final native void onToolkitTimeUpdate();

    NativeSoftwareGraphicsHeap(NativeSoftwareRenderer param0, int param1) {
        this.initializeNativeHeap(param0, param1);
    }

    final native void onToolkitDispose();
}
