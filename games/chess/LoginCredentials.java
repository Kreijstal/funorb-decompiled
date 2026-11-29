/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LoginCredentials {
    static QuickChatParameterType field_c;
    static String field_a;
    static PlatformTask field_b;

    abstract LoginCredentialType getCredentialType(byte param0);

    static int bitwiseXor(int param0, int param1) {
        return param0 ^ param1;
    }

    final static void decreaseMusicVolume(boolean param0) {
        if (param0) {
          return;
        }
        if (AlphaWidgetContainer.field_S > 10) {
          MusicVolumeAndChatState.setMusicVolume(-10 + AlphaWidgetContainer.field_S, (byte) 120);
        } else {
          MusicVolumeAndChatState.setMusicVolume(0, (byte) 96);
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        int var1 = 100 / ((param0 - 19) / 62);
        field_c = null;
        field_a = null;
        field_b = null;
    }

    final static BinaryBitmapFont loadBitmapFontByName(int param0, ResourceArchive param1, String param2, ResourceArchive param3, String param4) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        BinaryBitmapFont stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = param1.getGroupIdByName(param4, param0 ^ param0);
          var6 = param1.getFileIdByName(param2, param0 + 7, var5_int);
          stackIn_1_0 = ChessPieceAndFontSupport.loadBitmapFontById(var6, param3, -122, var5_int, param1);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_4_0 = var5;
          stackIn_4_1 = new StringBuilder().append("dm.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param4 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    abstract void writeCredentials(PacketBuffer param0, byte param1);

    final static void initializeQuickChatResources(BitmapFont param0, ResourceArchive param1, int param2) {
        int var8 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        QuickChatCategoryDefinition var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var9 = 0;
        Throwable var10 = null;
        Throwable var11 = null;
        BitmapFont var12 = null;
        int[] var16 = null;
        var9 = Chess.field_G;
        try {
          var3_int = RichTextWidget.field_V;
          ArchiveLoadingProgress.field_c = new LobbyWidget(0L, (LobbyWidget) null);
          if (param1 == null) {
            var10 = (Throwable) null;
            ClientErrorAndIgnoreListSupport.reportClientError((Throwable) null, (byte) -77, "QC1");
            return;
          }
          param1.field_f = 0;
          param1.field_k = false;
          ChessMatchStatsSubmission.field_u = new QuickChatCategoryCache(var3_int, param1, param1);
          ProxyAuthenticationRequiredException.field_b = new QuickChatPhraseCache(var3_int, param1, param1, new QuickChatCacheSupport());
          var4 = PacketBuffer.findRootQuickChatCategory(param2 - 1529624);
          if (var4 == null) {
            var11 = (Throwable) null;
            ClientErrorAndIgnoreListSupport.reportClientError((Throwable) null, (byte) -77, "QC2");
            return;
          }
          LobbyContextMenuController.setUnknownQuickChatPhrase(121, var4);
          var12 = (BitmapFont) null;
          AwtRasterBuffer.field_g = AccountServiceResult.createStyledLobbyLabel(1513239, 65793, 2245737, 65793, 0, 5138823, (BitmapFont) null, 4020342, 65793, (byte) 116, param2, 8947848, 1127256);
          NamedSpriteAndAccountUiSupport.field_c = AccountServiceResult.createStyledLobbyLabel(0, 0, 0, 0, 16764006, 0, param0, 0, 0, (byte) -95, 0, 0, 0);
          AccountAndContactSupport.field_d = AccountServiceResult.createStyledLobbyLabel(0, 0, 0, 0, 16777215, 0, param0, 0, 0, (byte) -28, 0, 0, 0);
          var5 = SoftwareRasterizer.field_h;
          var6 = SoftwareRasterizer.field_c;
          var16 = SoftwareRasterizer.field_d;
          QuickChatAndLobbyAssets.field_b = new RgbSprite(10, 14);
          QuickChatAndLobbyAssets.field_b.bindAsRenderTarget();
          for (var8 = 2; var8 < 7; var8++) {
            SoftwareRasterizer.drawVerticalLine(var8, var8 + 1, 14 - (var8 << 1), 16777215);
          }
          SoftwareRasterizer.setRasterBuffer(var16, var5, var6);
          PlayerReportPacketSupport.field_c = KeyboardInputHandler.buildQuickChatCategoryMenu((byte) 88, AwtRasterBuffer.field_g, AccountAndContactSupport.field_d, NamedSpriteAndAccountUiSupport.field_c, var4);
          ArchiveLoadingProgress.field_c.field_I = new IntrusiveDeque();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("dm.H(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(')').toString());
        }
    }

    static {
        field_c = new QuickChatParameterType(15, 0, 1, 0);
        field_a = "Fastest";
    }
}
