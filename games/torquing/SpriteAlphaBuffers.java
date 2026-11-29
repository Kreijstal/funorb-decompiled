/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpriteAlphaBuffers {
    static String field_c;
    static String field_a;
    static byte[][] field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        if (param0 >= 57) {
          field_a = null;
          field_b = (byte[][]) null;
          field_c = null;
          return;
        }
        SpriteAlphaBuffers.clearStaticReferences(-85);
        field_a = null;
        field_b = (byte[][]) null;
        field_c = null;
    }

    static {
        field_z = "pn.A(";
        field_c = "Return to game";
        field_a = "Please try again in a few minutes.";
    }
}
