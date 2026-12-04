/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PixelCacheSlot extends IntrusiveNode {
    int field_r;
    static int[] field_t;
    static String field_o;
    int field_n;
    static UiPanel field_s;
    static String field_p;
    static byte[] field_q;

    PixelCacheSlot(int param0, int param1) {
        this.field_n = param1;
        this.field_r = param0;
    }

    public static void clearStaticReferences(int param0) {
        field_t = null;
        field_o = null;
        field_s = null;
        if (param0 == -16836) {
          field_q = null;
          field_p = null;
          return;
        }
        field_t = (int[]) null;
        field_q = null;
        field_p = null;
    }

    static {
        field_o = "Just play";
        field_t = new int[8192];
        field_q = new byte[]{(byte) 0, (byte) 0, (byte) 0};
    }
}
