/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class SocketFactory {
    int integerState0927;
    static String stringState0611;
    static String stringState0612;
    static String stringState0613;
    static CipherPacketBuffer cipherPacketBufferState0002;
    String stringState0614;
    static String stringState0615;

    final static void clearStaleLobbyInterfaceState(byte byteArgument1) {
        if (StartupLogoAndNoticeState.booleanState0053) {
          LobbyAssetsAndLogoEffects.clearChatOverlays(true);
          VerticalScrollbar.clearLobbyState(74);
          ContactListState.resetContactLists(true);
          StartupLogoAndNoticeState.booleanState0053 = false;
          if (byteArgument1 <= 46) {
            SocketFactory.pollClientDialogSelection(true);
            return;
          }
          return;
        }
        if (byteArgument1 > 46) {
          return;
        }
        SocketFactory.pollClientDialogSelection(true);
    }

    final static RgbSprite[] loadRgbSpriteFramesById(ResourceArchive resourceArchiveArgument1, int integerArgument2, int integerArgument3, int integerArgument4) {
        RuntimeException runtimeExceptionLocal1 = null;
        RgbSprite[] stackRgbSpriteArrayLocal2 = null;
        RuntimeException stackRuntimeExceptionLocal3 = null;
        StringBuilder stackStringBuilderLocal4 = null;
        String stackStringLocal5 = null;
        RuntimeException caughtExceptionLocal6 = null;
        try {
          if (!PopupActionMenu.decodeArchivedSpriteSheet(integerArgument4, resourceArchiveArgument1, integerArgument3, 115)) {
            return null;
          }
          if (integerArgument2 >= -123) {
            SocketFactory.clearStaleLobbyInterfaceState((byte) 55);
          }
          stackRgbSpriteArrayLocal2 = LabeledWidgetContainer.buildDecodedRgbSpriteFrames(false);
          return stackRgbSpriteArrayLocal2;
        } catch (java.lang.RuntimeException caughtParameterLocal7) {
          caughtExceptionLocal6 = caughtParameterLocal7;
          runtimeExceptionLocal1 = caughtExceptionLocal6;
          stackRuntimeExceptionLocal3 = runtimeExceptionLocal1;
          stackStringBuilderLocal4 = new StringBuilder().append("we.D(");
          if (resourceArchiveArgument1 == null) {
            stackStringLocal5 = "null";
          } else {
            stackStringLocal5 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal3), ((StringBuilder) (Object) stackStringBuilderLocal4).append(stackStringLocal5).append(',').append(integerArgument2).append(',').append(integerArgument3).append(',').append(integerArgument4).append(')').toString());
        }
    }

    final java.net.Socket openDirectSocket(int integerArgument1) throws IOException {
        if (integerArgument1 != 2) {
          return (java.net.Socket) null;
        }
        return new java.net.Socket(this.stringState0614, this.integerState0927);
    }

    abstract java.net.Socket openSocket(int integerArgument1) throws IOException;

    public static void clearStaticReferences(byte byteArgument1) {
        stringState0612 = null;
        stringState0613 = null;
        if (byteArgument1 != -37) {
          return;
        }
        cipherPacketBufferState0002 = null;
        stringState0615 = null;
        stringState0611 = null;
    }

    final static int pollClientDialogSelection(boolean booleanArgument1) {
        int integerLocal1 = 0;
        RuntimeException runtimeExceptionLocal2 = null;
        int integerLocal3 = 0;
        int integerLocal4 = 0;
        int stackIntegerLocal5 = 0;
        RuntimeException caughtExceptionLocal6 = null;
        integerLocal4 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          integerLocal1 = booleanArgument1 ? 1 : 0;
          while (DualNodeDeque.pollKeyboardEventWithIntegerArgument(114)) {
            AccountCreationResultPanel.mixedSupport116State0004.handleVerticalNavigation(-38);
            if (!AccountCreationResultPanel.mixedSupport116State0004.isActivationRequested((byte) 114)) {
              continue;
            }
            integerLocal1 = 1;
          }
          AccountCreationResultPanel.mixedSupport116State0004.updatePointerSelection(PointerAndDialogHitTestState.findDialogButtonAt(PointerAndDialogHitTestState.integerState0590, -2141435999, HashNode.integerState0069), -20563, PointerAndDialogHitTestState.findDialogButtonAt(TextLineMetrics.integerState0535, -2141435999, LoginPanel.integerState0276));
          if (AccountCreationResultPanel.mixedSupport116State0004.isActivationRequested((byte) 114)) {
            integerLocal1 = 1;
          }
          integerLocal3 = 0;
          if (integerLocal1 != 0 &&
            AccountCreationResultPanel.mixedSupport116State0004.integerState0754 >= 0) {
            integerLocal3 = AlphaWidgetContainer.integerArrayState0039[AccountCreationResultPanel.mixedSupport116State0004.integerState0754];
            if (integerLocal3 == 2) {
              InteractiveComponent.closeClientMessageDialog(-1209);
            }
          }
          stackIntegerLocal5 = integerLocal3;
          return stackIntegerLocal5;
        } catch (java.lang.RuntimeException caughtParameterLocal7) {
          caughtExceptionLocal6 = caughtParameterLocal7;
          runtimeExceptionLocal2 = caughtExceptionLocal6;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal2), "we.C(" + booleanArgument1 + ')');
        }
    }

    static {
        stringState0613 = "<%0> players want to draw. Hold 'F1' for details.";
        stringState0611 = "achievements to collect";
        stringState0612 = "Rematch!";
        stringState0615 = "EXCLUSIVE";
    }
}
