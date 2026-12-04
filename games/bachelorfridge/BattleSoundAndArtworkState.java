/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BattleSoundAndArtworkState {
    static SoundCache field_d;
    static boolean field_c;
    int field_b;
    static Sprite field_a;
    static boolean field_e;
    private static String field_z;

    public static void releaseStatics(int param0) {
        field_d = null;
        if (param0 != 22309) {
          BattleSoundAndArtworkState.releaseStatics(67);
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_z = "ai.A(";
        field_e = true;
    }
}
