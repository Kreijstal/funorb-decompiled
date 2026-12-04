/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MatchResultsRequest extends IntrusiveNode {
    int field_p;
    String[][] field_t;
    int field_s;
    int field_w;
    int field_y;
    int[][] field_q;
    int field_n;
    static String field_z;
    static String field_x;
    static AudioOutput field_r;
    int field_u;
    static String field_o;
    boolean field_v;

    public static void clearStaticReferences(int param0) {
        field_r = null;
        field_z = null;
        if (param0 != 7139) {
          return;
        }
        field_o = null;
        field_x = null;
    }

    final static void processChatOverlayInput(boolean param0, int param1) {
        if (null != IntrusiveDeque.field_b) {
          if (!IntrusiveDeque.field_b.updateAndPollHelpDismissal((byte) -51, param0)) {
            if (param1 != 30834) {
              field_z = (String) null;
              return;
            }
            return;
          }
          IntrusiveDeque.field_b = null;
        }
        if (param1 == 30834) {
          return;
        }
        field_z = (String) null;
    }

    MatchResultsRequest() {
    }

    static {
        field_z = "Draw!";
        field_x = "Quick Chat lobby";
        field_o = "Connection lost. <%0>";
    }
}
