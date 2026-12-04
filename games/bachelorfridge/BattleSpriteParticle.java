/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BattleSpriteParticle extends BattleParticle {
    static int field_u;
    int field_r;
    static String field_t;
    int field_v;
    int field_s;

    BattleSpriteParticle(int param0, int param1, int param2, int param3, int param4) {
        super(param0, param1, param2);
        this.field_m = 0;
        this.field_l = 0;
        this.field_s = param4;
        this.field_r = 1000;
        this.field_v = param3;
    }

    public static void resetStaticState(byte param0) {
        if (param0 >= -34) {
          field_u = -10;
          field_t = null;
          return;
        }
        field_t = null;
    }

    static {
        field_t = "Some players haven't unlocked the currently selected game options.<br>Please see the player list on the left for details.";
    }
}
