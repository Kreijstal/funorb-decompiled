/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyNoticeAndLoadingText {
    static String field_b;
    static String field_a;
    static QuickChatParameterType field_c;
    static RgbSprite[] field_e;
    static boolean field_f;
    static String field_d;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        if (param0 != -30) {
          return;
        }
        field_e = null;
        field_b = null;
        field_c = null;
        field_a = null;
        field_d = null;
    }

    static {
        field_z = "ej.A(";
        field_b = "You need to play <%0> more rated games to unlock this option.";
        field_a = "<%0> has left.";
        field_c = new QuickChatParameterType(0, 2, 2, 1);
        field_d = "Loading instruments";
    }
}
