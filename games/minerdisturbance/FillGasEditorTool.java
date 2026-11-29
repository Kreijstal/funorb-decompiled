/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FillGasEditorTool implements MineEditorAction {
    static IndexedSprite[] field_c;
    static Sprite field_a;
    static int[] field_b;

    public final String getEditorActionLabel(byte param0) {
        int var2 = 99 % ((param0 + 33) / 62);
        return "Fill Cell Gas";
    }

    public final void activateEditorAction(boolean param0) {
        PlaceGoldOreEditorTool.field_a = 3;
        AccountTextSupport.field_e = 1;
        if (param0) {
          FillGasEditorTool.clearStaticReferences(-48);
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 == 1) {
          field_a = null;
          field_c = null;
          field_b = null;
          return;
        }
        FillGasEditorTool.clearStaticReferences(-66);
        field_a = null;
        field_c = null;
        field_b = null;
    }

    static {
        field_b = new int[128];
    }
}
