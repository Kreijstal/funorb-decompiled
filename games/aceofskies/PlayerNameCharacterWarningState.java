/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlayerNameCharacterWarningState {
    static String field_b;
    static ResourceArchive gameSpriteArchive;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        int var1 = 88 / ((-8 - param0) / 55);
        gameSpriteArchive = null;
        field_b = null;
    }

    static {
        field_z = "wi.A(";
        field_b = "Names can only contain letters, numbers, spaces and underscores";
    }
}
