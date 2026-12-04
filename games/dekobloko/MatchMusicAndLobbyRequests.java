/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MatchMusicAndLobbyRequests {
    static java.applet.Applet appletState0002;
    static String stringState0530;

    final static void queueMatchMusicAtOrder(MusicTrack musicTrackArgument1, int integerArgument2) {
        try {
          AccountCreationResultPanel.midiSynthesizerState0001.scheduleModuleTransition(musicTrackArgument1, integerArgument2, 0, -1);
          PcmPlayerService.musicTrackState0005 = musicTrackArgument1;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "th.B(" + (musicTrackArgument1 != null ? "{...}" : "null") + ',' + integerArgument2 + ')');
        }
    }

    public static void clearStaticReferences(int integerArgument1) {
        stringState0530 = null;
        if (integerArgument1 <= 120) {
          appletState0002 = (java.applet.Applet) null;
          appletState0002 = null;
          return;
        }
        appletState0002 = null;
    }

    final static void updateInGameMenuInput(int integerArgument1, int integerArgument2, boolean booleanArgument3, int integerArgument4, boolean booleanArgument5, boolean booleanArgument6, boolean booleanArgument7, int integerArgument8, int integerArgument9, int integerArgument10, int integerArgument11, byte byteArgument12, int integerArgument13, boolean booleanArgument14) {
        PlayerMenuAndTooltipSupport.stringState0515 = null;
        UiComponent.showPendingLobbyMessage(116);
        booleanArgument14 = BucketBoard.handleInGameDialogInput(integerArgument9, -121, integerArgument2, integerArgument11, booleanArgument14, integerArgument10, integerArgument4);
        StandardContentDialog.updateLobbyPanelLayoutAndInput(booleanArgument6, integerArgument13, integerArgument8, booleanArgument7, booleanArgument14, booleanArgument3, booleanArgument5, -1, integerArgument1, integerArgument11);
        DefaultTextWidgetRenderer.handleSocialListInteractions(integerArgument13, booleanArgument6, true);
        if (byteArgument12 <= 42) {
          stringState0530 = (String) null;
        } else {
          AccountRegistrationPanel.updateBottomChatPanel(integerArgument9, booleanArgument14, 0, integerArgument13);
          return;
        }
        AccountRegistrationPanel.updateBottomChatPanel(integerArgument9, booleanArgument14, 0, integerArgument13);
    }

    final static void sendMatchmakingPreferences(int integerArgument1, boolean booleanArgument2) {
        CipherPacketBuffer cipherPacketBufferLocal1 = SocketFactory.cipherPacketBufferState0002;
        cipherPacketBufferLocal1.writeCipheredByte(integerArgument1, -4);
        cipherPacketBufferLocal1.position = cipherPacketBufferLocal1.position + 1;
        int integerLocal2 = cipherPacketBufferLocal1.position;
        cipherPacketBufferLocal1.writeByte(true, 2);
        cipherPacketBufferLocal1.writeBytes(false, DiscardPromptAndLobbyOptions.byteArrayState0011.length, DiscardPromptAndLobbyOptions.byteArrayState0011, 0);
        cipherPacketBufferLocal1.writeByte(true, AlternateUsernameLoginCredentials.integerState0595);
        cipherPacketBufferLocal1.writeByte(booleanArgument2, ContextualClientException.integerState0340);
        cipherPacketBufferLocal1.writeBytes(false, ClientTextAndPackedDataSupport.byteArrayState0029.length, ClientTextAndPackedDataSupport.byteArrayState0029, 0);
        cipherPacketBufferLocal1.writeLengthByte(cipherPacketBufferLocal1.position - integerLocal2, booleanArgument2);
    }

    static {
        stringState0530 = "Settling Score: ";
    }
}
