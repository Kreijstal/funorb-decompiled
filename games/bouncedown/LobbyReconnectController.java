/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyReconnectController {
    static QuickChatCommandType field_e;
    static int field_b;
    static String field_g;
    static boolean field_f;
    static ResourceArchive field_c;
    static RgbSprite[] field_d;
    static int field_a;

    public static void resetStaticState(int param0) {
        field_e = null;
        field_c = null;
        if (param0 == 2) {
          field_g = null;
          field_d = null;
          return;
        }
        field_a = 57;
        field_g = null;
        field_d = null;
    }

    final static boolean isPacketPayloadAvailable(int param0) {
        if (LeaderboardQueries.field_d == -1) {
          if (!IsaacRandom.pollIncomingPacketBytes(1, 3)) {
            return false;
          }
          LeaderboardQueries.field_d = TaggedServerDataRequest.field_g.readUnsignedByte((byte) -106);
          TaggedServerDataRequest.field_g.position = 0;
        }
        if (param0 == ~LeaderboardQueries.field_d) {
          if (IsaacRandom.pollIncomingPacketBytes(2, param0 ^ 2)) {
            LeaderboardQueries.field_d = TaggedServerDataRequest.field_g.readUnsignedShort(-1640531527);
            TaggedServerDataRequest.field_g.position = 0;
            return IsaacRandom.pollIncomingPacketBytes(LeaderboardQueries.field_d, 3);
          }
          return false;
        }
        return IsaacRandom.pollIncomingPacketBytes(LeaderboardQueries.field_d, 3);
    }

    final static void returnToLobby(int param0) {
        if (10 == ContentTransitionDialog.field_U) {
          DelayedIncomingPacket.prepareLobbyReturn((byte) 41);
          ContentTransitionDialog.field_U = 11;
        } else {
          if (!ClientInterfaceTextResources.isDefaultMenuMode(param0 - 1)) {
            DelayedIncomingPacket.prepareLobbyReturn((byte) 41);
            ContentTransitionDialog.field_U = 11;
          }
        }
        ProxyAuthenticationRequiredException.field_a = true;
        if (param0 == 2) {
          return;
        }
        LobbyReconnectController.resetStaticState(50);
    }

    static {
        field_f = false;
        field_g = "Unpacking music";
        field_e = new QuickChatCommandType(10, 2, 2, 0);
    }
}
