/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameChatAndStarterMenuState extends LobbySpectateAndArchiveState {
    static GameConnectionPhase field_m;
    static BoardMessagePanel field_l;
    static String field_n;
    private static String field_z;

    public static void releaseStatics(int param0) {
        field_l = null;
        field_m = null;
        field_n = null;
        int var1 = -77 / ((17 - param0) / 62);
    }

    static {
        field_z = "mn.A(";
        field_m = new GameConnectionPhase();
        field_n = "Show game chat from my friends";
    }
}
