/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientFrameRateCounter {
    static String field_c;
    static SoundEffect field_b;
    static int field_a;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 != 24740) {
          ClientFrameRateCounter.clearStaticReferences(32);
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_z = "bc.A(";
        field_c = "The air in this room is acrid due to the corrosive slime covering its walls. Each time a raider crosses this room, they may be attacked by the slime, or may manage to sneak past without incident.";
        field_a = 0;
    }
}
