/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ObjectCacheEntry extends DualNode {
    int integerState0858;
    static PacketBuffer packetBufferState0008;
    static RgbSprite[] rgbSpriteArrayState0031;

    public static void clearLoginBufferAndCaptionSprites(byte byteArgument1) {
        packetBufferState0008 = null;
        rgbSpriteArrayState0031 = null;
        if (byteArgument1 != 46) {
          String stringLocal1 = (String) null;
          ObjectCacheEntry.loadCoverageBitmapFontByName((ResourceArchive) null, (ResourceArchive) null, (String) null, (byte) -124, (String) null);
        }
    }

    abstract Object getValue(int integerArgument1);

    abstract boolean isSoftReference(byte byteArgument1);

    ObjectCacheEntry(int integerArgument1) {
        this.integerState0858 = integerArgument1;
    }

    final static CoverageBitmapFont loadCoverageBitmapFontByName(ResourceArchive resourceArchiveArgument1, ResourceArchive resourceArchiveArgument2, String stringArgument3, byte byteArgument4, String stringArgument5) {
        int integerLocal1 = 0;
        RuntimeException runtimeExceptionLocal2 = null;
        int integerLocal3 = 0;
        int integerLocal4 = 0;
        CoverageBitmapFont stackRenderingSupport011Local5 = null;
        RuntimeException stackRuntimeExceptionLocal6 = null;
        StringBuilder stackStringBuilderLocal7 = null;
        String stackStringLocal8 = null;
        StringBuilder stackStringBuilderLocal9 = null;
        String stackStringLocal10 = null;
        StringBuilder stackStringBuilderLocal11 = null;
        String stackStringLocal12 = null;
        StringBuilder stackStringBuilderLocal13 = null;
        String stackStringLocal14 = null;
        RuntimeException caughtExceptionLocal15 = null;
        try {
          integerLocal1 = resourceArchiveArgument2.getGroupIdByName(-1, stringArgument3);
          integerLocal4 = -37 % ((byteArgument4 - 39) / 44);
          integerLocal3 = resourceArchiveArgument2.getFileIdByName(integerLocal1, 13030, stringArgument5);
          stackRenderingSupport011Local5 = BoardArtworkAndLabels.loadCoverageBitmapFontById(resourceArchiveArgument1, integerLocal1, integerLocal3, (byte) -75, resourceArchiveArgument2);
          return stackRenderingSupport011Local5;
        } catch (java.lang.RuntimeException caughtParameterLocal16) {
          caughtExceptionLocal15 = caughtParameterLocal16;
          runtimeExceptionLocal2 = caughtExceptionLocal15;
          stackRuntimeExceptionLocal6 = runtimeExceptionLocal2;
          stackStringBuilderLocal7 = new StringBuilder().append("vi.I(");
          if (resourceArchiveArgument1 == null) {
            stackStringLocal8 = "null";
          } else {
            stackStringLocal8 = "{...}";
          }
          stackStringBuilderLocal9 = ((StringBuilder) (Object) stackStringBuilderLocal7).append(stackStringLocal8).append(',');
          if (resourceArchiveArgument2 == null) {
            stackStringLocal10 = "null";
          } else {
            stackStringLocal10 = "{...}";
          }
          stackStringBuilderLocal11 = ((StringBuilder) (Object) stackStringBuilderLocal9).append(stackStringLocal10).append(',');
          if (stringArgument3 == null) {
            stackStringLocal12 = "null";
          } else {
            stackStringLocal12 = "{...}";
          }
          stackStringBuilderLocal13 = ((StringBuilder) (Object) stackStringBuilderLocal11).append(stackStringLocal12).append(',').append(byteArgument4).append(',');
          if (stringArgument5 == null) {
            stackStringLocal14 = "null";
          } else {
            stackStringLocal14 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal6), ((StringBuilder) (Object) stackStringBuilderLocal13).append(stackStringLocal14).append(')').toString());
        }
    }

    final static int getAccountResponseFlagSize(int integerArgument1) {
        if (integerArgument1 != 1) {
          rgbSpriteArrayState0031 = (RgbSprite[]) null;
          return 1;
        }
        return 1;
    }

    final static boolean pollInboundGamePacket(int[] integerArrayArgument1, int integerArgument2) {
        int integerLocal1 = 0;
        int integerLocal2 = 0;
        RuntimeException stackRuntimeExceptionLocal3 = null;
        StringBuilder stackStringBuilderLocal4 = null;
        String stackStringLocal5 = null;
        RuntimeException caughtExceptionLocal6 = null;
        long longLocal7 = 0L;
        RuntimeException runtimeExceptionLocal8 = null;
        DelayedInboundPacket renderingSupport001Local9 = null;
        int integerLocal10 = 0;
        DelayedInboundPacket renderingSupport001Local11 = null;
        int integerLocal12 = 0;
        integerLocal12 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (SoftwareFramebuffer.mixedSupport132State0012 != StandardContentDialog.mixedSupport132State0009) {
            return false;
          }
          longLocal7 = ClientInputAndArtworkState.correctedCurrentTimeMillis(integerArgument2 + 4);
          if (ClientNoticeAndOverlaySupport.integerState0792 != 0 &&
            CheckboxWidget.integerState0150 < 0) {
            renderingSupport001Local9 = (DelayedInboundPacket) (ChatAndSpriteSupport.nodeDequeState0006.beginBackward((byte) -98));
            if (renderingSupport001Local9 != null &&
              renderingSupport001Local9.longState0004 < longLocal7) {
              renderingSupport001Local9.unlink((byte) 112);
              QuickChatPhraseArchive.integerState0759 = renderingSupport001Local9.byteArrayState0003.length;
              LabeledWidgetContainer.cipherPacketBufferState0001.position = 0;
              for (integerLocal1 = 0; integerLocal1 < QuickChatPhraseArchive.integerState0759; integerLocal1++) {
                LabeledWidgetContainer.cipherPacketBufferState0001.payload[integerLocal1] = renderingSupport001Local9.byteArrayState0003[integerLocal1];
              }
              GuestPlayConfirmationForm.integerState0438 = LobbyAssetsAndLogoEffects.integerState0051;
              LobbyAssetsAndLogoEffects.integerState0051 = ComponentContainer.integerState0378;
              ComponentContainer.integerState0378 = HashNode.integerState0070;
              HashNode.integerState0070 = renderingSupport001Local9.integerState0063;
              return true;
            }
          }
          if (integerArgument2 != 0) {
            ObjectCacheEntry.getAccountResponseFlagSize(-63);
          }
          while (true) {
            if (0 > CheckboxWidget.integerState0150) {
              LabeledWidgetContainer.cipherPacketBufferState0001.position = 0;
              if (!LobbyPacketAndAccountSupport.readAvailablePacketBytes(integerArgument2 + 25973, 1)) {
                return false;
              }
              CheckboxWidget.integerState0150 = LabeledWidgetContainer.cipherPacketBufferState0001.readCipheredByte((byte) 81);
              LabeledWidgetContainer.cipherPacketBufferState0001.position = 0;
              QuickChatPhraseArchive.integerState0759 = integerArrayArgument1[CheckboxWidget.integerState0150];
            }
            if (!MenuEffectsAndRankingRequests.pollInboundPacketPayload((byte) 116)) {
              return false;
            }
            if (ClientNoticeAndOverlaySupport.integerState0792 == 0) {
              GuestPlayConfirmationForm.integerState0438 = LobbyAssetsAndLogoEffects.integerState0051;
              LobbyAssetsAndLogoEffects.integerState0051 = ComponentContainer.integerState0378;
              ComponentContainer.integerState0378 = HashNode.integerState0070;
              HashNode.integerState0070 = CheckboxWidget.integerState0150;
              CheckboxWidget.integerState0150 = -1;
              return true;
            }
            integerLocal10 = ClientNoticeAndOverlaySupport.integerState0792;
            if (0.0 != LoginResponseAndMatchAssets.doubleState0002) {
              integerLocal10 = (int)((double)integerLocal10 + AbstractSprite.randomState0002.nextGaussian() * LoginResponseAndMatchAssets.doubleState0002);
              if (integerLocal10 < 0) {
                integerLocal10 = 0;
              }
            }
            renderingSupport001Local11 = new DelayedInboundPacket(longLocal7 + (long)integerLocal10, CheckboxWidget.integerState0150, new byte[QuickChatPhraseArchive.integerState0759]);
            for (integerLocal2 = 0; QuickChatPhraseArchive.integerState0759 > integerLocal2; integerLocal2++) {
              renderingSupport001Local11.byteArrayState0003[integerLocal2] = LabeledWidgetContainer.cipherPacketBufferState0001.payload[integerLocal2];
            }
            ChatAndSpriteSupport.nodeDequeState0006.addFirst(renderingSupport001Local11, integerArgument2 ^ 2777);
            CheckboxWidget.integerState0150 = -1;
          }
        } catch (java.lang.RuntimeException caughtParameterLocal13) {
          caughtExceptionLocal6 = caughtParameterLocal13;
          runtimeExceptionLocal8 = caughtExceptionLocal6;
          stackRuntimeExceptionLocal3 = runtimeExceptionLocal8;
          stackStringBuilderLocal4 = new StringBuilder().append("vi.L(");
          if (integerArrayArgument1 == null) {
            stackStringLocal5 = "null";
          } else {
            stackStringLocal5 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal3), ((StringBuilder) (Object) stackStringBuilderLocal4).append(stackStringLocal5).append(',').append(integerArgument2).append(')').toString());
        }
    }

    static {
        packetBufferState0008 = new PacketBuffer(256);
    }
}
