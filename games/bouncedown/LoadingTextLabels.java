/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoadingTextLabels {
    static RgbSprite[] field_d;
    static String field_a;
    static String[] field_b;
    static int field_c;

    public static void clearStaticReferences(byte param0) {
        int var1 = -76 % ((param0 + 61) / 47);
        field_b = null;
        field_d = null;
        field_a = null;
    }

    final static void resumeOfflinePlay(byte param0) {
        if (AccountCreationController.field_c) {
          int var1 = -119 / ((56 - param0) / 59);
          WhirlpoolHasher.field_e = true;
          IsaacRandom.showLoginDialog(false, -1402584374);
          ContentTransitionDialog.field_U = 0;
          return;
        }
        throw new IllegalStateException();
    }

    static {
        field_a = "Waiting for sound effects";
        field_b = new String[]{"Loading text", "Lade Text", "Chargement du texte", "Carregando textos", "Tekst laden", "Cargando texto"};
    }
}
