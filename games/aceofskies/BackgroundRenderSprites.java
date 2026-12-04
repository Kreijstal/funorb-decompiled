/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BackgroundRenderSprites {
    static RenderSprite[] backgroundSprites;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        backgroundSprites = null;
        int var1 = -8 % ((41 - param0) / 36);
    }

    static {
        field_z = "is.A(";
    }
}
