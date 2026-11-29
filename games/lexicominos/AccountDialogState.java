/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountDialogState {
    static int field_c;
    static String field_d;
    static RgbSprite[] field_f;
    static FieldValidationState field_e;
    static ProgressMessageDialog field_a;
    static char[] field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_a = null;
        if (param0 != 100) {
          return;
        }
        field_e = null;
        field_f = null;
        field_b = null;
    }

    static {
        field_z = "jj.A(";
        field_d = null;
        field_e = new FieldValidationState();
        field_b = new char[]{(char)95, (char)97, (char)98, (char)99, (char)100, (char)101, (char)102, (char)103, (char)104, (char)105, (char)106, (char)107, (char)108, (char)109, (char)110, (char)111, (char)112, (char)113, (char)114, (char)115, (char)116, (char)117, (char)118, (char)119, (char)120, (char)121, (char)122, (char)48, (char)49, (char)50, (char)51, (char)52, (char)53, (char)54, (char)55, (char)56, (char)57};
    }
}
