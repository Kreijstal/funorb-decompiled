/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientContextException extends RuntimeException {
    static String field_c;
    static String field_a;
    String field_h;
    static ChessScreenController[] field_e;
    static SecondaryNodeHashTable field_f;
    static java.security.SecureRandom field_j;
    static String field_d;
    static String field_i;
    static int field_k;
    static RgbSprite[][] field_b;
    Throwable field_g;

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_a = null;
        field_c = null;
        field_j = null;
        field_i = null;
        if (param0 >= 108) {
          field_b = (RgbSprite[][]) null;
          field_d = null;
          field_f = null;
          return;
        }
        ClientContextException.clearStaticReferences(83);
        field_b = (RgbSprite[][]) null;
        field_d = null;
        field_f = null;
    }

    ClientContextException(Throwable param0, String param1) {
        this.field_g = param0;
        this.field_h = param1;
    }

    static {
        field_a = "Unpacking sound effects";
        field_e = new ChessScreenController[12];
        field_d = "Show all lobby chat";
        field_k = 10;
        field_c = "Play rated game";
        field_i = "Players: ";
    }
}
