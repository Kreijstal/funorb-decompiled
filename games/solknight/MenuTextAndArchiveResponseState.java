/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuTextAndArchiveResponseState {
    static int field_e;
    static String[] field_d;
    static boolean[] field_a;
    static String field_b;
    static BitCountAndViewportState[] field_f;
    static String field_c;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          return;
        }
        field_c = null;
        field_f = null;
        field_a = null;
        field_b = null;
        field_d = null;
    }

    static {
        field_z = "vc.A(";
        field_b = "You have <%0> unread messages!";
        field_c = null;
    }
}
