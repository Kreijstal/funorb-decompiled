/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NetworkArchiveRequest extends ArchiveRequest {
    int integerState0582;
    static String stringState0427;
    static String stringState0428;
    static String[] stringArrayState0031;
    static String stringState0429;
    static RgbSprite rgbSpriteState0043;
    PacketBuffer packetBufferState0007;
    byte byteState0003;

    final int getProgressPercent(boolean booleanArgument1) {
        if (booleanArgument1) {
          return -110;
        }
        if (this.packetBufferState0007 == null) {
          return 0;
        }
        return 100 * this.packetBufferState0007.position / (-this.byteState0003 + this.packetBufferState0007.payload.length);
    }

    static long bitwiseXor(long longArgument1, long longArgument2) {
        return longArgument1 ^ longArgument2;
    }

    public static void clearSocialPromptAndArtworkReferences(byte byteArgument1) {
        stringArrayState0031 = null;
        stringState0427 = null;
        stringState0429 = null;
        rgbSpriteState0043 = null;
        stringState0428 = null;
        if (byteArgument1 < 78) {
          NetworkArchiveRequest.getClientDialogContentHeight(-100);
        }
    }

    final byte[] getData(byte byteArgument1) {
        if (this.booleanState0173) {
          throw new RuntimeException();
        }
        if (this.packetBufferState0007.payload.length - this.byteState0003 > this.packetBufferState0007.position) {
          throw new RuntimeException();
        }
        if (byteArgument1 > 65) {
          return this.packetBufferState0007.payload;
        }
        NetworkArchiveRequest.getClientDialogContentHeight(9);
        return this.packetBufferState0007.payload;
    }

    final static int getClientDialogContentHeight(int integerArgument1) {
        int integerLocal1 = -62 % ((integerArgument1 - 81) / 40);
        return QuickChatCategory.integerState0018;
    }

    final static void insertSortedLobbyRoom(LobbyRoomRow sceneWidgetPart013Argument1, byte byteArgument2) {
        LobbyRoomRow sceneWidgetPart013Local1 = null;
        RuntimeException runtimeExceptionLocal2 = null;
        int integerLocal3 = 0;
        int stackIntegerLocal4 = 0;
        RuntimeException stackRuntimeExceptionLocal5 = null;
        StringBuilder stackStringBuilderLocal6 = null;
        String stackStringLocal7 = null;
        RuntimeException caughtExceptionLocal8 = null;
        integerLocal3 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          sceneWidgetPart013Argument1.unlink((byte) 108);
          if (byteArgument2 != -50) {
            return;
          }
          sceneWidgetPart013Local1 = (LobbyRoomRow) (LocalPlayerAndMenuState.nodeDequeState0009.beginBackward((byte) -99));
          while (sceneWidgetPart013Local1 != null) {
            if (sceneWidgetPart013Local1.sortsBeforeRoom(sceneWidgetPart013Argument1, false)) {
              sceneWidgetPart013Local1 = (LobbyRoomRow) (LocalPlayerAndMenuState.nodeDequeState0009.nextBackward(true));
              continue;
            }
            break;
          }
          if (sceneWidgetPart013Local1 == null) {
            LocalPlayerAndMenuState.nodeDequeState0009.addFirst(sceneWidgetPart013Argument1, 2777);
            return;
          }
          stackIntegerLocal4 = 114;
          LoginCredentialPayload.insertNodeBeforeWithIntegerArgument(stackIntegerLocal4, sceneWidgetPart013Argument1, sceneWidgetPart013Local1);
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal9) {
          caughtExceptionLocal8 = caughtParameterLocal9;
          runtimeExceptionLocal2 = caughtExceptionLocal8;
          stackRuntimeExceptionLocal5 = runtimeExceptionLocal2;
          stackStringBuilderLocal6 = new StringBuilder().append("pj.E(");
          if (sceneWidgetPart013Argument1 == null) {
            stackStringLocal7 = "null";
          } else {
            stackStringLocal7 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal5), ((StringBuilder) (Object) stackStringBuilderLocal6).append(stackStringLocal7).append(',').append(byteArgument2).append(')').toString());
        }
    }

    final static void setNoticePanelCenter(int integerArgument1, int integerArgument2, int integerArgument3) {
        MultiplayerRankingResponses.integerState0819 = integerArgument3;
        BufferedSocket.integerState0661 = integerArgument2;
        if (integerArgument1 != 31004) {
          NetworkArchiveRequest.getClientDialogContentHeight(-44);
        }
    }

    NetworkArchiveRequest() {
    }

    static {
        stringState0428 = "This game option is only available to members.";
        stringState0427 = "Add <%0> to ignore list";
        stringArrayState0031 = new String[16];
        stringState0429 = "Enter name of player to add to list";
    }
}
