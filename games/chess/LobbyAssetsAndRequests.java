/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyAssetsAndRequests {
    static LobbyWidget field_f;
    static LobbyWidget field_d;
    static int field_i;
    static ResourceArchive field_c;
    static LobbyWidget field_h;
    static String field_g;
    static String field_b;
    static int field_e;
    static BitmapFont field_a;

    final static String formatArchiveGroupLoadingProgress(String param0, ResourceArchive param1, int param2, String param3, byte param4) {
        RuntimeException var5 = null;
        String stackIn_2_0 = null;
        String stackIn_6_0 = null;
        String stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param4 > -31) {
            stackIn_2_0 = (String) null;
            return stackIn_2_0;
          }
          if (!param1.ensureIndexLoaded((byte) 121)) {
            stackIn_6_0 = (String) (param3);
            return stackIn_6_0;
          }
          stackIn_8_0 = param0 + " - " + param1.getGroupLoadPercent(param2, -77) + "%";
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("sc.D(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param4).append(')').toString());
        }
    }

    final static String characterToString(char param0, int param1) {
        if (param1 <= 117) {
          LobbyAssetsAndRequests.clearLobbyAssetReferences(28);
          return String.valueOf(param0);
        }
        return String.valueOf(param0);
    }

    public static void clearLobbyAssetReferences(int param0) {
        field_b = null;
        field_c = null;
        field_a = null;
        field_f = null;
        field_g = null;
        field_d = null;
        if (param0 == -26862) {
          field_h = null;
          return;
        }
        LobbyAssetsAndRequests.characterToString('ﾸ', 103);
        field_h = null;
    }

    final static RgbSprite[] createThreeColorFrameSprites(int param0, int param1, int param2, int param3, int param4) {
        RgbSprite dupTemp$0 = null;
        RgbSprite dupTemp$1 = null;
        RgbSprite[] var6 = new RgbSprite[9];
        RgbSprite[] var5 = var6;
        if (param1 >= 120) {
          dupTemp$0 = FixedPointAndSpriteSupport.createSolidSquareSprite(param3, param2, 14727);
          var6[6] = dupTemp$0;
          var5[3] = dupTemp$0;
          var5[2] = dupTemp$0;
          var5[1] = dupTemp$0;
          var5[0] = dupTemp$0;
          dupTemp$1 = FixedPointAndSpriteSupport.createSolidSquareSprite(param3, param0, 14727);
          var6[8] = dupTemp$1;
          var5[7] = dupTemp$1;
          var5[5] = dupTemp$1;
          if (0 != param4) {
            var6[4] = FixedPointAndSpriteSupport.createSolidSquareSprite(64, param4, 14727);
          }
          return var5;
        }
        field_e = -99;
        RgbSprite dupTemp$2 = FixedPointAndSpriteSupport.createSolidSquareSprite(param3, param2, 14727);
        var6[6] = dupTemp$2;
        var5[3] = dupTemp$2;
        var5[2] = dupTemp$2;
        var5[1] = dupTemp$2;
        var5[0] = dupTemp$2;
        RgbSprite dupTemp$3 = FixedPointAndSpriteSupport.createSolidSquareSprite(param3, param0, 14727);
        var6[8] = dupTemp$3;
        var5[7] = dupTemp$3;
        var5[5] = dupTemp$3;
        if (0 != param4) {
          var6[4] = FixedPointAndSpriteSupport.createSolidSquareSprite(64, param4, 14727);
        }
        return var5;
    }

    final static void selectLocalizedLoadingMessages(int param0, boolean param1) {
        SocketArchiveNetworkClient.field_z = ArchiveNetworkClient.field_n[param0];
        ChessBoardState.field_a = StartupArchiveAndPanelStyle.field_c[param0];
        if (param1) {
          return;
        }
        DialogMessagePane.field_T = ArchiveLoadingProgress.field_e[param0];
    }

    final static void resendPendingLobbyRequests(int param0, int param1) {
        int var3 = 0;
        String var4 = null;
        PendingLobbyRequest var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = Chess.field_G;
        try {
          if (param0 >= -112) {
            var4 = (String) null;
            LobbyAssetsAndRequests.formatArchiveGroupLoadingProgress((String) null, (ResourceArchive) null, 101, (String) null, (byte) 55);
          }
          var5 = (PendingLobbyRequest) (ModalDialog.field_R.beginBackward(-18110));
          while (var5 != null) {
            LobbyActionPackets.writePendingLobbyRequest(param1, var5, (byte) 126);
            var5 = (PendingLobbyRequest) (ModalDialog.field_R.nextBackward((byte) -128));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2), "sc.C(" + param0 + ',' + param1 + ')');
        }
    }

    final static AccountServiceResult createAccountErrorResult(String param0, int param1, byte param2) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        AccountServiceResult stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new AccountServiceResult(false);
          var4 = -56 % ((param2 - 42) / 46);
          var3.statusCode = param1;
          var3.message = param0;
          stackIn_1_0 = var3;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_4_0 = var3_ref;
          stackIn_4_1 = new StringBuilder().append("sc.F(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    static {
        field_i = 0;
        field_b = "Enter name of player to delete from list";
        field_g = "Waiting for sound effects";
        field_e = 15;
    }
}
