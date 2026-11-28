/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LeaderboardMenuState {
    static RgbSprite field_c;
    static NineSliceSprite field_g;
    static MenuSelectionInput field_f;
    static SoundCache field_d;
    static int field_a;
    static IntrusiveDeque field_b;
    static int field_e;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_c = null;
        field_g = null;
        if (param0 != 1) {
          return;
        }
        field_b = null;
        field_d = null;
    }

    static {
        field_z = "cf.A(";
        field_f = new MenuSelectionInput(1);
        field_b = new IntrusiveDeque();
    }
}
