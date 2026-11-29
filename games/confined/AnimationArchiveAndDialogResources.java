/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AnimationArchiveAndDialogResources {
    static double field_c;
    static ResourceArchive field_f;
    static BitmapFont field_e;
    static String field_d;
    static String field_b;
    static QuickChatParameterType field_a;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        field_d = null;
        field_a = null;
        int var1 = -55 % ((param0 - 49) / 56);
        field_f = null;
        field_b = null;
    }

    static {
        field_z = "rn.A(";
        field_b = "You already have 20 concussion missiles";
        field_d = "To Highscores";
        field_a = new QuickChatParameterType(1, 2, 2, 0);
    }
}
