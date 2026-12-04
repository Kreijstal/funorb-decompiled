/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ModulateTextureOperationState {
    static OpenGlTextureCombineMode field_a;
    static int field_b;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        int var1 = -42 / ((param0 - 7) / 39);
        field_a = null;
    }

    static {
        field_z = "ru.A(";
        field_a = new OpenGlTextureCombineMode();
    }
}
