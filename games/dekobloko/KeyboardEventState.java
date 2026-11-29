/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardEventState {
    static int integerState0930;
    static String stringState0620;
    static RgbSprite rgbSpriteState0074;
    static boolean booleanState0224;
    static int integerState0931;
    static int integerState0932;
    private static String stringState0621;

    public static void clearStaticReferences(boolean booleanArgument1) {
        rgbSpriteState0074 = null;
        stringState0620 = null;
        if (!booleanArgument1) {
          KeyboardEventState.clearStaticReferences(true);
        }
    }

    static {
        stringState0621 = "wh.A(";
        stringState0620 = "Player";
        booleanState0224 = false;
    }
}
