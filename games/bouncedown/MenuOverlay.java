/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuOverlay {
    static String field_a;
    static String[] field_d;
    static IntrusiveDeque field_b;
    static int field_c;

    final static void drawMenuOverlay(boolean param0, boolean param1, byte param2) {
        int var3 = 0;
        int var3Lifetime1;
        if (!param0) {
          SoftwareRasterizer.clearRaster();
          CheckboxStyle.drawMenuRoot(param0, 1);
          var3 = -128 / ((param2 - 41) / 34);
          return;
        }
        SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_e, SoftwareRasterizer.field_k, 0, 192);
        CheckboxStyle.drawMenuRoot(param0, 1);
        var3Lifetime1 = -128 / ((param2 - 41) / 34);
    }

    public static void clearStaticReferences(boolean param0) {
        field_d = null;
        if (!param0) {
          field_b = (IntrusiveDeque) null;
          field_b = null;
          field_a = null;
          return;
        }
        field_b = null;
        field_a = null;
    }

    static {
        field_a = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled.";
        field_d = new String[]{"All scores", "My scores", "Best each"};
        field_b = new IntrusiveDeque();
    }
}
