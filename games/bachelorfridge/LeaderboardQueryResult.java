/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LeaderboardQueryResult extends IntrusiveNode {
    int field_h;
    int field_j;
    static String field_n;
    static String field_m;
    String[][] field_k;
    int field_o;
    int[][] field_g;
    int field_i;
    int field_l;
    int field_f;
    boolean field_p;
    private static String field_z;

    LeaderboardQueryResult() {
    }

    public static void releaseStatics(int param0) {
        field_m = null;
        field_n = null;
        if (param0 != 18072) {
          field_m = (String) null;
        }
    }

    static {
        field_z = "ne.A(";
        field_m = "OK";
        field_n = "Waiting for <%0> to start the game...";
    }
}
