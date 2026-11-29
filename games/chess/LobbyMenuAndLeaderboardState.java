/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyMenuAndLeaderboardState {
    static AccountNameCheck field_c;
    static String field_a;
    static LobbyContextMenuController field_d;
    static String field_b;

    final static void readLeaderboardResponse(int param0) {
        String[][] dupTemp$0 = null;
        int[][] dupTemp$1 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        LeaderboardQuery var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        String[][] var6 = null;
        int[][] var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        BitPacketBuffer var13 = null;
        int var14 = 0;
        BitPacketBuffer var15 = null;
        int var6_intLifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        var12 = Chess.field_G;
        try {
          var13 = GameConnectionStage.field_h;
          var15 = var13;
          var2 = var15.readUnsignedByte(-125);
          if (param0 < 102) {
            field_d = (LobbyContextMenuController) null;
          }
          var3 = (LeaderboardQuery) (CheckboxWidgetRenderer.field_h.beginBackward(-18110));
          while (var3 != null) {
            if (var2 != var3.field_q) {
              var3 = (LeaderboardQuery) (CheckboxWidgetRenderer.field_h.nextBackward((byte) -102));
              continue;
            }
            break;
          }
          if (var3 == null) {
            ImageProducerRasterBuffer.closeLobbySocket(65280);
            return;
          }
          var4 = var15.readUnsignedByte(-89);
          if (var4 != 0) {
            StartupProgressSupport.field_d[0] = LobbyWidget.field_J;
            var5 = var3.field_u;
            for (var6_int = 1; var6_int < var4; var6_int++) {
              StartupProgressSupport.field_d[var6_int] = var13.readString(0);
            }
            MouseWheelInput.ensureRankingWorkspace(var5, var4, (byte) 127);
            for (var6_intLifetime1 = 0; var4 > var6_intLifetime1; var6_intLifetime1++) {
              StatefulWidgetRenderer.readPackedScoreRow((byte) 20, var15);
              if (var6_intLifetime1 != 0) {
                AlphaWidgetContainer.appendRankingWorkspaceRow(DebouncedFieldValidator.field_b, (byte) 117, DualLinkNode.field_o, var6_intLifetime1, FrameTimer.field_c, LobbyActionAndBoardResources.field_e);
              } else {
                var3.field_r = DualLinkNode.field_o;
                var3.field_k = LobbyActionAndBoardResources.field_e;
                var3.field_p = FrameTimer.field_c;
                var3.field_m = DebouncedFieldValidator.field_b;
                AlphaWidgetContainer.appendRankingWorkspaceRow(DebouncedFieldValidator.field_b, (byte) 117, DualLinkNode.field_o, var6_intLifetime1, FrameTimer.field_c, LobbyActionAndBoardResources.field_e);
              }
            }
            LobbyScrollbar.sortAndLimitRankingRows(var5, -109);
            dupTemp$0 = new String[2][var5];
            var3.field_t = dupTemp$0;
            var6 = dupTemp$0;
            dupTemp$1 = new int[2][var5 * 4];
            var3.field_j = dupTemp$1;
            var7 = dupTemp$1;
            var8 = AccountRequestState.field_b;
            var9 = 0;
            var10 = 0;
            while (var8 > var9) {
              var11 = ProgressMessageDialog.field_Ab[var9];
              var6[0][var10] = StartupProgressSupport.field_d[var11];
              var7[0][var10 * 4] = QuickChatParameterType.field_d[var11];
              var7[0][1 + 4 * var10] = BufferedSocket.field_e[var11];
              var7[0][2 + 4 * var10] = FullscreenAndMenuSupport.field_j[var11];
              var7[0][3 + 4 * var10] = MatchingFieldValidator.field_n[var11];
              if (MusicPatchNode.matchesLocalDisplayName((byte) 13, StartupProgressSupport.field_d[var11]) &&
                FullscreenAndMenuSupport.field_j[var11] + (BufferedSocket.field_e[var11] + MatchingFieldValidator.field_n[var11]) == 0) {
                var6[0][var10] = null;
                var10--;
              }
              var9++;
              var10++;
            }
            var9Lifetime1 = 0;
            var14 = 0;
            var10Lifetime1 = var14;
            while (var9Lifetime1 < var8) {
              var11Lifetime1 = ProgressMessageDialog.field_Ab[var9Lifetime1 + var5];
              var6[1][var14] = StartupProgressSupport.field_d[var11Lifetime1];
              var7[1][4 * var14] = QuickChatParameterType.field_d[var11Lifetime1];
              var7[1][1 + 4 * var14] = BufferedSocket.field_e[var11Lifetime1];
              var7[1][2 + var14 * 4] = FullscreenAndMenuSupport.field_j[var11Lifetime1];
              var7[1][3 + var14 * 4] = MatchingFieldValidator.field_n[var11Lifetime1];
              if (MusicPatchNode.matchesLocalDisplayName((byte) 13, StartupProgressSupport.field_d[var11Lifetime1]) &&
                0 == BufferedSocket.field_e[var11Lifetime1] - (-FullscreenAndMenuSupport.field_j[var11Lifetime1] - MatchingFieldValidator.field_n[var11Lifetime1])) {
                var6[1][var14] = null;
                var14--;
              }
              var14++;
              var9Lifetime1++;
            }
          }
          var3.field_l = true;
          var3.unlink(-2193);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1), "pi.A(" + param0 + ')');
        }
    }

    final static void drawHalfBlendedRgbGradientSpan(int param0, int param1, int param2, int[] param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        int[] var17 = null;
        int[] var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = Chess.field_G;
        try {
          while (true) {
            param5--;
            if (0 > param5) {
              break;
            }
            var17 = param3;
            var10 = var17;
            var11 = param7;
            var12 = param8;
            var13 = param2;
            var14 = param6;
            var15 = var17[var11] >> 1 & 8355711;
            var10[var11] = (ChatContextAndLeaderboardSupport.bitwiseAnd(var14, 33503610) >> 17) + (ChatContextAndLeaderboardSupport.bitwiseAnd(var13, 33423475) >> 9) - (-(ChatContextAndLeaderboardSupport.bitwiseAnd(33423361, var12) >> 1) - var15);
            param8 = param8 + param4;
            param7++;
            param6 = param6 + param0;
            param2 = param2 + param1;
          }
          int var10_int = 48 / ((-44 - param9) / 39);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "pi.C(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_d = null;
        field_a = null;
        int var1 = -39 / ((param0 + 20) / 50);
        field_b = null;
    }

    static {
        field_b = "Invite <%0> to this game";
    }
}
