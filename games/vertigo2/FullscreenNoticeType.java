/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenNoticeType {
    static String field_d;
    static String field_a;
    static int field_b;
    static String field_c;
    static Model[] field_e;

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_c = null;
        if (param0 == 3) {
          field_a = null;
          field_d = null;
          return;
        }
        field_c = (String) null;
        field_a = null;
        field_d = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void initializeLobbyPlayerSlots(byte param0, int param1) {
        AlphaWidgetContainer.field_I = new int[3];
        field_b = param1;
        RetryAndFullscreenState.field_l = new tn[param1 * 15];
        MultiplayerLobbyState.field_d = 0;
        if (param0 > -71) {
          FullscreenNoticeType.initializeLobbyPlayerSlots((byte) -33, -122);
        }
    }

    static {
        field_a = "Login: ";
        field_c = "You have 1 unread message!";
        field_d = "Please send me news and updates (I can unsubscribe at any time)";
        field_e = new Model[3];
    }
}
