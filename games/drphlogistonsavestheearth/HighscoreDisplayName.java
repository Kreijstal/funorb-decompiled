/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscoreDisplayName {
    String field_e;
    boolean field_d;
    static IndexedSprite[] field_f;
    static byte[][] field_c;
    static String field_b;
    static char field_g;
    String field_a;

    public static void clearRankingAndSpriteCaches(boolean param0) {
        field_c = (byte[][]) null;
        if (param0) {
          field_f = null;
          field_b = null;
          return;
        }
        HighscoreDisplayName.floorDivide(-79, -85, 54);
        field_f = null;
        field_b = null;
    }

    final static int floorDivide(int param0, int param1, int param2) {
        int var3 = param2 >>> 31;
        if (param0 < -57) {
          return -var3 + (var3 + param2) / param1;
        }
        field_c = (byte[][]) null;
        return -var3 + (var3 + param2) / param1;
    }

    static {
        field_b = "You have 1 unread message!";
        field_c = new byte[50][];
    }
}
