/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DirectionalBattleParticle extends BattleParticle {
    static ResourceArchive field_s;
    double field_r;
    static String field_t;
    private static String field_z;

    public static void releaseStatics(int param0) {
        field_t = null;
        field_s = null;
        if (param0 != -12847) {
          DirectionalBattleParticle.releaseStatics(63);
        }
    }

    DirectionalBattleParticle(int param0, int param1, int param2) {
        super(param0, param1, param2);
    }

    static {
        field_z = "lh.A(";
        field_t = "Misc.";
    }
}
