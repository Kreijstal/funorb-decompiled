/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameOverlayResources {
    static String field_f;
    static String field_a;
    static UiPanel field_c;
    static int field_g;
    static int[] field_h;
    static int field_e;
    static String field_b;
    static Sprite[] field_d;

    public static void clearPanelArtworkAndText(byte param0) {
        field_f = null;
        field_h = null;
        field_d = null;
        field_b = null;
        if (param0 == -28) {
          field_c = null;
          field_a = null;
          return;
        }
        GameOverlayResources.clearSharedMouseHandler((byte) 1);
        field_c = null;
        field_a = null;
    }

    final static void sendCancelRatedMatchSearch(int param0, boolean param1) {
        BitPacketBuffer var2 = LobbyRoom.field_Wb;
        var2.writeCipheredByte(param0, 122);
        var2.writeByte(1, -99);
        var2.writeByte(3, 98);
        if (param1) {
          return;
        }
        field_a = (String) null;
    }

    final static void clearSharedMouseHandler(byte param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (param0 <= 102) {
          GameOverlayResources.clearSharedMouseHandler((byte) 112);
        }
        if (PlayerContextMenuResources.field_b == null) {
          return;
        }
        var1 = PlayerContextMenuResources.field_b;
        synchronized (var1) {
          PlayerContextMenuResources.field_b = null;
        }
    }

    static {
        field_f = "Please enter a year between <%0> and <%1>";
        field_g = 250;
        field_a = "<%0> has lost connection.";
        field_d = new Sprite[11];
        field_h = new int[8192];
    }
}
