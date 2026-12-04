/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MatchOptionsAndSpecialTileArt implements WidgetRenderer {
    static String[] stringArrayState0047;
    static BinaryBitmapFont renderingSupport009State0006;
    static SecondaryNodeHashTable secondaryNodeHashTableState0005;
    static SceneWidget sceneWidgetState0117;
    static SceneWidget sceneWidgetState0118;
    static int integerState0777;
    static String[][] stringArrayArrayState0008;
    static SceneWidget sceneWidgetState0119;
    static int integerState0778;

    public static void clearStaticReferences(boolean booleanArgument1) {
        stringArrayArrayState0008 = (String[][]) null;
        stringArrayState0047 = null;
        sceneWidgetState0117 = null;
        renderingSupport009State0006 = null;
        sceneWidgetState0118 = null;
        if (!booleanArgument1) {
          secondaryNodeHashTableState0005 = null;
          sceneWidgetState0119 = null;
          return;
        }
    }

    public final void paintWidget(boolean booleanArgument1, int integerArgument2, int integerArgument3, byte byteArgument4, UiComponent uiComponentArgument5) {
        RuntimeException stackRuntimeExceptionLocal1 = null;
        StringBuilder stackStringBuilderLocal2 = null;
        String stackStringLocal3 = null;
        RuntimeException caughtExceptionLocal4 = null;
        int integerLocal5 = 0;
        RuntimeException runtimeExceptionLocal6 = null;
        int integerLocal7 = 0;
        RgbSprite rgbSpriteLocal8 = null;
        try {
          integerLocal5 = integerArgument2 + uiComponentArgument5.integerState0110;
          integerLocal7 = uiComponentArgument5.integerState0104 + integerArgument3;
          GameMenuPanel.drawGradientFieldBorder(integerLocal5, integerLocal7, uiComponentArgument5.integerState0107, uiComponentArgument5.integerState0108, (byte) 101);
          rgbSpriteLocal8 = ConfirmedEmailAvailabilityValidator.rgbSpriteArrayState0028[1];
          if (uiComponentArgument5 instanceof InteractiveComponent &&
            ((InteractiveComponent) (uiComponentArgument5)).booleanState0034) {
            rgbSpriteLocal8.drawAdditive((uiComponentArgument5.integerState0107 - rgbSpriteLocal8.integerState0254 >> 1) + integerLocal5 + 1, 1 + integerLocal7 + (uiComponentArgument5.integerState0108 - rgbSpriteLocal8.integerState0260 >> 1), 256);
          }
          if (uiComponentArgument5.isFocused(true)) {
            AgeValidator.drawDottedRectangle(-4 + uiComponentArgument5.integerState0107, 2 + integerLocal5, (byte) 124, 2 + integerLocal7, uiComponentArgument5.integerState0108 - 4);
          }
          if (byteArgument4 < -60) {
            return;
          }
          MatchOptionsAndSpecialTileArt.clearStaticReferences(false);
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal9) {
          caughtExceptionLocal4 = caughtParameterLocal9;
          runtimeExceptionLocal6 = caughtExceptionLocal4;
          stackRuntimeExceptionLocal1 = runtimeExceptionLocal6;
          stackStringBuilderLocal2 = new StringBuilder().append("tg.B(").append(booleanArgument1).append(',').append(integerArgument2).append(',').append(integerArgument3).append(',').append(byteArgument4).append(',');
          if (uiComponentArgument5 == null) {
            stackStringLocal3 = "null";
          } else {
            stackStringLocal3 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal1), ((StringBuilder) (Object) stackStringBuilderLocal2).append(stackStringLocal3).append(')').toString());
        }
    }

    final static void requestReturnToLobby(byte byteArgument1) {
        RegistrationAgreementPane.sendLobbyGameCommand(9, 11, AccountValidationResult.sceneWidgetPart013State0001.getRoomId(102));
        UsernameLoginCredentials.booleanState0227 = true;
        if (byteArgument1 >= -2) {
          sceneWidgetState0117 = (SceneWidget) null;
        }
    }

    final static RgbSprite getThemedSpecialTileSprite(boolean booleanArgument1, int integerArgument2) {
        if (!booleanArgument1) {
          return (RgbSprite) null;
        }
        return ClientInputAndArtworkState.rgbSpriteArrayArrayState0008[integerArgument2][(12 & CipherPacketBuffer.integerState0799) >> 2];
    }

    static {
        stringArrayArrayState0008 = new String[][]{new String[]{"Standard", "Large"}, new String[]{"Slow", "Medium", "Fast", "Maximum", "Panic!"}, new String[]{"3", "4", "5", "6", "7"}, new String[]{"None", "W/cards", "+Drills", "+Bombs", "All"}, new String[]{"Level 1", "Level 2", "Level 3", "Off"}};
    }
}
