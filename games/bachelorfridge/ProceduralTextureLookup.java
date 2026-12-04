/*
 * Decompiled by CFR-JS 0.4.0.
 */
interface ProceduralTextureLookup {
    public abstract ProceduralTextureMetadata getTextureMetadata(int param0, int param1);

    public abstract boolean isTextureReady(byte param0, int param1);

    public abstract int[] renderTexturePixels(int param0, boolean param1, int param2, float param3, int param4, int param5);
}
