/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class KeyTallyStep extends TileScoreTallyStep {
    static CampaignKeyRequest field_f;
    static int[] field_g;

    final int getTallyStepDelay(byte param0, boolean param1) {
        if (param0 >= -53) {
          field_g = (int[]) null;
          return 16;
        }
        return 16;
    }

    public static void clearStaticReferences(boolean param0) {
        field_f = null;
        if (!param0) {
          return;
        }
        field_g = null;
    }

    KeyTallyStep() {
    }

    final int getPlayerTallyItemCount(int param0, int param1) {
        if (param0 != 1843275042) {
          return 68;
        }
        return PlayerResultState.field_a[LaserBeamTile.field_n[param1]].field_m;
    }

    static {
    }
}
