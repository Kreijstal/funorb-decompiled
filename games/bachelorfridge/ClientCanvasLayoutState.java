/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientCanvasLayoutState {
    static UiComponent field_b;
    static int field_d;
    static Sprite field_c;
    static String field_a;
    private static String field_z;

    public static void releaseStatics(byte param0) {
        if (param0 >= -116) {
          return;
        }
        field_a = null;
        field_c = null;
        field_b = null;
    }

    static {
        field_z = "qw.A(";
        field_d = 0;
        field_a = "You have 1 unread message!";
    }
}
