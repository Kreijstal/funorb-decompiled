/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailAndMembershipTextSupport {
    static String field_d;
    static String field_b;
    static int field_a;
    static String field_c;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        field_d = null;
        if (param0) {
          EmailAndMembershipTextSupport.clearStaticReferences(true);
          field_c = null;
          field_b = null;
          return;
        }
        field_c = null;
        field_b = null;
    }

    static {
        field_z = "qd.A(";
        field_d = "Members";
        field_b = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!#$%&'*+-/=?^_{}~";
        field_c = "Retry";
    }
}
