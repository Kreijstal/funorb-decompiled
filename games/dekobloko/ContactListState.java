/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContactListState {
    static RgbSprite[] rgbSpriteArrayState0008;
    static SceneWidget sceneWidgetState0015;
    static int integerState0123;
    static AsyncTask asyncTaskState0001;
    static SceneWidget sceneWidgetState0016;
    static int[] integerArrayState0029;
    static IndexedSprite indexedSpriteState0001;
    static int integerState0124;

    public static void clearStartupAndValidationAssets(int integerArgument1) {
        integerArrayState0029 = null;
        sceneWidgetState0015 = null;
        sceneWidgetState0016 = null;
        asyncTaskState0001 = null;
        indexedSpriteState0001 = null;
        if (integerArgument1 == 36) {
          rgbSpriteArrayState0008 = null;
          return;
        }
        ContactListState.resetContactLists(false);
        rgbSpriteArrayState0008 = null;
    }

    final static void resetContactLists(boolean booleanArgument1) {
        DualNode dualNodeLocal1 = null;
        int integerLocal2 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        DualNode dualNodeLocal3;
        try {
          RegistrationAgreementPane.integerState0502 = 0;
          GameMenuAndAccountSupport.stringState0159 = null;
          ChatAndAccountState.integerState0182 = 0;
          RichTextWidget.nodeDequeState0027.clear(111);
          CipherPacketBuffer.nodeDequeState0033.clear(117);
          if (!booleanArgument1) {
            ContactListState.resetContactLists(true);
          }
          dualNodeLocal1 = LobbyGameAndFriendState.secondaryNodeHashTableState0003.first(-9443);
          while (dualNodeLocal1 != null) {
            dualNodeLocal1.unlinkSecondary((byte) 105);
            dualNodeLocal1 = LobbyGameAndFriendState.secondaryNodeHashTableState0003.next(-112);
          }
          dualNodeLocal3 = LobbyPanelTransitions.secondaryNodeHashTableState0001.first(-9443);
          while (dualNodeLocal3 != null) {
            dualNodeLocal3.unlinkSecondary((byte) 100);
            dualNodeLocal3 = LobbyPanelTransitions.secondaryNodeHashTableState0001.next(104);
          }
          ThemeTips.integerState0351 = 0;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "d.A(" + booleanArgument1 + ')');
        }
    }

    static {
        integerArrayState0029 = new int[8192];
        integerState0124 = 0;
        indexedSpriteState0001 = new IndexedSprite(36, 36, 0);
    }
}
