/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscorePlayerEntry {
    static String field_b;
    String field_f;
    static java.security.SecureRandom field_a;
    String field_e;
    boolean field_d;
    static String field_g;
    static int[] field_c;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        if (param0 > 113) {
          field_b = null;
          field_g = null;
          field_a = null;
          field_c = null;
          return;
        }
        HighscorePlayerEntry.clearStaticReferences((byte) 50);
        field_b = null;
        field_g = null;
        field_a = null;
        field_c = null;
    }

    static {
        field_z = "bl.A(";
        field_g = "OK";
        field_b = "Create your own free Jagex account";
    }
}
