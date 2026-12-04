/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DeclinedJoinRequestState extends LobbySpectateAndArchiveState {
    static String field_l;
    private static String field_z;

    public static void releaseStatics(boolean param0) {
        if (param0) {
          return;
        }
        field_l = null;
    }

    static {
        field_z = "wm.A(";
        field_l = "Your request to join has been declined.";
    }
}
