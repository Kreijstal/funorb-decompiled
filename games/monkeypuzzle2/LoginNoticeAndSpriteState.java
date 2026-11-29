/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginNoticeAndSpriteState {
    static int field_a;
    static GameConnectionPhase field_c;
    static String[] field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_c = null;
        if (param0 != 2762) {
          LoginNoticeAndSpriteState.clearStaticReferences(69);
        }
    }

    static {
        field_z = "qk.A(";
        field_b = new String[]{null, "To store your progress, you<nbsp>must", "To store your score, you<nbsp>must", "To store your score and progress, you<nbsp>must", "To store your achievements, you<nbsp>must", "To store your achievements and progress, you<nbsp>must", "To store your achievements and score, you<nbsp>must", "To store your achievements, score and progress, you<nbsp>must"};
        field_c = new GameConnectionPhase();
    }
}
