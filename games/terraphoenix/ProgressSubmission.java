/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProgressSubmission extends IntrusiveNode {
    int field_m;
    static ProgressDialog field_n;
    int field_i;
    static int field_p;
    int field_l;
    int field_s;
    static int field_q;
    static Sprite field_h;
    int field_k;
    static String field_t;
    static String[] field_j;
    int field_r;
    static int field_o;

    public static void clearStaticReferences(byte param0) {
        field_j = null;
        if (param0 != -113) {
          return;
        }
        field_t = null;
        field_h = null;
        field_n = null;
    }

    private ProgressSubmission() throws Throwable {
        throw new Error();
    }

    static {
        field_t = "Names cannot start or end with space or underscore";
    }
}
