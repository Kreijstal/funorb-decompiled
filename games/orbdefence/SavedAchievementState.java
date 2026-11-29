/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SavedAchievementState {
    static EmailValidationError field_e;
    static int field_b;
    static RgbSprite field_a;
    static SavedAchievementRequest field_c;
    static String field_d;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_d = null;
        field_a = null;
        field_e = null;
        if (param0 != -17303) {
          SavedAchievementState.clearStaticReferences(-7);
        }
    }

    static {
        field_z = "oh.A(";
        field_e = new EmailValidationError();
        field_d = "Click the mouse or press 'ESC' to continue.";
    }
}
