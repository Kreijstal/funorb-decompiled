/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MineEquipmentState {
    static String field_e;
    static String field_d;
    static boolean[] field_b;
    static IndexedSprite[] field_c;
    static int[] field_a;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        field_b = null;
        if (param0 != 104) {
          return;
        }
        field_c = null;
        field_d = null;
        field_a = null;
    }

    static {
        field_z = "qe.A(";
        field_e = "Quit";
        field_d = "Disappear countdown:";
        field_b = new boolean[21];
    }
}
