/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SessionMenuAndScoreState {
    static IntrusiveDeque field_a;
    static String field_h;
    static int field_j;
    static String[] field_i;
    static int field_e;
    static String field_g;
    static PcmSample field_f;
    static LoginMethodToken field_b;
    static int[][] field_d;
    static int[] field_c;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_i = null;
        field_d = (int[][]) null;
        field_b = null;
        if (param0 == 0) {
          field_c = null;
          field_h = null;
          field_a = null;
          field_g = null;
          field_f = null;
          return;
        }
        field_h = (String) null;
        field_c = null;
        field_h = null;
        field_a = null;
        field_g = null;
        field_f = null;
    }

    static {
        field_z = "je.A(";
        field_e = 0;
        field_h = "Last Ball";
        field_a = new IntrusiveDeque();
        field_b = new LoginMethodToken("");
    }
}
