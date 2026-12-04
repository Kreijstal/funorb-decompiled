/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighScoreNameEntry {
    String field_a;
    static char[] field_i;
    boolean field_j;
    static boolean field_e;
    static int field_b;
    static CipherPacketBuffer field_f;
    String field_g;
    static String field_d;
    static GameConnectionStage field_c;
    static String field_h;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_i = null;
        field_h = null;
        field_d = null;
        field_f = null;
        field_c = null;
        if (param0 != 7566) {
          HighScoreNameEntry.clearStaticReferences(-88);
        }
    }

    static {
        field_z = "tp.A(";
        field_d = "This password contains your Player Name, and would be easy to guess";
        field_i = new char[128];
        field_c = new GameConnectionStage();
    }
}
