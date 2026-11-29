/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ByteArrayPoolStorage {
    static byte[][] field_b;
    static String field_c;
    static String field_a;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        if (param0 == -83) {
          field_c = null;
          field_a = null;
          field_b = (byte[][]) null;
          return;
        }
        ByteArrayPoolStorage.clearStaticReferences((byte) 97);
        field_c = null;
        field_a = null;
        field_b = (byte[][]) null;
    }

    static {
        field_z = "mb.A(";
        field_b = new byte[1000][];
        field_a = "If you have an account, log in to start at any level you've reached.";
        field_c = "Loading textures";
    }
}
