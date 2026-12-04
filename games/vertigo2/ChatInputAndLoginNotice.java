/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatInputAndLoginNotice {
    static String field_a;

    final static void readCampaignProgressReply(byte param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int[] var3 = null;
        int[] var4 = null;
        BitPacketBuffer var5 = null;
        int var6 = 0;
        int var8 = 0;
        int[] var9 = null;
        int[] var10 = null;
        CampaignProgressUpdate var11 = null;
        BitPacketBuffer var12 = null;
        int[] var13 = null;
        SpriteSheetLoader var14 = null;
        SpriteSheetLoader var15 = null;
        int[] var16 = null;
        var8 = Vertigo2.field_L ? 1 : 0;
        try {
          var12 = SoundCache.field_f;
          var2 = var12.readUnsignedByte(-11);
          if (param0 > -108) {
            field_a = (String) null;
          }
          if (var2 == 0) {
            var10 = HighscoreAndChatSupport.allocateEightValueBuffer(8);
            var16 = var10;
            var13 = var16;
            var3 = var13;
            var9 = var10;
            var4 = var9;
            var5 = var12;
            var6 = ((PacketBuffer) ((Object) var5)).readUnsignedByte(-11);
            for (var7 = 0; var6 > var7; var7++) {
              var9[var7] = ((PacketBuffer) ((Object) var5)).readInt(true);
            }
            var14 = (SpriteSheetLoader) (LobbyAndChatMessages.field_h.beginBackward((byte) 100));
            if (var14 == null) {
              TileTextureFilter.closeGameServiceSocket((byte) 88);
              return;
            }
            var14.field_o = true;
            var14.field_n = var3;
            var14.field_p = var16[0];
            var14.unlink(2);
            return;
          }
          if (1 == var2) {
            var11 = (CampaignProgressUpdate) (RasterSpanAndClientResources.field_a.beginBackward((byte) 100));
            if (var11 == null) {
              TileTextureFilter.closeGameServiceSocket((byte) 11);
              return;
            }
            var11.unlink(2);
            return;
          }
          if (var2 != 2) {
            HuffmanCodec.reportClientError((Throwable) null, "A1: " + RotationQuaternion.formatIncomingPacketDiagnostics(117), 0);
            TileTextureFilter.closeGameServiceSocket((byte) 89);
            return;
          }
          var15 = (SpriteSheetLoader) (LobbyAndChatMessages.field_h.beginBackward((byte) 100));
          if (var15 == null) {
            TileTextureFilter.closeGameServiceSocket((byte) 100);
            return;
          }
          var15.field_n = HighscoreAndChatSupport.allocateEightValueBuffer(8);
          var15.field_o = true;
          var15.field_p = var15.field_n[0];
          var15.unlink(2);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1), "p.B(" + param0 + ')');
        }
    }

    final static boolean isAcceptedTextInputCharacter(int param0, char param1) {
        if (param0 == 376) {
          if (param1 >= 32 &&
            126 >= param1) {
            return true;
          }
          if (param1 >= 160 &&
            param1 <= 255) {
            return true;
          }
          if (param1 != 8364 &&
            param1 != 338 &&
            param1 != 8212 &&
            param1 != 339 &&
            376 != param1) {
            return false;
          }
          return true;
        }
        field_a = (String) null;
        if (param1 >= 32) {
          if (126 >= param1) {
            return true;
          }
          if (param1 >= 160 &&
            param1 <= 255) {
            return true;
          }
          if (param1 != 8364 &&
            param1 != 338 &&
            param1 != 8212 &&
            param1 != 339 &&
            376 != param1) {
            return false;
          }
          return true;
        }
        if (param1 < 160) {
          if (param1 != 8364 &&
            param1 != 338 &&
            param1 != 8212 &&
            param1 != 339 &&
            376 != param1) {
            return false;
          }
          return true;
        }
        if (param1 <= 255) {
          return true;
        }
        if (param1 == 8364) {
          return true;
        }
        if (param1 == 338) {
          return true;
        }
        if (param1 == 8212) {
          return true;
        }
        if (param1 == 339) {
          return true;
        }
        if (376 != param1) {
          return false;
        }
        return true;
    }

    final static void showLoginLoadingPanel(int param0) {
        AccountServiceResult.field_e.closeAllDialogs(param0 ^ param0);
        if (null == SelectiveColorScaleTextureFilter.field_F) {
          SelectiveColorScaleTextureFilter.field_F = new ProgressDialog(AccountServiceResult.field_e, SocketArchiveNetworkClient.field_t);
        }
        AccountServiceResult.field_e.showDialog(SelectiveColorScaleTextureFilter.field_F, 0);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          ChatInputAndLoginNotice.clearStaticReferences(36);
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_a = "Please remove <%0> from your ignore list first.";
    }
}
