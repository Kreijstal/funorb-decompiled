/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AgeAndAchievementMenuResources {
    static PowerupType field_a;
    static String field_f;
    static int field_d;
    static int field_c;
    static String field_b;
    static int[] field_e;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        if (param0 <= 82) {
          return;
        }
        field_e = null;
        field_a = null;
        field_b = null;
        field_f = null;
    }

    static {
        field_z = "pe.A(";
        field_f = "Please enter your age in years";
        field_a = new PowerupType(15, 0, 1, 0);
        field_d = 0;
        field_b = "Achievements";
        field_e = new int[128];
    }
}
