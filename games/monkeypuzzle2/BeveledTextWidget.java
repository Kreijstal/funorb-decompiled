/*
 * Decompiled by CFR-JS 0.4.0.
 */
class BeveledTextWidget extends DefaultTextWidgetRenderer {
    static volatile int field_s;
    static boolean field_t;
    static int field_q;
    static String field_r;
    static NineSliceFrame field_u;
    static String field_v;

    BeveledTextWidget(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.field_C, -1, 2147483647, false);
    }

    public final void paintWidget(boolean param0, UiWidget param1, int param2, int param3, int param4) {
        try {
          if (param0) {
            DisplayNameSelectionPanel.drawBeveledWidgetBorder(param3 + param1.field_r, 0, param1.field_p, param1.field_l, param2 + param1.field_e);
          }
          if (param4 < 19) {
            BeveledTextWidget.clearStaticReferences(88);
          }
          super.paintWidget(param0, param1, param2, param3, 49);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "mg.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    BeveledTextWidget(int param0) {
        this(ButtonWidget.field_z, param0);
    }

    public static void clearStaticReferences(int param0) {
        field_u = null;
        field_r = null;
        if (param0 != -1) {
          return;
        }
        field_v = null;
    }

    static {
        field_t = false;
        field_q = 0;
        field_r = "Fullscreen mode was cancelled after a delay of 10 seconds. If you were unable to accept fullscreen mode during this time, there may be a problem with your configuration. You could try restarting your browser and trying again.";
        field_s = 0;
        field_v = "Age:";
    }
}
