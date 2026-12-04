/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class SecondCrystalTallyStep extends TileScoreTallyStep {
    static int field_f;

    SecondCrystalTallyStep() {
    }

    final int getTallyStepDelay(byte param0, boolean param1) {
        if (param0 >= -53) {
          this.getTallyStepDelay((byte) -63, true);
          return 16;
        }
        return 16;
    }

    final int getPlayerTallyItemCount(int param0, int param1) {
        if (param0 != 1843275042) {
          return -115;
        }
        return PlayerResultState.field_a[LaserBeamTile.field_n[param1]].field_e[1];
    }

    final static void setBoardMusicTrack(int param0, String param1, byte param2) {
        try {
          if (param2 < 74) {
            field_f = 41;
          }
          BouncyBall.queueMusicTrack(param1, 12, StrongCacheEntry.field_r, param0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "um.J(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
    }
}
