/*
 * Decompiled by CFR-JS 0.4.0.
 */
class AccountTextFieldRenderer extends DefaultTextWidgetRenderer {
    static Level field_q;
    static PcmSampleStream[] field_r;

    AccountTextFieldRenderer(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.field_x, -1, 2147483647, false);
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_q = null;
        int var1 = 69 % ((param0 + 28) / 63);
        field_r = null;
    }

    public final void paintWidget(int param0, int param1, int param2, boolean param3, UiWidget param4) {
        try {
          if (param3) {
            EditableTextField.drawInsetGradientBorder(param4.y + param1, param4.x + param2, param4.height, param4.width, false);
          }
          if (param0 < 89) {
            UiWidget var7 = (UiWidget) null;
            this.paintWidget(-112, 5, -61, true, (UiWidget) null);
          }
          super.paintWidget(117, param1, param2, param3, param4);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "ig.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    AccountTextFieldRenderer(int param0) {
        this(TranslucentSpriteLayer.field_e, param0);
    }

    static {
        field_r = new PcmSampleStream[29];
    }
}
