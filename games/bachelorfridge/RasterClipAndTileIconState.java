/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterClipAndTileIconState extends LobbySpectateAndArchiveState {
    static int field_m;
    static int[][] field_n;
    static IndexedSprite field_l;
    private static String field_z;

    public static void releaseStatics(int param0) {
        field_n = (int[][]) null;
        if (param0 != 0) {
          return;
        }
        field_l = null;
    }

    static {
        field_z = "jf.A(";
        field_n = new int[][]{new int[]{0, 0, 0, 0, 0, 0}, new int[]{1, 1, 1, 1, 1, 1}, new int[]{0, 0, 0, 0, 0, 0}, new int[]{1, 1, 1, 1, 1, 1}, new int[]{0, 0, 0, 0, 0, 0}, new int[]{1, 1, 1, 1, 1, 1}, new int[]{0, 0, 0, 0, 0, 0}, new int[]{0, 0, 1, 1, 1, 1}, new int[]{0, 0, 0, 0, 0, 0}, new int[]{1, 1, 1, 1, 1, 1}};
    }
}
