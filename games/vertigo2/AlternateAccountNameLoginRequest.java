/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlternateAccountNameLoginRequest extends AccountNameLoginRequest {
    static String field_l;
    static String field_j;
    static int field_k;

    public static void clearDeclaredStaticReferences(int param0) {
        field_l = null;
        if (param0 >= -15) {
          AlternateAccountNameLoginRequest.clearDeclaredStaticReferences(-114);
          field_j = null;
          return;
        }
        field_j = null;
    }

    final static void openChatMessageContextMenu(ChatMessage param0, int param1) {
        Object stackIn_2_0 = null;
        int stackIn_2_1 = 0;
        int stackIn_2_2 = 0;
        int stackIn_3_3 = 0;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        PlayerContextMenu var5 = null;
        String var6 = null;
        PlayerContextMenu var7 = null;
        String var8 = null;
        PlayerContextMenu var9 = null;
        String var10 = null;
        PlayerContextMenu var11 = null;
        String var12 = null;
        PlayerContextMenu var13 = null;
        try {
          stackIn_2_0 = null;
          stackIn_2_1 = param0.field_s;
          stackIn_2_2 = param1 - 27730;
          if (param0.field_s != 1) {
            stackIn_3_3 = 0;
          } else {
            stackIn_3_3 = param0.field_q;
          }
          StrongCacheEntry.openClientContextMenu((ScrollableWidgetPane) (stackIn_2_0), stackIn_2_1, stackIn_2_2, stackIn_3_3, param0.field_l, (int[]) null, param0.field_e, param0.field_b, param0.field_a);
          if (param0.field_s == 0 &&
            !LobbyTabAndPlayerListState.isChatComposerOpenForChannel(param1 ^ -32193) &&
            BezierTexturePrimitive.field_j == null &&
            MultiplayerRejectionOverlayState.field_d == null) {
            if (!AudioAndDisplayState.field_b) {
              var5 = ContactNamePrompt.field_Lb;
              var6 = ToggleButton.field_K;
              var5.field_n.addTextMenuAction(var6, 14, param1 ^ 32192);
            }
            var7 = ContactNamePrompt.field_Lb;
            var8 = MatchResultsRequest.field_x;
            var7.field_n.addTextMenuAction(var8, 20, 0);
          }
          if (param0.field_s == 1 &&
            !LobbyTabAndPlayerListState.isChatComposerOpenForChannel(-1) &&
            null != BezierTexturePrimitive.field_j &&
            param0.field_q == BezierTexturePrimitive.field_j.getLobbyRoomId((byte) -38)) {
            if (!AudioAndDisplayState.field_b) {
              var9 = ContactNamePrompt.field_Lb;
              var10 = WeaveTextureFilter.field_D;
              var9.field_n.addTextMenuAction(var10, 14, 0);
            }
            var11 = ContactNamePrompt.field_Lb;
            var12 = LobbyTabAndPlayerListState.field_g;
            var11.field_n.addTextMenuAction(var12, 20, 0);
          }
          if (param1 != 32192) {
            return;
          }
          ContactNamePrompt.field_Lb.addLobbyRoomActions(2);
          ContactNamePrompt.field_Lb.addPlayerRoomActions(param1 - 32192, false);
          ContactNamePrompt.field_Lb.addPlayerContactActions(param0.field_f, param0.field_s, (byte) -50);
          ContactNamePrompt.field_Lb.addReportPlayerAction(-24634);
          ContactNamePrompt.field_Lb.addChatVisibilityActions(true, param0);
          var13 = ContactNamePrompt.field_Lb;
          var3 = ModalDialogHost.field_N;
          var4 = MultiplayerLobbyState.field_e;
          var13.field_n.layoutPopupAtAnchor(0, var4, -1220, var3, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_25_0 = var2;
          stackIn_25_1 = new StringBuilder().append("nd.I(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(')').toString());
        }
    }

    AlternateAccountNameLoginRequest(long param0, String param1) {
        super(param0, param1);
    }

    final LoginMethodPreference getLoginRequestType(byte param0) {
        if (param0 != -83) {
          field_k = 28;
          return AudioAndDisplayState.field_a;
        }
        return AudioAndDisplayState.field_a;
    }

    static {
        field_l = "This password is part of your Player Name, and would be easy to guess";
        field_j = "<%0> has joined your game.";
        field_k = 256;
    }
}
