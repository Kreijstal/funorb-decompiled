/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountServiceResult {
    static String field_b;
    static int field_c;
    boolean field_f;
    String[] suggestions;
    boolean success;
    int statusCode;
    static String field_d;
    String message;

    public static void clearAccountResultText(int param0) {
        field_b = null;
        field_d = null;
        if (param0 != 0) {
          BitmapFont var2 = (BitmapFont) null;
          AccountServiceResult.createStyledLobbyLabel(-104, 12, 19, -21, -33, 26, (BitmapFont) null, 114, 23, (byte) 6, -99, -41, -16);
        }
    }

    final static void initializeLobbyWidgetPanels(boolean param0, boolean param1) {
        LobbySessionSupport.field_f = param0 ? new LobbyTabLayout(ChessMenuAndNotationSupport.field_d, HighscorePlayerEntry.field_b) : new LobbyTabLayout(ChatTextAndNavigationSupport.field_b, ChessScreenTransitionSupport.field_d);
        ModalDialogHost.field_T = new LobbyWidget(0L, (LobbyWidget) null);
        ModalDialogHost.field_T.addChildWidget((byte) 127, LobbySessionSupport.field_f.field_a);
        ModalDialogHost.field_T.addChildWidget((byte) 123, LobbyAssetsAndRequests.field_d);
        RichTextLayout.field_i = new LobbyWidget(0L, ToggleCheckboxWidget.field_P);
        if (param1) {
          QuickChatMenuSupport.field_c = new LobbyWidget(0L, (LobbyWidget) null);
          RichTextLayout.field_i.addChildWidget((byte) 123, LobbyChatMenuState.field_f);
          RichTextLayout.field_i.addChildWidget((byte) 126, QuickChatMenuSupport.field_c);
          QuickChatMenuSupport.field_c.addChildWidget((byte) 126, ArrayWidgetContainer.field_G);
          QuickChatMenuSupport.field_c.addChildWidget((byte) 123, BufferedSocket.field_d);
          LobbyContextMenu.layoutLobbyInterface(122, param0);
          return;
        }
        AccountServiceResult.initializeLobbyWidgetPanels(false, true);
        QuickChatMenuSupport.field_c = new LobbyWidget(0L, (LobbyWidget) null);
        RichTextLayout.field_i.addChildWidget((byte) 123, LobbyChatMenuState.field_f);
        RichTextLayout.field_i.addChildWidget((byte) 126, QuickChatMenuSupport.field_c);
        QuickChatMenuSupport.field_c.addChildWidget((byte) 126, ArrayWidgetContainer.field_G);
        QuickChatMenuSupport.field_c.addChildWidget((byte) 123, BufferedSocket.field_d);
        LobbyContextMenu.layoutLobbyInterface(122, param0);
    }

    final static void readAccountDisplayName(byte param0) {
        CharSequence var3 = null;
        LobbyWidget.field_J = GameConnectionStage.field_h.readString(param0 ^ 49);
        if (param0 == 49) {
          var3 = (CharSequence) ((Object) LobbyWidget.field_J);
          NetworkArchiveRequest.field_A = DualLinkDeque.normalizeDisplayName(var3, -2);
          return;
        }
        field_d = (String) null;
        CharSequence var2 = (CharSequence) ((Object) LobbyWidget.field_J);
        NetworkArchiveRequest.field_A = DualLinkDeque.normalizeDisplayName(var2, -2);
    }

    final static LobbyWidget getLobbyContactListContent(boolean param0) {
        if (param0) {
          return (LobbyWidget) null;
        }
        return AccountResultAndMouseInputState.getContactListRowsWidget(-17260);
    }

    final static LobbyWidget createStyledLobbyLabel(int param0, int param1, int param2, int param3, int param4, int param5, BitmapFont param6, int param7, int param8, byte param9, int param10, int param11, int param12) {
        LobbyWidget var13 = null;
        RuntimeException var13_ref = null;
        int var14 = 0;
        LobbyWidget stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var13 = new LobbyWidget(0L, (LobbyWidget) null);
          var13.field_Ab = DelayedGamePacket.createColoredFrameSprites(param0, (byte) -46, param1);
          var14 = 38 % ((param9 - 54) / 62);
          var13.field_Q = DelayedGamePacket.createColoredFrameSprites(param11, (byte) -46, param10);
          var13.field_Z = DelayedGamePacket.createColoredFrameSprites(param2, (byte) -46, param12);
          var13.field_ab = DelayedGamePacket.createColoredFrameSprites(param5, (byte) -46, param7);
          var13.field_D = DelayedGamePacket.createColoredFrameSprites(param8, (byte) -46, param3);
          var13.field_xb = param6;
          var13.field_ib = param4;
          stackIn_1_0 = var13;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var13_ref = decompiledCaughtException;
          stackIn_4_0 = var13_ref;
          stackIn_4_1 = new StringBuilder().append("aj.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',').append(param12).append(')').toString());
        }
    }

    AccountServiceResult(boolean param0) {
        this.success = param0 ? true : false;
    }

    static {
        field_d = "Year";
        field_b = "Connection lost. <%0>";
    }
}
