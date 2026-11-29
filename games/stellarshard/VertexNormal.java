/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class VertexNormal {
    int field_d;
    static int field_c;
    int field_g;
    static int field_b;
    static String field_h;
    int field_e;
    static int[] field_a;
    int field_f;

    final static WidgetThemeAndTooltipStyle getDefaultWidgetTheme(int param0) {
        if (GamePacketState.field_e == null) {
          GamePacketState.field_e = new WidgetThemeAndTooltipStyle();
          GamePacketState.field_e.initializeDefaultWidgetTheme(1, WidgetStyleProperties.field_V);
          GamePacketState.field_e.field_c = 0;
          GamePacketState.field_e.field_p = 2763306;
          GamePacketState.field_e.field_i = 7697781;
          GamePacketState.field_e.field_o = 5;
          GamePacketState.field_e.field_e = 4;
          GamePacketState.field_e.field_q = 14;
          GamePacketState.field_e.field_l = 6;
          GamePacketState.field_e.field_g = RankingRowSorter.field_c;
        }
        int var1 = -61 % ((param0 - 39) / 41);
        return GamePacketState.field_e;
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_h = null;
        if (param0 != 52) {
          field_a = (int[]) null;
        }
    }

    static {
        field_h = "Player names can be up to 12 letters, numbers and underscores";
        field_a = new int[8192];
    }
}
