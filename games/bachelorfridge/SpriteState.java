/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class SpriteState extends DualLinkNode {
    int field_t;
    int field_q;
    static WidgetTheme field_s;
    int field_o;
    int field_p;
    int field_n;
    int field_u;
    static String field_r;

    public static void releaseStatics(int param0) {
        if (param0 < 93) {
          SpriteState.registerStatusEffectDefinition(-26, (byte) -48, 12);
          field_s = null;
          field_r = null;
          return;
        }
        field_s = null;
        field_r = null;
    }

    final static void registerStatusEffectDefinition(int param0, byte param1, int param2) {
        LobbyActionMenu.field_zb[param2] = new StatusEffectInfo(param2, param0);
        if (param1 >= -125) {
          field_r = (String) null;
        }
    }

    abstract void rotateNearest(int param0, int param1, int param2, int param3, int param4, int param5);

    SpriteState() {
    }

    final void drawRotated(int param0, int param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var7 = 0;
        int var6Lifetime1;
        int var7Lifetime1;
        if (param3 == -1049413117) {
          var6 = this.field_n << 3;
          var7 = this.field_o << 3;
          param2 = (var6 & 15) + (param2 << 4);
          param1 = (var7 & 15) + (param1 << 4);
          this.rotateNearest(var6, var7, param2, param1, param0, param4);
          return;
        }
        this.field_p = -3;
        var6Lifetime1 = this.field_n << 3;
        var7Lifetime1 = this.field_o << 3;
        param2 = (var6Lifetime1 & 15) + (param2 << 4);
        param1 = (var7Lifetime1 & 15) + (param1 << 4);
        this.rotateNearest(var6Lifetime1, var7Lifetime1, param2, param1, param0, param4);
    }

    static {
        field_r = "Invite";
    }
}
