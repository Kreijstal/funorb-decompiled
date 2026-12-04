/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuEffectsAndRankingRequests {
    static String stringState0176;
    static int[] integerArrayState0047;
    static int integerState0232;
    static ArchiveContainerDecoder mixedSupport057State0003;
    static int integerState0233;
    static SceneWidget sceneWidgetState0029;
    static RawSound rawSoundState0007;
    static SceneWidget sceneWidgetState0030;

    final static void drawMenuRadialParticles(int integerArgument1, int integerArgument2, boolean booleanArgument3, int integerArgument4) {
        int integerLocal1 = 0;
        int integerLocal2 = 0;
        int integerLocal3 = 0;
        int integerLocal4 = 0;
        int integerLocal5 = 0;
        int integerLocal6 = 0;
        int integerLocal7 = 0;
        int integerLocal8 = 0;
        int integerLocal9 = 0;
        int integerLocal10 = 0;
        int integerLocal11 = 0;
        int integerLocal12 = 0;
        int[] integerArrayLocal13 = null;
        int integerLocal14 = 0;
        RuntimeException caughtExceptionLocal15 = null;
        RuntimeException runtimeExceptionLocal16 = null;
        integerLocal14 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (!booleanArgument3) {
            return;
          }
          integerLocal2 = 320;
          integerLocal3 = 490;
          for (integerLocal1 = 0; integerLocal1 < AccountDialogAndChatSupport.integerArrayState0199.length; integerLocal1++) {
            integerLocal4 = AccountDialogAndChatSupport.integerArrayState0199[integerLocal1] >> 8 & 255;
            integerLocal5 = 255 & AccountDialogAndChatSupport.integerArrayState0199[integerLocal1] >> 24;
            integerLocal6 = (2048 * integerLocal4 >> 8) + (LobbyAssetsAndLogoEffects.integerState0053 * (1 + integerLocal5) >> 6);
            integerLocal7 = AccountDialogAndChatSupport.integerArrayState0199[integerLocal1] >> 16 & 255;
            integerLocal8 = 255 & AccountDialogAndChatSupport.integerArrayState0199[integerLocal1];
            integerLocal9 = GameMenuPanel.lookupFixedPointSine(2047, integerLocal6) >> 6;
            integerLocal10 = LocalPlayerAndMenuState.getFixedPointSine(integerLocal6, (byte) -122) >> 6;
            integerLocal11 = GameMenuPanel.lookupFixedPointSine(2047, integerLocal8 + integerLocal6) >> 6;
            integerLocal12 = LocalPlayerAndMenuState.getFixedPointSine(integerLocal6 + integerLocal8, (byte) -122) >> 6;
            integerArrayLocal13 = new int[]{integerLocal2 + integerArgument4, integerArgument1 + integerLocal3, integerLocal9 + integerArgument4, integerArgument1 + integerLocal10, integerArgument4 + integerLocal11, integerLocal12 + integerArgument1};
            if (256 == integerArgument2) {
              PolygonScanlineRasterizer.fillPolygonAlpha(integerArrayLocal13, 16777215, integerLocal7);
            } else {
              PolygonScanlineRasterizer.fillPolygonAlpha(integerArrayLocal13, 16777215, integerLocal7 * 256 >> 9);
            }
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal17) {
          caughtExceptionLocal15 = caughtParameterLocal17;
          runtimeExceptionLocal16 = caughtExceptionLocal15;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal16), "fh.F(" + integerArgument1 + ',' + integerArgument2 + ',' + booleanArgument3 + ',' + integerArgument4 + ')');
        }
    }

    final static void settleLobbyAccountDialogs(byte byteArgument1) {
        LobbyListPane.settleAccountAndProgressDialogs((byte) -115);
        if (byteArgument1 > -122) {
          MenuEffectsAndRankingRequests.processFullscreenDialogInput(-67);
        }
    }

    final static void writeMultiplayerRankingRequest(byte byteArgument1, MultiplayerRankingTable mixedSupport020Argument2, int integerArgument3) {
        CipherPacketBuffer cipherPacketBufferLocal1 = null;
        try {
          cipherPacketBufferLocal1 = SocketFactory.cipherPacketBufferState0002;
          int integerLocal2 = -58 / ((byteArgument1 - 59) / 33);
          cipherPacketBufferLocal1.writeCipheredByte(integerArgument3, -4);
          cipherPacketBufferLocal1.writeByte(true, mixedSupport020Argument2.integerState0115);
          cipherPacketBufferLocal1.writeByte(true, mixedSupport020Argument2.integerState0116);
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "fh.D(" + byteArgument1 + ',' + (mixedSupport020Argument2 != null ? "{...}" : "null") + ',' + integerArgument3 + ')');
        }
    }

    final static boolean pollInboundPacketPayload(byte byteArgument1) {
        int integerLocal1 = 114 % ((byteArgument1 - 70) / 46);
        if (QuickChatPhraseArchive.integerState0759 == -1) {
          if (!LobbyPacketAndAccountSupport.readAvailablePacketBytes(25973, 1)) {
            return false;
          }
          QuickChatPhraseArchive.integerState0759 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -64);
          LabeledWidgetContainer.cipherPacketBufferState0001.position = 0;
        }
        if (QuickChatPhraseArchive.integerState0759 == -2) {
          if (!LobbyPacketAndAccountSupport.readAvailablePacketBytes(25973, 2)) {
            return false;
          }
          QuickChatPhraseArchive.integerState0759 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedShort(3);
          LabeledWidgetContainer.cipherPacketBufferState0001.position = 0;
        }
        return LobbyPacketAndAccountSupport.readAvailablePacketBytes(25973, QuickChatPhraseArchive.integerState0759);
    }

    public static void clearStaticReferences(int integerArgument1) {
        rawSoundState0007 = null;
        sceneWidgetState0030 = null;
        mixedSupport057State0003 = null;
        stringState0176 = null;
        integerArrayState0047 = null;
        if (integerArgument1 != 0) {
          return;
        }
        sceneWidgetState0029 = null;
    }

    final static void processFullscreenDialogInput(int integerArgument1) {
        int integerLocal1 = 0;
        int integerLocal2 = 0;
        RuntimeException caughtExceptionLocal3 = null;
        RuntimeException runtimeExceptionLocal4 = null;
        integerLocal2 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (!AnimatedTileRegion.hasOpenFullscreenDialog(-22802)) {
            if (MultiplayerRankingTable.fullscreenCanvasState0001 != null &&
              MultiplayerRankingTable.fullscreenCanvasState0001.booleanState0156) {
              WidgetStateStyle.exitFullscreen(false);
              SessionAndPrivateChatState.uiComponentPart016State0003.showDialog((byte) -105, new FullscreenStatusDialog(SessionAndPrivateChatState.uiComponentPart016State0003, ReflectionCheckRequest.mixedSupport080State0002));
            }
            return;
          }
          integerLocal1 = -26 % ((integerArgument1 - 37) / 58);
          SessionAndPrivateChatState.uiComponentPart016State0003.processPointerInput(VerticalScrollbar.integerState0343, true, DualNodeDeque.integerState0016, 29166);
          SessionAndPrivateChatState.uiComponentPart016State0003.advanceDialogs(0);
          while (DualNodeDeque.pollKeyboardEventWithIntegerArgument(50)) {
            SessionAndPrivateChatState.uiComponentPart016State0003.processKeyInput(KeyboardEventState.integerState0931, ArchiveRequestManager.characterState0002, (byte) 121);
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal5) {
          caughtExceptionLocal3 = caughtParameterLocal5;
          runtimeExceptionLocal4 = caughtExceptionLocal3;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal4), "fh.E(" + integerArgument1 + ')');
        }
    }

    static {
        stringState0176 = "<%0> WINS!";
        mixedSupport057State0003 = new ArchiveContainerDecoder();
    }
}
