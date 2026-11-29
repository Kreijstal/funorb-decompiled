/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuPageTransitionSupport {
    static String field_d;
    static String field_a;
    static int[] field_c;
    static int[] field_e;
    static RgbSprite field_b;

    final static void transitionToMenuPage(byte param0, int param1, boolean param2) {
        int var3 = 99 / ((param0 - 75) / 33);
        RichTextWidget.field_O = 0;
        ValidationStatusWidget.field_S = param1;
        if (ValidationStatusWidget.field_S < 0) {
          return;
        }
        GameMenuState.field_cb[ValidationStatusWidget.field_S].restoreDefaultOptionSelection(param2, (byte) 53);
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 > 20) {
          field_b = null;
          field_a = null;
          field_c = null;
          field_e = null;
          field_d = null;
          return;
        }
        MenuPageTransitionSupport.clearStaticReferences((byte) -94);
        field_b = null;
        field_a = null;
        field_c = null;
        field_e = null;
        field_d = null;
    }

    static {
        field_d = "Please send me news and updates (I can unsubscribe at any time)";
        field_a = "Cost";
        field_e = new int[4];
    }
}
