/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IndexedGameOptionWidget extends UiComponent {
    static UiComponent field_wb;
    int field_zb;
    int field_xb;
    boolean field_yb;
    int field_vb;

    IndexedGameOptionWidget(int param0) {
        this.field_zb = param0;
    }

    public static void releaseStatics(boolean param0) {
        field_wb = null;
        if (param0) {
          IndexedGameOptionWidget.releaseStatics(true);
        }
    }

    static {
    }
}
