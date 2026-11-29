/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupArchiveAndPanelStyle {
    static String field_b;
    static boolean[] field_d;
    static String[] field_c;
    static ResourceArchive field_a;
    static String field_e;
    static int field_f;

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        if (param0 == 60) {
          field_e = null;
          field_a = null;
          field_c = null;
          field_b = null;
          return;
        }
        field_d = (boolean[]) null;
        field_e = null;
        field_a = null;
        field_c = null;
        field_b = null;
    }

    final static void drawNoticePanelFrameAndContent(int param0) {
        int var2 = 0;
        int var1 = SectorCacheStore.getNoticeContentWidth(5);
        if (param0 > 87) {
          var2 = AccountUiAndPackedDataSupport.getNoticePanelHeight(0);
          IterableNodeHashTable.field_d.drawNineSlicePanelFrame(WidgetAppearance.field_j - ActiveMusicStream.field_m, (ActiveMusicStream.field_m << 1) + var1, var2 + (DisplayMode.field_d << 1), true, -DisplayMode.field_d + ChessMatchStatsSubmission.field_j);
          QuickChatMenu.drawNoticeMenuContent((byte) 118);
          return;
        }
    }

    static {
        field_b = "Names can only contain letters, numbers, spaces and underscores";
        field_c = new String[]{"Waiting for text", "Warte auf Text", "En attente du texte", "Aguardando textos", "Op tekst wachten", "Esperando a texto"};
        field_f = 1;
        field_e = "This password is part of your Player Name, and would be easy to guess";
    }
}
