/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyOptionsArtwork {
    static String stringState0484;
    static RgbSprite rgbSpriteState0052;
    static int[] integerArrayState0200;
    static RgbSprite[][] rgbSpriteArrayArrayState0011;
    static int integerState0721;
    private static String stringState0485;

    public static void clearStaticReferences(int integerArgument1) {
        integerArrayState0200 = null;
        rgbSpriteState0052 = null;
        rgbSpriteArrayArrayState0011 = (RgbSprite[][]) null;
        if (integerArgument1 >= -116) {
          return;
        }
        stringState0484 = null;
    }

    static {
        stringState0485 = "rn.A(";
        integerArrayState0200 = new int[8192];
        stringState0484 = "You must be a member to play with the current options.";
    }
}
