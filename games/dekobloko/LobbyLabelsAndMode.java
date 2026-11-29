/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyLabelsAndMode {
    static String stringState0389;
    static String stringState0390;
    static int integerState0568;
    static String stringState0391;
    static boolean booleanState0131;
    static String stringState0392;
    static volatile int integerState0569;
    private static String stringState0393;

    public static void resetStaticState(boolean booleanArgument1) {
        stringState0391 = null;
        stringState0390 = null;
        stringState0392 = null;
        if (booleanArgument1) {
          integerState0568 = -81;
          stringState0389 = null;
          return;
        }
        stringState0389 = null;
    }

    static {
        stringState0393 = "om.A(";
        stringState0389 = "Return to lobby";
        stringState0391 = "Played";
        stringState0390 = "Friends";
        integerState0569 = 0;
        stringState0392 = "Show private chat from my friends and opponents";
    }
}
