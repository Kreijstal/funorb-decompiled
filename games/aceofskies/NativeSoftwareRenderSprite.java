/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NativeSoftwareRenderSprite extends RenderSprite implements NativeResource {
    long field_nativeid;

    private final native void drawAffineNative(long param0, float param1, float param2, float param3, float param4, float param5, float param6, int param7, int param8, int param9, int param10);

    final void drawScaled(int x, int y, int destinationWidth, int destinationHeight, int param4, int param5, int param6, int param7) {
        this.drawScaledNative(this.field_nativeid, x, y, destinationWidth, destinationHeight, param4, param5, param6, param7);
    }

    private final native int getNativeWidth(long param0);

    final void drawBlended(int x, int y, int blendMode, int argb, int param4) {
        this.drawNative(this.field_nativeid, x, y, blendMode, argb, param4);
    }

    final int getFullHeight() {
        return this.getNativePaddedHeight(this.field_nativeid);
    }

    private final native int getNativeHeight(long param0);

    private final native void setNativeInsets(long param0, int param1, int param2, int param3, int param4);

    protected final void finalize() {
        if (this.field_nativeid != 0L) {
          NativeResourceDisposer.disposeOrEnqueue((NativeResource) (this), -113);
        }
    }

    private final native void releaseNativeHandle(long param0, boolean param1);

    private final native void drawNative(long param0, int param1, int param2, int param3, int param4, int param5);

    private final native void initializeFromIndexedPixels(NativeSoftwareRenderer param0, int[] param1, byte[] param2, byte[] param3, int param4, int param5, int param6, int param7);

    private final native void initializeFromPixels(NativeSoftwareRenderer param0, int[] param1, int param2, int param3, int param4, int param5, boolean param6);

    private final native void drawScaledNative(long param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8);

    final void drawAffine(float param0, float param1, float param2, float param3, float param4, float param5, int param6, int param7, int param8, int param9) {
        this.drawAffineNative(this.field_nativeid, param0, param1, param2, param3, param4, param5, param6, param7, param8, param9);
    }

    final int getWidth() {
        return this.getNativeWidth(this.field_nativeid);
    }

    final int getFullWidth() {
        return this.getNativePaddedWidth(this.field_nativeid);
    }

    final void setSpriteInsets(int param0, int param1, int param2, int param3) {
        this.setNativeInsets(this.field_nativeid, param0, param1, param2, param3);
    }

    public final void dispose(boolean param0) {
        this.releaseNativeHandle(this.field_nativeid, param0);
    }

    private final native int getNativePaddedWidth(long param0);

    final int getHeight() {
        return this.getNativeHeight(this.field_nativeid);
    }

    private final native int getNativePaddedHeight(long param0);

    NativeSoftwareRenderSprite(NativeSoftwareRenderer param0, int[] param1, int param2, int param3, int param4, int param5, boolean param6) {
        this.initializeFromPixels(param0, param1, param2, param3, param4, param5, param6);
    }

    NativeSoftwareRenderSprite(NativeSoftwareRenderer param0, int[] param1, byte[] param2, byte[] param3, int param4, int param5, int param6, int param7) {
        this.initializeFromIndexedPixels(param0, param1, param2, param3, param4, param5, param6, param7);
    }
}
