/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientFontResources {
    static String[] field_e;
    static BinaryBitmapFont field_c;
    static BitmapFont field_a;
    static QuickChatParameterType field_d;
    static String field_f;
    static boolean field_b;
    static int[] field_g;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          return;
        }
        field_e = null;
        field_d = null;
        field_f = null;
        field_a = null;
        field_g = null;
        field_c = null;
    }

    static {
        field_z = "jd.A(";
        field_e = new String[]{"By rating", "By win percentage"};
        field_f = "BOMBO";
        field_d = new QuickChatParameterType(11, 0, 1, 2);
    }
}
