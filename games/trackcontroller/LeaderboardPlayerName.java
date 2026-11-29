/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LeaderboardPlayerName {
    static String field_a;
    static boolean field_b;
    boolean field_i;
    String field_f;
    static SecondaryNodeHashTableWithCursor field_d;
    static boolean field_e;
    static String field_g;
    String field_h;
    static String[] field_c;

    public static void clearStaticReferences(int param0) {
        field_g = null;
        int var1 = -33 / ((param0 - 69) / 55);
        field_a = null;
        field_c = null;
        field_d = null;
    }

    final static boolean isSessionMenuActive(int param0) {
        if (param0 <= 13) {
          field_g = (String) null;
          return MidiInstrumentPatch.field_i;
        }
        return MidiInstrumentPatch.field_i;
    }

    static {
        field_b = true;
        field_a = "Tooltips ";
        field_g = "Show one score each from my scores and my friends' scores. ";
        field_c = new String[]{"Smooth floor: track pushed onto this will continue to slide", "Immovable obstacle", "Conveyor belt: pushes you in the indicated direction. See instructions for details", "Track: push these blocks to assemble the model railway exhibit", "Your avatar", "Push the track to make this layout", "Pause the game and bring up the options menu", "Reset this level to the beginning and try again", "Your score so far", "The bonus available for completing this level quickly", "The current level's name and number", "Hints. These are only present in certain early levels", "The basic score available for completing this level"};
    }
}
