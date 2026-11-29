/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReflectionCheckRequest extends HashNode {
    int integerState0406;
    AsyncTask[] asyncTaskArrayState0001;
    int[] integerArrayState0135;
    AsyncTask[] asyncTaskArrayState0002;
    int integerState0407;
    static GameConnectionStage mixedSupport132State0005;
    int[] integerArrayState0136;
    static AccountFlowStage mixedSupport004State0002;
    byte[][][] byteArrayArrayArrayState0002;
    static RgbSprite rgbSpriteState0027;
    static int[] integerArrayState0137;
    static String stringState0316;
    int[] integerArrayState0138;
    static FullscreenNoticeType mixedSupport080State0002;
    static SceneWidget sceneWidgetState0070;
    static String stringState0317;

    public static void clearStaticReferences(boolean booleanArgument1) {
        if (booleanArgument1) {
          mixedSupport132State0005 = null;
          sceneWidgetState0070 = null;
          stringState0316 = null;
          mixedSupport080State0002 = null;
          mixedSupport004State0002 = null;
          integerArrayState0137 = null;
          stringState0317 = null;
          rgbSpriteState0027 = null;
          return;
        }
    }

    final static void performAction0914(int integerArgument1, int integerArgument2, int integerArgument3) {
        if (integerArgument1 != 11024) {
          ReflectionCheckRequest.performAction0914(-96, 40, 17);
          SessionAndPrivateChatState.integerState0790 = integerArgument3;
          ScorePopup.integerState0726 = integerArgument2;
          return;
        }
        SessionAndPrivateChatState.integerState0790 = integerArgument3;
        ScorePopup.integerState0726 = integerArgument2;
    }

    ReflectionCheckRequest() {
    }

    static {
        mixedSupport132State0005 = new GameConnectionStage();
        stringState0316 = "Unable to delete friend - system busy";
        integerArrayState0137 = new int[8192];
        mixedSupport004State0002 = new AccountFlowStage();
        mixedSupport080State0002 = new FullscreenNoticeType();
        stringState0317 = "Bugs";
    }
}
