/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountAndLoadingPrompts {
    static GzipDecompressor field_d;
    static String[] field_b;
    static String field_c;
    static String field_a;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        if (param0 < -125) {
          field_a = null;
          field_d = null;
          field_b = null;
          return;
        }
        field_a = (String) null;
        field_a = null;
        field_d = null;
        field_b = null;
    }

    final static void refreshLoginScreenState(int param0) {
        if (~AlphaWidgetContainer.field_y == param0) {
          SecondaryLinkDeque.openAccountPromptFromMenu(-19317);
          AlphaWidgetContainer.field_y = 11;
          DropTargetWidgetContainer.field_A = true;
          return;
        }
        if (!Transmogrify.canLeaveGameForLogin(false)) {
          SecondaryLinkDeque.openAccountPromptFromMenu(-19317);
          AlphaWidgetContainer.field_y = 11;
          DropTargetWidgetContainer.field_A = true;
          return;
        }
        DropTargetWidgetContainer.field_A = true;
    }

    static {
        field_d = new GzipDecompressor();
        field_c = "Create a free Account";
        field_b = new String[]{"Waiting for text", "Warte auf Text", "En attente du texte", "Aguardando textos", "Op tekst wachten", "Esperando a texto"};
        field_a = "Warning: if you quit, you will lose any game you are in the middle of!";
    }
}
