/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientNoticeAndOverlaySupport {
    static String stringState0549;
    static String stringState0550;
    static int[] integerArrayState0210;
    static String stringState0551;
    static int integerState0792;
    static String stringState0552;

    final static int findClientNoticeButtonAt(int integerArgument1, byte byteArgument2, int integerArgument3) {
        int integerLocal1 = 0;
        int integerLocal2 = 0;
        int integerLocal3 = 0;
        int integerLocal4 = 0;
        int integerLocal5 = 0;
        int integerLocal6 = 0;
        int stackIntegerLocal7 = 0;
        int stackIntegerLocal8 = 0;
        int stackIntegerLocal9 = 0;
        RuntimeException caughtExceptionLocal10 = null;
        RuntimeException runtimeExceptionLocal11 = null;
        integerLocal6 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          integerLocal1 = 0;
          integerLocal2 = ClientPlatformUtilities.integerState0221;
          while (EditableTextField.stringArrayState0039.length > integerLocal1) {
            integerLocal3 = LocalIdentityAndFriendsPanel.integerArrayState0119[integerLocal1];
            if (integerLocal3 >= 0) {
              integerLocal4 = NodeHashTable.measureNoticeTextWidth(false, EditableTextField.stringArrayState0039[integerLocal1], true);
              integerLocal5 = BufferedSocket.integerState0661 - (integerLocal4 >> 1);
              integerLocal2 = integerLocal2 + BufferedSocket.integerState0665;
              if (InterfaceGeometryAndChatSupport.containsPointInRectangle(17, integerArgument3, integerArgument1, integerLocal4 + (GrowableIntArray.integerState0499 << 1), integerLocal2, (AccountFieldStatusIndicator.integerState0575 << 1) + NineSliceSprite.integerState0100, integerLocal5 - GrowableIntArray.integerState0499)) {
                stackIntegerLocal7 = integerLocal3;
                return stackIntegerLocal7;
              }
              integerLocal2 = integerLocal2 + (BufferedSocket.integerState0665 + ((AccountFieldStatusIndicator.integerState0575 << 1) + NineSliceSprite.integerState0100));
            } else {
              integerLocal2 = integerLocal2 + GameMenuPanel.integerState0362;
            }
            integerLocal1++;
          }
          if (byteArgument2 == -81) {
            stackIntegerLocal9 = -1;
            return stackIntegerLocal9;
          }
          stackIntegerLocal8 = -50;
          return stackIntegerLocal8;
        } catch (java.lang.RuntimeException caughtParameterLocal12) {
          caughtExceptionLocal10 = caughtParameterLocal12;
          runtimeExceptionLocal11 = caughtExceptionLocal10;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal11), "ub.C(" + integerArgument1 + ',' + byteArgument2 + ',' + integerArgument3 + ')');
        }
    }

    final static void drawQuickChatOverlay(byte byteArgument1) {
        if (AchievementsAndQuickChatState.booleanState0087) {
          SoftwareRaster.darkenRectangleHalf(SoftwareRaster.integerState0282, SoftwareRaster.integerState0280, SoftwareRaster.integerState0281 - SoftwareRaster.integerState0282, SoftwareRaster.integerState0283 - SoftwareRaster.integerState0280);
          FrameTimer.sceneWidgetState0055.drawWidgetInFullRaster(1141039778, false);
          if (byteArgument1 != 54) {
            ClientNoticeAndOverlaySupport.findClientNoticeButtonAt(-56, (byte) 45, 35);
            return;
          }
          return;
        }
        if (byteArgument1 == 54) {
          return;
        }
        ClientNoticeAndOverlaySupport.findClientNoticeButtonAt(-56, (byte) 45, 35);
    }

    final static LevelProgressStateRequest requestLevelProgressState(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4) {
        LevelProgressStateRequest mixedSupport113Local1 = new LevelProgressStateRequest();
        if (integerArgument4 > 95) {
          mixedSupport113Local1.integerArrayState0202 = new int[integerArgument1];
          mixedSupport113Local1.integerState0731 = integerArgument3;
          AlphaWidgetContainer.nodeDequeState0008.addFirst(mixedSupport113Local1, 2777);
          ReturnedShapeCache.writeLevelProgressStateRequest(-102, integerArgument2, mixedSupport113Local1);
          return mixedSupport113Local1;
        }
        stringState0549 = (String) null;
        mixedSupport113Local1.integerArrayState0202 = new int[integerArgument1];
        mixedSupport113Local1.integerState0731 = integerArgument3;
        AlphaWidgetContainer.nodeDequeState0008.addFirst(mixedSupport113Local1, 2777);
        ReturnedShapeCache.writeLevelProgressStateRequest(-102, integerArgument2, mixedSupport113Local1);
        return mixedSupport113Local1;
    }

    public static void clearStaticReferences(byte byteArgument1) {
        if (byteArgument1 <= -17) {
          stringState0549 = null;
          stringState0550 = null;
          stringState0552 = null;
          integerArrayState0210 = null;
          stringState0551 = null;
          return;
        }
        stringState0550 = (String) null;
        stringState0549 = null;
        stringState0550 = null;
        stringState0552 = null;
        integerArrayState0210 = null;
        stringState0551 = null;
    }

    static {
        stringState0549 = "IO error - unable to communicate reliably with the data server. Please check any firewall/antivirus/filtering software.";
        stringState0550 = "Player";
        integerArrayState0210 = new int[36];
        integerState0792 = 0;
        stringState0551 = "Ready...";
    }
}
