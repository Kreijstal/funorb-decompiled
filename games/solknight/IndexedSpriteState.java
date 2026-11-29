/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class IndexedSpriteState {
    int field_a;
    static int field_c;
    static AccountFeedbackAndFrameHistory field_g;
    int field_b;
    static int[] field_h;
    int field_l;
    int field_d;
    int field_j;
    static WidgetThemeDefinition field_f;
    int field_i;
    static String field_e;
    static int field_k;

    abstract void draw(int param0, int param1);

    abstract void drawAlpha(int param0, int param1, int param2);

    public static void clearIndexedSpriteReferences(int param0) {
        if (param0 == -20542) {
          field_e = null;
          field_g = null;
          field_h = null;
          field_f = null;
          return;
        }
        IndexedSpriteState.drawDimmedAccountDialog(94, true);
        field_e = null;
        field_g = null;
        field_h = null;
        field_f = null;
    }

    final static void drawDimmedAccountDialog(int param0, boolean param1) {
        if (param0 != 25899) {
          field_h = (int[]) null;
          MenuInputAndSpriteSupport.drawAccountDialogBackground((byte) -72, true, param1);
          return;
        }
        MenuInputAndSpriteSupport.drawAccountDialogBackground((byte) -72, true, param1);
    }

    static {
        field_g = new AccountFeedbackAndFrameHistory();
        field_e = "Quit to website";
    }
}
