/*
 * Decompiled by CFR-JS 0.4.0.
 */
class BattleParticle extends IntrusiveNode {
    int field_h;
    int field_m;
    int field_l;
    static String[] field_f;
    static String field_n;
    int field_g;
    int field_i;
    static boolean field_j;
    int field_o;
    int field_p;
    int field_k;
    int field_q;

    final static boolean isLobbyConnectionReady(int param0) {
        if (param0 != 0) {
          field_f = (String[]) null;
          if (GameSocketState.field_b == null) {
            return false;
          }
          if (Crc32Table.field_a == ColorRowCache.field_a) {
            return true;
          }
          return false;
        }
        if (GameSocketState.field_b == null) {
          return false;
        }
        if (Crc32Table.field_a == ColorRowCache.field_a) {
          return true;
        }
        return false;
    }

    private BattleParticle(int param0, int param1, int param2, int param3, int param4, int param5) {
        this(param0, param1, param2, param3, param4, param5, 256, -2);
    }

    final boolean update(boolean param0) {
        int fieldTemp$0 = this.field_o + this.field_m;
        this.field_o = this.field_o + this.field_m;
        if (fieldTemp$0 < 0) {
          this.unlink(false);
          return false;
        }
        this.field_q = this.field_q + this.field_g;
        this.field_h = this.field_h + this.field_k;
        this.field_i = this.field_i + this.field_p;
        if (param0) {
          this.field_k = this.field_k + this.field_l;
          return true;
        }
        this.field_k = 57;
        this.field_k = this.field_k + this.field_l;
        return true;
    }

    BattleParticle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        this(param0, param1, param2, param3, param4, param5, param6, param7, 8);
    }

    final void setVelocity(int param0, int param1, int param2, int param3) {
        this.field_k = param2;
        if (param0 == 0) {
          this.field_p = param3;
          this.field_g = param1;
          return;
        }
        this.update(false);
        this.field_p = param3;
        this.field_g = param1;
    }

    private final void setPosition(int param0, int param1, int param2, int param3) {
        if (param2 != 15704) {
          return;
        }
        this.field_h = param3;
        this.field_i = param1;
        this.field_q = param0;
    }

    public static void releaseStatics(byte param0) {
        field_n = null;
        if (param0 >= -70) {
          return;
        }
        field_f = null;
    }

    final void setVerticalAcceleration(int param0, int param1) {
        int var3 = 25 / ((param0 + 17) / 57);
        this.field_l = param1;
    }

    final void setOpacityAndFadeRate(int param0, int param1, int param2) {
        this.field_o = param1;
        if (param0 < 33) {
          this.field_o = 117;
          this.field_m = param2;
          return;
        }
        this.field_m = param2;
    }

    BattleParticle(int param0, int param1, int param2) {
        this(param0, param1, param2, 0, 0, 0);
    }

    private BattleParticle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        this.setPosition(param2, param0, 15704, param1);
        this.setVelocity(0, param5, param4, param3);
        this.setOpacityAndFadeRate(124, param6, param7);
        this.setVerticalAcceleration(108, param8);
    }

    static {
        field_n = "Unable to delete name - system busy";
        field_j = false;
    }
}
