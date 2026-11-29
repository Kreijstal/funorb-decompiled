/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingLookupUpdate extends IntrusiveNode {
    int field_l;
    static long[] field_o;
    int field_n;
    static String field_k;
    static int field_m;
    static String field_h;
    int field_f;
    int field_g;
    int field_j;
    int field_i;

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 == 32) {
          field_o = null;
          field_h = null;
          field_k = null;
          return;
        }
        PendingLookupUpdate.clearDeclaredStaticReferences(72);
        field_o = null;
        field_h = null;
        field_k = null;
    }

    private PendingLookupUpdate() throws Throwable {
        throw new Error();
    }

    static {
        field_o = new long[32];
        field_k = "To Customer Support";
        field_h = "Quit";
    }
}
