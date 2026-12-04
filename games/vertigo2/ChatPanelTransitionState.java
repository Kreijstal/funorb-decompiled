/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatPanelTransitionState {
    static int field_a;
    static int field_b;
    static String field_c;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 != 64) {
          ChatPanelTransitionState.clearStaticReferences(16);
        }
    }

    static {
        field_z = "ci.A(";
        field_a = 64;
        field_c = "Show chat (1 unread message)";
    }
}
