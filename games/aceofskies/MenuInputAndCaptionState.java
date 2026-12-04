/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuInputAndCaptionState {
    static MenuInputState field_b;
    static String field_a;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 > -70) {
          MenuInputAndCaptionState.clearStaticReferences(-62);
        }
    }

    static {
        field_z = "pr.A(";
        field_b = new MenuInputState(1);
        field_a = "Waiting for sound effects";
    }
}
