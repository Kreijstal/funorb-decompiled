/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TowerEntityRenderState {
    static String[] field_b;
    static int field_i;
    static PacketBuffer field_d;
    static String field_c;
    static boolean field_f;
    static int[][] field_a;
    static int[][][][] field_g;
    static int field_h;
    static int[][][] field_e;

    public static void clearStaticReferences(int param0) {
        field_g = (int[][][][]) null;
        if (param0 == 0) {
          field_b = null;
          field_c = null;
          field_e = (int[][][]) null;
          field_a = (int[][]) null;
          field_d = null;
          return;
        }
        field_d = (PacketBuffer) null;
        field_b = null;
        field_c = null;
        field_e = (int[][][]) null;
        field_a = (int[][]) null;
        field_d = null;
    }

    final static void settleGameDialogs(int param0) {
        if (param0 <= 123) {
          TowerEntityRenderState.clearStaticReferences(99);
          IntrusiveDequeCursor.settleCurrentDialogs(-124);
          return;
        }
        IntrusiveDequeCursor.settleCurrentDialogs(-124);
    }

    static {
        field_f = false;
        field_b = new String[]{"All other member expansions", "Loads more Achievements", "Full community features"};
        field_e = new int[][][]{new int[][]{new int[]{0, 1, 1, 1, 1, 0}, new int[]{0}, new int[]{0}, new int[]{0, 1, 1, 1, 1, 0}, new int[]{0}, new int[]{0}, new int[]{0}}, new int[][]{new int[]{0, 1, 1, 1, 1, 0}, new int[]{0, 1, 1, 1, 1}, new int[]{1, 1, 1, 1}, new int[]{0}, new int[]{0}, new int[]{0, 0, 0, 0, 1, 1, 1}, new int[]{0}}, new int[][]{new int[]{1, 1, 1, 1, 1, 0}, new int[]{0}, new int[]{0}, new int[]{0}, new int[]{1, 1, 0, 1, 1, 1}, new int[]{0}, new int[]{0, 0, 0, 1, 1, 1}}};
        field_c = "Type your password again to make sure it's correct";
        field_h = -1;
        field_a = new int[][]{new int[]{300}, new int[]{400, 400, 400, 400, 400, 400}, new int[]{300}, new int[]{250}, new int[]{250}, new int[]{300}};
    }
}
