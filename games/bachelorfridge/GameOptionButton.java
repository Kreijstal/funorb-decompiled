/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameOptionButton extends UiComponent {
    static int[] field_xb;
    int field_vb;
    static String field_wb;

    public static void releaseStatics(boolean param0) {
        if (param0) {
          return;
        }
        field_wb = null;
        field_xb = null;
    }

    GameOptionButton(int param0) {
        this.field_vb = param0;
    }

    static {
        field_wb = "Show lobby chat from my friends";
    }
}
