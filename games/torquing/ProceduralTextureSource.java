/*
 * Decompiled by CFR-JS 0.4.0.
 */
interface ProceduralTextureSource {
    public abstract int[] renderTexturePixels(byte param0, int param1, boolean param2, float param3, int param4, int param5);

    public abstract TextureMetadata getTextureMetadata(int param0, byte param1);

    public abstract boolean areTextureDependenciesReady(int param0, int param1);
}
