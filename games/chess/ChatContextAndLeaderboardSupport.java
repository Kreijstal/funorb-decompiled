/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatContextAndLeaderboardSupport {
    static String field_c;
    static LobbyWidget field_d;
    static BitmapFont field_a;
    static int field_e;
    static LeaderboardQuery field_b;

    static int bitwiseAnd(int param0, int param1) {
        return param0 & param1;
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          return;
        }
        field_a = null;
        field_c = null;
        field_b = null;
        field_d = null;
    }

    final static void openChatMessageContextMenu(LobbyChatMessage param0, int param1) {
        long stackIn_2_0;
        String stackIn_2_1;
        int stackIn_2_2;
        Object stackIn_2_3;
        int stackIn_2_4;
        LobbyWidget stackIn_2_5;
        Object stackIn_2_6;
        int stackIn_3_7 = 0;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        LobbyContextMenuController var5 = null;
        String var6 = null;
        LobbyContextMenuController var7 = null;
        String var8 = null;
        LobbyContextMenuController var9 = null;
        String var10 = null;
        LobbyContextMenuController var11 = null;
        String var12 = null;
        LobbyContextMenuController var13 = null;
        try {
          stackIn_2_0 = param0.field_m;
          stackIn_2_1 = param0.field_o;
          stackIn_2_2 = 74;
          stackIn_2_3 = null;
          stackIn_2_4 = param0.field_k;
          stackIn_2_5 = param0.field_f;
          stackIn_2_6 = null;
          if (1 == param0.field_k) {
            stackIn_3_7 = param0.field_c;
          } else {
            stackIn_3_7 = 0;
          }
          DirectByteStorage.createPlayerActionContextWithIntGuard(stackIn_2_0, stackIn_2_1, stackIn_2_2, (ScrollableLobbyPanel) (stackIn_2_3), stackIn_2_4, stackIn_2_5, (int[]) (stackIn_2_6), stackIn_3_7, param0.field_i);
          if (0 == param0.field_k &&
            !StandardContentDialog.isLobbyChatSelected((byte) 78) &&
            null == LobbyScrollbar.field_Rb &&
            null == LobbySelectionState.field_d) {
            if (!NanoFrameTimer.field_o) {
              var5 = LobbyMenuAndLeaderboardState.field_d;
              var6 = HuffmanCodec.field_e;
              var5.field_b.addContextMenuItem((byte) -12, var6, 14);
            }
            var7 = LobbyMenuAndLeaderboardState.field_d;
            var8 = BufferedSocket.field_n;
            var7.field_b.addContextMenuItem((byte) -12, var8, 20);
          }
          if (param0.field_k == 1 &&
            !StandardContentDialog.isLobbyChatSelected((byte) 78) &&
            LobbyScrollbar.field_Rb != null &&
            param0.field_c == LobbyScrollbar.field_Rb.getLobbyTableId((byte) -105)) {
            if (!NanoFrameTimer.field_o) {
              var9 = LobbyMenuAndLeaderboardState.field_d;
              var10 = FrameAndChatAssets.field_e;
              var9.field_b.addContextMenuItem((byte) -12, var10, 14);
            }
            var11 = LobbyMenuAndLeaderboardState.field_d;
            var12 = ProgressReplyAndPointerSupport.field_m;
            var11.field_b.addContextMenuItem((byte) -12, var12, 20);
          }
          LobbyMenuAndLeaderboardState.field_d.addInvitationAndTableActions((byte) -121);
          LobbyMenuAndLeaderboardState.field_d.addPlayerTableActions(0, false);
          LobbyMenuAndLeaderboardState.field_d.addContactAndChatActions(17, param0.field_l, param0.field_k);
          LobbyMenuAndLeaderboardState.field_d.addReportPlayerAction(-35);
          LobbyMenuAndLeaderboardState.field_d.addChatVisibilityMenuItems(54, param0);
          var13 = LobbyMenuAndLeaderboardState.field_d;
          if (param1 > -71) {
            ChatContextAndLeaderboardSupport.clearStaticReferences(false);
          }
          var3 = TextHotspotBounds.field_m;
          var4 = StartupProgressSupport.field_f;
          var13.field_b.layoutContextMenu(true, var3, 0, var4, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_25_0 = var2;
          stackIn_25_1 = new StringBuilder().append("ce.C(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_e = 0;
        field_c = "You need to choose a name before you can log in. This is the name that will be displayed to other players.";
        field_b = null;
    }
}
