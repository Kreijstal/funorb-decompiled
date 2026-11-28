/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientException extends RuntimeException {
    Throwable field_e;
    String field_a;
    static LoginHandshakeStage field_c;
    static IndexedSprite[] field_d;
    static EmailValidationError field_f;
    static String[] field_g;
    static String field_b;

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_g = null;
        field_d = null;
        field_f = null;
        field_c = null;
        if (param0 != 72) {
          ClientException.clearStaticReferences((byte) 101);
        }
    }

    ClientException(Throwable param0, String param1) {
        this.field_a = param1;
        this.field_e = param0;
    }

    static {
        field_c = new LoginHandshakeStage();
        field_g = new String[16];
        field_f = new EmailValidationError();
        field_b = "OK";
    }
}
