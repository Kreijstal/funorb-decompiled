/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AppletPopupFrameState extends LobbySpectateAndArchiveState {
    static java.awt.Frame field_n;
    static Sprite[][] field_m;
    static Sprite[] field_l;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        if (param0 < -12) {
          field_m = (Sprite[][]) null;
          field_n = null;
          field_l = null;
          return;
        }
        AppletPopupFrameState.clearStaticReferences((byte) 107);
        field_m = (Sprite[][]) null;
        field_n = null;
        field_l = null;
    }

    static {
        field_z = "ve.A(";
    }
}
