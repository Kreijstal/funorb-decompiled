/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyAndLogoSupport {
    static int field_a;
    static NineSlicePanelSprites field_b;
    static String field_c;

    public static void resetStaticState(int param0) {
        if (param0 != -1962602524) {
          field_a = 6;
        }
        field_b = null;
        field_c = null;
    }

    final static int highestOneBit(int param0, byte param1) {
        int var2 = param0 >>> 1;
        var2 = var2 | var2 >>> 1;
        var2 = var2 | var2 >>> 2;
        var2 = var2 | var2 >>> 4;
        if (param1 != -59) {
          field_c = (String) null;
        }
        var2 = var2 | var2 >>> 8;
        var2 = var2 | var2 >>> 16;
        return param0 & ~var2;
    }

    final static void buildStartupLogoGlowSprite(int param0) {
        RgbSprite var1 = null;
        RgbSprite var2 = null;
        int var3 = 0;
        int var4 = Chess.field_G;
        try {
          var1 = new RgbSprite(param0, 140);
          LobbyTextIconWidget.pushSpriteRasterTarget((byte) -67, var1);
          TriangleRasterizer.useRasterClip();
          SoftwareRasterizer.clearRaster();
          LobbyActionAndBoardResources.field_a = 0;
          QuickChatMenu.drawStartupLogoMeshes(9);
          var2 = var1.copy();
          for (var3 = 0; var3 < 15; var3++) {
            var2.drawSilhouette(-2, -2, 16777215);
            SoftwareRasterizer.blurRectangle(4, 4, 0, 0, 540, 140);
          }
          WidgetThemeAndTooltipStyle.field_u.bindAsRenderTarget();
          var1.drawHalfSize(0, 0);
          HighscoreQuery.restoreRasterTargetFromStack(28773);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ie.C(" + param0 + ')');
        }
    }

    final static int reverseLowBits(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_3_0 = 0;
        int stackIn_7_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = Chess.field_G;
        try {
          var3_int = 0;
          if (param1 != -1) {
            stackIn_3_0 = 77;
            return stackIn_3_0;
          }
          while (param0 > 0) {
            var3_int = param2 & 1 | var3_int << 1;
            param2 = param2 >>> 1;
            param0--;
          }
          stackIn_7_0 = var3_int;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var3), "ie.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static EmailSyntaxResult validateEmailDomainLabel(String param0, byte param1) {
        int var3 = 0;
        int var2_int = 0;
        int var4 = 0;
        int var5 = 0;
        EmailSyntaxResult stackIn_3_0 = null;
        EmailSyntaxResult stackIn_7_0 = null;
        EmailSyntaxResult stackIn_10_0 = null;
        EmailSyntaxResult stackIn_20_0 = null;
        EmailSyntaxResult stackIn_23_0 = null;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var5 = Chess.field_G;
        try {
          if (param1 != -55) {
            stackIn_3_0 = (EmailSyntaxResult) null;
            return stackIn_3_0;
          }
          var2_int = param0.length();
          if (var2_int == 0) {
            stackIn_7_0 = AchievementNotification.field_j;
            return stackIn_7_0;
          }
          if (63 < var2_int) {
            stackIn_10_0 = ScrollableLobbyPane.field_Ob;
            return stackIn_10_0;
          }
          for (var3 = 0; var3 < var2_int; var3++) {
            var4 = param0.charAt(var3);
            if (var4 == 45) {
              if (0 == var3 ||
                var3 == -1 + var2_int) {
                stackIn_20_0 = ChatColorAndFrameSupport.field_b;
                return stackIn_20_0;
              }
            } else {
              if (-1 == MatchingFieldValidator.field_m.indexOf(var4)) {
                stackIn_23_0 = ChatColorAndFrameSupport.field_b;
                return stackIn_23_0;
              }
            }
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_28_0 = var2;
          stackIn_28_1 = new StringBuilder().append("ie.D(");
          if (param0 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void updateLobbyContactInteractions(boolean param0, byte param1, int param2) {
        LobbyContextMenuController var4_ref_dh = null;
        String var5_ref_String = null;
        int var5 = 0;
        int var6 = 0;
        ContactListRow var3 = LobbyRosterAndInterfaceSupport.updateLobbyFriendRoster(param0, param2, -128);
        LobbyContextMenuController var4_ref_dhLifetime1;
        if (var3 != null) {
          LobbyMenuAndLeaderboardState.field_d.addPlayerTableActions(0, false);
          var4_ref_dh = LobbyMenuAndLeaderboardState.field_d;
          var5_ref_String = AchievementNotification.field_m;
          var4_ref_dh.field_b.addContextMenuItem((byte) -12, var5_ref_String, 5);
          var4_ref_dhLifetime1 = LobbyMenuAndLeaderboardState.field_d;
          var5 = TextHotspotBounds.field_m;
          var6 = StartupProgressSupport.field_f;
          var4_ref_dhLifetime1.field_b.layoutContextMenu(true, var5, 0, var6, 0);
        }
        int var4 = 89 / ((param1 + 25) / 46);
        KeyboardInputHandler.updateLobbyIgnoreRoster((byte) 68, param0, param2);
    }

    static {
        field_c = "Email is valid";
        field_a = 0;
    }
}
