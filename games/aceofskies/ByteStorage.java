/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ByteStorage {
    static String[] field_b;
    static String field_a;
    static SpriteData[] medalSpriteData;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        int var1 = -94 / ((param0 + 42) / 41);
        field_b = null;
        medalSpriteData = null;
    }

    abstract byte[] copyByteRange(int param0, int param1, int param2);

    abstract byte[] copyAllBytes(int param0);

    abstract void storeBytes(byte param0, byte[] param1);

    static {
        field_z = "af.E(";
        field_a = "Sound: ";
        field_b = new String[]{"[BACKSPACE]", "[HOME]", "[F9]", "[F10]", "[F11]", "[ESC]"};
    }
}
