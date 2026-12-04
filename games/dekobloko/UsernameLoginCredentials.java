/*
 * Decompiled by CFR-JS 0.4.0.
 */
class UsernameLoginCredentials extends LoginCredentialPayload {
    static String stringState0624;
    static String stringState0625;
    static String stringState0626;
    static String stringState0627;
    static ResourceArchive resourceArchiveState0027;
    private String stringState0628;
    static boolean booleanState0227;
    private long longState0055;
    static String stringState0629;
    static RgbSprite rgbSpriteState0075;
    static String stringState0630;

    final static void insertSortedLobbyPlayer(byte byteArgument1, LobbyPlayerRow sceneWidgetPart012Argument2) {
        LobbyPlayerRow sceneWidgetPart012Local1 = null;
        RuntimeException runtimeExceptionLocal2 = null;
        int integerLocal3 = 0;
        RuntimeException stackRuntimeExceptionLocal4 = null;
        StringBuilder stackStringBuilderLocal5 = null;
        String stackStringLocal6 = null;
        RuntimeException caughtExceptionLocal7 = null;
        integerLocal3 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          sceneWidgetPart012Argument2.unlink((byte) 111);
          sceneWidgetPart012Local1 = (LobbyPlayerRow) (ArchiveContainerDecoder.nodeDequeState0010.beginBackward((byte) -61));
          while (sceneWidgetPart012Local1 != null) {
            if (sceneWidgetPart012Local1.comesBeforeLobbyPlayer(-985, sceneWidgetPart012Argument2)) {
              sceneWidgetPart012Local1 = (LobbyPlayerRow) (ArchiveContainerDecoder.nodeDequeState0010.nextBackward(true));
              continue;
            }
            break;
          }
          if (byteArgument1 <= 3) {
            UsernameLoginCredentials.clearStartupArchiveAndLobbyAssets(31);
          }
          if (sceneWidgetPart012Local1 != null) {
            LoginCredentialPayload.insertNodeBeforeWithIntegerArgument(114, sceneWidgetPart012Argument2, sceneWidgetPart012Local1);
            return;
          }
          ArchiveContainerDecoder.nodeDequeState0010.addFirst(sceneWidgetPart012Argument2, 2777);
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal8) {
          caughtExceptionLocal7 = caughtParameterLocal8;
          runtimeExceptionLocal2 = caughtExceptionLocal7;
          stackRuntimeExceptionLocal4 = runtimeExceptionLocal2;
          stackStringBuilderLocal5 = new StringBuilder().append("wk.H(").append(byteArgument1).append(',');
          if (sceneWidgetPart012Argument2 == null) {
            stackStringLocal6 = "null";
          } else {
            stackStringLocal6 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal4), ((StringBuilder) (Object) stackStringBuilderLocal5).append(stackStringLocal6).append(')').toString());
        }
    }

    final static int getDialogContentWidth(int integerArgument1) {
        if (integerArgument1 != 3) {
          stringState0624 = (String) null;
          return -ArchiveIndex.integerState0021 + TileSpriteAssets.integerState0219;
        }
        return -ArchiveIndex.integerState0021 + TileSpriteAssets.integerState0219;
    }

    LoginCredentialKind getLoginCredentialKind(int integerArgument1) {
        if (integerArgument1 != 18) {
          LevelProgressUpdate mixedSupport038Local1 = (LevelProgressUpdate) null;
          UsernameLoginCredentials.queueLevelProgressUpdate(124, -86, (LevelProgressUpdate) null);
          return MusicTrack.mixedSupport048State0003;
        }
        return MusicTrack.mixedSupport048State0003;
    }

    final static void queueLevelProgressUpdate(int integerArgument1, int integerArgument2, LevelProgressUpdate mixedSupport038Argument3) {
        try {
          if (integerArgument1 != 3) {
            booleanState0227 = false;
          }
          AccountValidationResult.nodeDequeState0003.addFirst(mixedSupport038Argument3, 2777);
          LobbyGameAndFriendState.writeLevelProgressUpdate(true, mixedSupport038Argument3, integerArgument2);
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "wk.M(" + integerArgument1 + ',' + integerArgument2 + ',' + (mixedSupport038Argument3 != null ? "{...}" : "null") + ')');
        }
    }

    final static void drawSelectedGuidePage(int integerArgument1, int integerArgument2, int integerArgument3) {
        int integerLocal1;
        int integerLocal2;
        int integerLocal3;
        integerLocal3 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        integerLocal1 = -84 / ((integerArgument1 - 5) / 54);
        integerLocal2 = integerArgument2;
        if (0 == integerLocal2) {
          AccountTextUtilities.drawBasicsAndControlsGuidePage(integerArgument3, true);
          return;
        }
        if (integerLocal2 == 1) {
          LocalPlayerAndMenuState.drawTwistAndSpecialTileGuide(integerArgument3, false);
          return;
        }
        if (integerLocal2 == 2) {
          ModalDialog.drawSpecialItemsGuidePage(integerArgument3, 12618);
          return;
        }
        if (3 != integerLocal2) {
          return;
        }
        CipherPacketBuffer.drawSpecialTileGuide(integerArgument3, -2093);
    }

    final void writeLoginCredentials(PacketBuffer packetBufferArgument1, byte byteArgument2) {
        packetBufferArgument1.writeLong(this.longState0055, (byte) 0);
        if (byteArgument2 < 34) {
          return;
        }
        try {
          packetBufferArgument1.writeBase38String(this.stringState0628, true);
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "wk.D(" + (packetBufferArgument1 != null ? "{...}" : "null") + ',' + byteArgument2 + ')');
        }
    }

    public static void clearStartupArchiveAndLobbyAssets(int integerArgument1) {
        stringState0630 = null;
        stringState0627 = null;
        if (integerArgument1 == 7751) {
          resourceArchiveState0027 = null;
          stringState0629 = null;
          stringState0626 = null;
          stringState0624 = null;
          rgbSpriteState0075 = null;
          stringState0625 = null;
          return;
        }
        LevelProgressUpdate mixedSupport038Local1 = (LevelProgressUpdate) null;
        UsernameLoginCredentials.queueLevelProgressUpdate(12, -125, (LevelProgressUpdate) null);
        resourceArchiveState0027 = null;
        stringState0629 = null;
        stringState0626 = null;
        stringState0624 = null;
        rgbSpriteState0075 = null;
        stringState0625 = null;
    }

    UsernameLoginCredentials(long longArgument1, String stringArgument2) {
        try {
          this.longState0055 = longArgument1;
          this.stringState0628 = stringArgument2;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "wk.<init>(" + longArgument1 + ',' + (stringArgument2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        stringState0627 = "<%0> has entered a game.";
        stringState0625 = "Send private message";
        stringState0630 = "Remove name";
        stringState0624 = "Offensive account name";
        stringState0626 = "Searching for an opponent";
        stringState0629 = "Message lobby";
    }
}
