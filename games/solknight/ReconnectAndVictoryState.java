/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReconnectAndVictoryState {
    static LeaderboardTable field_c;
    static String field_e;
    static IntrusiveDeque field_a;
    static String field_b;
    static int field_d;

    public static void resetStaticState(boolean param0) {
        field_e = null;
        field_c = null;
        field_b = null;
        field_a = null;
        if (!param0) {
          field_d = 20;
        }
    }

    final static void clearReconnectAndVictoryState(int param0) {
        ConfirmedEmailAvailabilityValidator.field_o = null;
        FullscreenFocusCanvas.field_d = false;
        PendingScoreSubmission.field_h = null;
        FullscreenAndPlanetResources.field_b = null;
        ModalDialogHost.field_I = null;
        if (param0 >= -29) {
          ReconnectAndVictoryState.resetStaticState(false);
        }
    }

    static {
        field_c = null;
        field_e = "EARTH<br>SAVED";
        field_b = "Connection lost - attempting to reconnect";
        field_a = new IntrusiveDeque();
    }
}
