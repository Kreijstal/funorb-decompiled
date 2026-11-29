/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MineMenuPageSwitch {
    static RawPcmStream field_a;
    static String field_c;
    static MusicTrack field_b;

    final static void switchMineMenuPage(int param0, int param1, int param2) {
        WidgetAppearance.field_i[param0].initializeMenuSelection(param1 ^ -5495, param2);
        WidgetAppearance.field_i[param0].resetMenuPage((byte) -81);
        MinerMarket.field_w = param2;
        if (param1 == 5494) {
          MineGridAndClientState.field_c = param0;
          AlphaWidgetContainer.field_J = param0;
          return;
        }
        MineMenuPageSwitch.clearStaticReferences((byte) -76);
        MineGridAndClientState.field_c = param0;
        AlphaWidgetContainer.field_J = param0;
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_c = null;
        if (param0 < 115) {
          field_a = (RawPcmStream) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_c = "Croaked Choking";
    }
}
