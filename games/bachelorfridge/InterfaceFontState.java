/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InterfaceFontState {
    static String field_b;
    static BitmapFont field_a;

    public static void releaseStatics(int param0) {
        field_a = null;
        field_b = null;
        if (param0 != -8270) {
          InterfaceFontState.releaseStatics(-125);
        }
    }

    final static void setTargetFrameRate(int param0, int param1) {
        TextureEllipse.field_h = 1000000000L / (long)param0;
        if (param1 != -14350) {
          field_a = (BitmapFont) null;
        }
    }

    static {
        field_b = "Concluded";
    }
}
