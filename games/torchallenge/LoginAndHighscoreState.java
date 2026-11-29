/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginAndHighscoreState {
    static String field_e;
    static int field_c;
    static int field_a;
    static String field_b;
    static int[][][][] field_d;

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_e = null;
        if (param0 != 106) {
          return;
        }
        field_d = (int[][][][]) null;
    }

    final static String getActiveLoginPassword(byte param0) {
        if (WidgetStyleLayer.field_a == InterfaceAndGamePacketState.field_i) {
          return PacketBuffer.field_j;
        }
        if (param0 < 124) {
          LoginAndHighscoreState.getActiveLoginPassword((byte) -113);
          return DisplayMode.field_b;
        }
        return DisplayMode.field_b;
    }

    static {
        field_e = "Highscores";
        field_c = -1;
        field_b = "Names cannot contain consecutive spaces";
        field_d = new int[][][][]{new int[][][]{new int[][]{new int[]{-1, -1}, new int[]{-1, -1}, new int[]{4, 0}}, new int[][]{new int[]{-1, 0}, new int[]{5, 0}}, new int[][]{new int[]{-1, 0}, new int[]{3, 0}}, new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{17, 0}}, new int[][]{new int[]{-1, 0}, new int[]{3, 0}}, new int[][]{new int[]{-1, 0}}, new int[][]{new int[]{0, 0}, new int[]{0, 0}, new int[]{0, 0}, new int[]{-1, 0}, new int[]{3, 0}, new int[]{17, 0}}}, new int[][][]{new int[][]{new int[]{-1, 0}, new int[]{4, 0}}, new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{5, 0}}, new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{3, 0}}, new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{10, 1}, new int[]{17, 0}}, new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{3, 0}}, new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{10, 0}}, new int[][]{new int[]{-1, 0}}}, new int[][][]{new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{4, 0}}, new int[][]{new int[]{-1, 0}, new int[]{5, 0}}, new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{3, 0}}, new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{17, 0}}, new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{3, 0}}, new int[][]{new int[]{-1, 0}}, new int[][]{new int[]{0, 0}, new int[]{0, 0}, new int[]{0, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{17, 0}}}};
    }
}
