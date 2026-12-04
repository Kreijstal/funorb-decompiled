/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QueuedKeyboardEvents {
    static int field_c;
    static RgbSprite field_d;
    static String field_a;
    static ResourceArchive field_b;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        if (param0 > -101) {
          field_d = (RgbSprite) null;
          field_b = null;
          field_a = null;
          return;
        }
        field_b = null;
        field_a = null;
    }

    final static boolean pollKeyboardEvent(int param0) {
        Object var1 = null;
        Object var1_ref = null;
        Throwable var2 = null;
        boolean stackIn_7_0 = false;
        Throwable decompiledCaughtException = null;
        var1_ref = GameChatMessage.field_c;
        synchronized (var1_ref) {
          if (WhirlpoolHasher.field_g == StartupProgressState.field_d) {
            return false;
          }
          if (param0 > -1) {
            field_a = (String) null;
          }
          WallTile.field_q = MainMenu.field_o[StartupProgressState.field_d];
          LaserHubTile.field_p = HighScoreNameEntry.field_i[StartupProgressState.field_d];
          StartupProgressState.field_d = StartupProgressState.field_d + 1 & 127;
          stackIn_7_0 = true;
        }
        return stackIn_7_0;
    }

    final static void markAppletStartupCookie(byte param0) {
        TeleportTile.setAppletStartupMarker(1148, FirstTryBonus.getActiveApplet((byte) -20));
        if (param0 > -3) {
          QueuedKeyboardEvents.markAppletStartupCookie((byte) -27);
        }
    }

    static {
    }
}
