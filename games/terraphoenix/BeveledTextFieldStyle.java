/*
 * Decompiled by CFR-JS 0.4.0.
 */
class BeveledTextFieldStyle extends DefaultTextWidgetRenderer {
    static boolean field_s;
    static int field_x;
    static int field_v;
    static String field_w;
    static IndexedSprite[] field_u;
    static int field_y;
    static volatile int field_t;

    BeveledTextFieldStyle(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.field_s, -1, 2147483647, false);
    }

    public final void paintWidget(int param0, UiWidget param1, int param2, int param3, boolean param4) {
        try {
          if (param4) {
            PasswordFieldStyle.drawTextFieldBevel(param1.height, 128, param1.width, param2 + param1.x, param1.y + param0);
          }
          super.paintWidget(param0, param1, param2, param3, param4);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "ng.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_w = null;
        field_u = null;
        if (param0 < 26) {
          BeveledTextFieldStyle.clearStaticReferences(-69);
        }
    }

    BeveledTextFieldStyle(int param0) {
        this(WeightedObjectCache.field_e, param0);
    }

    static {
        field_w = ",";
        field_v = 0;
        field_t = 0;
        field_x = 0;
    }
}
