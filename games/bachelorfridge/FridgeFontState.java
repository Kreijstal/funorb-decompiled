/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FridgeFontState extends LobbySpectateAndArchiveState {
    static int field_m;
    static PalettedBitmapFont field_l;

    final static void b(boolean param0) {
        if (param0) {
          FridgeFontState.b(false);
        }
    }

    public static void resetStaticState(int param0) {
        field_l = null;
        if (param0 != -14190) {
          field_m = 47;
        }
    }

    static {
    }
}
