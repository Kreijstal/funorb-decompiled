/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AnimationLoadingAndConnectionState {
    static QuickChatParameterType field_a;
    static String field_b;
    static int field_c;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 <= 35) {
          field_a = (QuickChatParameterType) null;
        }
    }

    static {
        field_z = "ch.A(";
        field_b = "Unpacking animations";
        field_a = new QuickChatParameterType(9, 0, 4, 1);
    }
}
