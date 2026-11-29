/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TooltipState {
    static BufferedRandomAccessFile field_a;
    static MeshFaceMaterial[] field_d;
    static String field_b;
    static String[] field_f;
    static Sprite[] field_g;
    static boolean field_c;
    static int field_e;

    final static String getVisibleTooltip(int param0) {
        if (param0 != -1) {
          TooltipState.getVisibleTooltip(31);
          if (QuickChatPhraseLoader.field_c) {
            return null;
          }
          if (BufferedRandomAccessFile.field_g > ArchiveRequest.field_v) {
            return null;
          }
          if (BufferedRandomAccessFile.field_g + NameSuggestionsPanel.field_D > ArchiveRequest.field_v) {
            return PendingRankingTableRequest.field_m;
          }
          return null;
        }
        if (QuickChatPhraseLoader.field_c) {
          return null;
        }
        if (BufferedRandomAccessFile.field_g > ArchiveRequest.field_v) {
          return null;
        }
        if (BufferedRandomAccessFile.field_g + NameSuggestionsPanel.field_D > ArchiveRequest.field_v) {
          return PendingRankingTableRequest.field_m;
        }
        return null;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != 186) {
          return;
        }
        field_g = null;
        field_a = null;
        field_f = null;
        field_d = null;
    }

    static {
        field_b = "Creating a Jagex account is simple and free. Your account will remember your progress, highscores and achievements in every game. You can also use it to play some of our multiplayer games - and Jagex's other games!<br><br><col=2164A2>Please note - if you have a RuneScape account, you can click 'Go Back' and use your existing account to log in!</col>";
        field_g = new Sprite[16];
        field_f = new String[]{"Loading text", "Lade Text", "Chargement du texte", "Carregando textos", "Tekst laden", "Cargando texto"};
        field_e = -1;
    }
}
