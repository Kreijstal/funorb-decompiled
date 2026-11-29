/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ExpansionPanelState {
    static MembershipExpansionPanel field_a;
    static ResourceArchive field_c;
    static String field_d;
    static String field_b;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        field_b = null;
        field_d = null;
        if (!param0) {
          field_c = (ResourceArchive) null;
          field_c = null;
          return;
        }
        field_c = null;
    }

    static {
        field_z = "wk.A(";
        field_b = "Ranking: Meddling Miner";
        field_d = "Open in popup window";
    }
}
