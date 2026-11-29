/*
 * Decompiled by CFR-JS 0.4.0.
 */
class AccountTextFieldRenderer extends DefaultTextWidgetRenderer {
    static RgbSprite[] field_w;
    static NineSliceFrame field_v;
    static String field_u;
    static int[] field_x;

    AccountTextFieldRenderer(int param0) {
        this(HomingMissile.field_cb, param0);
    }

    AccountTextFieldRenderer(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.field_C, -1, 2147483647, false);
    }

    public static void clearStaticReferences(byte param0) {
        field_w = null;
        if (param0 < 68) {
          return;
        }
        field_v = null;
        field_x = null;
        field_u = null;
    }

    public final void paintWidget(byte param0, int param1, boolean param2, UiWidget param3, int param4) {
        try {
          if (param2) {
            FaceNormal.drawBeveledBarFrame(true, param4 + param3.field_m, param1 + param3.field_q, param3.field_z, param3.field_F);
          }
          if (param0 >= -97) {
            AccountTextFieldRenderer.clearStaticReferences((byte) -16);
          }
          super.paintWidget((byte) -113, param1, param2, param3, param4);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "db.C(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    static {
        field_u = "Wing pod lost";
        field_x = new int[8192];
    }
}
