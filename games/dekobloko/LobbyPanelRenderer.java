/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyPanelRenderer {
    static boolean booleanState0020;
    static int[] integerArrayState0022;
    static String stringState0087;
    static int[] integerArrayState0023;

    public static void clearStaticReferences(int integerArgument1) {
        if (integerArgument1 <= 76) {
          return;
        }
        integerArrayState0023 = null;
        stringState0087 = null;
        integerArrayState0022 = null;
    }

    final static void drawLobbyPanels(boolean booleanArgument1, int integerArgument2) {
        SceneWidget stackSceneWidgetLocal1 = null;
        int stackIntegerLocal2 = 0;
        boolean stackBooleanLocal3 = false;
        SceneWidget stackSceneWidgetLocal4 = null;
        int stackIntegerLocal5 = 0;
        boolean stackBooleanLocal6 = false;
        SceneWidget stackSceneWidgetLocal7 = null;
        int stackIntegerLocal8 = 0;
        boolean stackBooleanLocal9 = false;
        SceneWidget stackSceneWidgetLocal10 = null;
        int stackIntegerLocal11 = 0;
        boolean stackBooleanLocal12 = false;
        SceneWidget stackSceneWidgetLocal13 = null;
        int stackIntegerLocal14 = 0;
        boolean stackBooleanLocal15 = false;
        SceneWidget stackSceneWidgetLocal16 = null;
        int stackIntegerLocal17 = 0;
        boolean stackBooleanLocal18 = false;
        SceneWidget stackSceneWidgetLocal19 = null;
        int stackIntegerLocal20 = 0;
        boolean stackBooleanLocal21 = false;
        SceneWidget stackSceneWidgetLocal22 = null;
        int stackIntegerLocal23 = 0;
        boolean stackBooleanLocal24 = false;
        SceneWidget stackSceneWidgetLocal25 = null;
        int stackIntegerLocal26 = 0;
        boolean stackBooleanLocal27 = false;
        SceneWidget stackSceneWidgetLocal28 = null;
        int stackIntegerLocal29 = 0;
        boolean stackBooleanLocal30 = false;
        SceneWidget stackSceneWidgetLocal31 = null;
        int stackIntegerLocal32 = 0;
        boolean stackBooleanLocal33 = false;
        SceneWidget stackSceneWidgetLocal34 = null;
        int stackIntegerLocal35 = 0;
        boolean stackBooleanLocal36 = false;
        SceneWidget stackSceneWidgetLocal37 = null;
        int stackIntegerLocal38 = 0;
        boolean stackBooleanLocal39 = false;
        SceneWidget stackSceneWidgetLocal40 = null;
        int stackIntegerLocal41 = 0;
        boolean stackBooleanLocal42 = false;
        SceneWidget stackSceneWidgetLocal43 = null;
        int stackIntegerLocal44 = 0;
        boolean stackBooleanLocal45 = false;
        SceneWidget stackSceneWidgetLocal46 = null;
        int stackIntegerLocal47 = 0;
        boolean stackBooleanLocal48 = false;
        SceneWidget stackSceneWidgetLocal49 = null;
        int stackIntegerLocal50 = 0;
        boolean stackBooleanLocal51 = false;
        SceneWidget stackSceneWidgetLocal52 = null;
        int stackIntegerLocal53 = 0;
        boolean stackBooleanLocal54 = false;
        SceneWidget stackSceneWidgetLocal55 = null;
        int stackIntegerLocal56 = 0;
        boolean stackBooleanLocal57 = false;
        SceneWidget stackSceneWidgetLocal58 = null;
        int stackIntegerLocal59 = 0;
        boolean stackBooleanLocal60 = false;
        AbstractSprite.pushAndIntersectRasterClip(0, 20763, 640 + SoftwareRaster.integerState0285 >> 1, SoftwareRaster.integerState0285 - 640 >> 1, SoftwareRaster.integerState0284);
        if (GuestPlayConfirmationForm.integerState0437 > 0) {
          if (null != LobbyRoomRow.rgbSpriteState0062) {
            LobbyRoomRow.rgbSpriteState0062.drawOpaque(ValidationStatusIcon.sceneWidgetState0035.integerState0890, 0);
            stackSceneWidgetLocal1 = ValidationStatusIcon.sceneWidgetState0035;
            stackIntegerLocal2 = 1141039778;
            stackBooleanLocal3 = (booleanArgument1) && (!LobbyRoomRow.booleanState0202);
            ((SceneWidget) (Object) stackSceneWidgetLocal1).drawWidgetInFullRaster(stackIntegerLocal2, stackBooleanLocal3);
            stackSceneWidgetLocal4 = TextFieldValidator.sceneWidgetState0151;
            stackIntegerLocal5 = integerArgument2 + 1141039778;
            stackBooleanLocal6 = (booleanArgument1) && (!LobbyRoomRow.booleanState0202);
            ((SceneWidget) (Object) stackSceneWidgetLocal4).drawWidgetInFullRaster(stackIntegerLocal5, stackBooleanLocal6);
            if (DelayedInboundPacket.integerState0064 > integerArgument2) {
              if (null == LobbyRoomRow.rgbSpriteState0062) {
                stackSceneWidgetLocal7 = IsaacRandom.sceneWidgetState0023;
                stackIntegerLocal8 = integerArgument2 ^ 1141039778;
                stackBooleanLocal9 = (booleanArgument1) && (!NanoFrameTimer.booleanState0028);
                ((SceneWidget) (Object) stackSceneWidgetLocal7).drawWidgetInFullRaster(stackIntegerLocal8, stackBooleanLocal9);
                stackSceneWidgetLocal10 = AsyncUrlDownload.sceneWidgetState0093;
                stackIntegerLocal11 = integerArgument2 ^ 1141039778;
                stackBooleanLocal12 = (booleanArgument1) && (!NanoFrameTimer.booleanState0028);
                ((SceneWidget) (Object) stackSceneWidgetLocal10).drawWidgetInFullRaster(stackIntegerLocal11, stackBooleanLocal12);
              } else {
                LobbyRoomRow.rgbSpriteState0062.drawOpaque(IsaacRandom.sceneWidgetState0023.integerState0890, 0);
                stackSceneWidgetLocal13 = IsaacRandom.sceneWidgetState0023;
                stackIntegerLocal14 = integerArgument2 ^ 1141039778;
                stackBooleanLocal15 = (booleanArgument1) && (!NanoFrameTimer.booleanState0028);
                ((SceneWidget) (Object) stackSceneWidgetLocal13).drawWidgetInFullRaster(stackIntegerLocal14, stackBooleanLocal15);
                stackSceneWidgetLocal16 = AsyncUrlDownload.sceneWidgetState0093;
                stackIntegerLocal17 = integerArgument2 ^ 1141039778;
                stackBooleanLocal18 = (booleanArgument1) && (!NanoFrameTimer.booleanState0028);
                ((SceneWidget) (Object) stackSceneWidgetLocal16).drawWidgetInFullRaster(stackIntegerLocal17, stackBooleanLocal18);
              }
            } else {
              if (MatchOptionsAndSpecialTileArt.integerState0778 > 0) {
                if (null == LobbyRoomRow.rgbSpriteState0062) {
                  stackSceneWidgetLocal25 = IsaacRandom.sceneWidgetState0023;
                  stackIntegerLocal26 = integerArgument2 ^ 1141039778;
                  stackBooleanLocal27 = (booleanArgument1) && (!NanoFrameTimer.booleanState0028);
                  ((SceneWidget) (Object) stackSceneWidgetLocal25).drawWidgetInFullRaster(stackIntegerLocal26, stackBooleanLocal27);
                  stackSceneWidgetLocal28 = AsyncUrlDownload.sceneWidgetState0093;
                  stackIntegerLocal29 = integerArgument2 ^ 1141039778;
                  stackBooleanLocal30 = (booleanArgument1) && (!NanoFrameTimer.booleanState0028);
                  ((SceneWidget) (Object) stackSceneWidgetLocal28).drawWidgetInFullRaster(stackIntegerLocal29, stackBooleanLocal30);
                } else {
                  LobbyRoomRow.rgbSpriteState0062.drawOpaque(IsaacRandom.sceneWidgetState0023.integerState0890, 0);
                  stackSceneWidgetLocal19 = IsaacRandom.sceneWidgetState0023;
                  stackIntegerLocal20 = integerArgument2 ^ 1141039778;
                  stackBooleanLocal21 = (booleanArgument1) && (!NanoFrameTimer.booleanState0028);
                  ((SceneWidget) (Object) stackSceneWidgetLocal19).drawWidgetInFullRaster(stackIntegerLocal20, stackBooleanLocal21);
                  stackSceneWidgetLocal22 = AsyncUrlDownload.sceneWidgetState0093;
                  stackIntegerLocal23 = integerArgument2 ^ 1141039778;
                  stackBooleanLocal24 = (booleanArgument1) && (!NanoFrameTimer.booleanState0028);
                  ((SceneWidget) (Object) stackSceneWidgetLocal22).drawWidgetInFullRaster(stackIntegerLocal23, stackBooleanLocal24);
                }
              }
            }
            ByteStorage.popRasterState((byte) -5);
            return;
          }
          stackSceneWidgetLocal31 = ValidationStatusIcon.sceneWidgetState0035;
          stackIntegerLocal32 = 1141039778;
          stackBooleanLocal33 = (booleanArgument1) && (!LobbyRoomRow.booleanState0202);
          ((SceneWidget) (Object) stackSceneWidgetLocal31).drawWidgetInFullRaster(stackIntegerLocal32, stackBooleanLocal33);
          stackSceneWidgetLocal34 = TextFieldValidator.sceneWidgetState0151;
          stackIntegerLocal35 = integerArgument2 + 1141039778;
          stackBooleanLocal36 = (booleanArgument1) && (!LobbyRoomRow.booleanState0202);
          ((SceneWidget) (Object) stackSceneWidgetLocal34).drawWidgetInFullRaster(stackIntegerLocal35, stackBooleanLocal36);
        }
        if (DelayedInboundPacket.integerState0064 > integerArgument2) {
          if (null == LobbyRoomRow.rgbSpriteState0062) {
            stackSceneWidgetLocal49 = IsaacRandom.sceneWidgetState0023;
            stackIntegerLocal50 = integerArgument2 ^ 1141039778;
            stackBooleanLocal51 = (booleanArgument1) && (!NanoFrameTimer.booleanState0028);
            ((SceneWidget) (Object) stackSceneWidgetLocal49).drawWidgetInFullRaster(stackIntegerLocal50, stackBooleanLocal51);
            stackSceneWidgetLocal52 = AsyncUrlDownload.sceneWidgetState0093;
            stackIntegerLocal53 = integerArgument2 ^ 1141039778;
            stackBooleanLocal54 = (booleanArgument1) && (!NanoFrameTimer.booleanState0028);
            ((SceneWidget) (Object) stackSceneWidgetLocal52).drawWidgetInFullRaster(stackIntegerLocal53, stackBooleanLocal54);
          } else {
            LobbyRoomRow.rgbSpriteState0062.drawOpaque(IsaacRandom.sceneWidgetState0023.integerState0890, 0);
            stackSceneWidgetLocal55 = IsaacRandom.sceneWidgetState0023;
            stackIntegerLocal56 = integerArgument2 ^ 1141039778;
            stackBooleanLocal57 = (booleanArgument1) && (!NanoFrameTimer.booleanState0028);
            ((SceneWidget) (Object) stackSceneWidgetLocal55).drawWidgetInFullRaster(stackIntegerLocal56, stackBooleanLocal57);
            stackSceneWidgetLocal58 = AsyncUrlDownload.sceneWidgetState0093;
            stackIntegerLocal59 = integerArgument2 ^ 1141039778;
            stackBooleanLocal60 = (booleanArgument1) && (!NanoFrameTimer.booleanState0028);
            ((SceneWidget) (Object) stackSceneWidgetLocal58).drawWidgetInFullRaster(stackIntegerLocal59, stackBooleanLocal60);
          }
        } else {
          if (MatchOptionsAndSpecialTileArt.integerState0778 > 0) {
            if (null == LobbyRoomRow.rgbSpriteState0062) {
              stackSceneWidgetLocal37 = IsaacRandom.sceneWidgetState0023;
              stackIntegerLocal38 = integerArgument2 ^ 1141039778;
              stackBooleanLocal39 = (booleanArgument1) && (!NanoFrameTimer.booleanState0028);
              ((SceneWidget) (Object) stackSceneWidgetLocal37).drawWidgetInFullRaster(stackIntegerLocal38, stackBooleanLocal39);
              stackSceneWidgetLocal40 = AsyncUrlDownload.sceneWidgetState0093;
              stackIntegerLocal41 = integerArgument2 ^ 1141039778;
              stackBooleanLocal42 = (booleanArgument1) && (!NanoFrameTimer.booleanState0028);
              ((SceneWidget) (Object) stackSceneWidgetLocal40).drawWidgetInFullRaster(stackIntegerLocal41, stackBooleanLocal42);
            } else {
              LobbyRoomRow.rgbSpriteState0062.drawOpaque(IsaacRandom.sceneWidgetState0023.integerState0890, 0);
              stackSceneWidgetLocal43 = IsaacRandom.sceneWidgetState0023;
              stackIntegerLocal44 = integerArgument2 ^ 1141039778;
              stackBooleanLocal45 = (booleanArgument1) && (!NanoFrameTimer.booleanState0028);
              ((SceneWidget) (Object) stackSceneWidgetLocal43).drawWidgetInFullRaster(stackIntegerLocal44, stackBooleanLocal45);
              stackSceneWidgetLocal46 = AsyncUrlDownload.sceneWidgetState0093;
              stackIntegerLocal47 = integerArgument2 ^ 1141039778;
              stackBooleanLocal48 = (booleanArgument1) && (!NanoFrameTimer.booleanState0028);
              ((SceneWidget) (Object) stackSceneWidgetLocal46).drawWidgetInFullRaster(stackIntegerLocal47, stackBooleanLocal48);
            }
          }
        }
        ByteStorage.popRasterState((byte) -5);
    }

    static {
        booleanState0020 = false;
        stringState0087 = "Password: ";
    }
}
