/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementPagesAndMeshScratch {
    static int[] field_d;
    static int field_a;
    static int[][] field_b;
    static String field_c;
    static RgbSprite field_e;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        if (param0 < -15) {
          field_e = null;
          field_d = null;
          field_c = null;
          field_b = (int[][]) null;
          return;
        }
        field_c = (String) null;
        field_e = null;
        field_d = null;
        field_c = null;
        field_b = (int[][]) null;
    }

    static {
        field_z = "lh.A(";
        field_c = "Members";
        field_a = 0;
        field_d = new int[16384];
        field_b = new int[][]{new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17}, new int[]{18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41}};
    }
}
