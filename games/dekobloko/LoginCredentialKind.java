/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginCredentialKind {
    int integerState0261;
    static QuickChatParameterKind mixedSupport106State0003;
    static String stringState0203;
    static SceneWidget sceneWidgetState0041;
    static HighscoreSubmission mixedSupport072State0001;
    static String stringState0204;

    final static void advanceToAccountLoginStage(boolean booleanArgument1) {
        if (StartupScreenshotAndLobbySupport.integerState0269 == 10) {
          Js5ArchiveManager.resetForAccountLoginPrompt(-5);
          StartupScreenshotAndLobbySupport.integerState0269 = 11;
        } else {
          if (!FunOrbClient.allowsClientStartupToContinue((byte) -124)) {
            Js5ArchiveManager.resetForAccountLoginPrompt(-5);
            StartupScreenshotAndLobbySupport.integerState0269 = 11;
          }
        }
        AccountRegistrationPanel.booleanState0185 = true;
        if (!booleanArgument1) {
          return;
        }
        stringState0204 = (String) null;
    }

    LoginCredentialKind(int integerArgument1) {
        this.integerState0261 = integerArgument1;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearStaticReferences(int integerArgument1) {
        stringState0203 = null;
        stringState0204 = null;
        if (integerArgument1 <= 42) {
          return;
        }
        sceneWidgetState0041 = null;
        mixedSupport106State0003 = null;
        mixedSupport072State0001 = null;
    }

    static {
        mixedSupport106State0003 = new QuickChatParameterKind(15, 0, 1, 0);
        stringState0203 = "Macroing or use of bots";
        mixedSupport072State0001 = null;
        stringState0204 = "Public chat is unavailable while setting up a rated game.";
    }
}
