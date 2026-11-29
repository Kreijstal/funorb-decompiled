/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CookieMonthNames {
    static String[] field_a;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 != -60) {
          field_a = (String[]) null;
        }
    }

    static {
        field_z = "ng.A(";
        field_a = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
    }
}
