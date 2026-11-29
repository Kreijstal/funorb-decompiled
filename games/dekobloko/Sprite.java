/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class Sprite {
    static String[][] stringArrayArrayState0005;
    int integerState0422;
    int integerState0423;
    static volatile int integerState0424;
    int integerState0425;
    int integerState0426;
    int integerState0427;
    static long longState0027;
    int integerState0428;
    static ResourceArchive resourceArchiveState0010;

    abstract void draw(int integerArgument1, int integerArgument2);

    final static ReturnedShape createTwoCellShapeFromDominoDescriptor(int integerArgument1, int integerArgument2, int integerArgument3) {
        ReturnedShape returnedShapeLocal1 = new ReturnedShape(integerArgument1);
        returnedShapeLocal1.packedCells = new byte[2];
        returnedShapeLocal1.width = 2;
        returnedShapeLocal1.height = 1;
        returnedShapeLocal1.packedCells[integerArgument2] = (byte)((PlayerBoardUpdateQueue.bitwiseAnd(8, integerArgument3) != 0 ? 24 : 16) + PlayerBoardUpdateQueue.bitwiseAnd(integerArgument3, 7));
        integerArgument3 = integerArgument3 >> 4;
        returnedShapeLocal1.packedCells[1] = (byte)(PlayerBoardUpdateQueue.bitwiseAnd(7, integerArgument3) + (PlayerBoardUpdateQueue.bitwiseAnd(8, integerArgument3) == 0 ? 16 : 24));
        return returnedShapeLocal1;
    }

    final static void selectLocalizedStartupMessages(int integerArgument1, boolean booleanArgument2) {
        if (!booleanArgument2) {
          return;
        }
        AlphaWidgetContainer.stringState0150 = HighscorePlayerNameEntry.stringArrayState0042[integerArgument1];
        ClientStartupRouteState.stringState0174 = LobbyMatchSetupSupport.stringArrayState0024[integerArgument1];
        GameBoardSet.stringState0137 = GameSession.stringArrayState0033[integerArgument1];
    }

    abstract void drawWithOpacity(int integerArgument1, int integerArgument2, int integerArgument3);

    public static void clearStaticReferences(int integerArgument1) {
        resourceArchiveState0010 = null;
        stringArrayArrayState0005 = (String[][]) null;
        if (integerArgument1 != -27983) {
          Sprite.selectLocalizedStartupMessages(40, false);
        }
    }

    static {
        integerState0424 = -1;
    }
}
