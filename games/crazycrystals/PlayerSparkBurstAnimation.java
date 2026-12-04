/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlayerSparkBurstAnimation extends PlayerTileAnimation {
    static String field_h;
    static int field_f;
    static int[] field_g;
    private SparkBurstTileOverlay field_i;

    final PlayerTileAnimation advancePlayerAnimation(int param0) {
        int var2 = 81 / ((param0 - 36) / 62);
        PuzzleTile[][] var3 = (PuzzleTile[][]) null;
        if (null != this.field_i.updateTileOverlay((PuzzleTile[][]) null, 0, (byte) 28, 0)) {
          return (PlayerTileAnimation) (this);
        }
        return null;
    }

    public static void resetStaticState(boolean param0) {
        field_g = null;
        if (!param0) {
          field_f = 69;
          field_h = null;
          return;
        }
        field_h = null;
    }

    PlayerSparkBurstAnimation(PlayerTileEntity param0) {
        super(param0);
        try {
          this.field_i = new SparkBurstTileOverlay((PuzzleTile) null, 0, 0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "jk.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawPlayerAnimation(boolean param0, int param1, int param2, byte param3, boolean param4, int param5, int param6) {
        if (param3 <= -59) {
          this.field_i.drawTileForeground(118, param1, param2, false, param5, param6);
          return;
        }
        this.drawPlayerAnimation(true, -19, 116, (byte) 114, true, -79, 54);
        this.field_i.drawTileForeground(118, param1, param2, false, param5, param6);
    }

    static {
        field_h = "to keep fullscreen or";
        field_f = 64;
    }
}
