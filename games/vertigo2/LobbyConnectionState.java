/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyConnectionState {
    static String field_d;
    static String field_e;
    static SecondaryNodeHashTable field_b;
    static String field_a;
    static String[] field_c;

    final static void writePendingConnectionRequest(int param0, PendingConnectionRequest param1, byte param2) {
        int var4 = 0;
        BitPacketBuffer var5 = LobbyRoom.field_Wb;
        var5.writeCipheredByte(param0, 120);
        var5.position = var5.position + 1;
        if (param2 != 81) {
          return;
        }
        try {
          var4 = var5.position;
          var5.writeByte(1, param2 ^ 57);
          if (null != param1.field_p) {
            var5.writeByte(param1.field_p.length, -47);
            var5.writeBytes(0, -10140, param1.field_p, param1.field_p.length);
          } else {
            var5.writeByte(0, param2 ^ 36);
          }
          var5.appendCrc32(var4, -2);
          var5.position = var5.position - 4;
          param1.field_q = var5.readInt(true);
          var5.patchByteLength((byte) 20, var5.position - var4);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "lh.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void clearLobbySessionState(byte param0) {
        DualLinkNode var1 = null;
        int var2 = Vertigo2.field_L ? 1 : 0;
        DualLinkNode var1Lifetime1;
        try {
          ClientException.field_d = null;
          if (param0 != -22) {
            field_a = (String) null;
          }
          LobbyRosterAndAchievementLabels.field_b = 0;
          RoomPlayerListAndSpriteSupport.field_a = 0;
          PlayerListAndMusicLoadingResources.field_a.clear(0);
          DisplayNameSuggestionSupport.field_d.clear(0);
          var1 = SlopeMagnitudeTextureFilter.field_A.first(-125);
          while (var1 != null) {
            var1.unlinkSecondary(-111);
            var1 = SlopeMagnitudeTextureFilter.field_A.next((byte) -60);
          }
          var1Lifetime1 = QuickChatPhraseArchive.field_g.first(param0 ^ 106);
          while (var1Lifetime1 != null) {
            var1Lifetime1.unlinkSecondary(-128);
            var1Lifetime1 = QuickChatPhraseArchive.field_g.next((byte) -60);
          }
          BirthDateValidationStatus.field_d = 0;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "lh.C(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        if (param0 == 41) {
          field_a = null;
          field_e = null;
          field_b = null;
          field_c = null;
          return;
        }
        LobbyConnectionState.clearStaticReferences((byte) 70);
        field_a = null;
        field_e = null;
        field_b = null;
        field_c = null;
    }

    static {
        field_d = "You are RED";
        field_e = "Respect";
        field_a = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled.";
    }
}
