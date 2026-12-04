/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailLoginLabelState {
    static String field_a;
    FridgeScreen field_c;
    static boolean field_b;
    static Sprite field_d;

    EmailLoginLabelState(String param0, FridgePlayerProfile param1) {
        try {
          this.field_c = new FridgeScreen();
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ua.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(int param0) {
        field_d = null;
        int var1 = -19 % ((64 - param0) / 60);
        field_a = null;
    }

    final static void configureMenuFrame(byte param0, int param1, int param2, InterfaceFrameSprites param3) {
        try {
          FridgeFoodItem.field_s = param3;
          if (param0 != -50) {
            field_b = false;
          }
          InterfaceFrameSprites.field_a = param2;
          MidiNote.field_v = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ua.B(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = "Email (Login):";
    }
}
