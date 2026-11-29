/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FillWaterEditorTool implements MineEditorAction {
    static ClientConnectionState field_d;
    static String field_c;
    static String field_b;
    static int field_a;

    public final String getEditorActionLabel(byte param0) {
        int var2 = 19 / ((param0 + 33) / 62);
        return "Fill Cell Water";
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_c = null;
        field_b = null;
        if (param0 != 3) {
          FillWaterEditorTool.clearStaticReferences(-55);
        }
    }

    public final void activateEditorAction(boolean param0) {
        AccountTextSupport.field_e = 2;
        PlaceGoldOreEditorTool.field_a = 3;
        if (param0) {
          this.activateEditorAction(false);
        }
    }

    static {
        field_d = new ClientConnectionState();
        field_c = "Highscores";
        field_b = "Username: ";
    }
}
