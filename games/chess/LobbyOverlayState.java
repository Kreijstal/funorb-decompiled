/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyOverlayState {
    static int field_f;
    static ModalDialogHost field_e;
    static boolean field_a;
    static String field_c;
    static RgbSprite field_b;
    static String field_d;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        field_b = null;
        if (param0 != -93) {
          return;
        }
        field_d = null;
        field_c = null;
    }

    static {
        field_z = "jh.A(";
        field_f = 4;
        field_c = "Clan";
        field_d = "Cancel rematch";
    }
}
