/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FridgeItemGridPositions {
    static int[][] field_a;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        if (param0 <= 0) {
          FridgeItemGridPositions.clearStaticReferences((byte) -17);
          field_a = (int[][]) null;
          return;
        }
        field_a = (int[][]) null;
    }

    static {
        field_z = "ka.A(";
        field_a = new int[][]{new int[]{90, 104}, new int[]{209, 107}, new int[]{335, 99}, new int[]{459, 105}, new int[]{87, 230}, new int[]{207, 233}, new int[]{332, 234}, new int[]{463, 234}};
    }
}
