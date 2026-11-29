/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuTransitionState {
    static int field_a;
    private static String field_z;

    final static void startMenuPageTransition(int param0, int param1, int param2) {
        SocialContact.field_sb = param0;
        GameMenuLayout.field_a = 1;
        ProgressDialog.field_jb = param1;
        if (param2 <= 46) {
          MenuTransitionState.startMenuPageTransition(91, 40, -7);
        }
    }

    static {
        field_z = "wl.A(";
        field_a = 0;
    }
}
