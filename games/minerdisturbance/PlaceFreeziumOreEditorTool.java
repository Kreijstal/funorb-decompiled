/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlaceFreeziumOreEditorTool implements MineEditorAction {
    static String field_b;
    static MineEditorTools field_a;

    public static void clearStaticReferences(byte param0) {
        if (param0 <= 41) {
          PlaceFreeziumOreEditorTool.clearStaticReferences((byte) 64);
          field_b = null;
          field_a = null;
          return;
        }
        field_b = null;
        field_a = null;
    }

    public final String getEditorActionLabel(byte param0) {
        int var2 = 86 % ((-33 - param0) / 62);
        return "Make Ore Freezium";
    }

    public final void activateEditorAction(boolean param0) {
        PlaceGoldOreEditorTool.field_a = 1;
        MusicPatchPcmStream.field_x = 5;
        if (param0) {
          field_b = (String) null;
        }
    }

    static {
        field_b = "Ranking: King of the Snowmen";
    }
}
