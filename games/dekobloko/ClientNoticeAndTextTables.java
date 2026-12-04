/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientNoticeAndTextTables {
    static String stringState0539;
    static VerticalScrollbar sceneWidgetPart006State0002;
    static int[] integerArrayState0208;
    static int integerState0787;
    static String stringState0540;
    static String[] stringArrayState0048;
    static String stringState0541;
    static int integerState0788;

    final static int pollClientNoticeAction(byte byteArgument1) {
        int stackIntegerLocal1 = 0;
        RuntimeException caughtExceptionLocal2 = null;
        int integerLocal3 = 0;
        RuntimeException runtimeExceptionLocal4 = null;
        int integerLocal5 = 0;
        int integerLocal6 = 0;
        long longLocal7 = 0L;
        int integerLocal8 = 0;
        int integerLocal9 = 0;
        integerLocal9 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          integerLocal3 = 0;
          integerLocal5 = 0;
          while (DualNodeDeque.pollKeyboardEventWithIntegerArgument(52)) {
            LocalIdentityAndFriendsPanel.mixedSupport116State0001.handleVerticalNavigation(-111);
            if (LocalIdentityAndFriendsPanel.mixedSupport116State0001.isActivationRequested((byte) 114)) {
              integerLocal3 = 1;
            }
            if (KeyboardEventState.integerState0931 != 13) {
              continue;
            }
            integerLocal5 = 1;
          }
          LocalIdentityAndFriendsPanel.mixedSupport116State0001.updatePointerSelection(ClientNoticeAndOverlaySupport.findClientNoticeButtonAt(HashNode.integerState0069, (byte) -81, PointerAndDialogHitTestState.integerState0590), -20563, ClientNoticeAndOverlaySupport.findClientNoticeButtonAt(LoginPanel.integerState0276, (byte) -81, TextLineMetrics.integerState0535));
          if (LocalIdentityAndFriendsPanel.mixedSupport116State0001.isActivationRequested((byte) 114)) {
            integerLocal3 = 1;
          }
          integerLocal6 = 0;
          if (integerLocal3 != 0 &&
            LocalIdentityAndFriendsPanel.mixedSupport116State0001.integerState0754 >= 0) {
            integerLocal6 = BirthDateValidator.integerArrayState0192[LocalIdentityAndFriendsPanel.mixedSupport116State0001.integerState0754];
            if (2 == integerLocal6 ||
              integerLocal6 == 5) {
              DelayedInboundPacket.resetClientNotice(false);
            }
          } else {
            if (integerLocal5 != 0 &&
              StatefulWidgetPainter.integerState0054 != 2) {
              DelayedInboundPacket.resetClientNotice(false);
            }
          }
          if (byteArgument1 > -88) {
            ClientNoticeAndTextTables.pollClientNoticeAction((byte) 116);
          }
          if (integerLocal6 == 0 &&
            2 == StatefulWidgetPainter.integerState0054) {
            longLocal7 = ClientInputAndArtworkState.correctedCurrentTimeMillis(4) - FramedAccountTextStyle.longState0007;
            integerLocal8 = (int)((10999L - longLocal7) / 1000L);
            if (0 >= integerLocal8) {
              integerLocal6 = 2;
              ModalDialog.showClientNotice(-79, 5, true);
            }
          }
          stackIntegerLocal1 = integerLocal6;
          return stackIntegerLocal1;
        } catch (java.lang.RuntimeException caughtParameterLocal10) {
          caughtExceptionLocal2 = caughtParameterLocal10;
          runtimeExceptionLocal4 = caughtExceptionLocal2;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal4), "tm.B(" + byteArgument1 + ')');
        }
    }

    public static void clearStaticReferences(int integerArgument1) {
        stringState0540 = null;
        sceneWidgetPart006State0002 = null;
        integerArrayState0208 = null;
        stringArrayState0048 = null;
        stringState0541 = null;
        if (integerArgument1 > 87) {
          stringState0539 = null;
          return;
        }
        stringState0541 = (String) null;
        stringState0539 = null;
    }

    final static void initializeStageAndMembershipLabels(byte byteArgument1) {
        RegistrationAgreementPane.stringArrayState0021[4] = NanoFrameTimer.stringState0128;
        RegistrationAgreementPane.stringArrayState0021[7] = AccountFieldStatusIndicator.stringState0401;
        RegistrationAgreementPane.stringArrayState0021[1] = ResizableModalDialog.stringState0520;
        RegistrationAgreementPane.stringArrayState0021[2] = SessionAndPrivateChatState.stringState0545;
        RegistrationAgreementPane.stringArrayState0021[3] = ReflectionCheckRequest.stringState0317;
        RegistrationAgreementPane.stringArrayState0021[6] = MatchSeedAndInterfaceState.stringState0321;
        if (byteArgument1 <= -30) {
          RegistrationAgreementPane.stringArrayState0021[5] = RichTextLayout.stringState0135;
          RegistrationAgreementPane.stringArrayState0021[0] = MenuTransitionTimer.stringState0588;
          QuickChatCategory.stringArrayState0001[QuickChatCategory.stringArrayState0001.length - 2] = AccountValidationRequest.stringState0522;
          QuickChatCategory.stringArrayState0001[-1 + QuickChatCategory.stringArrayState0001.length] = StandardContentDialog.stringState0426;
          return;
        }
    }

    static {
        stringState0540 = "You have not yet unlocked this option for use.";
        integerState0787 = 0;
        stringState0539 = "Waiting for music";
        stringArrayState0048 = new String[]{"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        stringState0541 = "Create your own free Jagex account";
    }
}
