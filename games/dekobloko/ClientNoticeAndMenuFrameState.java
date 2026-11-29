/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientNoticeAndMenuFrameState {
    static boolean booleanState0046;
    static String stringState0177;
    static String stringState0178;
    static SceneWidget sceneWidgetState0031;
    static SceneWidget sceneWidgetState0032;
    static RgbSprite[] rgbSpriteArrayState0011;
    static String stringState0179;
    static RawSound rawSoundState0008;
    static String stringState0180;
    static String stringState0181;
    static boolean booleanState0047;

    final static void playCenteredSoundEffect(int integerArgument1, byte byteArgument2, RawSound rawSoundArgument3) {
        try {
          DialWidget.playPitchedSoundEffect(103, 0, rawSoundArgument3, 128, integerArgument1);
          if (byteArgument2 != -89) {
            booleanState0046 = true;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "fj.A(" + integerArgument1 + ',' + byteArgument2 + ',' + (rawSoundArgument3 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int integerArgument1) {
        stringState0181 = null;
        sceneWidgetState0032 = null;
        if (integerArgument1 == 25988) {
          stringState0179 = null;
          rgbSpriteArrayState0011 = null;
          stringState0177 = null;
          stringState0178 = null;
          rawSoundState0008 = null;
          stringState0180 = null;
          sceneWidgetState0031 = null;
          return;
        }
        ClientNoticeAndMenuFrameState.clearStaticReferences(-61);
        stringState0179 = null;
        rgbSpriteArrayState0011 = null;
        stringState0177 = null;
        stringState0178 = null;
        rawSoundState0008 = null;
        stringState0180 = null;
        sceneWidgetState0031 = null;
    }

    final static void drawMenuBackgroundFrame(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4) {
        DelegatingCanvas.rgbSpriteState0013.drawWithIntensity(integerArgument1, integerArgument4, integerArgument2);
        AchievementsAndQuickChatState.rgbSpriteState0024.drawWithIntensity(integerArgument1 + 35, integerArgument4, integerArgument2);
        MenuSelectionInput.rgbSpriteState0056.drawWithIntensity(integerArgument1 + 605, integerArgument4, integerArgument2);
        UiTextAndColourSupport.rgbSpriteState0016.drawWithIntensity(integerArgument1, integerArgument4 + 35, integerArgument2);
        TextFieldValidator.rgbSpriteState0076.drawWithIntensity(integerArgument1 + 605, integerArgument4 + 35, integerArgument2);
        if (integerArgument3 <= -7) {
          VertexMesh.rgbSpriteState0064.drawWithIntensity(integerArgument1, 445 + integerArgument4, integerArgument2);
          LoginResponseAndMatchAssets.rgbSpriteState0041.drawWithIntensity(integerArgument1 + 35, integerArgument4 + 445, integerArgument2);
          RasterStateSnapshot.rgbSpriteState0071.drawWithIntensity(integerArgument1 + 605, integerArgument4 + 445, integerArgument2);
          return;
        }
    }

    static {
        stringState0181 = "Withdraw request to join <%0>'s game";
        booleanState0046 = false;
        stringState0179 = "Music: ";
        stringState0180 = "Enter name of friend to delete from list";
        stringState0178 = "Try again";
        stringState0177 = "The '<%0>' setting needs to be changed.";
    }
}
