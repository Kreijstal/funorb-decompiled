/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlaceBonesEditorTool implements MineEditorAction {
    static String field_a;
    static int[] field_b;
    static boolean field_e;
    static Sprite[] field_d;
    static int field_c;

    public final void activateEditorAction(boolean param0) {
        SecondaryNodeHashTable.field_g = 12;
        if (param0) {
          this.activateEditorAction(true);
          PlaceGoldOreEditorTool.field_a = 4;
          return;
        }
        PlaceGoldOreEditorTool.field_a = 4;
    }

    public final String getEditorActionLabel(byte param0) {
        int var2 = 80 % ((-33 - param0) / 62);
        return "Add Bones";
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_b = null;
        if (param0 > -25) {
          return;
        }
        field_a = null;
    }

    static {
        field_b = new int[4];
        field_a = "Ranking: Minor Miner";
    }
}
