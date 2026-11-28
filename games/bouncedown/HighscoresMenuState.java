/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscoresMenuState {
    static int field_c;
    static int field_a;
    static String[] field_e;
    static String field_b;
    static String field_d;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        if (param0 < -9) {
          field_b = null;
          field_d = null;
          field_e = null;
          return;
        }
        HighscoresMenuState.clearStaticReferences(77);
        field_b = null;
        field_d = null;
        field_e = null;
    }

    static {
        field_z = "bk.A(";
        field_b = "Player 3";
        field_d = "Highscores";
        field_a = 2;
        field_e = new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        field_c = 0;
    }
}
