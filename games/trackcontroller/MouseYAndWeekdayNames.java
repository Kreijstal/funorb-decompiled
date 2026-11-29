/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseYAndWeekdayNames {
    static String[] field_b;
    static int mouseY;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != -14138) {
          MouseYAndWeekdayNames.clearStaticReferences(89);
        }
    }

    static {
        field_z = "fg.A(";
        field_b = new String[]{"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        mouseY = 0;
    }
}
