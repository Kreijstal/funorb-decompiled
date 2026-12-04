/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveSocketHandshakeState extends LobbySpectateAndArchiveState {
    static int field_m;
    static BinaryBitmapFont field_l;
    private static String field_z;

    public static void releaseStatics(int param0) {
        if (param0 != -1182) {
          field_l = (BinaryBitmapFont) null;
          field_l = null;
          return;
        }
        field_l = null;
    }

    static {
        field_z = "ds.A(";
    }
}
