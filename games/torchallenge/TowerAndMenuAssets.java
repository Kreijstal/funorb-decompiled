/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TowerAndMenuAssets {
    static String[] levelNames;
    static byte[][][] field_i;
    static Sprite field_g;
    static Sprite[] field_d;
    static PcmSample[] field_a;
    static int[] field_e;
    static boolean[][] field_h;
    static Sprite[][][] field_b;
    static int[][] field_f;

    public static void clearStaticReferences(byte param0) {
        levelNames = null;
        field_d = null;
        if (param0 == -13) {
          field_b = (Sprite[][][]) null;
          field_i = (byte[][][]) null;
          field_g = null;
          field_e = null;
          field_h = (boolean[][]) null;
          field_a = null;
          field_f = (int[][]) null;
          return;
        }
    }

    final static void clearKeyboardListenerReference(byte param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (null == ClientClockAndInterfaceSupport.field_d) {
          if (param0 == -102) {
            return;
          }
          field_f = (int[][]) null;
          return;
        }
        var1 = ClientClockAndInterfaceSupport.field_d;
        synchronized (var1) {
          ClientClockAndInterfaceSupport.field_d = null;
        }
        if (param0 != -102) {
          field_f = (int[][]) null;
        }
    }

    static {
        field_a = new PcmSample[17];
        levelNames = new String[]{"Tower0", "Tower1", "Tower2", "Tower3", "Tower4", "Tower5", "boss1", "boss2", "boss3"};
        field_e = new int[2];
        field_b = new Sprite[3][2][32];
        field_f = new int[][]{new int[]{0, 2, 0, 60, 140, 80}, new int[]{0, 1, 0, 60, 140, 80}, new int[]{0, 3, 0, 80, 120, 80}, new int[]{3, 5, 1, 160, 200, 0}, new int[]{0, 2, 0, 100, 40, 80}, new int[]{-1}, new int[]{3, 5, 1, 160, 200, 0}};
        field_h = new boolean[][]{new boolean[]{false, false, true, false, true, true}, new boolean[]{false, false, false, false, false, false}, new boolean[]{false, false, true, false, true, false}};
    }
}
