/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementSubmission extends IntrusiveNode {
    static int field_n;
    int field_s;
    int field_r;
    static volatile int field_k;
    int field_t;
    int field_l;
    static String field_p;
    int field_i;
    static char[] field_j;
    static String field_m;
    static int[] field_o;
    int field_q;

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 >= -117) {
          return;
        }
        field_m = null;
        field_j = null;
        field_o = null;
        field_p = null;
    }

    private AchievementSubmission() throws Throwable {
        throw new Error();
    }

    static {
        field_k = 0;
        field_p = "HOARD ROOM";
        field_m = "Raiders";
        field_o = new int[]{7500, 15000, 30000, 60000, -1, -1};
        field_j = new char[]{(char)95, (char)97, (char)98, (char)99, (char)100, (char)101, (char)102, (char)103, (char)104, (char)105, (char)106, (char)107, (char)108, (char)109, (char)110, (char)111, (char)112, (char)113, (char)114, (char)115, (char)116, (char)117, (char)118, (char)119, (char)120, (char)121, (char)122, (char)48, (char)49, (char)50, (char)51, (char)52, (char)53, (char)54, (char)55, (char)56, (char)57};
    }
}
