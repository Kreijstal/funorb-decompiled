/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscorePlayerEntry {
    static String field_c;
    String field_f;
    static AccountConnectionPhase field_b;
    static boolean field_h;
    String field_d;
    boolean field_a;
    static IndexedSprite[] field_e;
    static long field_i;
    static int[] field_g;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_e = null;
        int var1 = -14 / ((-15 - param0) / 60);
        field_g = null;
        field_b = null;
        field_c = null;
    }

    static {
        field_z = "ba.A(";
        field_c = "Continue";
        field_b = new AccountConnectionPhase();
    }
}
