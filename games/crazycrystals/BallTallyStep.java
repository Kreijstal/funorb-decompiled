/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class BallTallyStep extends TileScoreTallyStep {
    static boolean field_f;
    static RgbSprite field_g;

    final int getTallyStepDelay(byte param0, boolean param1) {
        if (param0 <= -53) {
          return !param1 ? 8 : 16;
        }
        this.getTallyStepDelay((byte) -2, false);
        return !param1 ? 8 : 16;
    }

    final int getPlayerTallyItemCount(int param0, int param1) {
        if (param0 == 1843275042) {
          return PlayerResultState.field_a[LaserBeamTile.field_n[param1]].field_j;
        }
        field_f = false;
        return PlayerResultState.field_a[LaserBeamTile.field_n[param1]].field_j;
    }

    BallTallyStep() {
    }

    public static void resetStaticState(byte param0) {
        if (param0 != 39) {
          field_f = true;
          field_g = null;
          return;
        }
        field_g = null;
    }

    static {
    }
}
