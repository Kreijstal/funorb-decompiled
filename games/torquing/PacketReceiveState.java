/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class PacketReceiveState {
    static int field_a;
    static int field_b;

    final static void drawReconnectAccountOverlay(boolean param0, int param1) {
        IntrusiveDequeCursor.drawAccountOverlay(true, true, param0);
        if (param1 != -25564) {
          field_b = -29;
        }
    }

    final static boolean isGameSessionConnected(int param0) {
        if (param0 != 16158) {
          return false;
        }
        if (null == CrossedWaveMaskTextureOperation.field_E) {
          return false;
        }
        if (Cp1252ExtensionTable.field_a != InheritedWidgetStyle.field_cb) {
          return false;
        }
        return true;
    }

    static {
    }
}
