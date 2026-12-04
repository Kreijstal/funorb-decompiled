/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MultiplayerRankingResponses {
    static String stringState0567;
    static int integerState0819;
    static QuickChatParameterKind mixedSupport106State0012;
    static long longState0051;
    static RawSound rawSoundState0021;
    static String stringState0568;
    static String stringState0569;
    static int integerState0820;
    static int[] integerArrayState0234;

    final static void readMultiplayerRankingResponse(byte byteArgument1) {
        String[][] cachedStringArrayArrayLocal1 = null;
        int[][] cachedIntegerArrayArrayLocal2 = null;
        RuntimeException caughtExceptionLocal3 = null;
        RuntimeException runtimeExceptionLocal4 = null;
        int integerLocal5 = 0;
        MultiplayerRankingTable mixedSupport020Local6 = null;
        int integerLocal7 = 0;
        int integerLocal8 = 0;
        int integerLocal9 = 0;
        String[][] stringArrayArrayLocal10 = null;
        int[][] integerArrayArrayLocal11 = null;
        int integerLocal12 = 0;
        int integerLocal13 = 0;
        int integerLocal14 = 0;
        int integerLocal15 = 0;
        int integerLocal16 = 0;
        int integerLocal17 = 0;
        CipherPacketBuffer cipherPacketBufferLocal18 = null;
        int integerLocal19;
        int integerLocal20;
        int integerLocal21;
        int integerLocal22;
        integerLocal16 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          cipherPacketBufferLocal18 = LabeledWidgetContainer.cipherPacketBufferState0001;
          integerLocal5 = cipherPacketBufferLocal18.readUnsignedByte((byte) -110);
          mixedSupport020Local6 = (MultiplayerRankingTable) (ArrayWidgetContainer.nodeDequeState0022.beginBackward((byte) -54));
          while (mixedSupport020Local6 != null) {
            if (integerLocal5 != mixedSupport020Local6.integerState0115) {
              mixedSupport020Local6 = (MultiplayerRankingTable) (ArrayWidgetContainer.nodeDequeState0022.nextBackward(true));
              continue;
            }
            break;
          }
          if (mixedSupport020Local6 == null) {
            NodeHashTable.closeGameSocket(122);
            return;
          }
          integerLocal7 = cipherPacketBufferLocal18.readUnsignedByte((byte) -125);
          if (integerLocal7 != 0) {
            integerLocal8 = mixedSupport020Local6.integerState0116;
            ResizableModalDialog.stringArrayState0046[0] = AppletSessionCookie.stringState0372;
            for (integerLocal9 = 1; integerLocal7 > integerLocal9; integerLocal9++) {
              ResizableModalDialog.stringArrayState0046[integerLocal9] = cipherPacketBufferLocal18.readNullTerminatedString((byte) -38);
            }
            DebouncedFieldValidator.ensureRankingRowCapacity(2147483647, integerLocal7, integerLocal8);
            for (integerLocal19 = 0; integerLocal19 < integerLocal7; integerLocal19++) {
              BirthDateTextFields.readPackedRankingMetrics(63, cipherPacketBufferLocal18);
              if (integerLocal19 == 0) {
                mixedSupport020Local6.integerState0119 = IntHashTable.integerState0549;
                mixedSupport020Local6.integerState0120 = DialogMessagePane.integerState0144;
                mixedSupport020Local6.integerState0118 = LobbyPlayerRow.integerState0783;
                mixedSupport020Local6.integerState0117 = ReturnedShapeUpdate.integerState0877;
                DisplayModeController.appendPlayerResult(integerLocal19, DialogMessagePane.integerState0144, -1, ReturnedShapeUpdate.integerState0877, LobbyPlayerRow.integerState0783, IntHashTable.integerState0549);
              } else {
                DisplayModeController.appendPlayerResult(integerLocal19, DialogMessagePane.integerState0144, -1, ReturnedShapeUpdate.integerState0877, LobbyPlayerRow.integerState0783, IntHashTable.integerState0549);
              }
            }
            ChatHistoryAndReportState.sortAndLimitRankingRows(integerLocal8, (byte) 6);
            cachedStringArrayArrayLocal1 = new String[2][integerLocal8];
            mixedSupport020Local6.stringArrayArrayState0001 = cachedStringArrayArrayLocal1;
            stringArrayArrayLocal10 = cachedStringArrayArrayLocal1;
            cachedIntegerArrayArrayLocal2 = new int[2][integerLocal8 * 4];
            mixedSupport020Local6.integerArrayArrayState0005 = cachedIntegerArrayArrayLocal2;
            integerArrayArrayLocal11 = cachedIntegerArrayArrayLocal2;
            integerLocal12 = ValidatedTextField.integerState0556;
            integerLocal13 = 0;
            integerLocal14 = 0;
            while (integerLocal12 > integerLocal13) {
              integerLocal15 = LobbyPanelRenderer.integerArrayState0022[integerLocal13];
              stringArrayArrayLocal10[0][integerLocal14] = ResizableModalDialog.stringArrayState0046[integerLocal15];
              integerArrayArrayLocal11[0][integerLocal14 * 4] = ArchiveIndex.integerArrayState0012[integerLocal15];
              integerArrayArrayLocal11[0][1 + integerLocal14 * 4] = AppletSessionCookie.integerArrayState0173[integerLocal15];
              integerArrayArrayLocal11[0][2 + 4 * integerLocal14] = FullscreenNoticeType.integerArrayState0150[integerLocal15];
              integerArrayArrayLocal11[0][3 + integerLocal14 * 4] = ByteStorage.integerArrayState0157[integerLocal15];
              if (LocalIdentityAndFriendsPanel.matchesLocalDisplayName(ResizableModalDialog.stringArrayState0046[integerLocal15], true) &&
                AppletSessionCookie.integerArrayState0173[integerLocal15] + (FullscreenNoticeType.integerArrayState0150[integerLocal15] + ByteStorage.integerArrayState0157[integerLocal15]) == 0) {
                stringArrayArrayLocal10[0][integerLocal14] = null;
                integerLocal14--;
              }
              integerLocal13++;
              integerLocal14++;
            }
            integerLocal20 = 0;
            integerLocal17 = 0;
            integerLocal21 = integerLocal17;
            while (integerLocal12 > integerLocal20) {
              integerLocal22 = LobbyPanelRenderer.integerArrayState0022[integerLocal20 + integerLocal8];
              stringArrayArrayLocal10[1][integerLocal17] = ResizableModalDialog.stringArrayState0046[integerLocal22];
              integerArrayArrayLocal11[1][integerLocal17 * 4] = ArchiveIndex.integerArrayState0012[integerLocal22];
              integerArrayArrayLocal11[1][1 + 4 * integerLocal17] = AppletSessionCookie.integerArrayState0173[integerLocal22];
              integerArrayArrayLocal11[1][4 * integerLocal17 + 2] = FullscreenNoticeType.integerArrayState0150[integerLocal22];
              integerArrayArrayLocal11[1][4 * integerLocal17 + 3] = ByteStorage.integerArrayState0157[integerLocal22];
              if (LocalIdentityAndFriendsPanel.matchesLocalDisplayName(ResizableModalDialog.stringArrayState0046[integerLocal22], true) &&
                FullscreenNoticeType.integerArrayState0150[integerLocal22] + AppletSessionCookie.integerArrayState0173[integerLocal22] + ByteStorage.integerArrayState0157[integerLocal22] == 0) {
                stringArrayArrayLocal10[1][integerLocal17] = null;
                integerLocal17--;
              }
              integerLocal17++;
              integerLocal20++;
            }
          }
          if (byteArgument1 <= 107) {
            MultiplayerRankingResponses.getAccountBadgeType(-19, 9, -103);
          }
          mixedSupport020Local6.booleanState0022 = true;
          mixedSupport020Local6.unlink((byte) 104);
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal23) {
          caughtExceptionLocal3 = caughtParameterLocal23;
          runtimeExceptionLocal4 = caughtExceptionLocal3;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal4), "ul.A(" + byteArgument1 + ')');
        }
    }

    public static void resetStaticState(byte byteArgument1) {
        stringState0569 = null;
        stringState0567 = null;
        stringState0568 = null;
        if (byteArgument1 != -75) {
          integerState0819 = -77;
        }
        mixedSupport106State0012 = null;
        integerArrayState0234 = null;
        rawSoundState0021 = null;
    }

    final static int getAccountBadgeType(int integerArgument1, int integerArgument2, int integerArgument3) {
        if (integerArgument3 != -28705) {
          MultiplayerRankingResponses.sendReturnToLobbyRequest(55, 34);
        }
        if (integerArgument2 < 2) {
          if (5 > integerArgument1) {
            return 0;
          }
          return 1;
        }
        return 2;
    }

    final static void sendReturnToLobbyRequest(int integerArgument1, int integerArgument2) {
        if (integerArgument2 != 4) {
          mixedSupport106State0012 = (QuickChatParameterKind) null;
        }
        CipherPacketBuffer cipherPacketBufferLocal1 = SocketFactory.cipherPacketBufferState0002;
        cipherPacketBufferLocal1.writeCipheredByte(integerArgument1, -4);
        cipherPacketBufferLocal1.writeByte(true, 1);
        cipherPacketBufferLocal1.writeByte(true, 1);
    }

    static {
        stringState0567 = "Challenge Highscores";
        mixedSupport106State0012 = new QuickChatParameterKind(6, 0, 4, 2);
        longState0051 = 20000000L;
        stringState0568 = "Respect";
        stringState0569 = "Clan";
        integerArrayState0234 = new int[5];
        integerState0820 = 3;
    }
}
