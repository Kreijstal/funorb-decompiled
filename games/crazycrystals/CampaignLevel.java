/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CampaignLevel {
    static String[] field_f;
    int field_d;
    PuzzleTile[][] field_b;
    static int field_h;
    String field_e;
    static String[] field_c;
    static int field_a;
    static int field_g;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_f = null;
        if (param0 >= -71) {
          CampaignLevel.clearStaticReferences(37);
        }
    }

    CampaignLevel(PuzzleTile[][] param0, String param1, int param2) {
        try {
          this.field_b = param0;
          this.field_e = param1;
          this.field_d = param2;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "kb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_c = new String[]{"[BACKSPACE]", "[HOME]", "[F9]", "[F10]", "[F11]", "[ESC]"};
        field_f = new String[]{"Connecting to update server", "Verbinde mit Aktualisierungsserver", "Connexion au serveur de mise à jour", "Conectando ao servidor de atualização", "Met updateserver verbinden", "Connecting to update server (untranslated)"};
    }
}
