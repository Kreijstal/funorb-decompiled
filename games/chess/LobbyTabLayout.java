/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyTabLayout {
    static String field_b;
    LobbyTabbedPanel field_a;
    static int field_c;

    final static void advanceLobbyTabAnimations(byte param0) {
        if (param0 < 21) {
          LobbyTabLayout.advanceLobbyTabAnimations((byte) -89);
          BufferedSocket.advanceChatPanelTransition(68);
          ArchiveIndex.advanceAccountPanelAnimation((byte) 19);
          return;
        }
        BufferedSocket.advanceChatPanelTransition(68);
        ArchiveIndex.advanceAccountPanelAnimation((byte) 19);
    }

    final void layoutLobbyTabContents(int param0, int param1, int param2, int param3, boolean param4) {
        int var6 = 24;
        int var7 = 5;
        this.field_a.setTabbedPanelBounds((byte) -86, param2, param0, param1, var7, var6, param3);
        if (param4) {
          ChessMoveRecord.field_c.setWidgetBounds(0, LoginMethodsAndMeshSupport.field_a.field_M, -2147483648, SoundCache.field_g, 0);
          NineSlicePanelSprites.field_e.setWidgetBounds(0, -82 - LobbyAssetsAndRequests.field_e + (LoginMethodsAndMeshSupport.field_a.field_M - 2), -2147483648, 18, SoundCache.field_g + 2);
          MusicPatch.field_t.setWidgetBounds(-80 + (-2 + (-LobbyAssetsAndRequests.field_e + LoginMethodsAndMeshSupport.field_a.field_M)), 82 + LobbyAssetsAndRequests.field_e, -2147483648, 18, SoundCache.field_g + 2);
          ValidationStatusWidget.field_bb.setLobbyPaneBounds(LoginMethodsAndMeshSupport.field_a.field_M, 20, 20 + (2 + SoundCache.field_g), -20 + (LoginMethodsAndMeshSupport.field_a.field_pb - SoundCache.field_g - 2), 28267, LobbyAssetsAndRequests.field_e, 2, 0);
          ClientErrorAndIgnoreListSupport.field_d.layoutScrollViewportAndFooter(20, 2, LobbyAssetsAndRequests.field_e, 0);
          return;
        }
        LobbyTabLayout.advanceLobbyTabAnimations((byte) 117);
        ChessMoveRecord.field_c.setWidgetBounds(0, LoginMethodsAndMeshSupport.field_a.field_M, -2147483648, SoundCache.field_g, 0);
        NineSlicePanelSprites.field_e.setWidgetBounds(0, -82 - LobbyAssetsAndRequests.field_e + (LoginMethodsAndMeshSupport.field_a.field_M - 2), -2147483648, 18, SoundCache.field_g + 2);
        MusicPatch.field_t.setWidgetBounds(-80 + (-2 + (-LobbyAssetsAndRequests.field_e + LoginMethodsAndMeshSupport.field_a.field_M)), 82 + LobbyAssetsAndRequests.field_e, -2147483648, 18, SoundCache.field_g + 2);
        ValidationStatusWidget.field_bb.setLobbyPaneBounds(LoginMethodsAndMeshSupport.field_a.field_M, 20, 20 + (2 + SoundCache.field_g), -20 + (LoginMethodsAndMeshSupport.field_a.field_pb - SoundCache.field_g - 2), 28267, LobbyAssetsAndRequests.field_e, 2, 0);
        ClientErrorAndIgnoreListSupport.field_d.layoutScrollViewportAndFooter(20, 2, LobbyAssetsAndRequests.field_e, 0);
    }

    LobbyTabLayout(String param0, LobbyWidget param1) {
        String[] var3 = null;
        LobbyWidget[] var4 = null;
        try {
          var3 = new String[]{param0, ViewportSizingController.field_g, IsaacCipher.field_b};
          var4 = new LobbyWidget[]{param1, LoginMethodsAndMeshSupport.field_a, (LobbyWidget) ((Object) ClientErrorAndIgnoreListSupport.field_d)};
          this.field_a = new LobbyTabbedPanel(0L, HighscorePlayerEntry.field_a, var3, IndexedSpriteState.field_b, var4, 0);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "id.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void applyAccountOverlayTheme(int param0, int param1, int param2, RgbSprite[] param3, boolean param4, byte param5, BitmapFont param6, int param7, RgbSprite[] param8, int param9, int param10, int param11) {
        try {
          int var12_int = 19 % ((-8 - param5) / 42);
          LoginBootstrapSupport.configureAccountOverlayDisplay(param6, param7, param4, param3, param1, param2, param10, param11, param0, param6, param9, 126, param10, param11, param8);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "id.A(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ',' + (param8 != null ? "{...}" : "null") + ',' + param9 + ',' + param10 + ',' + param11 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 23111) {
          return;
        }
        field_b = null;
    }

    static {
        field_b = "Sorry, you were removed from the game you were in. This can happen if you are disconnected for too long or if the server is updated.";
    }
}
