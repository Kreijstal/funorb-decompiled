/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntegerPayloadNode extends IntrusiveNode {
    int field_f;
    static ResourceArchive field_h;
    static String[] field_g;
    static ResourceArchive gameFontMetricsArchive;

    public static void clearStaticReferences(byte param0) {
        gameFontMetricsArchive = null;
        if (param0 >= -119) {
          return;
        }
        field_h = null;
        field_g = null;
    }

    IntegerPayloadNode(int param0) {
        this.field_f = param0;
    }

    static {
        field_g = new String[]{"hit1", "hit2", "hit3", "hit4"};
    }
}
