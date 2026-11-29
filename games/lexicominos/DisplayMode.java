/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayMode {
    static RgbSprite[] field_i;
    int field_f;
    int field_a;
    static String field_j;
    static int[] field_g;
    int field_k;
    int field_e;
    static int[][] field_b;
    static int field_l;
    static String field_c;
    static boolean field_d;
    static ResourceArchive field_h;

    final static void drawAccountDialogLayers(byte param0, boolean param1) {
        if (param0 != -65) {
          return;
        }
        CachedArchiveSource.field_A.drawAllLayers(26, 0, 0);
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 <= -63) {
          field_j = null;
          field_c = null;
          field_h = null;
          field_b = (int[][]) null;
          field_g = null;
          field_i = null;
          return;
        }
        field_h = (ResourceArchive) null;
        field_j = null;
        field_c = null;
        field_h = null;
        field_b = (int[][]) null;
        field_g = null;
        field_i = null;
    }

    static {
        field_b = new int[][]{new int[]{17, 12, 8, 6, 6, 8, 10, 12, 11, 10}, new int[]{17, 12, 8, 6, 6, 8, 10, 12, 11, 10}, new int[]{17, 12, 8, 5, 5, 7, 9, 11, 10, 8}, new int[]{17, 12, 7, 5, 4, 6, 7, 9, 8, 6}, new int[]{17, 12, 7, 4, 2, 4, 5, 7, 5, 2}, new int[]{17, 12, 6, 2, 0, 1, 2, 3, 2, -2}, new int[]{17, 11, 5, 1, -2, -1, 0, 0, -1, -7}, new int[]{17, 11, 4, 0, -4, -4, -3, -3, -4, -11}, new int[]{17, 11, 4, -1, -6, -7, -5, -5, -6, -13}, new int[]{17, 11, 3, -2, -8, -8, -7, -7, -7, -15}, new int[]{17, 11, 3, -2, -10, -10, -8, -7, -8, -15}, new int[]{17, 11, 2, -3, -11, -11, -9, -8, -7, -14}, new int[]{17, 11, 2, -5, -13, -13, -10, -8, -7, -14}, new int[]{17, 11, 1, -6, -15, -15, -11, -8, -7, -13}, new int[]{17, 11, 0, -8, -18, -16, -12, -8, -7, -12}, new int[]{17, 11, 0, -10, -20, -18, -13, -7, -5, -11}, new int[]{17, 11, 0, -10, -21, -19, -13, -6, -5, -10}, new int[]{17, 11, 1, -9, -21, -19, -13, -6, -4, -10}, new int[]{17, 11, 3, -7, -20, -19, -13, -6, -5, -11}, new int[]{17, 11, 4, -5, -18, -19, -14, -7, -7, -13}, new int[]{17, 11, 5, -4, -18, -19, -14, -7, -7, -13}, new int[]{17, 11, 5, -3, -17, -20, -14, -7, -7, -12}, new int[]{17, 11, 5, -3, -18, -21, -16, -9, -8, -12}, new int[]{17, 11, 5, -3, -18, -24, -20, -12, -10, -12}, new int[]{17, 11, 5, -3, -19, -28, -25, -17, -14, -15}, new int[]{17, 11, 4, -3, -19, -33, -31, -23, -19, -17}, new int[]{17, 11, 4, -3, -17, -35, -35, -28, -24, -20}, new int[]{17, 12, 4, -3, -15, -35, -37, -32, -27, -22}, new int[]{17, 12, 4, -2, -13, -34, -38, -33, -29, -23}, new int[]{17, 12, 4, -1, -11, -32, -37, -34, -31, -24}, new int[]{17, 12, 4, -1, -9, -30, -36, -35, -32, -26}, new int[]{17, 12, 5, 0, -7, -28, -35, -37, -36, -32}, new int[]{17, 12, 5, 0, -5, -25, -34, -42, -45, -45}, new int[]{17, 12, 5, 1, -2, -20, -31, -48, -56, -64}, new int[]{17, 12, 6, 2, 0, -14, -25, -48, -62, -78}, new int[]{17, 12, 7, 3, 1, -7, -15, -36, -51, -70}, new int[]{17, 12, 7, 5, 3, -1, -5, -17, -28, -42}, new int[]{17, 12, 8, 5, 5, 3, 2, -2, -8, -15}, new int[]{17, 12, 8, 6, 5, 6, 7, 7, 4, 0}, new int[]{17, 12, 8, 6, 6, 8, 9, 11, 10, 8}, new int[]{17, 12, 8, 6, 6, 8, 10, 13, 12, 10}};
        field_j = "Unpacking languages";
    }
}
