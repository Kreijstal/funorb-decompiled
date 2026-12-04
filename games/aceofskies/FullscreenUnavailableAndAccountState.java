/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenUnavailableAndAccountState extends IntrusiveNode {
    static AccountRequestState field_k;
    static String field_h;
    static boolean field_g;
    int field_l;
    static boolean[] field_j;
    static String field_e;
    int field_f;
    static SteeringMode field_i;

    public static void clearStaticReferences(int param0) {
        field_k = null;
        field_h = null;
        field_i = null;
        field_e = null;
        int var1 = 39 / ((-1 - param0) / 63);
        field_j = null;
    }

    private FullscreenUnavailableAndAccountState() throws Throwable {
        throw new Error();
    }

    static {
        field_h = "Unfortunately your configuration doesn't support fullscreen mode. You could try restarting your browser and using the signed applet.";
        field_e = "Enter the name you'd prefer. This is the name displayed to other players.";
        field_g = false;
        field_j = new boolean[]{false, false, false, true, false, false, false};
        field_i = new SteeringMode();
    }
}
