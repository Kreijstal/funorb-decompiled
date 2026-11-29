/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuPageTransitions {
    static int field_a;
    private static String field_z;

    final static void scheduleMenuPageTransition(int param0, int param1, byte param2) {
        AccountInputAndLoginState.field_i = 1;
        DraggableWidgetContainer.field_y = param1;
        if (param2 < 81) {
          return;
        }
        DirectByteStorage.field_i = param0;
    }

    static {
        field_z = "vb.A(";
    }
}
