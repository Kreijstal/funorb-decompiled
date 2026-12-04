/*
 * Decompiled by CFR-JS 0.4.0.
 */
interface TextureProvider {
    public abstract int[] loadPixels(int param0, int param1, int param2, boolean param3, float param4, int param5);

    public abstract int getTextureCount(int param0);

    public abstract TextureMaterialDefinition getTextureMetadata(boolean param0, int param1);

    public abstract int[] loadPixels(int param0, int param1, byte param2, boolean param3, int param4, float param5);

    public abstract float[] loadFloatPixels(int param0, boolean param1, int param2, float param3, int param4, boolean param5);

    public abstract boolean isTextureReady(int param0, int param1);
}
