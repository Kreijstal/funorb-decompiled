/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MembershipTextResources {
    static int field_d;
    static RgbSprite field_f;
    static IntrusiveDeque field_e;
    static int[] field_c;
    static BitmapFont field_a;
    static String field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_b = null;
        field_e = null;
        field_a = null;
        field_f = null;
        if (param0 != 75) {
          field_b = (String) null;
        }
    }

    static {
        field_z = "md.A(";
        field_c = new int[75];
        field_e = new IntrusiveDeque();
        field_b = "Enter a password for this account. Try to pick a strong password that can't easily be guessed.";
    }
}
