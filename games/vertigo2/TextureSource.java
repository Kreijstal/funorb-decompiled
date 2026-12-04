/*
 * Decompiled by CFR-JS 0.4.0.
 */
interface TextureSource {
    public abstract boolean isTextureReady(int param0, int param1);

    public abstract int[] renderTexturePixels(int param0, float param1, int param2, boolean param3, int param4, int param5);

    public abstract TextureMaterialProperties getTextureMaterialProperties(int param0, int param1);
}
