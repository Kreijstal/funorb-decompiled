/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CurrentAppletReference {
    static String field_b;
    static java.applet.Applet field_a;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        int var1 = 93 / ((param0 + 57) / 41);
        field_a = null;
        field_b = null;
    }

    static {
        field_z = "hu.A(";
        field_b = "Email: ";
    }
}
