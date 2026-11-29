/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ProxyAuthenticationRequiredException extends IOException {
    static ChatMessage[] field_e;
    static BufferedSocket field_a;
    static String field_c;
    static GameMenuPage[] field_d;
    static HighscoreSubmission field_b;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_c = null;
        field_d = null;
        if (param0 > 40) {
          field_e = null;
          field_b = null;
          return;
        }
        ProxyAuthenticationRequiredException.clearStaticReferences((byte) -128);
        field_e = null;
        field_b = null;
    }

    ProxyAuthenticationRequiredException(String param0) {
        super(param0);
    }

    static {
        field_z = "pg.A(";
        field_c = "Player";
        field_d = new GameMenuPage[11];
        field_b = null;
    }
}
