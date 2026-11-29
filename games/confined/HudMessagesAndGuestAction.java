/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HudMessagesAndGuestAction {
    static int field_b;
    static int field_a;
    private static String field_z;

    final static void queueGuestPlayAction(byte param0) {
        DefaultTextWidgetRenderer.setPendingAccountAction((byte) -123, 4);
        if (param0 > -115) {
          HudMessagesAndGuestAction.queueGuestPlayAction((byte) -83);
        }
    }

    static {
        field_z = "um.A(";
        field_a = 0;
    }
}
