/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContextMenuOverlayState {
    static LobbyWidget field_b;
    static int[] field_c;
    static long[] field_d;
    static boolean field_a;

    final static void drawContextMenuFrame(byte param0) {
        int var1 = MusicPatchNode.getContextMenuContentWidth(false);
        int var2 = StatefulWidgetRenderer.getContextMenuContentHeight(3);
        ChessScreenTransitionSupport.field_c.drawNineSlicePanelFrame(LobbyOutputAndQuickChatSupport.field_g - IntrusiveNode.field_f, (IntrusiveNode.field_f << 1) + var1, var2 + (LobbyInterfaceSupport.field_b << 1), true, -LobbyInterfaceSupport.field_b + LobbyTabLayout.field_c);
        NineSlicePanelSprites.drawAlignedMenuEntries((byte) -115);
        if (param0 == 6) {
          return;
        }
        field_b = (LobbyWidget) null;
    }

    final static void closeLobbyContextMenu(int param0) {
        if (param0 != -393711775) {
          field_b = (LobbyWidget) null;
          if (LobbyMenuAndLeaderboardState.field_d != null) {
            if (null != LobbyMenuAndLeaderboardState.field_d.field_k) {
              LobbyMenuAndLeaderboardState.field_d.field_k.field_gb = false;
            }
            ClientClockAndDisplaySupport.field_d = null;
            LobbyMenuAndLeaderboardState.field_d = null;
            return;
          }
          ClientClockAndDisplaySupport.field_d = null;
          LobbyMenuAndLeaderboardState.field_d = null;
          return;
        }
        if (LobbyMenuAndLeaderboardState.field_d == null) {
          ClientClockAndDisplaySupport.field_d = null;
          LobbyMenuAndLeaderboardState.field_d = null;
          return;
        }
        if (null != LobbyMenuAndLeaderboardState.field_d.field_k) {
          LobbyMenuAndLeaderboardState.field_d.field_k.field_gb = false;
          ClientClockAndDisplaySupport.field_d = null;
          LobbyMenuAndLeaderboardState.field_d = null;
          return;
        }
        ClientClockAndDisplaySupport.field_d = null;
        LobbyMenuAndLeaderboardState.field_d = null;
    }

    final static boolean readBooleanByte(int param0, PacketBuffer param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int stackIn_3_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = param1.readUnsignedByte(-111);
          stackIn_3_0 = (~var2_int != param0) ? 0 : 1;
          var3 = stackIn_3_0;
          stackIn_4_0 = var3;
          return stackIn_4_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("fi.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_c = null;
        field_d = null;
        if (param0 < 123) {
          field_b = (LobbyWidget) null;
        }
    }

    static {
        field_d = new long[32];
    }
}
