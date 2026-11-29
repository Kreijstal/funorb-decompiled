/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AppletRuntimeState {
    static GameAppletShell field_b;
    static QuickChatParameterType field_a;
    static int field_c;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 >= -36) {
          AppletRuntimeState.clearStaticReferences((byte) -44);
        }
    }

    static {
        field_z = "aj.A(";
        field_b = null;
        field_a = new QuickChatParameterType(6, 0, 4, 2);
        field_c = 20;
    }
}
