/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StrongObjectCacheEntry extends ObjectCacheEntry {
    static String stringState0546;
    static long longState0049;
    static SceneWidget sceneWidgetState0125;
    static String stringState0547;
    static int[] integerArrayState0209;
    static String stringState0548;
    private Object objectState0005;

    final static String normalizeBase37DisplayName(CharSequence charSequenceArgument1, boolean booleanArgument2) {
        String stringLocal1 = null;
        RuntimeException runtimeExceptionLocal2 = null;
        String stackStringLocal3 = null;
        String stackStringLocal4 = null;
        RuntimeException stackRuntimeExceptionLocal5 = null;
        StringBuilder stackStringBuilderLocal6 = null;
        String stackStringLocal7 = null;
        RuntimeException caughtExceptionLocal8 = null;
        try {
          stringLocal1 = TextLayout.decodeBase37DisplayName(0, DualNodeDeque.encodeBase37AccountName(117, charSequenceArgument1));
          if (!booleanArgument2) {
            stackStringLocal3 = (String) null;
            return stackStringLocal3;
          }
          if (stringLocal1 == null) {
            stringLocal1 = "";
          }
          stackStringLocal4 = stringLocal1;
          return stackStringLocal4;
        } catch (java.lang.RuntimeException caughtParameterLocal9) {
          caughtExceptionLocal8 = caughtParameterLocal9;
          runtimeExceptionLocal2 = caughtExceptionLocal8;
          stackRuntimeExceptionLocal5 = runtimeExceptionLocal2;
          stackStringBuilderLocal6 = new StringBuilder().append("ua.A(");
          if (charSequenceArgument1 == null) {
            stackStringLocal7 = "null";
          } else {
            stackStringLocal7 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal5), ((StringBuilder) (Object) stackStringBuilderLocal6).append(stackStringLocal7).append(',').append(booleanArgument2).append(')').toString());
        }
    }

    final Object getValue(int integerArgument1) {
        if (integerArgument1 != -1) {
          integerArrayState0209 = (int[]) null;
          return this.objectState0005;
        }
        return this.objectState0005;
    }

    final static void advanceStartupLogoTick(byte byteArgument1) {
        ResourceArchive resourceArchiveLocal1 = null;
        ResourceArchive resourceArchiveLocal2;
        ResourceArchive resourceArchiveLocal3;
        if (StartupLogoAndNoticeState.integerState0250 == 0 - GameAssets.integerState0747) {
          StartupLogoAndNoticeState.integerState0250 = StartupLogoAndNoticeState.integerState0250 + 1;
          if (byteArgument1 == -70) {
            return;
          }
          resourceArchiveLocal1 = (ResourceArchive) null;
          StrongObjectCacheEntry.initializeLobbyChatInterface(-119, (ResourceArchive) null, false, (ResourceArchive) null);
          return;
        }
        if (StartupLogoAndNoticeState.integerState0250 != -GameAssets.integerState0747 + 250) {
          StartupLogoAndNoticeState.integerState0250 = StartupLogoAndNoticeState.integerState0250 + 1;
          if (byteArgument1 == -70) {
            return;
          }
          resourceArchiveLocal2 = (ResourceArchive) null;
          StrongObjectCacheEntry.initializeLobbyChatInterface(-119, (ResourceArchive) null, false, (ResourceArchive) null);
          return;
        }
        StartupLogoAndNoticeState.integerState0250 = StartupLogoAndNoticeState.integerState0250 + 1;
        if (byteArgument1 == -70) {
          return;
        }
        resourceArchiveLocal3 = (ResourceArchive) null;
        StrongObjectCacheEntry.initializeLobbyChatInterface(-119, (ResourceArchive) null, false, (ResourceArchive) null);
    }

    final static void initializeLobbyChatInterface(int integerArgument1, ResourceArchive resourceArchiveArgument2, boolean booleanArgument3, ResourceArchive resourceArchiveArgument4) {
        try {
          MatchingFieldValidator.initializeChatWidgets(ClientPlatformUtilities.sceneWidgetState0028, NameSuggestionsPanel.sceneWidgetState0019, sceneWidgetState0125, NodeDequeCursor.sceneWidgetState0104, HighscorePlayerNameEntry.sceneWidgetState0110, booleanArgument3, QuickChatAndWidgetSupport.sceneWidgetState0146, ProxyAuthenticationRequiredException.sceneWidgetState0017, TextLineMetrics.renderingSupport009State0004, AsyncUrlDownload.sceneWidgetState0094, (byte) 103, ClientNoticeAndTextTables.sceneWidgetPart006State0002);
          AlphaWidgetContainer.rgbSpriteArrayState0010 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "chatfilter");
          HighscorePlayerNameEntry.stringArrayState0044[2] = LobbyGameAndFriendState.stringState0341;
          HighscorePlayerNameEntry.stringArrayState0044[0] = MarkerSliderPainter.stringState0452;
          HighscorePlayerNameEntry.stringArrayState0044[1] = DialWidgetPainter.stringState0033;
          AchievementsAndQuickChatState.initializeQuickChatResources((byte) 116, MatchOptionsAndSpecialTileArt.renderingSupport009State0006, resourceArchiveArgument4);
          int integerLocal1 = 74 / ((-31 - integerArgument1) / 46);
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "ua.D(" + integerArgument1 + ',' + (resourceArchiveArgument2 != null ? "{...}" : "null") + ',' + booleanArgument3 + ',' + (resourceArchiveArgument4 != null ? "{...}" : "null") + ')');
        }
    }

    final static void sleepMillis(long longArgument1, int integerArgument2) {
        if (integerArgument2 > -127) {
          sceneWidgetState0125 = (SceneWidget) null;
          if (longArgument1 <= 0L) {
            return;
          }
          if (0L == longArgument1 % 10L) {
            WhirlpoolHasher.sleepIgnoringInterrupts(-1L + longArgument1, -124);
            WhirlpoolHasher.sleepIgnoringInterrupts(1L, -109);
            return;
          }
          WhirlpoolHasher.sleepIgnoringInterrupts(longArgument1, -111);
          return;
        }
        if (longArgument1 <= 0L) {
          return;
        }
        if (0L == longArgument1 % 10L) {
          WhirlpoolHasher.sleepIgnoringInterrupts(-1L + longArgument1, -124);
          WhirlpoolHasher.sleepIgnoringInterrupts(1L, -109);
          return;
        }
        WhirlpoolHasher.sleepIgnoringInterrupts(longArgument1, -111);
    }

    final static void readLookupAcknowledgement(byte byteArgument1) {
        DisplayNameAndMeshSupport mixedSupport129Local1 = (DisplayNameAndMeshSupport) (RichTextWidget.nodeDequeState0026.beginBackward((byte) -121));
        int integerLocal2 = -11 % ((byteArgument1 - 19) / 35);
        if (mixedSupport129Local1 == null) {
          NodeHashTable.closeGameSocket(66);
          return;
        }
        CipherPacketBuffer cipherPacketBufferLocal3 = LabeledWidgetContainer.cipherPacketBufferState0001;
        cipherPacketBufferLocal3.readInt(7553);
        cipherPacketBufferLocal3.readInt(7553);
        cipherPacketBufferLocal3.readInt(7553);
        cipherPacketBufferLocal3.readInt(7553);
        mixedSupport129Local1.unlink((byte) 124);
    }

    final boolean isSoftReference(byte byteArgument1) {
        if (byteArgument1 != -83) {
          stringState0547 = (String) null;
          return false;
        }
        return false;
    }

    StrongObjectCacheEntry(Object objectArgument1, int integerArgument2) {
        super(integerArgument2);
        try {
          this.objectState0005 = objectArgument1;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "ua.<init>(" + (objectArgument1 != null ? "{...}" : "null") + ',' + integerArgument2 + ')');
        }
    }

    public static void clearStaticReferences(int integerArgument1) {
        if (integerArgument1 == 8) {
          stringState0548 = null;
          sceneWidgetState0125 = null;
          stringState0546 = null;
          stringState0547 = null;
          integerArrayState0209 = null;
          return;
        }
        stringState0547 = (String) null;
        stringState0548 = null;
        sceneWidgetState0125 = null;
        stringState0546 = null;
        stringState0547 = null;
        integerArrayState0209 = null;
    }

    static {
        integerArrayState0209 = new int[8];
        stringState0546 = "WELL DONE!";
        stringState0548 = "Login: ";
        stringState0547 = "Type your password again to make sure it's correct";
    }
}
