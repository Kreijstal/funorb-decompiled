/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MainMenuTitleArtwork {
    static RgbSprite field_b;
    static String field_e;
    static int[] field_c;
    static String field_a;
    static TexturedTitleSprite field_d;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_d = null;
        field_e = null;
        if (param0 != -4126) {
          return;
        }
        field_c = null;
        field_b = null;
    }

    final static int pollStartupArchiveNetwork(byte param0) {
        ArchiveLoadStep.field_r.pollArchiveSources((byte) 62);
        if (param0 <= 51) {
          MainMenuTitleArtwork.pollStartupArchiveNetwork((byte) 113);
          if (Raider.field_a.pollNetwork((byte) 60)) {
            return 0;
          }
          return PcmOutputWorker.pollArchiveNetworkConnection(0);
        }
        if (Raider.field_a.pollNetwork((byte) 60)) {
          return 0;
        }
        return PcmOutputWorker.pollArchiveNetworkConnection(0);
    }

    static {
        field_e = "<col=8B1717>Charge</col> - <%col_attack>+1 Attack</col>, <%col_defence>-1 Defence</col>";
        field_a = "That name is not available";
    }
}
