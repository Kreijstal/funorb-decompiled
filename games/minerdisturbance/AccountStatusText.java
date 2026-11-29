/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountStatusText {
    static String field_d;
    static int field_a;
    static String field_c;
    static int field_e;
    static Sprite[] field_b;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 >= -118) {
          AccountStatusText.clearStaticReferences((byte) -126);
          field_c = null;
          field_d = null;
          return;
        }
        field_c = null;
        field_d = null;
    }

    static {
        field_z = "he.A(";
        field_c = "OK";
        field_d = "Account created successfully!";
    }
}
