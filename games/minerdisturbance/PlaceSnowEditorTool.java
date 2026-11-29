/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlaceSnowEditorTool implements MineEditorAction {
    static int field_d;
    static int[] field_b;
    static Sprite field_e;
    static long field_c;
    static long field_a;

    public final String getEditorActionLabel(byte param0) {
        int var2 = 53 / ((-33 - param0) / 62);
        return "Make Rock Snow";
    }

    public final void activateEditorAction(boolean param0) {
        if (param0) {
          field_a = -64L;
          PlaceGoldOreEditorTool.field_a = 2;
          SecondaryNodeDequeIterator.field_a = 2;
          return;
        }
        PlaceGoldOreEditorTool.field_a = 2;
        SecondaryNodeDequeIterator.field_a = 2;
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          PlaceSnowEditorTool.clearStaticReferences(true);
          field_b = null;
          field_e = null;
          return;
        }
        field_b = null;
        field_e = null;
    }

    static {
        field_b = new int[]{255, 4489372};
    }
}
