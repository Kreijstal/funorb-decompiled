/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginExtraTextState extends LobbySpectateAndArchiveState {
    static String[] field_l;
    static String field_m;
    private static String field_z;

    public static void releaseStatics(byte param0) {
        field_m = null;
        int var1 = -90 % ((61 - param0) / 41);
        field_l = null;
    }

    static {
        field_z = "ij.A(";
        field_l = new String[]{"[BACKSPACE]", "[HOME]", "[F9]", "[F10]", "[F11]", "[ESC]"};
    }
}
