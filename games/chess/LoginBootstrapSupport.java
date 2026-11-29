/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginBootstrapSupport {
    static PacketBuffer field_g;
    static String field_h;
    static String field_a;
    static String[] field_d;
    static int field_e;
    static int field_f;
    static String field_c;
    static MeshData[] field_b;

    final static AccountRequestText getLoginNameRequestText(byte param0) {
        String var1 = null;
        String var1Lifetime1;
        if (param0 > 18) {
          var1 = SocketArchiveNetworkClient.getLoginTextForState((byte) -108);
          if (var1 != null &&
            0 <= var1.indexOf('@')) {
            var1 = "";
          }
          return new AccountRequestText(SocketArchiveNetworkClient.getLoginTextForState((byte) -124), PendingLobbyRequest.isValidatingAccountName((byte) -122));
        }
        field_d = (String[]) null;
        var1Lifetime1 = SocketArchiveNetworkClient.getLoginTextForState((byte) -108);
        if (var1Lifetime1 != null &&
          0 <= var1Lifetime1.indexOf('@')) {
          var1Lifetime1 = "";
        }
        return new AccountRequestText(SocketArchiveNetworkClient.getLoginTextForState((byte) -124), PendingLobbyRequest.isValidatingAccountName((byte) -122));
    }

    final static void configureAccountOverlayDisplay(BitmapFont param0, int param1, boolean param2, RgbSprite[] param3, int param4, int param5, int param6, int param7, int param8, BitmapFont param9, int param10, int param11, int param12, int param13, RgbSprite[] param14) {
        try {
          RgbSprite[] var16 = (RgbSprite[]) null;
          ConnectionStageAndAccountUiSupport.configureAccountThemeFromSprites(NineSlicePanelSprites.field_f, param9, -26472, param3, param0, param12, (RgbSprite[]) null, param8, LabeledWidgetContainer.field_V, param4, param13, param14, 480, 0, param5, QuickChatCategoryCache.field_h, 0, param7, param6, param10, param1);
          if (param11 < 123) {
            field_d = (String[]) null;
          }
          ClientDisplaySupport.updateClientDisplayMode(param2, 121);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "n.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + (param9 != null ? "{...}" : "null") + ',' + param10 + ',' + param11 + ',' + param12 + ',' + param13 + ',' + (param14 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_g = null;
        if (param0 <= -95) {
          field_a = null;
          field_c = null;
          field_h = null;
          field_d = null;
          return;
        }
        field_d = (String[]) null;
        field_a = null;
        field_c = null;
        field_h = null;
        field_d = null;
    }

    final static void initializeLoginInterface(ResourceArchive param0, ResourceArchive param1, boolean param2, int param3, ResourceArchive param4) {
        try {
          LobbyMenuAndLeaderboardState.field_c = AccountAndClientServiceSupport.createAccountNameCheck(true, "");
          LobbyMenuAndLeaderboardState.field_c.completeNameCheck(false, -1730123902);
          BufferedSocket.loadSharedInterfaceAssets(param3 ^ 86, param4, param1, param0);
          ChessMatchStatsSubmission.initializeWidgetThemeAndDialogHost((byte) -128);
          MidiPcmStream.field_A = DropTargetWidgetContainer.field_T;
          if (param3 != 0) {
            field_b = (MeshData[]) null;
          }
          DelegatingCanvas.field_a = DropTargetWidgetContainer.field_T;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "n.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_h = "Rated game";
        field_f = 0;
        field_a = "<%0> has declined the invitation.";
        field_d = new String[16];
        field_b = new MeshData[7];
        field_e = field_f;
    }
}
