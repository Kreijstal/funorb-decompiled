/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyChatMenuState {
    static int field_c;
    static int field_i;
    static FieldValidationResult field_d;
    static int field_e;
    static boolean field_b;
    static volatile int field_a;
    static LobbyWidget field_f;
    static String field_h;
    static String field_g;

    final static void openChatVisibilityContextMenu(int param0, LobbyWidget param1, byte param2) {
        LobbyContextMenuController var12 = null;
        RgbSprite var14 = null;
        String var13 = null;
        LobbyContextMenuController var15 = null;
        RgbSprite var17 = null;
        String var16 = null;
        LobbyContextMenuController var18 = null;
        RgbSprite var20 = null;
        String var19 = null;
        LobbyContextMenuController var21 = null;
        String var22 = null;
        LobbyContextMenuController var24 = null;
        RgbSprite var26 = null;
        String var25 = null;
        LobbyContextMenuController var27 = null;
        RgbSprite var29 = null;
        String var28 = null;
        LobbyContextMenuController var30 = null;
        String var31 = null;
        LobbyContextMenuController var33 = null;
        RgbSprite var35 = null;
        String var34 = null;
        LobbyContextMenuController var36 = null;
        RgbSprite var38 = null;
        String var37 = null;
        LobbyContextMenuController var39 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        RgbSprite var23 = null;
        RgbSprite var32 = null;
        RgbSprite var23Lifetime1;
        RgbSprite var32Lifetime1;
        RgbSprite var32Lifetime2;
        RgbSprite var23Lifetime2;
        RgbSprite var23Lifetime3;
        RgbSprite var23Lifetime4;
        RgbSprite var23Lifetime5;
        RgbSprite var23Lifetime6;
        RgbSprite var32Lifetime3;
        RgbSprite var32Lifetime4;
        RgbSprite var32Lifetime1Lifetime1;
        RgbSprite var32Lifetime1Lifetime2;
        RgbSprite var32Lifetime1Lifetime3;
        RgbSprite var32Lifetime1Lifetime4;
        RgbSprite var32Lifetime1Lifetime5;
        try {
          DirectByteStorage.createPlayerActionContextWithIntGuard(0L, (String) null, 85, (ScrollableLobbyPanel) null, param0, param1, (int[]) null, -1, (String) null);
          if (param0 == 0) {
            var12 = LobbyMenuAndLeaderboardState.field_d;
            var14 = StrongCacheEntry.field_z[0];
            var23 = var14;
            var32 = var23;
            var23Lifetime2 = var14;
            var13 = ClientContextException.field_d;
            var12.field_b.addContextMenuItemWithIcon((byte) -110, var13, var14, 11);
            var15 = LobbyMenuAndLeaderboardState.field_d;
            var17 = StrongCacheEntry.field_z[1];
            var23Lifetime3 = var17;
            var32Lifetime3 = var23Lifetime3;
            var23Lifetime4 = var17;
            var16 = AccountAndLobbyOverlaySupport.field_f;
            var15.field_b.addContextMenuItemWithIcon((byte) -110, var16, var17, 12);
            var18 = LobbyMenuAndLeaderboardState.field_d;
            var20 = StrongCacheEntry.field_z[2];
            var23Lifetime5 = var20;
            var32Lifetime4 = var23Lifetime5;
            var23Lifetime6 = var20;
            var19 = ArchiveProvider.field_e;
            var18.field_b.addContextMenuItemWithIcon((byte) -110, var19, var20, 13);
          }
          if (param2 <= 5) {
            LobbyChatMenuState.clearLobbyMenuAndChatReferences((byte) 58);
          }
          if (param0 == 1) {
            var21 = LobbyMenuAndLeaderboardState.field_d;
            var23Lifetime1 = StrongCacheEntry.field_z[0];
            var32Lifetime1 = var23Lifetime1;
            var32Lifetime1Lifetime1 = var23Lifetime1;
            var22 = QuickChatCacheSupport.field_e;
            var21.field_b.addContextMenuItemWithIcon((byte) -110, var22, var23Lifetime1, 11);
            var24 = LobbyMenuAndLeaderboardState.field_d;
            var26 = StrongCacheEntry.field_z[1];
            var32Lifetime1Lifetime2 = var26;
            var32Lifetime1Lifetime3 = var26;
            var25 = ProxySocketConnector.field_l;
            var24.field_b.addContextMenuItemWithIcon((byte) -110, var25, var26, 12);
            var27 = LobbyMenuAndLeaderboardState.field_d;
            var29 = StrongCacheEntry.field_z[2];
            var32Lifetime1Lifetime4 = var29;
            var32Lifetime1Lifetime5 = var29;
            var28 = ChessMatchSession.field_i;
            var27.field_b.addContextMenuItemWithIcon((byte) -110, var28, var29, 13);
          }
          if (param0 == 2) {
            var30 = LobbyMenuAndLeaderboardState.field_d;
            var32Lifetime2 = StrongCacheEntry.field_z[0];
            var31 = ClientErrorAndIgnoreListSupport.field_a;
            var30.field_b.addContextMenuItemWithIcon((byte) -110, var31, var32Lifetime2, 11);
            var33 = LobbyMenuAndLeaderboardState.field_d;
            var35 = StrongCacheEntry.field_z[1];
            var34 = AccountAndContactSupport.field_b;
            var33.field_b.addContextMenuItemWithIcon((byte) -110, var34, var35, 12);
            var36 = LobbyMenuAndLeaderboardState.field_d;
            var38 = StrongCacheEntry.field_z[2];
            var37 = FullscreenAndMenuSupport.field_e;
            var36.field_b.addContextMenuItemWithIcon((byte) -110, var37, var38, 13);
          }
          var39 = LobbyMenuAndLeaderboardState.field_d;
          var4 = param1.field_U;
          var5 = param1.field_wb;
          var6 = param1.field_M;
          var7 = param1.field_pb;
          var39.field_b.layoutContextMenu(true, var4, var7, var5, var6);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "qf.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void showAccountCreationIntroduction(int param0) {
        StatefulWidgetRenderer.field_w.replaceContent(new GuestPlayConfirmationForm(), 83);
        if (param0 < 90) {
          LobbyChatMenuState.clearLobbyMenuAndChatReferences((byte) -70);
        }
    }

    public static void clearLobbyMenuAndChatReferences(byte param0) {
        field_h = null;
        field_g = null;
        if (param0 == -46) {
          field_f = null;
          field_d = null;
          return;
        }
        LobbyWidget var2 = (LobbyWidget) null;
        LobbyChatMenuState.openChatVisibilityContextMenu(-42, (LobbyWidget) null, (byte) 33);
        field_f = null;
        field_d = null;
    }

    static {
        field_d = new FieldValidationResult();
        field_b = true;
        field_a = 0;
        field_h = "Return to Main Menu";
        field_g = null;
    }
}
