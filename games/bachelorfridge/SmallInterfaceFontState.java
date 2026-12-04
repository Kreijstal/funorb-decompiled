/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SmallInterfaceFontState {
    static PalettedBitmapFont field_c;
    static int field_a;
    static GzipDecompressor field_b;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_b = null;
        if (param0 != 32) {
          SmallInterfaceFontState.clearStaticReferences((byte) -1);
        }
    }

    static {
        field_z = "kca.A(";
        field_a = 0;
        field_b = new GzipDecompressor();
    }
}
