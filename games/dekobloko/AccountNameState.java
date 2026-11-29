/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameState {
    static NodeDeque nodeDequeState0001;
    static String stringState0004;
    static IndexedSprite[] indexedSpriteArrayState0001;
    static char characterState0001;
    static String stringState0005;
    static RgbSprite rgbSpriteState0002;

    public static void clearStaticReferences(boolean booleanArgument1) {
        nodeDequeState0001 = null;
        stringState0004 = null;
        if (booleanArgument1) {
          indexedSpriteArrayState0001 = null;
          stringState0005 = null;
          rgbSpriteState0002 = null;
          return;
        }
        AccountNameState.getDisplayNameForAccountRequest(73);
        indexedSpriteArrayState0001 = null;
        stringState0005 = null;
        rgbSpriteState0002 = null;
    }

    final static String getDisplayNameForAccountRequest(int integerArgument1) {
        if (AccountFieldStatusIndicator.mixedSupport004State0003 == GameAssets.mixedSupport004State0004) {
          return NetworkArchiveRequestManager.stringState0438;
        }
        if (integerArgument1 >= -25) {
          indexedSpriteArrayState0001 = (IndexedSprite[]) null;
          if (ModalDialogHost.mixedSupport004State0001 == AccountFieldStatusIndicator.mixedSupport004State0003) {
            return BirthDateTextFields.stringState0435;
          }
          if (!ThemeTips.mixedSupport119State0001.hasValidationResponse(92)) {
            return BirthDateTextFields.stringState0435;
          }
          return PlayerNamePrompt.stringState0217;
        }
        if (ModalDialogHost.mixedSupport004State0001 == AccountFieldStatusIndicator.mixedSupport004State0003) {
          return BirthDateTextFields.stringState0435;
        }
        if (!ThemeTips.mixedSupport119State0001.hasValidationResponse(92)) {
          return BirthDateTextFields.stringState0435;
        }
        return PlayerNamePrompt.stringState0217;
    }

    static {
        stringState0004 = "Type your email address again to make sure it's correct";
        nodeDequeState0001 = new NodeDeque();
        characterState0001 = '/';
        stringState0005 = "You have 1 unread message!";
    }
}
