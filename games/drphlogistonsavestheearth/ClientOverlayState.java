/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientOverlayState {
    static boolean field_e;
    static IntrusiveDeque field_a;
    static IndexedSprite[][] field_c;
    static RgbSprite field_b;
    static String field_d;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_c = (IndexedSprite[][]) null;
        if (param0 == 119) {
          field_b = null;
          field_d = null;
          field_a = null;
          return;
        }
        field_b = (RgbSprite) null;
        field_b = null;
        field_d = null;
        field_a = null;
    }

    static {
        field_z = "sh.A(";
        field_c = new IndexedSprite[77][];
        field_e = false;
        field_d = "Sound:";
    }
}
