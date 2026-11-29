/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MembershipTextResources {
    static QuickChatParameterKind field_b;
    static String field_e;
    static String field_a;
    static int[][] field_d;
    static String field_c;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_c = null;
        if (param0 == 6) {
          field_d = (int[][]) null;
          field_e = null;
          field_a = null;
          return;
        }
        MembershipTextResources.clearStaticReferences(20);
        field_d = (int[][]) null;
        field_e = null;
        field_a = null;
    }

    static {
        field_z = "eo.A(";
        field_e = "The account name you use to access RuneScape and other Jagex.com games";
        field_b = new QuickChatParameterKind(6, 0, 4, 2);
        field_c = "FULL ACCESS";
    }
}
