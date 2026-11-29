/*
 * Decompiled by CFR-JS 0.4.0.
 */
class ComboAndScoreRowState extends DualLinkNode {
    static String field_m;
    static int[] field_n;
    static AccountRequestState field_o;
    private static String field_z;

    ComboAndScoreRowState() {
    }

    public static void clearStaticReferences(boolean param0) {
        field_m = null;
        field_n = null;
        field_o = null;
        if (!param0) {
          ComboAndScoreRowState.clearStaticReferences(false);
        }
    }

    static {
        field_z = "ma.A(";
        field_m = "Combo: <%0>";
    }
}
