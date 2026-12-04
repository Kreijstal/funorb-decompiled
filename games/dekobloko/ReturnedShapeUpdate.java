/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReturnedShapeUpdate extends HashNode {
    static String stringState0596;
    int integerState0876;
    static String stringState0597;
    static int integerState0877;
    int integerState0878;
    int integerState0879;
    static int integerState0880;
    int integerState0881;
    int integerState0882;
    static ValidationStatus validationStatusState0005;
    static int integerState0883;
    ReturnedShape returnedShapeState0001;

    final static boolean openQuickChatShortcuts(int[] integerArrayArgument1, long longArgument2, String stringArgument3, int integerArgument4, int integerArgument5) {
        int integerLocal1 = 0;
        RuntimeException runtimeExceptionLocal2 = null;
        QuickChatMenu sceneWidgetPart005Local3 = null;
        CharSequence charSequenceLocal4 = null;
        RuntimeException stackRuntimeExceptionLocal5 = null;
        StringBuilder stackStringBuilderLocal6 = null;
        String stackStringLocal7 = null;
        StringBuilder stackStringBuilderLocal8 = null;
        String stackStringLocal9 = null;
        RuntimeException caughtExceptionLocal10 = null;
        try {
          if (!AccountRequestAndQuickChatSupport.canOpenQuickChatShortcuts(integerArgument5, 2, longArgument2, stringArgument3, integerArrayArgument1)) {
            return false;
          }
          if (integerArgument5 == 1) {
            integerArgument5 = 0;
          }
          ChatAndAccountState.stringState0149 = stringArgument3;
          TextHotspotBounds.integerState0585 = integerArgument5;
          integerLocal1 = -49 / ((-60 - integerArgument4) / 43);
          charSequenceLocal4 = (CharSequence) ((Object) stringArgument3);
          TextLayout.stringState0081 = ComponentContainer.normalizeAccountName(charSequenceLocal4, (byte) 2);
          LoginCredentialPayload.longState0017 = longArgument2;
          sceneWidgetPart005Local3 = QuickChatAndWidgetSupport.buildQuickChatPhraseMenu(integerArrayArgument1, ArchiveIndex.sceneWidgetState0001, (byte) -127, ClientNoticeAndMenuFrameState.sceneWidgetState0031, NodeDequeCursor.sceneWidgetState0103);
          DualNode.showQuickChatMenu((byte) 120, sceneWidgetPart005Local3);
          return true;
        } catch (java.lang.RuntimeException caughtParameterLocal11) {
          caughtExceptionLocal10 = caughtParameterLocal11;
          runtimeExceptionLocal2 = caughtExceptionLocal10;
          stackRuntimeExceptionLocal5 = runtimeExceptionLocal2;
          stackStringBuilderLocal6 = new StringBuilder().append("vm.D(");
          if (integerArrayArgument1 == null) {
            stackStringLocal7 = "null";
          } else {
            stackStringLocal7 = "{...}";
          }
          stackStringBuilderLocal8 = ((StringBuilder) (Object) stackStringBuilderLocal6).append(stackStringLocal7).append(',').append(longArgument2).append(',');
          if (stringArgument3 == null) {
            stackStringLocal9 = "null";
          } else {
            stackStringLocal9 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal5), ((StringBuilder) (Object) stackStringBuilderLocal8).append(stackStringLocal9).append(',').append(integerArgument4).append(',').append(integerArgument5).append(')').toString());
        }
    }

    final static void checkDialogThemeMetricsGuard(NineSliceSprite mixedSupport015Argument1, int integerArgument2, int integerArgument3, int integerArgument4) {
        try {
          if (integerArgument4 != -11) {
            integerState0877 = -57;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "vm.E(" + (mixedSupport015Argument1 != null ? "{...}" : "null") + ',' + integerArgument2 + ',' + integerArgument3 + ',' + integerArgument4 + ')');
        }
    }

    final static boolean handleChatKeyboardInput(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4) {
        int integerLocal1;
        int integerLocal2;
        int stackIntegerLocal3 = 0;
        int stackIntegerLocal4 = 0;
        integerLocal1 = 104 % ((3 - integerArgument1) / 61);
        if (GameTextResources.sceneWidgetPart001State0001 == null) {
          if (!LoginCredentials.booleanState0085) {
            if (!AchievementsAndQuickChatState.booleanState0087 &&
              KeyboardEventState.integerState0931 != 9 &&
              KeyboardEventState.integerState0931 != 10 &&
              KeyboardEventState.integerState0931 != 11) {
              if (KeyboardEventState.integerState0931 == 80 &&
                FullscreenCanvas.canEnterFreeTextChat(2)) {
                LoginCredentials.booleanState0085 = true;
                return true;
              }
              return false;
            }
            return ConfirmedEmailAvailabilityValidator.handleQuickChatMenuKey(integerArgument2, 102, integerArgument4);
          }
          if (!FullscreenCanvas.canEnterFreeTextChat(2)) {
            return false;
          }
          stackIntegerLocal4 = (!VerticalScrollPane.handleFreeTextChatKey(integerArgument3, 1, integerArgument4)) ? 0 : 1;
          integerLocal2 = stackIntegerLocal4;
          if (KeyboardEventState.integerState0931 == 80 ||
            KeyboardEventState.integerState0931 == 84) {
            LoginCredentials.booleanState0085 = false;
            integerLocal2 = 1;
          }
        } else {
          if (13 == KeyboardEventState.integerState0931) {
            GameTextResources.sceneWidgetPart001State0001 = null;
            return true;
          }
          if (!LoginCredentials.booleanState0085) {
            if (AchievementsAndQuickChatState.booleanState0087) {
              return ConfirmedEmailAvailabilityValidator.handleQuickChatMenuKey(integerArgument2, 102, integerArgument4);
            }
            if (KeyboardEventState.integerState0931 == 9) {
              return ConfirmedEmailAvailabilityValidator.handleQuickChatMenuKey(integerArgument2, 102, integerArgument4);
            }
            if (KeyboardEventState.integerState0931 != 10 &&
              KeyboardEventState.integerState0931 != 11) {
              if (KeyboardEventState.integerState0931 == 80 &&
                FullscreenCanvas.canEnterFreeTextChat(2)) {
                LoginCredentials.booleanState0085 = true;
                return true;
              }
              return false;
            }
            return ConfirmedEmailAvailabilityValidator.handleQuickChatMenuKey(integerArgument2, 102, integerArgument4);
          }
          if (!FullscreenCanvas.canEnterFreeTextChat(2)) {
            return false;
          }
          stackIntegerLocal3 = (!VerticalScrollPane.handleFreeTextChatKey(integerArgument3, 1, integerArgument4)) ? 0 : 1;
          integerLocal2 = stackIntegerLocal3;
          if (KeyboardEventState.integerState0931 == 80) {
            LoginCredentials.booleanState0085 = false;
            integerLocal2 = 1;
          } else {
            if (KeyboardEventState.integerState0931 == 84) {
              LoginCredentials.booleanState0085 = false;
              integerLocal2 = 1;
            }
          }
        }
        if (13 == KeyboardEventState.integerState0931) {
          BufferedSocket.resetChatComposition((byte) 94);
          LoginCredentials.booleanState0085 = false;
          integerLocal2 = 1;
        }
        return integerLocal2 != 0;
    }

    public static void resetStaticState(int integerArgument1) {
        validationStatusState0005 = null;
        stringState0596 = null;
        if (integerArgument1 < 120) {
          integerState0883 = -61;
          stringState0597 = null;
          return;
        }
        stringState0597 = null;
    }

    final static void attachQuickChatSubmenu(int integerArgument1, QuickChatMenu sceneWidgetPart005Argument2) {
        try {
          FrameTimer.sceneWidgetState0055.addChild(sceneWidgetPart005Argument2, -16834);
          int integerLocal1 = 14 / ((55 - integerArgument1) / 49);
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "vm.B(" + integerArgument1 + ',' + (sceneWidgetPart005Argument2 != null ? "{...}" : "null") + ')');
        }
    }

    final static String getPendingBrowserPage(int integerArgument1) {
        if (integerArgument1 != -30185) {
          integerState0877 = 3;
          return ChatMessage.stringState0242;
        }
        return ChatMessage.stringState0242;
    }

    ReturnedShapeUpdate() {
    }

    static {
        stringState0597 = "Name";
        stringState0596 = "Withdraw invitation to <%0> to join this game";
        validationStatusState0005 = new ValidationStatus();
    }
}
