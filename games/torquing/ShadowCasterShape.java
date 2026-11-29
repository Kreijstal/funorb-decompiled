/*
 * Decompiled by CFR-JS 0.4.0.
 */
interface ShadowCasterShape {
    public abstract int classifyPointShadow(int param0, int param1, int param2);

    public abstract boolean matchesShape(ShadowCasterShape param0);

    public abstract void prepareTriangleProjection(int[] param0, int[] param1, int[] param2, int param3);

    public abstract long rasterizeShadowRow(int param0, int param1);

    public abstract boolean castsShadowOnTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11);

    public abstract boolean requiresTriangleShadowTest();
}
