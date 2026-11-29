/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountFlowState {
    static QuickChatParameterKind field_a;
    static int field_b;
    static boolean field_c;
    static int field_d;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 1) {
          field_a = (QuickChatParameterKind) null;
        }
    }

    static {
        field_z = "aq.A(";
        field_a = new QuickChatParameterKind(13, 0, 1, 0);
        field_c = false;
        field_d = 0;
    }
}
