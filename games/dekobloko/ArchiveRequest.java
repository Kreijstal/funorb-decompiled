/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveRequest extends DualNode {
    static String[] stringArrayState0041;
    boolean booleanState0172;
    static int integerState0746;
    static int[] integerArrayState0205;
    static long[] longArrayState0009;
    volatile boolean booleanState0173;
    boolean booleanState0174;

    abstract byte[] getData(byte byteArgument1);

    final static String updateChatRecipientAndHeader(int integerArgument1) {
        String stackStringLocal1 = null;
        Object stackObjectLocal2 = null;
        RuntimeException caughtExceptionLocal3 = null;
        Object objectLocal4 = null;
        Object objectLocal5 = null;
        String stringLocal6 = null;
        int integerLocal7 = 0;
        String stringLocal8 = null;
        String stringLocal9 = null;
        int integerLocal10 = 0;
        int integerLocal11 = 0;
        String stringLocal12 = null;
        int integerLocal13 = 0;
        int integerLocal14 = 0;
        String stringLocal15;
        integerLocal14 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          objectLocal4 = null;
          objectLocal5 = null;
          if (TextHotspotBounds.integerState0585 == 0 &&
            ValidationStatusIcon.sceneWidgetPart013State0002 != null) {
            objectLocal5 = LoginCredentialKind.stringState0204;
          }
          if (2 == TextHotspotBounds.integerState0585 &&
            !ChatMessage.canQuickChatToSelectedPrivateRecipient((byte) -53)) {
            if (!WhirlpoolHasher.isFriendByName(TextLayout.stringState0081, 3)) {
              objectLocal5 = NodeHashTableIterator.substituteIndexedPlaceholders(96, DraggableWidgetContainer.stringState0496, new String[]{ChatAndAccountState.stringState0149});
              if (integerLocal14 != 0) {
                objectLocal5 = NodeHashTableIterator.substituteIndexedPlaceholders(87, DisplayMode.stringState0105, new String[]{ChatAndAccountState.stringState0149});
              }
            } else {
              objectLocal5 = NodeHashTableIterator.substituteIndexedPlaceholders(87, DisplayMode.stringState0105, new String[]{ChatAndAccountState.stringState0149});
            }
            if (AchievementsAndQuickChatState.booleanState0087) {
              ContentTransitionDialog.addLocalChatMessage((String) null, (String) null, (String) (objectLocal5), (byte) 125, 2, 0);
              ProgressDialog.closeQuickChatOverlay(13);
            }
          }
          if (null == objectLocal5 &&
            !ProxySocketFactory.booleanState0169 &&
            AccountRegistrationPanel.sceneWidgetState0116 == null) {
            objectLocal5 = ModalDialog.stringState0059;
          }
          if (null != objectLocal5) {
            MultiplayerRankingTable.setChatHeaderText((String) null, 0, RememberedLoginMethod.integerState0332, (String) (objectLocal5), -24503);
          } else {
            stringLocal6 = AppletSessionCookie.stringState0372;
            stringLocal6 = MarkerSliderWidget.prependAccountBadge(107, stringLocal6);
            stringLocal8 = "";
            stringLocal9 = "|";
            integerLocal10 = TextHotspotBounds.integerState0585;
            integerLocal11 = 0;
            if (integerLocal10 == 2) {
              stringLocal8 = NodeHashTableIterator.substituteIndexedPlaceholders(81, ArchiveHandshakeAndRasterSupport.stringState0388, new String[]{ChatAndAccountState.stringState0149});
              stringLocal12 = NodeHashTableIterator.substituteIndexedPlaceholders(125, CacheWorkQueue.stringState0266, new String[]{stringLocal6});
              integerLocal11 = -485 + ContextualClientException.sceneWidgetState0057.integerState0896 + AccountCreationResultPanel.sceneWidgetState0150.integerState0896 - (-LevelProgressUpdate.bitmapFontState0013.stringWidth(stringLocal12) + LevelProgressUpdate.bitmapFontState0013.stringWidth(stringLocal8));
              if (0 > integerLocal11) {
                integerLocal11 = 0;
              }
            }
            if (integerLocal10 != 2 ||
              integerLocal14 != 0) {
              if (0 == integerLocal10) {
                if (AccountValidationResult.sceneWidgetPart013State0001 == null &&
                  EmailFormatValidator.booleanState0077) {
                  stringLocal8 = "[" + LobbyOptionAndOverlaySupport.stringState0554 + "] ";
                }
                if (null != AccountValidationResult.sceneWidgetPart013State0001) {
                  boolean sharedTailLocal16 = (!(KeyboardEventState.booleanState0224) ||
                    null == GameMenuAndAccountSupport.stringState0158);
                  if (!sharedTailLocal16) {
                    stringLocal8 = "[" + GameMenuAndAccountSupport.stringState0158 + "] ";
                    sharedTailLocal16 = (integerLocal14 != 0);
                  }
                  if (sharedTailLocal16) {
                    stringLocal8 = "[" + NodeHashTableIterator.substituteIndexedPlaceholders(115, BoundedRandomAccessFile.stringState0232, new String[]{AccountValidationResult.sceneWidgetPart013State0001.stringState0585}) + "] ";
                  }
                  integerLocal10 = 1;
                }
              }
              if (PcmPlayerService.hasSceneWidgetState(false)) {
                stackStringLocal1 = ": ";
              } else {
                stackStringLocal1 = "<img=3>: ";
              }
              stringLocal15 = stackStringLocal1;
              stringLocal8 = stringLocal8 + stringLocal6 + stringLocal15;
              if (!RasterStateSnapshot.booleanState0221) {
                if (PacketBuffer.booleanState0228) {
                  stringLocal9 = "";
                  stringLocal8 = "<col=999999>" + stringLocal8 + ChatAndSpriteSupport.stringState0092 + "</col>";
                  if (integerLocal14 != 0) {
                    stringLocal9 = "";
                    stringLocal8 = "<col=999999>" + stringLocal8 + VertexMesh.stringState0591 + "</col>";
                  }
                }
              } else {
                stringLocal9 = "";
                stringLocal8 = "<col=999999>" + stringLocal8 + VertexMesh.stringState0591 + "</col>";
              }
              integerLocal13 = LevelProgressUpdate.bitmapFontState0013.stringWidth(stringLocal8);
              if (!PcmPlayerService.hasSceneWidgetState(false)) {
                if (AccountCreationResultPanel.sceneWidgetState0150.booleanState0218 &&
                  (HashNode.integerState0069 - AccountCreationResultPanel.sceneWidgetState0150.integerState0892) < integerLocal13) {
                  if (RasterStateSnapshot.booleanState0221) {
                    objectLocal4 = "Broken!";
                  } else {
                    objectLocal4 = ChatAndSpriteSupport.stringState0092;
                  }
                }
                if (AccountCreationResultPanel.sceneWidgetState0150.integerState0891 != 0 &&
                  integerLocal13 > AccountCreationResultPanel.sceneWidgetState0150.integerState0897 &&
                  !RasterStateSnapshot.booleanState0221) {
                  AppletPageNavigation.openDefaultQuickChatMenu(-1045);
                }
              }
            }
            MultiplayerRankingTable.setChatHeaderText(stringLocal9, integerLocal11, ConfirmedEmailAvailabilityValidator.integerArrayState0207[integerLocal10], stringLocal8 + BitmapFont.escapeMarkup(DialogMessagePane.stringBuilderState0001.toString()), -24503);
            if (!LoginCredentials.booleanState0085) {
              ContextualClientException.sceneWidgetState0057.booleanState0218 = false;
            }
            if (ContextualClientException.sceneWidgetState0057.booleanState0218) {
              objectLocal4 = NodeHashTableIterator.substituteIndexedPlaceholders(126, MenuTransitionTimer.stringState0590, new String[]{stringLocal6, ChatAndAccountState.stringState0149});
            }
          }
          integerLocal7 = 125 % ((30 - integerArgument1) / 41);
          stackObjectLocal2 = objectLocal4;
          return (String) (stackObjectLocal2);
        } catch (java.lang.RuntimeException caughtParameterLocal17) {
          caughtExceptionLocal3 = caughtParameterLocal17;
          objectLocal4 = caughtExceptionLocal3;
          throw ClientException.wrapClientException((Throwable) (objectLocal4), "sf.C(" + integerArgument1 + ')');
        }
    }

    abstract int getProgressPercent(boolean booleanArgument1);

    public static void clearInputAndSocialMessageReferences(byte byteArgument1) {
        RuntimeException caughtExceptionLocal1 = null;
        RuntimeException runtimeExceptionLocal2 = null;
        try {
          longArrayState0009 = null;
          stringArrayState0041 = null;
          if (byteArgument1 > -123) {
            integerState0746 = -69;
          }
          integerArrayState0205 = null;
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal3) {
          caughtExceptionLocal1 = caughtParameterLocal3;
          runtimeExceptionLocal2 = caughtExceptionLocal1;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal2), "sf.A(" + byteArgument1 + ')');
        }
    }

    ArchiveRequest() {
        this.booleanState0173 = true;
    }

    static {
        integerArrayState0205 = new int[8192];
        longArrayState0009 = new long[32];
        integerState0746 = 0;
        stringArrayState0041 = new String[]{"All scores", "My scores", "Best each"};
    }
}
