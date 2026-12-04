/*
 * Decompiled by CFR-JS 0.4.0.
 */
interface HardwareTexture2D extends HardwareTexture {
    public abstract boolean usesNormalizedTextureCoordinates(byte param0);

    public abstract void setTextureWrap(boolean param0, boolean param1, byte param2);

    public abstract float toTextureV(float param0, byte param1);

    public abstract int getTextureHeight(byte param0);

    public abstract float toTextureU(int param0, float param1);

    public abstract int getTextureWidth(int param0);
}
